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
}

val globalApplicationId = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"

// Minimum host build (roadmap 5.5, D45, D234, D466): 6642, the local build of host 6.8.1 that carries xlsx contract
// version 2 and the other 1.1.0 host items (host VERSION_BUILD became 6642 on 2026-11-17, contract 2 landed on
// 2026-11-18, so no 6641 build has it); 1.0.0 required 6641 (D229). Keep it in sync with
// ThreeTallySheetContract.REQUIRED_HOST_VERSION and .readme/common.json.
// zh-CN: 最低宿主构建号 (路线图 5.5, D45, D234, D466): 6642, 即带 xlsx 契约版本 2 与其他 1.1.0 宿主条目的宿主 6.8.1 本地构建号 (宿主
// VERSION_BUILD 于 2026-11-17 变为 6642, 契约 2 于 2026-11-18 落库, 因此 6641 的构建都没有它); 1.0.0 要求 6641 (D229).
// 与 ThreeTallySheetContract.REQUIRED_HOST_VERSION 和 .readme/common.json 保持一致.
val requiredHostVersion = 6642

val buildTypeDebug = "debug"
val buildTypeRelease = "release"

// The POI spike of roadmap P0.1 (`gradlew -PtallySpike ...`): two extra build types, spikeDebug (no minification) and
// spikeRelease (R8 full mode with the release rules), add the spike screen of src/spike under the application id suffix
// `.spike`, so `.python/run_poi_spike.py` can run the checklist on an emulator next to the plugin itself. Without the
// property the build types do not exist, so normal builds and CI never compile the spike.
// zh-CN: 路线图 P0.1 的 POI spike (`gradlew -PtallySpike ...`): 两个额外的构建类型 spikeDebug (不压缩) 与 spikeRelease (R8 full
// mode, 沿用 release 规则) 以应用 ID 后缀 `.spike` 加入 src/spike 的 spike 界面, 使 `.python/run_poi_spike.py` 能在模拟器上与插件
// 本身并存地执行清单. 不带该属性时这两个构建类型不存在, 因此常规构建与 CI 不编译 spike.
val spikeEnabled = providers.gradleProperty("tallySpike").isPresent
val buildTypeSpikeDebug = "spikeDebug"
val buildTypeSpikeRelease = "spikeRelease"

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

// The host contract AARs (roadmap 5.5): xlsx-api (roadmap P1.1), explorer-action-api and common-plugin-api. Release AARs
// only, staged under libs/ and pinned by locks/host-api-aars.lock; libs/README.md records where each one comes from.
// zh-CN: 宿主契约 AAR (路线图 5.5): xlsx-api (路线图 P1.1), explorer-action-api 与 common-plugin-api. 只接受 release AAR, 暂存于
// libs/ 并由 locks/host-api-aars.lock 固定; 来源见 libs/README.md.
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

// Apache POI with its dependencies and the relocated StAX implementation (roadmap D26, D27, P0.1), rebuilt and compared
// byte for byte by the poi-shaded project; the app only consumes the checked-in copy, verified against
// libs/poi-shaded.sha256.
// zh-CN: Apache POI 连同其依赖与重定位的 StAX 实现 (路线图 D26, D27, P0.1), 由 poi-shaded 工程重建并逐字节比对; app 只使用入库副本,
// 按 libs/poi-shaded.sha256 校验.
val poiShadedJar: File = run {
    val digestLine = rootProject.file("libs/poi-shaded.sha256").readText().trim()
    val fileName = digestLine.substringAfter("  ")
    check(fileName.matches(Regex("poi-shaded-[0-9.]+\\.jar"))) { "Invalid libs/poi-shaded.sha256: $digestLine" }
    verifiedFile("libs/$fileName", digestLine.substringBefore("  "), "poi-shaded")
}

// SODS, the ODS engine (roadmap D233, D244, P6.2), with its StAX references relocated to the package of the POI jar,
// which provides the StAX API and its implementation; rebuilt and compared by the sods-shaded project, consumed as the
// checked-in copy verified against libs/sods-shaded.sha256.
// zh-CN: ODS 引擎 SODS (路线图 D233, D244, P6.2), 其 StAX 引用已改写为 POI jar 的重定位包名 (StAX API 与实现由 POI jar 提供);
// 由 sods-shaded 工程重建并比对, app 使用按 libs/sods-shaded.sha256 校验的入库副本.
val sodsShadedJar: File = run {
    val digestLine = rootProject.file("libs/sods-shaded.sha256").readText().trim()
    val fileName = digestLine.substringAfter("  ")
    check(fileName.matches(Regex("sods-shaded-[0-9.]+\\.jar"))) { "Invalid libs/sods-shaded.sha256: $digestLine" }
    verifiedFile("libs/$fileName", digestLine.substringBefore("  "), "sods-shaded")
}

run {
    // The extra TLS trust anchor of res/xml/network_security_config.xml (roadmap P4.1, the update check on Android 7.0;
    // copied from 3-Paper PDF, which took it from 3-Macaw Speech cf32b5e): the ISRG Root X1 certificate in DER form,
    // locked in locks/trust-anchors.lock and checked again by TrustAnchorsTest.
    // zh-CN: res/xml/network_security_config.xml 的额外 TLS 信任锚 (路线图 P4.1, Android 7.0 上的更新检查; 照搬 3-Paper PDF, 其源自
    // 3-Macaw Speech cf32b5e): DER 格式的 ISRG Root X1 证书, 锁定在 locks/trust-anchors.lock 中, TrustAnchorsTest 再次核对.
    val entries = readLock("locks/trust-anchors.lock")
    val names = entries.keys.filter { it.endsWith(".path") }.map { it.removeSuffix(".path") }.sorted()
    check(names == listOf("isrg-root-x1")) { "locks/trust-anchors.lock must list isrg-root-x1" }
    check(entries.keys == setOf("format") + names.flatMap { name -> listOf("path", "sha256", "url", "subject", "notAfter").map { "$name.$it" } }) {
        "Unexpected keys in locks/trust-anchors.lock"
    }
    names.forEach { name ->
        val path = entries.getValue("$name.path")
        check(path == "app/src/main/res/raw/${name.replace('-', '_')}.der") { "trust anchor $name must be the DER file of res/raw" }
        verifiedFile(path, entries["$name.sha256"], "trust anchor $name")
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

        // Identity strings come from the build and are never translated (new repository specification 11).
        // zh-CN: 身份字符串来自构建, 不翻译 (新仓库规范第 11 节).
        resValue("string", "app_name", "3-Tally Sheet")
        // Brand name answered as PluginInfo.name; never translated (roadmap 5.5). zh-CN: PluginInfo.name 使用的品牌名, 不翻译 (路线图 5.5).
        resValue("string", "plugin_name", "3-Tally Sheet")
        resValue("string", "plugin_author", "SuperMonster003")
        resValue("string", "plugin_id", "three-tally-sheet")
        resValue("string", "plugin_engine", "xlsx")
        resValue("string", "plugin_variant", "default")
        resValue("string", "plugin_requires_host_version", "$requiredHostVersion")
        resValue("string", "plugin_version_date", utils.getDateString("MMM d, yyyy", "GMT+08:00"))
    }

    // Roadmap D25, P0.1: POI reaches java.time, java.nio.file and other Java 8+ APIs that API 24 - 25 lack; the nio flavor
    // of the desugared library covers them.
    // zh-CN: 路线图 D25, P0.1: POI 会用到 API 24 - 25 缺少的 java.time, java.nio.file 等 Java 8+ API; nio 版的脱糖库覆盖它们.
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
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
        val proguardFiles = arrayOf<Any>(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro",
        )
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
        if (spikeEnabled) {
            create(buildTypeSpikeDebug) {
                initWith(getByName(buildTypeDebug))
                applicationIdSuffix = ".spike"
                matchingFallbacks += buildTypeDebug
            }
            create(buildTypeSpikeRelease) {
                initWith(getByName(buildTypeRelease))
                applicationIdSuffix = ".spike"
                matchingFallbacks += buildTypeRelease
            }
        }
    }

    // Device tests open the committed samples of samples/fixtures (P0.4) as androidTest assets.
    // zh-CN: 设备测试把 samples/fixtures 的入库样例 (P0.4) 作为 androidTest 资产打开.
    sourceSets.named("androidTest") {
        assets.directories.add(rootProject.file("samples/fixtures").absolutePath)
    }

    if (spikeEnabled) {
        listOf(buildTypeSpikeDebug, buildTypeSpikeRelease).forEach { name ->
            sourceSets.named(name) {
                kotlin.directories += "src/spike/java"
                manifest.srcFile("src/spike/AndroidManifest.xml")
                // The minimal workbooks of samples/fixtures (P0.4) are the cold open inputs.
                // zh-CN: samples/fixtures 的最小工作簿 (P0.4) 作为冷启动打开的输入.
                assets.directories.add(rootProject.file("samples/fixtures").absolutePath)
            }
        }
    }

    buildFeatures {
        aidl = true
        buildConfig = true
        compose = true
        resValues = true
    }

    // Single universal APK (roadmap D25): no `splits` block, PluginInfo.supportedAbis is an explicit empty array, and the
    // only native code is the Compose library listed in `allowedNativeLibraries` below (roadmap D48).
    // zh-CN: 单个 universal APK (路线图 D25): 没有 `splits` 块, PluginInfo.supportedAbis 为显式空数组, 唯一的原生代码是下方
    // `allowedNativeLibraries` 列出的 Compose 库 (路线图 D48).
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
        // Resources of libraries inside poi-shaded that no spreadsheet path reads (roadmap P0.1): Beider-Morse phonetic
        // rules of commons-codec, the XSD sources of XMLBeans, commons-math3 data files, the slide show templates and
        // preset shape geometry of XSLF / sl.draw (rendering is out of scope, roadmap D28) and the slide show service files.
        // zh-CN: poi-shaded 内各库中任何表格路径都不读取的资源 (路线图 P0.1): commons-codec 的 Beider-Morse 语音规则, XMLBeans 的 XSD
        // 源文件, commons-math3 数据文件, XSLF / sl.draw 的幻灯片模板与预设形状几何 (不做渲染, 路线图 D28), 以及幻灯片相关服务文件.
        resources.excludes.addAll(
            listOf(
                "org/apache/commons/codec/language/**",
                "org/apache/xmlbeans/metadata/src/**",
                "assets/org/apache/commons/math3/**",
                "org/apache/poi/xslf/**",
                "org/apache/poi/sl/draw/geom/presetShapeDefinitions.xml",
                "META-INF/services/org.apache.poi.sl.draw.ImageRenderer",
                "META-INF/services/org.apache.poi.sl.usermodel.MetroShapeProvider",
                "META-INF/services/org.apache.poi.sl.usermodel.SlideShowProvider",
            ),
        )
    }

    bundle {
        language.enableSplit = false
        density.enableSplit = false
        abi.enableSplit = false
    }
}

// Native code inventory (roadmap D48, P0.2): neither the plugin nor POI and its dependencies carry native code, but
// Compose ui-graphics depends on androidx.graphics:graphics-path, whose libandroidx.graphics.path.so is packaged for four
// ABIs (the 3-Maple Image finding). The APK stays one universal package; the shared gate enforces 16 KB alignment for the
// 64-bit ABIs and appendDigestToReleasedFiles asserts that exactly these libraries are present and stored uncompressed.
// zh-CN: 原生代码清单 (路线图 D48, P0.2): 插件, POI 及其依赖都没有原生代码, 但 Compose ui-graphics 依赖
// androidx.graphics:graphics-path, 其 libandroidx.graphics.path.so 打包了四个 ABI (3-Maple Image 的发现). APK 保持单个 universal 包;
// 共享门禁对 64 位 ABI 强制 16 KB 对齐, appendDigestToReleasedFiles 断言恰好包含这些库且以不压缩方式存储.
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
                    val suffix = if (variant.buildType?.startsWith("spike") == true) "-${variant.buildType}" else ""
                    "${rootProject.name}-v$version$suffix.${utils.FILE_EXTENSION_APK}".lowercase()
                },
            )
        }
    }
}

dependencies {
    implementation(files(hostApiAars))

    // Roadmap D26, D27: Apache POI 5.5.1 with XMLBeans, Commons, log4j-api and the relocated aalto-xml StAX implementation.
    implementation(files(poiShadedJar))
    // Roadmap D233, D244: SODS 1.10.1 (Unlicense), the ODS engine of 1.1.0 (P7); it needs the POI jar above.
    implementation(files(sodsShadedJar))
    // Roadmap D26: encoding detection of csv input (MPL-1.1).
    implementation(libs.juniversalchardet)
    coreLibraryDesugaring(libs.desugar.jdk.libs.nio)

    implementation(libs.core.ktx)

    // Jetpack Compose (roadmap D25, P3 / P4): the BOM is the single version source; activity-compose follows it.
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.runtime)
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.animation)
    implementation(libs.compose.activity)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.navigation.compose)
    debugImplementation(libs.compose.ui.tooling)
    // No ui-test-manifest: the Compose tests use createEmptyComposeRule and launch the real activities, while
    // ui-test-manifest would merge an exported androidx.activity.ComponentActivity into the debug APK.

    // Material Color Utilities (MaterialKolor, MIT): the HCT tone rule of the theme accent (standalone settings
    // specification section 6), the same artifact as 3-Prism Camera and 3-Slate Studio.
    // zh-CN: Material Color Utilities (MaterialKolor, MIT): 主题色的 HCT 色调规则 (独立设置规范第 6 节), 与 3-Prism Camera 及
    // 3-Slate Studio 相同.
    implementation(libs.material.color.utilities)

    testImplementation(libs.junit)
    testImplementation(libs.org.json)
    androidTestImplementation(libs.test.ext.junit)
    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.test.rules)
    // Compose UI tests pull Espresso 3.5.0, whose idling sync reflects on InputManager.getInstance (gone on API 36).
    androidTestImplementation(libs.test.espresso.core)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.compose.ui.test.junit4)
}

// Runtime dependency lock (roadmap D46, P0.2): every Maven artifact the release APK packages, as `group:artifact=version`.
// writeRuntimeDependencyLock rewrites it after a dependency change; verifyRuntimeDependencyLock (run by `check` and by
// every release build) fails when the resolved graph differs. THIRD_PARTY_NOTICES.md, which
// .python/generate_third_party_notices.py renders from this lock and from the fixed module list of libs/poi-shaded-5.5.1.jar,
// cannot drift from what ships.
// zh-CN: 运行时依赖锁 (路线图 D46, P0.2): release APK 打包的全部 Maven 产物, 每行 `group:artifact=version`. 依赖变更后由
// writeRuntimeDependencyLock 重写; verifyRuntimeDependencyLock (`check` 与每次 release 构建都会运行) 在解析结果不一致时失败.
// .python/generate_third_party_notices.py 依据此锁与 libs/poi-shaded-5.5.1.jar 的固定模块清单生成 THIRD_PARTY_NOTICES.md,
// 因此不会与实际打包内容漂移.
val runtimeDependencyLock: File = rootProject.file("locks/runtime-dependencies.lock")

fun runtimeDependencyLockText(modules: List<String>): String = buildString {
    append("# Maven artifacts packaged into the release APK (roadmap D46, P0.2), from the releaseRuntimeClasspath configuration.\n")
    append("# Generated by `gradlew :app:writeRuntimeDependencyLock`; `:app:verifyRuntimeDependencyLock` (run by `check` and by\n")
    append("# release builds) fails when the resolved graph differs. After a change, run `py .python/generate_third_party_notices.py`.\n")
    append("# libs/poi-shaded-5.5.1.jar is a file dependency; its modules are listed in locks/poi-shaded-modules.lock.\n")
    append("format=1\n")
    modules.forEach { append(it).append('\n') }
}

fun Task.releaseRuntimeModules(): Provider<List<String>> = project.configurations.named("releaseRuntimeClasspath").flatMap { configuration ->
    configuration.incoming.artifacts.resolvedArtifacts.map { artifacts ->
        // The staged host AARs and the shaded POI jar are file dependencies and carry no module identifier.
        // zh-CN: 暂存的宿主 AAR 与合并后的 POI jar 是文件依赖, 没有模块标识.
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
        outputs.file(lockFile)
        outputs.upToDateWhen { false }
        doLast {
            lockFile.writeText(runtimeDependencyLockText(modules.get()), Charsets.UTF_8)
            println("Wrote ${modules.get().size} modules to $lockFile")
        }
    }

    register("verifyRuntimeDependencyLock") {
        group = "verification"
        description = "Fails when locks/runtime-dependencies.lock differs from the release runtime classpath"
        val modules = releaseRuntimeModules()
        val lockFile = runtimeDependencyLock
        inputs.file(lockFile)
        mustRunAfter("writeRuntimeDependencyLock")
        doLast {
            val locked = lockFile.readLines().filter { it.isNotBlank() && !it.startsWith("#") && it != "format=1" }
            val resolved = modules.get()
            check(locked == resolved && lockFile.readText() == runtimeDependencyLockText(resolved)) {
                "locks/runtime-dependencies.lock is stale: added ${resolved - locked.toSet()}, removed ${locked - resolved.toSet()}. " +
                    "Run `gradlew :app:writeRuntimeDependencyLock`, then `py .python/generate_third_party_notices.py`."
            }
        }
    }

    // Roadmap D43, P0.4: the xls samples come from POI on the JVM. This runs XlsFixtureFilesTest of the debug unit tests
    // with a system property that makes it write samples/fixtures/{minimal,multi-sheet}.xls; plain test runs then check
    // the committed bytes against the generator.
    // zh-CN: 路线图 D43, P0.4: xls 样例由 JVM 上的 POI 生成. 本任务运行 debug 单元测试中的 XlsFixtureFilesTest, 并以系统属性让它写出
    // samples/fixtures/{minimal,multi-sheet}.xls; 普通测试运行则核对入库字节与生成器的输出.
    register<Test>("generateXlsFixtures") {
        group = "build setup"
        description = "Writes the xls samples of samples/fixtures with POI (roadmap D43)"
        val unitTest = named<Test>("testDebugUnitTest").get()
        dependsOn(unitTest.taskDependencies)
        testClassesDirs = unitTest.testClassesDirs
        classpath = unitTest.classpath
        useJUnit()
        filter.includeTestsMatching("*.fixtures.XlsFixtureFilesTest")
        systemProperty("tally.fixtures.write", rootProject.layout.projectDirectory.dir("samples/fixtures").asFile.absolutePath)
        binaryResultsDirectory.set(layout.buildDirectory.dir("test-results/generateXlsFixtures/binary"))
        reports.junitXml.outputLocation.set(layout.buildDirectory.dir("test-results/generateXlsFixtures"))
        reports.html.outputLocation.set(layout.buildDirectory.dir("reports/tests/generateXlsFixtures"))
        testLogging.showStandardStreams = true
        outputs.upToDateWhen { false }
    }

    named("check") { dependsOn("verifyRuntimeDependencyLock") }
    matching { it.name == "preReleaseBuild" }.configureEach { dependsOn("verifyRuntimeDependencyLock") }

    // Single signed release APK (roadmap D25, the 3-Chime Alarm form): exactly one APK, a valid signature, exactly the native
    // libraries of `allowedNativeLibraries` stored uncompressed, then `{ROOT_PROJECT_NAME}-v{VERSION_NAME}-{CRC32}.apk` in
    // releases/.
    // zh-CN: 单个已签名 release APK (路线图 D25, 3-Chime Alarm 形态): 恰好一个 APK, 签名有效, 原生库恰为 `allowedNativeLibraries`
    // 且不压缩存储, 然后以 `{ROOT_PROJECT_NAME}-v{VERSION_NAME}-{CRC32}.apk` 放入 releases/.
    register("appendDigestToReleasedFiles") {
        group = "distribution"
        description = "Builds and verifies the single signed release APK of 3-Tally Sheet, then appends its CRC32 digest"
        dependsOn("assembleRelease")
        doLast {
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
                    "Roadmap D48: unexpected native library set in ${apk.name}: ${natives.map { it.name }.sorted()}"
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
