package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.AppException
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.repository.IUserRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import java.util.Date

/**
 * Unit tests para LoginUseCase
 */
class LoginUseCaseTest {

    private lateinit var userRepository: IUserRepository
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setup() {
        userRepository = mock()
        loginUseCase = LoginUseCase(userRepository)
    }

    @Test
    fun `login con credenciales válidas retorna Success`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val password = "123456"
        val expectedUser = User(
            id = "user-1",
            name = "Andrea",
            email = email,
            balance = 5000.0,
            createdAt = Date()
        )

        whenever(userRepository.login(email, password))
            .thenReturn(Result.Success(expectedUser))

        // When
        val result = loginUseCase(email, password)

        // Then
        assertTrue(result is Result.Success)
        assertEquals(expectedUser, (result as Result.Success).data)
    }

    @Test
    fun `login con email inválido retorna Error`() = runTest {
        // Given
        val invalidEmail = "invalid-email"
        val password = "123456"

        whenever(userRepository.login(invalidEmail, password))
            .thenReturn(Result.Error(AppException.ValidationError("Email inválido")))

        // When
        val result = loginUseCase(invalidEmail, password)

        // Then
        assertTrue("Result should be Error", result is Result.Error)
        val error = (result as Result.Error).exception
        assertTrue("Error should be ValidationError", error is AppException.ValidationError)
    }

    @Test
    fun `login con password vacío retorna Error`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val emptyPassword = ""

        // When
        val result = loginUseCase(email, emptyPassword)

        // Then
        assertTrue(result is Result.Error)
        assertTrue((result as Result.Error).exception is AppException.ValidationError)
    }

    @Test
    fun `login con credenciales incorrectas retorna Unauthorized`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val wrongPassword = "wrongpass"

        whenever(userRepository.login(email, wrongPassword))
            .thenReturn(Result.Error(AppException.Unauthorized))

        // When
        val result = loginUseCase(email, wrongPassword)

        // Then
        assertTrue(result is Result.Error)
        assertTrue((result as Result.Error).exception is AppException.Unauthorized)
    }
}
