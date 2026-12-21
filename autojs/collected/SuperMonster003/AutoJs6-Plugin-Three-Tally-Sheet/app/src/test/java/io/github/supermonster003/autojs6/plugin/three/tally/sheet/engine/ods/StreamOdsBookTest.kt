package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RawRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import org.apache.poi.ss.usermodel.DateUtil
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.time.LocalDateTime
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * The streaming ods reader (roadmap P7.4, D246): repeats are expanded where they hold content and cut at the xlsx sheet
 * size, cursors start inside repeated rows, merges, formulas, number formats, text, sheet names, hidden sheets and frozen
 * panes follow a full load, an encrypted workbook streams from a decrypted copy, and a stream agrees with a full load
 * value by value on both fixture flavours.
 * zh-CN: 流式 ods 读取器 (路线图 P7.4, D246): 含内容的重复展开并截到 xlsx 工作表尺寸, 游标可从重复行内部开始, 合并, 公式, 数字格式, 文本, 工作表名称,
 * 隐藏工作表与冻结窗格与整载一致, 加密工作簿从解密副本流式读取, 两种口味的夹具上流式读取与整载逐值一致.
 */
class StreamOdsBookTest {

    @get:Rule
    val temp = TemporaryFolder()

    // ---------------------------------------------------------------- repeats

    @Test
    fun `repeated rows and columns with content expand while empty repeats give no rows`() {
        val file = ods(
            table(
                "Data",
                """<table:table-column table:number-columns-repeated="16384"/>""" +
                    """<table:table-row><table:table-cell office:value-type="float" office:value="1" table:number-columns-repeated="3"><text:p>1</text:p></table:table-cell><table:table-cell table:number-columns-repeated="16381"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="4"><table:table-cell table:number-columns-repeated="16384"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="2"><table:table-cell table:number-columns-repeated="2"/><table:table-cell office:value-type="string"><text:p>x</text:p></table:table-cell><table:table-cell table:number-columns-repeated="16381"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="1048569"><table:table-cell table:number-columns-repeated="16384"/></table:table-row>""",
            ),
        )
        stream(file).use { book ->
            val sheet = book.sheets.single()
            val rows = rows(book, sheet)
            assertEquals(listOf(1, 6, 7), rows.map { it.row })
            assertEquals(listOf(1, 2, 3), rows[0].cells.map { it.column })
            assertTrue(rows[0].cells.all { it.number == 1.0 && it.type == XlsxContract.CELL_TYPE_NUMBER })
            assertEquals(listOf("x"), rows[2].cells.map { it.string })
            assertEquals(3, rows[2].cells.single().column)
            assertEquals(CellRange(1, 1, 7, 3), sheet.used)
        }
        assertAgree(file)
    }

    @Test
    fun `content repeated beyond the 10,000 rows SODS skips is expanded`() {
        val file = ods(
            table(
                "Long",
                """<table:table-row table:number-rows-repeated="12000"><table:table-cell office:value-type="float" office:value="7" table:number-columns-repeated="2"/></table:table-row>""" +
                    """<table:table-row><table:table-cell office:value-type="string"><text:p>end</text:p></table:table-cell></table:table-row>""",
            ),
        )
        stream(file).use { book ->
            val sheet = book.sheets.single()
            val rows = rows(book, sheet)
            assertEquals(12_001, rows.size)
            assertEquals((1..12_001).toList(), rows.map { it.row })
            assertTrue(rows.dropLast(1).all { row -> row.cells.map { it.column } == listOf(1, 2) && row.cells.all { it.number == 7.0 } })
            assertEquals("end", rows.last().cells.single().string)
            assertEquals(CellRange(1, 1, 12_001, 2), sheet.used)
        }
    }

    @Test
    fun `cells beyond the xlsx sheet size are left out`() {
        val file = ods(
            table(
                "Edge",
                """<table:table-row table:number-rows-repeated="1048570"><table:table-cell/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="10"><table:table-cell table:number-columns-repeated="16380"/><table:table-cell office:value-type="float" office:value="2" table:number-columns-repeated="10"/></table:table-row>""" +
                    """<table:table-row><table:table-cell office:value-type="float" office:value="3"/></table:table-row>""",
            ),
        )
        stream(file).use { book ->
            val sheet = book.sheets.single()
            val rows = rows(book, sheet)
            assertEquals((1_048_571..1_048_576).toList(), rows.map { it.row })
            assertTrue(rows.all { row -> row.cells.map { it.column } == (16_381..16_384).toList() })
            assertEquals(CellRange(1_048_571, 16_381, 1_048_576, 16_384), sheet.used)
        }
    }

    @Test
    fun `a cursor from a later row starts inside a repeated row`() {
        val file = ods(
            table(
                "Rows",
                """<table:table-row><table:table-cell office:value-type="float" office:value="1"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="5"><table:table-cell office:value-type="float" office:value="2"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="3"><table:table-cell/></table:table-row>""" +
                    """<table:table-row><table:table-cell office:value-type="float" office:value="3"/></table:table-row>""",
            ),
        )
        stream(file).use { book ->
            val sheet = book.sheets.single()
            assertEquals(listOf(1, 2, 3, 4, 5, 6, 10), rows(book, sheet).map { it.row })
            assertEquals(listOf(4, 5, 6, 10), rows(book, sheet, fromRow = 4).map { it.row })
            assertEquals(listOf(10), rows(book, sheet, fromRow = 7).map { it.row })
            assertEquals(emptyList<Int>(), rows(book, sheet, fromRow = 11).map { it.row })
            assertEquals(2.0, book.cell(sheet, CellRef(5, 1))!!.number, 0.0)
            assertNull(book.cell(sheet, CellRef(8, 1)))
        }
        assertAgree(file)
    }

    // ---------------------------------------------------------------- layout

    @Test
    fun `spans of unrepeated rows become merges and covered cells keep their columns`() {
        val file = ods(
            table(
                "Merged",
                """<table:table-row><table:table-cell table:number-columns-spanned="2" table:number-rows-spanned="2" office:value-type="string"><text:p>m</text:p></table:table-cell><table:covered-table-cell/><table:table-cell office:value-type="float" office:value="3"/></table:table-row>""" +
                    """<table:table-row><table:covered-table-cell table:number-columns-repeated="2"/><table:table-cell office:value-type="float" office:value="4"/></table:table-row>""" +
                    """<table:table-row table:number-rows-repeated="2"><table:table-cell table:number-columns-spanned="3"/><table:table-cell office:value-type="float" office:value="5"/></table:table-row>""",
            ),
        )
        stream(file).use { book ->
            val sheet = book.sheets.single()
            assertEquals(listOf(CellRange(1, 1, 2, 2)), book.layout(sheet).merges)
            val cells = cells(book, sheet)
            assertEquals(setOf(1 to 1, 1 to 3, 2 to 3, 3 to 2, 4 to 2), cells.keys)
        }
        assertAgree(file)
    }

    @Test
    fun `frozen panes come from settings xml like a full load`() {
        val one = """<table:table-row><table:table-cell office:value-type="float" office:value="1"/></table:table-row>"""
        val file = ods(
            table("Frozen", one) + table("Split", one) + table("Plain", one),
            settings = settings(
                "Frozen" to listOf(2, 1, 2, 2),
                "Split" to listOf(1, 300, 0, 0),
            ),
        )
        stream(file).use { book ->
            val frozen = book.layout(book.sheets[0])
            assertEquals(2, frozen.freezeRows)
            assertEquals(1, frozen.freezeColumns)
            assertEquals(0, book.layout(book.sheets[1]).freezeColumns)
            assertEquals(0, book.layout(book.sheets[2]).freezeRows)
            assertNull(frozen.autoFilter)
        }
        assertAgree(file)
    }

    // ---------------------------------------------------------------- values

    @Test
    fun `formulas carry the converted text and keep cached values, errors and blanks`() {
        val file = ods(
            table(
                "Formulas",
                "<table:table-row>" +
                    """<table:table-cell office:value-type="float" office:value="2"/>""" +
                    """<table:table-cell table:formula="of:=[.A1]+1" office:value-type="float" office:value="3"/>""" +
                    """<table:table-cell table:formula="of:=1/0" office:value-type="string"><text:p>#DIV/0!</text:p></table:table-cell>""" +
                    """<table:table-cell table:formula="of:=ORG.OPENOFFICE.STYLE(&quot;x&quot;)" office:value-type="float" office:value="9"/>""" +
                    """<table:table-cell table:formula="of:=[.A1]*2"/>""" +
                    """<table:table-cell table:formula="of:=&quot;a&quot;&amp;&quot;b&quot;" office:value-type="string"><text:p>ab</text:p></table:table-cell>""" +
                    """<table:table-cell table:formula="of:=TRUE()" office:value-type="boolean" office:boolean-value="true"/>""" +
                    """<table:table-cell table:formula="of:=[Nope.A1]" office:value-type="float" office:value="5"/>""" +
                    "</table:table-row>",
            ),
        )
        stream(file).use { book ->
            val cells = rows(book, book.sheets.single()).single().cells.associateBy { it.column }
            assertNull(cells.getValue(1).formula)
            assertEquals("A1+1", cells.getValue(2).formula)
            assertEquals(3.0, cells.getValue(2).number, 0.0)
            assertEquals(XlsxContract.CELL_TYPE_ERROR, cells.getValue(3).type)
            assertEquals("#DIV/0!", cells.getValue(3).string)
            assertEquals("1/0", cells.getValue(3).formula)
            assertNull(cells.getValue(4).formula)
            assertEquals(9.0, cells.getValue(4).number, 0.0)
            assertTrue(cells.getValue(5).isBlank)
            assertEquals("A1*2", cells.getValue(5).formula)
            assertEquals("ab", cells.getValue(6).string)
            assertEquals("${Q}a$Q&${Q}b$Q", cells.getValue(6).formula)
            assertEquals(XlsxContract.CELL_TYPE_BOOLEAN, cells.getValue(7).type)
            assertEquals("TRUE()", cells.getValue(7).formula)
            assertEquals(5.0, cells.getValue(8).number, 0.0)
        }
        assertAgree(file)
    }

    @Test
    fun `dates, times, percentages and currencies get the number formats of a full load`() {
        val file = ods(
            table(
                "Kinds",
                "<table:table-row>" +
                    """<table:table-cell office:value-type="date" office:date-value="2026-11-20"/>""" +
                    """<table:table-cell office:value-type="date" office:date-value="2026-11-20T13:30:00"/>""" +
                    """<table:table-cell office:value-type="time" office:time-value="PT36H30M"/>""" +
                    """<table:table-cell office:value-type="percentage" office:value="0.25"/>""" +
                    """<table:table-cell office:value-type="currency" office:currency="EUR" office:value="12.5"/>""" +
                    """<table:table-cell office:value-type="percentage"><text:p>n/a</text:p></table:table-cell>""" +
                    """<table:table-cell office:value-type="float"><text:p>12</text:p></table:table-cell>""" +
                    "</table:table-row>",
            ),
        )
        stream(file).use { book ->
            val cells = rows(book, book.sheets.single()).single().cells.associateBy { it.column }
            assertEquals(DateUtil.getExcelDate(LocalDateTime.of(2026, 11, 20, 0, 0), false), cells.getValue(1).number, 0.0)
            assertEquals("yyyy-mm-dd", cells.getValue(1).formatString)
            assertEquals(DateUtil.getExcelDate(LocalDateTime.of(2026, 11, 20, 13, 30), false), cells.getValue(2).number, 0.0)
            assertEquals("yyyy-mm-dd hh:mm:ss", cells.getValue(2).formatString)
            assertEquals(131_400 / 86_400.0, cells.getValue(3).number, 0.0)
            assertEquals("[h]:mm:ss", cells.getValue(3).formatString)
            assertEquals(0.25, cells.getValue(4).number, 0.0)
            assertEquals("0.00%", cells.getValue(4).formatString)
            assertEquals(12.5, cells.getValue(5).number, 0.0)
            assertEquals("#,##0.00", cells.getValue(5).formatString)
            // A percentage without a number holds no value, its text is not read. zh-CN: 没有数值的百分比不持有值, 其文本不读取.
            assertNull(cells[6])
            assertEquals("12", cells.getValue(7).string)
        }
        assertAgree(file)
    }

    @Test
    fun `numbers are read exactly`() {
        val values = listOf("1E+20", "0.1", "-2.5e-3", "1.7976931348623157E308", "123456789012345678", "1E400")
        val file = ods(
            table(
                "Numbers",
                "<table:table-row>" + values.joinToString("") { """<table:table-cell office:value-type="float" office:value="$it"/>""" } + "</table:table-row>",
            ),
        )
        stream(file).use { book ->
            val cells = rows(book, book.sheets.single()).single().cells
            assertEquals(listOf(1e20, 0.1, -2.5e-3, Double.MAX_VALUE, 123456789012345678.0), cells.map { it.number })
        }
        // F1 holds 1E400, beyond a double: no cell, but the used range takes the cell with its value type (D328).
        // zh-CN: F1 为超出 double 的 1E400: 没有单元格, 但已用区域按其值类型计入该格 (D328).
        assertAgree(file, CellRange(1, 1, 1, 6))
    }

    @Test
    fun `cell text follows the paragraphs, spaces, tabs and line breaks SODS reads`() {
        val file = ods(
            table(
                "Text",
                "<table:table-row>" +
                    """<table:table-cell office:value-type="string"><office:annotation><dc:creator>x</dc:creator><text:p>note</text:p></office:annotation><text:p>a<text:s text:c="3"/>b<text:tab/>c</text:p><text:p>d<text:line-break/>e<text:span text:style-name="T1">f</text:span></text:p></table:table-cell>""" +
                    """<table:table-cell office:value-type="string" office:string-value="attr"/>""" +
                    """<table:table-cell><text:p/></table:table-cell>""" +
                    """<table:table-cell><text:h>head</text:h><text:p><text:s/>x</text:p></table:table-cell>""" +
                    """<table:table-cell office:value-type="string"><text:p>  keep  </text:p></table:table-cell>""" +
                    "</table:table-row>",
            ),
        )
        stream(file).use { book ->
            val cells = rows(book, book.sheets.single()).single().cells.associateBy { it.column }
            assertEquals("a   b${TAB}c${NL}d${NL}ef", cells.getValue(1).string)
            assertEquals("attr", cells.getValue(2).string)
            assertNull(cells[3])
            assertEquals("head$NL x", cells.getValue(4).string)
            assertEquals("  keep  ", cells.getValue(5).string)
        }
        assertAgree(file)
    }

    // ---------------------------------------------------------------- sheets

    @Test
    fun `hidden and renamed sheets match a full load and the rename is reported`() {
        val one = """<table:table-row><table:table-cell office:value-type="float" office:value="1"/></table:table-row>"""
        val file = ods(
            table("Visible", one) + table("Hidden", one, style = "taHidden") + table("Bad:Name", one),
            styles = HIDDEN_STYLE,
        )
        stream(file).use { book ->
            assertEquals(listOf(false, true, false), book.sheets.map { it.hidden })
            assertEquals(listOf("Visible", "Hidden"), book.sheets.take(2).map { it.name })
            assertTrue(book.sheets[2].name != "Bad:Name")
            val warning = (book.infoExtras()["warnings"] as List<*>).single().toString()
            assertTrue(warning, warning.contains(XlsxWarningCodes.ODS_LOSSY) && warning.contains("renamed sheets 1"))
        }
        assertAgree(file)
    }

    @Test
    fun `a workbook whose sheets are all hidden shows them all`() {
        val one = """<table:table-row><table:table-cell office:value-type="float" office:value="1"/></table:table-row>"""
        val file = ods(table("A", one, style = "taHidden") + table("B", one, style = "taHidden"), styles = HIDDEN_STYLE)
        stream(file).use { book ->
            assertEquals(listOf(false, false), book.sheets.map { it.hidden })
            assertTrue(book.infoExtras().isEmpty())
        }
        assertAgree(file)
    }

    // ---------------------------------------------------------------- opening

    @Test
    fun `an encrypted ods streams from a decrypted copy deleted on close`() {
        val folder = temp.newFolder()
        val file = File(folder, "lo-encrypted-odf12.ods")
        fixture("lo-encrypted-odf12.ods").copyTo(file)
        val book = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_STREAM, displayName = file.name, password = PASSWORD))
        try {
            assertTrue(book is StreamOdsBook)
            assertEquals(PASSWORD, book.encryption?.password)
            assertEquals(1, plainCopies(folder).size)
            val secret = book.sheets.first { it.name == "Secret" }
            assertEquals(42.0, book.cell(secret, CellRef(1, 2))!!.number, 0.0)
        } finally {
            book.close()
        }
        assertEquals(0, plainCopies(folder).size)
        val full = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name, password = PASSWORD))
        full.close()
        assertEquals(0, plainCopies(folder).size)
    }

    @Test
    fun `stream and full load agree value by value on both fixture flavours`() {
        for (name in FIXTURES) {
            val file = File(temp.newFolder(), name)
            fixture(name).copyTo(file)
            assertAgree(file)
        }
    }

    @Test
    fun `auto streams an ods over the full-load limit and convert reads it to the end`() {
        val rows = (XlsxContract.MAX_CELLS_FULL_LOAD / 2 / 100 + 50).toInt()
        val file = ods(
            table(
                "Big",
                """<table:table-row table:number-rows-repeated="$rows"><table:table-cell office:value-type="float" office:value="1" table:number-columns-repeated="100"/></table:table-row>""",
            ),
        )
        BookOpener.open(file, BookOpener.Request(displayName = file.name)).use { book ->
            assertTrue(book is StreamOdsBook)
            assertEquals(CellRange(1, 1, rows, 100), book.sheets.single().used)
        }
        val out = ByteArrayOutputStream()
        Converter.run(file, Converter.Request(format = XlsxContract.FORMAT_CSV, displayName = file.name, bom = false), out, temp.newFolder())
        val lines = out.toString(Charsets.UTF_8.name()).lines().filter { it.isNotEmpty() }
        assertEquals(rows, lines.size)
        assertEquals(List(100) { "1" }.joinToString(","), lines.last())
    }

    // ---------------------------------------------------------------- helpers

    /**
     * Asserts that a stream gives the cells, merges, frozen panes, names and hidden flags of a full load; the used range
     * of the stream is [used], or the bounds of its cells when null.
     * zh-CN: 断言流式读取给出与整载相同的单元格, 合并, 冻结窗格, 名称与隐藏标志; 流式读取的已用区域为 [used], 为 null 时为其单元格的外接框.
     */
    private fun assertAgree(file: File, used: CellRange? = null) {
        val full = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name))
        full.use {
            stream(file).use { stream ->
                assertEquals(full.sheets.map { it.name }, stream.sheets.map { it.name })
                assertEquals(full.sheets.map { it.hidden }, stream.sheets.map { it.hidden })
                for ((fullSheet, streamSheet) in full.sheets.zip(stream.sheets)) {
                    val label = "${file.name} ${streamSheet.name}"
                    val fullLayout = full.layout(fullSheet)
                    val streamLayout = stream.layout(streamSheet)
                    assertEquals(label, fullLayout.merges.map { it.toString() }.sorted(), streamLayout.merges.map { it.toString() }.sorted())
                    assertEquals(label, fullLayout.freezeRows, streamLayout.freezeRows)
                    assertEquals(label, fullLayout.freezeColumns, streamLayout.freezeColumns)
                    val expected = cells(full, fullSheet)
                    val actual = cells(stream, streamSheet)
                    for (key in expected.keys + actual.keys) assertEquals("$label $key", expected[key], actual[key])
                    // The used range of a stream is exact. zh-CN: 流式读取的已用区域是精确的.
                    assertEquals(label, used ?: bounds(actual.keys), streamSheet.used)
                }
            }
        }
    }

    private fun stream(file: File): Book =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_STREAM, displayName = file.name)).also { assertTrue(it is StreamOdsBook) }

    /** Every row of [sheet] from [fromRow] on, checked to come in order. zh-CN: [sheet] 自 [fromRow] 起的全部行, 并检查其顺序. */
    private fun rows(book: Book, sheet: SheetMeta, fromRow: Int = 1): List<RawRow> = book.cursor(sheet, fromRow).use { cursor ->
        val rows = ArrayList<RawRow>()
        while (true) {
            val row = cursor.next() ?: break
            assertTrue(rows.isEmpty() || row.row > rows.last().row)
            assertTrue(row.row >= fromRow)
            assertEquals(row.cells.map { it.column }.sorted().distinct(), row.cells.map { it.column })
            rows += row
        }
        rows
    }

    /** The cells of [sheet] that hold something (a value or a formula), by row and column. zh-CN: [sheet] 中含有内容 (值或公式) 的单元格, 以行列为键. */
    private fun cells(book: Book, sheet: SheetMeta): Map<Pair<Int, Int>, String> {
        val cells = LinkedHashMap<Pair<Int, Int>, String>()
        for (row in rows(book, sheet)) {
            for (cell in row.cells) {
                if (cell.isBlank && cell.formula == null) continue
                cells[row.row to cell.column] = describe(cell)
            }
        }
        return cells
    }

    private fun describe(cell: CellData): String = listOf(cell.type, cell.number.toString(), cell.string, cell.formula, cell.formatString).joinToString("|")

    private fun bounds(keys: Set<Pair<Int, Int>>): CellRange? {
        if (keys.isEmpty()) return null
        return CellRange(keys.minOf { it.first }, keys.minOf { it.second }, keys.maxOf { it.first }, keys.maxOf { it.second })
    }

    private fun plainCopies(folder: File): List<File> = folder.listFiles().orEmpty().filter { it.name.startsWith("ods-plain-") }

    private fun fixture(name: String): File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()

    private fun table(name: String, rows: String, style: String? = null): String {
        val styleAttribute = style?.let { """ table:style-name="$it"""" }.orEmpty()
        return """<table:table table:name="$name"$styleAttribute>$rows</table:table>"""
    }

    /** Frozen-pane settings: each table name to its horizontal mode, horizontal position, vertical mode and vertical position. zh-CN: 冻结窗格设置: 每个表格名称对应水平模式, 水平位置, 垂直模式与垂直位置. */
    private fun settings(vararg tables: Pair<String, List<Int>>): String {
        val names = listOf("HorizontalSplitMode", "HorizontalSplitPosition", "VerticalSplitMode", "VerticalSplitPosition")
        val entries = tables.joinToString("") { (table, values) ->
            """<config:config-item-map-entry config:name="$table">""" +
                names.zip(values).joinToString("") { (item, value) -> """<config:config-item config:name="$item" config:type="int">$value</config:config-item>""" } +
                "</config:config-item-map-entry>"
        }
        return SETTINGS_HEAD +
            """<config:config-item-set config:name="ooo:view-settings"><config:config-item-map-indexed config:name="Views"><config:config-item-map-entry>""" +
            """<config:config-item config:name="ViewId" config:type="string">view1</config:config-item>""" +
            """<config:config-item-map-named config:name="Tables">$entries</config:config-item-map-named>""" +
            "</config:config-item-map-entry></config:config-item-map-indexed></config:config-item-set>" +
            SETTINGS_TAIL
    }

    /**
     * An ods file of the LibreOffice fixture with its `content.xml` made of [body] (the tables) and [styles] (automatic
     * styles) and its `settings.xml` replaced by [settings].
     * zh-CN: 以 LibreOffice 夹具为底的 ods 文件, 其 `content.xml` 由 [body] (各表格) 与 [styles] (自动样式) 组成, `settings.xml` 换为 [settings].
     */
    private fun ods(body: String, styles: String = "", settings: String = SETTINGS_HEAD + SETTINGS_TAIL): File {
        val content = CONTENT_HEAD + "<office:automatic-styles>$styles</office:automatic-styles>" +
            "<office:body><office:spreadsheet>$body</office:spreadsheet></office:body></office:document-content>"
        val entries = linkedMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(fixture("lo-features.ods").readBytes())).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                entries[entry.name] = zip.readBytes()
            }
        }
        entries["content.xml"] = content.toByteArray()
        entries["settings.xml"] = settings.toByteArray()
        val file = File(temp.newFolder(), "built.ods")
        ZipOutputStream(file.outputStream().buffered()).use { zip ->
            for ((path, data) in entries) {
                val entry = ZipEntry(path)
                if (path == "mimetype") {
                    entry.method = ZipEntry.STORED
                    entry.size = data.size.toLong()
                    entry.crc = CRC32().apply { update(data) }.value
                }
                zip.putNextEntry(entry)
                zip.write(data)
                zip.closeEntry()
            }
        }
        return file
    }

    private companion object {

        val FIXTURES = listOf("lo-features.ods", "excel-features.ods")

        const val PASSWORD = "Tally-ODS-2026"

        val Q = Char(34)
        val NL = Char(10)
        val TAB = Char(9)

        const val HIDDEN_STYLE = """<style:style style:name="taHidden" style:family="table"><style:table-properties table:display="false"/></style:style>"""

        const val CONTENT_HEAD = """<?xml version="1.0" encoding="UTF-8"?>""" +
            """<office:document-content xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:style="urn:oasis:names:tc:opendocument:xmlns:style:1.0"""" +
            """ xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0" xmlns:table="urn:oasis:names:tc:opendocument:xmlns:table:1.0"""" +
            """ xmlns:draw="urn:oasis:names:tc:opendocument:xmlns:drawing:1.0" xmlns:fo="urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0"""" +
            """ xmlns:dc="http://purl.org/dc/elements/1.1/" xmlns:of="urn:oasis:names:tc:opendocument:xmlns:of:1.2" office:version="1.3">"""

        const val SETTINGS_HEAD = """<?xml version="1.0" encoding="UTF-8"?>""" +
            """<office:document-settings xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:config="urn:oasis:names:tc:opendocument:xmlns:config:1.0"""" +
            """ xmlns:ooo="http://openoffice.org/2004/office" office:version="1.3"><office:settings>"""

        const val SETTINGS_TAIL = "</office:settings></office:document-settings>"

    }

}
