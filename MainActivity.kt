package com.vishu.threesixnine

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 36)
        }
        layout.addView(TextView(this).apply {
            text = "369 AI\nRead First. Reply Smart."
            textSize = 26f
        })
        layout.addView(TextView(this).apply {
            text = "\nV1 starter: notification-based message preview + floating bubble.\n\nNote: Android only exposes message text that another app includes in its notifications."
            textSize = 16f
        })
        layout.addView(Button(this).apply {
            text = "1. Enable notification access"
            setOnClickListener {
                startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
            }
        })
        layout.addView(Button(this).apply {
            text = "2. Allow display over other apps"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")))
                } else {
                    startService(Intent(this@MainActivity, FloatingBubbleService::class.java))
                }
            }
        })
        layout.addView(Button(this).apply {
            text = "3. Start 369 bubble"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(Intent(this@MainActivity, FloatingBubbleService::class.java))
                }
            }
        })
        setContentView(layout)
    }
}
