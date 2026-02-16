package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.Expense
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for Expense database operations.
 * Handles all CRUD operations for expenses using Supabase.
 */
class ExpenseRepository {

    /**
     * Fetches all expenses for a specific user.
     */
    suspend fun getAllExpenses(userId: String): Result<List<Expense>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}?user_id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))

            val expenses = SupabaseClientManager.json.decodeFromString<List<Expense>>(response)
            Result.success(expenses)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Fetches expenses for a specific category.
     */
    suspend fun getExpensesByCategory(userId: String, categoryId: String): Result<List<Expense>> =
        withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}?user_id=eq.$userId&category_id=eq.$categoryId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))

            val expenses = SupabaseClientManager.json.decodeFromString<List<Expense>>(response)
            Result.success(expenses)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Fetches expenses within a date range.
     */
    suspend fun getExpensesByDateRange(
        userId: String,
        startDate: String,
        endDate: String
    ): Result<List<Expense>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}?user_id=eq.$userId&expense_date=gte.$startDate&expense_date=lte.$endDate"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))

            val expenses = SupabaseClientManager.json.decodeFromString<List<Expense>>(response)
            Result.success(expenses)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Inserts a new expense into the database.
     */
    suspend fun insertExpense(expense: Expense): Result<Expense> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(expense)
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))

            val expenses = SupabaseClientManager.json.decodeFromString<List<Expense>>(response)
            if (expenses.isNotEmpty()) {
                Result.success(expenses[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates an existing expense.
     */
    suspend fun updateExpense(expenseId: String, expense: Expense): Result<Expense> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(expense)
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}?id=eq.$expenseId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))

            val expenses = SupabaseClientManager.json.decodeFromString<List<Expense>>(response)
            if (expenses.isNotEmpty()) {
                Result.success(expenses[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Deletes an expense by ID.
     */
    suspend fun deleteExpense(expenseId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.EXPENSES}?id=eq.$expenseId"
            SupabaseClientManager.delete(endpoint)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Gets total expenses for a user within a date range.
     */
    suspend fun getTotalExpenses(
        userId: String,
        startDate: String,
        endDate: String
    ): Result<Double> = withContext(Dispatchers.IO) {
        try {
            val expenses = getExpensesByDateRange(userId, startDate, endDate).getOrNull() ?: emptyList()
            val total = expenses.sumOf { it.amount }
            Result.success(total)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

