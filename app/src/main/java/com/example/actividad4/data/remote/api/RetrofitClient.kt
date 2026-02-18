package com.example.actividad4.data.remote.api

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Factory para crear instancia de Retrofit
 *
 * NOTA IMPORTANTE - TODO FASE 3:
 * Configura la BASE_URL con tu API real en BuildConfig o como string constante
 *
 * Opciones:
 * 1. URL local (para desarrollo con MockWebServer):
 *    BASE_URL = "http://localhost:8000/"
 *
 * 2. URL remota (API de producción):
 *    BASE_URL = "https://api.alkewallet.com/v1/"
 *
 * 3. Desde BuildConfig:
 *    BASE_URL = BuildConfig.API_BASE_URL
 */
object RetrofitClient {

    // TODO: Cambiar a URL real
    private const val BASE_URL = "http://localhost:8000/"

    // Timeout configuration
    private const val CONNECT_TIMEOUT = 30L
    private const val READ_TIMEOUT = 30L
    private const val WRITE_TIMEOUT = 30L

    private var retrofit: Retrofit? = null

    /**
     * Obtener instancia de Retrofit (Singleton)
     */
    fun getInstance(): Retrofit {
        if (retrofit == null) {
            retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(getOkHttpClient())
                .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
                .build()
        }
        return retrofit!!
    }

    /**
     * Obtener instancia de ApiService
     */
    fun getApiService(): ApiService {
        return getInstance().create(ApiService::class.java)
    }

    /**
     * Crear OkHttpClient con interceptores y configuración
     */
    private fun getOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor(getLoggingInterceptor())
            .addInterceptor(getAuthInterceptor())
            .build()
    }

    /**
     * Logging interceptor (solo en DEBUG)
     */
    private fun getLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY // BODY, HEADERS, BASIC
        }
    }

    /**
     * Auth interceptor para agregar token automáticamente
     * TODO FASE 3: Implementar token management
     */
    private fun getAuthInterceptor(): okhttp3.Interceptor {
        return okhttp3.Interceptor { chain ->
            val originalRequest = chain.request()

            // TODO: Obtener token desde SharedPreferences/DataStore
            val token = "" // getTokenFromStorage()

            val requestBuilder = originalRequest.newBuilder()
            if (token.isNotEmpty()) {
                requestBuilder.addHeader("Authorization", "Bearer $token")
            }

            chain.proceed(requestBuilder.build())
        }
    }

    /**
     * Reset Retrofit (útil para testing)
     */
    fun reset() {
        retrofit = null
    }
}

