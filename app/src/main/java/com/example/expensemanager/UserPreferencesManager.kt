package com.example.expensemanager

import android.content.Context
import android.content.SharedPreferences

object UserPreferencesManager {
    private const val PREFS_NAME = "user_preferences"
    private const val KEY_FULL_NAME = "full_name"
    private const val KEY_DISPLAY_NAME = "display_name"
    private const val KEY_EMAIL = "email"
    private const val KEY_PHONE = "phone"
    private const val KEY_ADDRESS = "address"
    private const val KEY_LANGUAGE = "language"

    private lateinit var sharedPreferences: SharedPreferences

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun saveUserData(
        fullName: String,
        displayName: String,
        email: String,
        phone: String,
        address: String,
        language: String
    ) {
        sharedPreferences.edit().apply {
            putString(KEY_FULL_NAME, fullName)
            putString(KEY_DISPLAY_NAME, displayName)
            putString(KEY_EMAIL, email)
            putString(KEY_PHONE, phone)
            putString(KEY_ADDRESS, address)
            putString(KEY_LANGUAGE, language)
            apply()
        }
    }

    fun getFullName(): String = sharedPreferences.getString(KEY_FULL_NAME, "Alex Rivera") ?: "Alex Rivera"
    fun getDisplayName(): String = sharedPreferences.getString(KEY_DISPLAY_NAME, "AlexR") ?: "AlexR"
    fun getEmail(): String = sharedPreferences.getString(KEY_EMAIL, "alex.rivera@example.com") ?: "alex.rivera@example.com"
    fun getPhone(): String = sharedPreferences.getString(KEY_PHONE, "+1 234 567 8901") ?: "+1 234 567 8901"
    fun getAddress(): String = sharedPreferences.getString(KEY_ADDRESS, "123 Finance Blvd, San Francisco, CA") ?: "123 Finance Blvd, San Francisco, CA"
    fun getLanguage(): String = sharedPreferences.getString(KEY_LANGUAGE, "English (US)") ?: "English (US)"
}

