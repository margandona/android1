package com.example.actividad4.domain.usecase

class ValidatePasswordUseCase {

    companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }

    operator fun invoke(password: String): Boolean {
        return password.length >= MIN_PASSWORD_LENGTH
    }

    fun getErrorMessage(password: String): String? {
        return when {
            password.isBlank() -> "La contraseña es requerida"
            password.length < MIN_PASSWORD_LENGTH -> "La contraseña debe tener al menos $MIN_PASSWORD_LENGTH caracteres"
            else -> null
        }
    }
}

