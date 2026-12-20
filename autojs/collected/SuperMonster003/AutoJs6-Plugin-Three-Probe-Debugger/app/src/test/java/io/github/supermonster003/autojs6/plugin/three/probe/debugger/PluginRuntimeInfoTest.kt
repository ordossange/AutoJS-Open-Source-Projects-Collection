package io.github.supermonster003.autojs6.plugin.three.probe.debugger

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.RepositoryFiles.children
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.AdapterSupport
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.service.pluginRuntimeFields
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.DebugAdapterIds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The pure PluginInfo field mapping and the identity published by the build, the resources and the README sources
 * (roadmap section 4, D1, T15, T28, T40). The Android-backed `toPluginInfo()` / `capabilities()` mapping is exercised by
 * the device contract test.
 * zh-CN: 纯数据的 PluginInfo 字段映射, 以及构建, 资源与 README 源发布的身份 (路线图第 4 节, D1, T15, T28, T40). 依赖 Android 的
 * `toPluginInfo()` / `capabilities()` 映射由设备契约测试覆盖.
 */
class PluginRuntimeInfoTest {

    @Test
    fun `runtime fields keep the identity, the package version and no ABI`() {
        val fields = pluginRuntimeFields(
            name = APP_NAME,
            description = "Debug adapter",
            author = "SuperMonster003",
            id = "three-probe-debugger",
            engine = "debug-adapter",
            variant = "default",
            versionName = "1.0.0",
            versionCode = 3L,
            versionDate = "Nov 13, 2026",
        )
        assertEquals(APP_NAME, fields.name)
        assertEquals("Debug adapter", fields.description)
        assertEquals("@raw/plugin_instruction", fields.instruction)
        assertEquals(ThreeProbeDebuggerContract.INSTRUCTION_REFERENCE, fields.instruction)
        assertEquals("SuperMonster003", fields.author)
        assertEquals("three-probe-debugger", fields.id)
        assertEquals("debug-adapter", fields.engine)
        assertEquals("default", fields.variant)
        assertEquals("1.0.0", fields.versionName)
        assertEquals(3L, fields.versionCode)
        assertEquals("Nov 13, 2026", fields.versionDate)
        // Roadmap T15: the Compose library exists for all four ABIs, so the universal APK reports an empty list.
        // zh-CN: 路线图 T15: Compose 库四个 ABI 齐全, 因此 universal APK 报告空列表.
        assertEquals(emptyList<String>(), fields.supportedAbis)
        // Roadmap T28 / P2.1: the first host build that carries the debug adapter contract.
        // zh-CN: 路线图 T28 / P2.1: 首个带调试适配器契约的宿主构建.
        assertEquals(6641L, fields.requiredHostVersion)
        assertEquals(ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION, fields.requiredHostVersion)
        assertTrue(
            "the plugin never requires less than the contract module allows",
            fields.requiredHostVersion >= DebugAdapterIds.REQUIRED_HOST_VERSION_CODE,
        )
    }

    @Test
    fun `identity constants follow roadmap section 4 and the host contract module`() {
        assertEquals("three-probe-debugger", ThreeProbeDebuggerContract.PLUGIN_ID)
        assertEquals("debug-adapter", ThreeProbeDebuggerContract.ENGINE)
        assertEquals("default", ThreeProbeDebuggerContract.VARIANT)
        assertEquals("org.autojs.plugin.INFO", ThreeProbeDebuggerContract.INFO_ACTION)
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_ID, ThreeProbeDebuggerContract.INFO_CATEGORY)
        assertEquals("org.autojs.plugin.DEBUG_ADAPTER", ThreeProbeDebuggerContract.SERVICE_ACTION)
        assertEquals("debug-adapter", ThreeProbeDebuggerContract.SERVICE_CATEGORY)
        assertEquals("org.autojs.permission.PLUGIN", ThreeProbeDebuggerContract.PLUGIN_PERMISSION)
        assertEquals(":debug_adapter", ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX)
        assertEquals(8347, ThreeProbeDebuggerContract.DEFAULT_DAP_PORT)
        assertEquals(8348, ThreeProbeDebuggerContract.DEFAULT_RELAY_PORT)
        // Roadmap T40: the package name the host binds is the one this build publishes.
        // zh-CN: 路线图 T40: 宿主绑定的包名就是本构建发布的包名.
        assertEquals(PACKAGE_NAME, DebugAdapterIds.DEFAULT_PACKAGE_NAME)
        assertEquals(1, DebugAdapterContract.CONTRACT_VERSION)
        // Roadmap T24: only this host package may open a server. zh-CN: 路线图 T24: 只有该宿主包可以打开服务.
        assertEquals("org.autojs.autojs6", ThreeProbeDebuggerContract.HOST_PACKAGE_NAME)
        // Roadmap T14: DAP 1.71.x. zh-CN: 路线图 T14: DAP 1.71.x.
        assertEquals("1.71", ThreeProbeDebuggerContract.DAP_SPEC_VERSION)
    }

    @Test
    fun `the capability lists grow with the implemented items`() {
        // Decision T98: roadmap P3.3 declares Rhino and the features its request mapping implements, P3.7 adds Node.js
        // with `node_launch`, P3.8 `child_sessions`; the settings screen of P4.2 declares settings version 1 (T150).
        // zh-CN: 决策 T98: 路线图 P3.3 声明 Rhino 与请求映射实现的特性, P3.7 加入 Node.js 与 `node_launch`, P3.8 加入 `child_sessions`;
        // P4.2 的设置界面声明设置版本 1 (T150).
        assertEquals(listOf(DebugAdapterContract.ENGINE_RHINO, DebugAdapterContract.ENGINE_NODE), ThreeProbeDebuggerContract.ENGINES)
        assertEquals(
            DebugAdapterContract.FEATURES.filter { it in AdapterSupport.CURRENT.features },
            ThreeProbeDebuggerContract.FEATURES,
        )
        // P10.2d: the only reserved feature (one a version 1 host may lack) is the data breakpoint slot, which this build
        // implements. zh-CN: P10.2d: 唯一的保留特性 (版本 1 的宿主可以没有) 是数据断点, 本构建已实现.
        assertEquals(
            listOf(DebugAdapterContract.FEATURE_DATA_BREAKPOINTS),
            ThreeProbeDebuggerContract.FEATURES.filter { it in DebugAdapterContract.RESERVED_FEATURES },
        )
        assertEquals(1, ThreeProbeDebuggerContract.SETTINGS_VERSION)
        val fields = pluginRuntimeFields(
            name = APP_NAME,
            description = "Debug adapter",
            author = "SuperMonster003",
            id = "three-probe-debugger",
            engine = "debug-adapter",
            variant = "default",
            versionName = "1.0.0",
            versionCode = 11L,
            versionDate = "Nov 14, 2026",
        )
        assertEquals(ThreeProbeDebuggerContract.ENGINES, fields.engines)
        assertEquals(ThreeProbeDebuggerContract.FEATURES, fields.features)
        val known = setOf(DebugAdapterContract.ENGINE_RHINO, DebugAdapterContract.ENGINE_NODE)
        assertTrue("engines come from the contract vocabulary", known.containsAll(fields.engines))
    }

    @Test
    fun `the identity strings equal the constants`() {
        val identity = RepositoryFiles.xml("app/src/main/res/values/strings_donottranslate.xml").children("string").associate {
            it.getAttribute("name") to it.textContent
        }
        assertEquals(
            mapOf(
                "app_name" to APP_NAME,
                "plugin_author" to "SuperMonster003",
                "plugin_engine" to ThreeProbeDebuggerContract.ENGINE,
                "plugin_id" to ThreeProbeDebuggerContract.PLUGIN_ID,
                "plugin_name" to APP_NAME,
                "plugin_variant" to ThreeProbeDebuggerContract.VARIANT,
            ),
            identity,
        )
        RepositoryFiles.xml("app/src/main/res/values/strings_donottranslate.xml").children("string").forEach {
            assertEquals("identity strings are never translated", "false", it.getAttribute("translatable"))
        }
    }

    @Test
    fun `the build publishes the same identity as the constants and builds one universal APK`() {
        val build = RepositoryFiles.text("app/build.gradle.kts")
        val lines = build.lines().map { it.trim() }
        assertTrue("val globalApplicationId = \"$PACKAGE_NAME\"" in lines)
        assertTrue("namespace = globalApplicationId" in lines)
        assertTrue("applicationId = globalApplicationId" in lines)
        // The minimum host build is changed in the build script, the constant and the README sources together.
        // zh-CN: 最低宿主构建号在构建脚本, 常量与 README 源中一起修改.
        assertTrue("val requiredHostVersion = ${ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION}" in lines)
        assertTrue(
            """resValue("string", "plugin_requires_host_version", "${'$'}requiredHostVersion")""" in lines,
        )
        // Roadmap T15: one universal APK; the release task allows exactly the Compose library, stored uncompressed.
        // zh-CN: 路线图 T15: 单个 universal APK; release 任务只允许 Compose 库, 且以不压缩方式存储.
        assertFalse("no ABI splits (roadmap T15)", build.contains("splits {"))
        assertTrue("abi.enableSplit = false" in lines)
        assertTrue(build.contains("""register("appendDigestToReleasedFiles")"""))
        assertTrue(
            """val allowedNativeLibraries = listOf("arm64-v8a", "armeabi-v7a", "x86_64", "x86").map { "lib/${'$'}it/libandroidx.graphics.path.so" }""" in lines,
        )
        assertTrue("nativeAlignment { expectNoNativeLibraries.set(false) }" in lines)
        assertTrue(build.contains("check(natives.all { it.method == ZipEntry.STORED })"))
        assertTrue(build.contains("ApkVerifier.Builder(apk).build().verify()"))
        // The runtime dependency lock gates `check` and release builds. zh-CN: 运行时依赖锁把关 `check` 与 release 构建.
        assertTrue("""named("check") { dependsOn("verifyRuntimeDependencyLock") }""" in lines)
        assertTrue("""matching { it.name == "preReleaseBuild" }.configureEach { dependsOn("verifyRuntimeDependencyLock") }""" in lines)
        // Roadmap P0.3: the codec spike enters the APK only with -Pprobe.codecSpike, and never becomes a release artifact.
        // zh-CN: 路线图 P0.3: 编解码 spike 只在带 -Pprobe.codecSpike 时进入 APK, 且不会成为 release 产物.
        assertTrue("""check(it in setOf("", "lsp4j", "kotlinx")) { "probe.codecSpike must be lsp4j or kotlinx, got ${'$'}it" }""" in lines)
        assertTrue("""check(spike.isEmpty()) { "Refusing to collect a -Pprobe.codecSpike build as a release artifact" }""" in lines)

        val settings = RepositoryFiles.text("settings.gradle.kts")
        assertTrue(settings.lines().contains("""rootProject.name = "autojs6-plugin-three-probe-debugger""""))
    }

    @Test
    fun `the README sources publish the same identity as the constants`() {
        val common = RepositoryFiles.text(".readme/common.json")
        mapOf(
            "plugin_application_id" to PACKAGE_NAME,
            "plugin_id" to ThreeProbeDebuggerContract.PLUGIN_ID,
            "plugin_engine" to ThreeProbeDebuggerContract.ENGINE,
            "plugin_variant" to ThreeProbeDebuggerContract.VARIANT,
            "info_action" to ThreeProbeDebuggerContract.INFO_ACTION,
            "info_category" to ThreeProbeDebuggerContract.INFO_CATEGORY,
            "discovery_action" to ThreeProbeDebuggerContract.SERVICE_ACTION,
            "discovery_category" to ThreeProbeDebuggerContract.SERVICE_CATEGORY,
            "service_process" to ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX,
            "dap_port" to ThreeProbeDebuggerContract.DEFAULT_DAP_PORT.toString(),
            "relay_port" to ThreeProbeDebuggerContract.DEFAULT_RELAY_PORT.toString(),
            "required_host_version_code" to ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION.toString(),
            "app_name" to APP_NAME,
        ).forEach { (key, value) ->
            assertTrue(".readme/common.json must publish $key = $value", common.contains(""""$key": "$value""""))
        }
    }

    @Test
    fun `the package of the Kotlin sources is the application id`() {
        assertEquals(PACKAGE_NAME, ThreeProbeDebuggerContract::class.java.packageName)
    }

    private companion object {
        const val PACKAGE_NAME = "io.github.supermonster003.autojs6.plugin.three.probe.debugger"
        const val APP_NAME = "3-Probe Debugger"
    }

}
