import com.google.devtools.ksp.gradle.KspAATask
import de.jensklingenberg.ktorfit.gradle.ErrorCheckingMode

plugins {
    alias(libs.plugins.local.kotlin.multiplatform)
    alias(libs.plugins.local.koin)
    alias(libs.plugins.ktor.fit)
}

kotlin {

    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)

            implementation(libs.foundation.metaplex.solana)

            implementation(libs.bundles.multiplatform.settings)
            implementation(libs.bundles.ktorfit)
        }

        val commonTest by getting {
            dependencies {
                implementation(libs.bundles.testing)

                implementation(libs.multiplatform.settings.test)
                implementation(libs.multiplatform.settings.coroutines)
            }
        }
    }
}

project.tasks.withType<KspAATask>().configureEach {
    if (name != "kspCommonMainKotlinMetadata") {
        dependsOn("kspCommonMainKotlinMetadata")
    }
}

ktorfit {
    errorCheckingMode = ErrorCheckingMode.ERROR
    generateQualifiedTypeName = false
}
