package com.yet.data.di

import com.yet.data.api.HouseApi
import com.yet.data.api.createHouseApi
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
@ComponentScan("com.yet.data.api")
class ApiModule {

    @Single
    fun provideJson(): Json =
        Json {
            ignoreUnknownKeys = true
            encodeDefaults = true
            isLenient = true
            coerceInputValues = true
        }

    @Single
    fun provideHttpClient(json: Json): HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(json)
        }
        install(HttpTimeout)

        install(Logging) {
            level = LogLevel.ALL
        }
    }

    @Single
    fun provideKtorfit(httpClient: HttpClient): Ktorfit =
        Ktorfit.Builder()
            .baseUrl("http://jumbo.galagen.net:2205/")
            .httpClient(httpClient)
            .build()

    @Single
    fun provideHouseApi(ktorfit: Ktorfit): HouseApi {
        return ktorfit.createHouseApi()
    }
}