package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DapEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.EndpointListener
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.HostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import java.net.Inet4Address
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.CopyOnWriteArrayList

/**
 * The DAP transport of roadmap P3.2 over real sockets with a local broker: `initialize` and trimmed capabilities, the
 * session states, malformed and oversized frames that end only their own connection, the session limit (T23 and the
 * broker's), the handshake timeout, a client that stops reading, host loss and return, and closing the endpoint; and
 * the development connection tunnels of roadmap P3.6 on the same sessions (parts, the shared limit, host close,
 * unknown and reused tunnel ids, a busy or stalled host, a gone host session, host loss). Limits and timeouts are
 * shrunk so every case runs in seconds.
 * zh-CN: 路线图 P3.2 的 DAP 传输 (真实套接字, 本地代理): `initialize` 与裁剪后的能力, 会话状态, 只结束自身连接的畸形帧与超长帧, 会话上限
 * (T23 与代理声明的上限), 握手超时, 不再读取的客户端, 宿主丢失与恢复, 以及关闭端点; 还有路线图 P3.6 在同一会话实现上的开发连接隧道
 * (分片, 共用上限, 宿主关闭, 未知与重复的隧道 id, 繁忙或停滞的宿主, 已不在的宿主会话, 宿主丢失). 上限与超时被调小, 每个用例几秒内完成.
 */
@RunWith(AndroidJUnit4::class)
class DapServerEndpointTest {

    private val counts = CopyOnWriteArrayList<Int>()

    private val listener = object : EndpointListener {
        override fun onSessionCountChanged(count: Int) {
            counts += count
        }

        override fun onAdapterEvent(event: Bundle) = Unit
    }

    private val clients = mutableListOf<TestDapClient>()

    private var endpoint: DapEndpoint? = null

    @After
    fun tearDown() {
        clients.forEach(TestDapClient::close)
        endpoint?.close()
    }

    private fun open(
        limits: DapServerLimits = TEST_LIMITS,
        host: HostBroker? = broker(),
        support: AdapterSupport = AdapterSupport.CURRENT,
    ): DapEndpoint = DapServerEndpoint.factory(limits, support).open(ServerConfig(dapPort = freePort(), relayPort = freePort()), host, listener)
        .also { endpoint = it }

    private fun connect(target: DapEndpoint, readTimeoutMs: Int = 5_000) =
        TestDapClient(target.dapPort, readTimeoutMs).also { clients += it }

    /**
     * The count notification follows the removal of the session, so it may arrive just after [awaitCount] returned.
     * zh-CN: 计数通知在移除会话之后发出, 可能在 [awaitCount] 返回之后才到达.
     */
    private fun awaitCounts(expected: List<Int>) {
        val deadline = System.currentTimeMillis() + 5_000
        while (counts.toList() != expected && System.currentTimeMillis() < deadline) Thread.sleep(20)
        assertEquals(expected, counts.toList())
    }

    private fun awaitCount(target: DapEndpoint, expected: Int) {
        val deadline = System.currentTimeMillis() + 5_000
        while (target.activeSessionCount != expected) {
            if (System.currentTimeMillis() > deadline) {
                throw AssertionError("expected $expected sessions, found ${target.activeSessionCount}")
            }
            Thread.sleep(20)
        }
    }

    @Test
    fun initializeAnswersTrimmedCapabilitiesAndDisconnectEndsTheSession() {
        // The transport build of roadmap P3.2; `DapRequestMappingTest` covers the request mapping of P3.3.
        // zh-CN: 路线图 P3.2 的传输构建; P3.3 的请求映射由 `DapRequestMappingTest` 覆盖.
        val server = open(support = AdapterSupport.TRANSPORT_ONLY)
        val client = connect(server)
        val early = client.call("launch")
        assertEquals(DapError.CODE_NOT_INITIALIZED, TestDapClient.errorCode(early))

        val initialized = client.initialize()
        assertEquals(true, initialized.boolean("success"))
        val capabilities = initialized.obj("body")!!
        assertTrue("the transport build offers no filter", (capabilities["exceptionBreakpointFilters"] as JsonArray).isEmpty())
        assertNull(capabilities["supportsConfigurationDoneRequest"])
        assertNull(capabilities["supportTerminateDebuggee"])
        assertEquals(1, server.activeSessionCount)

        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(client.initialize()))
        assertEquals(DapError.CODE_NOT_SUPPORTED_YET, TestDapClient.errorCode(client.call("launch")))
        assertEquals(DapError.CODE_UNSUPPORTED_REQUEST, TestDapClient.errorCode(client.call("goto")))
        assertEquals(DapError.CODE_NOT_SUPPORTED_YET, TestDapClient.errorCode(client.call("threads")))

        val disconnected = client.call("disconnect")
        assertEquals(true, disconnected.boolean("success"))
        assertTrue("disconnect closes the connection", client.awaitEnd())
        awaitCount(server, 0)
        awaitCounts(listOf(1, 0))
    }

    @Test
    fun invalidRequestsAreAnsweredAndTheSessionStays() {
        val server = open()
        val client = connect(server)
        client.initialize()
        client.raw(DapWire.encode("{\"seq\":40,\"type\":\"request\",\"command\":\"next\",\"arguments\":[]}".toByteArray()))
        val answer = client.response(40)
        assertEquals(DapError.CODE_INVALID_REQUEST, TestDapClient.errorCode(answer))
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(client.initialize()))
        assertEquals(1, server.activeSessionCount)
    }

    @Test
    fun malformedFramesEndOnlyTheirOwnConnection() {
        val server = open()
        val healthy = connect(server)
        healthy.initialize()

        val malformed = connect(server)
        malformed.initialize()
        malformed.raw("Content-Length: 12\n\n{}".toByteArray(Charsets.US_ASCII))
        assertTrue(malformed.awaitEnd())
        assertTrue(malformed.outputTexts().any { it.contains("DAP base protocol") })
        assertTrue("an initialized session also gets terminated", "terminated" in malformed.eventNames())

        val notJson = connect(server)
        notJson.raw(DapWire.encode("hello".toByteArray()))
        assertTrue(notJson.awaitEnd())
        assertTrue(notJson.outputTexts().any { it.contains("not DAP") })

        awaitCount(server, 1)
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(healthy.initialize()))
    }

    @Test
    fun oversizedMessagesAreRefusedAndTheLimitItselfIsAccepted() {
        val limits = TEST_LIMITS.copy(maxMessageBytes = 64 * 1024)
        val server = open(limits)
        val healthy = connect(server)
        healthy.initialize()

        // A request of exactly the limit is accepted. zh-CN: 恰好等于上限的请求被接受.
        val prefix = "{\"seq\":1,\"type\":\"request\",\"command\":\"initialize\",\"arguments\":{\"clientID\":\"x\",\"pad\":\""
        val suffix = "\"}}"
        val pad = "p".repeat(limits.maxMessageBytes - prefix.length - suffix.length)
        val exact = connect(server)
        exact.raw(DapWire.encode("$prefix$pad$suffix".toByteArray(Charsets.US_ASCII)))
        assertEquals(true, exact.response(1).boolean("success"))

        val oversized = connect(server)
        oversized.raw("Content-Length: ${limits.maxMessageBytes + 1}\r\n\r\n".toByteArray(Charsets.US_ASCII))
        assertTrue(oversized.awaitEnd())
        assertTrue(oversized.outputTexts().any { it.contains("exceeds the limit of ${limits.maxMessageBytes} bytes") })

        awaitCount(server, 2)
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(healthy.initialize()))
    }

    @Test
    fun theSessionLimitRefusesExtraConnectionsUntilASlotFrees() {
        val server = open(TEST_LIMITS.copy(maxSessions = 2))
        val first = connect(server).apply { initialize() }
        connect(server).apply { initialize() }
        awaitCount(server, 2)

        val refused = connect(server)
        assertEquals(DapError.CODE_TOO_MANY_SESSIONS, TestDapClient.errorCode(refused.initialize()))
        assertTrue(refused.awaitEnd())
        assertEquals(2, server.activeSessionCount)

        first.call("disconnect")
        assertTrue(first.awaitEnd())
        awaitCount(server, 1)
        assertEquals(true, connect(server).initialize().boolean("success"))
        awaitCount(server, 2)
    }

    @Test
    fun theBrokerLimitAppliesWhenItIsLower() {
        val server = open(host = broker(maxSessions = 1)) as DapServerEndpoint
        assertEquals(1, server.sessionLimit)
        connect(server).initialize()
        val refused = connect(server)
        assertEquals(DapError.CODE_TOO_MANY_SESSIONS, TestDapClient.errorCode(refused.initialize()))
        assertEquals(DebugAdapterContract.MAX_SESSIONS, DapServerLimits().maxSessions)
        assertEquals(4, DapServerLimits().maxSessions)
    }

    @Test
    fun aClientWithoutInitializeIsClosedAfterTheHandshakeTimeout() {
        val server = open(TEST_LIMITS.copy(handshakeTimeoutMs = 500))
        val silent = connect(server)
        assertTrue(silent.awaitEnd())
        assertTrue(silent.outputTexts().any { it.contains("no initialize request") })
        awaitCount(server, 0)
    }

    @Test
    fun aClientThatStopsReadingIsCutOffWithoutHurtingOthers() {
        val server = open(TEST_LIMITS.copy(outboundBacklogBytes = 64L * 1024, writeStallTimeoutMs = 1_000))
        val healthy = connect(server).apply { initialize() }
        val stuck = connect(server).apply { initialize() }
        stuck.socket.receiveBufferSize = 4 * 1024
        val request = DapWire.encode("{\"seq\":9,\"type\":\"request\",\"command\":\"threads\"}".toByteArray())
        val burst = ByteArray(request.size * 1_000).also { all -> repeat(1_000) { request.copyInto(all, it * request.size) } }
        var cut = false
        for (round in 0 until 400) {
            try {
                stuck.raw(burst)
            } catch (_: IOException) {
                cut = true
                break
            }
            if (server.activeSessionCount == 1) {
                cut = true
                break
            }
        }
        assertTrue("the stuck client was cut off", cut)
        awaitCount(server, 1)
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(healthy.initialize()))
    }

    @Test
    fun hostLossTerminatesSessionsAndANewBrokerServesNewOnes() {
        val server = open()
        val running = connect(server).apply { initialize() }
        val waiting = connect(server)
        awaitCount(server, 2)

        server.detachHost(DebugAdapterContract.REASON_HOST_DIED)
        val probe = running.request("threads")
        assertEquals(DapError.CODE_SESSION_ENDING, TestDapClient.errorCode(running.response(probe)))
        assertTrue(running.eventNames().containsAll(listOf("output", "terminated")))
        assertTrue(running.outputTexts().any { it.contains("AutoJs6 has exited") })
        assertEquals(true, running.call("disconnect").boolean("success"))
        assertTrue(running.awaitEnd())

        assertEquals(DapError.CODE_HOST_UNAVAILABLE, TestDapClient.errorCode(waiting.initialize()))
        assertTrue(waiting.awaitEnd())
        awaitCount(server, 0)

        val pending = connect(server)
        awaitCount(server, 1)
        server.attachHost(broker())
        assertEquals("a waiting connection uses the new broker", true, pending.initialize().boolean("success"))
        assertEquals(true, connect(server).initialize().boolean("success"))
    }

    @Test
    fun anEndingSessionIsClosedAfterTheGracePeriod() {
        val server = open(TEST_LIMITS.copy(terminateGraceMs = 500))
        val client = connect(server).apply { initialize() }
        server.detachHost(DebugAdapterContract.REASON_HOST_DIED)
        assertTrue(client.awaitEnd())
        assertTrue("terminated" in client.eventNames())
        awaitCount(server, 0)
    }

    @Test
    fun closingTheEndpointEndsSessionsAndFreesThePort() {
        val server = open()
        val port = server.dapPort
        val client = connect(server).apply { initialize() }
        server.close()
        endpoint = null
        assertTrue(client.awaitEnd())
        assertTrue(client.outputTexts().any { it.contains("listener is stopping") })
        assertTrue("terminated" in client.eventNames())
        assertTrue("the port is free", closesWithin(port))
        ServerSocket().use {
            it.reuseAddress = true
            it.bind(InetSocketAddress(TestDapClient.LOOPBACK, port))
        }
    }

    @Test
    fun theListenerIsNotReachableThroughOtherAddresses() {
        val server = open()
        assertTrue(canConnect(server.dapPort))
        val others = NetworkInterface.getNetworkInterfaces().toList()
            .flatMap { it.inetAddresses.toList() }
            .filter { it is Inet4Address && !it.isLoopbackAddress }
        assumeTrue("the device has no non-loopback IPv4 address", others.isNotEmpty())
        for (address in others) {
            assertFalse("reachable through $address", canConnect(server.dapPort, address))
        }
    }

    // Development connection tunnels (roadmap P3.6). zh-CN: 开发连接隧道 (路线图 P3.6).

    private fun tunnel(target: DapEndpoint, id: Long, partBytes: Int = DapTunnelParts.PART_BYTES): TestTunnel =
        TestTunnel(target, id, partBytes = partBytes)

    private fun tunnelClient(link: TestTunnel) = TestDapClient(link).also { clients += it }

    private fun TestTunnel.awaitNoClose() {
        Thread.sleep(300)
        assertNull("no close frame", closeFrame)
    }

    @Test
    fun aTunnelCarriesTheSameSessionAsASocket() {
        val server = open()
        val link = tunnel(server, 7L).open()
        awaitCount(server, 1)
        val client = tunnelClient(link)
        assertEquals(DapError.CODE_NOT_INITIALIZED, TestDapClient.errorCode(client.call("launch")))
        val initialized = client.initialize()
        assertEquals(true, initialized.boolean("success"))
        assertTrue(initialized.obj("body")!!.isNotEmpty())
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(client.initialize()))
        assertEquals(DapError.CODE_UNSUPPORTED_REQUEST, TestDapClient.errorCode(client.call("goto")))
        client.rawText("{\"seq\":40,\"type\":\"request\",\"command\":\"next\",\"arguments\":[]}")
        assertEquals(DapError.CODE_INVALID_REQUEST, TestDapClient.errorCode(client.response(40)))

        assertEquals(true, client.call("disconnect").boolean("success"))
        assertTrue("disconnect ends the tunnel with a close frame", client.awaitEnd())
        val close = link.closeFrame!!
        assertNull("a normal end carries no error", close.getString(DebugAdapterContract.KEY_ERROR_CODE))
        awaitCount(server, 0)
        awaitCounts(listOf(1, 0))
        assertEquals("exactly one close frame", 1, link.frames.count { it.getString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND) == DebugAdapterContract.TUNNEL_FRAME_CLOSE })
    }

    @Test
    fun tunnelPartsAreJoinedAndLongAnswersAreSplit() {
        val server = open()
        // Every request arrives in parts of 7 bytes, so parts also cut inside UTF-8 sequences of the text.
        // zh-CN: 每个请求都以 7 字节的分片到达, 分片也会落在文本的 UTF-8 序列中间.
        val link = tunnel(server, 8L, partBytes = 7).open()
        val client = tunnelClient(link)
        assertEquals(true, client.initialize().boolean("success"))

        // An unknown request is answered with its command: 30000 x "调试🐞" is 300000 UTF-8 bytes.
        // zh-CN: 未知请求的应答带回它的命令: 30000 个 "调试🐞" 是 300000 个 UTF-8 字节.
        val command = "调试🐞".repeat(30_000)
        link.partSizes.clear()
        val answer = client.call(command)
        assertEquals(DapError.CODE_UNSUPPORTED_REQUEST, TestDapClient.errorCode(answer))
        assertEquals("surrogate pairs survive the split", command, answer.string("command"))
        val sizes = link.partSizes.toList()
        assertTrue("the answer is split: $sizes", sizes.size >= 5)
        assertTrue("parts stay within 64 KiB: ${sizes.max()}", sizes.all { it <= DapTunnelParts.PART_BYTES })
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(client.initialize()))
    }

    @Test
    fun anOversizedTunnelMessageEndsOnlyItsTunnel() {
        val limits = TEST_LIMITS.copy(maxMessageBytes = 64 * 1024)
        val server = open(limits)
        val healthy = tunnelClient(tunnel(server, 1L).open()).apply { initialize() }
        val link = tunnel(server, 2L, partBytes = 16 * 1024).open()
        val oversized = tunnelClient(link)
        oversized.initialize()
        oversized.rawText("{\"seq\":3,\"type\":\"request\",\"command\":\"evaluate\",\"arguments\":{\"expression\":\"${"x".repeat(limits.maxMessageBytes)}\"}}")
        assertTrue(oversized.awaitEnd())
        assertTrue(oversized.outputTexts().any { it.contains("exceeds the limit of ${limits.maxMessageBytes} bytes") })
        assertTrue("terminated" in oversized.eventNames())
        awaitCount(server, 1)
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(healthy.initialize()))
    }

    @Test
    fun tunnelsShareTheSessionLimitWithSockets() {
        val server = open(TEST_LIMITS.copy(maxSessions = 1))
        val socket = connect(server).apply { initialize() }
        awaitCount(server, 1)

        val refused = tunnel(server, 3L).open()
        val close = refused.closeFrame
        assertEquals(DebugAdapterContract.DEBUG_ERROR_TOO_MANY_SESSIONS, close?.getString(DebugAdapterContract.KEY_ERROR_CODE))
        assertEquals(DapTexts.TOO_MANY_SESSIONS.text, close?.getString(DebugAdapterContract.KEY_ERROR_MESSAGE))
        assertEquals(1, server.activeSessionCount)

        socket.call("disconnect")
        assertTrue(socket.awaitEnd())
        awaitCount(server, 0)
        val admitted = tunnelClient(tunnel(server, 4L).open())
        assertEquals(true, admitted.initialize().boolean("success"))
        awaitCount(server, 1)
        assertEquals(DapError.CODE_TOO_MANY_SESSIONS, TestDapClient.errorCode(connect(server).initialize()))
    }

    @Test
    fun hostCloseAndUnknownTunnelsFollowTheProtocol() {
        val server = open()
        val stray = tunnel(server, 9L)
        stray.part("{}", more = false)
        assertEquals(DebugAdapterContract.ERROR_INTERNAL, stray.closeFrame?.getString(DebugAdapterContract.KEY_ERROR_CODE))
        assertEquals(DapTexts.TUNNEL_NOT_OPEN, stray.closeFrame?.getString(DebugAdapterContract.KEY_ERROR_MESSAGE))
        assertEquals(0, server.activeSessionCount)

        // The host closes: the session ends without an answer. zh-CN: 宿主关闭: 会话结束, 不回帧.
        val link = tunnel(server, 10L).open()
        tunnelClient(link).initialize()
        awaitCount(server, 1)
        link.hostClose()
        awaitCount(server, 0)
        link.awaitNoClose()

        // A reused id replaces the old tunnel silently; frames of the old peer are refused.
        // zh-CN: 重复的 id 静默取代旧隧道; 旧对端的帧被拒绝.
        val first = tunnel(server, 11L).open()
        tunnelClient(first).initialize()
        val second = tunnel(server, 11L).open()
        val replaced = tunnelClient(second)
        assertEquals(true, replaced.initialize().boolean("success"))
        awaitCount(server, 1)
        assertNull("the replaced tunnel gets no close frame", first.closeFrame)
        first.part("{}", more = false)
        assertEquals(DapTexts.TUNNEL_NOT_OPEN, first.closeFrame?.getString(DebugAdapterContract.KEY_ERROR_MESSAGE))
        assertEquals(DapError.CODE_ALREADY_INITIALIZED, TestDapClient.errorCode(replaced.initialize()))
    }

    @Test
    fun aBusyHostIsRetriedAndAStalledHostIsCutOff() {
        val server = open(TEST_LIMITS.copy(writeStallTimeoutMs = 1_000))
        val link = tunnel(server, 12L).open()
        val client = tunnelClient(link)
        link.busy.set(6)
        assertEquals("frames wait out a full buffer", true, client.initialize().boolean("success"))
        assertEquals(0, link.busy.get())

        // The host takes nothing more: the session sweep cuts the tunnel off after the stall timeout.
        // zh-CN: 宿主不再接收任何帧: 会话巡检在停滞超时后断开隧道.
        link.busy.set(Int.MAX_VALUE)
        client.request("goto")
        awaitCount(server, 0)
        link.awaitNoClose()
    }

    @Test
    fun tunnelsOfAGoneHostSessionAreDropped() {
        val server = open()
        val link = tunnel(server, 13L).open()
        tunnelClient(link).initialize()
        awaitCount(server, 1)
        link.alive = false
        awaitCount(server, 0)
        assertNull(link.closeFrame)
    }

    @Test
    fun hostLossEndsTunnelsWithTheReason() {
        val server = open()
        val link = tunnel(server, 14L).open()
        val client = tunnelClient(link)
        client.initialize()
        server.detachHost(DebugAdapterContract.REASON_HOST_DIED)
        assertTrue(client.awaitEnd())
        assertTrue(client.eventNames().containsAll(listOf("output", "terminated")))
        assertTrue(client.outputTexts().any { it.contains("AutoJs6 has exited") })
        assertEquals(DebugAdapterContract.REASON_HOST_DIED, link.closeFrame?.getString(DebugAdapterContract.KEY_ERROR_CODE))
        awaitCount(server, 0)

        // Without a broker a new tunnel is admitted and refused at initialize, like a socket.
        // zh-CN: 没有代理时新隧道照样接入, 在 initialize 时被拒, 与套接字一致.
        val waiting = tunnelClient(tunnel(server, 15L).open())
        assertEquals(DapError.CODE_HOST_UNAVAILABLE, TestDapClient.errorCode(waiting.initialize()))
        assertTrue(waiting.awaitEnd())
    }

    @Test
    fun closingTheEndpointEndsTunnels() {
        val server = open()
        val link = tunnel(server, 16L).open()
        val client = tunnelClient(link).apply { initialize() }
        server.close()
        endpoint = null
        assertTrue(client.awaitEnd())
        assertTrue(client.outputTexts().any { it.contains("listener is stopping") })
        assertTrue("terminated" in client.eventNames())
        assertTrue(link.closeFrame != null)
        val late = tunnel(server, 17L).open()
        assertEquals(DebugAdapterContract.ERROR_INTERNAL, late.closeFrame?.getString(DebugAdapterContract.KEY_ERROR_CODE))
    }

    private companion object {

        val TEST_LIMITS = DapServerLimits(
            handshakeTimeoutMs = 10_000,
            writeStallTimeoutMs = 10_000,
            terminateGraceMs = 5_000,
            rejectReadTimeoutMs = 2_000,
            sweepIntervalMs = 100,
            lingerMs = 500,
        )

        fun broker(maxSessions: Int? = null): HostBroker = HostBroker.connect(
            object : IDebugHostBroker.Stub() {
                override fun getBrokerInfo(): Bundle = Bundle().apply {
                    putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
                    putString(DebugAdapterContract.KEY_BROKER_ID, "dap-test")
                    putLong(DebugAdapterContract.KEY_BROKER_HOST_VERSION_CODE, 6641L)
                    putStringArray(DebugAdapterContract.KEY_BROKER_METHODS, arrayOf(DebugAdapterContract.METHOD_TARGET_DETACH))
                    putStringArray(
                        DebugAdapterContract.KEY_BROKER_EXCEPTION_FILTERS,
                        arrayOf(DebugAdapterContract.EXCEPTION_FILTER_ALL, DebugAdapterContract.EXCEPTION_FILTER_UNCAUGHT),
                    )
                    maxSessions?.let { putInt(DebugAdapterContract.KEY_BROKER_MAX_SESSIONS, it) }
                }

                override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) = Unit

                override fun subscribe(sink: IDebugHostEventSink?) = Unit

                override fun destroy(reason: Bundle?) = Unit
            },
        )

        fun freePort(): Int = ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { it.localPort }

        fun canConnect(port: Int, address: InetAddress = TestDapClient.LOOPBACK): Boolean = try {
            Socket().use { it.connect(InetSocketAddress(address, port), 500) }
            true
        } catch (_: IOException) {
            false
        }

        /**
         * The thread blocked in accept may hold the listening socket for a moment after close returned, so a slow
         * emulator can still take a connection then (CI API 33, Q243): poll until the port refuses, for up to [timeoutMs].
         * zh-CN: close 返回后, 阻塞在 accept 的线程可能还短暂持有监听套接字, 慢的模拟器上这时仍能连上 (CI API 33, Q243):
         * 限时轮询, 直到端口拒绝连接.
         */
        fun closesWithin(port: Int, timeoutMs: Long = 5_000): Boolean {
            val deadline = System.currentTimeMillis() + timeoutMs
            while (canConnect(port)) {
                if (System.currentTimeMillis() > deadline) return false
                Thread.sleep(50)
            }
            return true
        }

    }

}
