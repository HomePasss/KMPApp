package com.yet.domain.model

/**
 * Shared configuration for the Solana cluster that the app interacts with.
 *
 * Keeping this data class in `core-domain` lets every platform (Android/iOS/JVM)
 * understand which RPC endpoint and default account should be used without
 * leaking implementation details from the data layer.
 */
data class SolanaClusterConfig(
    val endpoint: String,
    val programId: String,
    val defaultWatchAccount: String,
)
