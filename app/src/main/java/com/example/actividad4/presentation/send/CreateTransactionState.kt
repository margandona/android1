package com.example.actividad4.presentation.send

import com.example.actividad4.domain.model.Transaction

sealed class CreateTransactionState {
    object Idle : CreateTransactionState()
    object Loading : CreateTransactionState()
    data class Success(val transaction: Transaction) : CreateTransactionState()
    data class Error(val message: String) : CreateTransactionState()
    data class ValidationError(
        val amountError: String? = null,
        val descriptionError: String? = null
    ) : CreateTransactionState()
}

