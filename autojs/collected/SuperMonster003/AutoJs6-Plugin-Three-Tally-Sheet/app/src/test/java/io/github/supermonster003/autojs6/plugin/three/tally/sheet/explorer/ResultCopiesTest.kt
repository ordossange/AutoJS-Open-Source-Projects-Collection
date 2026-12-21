package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.File
import java.io.IOException
import java.io.InputStream

/**
 * The read-only result copies of the file manager tools without all files access (appendix D Q70 (b), D177 - D179):
 * one folder per copy under the run folder, the name of the result kept safe for the cache, a skipped copy on an
 * unreadable result or a full cache, a cancellation that stops the run without leaving a partial copy, and [discard]
 * for a failed run. The host session, the screen and the viewer are covered by the device tests.
 * zh-CN: 没有所有文件访问权限时文件管理器工具结果的只读副本 (附录 D Q70 (b), D177 - D179): 每个副本在执行目录下占一个文件夹, 结果名称转为
 * 缓存中安全的文件名, 结果读取失败或缓存空间不足时跳过副本, 取消时中止执行且不留下不完整的副本, 以及执行失败时的 [discard]. 宿主会话,
 * 界面与查看器由设备测试覆盖.
 */
class ResultCopiesTest {

    @get:Rule
    val temporary = TemporaryFolder()

    @Test
    fun `every copy keeps the bytes and the name of its result in a folder of its own`() {
        val copies = ResultCopies(File(temporary.root, "results-1"))
        val bytes = ByteArray(200_000) { (it % 251).toByte() }
        val first = copies.copy(ByteArrayInputStream(bytes), bytes.size.toLong(), "book-converted.xlsx", null)!!
        val second = copies.copy(ByteArrayInputStream(bytes), -1, "book-converted.xlsx", null)!!
        assertEquals("book-converted.xlsx", first.name)
        assertEquals("book-converted.xlsx", second.name)
        assertNotEquals(first.parentFile, second.parentFile)
        assertEquals(copies.dir, first.parentFile!!.parentFile)
        assertArrayEquals(bytes, first.readBytes())
        assertArrayEquals(bytes, second.readBytes())

        copies.discard()
        assertFalse(copies.dir.exists())
    }

    @Test
    fun `a name the file system cannot take is made safe`() {
        assertEquals("a_b_c.csv", ResultCopies.safeName("a/b\\c.csv"))
        assertEquals("q_s_ _x_.xlsx", ResultCopies.safeName("q?s* <x>.xlsx"))
        assertEquals("tab_.csv", ResultCopies.safeName("tab\t.csv"))
        assertEquals("result", ResultCopies.safeName("  "))
        assertEquals(120, ResultCopies.safeName("x".repeat(300) + ".xlsx").length)
        assertEquals("销售-converted.xlsx", ResultCopies.safeName("销售-converted.xlsx"))
    }

    @Test
    fun `an unreadable result or a full cache skips the copy only`() {
        val copies = ResultCopies(File(temporary.root, "results-2"))
        val broken = object : InputStream() {
            override fun read(): Int = throw IOException("the pipe broke")

            override fun read(b: ByteArray, off: Int, len: Int): Int = throw IOException("the pipe broke")
        }
        assertNull(copies.copy(broken, 10, "a.csv", null))
        assertNull(copies.copy(ByteArrayInputStream(ByteArray(1)), Long.MAX_VALUE - ResultCopies.RESERVE_BYTES, "b.csv", null))
        assertEquals("no partial copy is left", emptyList<String>(), copies.dir.list().orEmpty().toList())
        assertTrue(copies.copy(ByteArrayInputStream(ByteArray(3)), 3, "c.csv", null)!!.isFile)
    }

    @Test
    fun `a cancellation stops the copy and leaves nothing behind`() {
        val copies = ResultCopies(File(temporary.root, "results-3"))
        val op = Op(1, "explorer-test", this)
        val input = object : InputStream() {
            private var served = 0

            override fun read(): Int = throw UnsupportedOperationException()

            override fun read(b: ByteArray, off: Int, len: Int): Int {
                // The run is cancelled while the copy is under way. zh-CN: 复制进行中执行被取消.
                if (++served == 2) op.cancel()
                return len
            }
        }
        val failure = assertThrows(XlsxFailure::class.java) { copies.copy(input, -1, "big.csv", op) }
        assertEquals(XlsxErrorCodes.CANCELLED, failure.code)
        assertEquals(emptyList<String>(), copies.dir.list().orEmpty().toList())
    }

}
