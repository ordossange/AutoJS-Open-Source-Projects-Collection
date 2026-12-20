package io.github.supermonster003.autojs6.toolsample.ktsample

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.io.OutputStream

/** The parts of the tools that need no Android: digests, line splitting and thumbnail sizes. */
class ToolLogicTest {

    @Test
    fun digestsMatchTheKnownVectors() {
        val digests = HashTool.digest("abc".byteInputStream(), listOf("md5", "sha1", "sha256"), checkpoint = {})
        assertEquals(3L, digests.bytes)
        assertEquals("900150983cd24fb0d6963f7d28e17f72", digests.hex["md5"])
        assertEquals("a9993e364706816aba3e25717850c26c9cd0d89d", digests.hex["sha1"])
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", digests.hex["sha256"])
    }

    @Test
    fun digestsCanBeLimitedToSomeAlgorithms() {
        val digests = HashTool.digest("".byteInputStream(), listOf("sha1"), checkpoint = {})
        assertEquals(setOf("sha1"), digests.hex.keys)
        assertNull(digests.hex["md5"])
    }

    @Test
    fun linesAreSplitIntoPartsAndExistingPartsAreSkipped() {
        val written = LinkedHashMap<String, ByteArrayOutputStream>()
        val stats = SplitTool.split(
            reader = "a\r\nb\nc\nd\ne".reader().buffered(),
            linesPerFile = 2,
            nameOf = { "part-$it.txt" },
            open = { name -> if (name == "part-2.txt") null else ByteArrayOutputStream().also { written[name] = it } as OutputStream },
            checkpoint = {},
        )
        assertEquals(5L, stats.lines)
        assertEquals(3, stats.parts)
        assertEquals(2, stats.written)
        assertEquals(listOf("part-1.txt", "part-3.txt"), written.keys.toList())
        assertEquals("a\nb\n", written.getValue("part-1.txt").toString(Charsets.UTF_8))
        assertEquals("e\n", written.getValue("part-3.txt").toString(Charsets.UTF_8))
    }

    @Test
    fun thumbnailsFitTheLongestSideAndNeverGrow() {
        assertEquals(256 to 144, ThumbnailTool.fit(1920, 1080, 256))
        assertEquals(144 to 256, ThumbnailTool.fit(1080, 1920, 256))
        assertEquals(100 to 50, ThumbnailTool.fit(100, 50, 256))
        assertEquals(1 to 256, ThumbnailTool.fit(10, 4000, 256))
        assertEquals(4, ThumbnailTool.sampleSize(1920, 1080, 256))
        assertEquals(1, ThumbnailTool.sampleSize(300, 200, 256))
    }
}
