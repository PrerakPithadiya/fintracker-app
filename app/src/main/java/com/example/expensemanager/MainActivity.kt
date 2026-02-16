package com.example.expensemanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.expensemanager.data.SupabaseClientManager
import com.example.expensemanager.ui.theme.ExpenseManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Initialize UserPreferencesManager
        UserPreferencesManager.init(this)
        // Initialize Supabase client
        SupabaseClientManager.initialize(this)
        setContent {
            ExpenseManagerTheme {
                var currentScreen by remember { mutableStateOf("dashboard") }
                
                when (currentScreen) {
                    "dashboard" -> {
                        FinancialDashboardScreen(
                            onAddClick = { currentScreen = "add_expense" },
                            onProfileClick = { currentScreen = "profile" },
                            onAnalyticsClick = { currentScreen = "analytics" }
                        )
                    }
                    "add_expense" -> {
                        AddExpenseScreen(onCancel = { currentScreen = "dashboard" })
                    }
                    "analytics" -> {
                        AnalyticsScreen(
                            onBack = { currentScreen = "dashboard" },
                            onHomeClick = { currentScreen = "dashboard" },
                            onAddClick = { currentScreen = "add_expense" },
                            onProfileClick = { currentScreen = "profile" }
                        )
                    }
                    "profile" -> {
                        ProfileScreen(
                            onBack = { currentScreen = "dashboard" },
                            onHomeClick = { currentScreen = "dashboard" },
                            onAddClick = { currentScreen = "add_expense" },
                            onPersonalInfoClick = { currentScreen = "personal_info" },
                            onBankAccountsClick = { currentScreen = "bank_accounts" },
                            onSecuritySettingsClick = { currentScreen = "security_settings" },
                            onNotificationPreferencesClick = { currentScreen = "notification_preferences" },
                            onAppThemeClick = { currentScreen = "app_theme" }
                        )
                    }
                    "personal_info" -> {
                        PersonalInformationScreen(onBack = { currentScreen = "profile" })
                    }
                    "bank_accounts" -> {
                        LinkedBankAccountsScreen(onBack = { currentScreen = "profile" })
                    }
                    "security_settings" -> {
                        SecuritySettingsScreen(onBack = { currentScreen = "profile" })
                    }
                    "notification_preferences" -> {
                        NotificationPreferencesScreen(onBack = { currentScreen = "profile" })
                    }
                    "app_theme" -> {
                        AppThemeScreen(onBack = { currentScreen = "profile" })
                    }
                }
            }
        }
    }
}
