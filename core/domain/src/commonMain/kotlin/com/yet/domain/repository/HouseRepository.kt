package com.yet.domain.repository

import com.yet.domain.model.House

interface HouseRepository {
    suspend fun getHouses(count: Int = 10): Result<List<House>>
    suspend fun getUserHouses(userId: String): Result<List<House>>
    suspend fun getHouseDetails(id: String): Result<House>
}

