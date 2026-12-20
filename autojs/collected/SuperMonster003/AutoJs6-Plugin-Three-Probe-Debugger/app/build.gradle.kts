import com.android.apksig.ApkVerifier
import org.gradle.api.artifacts.component.ModuleComponentIdentifier
import org.gradle.api.provider.Property
import java.security.MessageDigest
import java.util.zip.ZipEntry
import java.util.zip.ZipFile

plugins {
    id("io.github.supermonster003.autojs6-native-alignment")
    id("org.autojs.build.utils")
    id("org.autojs.build.versions")
    id("org.autojs.build.signs")
    id("org.autojs.build.jvm-convention")
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

val globalApplicationId = "io.github.supermonster003.autojs6.plugin.three.probe.debugger"

// Minimum host build (roadmap T28): 6641, the first host build that carries the debug adapter contract
// (DebugAdapterIds.REQUIRED_HOST_VERSION_CODE, roadmap P2.1). Keep it in sync with ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION.
// zh-CN: 最低宿主构建号 (路线图 T28): 6641, 即首个带调试适配器契约的宿主构建 (DebugAdapterIds.REQUIRED_HOST_VERSION_CODE, 路线图 P2.1).
// 与 ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION 保持一致.
val requiredHostVersion = 6641

val buildTypeDebug = "debug"
val buildTypeRelease = "release"

// The DAP codec comparison of roadmap P0.3 (T14, Q30): `gradlew -Pprobe.codecSpike=lsp4j|kotlinx ...` adds one codec with
// the shared round trip of src/codecSpike to the main source set, so the APK size and method count can be compared with a
// build without the property. HomeActivity runs the round trip on start in such a build (BuildConfig.CODEC_SPIKE) and
// shows the result. Without the property nothing of src/codecSpike is packaged; the JVM tests always run both codecs.
// zh-CN: 路线图 P0.3 (T14, Q30) 的 DAP 编解码对比: `gradlew -Pprobe.codecSpike=lsp4j|kotlinx ...` 把其中一种编解码连同
// src/codecSpike 的共用回环加入主源码集, 以便与不带该属性的构建比较 APK 体积与方法数. 这类构建中 HomeActivity 启动时运行回环
// (BuildConfig.CODEC_SPIKE) 并显示结果. 不带该属性时 src/codecSpike 不进 APK; JVM 测试始终运行两种编解码.
val codecSpike: String = providers.gradleProperty("probe.codecSpike").orNull.orEmpty().also {
    check(it in setOf("", "lsp4j", "kotlinx")) { "probe.codecSpike must be lsp4j or kotlinx, got $it" }
}

fun File.sha256(): String = inputStream().buffered().use { input ->
    val digest = MessageDigest.getInstance("SHA-256")
    val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
    while (true) {
        val count = input.read(buffer)
        if (count < 0) break
        digest.update(buffer, 0, count)
    }
    digest.digest().joinToString("") { "%02x".format(it) }
}

// Lock files (new repository specification 5.5): `format=1` first, unique keys, comments and blank lines skipped.
// zh-CN: 锁文件 (新仓库规范 5.5): 首行 `format=1`, 键唯一, 跳过注释与空行.
fun readLock(path: String): Map<String, String> {
    val lockFile = rootProject.file(path)
    check(lockFile.isFile) { "Missing $path" }
    val entries = LinkedHashMap<String, String>()
    lockFile.readLines().map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }.forEach { line ->
        val key = line.substringBefore('=').trim()
        check(line.contains('=') && entries.put(key, line.substringAfter('=').trim()) == null) { "Malformed or duplicate entry in $path: $line" }
    }
    check(entries["format"] == "1") { "Unsupported lock format in $path" }
    return entries
}

fun verifiedFile(path: String, expected: String?, label: String): File {
    val file = rootProject.file(path)
    check(file.isFile) { "Missing $path ($label)" }
    check(expected != null && expected.matches(Regex("[0-9a-f]{64}"))) { "Invalid SHA-256 for $label" }
    val actual = file.sha256()
    check(actual == expected) { "SHA-256 mismatch for $path: expected $expected, actual $actual" }
    return file
}

// The host contract AARs (roadmap 5.5): common-plugin-api and debug-adapter-api (T40). Release AARs only, staged under
// libs/ and pinned by locks/host-api-aars.lock; libs/README.md records where each one comes from.
// zh-CN: 宿主契约 AAR (路线图 5.5): common-plugin-api 与 debug-adapter-api (T40). 只接受 release AAR, 暂存于 libs/ 并由
// locks/host-api-aars.lock 固定; 来源见 libs/README.md.
val hostApiAars: List<File> = run {
    val entries = readLock("locks/host-api-aars.lock")
    val names = entries.keys.filter { it.endsWith(".file") }.map { it.removeSuffix(".file") }.sorted()
    check(entries.keys == setOf("format") + names.flatMap { listOf("$it.file", "$it.sha256") }) { "Unexpected keys in locks/host-api-aars.lock" }
    names.map { name ->
        val fileName = entries.getValue("$name.file")
        check(fileName == File(fileName).name && fileName.endsWith(".aar") && !fileName.endsWith("-debug.aar")) { "Invalid $name.file" }
        verifiedFile("libs/$fileName", entries["$name.sha256"], name)
    }
}

android {
    namespace = globalApplicationId
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        applicationId = globalApplicationId
        minSdk = versions.sdkVersionMin
        targetSdk = versions.sdkVersionTarget
        versionCode = versions.appVersionCode
        versionName = versions.appVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // The identity strings of roadmap section 4 (D1) live in res/values/strings_donottranslate.xml and are never translated;
        // only the values the build computes come from here (new repository specification 11).
        // zh-CN: 路线图第 4 节的身份字符串 (D1) 放在 res/values/strings_donottranslate.xml, 不翻译; 这里只提供由构建计算的值
        // (新仓库规范第 11 节).
        resValue("string", "plugin_requires_host_version", "$requiredHostVersion")
        resValue("string", "plugin_version_date", utils.getDateString("MMM d, yyyy", "GMT+08:00"))

        buildConfigField("String", "CODEC_SPIKE", "\"$codecSpike\"")
    }

    testOptions { unitTests.isIncludeAndroidResources = true }

    lint {
        abortOnError = true
    }

    signingConfigs {
        if (signs.isValid) {
            create(buildTypeRelease) {
                storeFile = signs.properties["storeFile"]?.let { file(it as String) }
                keyPassword = signs.properties["keyPassword"] as String
                keyAlias = signs.properties["keyAlias"] as String
                storePassword = signs.properties["storePassword"] as String
            }
        }
    }

    buildTypes {
        val proguardFiles = buildList<Any> {
            add(getDefaultProguardFile("proguard-android-optimize.txt"))
            add("proguard-rules.pro")
            if (codecSpike.isNotEmpty()) add("src/codecSpike/proguard-$codecSpike.pro")
        }.toTypedArray()
        val niceSigningConfig = takeIf { signs.isValid }?.let {
            signingConfigs.getByName(buildTypeRelease)
        }
        debug {
            isMinifyEnabled = false
            proguardFiles(*proguardFiles)
            niceSigningConfig?.let { signingConfig = it }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(*proguardFiles)
            niceSigningConfig?.let { signingConfig = it }
        }
    }

    sourceSets.named("main") {
        if (codecSpike.isNotEmpty()) {
            kotlin.directories += listOf("src/codecSpike/common/java", "src/codecSpike/$codecSpike/java")
        }
    }
    // The JVM tests run the round trip of both codecs (roadmap P0.3). zh-CN: JVM 测试运行两种编解码的回环 (路线图 P0.3).
    sourceSets.named("test") {
        if (codecSpike.isEmpty()) {
            kotlin.directories += listOf(
                "src/codecSpike/common/java", "src/codecSpike/lsp4j/java", "src/codecSpike/kotlinx/java", "src/codecSpike/test/java",
            )
        }
    }

    buildFeatures {
        buildConfig = true
        compose = true
        resValues = true
    }

    // Single universal APK (roadmap T15): no `splits` block, PluginInfo.supportedAbis is an explicit empty array, and the
    // only native code is the Compose library listed in `allowedNativeLibraries` below.
    // zh-CN: 单个 universal APK (路线图 T15): 没有 `splits` 块, PluginInfo.supportedAbis 为显式空数组, 唯一的原生代码是下方
    // `allowedNativeLibraries` 列出的 Compose 库.
    packaging {
        resources.pickFirsts.addAll(
            listOf(
                "META-INF/DEPENDENCIES",
                "META-INF/LICENSE",
                "META-INF/LICENSE.*",
                "META-INF/NOTICE",
                "META-INF/NOTICE.*",
                "META-INF/*.kotlin_module",
            ),
        )
    }

    bundle {
        language.enableSplit = false
        density.enableSplit = false
        abi.enableSplit = false
    }
}

// Native code inventory (roadmap T15): the plugin itself carries no native code, but Compose ui-graphics depends on
// androidx.graphics:graphics-path, whose libandroidx.graphics.path.so is packaged for four ABIs (the 3-Maple Image and
// 3-Tally Sheet finding). The APK stays one universal package; the shared gate enforces 16 KB alignment for the 64-bit ABIs
// and appendDigestToReleasedFiles asserts that exactly these libraries are present and stored uncompressed.
// zh-CN: 原生代码清单 (路线图 T15): 插件本身没有原生代码, 但 Compose ui-graphics 依赖 androidx.graphics:graphics-path, 其
// libandroidx.graphics.path.so 打包了四个 ABI (3-Maple Image 与 3-Tally Sheet 的发现). APK 保持单个 universal 包; 共享门禁对
// 64 位 ABI 强制 16 KB 对齐, appendDigestToReleasedFiles 断言恰好包含这些库且以不压缩方式存储.
val allowedNativeLibraries = listOf("arm64-v8a", "armeabi-v7a", "x86_64", "x86").map { "lib/$it/libandroidx.graphics.path.so" }
nativeAlignment { expectNoNativeLibraries.set(false) }

androidComponents {
    onVariants { variant ->
        variant.outputs.forEach { output ->
            val outputFileNameProperty = output.javaClass.methods.firstOrNull {
                it.name == "getOutputFileName" && it.parameterTypes.isEmpty()
            }?.invoke(output) as? Property<*>

            @Suppress("UNCHECKED_CAST")
            (outputFileNameProperty as? Property<String>)?.set(
                output.versionName.map { versionName ->
                    val version = versionName.replace("\\s".toRegex(), "-")
                    val suffix = if (codecSpike.isNotEmpty()) "-codec-$codecSpike" else ""
                    "${rootProject.name}-v$version$suffix.${utils.FILE_EXTENSION_APK}".lowercase()
                },
            )
        }
    }
}

dependencies {
    implementation(files(hostApiAars))

    implementation(libs.core.ktx)

    // The DAP codec and the listener settings (roadmap T14, P3.1): kotlinx.serialization with explicit serializers.
    // zh-CN: DAP 编解码与监听设置 (路线图 T14, P3.1): 使用显式序列化器的 kotlinx.serialization.
    implementation(libs.kotlinx.serialization.json)

    // Jetpack Compose (roadmap T15, P4): the BOM is the single version source; activity-compose follows it.
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.runtime)
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.activity)
    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)

    // Roadmap P4.1 / P4.2 (decisions T145 - T151): the navigation of the plugin's screens, the HCT accent of the
    // standalone settings specification and the QR code of the LAN address.
    // zh-CN: 路线图 P4.1 / P4.2 (决策 T145 - T151): 插件界面的导航, 独立设置规范的 HCT 主题色, 以及局域网地址的二维码.
    implementation(libs.navigation.compose)
    implementation(libs.material.color.utilities)
    implementation(libs.zxing.core)

    // Roadmap P0.3: the codec under comparison, only in a `-Pprobe.codecSpike` build.
    // zh-CN: 路线图 P0.3: 参与对比的编解码, 只在 `-Pprobe.codecSpike` 构建中打包.
    // The kotlinx codec already ships with the main source set. zh-CN: kotlinx 编解码已随主源集打包.
    when (codecSpike) {
        "lsp4j" -> implementation(libs.lsp4j.debug)
    }

    testImplementation(libs.junit)
    testImplementation(libs.org.json)
    testImplementation(libs.lsp4j.debug)
    testImplementation(libs.kotlinx.serialization.json)
    androidTestImplementation(libs.test.ext.junit)
    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.test.rules)
    androidTestImplementation(libs.test.espresso.core)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.compose.ui.test.junit4)
    // No ui-test-manifest: the Compose tests that set their own content run in ComposeTestActivity, a non-exported
    // activity of the debug source set, while ui-test-manifest would merge an exported
    // androidx.activity.ComponentActivity into the debug APK.
    // zh-CN: 不引入 ui-test-manifest: 自行设置内容的 Compose 测试运行在 debug 源集里不导出的 ComposeTestActivity 中, 而
    // ui-test-manifest 会往 debug APK 合并一个导出的 androidx.activity.ComponentActivity.
}

// Runtime dependency lock (new repository specification 5.5): every Maven artifact the release APK packages, as
// `group:artifact=version`. writeRuntimeDependencyLock rewrites it after a dependency change; verifyRuntimeDependencyLock (run
// by `check` and by every release build) fails when the resolved graph differs. THIRD_PARTY_NOTICES.md, which
// .python/generate_third_party_notices.py renders from this lock, cannot drift from what ships. A `-Pprobe.codecSpike` build
// adds a codec on purpose and skips the check.
// zh-CN: 运行时依赖锁 (新仓库规范 5.5): release APK 打包的全部 Maven 产物, 每行 `group:artifact=version`. 依赖变更后由
// writeRuntimeDependencyLock 重写; verifyRuntimeDependencyLock (`check` 与每次 release 构建都会运行) 在解析结果不一致时失败.
// .python/generate_third_party_notices.py 依据此锁生成 THIRD_PARTY_NOTICES.md, 因此不会与实际打包内容漂移. `-Pprobe.codecSpike`
// 构建有意加入编解码, 因此跳过该检查.
val runtimeDependencyLock: File = rootProject.file("locks/runtime-dependencies.lock")

fun runtimeDependencyLockText(modules: List<String>): String = buildString {
    append("# Maven artifacts packaged into the release APK, from the releaseRuntimeClasspath configuration.\n")
    append("# Generated by `gradlew :app:writeRuntimeDependencyLock`; `:app:verifyRuntimeDependencyLock` (run by `check` and by\n")
    append("# release builds) fails when the resolved graph differs. After a change, run `py .python/generate_third_party_notices.py`.\n")
    append("format=1\n")
    modules.forEach { append(it).append('\n') }
}

fun Task.releaseRuntimeModules(): Provider<List<String>> = project.configurations.named("releaseRuntimeClasspath").flatMap { configuration ->
    configuration.incoming.artifacts.resolvedArtifacts.map { artifacts ->
        // The staged host AARs are file dependencies and carry no module identifier.
        // zh-CN: 暂存的宿主 AAR 是文件依赖, 没有模块标识.
        artifacts.mapNotNull { artifact ->
            (artifact.id.componentIdentifier as? ModuleComponentIdentifier)?.let { "${it.group}:${it.module}=${it.version}" }
        }.distinct().sortedBy { it.substringBefore('=') }
    }
}

tasks {
    withType(JavaCompile::class.java) {
        options.encoding = "UTF-8"
    }

    register("writeRuntimeDependencyLock") {
        group = "build setup"
        description = "Rewrites locks/runtime-dependencies.lock from the release runtime classpath"
        val modules = releaseRuntimeModules()
        val lockFile = runtimeDependencyLock
        val spike = codecSpike
        outputs.file(lockFile)
        outputs.upToDateWhen { false }
        doLast {
            check(spike.isEmpty()) { "Refusing to write the runtime lock from a -Pprobe.codecSpike build" }
            lockFile.writeText(runtimeDependencyLockText(modules.get()), Charsets.UTF_8)
            println("Wrote ${modules.get().size} modules to $lockFile")
        }
    }

    register("verifyRuntimeDependencyLock") {
        group = "verification"
        description = "Fails when locks/runtime-dependencies.lock differs from the release runtime classpath"
        val modules = releaseRuntimeModules()
        val lockFile = runtimeDependencyLock
        val spike = codecSpike
        inputs.file(lockFile)
        mustRunAfter("writeRuntimeDependencyLock")
        doLast {
            if (spike.isNotEmpty()) {
                println("Skipped: -Pprobe.codecSpike=$spike adds a codec to the runtime classpath on purpose")
                return@doLast
            }
            val locked = lockFile.readLines().filter { it.isNotBlank() && !it.startsWith("#") && it != "format=1" }
            val resolved = modules.get()
            check(locked == resolved && lockFile.readText() == runtimeDependencyLockText(resolved)) {
                "locks/runtime-dependencies.lock is stale: added ${resolved - locked.toSet()}, removed ${locked - resolved.toSet()}. " +
                    "Run `gradlew :app:writeRuntimeDependencyLock`, then `py .python/generate_third_party_notices.py`."
            }
        }
    }

    named("check") { dependsOn("verifyRuntimeDependencyLock") }
    matching { it.name == "preReleaseBuild" }.configureEach { dependsOn("verifyRuntimeDependencyLock") }

    // Single signed release APK (roadmap T15, the 3-Chime Alarm form): exactly one APK, a valid signature, exactly the native
    // libraries of `allowedNativeLibraries` stored uncompressed, then `{ROOT_PROJECT_NAME}-v{VERSION_NAME}-{CRC32}.apk` in
    // releases/.
    // zh-CN: 单个已签名 release APK (路线图 T15, 3-Chime Alarm 形态): 恰好一个 APK, 签名有效, 原生库恰为 `allowedNativeLibraries`
    // 且不压缩存储, 然后以 `{ROOT_PROJECT_NAME}-v{VERSION_NAME}-{CRC32}.apk` 放入 releases/.
    register("appendDigestToReleasedFiles") {
        group = "distribution"
        description = "Builds and verifies the single signed release APK of 3-Probe Debugger, then appends its CRC32 digest"
        dependsOn("assembleRelease")
        val spike = codecSpike
        doLast {
            check(spike.isEmpty()) { "Refusing to collect a -Pprobe.codecSpike build as a release artifact" }
            check(signs.isValid) { "Release signing is not configured (sign.properties); refusing to collect an unsigned APK" }
            val extension = utils.FILE_EXTENSION_APK
            val prefix = "${rootProject.name}-v${versions.appVersionName.replace("\\s".toRegex(), "-")}".lowercase()
            val expectedName = "$prefix.$extension"
            val source = layout.buildDirectory.dir("outputs/apk/$buildTypeRelease").get().asFile
            val apks = source.listFiles { candidate -> candidate.extension == extension }.orEmpty()
            check(apks.map { it.name } == listOf(expectedName)) {
                "Unexpected release APK set in $source: expected [$expectedName], actual ${apks.map { it.name }.sorted()}"
            }
            val apk = apks.single()
            val verification = ApkVerifier.Builder(apk).build().verify()
            check(verification.isVerified) { "Invalid or unsigned release APK ${apk.name}: ${verification.errors}" }
            ZipFile(apk).use { zip ->
                val natives = zip.entries().asSequence().filter { it.name.startsWith("lib/") || it.name.endsWith(".so") }.toList()
                check(natives.map { it.name }.sorted() == allowedNativeLibraries.sorted()) {
                    "Roadmap T15: unexpected native library set in ${apk.name}: ${natives.map { it.name }.sorted()}"
                }
                check(natives.all { it.method == ZipEntry.STORED }) { "Native libraries must be stored uncompressed" }
            }
            val collectedName = "$prefix-${utils.digestCRC32(apk)}.$extension"
            val destination = file("$rootDir/${buildTypeRelease}s")
            check(destination.isDirectory || destination.mkdirs()) { "Cannot create $destination" }
            apk.copyTo(destination.resolve(collectedName), overwrite = true)
            destination.listFiles { file -> file.name.startsWith("$prefix-") && file.extension == extension }
                .orEmpty()
                .filter { it.name != collectedName }
                .forEach { stale -> check(stale.delete()) { "Cannot remove superseded artifact: $stale" } }
            println("Destination: $destination")
            println(collectedName)
        }
    }
}

extra {
    versions.handleIfNeeded(project, "", listOf(buildTypeDebug, buildTypeRelease))
}
