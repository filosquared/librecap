package com.filiplopes.librecap

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

/** One-shot reminders for homework and tests ("Remind me" in the note editor). */
object Reminders {
    private fun workName(id: String) = "reminder-$id"

    /** Returns true when a reminder was scheduled (the due date must still be ahead). */
    fun schedule(context: Context, homework: HomeworkRecord): Boolean {
        val due = runCatching { LocalDate.parse(homework.date.trim().take(10)) }.getOrNull() ?: return false
        val now = LocalDateTime.now()
        val trigger = listOf(due.minusDays(1).atTime(18, 0), due.atTime(7, 0)).firstOrNull { it.isAfter(now) } ?: return false
        val delay = Duration.between(now, trigger).toMillis().coerceAtLeast(1_000L)
        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    "id" to homework.id,
                    "title" to homework.subject,
                    "text" to listOf(homework.displayType, homework.content.ifBlank { homework.type }).filter { it.isNotBlank() }.joinToString(": "),
                    "date" to homework.date.take(10)
                )
            )
            .build()
        WorkManager.getInstance(context).enqueueUniqueWork(workName(homework.id), ExistingWorkPolicy.REPLACE, request)
        return true
    }

    fun cancel(context: Context, id: String) {
        WorkManager.getInstance(context).cancelUniqueWork(workName(id))
    }
}

class ReminderWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    @android.annotation.SuppressLint("MissingPermission") // hasPermission() is checked on the next line
    override suspend fun doWork(): Result {
        val context = applicationContext
        if (!NotificationSync.hasPermission(context)) return Result.success()
        val title = inputData.getString("title").orEmpty()
        val text = inputData.getString("text").orEmpty()
        val date = inputData.getString("date").orEmpty()
        val id = inputData.getString("id").orEmpty()
        val polish = context.getSharedPreferences("settings", Context.MODE_PRIVATE).getString("language", "") == AppLanguage.POLISH.name
        NotificationSync.ensureChannel(context, polish)
        val open = PendingIntent.getActivity(
            context, id.hashCode(),
            Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val heading = (if (polish) "Przypomnienie: " else "Reminder: ") + title
        val body = if (date.isNotBlank()) "$text ($date)" else text
        val notification = NotificationCompat.Builder(context, NotificationSync.CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(heading)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setContentIntent(open)
            .setAutoCancel(true)
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
            .setPublicVersion(NotificationSync.publicVersion(context, heading, polish))
            .build()
        runCatching { NotificationManagerCompat.from(context).notify(5000 + (id.hashCode() and 0xFFFF), notification) }
        return Result.success()
    }
}
