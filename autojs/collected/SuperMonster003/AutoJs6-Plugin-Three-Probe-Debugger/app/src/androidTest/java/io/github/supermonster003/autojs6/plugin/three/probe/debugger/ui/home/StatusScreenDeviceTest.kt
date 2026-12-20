package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ComposeTestActivity
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingRequest
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PauseSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.SessionSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ProbeAppTheme
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ScreenChecks
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.ClassRule
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith
import java.util.concurrent.CopyOnWriteArrayList

/**
 * The status page (roadmap P4.1, decision T146) for every state it can show: the guidance and its button for a missing
 * or old AutoJs6, a service that is off or was stopped from the notification, a failed listener; the addresses, the QR
 * code and the USB commands of a running LAN listener; sessions with paused threads, the countdown of a paused UI
 * thread and "Continue"; the notification hint; the background restriction hint and the folded "Keep it running" text
 * of each system (roadmap P7.2). Every state is checked for cut text in the light and the dark theme
 * (the landscape run repeats the class with the emulator rotated).
 * zh-CN: 状态页 (路线图 P4.1, 决策 T146) 能显示的每种状态: AutoJs6 未安装或过旧, 服务未开启或已从通知停止, 监听失败时的引导与按钮; 运行中局域网监听的
 * 地址, 二维码与 USB 命令; 带暂停线程的会话, 暂停的界面线程的倒计时与 "继续"; 通知提示; 后台受限提示与各系统折叠的 "保持运行" 说明
 * (路线图 P7.2). 每种状态都在亮色与暗色主题下检查文字是否被截断 (横屏时
 * 旋转模拟器后再运行本类).
 */
@RunWith(AndroidJUnit4::class)
class StatusScreenDeviceTest {

    @get:Rule
    val compose = createAndroidComposeRule<ComposeTestActivity>()

    private val calls = CopyOnWriteArrayList<String>()

    private val actions = StatusActions(
        onPaired = { calls += "paired" },
        onSettings = { calls += "settings" },
        onOpenAutoJs6 = { calls += "open" },
        onGetAutoJs6 = { calls += "get" },
        onAllowNotifications = { calls += "allow" },
        onAppInfo = { calls += "appInfo" },
        onContinue = { session, thread -> calls += "continue $session $thread" },
        onCopy = { calls += "copy $it" },
        onAnswerPairing = { request, answer -> calls += "pairing $request $answer" },
    )

    private var state by mutableStateOf(state(snapshot = null))

    private var dark by mutableStateOf(false)

    @Before
    fun setUp() {
        ScreenChecks.settleOrientation(compose) { compose.activity }
        compose.setContent {
            ProbeAppTheme(ScreenChecks.palette(dark)) { StatusScreen(state, actions) }
        }
    }

    @Test
    fun everyProblemShowsItsGuidance() {
        val cases = listOf(
            Case(state(host = HostPackage(false), snapshot = running()), StatusProblem.HOST_MISSING, "probe.home.getAutoJs6", "get"),
            Case(state(host = HostPackage(true, REQUIRED - 1), snapshot = running()), StatusProblem.HOST_TOO_OLD, "probe.home.getAutoJs6", "get"),
            Case(state(snapshot = null), StatusProblem.CONNECTING),
            Case(state(snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_STOPPED)), StatusProblem.SERVICE_OFF, "probe.home.openAutoJs6", "open"),
            Case(
                state(snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_STOPPED, lastErrorCode = DebugAdapterContract.REASON_USER_REQUEST)),
                StatusProblem.USER_STOPPED, "probe.home.openAutoJs6", "open",
            ),
            Case(state(snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_STARTING)), StatusProblem.STARTING),
            Case(
                state(snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_FAILED, lastErrorCode = DebugAdapterContract.ERROR_PORT_IN_USE)),
                StatusProblem.FAILED, "probe.home.openSettings", "settings",
            ),
            Case(state(snapshot = running().copy(hostAvailable = false)), StatusProblem.HOST_UNAVAILABLE),
            Case(state(snapshot = running()), StatusProblem.NONE),
        )
        for (case in cases) {
            state = case.state
            compose.waitForIdle()
            compose.onNodeWithTag("probe.home.state.${case.problem.name.lowercase()}").assertExists()
            if (case.problem == StatusProblem.NONE) {
                compose.onNodeWithTag("probe.home.guide").assertDoesNotExist()
            } else {
                compose.onNodeWithTag("probe.home.guide").assertExists()
            }
            BUTTONS.filter { it != case.button }.forEach { compose.onNodeWithTag(it).assertDoesNotExist() }
            if (case.button != null) {
                calls.clear()
                compose.onNodeWithTag(case.button).performScrollTo().performClick()
                compose.waitForIdle()
                assertEquals(listOf(case.call), calls.toList())
            }
            // The connection help shows only while the listener runs. zh-CN: 连接说明只在监听运行时显示.
            val running = case.problem == StatusProblem.NONE || case.problem == StatusProblem.HOST_UNAVAILABLE
            if (running) compose.onNodeWithTag("probe.home.addresses").assertExists() else compose.onNodeWithTag("probe.home.addresses").assertDoesNotExist()
        }
    }

    @Test
    fun aRunningLanListenerShowsWhereToConnectAndTheSessions() {
        state = state(snapshot = lanWithSessions())
        compose.onNodeWithTag("probe.home.state.none").assertExists()
        compose.onNodeWithTag("probe.home.qr").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("192.168.1.20:8347").assertExists()

        compose.onNodeWithTag("probe.home.usb").performScrollTo().performClick()
        compose.onNodeWithTag("probe.home.usb.copy.1").performScrollTo().performClick()
        compose.waitForIdle()
        assertEquals(listOf("copy adb forward tcp:8348 tcp:8348"), calls.toList())

        compose.onNodeWithTag("probe.home.session.3").performScrollTo()
        compose.onNodeWithText("main.js").assertExists()
        compose.onNodeWithText(text(R.string.session_paused_at, "lib.js:12")).assertExists()
        compose.onNodeWithText(text(R.string.session_ui_paused_left, 5L)).assertExists()
        compose.onNodeWithText(text(R.string.session_phase_pairing)).assertExists()
        calls.clear()
        compose.onNodeWithTag("probe.home.session.3.continue.2").performScrollTo().performClick()
        compose.waitForIdle()
        assertEquals(listOf("continue 3 2"), calls.toList())

        // The countdown follows the clock. zh-CN: 倒计时随时钟变化.
        state = state.copy(now = NOW + 2_000L)
        compose.onNodeWithText(text(R.string.session_ui_paused_left, 3L)).assertExists()
    }

    @Test
    fun aLoopbackListenerHasNoQrCodeAndNoSessionsYet() {
        state = state(snapshot = running())
        compose.onNodeWithTag("probe.home.addresses").assertExists()
        compose.onNodeWithTag("probe.home.qr").assertDoesNotExist()
        compose.onNodeWithTag("probe.home.sessions.none").performScrollTo().assertIsDisplayed()
        compose.onNodeWithTag("probe.home.paired").performClick()
        compose.onNodeWithTag("probe.home.settings").performClick()
        compose.waitForIdle()
        assertEquals(listOf("paired", "settings"), calls.toList())
    }

    @Test
    fun theNotificationHintAsksForThePermission() {
        state = state(snapshot = running(), notifications = false)
        compose.onNodeWithTag("probe.home.notificationHint").assertIsDisplayed()
        compose.onNodeWithTag("probe.home.notificationAllow").performClick()
        compose.waitForIdle()
        assertEquals(listOf("allow"), calls.toList())
        state = state.copy(notificationsGranted = true)
        compose.onNodeWithTag("probe.home.notificationHint").assertDoesNotExist()
    }

    /**
     * Q160 A (decision T174): without the notification permission the pending pairing request is answered on the home
     * page: the card shows the editor, the address and the time left, and each button hands its answer over.
     * zh-CN: Q160 A (决策 T174): 没有通知权限时在首页回答待确认的配对请求: 卡片显示编辑器, 地址与剩余时间, 每个按钮交出各自的回答.
     */
    @Test
    fun aPendingPairingIsAnsweredOnTheHomePageWithoutNotifications() {
        state = state(snapshot = lanWithSessions().copy(pairing = PAIRING), notifications = false)
        compose.onNodeWithTag("probe.home.pairing").assertIsDisplayed()
        compose.onNodeWithTag("probe.home.notificationHint").assertIsDisplayed()
        compose.onNodeWithText(text(R.string.pairing_screen_client, PAIRING.clientName)).assertIsDisplayed()
        compose.onNodeWithText(text(R.string.pairing_screen_address, PAIRING.address)).assertIsDisplayed()
        compose.onNodeWithText(text(R.string.pairing_screen_countdown, 42)).assertIsDisplayed()
        for (tag in listOf("remember", "once", "deny")) compose.onNodeWithTag("probe.home.pairing.$tag").performScrollTo().performClick()
        compose.waitForIdle()
        assertEquals(PairingAnswer.entries.map { "pairing ${PAIRING.id} $it" }, calls.toList())
        state = state.copy(snapshot = state.snapshot?.copy(pairing = null))
        compose.onNodeWithTag("probe.home.pairing").assertDoesNotExist()
    }

    @Test
    fun theBackgroundHintOpensTheAppInfoAndEachSystemHasItsOwnText() {
        state = state(snapshot = running()).copy(backgroundRestricted = true)
        compose.onNodeWithTag("probe.home.backgroundHint").assertIsDisplayed()
        compose.onNodeWithTag("probe.home.backgroundSettings").performClick()
        compose.waitForIdle()
        assertEquals(listOf("appInfo"), calls.toList())
        state = state.copy(backgroundRestricted = false)
        compose.onNodeWithTag("probe.home.backgroundHint").assertDoesNotExist()

        compose.onNodeWithTag("probe.home.keepRunning").performScrollTo().performClick()
        for ((system, id) in listOf(
            PhoneSystem.HYPEROS to R.string.status_keep_running_hyperos,
            PhoneSystem.COLOROS to R.string.status_keep_running_coloros,
            PhoneSystem.OTHER to R.string.status_keep_running_other,
        )) {
            state = state.copy(phoneSystem = system)
            compose.onNodeWithText(text(id)).performScrollTo().assertIsDisplayed()
        }
        calls.clear()
        compose.onNodeWithTag("probe.home.keepRunning.appInfo").performScrollTo().performClick()
        compose.waitForIdle()
        assertEquals(listOf("appInfo"), calls.toList())

        // Without a suitable AutoJs6 the block stays away. zh-CN: 没有合适的 AutoJs6 时不显示这一栏.
        state = state(host = HostPackage(false), snapshot = running())
        compose.onNodeWithTag("probe.home.keepRunning").assertDoesNotExist()
    }

    @Test
    fun noTextIsCutInEitherTheme() {
        val screens = listOf(
            "home-running" to state(snapshot = lanWithSessions(), notifications = false).copy(backgroundRestricted = true, phoneSystem = PhoneSystem.COLOROS),
            "home-pairing" to state(snapshot = lanWithSessions().copy(pairing = PAIRING), notifications = false),
            "home-host-missing" to state(host = HostPackage(false), snapshot = null),
            "home-failed" to state(snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_FAILED, lastErrorCode = "bind_failed")),
        )
        for (isDark in listOf(false, true)) {
            dark = isDark
            for ((name, screen) in screens) {
                state = screen
                ScreenChecks.assertNoTextCut(compose, "$name dark=$isDark")
                compose.onNodeWithTag("probe.home.state.${screen.problem.name.lowercase()}").performScrollTo()
                ScreenChecks.capture(compose, name, isDark)
                if (name == "home-running") {
                    compose.onNodeWithTag("probe.home.session.3").performScrollTo()
                    ScreenChecks.capture(compose, "home-sessions", isDark)
                }
            }
        }
    }

    private fun text(id: Int, vararg args: Any): String = compose.activity.getString(id, *args)

    private data class Case(val state: StatusUiState, val problem: StatusProblem, val button: String? = null, val call: String? = null)

    companion object {

        /** Landscape runs freeze the display before any activity starts. zh-CN: 横屏运行在任何 Activity 启动之前固定显示方向. */
        @get:ClassRule
        @JvmStatic
        val orientation: TestRule = ScreenChecks.orientation()


        private const val REQUIRED = 6641L

        private const val NOW = 1_000_000L

        private val PAIRING = PairingRequest(7, "Visual Studio Code", "192.168.1.31", NOW + 42_000L)

        private val BUTTONS = listOf("probe.home.getAutoJs6", "probe.home.openAutoJs6", "probe.home.openSettings")

        private fun state(host: HostPackage = HostPackage(true, REQUIRED), snapshot: RuntimeSnapshot?, notifications: Boolean = true) =
            StatusUiState(host, snapshot, notifications, REQUIRED, "6.8.1", NOW)

        private fun running() = RuntimeSnapshot(
            state = DebugAdapterContract.STATE_RUNNING,
            dapPort = 8347,
            relayPort = 8348,
            endpoints = listOf("127.0.0.1:8347"),
            hostConnected = true,
            startedAt = NOW - 60_000L,
        )

        private fun lanWithSessions() = running().copy(
            bindScope = DebugAdapterContract.BIND_SCOPE_LAN,
            endpoints = listOf("127.0.0.1:8347", "192.168.1.20:8347", "10.0.2.15:8347"),
            sessions = listOf(
                SessionSnapshot(
                    id = 3,
                    transport = SessionSnapshot.TRANSPORT_LAN,
                    address = "192.168.1.30",
                    clientName = "Visual Studio Code",
                    phase = SessionSnapshot.PHASE_DEBUGGING,
                    scriptName = "main.js",
                    engine = DebugAdapterContract.ENGINE_RHINO,
                    pauses = listOf(
                        PauseSnapshot(threadId = 2, serial = 5, reason = "breakpoint", sourceName = "lib.js", line = 12),
                        PauseSnapshot(threadId = 1, serial = 4, reason = "pause", sourceName = "main.js", line = 30, uiThread = true, autoContinueAt = NOW + 4_500L),
                    ),
                ),
                SessionSnapshot(id = 4, transport = SessionSnapshot.TRANSPORT_LAN, address = "192.168.1.31", phase = SessionSnapshot.PHASE_PAIRING),
                SessionSnapshot(id = 5, transport = SessionSnapshot.TRANSPORT_TUNNEL, clientName = "AutoJs6 VSCode Extension", phase = SessionSnapshot.PHASE_IDLE),
            ),
        )

    }

}
