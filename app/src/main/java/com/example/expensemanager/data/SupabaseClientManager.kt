package com.example.expensemanager.data

import android.content.Context
import com.example.expensemanager.config.SupabaseConfig
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import kotlinx.serialization.json.Json
import java.util.concurrent.TimeUnit

/**
 * Singleton manager for Supabase client initialization and access.
 * Provides a centralized way to interact with the Supabase backend.
 * Uses HTTP REST API for database operations via Postgrest.
 */
object SupabaseClientManager {
    private lateinit var httpClient: OkHttpClient
    private var isInitialized = false

    val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    /**
     * Initializes the HTTP client for Supabase API calls.
     * Should be called once in the Application or MainActivity onCreate.
     */
    fun initialize(context: Context) {
        if (!isInitialized) {
            httpClient = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .addInterceptor { chain ->
                    val originalRequest = chain.request()
                    val requestBuilder = originalRequest.newBuilder()
                        .addHeader("Authorization", "Bearer ${SupabaseConfig.ANON_KEY}")
                        .addHeader("Content-Type", "application/json")
                        .addHeader("Prefer", "return=representation")
                    chain.proceed(requestBuilder.build())
                }
                .build()
            isInitialized = true
        }
    }

    /**
     * Gets the HTTP client for making Supabase API requests.
     * Throws exception if client has not been initialized.
     */
    fun getHttpClient(): OkHttpClient {
        return if (isInitialized) {
            httpClient
        } else {
            throw IllegalStateException(
                "SupabaseClientManager not initialized. Call initialize() first."
            )
        }
    }

    /**
     * Gets the base URL for Postgrest API calls.
     */
    fun getPostgrestUrl(): String {
        return "${SupabaseConfig.PROJECT_URL}/rest/v1"
    }

    /**
     * Gets the base URL for Auth API calls.
     */
    fun getAuthUrl(): String {
        return "${SupabaseConfig.PROJECT_URL}/auth/v1"
    }

    /**
     * Gets the Realtime WebSocket URL.
     */
    fun getRealtimeUrl(): String {
        return SupabaseConfig.Endpoints.REALTIME_API
    }

    /**
     * Checks if the client is initialized.
     */
    fun isInitialized(): Boolean = isInitialized

    /**
     * Helper function to make a GET request to Supabase REST API
     */
    suspend fun get(endpoint: String): String? {
        return try {
            val url = "${getPostgrestUrl()}$endpoint"
            val request = Request.Builder()
                .url(url)
                .get()
                .build()

            val response = getHttpClient().newCall(request).execute()
            response.body?.string()
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Helper function to make a POST request to Supabase REST API
     */
    suspend fun post(endpoint: String, body: String): String? {
        return try {
            val url = "${getPostgrestUrl()}$endpoint"
            val mediaType = "application/json".toMediaType()
            val requestBody = body.toRequestBody(mediaType)

            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            val response = getHttpClient().newCall(request).execute()
            response.body?.string()
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Helper function to make a PATCH request to Supabase REST API
     */
    suspend fun patch(endpoint: String, body: String): String? {
        return try {
            val url = "${getPostgrestUrl()}$endpoint"
            val mediaType = "application/json".toMediaType()
            val requestBody = body.toRequestBody(mediaType)

            val request = Request.Builder()
                .url(url)
                .patch(requestBody)
                .build()

            val response = getHttpClient().newCall(request).execute()
            response.body?.string()
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Helper function to make a DELETE request to Supabase REST API
     */
    suspend fun delete(endpoint: String): String? {
        return try {
            val url = "${getPostgrestUrl()}$endpoint"
            val request = Request.Builder()
                .url(url)
                .delete()
                .build()

            val response = getHttpClient().newCall(request).execute()
            response.body?.string()
        } catch (e: Exception) {
            null
        }
    }
}
