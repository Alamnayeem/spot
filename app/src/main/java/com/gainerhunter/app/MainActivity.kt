package com.gainerhunter.app

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import android.view.ViewGroup

class MainActivity : Activity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }
        startForegroundService(Intent(this, MonitorService::class.java))
        val prefs = getSharedPreferences("gh", MODE_PRIVATE)
        val pm = getSystemService(POWER_SERVICE) as PowerManager
        if (!prefs.getBoolean("asked", false) && !pm.isIgnoringBatteryOptimizations(packageName)) {
            prefs.edit().putBoolean("asked", true).apply()
            try {
                startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:$packageName")))
            } catch (e: Exception) { }
        }
        val w = Engine.get(this)
        (w.parent as? ViewGroup)?.removeView(w)
        Engine.wrap?.baseContext = this
        Engine.act = this
        setContentView(w)
    }

    override fun onDestroy() {
        Engine.web?.let { (it.parent as? ViewGroup)?.removeView(it) }
        Engine.wrap?.baseContext = applicationContext
        Engine.act = null
        super.onDestroy()
    }

    @Deprecated("Keep the app running in the background")
    override fun onBackPressed() { moveTaskToBack(true) }
}
