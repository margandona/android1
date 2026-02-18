package com.example.actividad4.domain.model

import java.util.Date

data class User(
    val id: String,
    val name: String,
    val email: String,
    val balance: Double = 0.0,
    val profileImageUrl: String? = null,
    val createdAt: Date = Date(),
    val isActive: Boolean = true
)

