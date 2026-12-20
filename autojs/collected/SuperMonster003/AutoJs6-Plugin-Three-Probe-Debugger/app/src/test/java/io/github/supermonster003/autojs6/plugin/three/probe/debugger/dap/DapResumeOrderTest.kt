package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

/**
 * Q232 A (decisions T307 - T309): the bookkeeping of [DapResumeOrder], and the order a client sees when the host's answer,
 * its `Continued` and the next `Stopped` arrive in any order (the session glue of [DapSession] is mirrored by [Client]).
 * zh-CN: Q232 A (决策 T307 - T309): [DapResumeOrder] 的簿记, 以及宿主的应答, 它的 `Continued` 与下一次 `Stopped` 以任意顺序到达时客户端看到的
 * 顺序 ([Client] 照搬 [DapSession] 的接入逻辑).
 */
class DapResumeOrderTest {

    @Test
    fun theReasonMatchesTheContract() {
        assertEquals(C.CONTINUE_REASON_REQUEST, DapResumeOrder.REASON_REQUEST)
    }

    @Test
    fun aClientCallSwallowsItsContinuedWhetherItComesBeforeOrAfterTheAnswer() {
        val order = DapResumeOrder<String>()
        val before = order.begin(threadId = 2, pauseSerial = 1, fromClient = true)
        val early = present(order.continued(2, C.CONTINUE_REASON_REQUEST))
        assertTrue(early === before)
        assertTrue(order.swallows(early))
        assertFalse(order.answered(before, ok = true))
        assertEquals(0, order.expectedEvents)

        val after = order.begin(threadId = 2, pauseSerial = 2, fromClient = true)
        assertFalse(order.answered(after, ok = true))
        assertEquals(1, order.expectedEvents)
        val late = present(order.continued(2, null))
        assertTrue(late === after)
        assertTrue(order.swallows(late))
        assertEquals(0, order.expectedEvents)
        assertEquals(0, order.awaitingAnswers)
    }

    @Test
    fun continuesOfOtherCausesAndOfOtherThreadsMatchNoCall() {
        val order = DapResumeOrder<String>()
        order.begin(threadId = 2, pauseSerial = 1, fromClient = true)
        assertNull(order.continued(2, C.CONTINUE_REASON_UI_THREAD_TIMEOUT))
        assertNull(order.continued(2, C.CONTINUE_REASON_UI_THREAD_KEPT_RUNNING))
        assertNull(order.continued(3, C.CONTINUE_REASON_REQUEST))
        assertNull(order.continued(null, C.CONTINUE_REASON_REQUEST))
        assertEquals(1, order.expectedEvents)
        // Without any call, a request continue is forwarded too. zh-CN: 没有任何调用时, request 原因的继续同样转发.
        assertNull(DapResumeOrder<String>().continued(2, C.CONTINUE_REASON_REQUEST))
    }

    @Test
    fun aFailedCallExpectsNoEvent() {
        val order = DapResumeOrder<String>()
        val call = order.begin(threadId = 2, pauseSerial = 1, fromClient = true)
        assertFalse(order.answered(call, ok = false))
        assertEquals(0, order.expectedEvents)
        assertEquals(0, order.awaitingAnswers)
        // A later continue of the phone or of the host goes to the client. zh-CN: 之后手机或宿主的继续照常发给客户端.
        assertNull(order.continued(2, C.CONTINUE_REASON_REQUEST))
        assertFalse(order.answered(call, ok = true))
    }

    @Test
    fun aPhoneCallIsToldOnceByTheEventOrAtTheAnswer() {
        val order = DapResumeOrder<String>()
        val first = order.begin(threadId = 5, pauseSerial = 3, fromClient = false)
        val event = present(order.continued(5, C.CONTINUE_REASON_REQUEST))
        assertFalse("the event tells the client", order.swallows(event))
        assertFalse("nothing more at the answer", order.answered(first, ok = true))

        val second = order.begin(threadId = 5, pauseSerial = 4, fromClient = false)
        assertTrue("the answer tells the client", order.answered(second, ok = true))
        val late = present(order.continued(5, C.CONTINUE_REASON_REQUEST))
        assertTrue("the late event is dropped", order.swallows(late))
        assertEquals(0, order.expectedEvents)

        val failed = order.begin(threadId = 5, pauseSerial = 5, fromClient = false)
        assertFalse(order.answered(failed, ok = false))
    }

    @Test
    fun aStopWaitsForTheAnswerAndKeepsWhatFollowsInOrder() {
        val order = DapResumeOrder<String>()
        assertFalse("nothing waits without a call", order.hold("stopped-0", isStop = true, now = 0))
        val call = order.begin(threadId = 2, pauseSerial = 1, fromClient = true)
        assertFalse("output passes while nothing waits", order.hold("output-1", isStop = false, now = 1))
        assertTrue(order.hold("stopped-2", isStop = true, now = 2))
        assertTrue("events after a waiting one wait too", order.hold("output-3", isStop = false, now = 3))
        assertEquals(emptyList<String>(), order.release(now = 4))
        order.answered(call, ok = true)
        assertEquals(listOf("stopped-2", "output-3"), order.release(now = 5))
        assertEquals(0, order.heldCount)
        assertFalse(order.hold("output-6", isStop = false, now = 6))
    }

    @Test
    fun aStopWaitsAtMostTheHoldLimit() {
        val order = DapResumeOrder<String>(holdLimitMs = 1_000)
        order.begin(threadId = 2, pauseSerial = 1, fromClient = true)
        assertTrue(order.hold("stopped", isStop = true, now = 10_000))
        assertEquals(emptyList<String>(), order.release(now = 10_999))
        assertEquals(listOf("stopped"), order.release(now = 11_000))
        // The call still waits, so the next stop waits again. zh-CN: 调用仍在等应答, 下一次停下再次等待.
        assertTrue(order.hold("stopped-again", isStop = true, now = 11_001))
    }

    @Test
    fun forgottenCallsDoNotKeepStopsWaiting() {
        val order = DapResumeOrder<String>(maxCalls = 2)
        val oldest = order.begin(threadId = 1, pauseSerial = 0, fromClient = true)
        order.begin(threadId = 2, pauseSerial = 0, fromClient = true)
        order.begin(threadId = 3, pauseSerial = 0, fromClient = true)
        assertEquals(2, order.awaitingAnswers)
        assertFalse(order.answered(oldest, ok = true))
        assertEquals(2, order.awaitingAnswers)
        assertNull("a forgotten call matches nothing", order.continued(1, C.CONTINUE_REASON_REQUEST))
        order.clear()
        assertEquals(0, order.awaitingAnswers)
        assertFalse(order.hold("stopped", isStop = true, now = 0))
    }

    @Test
    fun anExitedThreadExpectsNoEvent() {
        val order = DapResumeOrder<String>()
        val call = order.begin(threadId = 4, pauseSerial = 0, fromClient = true)
        order.answered(call, ok = true)
        order.threadExited(4)
        assertEquals(0, order.expectedEvents)
    }

    /**
     * Every order in which the host's answer (a), its `Continued` (c) and the next `Stopped` (s) can arrive, for
     * continue / next / stepIn / stepOut of the client and the phone's continue: the client sees the response first,
     * then the stop, and no `continued` for its own calls; the phone's continue reaches it once, before the stop.
     * zh-CN: 宿主的应答 (a), 它的 `Continued` (c) 与下一次 `Stopped` (s) 所有可能的到达顺序, 覆盖客户端的 continue / next / stepIn / stepOut
     * 与手机的继续: 客户端先看到应答再看到停下, 自己的调用没有 `continued`; 手机的继续恰好送达一次, 且在停下之前.
     */
    @Test
    fun everyArrivalOrderGivesTheResponseBeforeTheStopAndNoContinuedOfTheClient() {
        val orders = listOf("acs", "asc", "cas", "csa", "sac", "sca")
        for (fromClient in listOf(true, false)) {
            for (arrival in orders) {
                val client = Client()
                client.stop(threadId = 2)
                val call = client.begin(threadId = 2, fromClient)
                client.clear()
                for (step in arrival) when (step) {
                    'a' -> client.answer(call, ok = true)
                    'c' -> client.hostEvent("continued", threadId = 2)
                    's' -> client.hostEvent("stopped", threadId = 2)
                }
                val expected = if (fromClient) listOf("response", "stopped 2") else listOf("continued 2", "stopped 2")
                assertEquals("fromClient=$fromClient arrival=$arrival", expected, client.seen)
                assertEquals("the new stop keeps its notice ($arrival)", setOf(2), client.pauses.keys)
            }
        }
    }

    /**
     * 200 random rounds on two threads with output, UI thread timeouts and phone continues in between: no `continued` of
     * a client call, every other continue arrives, no `continued` after a stop of its thread until the next call, and
     * every response comes before the stop of its round.
     * zh-CN: 两个线程上随机 200 轮, 中间夹着输出, UI 线程超时与手机继续: 客户端调用没有 `continued`, 其他继续都送达, 线程停下后到下一次调用之前
     * 没有该线程的 `continued`, 每轮的应答都在该轮的停下之前.
     */
    @Test
    fun randomRoundsKeepTheOrder() {
        val random = Random(232)
        val client = Client()
        var otherContinues = 0
        client.stop(1)
        client.stop(2)
        repeat(200) { round ->
            val thread = 1 + random.nextInt(2)
            client.clear()
            val fromClient = random.nextInt(5) != 0
            val call = client.begin(thread, fromClient)
            val steps = mutableListOf('a', 'c', 's').apply { shuffle(random) }
            if (random.nextBoolean()) steps.add(random.nextInt(steps.size + 1), 'o')
            for (step in steps) when (step) {
                'a' -> client.answer(call, ok = true)
                'c' -> client.hostEvent("continued", thread)
                's' -> client.hostEvent("stopped", thread)
                'o' -> client.hostEvent("output", thread)
            }
            if (!fromClient) otherContinues++
            if (random.nextInt(4) == 0) {
                // The UI thread timeout of the other thread: forwarded at once. zh-CN: 另一个线程的 UI 超时: 立即转发.
                val other = 3 - thread
                client.hostEvent("continued", other, C.CONTINUE_REASON_UI_THREAD_TIMEOUT)
                client.hostEvent("stopped", other)
                otherContinues++
            }
            val seen = client.seen
            val continuedOfThread = seen.count { it == "continued $thread" }
            assertEquals("round $round: $seen", if (fromClient) 0 else 1, continuedOfThread)
            val stopAt = seen.indexOf("stopped $thread")
            assertTrue("round $round: $seen", stopAt >= 0)
            if (fromClient) assertTrue("round $round: $seen", seen.indexOf("response") in 0 until stopAt)
            assertTrue("round $round: $seen", seen.drop(stopAt).none { it == "continued $thread" })
        }
        assertEquals(otherContinues, client.allSeen.count { it.startsWith("continued") })
        assertEquals(0, client.order.awaitingAnswers)
        assertEquals(0, client.order.heldCount)
        assertEquals(0, client.order.expectedEvents)
    }

    private fun <T : Any> present(value: T?): T {
        assertNotNull(value)
        return value!!
    }

    /**
     * The glue of [DapSession] around [DapResumeOrder]: what reaches the client, and the pause notices with their serials.
     * zh-CN: [DapSession] 围绕 [DapResumeOrder] 的接入逻辑: 发给客户端的内容, 以及带序号的暂停通知.
     */
    private class Client {
        val order = DapResumeOrder<Pair<String, Pair<Int, String>>>()
        val seen = ArrayList<String>()
        val allSeen = ArrayList<String>()
        val pauses = LinkedHashMap<Int, Long>()
        private var serial = 0L
        private var now = 0L

        fun clear() = seen.clear()

        fun stop(threadId: Int) {
            pauses[threadId] = ++serial
        }

        fun begin(threadId: Int, fromClient: Boolean) = order.begin(threadId, serial, fromClient)

        fun answer(call: DapResumeOrder.Call, ok: Boolean) {
            val tell = order.answered(call, ok)
            if (call.fromClient) send(if (ok) "response" else "error") else if (tell) send("continued ${call.threadId}")
            if (ok) resume(call.threadId, call.pauseSerial)
            for (event in order.release(++now)) dispatch(event)
        }

        fun hostEvent(type: String, threadId: Int, reason: String = C.CONTINUE_REASON_REQUEST) {
            val event = type to (threadId to reason)
            if (!order.hold(event, type == "stopped", ++now)) dispatch(event)
        }

        private fun dispatch(event: Pair<String, Pair<Int, String>>) {
            val (type, detail) = event
            val (threadId, reason) = detail
            when (type) {
                "stopped" -> {
                    send("stopped $threadId")
                    stop(threadId)
                }
                "continued" -> {
                    val call = order.continued(threadId, reason)
                    if (call == null || !order.swallows(call)) send("continued $threadId")
                    resume(threadId, call?.pauseSerial)
                }
                else -> send("$type $threadId")
            }
        }

        private fun resume(threadId: Int, upToSerial: Long?) {
            val pause = pauses[threadId] ?: return
            if (upToSerial == null || pause <= upToSerial) pauses.remove(threadId)
        }

        private fun send(text: String) {
            seen += text
            allSeen += text
        }
    }

}
