package com.example.miniproject.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.miniproject.data.model.User
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit
import com.example.miniproject.utils.Constants


class RegistrationManager(context: Context) {
    private val sharedPrefs: SharedPreferences =
        context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()


    fun registerUser(
        firstName: String,
        lastName: String,
        age: String,
        email: String,
        password: String,
        confirmPassword: String
    ): String {
        // Validation
        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() ||
            email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()
        ) {
            return "Please fill all fields"
        }

        if (password != confirmPassword) {
            return "Passwords do not match"
        }

        val json = sharedPrefs.getString("users", "[]")
        val type = object : TypeToken<MutableList<User>>() {}.type
        val users = gson.fromJson<MutableList<User>>(json, type)

        if (users.any { it.email == email }) {
            return "Email already registered"
        }

        val newUser = User(firstName, lastName, age.toInt(), email, password)
        users.add(newUser)
        sharedPrefs.edit {
            putString("users", gson.toJson(users))
        }

        return "Registration successful"
    }
}