package com.pelinayceren.pilates.core.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.Calendar

class ReminderScheduler(private val context: Context) {

    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    fun applySchedule(schedule: String) {
        cancel()
        if (schedule == "Kapalı") return

        val (weekdaysOnly, hour, minute) = parseSchedule(schedule)
        val triggerAtMillis = computeNextTriggerMillis(weekdaysOnly, hour, minute)
        val intervalMillis = if (weekdaysOnly) AlarmManager.INTERVAL_DAY else AlarmManager.INTERVAL_DAY

        alarmManager.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            triggerAtMillis,
            intervalMillis,
            pendingIntent()
        )
    }

    fun cancel() {
        alarmManager.cancel(pendingIntent())
    }

    private fun pendingIntent(): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java)
        return PendingIntent.getBroadcast(
            context,
            3001,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun parseSchedule(schedule: String): Triple<Boolean, Int, Int> {
        return when (schedule) {
            "Pzt-Cum, 08:00" -> Triple(true, 8, 0)
            "Pzt-Cum, 19:30" -> Triple(true, 19, 30)
            "Her gün, 08:30" -> Triple(false, 8, 30)
            else -> Triple(false, 8, 0)
        }
    }

    private fun computeNextTriggerMillis(weekdaysOnly: Boolean, hour: Int, minute: Int): Long {
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= now.timeInMillis) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
            if (weekdaysOnly) {
                while (get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY ||
                    get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY
                ) {
                    add(Calendar.DAY_OF_YEAR, 1)
                }
            }
        }
        return target.timeInMillis
    }
}