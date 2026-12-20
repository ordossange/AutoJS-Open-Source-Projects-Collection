package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DapEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.TunnelDelivery
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.TunnelFrame
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.TunnelPeer
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.put
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import java.io.Closeable
import java.io.IOException
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.net.SocketTimeoutException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * A minimal DAP client for the instrumented tests over a real socket or a development connection tunnel
 * ([TestTunnel]): numbered requests, raw bytes (sockets only), and reads that keep the events seen while waiting for
 * a response.
 * zh-CN: 仪器测试用的最小 DAP 客户端, 走真实套接字或开发连接隧道 ([TestTunnel]): 编号请求, 原始字节 (仅套接字), 以及在等待应答时保留途中
 * 收到的事件的读取.
 */
internal class TestDapClient(val transport: TestTransport) : Closeable {

    constructor(port: Int, readTimeoutMs: Int = 5_000, address: InetAddress = LOOPBACK) : this(SocketTransport(port, readTimeoutMs, address))

    val socket: Socket get() = (transport as SocketTransport).socket

    private var nextSeq = 1L

    val events = mutableListOf<JsonObject>()

    /** Reverse requests of the adapter (roadmap P3.8: `startDebugging`). zh-CN: 适配器的反向请求 (路线图 P3.8: `startDebugging`). */
    val reverseRequests = mutableListOf<JsonObject>()

    /** Responses read while waiting for an event. zh-CN: 等待事件时读到的应答. */
    private val early = HashMap<Long, JsonObject>()

    /** Events before this index were returned by [awaitEvent]. zh-CN: 此下标之前的事件已由 [awaitEvent] 返回. */
    private var eventCursor = 0

    fun request(command: String, arguments: JsonObject? = null): Long {
        val seq = nextSeq++
        val message = buildJsonObject {
            put("seq", seq)
            put("type", "request")
            put("command", command)
            arguments?.let { put("arguments", it) }
        }
        transport.writeText(DapJson.encodeToString(JsonObject.serializer(), message))
        return seq
    }

    fun raw(bytes: ByteArray) = transport.raw(bytes)

    /** One whole message body as text (any JSON). zh-CN: 一条完整的消息体文本 (任意 JSON). */
    fun rawText(text: String) = transport.writeText(text)

    /**
     * The next message, or null at the end of the stream (a reset counts as the end).
     * zh-CN: 下一条消息; 流结束时返回 null (连接被重置也算结束).
     */
    fun next(): JsonObject? {
        val body = transport.readText() ?: return null
        return DapJson.parseToJsonElement(body).jsonObject
    }

    fun response(requestSeq: Long): JsonObject {
        early.remove(requestSeq)?.let { return it }
        while (true) {
            val message = next() ?: throw AssertionError("the stream ended before the response to $requestSeq")
            when (message.string("type")) {
                "event" -> events += message
                "request" -> reverseRequests += message
                "response" -> {
                    assertEquals("response to the wrong request", requestSeq, message.long("request_seq"))
                    return message
                }
                else -> fail("unexpected message type ${message.string("type")}")
            }
        }
    }

    fun call(command: String, arguments: JsonObject? = null): JsonObject = response(request(command, arguments))

    fun initialize(supportsVariableType: Boolean = false, supportsStartDebuggingRequest: Boolean = false): JsonObject = call(
        "initialize",
        buildJsonObject {
            put("clientID", "probe-test")
            put("clientName", "3-Probe instrumented test")
            put("adapterID", "autojs6")
            put("linesStartAt1", true)
            put("columnsStartAt1", true)
            if (supportsVariableType) put("supportsVariableType", true)
            if (supportsStartDebuggingRequest) put("supportsStartDebuggingRequest", true)
        },
    )

    /**
     * The next reverse request named [command] not returned yet, reading for at most [timeoutMs]; throws when none
     * arrives.
     * zh-CN: 尚未返回过的下一个名为 [command] 的反向请求, 最多读取 [timeoutMs]; 没有等到时抛出异常.
     */
    fun awaitReverseRequest(command: String, timeoutMs: Long = 5_000L): JsonObject {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (true) {
            if (reverseCursor < reverseRequests.size) {
                val request = reverseRequests[reverseCursor++]
                if (request.string("command") == command) return request
                continue
            }
            if (System.currentTimeMillis() > deadline) throw AssertionError("no $command request within $timeoutMs ms; saw ${eventNames()}")
            readOne(command)
        }
    }

    private var reverseCursor = 0

    /** Answers a reverse request. zh-CN: 应答一个反向请求. */
    fun answer(request: JsonObject, success: Boolean, message: String? = null) {
        val response = buildJsonObject {
            put("seq", nextSeq++)
            put("type", "response")
            put("request_seq", request.long("seq") ?: -1L)
            put("success", success)
            put("command", request.string("command").orEmpty())
            message?.let { put("message", it) }
        }
        transport.writeText(DapJson.encodeToString(JsonObject.serializer(), response))
    }

    /**
     * The next event named [name] that [awaitEvent] has not returned yet and that [accept] takes, reading for at most
     * [timeoutMs]; events it passes stay in [events]. Throws when none arrives.
     * zh-CN: [awaitEvent] 尚未返回过, 名为 [name] 且被 [accept] 接受的下一个事件, 最多读取 [timeoutMs]; 途经的事件保留在 [events] 中.
     * 没有等到时抛出异常.
     */
    fun awaitEvent(name: String, timeoutMs: Long = 5_000L, accept: (JsonObject) -> Boolean = { true }): JsonObject {
        val deadline = System.currentTimeMillis() + timeoutMs
        var index = eventCursor
        while (true) {
            while (index < events.size) {
                val event = events[index++]
                if (event.string("event") == name && accept(event)) {
                    eventCursor = index
                    return event
                }
            }
            if (System.currentTimeMillis() > deadline) throw AssertionError("no $name event within $timeoutMs ms; saw ${eventNames()}")
            readOne(name)
        }
    }

    /**
     * The first event named [name] that [accept] takes among every event read so far or within [timeoutMs]; unlike
     * [awaitEvent] it ignores the order of events and leaves the cursor alone. Throws when none arrives.
     * zh-CN: 在已读到或 [timeoutMs] 内读到的全部事件中, 第一个名为 [name] 且被 [accept] 接受的事件; 与 [awaitEvent] 不同, 它不看事件顺序,
     * 也不移动游标. 没有等到时抛出异常.
     */
    fun findEvent(name: String, timeoutMs: Long = 5_000L, accept: (JsonObject) -> Boolean = { true }): JsonObject {
        val deadline = System.currentTimeMillis() + timeoutMs
        var index = 0
        while (true) {
            while (index < events.size) {
                val event = events[index++]
                if (event.string("event") == name && accept(event)) return event
            }
            if (System.currentTimeMillis() > deadline) throw AssertionError("no $name event within $timeoutMs ms; saw ${eventNames()}")
            readOne(name)
        }
    }

    /**
     * Reads one message while waiting for a [name] event: events are kept, responses wait in [early].
     * zh-CN: 等待 [name] 事件时读取一条消息: 事件保留, 应答存入 [early].
     */
    private fun readOne(name: String) {
        val message = try {
            next()
        } catch (_: SocketTimeoutException) {
            return
        } ?: throw AssertionError("the stream ended while waiting for a $name event; saw ${eventNames()}")
        when (message.string("type")) {
            "event" -> events += message
            "request" -> reverseRequests += message
            "response" -> message.long("request_seq")?.let { early[it] = message }
        }
    }

    /** Marks every event read so far as seen by [awaitEvent]. zh-CN: 把目前读到的全部事件标为 [awaitEvent] 已看过. */
    fun skipEvents() {
        eventCursor = events.size
    }

    /**
     * Reads until the stream ends and keeps the events; false when the server kept the connection open.
     * zh-CN: 一直读到流结束并保留事件; 服务端一直不关闭连接时返回 false.
     */
    fun awaitEnd(): Boolean {
        while (true) {
            val message = try {
                next()
            } catch (_: SocketTimeoutException) {
                return false
            } ?: return true
            if (message.string("type") == "event") events += message
        }
    }

    fun eventNames(): List<String?> = events.map { it.string("event") }

    fun outputTexts(): List<String> = events.filter { it.string("event") == "output" }.mapNotNull { it.obj("body")?.string("output") }

    override fun close() {
        runCatching { transport.close() }
    }

    companion object {

        val LOOPBACK: InetAddress = InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1))

        fun errorCode(response: JsonObject): String? =
            if (response.boolean("success") == false) response.string("message") else null

    }

}

/**
 * Where a [TestDapClient] writes and reads whole DAP messages.
 * zh-CN: [TestDapClient] 写入与读取完整 DAP 消息的地方.
 */
internal interface TestTransport : Closeable {

    fun writeText(text: String)

    fun raw(bytes: ByteArray)

    /**
     * The next message body, null at the end; throws [SocketTimeoutException] when nothing arrives in time.
     * zh-CN: 下一条消息体, 结束时返回 null; 没有及时收到内容时抛出 [SocketTimeoutException].
     */
    fun readText(): String?

}

internal class SocketTransport(port: Int, readTimeoutMs: Int, address: InetAddress = TestDapClient.LOOPBACK) : TestTransport {

    val socket: Socket = Socket().apply {
        connect(InetSocketAddress(address, port), 2_000)
        soTimeout = readTimeoutMs
        tcpNoDelay = true
    }

    private val frames = DapFrameReader(socket.getInputStream())

    override fun writeText(text: String) = raw(DapWire.encode(text.toByteArray(Charsets.UTF_8)))

    override fun raw(bytes: ByteArray) {
        socket.getOutputStream().apply {
            write(bytes)
            flush()
        }
    }

    /** A reset counts as the end. zh-CN: 连接被重置也算结束. */
    override fun readText(): String? {
        val body = try {
            frames.read()
        } catch (error: SocketTimeoutException) {
            throw error
        } catch (_: IOException) {
            null
        } ?: return null
        return body.toString(Charsets.UTF_8)
    }

    override fun close() {
        socket.close()
    }

}

/**
 * The host side of one development connection tunnel (roadmap P3.6) for the instrumented tests: it sends `open`,
 * `message` (split into parts of [partBytes]) and `close` frames to the [endpoint] as the host's lifecycle thread
 * would, receives the plugin's frames as the [TunnelPeer], reassembles their parts and records every frame. [busy]
 * makes the next deliveries report a full binder buffer, [alive] = false a host session that is gone.
 * zh-CN: 仪器测试用的一条开发连接隧道的宿主端 (路线图 P3.6): 像宿主的生命周期线程那样把 `open`, `message` (按 [partBytes] 切片) 与
 * `close` 帧交给 [endpoint], 作为 [TunnelPeer] 接收插件的帧, 重组分片并记录每一帧. [busy] 让接下来的若干次交付报告 binder 缓冲区已满,
 * [alive] = false 表示宿主会话已不在.
 */
internal class TestTunnel(
    private val endpoint: DapEndpoint,
    val tunnelId: Long,
    private val readTimeoutMs: Int = 5_000,
    private val partBytes: Int = DapTunnelParts.PART_BYTES,
) : TestTransport, TunnelPeer {

    @Volatile
    var alive = true

    val busy = AtomicInteger()

    /** Every frame the plugin delivered, in order. zh-CN: 插件交付的每一帧, 按顺序. */
    val frames = LinkedBlockingQueue<Bundle>()

    /** UTF-8 sizes of the plugin's `message` parts. zh-CN: 插件 `message` 分片的 UTF-8 大小. */
    val partSizes = CopyOnWriteArrayList<Long>()

    @Volatile
    var closeFrame: Bundle? = null
        private set

    private val messages = LinkedBlockingQueue<Any>()

    private val pending = StringBuilder()

    override val isAlive: Boolean get() = alive

    override fun postTunnelFrame(frame: Bundle): TunnelDelivery {
        if (!alive) return TunnelDelivery.GONE
        if (busy.getAndUpdate { if (it > 0) it - 1 else 0 } > 0) return TunnelDelivery.BUSY
        frames += frame
        assertEquals("a frame of another tunnel", tunnelId, frame.getLong(DebugAdapterContract.KEY_TUNNEL_ID, -1L))
        when (frame.getString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND)) {
            DebugAdapterContract.TUNNEL_FRAME_MESSAGE -> synchronized(pending) {
                val payload = frame.getString(DebugAdapterContract.KEY_TUNNEL_PAYLOAD).orEmpty()
                partSizes += DapTunnelParts.utf8Length(payload)
                pending.append(payload)
                if (!frame.getBoolean(DebugAdapterContract.KEY_TUNNEL_MORE, false)) {
                    messages += pending.toString()
                    pending.setLength(0)
                }
            }
            DebugAdapterContract.TUNNEL_FRAME_CLOSE -> {
                closeFrame = frame
                messages += END
            }
        }
        return TunnelDelivery.DELIVERED
    }

    /** [peerAddress] is the `tunnelPeerAddress` of a host with Q137 A. zh-CN: [peerAddress] 是带 Q137 A 的宿主发来的 `tunnelPeerAddress`. */
    fun open(clientName: String? = "3-Probe tunnel test", peerAddress: String? = null): TestTunnel {
        endpoint.onTunnelFrame(TunnelFrame(tunnelId, DebugAdapterContract.TUNNEL_FRAME_OPEN, clientName = clientName, peerAddress = peerAddress), this)
        return this
    }

    fun part(payload: String, more: Boolean) {
        endpoint.onTunnelFrame(TunnelFrame(tunnelId, DebugAdapterContract.TUNNEL_FRAME_MESSAGE, payload = payload, more = more), this)
    }

    override fun writeText(text: String) {
        val parts = DapTunnelParts.split(text, partBytes)
        parts.forEachIndexed { index, part -> part(part.text, index < parts.lastIndex) }
    }

    override fun raw(bytes: ByteArray) = throw UnsupportedOperationException("a tunnel carries whole messages")

    override fun readText(): String? {
        val item = messages.poll(readTimeoutMs.toLong(), TimeUnit.MILLISECONDS)
            ?: throw SocketTimeoutException("no tunnel frame within $readTimeoutMs ms")
        if (item === END) {
            messages.offer(END)
            return null
        }
        return item as String
    }

    /** The host closes the tunnel (the client disconnected). zh-CN: 宿主关闭隧道 (客户端已断开). */
    fun hostClose() {
        endpoint.onTunnelFrame(TunnelFrame(tunnelId, DebugAdapterContract.TUNNEL_FRAME_CLOSE), this)
    }

    override fun close() {
        if (closeFrame == null && alive) hostClose()
    }

    private companion object {

        val END = Any()

    }

}
