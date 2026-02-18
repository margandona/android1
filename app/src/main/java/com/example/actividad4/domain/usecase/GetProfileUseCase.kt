package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.repository.IUserRepository

class GetProfileUseCase(private val userRepository: IUserRepository) {

    suspend operator fun invoke(userId: String): Result<User> {
        return userRepository.getProfile(userId)
    }

    // Obtener perfil desde cache local
    suspend fun getLocalProfile(): Result<User?> {
        return userRepository.getCurrentUserLocally()
    }
}

