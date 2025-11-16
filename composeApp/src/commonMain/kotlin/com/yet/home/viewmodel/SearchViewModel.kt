package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.House
import com.yet.domain.model.ListingType
import com.yet.domain.repository.HouseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

enum class SortOption {
    POPULARITY, PRICE_LOW_TO_HIGH, PRICE_HIGH_TO_LOW, NEWEST
}

@KoinViewModel
class SearchViewModel : ViewModel(), KoinComponent {

    private val houseRepository: HouseRepository by inject()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<House>>(emptyList())
    val searchResults: StateFlow<List<House>> = _searchResults.asStateFlow()

    private val _allHouses = MutableStateFlow<List<House>>(emptyList())
    val allHouses: StateFlow<List<House>> = _allHouses.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    // Filters
    private val _selectedListingType = MutableStateFlow<ListingType?>(null)
    val selectedListingType: StateFlow<ListingType?> = _selectedListingType.asStateFlow()

    private val _minPrice = MutableStateFlow<Double?>(null)
    val minPrice: StateFlow<Double?> = _minPrice.asStateFlow()

    private val _maxPrice = MutableStateFlow<Double?>(null)
    val maxPrice: StateFlow<Double?> = _maxPrice.asStateFlow()

    private val _sortOption = MutableStateFlow(SortOption.POPULARITY)
    val sortOption: StateFlow<SortOption> = _sortOption.asStateFlow()

    init {
        loadAllHouses()
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        performSearch()
    }

    fun setListingTypeFilter(type: ListingType?) {
        _selectedListingType.value = type
        performSearch()
    }

    fun setPriceRange(min: Double?, max: Double?) {
        _minPrice.value = min
        _maxPrice.value = max
        performSearch()
    }

    fun setSortOption(option: SortOption) {
        _sortOption.value = option
        performSearch()
    }

    private fun loadAllHouses() {
        viewModelScope.launch {
            val result = houseRepository.getHouses()
            result.fold(
                onSuccess = { houses ->
                    _allHouses.value = houses
                    performSearch()
                },
                onFailure = {
                    _allHouses.value = emptyList()
                }
            )
        }
    }

    private fun performSearch() {
        viewModelScope.launch {
            _isSearching.value = true
            try {
                var results = if (_searchQuery.value.isNotBlank()) {
                    // Фильтруем по запросу поиска
                    _allHouses.value.filter { house ->
                        house.name.contains(_searchQuery.value, ignoreCase = true) ||
                        house.address.contains(_searchQuery.value, ignoreCase = true) ||
                        house.description?.contains(_searchQuery.value, ignoreCase = true) == true
                    }
                } else {
                    _allHouses.value
                }

                // Apply filters
                _selectedListingType.value?.let { type ->
                    results = results.filter { it.listingType == type }
                }

                _minPrice.value?.let { min ->
                    results = results.filter { (it.cost ?: 0.0) >= min }
                }

                _maxPrice.value?.let { max ->
                    results = results.filter { (it.cost ?: 0.0) <= max }
                }

                // Apply sorting
                results = when (_sortOption.value) {
                    SortOption.PRICE_LOW_TO_HIGH -> results.sortedBy { it.cost ?: 0.0 }
                    SortOption.PRICE_HIGH_TO_LOW -> results.sortedByDescending { it.cost ?: 0.0 }
                    SortOption.NEWEST -> results.sortedByDescending { it.listedAt }
                    SortOption.POPULARITY -> results // Keep original order for popularity
                }

                _searchResults.value = results
            } catch (e: Exception) {
                _searchResults.value = emptyList()
            } finally {
                _isSearching.value = false
            }
        }
    }
}
