package io.github.supermonster003.autojs6.plugin.three.probe.debugger

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.RepositoryFiles.android
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.RepositoryFiles.androidOrNull
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.RepositoryFiles.child
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.RepositoryFiles.children
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.LauncherIconMode
import org.autojs.plugin.common.api.PluginActions
import org.autojs.plugin.debug.adapter.api.DebugAdapterActions
import org.autojs.plugin.common.api.PluginCapabilityKeys
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

/**
 * Keeps `AndroidManifest.xml` and [ThreeProbeDebuggerContract] from drifting apart: the host discovers the plugin
 * through the Manifest (Wake activity, INFO and DEBUG_ADAPTER services), while the services and the tests use the
 * Kotlin constants (roadmap D1, T15, T40).
 * zh-CN: 防止 `AndroidManifest.xml` 与 [ThreeProbeDebuggerContract] 漂移: 宿主通过 Manifest 发现插件 (Wake 活动, INFO 与
 * DEBUG_ADAPTER 服务), 服务与测试则使用 Kotlin 常量 (路线图 D1, T15, T40).
 */
class ManifestContractTest {

    private val manifest: Element by lazy { RepositoryFiles.xml("app/src/main/AndroidManifest.xml") }

    private val application: Element get() = manifest.child("application")

    @Test
    fun `the permissions are the plugin permission, the network, the listener foreground service and the pairing notification`() {
        assertEquals(
            listOf(
                ThreeProbeDebuggerContract.PLUGIN_PERMISSION,
                "android.permission.INTERNET",
                "android.permission.ACCESS_NETWORK_STATE",
                // Roadmap P3.1, decision T99. zh-CN: 路线图 P3.1, 决策 T99.
                "android.permission.FOREGROUND_SERVICE",
                "android.permission.FOREGROUND_SERVICE_SPECIAL_USE",
                "android.permission.POST_NOTIFICATIONS",
                // Q160 A, decision T173. zh-CN: Q160 A, 决策 T173.
                "android.permission.USE_FULL_SCREEN_INTENT",
            ),
            manifest.children("uses-permission").map { it.android("name") },
        )
        assertTrue("no uses-sdk override: SDK levels come from version.properties", manifest.children("uses-sdk").isEmpty())
        assertTrue("no feature requirements", manifest.children("uses-feature").isEmpty())
    }

    @Test
    fun `package queries name the host only`() {
        val queries = manifest.child("queries")
        assertEquals(listOf("org.autojs.autojs6"), queries.children("package").map { it.android("name") })
        assertTrue(queries.children("intent").isEmpty())
    }

    @Test
    fun `the application disables backups and uses the generated title`() {
        assertEquals("false", application.android("allowBackup"))
        assertEquals("false", application.android("fullBackupContent"))
        assertEquals("@xml/data_extraction_rules", application.android("dataExtractionRules"))
        assertEquals("@string/app_name", application.android("label"))
        assertEquals("true", application.android("supportsRtl"))
        assertEquals(".ThreeProbeDebuggerApplication", application.android("name"))
        // Written by `.python/generate_icon_studio.py` (roadmap D2, P0.5). zh-CN: 由 Icon Studio 生成脚本写入.
        assertEquals("@mipmap/ic_icon_studio_application", application.android("icon"))
        assertEquals("@mipmap/ic_icon_studio_application", application.android("roundIcon"))
        assertNull("16 KB aligned libraries stay uncompressed in the APK (roadmap T15)", application.androidOrNull("extractNativeLibs"))
        assertNull("the plugin keeps no files on shared storage", application.androidOrNull("requestLegacyExternalStorage"))
    }

    @Test
    fun `application meta-data names the wake activity, the author and the 16 KB page alignment`() {
        val metaData = application.children("meta-data").associate { it.android("name") to it.android("value") }
        assertEquals(
            mapOf(
                PluginCapabilityKeys.NATIVE_PAGE_ALIGNMENT to "16384",
                "org.autojs.plugin.WAKE_ACTIVITY" to ".WakeActivity",
                "org.autojs.plugin.info.AUTHOR" to "@string/plugin_author",
            ),
            metaData,
        )
    }

    @Test
    fun `the wake activity follows the activation contract`() {
        val wake = activity(".WakeActivity")
        assertEquals("true", wake.android("exported"))
        assertEquals("true", wake.android("excludeFromRecents"))
        assertEquals("true", wake.android("finishOnTaskLaunch"))
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_PERMISSION, wake.android("permission"))
        assertEquals("@android:style/Theme.NoDisplay", wake.android("theme"))
        assertFilter(wake.child("intent-filter"), action = "org.autojs.plugin.action.WAKE", categories = listOf(DEFAULT_CATEGORY))
    }

    @Test
    fun `the activities are the wake, home, settings entry and pairing screens`() {
        assertEquals(
            listOf(".WakeActivity", ".ui.home.HomeActivity", ".ui.settings.OpenSettingsActivity", ".ui.pairing.PairingActivity"),
            application.children("activity").map { it.android("name") },
        )
        val home = activity(".ui.home.HomeActivity")
        assertEquals("only the aliases are exported to the launcher", "false", home.android("exported"))
        assertEquals("singleTask", home.android("launchMode"))
        assertTrue("the launcher reaches the home screen through the aliases only", home.children("intent-filter").isEmpty())
        assertNull("the home screen runs in the default process", home.androidOrNull("process"))
        // Roadmap P3.5: the confirmation screen answers the runtime of its own process and nobody else may open it.
        // zh-CN: 路线图 P3.5: 确认页回答同进程的运行时, 其他应用不能打开它.
        // Roadmap P4.2 (decision T150): AutoJs6's "Settings" button starts the OPEN_SETTINGS entry behind the plugin
        // permission; it shows no screen of its own and runs where the home screen runs.
        // zh-CN: 路线图 P4.2 (决策 T150): AutoJs6 的 "设置" 按钮经插件权限启动 OPEN_SETTINGS 入口; 它自身不显示界面, 与首页同进程.
        val settings = activity(".ui.settings.OpenSettingsActivity")
        assertEquals("true", settings.android("exported"))
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_PERMISSION, settings.android("permission"))
        assertNull(settings.androidOrNull("process"))
        assertFilter(settings.child("intent-filter"), action = DebugAdapterActions.OPEN_SETTINGS, categories = listOf("android.intent.category.DEFAULT"))
        val pairing = activity(".ui.pairing.PairingActivity")
        assertEquals("false", pairing.android("exported"))
        assertEquals(":debug_adapter", pairing.android("process"))
        assertEquals("true", pairing.android("excludeFromRecents"))
        assertTrue(pairing.children("intent-filter").isEmpty())
    }

    @Test
    fun `four launcher aliases point at the home screen and only the automatic one is enabled`() {
        val aliases = application.children("activity-alias")
        assertEquals(
            listOf(
                ".launcher.AdaptiveLightIconAlias" to "@mipmap/ic_launcher_system_light",
                ".launcher.AdaptiveDarkIconAlias" to "@mipmap/ic_launcher_system",
                ".launcher.AdaptiveAutoIconAlias" to "@mipmap/ic_launcher_system_auto",
                ".launcher.TransparentIconAlias" to "@mipmap/ic_launcher",
            ),
            aliases.map { it.android("name") to it.android("icon") },
        )
        aliases.forEach { alias ->
            assertEquals(".ui.home.HomeActivity", alias.android("targetActivity"))
            assertEquals(alias.android("icon"), alias.android("roundIcon"))
            assertEquals("@string/app_name", alias.android("label"))
            assertEquals("true", alias.android("exported"))
            // The launcher must start them, so the aliases carry no permission. zh-CN: 启动器要能启动它们, 不带权限.
            assertNull(alias.androidOrNull("permission"))
            assertEquals(listOf("android.intent.action.MAIN"), alias.child("intent-filter").children("action").map { it.android("name") })
            assertEquals(listOf(LAUNCHER_CATEGORY), alias.child("intent-filter").children("category").map { it.android("name") })
        }
        assertEquals(listOf(".launcher.AdaptiveAutoIconAlias"), aliases.filter { it.android("enabled") == "true" }.map { it.android("name") })
        assertEquals(
            "the aliases and LauncherIcons name the same components",
            aliases.map { it.android("name").removePrefix(".launcher.") },
            LauncherIconMode.entries.sortedBy { ALIAS_ORDER.indexOf(it) }.map { it.alias },
        )
    }

    @Test
    fun `the INFO and DEBUG_ADAPTER services match the discovery constants`() {
        assertEquals(
            listOf(
                ".service.ThreeProbeDebuggerInfoService",
                ".service.ThreeProbeDebuggerService",
                ".service.ListenerForegroundService",
                ".service.UiBridgeService",
            ),
            application.children("service").map { it.android("name") },
        )
        val info = service(".service.ThreeProbeDebuggerInfoService")
        assertFilter(info.child("intent-filter"), action = PluginActions.INFO, categories = listOf(ThreeProbeDebuggerContract.INFO_CATEGORY))
        assertEquals(ThreeProbeDebuggerContract.INFO_ACTION, PluginActions.INFO)
        assertNull("the identity service runs in the plugin's default process", info.androidOrNull("process"))

        val adapter = service(".service.ThreeProbeDebuggerService")
        assertFilter(
            adapter.child("intent-filter"),
            action = ThreeProbeDebuggerContract.SERVICE_ACTION,
            categories = listOf(ThreeProbeDebuggerContract.SERVICE_CATEGORY),
        )
        // Roadmap T15: the MCP Server form, the listeners never share a process with the screens.
        // zh-CN: 路线图 T15: 采用 MCP Server 的形态, 监听器不与界面共用进程.
        assertEquals(ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX, adapter.android("process"))

        listOf(info, adapter).forEach { service ->
            assertRequiresHostVersion(service)
            assertEquals("true", service.android("exported"))
            assertEquals(ThreeProbeDebuggerContract.PLUGIN_PERMISSION, service.android("permission"))
            assertNull("discovery services are not foreground services", service.androidOrNull("foregroundServiceType"))
        }
    }

    @Test
    fun `the listener foreground service is private to the debug adapter process`() {
        val listener = service(".service.ListenerForegroundService")
        // Decision T99: only the runtime starts it, so it is not exported and needs no plugin permission.
        // zh-CN: 决策 T99: 只由运行时启动, 因此不导出, 也不需要插件权限.
        assertEquals("false", listener.android("exported"))
        assertNull(listener.androidOrNull("permission"))
        assertEquals("specialUse", listener.android("foregroundServiceType"))
        assertEquals(ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX, listener.android("process"))
        assertTrue("started by intent only", listener.children("intent-filter").isEmpty())
        val property = listener.children("property").single()
        assertEquals("android.app.PROPERTY_SPECIAL_USE_FGS_SUBTYPE", property.android("name"))
        assertTrue("the subtype explains the special use", property.android("value").contains("Debug Adapter Protocol"))
    }

    @Test
    fun `the screens reach the runtime through a private bridge`() {
        // Decision T145: the screens stay in the default process and read the runtime of `:debug_adapter` through a
        // service that nobody else may bind.
        // zh-CN: 决策 T145: 界面留在默认进程, 经其他应用无法绑定的服务读取 `:debug_adapter` 中的运行时.
        val bridge = service(".service.UiBridgeService")
        assertEquals("false", bridge.android("exported"))
        assertEquals(ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX, bridge.android("process"))
        assertTrue(bridge.children("intent-filter").isEmpty())
    }

    @Test
    fun `every exported component except the launcher aliases requires the plugin permission`() {
        val components = listOf("activity", "service", "receiver", "provider").flatMap { application.children(it) }
        val exported = components.filter { it.androidOrNull("exported") == "true" }
        assertEquals(
            emptyList<String>(),
            exported.filter { it.androidOrNull("permission") != ThreeProbeDebuggerContract.PLUGIN_PERMISSION }.map { it.android("name") },
        )
        // Roadmap P3.5 / P4.3: the receivers take the answers of the pairing notification and the "Continue" of the
        // pause notices, in the runtime's process, not exported.
        // zh-CN: 路线图 P3.5 / P4.3: 接收器接收配对通知的回答与暂停通知的 "继续", 在运行时所在进程, 不导出.
        val receivers = application.children("receiver")
        assertEquals(listOf(".ui.pairing.PairingAnswerReceiver", ".ui.notify.PauseActionReceiver"), receivers.map { it.android("name") })
        receivers.forEach { receiver ->
            assertEquals("false", receiver.android("exported"))
            assertEquals(":debug_adapter", receiver.android("process"))
            assertTrue(receiver.children("intent-filter").isEmpty())
        }
        assertTrue("no providers in the skeleton", application.children("provider").isEmpty())
    }

    private fun activity(name: String): Element = application.children("activity").single { it.android("name") == name }

    private fun service(name: String): Element = application.children("service").single { it.android("name") == name }

    private fun assertFilter(filter: Element, action: String, categories: List<String>) {
        assertEquals(listOf(action), filter.children("action").map { it.android("name") })
        assertEquals(categories, filter.children("category").map { it.android("name") })
    }

    private fun assertRequiresHostVersion(service: Element) {
        val metaData = service.children("meta-data").associate { it.android("name") to it.android("value") }
        assertEquals(mapOf(PluginCapabilityKeys.REQUIRES_HOST_VERSION to "@string/plugin_requires_host_version"), metaData)
    }

    private companion object {
        const val DEFAULT_CATEGORY = "android.intent.category.DEFAULT"
        const val LAUNCHER_CATEGORY = "android.intent.category.LAUNCHER"
        val ALIAS_ORDER = listOf(LauncherIconMode.LIGHT, LauncherIconMode.DARK, LauncherIconMode.AUTO, LauncherIconMode.TRANSPARENT)
    }

}
