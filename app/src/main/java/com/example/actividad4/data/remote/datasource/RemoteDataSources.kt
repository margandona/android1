package com.example.actividad4.data.remote.datasource

import com.example.actividad4.data.remote.api.ApiService
import com.example.actividad4.data.remote.dto.LoginRequest
import com.example.actividad4.data.remote.dto.RegisterRequest
import com.example.actividad4.data.remote.dto.TransactionRequest
import com.example.actividad4.data.remote.mapper.toDomain
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.User

/**
 * Data Source remoto usando Retrofit
 * Implementa las llamadas HTTP a la API
 */
class UserRemoteDataSource(private val apiService: ApiService) {

    /**
     * Realizar login contra la API
     * TODO FASE 3: Conectar con API real y guardar token
     */
    suspend fun login(email: String, password: String): User {
        val request = LoginRequest(email, password)
        val response = apiService.login(request)

        // Verificar si login fue exitoso
        if (!response.success || response.user == null) {
            throw Exception(response.message ?: "Login failed")
        }

        // TODO: Guardar token en SharedPreferences/DataStore
        // saveToken(response.token)

        return response.user.toDomain()
    }

    /**
     * Registrar nuevo usuario en API
     * TODO FASE 3: Conectar con API real y guardar token
     */
    suspend fun register(name: String, email: String, password: String): User {
        val request = RegisterRequest(name, email, password)
        val response = apiService.register(request)

        // Verificar si registro fue exitoso
        if (!response.success || response.user == null) {
            throw Exception(response.message ?: "Registration failed")
        }

        // TODO: Guardar token en SharedPreferences/DataStore
        // saveToken(response.token)

        return response.user.toDomain()
    }

    /**
     * Obtener perfil del usuario autenticado
     * TODO FASE 3: Obtener token del storage y pasar a API
     */
    suspend fun getProfile(token: String): User {
        val userDto = apiService.getProfile("Bearer $token")
        return userDto.toDomain()
    }
}

/**
 * Data Source remoto para transacciones
 * Implementa las llamadas HTTP a la API
 */
class TransactionRemoteDataSource(private val apiService: ApiService) {

    /**
     * Obtener lista de transacciones del usuario
     * TODO FASE 3: Obtener token del storage
     */
    suspend fun getTransactions(token: String): List<Transaction> {
        val response = apiService.getTransactions("Bearer $token")

        if (!response.success) {
            throw Exception(response.message ?: "Failed to get transactions")
        }

        return response.data.map { it.toDomain() }
    }

    /**
     * Crear nueva transacción
     * TODO FASE 3: Obtener token del storage
     */
    suspend fun createTransaction(
        token: String,
        type: String,
        amount: Double,
        description: String,
        recipientName: String? = null,
        recipientEmail: String? = null
    ): Transaction {
        val request = TransactionRequest(
            type = type,
            amount = amount,
            description = description,
            recipientName = recipientName,
            recipientEmail = recipientEmail
        )

        val response = apiService.createTransaction("Bearer $token", request)
        return response.toDomain()
    }
}

