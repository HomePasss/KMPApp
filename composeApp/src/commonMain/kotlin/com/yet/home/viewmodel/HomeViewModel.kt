package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.House
import com.yet.domain.model.User
import com.yet.domain.repository.AuthRepository
import com.yet.domain.repository.HouseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

data class PortfolioData(
    val totalValue: Double,
    val changeAmount: Double,
    val changePercentage: Double
)

@KoinViewModel
class HomeViewModel : ViewModel(), KoinComponent {

    private val houseRepository: HouseRepository by inject()
    private val authRepository: AuthRepository by inject()

    private val _houses = MutableStateFlow<List<House>>(emptyList())
    val houses: StateFlow<List<House>> = _houses.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _portfolioData = MutableStateFlow<PortfolioData?>(null)
    val portfolioData: StateFlow<PortfolioData?> = _portfolioData.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                loadCurrentUser()
                loadPortfolio()
                loadHouses()
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun loadCurrentUser() {
        val result = authRepository.getCurrentUser()
        result.fold(
            onSuccess = { user ->
                _currentUser.value = user
            },
            onFailure = {
                _currentUser.value = null
            }
        )
    }

    private suspend fun loadPortfolio() {
        // TODO: Get current user ID from auth repository
        val userId = "1" // Mock user ID for now
        
        val userHousesResult = houseRepository.getUserHouses(userId)

        var totalValue = 0.0

        userHousesResult.fold(
            onSuccess = { houses ->
                // Вычисляем общую стоимость портфеля на основе стоимости домов
                totalValue = houses.sumOf { it.cost ?: 0.0 }
            },
            onFailure = {}
        )

        // Mock change data - в реальном приложении это должно приходить из API
        val changeAmount = 145230.0
        val changePercentage = 1.75
        
        // Если totalValue равен 0, используем mock данные для демонстрации
        val displayValue = if (totalValue > 0) totalValue else 8450000.0
        
        _portfolioData.value = PortfolioData(
            totalValue = displayValue,
            changeAmount = changeAmount,
            changePercentage = changePercentage
        )
    }

    private suspend fun loadHouses() {
        val result = houseRepository.getHouses(10)
        result.fold(
            onSuccess = { houses ->
                _houses.value = houses
            },
            onFailure = { error ->
                // Handle error - логируем для отладки
                error.printStackTrace()
                _houses.value = emptyList()
            }
        )
    }
}
