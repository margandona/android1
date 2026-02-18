package com.example.actividad4.presentation.send

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.TransactionType
import com.example.actividad4.domain.usecase.CreateTransactionUseCase
import kotlinx.coroutines.launch

class SendMoneyViewModel(
    private val createTransactionUseCase: CreateTransactionUseCase
) : ViewModel() {

    private val _state = MutableLiveData<CreateTransactionState>(CreateTransactionState.Idle)
    val state: LiveData<CreateTransactionState> = _state

    fun sendMoney(
        userId: String,
        amount: String,
        description: String,
        recipientName: String,
        recipientEmail: String
    ) {
        // Validar monto
        val amountDouble = amount.toDoubleOrNull()
        val amountError = when {
            amount.isBlank() -> "El monto es requerido"
            amountDouble == null -> "Monto inválido"
            amountDouble <= 0 -> "El monto debe ser mayor a 0"
            else -> null
        }

        val descriptionError = if (description.isBlank()) "La descripción es requerida" else null

        if (amountError != null || descriptionError != null) {
            _state.value = CreateTransactionState.ValidationError(amountError, descriptionError)
            return
        }

        // Proceder con envío
        _state.value = CreateTransactionState.Loading

        viewModelScope.launch {
            when (val result = createTransactionUseCase(
                userId = userId,
                type = TransactionType.SEND,
                amount = amountDouble!!,
                description = description,
                recipientName = recipientName,
                recipientEmail = recipientEmail
            )) {
                is Result.Success -> {
                    _state.value = CreateTransactionState.Success(result.data)
                }
                is Result.Error -> {
                    _state.value = CreateTransactionState.Error(result.exception.message)
                }
                is Result.Loading -> {
                    _state.value = CreateTransactionState.Loading
                }
            }
        }
    }

    fun resetState() {
        _state.value = CreateTransactionState.Idle
    }
}

