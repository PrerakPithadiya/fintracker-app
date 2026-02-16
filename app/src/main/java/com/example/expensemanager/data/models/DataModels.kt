package com.example.expensemanager.data.models

import kotlinx.serialization.Serializable
import java.time.LocalDateTime

/**
 * Data models for the Expense Manager application using Supabase.
 * These classes represent the database schema.
 */

/**
 * User profile information stored in Supabase
 */
@Serializable
data class User(
    val id: String,
    val email: String,
    val full_name: String? = null,
    val phone: String? = null,
    val avatar_url: String? = null,
    val currency_preference: String = "USD",
    val created_at: String? = null,
    val updated_at: String? = null
)

/**
 * Expense record stored in Supabase
 */
@Serializable
data class Expense(
    val id: String? = null,
    val user_id: String,
    val category_id: String,
    val amount: Double,
    val description: String,
    val currency: String = "USD",
    val expense_date: String,
    val payment_method: String = "CASH",
    val tags: List<String>? = null,
    val receipt_url: String? = null,
    val notes: String? = null,
    val created_at: String? = null,
    val updated_at: String? = null
)

/**
 * Budget record stored in Supabase
 */
@Serializable
data class Budget(
    val id: String? = null,
    val user_id: String,
    val category_id: String,
    val limit_amount: Double,
    val spent_amount: Double = 0.0,
    val currency: String = "USD",
    val period: String = "MONTHLY", // WEEKLY, MONTHLY, YEARLY
    val start_date: String,
    val end_date: String,
    val alert_threshold: Int = 75, // Alert when reaching 75% of budget
    val is_active: Boolean = true,
    val created_at: String? = null,
    val updated_at: String? = null
)

/**
 * Expense category stored in Supabase
 */
@Serializable
data class Category(
    val id: String? = null,
    val user_id: String,
    val name: String,
    val description: String? = null,
    val color_code: String = "#FF5252",
    val icon_url: String? = null,
    val is_default: Boolean = false,
    val created_at: String? = null,
    val updated_at: String? = null
)

/**
 * Notification preferences stored in Supabase
 */
@Serializable
data class NotificationPreference(
    val id: String? = null,
    val user_id: String,
    val push_notifications_enabled: Boolean = true,
    val email_notifications_enabled: Boolean = true,
    val high_amount_alerts: Boolean = true,
    val high_amount_threshold: Double = 500.0,
    val unusual_activity_alerts: Boolean = true,
    val budget_75_percent_alert: Boolean = true,
    val budget_100_percent_alert: Boolean = true,
    val bill_due_reminders: Boolean = true,
    val bill_reminder_days_before: Int = 2,
    val weekly_summary: Boolean = false,
    val monthly_summary: Boolean = true,
    val created_at: String? = null,
    val updated_at: String? = null
)

/**
 * Notification record stored in Supabase
 */
@Serializable
data class Notification(
    val id: String? = null,
    val user_id: String,
    val title: String,
    val message: String,
    val type: String, // ALERT, REMINDER, UPDATE
    val is_read: Boolean = false,
    val action_url: String? = null,
    val created_at: String? = null,
    val read_at: String? = null
)

/**
 * Bank account information stored in Supabase
 */
@Serializable
data class BankAccount(
    val id: String? = null,
    val user_id: String,
    val account_name: String,
    val bank_name: String,
    val account_number: String,
    val account_type: String = "CHECKING", // CHECKING, SAVINGS, CREDIT, etc.
    val balance: Double = 0.0,
    val currency: String = "USD",
    val is_primary: Boolean = false,
    val is_linked: Boolean = true,
    val created_at: String? = null,
    val updated_at: String? = null
)

