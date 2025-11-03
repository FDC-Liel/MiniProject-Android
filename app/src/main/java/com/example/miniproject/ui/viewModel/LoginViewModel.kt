package com.example.miniproject.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.miniproject.data.repository.LoginManager

class LoginViewModel(
    private val loginManager: LoginManager
) : ViewModel() {

    private val _loginResult = MutableLiveData<String>()
    val loginResult: LiveData<String> get() = _loginResult

    fun login(email: String, password: String) {
        val result = loginManager.login(email, password)
        _loginResult.value = result
    }

    fun saveSession(email: String) {
        loginManager.saveSession(email)
    }

    fun logout() {
        loginManager.logout()
    }

    fun isLoggedIn(): Boolean {
        return loginManager.isLoggedIn()
    }

}