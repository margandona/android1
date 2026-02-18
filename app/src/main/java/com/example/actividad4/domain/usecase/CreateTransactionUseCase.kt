package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.repository.ITransactionRepository
import java.util.Date
import java.util.UUID

class CreateTransactionUseCase(private val transactionRepository: ITransactionRepository) {

    suspend operator fun invoke(
        userId: String,
        type: com.example.actividad4.domain.model.TransactionType,
        amount: Double,
        description: String,
        recipientName: String? = null,
        recipientEmail: String? = null
    ): Result<Transaction> {

        // Validaciones
        if (amount <= 0) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "El monto debe ser mayor a 0"
                )
            )
        }

        if (description.isBlank()) {
            return Result.Error(
                com.example.actividad4.domain.model.AppException.ValidationError(
                    "La descripción es requerida"
                )
            )
        }

        // Crear transacción
        val transaction = Transaction(
            id = UUID.randomUUID().toString(),
            userId = userId,
            type = type,
            amount = amount,
            description = description,
            date = Date(),
            status = com.example.actividad4.domain.model.TransactionStatus.PENDING,
            recipientName = recipientName,
            recipientEmail = recipientEmail
        )

        // Guardar en repositorio
        return transactionRepository.createTransaction(transaction)
    }
}

