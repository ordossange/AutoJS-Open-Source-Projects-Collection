import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

val versionProperties = Properties().apply { rootProject.file("version.properties").inputStream().use(::load) }

// sign.properties (ignored by git, see sign.properties.example) signs the release APK; without it the APK stays unsigned.
val signProperties = rootProject.file("sign.properties").takeIf { it.isFile }?.let { file ->
    Properties().apply { file.inputStream().use(::load) }
}

android {
    namespace = "io.github.supermonster003.autojs6.toolsample.javasample"
    compileSdk = 36

    defaultConfig {
        applicationId = "io.github.supermonster003.autojs6.toolsample.javasample"
        minSdk = 24
        targetSdk = 36
        versionCode = versionProperties.getProperty("VERSION_BUILD").toInt()
        versionName = versionProperties.getProperty("VERSION_NAME")
    }

    signingConfigs {
        if (signProperties != null) {
            create("release") {
                storeFile = rootProject.file(signProperties.getProperty("storeFile"))
                storePassword = signProperties.getProperty("storePassword")
                keyAlias = signProperties.getProperty("keyAlias")
                keyPassword = signProperties.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            // R8 keeps the contract classes through the consumer rules of autojs6-plugin-tool-api.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            signingConfig = signingConfigs.findByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation(libs.autojs6.plugin.tool.api)
    testImplementation(libs.junit)
}
