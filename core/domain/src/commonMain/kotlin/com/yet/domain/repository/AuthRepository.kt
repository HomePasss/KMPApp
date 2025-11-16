package com.yet.domain.repository

import com.yet.domain.model.User


interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun getCurrentUser(): Result<User?>
}
