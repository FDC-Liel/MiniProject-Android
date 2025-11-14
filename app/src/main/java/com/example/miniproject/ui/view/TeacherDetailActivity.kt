package com.example.miniproject.ui.view

import android.Manifest // ❗️ IMPORT: For accessing permission constants
import android.content.Intent
import android.content.pm.PackageManager // ❗️ IMPORT: For checking permission status
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityOptionsCompat
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.example.miniproject.R
import com.example.miniproject.databinding.ActivityTeacherDetailBinding
import com.example.miniproject.utils.loadUrl

class TeacherDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTeacherDetailBinding

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val cameraGranted = permissions[Manifest.permission.CAMERA] ?: false
            val audioGranted = permissions[Manifest.permission.RECORD_AUDIO] ?: false

            if (cameraGranted && audioGranted) {
                openVideoCallActivity()
            } else {
                Toast.makeText(this, "Camera and microphone permissions are required.", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTeacherDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🧩 Get data from intent
        val name = intent.getStringExtra("teacher_name")
        val countryName = intent.getStringExtra("teacher_country_name")
        val rating = intent.getStringExtra("teacher_rating")
        val kidRating = intent.getStringExtra("kid_rating")
        val favoriteCount = intent.getStringExtra("favorite_count")
        val lessons = intent.getStringExtra("teacher_lessons")
        val teacherImageUrl = intent.getStringExtra("teacher_image")
        val flagImageUrl = intent.getStringExtra("teacher_country_flag")
        val age = intent.getStringExtra("teacher_age")
        val message = intent.getStringExtra("teacher_message")

        // 🖼️ Load images
        Glide.with(this)
            .load(teacherImageUrl)
            .placeholder(R.drawable.fairytail)
            .into(binding.imgTeacher)

        binding.imgSmallProfile.loadUrl(teacherImageUrl, R.drawable.fairytail)
        binding.imgFlag.loadUrl(flagImageUrl, R.drawable.fairytail_flag)

        // 🧠 Texts
        binding.tvTeacherName.text = name
        binding.tvTeacherCountry.text = countryName
        binding.tvTeacherRating.text = rating
        binding.tvTeacherKidRating.text = kidRating
        binding.tvTeacherLessons.text = lessons
        binding.tvTeacherFavoritesCount.text = favoriteCount
        binding.tvTeacherAge.text = getString(R.string.teacher_age_format, age)
//        binding.tvTeacherMessage.text = message

        // 🔙 Back button
        binding.btnBack.setOnClickListener { finish() }

        // 🟣 Buttons
        binding.btnProceed.setOnClickListener {
            checkPermissionsAndProceed()
        }

        binding.btnBooked.setOnClickListener {
            // e.g. navigate to booked lesson screen later
        }
    }

    private fun checkPermissionsAndProceed() {
        val cameraGranted = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        val audioGranted = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED

        if (cameraGranted && audioGranted) {
            openVideoCallActivity()
        } else {
            permissionLauncher.launch(arrayOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO))
        }
    }

    private fun openVideoCallActivity() {
        val intent = Intent(this, VideoCallActivity::class.java)

        // Optionally pass the teacher name to display inside VideoCallActivity
        val teacherName = binding.tvTeacherName.text.toString()
        val roomNameForCall = "lesson_with_${teacherName.replace(" ", "_")}"

        // Pass both the teacher's display name and the room name
        intent.putExtra("teacherName", teacherName)
        intent.putExtra("roomName", roomNameForCall)

        val options = ActivityOptionsCompat.makeCustomAnimation(
            this,
            android.R.anim.fade_in, // The animation for the new activity entering
            android.R.anim.fade_out  // The animation for the old activity exiting
        )
        startActivity(intent, options.toBundle())
    }
}