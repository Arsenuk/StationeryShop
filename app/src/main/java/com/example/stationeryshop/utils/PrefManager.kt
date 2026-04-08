package com.example.stationeryshop.utils

import android.content.Context
import com.example.stationeryshop.data.User

class PrefManager(context: Context) {

    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(user: User) {
        prefs.edit().apply {
            putString("firstName", user.firstName)
            putString("lastName", user.lastName)
            putString("birthDate", user.birthDate)
            putString("email", user.email)
            putString("login", user.login)
            putString("password", user.password)
            apply()
        }
    }

    fun getUser(): User {
        return User(
            firstName = prefs.getString("firstName", "") ?: "",
            lastName = prefs.getString("lastName", "") ?: "",
            birthDate = prefs.getString("birthDate", "") ?: "",
            email = prefs.getString("email", "") ?: "",
            login = prefs.getString("login", "") ?: "",
            password = prefs.getString("password", "") ?: ""
        )
    }

    fun getLogin(): String? = prefs.getString("login", null)

    fun getPassword(): String? = prefs.getString("password", null)

    fun getFirstName(): String? = prefs.getString("firstName", "Ім'я")

    fun getLastName(): String? = prefs.getString("lastName", "Прізвище")

    fun getEmail(): String? = prefs.getString("email", "email@example.com")

    fun getBirthDate(): String? = prefs.getString("birthDate", "01.01.2000")

    fun getPhoto(): String? = prefs.getString("photo", null)
    fun setAuthorized(value: Boolean) {
        prefs.edit().putBoolean("isAuthorized", value).apply()
    }

    fun isAuthorized(): Boolean {
        return prefs.getBoolean("isAuthorized", false)
    }

    fun saveBirthDate(value: String) {
        prefs.edit().putString("birthDate", value).apply()
    }

    fun saveFirstName(value: String) {
        prefs.edit().putString("firstName", value).apply()
    }

    fun saveLastName(value: String) {
        prefs.edit().putString("lastName", value).apply()
    }

    fun saveEmail(value: String) {
        prefs.edit().putString("email", value).apply()
    }

    fun savePhoto(value: String) {
        prefs.edit().putString("photo", value).apply()
    }
}