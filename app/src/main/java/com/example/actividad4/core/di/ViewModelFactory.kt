package com.example.actividad4.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.actividad4.presentation.home.HomeViewModel
import com.example.actividad4.presentation.login.LoginViewModel
import com.example.actividad4.presentation.send.SendMoneyViewModel
import com.example.actividad4.presentation.signup.SignupViewModel

/**
 * Factory para crear ViewModels con dependencias.
 */
class ViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(LoginViewModel::class.java) -> {
                LoginViewModel(
                    loginUseCase = ServiceLocator.provideLoginUseCase(),
                    validateEmailUseCase = ServiceLocator.provideValidateEmailUseCase(),
                    validatePasswordUseCase = ServiceLocator.provideValidatePasswordUseCase()
                ) as T
            }
            modelClass.isAssignableFrom(SignupViewModel::class.java) -> {
                SignupViewModel(
                    registerUseCase = ServiceLocator.provideRegisterUseCase(),
                    validateEmailUseCase = ServiceLocator.provideValidateEmailUseCase(),
                    validatePasswordUseCase = ServiceLocator.provideValidatePasswordUseCase()
                ) as T
            }
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(
                    getProfileUseCase = ServiceLocator.provideGetProfileUseCase(),
                    getTransactionsUseCase = ServiceLocator.provideGetTransactionsUseCase()
                ) as T
            }
            modelClass.isAssignableFrom(SendMoneyViewModel::class.java) -> {
                SendMoneyViewModel(
                    createTransactionUseCase = ServiceLocator.provideCreateTransactionUseCase()
                ) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}

