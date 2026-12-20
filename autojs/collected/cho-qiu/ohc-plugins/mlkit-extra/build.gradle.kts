import java.io.File
import java.util.Base64

plugins {
    id("com.android.application")
    alias(libs.plugins.kotlin.android)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(versions.javaVersionInt))
    }
}

android {
    namespace = "org.autojs.plugin.mlkit.extra"
    compileSdk = versions.compile

    defaultConfig {
        applicationId = "org.autojs.plugin.mlkit.extra"
        minSdk = versions.mini
        targetSdk = versions.target
        versionCode = 1
        versionName = "16.0.1"

        ndk {
            abiFilters += listOf("arm64-v8a")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    val ciReleaseSigning =
        if (System.getenv("CI") == "true" && !System.getenv("KEYSTORE_BASE64").isNullOrEmpty()) {
            val file = File.createTempFile("key", "jks")
            val bytes = Base64.getDecoder().decode(System.getenv("KEYSTORE_BASE64"))
            file.writeBytes(bytes)
            signingConfigs.create("release") {
                enableV1Signing = true
                enableV2Signing = true
                enableV3Signing = true
                storeFile = file
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        } else null

    buildTypes {
        named("release") {
            isMinifyEnabled = false
            signingConfig = ciReleaseSigning ?: signingConfigs.getByName("debug")
        }
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
    implementation(libs.mlkit.common)
    implementation(libs.mlkit.text.recognition.japanese)
    implementation(libs.mlkit.text.recognition.korean)
    implementation(libs.mlkit.text.recognition.devanagari)
    implementation(libs.google.gson)
}
