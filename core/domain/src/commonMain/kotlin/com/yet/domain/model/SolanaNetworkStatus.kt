package com.yet.domain.model

/**
 * Snapshot of the RPC cluster state returned by [foundation.metaplex.rpc.RPC].
 */
data class SolanaNetworkStatus(
    val endpoint: String,
    val slot: ULong,
    val blockhash: String,
    val lastValidBlockHeight: ULong,
)
