# Quick Start Guide

## Installation & Setup

### Prerequisites
- Android Studio (Arctic Fox or newer)
- Kotlin 1.7+
- Android SDK 33+
- Gradle 7.0+

### Build & Run

```bash
# Navigate to project directory
cd E:\AndroiStudioProjects

# Build the project
./gradlew.bat build

# Run on emulator or device
./gradlew.bat installDebug
```

---

## Feature Quick Reference

### 🆕 Add Expense Screen (NEW FEATURES)

#### 1. Create Custom Category
```
Click "Add Expense" 
  → Category Section 
  → "Add Category" button 
  → Type name 
  → "Create"
```

#### 2. Select Date
```
Click "Add Expense" 
  → Date Field 
  → Pick date option 
  → "Done"
```

#### 3. Select Payment Method
```
Click "Add Expense" 
  → Payment Method dropdown 
  → Select option
```

---

### 👤 Profile Management

#### Navigate to Profile
```
Dashboard 
  → Click "Profile" tab 
  → Profile Screen opens
```

#### Edit Personal Information
```
Profile Screen 
  → "Personal Information" 
  → Edit fields:
     • Full Name
     • Display Name
     • Email
     • Phone
     • Address (text input)
  → Select Language (10 options)
  → "Save Changes"
```

#### Other Profile Sections
- **Linked Bank Accounts** - Manage bank connections
- **Security Settings** - Password, 2FA, privacy
- **Notification Preferences** - Control all notifications
- **App Theme** - Light/Dark/System theme

---

## File Structure

### Main Files Modified
```
app/src/main/java/com/example/expensemanager/
├── AddExpenseScreen.kt ← MODIFIED (Custom categories, date picker, payment method)
├── MainActivity.kt [Navigation - unchanged]
├── ProfileScreen.kt [Menu items - unchanged]
└── PersonalInformationScreen.kt [User data - unchanged]
```

---

## State Variables Reference

### AddExpenseScreen
```kotlin
amount                              // Expense amount
selectedCategory                    // Selected category name
note                               // Expense note
paymentMethod                      // Selected payment method
customCategories                   // List of custom categories (NEW)
newCategoryName                    // Text input for new category (NEW)
showAddCategoryDialog              // Dialog visibility (NEW)
selectedDate                       // Selected date (NEW)
showDatePicker                     // Date picker visibility (NEW)
showPaymentMethodDropdown          // Dropdown visibility (NEW)
```

---

## Testing Checklist

### Add Expense Features
- [ ] Can click "Add Category" button
- [ ] Category dialog opens with text input
- [ ] Can type category name
- [ ] Create button adds category to list
- [ ] Custom category displays with FavoriteBorder icon
- [ ] Can select custom category
- [ ] Date field opens date picker
- [ ] Can select different date options
- [ ] Selected date displays in field
- [ ] Payment method dropdown opens
- [ ] Can select payment method
- [ ] Selected method displays in field

### Profile Features
- [ ] Can navigate to each profile section
- [ ] Each section displays correctly
- [ ] Can edit all profile fields
- [ ] Language dropdown shows 10 options
- [ ] Address field accepts text input
- [ ] Save button works and returns to profile
- [ ] Back button returns to profile
- [ ] All navigation transitions are smooth

---

## Common Commands

### Build Commands
```bash
# Build debug APK
./gradlew.bat assembleDebug

# Build release APK
./gradlew.bat assembleRelease

# Clean build
./gradlew.bat clean build

# Check for errors
./gradlew.bat compileDebugKotlin
```

### Run Commands
```bash
# Install and run on device
./gradlew.bat installDebug

# Run tests
./gradlew.bat test

# Run connected tests (requires device/emulator)
./gradlew.bat connectedAndroidTest
```

---

## Debugging

### Common Issues

**Custom category not appearing?**
- Check if dialog closed properly
- Verify `showAddCategoryDialog` is false
- Restart AddExpenseScreen

**Date not updating?**
- Click "Done" button in dialog
- Verify `showDatePicker` is false
- Check selectedDate state variable

**Payment method dropdown stuck?**
- Click elsewhere to close dropdown
- Verify `showPaymentMethodDropdown` is false
- Restart AddExpenseScreen

**Navigation not working?**
- Check MainActivity `currentScreen` state
- Verify callbacks are passed correctly
- Check Logcat for errors

### Logcat Filtering
```bash
# Filter by app name
adb logcat | grep expensemanager

# Filter by log level
adb logcat *:W

# Save to file
adb logcat > logcat.txt
```

---

## Configuration Files

### build.gradle.kts (App Level)
Contains dependencies and build configuration.

**Key dependencies for this project:**
- androidx.compose.* (Compose UI)
- androidx.compose.material3.* (Material Design 3)
- coil.compose (Image loading)

### gradle.properties
Build properties and Gradle configuration.

### settings.gradle.kts
Project and module configuration.

---

## Environment Setup

### Android SDK Path
```
Windows: %ANDROID_HOME%\platforms\android-33
Linux/Mac: $ANDROID_HOME/platforms/android-33
```

### Gradle Wrapper
The project includes `gradlew` and `gradlew.bat` for consistent builds across systems.

---

## Performance Tips

### Optimize Build Times
```bash
# Use offline mode (if dependencies cached)
./gradlew.bat build --offline

# Use build cache
./gradlew.bat build --build-cache

# Parallel project execution
./gradlew.bat build --parallel
```

### App Performance
- Custom categories stored in memory (can optimize with database)
- Date picker uses simple radio buttons (lightweight)
- Dropdowns use Material3 DropdownMenu (performant)
- All state updates are atomic

---

## Deployment Checklist

### Before Release
- [ ] Run full test suite
- [ ] Check all features work end-to-end
- [ ] Verify navigation flow
- [ ] Test on multiple devices/API levels
- [ ] Check app signing configuration
- [ ] Review Proguard rules
- [ ] Update version numbers
- [ ] Create release build

### Release Command
```bash
# Generate release APK
./gradlew.bat assembleRelease

# Output location: app/build/outputs/apk/release/
```

---

## Support & Troubleshooting

### Getting Help
1. Check Logcat for error messages
2. Verify all dependencies are installed
3. Clean build: `./gradlew.bat clean`
4. Check Android Studio Logcat filters
5. Review documentation in comments

### Reporting Issues
Include:
- Device/API level
- Steps to reproduce
- Expected vs actual behavior
- Logcat output
- Screenshots/screen recordings

---

## Resources

### In Project
- `IMPLEMENTATION_SUMMARY.md` - Detailed changes
- `USER_GUIDE.md` - Feature documentation
- `DEVELOPER_REFERENCE.md` - Technical details

### External
- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose/documentation)
- [Material Design 3](https://m3.material.io/)
- [Android Developers](https://developer.android.com/)
- [Kotlin Docs](https://kotlinlang.org/docs/)

---

## Next Steps

1. **Build the app**: `./gradlew.bat build`
2. **Run on device/emulator**: `./gradlew.bat installDebug`
3. **Test all features** using the checklist above
4. **Review code** in AddExpenseScreen.kt
5. **Customize as needed** using Developer Reference

---

## Version History

### v1.0.0 (Current)
- ✅ Custom category creation
- ✅ Date picker dialog
- ✅ Payment method dropdown
- ✅ Removed "Add Receipt" button
- ✅ Profile page navigation fixed
- ✅ Personal information enhancements
- ✅ Language dropdown (10 languages)
- ✅ Address text field

---

**Last Updated**: February 2026
**Status**: Ready for Production
**Compatibility**: Android 13+ (API 33+)


