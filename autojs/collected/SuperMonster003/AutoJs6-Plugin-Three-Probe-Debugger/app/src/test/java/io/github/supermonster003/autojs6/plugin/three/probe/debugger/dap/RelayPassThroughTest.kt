package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.BufferedInputStream
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.EOFException
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.net.SocketTimeoutException
import java.util.Collections
import java.util.concurrent.ExecutionException
import java.util.concurrent.FutureTask
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/**
 * Roadmap Q238: the plain HTTP of a relay connection, message by message: the WebSocket upgrade that comes later on the
 * connection is found wherever it lies in the stream, and every other byte goes through unchanged. The streams are in
 * memory: a virus scanner that filters HTTP (ESET on Windows) holds back half an answer on a loopback socket;
 * `NodeInspectorRelayTest` has the real sockets.
 * zh-CN: 路线图 Q238: 中继连接上的普通 HTTP, 按消息跟踪: 连接上后来的 WebSocket 升级请求无论在流的什么位置都能认出, 其余字节原样通过. 流在内存里:
 * 会过滤 HTTP 的杀毒软件 (Windows 上的 ESET) 会扣住回环套接字上的半个应答; 真实套接字由 `NodeInspectorRelayTest` 覆盖.
 */
class RelayPassThroughTest {

    private val rigs = mutableListOf<Closeable>()

    @After
    fun tearDown() {
        rigs.forEach { runCatching { it.close() } }
    }

    @Test
    fun aBodyEndsWhereTheHeadSays() {
        val requests = mapOf(
            "GET / HTTP/1.1" to HttpBody.None,
            "GET / HTTP/1.1|Content-Length: 0" to HttpBody.None,
            "POST / HTTP/1.1|content-length: 12" to HttpBody.Length(12),
            "POST / HTTP/1.1|Content-Length: 12|Content-Length: 12" to HttpBody.Length(12),
            "POST / HTTP/1.1|Transfer-Encoding: chunked" to HttpBody.Chunked,
            "POST / HTTP/1.1|Transfer-Encoding: gzip, Chunked" to HttpBody.Chunked,
            // The end cannot be told. zh-CN: 无法判断在哪里结束.
            "POST / HTTP/1.1|Content-Length: 12|Content-Length: 13" to HttpBody.Rest,
            "POST / HTTP/1.1|Content-Length: 12, 12" to HttpBody.Rest,
            "POST / HTTP/1.1|Content-Length: +5" to HttpBody.Rest,
            "POST / HTTP/1.1|Content-Length: 9999999999999999999" to HttpBody.Rest,
            "POST / HTTP/1.1|Content-Length: 5|Transfer-Encoding: chunked" to HttpBody.Rest,
            "POST / HTTP/1.1|Transfer-Encoding: chunked, gzip" to HttpBody.Rest,
            "GET / HTTP/1.1|Connection: Upgrade|Upgrade: h2c" to HttpBody.Rest,
            "CONNECT example.com:443 HTTP/1.1" to HttpBody.Rest,
        )
        for ((lines, body) in requests) assertEquals(lines, body, HttpBody.ofRequest(head(lines)))
        val answers = mapOf(
            ("HTTP/1.0 200 OK|Content-Length: 635" to "GET") to HttpBody.Length(635),
            ("HTTP/1.1 200 OK|Transfer-Encoding: chunked" to "GET") to HttpBody.Chunked,
            ("HTTP/1.0 400 Bad Request" to "POST") to HttpBody.Rest,
            ("HTTP/1.1 200 OK|Content-Length: 635" to "HEAD") to HttpBody.None,
            ("HTTP/1.1 100 Continue" to "POST") to HttpBody.None,
            ("HTTP/1.1 204 No Content" to "GET") to HttpBody.None,
            ("HTTP/1.1 304 Not Modified|Content-Length: 635" to "GET") to HttpBody.None,
            ("HTTP/1.1 101 Switching Protocols" to "GET") to HttpBody.Rest,
            ("HTTP/1.1 200 OK|Content-Length: 5" to "CONNECT") to HttpBody.Rest,
            ("not HTTP at all" to "GET") to HttpBody.Rest,
        )
        for ((case, body) in answers) assertEquals(case.first, body, HttpBody.ofAnswer(head(case.first), case.second))
    }

    @Test
    fun bodiesGoThroughAsTheyAre() {
        val after = "GET /next HTTP/1.1"
        fun forward(body: HttpBody, bytes: String): Pair<String, String> {
            val input = ByteArrayInputStream((bytes + after).latin1())
            val output = ByteArrayOutputStream()
            body.forward(input, output, 64)
            return String(output.toByteArray(), Charsets.ISO_8859_1) to String(input.readBytes(), Charsets.ISO_8859_1)
        }
        assertEquals("" to after, forward(HttpBody.None, ""))
        assertEquals("hello" to after, forward(HttpBody.Length(5), "hello"))
        for (chunks in listOf("0$CRLF$CRLF", "3${CRLF}abc${CRLF}0$CRLF$CRLF", "A;name=value${CRLF}0123456789${CRLF}1${CRLF}x${CRLF}000${CRLF}Trailer: yes$CRLF$CRLF")) {
            assertEquals(chunks to after, forward(HttpBody.Chunked, chunks))
        }
        assertEquals("rest$after" to "", forward(HttpBody.Rest, "rest"))
        for (bad in listOf("-1$CRLF", "+1$CRLF", "xyz$CRLF", "$CRLF", "1234567890abcdef0$CRLF", "1;" + "n".repeat(80) + CRLF)) {
            assertThrows(bad, IOException::class.java) { forward(HttpBody.Chunked, bad) }
        }
        assertThrows(EOFException::class.java) { HttpBody.Length(5).forward(ByteArrayInputStream(ByteArray(4)), ByteArrayOutputStream(), 64) }
        assertThrows(EOFException::class.java) { HttpBody.Chunked.forward(ByteArrayInputStream("5${CRLF}abc".latin1()), ByteArrayOutputStream(), 64) }
        assertThrows(EOFException::class.java) { HttpBody.Chunked.forward(ByteArrayInputStream("0$CRLF".latin1()), ByteArrayOutputStream(), 64) }
    }

    @Test
    fun anUpgradeAfterAnAnswerIsFoundHoweverItsHeadArrives() {
        for (step in listOf(1, 7, 40, UPGRADE.length)) {
            val rig = rig(GET)
            rig.inspector.expect(GET)
            rig.inspector.send(ANSWER)
            rig.front.expect(ANSWER)
            UPGRADE.chunked(step).forEach { rig.front.send(it) }
            assertEquals("in steps of $step", "/id", rig.later()?.path)
            assertTrue(rig.pass.release(WAIT_MS))
            assertTrue(rig.pass.isReleased)
            rig.inspector.expectNothing()
        }
    }

    @Test
    fun requestsThatArriveTogetherAreToldApart() {
        // Bodies that look like an upgrade are none. zh-CN: 看起来像升级请求的正文不是升级请求.
        val fixed = "POST /a HTTP/1.1${CRLF}Content-Length: ${UPGRADE.length}$CRLF$CRLF$UPGRADE"
        val chunked = "POST /b HTTP/1.1${CRLF}Transfer-Encoding: chunked$CRLF$CRLF${UPGRADE.length.toString(16)}$CRLF$UPGRADE${CRLF}0$CRLF$CRLF"
        val before = GET + fixed + CRLF + chunked + GET
        val frames = "frames that follow the upgrade"
        for (step in listOf(13, before.length + UPGRADE.length + frames.length)) {
            val rig = rig(GET, step, before.removePrefix(GET) + UPGRADE + frames)
            rig.inspector.expect(before)
            val release = rig.start { rig.pass.release(WAIT_MS) }
            repeat(4) { index ->
                assertFalse("released after $index answers", release.isDone)
                rig.inspector.send(ANSWER)
                rig.front.expect(ANSWER)
            }
            assertEquals("/id", rig.later()?.path)
            assertTrue(release.get(WAIT_MS.toLong(), TimeUnit.MILLISECONDS))
            rig.inspector.expectNothing()
            assertEquals(frames, rig.clientIn.take(frames.length))
        }
    }

    @Test
    fun theUpgradeWaitsForTheWholeAnswer() {
        val rig = rig(GET)
        rig.front.send(UPGRADE)
        assertEquals("/id", rig.later()?.path)
        assertFalse("no answer yet", rig.pass.release(50))
        rig.inspector.send(ANSWER.dropLast(1))
        rig.front.expect(ANSWER.dropLast(1))
        assertFalse("half an answer", rig.pass.release(50))
        assertFalse(rig.pass.isReleased)
        rig.inspector.send(ANSWER.takeLast(1))
        assertTrue(rig.pass.release(WAIT_MS))
        rig.front.expect(ANSWER.takeLast(1))
        // Nothing of the old connection reaches the front end any more. zh-CN: 旧连接的内容不再到达前端.
        rig.inspector.send(ANSWER)
        rig.front.expectNothing()
        rig.pump.get(WAIT_MS.toLong(), TimeUnit.MILLISECONDS)
    }

    @Test
    fun aConnectionTheInspectorEndedIsNotReleased() {
        val rig = rig(GET)
        rig.front.send(UPGRADE)
        assertEquals("/id", rig.later()?.path)
        rig.inspector.expect(GET)
        val refusal = "HTTP/1.0 400 Bad Request$CRLF${CRLF}WebSockets request was expected"
        rig.inspector.send(refusal)
        rig.inspector.output.close()
        rig.pump.get(WAIT_MS.toLong(), TimeUnit.MILLISECONDS)
        rig.front.expect(refusal)
        assertFalse(rig.pass.release(WAIT_MS))
        assertFalse(rig.pass.isReleased)
    }

    @Test
    fun everyKindOfAnswerEndsItsRequest() {
        val head = "HEAD /json HTTP/1.1$CRLF$CRLF"
        val post = "POST /json HTTP/1.1${CRLF}Expect: 100-continue${CRLF}Content-Length: 2$CRLF$CRLF"
        val rig = rig(head)
        rig.exchange(null, "HTTP/1.1 200 OK${CRLF}Content-Length: 635$CRLF$CRLF")
        rig.exchange(GET, "HTTP/1.1 200 OK${CRLF}Transfer-Encoding: chunked$CRLF${CRLF}2${CRLF}{}${CRLF}0$CRLF$CRLF")
        rig.exchange(GET, "HTTP/1.1 304 Not Modified${CRLF}Content-Length: 635$CRLF$CRLF")
        // An interim answer does not end the request. zh-CN: 临时应答不结束请求.
        rig.exchange(post, "HTTP/1.1 100 Continue$CRLF$CRLF")
        rig.front.send("ok")
        rig.inspector.expect("ok")
        rig.front.send(UPGRADE)
        assertEquals("/id", rig.later()?.path)
        assertFalse(rig.pass.release(50))
        rig.inspector.send("HTTP/1.1 204 No Content$CRLF$CRLF")
        assertTrue(rig.pass.release(WAIT_MS))
        rig.front.expect("HTTP/1.1 204 No Content$CRLF$CRLF")
    }

    @Test
    fun aRequestWithoutAKnownEndLeavesTheRestBlind() {
        val blinding = listOf(
            "GET /json HTTP/1.1${CRLF}Connection: Upgrade${CRLF}Upgrade: h2c$CRLF$CRLF",
            "POST /json HTTP/1.1${CRLF}Content-Length: 1${CRLF}Content-Length: 2$CRLF$CRLF",
            "CONNECT a:1 HTTP/1.1$CRLF$CRLF",
        )
        for (request in blinding) {
            val rig = rig(GET)
            rig.exchange(null, ANSWER)
            rig.exchange(request, ANSWER)
            // Answered or not, both directions are copied as they are. zh-CN: 无论是否已应答, 两个方向都原样复制.
            rig.front.send(UPGRADE)
            rig.inspector.expect(UPGRADE)
            rig.inspector.send("anything")
            rig.front.expect("anything")
            rig.front.output.close()
            assertNull(rig.later())
            assertFalse(rig.pass.isReleased)
        }
    }

    @Test
    fun theEndOfTheFrontEndEndsTheRequests() {
        val rig = rig(GET)
        rig.exchange(null, ANSWER)
        rig.front.output.close()
        assertNull(rig.later())
        val cut = rig(GET)
        cut.front.send(UPGRADE.dropLast(1))
        cut.front.output.close()
        assertTrue(assertThrows(ExecutionException::class.java) { cut.later() }.cause is EOFException)
        val long = rig(GET)
        long.front.send("GET /" + "a".repeat(HEAD_BYTES))
        assertTrue(assertThrows(ExecutionException::class.java) { long.later() }.cause is IOException)
    }

    @Test
    fun onlyAHeadHasToBeQuick() {
        val rig = rig(GET)
        rig.exchange(null, ANSWER)
        rig.exchange(GET, ANSWER)
        rig.front.send(CRLF)
        rig.front.send(UPGRADE)
        assertEquals("/id", rig.later()?.path)
        assertEquals(listOf(true, false, true, false), rig.heads.toList())
    }

    // The front end, the pass-through and the Inspector. zh-CN: 前端, 透传与 Inspector.

    private fun rig(first: String, step: Int = Int.MAX_VALUE, more: String = ""): Rig = Rig(first, step, more).also { rigs += it }

    private class Rig(private val first: String, step: Int, more: String) : Closeable {

        private val toRelay = MemoryStream()

        private val toFront = MemoryStream()

        private val toInspector = MemoryStream()

        private val fromInspector = MemoryStream()

        val front = End(toFront.input, toRelay.output)

        val inspector = End(toInspector.input, fromInspector.output)

        val heads: MutableList<Boolean> = Collections.synchronizedList(ArrayList())

        val clientIn = BufferedInputStream(toRelay.input)

        val pass = RelayPassThrough(clientIn, toFront.output, BufferedInputStream(fromInspector.input), toInspector.output, HEAD_BYTES) { heads += it }

        val pump = start { pass.answers() }

        private val requests = start { HttpHead.read(clientIn, HEAD_BYTES)?.let { pass.requests(it) } }

        init {
            (first + more).chunked(step).forEach { front.send(it) }
        }

        fun <T> start(body: () -> T): FutureTask<T> = FutureTask(body).also { Thread(it).apply { isDaemon = true }.start() }

        /** The upgrade the pass-through stopped at. zh-CN: 透传停下之处的升级请求. */
        fun later(): HttpHead? = requests.get(WAIT_MS.toLong(), TimeUnit.MILLISECONDS)

        /** [request] (null: the first one, sent already) reaches the Inspector and [answer] the front end. zh-CN: [request] (null 表示已发出的第一个) 到达 Inspector, [answer] 到达前端. */
        fun exchange(request: String?, answer: String) {
            request?.let { front.send(it) }
            inspector.expect(request ?: first)
            inspector.send(answer)
            front.expect(answer)
        }

        override fun close() {
            for (stream in listOf(toRelay, toFront, toInspector, fromInspector)) stream.output.close()
        }

    }

    private class End(private val input: MemoryStream.Input, val output: OutputStream) {

        fun send(text: String) = output.write(text.latin1())

        fun expect(text: String) = assertEquals(text, input.take(text.length))

        fun expectNothing() {
            Thread.sleep(80)
            assertEquals("bytes not asked for", 0, input.available())
        }

    }

    /** One direction of a connection, in memory. zh-CN: 连接的一个方向, 在内存里. */
    private class MemoryStream {

        private val lock = ReentrantLock()

        private val changed = lock.newCondition()

        private val bytes = ArrayDeque<Byte>()

        private var closed = false

        val input = Input()

        val output: OutputStream = object : OutputStream() {

            override fun write(value: Int) = write(byteArrayOf(value.toByte()), 0, 1)

            override fun write(source: ByteArray, offset: Int, length: Int) = lock.withLock {
                if (closed) throw IOException("the stream is closed")
                for (index in offset until offset + length) bytes.addLast(source[index])
                changed.signalAll()
            }

            override fun close() = lock.withLock {
                closed = true
                changed.signalAll()
            }

        }

        inner class Input : InputStream() {

            override fun read(): Int = ByteArray(1).let { if (read(it, 0, 1) < 0) -1 else it[0].toInt() and 0xff }

            override fun read(target: ByteArray, offset: Int, length: Int): Int = lock.withLock {
                var left = TimeUnit.MILLISECONDS.toNanos(WAIT_MS.toLong())
                while (bytes.isEmpty() && !closed) {
                    if (left <= 0) throw SocketTimeoutException("nothing within $WAIT_MS ms")
                    left = changed.awaitNanos(left)
                }
                if (bytes.isEmpty()) return@withLock -1
                val count = minOf(length, bytes.size)
                repeat(count) { target[offset + it] = bytes.removeFirst() }
                count
            }

            override fun available(): Int = lock.withLock { bytes.size }

        }

    }

    private companion object {

        val CRLF = Char(13).toString() + Char(10).toString()

        const val HEAD_BYTES = 1024

        const val WAIT_MS = 10_000

        val GET = "GET /json/list HTTP/1.1${CRLF}Host: 127.0.0.1:8348$CRLF$CRLF"

        val UPGRADE = "GET /id HTTP/1.1${CRLF}Host: 127.0.0.1:8348${CRLF}Upgrade: websocket${CRLF}Connection: Upgrade${CRLF}Sec-WebSocket-Version: 13$CRLF$CRLF"

        val ANSWER = "HTTP/1.0 200 OK${CRLF}Content-Type: application/json; charset=UTF-8${CRLF}Content-Length: 12$CRLF$CRLF[{\"id\": \"1\"}"

        fun String.latin1(): ByteArray = toByteArray(Charsets.ISO_8859_1)

        /** The next [count] bytes, or what came of them in time. zh-CN: 接下来的 [count] 个字节, 或其中及时到达的部分. */
        fun InputStream.take(count: Int): String {
            val bytes = ByteArray(count)
            var done = 0
            while (done < count) {
                val read = try {
                    read(bytes, done, count - done)
                } catch (_: SocketTimeoutException) {
                    break
                }
                if (read < 0) break
                done += read
            }
            return String(bytes, 0, done, Charsets.ISO_8859_1)
        }

        fun head(lines: String): HttpHead =
            HttpHead.read(ByteArrayInputStream((lines.replace("|", CRLF) + CRLF + CRLF).latin1()), 4096)!!

    }

}
