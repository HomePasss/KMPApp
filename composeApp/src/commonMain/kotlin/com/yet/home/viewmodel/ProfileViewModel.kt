package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.Investment
import com.yet.domain.model.PropertyShare
import com.yet.domain.model.User
import com.yet.domain.repository.AuthRepository
import com.yet.domain.repository.HomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

@KoinViewModel
class ProfileViewModel : ViewModel(), KoinComponent {

    private val authRepository: AuthRepository by inject()
    private val homeRepository: HomeRepository by inject()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _investments = MutableStateFlow<List<Investment>>(emptyList())
    val investments: StateFlow<List<Investment>> = _investments.asStateFlow()

    private val _propertyShares = MutableStateFlow<List<PropertyShare>>(emptyList())
    val propertyShares: StateFlow<List<PropertyShare>> = _propertyShares.asStateFlow()

    private val _totalValue = MutableStateFlow(0.0)
    val totalValue: StateFlow<Double> = _totalValue.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadCurrentUser()
        loadPortfolio()
    }

    private fun loadCurrentUser() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = authRepository.getCurrentUser()
            result.fold(
                onSuccess = { user ->
                    _currentUser.value = user
                },
                onFailure = {
                    _currentUser.value = null
                }
            )
            _isLoading.value = false
        }
    }

    private fun loadPortfolio() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // TODO: Get current user ID from auth repository
                val userId = "user1" // Mock user ID for now

                val investmentsResult = homeRepository.getUserInvestments(userId)
                val sharesResult = homeRepository.getUserPropertyShares(userId)

                var totalValue = 0.0

                investmentsResult.fold(
                    onSuccess = { investments ->
                        _investments.value = investments
                        totalValue += investments.sumOf { it.amount }
                    },
                    onFailure = {
                        _investments.value = emptyList()
                    }
                )

                sharesResult.fold(
                    onSuccess = { shares ->
                        _propertyShares.value = shares
                        totalValue += shares.sumOf { it.currentValue }
                    },
                    onFailure = {
                        _propertyShares.value = emptyList()
                    }
                )

                _totalValue.value = totalValue
            } catch (e: Exception) {
                // Handle error
                _investments.value = emptyList()
                _propertyShares.value = emptyList()
                _totalValue.value = 0.0
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshProfile() {
        loadCurrentUser()
        loadPortfolio()
    }
}
