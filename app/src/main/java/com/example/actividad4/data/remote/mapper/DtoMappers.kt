package com.example.actividad4.data.remote.mapper

import com.example.actividad4.data.remote.dto.TransactionResponse
import com.example.actividad4.data.remote.dto.UserDto
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.TransactionStatus
import com.example.actividad4.domain.model.TransactionType
import com.example.actividad4.domain.model.User
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// ===== MAPPERS: DTO → Domain =====

fun UserDto.toDomain(): User {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }

    val createdDate = try {
        if (createdAt != null) dateFormat.parse(createdAt) else Date()
    } catch (e: Exception) {
        Date()
    }

    return User(
        id = id,
        name = name,
        email = email,
        balance = balance,
        profileImageUrl = profileImageUrl,
        createdAt = createdDate,
        isActive = isActive
    )
}

fun TransactionResponse.toDomain(): Transaction {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }

    val transactionDate = try {
        dateFormat.parse(date)
    } catch (e: Exception) {
        Date()
    }

    return Transaction(
        id = id,
        userId = userId,
        type = try {
            TransactionType.valueOf(type)
        } catch (e: Exception) {
            TransactionType.SEND
        },
        amount = amount,
        description = description,
        date = transactionDate,
        status = try {
            TransactionStatus.valueOf(status)
        } catch (e: Exception) {
            TransactionStatus.PENDING
        },
        recipientName = recipientName,
        recipientEmail = recipientEmail
    )
}

// ===== MAPPERS: Domain → DTO =====

fun User.toUserDto(): UserDto {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }

    return UserDto(
        id = id,
        name = name,
        email = email,
        balance = balance,
        profileImageUrl = profileImageUrl,
        createdAt = dateFormat.format(createdAt),
        isActive = isActive
    )
}

fun Transaction.toTransactionDto(): TransactionResponse {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }

    return TransactionResponse(
        id = id,
        userId = userId,
        type = type.name,
        amount = amount,
        description = description,
        date = dateFormat.format(date),
        status = status.name,
        recipientName = recipientName,
        recipientEmail = recipientEmail
    )
}

