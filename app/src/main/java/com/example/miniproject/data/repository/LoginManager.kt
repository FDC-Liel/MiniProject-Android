package com.example.miniproject.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.miniproject.utils.Constants
import com.example.miniproject.data.model.User
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class LoginManager(context: Context) {
    private val sharedPrefs: SharedPreferences =
        context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    fun login(email: String, password: String): String {
        if (email.isEmpty() || password.isEmpty()) {
            return "Please fill all fields"
        }

        val json = sharedPrefs.getString("users", "[]")
        val type = object : TypeToken<List<User>>() {}.type
        val users: List<User> = gson.fromJson(json, type)

        val user = users.find { it.email == email }

        return when {
            user == null -> "Email not found"
            user.password != password -> "Incorrect password"
            else -> "Login successful"
        }
    }

    fun saveSession(email: String) {
        sharedPrefs.edit {
            putString("logged_in_user", email).apply()
        }
    }

    fun isLoggedIn(): Boolean = sharedPrefs.contains("logged_in_user")

    fun logout() {
        sharedPrefs.edit {
            remove("logged_in_user").apply()
        }
    }

    fun getLoggedInUser(): String? = sharedPrefs.getString("logged_in_user", null)
    fun getSessionEmail(): String? = sharedPrefs.getString("user_email", null)
    fun getUserPassword(): String? = sharedPrefs.getString("user_password", null)

}