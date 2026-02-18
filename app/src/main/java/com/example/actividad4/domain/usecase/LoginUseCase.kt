package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.repository.IUserRepository

class LoginUseCase(private val userRepository: IUserRepository) {

    suspend operator fun invoke(email: String, password: String): Result<User> {
        // Validaciones previas
        if (email.isBlank() || password.isBlank()) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "Email y contraseña son requeridos"
                )
            )
        }

        // Llamar al repositorio
        return when (val result = userRepository.login(email, password)) {
            is Result.Success -> {
                // Guardar usuario localmente después de login exitoso
                userRepository.saveUserLocally(result.data)
                result
            }
            is Result.Error -> result
            is Result.Loading -> result
        }
    }
}

