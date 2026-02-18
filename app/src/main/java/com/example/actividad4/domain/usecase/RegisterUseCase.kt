package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.repository.IUserRepository

class RegisterUseCase(private val userRepository: IUserRepository) {

    suspend operator fun invoke(name: String, email: String, password: String): Result<User> {
        // Validaciones
        if (name.isBlank()) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "El nombre es requerido"
                )
            )
        }

        if (email.isBlank() || !email.contains("@")) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "Email inválido"
                )
            )
        }

        if (password.length < 6) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "La contraseña debe tener al menos 6 caracteres"
                )
            )
        }

        // Llamar al repositorio
        return when (val result = userRepository.register(name, email, password)) {
            is Result.Success -> {
                // Guardar usuario localmente después de registro exitoso
                userRepository.saveUserLocally(result.data)
                result
            }
            is Result.Error -> result
            is Result.Loading -> result
        }
    }
}

