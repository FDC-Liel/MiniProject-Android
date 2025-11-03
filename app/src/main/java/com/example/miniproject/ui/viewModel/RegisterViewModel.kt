package com.example.miniproject.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.miniproject.data.repository.RegistrationManager

class RegisterViewModel(
    private val registrationManager: RegistrationManager
) : ViewModel() {

    private val _registrationResult = MutableLiveData<String>()
    val registrationResult: LiveData<String> get() = _registrationResult

    fun registerUser(
        firstName: String,
        lastName: String,
        age: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        val result = registrationManager.registerUser(
            firstName, lastName, age, email, password, confirmPassword
        )
        _registrationResult.value = result
    }
}