package com.yet.data.repository

import com.yet.data.api.HouseApi
import com.yet.data.mapper.UserMapper
import com.yet.domain.model.User
import com.yet.domain.model.UserRole
import com.yet.domain.repository.AuthRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val houseApi: HouseApi
) : AuthRepository {

    private val mockUsers = listOf(
        User(
            id = "user1",
            name = "John Doe",
            email = "john@example.com",
            userRole = UserRole.BUYER
        ),
        User(
            id = "user2",
            name = "Jane Smith",
            email = "jane@example.com",
            userRole = UserRole.SELLER
        ),
        User(
            id = "user3",
            name = "Bob Johnson",
            email = "bob@example.com",
            userRole = UserRole.INVESTOR
        ),
        User(
            id = "user4",
            name = "Alice Brown",
            email = "alice@example.com",
            userRole = UserRole.AGENT
        )
    )

    private var currentUser: User? = null

    override suspend fun login(email: String, password: String): Result<User> {
        delay(1.seconds)
        val user = mockUsers.find { it.email == email }
        return if (user != null && password == "password") { // Simple mock password check
            currentUser = user
            Result.success(user)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> {
        delay(1.seconds)
        val existingUser = mockUsers.find { it.email == email }
        return if (existingUser == null) {
            val newUser = User(
                id = "user${mockUsers.size + 1}",
                name = name,
                email = email,
                userRole = UserRole.BUYER // Default role for new users
            )
            currentUser = newUser
            Result.success(newUser)
        } else {
            Result.failure(Exception("User already exists"))
        }
    }

    override suspend fun getCurrentUser(): Result<User?> {
        delay(0.5.seconds)
        return Result.success(currentUser)
    }

    /**
     * Получить пользователя через API
     */
    suspend fun getUserById(userId: Int): Result<User> {
        return try {
            val userResponse = houseApi.getUser(userId)
            // Проверяем, что ответ не пустой
            if (userResponse.id == null || userResponse.wallet == null || 
                userResponse.name == null || userResponse.surname == null) {
                return Result.failure(Exception("User not found or incomplete data"))
            }
            val user = UserMapper.run { userResponse.toDomain() }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(Exception("Failed to get user: ${e.message}", e))
        }
    }
}
