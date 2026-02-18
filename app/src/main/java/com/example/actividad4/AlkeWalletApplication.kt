package com.example.actividad4

import android.app.Application
import com.example.actividad4.core.di.ServiceLocator

class AlkeWalletApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializar Service Locator con contexto
        ServiceLocator.initialize(this)
    }
}

