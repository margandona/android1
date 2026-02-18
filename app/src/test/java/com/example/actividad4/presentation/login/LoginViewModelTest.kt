package com.example.actividad4.presentation.login

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.actividad4.domain.model.AppException
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.User
import com.example.actividad4.domain.usecase.LoginUseCase
import com.example.actividad4.domain.usecase.ValidateEmailUseCase
import com.example.actividad4.domain.usecase.ValidatePasswordUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import java.util.Date

/**
 * Unit tests para LoginViewModel
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var loginUseCase: LoginUseCase
    private lateinit var validateEmailUseCase: ValidateEmailUseCase
    private lateinit var validatePasswordUseCase: ValidatePasswordUseCase
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        loginUseCase = mock()
        validateEmailUseCase = ValidateEmailUseCase()
        validatePasswordUseCase = ValidatePasswordUseCase()

        viewModel = LoginViewModel(loginUseCase, validateEmailUseCase, validatePasswordUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `login exitoso actualiza estado a Success`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val password = "123456"
        val user = User(
            id = "user-1",
            name = "Andrea",
            email = email,
            balance = 5000.0,
            createdAt = Date()
        )

        whenever(loginUseCase(any(), any())).thenReturn(Result.Success(user))

        // When
        viewModel.login(email, password)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertTrue(state is LoginState.Success)
        assertEquals(user, (state as LoginState.Success).user)
    }

    @Test
    fun `login con email inválido actualiza estado a ValidationError`() = runTest {
        // Given
        val invalidEmail = "invalid-email"
        val password = "123456"

        // When
        viewModel.login(invalidEmail, password)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertTrue("State should be ValidationError", state is LoginState.ValidationError)
        if (state is LoginState.ValidationError) {
            assertNotNull("Email error should not be null", state.emailError)
        }
    }

    @Test
    fun `login muestra Loading antes de Success`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val password = "123456"
        val user = User(
            id = "user-1",
            name = "Andrea",
            email = email,
            balance = 5000.0,
            createdAt = Date()
        )

        whenever(loginUseCase(any(), any())).thenReturn(Result.Success(user))

        // When
        viewModel.login(email, password)

        // Then - Loading inmediatamente
        var state = viewModel.state.value
        assertTrue(state is LoginState.Loading)

        // Avanzar hasta completar
        testDispatcher.scheduler.advanceUntilIdle()

        // Then - Success después
        state = viewModel.state.value
        assertTrue(state is LoginState.Success)
    }

    @Test
    fun `login con fallo de red actualiza estado a Error`() = runTest {
        // Given
        val email = "andrea@alkewallet.com"
        val password = "123456"

        whenever(loginUseCase(any(), any()))
            .thenReturn(Result.Error(AppException.NoInternet))

        // When
        viewModel.login(email, password)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.state.value
        assertTrue(state is LoginState.Error)
        assertTrue((state as LoginState.Error).message.contains("internet", ignoreCase = true))
    }
}
