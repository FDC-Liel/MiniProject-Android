package com.example.miniproject.ui.view

import android.Manifest // ❗️ IMPORT: For accessing permission constants
import android.content.Intent
import android.content.pm.PackageManager // ❗️ IMPORT: For checking permission status
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.example.miniproject.R
import com.example.miniproject.databinding.ActivityTeacherDetailBinding
import com.example.miniproject.utils.loadUrl

class TeacherDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTeacherDetailBinding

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
//            askForCallPermissionsAndStart()
        }

        binding.btnBooked.setOnClickListener {
            // e.g. navigate to booked lesson screen later
        }
    }

//    private val requestPermissionsLauncher =
//        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { perms ->
//            val granted = perms[Manifest.permission.CAMERA] == true &&
//                    perms[Manifest.permission.RECORD_AUDIO] == true
//            if (granted) startVideoCallFlow()
//            else {
//                // show rationale or toast
//                Toast.makeText(this, "Camera & microphone required for video call", Toast.LENGTH_SHORT).show()
//            }
//        }
//
//    private fun askForCallPermissionsAndStart() {
//        val needed = mutableListOf<String>()
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED)
//            needed.add(Manifest.permission.CAMERA)
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
//            needed.add(Manifest.permission.RECORD_AUDIO)
//
//        if (needed.isEmpty()) startVideoCallFlow()
//        else requestPermissionsLauncher.launch(needed.toTypedArray())
//    }

    private fun askForCallPermissionsAndStart() {
        val intent = Intent(this, CallActivity::class.java)
        startActivity(intent)
    }
}