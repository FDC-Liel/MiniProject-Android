package com.example.miniproject.utils

object Constants {
    // SharedPreferences file name
    const val PREFS_NAME = "user_prefs"

    // Keys for SharedPreferences
    const val KEY_USERS = "users"
    const val KEY_LOGGED_IN_USER = "logged_in_user"

    // API Base URL (if you add networking later)
    const val BASE_URL = "https://english-ds1.fdc-inc.com"
    const val BASE_URL2 = "https://english-dev1.fdc-inc.com"

    // Intent Extras
    const val EXTRA_USER_EMAIL = "extra_user_email"
    const val EXTRA_USER_NAME = "extra_user_name"

    // Validation
    const val MIN_PASSWORD_LENGTH = 8
}