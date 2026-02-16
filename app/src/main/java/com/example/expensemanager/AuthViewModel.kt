package com.example.expensemanager

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import com.example.expensemanager.config.SupabaseConfig
import com.example.expensemanager.data.SupabaseClientManager
import java.util.UUID

/**
 * ViewModel for handling authentication operations
 * Manages login, signup, logout, and user session state
 */
class AuthViewModel : ViewModel() {

    // State Flow for authentication status
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    // State Flow for user data
    private val _userState = MutableStateFlow<UserState>(UserState.NotLoggedIn)
    val userState: StateFlow<UserState> = _userState.asStateFlow()

    // State Flow for loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // State Flow for error messages
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Session token
    private val _sessionToken = MutableStateFlow<String?>(null)
    val sessionToken: StateFlow<String?> = _sessionToken.asStateFlow()

    init {
        checkAuthStatus()
    }

    /**
     * Check current authentication status
     */
    fun checkAuthStatus() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Check if user has a stored session
                val sessionToken = sessionToken.value
                if (sessionToken != null) {
                    _userState.value = UserState.LoggedIn(userId = "user_id", email = "user@example.com")
                    _authState.value = AuthState.Authenticated
                } else {
                    _userState.value = UserState.NotLoggedIn
                    _authState.value = AuthState.Unauthenticated
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Login user with email and password
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                // Implementation for login
                _authState.value = AuthState.Authenticated
                _userState.value = UserState.LoggedIn(userId = "user_id", email = email)
                _sessionToken.value = "session_token"
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "Login failed")
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Sign up user with email and password
     */
    fun signup(email: String, password: String, fullName: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                // Implementation for signup
                _authState.value = AuthState.Authenticated
                _userState.value = UserState.LoggedIn(userId = "user_id", email = email)
                _sessionToken.value = "session_token"
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "Signup failed")
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Logout user
     */
    fun logout() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Implementation for logout
                _authState.value = AuthState.Unauthenticated
                _userState.value = UserState.NotLoggedIn
                _sessionToken.value = null
            } catch (e: Exception) {
                _errorMessage.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Placeholder for Google Sign-In
     */
    fun signInWithGoogle() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                // Google OAuth implementation
                _authState.value = AuthState.Authenticated
                _userState.value = UserState.LoggedIn(userId = "user_id", email = "user@google.com")
                _sessionToken.value = "session_token"
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "Google sign-in failed")
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Placeholder for GitHub Sign-In
     */
    fun signInWithGitHub() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                // GitHub OAuth implementation
                _authState.value = AuthState.Authenticated
                _userState.value = UserState.LoggedIn(userId = "user_id", email = "user@github.com")
                _sessionToken.value = "session_token"
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "GitHub sign-in failed")
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Reset password
     */
    fun resetPassword(email: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                // Implementation for password reset
                _authState.value = AuthState.PasswordResetSent
            } catch (e: Exception) {
                _errorMessage.value = e.message
                _authState.value = AuthState.Error(e.message ?: "Password reset failed")
            } finally {
                _isLoading.value = false
            }
        }
    }
}

/**
 * Authentication state
 */
sealed class AuthState {
    object Idle : AuthState()
    object Authenticated : AuthState()
    object Unauthenticated : AuthState()
    object PasswordResetSent : AuthState()
    data class Error(val message: String) : AuthState()
}

/**
 * User state
 */
sealed class UserState {
    object NotLoggedIn : UserState()
    data class LoggedIn(val userId: String, val email: String) : UserState()
}
