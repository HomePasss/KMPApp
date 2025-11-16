package com.yet.data.repository

import com.yet.data.api.HouseApi
import com.yet.data.mapper.toHouse
import com.yet.domain.model.House
import com.yet.domain.model.Investment
import com.yet.domain.model.PropertyShare
import com.yet.domain.model.User
import com.yet.domain.model.UserRole
import com.yet.domain.repository.HomeRepository
import jakarta.inject.Inject
import org.koin.core.annotation.Single
import kotlinx.coroutines.delay
import kotlinx.datetime.LocalDate
import kotlin.time.Duration.Companion.seconds

@Single
class HomeRepositoryImpl @Inject constructor(
    private val houseApi: HouseApi
) : HomeRepository {

    override suspend fun getHouses(count: Int): Result<List<House>> = runCatching {
        houseApi.getHouses(count).map { it.toHouse() }
    }

    override suspend fun getUserHouses(userId: Int, count: Int): Result<List<House>> = runCatching {
        houseApi.getUserHouses(userId, count).map { it.toHouse() }
    }

    override suspend fun getHouseDetails(id: Int): Result<House> = runCatching {
        val houses = houseApi.getHouses(100).map { it.toHouse() }
        houses.firstOrNull { it.id == id } ?: error("House not found")
    }

    override suspend fun getCurrentUser(userId: Int): Result<User?> = runCatching {
        val dto = houseApi.getUser(userId)
        User(
            id = dto.id.toString(),
            name = dto.name.toString(),
            email = dto.wallet.toString(),
            userRole = UserRole.INVESTOR
        )
    }

    // --- Mocks for investments and shares (until backend provides endpoints) ---
    private val mockInvestments = mutableListOf(
        Investment(
            id = "invest1",
            userId = "user1",
            propertyId = "1",
            propertyTitle = "Коммерческая недвижимость с высоким доходом",
            amount = 100000.0,
            date = "2024-10-01",
            investedAmount = 100000.0,
            investmentDate = LocalDate(2024, 10, 1),
            expectedReturn = 8.5
        ),
        Investment(
            id = "invest2",
            userId = "user1",
            propertyId = "2",
            propertyTitle = "Многофункциональный объект в растущем районе",
            amount = 75000.0,
            date = "2024-09-15",
            investedAmount = 75000.0,
            investmentDate = LocalDate(2024, 9, 15),
            expectedReturn = 7.2
        )
    )

    private val mockPropertyShares = mutableListOf(
        PropertyShare(
            id = "share1",
            propertyId = "1",
            propertyTitle = "Коммерческая недвижимость с высоким доходом",
            ownerId = "user1",
            percentage = 5.2,
            currentValue = 260000.0,
            sharePercentage = 5.2,
            purchasePrice = 100000.0,
            purchaseDate = LocalDate(2024, 10, 1)
        ),
        PropertyShare(
            id = "share2",
            propertyId = "2",
            propertyTitle = "Многофункциональный объект в растущем районе",
            ownerId = "user1",
            percentage = 2.5,
            currentValue = 187500.0,
            sharePercentage = 2.5,
            purchasePrice = 75000.0,
            purchaseDate = LocalDate(2024, 9, 15)
        )
    )

    override suspend fun getUserInvestments(userId: String): Result<List<Investment>> {
        delay(1.seconds)
        return Result.success(mockInvestments.filter { it.userId == userId })
    }

    override suspend fun getUserPropertyShares(userId: String): Result<List<PropertyShare>> {
        delay(1.seconds)
        return Result.success(mockPropertyShares.filter { it.ownerId == userId })
    }
}


