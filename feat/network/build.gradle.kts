import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    alias(libs.plugins.androidLint)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.ktorfit)
}

kotlin {
    androidLibrary {
        namespace = "com.houvven.cilicili.network"
        compileSdk = 36
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach {
        it.binaries.framework {
            baseName = "NetworkKit"
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.feat.annotations)
                implementation(projects.feat.settingsWrapper)
                implementation(ktorLibs.client.core)
                implementation(ktorLibs.client.logging)
                implementation(ktorLibs.client.contentNegotiation)
                implementation(ktorLibs.serialization.kotlinx.json)

                api(libs.ktorfit.lib)
                implementation(libs.cryptography.core)
                implementation(libs.cryptography.provider.optimal)
                implementation(libs.logging)
                implementation(libs.kotlinx.datetime)
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        androidMain.dependencies {
            implementation(ktorLibs.client.okhttp)
        }
        appleMain.dependencies {
            implementation(ktorLibs.client.darwin)
        }
    }
}


dependencies {
    add("kspCommonMainMetadata", projects.feat.annotationsProcessor)
}