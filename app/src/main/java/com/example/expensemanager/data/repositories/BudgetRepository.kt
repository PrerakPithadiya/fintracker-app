package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.Budget
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for Budget database operations.
 * Handles all budget-related CRUD operations using Supabase REST API.
 */
class BudgetRepository {

    /**
     * Fetches all active budgets for a user.
     */
    suspend fun getActiveBudgets(userId: String): Result<List<Budget>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}?user_id=eq.$userId&is_active=eq.true"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val budgets = SupabaseClientManager.json.decodeFromString<List<Budget>>(response)
            Result.success(budgets)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Fetches all budgets for a user (including inactive).
     */
    suspend fun getAllBudgets(userId: String): Result<List<Budget>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}?user_id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val budgets = SupabaseClientManager.json.decodeFromString<List<Budget>>(response)
            Result.success(budgets)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Creates a new budget.
     */
    suspend fun createBudget(budget: Budget): Result<Budget> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(budget)
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val budgets = SupabaseClientManager.json.decodeFromString<List<Budget>>(response)
            if (budgets.isNotEmpty()) {
                Result.success(budgets[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates an existing budget.
     */
    suspend fun updateBudget(budgetId: String, budget: Budget): Result<Budget> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(budget)
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}?id=eq.$budgetId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val budgets = SupabaseClientManager.json.decodeFromString<List<Budget>>(response)
            if (budgets.isNotEmpty()) {
                Result.success(budgets[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Deletes a budget.
     */
    suspend fun deleteBudget(budgetId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}?id=eq.$budgetId"
            SupabaseClientManager.delete(endpoint)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Checks if budget has exceeded the limit.
     */
    suspend fun isBudgetExceeded(budgetId: String): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.BUDGETS}?id=eq.$budgetId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val budgets = SupabaseClientManager.json.decodeFromString<List<Budget>>(response)
            if (budgets.isNotEmpty()) {
                val budget = budgets[0]
                Result.success(budget.spent_amount >= budget.limit_amount)
            } else {
                Result.failure(Exception("Budget not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

