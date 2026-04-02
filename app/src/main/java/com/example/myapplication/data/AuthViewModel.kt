package com.example.myapplication.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: GameRepository) : ViewModel() {

    // States to let the UI know what's happening
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun login(email: String, passwordHash: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            val user = repository.loginUser(email, passwordHash)
            if (user != null) {
                _authState.value = AuthState.Success(user)
            } else {
                _authState.value = AuthState.Error("Invalid email or password")
            }
        }
    }

    fun signup(username: String, email: String, passwordHash: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            val newUser = User(username = username, email = email, passwordHash = passwordHash)
            val success = repository.registerUser(newUser)
            if (success) {
                _authState.value = AuthState.SignupComplete
            } else {
                _authState.value = AuthState.Error("Email already exists")
            }
        }
    }

    fun resetState() {
        _authState.value = AuthState.Idle
    }
}

// A simple way to represent the different states of the authentication process
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: User) : AuthState()
    object SignupComplete : AuthState()
    data class Error(val message: String) : AuthState()
}