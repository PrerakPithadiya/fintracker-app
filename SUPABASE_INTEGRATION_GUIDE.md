# Supabase Integration Guide for Expense Manager

## Overview
This document provides a comprehensive guide for using the Supabase integration in the Expense Manager Android application.

## Database Configuration

### Connection Details
- **Project URL**: https://metrerlzfawogjjxuubj.supabase.co
- **Anon Key**: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im1ldHJlcmx6ZmF3b2dqanh1dWJqIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzA4MjY1ODUsImV4cCI6MjA4NjQwMjU4NX0.k1bTs84ryl0I4sDIUNsvJpYHD8oOPRVuQiaEDYMZJ9c
- **Database Host**: db.metrerlzfawogjjxuubj.supabase.co
- **Database Port**: 5432
- **Database Name**: postgres

## Project Structure

```
app/src/main/java/com/example/expensemanager/
├── config/
│   └── SupabaseConfig.kt           # Configuration constants
├── data/
│   ├── SupabaseClientManager.kt    # Singleton client manager
│   ├── models/
│   │   └── DataModels.kt           # Data classes for database entities
│   └── repositories/
│       ├── ExpenseRepository.kt    # Expense CRUD operations
│       ├── UserRepository.kt       # User profile operations
│       ├── BudgetRepository.kt     # Budget operations
│       ├── CategoryRepository.kt   # Category operations
│       ├── BankAccountRepository.kt # Bank account operations
│       └── NotificationPreferenceRepository.kt # Notification settings
└── [other screens and components...]
```

## Data Models

### User
```kotlin
User(
    id: String,
    email: String,
    full_name: String?,
    phone: String?,
    avatar_url: String?,
    currency_preference: String = "USD",
    created_at: String?,
    updated_at: String?
)
```

### Expense
```kotlin
Expense(
    id: String?,
    user_id: String,
    category_id: String,
    amount: Double,
    description: String,
    currency: String = "USD",
    expense_date: String,
    payment_method: String = "CASH",
    tags: List<String>?,
    receipt_url: String?,
    notes: String?,
    created_at: String?,
    updated_at: String?
)
```

### Budget
```kotlin
Budget(
    id: String?,
    user_id: String,
    category_id: String,
    limit_amount: Double,
    spent_amount: Double = 0.0,
    currency: String = "USD",
    period: String = "MONTHLY",
    start_date: String,
    end_date: String,
    alert_threshold: Int = 75,
    is_active: Boolean = true,
    created_at: String?,
    updated_at: String?
)
```

### Category
```kotlin
Category(
    id: String?,
    user_id: String,
    name: String,
    description: String?,
    color_code: String = "#FF5252",
    icon_url: String?,
    is_default: Boolean = false,
    created_at: String?,
    updated_at: String?
)
```

### BankAccount
```kotlin
BankAccount(
    id: String?,
    user_id: String,
    account_name: String,
    bank_name: String,
    account_number: String,
    account_type: String = "CHECKING",
    balance: Double = 0.0,
    currency: String = "USD",
    is_primary: Boolean = false,
    is_linked: Boolean = true,
    created_at: String?,
    updated_at: String?
)
```

### NotificationPreference
```kotlin
NotificationPreference(
    id: String?,
    user_id: String,
    push_notifications_enabled: Boolean = true,
    email_notifications_enabled: Boolean = true,
    high_amount_alerts: Boolean = true,
    high_amount_threshold: Double = 500.0,
    unusual_activity_alerts: Boolean = true,
    budget_75_percent_alert: Boolean = true,
    budget_100_percent_alert: Boolean = true,
    bill_due_reminders: Boolean = true,
    bill_reminder_days_before: Int = 2,
    weekly_summary: Boolean = false,
    monthly_summary: Boolean = true,
    created_at: String?,
    updated_at: String?
)
```

## Usage Guide

### 1. Initialization

The Supabase client is automatically initialized in `MainActivity.onCreate()`:

```kotlin
// In MainActivity.kt
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    UserPreferencesManager.init(this)
    SupabaseClientManager.initialize(this)  // Initialize Supabase
    setContent {
        ExpenseManagerTheme {
            // Your UI content
        }
    }
}
```

### 2. Using Repositories

All database operations are performed through repository classes. These repositories use coroutines for async operations and return `Result<T>` objects.

#### Example: Fetching All Expenses

```kotlin
val expenseRepository = ExpenseRepository()

// In a coroutine scope
lifecycleScope.launch {
    val result = expenseRepository.getAllExpenses(userId = "user123")
    result.onSuccess { expenses ->
        println("Fetched ${expenses.size} expenses")
    }
    result.onFailure { error ->
        println("Error: ${error.message}")
    }
}
```

#### Example: Creating an Expense

```kotlin
val expenseRepository = ExpenseRepository()

val newExpense = Expense(
    user_id = "user123",
    category_id = "food",
    amount = 25.50,
    description = "Lunch at cafe",
    expense_date = "2024-02-12",
    payment_method = "CARD"
)

lifecycleScope.launch {
    val result = expenseRepository.insertExpense(newExpense)
    result.onSuccess { createdExpense ->
        println("Expense created with ID: ${createdExpense.id}")
    }
    result.onFailure { error ->
        println("Error creating expense: ${error.message}")
    }
}
```

#### Example: Updating a Budget

```kotlin
val budgetRepository = BudgetRepository()

val updatedBudget = budget.copy(
    spent_amount = 450.0
)

lifecycleScope.launch {
    val result = budgetRepository.updateBudget(budgetId, updatedBudget)
    result.onSuccess { updated ->
        println("Budget updated successfully")
    }
}
```

#### Example: Fetching User Profile

```kotlin
val userRepository = UserRepository()

lifecycleScope.launch {
    val result = userRepository.getUserProfile(userId = "user123")
    result.onSuccess { user ->
        println("User: ${user.full_name}")
    }
}
```

#### Example: Managing Notification Preferences

```kotlin
val notificationRepository = NotificationPreferenceRepository()

lifecycleScope.launch {
    val result = notificationRepository.getNotificationPreferences(userId = "user123")
    result.onSuccess { preferences ->
        if (preferences != null) {
            println("Push notifications: ${preferences.push_notifications_enabled}")
        }
    }
}
```

### 3. Available Repository Methods

#### ExpenseRepository
- `getAllExpenses(userId: String)` - Fetch all expenses for a user
- `getExpensesByCategory(userId: String, categoryId: String)` - Filter by category
- `getExpensesByDateRange(userId: String, startDate: String, endDate: String)` - Filter by date
- `insertExpense(expense: Expense)` - Create new expense
- `updateExpense(expenseId: String, expense: Expense)` - Update expense
- `deleteExpense(expenseId: String)` - Delete expense
- `getTotalExpenses(userId: String, startDate: String, endDate: String)` - Calculate total

#### UserRepository
- `getUserProfile(userId: String)` - Fetch user profile
- `createUserProfile(user: User)` - Create new user
- `updateUserProfile(userId: String, user: User)` - Update profile
- `deleteUserProfile(userId: String)` - Delete user

#### BudgetRepository
- `getActiveBudgets(userId: String)` - Fetch active budgets
- `getAllBudgets(userId: String)` - Fetch all budgets
- `createBudget(budget: Budget)` - Create new budget
- `updateBudget(budgetId: String, budget: Budget)` - Update budget
- `deleteBudget(budgetId: String)` - Delete budget
- `isBudgetExceeded(budgetId: String)` - Check if budget exceeded

#### CategoryRepository
- `getCategories(userId: String)` - Fetch all categories
- `createCategory(category: Category)` - Create new category
- `updateCategory(categoryId: String, category: Category)` - Update category
- `deleteCategory(categoryId: String)` - Delete category

#### BankAccountRepository
- `getBankAccounts(userId: String)` - Fetch all accounts
- `createBankAccount(account: BankAccount)` - Create new account
- `updateBankAccount(accountId: String, account: BankAccount)` - Update account
- `deleteBankAccount(accountId: String)` - Delete account

#### NotificationPreferenceRepository
- `getNotificationPreferences(userId: String)` - Fetch preferences
- `createNotificationPreferences(preferences: NotificationPreference)` - Create preferences
- `updateNotificationPreferences(userId: String, preferences: NotificationPreference)` - Update preferences
- `resetNotificationPreferences(userId: String)` - Reset to defaults

## Database Schema

### Table: expenses
```sql
CREATE TABLE expenses (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL REFERENCES users(id),
  category_id UUID NOT NULL REFERENCES categories(id),
  amount DECIMAL(10,2) NOT NULL,
  description TEXT NOT NULL,
  currency VARCHAR(3) DEFAULT 'USD',
  expense_date DATE NOT NULL,
  payment_method VARCHAR(50) DEFAULT 'CASH',
  tags JSONB,
  receipt_url TEXT,
  notes TEXT,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: users
```sql
CREATE TABLE users (
  id UUID PRIMARY KEY REFERENCES auth.users(id),
  email VARCHAR(255) NOT NULL UNIQUE,
  full_name VARCHAR(255),
  phone VARCHAR(20),
  avatar_url TEXT,
  currency_preference VARCHAR(3) DEFAULT 'USD',
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: budgets
```sql
CREATE TABLE budgets (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL REFERENCES users(id),
  category_id UUID NOT NULL REFERENCES categories(id),
  limit_amount DECIMAL(10,2) NOT NULL,
  spent_amount DECIMAL(10,2) DEFAULT 0,
  currency VARCHAR(3) DEFAULT 'USD',
  period VARCHAR(20) DEFAULT 'MONTHLY',
  start_date DATE NOT NULL,
  end_date DATE NOT NULL,
  alert_threshold INTEGER DEFAULT 75,
  is_active BOOLEAN DEFAULT true,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: categories
```sql
CREATE TABLE categories (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL REFERENCES users(id),
  name VARCHAR(100) NOT NULL,
  description TEXT,
  color_code VARCHAR(7) DEFAULT '#FF5252',
  icon_url TEXT,
  is_default BOOLEAN DEFAULT false,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: bank_accounts
```sql
CREATE TABLE bank_accounts (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL REFERENCES users(id),
  account_name VARCHAR(100) NOT NULL,
  bank_name VARCHAR(100) NOT NULL,
  account_number VARCHAR(20),
  account_type VARCHAR(20) DEFAULT 'CHECKING',
  balance DECIMAL(15,2) DEFAULT 0,
  currency VARCHAR(3) DEFAULT 'USD',
  is_primary BOOLEAN DEFAULT false,
  is_linked BOOLEAN DEFAULT true,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: notification_preferences
```sql
CREATE TABLE notification_preferences (
  id UUID PRIMARY KEY,
  user_id UUID NOT NULL UNIQUE REFERENCES users(id),
  push_notifications_enabled BOOLEAN DEFAULT true,
  email_notifications_enabled BOOLEAN DEFAULT true,
  high_amount_alerts BOOLEAN DEFAULT true,
  high_amount_threshold DECIMAL(10,2) DEFAULT 500,
  unusual_activity_alerts BOOLEAN DEFAULT true,
  budget_75_percent_alert BOOLEAN DEFAULT true,
  budget_100_percent_alert BOOLEAN DEFAULT true,
  bill_due_reminders BOOLEAN DEFAULT true,
  bill_reminder_days_before INTEGER DEFAULT 2,
  weekly_summary BOOLEAN DEFAULT false,
  monthly_summary BOOLEAN DEFAULT true,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

## Security Considerations

### API Keys
- The **Anon Key** is public and should be included in the app
- Never expose the **Service Role Key** in the app
- For sensitive operations, implement a backend API

### Row-Level Security (RLS)
Ensure RLS policies are configured in Supabase to:
- Allow users to only access their own data
- Prevent unauthorized access to other users' expenses/budgets
- Implement proper access controls for shared data

### Example RLS Policy
```sql
-- Allow users to select only their own expenses
CREATE POLICY select_own_expenses ON expenses
  FOR SELECT
  USING (auth.uid() = user_id);

-- Allow users to insert their own expenses
CREATE POLICY insert_own_expenses ON expenses
  FOR INSERT
  WITH CHECK (auth.uid() = user_id);
```

## Error Handling

All repository methods return `Result<T>` which allows for safe error handling:

```kotlin
val result = expenseRepository.getAllExpenses(userId)

result.onSuccess { expenses ->
    // Handle success
}.onFailure { exception ->
    // Handle error
    when (exception) {
        is IOException -> println("Network error")
        else -> println("Other error: ${exception.message}")
    }
}
```

## Performance Tips

1. **Pagination**: For large datasets, implement pagination in queries
2. **Caching**: Cache frequently accessed data locally
3. **Real-time Sync**: Use Realtime subscriptions for live updates
4. **Batch Operations**: Group multiple operations to reduce API calls

Example with pagination:
```kotlin
// Note: Implement this in your repository
suspend fun getExpensesPaginated(userId: String, limit: Int = 20, offset: Int = 0) {
    val postgrest = SupabaseClientManager.getPostgrest()
    postgrest
        .from(SupabaseConfig.Tables.EXPENSES)
        .select()
        .eq("user_id", userId)
        .limit(limit)
        .offset(offset)
}
```

## Troubleshooting

### Common Issues

1. **"SupabaseClientManager not initialized" Error**
   - Make sure `SupabaseClientManager.initialize(context)` is called in MainActivity.onCreate()
   - Check that the context is valid

2. **Authentication Errors**
   - Verify the Anon Key is correct in SupabaseConfig.kt
   - Check network connectivity

3. **Row-Level Security (RLS) Errors**
   - Ensure RLS policies allow the current user to access the data
   - Check user authentication status

4. **Network Timeouts**
   - Check internet connection
   - Verify database is running
   - Check firewall rules

## Additional Resources

- [Supabase Documentation](https://supabase.com/docs)
- [Supabase Kotlin Client](https://github.com/supabase-community/supabase-kt)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Compose Documentation](https://developer.android.com/compose)

## Next Steps

1. Create database tables in Supabase console
2. Set up Row-Level Security (RLS) policies
3. Configure authentication (Google, Email, etc.)
4. Test all repository operations
5. Implement UI screens that use the repositories
6. Add error handling and validation
7. Set up monitoring and analytics

