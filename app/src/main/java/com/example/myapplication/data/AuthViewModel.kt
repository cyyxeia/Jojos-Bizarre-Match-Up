package com.example.myapplication.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object SignupComplete : AuthState()
    data class Success(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel(private val repository: GameRepository) : ViewModel() {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    // Temporary "Database" in memory to store your registered account
    private var registeredUser: User? = null
    private var registeredPassword = ""

    fun resetState() {
        _authState.value = AuthState.Idle
    }

    fun signup(username: String, email: String, pass: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            // Save the credentials so we can check them later
            registeredUser = User(id = "1", username = username, email = email)
            registeredPassword = pass

            _authState.value = AuthState.SignupComplete
        }
    }

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading

            // THE CRITICAL CHECK: Matches current input against registered data
            if (registeredUser != null && email == registeredUser?.email && pass == registeredPassword) {
                _authState.value = AuthState.Success(registeredUser!!)
            } else {
                // If it doesn't match, throw the error instead of logging in
                _authState.value = AuthState.Error("Invalid email or password.")
            }
        }
    }

    fun logout() {
        _authState.value = AuthState.Idle
    }
}