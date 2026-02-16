#!/usr/bin/env node

/**
 * Quick Authentication Test Script
 * Tests all authentication endpoints and workflows
 */

const http = require('http');
const https = require('https');

const API_URL = 'http://localhost:3000';
const TEST_EMAIL = `test_${Date.now()}@example.com`;
const TEST_PASSWORD = 'TestPassword123';
const TEST_NAME = 'Test User';

// ANSI Colors for console output
const colors = {
  reset: '\x1b[0m',
  green: '\x1b[32m',
  red: '\x1b[31m',
  yellow: '\x1b[33m',
  blue: '\x1b[34m',
  cyan: '\x1b[36m'
};

function log(message, type = 'info') {
  const timestamp = new Date().toLocaleTimeString();
  const prefix = {
    'success': `${colors.green}✓${colors.reset}`,
    'error': `${colors.red}✗${colors.reset}`,
    'info': `${colors.blue}ℹ${colors.reset}`,
    'test': `${colors.cyan}◆${colors.reset}`,
    'warn': `${colors.yellow}⚠${colors.reset}`
  }[type] || '•';

  console.log(`[${timestamp}] ${prefix} ${message}`);
}

function request(method, path, data = null) {
  return new Promise((resolve, reject) => {
    const url = new URL(API_URL + path);
    const options = {
      hostname: url.hostname,
      port: url.port,
      path: url.pathname + url.search,
      method: method,
      headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
      }
    };

    const req = http.request(options, (res) => {
      let responseData = '';

      res.on('data', (chunk) => {
        responseData += chunk;
      });

      res.on('end', () => {
        try {
          const parsed = JSON.parse(responseData);
          resolve({
            status: res.statusCode,
            headers: res.headers,
            body: parsed
          });
        } catch (e) {
          resolve({
            status: res.statusCode,
            headers: res.headers,
            body: responseData
          });
        }
      });
    });

    req.on('error', reject);

    if (data) {
      req.write(JSON.stringify(data));
    }

    req.end();
  });
}

async function runTests() {
  console.log(`
╔════════════════════════════════════════════════════════════╗
║   Expense Manager - Authentication Test Suite             ║
╠════════════════════════════════════════════════════════════╣
║ Testing all authentication endpoints and workflows         ║
╚════════════════════════════════════════════════════════════╝
  `);

  let testsPassed = 0;
  let testsFailed = 0;

  try {
    // Test 1: Health Check
    log('Testing server health...', 'test');
    let response = await request('GET', '/api/health');
    if (response.status === 200 && response.body.success) {
      log('✓ Server is running and healthy', 'success');
      testsPassed++;
    } else {
      log('✗ Health check failed', 'error');
      testsFailed++;
      throw new Error('Server not responding');
    }

    // Test 2: Signup
    log('Testing user signup...', 'test');
    const signupData = {
      email: TEST_EMAIL,
      password: TEST_PASSWORD,
      fullName: TEST_NAME,
      phone: '+1-555-000-0000'
    };

    response = await request('POST', '/api/auth/signup', signupData);
    let authToken = null;
    let userId = null;

    if (response.status === 201 && response.body.success) {
      log(`✓ User created: ${response.body.user.email}`, 'success');
      authToken = response.body.token;
      userId = response.body.user.id;
      testsPassed++;
    } else {
      log(`✗ Signup failed: ${response.body.message}`, 'error');
      testsFailed++;
    }

    if (!authToken) {
      throw new Error('No auth token received');
    }

    // Test 3: Login
    log('Testing user login...', 'test');
    const loginData = {
      email: TEST_EMAIL,
      password: TEST_PASSWORD
    };

    response = await request('POST', '/api/auth/login', loginData);
    if (response.status === 200 && response.body.success) {
      log(`✓ User logged in successfully`, 'success');
      testsPassed++;
    } else {
      log(`✗ Login failed: ${response.body.message}`, 'error');
      testsFailed++;
    }

    // Test 4: Get User Profile
    if (userId) {
      log('Testing get user profile...', 'test');
      response = await request('GET', `/api/auth/user/${userId}`);
      if (response.status === 200 && response.body.success) {
        log(`✓ User profile retrieved: ${response.body.user.fullName}`, 'success');
        testsPassed++;
      } else {
        log(`✗ Get profile failed`, 'error');
        testsFailed++;
      }
    }

    // Test 5: Update User Profile
    if (userId) {
      log('Testing update user profile...', 'test');
      const updateData = {
        fullName: 'Updated User Name',
        phone: '+1-555-111-1111',
        currencyPreference: 'EUR'
      };

      response = await request('PUT', `/api/auth/user/${userId}`, updateData);
      if (response.status === 200 && response.body.success) {
        log(`✓ User profile updated successfully`, 'success');
        testsPassed++;
      } else {
        log(`✗ Update profile failed`, 'error');
        testsFailed++;
      }
    }

    // Test 6: Verify Token
    if (authToken) {
      log('Testing token verification...', 'test');
      const options = {
        hostname: 'localhost',
        port: 3000,
        path: '/api/auth/verify-token',
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${authToken}`
        }
      };

      response = await new Promise((resolve, reject) => {
        const req = http.request(options, (res) => {
          let data = '';
          res.on('data', chunk => data += chunk);
          res.on('end', () => {
            try {
              resolve({
                status: res.statusCode,
                body: JSON.parse(data)
              });
            } catch (e) {
              resolve({
                status: res.statusCode,
                body: data
              });
            }
          });
        });
        req.on('error', reject);
        req.end();
      });

      if (response.status === 200 && response.body.success) {
        log(`✓ Token verification successful`, 'success');
        testsPassed++;
      } else {
        log(`✗ Token verification failed`, 'error');
        testsFailed++;
      }
    }

    // Test 7: Invalid Password Login
    log('Testing invalid password rejection...', 'test');
    const invalidLoginData = {
      email: TEST_EMAIL,
      password: 'WrongPassword123'
    };

    response = await request('POST', '/api/auth/login', invalidLoginData);
    if (response.status === 401) {
      log(`✓ Invalid credentials correctly rejected`, 'success');
      testsPassed++;
    } else {
      log(`✗ Invalid credentials not rejected`, 'error');
      testsFailed++;
    }

    // Test 8: Invalid Email Format
    log('Testing invalid email rejection...', 'test');
    const invalidEmailData = {
      email: 'not-an-email',
      password: 'SomePassword123',
      fullName: 'Test User'
    };

    response = await request('POST', '/api/auth/signup', invalidEmailData);
    if (response.status === 400 && response.body.errors) {
      log(`✓ Invalid email correctly rejected`, 'success');
      testsPassed++;
    } else {
      log(`✗ Invalid email not rejected properly`, 'error');
      testsFailed++;
    }

    // Test 9: Weak Password Rejection
    log('Testing weak password rejection...', 'test');
    const weakPasswordData = {
      email: `weak_${Date.now()}@example.com`,
      password: 'weak',
      fullName: 'Test User'
    };

    response = await request('POST', '/api/auth/signup', weakPasswordData);
    if (response.status === 400 && response.body.errors) {
      log(`✓ Weak password correctly rejected`, 'success');
      testsPassed++;
    } else {
      log(`✗ Weak password not rejected properly`, 'error');
      testsFailed++;
    }

  } catch (error) {
    log(`Fatal error: ${error.message}`, 'error');
    testsFailed++;
  }

  // Summary
  console.log(`
╔════════════════════════════════════════════════════════════╗
║   Test Summary                                             ║
╠════════════════════════════════════════════════════════════╣
║ ${colors.green}Tests Passed: ${testsPassed}${colors.reset}
║ ${colors.red}Tests Failed: ${testsFailed}${colors.reset}
║ Total Tests: ${testsPassed + testsFailed}
║ Success Rate: ${Math.round((testsPassed / (testsPassed + testsFailed)) * 100)}%
╚════════════════════════════════════════════════════════════╝
  `);

  process.exit(testsFailed > 0 ? 1 : 0);
}

// Run tests
runTests().catch(error => {
  log(`Test suite error: ${error.message}`, 'error');
  process.exit(1);
});

