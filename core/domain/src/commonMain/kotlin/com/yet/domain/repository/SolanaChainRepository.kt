package com.yet.domain.repository

import com.yet.domain.model.SolanaAccountBalance
import com.yet.domain.model.SolanaNetworkStatus

interface SolanaChainRepository {
    suspend fun getNetworkStatus(): Result<SolanaNetworkStatus>
    suspend fun getAccountBalance(publicKey: String): Result<SolanaAccountBalance>
    suspend fun requestAirdrop(publicKey: String, amountSol: Double): Result<String>
}
