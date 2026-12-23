package com.vishu.threesixnine

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class ChatNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val extras = sbn.notification.extras
        val title = extras.getCharSequence("android.title")?.toString().orEmpty()
        val text = extras.getCharSequence("android.text")?.toString().orEmpty()
        if (text.isNotBlank()) {
            // Keep only the latest notification text in memory for this starter.
            // Do not upload or persist private messages.
            LatestMessage.title = title
            LatestMessage.text = text
            LatestMessage.packageName = sbn.packageName
        }
    }
}
