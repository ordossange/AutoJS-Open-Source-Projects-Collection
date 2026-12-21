package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.CountDownLatch
import java.util.concurrent.CyclicBarrier
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * The session model of roadmap P2.1: handle ceilings and idle sweep (appendix D Q10 / Q11), token death, host tokens,
 * operation ids and cancellation, the 100 ms progress throttle and the two-slot worker pool.
 * zh-CN: 路线图 P2.1 的会话模型: 句柄上限与空闲清理 (附录 D Q10 / Q11), 令牌死亡, 宿主令牌, 操作 id 与取消, 100 ms 进度节流与两个
 * 名额的工作池.
 */
class SessionTest {

    @get:Rule
    val temp = TemporaryFolder()

    private class FakeHandle(override var busy: Boolean = false) : Handle {
        var closed = 0
        override fun closeHandle() {
            closed++
        }
    }

    @Test
    fun `the registry refuses a handle beyond the per token and the process ceilings`() {
        val registry = HandleRegistry(temp.root, maxPerToken = 3, maxTotal = 5)
        repeat(3) { registry.register("a", FakeHandle()) }
        expectFailure(XlsxErrorCodes.TOO_MANY_HANDLES) { registry.register("a", FakeHandle()) }
        expectFailure(XlsxErrorCodes.TOO_MANY_HANDLES) { registry.checkCapacity("a") }
        repeat(2) { registry.register("b", FakeHandle()) }
        val total = expectFailure(XlsxErrorCodes.TOO_MANY_HANDLES) { registry.register("c", FakeHandle()) }
        assertTrue(total.detail.orEmpty().contains("ceiling 5"))
        assertEquals(3, registry.count("a"))
        assertEquals(5, registry.count())
        assertEquals(setOf("a", "b"), registry.tokens())
    }

    @Test
    fun `the default ceilings are the contract constant`() {
        val registry = HandleRegistry(temp.root)
        repeat(XlsxContract.MAX_PLUGIN_HANDLES) { registry.register("host", FakeHandle()) }
        expectFailure(XlsxErrorCodes.TOO_MANY_HANDLES) { registry.register("host", FakeHandle()) }
        expectFailure(XlsxErrorCodes.TOO_MANY_HANDLES) { registry.register("other", FakeHandle()) }
        assertEquals(64, XlsxContract.MAX_PLUGIN_HANDLES)
        assertEquals(30 * 60 * 1000L, HandleRegistry.DEFAULT_IDLE_TIMEOUT_MS)
    }

    @Test
    fun `the sweep closes idle handles and leaves busy and recently used ones`() {
        var now = 0L
        val registry = HandleRegistry(temp.root, idleTimeoutMs = 1000, clock = { now })
        val idle = FakeHandle()
        val busy = FakeHandle(busy = true)
        val used = FakeHandle()
        listOf(idle, busy, used).forEach { registry.register("t", it) }
        now = 900
        assertTrue(registry.touch(used))
        now = 1000
        assertEquals(1, registry.sweep())
        assertEquals(1, idle.closed)
        assertEquals(0, busy.closed)
        assertEquals(0, used.closed)
        assertFalse("a swept handle is no longer registered", registry.touch(idle))
        now = 1900
        busy.busy = false
        assertEquals(2, registry.sweep())
        assertEquals(1, used.closed)
        assertEquals(0, registry.count())
    }

    @Test
    fun `closing a token closes its handles newest first and deletes its temporary directory`() {
        val registry = HandleRegistry(temp.root)
        val order = ArrayList<Int>()
        val handles = (1..3).map { n -> object : Handle { override fun closeHandle() { order += n } } }
        handles.forEach { registry.register("u1p2", it) }
        val other = FakeHandle()
        registry.register("u1p3", other)
        val directory = registry.tempDirectory("u1p2")
        File(directory, "wb-1.bin").writeText("x")
        File(directory, "chunk-1.json").writeText("[]")
        registry.closeToken("u1p2")
        assertEquals(listOf(3, 2, 1), order)
        assertFalse(directory.exists())
        assertEquals(0, other.closed)
        assertEquals(1, registry.count())
        registry.unregister(other)
        assertEquals(0, registry.count())
    }

    @Test
    fun `closing everything empties the temporary root`() {
        val registry = HandleRegistry(temp.root)
        val handle = FakeHandle()
        registry.register("a", handle)
        File(registry.tempDirectory("a"), "wb.bin").writeText("x")
        File(registry.tempDirectory("b"), "wb.bin").writeText("x")
        registry.closeEverything()
        assertEquals(1, handle.closed)
        assertEquals(0, temp.root.listFiles()!!.size)
    }

    @Test
    fun `closing one token from several threads at once deletes its directory without failing`() {
        val registry = HandleRegistry(temp.root)
        val threads = 8
        repeat(40) { round ->
            val directory = registry.tempDirectory("u1p2")
            tree(directory, depth = 3, width = 6)
            repeat(3) { registry.register("u1p2", FakeHandle()) }
            val start = CyclicBarrier(threads)
            val failures = ConcurrentLinkedQueue<Throwable>()
            val workers = List(threads) {
                Thread {
                    try {
                        start.await(10, TimeUnit.SECONDS)
                        // The binder death of the host and an explicit close race like this (3-tally batch 4).
                        // zh-CN: 宿主 Binder 死亡与显式关闭就是这样竞争的 (3-tally 批次 4).
                        if (it % 2 == 0) registry.closeToken("u1p2") else registry.closeEverything()
                    } catch (t: Throwable) {
                        failures += t
                    }
                }.apply { start() }
            }
            workers.forEach { it.join(30_000) }
            assertTrue("round $round: ${failures.firstOrNull()}", failures.isEmpty())
            assertFalse("round $round", directory.exists())
            assertEquals(0, registry.count("u1p2"))
        }
    }

    @Test
    fun `deleting one tree from several threads without a lock never throws`() {
        repeat(40) { round ->
            val root = File(temp.root, "tree-$round")
            tree(root, depth = 3, width = 6)
            val start = CyclicBarrier(6)
            val failures = ConcurrentLinkedQueue<Throwable>()
            val results = ConcurrentLinkedQueue<Boolean>()
            List(6) {
                Thread {
                    try {
                        start.await(10, TimeUnit.SECONDS)
                        results += TempFiles.deleteTree(root)
                    } catch (t: Throwable) {
                        failures += t
                    }
                }.apply { start() }
            }.forEach { it.join(30_000) }
            assertTrue("round $round: ${failures.firstOrNull()}", failures.isEmpty())
            assertEquals(List(6) { true }, results.toList())
            assertFalse(root.exists())
        }
        assertTrue(TempFiles.deleteTree(File(temp.root, "missing")))
    }

    /** A directory tree of [width] files and [width] subdirectories per level. zh-CN: 每层 [width] 个文件与 [width] 个子目录的目录树. */
    private fun tree(directory: File, depth: Int, width: Int) {
        directory.mkdirs()
        repeat(width) { File(directory, "f$it.tmp").writeText("x") }
        if (depth > 0) repeat(width) { tree(File(directory, "d$it"), depth - 1, width) }
    }

    @Test
    fun `host tokens keep uid and pid and tell the two entries apart`() {
        assertEquals("u10123p4567", HostToken.of(10123, 4567))
        assertEquals("ku10123p4567", HostToken.of(10123, 4567, packaged = true))
        assertEquals(4567, HostToken.pid("u10123p4567"))
        assertEquals(4567, HostToken.pid("ku10123p4567"))
        assertNull(HostToken.pid("host"))
    }

    @Test
    fun `operations get unique ids and only their token cancels them`() {
        val ops = Ops()
        val owner = Any()
        val first = ops.start("a", owner)
        val second = ops.start("b")
        assertTrue(first.id > 0)
        assertTrue(second.id > first.id)
        var hooks = 0
        first.onCancel { hooks++ }
        ops.cancel(first.id, "b")
        assertFalse("another token cannot cancel it", first.cancelled)
        assertTrue(ops.isRunning(owner))
        ops.cancel(first.id, "a")
        assertTrue(first.cancelled)
        assertEquals(1, hooks)
        first.onCancel { hooks++ }
        assertEquals("a hook added after the cancellation runs at once", 2, hooks)
        ops.cancel(first.id, "a")
        assertEquals("cancelling twice runs the hooks once", 2, hooks)
        expectFailure(XlsxErrorCodes.CANCELLED) { first.checkCancelled() }
        ops.finish(first)
        assertFalse(ops.isRunning(owner))
        assertNull(ops.get(first.id))
        ops.cancel(first.id, "a")
        ops.cancelToken("b")
        assertTrue(second.cancelled)
        val third = ops.start("c", owner)
        ops.cancelOwnedBy(owner)
        assertTrue(third.cancelled)
        val fourth = ops.start("d")
        ops.cancelAll()
        assertTrue(fourth.cancelled)
    }

    @Test
    fun `progress is throttled to one report per interval and the final one always passes`() {
        var now = 0L
        val throttle = ProgressThrottle(clock = { now })
        assertEquals(100L, XlsxContract.PROGRESS_THROTTLE_MS)
        assertTrue(throttle.ready())
        now = 99
        assertFalse(throttle.ready())
        assertTrue(throttle.ready(final = true))
        now = 198
        assertFalse(throttle.ready())
        now = 199
        assertTrue(throttle.ready())
    }

    @Test
    fun `the worker pool runs two operations at a time and queues the rest`() {
        val pool = WorkerPool()
        val release = CountDownLatch(1)
        val started = CountDownLatch(2)
        val finished = CountDownLatch(3)
        val peak = AtomicInteger()
        val running = AtomicInteger()
        repeat(3) {
            pool.submit {
                val now = running.incrementAndGet()
                peak.accumulateAndGet(now) { a, b -> maxOf(a, b) }
                started.countDown()
                release.await(10, TimeUnit.SECONDS)
                running.decrementAndGet()
                finished.countDown()
            }
        }
        assertTrue(started.await(10, TimeUnit.SECONDS))
        assertEquals(1, pool.queued)
        release.countDown()
        assertTrue(finished.await(10, TimeUnit.SECONDS))
        assertEquals(XlsxContract.MAX_CONCURRENT_OPERATIONS, peak.get())
    }

}
