# Expense Manager Backend

Backend API service for the Expense Manager Android application with Supabase integration.

## Features

- ✅ User authentication (signup, login, logout)
- ✅ JWT-based session management
- ✅ Email and password validation
- ✅ Bcrypt password hashing
- ✅ Row-Level Security (RLS) with Supabase
- ✅ RESTful API endpoints
- ✅ CORS support
- ✅ Security headers (Helmet)
- ✅ Input validation and sanitization
- ✅ Error handling and logging

## Prerequisites

- Node.js v16 or higher
- npm v7 or higher
- Supabase project account
- PostgreSQL database (via Supabase)

## Installation

### 1. Clone/Setup Project

```bash
cd backend
```

### 2. Install Dependencies

```bash
npm install
```

### 3. Configure Environment Variables

Create or update `.env` file:

```env
# Supabase Configuration
SUPABASE_URL=https://metrerlzfawogjjxuubj.supabase.co
SUPABASE_ANON_KEY=your_anon_key_here
SUPABASE_SERVICE_ROLE_KEY=your_service_role_key_here

# Server Configuration
PORT=3000
NODE_ENV=development
HOST=localhost

# JWT Configuration
JWT_SECRET=your_jwt_secret_key_change_in_production
JWT_EXPIRY=24h

# CORS Configuration
CORS_ORIGIN=*
```

### 4. Setup Database

Run the SQL migration in Supabase:

```bash
# Copy the entire content of migrations/001_auth_setup.sql
# Go to Supabase SQL Editor and paste/run it
```

## Usage

### Development Mode

```bash
npm run dev
```

Uses nodemon for auto-reload on file changes.

### Production Mode

```bash
npm start
```

## API Endpoints

### Authentication Endpoints

#### Sign Up
```http
POST /api/auth/signup
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "SecurePassword123",
  "fullName": "John Doe",
  "phone": "+1-555-000-0000"
}
```

**Response (201):**
```json
{
  "success": true,
  "message": "Account created successfully",
  "user": {
    "id": "uuid",
    "email": "user@example.com",
    "fullName": "John Doe",
    "phone": "+1-555-000-0000",
    "currencyPreference": "USD"
  },
  "token": "jwt_token_here",
  "expiresIn": "24h"
}
```

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "SecurePassword123"
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Login successful",
  "user": {
    "id": "uuid",
    "email": "user@example.com",
    "fullName": "John Doe",
    "phone": "+1-555-000-0000",
    "currencyPreference": "USD",
    "createdAt": "2024-02-12T10:30:00Z"
  },
  "token": "jwt_token_here",
  "session": { /* session data */ },
  "expiresIn": "24h"
}
```

#### Logout
```http
POST /api/auth/logout
```

**Response (200):**
```json
{
  "success": true,
  "message": "Logout successful"
}
```

#### Verify Token
```http
POST /api/auth/verify-token
Authorization: Bearer jwt_token_here
```

**Response (200):**
```json
{
  "success": true,
  "message": "Token is valid",
  "user": {
    "userId": "uuid",
    "email": "user@example.com"
  }
}
```

#### Get User Profile
```http
GET /api/auth/user/:userId
```

**Response (200):**
```json
{
  "success": true,
  "user": {
    "id": "uuid",
    "email": "user@example.com",
    "fullName": "John Doe",
    "phone": "+1-555-000-0000",
    "avatarUrl": null,
    "currencyPreference": "USD",
    "createdAt": "2024-02-12T10:30:00Z",
    "updatedAt": "2024-02-12T10:30:00Z"
  }
}
```

#### Update User Profile
```http
PUT /api/auth/user/:userId
Content-Type: application/json

{
  "fullName": "John Updated",
  "phone": "+1-555-111-1111",
  "currencyPreference": "EUR"
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Profile updated successfully",
  "user": {
    "id": "uuid",
    "email": "user@example.com",
    "fullName": "John Updated",
    "phone": "+1-555-111-1111",
    "currencyPreference": "EUR"
  }
}
```

### Health Check Endpoints

#### Server Health
```http
GET /health
```

**Response (200):**
```json
{
  "status": "OK",
  "timestamp": "2024-02-12T10:30:00Z",
  "uptime": 3600.5
}
```

#### API Health
```http
GET /api/health
```

**Response (200):**
```json
{
  "success": true,
  "message": "API is running",
  "version": "1.0.0"
}
```

## Error Responses

### Validation Error (400)
```json
{
  "success": false,
  "errors": [
    {
      "field": "email",
      "message": "Please provide a valid email address"
    },
    {
      "field": "password",
      "message": "Password must be at least 8 characters long"
    }
  ]
}
```

### Authentication Error (401)
```json
{
  "success": false,
  "message": "Invalid email or password"
}
```

### Conflict Error (409)
```json
{
  "success": false,
  "message": "Email already registered. Please login or use a different email."
}
```

### Server Error (500)
```json
{
  "success": false,
  "message": "Server error during registration. Please try again."
}
```

## Password Requirements

- Minimum 8 characters
- At least one uppercase letter (A-Z)
- At least one lowercase letter (a-z)
- At least one number (0-9)

Example valid passwords:
- `MyPassword123`
- `SecurePass456`
- `Test@Pass789`

Example invalid passwords:
- `password` (no uppercase, no numbers)
- `PASSWORD123` (no lowercase)
- `Pass` (too short)
- `password123` (no uppercase)

## Testing

### Run Tests
```bash
npm test
```

Or run the authentication test suite:
```bash
node test-auth.js
```

This will test:
- ✓ Server health
- ✓ User signup
- ✓ User login
- ✓ Get profile
- ✓ Update profile
- ✓ Token verification
- ✓ Invalid credentials rejection
- ✓ Email validation
- ✓ Password validation

### Manual Testing with cURL

**Signup:**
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

**Login:**
```bash
curl -X POST http://localhost:3000/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "TestPassword123"
  }'
```

## Security Features

- ✅ Bcrypt password hashing (salt rounds: 10)
- ✅ JWT token validation
- ✅ CORS protection
- ✅ Helmet security headers
- ✅ Input validation and sanitization
- ✅ SQL injection prevention (Supabase parameterization)
- ✅ XSS protection
- ✅ CSRF token ready
- ✅ Rate limiting ready (implement in production)
- ✅ Row-Level Security (RLS) at database level

## Project Structure

```
backend/
├── server.js                # Main Express application
├── package.json             # Dependencies
├── .env                     # Environment variables
├── test-auth.js             # Test suite
└── migrations/
    └── 001_auth_setup.sql   # Database schema
```

## Dependencies

- **express** - Web framework
- **cors** - Cross-Origin Resource Sharing
- **helmet** - Security headers
- **dotenv** - Environment variables
- **bcryptjs** - Password hashing
- **jsonwebtoken** - JWT tokens
- **@supabase/supabase-js** - Supabase client
- **express-validator** - Input validation

## Environment Variables

| Variable | Description | Example |
|----------|-------------|---------|
| SUPABASE_URL | Supabase project URL | https://project.supabase.co |
| SUPABASE_ANON_KEY | Anonymous key for client | eyJhbG... |
| SUPABASE_SERVICE_ROLE_KEY | Service role key | eyJhbG... |
| PORT | Server port | 3000 |
| NODE_ENV | Environment | development |
| HOST | Server host | localhost |
| JWT_SECRET | JWT signing key | your_secret |
| JWT_EXPIRY | Token expiration | 24h |
| CORS_ORIGIN | Allowed CORS origin | * |

## Deployment

### Heroku
```bash
# Set environment variables
heroku config:set SUPABASE_URL=...
heroku config:set SUPABASE_ANON_KEY=...
heroku config:set JWT_SECRET=your_production_secret

# Deploy
git push heroku main
```

### Vercel
```bash
# Set environment variables in vercel.json or dashboard
# Deploy
vercel
```

### DigitalOcean
```bash
# Build and push Docker image
docker build -t expense-manager-backend .
docker push your-registry/expense-manager-backend

# Deploy
doctl apps create --spec app.yaml
```

## Troubleshooting

### Port Already in Use
```bash
# Find and kill process on port 3000
# macOS/Linux:
lsof -i :3000
kill -9 <PID>

# Windows:
netstat -ano | findstr :3000
taskkill /PID <PID> /F
```

### Cannot Connect to Supabase
- Verify SUPABASE_URL and SUPABASE_ANON_KEY
- Check internet connection
- Ensure Supabase project is active
- Verify database tables are created

### JWT Token Errors
- Token may have expired
- Secret key mismatch
- Token format incorrect
- Token not included in Authorization header

## Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## License

MIT License - See LICENSE file for details

## Support

For issues and questions:
- Check documentation in `AUTHENTICATION_SETUP_GUIDE.md`
- Review API responses for error details
- Check server logs for debugging
- Contact support through GitHub issues

---

**Happy coding!** 🚀

