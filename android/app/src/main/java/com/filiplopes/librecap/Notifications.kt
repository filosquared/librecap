package com.filiplopes.librecap

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import kotlinx.coroutines.CancellationException
import java.util.concurrent.TimeUnit

enum class NotifyCategory(val prefKey: String, val en: String, val pl: String) {
    GRADES("notify_grades", "New grades", "Nowe oceny"),
    MESSAGES("notify_messages", "New messages", "Nowe wiadomości"),
    NOTES("notify_notes", "New remarks", "Nowe uwagi"),
    ANNOUNCEMENTS("notify_announcements", "New announcements", "Nowe ogłoszenia"),
    HOMEWORK("notify_homework", "New homework and tests", "Nowe zadania i sprawdziany"),
    ATTENDANCE("notify_attendance", "Attendance changes", "Zmiany we frekwencji")
}

/** Background notifications: settings, "already seen" bookkeeping and the periodic worker. */
object NotificationSync {
    private const val WORK_NAME = "librecap-background-sync"
    const val CHANNEL_ID = "school_updates"
    private const val MASTER_KEY = "notifications_enabled"
    private const val SEEN_PREFS = "notify_state"
    private const val LOG_TAG = "LibreCapNotify"

    private fun settings(context: Context) = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private fun seen(context: Context) = context.getSharedPreferences(SEEN_PREFS, Context.MODE_PRIVATE)

    fun isEnabled(context: Context): Boolean = settings(context).getBoolean(MASTER_KEY, false)
    fun isCategoryEnabled(context: Context, category: NotifyCategory): Boolean =
        settings(context).getBoolean(category.prefKey, true)

    fun setEnabled(context: Context, enabled: Boolean) {
        settings(context).edit().putBoolean(MASTER_KEY, enabled).apply()
        if (enabled) schedule(context) else cancel(context)
    }

    fun isQuietHoursEnabled(context: Context): Boolean = settings(context).getBoolean("quiet_hours", false)
    fun setQuietHours(context: Context, enabled: Boolean) { settings(context).edit().putBoolean("quiet_hours", enabled).apply() }
    fun backgroundMinutes(context: Context): Int = settings(context).getInt("background_minutes", 60)
    fun setBackgroundMinutes(context: Context, minutes: Int) {
        settings(context).edit().putInt("background_minutes", minutes).apply()
        schedule(context)
    }

    /** Night quiet hours (22:00 to 07:00): notifications wait and are delivered on the next check after it ends. */
    private fun inQuietHours(context: Context): Boolean {
        if (!isQuietHoursEnabled(context)) return false
        val hour = java.time.LocalTime.now().hour
        return hour >= 22 || hour < 7
    }

    fun setCategoryEnabled(context: Context, category: NotifyCategory, enabled: Boolean) {
        settings(context).edit().putBoolean(category.prefKey, enabled).apply()
    }

    fun hasPermission(context: Context): Boolean =
        Build.VERSION.SDK_INT < 33 ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    /** Safe to call repeatedly; keeps an existing schedule. */
    fun schedule(context: Context) {
        if (!isEnabled(context)) return
        val request = PeriodicWorkRequestBuilder<SyncWorker>(backgroundMinutes(context).coerceAtLeast(15).toLong(), TimeUnit.MINUTES)
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.UPDATE, request)
    }

    /** Runs one background check right away ("Check now" in Settings). */
    fun runNow(context: Context) {
        val request = androidx.work.OneTimeWorkRequestBuilder<SyncWorker>()
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()
        WorkManager.getInstance(context).enqueue(request)
    }

    fun cancel(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }

    /** Called on sign-out: forget what was seen so the next account starts clean. */
    fun reset(context: Context) {
        cancel(context)
        seen(context).edit().clear().apply()
    }

    /** Called by the foreground sync so data the user already saw does not notify again. */
    fun markSeen(context: Context, data: CachedSchoolData) {
        val prefs = seen(context)
        val editor = prefs.edit()
        for ((category, ids) in idsByCategory(data)) editor.putStringSet(seenKey(category), ids)
        editor.putBoolean("seeded", true).apply()
    }

    private fun seenKey(category: NotifyCategory) = "seen_" + category.name

    private fun idsByCategory(data: CachedSchoolData): Map<NotifyCategory, Set<String>> {
        val messages = data.messages.filterNot { it.isLikelyHeaderRow }
        return mapOf(
            NotifyCategory.GRADES to data.grades.map { it.id }.toSet(),
            NotifyCategory.MESSAGES to messages.filter { it.folder == MessageFolder.INBOX }.map { it.id }.toSet(),
            NotifyCategory.NOTES to messages.filter { it.folder == MessageFolder.NOTES }.map { it.id }.toSet(),
            NotifyCategory.ANNOUNCEMENTS to messages.filter { it.folder == MessageFolder.ANNOUNCEMENTS }.map { it.id }.toSet(),
            NotifyCategory.HOMEWORK to data.homeworks.map { it.id }.toSet(),
            NotifyCategory.ATTENDANCE to data.attendances.map { it.id }.toSet()
        )
    }

    private fun isPolish(context: Context) = settings(context).getString("language", "") == AppLanguage.POLISH.name

    /** Compares fresh data with the seen sets, posts notifications for new items and stores the new sets. */
    fun notifyNew(context: Context, fresh: Map<NotifyCategory, Set<String>>, titles: Map<NotifyCategory, Map<String, String>>) {
        val prefs = seen(context)
        val seeded = prefs.getBoolean("seeded", false)
        val polish = isPolish(context)
        val editor = prefs.edit()
        val quiet = inQuietHours(context)
        for ((category, ids) in fresh) {
            if (quiet) continue
            val previous = prefs.getStringSet(seenKey(category), null)
            if (seeded && previous != null && isCategoryEnabled(context, category) && hasPermission(context)) {
                val added = ids - previous
                if (added.isNotEmpty()) {
                    val names = added.mapNotNull { titles[category]?.get(it) }.filter(String::isNotBlank)
                    post(context, category, added.size, names, polish)
                }
            }
            editor.putStringSet(seenKey(category), previous.orEmpty() + ids)
        }
        editor.putBoolean("seeded", true).apply()
    }

    /** What the lock screen shows instead of grades or message subjects. */
    fun publicVersion(context: Context, title: String, polish: Boolean): android.app.Notification =
        NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(if (polish) "Treść ukryta na ekranie blokady" else "Content hidden on the lock screen")
            .build()

    fun ensureChannel(context: Context, polish: Boolean) {
        if (Build.VERSION.SDK_INT < 26) return
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, if (polish) "Aktualizacje szkolne" else "School updates", NotificationManager.IMPORTANCE_DEFAULT)
        )
    }

    @android.annotation.SuppressLint("MissingPermission") // callers check hasPermission(); a SecurityException is also caught below
    private fun post(context: Context, category: NotifyCategory, count: Int, names: List<String>, polish: Boolean) {
        ensureChannel(context, polish)
        val title = if (polish) category.pl else category.en
        val text = when {
            names.isEmpty() -> if (polish) "Liczba nowych: $count" else "New items: $count"
            names.size == 1 -> names.first()
            else -> names.take(3).joinToString(", ") + if (count > 3) " +${count - 3}" else ""
        }
        val open = PendingIntent.getActivity(
            context, category.ordinal,
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setContentIntent(open)
            .setAutoCancel(true)
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
            .setPublicVersion(publicVersion(context, title, polish))
            .build()
        runCatching { NotificationManagerCompat.from(context).notify(1000 + category.ordinal, notification) }
            .onFailure { Log.w(LOG_TAG, "Notification failed: " + it.javaClass.simpleName) }
    }

    internal fun titlesFor(data: CachedSchoolData): Map<NotifyCategory, Map<String, String>> {
        val messages = data.messages.filterNot { it.isLikelyHeaderRow }
        return mapOf(
            NotifyCategory.GRADES to data.grades.associate { it.id to "${it.subject}: ${it.value}" },
            NotifyCategory.MESSAGES to messages.filter { it.folder == MessageFolder.INBOX }.associate { it.id to "${it.sender}: ${it.subject}" },
            NotifyCategory.NOTES to messages.filter { it.folder == MessageFolder.NOTES }.associate { it.id to it.subject },
            NotifyCategory.ANNOUNCEMENTS to messages.filter { it.folder == MessageFolder.ANNOUNCEMENTS }.associate { it.id to it.subject },
            NotifyCategory.HOMEWORK to data.homeworks.associate { it.id to "${it.subject} (${it.date})" },
            NotifyCategory.ATTENDANCE to data.attendances.filterNot { it.isPresence }.associate { it.id to "${it.subject}: ${it.shortType}" }
        )
    }

    internal fun freshIds(data: CachedSchoolData, only: Set<NotifyCategory>): Map<NotifyCategory, Set<String>> =
        idsByCategory(data).filterKeys { it in only }
}

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val context = applicationContext
        if (!NotificationSync.isEnabled(context)) return Result.success()
        val saved = CredentialStore(context).load() ?: return Result.success()
        return try {
            val client = LibrusClient()
            client.establishSession(saved.username, saved.password)
            var data = CachedSchoolData()
            val loaded = mutableSetOf<NotifyCategory>()
            runCatching { client.fetchGrades() }.onSuccess { data = data.copy(grades = it); loaded += NotifyCategory.GRADES }
            runCatching { client.fetchMessages() }.onSuccess {
                data = data.copy(messages = it)
                loaded += setOf(NotifyCategory.MESSAGES, NotifyCategory.NOTES, NotifyCategory.ANNOUNCEMENTS)
            }
            runCatching { client.fetchHomeworks() }.onSuccess { data = data.copy(homeworks = it); loaded += NotifyCategory.HOMEWORK }
            runCatching { client.fetchAttendances() }.onSuccess { data = data.copy(attendances = it); loaded += NotifyCategory.ATTENDANCE }
            if (loaded.isEmpty()) return Result.retry()
            NotificationSync.notifyNew(context, NotificationSync.freshIds(data, loaded), NotificationSync.titlesFor(data))
            Result.success()
        } catch (error: CancellationException) {
            throw error
        } catch (error: LibrusClientError) {
            Log.w("LibreCapNotify", "Background sync failed: " + error.kind)
            if (error.kind == LibrusErrorKind.INVALID_CREDENTIALS) Result.success() else Result.retry()
        } catch (error: Exception) {
            Log.w("LibreCapNotify", "Background sync failed: " + error.javaClass.simpleName)
            Result.retry()
        }
    }
}
