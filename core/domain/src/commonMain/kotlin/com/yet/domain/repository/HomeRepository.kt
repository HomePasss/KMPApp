package com.yet.domain.repository

import com.yet.domain.model.House
import com.yet.domain.model.Investment
import com.yet.domain.model.PropertyShare
import com.yet.domain.model.User

interface HomeRepository {
    suspend fun getHouses(count: Int = 10): Result<List<House>>
    suspend fun getUserHouses(userId: Int, count: Int = 10): Result<List<House>>
    suspend fun getHouseDetails(id: Int): Result<House>

    suspend fun getCurrentUser(userId: Int = 1): Result<User?>
    suspend fun getUserInvestments(userId: String): Result<List<Investment>>
    suspend fun getUserPropertyShares(userId: String): Result<List<PropertyShare>>
}


