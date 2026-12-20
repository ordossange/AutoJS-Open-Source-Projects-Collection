package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import android.content.Context
import android.content.Intent
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextReplacement
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerSettingsStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ScreenChecks
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings.OpenSettingsActivity
import org.autojs.plugin.debug.adapter.api.DebugAdapterActions
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.ClassRule
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith

/**
 * The plugin's own screens in [HomeActivity] (roadmap P4.1 / P4.2, decisions T145 - T151): home, paired computers,
 * settings and release history open and close with the top bar and the system back; AutoJs6's "Settings" button
 * (`OPEN_SETTINGS`, directly and through [OpenSettingsActivity]) lands on the settings; the port dialog refuses invalid
 * ports, saves a valid one and reports what the runtime did; the notification hint matches the permission. The saved
 * listener settings and the appearance are restored afterwards.
 * zh-CN: [HomeActivity] 中插件自己的界面 (路线图 P4.1 / P4.2, 决策 T145 - T151): 首页, 已配对的电脑, 设置与发行历史经顶栏与系统返回打开和关闭;
 * AutoJs6 的 "设置" 按钮 (`OPEN_SETTINGS`, 直接或经 [OpenSettingsActivity]) 打开设置页; 端口对话框拒绝无效端口, 保存有效端口并提示运行时的处理结果;
 * 通知提示与权限一致. 结束后恢复保存的监听设置与外观.
 */
@OptIn(ExperimentalTestApi::class)
@RunWith(AndroidJUnit4::class)
class HomeNavigationDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context get() = InstrumentationRegistry.getInstrumentation().targetContext

    private lateinit var settings: ServerSettingsStore

    private lateinit var savedListener: ServerConfig

    private lateinit var savedAppearance: AppearancePreferences

    @Before
    fun setUp() {
        settings = ServerSettingsStore(context)
        savedListener = settings.load()
        savedAppearance = AppearancePreferences.read(context)
    }

    @After
    fun tearDown() {
        settings.save(savedListener)
        savedAppearance.save(context)
    }

    @Test
    fun everyScreenOpensAndGoesBack() {
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            awaitTag("probe.home")
            assertEquals(HomeActivity.ROUTE_HOME, route(scenario))
            click("probe.home.paired")
            awaitTag("probe.paired")
            assertEquals(HomeActivity.ROUTE_PAIRED, route(scenario))
            click("probe.topBar.back")
            awaitTag("probe.home")

            click("probe.home.settings")
            awaitTag("probe.settings")
            assertEquals(HomeActivity.ROUTE_SETTINGS, route(scenario))
            compose.onNodeWithTag("probe.settings.releaseHistory").performScrollTo().performClick()
            compose.waitUntil(TIMEOUT_MILLIS) { route(scenario) == HomeActivity.ROUTE_HISTORY }
            click("probe.topBar.back")
            awaitTag("probe.settings")
            systemBack(scenario)
            awaitTag("probe.home")
            assertEquals(HomeActivity.ROUTE_HOME, route(scenario))
        }
    }

    @Test
    fun openSettingsLandsOnTheSettings() {
        val intent = Intent(context, HomeActivity::class.java).setAction(DebugAdapterActions.OPEN_SETTINGS)
        ActivityScenario.launch<HomeActivity>(intent).use { scenario ->
            awaitTag("probe.settings")
            assertEquals(HomeActivity.ROUTE_SETTINGS, route(scenario))
            systemBack(scenario)
            awaitTag("probe.home")
        }
    }

    @Test
    fun theSettingsEntryOfAutoJs6OpensTheSettings() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val monitor = instrumentation.addMonitor(HomeActivity::class.java.name, null, false)
        try {
            context.startActivity(
                Intent(DebugAdapterActions.OPEN_SETTINGS).setClass(context, OpenSettingsActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            )
            val home = instrumentation.waitForMonitorWithTimeout(monitor, TIMEOUT_MILLIS) as? HomeActivity
                ?: throw AssertionError("the settings entry did not open the home activity")
            try {
                awaitTag("probe.settings")
                var route: String? = null
                instrumentation.runOnMainSync { route = home.navigation?.currentBackStackEntry?.destination?.route }
                assertEquals(HomeActivity.ROUTE_SETTINGS, route)
            } finally {
                instrumentation.runOnMainSync { home.finish() }
            }
        } finally {
            instrumentation.removeMonitor(monitor)
        }
    }

    @Test
    fun thePortDialogRefusesBadPortsAndSavesAGoodOne() {
        val port = (savedListener.dapPort + 100).let { if (it == savedListener.relayPort || it > 65_000) 20_347 else it }
        ActivityScenario.launch<HomeActivity>(Intent(context, HomeActivity::class.java).setAction(DebugAdapterActions.OPEN_SETTINGS)).use { scenario ->
            awaitTag("probe.settings.dapPort")
            click("probe.settings.dapPort")
            awaitTag("probe.dialog.dapPort.input")
            compose.onNodeWithTag("probe.dialog.dapPort.input").performTextReplacement("80")
            compose.onNodeWithTag("probe.dialog.dapPort.confirm").assertIsNotEnabled()
            compose.onNodeWithTag("probe.dialog.dapPort.input").performTextReplacement("${savedListener.relayPort}")
            compose.onNodeWithTag("probe.dialog.dapPort.confirm").assertIsNotEnabled()
            compose.onNodeWithTag("probe.dialog.dapPort.input").performTextReplacement("$port")
            compose.onNodeWithTag("probe.dialog.dapPort.confirm").performClick()
            compose.waitUntil(TIMEOUT_MILLIS) { settings.load().dapPort == port }
            // The runtime answers through the bridge: restarted while it runs, saved otherwise.
            // zh-CN: 运行时经桥接回答: 运行中为已重启, 否则为已保存.
            val answers = listOf(R.string.settings_listener_restarted, R.string.settings_listener_saved).map { id -> scenario.text(id) }
            compose.waitUntil(TIMEOUT_MILLIS) { answers.any { compose.onAllNodesWithText(it).fetchSemanticsNodes().isNotEmpty() } }
        }
    }

    @Test
    fun theNotificationHintMatchesThePermission() {
        ActivityScenario.launch(HomeActivity::class.java).use {
            awaitTag("probe.home")
            val hints = compose.onAllNodesWithTag("probe.home.notificationHint").fetchSemanticsNodes().size
            assertEquals(if (NotificationAccess.granted(context)) 0 else 1, hints)
        }
    }

    @Test
    fun theRealScreensKeepTheirTextInBothThemes() {
        for (dark in listOf(false, true)) {
            savedAppearance.copy(darkMode = if (dark) AppearancePreferences.DARK else AppearancePreferences.LIGHT).save(context)
            ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
                ScreenChecks.settleOrientation(compose) { scenario.current() }
                awaitTag("probe.home")
                ScreenChecks.assertNoTextCut(compose, "home dark=$dark")
                ScreenChecks.capture(compose, "home-device", dark)
                click("probe.home.settings")
                awaitTag("probe.settings")
                ScreenChecks.assertNoTextCut(compose, "settings dark=$dark")
                ScreenChecks.capture(compose, "settings", dark)
                compose.onNodeWithTag("probe.settings.update").performScrollTo()
                ScreenChecks.capture(compose, "settings-about", dark)
            }
        }
    }

    private fun ActivityScenario<HomeActivity>.current(): HomeActivity {
        var activity: HomeActivity? = null
        onActivity { activity = it }
        return checkNotNull(activity)
    }

    private fun ActivityScenario<HomeActivity>.text(id: Int): String {
        var text = ""
        onActivity { text = it.getString(id) }
        return text
    }

    private fun awaitTag(tag: String) {
        compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
    }

    /** Scrolls [tag] into view when it lies in a scrolling column, then clicks it. zh-CN: [tag] 位于可滚动列中时先滚动到可见, 再点击. */
    private fun click(tag: String) {
        awaitTag(tag)
        runCatching { compose.onNodeWithTag(tag).performScrollTo() }
        compose.onNodeWithTag(tag).performClick()
    }

    private fun systemBack(scenario: ActivityScenario<HomeActivity>) {
        scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
    }

    private fun route(scenario: ActivityScenario<HomeActivity>): String? {
        compose.waitForIdle()
        var route: String? = null
        scenario.onActivity { route = it.navigation?.currentBackStackEntry?.destination?.route }
        return route
    }

    companion object {

        /** Landscape runs freeze the display before any activity starts. zh-CN: 横屏运行在任何 Activity 启动之前固定显示方向. */
        @get:ClassRule
        @JvmStatic
        val orientation: TestRule = ScreenChecks.orientation()

        private const val TIMEOUT_MILLIS = 10_000L
    }

}
