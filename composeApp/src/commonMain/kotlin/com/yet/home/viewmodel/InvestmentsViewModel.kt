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
class InvestmentsViewModel : ViewModel(), KoinComponent {

    private val constructionCompanyRepository: ConstructionCompanyRepository by inject()

    private val _companies = MutableStateFlow<List<ConstructionCompany>>(emptyList())
    val companies: StateFlow<List<ConstructionCompany>> = _companies.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadCompanies()
    }

    fun loadCompanies() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = constructionCompanyRepository.getAllCompanies()
                result.fold(
                    onSuccess = { companies ->
                        _companies.value = companies
                    },
                    onFailure = { exception ->
                        _error.value = exception.message ?: "Failed to load companies"
                        _companies.value = emptyList()
                    }
                )
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
                _companies.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchCompanies(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = if (query.isBlank()) {
                    constructionCompanyRepository.getAllCompanies()
                } else {
                    constructionCompanyRepository.searchCompanies(query)
                }
                result.fold(
                    onSuccess = { companies ->
                        _companies.value = companies
                    },
                    onFailure = { exception ->
                        _error.value = exception.message ?: "Failed to search companies"
                        _companies.value = emptyList()
                    }
                )
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
                _companies.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}

