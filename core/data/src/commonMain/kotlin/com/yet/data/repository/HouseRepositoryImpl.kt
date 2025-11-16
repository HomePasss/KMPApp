package com.yet.data.repository

import com.yet.data.api.HouseApi
import com.yet.data.mapper.toHouse
import com.yet.domain.model.House
import com.yet.domain.repository.HouseRepository
import org.koin.core.annotation.Single

@Single
class HouseRepositoryImpl(
    private val houseApi: HouseApi
) : HouseRepository {

    override suspend fun getHouses(count: Int): Result<List<House>> {
        return try {
            val dtoList = houseApi.getHouses(count)
            val houses = dtoList.toHouse()
            Result.success(houses)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun getUserHouses(userId: String): Result<List<House>> {
        return try {
            // Конвертируем userId из String в Int для API
            val userIdInt = userId.toIntOrNull()
                ?: return Result.failure(IllegalArgumentException("Invalid user ID format: $userId"))
            
            val dtoList = houseApi.getUserHouses(userIdInt)
            Result.success(dtoList.toHouse())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getHouseDetails(id: String): Result<House> {
        return try {
            // Конвертируем id из String в Int для поиска
            val idInt = id.toIntOrNull()
                ?: return Result.failure(IllegalArgumentException("Invalid house ID format: $id"))
            
            // Получаем список домов и ищем нужный по id
            // В будущем можно добавить отдельный endpoint для получения одного дома
            val houses = houseApi.getHouses(100)
            val house = houses.find { it.id == idInt }
            
            if (house != null) {
                Result.success(house.toHouse())
            } else {
                Result.failure(Exception("House not found with id: $id"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

