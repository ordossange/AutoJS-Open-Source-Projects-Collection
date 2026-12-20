package io.github.supermonster003.autojs6.plugin.three.probe.debugger.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit

/**
 * The bridge between the plugin's screens and the runtime of `:debug_adapter` (roadmap P4.1 / P4.2, decision T145),
 * bound across processes as the screens bind it: a subscriber gets the current snapshot at once, applying the settings
 * and rotating the token are answered with their request ids, and the snapshot never carries the token.
 * zh-CN: 插件界面与 `:debug_adapter` 运行时之间的桥接 (路线图 P4.1 / P4.2, 决策 T145), 与界面一样跨进程绑定: 订阅者立即收到当前快照, 应用设置与
 * 轮换令牌按请求 id 回答, 快照从不包含令牌.
 */
@RunWith(AndroidJUnit4::class)
class UiBridgeServiceTest {

    private val context: Context get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val thread = HandlerThread("ui-bridge-test").apply { start() }

    private val received = LinkedBlockingQueue<Message>()

    private val replies = Messenger(Handler(thread.looper) { message -> received.add(Message.obtain(message)); true })

    private val binders = LinkedBlockingQueue<IBinder>()

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            binders.add(service)
        }

        override fun onServiceDisconnected(name: ComponentName) = Unit
    }

    private lateinit var bridge: Messenger

    @Before
    fun setUp() {
        assertTrue(context.bindService(Intent(context, UiBridgeService::class.java), connection, Context.BIND_AUTO_CREATE))
        val binder = assertNotNull(binders.poll(WAIT_SECONDS, TimeUnit.SECONDS))
        assertNull("the bridge lives in the runtime's process", binder.queryLocalInterface("android.os.IMessenger"))
        bridge = Messenger(binder)
    }

    @After
    fun tearDown() {
        runCatching { bridge.send(Message.obtain(null, UiBridgeService.MSG_UNSUBSCRIBE).apply { replyTo = replies }) }
        context.unbindService(connection)
        thread.quitSafely()
    }

    @Test
    fun aSubscriberGetsTheCurrentSnapshot() {
        bridge.send(Message.obtain(null, UiBridgeService.MSG_SUBSCRIBE).apply { replyTo = replies })
        val message = await(UiBridgeService.MSG_SNAPSHOT)
        val text = assertNotNull(message.data.getString(UiBridgeService.KEY_SNAPSHOT))
        val snapshot = assertNotNull(RuntimeSnapshot.decode(text))
        assertTrue("a known listener state: ${snapshot.state}", snapshot.state.isNotEmpty())
        val token = PairingStore(context).token()
        assertTrue("the snapshot never carries the token", !text.contains(token))
    }

    @Test
    fun applyingTheSettingsIsAnswered() {
        bridge.send(Message.obtain(null, UiBridgeService.MSG_APPLY_SETTINGS, 41, 0).apply { replyTo = replies })
        val answer = await(UiBridgeService.MSG_APPLIED)
        assertEquals(41, answer.arg1)
        assertTrue(answer.arg2 == 0 || answer.arg2 == 1)
    }

    @Test
    fun rotatingTheTokenWritesANewOne() {
        val store = PairingStore(context)
        val before = store.token()
        bridge.send(Message.obtain(null, UiBridgeService.MSG_ROTATE_TOKEN, 7, 0).apply { replyTo = replies })
        assertEquals(7, await(UiBridgeService.MSG_ROTATED).arg1)
        val after = PairingStore(context).token()
        assertTrue("the token changed", before != after)
        assertEquals(64, after.length)
    }

    private fun await(what: Int): Message {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(WAIT_SECONDS)
        while (System.nanoTime() < deadline) {
            val message = received.poll(100, TimeUnit.MILLISECONDS) ?: continue
            if (message.what == what) return message
        }
        throw AssertionError("no message $what within $WAIT_SECONDS s")
    }

    private fun <T> assertNotNull(value: T?): T {
        assertNotNull(null, value)
        return value!!
    }

    private companion object {
        const val WAIT_SECONDS = 10L
    }

}
