# Developer Reference Guide

## Project Structure Overview

```
com.example.expensemanager
├── MainActivity.kt                    [Navigation/State Management]
├── AddExpenseScreen.kt                [Enhanced with new features]
├── ProfileScreen.kt                   [Profile menu]
├── PersonalInformationScreen.kt       [User details, language, address]
├── LinkedBankAccountsScreen.kt        [Bank account management]
├── SecuritySettingsScreen.kt          [Security options]
├── NotificationPreferencesScreen.kt   [Notification settings]
├── AppThemeScreen.kt                  [Theme selection]
├── FinancialDashboardScreen.kt        [Main dashboard]
├── UserPreferencesManager.kt          [Data persistence]
└── ui/theme/                          [Design tokens]
```

---

## Key Implementation Details

### 1. State Management Pattern

All screens use Compose's `remember` with `mutableStateOf`:

```kotlin
var selectedCategory by remember { mutableStateOf("Food") }
var customCategories by remember { mutableStateOf(listOf<String>()) }
var showDatePicker by remember { mutableStateOf(false) }
```

**Benefits:**
- Reactive UI updates
- Simple state lifecycle management
- No external state management library needed

---

### 2. Navigation Architecture

Uses a simple state-based navigation in MainActivity:

```kotlin
var currentScreen by remember { mutableStateOf("dashboard") }

when (currentScreen) {
    "dashboard" -> FinancialDashboardScreen(...)
    "add_expense" -> AddExpenseScreen(...)
    "profile" -> ProfileScreen(...)
    // ... more screens
}
```

**Navigation Callbacks:**
Each screen receives lambda callbacks to navigate:
```kotlin
onPersonalInfoClick = { currentScreen = "personal_info" }
onBack = { currentScreen = "profile" }
```

---

### 3. Custom Category Implementation

**State Variables:**
```kotlin
var customCategories by remember { mutableStateOf(listOf<String>()) }
var newCategoryName by remember { mutableStateOf("") }
var showAddCategoryDialog by remember { mutableStateOf(false) }
```

**Dialog Implementation:**
```kotlin
if (showAddCategoryDialog) {
    AlertDialog(
        onDismissRequest = { showAddCategoryDialog = false },
        // Dialog content
        confirmButton = {
            TextButton(onClick = {
                if (newCategoryName.isNotBlank()) {
                    customCategories = customCategories + newCategoryName
                    selectedCategory = newCategoryName
                    showAddCategoryDialog = false
                }
            })
        }
    )
}
```

**Display Logic:**
```kotlin
val allCategories = defaultCategories + customCategories.map {
    CategoryItemData(it, Icons.Default.FavoriteBorder)
}
```

---

### 4. Date Picker Implementation

**Key Features:**
- AlertDialog with RadioButton options
- Simple string-based date representation
- Easy to extend with date picker library

```kotlin
if (showDatePicker) {
    AlertDialog(
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "Today, Oct 24",
                    "Yesterday, Oct 23",
                    "Last Week, Oct 17",
                    "Last Month, Sep 24",
                    "Custom Date"
                ).forEach { dateOption ->
                    Row(
                        modifier = Modifier
                            .clickable {
                                selectedDate = dateOption
                                showDatePicker = false
                            }
                    ) {
                        RadioButton(selected = selectedDate == dateOption, onClick = {...})
                        Text(dateOption)
                    }
                }
            }
        }
    )
}
```

---

### 5. Payment Method Dropdown

**Implementation:**
```kotlin
if (showPaymentMethodDropdown) {
    DropdownMenu(
        expanded = true,
        onDismissRequest = { showPaymentMethodDropdown = false }
    ) {
        listOf("Credit Card", "Debit Card", "Cash", "Digital Wallet", "Bank Transfer")
            .forEach { method ->
                DropdownMenuItem(
                    text = { Text(method) },
                    onClick = {
                        paymentMethod = method
                        showPaymentMethodDropdown = false
                    }
                )
            }
    }
}
```

---

### 6. Profile Navigation Flow

**ProfileScreen passes callbacks:**
```kotlin
ProfileOptionItem(
    title = "Personal Information",
    onClick = onPersonalInfoClick  // Receives callback
)
```

**MainActivity handles the callback:**
```kotlin
onPersonalInfoClick = { currentScreen = "personal_info" }
```

**PersonalInformationScreen navigates back:**
```kotlin
Button(onClick = {
    UserPreferencesManager.saveUserData(...)
    onBack()  // Returns to profile
})
```

---

## Data Persistence

### UserPreferencesManager Integration

Used for storing user preferences:

```kotlin
// Save data
UserPreferencesManager.saveUserData(
    fullName = fullName,
    displayName = displayName,
    email = email,
    phone = phone,
    address = address,
    language = selectedLanguage
)

// Retrieve data
var fullName by remember { mutableStateOf(UserPreferencesManager.getFullName()) }
var language by remember { mutableStateOf(UserPreferencesManager.getLanguage()) }
```

---

## UI Components Used

### Material Design 3 Components:

- **Scaffold**: Top/bottom bars layout
- **CenterAlignedTopAppBar**: Header with title and actions
- **Button/OutlinedButton**: Primary and secondary actions
- **TextField**: Text input fields
- **DropdownMenu/DropdownMenuItem**: Dropdown selections
- **AlertDialog**: Modal dialogs
- **RadioButton**: Single selection in dialogs
- **Switch**: Toggle controls
- **Card**: Container for grouped content
- **Row/Column**: Layout containers
- **Icon**: Vector graphics

---

## Styling & Theme

### Design Tokens (from theme):
- **Primary**: Main brand color (#6D28D9)
- **TextDark**: Text color for dark text
- **Gray400/Gray500**: Secondary text colors
- **BackgroundLight**: Light background color
- **Primary.copy(alpha = 0.1f)**: Transparency variants

### Spacing Standards:
- **8.dp**: Small spacing
- **16.dp**: Medium spacing
- **24.dp**: Large spacing
- **32.dp**: Extra-large spacing

### Shape Standards:
- **RoundedCornerShape(999.dp)**: Pill buttons
- **RoundedCornerShape(16.dp)**: Card borders
- **CircleShape**: Avatar and icon backgrounds

---

## Extension Points

### To Add More Features:

**1. Add More Date Options:**
```kotlin
listOf(
    "Today, Oct 24",
    "Yesterday, Oct 23",
    "Last 7 Days",
    "Last 30 Days",
    "Custom Range"  // Can integrate date picker library
).forEach { dateOption -> ... }
```

**2. Add Receipt Upload:**
Replace removed "Add Receipt" button with:
```kotlin
OutlinedButton(
    onClick = { /* Launch image picker */ }
) {
    Icon(Icons.Outlined.PhotoCamera, ...)
    Text("Add Receipt")
}
```

**3. Persistent Custom Categories:**
Modify to save to UserPreferencesManager:
```kotlin
customCategories = customCategories + newCategoryName
UserPreferencesManager.saveCustomCategories(customCategories)
```

**4. Category Customization:**
Extend CategoryItemData to include color/icon selection:
```kotlin
data class CategoryItemData(
    val name: String,
    val icon: ImageVector,
    val color: Color = Primary  // Add color support
)
```

---

## Performance Considerations

### Recomposition:
- State variables are scoped to composable
- Only affected composables recompose
- DialogState change triggers minimal recomposition

### Memory:
- `customCategories` stored in remember
- No memory leaks with proper cleanup
- Dialogs dispose resources on dismiss

---

## Testing Recommendations

### Unit Tests:
```kotlin
@Test
fun testCategoryCreation() {
    // Verify custom category is added to list
}

@Test
fun testDateSelection() {
    // Verify date state updates correctly
}

@Test
fun testPaymentMethodSelection() {
    // Verify payment method state updates
}
```

### UI Tests:
```kotlin
@Test
fun testAddCategoryFlow() {
    // Click Add Category button
    // Type category name
    // Click Create
    // Verify category appears in grid
}
```

---

## Common Issues & Solutions

### Issue: Custom category not appearing
**Solution**: Ensure `showAddCategoryDialog` is set to false after creation

### Issue: Date picker not closing
**Solution**: Set `showDatePicker = false` in both clickable and onClick handlers

### Issue: Dropdown stays open
**Solution**: Set `showPaymentMethodDropdown = false` in onClick handler

### Issue: Navigation not working
**Solution**: Verify callback is passed down and `currentScreen` state is updated in MainActivity

---

## Code Quality Standards

- **Compose Best Practices**: Using remember, avoiding recomposition issues
- **Naming**: Clear, descriptive variable and function names
- **Comments**: Added for complex logic
- **State Hoisting**: State moved up to appropriate scope
- **Reusability**: Components designed to be composable
- **Readability**: Consistent formatting and organization

---

## Future Enhancements Roadmap

1. **Real Date Picker**: Integrate `com.google.android.material:material` date picker
2. **Receipt Image Upload**: Add image picker and storage
3. **Recurring Expenses**: Template system for regular transactions
4. **Budget Alerts**: Real-time notifications for limits
5. **Export Data**: CSV/PDF export functionality
6. **Offline Sync**: Local database with cloud sync
7. **Analytics**: Charts and spending insights
8. **Categories Management**: Dedicated category editor screen

---

## Resources & References

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Android Development Best Practices](https://developer.android.com/guide)


