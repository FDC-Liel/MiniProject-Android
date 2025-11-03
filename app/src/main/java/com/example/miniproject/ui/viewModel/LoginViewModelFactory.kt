package com.example.miniproject.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.miniproject.data.repository.LoginManager

class LoginViewModelFactory(
    private val loginManager: LoginManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(loginManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}