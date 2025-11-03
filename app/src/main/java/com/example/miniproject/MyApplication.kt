package com.example.miniproject

import android.app.Application
import android.util.Log
import com.example.miniproject.utils.NotificationHelper
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // create notification channel(s) used by FCM incoming call handler
        NotificationHelper.createCallChannel(this)

        // ✅ Initialize Firebase first
        FirebaseApp.initializeApp(this)

        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.d("FCM_TOKEN", "Device FCM token: $token")
            } else {
                Log.w("FCM_TOKEN", "Fetching FCM token failed", task.exception)
            }
        }
    }
}