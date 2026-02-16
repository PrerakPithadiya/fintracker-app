package com.example.expensemanager.data.repositories

import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.data.models.BankAccount
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString

/**
 * Repository for Bank Account database operations.
 * Handles all bank account-related CRUD operations using Supabase REST API.
 */
class BankAccountRepository {

    /**
     * Fetches all bank accounts for a user.
     */
    suspend fun getBankAccounts(userId: String): Result<List<BankAccount>> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.USERS}?user_id=eq.$userId"
            val response = SupabaseClientManager.get(endpoint) ?: return@withContext Result.failure(Exception("Empty response"))
            val accounts = SupabaseClientManager.json.decodeFromString<List<BankAccount>>(response)
            Result.success(accounts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Creates a new bank account.
     */
    suspend fun createBankAccount(account: BankAccount): Result<BankAccount> = withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(account)
            val endpoint = "/${SupabaseConfig.Tables.USERS}"
            val response = SupabaseClientManager.post(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val accounts = SupabaseClientManager.json.decodeFromString<List<BankAccount>>(response)
            if (accounts.isNotEmpty()) {
                Result.success(accounts[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Updates an existing bank account.
     */
    suspend fun updateBankAccount(accountId: String, account: BankAccount): Result<BankAccount> =
        withContext(Dispatchers.IO) {
        try {
            val body = SupabaseClientManager.json.encodeToString(account)
            val endpoint = "/${SupabaseConfig.Tables.USERS}?id=eq.$accountId"
            val response = SupabaseClientManager.patch(endpoint, body) ?: return@withContext Result.failure(Exception("Empty response"))
            val accounts = SupabaseClientManager.json.decodeFromString<List<BankAccount>>(response)
            if (accounts.isNotEmpty()) {
                Result.success(accounts[0])
            } else {
                Result.failure(Exception("No response data"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Deletes a bank account.
     */
    suspend fun deleteBankAccount(accountId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val endpoint = "/${SupabaseConfig.Tables.USERS}?id=eq.$accountId"
            SupabaseClientManager.delete(endpoint)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

