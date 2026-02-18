package com.example.actividad4.presentation.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividad4.domain.model.Result
import com.example.actividad4.domain.usecase.GetProfileUseCase
import com.example.actividad4.domain.usecase.GetTransactionsUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val getTransactionsUseCase: GetTransactionsUseCase
) : ViewModel() {

    private val _state = MutableLiveData<HomeState>(HomeState.Idle)
    val state: LiveData<HomeState> = _state

    fun loadHomeData(userId: String, forceRefresh: Boolean = false) {
        _state.value = HomeState.Loading

        viewModelScope.launch {
            // Obtener perfil
            val profileResult = getProfileUseCase.getLocalProfile()

            if (profileResult is Result.Success && profileResult.data != null) {
                val user = profileResult.data!!

                // Obtener transacciones
                when (val transactionsResult = getTransactionsUseCase(userId, forceRefresh)) {
                    is Result.Success -> {
                        _state.value = HomeState.Success(
                            user = user,
                            recentTransactions = transactionsResult.data.take(5) // Últimas 5
                        )
                    }
                    is Result.Error -> {
                        // Mostrar usuario sin transacciones si falla
                        _state.value = HomeState.Success(user, emptyList())
                    }
                    is Result.Loading -> {
                        _state.value = HomeState.Loading
                    }
                }
            } else {
                _state.value = HomeState.Error("No se pudo cargar el perfil")
            }
        }
    }

    fun refresh(userId: String) {
        loadHomeData(userId, forceRefresh = true)
    }
}

