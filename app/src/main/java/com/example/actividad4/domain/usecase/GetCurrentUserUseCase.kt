package com.example.actividad4.domain.usecase

import com.example.actividad4.domain.model.User

class GetCurrentUserUseCase {
    fun execute(): User {
        return User(
            id = "demo-user",
            name = "Andrea",
            email = "andrea@alkewallet.com"
        )
    }
}

