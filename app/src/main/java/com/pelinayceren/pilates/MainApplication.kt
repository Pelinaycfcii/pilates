package com.pelinayceren.pilates

import android.app.Application
import com.pelinayceren.pilates.core.notifications.PilatesReminderNotifications
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MainApplication : Application(){
    class MainApplication : Application() {
        override fun onCreate() {
            super.onCreate()
            PilatesReminderNotifications.ensureChannel(this)
        }
    }

}