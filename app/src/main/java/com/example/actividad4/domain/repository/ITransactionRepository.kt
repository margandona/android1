package com.example.actividad4.domain.repository

import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.Transaction

interface ITransactionRepository {
    suspend fun getAllTransactions(userId: String): Result<List<Transaction>>
    suspend fun getTransactionById(transactionId: String): Result<Transaction>
    suspend fun createTransaction(transaction: Transaction): Result<Transaction>
    suspend fun syncTransactions(userId: String): Result<Unit>
    suspend fun getLocalTransactions(userId: String): Result<List<Transaction>>
}

