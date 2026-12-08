package com.gainerhunter.app

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.MutableContextWrapper
import android.webkit.JsPromptResult
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText

// One WebView that lives as long as the app process (kept alive by MonitorService).
object Engine {
    var web: WebView? = null
    var wrap: MutableContextWrapper? = null
    var act: Activity? = null

    @SuppressLint("SetJavaScriptEnabled")
    fun get(c: Context): WebView {
        web?.let { return it }
        val app = c.applicationContext
        val ctx = MutableContextWrapper(app)
        wrap = ctx
        val w = WebView(ctx)
        w.settings.javaScriptEnabled = true
        w.settings.domStorageEnabled = true
        w.settings.mediaPlaybackRequiresUserGesture = false
        w.addJavascriptInterface(Bridge(app), "AndroidBridge")
        w.webViewClient = WebViewClient()
        w.webChromeClient = object : WebChromeClient() {
            override fun onJsPrompt(v: WebView?, url: String?, msg: String?, def: String?, r: JsPromptResult?): Boolean {
                val a = act
                if (a == null) { r?.cancel(); return true }
                val e = EditText(a)
                e.setText(def ?: "")
                AlertDialog.Builder(a).setMessage(msg).setView(e)
                    .setPositiveButton("OK") { _, _ -> r?.confirm(e.text.toString()) }
                    .setNegativeButton("Cancel") { _, _ -> r?.cancel() }
                    .setOnCancelListener { r?.cancel() }.show()
                return true
            }
        }
        w.loadUrl("file:///android_asset/index.html")
        web = w
        return w
    }
}
