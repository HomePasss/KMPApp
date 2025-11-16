package com.yet.data.mapper

import com.yet.data.model.UserResponse
import com.yet.domain.model.User
import com.yet.domain.model.UserRole

object UserMapper {
    
    fun UserResponse.toDomain(): User {
        // Проверяем, что все обязательные поля присутствуют
        require(id != null) { "User id is required" }
        require(wallet != null) { "User wallet is required" }
        require(name != null) { "User name is required" }
        require(surname != null) { "User surname is required" }
        
        // Объединяем name и surname в полное имя
        val fullName = "$name $surname".trim()
        
        // Используем wallet как email, если нет отдельного email поля
        val email = wallet ?: ""
        
        // По умолчанию роль - INVESTOR, так как в API нет роли
        val userRole = UserRole.INVESTOR
        
        return User(
            id = id.toString(),
            name = fullName,
            email = email,
            userRole = userRole
        )
    }
}

