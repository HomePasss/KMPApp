package com.yet.domain.model

/**
 * Convenience wrapper around lamports to present SOL to the UI layer.
 */
data class SolanaAccountBalance(
    val publicKey: String,
    val lamports: Long,
    val sol: Double,
)
