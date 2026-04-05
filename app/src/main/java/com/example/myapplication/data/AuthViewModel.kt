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

    fun resetState() {
        _authState.value = AuthState.Idle
    }

    fun signup(username: String, email: String, pass: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val newUser = User(id = email, username = username, email = email, password = pass)
            repository.gameDao.insertUser(newUser)
            _authState.value = AuthState.SignupComplete
        }
    }

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val user = repository.gameDao.getUserByEmail(email)

            if (user != null && user.password == pass) {
                _authState.value = AuthState.Success(user)
            } else {
                _authState.value = AuthState.Error("Invalid email or password.")
            }
        }
    }

    fun logout() {
        _authState.value = AuthState.Idle
    }
}