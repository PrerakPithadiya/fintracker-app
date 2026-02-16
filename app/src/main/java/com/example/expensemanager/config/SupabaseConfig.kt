package com.example.expensemanager.config

/**
 * Supabase configuration constants for the Expense Manager application.
 * Contains credentials and URLs for connecting to the Supabase backend.
 */
object SupabaseConfig {
    // Project URL
    const val PROJECT_URL = "https://metrerlzfawogjjxuubj.supabase.co"

    // Anonymous Key for public access
    const val ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im1ldHJlcmx6ZmF3b2dqanh1dWJqIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzA4MjY1ODUsImV4cCI6MjA4NjQwMjU4NX0.k1bTs84ryl0I4sDIUNsvJpYHD8oOPRVuQiaEDYMZJ9c"

    // Database configuration
    const val DATABASE_HOST = "db.metrerlzfawogjjxuubj.supabase.co"
    const val DATABASE_PORT = 5432
    const val DATABASE_NAME = "postgres"

    // Table names
    object Tables {
        const val EXPENSES = "expenses"
        const val USERS = "users"
        const val BUDGETS = "budgets"
        const val CATEGORIES = "categories"
        const val NOTIFICATIONS = "notifications"
    }

    // API endpoints
    object Endpoints {
        const val REST_API = "$PROJECT_URL/rest/v1"
        const val AUTH_API = "$PROJECT_URL/auth/v1"
        const val REALTIME_API = "wss://metrerlzfawogjjxuubj.supabase.co/realtime/v1"
    }
}

