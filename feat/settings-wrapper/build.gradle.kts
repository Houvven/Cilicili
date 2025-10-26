import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
}

kotlin {
    androidLibrary {
        namespace = "com.houvven.cilicili.settings-wrapper"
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
            baseName = "SettingsWrapperKit"
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.multiplatformSettings)
            api(libs.multiplatformSettingsSerialization)
        }
    }
}