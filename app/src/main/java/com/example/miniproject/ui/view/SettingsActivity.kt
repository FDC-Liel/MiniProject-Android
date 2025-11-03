package com.example.miniproject.ui.view

import android.os.Bundle
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import android.widget.*
import com.example.miniproject.R

class SettingsActivity : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.settings_activity)

        prefs = getSharedPreferences("user_settings", MODE_PRIVATE)

        val switchTheme = findViewById<Switch>(R.id.switchTheme)
        val switchNotifications = findViewById<Switch>(R.id.switchNotifications)
        val spinnerLanguage = findViewById<Spinner>(R.id.spinnerLanguage)
        val etDisplayName = findViewById<EditText>(R.id.etDisplayName)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Load saved settings
        switchTheme.isChecked = prefs.getBoolean("dark_mode", false)
        switchNotifications.isChecked = prefs.getBoolean("notifications", true)
        etDisplayName.setText(prefs.getString("display_name", ""))

        val languages = arrayOf("English", "Japanese", "Spanish")
        spinnerLanguage.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, languages)
        spinnerLanguage.setSelection(prefs.getInt("language_index", 0))

        // Apply changes immediately
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("dark_mode", isChecked).apply()
            val mode = if (isChecked) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            AppCompatDelegate.setDefaultNightMode(mode)
        }

        btnSave.setOnClickListener {
            prefs.edit().apply {
                putBoolean("notifications", switchNotifications.isChecked)
                putInt("language_index", spinnerLanguage.selectedItemPosition)
                putString("display_name", etDisplayName.text.toString())
                apply()
            }
            Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show()
        }
    }
}