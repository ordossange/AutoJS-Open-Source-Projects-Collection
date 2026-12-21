enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "autojs6-plugin-three-tally-sheet"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        google()
    }
    plugins {
        id("io.github.supermonster003.autojs6-platform-versions") version "1.9.1"
        // The shared 16 KB page alignment gate (roadmap D25, D48): Compose ui-graphics brings libandroidx.graphics.path.so.
        // zh-CN: 共享的 16 KB 页对齐门禁 (路线图 D25, D48): Compose ui-graphics 带入 libandroidx.graphics.path.so.
        id("io.github.supermonster003.autojs6-native-alignment") version "1.9.1"
        id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
        // Builds libs/poi-shaded-5.5.1.jar from the poi-shaded module (roadmap D27, P0.1) and libs/sods-shaded-1.10.1.jar
        // from the sods-shaded module (roadmap D244, P6.2).
        // zh-CN: 由 poi-shaded 模块构建 libs/poi-shaded-5.5.1.jar (路线图 D27, P0.1), 由 sods-shaded 模块构建
        // libs/sods-shaded-1.10.1.jar (路线图 D244, P6.2).
        id("com.gradleup.shadow") version "9.6.1"
    }
}

plugins {
    id("io.github.supermonster003.autojs6-platform-versions")
    // @Hint by SuperMonster003 on Sep 14, 2025.
    //  ! Enable JDK auto-resolution/download capability for build modules.
    //  ! zh-CN: 让构建模块具备 JDK 自动解析/下载能力.
    id("org.gradle.toolchains.foojay-resolver-convention")
}

includeBuild("build-logic")

include(":app")
include(":poi-shaded")
include(":sods-shaded")
