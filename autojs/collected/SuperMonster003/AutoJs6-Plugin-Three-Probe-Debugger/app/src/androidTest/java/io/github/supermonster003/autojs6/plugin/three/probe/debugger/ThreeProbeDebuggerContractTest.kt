package io.github.supermonster003.autojs6.plugin.three.probe.debugger

import android.app.Activity
import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.Parcelable
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.service.ThreeProbeDebuggerInfoService
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.service.ThreeProbeDebuggerService
import org.autojs.plugin.common.api.IPluginInfoProvider
import org.autojs.plugin.common.api.PluginCapabilityKeys
import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.debug.adapter.api.DebugAdapterCapabilityKeys
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.IDebugAdapterCallback
import org.autojs.plugin.debug.adapter.api.IDebugAdapterPlugin
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink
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
 * The host-facing activation and discovery contract against the installed APK (roadmap P0.4, T40): the Wake activity
 * (resolved and started the way the host starts it), the launcher aliases, discovery of exactly one service per action
 * and category, explicit binding with the expected Binder descriptors, `getInfo()` marshalled through a real Parcel with
 * the transaction code the host uses, and the answers of `IDebugAdapterPlugin` from the host contract AAR (roadmap P2.1,
 * P3.1: identity, the T74 capability keys, and `openServer` refusing a caller that is not the host). The listener
 * itself is covered by [io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DebugAdapterRuntimeTest].
 *
 * The INFO service runs in the plugin's default process, which is also the test process, so its calls go through
 * explicit Parcels as from the host; the debug adapter service runs in `:debug_adapter`, so its Binder is
 * already a remote proxy.
 *
 * zh-CN: 针对已安装 APK 验证面向宿主的激活与发现契约 (路线图 P0.4, T40): Wake Activity (按宿主的方式解析并启动), 启动器别名,
 * 每组 action 与 category 恰好发现一个服务, 显式绑定与 Binder 描述符, 以宿主使用的事务号经真实 Parcel 编组的 `getInfo()`,
 * 以及宿主契约 AAR 中 `IDebugAdapterPlugin` 的应答 (路线图 P2.1, P3.1: 身份, T74 能力键, `openServer` 拒绝非宿主调用方). 监听本身由
 * [io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DebugAdapterRuntimeTest] 覆盖. INFO 服务运行在插件默认进程,
 * 即测试进程, 因此像宿主那样经显式 Parcel 调用;
 * 调试适配器服务运行在 `:debug_adapter`, 其 Binder 本身就是远程代理.
 */
@RunWith(AndroidJUnit4::class)
class ThreeProbeDebuggerContractTest {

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
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_PERMISSION, activityInfo.permission)
        assertEquals(android.R.style.Theme_NoDisplay, activityInfo.theme)
        assertTrue(activityInfo.flags and ActivityInfo.FLAG_EXCLUDE_FROM_RECENTS != 0)
        assertTrue(activityInfo.flags and ActivityInfo.FLAG_FINISH_ON_TASK_LAUNCH != 0)

        val matches = queryActivities(wakeIntent())
        assertEquals("the WAKE action resolves exactly one activity", listOf(component.className), matches)
    }

    @Test
    fun wakeActivityStartsAndFinishesItself() {
        // The host starts the Wake activity to bring the plugin process up before it binds a service, so the activity
        // must finish on its own without showing anything.
        // zh-CN: 宿主在绑定服务之前启动 Wake Activity 以拉起插件进程, 因此它必须自行结束且不显示任何内容.
        val application = context.applicationContext as Application
        val created = CountDownLatch(1)
        val destroyed = CountDownLatch(1)
        val finishing = AtomicReference<Boolean>()
        val callbacks = object : Application.ActivityLifecycleCallbacks {
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                if (activity is WakeActivity) created.countDown()
            }

            override fun onActivityStarted(activity: Activity) = Unit

            override fun onActivityResumed(activity: Activity) = Unit

            override fun onActivityPaused(activity: Activity) = Unit

            override fun onActivityStopped(activity: Activity) = Unit

            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit

            override fun onActivityDestroyed(activity: Activity) {
                if (activity is WakeActivity) {
                    finishing.set(activity.isFinishing)
                    destroyed.countDown()
                }
            }
        }
        application.registerActivityLifecycleCallbacks(callbacks)
        try {
            context.startActivity(wakeIntent().addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            assertTrue("the Wake activity was not created", created.await(10, TimeUnit.SECONDS))
            assertTrue("the Wake activity did not finish", destroyed.await(10, TimeUnit.SECONDS))
            assertEquals("the Wake activity finishes itself", true, finishing.get())
        } finally {
            application.unregisterActivityLifecycleCallbacks(callbacks)
        }
    }

    @Test
    fun launcherResolvesExactlyOneIconAlias() {
        // Roadmap D2, P0.5: exactly one of the four aliases is enabled; a fresh install enables the automatic one.
        // zh-CN: 路线图 D2, P0.5: 四个别名中恰好启用一个; 全新安装启用自动模式.
        val aliases = listOf("AdaptiveAutoIconAlias", "AdaptiveLightIconAlias", "AdaptiveDarkIconAlias", "TransparentIconAlias")
            .map { "$packageName.launcher.$it" }
        val launcher = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER).setPackage(packageName)
        val matches = queryActivities(launcher)
        assertEquals("one launcher entry: $matches", 1, matches.size)
        assertTrue(matches.single() in aliases)
    }

    @Test
    fun infoServiceAnswersTheIdentity() {
        val serviceInfo = discoverSingleService(
            ThreeProbeDebuggerContract.INFO_ACTION,
            ThreeProbeDebuggerContract.INFO_CATEGORY,
            ThreeProbeDebuggerInfoService::class.java.name,
            expectedProcess = packageName,
        )
        withBoundService(serviceInfo) { binder ->
            assertEquals(IPluginInfoProvider.DESCRIPTOR, binder.interfaceDescriptor)
            val info = transactPluginInfo(binder)
            assertIdentity(info)
            assertCapabilities(requireNotNull(info.capabilities))
        }
    }

    @Test
    fun debugAdapterServiceAnswersTheIdentityAndCapabilities() {
        withDebugAdapterPlugin { plugin ->
            assertIdentity(plugin.info)
            val capabilities = plugin.capabilities
            assertCapabilities(capabilities, extraKeys = setOf(DebugAdapterCapabilityKeys.USER_STOPPED))
            @Suppress("DEPRECATION")
            val userStopped = capabilities.get(DebugAdapterCapabilityKeys.USER_STOPPED)
            assertTrue("the user stop flag is a Boolean", userStopped is Boolean)
        }
    }

    @Test
    fun openServerRefusesACallerThatIsNotTheHost() {
        // Roadmap T24: only the installed same-signer AutoJs6 host may open a listener; this test process is the plugin
        // itself, so the call fails before any listener starts and the callback hears nothing.
        // zh-CN: 路线图 T24: 只有已安装且签名相同的 AutoJs6 宿主可以打开监听; 本测试进程是插件自身, 因此调用在任何监听启动前失败,
        // 回调收不到任何消息.
        withDebugAdapterPlugin { plugin ->
            val statuses = AtomicReference<Bundle>()
            val callback = object : IDebugAdapterCallback.Stub() {
                override fun onStatus(status: Bundle?) {
                    statuses.compareAndSet(null, status)
                }

                override fun onEvent(event: Bundle?) = Unit

                override fun onTunnelFrame(frame: Bundle?) = Unit
            }
            val broker = object : IDebugHostBroker.Stub() {
                override fun getBrokerInfo(): Bundle = Bundle()
                override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) = Unit
                override fun subscribe(sink: IDebugHostEventSink?) = Unit
                override fun destroy(reason: Bundle?) = Unit
            }
            val config = Bundle().apply { putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION) }
            val error = assertThrows(SecurityException::class.java) { plugin.openServer(config, broker, callback) }
            assertTrue(error.message.orEmpty().contains("AutoJs6 host"))
            assertNull("no status for a refused caller", statuses.get())
        }
    }

    private fun withDebugAdapterPlugin(block: (IDebugAdapterPlugin) -> Unit) {
        val serviceInfo = discoverSingleService(
            ThreeProbeDebuggerContract.SERVICE_ACTION,
            ThreeProbeDebuggerContract.SERVICE_CATEGORY,
            ThreeProbeDebuggerService::class.java.name,
            expectedProcess = packageName + ThreeProbeDebuggerContract.SERVICE_PROCESS_SUFFIX,
        )
        withBoundService(serviceInfo) { binder ->
            assertEquals(IDebugAdapterPlugin.DESCRIPTOR, binder.interfaceDescriptor)
            assertEquals("the service lives in another process", null, binder.queryLocalInterface(IDebugAdapterPlugin.DESCRIPTOR))
            block(IDebugAdapterPlugin.Stub.asInterface(binder))
        }
    }

    private fun assertCapabilities(capabilities: Bundle, extraKeys: Set<String> = emptySet()) {
        // Roadmap T74 / decision T98: the contract version makes the host offer the listener; engines and features
        // list only what this build serves (empty until P3.3), the settings version stays 0 until P4.2.
        // zh-CN: 路线图 T74 / 决策 T98: 契约版本让宿主提供监听; 引擎与特性只列本构建能提供的 (P3.3 之前为空), 设置版本在 P4.2 之前为 0.
        assertEquals(
            setOf(
                PluginCapabilityKeys.REQUIRES_HOST_VERSION,
                DebugAdapterCapabilityKeys.CONTRACT_VERSION,
                DebugAdapterCapabilityKeys.DAP_SPEC_VERSION,
                DebugAdapterCapabilityKeys.ENGINES,
                DebugAdapterCapabilityKeys.FEATURES,
                DebugAdapterCapabilityKeys.SETTINGS_VERSION,
            ) + extraKeys,
            capabilities.keySet(),
        )
        assertEquals(ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION, capabilities.getLong(PluginCapabilityKeys.REQUIRES_HOST_VERSION))
        assertEquals(DebugAdapterContract.CONTRACT_VERSION, capabilities.getInt(DebugAdapterCapabilityKeys.CONTRACT_VERSION, -1))
        assertEquals(ThreeProbeDebuggerContract.DAP_SPEC_VERSION, capabilities.getString(DebugAdapterCapabilityKeys.DAP_SPEC_VERSION))
        assertArrayEquals(ThreeProbeDebuggerContract.ENGINES.toTypedArray(), capabilities.getStringArray(DebugAdapterCapabilityKeys.ENGINES))
        assertArrayEquals(ThreeProbeDebuggerContract.FEATURES.toTypedArray(), capabilities.getStringArray(DebugAdapterCapabilityKeys.FEATURES))
        assertEquals(ThreeProbeDebuggerContract.SETTINGS_VERSION, capabilities.getInt(DebugAdapterCapabilityKeys.SETTINGS_VERSION, -1))
    }

    private fun assertIdentity(info: PluginInfo) {
        val packageInfo = context.packageManager.getPackageInfo(packageName, 0)
        assertEquals("3-Probe Debugger", info.name)
        assertEquals(context.getString(R.string.plugin_name), info.name)
        assertEquals(context.getString(R.string.plugin_description), info.description)
        assertEquals(ThreeProbeDebuggerContract.INSTRUCTION_REFERENCE, info.instruction)
        assertTrue("the instruction resource exists", context.resources.getIdentifier("plugin_instruction", "raw", packageName) != 0)
        assertEquals("SuperMonster003", info.author)
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_ID, info.id)
        assertEquals(context.getString(R.string.plugin_id), info.id)
        assertEquals(ThreeProbeDebuggerContract.ENGINE, info.engine)
        assertEquals(ThreeProbeDebuggerContract.VARIANT, info.variant)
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

    private fun wakeIntent(): Intent =
        Intent("org.autojs.plugin.action.WAKE").addCategory(Intent.CATEGORY_DEFAULT).setPackage(packageName)

    private fun queryActivities(intent: Intent): List<String> {
        @Suppress("DEPRECATION")
        return context.packageManager.queryIntentActivities(intent, 0).map { it.activityInfo.name }
    }

    private fun discoverSingleService(action: String, category: String, expectedClassName: String, expectedProcess: String): ServiceInfo {
        val intent = Intent(action).addCategory(category).setPackage(packageName)
        @Suppress("DEPRECATION")
        val matches = context.packageManager.queryIntentServices(intent, PackageManager.GET_META_DATA)
        assertEquals("$action / $category must resolve exactly one service: ${matches.map { it.serviceInfo.name }}", 1, matches.size)
        val serviceInfo = matches.single().serviceInfo
        assertEquals(packageName, serviceInfo.packageName)
        assertEquals(expectedClassName, serviceInfo.name)
        assertTrue("$expectedClassName must be exported", serviceInfo.exported)
        assertTrue("$expectedClassName must be enabled", serviceInfo.enabled)
        assertEquals(ThreeProbeDebuggerContract.PLUGIN_PERMISSION, serviceInfo.permission)
        assertEquals(expectedProcess, serviceInfo.processName)
        assertEquals(
            ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION.toString(),
            // `android:value="@string/..."` stores the resolved string. zh-CN: `android:value="@string/..."` 保存解析后的字符串.
            serviceInfo.metaData?.getString(PluginCapabilityKeys.REQUIRES_HOST_VERSION),
        )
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

        @Suppress("UNCHECKED_CAST")
        val pluginInfoCreator: Parcelable.Creator<PluginInfo> =
            PluginInfo::class.java.getField("CREATOR").get(null) as Parcelable.Creator<PluginInfo>

    }

}
