package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.Category
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for Category database operations.
 * Handles all category-related CRUD operations using Supabase REST API.
 */
class CategoryRepository {

    /**
     * Fetches all categories for a user.
     */
    suspend fun getCategories(userId: String): Result<List<Category>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.CATEGORIES}?user_id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val categories = SupabaseClientManager.json.decodeFromString<List<Category>>(response)
            Result.success(categories)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Creates a new category.
     */
    suspend fun createCategory(category: Category): Result<Category> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(category)
            val endpoint = "/${SupabaseConfig.Tables.CATEGORIES}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val categories = SupabaseClientManager.json.decodeFromString<List<Category>>(response)
            if (categories.isNotEmpty()) {
                Result.success(categories[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates an existing category.
     */
    suspend fun updateCategory(categoryId: String, category: Category): Result<Category> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(category)
            val endpoint = "/${SupabaseConfig.Tables.CATEGORIES}?id=eq.$categoryId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val categories = SupabaseClientManager.json.decodeFromString<List<Category>>(response)
            if (categories.isNotEmpty()) {
                Result.success(categories[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Deletes a category.
     */
    suspend fun deleteCategory(categoryId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.CATEGORIES}?id=eq.$categoryId"
            SupabaseClientManager.delete(endpoint)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
