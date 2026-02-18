package com.example.actividad4.presentation.home

import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.User

sealed class HomeState {
    object Idle : HomeState()
    object Loading : HomeState()
    data class Success(
        val user: User,
        val recentTransactions: List<Transaction>
    ) : HomeState()
    data class Error(val message: String) : HomeState()
}

