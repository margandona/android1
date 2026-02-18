package com.example.actividad4.data.remote.api

import com.example.actividad4.data.remote.dto.LoginRequest
import com.example.actividad4.data.remote.dto.LoginResponse
import com.example.actividad4.data.remote.dto.RegisterRequest
import com.example.actividad4.data.remote.dto.RegisterResponse
import com.example.actividad4.data.remote.dto.TransactionListResponse
import com.example.actividad4.data.remote.dto.TransactionRequest
import com.example.actividad4.data.remote.dto.TransactionResponse
import com.example.actividad4.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

/**
 * API Service para Retrofit
 * Define todos los endpoints de la API
 *
 * TODO FASE 3: Actualizar BASE_URL con la API real
 * BASE_URL = "https://api.alkewallet.com/v1/"
 */
interface ApiService {

    // ===== AUTENTICACIÓN =====

    /**
     * Endpoint: POST /auth/login
     * Realiza login del usuario
     */
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    /**
     * Endpoint: POST /auth/register
     * Registra un nuevo usuario
     */
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse

    // ===== PERFIL USUARIO =====

    /**
     * Endpoint: GET /profile
     * Obtiene el perfil del usuario autenticado
     */
    @GET("profile")
    suspend fun getProfile(
        @Header("Authorization") token: String
    ): UserDto

    // ===== TRANSACCIONES =====

    /**
     * Endpoint: GET /transactions
     * Obtiene la lista de transacciones del usuario
     */
    @GET("transactions")
    suspend fun getTransactions(
        @Header("Authorization") token: String
    ): TransactionListResponse

    /**
     * Endpoint: POST /transactions
     * Crea una nueva transacción
     */
    @POST("transactions")
    suspend fun createTransaction(
        @Header("Authorization") token: String,
        @Body request: TransactionRequest
    ): TransactionResponse
}

