package com.gainerhunter.app

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.PowerManager

class MonitorService : Service() {
    private var wl: PowerManager.WakeLock? = null

    override fun onBind(i: Intent?): IBinder? = null

    override fun onStartCommand(i: Intent?, flags: Int, startId: Int): Int {
        Notif.channels(this)
        val n = Notification.Builder(this, "monitor")
            .setSmallIcon(R.drawable.ic_fg).setContentTitle("Gainer Hunter is monitoring")
            .setContentText("Watching Binance in the background")
            .setContentIntent(Notif.open(this)).setOngoing(true).build()
        if (Build.VERSION.SDK_INT >= 29) startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC) else startForeground(1, n)
        Engine.get(this)
        if (wl == null) {
            wl = (getSystemService(POWER_SERVICE) as PowerManager).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "gainerhunter:monitor")
            wl?.acquire()
        }
        return START_STICKY
    }

    override fun onDestroy() {
        wl?.release()
        super.onDestroy()
    }
}
