package com.example.stationeryshop.utils

import android.content.Context

class PrefManager(context: Context) {

    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(
        firstName: String,
        lastName: String,
        birthDate: String,
        email: String,
        login: String,
        password: String
    ) {
        prefs.edit().apply {
            putString("firstName", firstName)
            putString("lastName", lastName)
            putString("birthDate", birthDate)
            putString("email", email)
            putString("login", login)
            putString("password", password)
            apply()
        }
    }

    fun getLogin(): String? = prefs.getString("login", null)

    fun getPassword(): String? = prefs.getString("password", null)

    fun setAuthorized(value: Boolean) {
        prefs.edit().putBoolean("isAuthorized", value).apply()
    }

    fun isAuthorized(): Boolean {
        return prefs.getBoolean("isAuthorized", false)
    }
}