package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.repository.ITransactionRepository

class GetTransactionsUseCase(private val transactionRepository: ITransactionRepository) {

    suspend operator fun invoke(userId: String, forceRefresh: Boolean = false): Result<List<Transaction>> {
        return if (forceRefresh) {
            // Intentar sincronizar con servidor primero
            transactionRepository.syncTransactions(userId)
            transactionRepository.getLocalTransactions(userId)
        } else {
            // Obtener desde cache local (offline-first)
            transactionRepository.getLocalTransactions(userId)
        }
    }
}

