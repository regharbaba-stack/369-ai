package com.vishu.threesixnine

import android.app.Service
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class FloatingBubbleService : Service() {
    private var windowManager: WindowManager? = null
    private var view: LinearLayout? = null

    override fun onStartCommand(intent: android.content.Intent?, flags: Int, startId: Int): Int {
        if (view != null) return START_STICKY
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            setBackgroundColor(0xFF282044.toInt())
        }
        panel.addView(Button(this).apply {
            text = "369 ✦"
            setOnClickListener { showSuggestions(panel) }
        })
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.END or Gravity.CENTER_VERTICAL }
        windowManager?.addView(panel, params)
        view = panel
        return START_STICKY
    }

    private fun showSuggestions(panel: LinearLayout) {
        panel.removeAllViews()
        panel.addView(TextView(this).apply {
            text = "Message: ${LatestMessage.text.ifBlank { "No chat notification found yet." }}"
            setTextColor(0xFFFFFFFF.toInt())
        })
        val suggestions = listOf(
            "Haan, bilkul! 😊",
            "Achha, phir batao? 😎",
            "Haha, sahi kaha! 😂"
        )
        suggestions.forEach { reply ->
            panel.addView(Button(this).apply {
                text = reply
                setOnClickListener {
                    val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("369 AI reply", reply))
                    text = "Copied ✓"
                }
            })
        }
        panel.addView(Button(this).apply {
            text = "Close"
            setOnClickListener {
                windowManager?.removeView(panel)
                view = null
                stopSelf()
            }
        })
    }

    override fun onDestroy() {
        view?.let { windowManager?.removeView(it) }
        view = null
        super.onDestroy()
    }
    override fun onBind(intent: android.content.Intent?): IBinder? = null
}
