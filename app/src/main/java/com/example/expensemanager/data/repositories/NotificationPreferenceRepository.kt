package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.NotificationPreference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for Notification Preferences database operations.
 * Handles all notification preference-related CRUD operations using Supabase REST API.
 */
class NotificationPreferenceRepository {

    /**
     * Fetches notification preferences for a user.
     */
    suspend fun getNotificationPreferences(userId: String): Result<NotificationPreference?> =
        withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.NOTIFICATIONS}?user_id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.success(null)
            val preferences = SupabaseClientManager.json.decodeFromString<List<NotificationPreference>>(response)
            Result.success(preferences.firstOrNull())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Creates or initializes notification preferences for a user.
     */
    suspend fun createNotificationPreferences(preferences: NotificationPreference): Result<NotificationPreference> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(preferences)
            val endpoint = "/${SupabaseConfig.Tables.NOTIFICATIONS}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val prefs = SupabaseClientManager.json.decodeFromString<List<NotificationPreference>>(response)
            if (prefs.isNotEmpty()) {
                Result.success(prefs[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates notification preferences for a user.
     */
    suspend fun updateNotificationPreferences(
        userId: String,
        preferences: NotificationPreference
    ): Result<NotificationPreference> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(preferences)
            val endpoint = "/${SupabaseConfig.Tables.NOTIFICATIONS}?user_id=eq.$userId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val prefs = SupabaseClientManager.json.decodeFromString<List<NotificationPreference>>(response)
            if (prefs.isNotEmpty()) {
                Result.success(prefs[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Resets notification preferences to defaults for a user.
     */
    suspend fun resetNotificationPreferences(userId: String): Result<Unit> =
        withContext(Dispatchers.IO) {
        try {
            val defaultPreferences = NotificationPreference(
                user_id = userId,
                push_notifications_enabled = true,
                email_notifications_enabled = true,
                high_amount_alerts = true,
                unusual_activity_alerts = true,
                budget_75_percent_alert = true,
                budget_100_percent_alert = true,
                bill_due_reminders = true,
                weekly_summary = false,
                monthly_summary = true
            )
            updateNotificationPreferences(userId, defaultPreferences)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

