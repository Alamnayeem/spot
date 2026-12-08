package com.gainerhunter.app

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.concurrent.atomic.AtomicInteger

object Notif {
    private val ids = AtomicInteger(100)

    fun channels(c: Context) {
        val m = c.getSystemService(NotificationManager::class.java)
        m.createNotificationChannel(NotificationChannel("alerts", "Trading alerts", NotificationManager.IMPORTANCE_HIGH))
        m.createNotificationChannel(NotificationChannel("monitor", "Background monitor", NotificationManager.IMPORTANCE_LOW))
    }

    fun open(c: Context): PendingIntent {
        val i = Intent(c, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        return PendingIntent.getActivity(c, 0, i, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    }

    fun show(c: Context, title: String, msg: String) {
        channels(c)
        val n = Notification.Builder(c, "alerts")
            .setSmallIcon(R.drawable.ic_fg).setContentTitle(title).setContentText(msg)
            .setStyle(Notification.BigTextStyle().bigText(msg))
            .setContentIntent(open(c)).setAutoCancel(true).build()
        c.getSystemService(NotificationManager::class.java).notify(ids.incrementAndGet(), n)
    }
}
