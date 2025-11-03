package com.example.miniproject.ui.view

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationManagerCompat
import androidx.fragment.app.Fragment
import com.example.miniproject.R
import com.example.miniproject.databinding.ActivityMainBinding
import com.example.miniproject.ui.view.fragments.TeacherListFragment
import com.example.miniproject.ui.view.fragments.ProfileFragment
import androidx.appcompat.app.AlertDialog
import androidx.core.content.edit
import android.Manifest


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        requestPostNotificationPermission()
        checkNotificationPermission(this)

        // Check if notification was tapped
        if (intent.getBooleanExtra("open_camera", false)) {
//            checkCameraAndMicPermissions()
        }

        loadFragment(TeacherListFragment())

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(TeacherListFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun requestPostNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
            }
        }
    }

    // with AlertDialog
    fun checkNotificationPermission(context: Context) {
        val prefs: SharedPreferences = context.getSharedPreferences("app_prefs", MODE_PRIVATE)
        val alreadyPrompted = prefs.getBoolean("notification_prompt_shown", false)

        val areEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled()

        if (areEnabled) {
            // User re-enabled notifications, so reset the flag
            prefs.edit {
                putBoolean("notification_prompt_shown", false).apply()
            }
            return
        }

        if (!areEnabled && !alreadyPrompted) {
            AlertDialog.Builder(context)
                .setTitle("Notifications Disabled")
                .setMessage("Please enable notifications in settings to receive call and message alerts.")
                .setPositiveButton("Go to Settings") { _, _ ->
                    val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                        .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                    context.startActivity(intent)

                    prefs.edit {
                        putBoolean("notification_prompt_shown", true).apply()
                    }
                }
                .setNegativeButton("Later") { dialog, _ ->
                    dialog.dismiss()
                    Toast.makeText(context, "Notifications remain disabled", Toast.LENGTH_SHORT).show()
                    prefs.edit {
                        putBoolean("notification_prompt_shown", true).apply()
                    }
                }
                .setCancelable(false)
                .show()
        }
    }



//    private fun checkCameraAndMicPermissions() {
//        val neededPermissions = mutableListOf<String>()
//
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
//            != PackageManager.PERMISSION_GRANTED
//        ) {
//            neededPermissions.add(Manifest.permission.CAMERA)
//        }
//
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
//            != PackageManager.PERMISSION_GRANTED
//        ) {
//            neededPermissions.add(Manifest.permission.RECORD_AUDIO)
//        }
//
//        if (neededPermissions.isNotEmpty()) {
//            // Show rationale dialog before requesting
//            AlertDialog.Builder(this)
//                .setTitle("Permissions Required")
//                .setMessage("Camera and microphone access are required to use this feature.")
//                .setPositiveButton("Allow") { _, _ ->
//                    ActivityCompat.requestPermissions(
//                        this,
//                        neededPermissions.toTypedArray(),
//                        2001
//                    )
//                }
//                .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
//                .show()
//        } else {
//            // Permissions already granted
//            openCamera()
//        }
//    }
//    private fun openCamera() {
//        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
//        if (cameraIntent.resolveActivity(packageManager) != null) {
//            startActivity(cameraIntent)
//        } else {
//            Toast.makeText(this, "No camera app found.", Toast.LENGTH_SHORT).show()
//        }
//    }

    // auto-detects when notifications are disabled and instantly jump to the application settings
//    private fun checkNotificationPermission() {
//        val areEnabled = NotificationManagerCompat.from(this).areNotificationsEnabled()
//        if (!areEnabled) {
//            Toast.makeText(this, "Please enable notifications in Settings", Toast.LENGTH_LONG).show()
//
//            val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
//                putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
//            }
//            startActivity(intent)
//        }
//    }
}