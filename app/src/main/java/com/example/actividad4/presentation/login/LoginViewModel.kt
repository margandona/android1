package com.example.actividad4.presentation.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.usecase.LoginUseCase
import com.example.actividad4.domain.usecase.ValidateEmailUseCase
import com.example.actividad4.domain.usecase.ValidatePasswordUseCase
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase
) : ViewModel() {

    private val _state = MutableLiveData<LoginState>(LoginState.Idle)
    val state: LiveData<LoginState> = _state

    fun login(email: String, password: String) {
        // Validar campos
        val emailError = validateEmailUseCase.getErrorMessage(email)
        val passwordError = validatePasswordUseCase.getErrorMessage(password)

        if (emailError != null || passwordError != null) {
            _state.value = LoginState.ValidationError(emailError, passwordError)
            return
        }

        // Proceder con login
        _state.value = LoginState.Loading

        viewModelScope.launch {
            when (val result = loginUseCase(email, password)) {
                is Result.Success -> {
                    _state.value = LoginState.Success(result.data)
                }
                is Result.Error -> {
                    _state.value = LoginState.Error(result.exception.message)
                }
                is Result.Loading -> {
                    _state.value = LoginState.Loading
                }
            }
        }
    }

    fun resetState() {
        _state.value = LoginState.Idle
    }
}

