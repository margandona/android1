package com.example.actividad4.domain.model

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: AppException) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

sealed class AppException(override val message: String) : Exception(message) {
    object NoInternet : AppException("No hay conexión a internet")
    object Timeout : AppException("Tiempo de espera agotado")
    data class ServerError(val code: Int, override val message: String) : AppException(message)
    object Unauthorized : AppException("Credenciales inválidas")
    object NotFound : AppException("Recurso no encontrado")
    data class ValidationError(override val message: String) : AppException(message)
    data class DatabaseError(override val message: String) : AppException(message)
    data class Unknown(override val message: String) : AppException(message)
}

