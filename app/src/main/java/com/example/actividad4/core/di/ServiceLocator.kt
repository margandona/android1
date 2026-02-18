package com.example.actividad4.core.di

import android.content.Context
import com.example.actividad4.data.remote.api.RetrofitClient
import com.example.actividad4.data.remote.datasource.TransactionRemoteDataSource
import com.example.actividad4.data.remote.datasource.UserRemoteDataSource
import com.example.actividad4.data.repository.TransactionRepository
import com.example.actividad4.data.repository.UserRepository
import com.example.actividad4.domain.repository.ITransactionRepository
import com.example.actividad4.domain.repository.IUserRepository
import com.example.actividad4.domain.usecase.*

/**
 * Service Locator simple para inyección de dependencias manual.
 * En una aplicación de producción, considera migrar a Hilt o Koin.
 *
 * TODO FASE 2: Descomentar cuando Room/KSP esté disponible
 */
object ServiceLocator {

    // TODO FASE 2: Descomentar Database
    // private var database: AppDatabase? = null

    // TODO FASE 2: Descomentar Local Data Sources
    // private var userLocalDataSource: UserLocalDataSource? = null
    // private var transactionLocalDataSource: TransactionLocalDataSource? = null

    // Remote Data Sources (FASE 3)
    private var userRemoteDataSource: UserRemoteDataSource? = null
    private var transactionRemoteDataSource: TransactionRemoteDataSource? = null

    // Repositories
    private var userRepository: IUserRepository? = null
    private var transactionRepository: ITransactionRepository? = null

    /**
     * Inicializar con contexto de Application
     */
    fun initialize(context: Context) {
        // TODO FASE 2: Descomentar Database initialization
        // database = AppDatabase.getInstance(context)
        // userLocalDataSource = UserLocalDataSource(database!!.userDao())
        // transactionLocalDataSource = TransactionLocalDataSource(database!!.transactionDao())

        // Remote data sources (FASE 3: Retrofit)
        userRemoteDataSource = UserRemoteDataSource(RetrofitClient.getApiService())
        transactionRemoteDataSource = TransactionRemoteDataSource(RetrofitClient.getApiService())

        // Repositories - usando mock data por ahora (sin Room)
        userRepository = UserRepository(userRemoteDataSource!!)
        transactionRepository = TransactionRepository(transactionRemoteDataSource!!)

        // TODO FASE 2: Descomentar cuando Room esté disponible
        // CoroutineScope(Dispatchers.IO).launch {
        //     SampleDataInitializer.initializeSampleData(
        //         userLocalDataSource!!,
        //         transactionLocalDataSource!!
        //     )
        // }
    }

    // Use Cases
    fun provideLoginUseCase(): LoginUseCase {
        return LoginUseCase(userRepository!!)
    }

    fun provideRegisterUseCase(): RegisterUseCase {
        return RegisterUseCase(userRepository!!)
    }

    fun provideGetProfileUseCase(): GetProfileUseCase {
        return GetProfileUseCase(userRepository!!)
    }

    fun provideGetTransactionsUseCase(): GetTransactionsUseCase {
        return GetTransactionsUseCase(transactionRepository!!)
    }

    fun provideCreateTransactionUseCase(): CreateTransactionUseCase {
        return CreateTransactionUseCase(transactionRepository!!)
    }

    fun provideValidateEmailUseCase(): ValidateEmailUseCase {
        return ValidateEmailUseCase()
    }

    fun provideValidatePasswordUseCase(): ValidatePasswordUseCase {
        return ValidatePasswordUseCase()
    }

    // Repositories
    fun provideUserRepository(): IUserRepository = userRepository!!

    fun provideTransactionRepository(): ITransactionRepository = transactionRepository!!

    // Remote Data Sources (FASE 3)
    fun provideUserRemoteDataSource(): UserRemoteDataSource = userRemoteDataSource!!

    fun provideTransactionRemoteDataSource(): TransactionRemoteDataSource = transactionRemoteDataSource!!
}


