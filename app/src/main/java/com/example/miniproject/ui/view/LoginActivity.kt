package com.example.miniproject.ui.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.*
import com.example.miniproject.databinding.ActivityLoginBinding
import com.example.miniproject.data.repository.LoginManager
import com.example.miniproject.ui.viewModel.LoginViewModel
import com.example.miniproject.ui.viewModel.LoginViewModelFactory
import androidx.lifecycle.ViewModelProvider

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // setContentView(R.layout.activity_login)

        val loginManager = LoginManager(this)

        // Auto-redirect if already logged in
        if (loginManager.isLoggedIn()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Initialize ViewModel using factory
        val factory = LoginViewModelFactory(loginManager)
        viewModel = ViewModelProvider(this, factory)[LoginViewModel::class.java]

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            viewModel.login(email, password)
        }

        // ✅ Observe LiveData for result
        viewModel.loginResult.observe(this) { result ->
            Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            if (result == "Login successful") {
                viewModel.saveSession(binding.etEmail.text.toString())
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        binding.btnGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}