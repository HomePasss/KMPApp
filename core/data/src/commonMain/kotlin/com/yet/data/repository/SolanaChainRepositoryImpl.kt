package com.yet.data.repository

import com.yet.domain.model.SolanaAccountBalance
import com.yet.domain.model.SolanaClusterConfig
import com.yet.domain.model.SolanaNetworkStatus
import com.yet.domain.repository.SolanaChainRepository
import foundation.metaplex.amount.sol
import foundation.metaplex.rpc.Commitment
import foundation.metaplex.rpc.RPC
import foundation.metaplex.rpc.RpcGetBalanceConfiguration
import foundation.metaplex.rpc.RpcGetLatestBlockhashConfiguration
import foundation.metaplex.rpc.RpcGetSlotConfiguration
import foundation.metaplex.rpc.RpcRequestAirdropConfiguration
import foundation.metaplex.solanapublickeys.PublicKey
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class SolanaChainRepositoryImpl @Inject constructor(
    private val rpc: RPC,
    private val clusterConfig: SolanaClusterConfig,
) : SolanaChainRepository {

    override suspend fun getNetworkStatus(): Result<SolanaNetworkStatus> = runCatching {
        val latestBlockhash = rpc.getLatestBlockhash(
            RpcGetLatestBlockhashConfiguration(commitment = Commitment.confirmed),
        )
        val slot = rpc.getSlot(RpcGetSlotConfiguration(commitment = Commitment.confirmed))
        SolanaNetworkStatus(
            endpoint = clusterConfig.endpoint,
            slot = slot,
            blockhash = latestBlockhash.blockhash,
            lastValidBlockHeight = latestBlockhash.lastValidBlockHeight,
        )
    }

    override suspend fun getAccountBalance(publicKey: String): Result<SolanaAccountBalance> =
        runCatching {
            val balanceLamports = rpc.getBalance(
                PublicKey(publicKey),
                RpcGetBalanceConfiguration(commitment = Commitment.confirmed),
            )
            SolanaAccountBalance(
                publicKey = publicKey,
                lamports = balanceLamports,
                sol = balanceLamports.toDouble() / LAMPORTS_IN_SOL,
            )
        }

    override suspend fun requestAirdrop(
        publicKey: String,
        amountSol: Double,
    ): Result<String> = runCatching {
        val signatureBytes = rpc.requestAirdrop(
            RpcRequestAirdropConfiguration(
                publicKey = PublicKey(publicKey),
                lamports = sol(amountSol),
                commitment = Commitment.confirmed,
            ),
        )
        signatureBytes.decodeToString()
    }

    private companion object {
        private const val LAMPORTS_IN_SOL = 1_000_000_000.0
    }
}
