package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import androidx.annotation.VisibleForTesting
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ThreeProbeDebuggerContract
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServiceForegroundHost
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.StandaloneActivity
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.copyToClipboard
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.paired.PairedScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.release.ReleaseHistoryAssets
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.release.ReleaseHistoryScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.release.loadReleaseHistory
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings.SettingsScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.update.AppUpdateController
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.update.AppUpdateStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.update.UpdateDialogs
import kotlinx.coroutines.delay
import org.autojs.plugin.debug.adapter.api.DebugAdapterActions

/**
 * The plugin's own screens (roadmap P4.1 / P4.2, decisions T145 - T151): one activity whose navigation graph holds the
 * status page, the paired computers, the settings and the release history. The launcher aliases open the status page;
 * AutoJs6's "Settings" button (`OPEN_SETTINGS`, decision T150) opens the settings. The runtime state comes from
 * [RuntimeBridge] while the activity is started; update results show over every destination.
 * zh-CN: 插件自己的界面 (路线图 P4.1 / P4.2, 决策 T145 - T151): 一个 Activity, 导航图包含状态页, 已配对的电脑, 设置与发行历史. 启动器 alias
 * 打开状态页; AutoJs6 的 "设置" 按钮 (`OPEN_SETTINGS`, 决策 T150) 打开设置. Activity 启动期间运行时状态来自 [RuntimeBridge]; 更新结果显示在
 * 任何目的地之上.
 */
class HomeActivity : StandaloneActivity() {

    private lateinit var updates: AppUpdateController

    private lateinit var bridge: RuntimeBridge

    private var holds = false

    /** The navigation of the current content (device tests). zh-CN: 当前内容的导航 (设备测试使用). */
    @VisibleForTesting
    internal var navigation: NavHostController? = null
        private set

    private var openSettings by mutableStateOf(false)

    /**
     * True once the settings opened for `OPEN_SETTINGS`. The request survives a recreation that comes before it was
     * served (an appearance change read on the first resume), and is not served twice after one.
     * zh-CN: `OPEN_SETTINGS` 打开设置页后为真. 请求被处理之前发生的重建 (首次恢复时读到外观变化) 不会让它丢失, 处理之后的重建也不会让它重复执行.
     */
    private var settingsOpened = false

    override fun onCreate(savedInstanceState: Bundle?) {
        updates = AppUpdateController(AppUpdateStore.of(this), BuildConfig.VERSION_CODE.toLong())
        bridge = RuntimeBridge(this)
        settingsOpened = savedInstanceState?.getBoolean(KEY_SETTINGS_OPENED) == true
        openSettings = !settingsOpened && intent?.action == DebugAdapterActions.OPEN_SETTINGS
        super.onCreate(savedInstanceState)
        // Roadmap P0.3 (T14): a `-Pprobe.codecSpike` build logs the codec round trip; regular builds skip it.
        // zh-CN: 路线图 P0.3 (T14): `-Pprobe.codecSpike` 构建记录编解码回环; 常规构建跳过.
        if (BuildConfig.CODEC_SPIKE.isNotEmpty() && savedInstanceState == null) {
            Thread({ Log.i(SPIKE_TAG, runCodecSpike()) }, SPIKE_TAG).start()
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.action == DebugAdapterActions.OPEN_SETTINGS) openSettings = true
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_SETTINGS_OPENED, settingsOpened)
    }

    override fun onStart() {
        super.onStart()
        bridge.bind()
    }

    override fun onStop() {
        bridge.unbind()
        super.onStop()
    }

    override fun onDestroy() {
        if (isFinishing) updates.cancel()
        super.onDestroy()
    }

    override fun holdsAppearance(): Boolean = holds || updates.state != null

    @Composable
    override fun Content() {
        val navigation = rememberNavController().also { this.navigation = it }
        val entry by navigation.currentBackStackEntryAsState()
        if (entry?.destination?.route == ROUTE_HOME) holds = false
        LaunchedEffect(openSettings) {
            if (openSettings) {
                openSettings = false
                settingsOpened = true
                navigation.navigate(ROUTE_SETTINGS) { launchSingleTop = true }
            }
        }
        NavHost(navController = navigation, startDestination = ROUTE_HOME) {
            composable(ROUTE_HOME) {
                LaunchedEffect(Unit) { updates.checkAutomaticallyIfDue() }
                HomeDestination(navigation)
            }
            composable(ROUTE_PAIRED) {
                PairedScreen(
                    snapshot = bridge.snapshot,
                    connected = bridge.connected,
                    onBack = { navigation.popBackStack() },
                    onRevoke = bridge::revoke,
                    onHoldChange = { holds = it },
                )
            }
            composable(ROUTE_SETTINGS) {
                SettingsScreen(
                    activity = this@HomeActivity,
                    updates = updates,
                    connected = bridge.connected,
                    onApplyListener = bridge::applySettings,
                    onRotateToken = bridge::rotateToken,
                    onBack = { if (!navigation.popBackStack()) finish() },
                    onReleaseHistory = { navigation.navigate(ROUTE_HISTORY) { launchSingleTop = true } },
                    onHoldChange = { holds = it },
                )
            }
            composable(ROUTE_HISTORY) {
                val entries = remember {
                    loadReleaseHistory(ReleaseHistoryAssets.candidatesFor(resources.configuration.locales[0])) { path ->
                        assets.open(path).use { it.readBytes().toString(Charsets.UTF_8) }
                    }
                }
                ReleaseHistoryScreen(entries, onBack = { navigation.popBackStack() })
            }
        }
        UpdateDialogs(
            controller = updates,
            onOpenRelease = { url -> runCatching { startActivity(Intent(Intent.ACTION_VIEW, url.toUri())) } },
            onReleaseHistory = { navigation.navigate(ROUTE_HISTORY) { launchSingleTop = true } },
        )
    }

    @Composable
    private fun HomeDestination(navigation: NavHostController) {
        val snackbar = remember { SnackbarHostState() }
        val notifications = rememberNotificationAccess()
        var host by remember { mutableStateOf(hostPackage()) }
        var restricted by remember { mutableStateOf(ServiceForegroundHost.isBackgroundRestricted(this)) }
        var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
        LifecycleResumeEffect(Unit) {
            host = hostPackage()
            // Read again on return from the system settings. zh-CN: 从系统设置返回时重新读取.
            restricted = ServiceForegroundHost.isBackgroundRestricted(this@HomeActivity)
            onPauseOrDispose { }
        }
        val snapshot = bridge.snapshot
        val counting = snapshot?.pairing != null || snapshot?.sessions?.any { session -> session.pauses.any { it.autoContinueAt != null } } == true
        LaunchedEffect(counting) {
            while (counting) {
                now = System.currentTimeMillis()
                delay(1_000L)
            }
        }
        var copied by remember { mutableIntStateOf(0) }
        val copiedText = getString(R.string.ui_copied)
        LaunchedEffect(copied) { if (copied > 0) snackbar.showSnackbar(copiedText) }
        StatusScreen(
            state = StatusUiState(
                host = host,
                snapshot = snapshot,
                notificationsGranted = notifications.granted,
                requiredHostVersion = ThreeProbeDebuggerContract.REQUIRED_HOST_VERSION,
                requiredHostVersionName = REQUIRED_HOST_VERSION_NAME,
                now = now,
                backgroundRestricted = restricted,
                phoneSystem = StatusRules.phoneSystem(Build.MANUFACTURER, Build.BRAND),
            ),
            actions = StatusActions(
                onPaired = { navigation.navigate(ROUTE_PAIRED) { launchSingleTop = true } },
                onSettings = { navigation.navigate(ROUTE_SETTINGS) { launchSingleTop = true } },
                onOpenAutoJs6 = ::openAutoJs6,
                onGetAutoJs6 = { runCatching { startActivity(Intent(Intent.ACTION_VIEW, AUTOJS6_RELEASES.toUri())) } },
                onAllowNotifications = notifications.request,
                onAppInfo = ::openAppInfo,
                onContinue = bridge::continueThread,
                onAnswerPairing = bridge::answerPairing,
                onCopy = { text ->
                    // Android 13+ shows its own confirmation. zh-CN: Android 13+ 系统会自行提示.
                    if (copyToClipboard(this, getString(R.string.app_name), text) && Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) copied++
                },
            ),
            snackbar = snackbar,
        )
    }

    private fun hostPackage(): HostPackage = runCatching {
        val info = packageManager.getPackageInfo(ThreeProbeDebuggerContract.HOST_PACKAGE_NAME, 0)
        @Suppress("DEPRECATION")
        HostPackage(true, if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) info.longVersionCode else info.versionCode.toLong())
    }.getOrElse { if (it is PackageManager.NameNotFoundException) HostPackage(false) else HostPackage(false) }

    /**
     * The plugin's App info page, where every system keeps its battery and background settings (roadmap P7.2).
     * zh-CN: 插件的应用信息页, 各系统的电池与后台设置都从这里进入 (路线图 P7.2).
     */
    private fun openAppInfo() {
        runCatching { startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null))) }
    }

    private fun openAutoJs6() {
        val launch = packageManager.getLaunchIntentForPackage(ThreeProbeDebuggerContract.HOST_PACKAGE_NAME) ?: return
        runCatching { startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }

    internal companion object {

        const val ROUTE_HOME = "home"

        const val ROUTE_PAIRED = "paired"

        const val ROUTE_SETTINGS = "settings"

        const val ROUTE_HISTORY = "history"

        private const val KEY_SETTINGS_OPENED = "probe.settingsOpened"

        /** The first AutoJs6 release with the debug adapter contract (decision T28). zh-CN: 第一个带调试适配器契约的 AutoJs6 版本 (决策 T28). */
        const val REQUIRED_HOST_VERSION_NAME = "6.8.1"

        const val AUTOJS6_RELEASES = "https://github.com/SuperMonster003/AutoJs6/releases"

        const val SPIKE_TAG = "ProbeCodecSpike"

        /**
         * Package of the spike source sets (app/src/codecSpike); each codec has its own `<codec>.CodecSpikeRunner`.
         * zh-CN: spike 源码集 (app/src/codecSpike) 的包名; 每种编解码各有自己的 `<codec>.CodecSpikeRunner`.
         */
        const val SPIKE_PACKAGE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike"

        /**
         * Runs the round trip through reflection: the spike classes exist only in spike builds. The summary carries
         * counts and timings only, never message bodies (`.python/codec_spike_report.py` reads it from the log).
         * zh-CN: 经反射运行回环: spike 类只存在于 spike 构建中. 摘要只含计数与耗时, 不含消息正文 (`.python/codec_spike_report.py` 从日志读取).
         */
        fun runCodecSpike(): String = try {
            Class.forName("$SPIKE_PACKAGE.${BuildConfig.CODEC_SPIKE}.CodecSpikeRunner").getMethod("run").invoke(null) as String
        } catch (failure: Throwable) {
            val cause = (failure as? java.lang.reflect.InvocationTargetException)?.targetException ?: failure
            "codec=${BuildConfig.CODEC_SPIKE} result=FAIL error=${cause.javaClass.name}: ${cause.message}"
        }

    }

}
