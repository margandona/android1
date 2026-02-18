package com.example.actividad4.data.repository

import com.example.actividad4.domain.model.User

class UserRepository {
    fun getUser(): User {
        return User(
            id = "demo-user",
            name = "Andrea",
            email = "andrea@alkewallet.com"
        )
    }
}

