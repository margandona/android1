package com.example.actividad4.presentation.signup

import com.example.actividad4.domain.model.User

sealed class SignupState {
    object Idle : SignupState()
    object Loading : SignupState()
    data class Success(val user: User) : SignupState()
    data class Error(val message: String) : SignupState()
    data class ValidationError(
        val nameError: String? = null,
        val emailError: String? = null,
        val passwordError: String? = null
    ) : SignupState()
}

