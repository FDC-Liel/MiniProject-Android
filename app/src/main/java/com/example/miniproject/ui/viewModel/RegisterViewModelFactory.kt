package com.example.miniproject.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.miniproject.data.repository.RegistrationManager

class RegisterViewModelFactory(
    private val registrationManager: RegistrationManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegisterViewModel(registrationManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}