package com.example.actividad4.domain.usecase

class ValidateEmailUseCase {

    operator fun invoke(email: String): Boolean {
        if (email.isBlank()) return false

        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
        return emailRegex.matches(email)
    }

    fun getErrorMessage(email: String): String? {
        return when {
            email.isBlank() -> "El email es requerido"
            !email.contains("@") -> "El email debe contener @"
            !invoke(email) -> "Email inválido"
            else -> null
        }
    }
}

