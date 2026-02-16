# Complete Authentication Setup Guide

## 🎯 Overview

This guide provides step-by-step instructions to set up and verify the complete authentication system for the Expense Manager application, including:

- ✅ Backend Node.js Express server
- ✅ Supabase database and authentication
- ✅ Web-based login and signup pages
- ✅ Android app integration
- ✅ API endpoints for all authentication operations

---

## 📋 Prerequisites

### Backend Requirements
- Node.js (v16 or higher)
- npm (v7 or higher)

### Supabase Setup
- Supabase Project URL: https://metrerlzfawogjjxuubj.supabase.co
- Anon Key: Already configured
- Service Role Key: Available in Supabase settings

### For Testing Web Pages
- Modern web browser (Chrome, Firefox, Safari, Edge)
- Backend server running on localhost:3000

### For Android Integration
- Android Studio
- Kotlin compiler
- Gradle build system

---

## 🚀 Step 1: Supabase Database Setup

### 1.1 Execute SQL Migration

1. Go to your Supabase project: https://metrerlzfawogjjxuubj.supabase.co
2. Navigate to **SQL Editor**
3. Click **"New Query"**
4. Copy and paste the entire content from `backend/migrations/001_auth_setup.sql`
5. Click **"Run"** to execute

**What this does:**
- Creates `users` table with user profiles
- Creates `categories`, `expenses`, `budgets` tables
- Creates `bank_accounts` and `notification_preferences` tables
- Sets up Row-Level Security (RLS) policies
- Creates indexes for performance
- Sets up automatic `updated_at` timestamps

### 1.2 Verify Tables Created

Go to **SQL Editor** and run:

```sql
SELECT table_name FROM information_schema.tables 
WHERE table_schema = 'public';
```

You should see:
- users
- categories
- expenses
- budgets
- bank_accounts
- notification_preferences
- audit_log

### 1.3 Enable Row-Level Security

In Supabase Console:
1. Go to **Authentication** → **Policies**
2. Verify that RLS is enabled for all tables
3. All policies from the SQL migration should be created

---

## 📦 Step 2: Backend Setup

### 2.1 Install Dependencies

```bash
cd E:\AndroiStudioProjects\backend
npm install
```

This will install:
- express (Web framework)
- cors (Cross-Origin Resource Sharing)
- helmet (Security headers)
- dotenv (Environment variables)
- bcryptjs (Password hashing)
- jsonwebtoken (JWT tokens)
- @supabase/supabase-js (Supabase client)
- express-validator (Input validation)

### 2.2 Verify .env Configuration

Check `backend/.env` file contains:

```env
SUPABASE_URL=https://metrerlzfawogjjxuubj.supabase.co
SUPABASE_ANON_KEY=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
PORT=3000
NODE_ENV=development
JWT_SECRET=your_jwt_secret_key_change_in_production_12345
JWT_EXPIRY=24h
CORS_ORIGIN=*
```

### 2.3 Start Backend Server

```bash
npm start
```

You should see:
```
╔══════════════════════════════════════════════════════════════╗
║     Expense Manager Backend API Server Started              ║
╠══════════════════════════════════════════════════════════════╣
║ Server: http://localhost:3000
║ Environment: development
║ Supabase Project: https://metrerlzfawogjjxuubj.supabase.co
║ JWT Expiry: 24h
╚══════════════════════════════════════════════════════════════╝
```

### 2.4 Verify Backend is Running

In a new terminal, run:

```bash
curl http://localhost:3000/api/health
```

Expected response:
```json
{
  "success": true,
  "message": "API is running",
  "version": "1.0.0"
}
```

---

## 🌐 Step 3: Web Pages Setup

### 3.1 Serve Web Pages

Create a simple HTTP server to serve the web pages:

**Option 1: Using Python**
```bash
cd E:\AndroiStudioProjects\web
python -m http.server 8000
```

**Option 2: Using Node.js**
```bash
npm install -g http-server
cd E:\AndroiStudioProjects\web
http-server -p 8000 -c-1
```

### 3.2 Access Web Pages

Open your browser and navigate to:

- **Login**: http://localhost:8000/login.html
- **Signup**: http://localhost:8000/signup.html

---

## ✅ Step 4: Test Authentication Flows

### 4.1 Test Signup

1. Open http://localhost:8000/signup.html
2. Fill in the form:
   - Full Name: John Doe
   - Email: john.doe@example.com
   - Phone: +1 (555) 000-0000 (optional)
   - Password: TestPassword123
   - Agree to terms

3. Click "Create Account"

**Expected Result:**
- ✅ Account created successfully
- ✅ Redirected to dashboard
- ✅ Token stored in localStorage

### 4.2 Test Login

1. Open http://localhost:8000/login.html
2. Fill in the form:
   - Email: john.doe@example.com
   - Password: TestPassword123

3. Click "Login"

**Expected Result:**
- ✅ Login successful
- ✅ Redirected to dashboard
- ✅ Token stored in localStorage

### 4.3 Test Validation

1. Try to signup with:
   - Invalid email: "not-an-email"
   - Weak password: "weak"
   - Missing full name

2. **Expected Result:**
   - ✅ Form validation errors displayed
   - ✅ Helpful error messages
   - ✅ Form not submitted

### 4.4 Test Guest Mode

1. Click "Continue as Guest" on login page

**Expected Result:**
- ✅ Guest mode enabled
- ✅ Access to app without authentication
- ✅ Limited functionality

---

## 📱 Step 5: Android App Integration

### 5.1 SupabaseConfig.kt Verification

Check `app/src/main/java/com/example/expensemanager/config/SupabaseConfig.kt`:

```kotlin
const val PROJECT_URL = "https://metrerlzfawogjjxuubj.supabase.co"
const val ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### 5.2 AuthViewModel Integration

The `AuthViewModel.kt` provides methods for:

```kotlin
// Sign up
authViewModel.signUp(email, password, fullName, phone)

// Sign in
authViewModel.signIn(email, password)

// Sign out
authViewModel.signOut()

// Check auth status
authViewModel.checkAuthStatus()

// Update profile
authViewModel.updateUserProfile(userId, fullName, phone, currencyPreference)

// Social login
authViewModel.signInWithGoogle()
authViewModel.signInWithGitHub()
```

### 5.3 Build and Run Android App

```bash
cd E:\AndroiStudioProjects
./gradlew build
./gradlew installDebug  # Install on emulator/device
```

### 5.4 Test Authentication on Android

1. Open the app
2. Navigate to login screen
3. Enter credentials from web signup
4. Verify login works
5. Check user profile loads correctly

---

## 🔐 Security Checklist

- [ ] Production JWT_SECRET changed from default
- [ ] Supabase RLS policies enabled and tested
- [ ] HTTPS enabled in production
- [ ] Sensitive data not logged
- [ ] Password hashing verified (bcrypt)
- [ ] CORS properly configured for production domains
- [ ] Session tokens validated
- [ ] Rate limiting implemented (optional)

---

## 🧪 Testing Curl Commands

### Test Signup via API

```bash
curl -X POST http://localhost:3000/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "TestPassword123",
    "fullName": "Test User",
    "phone": "+1-555-000-0000"
  }'
```

### Test Login via API

```bash
curl -X POST http://localhost:3000/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "TestPassword123"
  }'
```

### Test Verify Token

```bash
curl -X POST http://localhost:3000/api/auth/verify-token \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Test Get User Profile

```bash
curl http://localhost:3000/api/auth/user/USER_ID
```

---

## 🐛 Troubleshooting

### Backend Won't Start

**Problem:** `Cannot find module 'express'`

**Solution:**
```bash
npm install
```

### Signup Fails with "Email already registered"

**Problem:** Email already exists in database

**Solution:**
- Use a different email
- Delete user from Supabase if testing

### Web Pages Show CORS Error

**Problem:** `Access to XMLHttpRequest blocked by CORS policy`

**Solution:**
- Ensure backend is running on localhost:3000
- Check `.env` CORS_ORIGIN setting
- Backend should have `Access-Control-Allow-Origin: *`

### Database Tables Not Created

**Problem:** Tables don't exist in Supabase

**Solution:**
1. Go to Supabase SQL Editor
2. Copy entire `001_auth_setup.sql` file
3. Run the query
4. Verify all tables created

### "Invalid token" Error

**Problem:** Token expired or invalid

**Solution:**
- Clear localStorage
- Login again
- Token expires after 24h by default

### Android App Can't Connect

**Problem:** `Failed to connect to Supabase`

**Solution:**
- Check SupabaseConfig.kt has correct URLs
- Verify internet permission in AndroidManifest.xml
- Ensure Supabase project is accessible

---

## 📚 API Endpoints Reference

### Authentication Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/signup` | Register new user |
| POST | `/api/auth/login` | Login user |
| POST | `/api/auth/logout` | Logout user |
| POST | `/api/auth/verify-token` | Verify JWT token |
| GET | `/api/auth/user/:id` | Get user profile |
| PUT | `/api/auth/user/:id` | Update user profile |

### Health Check

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/health` | Server health check |
| GET | `/api/health` | API health check |

---

## 🎯 Next Steps

1. **Deploy Backend**
   - Host on Heroku, Vercel, or DigitalOcean
   - Use environment variables for secrets
   - Set up CI/CD pipeline

2. **Deploy Web Pages**
   - Host on Netlify or Vercel
   - Update API_URL to production backend

3. **Integrate Android UI**
   - Connect login/signup screens to AuthViewModel
   - Implement authentication state management
   - Add protected screens/navigation

4. **Add Advanced Features**
   - Email verification
   - Password reset
   - Two-factor authentication
   - Social login integration
   - Session management
   - Refresh token rotation

---

## 📞 Support Resources

- **Supabase Docs**: https://supabase.com/docs
- **Express.js Docs**: https://expressjs.com/
- **Kotlin Coroutines**: https://kotlinlang.org/docs/coroutines-overview.html
- **JWT**: https://jwt.io/

---

## 📝 File Structure

```
AndroiStudioProjects/
├── backend/
│   ├── migrations/
│   │   └── 001_auth_setup.sql          # Database schema
│   ├── server.js                        # Express server
│   ├── package.json                     # Dependencies
│   └── .env                             # Configuration
│
├── web/
│   ├── login.html                       # Login page
│   └── signup.html                      # Signup page
│
└── app/src/main/java/com/example/expensemanager/
    ├── AuthViewModel.kt                 # Kotlin ViewModel
    └── config/
        └── SupabaseConfig.kt            # Configuration
```

---

**✅ Setup Complete!** Your authentication system is now ready for testing and deployment.

