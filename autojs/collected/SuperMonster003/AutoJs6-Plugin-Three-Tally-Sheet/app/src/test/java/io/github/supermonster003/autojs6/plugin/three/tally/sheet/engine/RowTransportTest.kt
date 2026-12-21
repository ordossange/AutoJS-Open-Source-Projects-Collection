package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.io.InputStream
import java.math.BigDecimal
import java.util.Date
import kotlin.random.Random

/**
 * JSON row chunks of roadmap D31 (host contract "Row Chunks"): values, dates, escapes, depth, malformed input and the
 * chunk limits. Test JSON is written with `'` for a quote, `@` for `$` and `~` for a backslash (see [j]).
 * zh-CN: 路线图 D31 的 JSON 行块 (宿主契约 "Row Chunks"): 取值, 日期, 转义, 嵌套深度, 格式错误的输入与块限制. 测试中的 JSON 用
 * `'` 表示引号, `@` 表示 `$`, `~` 表示反斜杠 (见 [j]).
 */
class RowTransportTest {

    private val backslash = 92.toChar()

    private val dateKey = XlsxContract.FIELD_DATE

    private fun j(text: String) = text.replace('\'', '"').replace('@', '$').replace('~', backslash)

    private fun encode(row: Any?, sheetRow: Int = 1) = String(RowJson.encodeRow(row, sheetRow), Charsets.UTF_8)

    private fun decode(text: String) = RowJson.decode(j(text).toByteArray(Charsets.UTF_8))

    private fun chunkOf(vararg rows: Any?) = "[" + rows.joinToString(",") { encode(it) } + "]"

    // Encoding. zh-CN: 编码.

    @Test
    fun `values encode like the host, integral numbers without a fraction`() {
        assertEquals(
            j("[null,'a',true,false,1,-2,7,-8,1.5,0,3,9007199254740991,9.007199254740992E15,1.0E20,'x',2.5,-1.0E-7]"),
            encode(
                listOf(
                    null, "a", true, false, 1, -2L, 7.toShort(), (-8).toByte(), 1.5, -0.0, 3.0, 9_007_199_254_740_991.0,
                    9_007_199_254_740_992.0, 1e20, 'x', 2.5f, -1e-7,
                ),
            ),
        )
        assertEquals(j("[1,['a',[]],{}]"), encode(arrayOf<Any?>(1, arrayOf("a", emptyList<Any>()), emptyMap<String, Any>())))
        assertEquals(j("[3,1,2]"), encode(linkedSetOf(3, 1, 2)))
    }

    @Test
    fun `dates encode as $d objects`() {
        assertEquals(
            j("[{'@d':1700000000000},{'@d':-5},{'@d':0.5}]"),
            encode(listOf(RowDate(1.7e12), Date(-5), RowDate(0.5))),
        )
    }

    @Test
    fun `objects keep their order, skip null keys and stringify other keys`() {
        val row = linkedMapOf<Any?, Any?>(
            "Item" to "Pen", "Qty" to 3, dateKey to "col", null to "dropped", 7 to true,
            "nested" to mapOf("a" to listOf(1, mapOf("b" to null))),
        )
        assertEquals(j("{'Item':'Pen','Qty':3,'@d':'col','7':true,'nested':{'a':[1,{'b':null}]}}"), encode(row))
    }

    @Test
    fun `strings escape quotes, backslashes, controls and lone surrogates`() {
        val emoji = String(Character.toChars(0x1F600))
        val text = buildString {
            append('"').append(backslash).append('/')
            listOf(8, 9, 10, 12, 13, 0, 31, 127, 0x2028).forEach { append(it.toChar()) }
            append(0x4E2D.toChar()).append(emoji)
            append(0xD800.toChar()).append('x').append(0xDC00.toChar()).append(0xDBFF.toChar())
        }
        val expected = j("['~'~~/~b~t~n~f~r~u0000~u001f") + 127.toChar() + 0x2028.toChar() + 0x4E2D.toChar() + emoji +
            j("~ud800x~udc00~udbff']")
        assertEquals(expected, encode(listOf(text)))
        assertEquals("a surrogate pair is written as one 4-byte sequence", 8, RowJson.encodeRow(listOf(emoji), 1).size)
        assertEquals(text, JSONArray(encode(listOf(text))).getString(0))
        assertEquals(listOf(listOf(text)), RowJson.decode(chunkOf(listOf(text)).toByteArray(Charsets.UTF_8)))
    }

    @Test
    fun `values a chunk cannot carry are INTERNAL defects with their path`() {
        fun message(row: Any?, sheetRow: Int) = expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.encodeRow(row, sheetRow) }.message
        assertEquals("INTERNAL: row 3 is null, not an array or an object", message(null, 3))
        assertEquals("INTERNAL: row 4 is a string, not an array or an object", message("x", 4))
        assertEquals("INTERNAL: row 5[1] is NaN; NaN and infinite numbers cannot be encoded", message(listOf(1, Double.NaN), 5))
        assertEquals(
            j("INTERNAL: row 6['a'][1] is a value of type Object, which a row chunk cannot carry"),
            message(mapOf("a" to listOf(1, Any())), 6),
        )
        assertEquals("INTERNAL: row 7[0] is Infinity; NaN and infinite numbers cannot be encoded", message(listOf(Float.POSITIVE_INFINITY), 7))
        assertEquals("INTERNAL: row 8[0] is an invalid date", message(listOf(RowDate(Double.NaN)), 8))
        assertEquals(
            "INTERNAL: row 9[0] is a number of type BigDecimal, which a row chunk cannot carry",
            message(listOf(BigDecimal.ONE), 9),
        )
        assertEquals("INTERNAL: row 10 is a value of type int[], not an array or an object", message(intArrayOf(1), 10))
        assertTrue(expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.encodeRow(null, 1) }.toBinderException() is IllegalStateException)
    }

    @Test
    fun `nesting stops at 64 levels with the row as level 1`() {
        fun nested(levels: Int): List<Any?> {
            var value: List<Any?> = emptyList()
            repeat(levels - 1) { value = listOf(value) }
            return value
        }
        val deepest = nested(RowJson.MAX_VALUE_DEPTH)
        assertEquals(listOf(deepest), RowJson.decode(chunkOf(deepest).toByteArray(Charsets.UTF_8)))
        expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.encodeRow(nested(RowJson.MAX_VALUE_DEPTH + 1), 2) }
        val tooDeep = "[" + "[".repeat(RowJson.MAX_VALUE_DEPTH + 1) + "]".repeat(RowJson.MAX_VALUE_DEPTH + 1) + "]"
        val failure = expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.decode(tooDeep.toByteArray(Charsets.UTF_8)) }
        assertEquals("INTERNAL: malformed row chunk: values are nested deeper than 64 levels", failure.message)
        val deepObject = "[" + "{'k':".repeat(RowJson.MAX_VALUE_DEPTH) + "1" + "}".repeat(RowJson.MAX_VALUE_DEPTH) + "]"
        decode(deepObject)
        expectFailure(XlsxErrorCodes.INTERNAL) { decode("[" + "{'k':".repeat(RowJson.MAX_VALUE_DEPTH + 1) + "1" + "}".repeat(RowJson.MAX_VALUE_DEPTH + 1) + "]") }
    }

    // Decoding. zh-CN: 解码.

    @Test
    fun `chunks decode to lists, maps, doubles, strings, booleans and null`() {
        val whitespace = "" + 9.toChar() + 10.toChar() + 13.toChar() + ' '
        val rows = decode("$whitespace[ [ null , true , false , 'a' , 0 , -0 , 1.5 , -2.5e-3 , 1E2 , 2E+1 , 9007199254740993 ] ,$whitespace{ 'a' : 1 } , [ ] , { } ]$whitespace")
        assertEquals(
            listOf(
                listOf(null, true, false, "a", 0.0, -0.0, 1.5, -0.0025, 100.0, 20.0, 9_007_199_254_740_992.0),
                mapOf("a" to 1.0), emptyList<Any?>(), emptyMap<String, Any?>(),
            ),
            rows,
        )
        assertTrue(rows[1] is LinkedHashMap<*, *>)
        assertEquals(emptyList<Any?>(), decode("[]"))
        assertEquals(emptyList<Any?>(), decode(" [ ] "))
    }

    @Test
    fun `escapes decode, including solidus and unicode escapes`() {
        val expected = "\"" + backslash + "/" + 8.toChar() + 12.toChar() + 10.toChar() + 13.toChar() + 9.toChar() + "AJ" +
            0x4E2D.toChar() + String(Character.toChars(0x1F600)) + 0xDFFF.toChar()
        assertEquals(listOf(listOf(expected)), decode("[['~'~~~/~b~f~n~r~t~u0041~u004A~u4e2d~ud83d~ude00~uDFFF']]"))
    }

    @Test
    fun `only a value position decodes $d as a date`() {
        assertEquals("row level: an ordinary column", listOf(mapOf(dateKey to 5.0)), decode("[{'@d':5}]"))
        assertEquals(listOf(listOf(RowDate(5.0), RowDate(-1500.0))), decode("[[{'@d':5},{ '@d' : -1.5e3 }]]"))
        assertEquals(listOf(mapOf("a" to RowDate(1.7e12))), decode("[{'a':{'@d':1700000000000}}]"))
        assertEquals(listOf(listOf(mapOf(dateKey to 5.0, "x" to 1.0))), decode("[[{'@d':5,'x':1}]]"))
        assertEquals(listOf(listOf(mapOf("x" to 1.0, dateKey to 5.0))), decode("[[{'x':1,'@d':5}]]"))
        assertEquals(listOf(listOf(mapOf(dateKey to "5"))), decode("[[{'@d':'5'}]]"))
        assertEquals(listOf(listOf(mapOf(dateKey to null))), decode("[[{'@d':null}]]"))
        assertEquals(listOf(listOf(mapOf(dateKey.uppercase() to 5.0))), decode("[[{'@D':5}]]"))
        val encoded = listOf(RowDate(1.7e12), Date(86_400_000L), mapOf("v" to RowDate(-0.5)))
        assertEquals(
            listOf(listOf(RowDate(1.7e12), RowDate(86_400_000.0), mapOf("v" to RowDate(-0.5)))),
            RowJson.decode(chunkOf(encoded).toByteArray(Charsets.UTF_8)),
        )
    }

    @Test
    fun `malformed chunks are INTERNAL`() {
        listOf(
            "", " ", "{}", "[1]", "['a']", "[null]", "[[1],]", "[[1]", "[[1]]x", "[[1]][]", "[[01]]", "[[1.]]", "[[.5]]", "[[-]]",
            "[[1e]]", "[[1e+]]", "[[+1]]", "[[tru]]", "[[nul]]", "[[True]]", "[['a]]", "[['~x']]", "[['~u12g4']]", "[['~u12']]",
            "[{1:2}]", "[{'a' 1}]", "[{'a':1,}]", "[{'a':1]", "[[1e999]]", "[[-1e999]]", "[[NaN]]", "[[Infinity]]", "[[1 2]]",
            "[[1]  [2]]", "[[ ]", "[{'@d':}]", "[[{'@d':5]]",
        ).forEach { text ->
            val failure = expectFailure(XlsxErrorCodes.INTERNAL) { decode(text) }
            assertTrue(text, failure.message!!.startsWith("INTERNAL: malformed row chunk: "))
        }
        val control = "[['a" + 1.toChar() + "']]"
        expectFailure(XlsxErrorCodes.INTERNAL) { decode(control) }
        val far = expectFailure(XlsxErrorCodes.INTERNAL) { decode("[[" + "1,".repeat(5_000) + "x]]") }
        assertEquals("offsets count across buffer refills", "INTERNAL: malformed row chunk: unexpected character at offset 10002", far.message)
    }

    @Test
    fun `chunks must be valid UTF-8`() {
        fun chunk(vararg middle: Int) = (byteArrayOf(0x5B, 0x5B, 0x22) + middle.map { it.toByte() }.toByteArray() + byteArrayOf(0x22, 0x5D, 0x5D))
        listOf(
            chunk(0xC3), chunk(0xC0, 0x80), chunk(0xED, 0xA0, 0x80), chunk(0xFF), chunk(0xF4, 0x90, 0x80, 0x80), chunk(0xE4, 0xB8),
        ).forEach { bytes ->
            val failure = expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.decode(bytes) }
            assertTrue(failure.message!!, failure.message!!.contains("not valid UTF-8"))
        }
        assertEquals(listOf(listOf(0x4E2D.toChar().toString())), RowJson.decode(chunk(0xE4, 0xB8, 0xAD)))
    }

    @Test
    fun `long strings survive buffer refills`() {
        val random = Random(2026)
        val rows = List(3) {
            listOf(buildString { repeat(10_000) { appendCodePoint(listOf(0x41, 0x4E2D, 0x1F600, 0xE9).random(random)) } })
        }
        assertEquals(rows, RowJson.decode(chunkOf(*rows.toTypedArray()).toByteArray(Charsets.UTF_8)))
    }

    @Test
    fun `announced chunk sizes are checked`() {
        val bytes = j("[[1]]garbage").toByteArray(Charsets.UTF_8)
        assertEquals("only the announced bytes are read", listOf(listOf(1.0)), RowJson.decode(bytes, 5))
        expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.decode(bytes, 12) }
        assertTrue(expectFailure(XlsxErrorCodes.IO_ERROR) { RowJson.decode(bytes, 13) }.message!!.contains("fewer than the 13 announced"))
        expectFailure(XlsxErrorCodes.INTERNAL) { RowJson.decode(bytes, 1) }
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { RowJson.decode(bytes, XlsxContract.MAX_CHUNK_BYTES + 1) }
        RowJson.requireChunkBytes(XlsxContract.MAX_CHUNK_BYTES)
        RowJson.requireChunkBytes(2)
    }

    @Test
    fun `read failures are IO_ERROR`() {
        val broken = object : InputStream() {
            override fun read(): Int = throw IOException("pipe closed")
        }
        val failure = expectFailure(XlsxErrorCodes.IO_ERROR) { RowJson.decode(broken) }
        assertEquals("IO_ERROR: cannot read the row chunk: pipe closed", failure.message)
        assertTrue(failure.cause is IOException)
    }

    @Test
    fun `random rows survive encoding, a reference JSON parser and decoding`() {
        val random = Random(31)
        repeat(400) { n ->
            val row: Any = if (random.nextBoolean()) randomList(random, 1) else randomMap(random, 1)
            val text = encode(row, n + 1)
            val reference = fromOrgJson(if (row is Map<*, *>) JSONObject(text) else JSONArray(text))
            assertEquals(text, plain(row), reference)
            assertEquals(text, expected(row), RowJson.decode("[$text]".toByteArray(Charsets.UTF_8)).single())
        }
    }

    // Chunking. zh-CN: 分块.

    @Test
    fun `an empty read has no chunks`() {
        val chunker = RowChunker(emptyList<NumberedRow>().iterator())
        assertFalse(chunker.hasNext())
        assertThrows(NoSuchElementException::class.java) { chunker.next() }
    }

    @Test
    fun `chunks close at ROW_CHUNK_ROWS and carry their sheet rows`() {
        val rows = (1..2_500).map { NumberedRow(it + 1, listOf(it, "r$it")) }
        val chunks = RowChunker(rows.iterator(), firstIndex = 3).asSequence().toList()
        assertEquals(listOf(3, 4, 5), chunks.map { it.index })
        assertEquals(listOf(1_000, 1_000, 500), chunks.map { it.rowCount })
        assertEquals(listOf(2, 1_002, 2_002), chunks.map { it.rowStart })
        assertEquals(listOf(1_001, 2_001, 2_501), chunks.map { it.lastRow })
        assertEquals((1..2_500).map { listOf(it.toDouble(), "r$it") }, chunks.flatMap { RowJson.decode(it.bytes) })
    }

    @Test
    fun `skipped sheet rows keep rowStart and lastRow exact`() {
        val rows = listOf(2, 5, 9).map { NumberedRow(it, listOf(it)) }
        val chunks = RowChunker(rows.iterator(), maxRows = 2).asSequence().toList()
        assertEquals(listOf(2 to 5, 9 to 9), chunks.map { it.rowStart to it.lastRow })
        assertEquals(listOf(2, 1), chunks.map { it.rowCount })
    }

    @Test
    fun `chunks close before the row that passes maxBytes`() {
        fun rows() = (1..5).map { NumberedRow(it, listOf("aaaa")) }.iterator()
        assertEquals(8, RowJson.encodeRow(listOf("aaaa"), 1).size)
        val exact = RowChunker(rows(), maxBytes = 19).asSequence().toList()
        assertEquals(listOf(2, 2, 1), exact.map { it.rowCount })
        assertEquals(listOf(19, 19, 10), exact.map { it.bytes.size })
        val tight = RowChunker(rows(), maxBytes = 18).asSequence().toList()
        assertEquals(List(5) { 1 }, tight.map { it.rowCount })
        assertEquals(List(5) { listOf(listOf("aaaa")) }, tight.map { RowJson.decode(it.bytes) })
    }

    @Test
    fun `a row above maxBytes travels alone and one above the hard limit fails`() {
        val big = listOf("a".repeat(26))
        assertEquals(30, RowJson.encodeRow(big, 1).size)
        val rows = listOf(listOf("aaaa"), big, listOf("aaaa"), listOf("aaaa")).mapIndexed { index, row -> NumberedRow(index + 1, row) }
        val chunks = RowChunker(rows.iterator(), maxBytes = 19, hardLimit = 40).asSequence().toList()
        assertEquals(listOf(1, 1, 2), chunks.map { it.rowCount })
        assertEquals(listOf(10, 32, 19), chunks.map { it.bytes.size })
        assertEquals(listOf(1, 2, 3), chunks.map { it.rowStart })

        val atLimit = listOf("a".repeat(34))
        assertEquals(1, RowChunker(listOf(NumberedRow(1, atLimit)).iterator(), maxBytes = 19, hardLimit = 40).next().rowCount)
        val tooBig = listOf(NumberedRow(1, listOf("aaaa")), NumberedRow(7, listOf("a".repeat(36))))
        val chunker = RowChunker(tooBig.iterator(), maxBytes = 19, hardLimit = 40)
        assertEquals(1, chunker.next().rowCount)
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { chunker.next() }
        assertEquals("LIMIT_EXCEEDED: row 7 encodes to 40 bytes, above the 40 bytes ceiling of one chunk", failure.message)
    }

    @Test
    fun `the default limits let a row above ROW_CHUNK_BYTES travel alone`() {
        val huge = listOf("x".repeat(XlsxContract.ROW_CHUNK_BYTES + 100))
        val rows = listOf(listOf(1), huge, listOf(2)).mapIndexed { index, row -> NumberedRow(index + 1, row) }
        val chunks = RowChunker(rows.iterator()).asSequence().toList()
        assertEquals(listOf(1, 1, 1), chunks.map { it.rowCount })
        assertEquals(XlsxContract.ROW_CHUNK_BYTES + 106, chunks[1].bytes.size)
    }

    @Test
    fun `chunking pulls rows lazily and reports encoding defects`() {
        val endless = generateSequence(1) { it + 1 }.map { NumberedRow(it, listOf(it)) }.iterator()
        assertEquals(XlsxContract.ROW_CHUNK_ROWS, RowChunker(endless).next().rowCount)
        val failure = expectFailure(XlsxErrorCodes.INTERNAL) { RowChunker(listOf(NumberedRow(4, listOf(Double.NaN))).iterator()).next() }
        assertTrue(failure.message!!.startsWith("INTERNAL: row 4[0] is NaN"))
        assertThrows(IllegalArgumentException::class.java) { RowChunker(endless, maxRows = 0) }
        assertThrows(IllegalArgumentException::class.java) { RowChunker(endless, maxBytes = 1) }
        assertThrows(IllegalArgumentException::class.java) { RowChunker(endless, maxBytes = 100, hardLimit = 99) }
    }

    // Random values. zh-CN: 随机取值.

    private fun randomValue(random: Random, depth: Int): Any? = when (random.nextInt(if (depth < 4) 13 else 10)) {
        0 -> null
        1 -> random.nextBoolean()
        2 -> random.nextInt()
        3 -> random.nextLong()
        4 -> random.nextDouble(-1e6, 1e6)
        5 -> Double.fromBits(random.nextLong()).takeIf { it.isFinite() } ?: 0.25
        6 -> RowDate(random.nextLong(-10_000_000_000_000L, 10_000_000_000_000L).toDouble())
        7 -> random.nextFloat()
        8, 9 -> randomString(random)
        10 -> randomList(random, depth + 1)
        11 -> randomList(random, depth + 1).toTypedArray()
        else -> randomMap(random, depth + 1)
    }

    private fun randomList(random: Random, depth: Int): List<Any?> = List(random.nextInt(0, 6)) { randomValue(random, depth) }

    private fun randomMap(random: Random, depth: Int): Map<String, Any?> = LinkedHashMap<String, Any?>().apply {
        repeat(random.nextInt(0, 6)) {
            val key = randomString(random).let { if (it == dateKey) it + "_" else it }
            put(key, randomValue(random, depth))
        }
    }

    private fun randomString(random: Random): String = buildString {
        repeat(random.nextInt(0, 16)) {
            when (random.nextInt(8)) {
                0 -> append(random.nextInt(0, 0x20).toChar())
                1 -> append(listOf('"', backslash, '/', 0x7F.toChar(), 0x2028.toChar(), 0x2029.toChar()).random(random))
                2 -> appendCodePoint(random.nextInt(0x10000, 0x110000))
                3 -> append(random.nextInt(0xD800, 0xE000).toChar())
                4 -> append(random.nextInt(0x4E00, 0xA000).toChar())
                5 -> append(random.nextInt(0xE000, 0x10000).toChar())
                else -> append(random.nextInt(0x20, 0x7F).toChar())
            }
        }
    }

    /** -0.0 encodes as `0`. zh-CN: -0.0 编码为 `0`. */
    private fun number(value: Double): Double = if (value == 0.0) 0.0 else value

    /** The value as a plain JSON parser sees it. zh-CN: 普通 JSON 解析器看到的值. */
    private fun plain(value: Any?): Any? = when (value) {
        null, is Boolean, is String -> value
        is Number -> number(value.toDouble())
        is RowDate -> mapOf(dateKey to number(value.epochMillis))
        is List<*> -> value.map { plain(it) }
        is Array<*> -> value.map { plain(it) }
        is Map<*, *> -> value.entries.associate { (k, v) -> k.toString() to plain(v) }
        else -> error("unexpected $value")
    }

    /** The value as [RowJson.decode] answers it; [rowLevel] maps stay maps. zh-CN: [RowJson.decode] 答复的值. */
    private fun expected(value: Any?, rowLevel: Boolean = true): Any? = when (value) {
        null, is Boolean, is String -> value
        is Number -> number(value.toDouble())
        is RowDate -> RowDate(number(value.epochMillis))
        is List<*> -> value.map { expected(it, false) }
        is Array<*> -> value.map { expected(it, false) }
        is Map<*, *> -> value.entries.associate { (k, v) -> k.toString() to expected(v, false) }.also { check(rowLevel || it.keys.firstOrNull() != dateKey) }
        else -> error("unexpected $value")
    }

    private fun fromOrgJson(value: Any?): Any? = when {
        value == null || value == JSONObject.NULL -> null
        value is JSONArray -> (0 until value.length()).map { fromOrgJson(value.get(it)) }
        value is JSONObject -> value.keys().asSequence().toList().associateWith { fromOrgJson(value.get(it)) }
        value is Number -> number(value.toDouble())
        else -> value
    }

}
