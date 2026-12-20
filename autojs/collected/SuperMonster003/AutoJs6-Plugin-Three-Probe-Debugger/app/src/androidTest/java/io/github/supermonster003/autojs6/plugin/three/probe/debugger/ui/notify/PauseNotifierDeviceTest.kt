package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.notify

import android.app.Notification
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.service.notification.StatusBarNotification
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PauseSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.SessionSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home.NotificationAccess
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The pause notices (roadmap P4.3, decision T149) as the system shows them: one per paused thread with "Script paused
 * at file:line" and "Continue"; a paused UI thread counts down to its automatic continue; a continued thread loses its
 * notice. Needs the notification permission (granted on the emulator before the run); skipped without it.
 * zh-CN: 系统中显示的暂停通知 (路线图 P4.3, 决策 T149): 每个暂停的线程一条, "脚本已暂停于 文件:行" 加 "继续"; 暂停的界面线程倒数到自动继续;
 * 继续的线程撤掉通知. 需要通知权限 (运行前在模拟器上授予); 没有权限时跳过.
 */
@RunWith(AndroidJUnit4::class)
class PauseNotifierDeviceTest {

    private val context: Context get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val manager get() = context.getSystemService(NotificationManager::class.java)

    private lateinit var notifier: PauseNotifier

    @Before
    fun setUp() {
        assumeTrue("notifications are allowed", NotificationAccess.granted(context))
        notifier = PauseNotifier(context)
    }

    @After
    fun tearDown() {
        if (::notifier.isInitialized) notifier.onSnapshot(RuntimeSnapshot())
    }

    @Test
    fun noticesFollowThePausedThreads() {
        val autoContinueAt = System.currentTimeMillis() + 60_000L
        notifier.onSnapshot(snapshot(pause(2, 5, "lib.js", 12), pause(1, 4, "main.js", 30, ui = true, autoContinueAt = autoContinueAt)))
        val shown = await { it.size == 2 }
        val worker = shown.getValue(PauseNotice.tagOf(3, 2)).notification
        assertEquals(context.getString(R.string.pause_notification_title_at, "lib.js:12"), worker.extras.getString(Notification.EXTRA_TITLE))
        assertEquals("main.js", worker.extras.getCharSequence(Notification.EXTRA_TEXT).toString())
        assertEquals(context.getString(R.string.pause_notification_action_continue), worker.actions.single().title.toString())
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) assertEquals(PauseNotifier.CHANNEL_ID, worker.channelId)

        val ui = shown.getValue(PauseNotice.tagOf(3, 1)).notification
        assertEquals(context.getString(R.string.pause_notification_title_ui_at, "main.js:30"), ui.extras.getString(Notification.EXTRA_TITLE))
        assertTrue("the UI thread counts down", ui.extras.getBoolean(Notification.EXTRA_SHOW_CHRONOMETER))
        assertTrue(ui.extras.getBoolean(Notification.EXTRA_CHRONOMETER_COUNT_DOWN))
        assertEquals(autoContinueAt, ui.`when`)

        // The worker thread continued; the UI thread stays. zh-CN: 工作线程已继续; 界面线程仍暂停.
        notifier.onSnapshot(snapshot(pause(1, 4, "main.js", 30, ui = true, autoContinueAt = autoContinueAt)))
        assertEquals(setOf(PauseNotice.tagOf(3, 1)), await { it.size == 1 }.keys)

        notifier.onSnapshot(snapshot())
        await { it.isEmpty() }
    }

    @Test
    fun aSessionThatEndsTakesItsNoticesAlong() {
        notifier.onSnapshot(snapshot(pause(2, 1, "lib.js", 3)))
        await { it.size == 1 }
        notifier.onSnapshot(RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING))
        await { it.isEmpty() }
    }

    private fun await(accept: (Map<String, StatusBarNotification>) -> Boolean): Map<String, StatusBarNotification> {
        val deadline = System.nanoTime() + 5_000_000_000L
        var last = emptyMap<String, StatusBarNotification>()
        while (System.nanoTime() < deadline) {
            last = manager.activeNotifications.filter { it.id == PauseNotifier.NOTIFICATION_ID && it.tag != null }.associateBy { it.tag }
            if (accept(last)) return last
            Thread.sleep(50)
        }
        throw AssertionError("unexpected notices ${last.keys}")
    }

    private fun snapshot(vararg pauses: PauseSnapshot) = RuntimeSnapshot(
        state = DebugAdapterContract.STATE_RUNNING,
        sessions = listOf(
            SessionSnapshot(
                id = 3,
                transport = SessionSnapshot.TRANSPORT_LOOPBACK,
                clientName = "Visual Studio Code",
                phase = SessionSnapshot.PHASE_DEBUGGING,
                scriptName = "main.js",
                pauses = pauses.toList(),
            ),
        ),
    )

    private fun pause(thread: Int, serial: Long, source: String, line: Int, ui: Boolean = false, autoContinueAt: Long? = null) =
        PauseSnapshot(threadId = thread, serial = serial, reason = "breakpoint", sourceName = source, line = line, uiThread = ui, autoContinueAt = autoContinueAt)

}
