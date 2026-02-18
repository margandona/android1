package com.example.actividad4.data.repository

import com.example.actividad4.domain.model.AppException
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.TransactionStatus
import com.example.actividad4.domain.model.TransactionType
import com.example.actividad4.domain.repository.ITransactionRepository
import com.example.actividad4.data.remote.datasource.TransactionRemoteDataSource
import kotlinx.coroutines.delay
import java.util.Date

/**
 * Implementación de TransactionRepository usando Retrofit (RemoteDataSource)
 * TODO FASE 2: Integrar LocalDataSource (Room) para offline-first
 */
class TransactionRepository(
    private val remoteDataSource: TransactionRemoteDataSource
) : ITransactionRepository {

    override suspend fun getAllTransactions(userId: String): Result<List<Transaction>> {
        return try {
            // TODO FASE 2: Leer de Room primero (offline-first)
            delay(800)

            // Mock data
            val transactions = listOf(
                Transaction(
                    id = "tx-1",
                    userId = userId,
                    type = TransactionType.RECEIVED,
                    amount = 1500.0,
                    description = "Pago por servicios freelance",
                    date = Date(System.currentTimeMillis() - 86400000),
                    status = TransactionStatus.COMPLETED,
                    recipientName = "Juan Pérez",
                    recipientEmail = "juan@example.com"
                ),
                Transaction(
                    id = "tx-2",
                    userId = userId,
                    type = TransactionType.SEND,
                    amount = 500.0,
                    description = "Pago de electricidad",
                    date = Date(System.currentTimeMillis() - 172800000),
                    status = TransactionStatus.COMPLETED,
                    recipientName = "Compañía Eléctrica",
                    recipientEmail = "pagos@electric.com"
                )
            )

            Result.Success(transactions)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error al obtener transacciones"))
        }
    }

    override suspend fun getTransactionById(transactionId: String): Result<Transaction> {
        return try {
            delay(500)

            val transaction = Transaction(
                id = transactionId,
                userId = "demo-user",
                type = TransactionType.SEND,
                amount = 100.0,
                description = "Transacción de prueba",
                date = Date(),
                status = TransactionStatus.COMPLETED,
                recipientName = null,
                recipientEmail = null
            )

            Result.Success(transaction)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }

    override suspend fun createTransaction(transaction: Transaction): Result<Transaction> {
        return try {
            delay(1000)

            // TODO FASE 2: Guardar en Room primero
            // TODO FASE 3: Enviar a API

            val completedTransaction = transaction.copy(status = TransactionStatus.COMPLETED)

            Result.Success(completedTransaction)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error al crear transacción"))
        }
    }

    override suspend fun syncTransactions(userId: String): Result<Unit> {
        return try {
            delay(1500)

            // TODO FASE 2: Sincronizar con Room
            // TODO FASE 3: Sincronizar con Retrofit

            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error al sincronizar"))
        }
    }

    override suspend fun getLocalTransactions(userId: String): Result<List<Transaction>> {
        return try {
            // TODO FASE 2: Leer desde Room
            Result.Success(emptyList())
        } catch (e: Exception) {
            Result.Error(AppException.Unknown(e.message ?: "Error desconocido"))
        }
    }
}
