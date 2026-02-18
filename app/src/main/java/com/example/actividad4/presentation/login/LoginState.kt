package com.example.actividad4.presentation.login

import com.example.actividad4.domain.model.User

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: User) : LoginState()
    data class Error(val message: String) : LoginState()
    data class ValidationError(val emailError: String? = null, val passwordError: String? = null) : LoginState()
}

