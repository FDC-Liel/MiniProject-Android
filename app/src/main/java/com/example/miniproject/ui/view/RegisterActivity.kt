package com.example.miniproject.ui.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.*
import com.example.miniproject.databinding.ActivityRegisterBinding
import com.example.miniproject.data.repository.RegistrationManager
import com.example.miniproject.ui.viewModel.RegisterViewModel
import com.example.miniproject.ui.viewModel.RegisterViewModelFactory
import androidx.lifecycle.ViewModelProvider

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var viewModel: RegisterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // setContentView(R.layout.activity_register)

        // ✅ Initialize factory + viewModel
        val registrationManager = RegistrationManager(this)
        val factory = RegisterViewModelFactory(registrationManager)
        viewModel = ViewModelProvider(this, factory)[RegisterViewModel::class.java]

        // ✅ Inflate and set content view
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Now directly access views via binding
        // ✅ Now safely use viewModel
        binding.btnRegister.setOnClickListener {
            viewModel.registerUser(
                binding.etFirstName.text.toString(),
                binding.etLastName.text.toString(),
                binding.etAge.text.toString(),
                binding.etEmail.text.toString(),
                binding.etPassword.text.toString(),
                binding.etConfirmPassword.text.toString()
            )
        }

        viewModel.registrationResult.observe(this) { result ->
            Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            if (result == "Registration successful") {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
    }
}