package com.yet.data.di

import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import com.russhwolf.settings.coroutines.FlowSettings
import com.russhwolf.settings.coroutines.toFlowSettings
import com.russhwolf.settings.observable.makeObservable
import com.yet.data.repository.HouseRepositoryImpl
import com.yet.domain.model.SolanaClusterConfig
import com.yet.domain.repository.HouseRepository
import foundation.metaplex.rpc.RPC
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module([ApiModule::class])
@ComponentScan("com.yet.data")
class DataModule {
    
    @Single
    fun provideHouseRepository(impl: HouseRepositoryImpl): HouseRepository = impl
    
    @Single
    fun provideSettings(): Settings = Settings()

    @OptIn(ExperimentalSettingsApi::class)
    @Single
    fun provideFlowSettings(settings: Settings): FlowSettings {
        val observableSettings: ObservableSettings = settings.makeObservable()
        return observableSettings.toFlowSettings()
    }

    @Single
    fun provideSolanaClusterConfig(): SolanaClusterConfig = SolanaClusterConfig(
        endpoint = DEVNET_ENDPOINT,
        programId = PROPERTY_PROGRAM_ID,
        defaultWatchAccount = DEFAULT_WATCH_ACCOUNT,
    )

    @Single
    fun provideSolanaRpc(config: SolanaClusterConfig): RPC = RPC(config.endpoint)
}

private const val DEVNET_ENDPOINT = "https://api.devnet.solana.com"
private const val PROPERTY_PROGRAM_ID = "Bvq9mwXmV95Mz848zK8FZ11JiKfLjGc7savK5u657H9Z"
private const val DEFAULT_WATCH_ACCOUNT = "8TgxbPoJxSxAi8uKXuX4nHCqB6fRwVi6zkRgZNpm5Xnr"

