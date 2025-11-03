package com.example.miniproject.data.network

import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.miniproject.R
import com.example.miniproject.ui.view.CallActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import android.Manifest

class FCMService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        val type = remoteMessage.data["type"]

        if (type == "incoming_call") {
            val callerName = remoteMessage.data["callerName"] ?: "Student"
            val roomId = remoteMessage.data["roomId"] ?: "UnknownRoom"

            val intent = Intent(this, CallActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra("room_id", roomId)
            }

            val pendingIntent = PendingIntent.getActivity(
                this, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(this, "calls")
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setContentTitle("Incoming Lesson Call")
                .setContentText("$callerName is calling you")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_CALL)
                .setFullScreenIntent(pendingIntent, true)
                .setAutoCancel(true)
                .build()

            // ✅ CHECK FOR PERMISSION BEFORE NOTIFYING
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED            ) {
                NotificationManagerCompat.from(this).notify(1001, notification)
            } else {
                // Optional: Log an error or handle the case where permission is not granted.
                // On a real device, without this permission, the call notification will never show.
                // You should request this permission from the user when they first log in.
            }
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // This method is called whenever a new token is generated.
        // TODO: Send this new token to your server to keep it updated.
        Log.d("FCM_TOKEN", "New FCM Token: $token")
        // Example: sendTokenToServer(token)
    }
}