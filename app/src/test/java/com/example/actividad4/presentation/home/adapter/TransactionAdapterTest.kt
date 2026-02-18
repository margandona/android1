package com.example.actividad4.presentation.home.adapter

import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.TransactionStatus
import com.example.actividad4.domain.model.TransactionType
import org.junit.Assert.*
import org.junit.Test
import java.util.Date

/**
 * Unit tests para TransactionAdapter
 */
class TransactionAdapterTest {

    @Test
    fun `DiffCallback areItemsTheSame compara por id`() {
        // Given
        val transaction1 = Transaction(
            id = "tx-1",
            userId = "user-1",
            type = TransactionType.SEND,
            amount = 100.0,
            description = "Test",
            date = Date(),
            status = TransactionStatus.COMPLETED
        )

        val transaction2 = Transaction(
            id = "tx-1",
            userId = "user-1",
            type = TransactionType.RECEIVED,
            amount = 200.0,
            description = "Different",
            date = Date(),
            status = TransactionStatus.COMPLETED
        )

        val diffCallback = TransactionAdapter.TransactionDiffCallback()

        // When
        val result = diffCallback.areItemsTheSame(transaction1, transaction2)

        // Then
        assertTrue(result) // Mismo ID
    }

    @Test
    fun `DiffCallback areItemsTheSame retorna false para diferentes IDs`() {
        // Given
        val transaction1 = Transaction(
            id = "tx-1",
            userId = "user-1",
            type = TransactionType.SEND,
            amount = 100.0,
            description = "Test",
            date = Date(),
            status = TransactionStatus.COMPLETED
        )

        val transaction2 = Transaction(
            id = "tx-2",
            userId = "user-1",
            type = TransactionType.SEND,
            amount = 100.0,
            description = "Test",
            date = Date(),
            status = TransactionStatus.COMPLETED
        )

        val diffCallback = TransactionAdapter.TransactionDiffCallback()

        // When
        val result = diffCallback.areItemsTheSame(transaction1, transaction2)

        // Then
        assertFalse(result) // Diferentes IDs
    }

    @Test
    fun `DiffCallback areContentsTheSame compara objetos completos`() {
        // Given
        val date = Date()
        val transaction1 = Transaction(
            id = "tx-1",
            userId = "user-1",
            type = TransactionType.SEND,
            amount = 100.0,
            description = "Test",
            date = date,
            status = TransactionStatus.COMPLETED
        )

        val transaction2 = transaction1.copy()

        val diffCallback = TransactionAdapter.TransactionDiffCallback()

        // When
        val result = diffCallback.areContentsTheSame(transaction1, transaction2)

        // Then
        assertTrue(result) // Mismo contenido
    }

    @Test
    fun `DiffCallback areContentsTheSame retorna false para diferentes contenidos`() {
        // Given
        val transaction1 = Transaction(
            id = "tx-1",
            userId = "user-1",
            type = TransactionType.SEND,
            amount = 100.0,
            description = "Test",
            date = Date(),
            status = TransactionStatus.COMPLETED
        )

        val transaction2 = transaction1.copy(amount = 200.0)

        val diffCallback = TransactionAdapter.TransactionDiffCallback()

        // When
        val result = diffCallback.areContentsTheSame(transaction1, transaction2)

        // Then
        assertFalse(result) // Diferentes montos
    }
}

