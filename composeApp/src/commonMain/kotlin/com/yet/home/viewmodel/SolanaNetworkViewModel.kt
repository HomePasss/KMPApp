package com.yet.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yet.domain.model.SolanaAccountBalance
import com.yet.domain.model.SolanaClusterConfig
import com.yet.domain.model.SolanaNetworkStatus
import com.yet.domain.repository.SolanaChainRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

data class SolanaNetworkUiState(
    val endpoint: String,
    val watchAccount: String,
    val status: SolanaNetworkStatus? = null,
    val balance: SolanaAccountBalance? = null,
    val lastSignature: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

@KoinViewModel
class SolanaNetworkViewModel : ViewModel(), KoinComponent {

    private val repository: SolanaChainRepository by inject()
    private val clusterConfig: SolanaClusterConfig by inject()

    private val _uiState = MutableStateFlow(
        SolanaNetworkUiState(
            endpoint = clusterConfig.endpoint,
            watchAccount = clusterConfig.defaultWatchAccount,
        ),
    )
    val uiState: StateFlow<SolanaNetworkUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun updateWatchAccount(value: String) {
        _uiState.update { it.copy(watchAccount = value.trim()) }
    }

    fun refresh() {
        val publicKey = _uiState.value.watchAccount
        if (publicKey.isBlank()) {
            _uiState.update {
                it.copy(errorMessage = "Введите публичный ключ кошелька для запроса в Solana.")
            }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val statusResult = repository.getNetworkStatus()
            val balanceResult = repository.getAccountBalance(publicKey)
            _uiState.update { current ->
                current.copy(
                    status = statusResult.getOrNull(),
                    balance = balanceResult.getOrNull(),
                    errorMessage = statusResult.exceptionOrNull()?.message
                        ?: balanceResult.exceptionOrNull()?.message,
                    isLoading = false,
                )
            }
        }
    }

    fun requestAirdrop(amountSol: Double) {
        val publicKey = _uiState.value.watchAccount
        if (publicKey.isBlank()) {
            _uiState.update {
                it.copy(errorMessage = "Введите публичный ключ кошелька для запроса airdrop.")
            }
            return
        }
        if (amountSol <= 0.0) {
            _uiState.update {
                it.copy(errorMessage = "Сумма airdrop должна быть больше 0 SOL.")
            }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val requestResult = repository.requestAirdrop(publicKey, amountSol)
            _uiState.update { current ->
                current.copy(
                    lastSignature = requestResult.getOrNull(),
                    errorMessage = requestResult.exceptionOrNull()?.message,
                    isLoading = false,
                )
            }
            if (requestResult.isSuccess) {
                refresh()
            }
        }
    }
}
