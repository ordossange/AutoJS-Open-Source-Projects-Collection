package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles.android
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles.androidOrNull
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles.child
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles.children
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.LauncherIconMode
import org.autojs.plugin.common.api.PluginActions
import org.autojs.plugin.common.api.PluginCapabilityKeys
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

/**
 * Keeps `AndroidManifest.xml` and [ThreeTallySheetContract] from drifting apart: the host discovers the plugin through
 * the Manifest (Wake activity, INFO, XLSX, packaged XLSX and EXPLORER_ACTION services, the viewer and its packaged
 * alias), while the services and the tests use the Kotlin constants (roadmap 5.5, D10, D11, D29, D32, D60).
 * zh-CN: 防止 `AndroidManifest.xml` 与 [ThreeTallySheetContract] 漂移: 宿主经 Manifest 发现插件 (Wake Activity, INFO, XLSX, 打包
 * XLSX 与 EXPLORER_ACTION 服务, 查看器及其打包别名), 服务与测试则使用 Kotlin 常量 (路线图 5.5, D10, D11, D29, D32, D60).
 */
class ManifestContractTest {

    private val manifest: Element by lazy { RepositoryFiles.xml("app/src/main/AndroidManifest.xml") }

    private val application: Element get() = manifest.child("application")

    @Test
    fun `the permissions are the plugin permission, storage, the reserved task set and the network`() {
        assertEquals(
            listOf(
                PLUGIN_PERMISSION,
                "android.permission.MANAGE_EXTERNAL_STORAGE",
                "android.permission.READ_EXTERNAL_STORAGE",
                "android.permission.WRITE_EXTERNAL_STORAGE",
                "android.permission.POST_NOTIFICATIONS",
                "android.permission.FOREGROUND_SERVICE",
                "android.permission.FOREGROUND_SERVICE_DATA_SYNC",
                "android.permission.INTERNET",
                "android.permission.ACCESS_NETWORK_STATE",
            ),
            manifest.children("uses-permission").map { it.android("name") },
        )
        val permissions = manifest.children("uses-permission").associateBy { it.android("name") }
        assertEquals("32", permissions.getValue("android.permission.READ_EXTERNAL_STORAGE").android("maxSdkVersion"))
        assertEquals("29", permissions.getValue("android.permission.WRITE_EXTERNAL_STORAGE").android("maxSdkVersion"))
        assertTrue("no uses-sdk override: SDK levels come from version.properties", manifest.children("uses-sdk").isEmpty())
        assertTrue("no feature requirements", manifest.children("uses-feature").isEmpty())
    }

    @Test
    fun `the plugin declares the normal permission of the packaged entry`() {
        // Roadmap Q20 (b), D60: packaged script apps declare it in their own manifest. zh-CN: 打包应用在自己的 manifest 中声明它.
        val declared = manifest.children("permission")
        assertEquals(listOf(ThreeTallySheetContract.PACKAGED_PERMISSION), declared.map { it.android("name") })
        assertEquals("normal", declared.single().android("protectionLevel"))
        assertEquals("org.autojs.plugin.xlsx.permission.RUNTIME", ThreeTallySheetContract.PACKAGED_PERMISSION)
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
        assertEquals("true", application.android("requestLegacyExternalStorage"))
        assertEquals(".ThreeTallySheetApplication", application.android("name"))
        // Written by `.python/generate_icon_studio.py` (roadmap D23, P0.3). zh-CN: 由 Icon Studio 生成脚本写入.
        assertEquals("@mipmap/ic_icon_studio_application", application.android("icon"))
        assertEquals("@mipmap/ic_icon_studio_application", application.android("roundIcon"))
        assertNull("16 KB aligned libraries stay uncompressed in the APK (roadmap D48)", application.androidOrNull("extractNativeLibs"))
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
        assertEquals(PLUGIN_PERMISSION, wake.android("permission"))
        assertEquals("@android:style/Theme.NoDisplay", wake.android("theme"))
        assertFilter(wake.child("intent-filter"), action = "org.autojs.plugin.action.WAKE", categories = listOf(DEFAULT_CATEGORY))
    }

    @Test
    fun `the activities are the wake, home, settings, viewer and file manager tool screens`() {
        assertEquals(
            listOf(".WakeActivity", ".ui.home.HomeActivity", ".ui.home.SettingsActivity", ".viewer.ThreeTallySheetViewerActivity", ".explorer.ExplorerToolActivity"),
            application.children("activity").map { it.android("name") },
        )
        val home = activity(".ui.home.HomeActivity")
        assertEquals("only the aliases are exported to the launcher", "false", home.android("exported"))
        assertEquals("singleTask", home.android("launchMode"))
        assertTrue("the launcher reaches the home screen through the aliases only", home.children("intent-filter").isEmpty())
        // The viewer's "Settings" (roadmap P12.6): private, and stacked over the viewer. zh-CN: 查看器的 "设置" (路线图 P12.6): 不导出, 叠在查看器之上.
        val settings = activity(".ui.home.SettingsActivity")
        assertEquals("false", settings.android("exported"))
        assertNull("standard launch mode", settings.androidOrNull("launchMode"))
        assertTrue(settings.children("intent-filter").isEmpty())
    }

    @Test
    fun `the file manager tool screen answers the host's execute intent behind the plugin permission`() {
        val tool = activity(".explorer.ExplorerToolActivity")
        assertEquals("true", tool.android("exported"))
        assertEquals(PLUGIN_PERMISSION, tool.android("permission"))
        assertFilter(tool.child("intent-filter"), action = "org.autojs.plugin.EXPLORER_ACTION_EXECUTE", categories = listOf(DEFAULT_CATEGORY))
    }

    @Test
    fun `four launcher aliases point at the home screen and only the automatic one is enabled`() {
        val aliases = application.children("activity-alias").filter { it.android("name").startsWith(".launcher.") }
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
    fun `the viewer accepts the host action and spreadsheet files from other apps`() {
        val viewer = activity(".viewer.ThreeTallySheetViewerActivity")
        assertEquals("true", viewer.android("exported"))
        // Other apps open spreadsheets with ACTION_VIEW or ACTION_EDIT (roadmap P3.2), so the viewer cannot require the
        // plugin permission; the session token of roadmap P3.4 guards the script channel instead.
        // zh-CN: 其他应用以 ACTION_VIEW 或 ACTION_EDIT (路线图 P3.2) 打开表格, 因此查看器不能要求插件权限; 改由路线图 P3.4 的会话令牌保护脚本通道.
        assertNull(viewer.androidOrNull("permission"))
        val (host, byType, byName) = viewer.children("intent-filter").also { assertEquals(3, it.size) }
        assertFilter(host, action = ThreeTallySheetContract.VIEWER_ACTION, categories = listOf(DEFAULT_CATEGORY))
        assertTrue(host.children("data").isEmpty())
        listOf(byType, byName).forEach { view ->
            assertEquals(listOf("android.intent.action.VIEW", "android.intent.action.EDIT"), view.children("action").map { it.android("name") })
            assertEquals(listOf(DEFAULT_CATEGORY, "android.intent.category.BROWSABLE"), view.children("category").map { it.android("name") })
            assertEquals(listOf("content", "file"), view.children("data").mapNotNull { it.androidOrNull("scheme") })
        }
        // Roadmap 5.5: the spreadsheet MIME types, then the generic types some file managers send, matched by name.
        // zh-CN: 路线图 5.5 节: 表格 MIME 类型; 部分文件管理器发送通用类型, 按文件名匹配.
        assertEquals(ThreeTallySheetContract.VIEWER_MIME_TYPES, byType.children("data").mapNotNull { it.androidOrNull("mimeType") })
        assertTrue(byType.children("data").none { it.androidOrNull("pathPattern") != null })
        assertEquals(listOf("application/octet-stream", "text/plain"), byName.children("data").mapNotNull { it.androidOrNull("mimeType") })
        assertEquals(listOf("*"), byName.children("data").mapNotNull { it.androidOrNull("host") })
        // pathPattern stops at the first dot, so every extension also comes with one and two extra dots; the Manifest
        // escapes each dot with two backslashes, which the raw strings keep.
        // zh-CN: pathPattern 在第一个点处停止, 所以每个扩展名另带一个与两个额外点的写法; Manifest 用两个反斜杠转义点, 原始字符串保留它们.
        assertEquals(
            ThreeTallySheetContract.VIEWER_EXTENSIONS.flatMap { extension ->
                listOf(""".*\\.$extension""", """.*\\..*\\.$extension""", """.*\\..*\\..*\\.$extension""")
            },
            byName.children("data").mapNotNull { it.androidOrNull("pathPattern") },
        )
    }

    @Test
    fun `the packaged viewer alias opens the viewer behind the packaged permission`() {
        val aliases = application.children("activity-alias").filterNot { it.android("name").startsWith(".launcher.") }
        assertEquals(listOf(".PackagedXlsxViewerActivity"), aliases.map { it.android("name") })
        val alias = aliases.single()
        assertEquals(".viewer.ThreeTallySheetViewerActivity", alias.android("targetActivity"))
        assertEquals("true", alias.android("exported"))
        assertEquals(ThreeTallySheetContract.PACKAGED_PERMISSION, alias.android("permission"))
        assertFilter(alias.child("intent-filter"), action = ThreeTallySheetContract.PACKAGED_VIEWER_ACTION, categories = listOf(DEFAULT_CATEGORY))
        assertEquals("org.autojs.plugin.XLSX_PACKAGED_VIEWER_OPEN", ThreeTallySheetContract.PACKAGED_VIEWER_ACTION)
    }

    @Test
    fun `the INFO, XLSX, packaged XLSX and EXPLORER_ACTION services match the discovery constants`() {
        assertEquals(
            listOf(
                ".ui.toolbox.ToolTaskService",
                ".service.ThreeTallySheetInfoService",
                ".service.ThreeTallySheetService",
                ".service.ThreeTallySheetPackagedService",
                ".ThreeTallySheetExplorerActionService",
            ),
            application.children("service").map { it.android("name") },
        )
        val info = service(".service.ThreeTallySheetInfoService")
        assertFilter(info.child("intent-filter"), action = PluginActions.INFO, categories = listOf(ThreeTallySheetContract.INFO_CATEGORY))
        assertEquals(ThreeTallySheetContract.INFO_ACTION, PluginActions.INFO)

        val capability = service(".service.ThreeTallySheetService")
        assertFilter(
            capability.child("intent-filter"),
            action = ThreeTallySheetContract.SERVICE_ACTION,
            categories = listOf(ThreeTallySheetContract.SERVICE_CATEGORY),
        )

        val packaged = service(".service.ThreeTallySheetPackagedService")
        assertFilter(
            packaged.child("intent-filter"),
            action = ThreeTallySheetContract.PACKAGED_SERVICE_ACTION,
            categories = listOf(ThreeTallySheetContract.SERVICE_CATEGORY),
        )
        assertEquals("org.autojs.plugin.XLSX_PACKAGED", ThreeTallySheetContract.PACKAGED_SERVICE_ACTION)

        val explorer = service(".ThreeTallySheetExplorerActionService")
        assertFilter(explorer.child("intent-filter"), action = ThreeTallySheetContract.EXPLORER_ACTION, categories = listOf(DEFAULT_CATEGORY))

        listOf(info, capability, packaged, explorer).forEach { service ->
            assertRequiresHostVersion(service)
            assertEquals("true", service.android("exported"))
            val permission = if (service === packaged) ThreeTallySheetContract.PACKAGED_PERMISSION else PLUGIN_PERMISSION
            assertEquals(permission, service.android("permission"))
            assertNull("services run in the plugin's default process", service.androidOrNull("process"))
            assertNull("discovery services are not foreground services", service.androidOrNull("foregroundServiceType"))
        }
    }

    @Test
    fun `the toolbox task service is a private data sync foreground service`() {
        val tasks = service(".ui.toolbox.ToolTaskService")
        assertEquals("false", tasks.android("exported"))
        assertEquals("dataSync", tasks.android("foregroundServiceType"))
        assertNull("the tasks run in the plugin's default process", tasks.androidOrNull("process"))
        assertTrue("the task service is started explicitly", tasks.children("intent-filter").isEmpty())
    }

    @Test
    fun `every exported component except the viewer, the launcher aliases and the packaged entry requires the plugin permission`() {
        val components = listOf("activity", "service", "receiver", "provider").flatMap { application.children(it) }
        val exported = components.filter { it.androidOrNull("exported") == "true" }
        assertEquals(
            listOf(
                ".viewer.ThreeTallySheetViewerActivity" to null,
                ".service.ThreeTallySheetPackagedService" to ThreeTallySheetContract.PACKAGED_PERMISSION,
            ),
            exported.filter { it.androidOrNull("permission") != PLUGIN_PERMISSION }.map { it.android("name") to it.androidOrNull("permission") },
        )
        assertTrue("no receivers in the skeleton", application.children("receiver").isEmpty())
    }

    @Test
    fun `the only provider is the private FileProvider of the toolbox`() {
        val provider = application.children("provider").single()
        assertEquals("androidx.core.content.FileProvider", provider.android("name"))
        assertEquals("\${applicationId}.toolbox.files", provider.android("authorities"))
        assertEquals("false", provider.android("exported"))
        assertEquals("true", provider.android("grantUriPermissions"))
        val paths = provider.child("meta-data")
        assertEquals("android.support.FILE_PROVIDER_PATHS", paths.android("name"))
        assertEquals("@xml/toolbox_file_paths", paths.android("resource"))
        val roots = RepositoryFiles.xml("app/src/main/res/xml/toolbox_file_paths.xml")
        // FileProvider reads plain attributes here. zh-CN: FileProvider 在此读取不带命名空间的属性.
        assertEquals("toolbox-share/", roots.children("cache-path").single().getAttribute("path"))
        // The toolbox results on the shared storage, shared in place (roadmap P4.2). zh-CN: 共享存储上的工具箱结果, 原地分享.
        assertEquals(".", roots.children("external-path").single().getAttribute("path"))
        listOf("files-path", "external-files-path", "external-cache-path", "root-path").forEach { tag ->
            assertTrue("no $tag root", roots.children(tag).isEmpty())
        }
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
        const val PLUGIN_PERMISSION = "org.autojs.permission.PLUGIN"
        const val DEFAULT_CATEGORY = "android.intent.category.DEFAULT"
        const val LAUNCHER_CATEGORY = "android.intent.category.LAUNCHER"
        val ALIAS_ORDER = listOf(LauncherIconMode.LIGHT, LauncherIconMode.DARK, LauncherIconMode.AUTO, LauncherIconMode.TRANSPARENT)
    }

}
