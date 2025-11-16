package com.yet.data.utils

import com.yet.domain.model.SolanaClusterConfig
import foundation.metaplex.rpc.RPC

private const val DEVNET_ENDPOINT = "https://api.devnet.solana.com"
private const val PROPERTY_PROGRAM_ID = "Bvq9mwXmV95Mz848zK8FZ11JiKfLjGc7savK5u657H9Z"
private const val DEFAULT_WATCH_ACCOUNT = "8TgxbPoJxSxAi8uKXuX4nHCqB6fRwVi6zkRgZNpm5Xnr"


fun provideSolanaClusterConfig(): SolanaClusterConfig = SolanaClusterConfig(
    endpoint = DEVNET_ENDPOINT,
    programId = PROPERTY_PROGRAM_ID,
    defaultWatchAccount = DEFAULT_WATCH_ACCOUNT,
)


fun provideSolanaRpc(config: SolanaClusterConfig): RPC = RPC(config.endpoint)