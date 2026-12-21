package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

/**
 * Header naming of object rows (host contract "Row Chunks", roadmap D34).
 * zh-CN: 对象行的表头命名 (宿主契约 "Row Chunks", 路线图 D34).
 */
class HeaderMapperTest {

    @Test
    fun `distinct names stay as they are`() {
        assertEquals(listOf("Item", "Quantity", "单价"), HeaderMapper.names(listOf("Item", "Quantity", "单价")))
        assertEquals(emptyList<String>(), HeaderMapper.names(emptyList()))
    }

    @Test
    fun `duplicates take the first free suffix from _2`() {
        assertEquals(listOf("a", "a_2", "a_3"), HeaderMapper.names(listOf("a", "a", "a")))
        assertEquals(listOf("a", "a_2", "a_3"), HeaderMapper.names(listOf("a", "a_2", "a")))
        assertEquals(listOf("a_2", "a", "a_3"), HeaderMapper.names(listOf("a_2", "a", "a")))
        assertEquals("names are case sensitive", listOf("A", "a"), HeaderMapper.names(listOf("A", "a")))
    }

    @Test
    fun `the n-th blank name becomes __EMPTY_n`() {
        assertEquals(
            listOf("__EMPTY_1", "x", "__EMPTY_2", "__EMPTY_3", "y"),
            HeaderMapper.names(listOf(null, "x", "", " ", "y")),
        )
        assertEquals(listOf("__EMPTY_1", "__EMPTY_1_2"), HeaderMapper.names(listOf("__EMPTY_1", null)))
        assertEquals(" a ", HeaderMapper.names(listOf(" a ")).single())
    }

    @Test
    fun `random headers always map to unique keys of the same length`() {
        val random = Random(20261112)
        repeat(200) {
            val header = List(random.nextInt(0, 40)) {
                when (random.nextInt(5)) {
                    0 -> null
                    1 -> ""
                    2 -> "a_" + random.nextInt(2, 5)
                    else -> listOf("a", "b", "__EMPTY_1")[random.nextInt(3)]
                }
            }
            val names = HeaderMapper.names(header)
            assertEquals(header.size, names.size)
            assertEquals(names.size, names.toSet().size)
            header.forEachIndexed { index, raw ->
                val name = names[index]
                if (raw.isNullOrBlank()) {
                    assertTrue(name, name.startsWith(HeaderMapper.EMPTY_PREFIX))
                } else {
                    assertTrue("$raw -> $name", name == raw || name.startsWith(raw + "_"))
                    if (raw !in names.subList(0, index)) assertEquals("a free name stays", raw, name)
                }
            }
        }
    }

}
