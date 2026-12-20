package io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport

import android.util.Base64
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapJson
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.long
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.string
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.security.MessageDigest
import java.util.Collections
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/**
 * A stand-in for the Inspector of a Node.js script started with `--inspect-brk` (roadmap P3.7 tests): HTTP `/json/list`
 * and `/json/version`, one WebSocket target, and the CDP messages a front end needs to reach the pause on the first
 * line. HTTP answers like Node.js does (runtime plugin 2.2.0, seen on a device): `HTTP/1.0 200` with a Content-Length and
 * the connection left open, whatever the request says about closing; anything but a GET of these two paths gets 400 and
 * the end of the connection. It ends like Node.js does: after `Debugger.resume` the script's contexts are destroyed, and
 * the process exits only once the front end disconnected. Without a front end within [waitForFrontendMs] it fails like the
 * runtime's wait (Q50, Q53). Debug builds only.
 * zh-CN: 以 `--inspect-brk` 启动的 Node.js 脚本 Inspector 的替身 (路线图 P3.7 测试): HTTP `/json/list` 与 `/json/version`, 一个 WebSocket
 * 目标, 以及前端到达首行暂停所需的 CDP 消息. HTTP 应答与 Node.js 相同 (运行时插件 2.2.0, 真机所见): `HTTP/1.0 200` 带 Content-Length, 不论请求是否
 * 要求关闭都保持连接打开; 除了对这两个路径的 GET, 一律回 400 并结束连接. 结束方式与 Node.js 相同: `Debugger.resume` 之后销毁脚本的上下文, 前端断开后
 * 进程才退出. [waitForFrontendMs] 内没有前端时按运行时的等待规则失败 (Q50, Q53). 仅 debug 构建.
 */
internal class FakeNodeInspector(
    val entryUrl: String,
    val waitForFrontendMs: Long,
    /** Called once, on an inspector thread, when the script ends. zh-CN: 脚本结束时在 Inspector 线程上调用一次. */
    private val onExit: (exitCode: Int, error: String?) -> Unit,
) : Closeable {

    val id: String = UUID.randomUUID().toString()

    private val server = ServerSocket().apply {
        reuseAddress = true
        bind(InetSocketAddress(InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1)), 0), BACKLOG)
    }

    val port: Int get() = server.localPort

    private val sockets: MutableSet<Socket> = Collections.synchronizedSet(HashSet())

    private val closed = AtomicBoolean(false)

    private val exited = AtomicBoolean(false)

    private val attachedOnce = AtomicBoolean(false)

    /** Front ends whose WebSocket upgrade succeeded. zh-CN: WebSocket 升级成功的前端数. */
    val frontends = AtomicInteger()

    /** Plain HTTP requests (`/json/...`). zh-CN: 普通 HTTP 请求 (`/json/...`) 数. */
    val httpRequests = AtomicInteger()

    /** The bodies of plain HTTP requests as they came, chunk sizes included. zh-CN: 普通 HTTP 请求的正文, 原样记录 (含分块大小). */
    val httpBodies: MutableList<String> = Collections.synchronizedList(ArrayList())

    /** How long a plain HTTP answer takes. zh-CN: 普通 HTTP 应答耗时. */
    @Volatile
    var httpAnswerMs = 0L

    /** Client frames that took more than one read to arrive (Q68). zh-CN: 需要多于一次读取才收齐的客户端帧数 (Q68). */
    val splitFrames = AtomicInteger()

    /** Client frames received. zh-CN: 收到的客户端帧数. */
    val frames = AtomicInteger()

    /** CDP methods received, in order. zh-CN: 按顺序收到的 CDP 方法. */
    val methods: MutableList<String> = Collections.synchronizedList(ArrayList())

    @Volatile
    private var resumed = false

    init {
        Thread(::acceptLoop, "fake-node-inspector-accept").apply { isDaemon = true }.start()
        Thread({
            try {
                Thread.sleep(waitForFrontendMs)
            } catch (_: InterruptedException) {
                return@Thread
            }
            if (!attachedOnce.get()) end(1, "Timed out after ${waitForFrontendMs} ms waiting for a debugger to attach")
        }, "fake-node-inspector-wait").apply { isDaemon = true }.start()
    }

    private fun acceptLoop() {
        while (!closed.get()) {
            val socket = try {
                server.accept()
            } catch (_: IOException) {
                return
            }
            sockets += socket
            Thread({ serve(socket) }, "fake-node-inspector-conn").apply { isDaemon = true }.start()
        }
    }

    private fun serve(socket: Socket) {
        try {
            socket.tcpNoDelay = true
            val input = socket.getInputStream()
            val output = socket.getOutputStream()
            while (true) {
                val head = readHead(input) ?: return
                val lines = head.split("\r\n")
                val (method, path) = lines.first().split(' ').let { it.first() to it.getOrNull(1).orEmpty() }
                val headers = lines.drop(1).mapNotNull { line ->
                    val colon = line.indexOf(':')
                    if (colon <= 0) null else line.substring(0, colon).trim().lowercase() to line.substring(colon + 1).trim()
                }.toMap()
                if (headers["upgrade"].equals("websocket", ignoreCase = true)) {
                    if (path != "/$id") return refuse(output)
                    val key = headers["sec-websocket-key"].orEmpty()
                    val accept = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest((key + WS_GUID).toByteArray()), Base64.NO_WRAP)
                    // Count the front end before the 101 goes out: a test asserts the count as soon as it reads the answer,
                    // and on a slow emulator it could read it before this thread got here (CI API 33, Q243).
                    // zh-CN: 先给前端计数再发出 101: 测试读到应答后立即断言计数, 慢的模拟器上可能抢在本线程之前 (CI API 33, Q243).
                    frontends.incrementAndGet()
                    attachedOnce.set(true)
                    output.write("HTTP/1.1 101 Switching Protocols\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-WebSocket-Accept: $accept\r\n\r\n".toByteArray())
                    webSocket(input, output)
                    if (resumed) end(0, null)
                    return
                }
                httpRequests.incrementAndGet()
                httpBodies += readBody(input, headers)
                if (httpAnswerMs > 0) Thread.sleep(httpAnswerMs)
                if (method != "GET") return refuse(output)
                val host = headers["host"] ?: "127.0.0.1:$port"
                when (path.substringBefore('?')) {
                    "/json", "/json/list" -> respond(output, buildJsonArray {
                        addJsonObject {
                            put("description", "node.js instance")
                            put("id", id)
                            put("title", entryUrl.substringAfterLast('/'))
                            put("type", "node")
                            put("url", entryUrl)
                            put("webSocketDebuggerUrl", "ws://$host/$id")
                        }
                    }.toString())
                    "/json/version" -> respond(output, buildJsonObject {
                        put("Browser", "node.js/v24.0.0")
                        put("Protocol-Version", "1.1")
                    }.toString())
                    else -> return refuse(output)
                }
            }
        } catch (_: IOException) {
        } finally {
            sockets -= socket
            runCatching { socket.close() }
        }
    }

    private fun webSocket(input: InputStream, output: OutputStream) {
        val reader = FrameReader(input)
        while (true) {
            val frame = reader.next() ?: return
            frames.incrementAndGet()
            if (frame.reads > 1) splitFrames.incrementAndGet()
            when (frame.opcode) {
                OPCODE_CLOSE -> {
                    runCatching { output.write(byteArrayOf(0x88.toByte(), 0x00)) }
                    return
                }
                OPCODE_TEXT -> {
                    val message = DapJson.parseToJsonElement(String(frame.payload, Charsets.UTF_8)) as? JsonObject ?: continue
                    answer(message, output)
                }
            }
        }
    }

    private fun answer(message: JsonObject, output: OutputStream) {
        val id = message.long("id") ?: return
        val method = message.string("method").orEmpty()
        methods += method
        when (method) {
            "Runtime.enable" -> {
                // A non-default context first, so the relay must tell the default one apart (Q69).
                // zh-CN: 先发一个非默认上下文, 中继必须分辨出默认上下文 (Q69).
                send(output, contextCreated(2, false))
                send(output, contextCreated(1, true))
                send(output, result(id) {})
            }
            "Debugger.enable" -> send(output, result(id) { put("debuggerId", "fake-debugger") })
            "Runtime.runIfWaitingForDebugger" -> {
                send(output, result(id) {})
                send(output, buildJsonObject {
                    put("method", "Debugger.paused")
                    putJsonObject("params") {
                        putJsonArray("callFrames") {
                            addJsonObject {
                                put("callFrameId", "frame-0")
                                put("functionName", "")
                                putJsonObject("location") {
                                    put("scriptId", "1")
                                    put("lineNumber", 0)
                                    put("columnNumber", 0)
                                }
                                put("url", entryUrl)
                            }
                        }
                        put("reason", "Break on start")
                    }
                })
            }
            "Debugger.resume" -> {
                resumed = true
                send(output, result(id) {})
                send(output, buildJsonObject { put("method", "Debugger.resumed"); putJsonObject("params") {} })
                send(output, contextDestroyed(2))
                send(output, contextDestroyed(1))
            }
            else -> send(output, result(id) {})
        }
    }

    private fun contextCreated(contextId: Int, isDefault: Boolean) = buildJsonObject {
        put("method", "Runtime.executionContextCreated")
        putJsonObject("params") {
            putJsonObject("context") {
                put("id", contextId)
                put("origin", "")
                put("name", if (isDefault) "node[main]" else "node[worker]")
                putJsonObject("auxData") { put("isDefault", isDefault) }
            }
        }
    }

    private fun contextDestroyed(contextId: Int) = buildJsonObject {
        put("method", "Runtime.executionContextDestroyed")
        putJsonObject("params") { put("executionContextId", contextId) }
    }

    private fun result(id: Long, body: JsonObjectBuilder.() -> Unit) = buildJsonObject {
        put("id", id)
        putJsonObject("result", body)
    }

    private fun send(output: OutputStream, message: JsonObject) {
        val payload = message.toString().toByteArray(Charsets.UTF_8)
        val frame = ByteArrayOutputStream(payload.size + 10)
        frame.write(0x80 or OPCODE_TEXT)
        when {
            payload.size < 126 -> frame.write(payload.size)
            payload.size <= 0xffff -> {
                frame.write(126)
                frame.write(payload.size shr 8)
                frame.write(payload.size and 0xff)
            }
            else -> {
                frame.write(127)
                for (shift in 56 downTo 0 step 8) frame.write(((payload.size.toLong() shr shift) and 0xff).toInt())
            }
        }
        frame.write(payload)
        synchronized(output) { output.write(frame.toByteArray()) }
    }

    private fun respond(output: OutputStream, body: String) {
        val bytes = body.toByteArray(Charsets.UTF_8)
        output.write("HTTP/1.0 200 OK\r\nContent-Type: application/json; charset=UTF-8\r\nCache-Control: no-cache\r\nContent-Length: ${bytes.size}\r\n\r\n".toByteArray() + bytes)
        output.flush()
    }

    /** The answer Node.js ends a connection with. zh-CN: Node.js 结束连接时的应答. */
    private fun refuse(output: OutputStream) {
        output.write("HTTP/1.0 400 Bad Request\r\nContent-Type: text/html; charset=UTF-8\r\n\r\nWebSockets request was expected\r\n".toByteArray())
        output.flush()
    }

    private fun readBody(input: InputStream, headers: Map<String, String>): String {
        val body = ByteArrayOutputStream()
        fun take(count: Int) = repeat(count) { body.write(input.read().also { if (it < 0) throw IOException("the body ended") }) }
        fun takeLine(): String {
            val start = body.size()
            do take(1) while (body.toByteArray().last() != '\n'.code.toByte())
            return String(body.toByteArray(), start, body.size() - start, Charsets.ISO_8859_1).trim()
        }
        if (headers["transfer-encoding"].equals("chunked", ignoreCase = true)) {
            do {
                val size = takeLine().toInt(16)
                if (size > 0) take(size + 2)
            } while (size > 0)
            while (takeLine().isNotEmpty()) Unit
        } else {
            take(headers["content-length"]?.toIntOrNull() ?: 0)
        }
        return String(body.toByteArray(), Charsets.ISO_8859_1)
    }

    private fun readHead(input: InputStream): String? {
        val buffer = ByteArrayOutputStream()
        var tail = 0
        while (true) {
            val byte = input.read()
            if (byte < 0) return null
            // Empty lines before a request. zh-CN: 请求之前的空行.
            if (buffer.size() == 0 && (byte == '\r'.code || byte == '\n'.code)) continue
            buffer.write(byte)
            tail = (tail shl 8) or byte
            if (tail == HEAD_END) return String(buffer.toByteArray(), Charsets.ISO_8859_1)
            if (buffer.size() > MAX_HEAD) return null
        }
    }

    private fun end(exitCode: Int, error: String?) {
        if (!exited.compareAndSet(false, true)) return
        close()
        onExit(exitCode, error)
    }

    override fun close() {
        if (!closed.compareAndSet(false, true)) return
        runCatching { server.close() }
        val open = synchronized(sockets) { sockets.toList() }
        for (socket in open) runCatching { socket.close() }
    }

    /**
     * Reads client frames and records how many reads each one took, to check the relay's one write per frame (Q68).
     * zh-CN: 读取客户端帧并记录每帧用了几次读取, 用于检查中继的每帧一次写出 (Q68).
     */
    private class FrameReader(private val input: InputStream) {

        class Frame(val opcode: Int, val payload: ByteArray, val reads: Int)

        private var buffer = ByteArray(64 * 1024)

        private var start = 0

        private var end = 0

        fun next(): Frame? {
            // Bytes already buffered came with one earlier read; each further read adds one.
            // zh-CN: 已缓冲的字节来自之前的一次读取; 之后每读一次加一.
            var reads = if (end > start) 1 else 0
            while (true) {
                val frame = parse(reads)
                if (frame != null) return frame
                if (end == buffer.size) {
                    if (start > 0) {
                        System.arraycopy(buffer, start, buffer, 0, end - start)
                        end -= start
                        start = 0
                    } else {
                        buffer = buffer.copyOf(buffer.size * 2)
                    }
                }
                val read = input.read(buffer, end, buffer.size - end)
                if (read < 0) return null
                end += read
                reads += 1
            }
        }

        private fun parse(reads: Int): Frame? {
            val available = end - start
            if (available < 2) return null
            val b0 = buffer[start].toInt() and 0xff
            val b1 = buffer[start + 1].toInt() and 0xff
            var length = (b1 and 0x7f).toLong()
            var offset = 2
            if (length == 126L) {
                if (available < 4) return null
                length = ((buffer[start + 2].toLong() and 0xff) shl 8) or (buffer[start + 3].toLong() and 0xff)
                offset = 4
            } else if (length == 127L) {
                if (available < 10) return null
                length = 0
                for (i in 2 until 10) length = (length shl 8) or (buffer[start + i].toLong() and 0xff)
                offset = 10
            }
            val masked = b1 and 0x80 != 0
            val maskOffset = offset
            if (masked) offset += 4
            if (available < offset + length) return null
            val payload = buffer.copyOfRange(start + offset, start + offset + length.toInt())
            if (masked) for (i in payload.indices) payload[i] = (payload[i].toInt() xor buffer[start + maskOffset + (i and 3)].toInt()).toByte()
            start += offset + length.toInt()
            if (start == end) {
                start = 0
                end = 0
            }
            return Frame(b0 and 0x0f, payload, reads)
        }

    }

    companion object {

        private const val BACKLOG = 8

        private const val WS_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

        private const val OPCODE_TEXT = 1

        private const val OPCODE_CLOSE = 8

        private const val HEAD_END = 0x0d0a0d0a

        private const val MAX_HEAD = 16 * 1024

    }

}
