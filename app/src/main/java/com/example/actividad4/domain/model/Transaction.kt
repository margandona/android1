package com.example.actividad4.domain.model

import java.util.Date

data class Transaction(
    val id: String,
    val userId: String,
    val type: TransactionType,
    val amount: Double,
    val description: String,
    val date: Date,
    val status: TransactionStatus,
    val recipientName: String? = null,
    val recipientEmail: String? = null
)

enum class TransactionType {
    SEND,
    REQUEST,
    RECEIVED
}

enum class TransactionStatus {
    PENDING,
    COMPLETED,
    FAILED,
    CANCELLED
}

