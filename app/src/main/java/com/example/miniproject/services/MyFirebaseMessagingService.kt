package com.example.miniproject.services

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.miniproject.R
import com.example.miniproject.ui.view.MainActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        Log.d("FCM_MESSAGE", "Message received from: ${remoteMessage.from}")

        remoteMessage.notification?.let {
            val title = it.title ?: "No Title"
            val body = it.body ?: "No Body"
            Log.d("FCM_MESSAGE", "Title: $title")
            Log.d("FCM_MESSAGE", "Body: $body")

            showNotification(title, body)
        }
    }

    override fun onNewToken(token: String) {
        Log.d("FCM_TOKEN", "Refreshed token: $token")
        // TODO: Optionally send this new token to your app server if needed
    }

    companion object {
        private var notificationIdCounter = 0
    }

    private fun showNotification(title: String, message: String) {
        val channelId = "fcm_default_channel"

        // Intent to open MainActivity when notification is tapped
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            putExtra("open_camera", true) // ✅ pass this flag
        }

        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )

        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.fairytail)
            .setContentTitle(title)
            .setContentText(message)
            .setAutoCancel(true)
            .setSound(soundUri)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        val id = notificationIdCounter++
        // ✅ Add log to see the generated notification ID
        Log.d("FCM_MESSAGE", "Showing notification with ID: $id")

        // ✅ Use the unique 'id' from the counter, not the timestamp
        notificationManager.notify(id, notificationBuilder.build())
    }
}