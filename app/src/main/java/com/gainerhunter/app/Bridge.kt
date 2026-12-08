package com.gainerhunter.app

import android.content.Context
import android.webkit.JavascriptInterface

class Bridge(private val c: Context) {
    @JavascriptInterface fun notify(title: String, msg: String) { Notif.show(c, title, msg) }
    @JavascriptInterface fun test() { Notif.show(c, "Gainer Hunter", "Test alert: notifications work!") }
}
