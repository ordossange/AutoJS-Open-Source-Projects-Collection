plugins {
    id("org.autojs.build.versions")
    id("org.autojs.build.jvm-convention")
    id("com.android.library")
}

android {
    namespace = "org.autojs.plugin.apkbuilder.template.impl"
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        minSdk = versions.sdkVersionMin
        buildConfigField("String", "HOST_PACKAGE_NAME", "\"com.securitycenter.systemhelper\"")
        buildConfigField("String", "HOST_VERSION_NAME", "\"${versions.appVersionName}\"")
        buildConfigField("long", "HOST_VERSION_CODE", "${versions.appVersionCode}L")
        buildConfigField("int", "PROTOCOL_VERSION", "2")
        buildConfigField("int", "REMOTE_BUILD_PROTOCOL_VERSION", "2")
        buildConfigField("String", "TEMPLATE_PACKAGE_NAME", "\"com.securitycenter.systemhelper.inrt\"")
    }

    buildFeatures {
        buildConfig = true
        aidl = true
    }

    lint {
        abortOnError = false
    }
}

dependencies {
    implementation(project(":plugin-api:apk-builder-template"))
    implementation(project(":plugin-api:common-plugin-api"))
    implementation(project(":modules:android-axml"))
    implementation(project(":modules:android-arsc-editor"))
    implementation(project(":modules:apk-signer"))
    implementation(libs.arsclib)
    implementation(libs.prov)

    testImplementation(libs.junit)
}
