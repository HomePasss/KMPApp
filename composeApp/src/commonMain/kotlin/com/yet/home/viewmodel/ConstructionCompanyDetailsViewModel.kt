package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.ConstructionCompany
import com.yet.domain.repository.ConstructionCompanyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

@KoinViewModel
class ConstructionCompanyDetailsViewModel : ViewModel(), KoinComponent {

    private val constructionCompanyRepository: ConstructionCompanyRepository by inject()

    private val _company = MutableStateFlow<ConstructionCompany?>(null)
    val company: StateFlow<ConstructionCompany?> = _company.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadCompanyDetails(companyId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = constructionCompanyRepository.getCompanyById(companyId)
                result.fold(
                    onSuccess = { company ->
                        _company.value = company
                    },
                    onFailure = { exception ->
                        _error.value = exception.message ?: "Failed to load company"
                        _company.value = null
                    }
                )
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
                _company.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }
}

