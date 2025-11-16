package com.yet.home.di


import com.yet.data.di.DataModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.ksp.generated.module
import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@OptIn(ExperimentalJsExport::class)
@JsExport
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        modules(
            DataModule().module,
            AppModule().module,
        )
        config?.invoke(this)
    }
}