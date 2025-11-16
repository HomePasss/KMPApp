package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.House
import com.yet.domain.repository.HouseRepository
import com.yet.home.utils.getAvailablePercent
import com.yet.home.utils.getReturnPercent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

@KoinViewModel
class PropertyDetailsViewModel : ViewModel(), KoinComponent {

    private val houseRepository: HouseRepository by inject()

    private val _house = MutableStateFlow<House?>(null)
    val house: StateFlow<House?> = _house.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _currentImageIndex = MutableStateFlow(0)
    val currentImageIndex: StateFlow<Int> = _currentImageIndex.asStateFlow()

    // Mock investment data
    val minShare = 2500000.0
    val currentInvestors = 247
    val projectedIncomePerYear = 312500.0
    val bedrooms = 3
    val area = 145.0
    
    // Вычисляемые свойства на основе текущего дома
    val availablePercent: Int
        get() = _house.value?.getAvailablePercent() ?: 15
    
    val yield: Double
        get() = _house.value?.getReturnPercent() ?: 12.5

    fun loadPropertyDetails(houseId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = houseRepository.getHouseDetails(houseId)
                result.fold(
                    onSuccess = { house ->
                        _house.value = house
                    },
                    onFailure = {
                        _house.value = null
                    }
                )
            } catch (e: Exception) {
                _house.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setCurrentImageIndex(index: Int) {
        _currentImageIndex.value = index
    }

    fun nextImage() {
        val house = _house.value
        if (house != null && house.images.isNotEmpty()) {
            val nextIndex = (_currentImageIndex.value + 1) % house.images.size
            _currentImageIndex.value = nextIndex
        }
    }

    fun previousImage() {
        val house = _house.value
        if (house != null && house.images.isNotEmpty()) {
            val prevIndex = if (_currentImageIndex.value == 0) {
                house.images.size - 1
            } else {
                _currentImageIndex.value - 1
            }
            _currentImageIndex.value = prevIndex
        }
    }
}

