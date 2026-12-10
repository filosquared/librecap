package com.filiplopes.librecap

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale

/** Home-screen widget: remaining lessons today and the lucky number, read from the local cache. */
class PlanWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { manager.updateAppWidget(it, build(context)) }
    }

    companion object {
        fun refresh(context: Context) {
            runCatching {
                val manager = AppWidgetManager.getInstance(context)
                val ids = manager.getAppWidgetIds(ComponentName(context, PlanWidget::class.java))
                if (ids.isNotEmpty()) ids.forEach { manager.updateAppWidget(it, build(context)) }
            }
        }

        private fun build(context: Context): RemoteViews {
            val polish = context.getSharedPreferences("settings", Context.MODE_PRIVATE).getString("language", "") == AppLanguage.POLISH.name
            fun t(en: String, pl: String) = if (polish) pl else en
            val views = RemoteViews(context.packageName, R.layout.widget_plan)
            val data = LocalStore(context).load()
            val today = LocalDate.now()
            val weekKey = today.with(DayOfWeek.MONDAY).toString()
            val timetable = data.timetableWeeks[weekKey] ?: data.timetable?.takeIf { it.weekStart == weekKey }
            val dayKey = today.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
            val now = LocalTime.now().let { it.hour * 60 + it.minute }
            val lessons = timetable?.days?.get(dayKey).orEmpty()
                .filter { it.endMinutes()?.let { end -> end > now } ?: true }
                .take(7)
            views.setTextViewText(R.id.widget_title, t("Today's lessons", "Dzisiejsze lekcje"))
            val body = when {
                data.profile == null -> t("Open LibreCap and sign in.", "Otwórz LibreCap i zaloguj się.")
                timetable == null -> t("No timetable yet. Sync in the app.", "Brak planu. Zsynchronizuj w aplikacji.")
                lessons.isEmpty() -> t("No remaining lessons today.", "Brak kolejnych lekcji dzisiaj.")
                else -> lessons.joinToString("\n") { lesson ->
                    val status = when {
                        lesson.isCancelled -> t(" (cancelled)", " (odwołane)")
                        lesson.isSubstitution -> t(" (substitution)", " (zastępstwo)")
                        else -> ""
                    }
                    val room = lesson.classroom.takeIf { it.isNotBlank() }?.let { " · $it" }.orEmpty()
                    "${lesson.hourFrom.take(5)}  ${lesson.subject}$room$status"
                }
            }
            views.setTextViewText(R.id.widget_body, body)
            views.setTextViewText(
                R.id.widget_footer,
                data.luckyNumber?.let { t("Lucky number: $it", "Szczęśliwy numerek: $it") }.orEmpty()
            )
            val open = PendingIntent.getActivity(
                context, 0,
                Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
            views.setOnClickPendingIntent(R.id.widget_root, open)
            return views
        }
    }
}
