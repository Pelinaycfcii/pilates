package com.pelinayceren.pilates.core.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object PilatesReminderNotifications {
    const val CHANNEL_ID = "pilates_reminders"

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (manager.getNotificationChannel(CHANNEL_ID) != null) return

        val channel = NotificationChannel(
            CHANNEL_ID,
            "Pilates Hatırlatıcıları",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Seçtiğin gün ve saatlerde antrenman hatırlatıcıları gönderir."
            enableVibration(true)
        }

        manager.createNotificationChannel(channel)
    }
}