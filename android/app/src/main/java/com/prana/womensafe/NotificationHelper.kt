package com.prana.womensafe

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat

object NotificationHelper {
    const val DEFAULT_CHANNEL_ID = "womensafe_default"
    const val SOS_CHANNEL_ID = "womensafe_sos"
    const val BACKGROUND_CHANNEL_ID = "womensafe_background"

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            // Default channel
            val defaultChannel = NotificationChannel(
                DEFAULT_CHANNEL_ID,
                "WomenSafe Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General notifications for WomenSafe app"
                enableLights(true)
                lightColor = android.graphics.Color.parseColor("#EC4899")
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 250, 250, 250)
            }

            // SOS channel
            val sosChannel = NotificationChannel(
                SOS_CHANNEL_ID,
                "SOS Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Critical SOS emergency notifications"
                enableLights(true)
                lightColor = android.graphics.Color.RED
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 250, 250, 250)
                setSound(android.provider.Settings.System.DEFAULT_NOTIFICATION_URI, null)
            }

            // Background channel
            val backgroundChannel = NotificationChannel(
                BACKGROUND_CHANNEL_ID,
                "Background Protection",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Background monitoring notifications"
                enableLights(true)
                lightColor = android.graphics.Color.parseColor("#EC4899")
                enableVibration(false)
            }

            notificationManager.createNotificationChannel(defaultChannel)
            notificationManager.createNotificationChannel(sosChannel)
            notificationManager.createNotificationChannel(backgroundChannel)
        }
    }
}