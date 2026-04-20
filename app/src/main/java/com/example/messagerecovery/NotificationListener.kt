
package com.example.messagerecovery

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotificationListener : NotificationListenerService() {

  override fun onNotificationRemoved(sbn: StatusBarNotification) {
    val extras = sbn.notification.extras
    val title = extras.getString("android.title") ?: "Unknown"

    AppDatabase.getInstance(applicationContext)
        .messageDao()
        .markAsDeleted(title)
}
}
