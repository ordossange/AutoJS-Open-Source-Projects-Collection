package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Parcelable
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.ExplorerToolActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.ThreeTallySheetInfoService
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.ThreeTallySheetService
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import org.autojs.plugin.common.api.IPluginInfoProvider
import org.autojs.plugin.common.api.PluginCapabilityKeys
import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.explorer.api.ExplorerActionCatalogKeys
import org.autojs.plugin.explorer.api.ExplorerActionPluginActions
import org.autojs.plugin.explorer.api.ExplorerActionPluginIds
import org.autojs.plugin.explorer.api.ExplorerActionValues
import org.autojs.plugin.explorer.api.IExplorerActionPlugin
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.XlsxCapabilityKeys
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * The host-facing activation and discovery contract against the installed APK (roadmap P0.4): the Wake activity, the
 * launcher aliases, the viewer entries, discovery of exactly one service per action and category, explicit binding with
 * the expected Binder descriptors, `getInfo()` marshalled through a real Parcel with the transaction code the host uses,
 * and the answers of `IXlsxPlugin` (capabilities, `UNSUPPORTED: NOT_IMPLEMENTED` for every operation not implemented yet; the
 * implemented reads are covered by `service.XlsxServiceDeviceTest`).
 *
 * The services run in the plugin's own process, so the calls below use `transact` with explicit Parcels or a
 * [MarshallingBinder] instead of plain `asInterface`, which would return the local object and skip marshalling.
 *
 * zh-CN: 针对已安装 APK 验证面向宿主的激活与发现契约 (路线图 P0.4): Wake Activity, 启动器别名, 查看器入口, 每组 action 与
 * category 恰好发现一个服务, 显式绑定与 Binder 描述符, 以宿主使用的事务号经真实 Parcel 编组的 `getInfo()`, 以及 `IXlsxPlugin`
 * 的应答 (能力; 尚未实现的操作返回 `UNSUPPORTED: NOT_IMPLEMENTED`, 已实现的读取由 `service.XlsxServiceDeviceTest` 覆盖). 服务与
 * 测试同进程, 因此下文用显式 Parcel 调用
 * `transact` 或经 [MarshallingBinder], 不直接用会返回本地对象而跳过编组的 `asInterface`.
 */
@RunWith(AndroidJUnit4::class)
class ThreeTallySheetContractTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val packageName: String
        get() = context.packageName

    @Test
    fun wakeActivityFollowsTheHostActivationContract() {
        val metaData = requireNotNull(context.packageManager.getApplicationInfo(packageName, PackageManager.GET_META_DATA).metaData)
        assertEquals(".WakeActivity", metaData.getString("org.autojs.plugin.WAKE_ACTIVITY"))
        assertEquals(context.getString(R.string.plugin_author), metaData.getString("org.autojs.plugin.info.AUTHOR"))
        assertEquals(16384, metaData.getInt(PluginCapabilityKeys.NATIVE_PAGE_ALIGNMENT))

        val component = ComponentName(packageName, "$packageName.WakeActivity")
        val activityInfo = context.packageManager.getActivityInfo(component, 0)
        assertTrue(activityInfo.exported)
        assertTrue(activityInfo.enabled)
        assertEquals(ThreeTallySheetContract.PLUGIN_PERMISSION, activityInfo.permission)
        assertEquals(android.R.style.Theme_NoDisplay, activityInfo.theme)
        assertTrue(activityInfo.flags and ActivityInfo.FLAG_EXCLUDE_FROM_RECENTS != 0)
        assertTrue(activityInfo.flags and ActivityInfo.FLAG_FINISH_ON_TASK_LAUNCH != 0)

        val matches = queryActivities(Intent("org.autojs.plugin.action.WAKE").addCategory(Intent.CATEGORY_DEFAULT).setPackage(packageName))
        assertEquals("the WAKE action resolves exactly one activity", listOf(component.className), matches)
    }

    @Test
    fun launcherResolvesExactlyOneIconAlias() {
        // Roadmap D23, D41, P0.3: exactly one of the four aliases is enabled; a fresh install enables the automatic one.
        // zh-CN: 路线图 D23, D41, P0.3: 四个别名中恰好启用一个; 全新安装启用自动模式.
        val aliases = listOf("AdaptiveAutoIconAlias", "AdaptiveLightIconAlias", "AdaptiveDarkIconAlias", "TransparentIconAlias")
            .map { "$packageName.launcher.$it" }
        val launcher = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER).setPackage(packageName)
        val matches = queryActivities(launcher)
        assertEquals("one launcher entry: $matches", 1, matches.size)
        assertTrue(matches.single() in aliases)
    }

    @Test
    fun viewerAcceptsTheHostActionAndSpreadsheetFiles() {
        val viewer = ThreeTallySheetViewerActivity::class.java.name
        val hostOpen = Intent(ThreeTallySheetContract.VIEWER_ACTION).addCategory(Intent.CATEGORY_DEFAULT).setPackage(packageName)
        assertEquals(listOf(viewer), queryActivities(hostOpen))
        for (scheme in listOf("content", "file")) {
            ThreeTallySheetContract.VIEWER_MIME_TYPES.forEach { type ->
                val view = Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse("$scheme://example/book"), type).setPackage(packageName)
                assertEquals("$scheme $type", listOf(viewer), queryActivities(view))
            }
            // Some file managers send a generic type; the file name extension decides (roadmap D10).
            // zh-CN: 部分文件管理器发送通用类型, 由文件扩展名决定 (路线图 D10).
            ThreeTallySheetContract.VIEWER_EXTENSIONS.forEach { extension ->
                listOf("book.$extension", "my.book.$extension", "a.b.c.$extension").forEach { name ->
                    val view = Intent(Intent.ACTION_VIEW)
                        .setDataAndType(Uri.parse("$scheme://example/files/$name"), "application/octet-stream")
                        .setPackage(packageName)
                    assertEquals("$scheme $name", listOf(viewer), queryActivities(view))
                }
            }
        }
        val generic = Intent(Intent.ACTION_VIEW)
            .setDataAndType(Uri.parse("content://example/files/notes.txt"), "text/plain")
            .setPackage(packageName)
        assertEquals("other text files stay with other apps", emptyList<String>(), queryActivities(generic))
        val activityInfo = context.packageManager.getActivityInfo(ComponentName(packageName, viewer), 0)
        assertTrue(activityInfo.exported)
        // Other apps open spreadsheets with it, so it cannot require the plugin permission (roadmap 5.5).
        // zh-CN: 其他应用会用它打开表格, 因此不能要求插件权限 (路线图 5.5 节).
        assertNull(activityInfo.permission)
    }

    @Test
    fun infoServiceAnswersTheXlsxIdentity() {
        val serviceInfo = discoverSingleService(
            ThreeTallySheetContract.INFO_ACTION, ThreeTallySheetContract.INFO_CATEGORY, ThreeTallySheetInfoService::class.java.name,
        )
        assertRequiresHostVersion(serviceInfo)
        withBoundService(serviceInfo) { binder ->
            assertEquals(IPluginInfoProvider.DESCRIPTOR, binder.interfaceDescriptor)
            val info = transactPluginInfo(binder)
            assertIdentity(info)
            val capabilities = requireNotNull(info.capabilities)
            assertEquals(STATIC_CAPABILITY_KEYS, capabilities.keySet())
            assertStaticCapabilities(capabilities)
        }
    }

    @Test
    fun xlsxServiceAnswersTheContract() {
        withXlsxPlugin { plugin ->
            assertIdentity(plugin.info)
            val capabilities = plugin.capabilities
            assertEquals(ThreeTallySheetContract.CONTRACT_VERSION, capabilities.getInt(XlsxContract.KEY_CONTRACT_VERSION))
            assertEquals(STATIC_CAPABILITY_KEYS + XlsxContract.KEY_CONTRACT_VERSION, capabilities.keySet())
            assertStaticCapabilities(capabilities)
        }
    }

    @Test
    fun xlsxServiceRejectsEveryOperationNotImplementedYet() {
        withXlsxPlugin { plugin ->
            val options = Bundle().apply { putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION) }
            // Roadmap P2.3: createWriter answers a writer, which abort drops. zh-CN: 路线图 P2.3: createWriter 返回写入器, abort 将其丢弃.
            outputDescriptor().use { plugin.createWriter(it, options).abort() }
            // Roadmap P3.4: openViewer needs a callback. zh-CN: 路线图 P3.4: openViewer 需要回调.
            val noCallback = assertThrows(IllegalArgumentException::class.java) { sampleDescriptor().use { plugin.openViewer(it, options, null) } }
            assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(noCallback.message)?.first)
            // Roadmap P10.2 / P10.3 implement the last run operations (planRenderImage, renderImage); the loop stays for a
            // contract that adds new ones.
            // zh-CN: 路线图 P10.2 / P10.3 实现了最后几个 run 操作 (planRenderImage, renderImage); 循环保留, 供契约新增操作时使用.
            val notImplemented = XlsxOps.RUN - ThreeTallySheetContract.IMPLEMENTED_OPS.toSet()
            notImplemented.forEach { op ->
                val request = Bundle(options).apply { putString(XlsxContract.KEY_OP, op) }
                assertNotImplemented(op) { sampleDescriptor().use { plugin.run(request, arrayOf(it), null, null) } }
            }
            // An unknown operation id is a no-op. zh-CN: 取消未知的操作 id 不做任何事.
            plugin.cancel(1)
        }
    }

    @Test
    fun explorerActionServiceAnswersTheToolCatalog() {
        // Every tool opens the tool screen, which answers the host's execute intent. zh-CN: 每个工具都打开工具界面, 它响应宿主的执行 intent.
        assertEquals(
            listOf(ExplorerToolActivity::class.java.name),
            queryActivities(Intent(ExplorerActionPluginActions.EXECUTE).addCategory(Intent.CATEGORY_DEFAULT).setPackage(packageName)),
        )
        val serviceInfo = discoverSingleService(
            ThreeTallySheetContract.EXPLORER_ACTION, Intent.CATEGORY_DEFAULT, ThreeTallySheetExplorerActionService::class.java.name,
        )
        assertRequiresHostVersion(serviceInfo)
        withBoundService(serviceInfo) { binder ->
            assertEquals(IExplorerActionPlugin.DESCRIPTOR, binder.interfaceDescriptor)
            val plugin = IExplorerActionPlugin.Stub.asInterface(MarshallingBinder(binder))
            // The service checks the plugin permission itself; the test process holds it only when a host with the same
            // signature defines it (the CI emulator has no host). zh-CN: 服务自行检查插件权限; 只有安装了同签名宿主 (定义该权限)
            // 时测试进程才持有它 (CI 模拟器没有宿主).
            if (context.checkSelfPermission(ThreeTallySheetContract.PLUGIN_PERMISSION) == PackageManager.PERMISSION_GRANTED) {
                val info = plugin.info
                assertEquals(ThreeTallySheetContract.PLUGIN_ID, info.id)
                assertEquals(ExplorerActionPluginIds.ENGINE, info.engine)
                val catalog = plugin.actionCatalog
                assertEquals(ThreeTallySheetContract.EXPLORER_PROTOCOL_VERSION, catalog.getInt(ExplorerActionCatalogKeys.PROTOCOL_VERSION))
                @Suppress("DEPRECATION")
                val actions = catalog.getParcelableArrayList<Bundle>(ExplorerActionCatalogKeys.ACTIONS).orEmpty()
                assertEquals(
                    listOf("to-xlsx", "to-ods", "to-csv", "to-image", "merge", "split-sheets", "csv-recode"),
                    actions.map { it.getString(ExplorerActionCatalogKeys.ID) },
                )
                for (action in actions) {
                    val id = action.getString(ExplorerActionCatalogKeys.ID)
                    assertEquals(id, ExplorerToolActivity::class.java.name, action.getString(ExplorerActionCatalogKeys.ACTIVITY_CLASS_NAME))
                    assertEquals(id, ExplorerActionValues.PRESENTATION_ACTIVITY, action.getInt(ExplorerActionCatalogKeys.PRESENTATION))
                    assertEquals(id, ExplorerActionValues.ACCESS_CREATE_IN_PARENT, action.getInt(ExplorerActionCatalogKeys.ACCESS_MODE))
                    assertEquals(id, ExplorerActionValues.OUTPUT_NONE, action.getInt(ExplorerActionCatalogKeys.OUTPUT_MODE))
                    // The label resource exists in the plugin, so the host shows the localized label. zh-CN: 标签资源存在于插件中, 宿主会显示本地化标签.
                    val label = action.getString(ExplorerActionCatalogKeys.LABEL_RESOURCE_NAME)
                    assertTrue(id, context.resources.getIdentifier(label, "string", packageName) != 0)
                    assertTrue(id, action.getStringArrayList(ExplorerActionCatalogKeys.MIME_TYPES).orEmpty().isEmpty())
                    assertTrue(id, action.getStringArrayList(ExplorerActionCatalogKeys.EXTENSIONS).orEmpty().isNotEmpty())
                }
                val merge = actions[4]
                assertEquals(ExplorerActionValues.CARDINALITY_MULTIPLE, merge.getInt(ExplorerActionCatalogKeys.CARDINALITY))
                assertEquals(ExplorerActionValues.PLACEMENT_SELECTION_TOOLBAR, merge.getInt(ExplorerActionCatalogKeys.PLACEMENT))
                assertEquals(
                    listOf("csv", "tsv"),
                    actions[6].getStringArrayList(ExplorerActionCatalogKeys.EXTENSIONS),
                )
            } else {
                assertThrows(SecurityException::class.java) { plugin.actionCatalog }
            }
        }
    }

    private fun assertNotImplemented(op: String, call: () -> Unit) {
        val error = assertThrows(IllegalStateException::class.java) { call() }
        assertEquals(XlsxErrorCodes.UNSUPPORTED to "${ThreeTallySheetContract.NOT_IMPLEMENTED}: $op", XlsxErrorCodes.decode(error.message))
    }

    /** A real file descriptor, which the skeleton must accept and close. zh-CN: 真实文件描述符, 骨架须接收并关闭. */
    private fun sampleDescriptor(): ParcelFileDescriptor {
        val file = context.cacheDir.resolve("contract-sample.csv")
        if (!file.exists()) {
            InstrumentationRegistry.getInstrumentation().context.assets.open("sales.csv").use { input -> file.outputStream().use { input.copyTo(it) } }
        }
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    }

    private fun outputDescriptor(): ParcelFileDescriptor {
        val file = context.cacheDir.resolve("contract-output.xlsx")
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_WRITE_ONLY)
    }

    private fun withXlsxPlugin(block: (IXlsxPlugin) -> Unit) {
        val serviceInfo = discoverSingleService(
            ThreeTallySheetContract.SERVICE_ACTION, ThreeTallySheetContract.SERVICE_CATEGORY, ThreeTallySheetService::class.java.name,
        )
        assertRequiresHostVersion(serviceInfo)
        withBoundService(serviceInfo) { binder ->
            assertEquals(IXlsxPlugin.DESCRIPTOR, binder.interfaceDescriptor)
            block(IXlsxPlugin.Stub.asInterface(MarshallingBinder(binder)))
        }
    }

    private fun assertStaticCapabilities(capabilities: Bundle) {
        assertTrue(capabilities.keySet().containsAll(STATIC_CAPABILITY_KEYS))
        assertEquals(ThreeTallySheetContract.REQUIRED_HOST_VERSION, capabilities.getLong(XlsxCapabilityKeys.REQUIRES_HOST_VERSION))
        assertEquals(ThreeTallySheetContract.CONTRACT_VERSION, capabilities.getInt(XlsxCapabilityKeys.CONTRACT_VERSION))
    }

    private fun assertRequiresHostVersion(serviceInfo: ServiceInfo) {
        assertEquals(
            ThreeTallySheetContract.REQUIRED_HOST_VERSION.toString(),
            serviceInfo.metaData?.get(PluginCapabilityKeys.REQUIRES_HOST_VERSION)?.toString(),
        )
    }

    private fun assertIdentity(info: PluginInfo) {
        val packageInfo = context.packageManager.getPackageInfo(packageName, 0)
        assertEquals("3-Tally Sheet", info.name)
        assertEquals(context.getString(R.string.plugin_name), info.name)
        assertEquals(context.getString(R.string.plugin_description), info.description)
        assertEquals(ThreeTallySheetContract.INSTRUCTION_REFERENCE, info.instruction)
        assertTrue("the instruction resource exists", context.resources.getIdentifier("plugin_instruction", "raw", packageName) != 0)
        assertEquals("SuperMonster003", info.author)
        assertEquals(ThreeTallySheetContract.PLUGIN_ID, info.id)
        assertEquals(context.getString(R.string.plugin_id), info.id)
        assertEquals(ThreeTallySheetContract.ENGINE, info.engine)
        assertEquals(ThreeTallySheetContract.VARIANT, info.variant)
        assertEquals(packageInfo.versionName, info.versionName)
        val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) packageInfo.longVersionCode else {
            @Suppress("DEPRECATION")
            packageInfo.versionCode.toLong()
        }
        assertEquals(versionCode, info.versionCode)
        assertEquals(context.getString(R.string.plugin_version_date), info.versionDate)
        // One universal APK, so an explicit empty array (never null). zh-CN: 单一 universal APK, 因此是显式空数组 (不为 null).
        assertArrayEquals(emptyArray<String>(), requireNotNull(info.supportedAbis))
    }

    /** `getInfo()` is the first transaction of IPluginInfoProvider. zh-CN: `getInfo()` 是 IPluginInfoProvider 的第一个事务. */
    private fun transactPluginInfo(binder: IBinder): PluginInfo {
        val data = Parcel.obtain()
        val reply = Parcel.obtain()
        try {
            data.writeInterfaceToken(IPluginInfoProvider.DESCRIPTOR)
            assertTrue("getInfo() transaction must be handled", binder.transact(IBinder.FIRST_CALL_TRANSACTION, data, reply, 0))
            reply.readException()
            assertTrue("getInfo() must not return null", reply.readInt() != 0)
            return pluginInfoCreator.createFromParcel(reply)
        } finally {
            data.recycle()
            reply.recycle()
        }
    }

    private fun queryActivities(intent: Intent): List<String> {
        @Suppress("DEPRECATION")
        return context.packageManager.queryIntentActivities(intent, 0).map { it.activityInfo.name }
    }

    private fun discoverSingleService(action: String, category: String, expectedClassName: String): ServiceInfo {
        val intent = Intent(action).addCategory(category).setPackage(packageName)
        @Suppress("DEPRECATION")
        val matches = context.packageManager.queryIntentServices(intent, PackageManager.GET_META_DATA)
        assertEquals("$action / $category must resolve exactly one service: ${matches.map { it.serviceInfo.name }}", 1, matches.size)
        val serviceInfo = matches.single().serviceInfo
        assertEquals(packageName, serviceInfo.packageName)
        assertEquals(expectedClassName, serviceInfo.name)
        assertTrue("$expectedClassName must be exported", serviceInfo.exported)
        assertTrue("$expectedClassName must be enabled", serviceInfo.enabled)
        assertEquals(ThreeTallySheetContract.PLUGIN_PERMISSION, serviceInfo.permission)
        assertEquals("services run in the plugin's default process", packageName, serviceInfo.processName)
        return serviceInfo
    }

    private fun withBoundService(serviceInfo: ServiceInfo, block: (IBinder) -> Unit) {
        val binderReference = AtomicReference<IBinder>()
        val connected = CountDownLatch(1)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, service: IBinder) {
                binderReference.set(service)
                connected.countDown()
            }

            override fun onServiceDisconnected(name: ComponentName) = Unit

            override fun onNullBinding(name: ComponentName) {
                connected.countDown()
            }
        }
        val explicit = Intent().setComponent(ComponentName(serviceInfo.packageName, serviceInfo.name))
        assertTrue("bindService returned false", context.bindService(explicit, connection, Context.BIND_AUTO_CREATE))
        try {
            assertTrue("timed out waiting for ${serviceInfo.name}", connected.await(10, TimeUnit.SECONDS))
            block(requireNotNull(binderReference.get()) { "${serviceInfo.name} returned a null binding" })
        } finally {
            context.unbindService(connection)
        }
    }

    private companion object {

        /** Every capability key of roadmap P2.1. zh-CN: 路线图 P2.1 的全部能力键. */
        val STATIC_CAPABILITY_KEYS = setOf(
            XlsxCapabilityKeys.REQUIRES_HOST_VERSION,
            XlsxCapabilityKeys.CONTRACT_VERSION,
            XlsxCapabilityKeys.MAX_CONTRACT_VERSION,
            XlsxCapabilityKeys.FEATURES,
            XlsxCapabilityKeys.FORMATS_READ,
            XlsxCapabilityKeys.FORMATS_WRITE,
            XlsxCapabilityKeys.SHARED_MEMORY,
            XlsxCapabilityKeys.MAX_CELLS_FULL_LOAD,
            XlsxCapabilityKeys.POI_VERSION,
        )

        @Suppress("UNCHECKED_CAST")
        val pluginInfoCreator: Parcelable.Creator<PluginInfo> =
            PluginInfo::class.java.getField("CREATOR").get(null) as Parcelable.Creator<PluginInfo>

    }

}
