package com.example.actividad4.presentation.signup

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.usecase.RegisterUseCase
import com.example.actividad4.domain.usecase.ValidateEmailUseCase
import com.example.actividad4.domain.usecase.ValidatePasswordUseCase
import kotlinx.coroutines.launch

class SignupViewModel(
    private val registerUseCase: RegisterUseCase,
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase
) : ViewModel() {

    private val _state = MutableLiveData<SignupState>(SignupState.Idle)
    val state: LiveData<SignupState> = _state

    fun register(name: String, email: String, password: String) {
        // Validar campos
        val nameError = if (name.isBlank()) "El nombre es requerido" else null
        val emailError = validateEmailUseCase.getErrorMessage(email)
        val passwordError = validatePasswordUseCase.getErrorMessage(password)

        if (nameError != null || emailError != null || passwordError != null) {
            _state.value = SignupState.ValidationError(nameError, emailError, passwordError)
            return
        }

        // Proceder con registro
        _state.value = SignupState.Loading

        viewModelScope.launch {
            when (val result = registerUseCase(name, email, password)) {
                is Result.Success -> {
                    _state.value = SignupState.Success(result.data)
                }
                is Result.Error -> {
                    _state.value = SignupState.Error(result.exception.message)
                }
                is Result.Loading -> {
                    _state.value = SignupState.Loading
                }
            }
        }
    }

    fun resetState() {
        _state.value = SignupState.Idle
    }
}

