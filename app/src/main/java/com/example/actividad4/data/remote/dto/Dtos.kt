package com.example.actividad4.data.remote.dto

import com.google.gson.annotations.SerializedName

// ===== AUTENTICACIÓN =====

data class LoginRequest(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class LoginResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("token")
    val token: String? = null,
    @SerializedName("user")
    val user: UserDto? = null
)

data class RegisterRequest(
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class RegisterResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("token")
    val token: String? = null,
    @SerializedName("user")
    val user: UserDto? = null
)

// ===== USUARIO =====

data class UserDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("balance")
    val balance: Double = 0.0,
    @SerializedName("profileImageUrl")
    val profileImageUrl: String? = null,
    @SerializedName("createdAt")
    val createdAt: String? = null,
    @SerializedName("isActive")
    val isActive: Boolean = true
)

// ===== TRANSACCIONES =====

data class TransactionRequest(
    @SerializedName("type")
    val type: String, // SEND, REQUEST, RECEIVED
    @SerializedName("amount")
    val amount: Double,
    @SerializedName("description")
    val description: String,
    @SerializedName("recipientName")
    val recipientName: String? = null,
    @SerializedName("recipientEmail")
    val recipientEmail: String? = null
)

data class TransactionResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("userId")
    val userId: String,
    @SerializedName("type")
    val type: String,
    @SerializedName("amount")
    val amount: Double,
    @SerializedName("description")
    val description: String,
    @SerializedName("date")
    val date: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("recipientName")
    val recipientName: String? = null,
    @SerializedName("recipientEmail")
    val recipientEmail: String? = null
)

data class TransactionListResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("data")
    val data: List<TransactionResponse>,
    @SerializedName("message")
    val message: String? = null
)

// ===== RESPUESTA GENÉRICA =====

data class ApiResponse<T>(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("data")
    val data: T? = null,
    @SerializedName("message")
    val message: String? = null,
    @SerializedName("error")
    val error: String? = null
)

