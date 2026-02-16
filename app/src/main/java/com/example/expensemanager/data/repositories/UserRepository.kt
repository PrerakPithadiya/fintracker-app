package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for User profile database operations.
 * Handles all user-related CRUD operations using Supabase REST API.
 */
class UserRepository {

    /**
     * Fetches user profile information by user ID.
     */
    suspend fun getUserProfile(userId: String): Result<User> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.USERS}?id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val users = SupabaseClientManager.json.decodeFromString<List<User>>(response)
            if (users.isNotEmpty()) {
                Result.success(users[0])
            } else {
                Result.failure(Exception("User not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Creates a new user profile.
     */
    suspend fun createUserProfile(user: User): Result<User> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(user)
            val endpoint = "/${SupabaseConfig.Tables.USERS}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val users = SupabaseClientManager.json.decodeFromString<List<User>>(response)
            if (users.isNotEmpty()) {
                Result.success(users[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates user profile information.
     */
    suspend fun updateUserProfile(userId: String, user: User): Result<User> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(user)
            val endpoint = "/${SupabaseConfig.Tables.USERS}?id=eq.$userId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val users = SupabaseClientManager.json.decodeFromString<List<User>>(response)
            if (users.isNotEmpty()) {
                Result.success(users[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Deletes a user profile.
     */
    suspend fun deleteUserProfile(userId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.USERS}?id=eq.$userId"
            SupabaseClientManager.delete(endpoint)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
