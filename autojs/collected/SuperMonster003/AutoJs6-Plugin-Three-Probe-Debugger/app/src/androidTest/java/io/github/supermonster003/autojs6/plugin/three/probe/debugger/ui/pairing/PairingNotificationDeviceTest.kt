package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.pairing

import android.app.Notification
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingRequest
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home.NotificationAccess
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Q160 A (decision T173): the pairing notification of a LAN computer. Every build carries the three answers, a high
 * priority and the `dap_pairing` channel; with the full-screen permission it also carries the full-screen intent to the
 * confirmation screen, without it (Android 14+ turned off by the user) it falls back to an ordinary notification. With
 * the notification permission the prompter posts it and takes it away again; that case is skipped without the permission
 * (the home page answers then, `StatusScreenDeviceTest`). The tests never open the confirmation screen and never change a
 * setting of the phone.
 * zh-CN: Q160 A (决策 T173): 局域网电脑的配对通知. 每次构建都带有三个回答, 高优先级与 `dap_pairing` 通道; 有全屏权限时另带指向确认页的全屏意图,
 * 没有时 (用户在 Android 14+ 上关闭) 回落为普通通知. 有通知权限时提示器发布并撤下它; 没有权限时跳过该项 (此时由首页回答, 见
 * `StatusScreenDeviceTest`). 测试不打开确认页, 也不修改手机的任何设置.
 */
@RunWith(AndroidJUnit4::class)
class PairingNotificationDeviceTest {

    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val manager get() = context.getSystemService(NotificationManager::class.java)

    private val request = PairingRequest(REQUEST_ID, "Visual Studio Code", "192.168.1.31", System.currentTimeMillis() + 60_000L)

    @After
    fun tearDown() {
        NotificationPairingPrompter(context).dismiss(REQUEST_ID)
    }

    @Test
    fun withTheFullScreenPermissionTheNotificationOpensTheConfirmationScreen() {
        val notification = NotificationPairingPrompter(context).build(request, fullScreen = true)
        assertAnswers(notification)
        assertNotNull("full-screen intent", notification.fullScreenIntent)
    }

    @Test
    fun withoutTheFullScreenPermissionItFallsBackToAnOrdinaryNotification() {
        val notification = NotificationPairingPrompter(context).build(request, fullScreen = false)
        assertAnswers(notification)
        assertNull("no full-screen intent", notification.fullScreenIntent)
        assertNotNull("a tap still opens the confirmation screen", notification.contentIntent)
    }

    @Test
    fun theFullScreenRuleFollowsTheAndroidVersion() {
        val allowed = PairingAlerts.fullScreenAllowed(context)
        when {
            Build.VERSION.SDK_INT < Build.VERSION_CODES.Q -> assertFalse("Android 9 and older open the screen directly", allowed)
            Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> assertTrue("an install-time permission before Android 14", allowed)
            else -> assertEquals(manager.canUseFullScreenIntent(), allowed)
        }
        assertEquals(Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE && !allowed, PairingAlerts.fullScreenNeedsGrant(context))
    }

    @Test
    fun withTheNotificationPermissionThePrompterPostsTheRequestAndTakesItAway() {
        assumeTrue("notifications are allowed", NotificationAccess.granted(context))
        for (fullScreen in listOf(false, true)) {
            val prompter = NotificationPairingPrompter(context) { fullScreen }
            prompter.show(request)
            val posted = awaitPosted(present = true)
            assertNotNull("posted (fullScreen=$fullScreen)", posted)
            assertAnswers(posted!!.notification)
            assertEquals("fullScreen=$fullScreen", fullScreen, posted.notification.fullScreenIntent != null)
            assertEquals(request, NotificationPairingPrompter.active.value)
            prompter.dismiss(REQUEST_ID)
            assertNull("taken away (fullScreen=$fullScreen)", awaitPosted(present = false))
            assertNull(NotificationPairingPrompter.active.value)
        }
    }

    private fun assertAnswers(notification: Notification) {
        assertEquals(
            listOf(R.string.pairing_action_allow_remember, R.string.pairing_action_allow_once, R.string.pairing_action_deny).map(context::getString),
            notification.actions.orEmpty().map { it.title.toString() },
        )
        assertEquals(NotificationCompat.CATEGORY_STATUS, notification.category)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) assertEquals(NotificationPairingPrompter.CHANNEL_ID, notification.channelId)
        // The system may raise a posted notification with a full-screen intent to the maximum. zh-CN: 系统可能把带全屏意图的已发布通知提到最高.
        @Suppress("DEPRECATION")
        assertTrue("priority ${notification.priority}", notification.priority >= Notification.PRIORITY_HIGH)
    }

    private fun awaitPosted(present: Boolean): android.service.notification.StatusBarNotification? {
        val deadline = System.currentTimeMillis() + 5_000L
        while (true) {
            val found = manager.activeNotifications.firstOrNull { it.tag == TAG && it.id == REQUEST_ID }
            if ((found != null) == present || System.currentTimeMillis() > deadline) return found
            Thread.sleep(50L)
        }
    }

    private companion object {

        /** Far above the ids of the endpoint (they start at 1 in its own process). zh-CN: 远大于端点的 id (在其进程中从 1 开始). */
        const val REQUEST_ID = 900_001

        const val TAG = "pairing"

    }

}
