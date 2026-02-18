package com.example.actividad4.data.remote.api

import com.example.actividad4.domain.model.AppException
import com.example.actividad4.domain.model.Result
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

/**
 * Wrapper seguro para llamadas a la API
 * Maneja excepciones comunes y mapea a AppException
 */
suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): Result<T> {
    return try {
        val result = apiCall()
        Result.Success(result)
    } catch (throwable: Throwable) {
        when (throwable) {
            // No hay conexión a internet
            is IOException -> {
                Result.Error(AppException.NoInternet)
            }
            // Timeout
            is SocketTimeoutException -> {
                Result.Error(AppException.Timeout)
            }
            // Error HTTP (4xx, 5xx)
            is HttpException -> {
                when (throwable.code()) {
                    401 -> Result.Error(AppException.Unauthorized)
                    404 -> Result.Error(AppException.NotFound)
                    in 500..599 -> Result.Error(
                        AppException.ServerError(
                            throwable.code(),
                            "Server error: ${throwable.message()}"
                        )
                    )
                    else -> Result.Error(
                        AppException.ServerError(
                            throwable.code(),
                            throwable.message()
                        )
                    )
                }
            }
            // Error desconocido
            else -> {
                Result.Error(
                    AppException.Unknown(
                        throwable.message ?: "Unknown error occurred"
                    )
                )
            }
        }
    }
}

