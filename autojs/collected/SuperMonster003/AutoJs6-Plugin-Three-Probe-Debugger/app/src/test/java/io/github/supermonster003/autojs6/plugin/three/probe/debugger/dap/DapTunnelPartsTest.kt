package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Splitting of tunnel payloads (roadmap P3.6, decision T113): UTF-8 part sizes, no cut surrogate pair, and the
 * UTF-8 length the reassembly limit uses.
 * zh-CN: 隧道载荷的分片 (路线图 P3.6, 决策 T113): 分片的 UTF-8 大小, 不拆开代理对, 以及重组上限所用的 UTF-8 长度.
 */
class DapTunnelPartsTest {

    @Test
    fun shortTextsAreOnePart() {
        assertEquals(listOf(""), DapTunnelParts.split("").map { it.text })
        val single = DapTunnelParts.split("{\"seq\":1}")
        assertEquals(1, single.size)
        assertEquals(9, single.single().bytes)
    }

    @Test
    fun partsRespectTheByteLimitAndJoinBack() {
        val text = buildString {
            repeat(5_000) {
                append('a')
                append('é')
                append('调')
                append("🐞")
            }
        }
        for (limit in listOf(4, 5, 7, 64, 1_000)) {
            val parts = DapTunnelParts.split(text, limit)
            assertEquals("limit $limit joins back", text, parts.joinToString("") { it.text })
            assertTrue("limit $limit", parts.all { it.bytes in 1..limit })
            parts.forEach { part ->
                assertEquals(part.text.toByteArray(Charsets.UTF_8).size, part.bytes)
                assertTrue("no lone high surrogate at the end", !Character.isHighSurrogate(part.text.last()))
                assertTrue("no lone low surrogate at the start", !Character.isLowSurrogate(part.text.first()))
            }
            assertEquals(text.toByteArray(Charsets.UTF_8).size.toLong(), parts.sumOf { it.bytes.toLong() })
        }
    }

    @Test
    fun theDefaultPartIs64KiB() {
        assertEquals(64 * 1024, DapTunnelParts.PART_BYTES)
        val parts = DapTunnelParts.split("x".repeat(3 * DapTunnelParts.PART_BYTES + 1))
        assertEquals(listOf(65_536, 65_536, 65_536, 1), parts.map { it.bytes })
        assertThrows(IllegalArgumentException::class.java) { DapTunnelParts.split("x", 3) }
    }

    @Test
    fun utf8LengthCountsLoneSurrogatesAsThreeBytes() {
        assertEquals(0L, DapTunnelParts.utf8Length(""))
        assertEquals(1L + 2L + 3L + 4L, DapTunnelParts.utf8Length("aé调🐞"))
        assertEquals(3L, DapTunnelParts.utf8Length("\ud83d"))
        assertEquals(6L, DapTunnelParts.utf8Length("\udc1e\ud83d"))
    }

}
