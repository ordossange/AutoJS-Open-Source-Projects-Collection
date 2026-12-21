package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ReadRequest
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Ops
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.CsvFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.StringReader
import java.nio.charset.Charset

/**
 * The csv engine of roadmap P2.6: encoding detection (UTF-8 with and without a mark, GBK, GB18030, UTF-16LE), delimiter
 * sniffing (comma, semicolon, tab, pipe), the lenient RFC 4180 parser (quoted line breaks, irregular rows), the writer,
 * `csvRecode` with cancellation, and `sniff` on stream heads. The 100 MB streaming check is in `MemoryPeakTest`.
 * zh-CN: 路线图 P2.6 的 csv 引擎: 编码探测 (带与不带标记的 UTF-8, GBK, GB18030, UTF-16LE), 分隔符嗅探 (逗号, 分号, tab, 竖线), 宽松的
 * RFC 4180 解析器 (引号内换行, 不规则行), 写出器, 可取消的 `csvRecode`, 以及对流开头的 `sniff`. 100 MB 流式检查在 `MemoryPeakTest`.
 */
class CsvEngineTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val gb18030: Charset = Charset.forName("GB18030")

    private val cr = CsvFixtures.CR
    private val lf = CsvFixtures.LF
    private val crlf = CsvFixtures.CRLF
    private val tab = CsvFixtures.TAB

    private var files = 0

    private fun open(bytes: ByteArray, extension: String = "csv", encoding: String? = null): Book {
        val file = temp.newFile("text-${++files}.$extension").apply { writeBytes(bytes) }
        return BookOpener.open(file, BookOpener.Request(displayName = file.name, encoding = encoding))
    }

    private fun rows(book: Book, vararg entries: Pair<String, Any?>): List<Any?> {
        val options = XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))
        return RowPages().use { RowJson.decode(it.read(book, ReadRequest.of(options, book.limits)).chunk.bytes) }
    }

    /** [FixtureData.SALES] as a csv reads it with the default parse (numbers, no booleans). zh-CN: 按默认解析 (数字, 不含布尔) 读取的 csv 形式. */
    private val salesRows = listOf(
        listOf("Item", "Quantity", "Price", "Paid", "Date"),
        listOf("Apple", 12.0, 3.5, "TRUE", 45_000.0),
        listOf("Banana", 30.0, 1.25, "FALSE", 45_001.0),
        listOf("橙子", 8.0, 4.0, "TRUE", 45_002.0),
        listOf("Total", 50.0, 111.5, null, null),
    )

    private val chineseRows = CsvFixtures.CHINESE.map { row -> row.map { value -> if (value is Number) value.toDouble() else value?.toString()?.ifEmpty { null } } }

    private fun info(book: Book) = book.info().let { Triple(it["encoding"], it["delimiter"], it["hasBom"]) }

    @Test
    fun `utf-8 with and without a mark reads the same rows`() {
        open(CsvFixtures.utf8Bom()).use { book ->
            assertEquals(Triple("UTF-8", ",", true), info(book))
            assertEquals(salesRows, rows(book))
        }
        open(CsvFixtures.delimited(FixtureData.SALES).toByteArray(Charsets.UTF_8)).use { book ->
            assertEquals(Triple("UTF-8", ",", false), info(book))
            assertEquals(salesRows, rows(book))
            assertEquals("parseBooleans turns TRUE / FALSE into booleans", listOf(true, false, true, null), rows(book, XlsxContract.KEY_PARSE_BOOLEANS to true).drop(1).map { (it as List<*>)[3] })
            assertEquals("parseNumbers false keeps the text", "12", (rows(book, XlsxContract.KEY_PARSE_NUMBERS to false)[1] as List<*>)[1])
        }
    }

    @Test
    fun `gbk and gb18030 text is detected and decoded`() {
        open(CsvFixtures.gbk()).use { book ->
            assertEquals(Triple("GB18030", ",", false), info(book))
            assertEquals(chineseRows, rows(book))
        }
        val rare = CsvFixtures.CHINESE + listOf(listOf("𠀀字", 1, 2.5, "䶮", "四字节编码的生僻字"))
        val bytes = CsvFixtures.delimited(rare).toByteArray(gb18030)
        open(bytes).use { book ->
            assertEquals("GB18030", info(book).first)
            assertEquals(listOf("𠀀字", 1.0, 2.5, "䶮", "四字节编码的生僻字"), rows(book).last())
        }
        open(CsvFixtures.gbk(), encoding = "GBK").use { book ->
            assertEquals("a named encoding wins over detection", chineseRows, rows(book))
        }
    }

    @Test
    fun `utf-16le with a mark and tabs reads as Excel's unicode text`() {
        open(CsvFixtures.utf16le(), extension = "txt").use { book ->
            assertEquals(Triple("UTF-16LE", tab, true), info(book))
            assertEquals(salesRows, rows(book))
        }
        val unmarked = CsvFixtures.delimited(FixtureData.SALES, tab).toByteArray(Charsets.UTF_16LE)
        open(unmarked, extension = "tsv").use { book ->
            assertEquals(Triple("UTF-16LE", tab, false), info(book))
            assertEquals(XlsxContract.FORMAT_TSV, book.format)
            assertEquals(salesRows, rows(book))
        }
    }

    @Test
    fun `semicolons, tabs and pipes are sniffed and quoted delimiters do not count`() {
        open(CsvFixtures.semicolon()).use { book ->
            assertEquals(";", info(book).second)
            assertEquals(
                listOf(listOf("Item", "Price", "Note"), listOf("Apple", "3,5", "fresh"), listOf("Banana", "1,25", "a;b"), listOf("Orange", 4.0, null)),
                rows(book),
            )
        }
        open(CsvFixtures.delimited(FixtureData.SALES, tab).toByteArray(Charsets.UTF_8), extension = "tsv").use { book ->
            assertEquals(tab, info(book).second)
            assertEquals(salesRows, rows(book))
        }
        assertEquals('|', DelimiterSniffer.sniff("a|b|c${lf}1|2|3${lf}4|5|6$lf", complete = true).delimiter)
        val quoted = "\"a,b\";c${lf}\"d,e\";f${lf}\"g,h\";i$lf"
        assertEquals(';', DelimiterSniffer.sniff(quoted, complete = true).delimiter)
        val single = DelimiterSniffer.sniff("one${lf}two${lf}three$lf", complete = true)
        assertEquals(',', single.delimiter)
        assertEquals(0.0, single.confidence, 0.0)
        assertEquals("a truncated last record of a partial sample is left out", ',', DelimiterSniffer.sniff("a,b${lf}c,d${lf}e;f;g;h", complete = false).delimiter)
    }

    @Test
    fun `quoted line breaks, quotes and irregular rows survive parsing`() {
        open(CsvFixtures.quotedNewlines()).use { book ->
            assertEquals(
                listOf(
                    listOf("Key", "Value"),
                    listOf("empty", null),
                    listOf("multi line", "first line${lf}second line"),
                    listOf("quote", "say \"hi\""),
                    listOf("crlf", "first${crlf}second"),
                    listOf("cr", "first${cr}second"),
                    listOf("quotes only", "\"\""),
                ),
                rows(book),
            )
        }
        val parser = Rfc4180Parser(StringReader("a\"b,\"cd\"ef,g${cr}${cr}h,\"open${lf}end"), ',')
        assertEquals(listOf("a\"b", "cdef", "g"), parser.next())
        assertEquals(1, parser.row)
        assertEquals("an empty line keeps the row numbers in step", emptyList<String>(), parser.next())
        assertEquals(listOf("h", "open${lf}end"), parser.next())
        assertEquals(3, parser.row)
        assertEquals(null, parser.next())
        assertEquals("the quote left open at the end counts", 1, parser.warnings)
        Rfc4180Parser(StringReader("\"${"x".repeat(100)}"), ',', maxFieldChars = 64).use { long ->
            expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { long.next() }
        }
    }

    @Test
    fun `the encoding detector reads marks, ascii, utf-8, unmarked utf-16 and chardet answers`() {
        fun detect(bytes: ByteArray, complete: Boolean = true) = EncodingDetector.detect(bytes, bytes.size, complete).let { Triple(it.name, it.bomLength, it.confidence) }
        assertEquals(Triple("UTF-8", 3, 1.0), detect(CsvFixtures.utf8Bom()))
        assertEquals(Triple("UTF-16LE", 2, 1.0), detect(CsvFixtures.utf16le()))
        assertEquals(Triple("UTF-16BE", 2, 1.0), detect(byteArrayOf(0xFE.toByte(), 0xFF.toByte(), 0, 0x41)))
        assertEquals(Triple("UTF-8", 0, 1.0), detect("plain,ascii$crlf".toByteArray(Charsets.US_ASCII)))
        assertEquals(Triple("UTF-8", 0, 0.99), detect("名称,数量$crlf".toByteArray(Charsets.UTF_8)))
        assertEquals(Triple("UTF-16LE", 0, 0.9), detect(CsvFixtures.delimited(FixtureData.SALES).toByteArray(Charsets.UTF_16LE)))
        assertEquals(Triple("UTF-16BE", 0, 0.9), detect(CsvFixtures.delimited(FixtureData.SALES).toByteArray(Charsets.UTF_16BE)))
        assertEquals(Triple("GB18030", 0, 0.8), detect(CsvFixtures.gbk()))
        val cut = "名称,数量".toByteArray(Charsets.UTF_8).let { it.copyOf(it.size - 1) }
        assertEquals("a sequence cut by the end of a partial sample is still utf-8", "UTF-8", detect(cut, complete = false).first)
    }

    /** Roadmap appendix D Q42 (b). zh-CN: 路线图附录 D Q42 (b). */
    @Test
    fun `short text that is not utf-8 and that chardet cannot place falls back to the default csv encoding`() {
        val short = "名称,数量${lf}苹果,12${lf}香蕉,300$lf".toByteArray(gb18030)
        assertEquals(27, short.size)
        val detected = EncodingDetector.detect(short, short.size, complete = true)
        assertEquals(Triple("GB18030", 0, EncodingDetector.CONFIDENCE_FALLBACK), Triple(detected.name, detected.bomLength, detected.confidence))
        val expected = listOf(listOf("名称", "数量"), listOf("苹果", 12.0), listOf("香蕉", 300.0))
        open(short).use { book ->
            assertEquals("GB18030", info(book).first)
            assertEquals(expected, rows(book))
        }
        val utf8 = "名,1$lf".toByteArray(Charsets.UTF_8)
        assertEquals("very short valid utf-8 stays utf-8", "UTF-8" to EncodingDetector.CONFIDENCE_UTF8, EncodingDetector.detect(utf8, utf8.size, true).let { it.name to it.confidence })
        open(short, encoding = "UTF-8").use { book -> assertEquals("a named encoding is not replaced", "UTF-8", info(book).first) }
        open(short, encoding = "GBK").use { book -> assertEquals(expected, rows(book)) }
        val replaced = EncodingDetector.defaultEncoding
        try {
            EncodingDetector.defaultEncoding = { Charset.forName("Big5") }
            assertEquals("the source of the default is replaceable (P4.1)", "Big5", EncodingDetector.detect(short, short.size, true).name)
            EncodingDetector.defaultEncoding = { error("settings unavailable") }
            assertEquals("a failing source falls back to GB18030", "GB18030", EncodingDetector.detect(short, short.size, true).name)
        } finally {
            EncodingDetector.defaultEncoding = replaced
        }
    }

    @Test
    fun `the writer quotes what needs quotes, writes marks and replaces what the encoding cannot hold`() {
        fun write(charset: Charset = Charsets.UTF_8, bom: Boolean = true, quoteAll: Boolean = false, lineEnd: String = CsvWriter.CRLF, records: List<List<String?>>): Pair<ByteArray, CsvWriter> {
            val output = ByteArrayOutputStream()
            val writer = CsvWriter(output, charset, ',', bom, quoteAll, lineEnd)
            writer.use { records.forEach(it::writeRecord) }
            return output.toByteArray() to writer
        }
        val (bytes, writer) = write(records = listOf(listOf("a", "b,c", "say \"hi\"", "line${lf}break", " padded", null, "")))
        assertTrue(writer.bomWritten)
        assertArrayEquals(CsvFixtures.UTF8_BOM, bytes.copyOf(3))
        assertEquals("a,\"b,c\",\"say \"\"hi\"\"\",\"line${lf}break\",\" padded\",,$crlf", String(bytes, 3, bytes.size - 3, Charsets.UTF_8))
        assertEquals(1L, writer.records)

        val (all, _) = write(bom = false, quoteAll = true, lineEnd = lf, records = listOf(listOf("a", "1"), listOf("b", null)))
        assertEquals("\"a\",\"1\"$lf\"b\",$lf", String(all, Charsets.UTF_8))

        val (gbk, gbkWriter) = write(charset = CsvFixtures.GBK, records = listOf(listOf("苹果", "🍊")))
        assertFalse("no mark outside Unicode", gbkWriter.bomWritten)
        assertEquals(1, gbkWriter.replaced)
        assertEquals("苹果,?$crlf", String(gbk, CsvFixtures.GBK))

        val (utf16, utf16Writer) = write(charset = Charsets.UTF_16, bom = false, records = listOf(listOf("a")))
        assertEquals("plain UTF-16 is written as UTF-16LE with a mark", Charsets.UTF_16LE, utf16Writer.charset)
        assertArrayEquals(CsvFixtures.UTF16LE_BOM + "a$crlf".toByteArray(Charsets.UTF_16LE), utf16)
    }

    @Test
    fun `csvRecode converts the encoding and the delimiter and stops when cancelled`() {
        val output = ByteArrayOutputStream()
        var progress = 0L
        val result = CsvRecode.run(
            CsvFixtures.gbk().inputStream(),
            output,
            CsvRecode.Request(format = null, sourceEncoding = null, encoding = "UTF-8", delimiter = ";", bom = true),
            null,
        ) { progress = it }
        assertEquals("GB18030", result.source.encoding.name)
        assertEquals("UTF-8", result.encoding)
        assertEquals(';', result.delimiter)
        assertTrue(result.bom)
        assertEquals(CsvFixtures.CHINESE.size.toLong(), result.records)
        assertEquals(5, result.columns)
        assertEquals(CsvFixtures.gbk().size.toLong(), progress)
        open(output.toByteArray()).use { book ->
            assertEquals(Triple("UTF-8", ";", true), info(book))
            assertEquals(chineseRows, rows(book))
        }

        val back = ByteArrayOutputStream()
        CsvRecode.run(output.toByteArray().inputStream(), back, CsvRecode.Request(null, null, "GBK", ",", bom = true), null)
        assertArrayEquals("GBK has no mark and the round trip gives the source bytes", CsvFixtures.gbk(), back.toByteArray())

        val ops = Ops()
        val op = ops.start("t")
        ops.cancel(op.id, "t")
        expectFailure(XlsxErrorCodes.CANCELLED) {
            CsvRecode.run(CsvFixtures.utf8Bom().inputStream(), ByteArrayOutputStream(), CsvRecode.Request(null, null, null, null, true), op)
        }
    }

    @Test
    fun `sniff tells workbooks from text by the head of a stream`() {
        fun sniff(bytes: ByteArray, name: String?) = FormatSniffer.sniffHead(bytes, bytes.size, null, name).format
        assertEquals(XlsxContract.FORMAT_XLSX, sniff(XlsxFixtures.bytes(XlsxFixtures.minimal()), null))
        assertEquals(XlsxContract.FORMAT_XLSM, sniff(XlsxFixtures.xlsm(), null))
        assertEquals(XlsxContract.FORMAT_XLS, sniff(XlsxFixtures.bytes(XlsxFixtures.minimal(XlsxContract.FORMAT_XLS)), null))
        assertEquals(XlsxContract.FORMAT_CSV, sniff(CsvFixtures.utf8Bom(), "data.txt"))
        assertEquals(XlsxContract.FORMAT_TSV, sniff(CsvFixtures.utf16le(), "data.TSV"))
        val sample = CsvText.sample(CsvFixtures.semicolon().inputStream())
        assertTrue(sample.complete)
        val dialect = CsvText.dialect(sample, XlsxContract.FORMAT_CSV, null, null)
        assertEquals(';', dialect.delimiter)
        assertEquals("UTF-8", dialect.encoding.name)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { CsvText.delimiter("ab") }
        assertEquals('\t', CsvText.delimiter("${92.toChar()}t"))
    }

}
