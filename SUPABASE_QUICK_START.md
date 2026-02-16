# Supabase Quick Start Setup

## Step 1: Project Structure Created ✓

The following files have been created for Supabase integration:

### Configuration
- `config/SupabaseConfig.kt` - Contains all database credentials and configuration

### Data Layer
- `data/SupabaseClientManager.kt` - Singleton for Supabase client management
- `data/models/DataModels.kt` - All data classes representing database entities
- `data/repositories/ExpenseRepository.kt` - Expense CRUD operations
- `data/repositories/UserRepository.kt` - User profile operations
- `data/repositories/BudgetRepository.kt` - Budget operations
- `data/repositories/CategoryRepository.kt` - Category operations
- `data/repositories/BankAccountRepository.kt` - Bank account operations
- `data/repositories/NotificationPreferenceRepository.kt` - Notification settings

## Step 2: Dependencies Added ✓

Updated `gradle/libs.versions.toml` with:
- Supabase Core (v1.4.0)
- Postgrest Kotlin
- GoTrue Kotlin
- Realtime Kotlin
- Kotlin Serialization
- Ktor Client Android

## Step 3: Create Database Tables

Go to your Supabase project (https://metrerlzfawogjjxuubj.supabase.co) and create these tables:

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

### Table: categories
```sql
CREATE TABLE categories (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  name VARCHAR(100) NOT NULL,
  description TEXT,
  color_code VARCHAR(7) DEFAULT '#FF5252',
  icon_url TEXT,
  is_default BOOLEAN DEFAULT false,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);
```

### Table: expenses
```sql
CREATE TABLE expenses (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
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

### Table: budgets
```sql
CREATE TABLE budgets (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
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

### Table: bank_accounts
```sql
CREATE TABLE bank_accounts (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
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
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id UUID NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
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

## Step 4: Enable Row-Level Security (RLS)

In Supabase console, go to Authentication → Policies and add these policies:

### For users table:
```sql
-- Allow users to read their own profile
CREATE POLICY "Users can read own profile" ON public.users
  FOR SELECT USING (auth.uid() = id);

-- Allow users to update their own profile
CREATE POLICY "Users can update own profile" ON public.users
  FOR UPDATE USING (auth.uid() = id);
```

### For expenses table:
```sql
-- Allow users to see their own expenses
CREATE POLICY "Users can see own expenses" ON public.expenses
  FOR SELECT USING (auth.uid() = user_id);

-- Allow users to create expenses
CREATE POLICY "Users can create expenses" ON public.expenses
  FOR INSERT WITH CHECK (auth.uid() = user_id);

-- Allow users to update own expenses
CREATE POLICY "Users can update own expenses" ON public.expenses
  FOR UPDATE USING (auth.uid() = user_id);

-- Allow users to delete own expenses
CREATE POLICY "Users can delete own expenses" ON public.expenses
  FOR DELETE USING (auth.uid() = user_id);
```

### For budgets table:
```sql
-- Allow users to see their own budgets
CREATE POLICY "Users can see own budgets" ON public.budgets
  FOR SELECT USING (auth.uid() = user_id);

-- Allow users to create budgets
CREATE POLICY "Users can create budgets" ON public.budgets
  FOR INSERT WITH CHECK (auth.uid() = user_id);

-- Allow users to update own budgets
CREATE POLICY "Users can update own budgets" ON public.budgets
  FOR UPDATE USING (auth.uid() = user_id);

-- Allow users to delete own budgets
CREATE POLICY "Users can delete own budgets" ON public.budgets
  FOR DELETE USING (auth.uid() = user_id);
```

### For categories table:
```sql
-- Allow users to see their own categories
CREATE POLICY "Users can see own categories" ON public.categories
  FOR SELECT USING (auth.uid() = user_id);

-- Allow users to create categories
CREATE POLICY "Users can create categories" ON public.categories
  FOR INSERT WITH CHECK (auth.uid() = user_id);

-- Allow users to update own categories
CREATE POLICY "Users can update own categories" ON public.categories
  FOR UPDATE USING (auth.uid() = user_id);

-- Allow users to delete own categories
CREATE POLICY "Users can delete own categories" ON public.categories
  FOR DELETE USING (auth.uid() = user_id);
```

Apply similar policies for `bank_accounts` and `notification_preferences`.

## Step 5: Build and Test

1. Sync Gradle:
   ```bash
   ./gradlew build
   ```

2. Run the app:
   ```bash
   ./gradlew installDebug
   ```

3. Test basic operations in your UI screens.

## Using the Repositories

### Example: Fetch All Expenses
```kotlin
val expenseRepository = ExpenseRepository()

lifecycleScope.launch {
    val result = expenseRepository.getAllExpenses(userId = "user-id-here")
    result.onSuccess { expenses ->
        println("Got ${expenses.size} expenses")
    }.onFailure { error ->
        println("Error: ${error.message}")
    }
}
```

### Example: Create an Expense
```kotlin
val expenseRepository = ExpenseRepository()

val newExpense = Expense(
    user_id = "user-id",
    category_id = "food",
    amount = 25.50,
    description = "Lunch",
    expense_date = "2024-02-12"
)

lifecycleScope.launch {
    val result = expenseRepository.insertExpense(newExpense)
    result.onSuccess { created ->
        println("Created with ID: ${created.id}")
    }
}
```

## Database Credentials (Already Configured)

These are already set in `SupabaseConfig.kt`:
- Project URL: https://metrerlzfawogjjxuubj.supabase.co
- Anon Key: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im1ldHJlcmx6ZmF3b2dqanh1dWJqIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzA4MjY1ODUsImV4cCI6MjA4NjQwMjU4NX0.k1bTs84ryl0I4sDIUNsvJpYHD8oOPRVuQiaEDYMZJ9c

## Troubleshooting

**Issue**: "SupabaseClientManager not initialized"
- Solution: Ensure `SupabaseClientManager.initialize(this)` is called in `MainActivity.onCreate()`

**Issue**: RLS Policy Error
- Solution: Check RLS policies are correctly configured in Supabase console

**Issue**: Network Errors
- Solution: Verify INTERNET permission is in AndroidManifest.xml (already added)

## Next Steps

1. ✓ Create database tables in Supabase
2. ✓ Enable RLS policies
3. ✓ Integrate repositories into your UI screens
4. ✓ Add authentication (Email/Google sign-in)
5. ✓ Test all CRUD operations
6. ✓ Add error handling and validation
7. ✓ Set up real-time subscriptions (optional)

## File Changes Summary

- Updated: `gradle/libs.versions.toml` - Added Supabase dependencies
- Updated: `app/build.gradle.kts` - Added Supabase implementation
- Updated: `MainActivity.kt` - Added Supabase initialization
- Created: All configuration and repository files

All changes are ready for use!

