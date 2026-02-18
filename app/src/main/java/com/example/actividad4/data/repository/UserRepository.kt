package com.example.actividad4.data.repository

import com.example.actividad4.domain.model.AppException
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.repository.IUserRepository
import com.example.actividad4.data.remote.datasource.UserRemoteDataSource
import kotlinx.coroutines.delay
import java.util.Date

/**
 * Implementación de UserRepository usando Retrofit (RemoteDataSource)
 * TODO FASE 2: Integrar LocalDataSource (Room) para offline-first
 */
class UserRepository(
    private val remoteDataSource: UserRemoteDataSource
) : IUserRepository {

    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            // Simular delay de red
            delay(1000)

            // TODO FASE 3: Llamar a remoteDataSource.login(email, password)
            // Mock: validar credenciales básicas
            if (email == "andrea@alkewallet.com" && password == "123456") {
                val user = User(
                    id = "demo-user",
                    name = "Andrea",
                    email = email,
                    balance = 5000.0,
                    profileImageUrl = "https://picsum.photos/200",
                    createdAt = Date()
                )

                // TODO FASE 2: Guardar en Room (localDataSource.saveUser(user))

                Result.Success(user)
            } else {
                Result.Error(AppException.Unauthorized)
            }
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> {
        return try {
            delay(1000)

            // TODO FASE 3: Llamar a remoteDataSource.register(...)
            // Mock: crear usuario
            val user = User(
                id = "user-${System.currentTimeMillis()}",
                name = name,
                email = email,
                balance = 0.0,
                profileImageUrl = "https://picsum.photos/200",
                createdAt = Date()
            )

            // TODO FASE 2: Guardar en Room

            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }

    override suspend fun getProfile(userId: String): Result<User> {
        return try {
            // TODO FASE 2: Leer de Room primero (offline-first)
            delay(500)

            // Mock data
            val user = User(
                id = userId,
                name = "Andrea",
                email = "andrea@alkewallet.com",
                balance = 5000.0,
                profileImageUrl = "https://picsum.photos/200",
                createdAt = Date()
            )

            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }

    override suspend fun updateProfile(user: User): Result<User> {
        return try {
            delay(500)

            // TODO FASE 2: Actualizar en Room
            // TODO FASE 3: Actualizar en servidor

            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }

    override suspend fun saveUserLocally(user: User): Result<Unit> {
        return try {
            // TODO FASE 2: Implementar con Room
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(AppException.DatabaseError(e.message ?: "Error al guardar"))
        }
    }

    override suspend fun getCurrentUserLocally(): Result<User?> {
        return try {
            // TODO FASE 2: Leer desde Room
            Result.Success(null)
        } catch (e: Exception) {
            Result.Error(AppException.DatabaseError(e.message ?: "Error al leer"))
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            // TODO FASE 2: Limpiar Room
            // TODO FASE 3: Invalidar token en servidor

            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error al cerrar sesión"))
        }
    }
}

