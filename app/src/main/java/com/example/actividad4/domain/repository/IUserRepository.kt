package com.example.actividad4.domain.repository

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User

interface IUserRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun getProfile(userId: String): Result<User>
    suspend fun updateProfile(user: User): Result<User>
    suspend fun saveUserLocally(user: User): Result<Unit>
    suspend fun getCurrentUserLocally(): Result<User?>
    suspend fun logout(): Result<Unit>
}
