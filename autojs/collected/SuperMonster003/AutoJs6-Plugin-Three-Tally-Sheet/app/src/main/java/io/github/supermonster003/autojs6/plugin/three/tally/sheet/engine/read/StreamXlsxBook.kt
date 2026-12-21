package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamException
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamReader
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.InputStream
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeParseException

/**
 * The shared strings part, loaded on the first `t="s"` cell and kept for the life of the book.
 * zh-CN: 共享字符串部件, 在第一个 `t="s"` 单元格时载入, 在工作簿存续期间保留.
 */
internal class SharedStrings(private val pkg: XlsxPackage) {

    @Volatile
    private var strings: List<String>? = null

    operator fun get(index: Int): String? = (strings ?: load()).getOrNull(index)

    @Synchronized
    private fun load(): List<String> {
        strings?.let { return it }
        val list = ArrayList<String>()
        pkg.sharedStringsPath?.let { path ->
            pkg.input(path).use { input ->
                val reader = Xml.reader(input)
                try {
                    while (reader.hasNext()) {
                        if (reader.next() == XMLStreamConstants.START_ELEMENT && reader.localName == "si") list += Xml.richText(reader)
                    }
                } finally {
                    reader.close()
                }
            }
        }
        list.trimToSize()
        strings = list
        return list
    }

}

/**
 * Rows of one worksheet part read event by event (roadmap D52): only the current row is held. Shared formula children
 * carry no formula text (roadmap D71); a cell without a cached value is blank and keeps its formula.
 * zh-CN: 逐事件读取一个工作表部件的行 (路线图 D52): 只持有当前行. 共享公式的从属单元格不带公式文本 (路线图 D71); 没有缓存值的
 * 单元格为空白并保留公式.
 */
internal class XlsxSheetReader(
    private val input: InputStream,
    private val strings: SharedStrings?,
    private val styles: XlsxStyles,
    private val date1904: Boolean,
    private val limits: SheetLimits,
    private val fromRow: Int = 1,
) : SheetCursor {

    private val reader: XMLStreamReader = Xml.reader(input)

    private var inData = false

    private var done = false

    private var lastRow = 0

    override fun next(): RawRow? {
        if (done) return null
        try {
            while (reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> when (reader.localName) {
                        "sheetData" -> inData = true
                        "row" -> if (inData) {
                            val row = Xml.attribute(reader, "r")?.toIntOrNull() ?: (lastRow + 1)
                            if (row < 1 || row > limits.maxRows) throw XlsxFailure.invalidFile("row number $row is out of range")
                            lastRow = row
                            if (row < fromRow) Xml.skip(reader) else return RawRow(row, cells(row))
                        }
                    }
                    XMLStreamConstants.END_ELEMENT -> if (reader.localName == "sheetData") {
                        done = true
                        return null
                    }
                }
            }
        } catch (e: XMLStreamException) {
            throw XlsxFailure.invalidFile("the sheet XML is malformed: ${e.message}", e)
        }
        done = true
        return null
    }

    override fun close() {
        runCatching { reader.close() }
        input.close()
    }

    private fun cells(row: Int): List<CellData> {
        val cells = ArrayList<CellData>()
        var column = 0
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> if (reader.localName == "c") {
                    column = Xml.attribute(reader, "r")?.let { columnOf(it) } ?: (column + 1)
                    if (column < 1 || column > limits.maxColumns) throw XlsxFailure.invalidFile("cell column $column of row $row is out of range")
                    cells += cell(column)
                } else Xml.skip(reader)
                XMLStreamConstants.END_ELEMENT -> if (reader.localName == "row") break
            }
        }
        return cells
    }

    /** Reads one `c` element; the reader stands on its start tag and ends on its end tag. zh-CN: 读取一个 `c` 元素. */
    private fun cell(column: Int): CellData {
        val type = Xml.attribute(reader, "t")
        val style = Xml.attribute(reader, "s")?.toIntOrNull() ?: 0
        var value: String? = null
        var formula: String? = null
        var inline: String? = null
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> when (reader.localName) {
                    "v" -> value = reader.elementText
                    // A shared formula child has an empty `f`: no formula text (D71). zh-CN: 共享公式从属单元格的 `f` 为空: 无公式文本 (D71).
                    "f" -> formula = reader.elementText.takeIf { it.isNotEmpty() }
                    "is" -> inline = Xml.richText(reader)
                    else -> Xml.skip(reader)
                }
                XMLStreamConstants.END_ELEMENT -> if (reader.localName == "c") break
            }
        }
        val formatIndex = styles.formatIndex(style)
        val formatString = styles.formatString(formatIndex)
        fun blank() = CellData.blank(column, style, formula, formatIndex, formatString)
        return when (type) {
            "s" -> value?.trim()?.toIntOrNull()?.let { strings?.get(it) }?.let { CellData.string(column, it, style, formula, formatIndex, formatString) } ?: blank()
            "inlineStr" -> CellData.string(column, inline ?: value?.let { Xml.unescape(it) }.orEmpty(), style, formula, formatIndex, formatString)
            "str" -> value?.let { CellData.string(column, Xml.unescape(it), style, formula, formatIndex, formatString) } ?: blank()
            "b" -> value?.trim()?.let { CellData.boolean(column, it == "1" || it.equals("true", ignoreCase = true), style, formula) } ?: blank()
            "e" -> value?.let { CellData.error(column, it.trim(), style, formula) } ?: blank()
            "d" -> value?.let { text ->
                isoSerial(text.trim(), date1904)?.let { CellData(column, XlsxContract.CELL_TYPE_DATE, it, null, formula, style, formatIndex, formatString) }
                    ?: CellData.string(column, text, style, formula, formatIndex, formatString)
            } ?: blank()
            else -> {
                val text = value?.trim()
                when {
                    text.isNullOrEmpty() -> blank()
                    else -> text.toDoubleOrNull()?.let { CellData.number(column, it, formatIndex, formatString, date1904, style, formula) }
                        ?: CellData.string(column, text, style, formula, formatIndex, formatString)
                }
            }
        }
    }

    companion object {

        /** The column of an A1 reference by its letters, or null. zh-CN: 按 A1 引用的字母求列号, 无法识别时为 null. */
        fun columnOf(ref: String): Int? {
            var column = 0
            var i = 0
            while (i < ref.length) {
                val c = ref[i]
                val digit = when (c) {
                    in 'A'..'Z' -> c - 'A' + 1
                    in 'a'..'z' -> c - 'a' + 1
                    else -> break
                }
                column = column * 26 + digit
                if (column > SheetLimits.XLSX.maxColumns) return null
                i++
            }
            return column.takeIf { i > 0 }
        }

        /** The serial of an ISO 8601 date, date-time or time (`t="d"` cells). zh-CN: ISO 8601 日期, 日期时间或时间的序列号. */
        fun isoSerial(text: String, date1904: Boolean): Double? = try {
            when {
                text.startsWith("T") -> LocalTime.parse(text.substring(1)).toNanoOfDay() / 86_400_000_000_000.0
                text.contains('T') -> CellDates.localDateTimeToSerial(LocalDateTime.parse(text.removeSuffix("Z")), date1904)
                else -> CellDates.localDateTimeToSerial(LocalDate.parse(text).atStartOfDay(), date1904)
            }
        } catch (_: DateTimeParseException) {
            null
        }

        /**
         * The used range of a sheet part by a scan of every `c` element, styled blank cells included like the POI user
         * model does.
         * zh-CN: 扫描全部 `c` 元素得到的工作表部件已用范围, 与 POI 用户模型一样含带样式的空白单元格.
         */
        fun scanUsed(input: InputStream, limits: SheetLimits, op: Op? = null): CellRange? = input.use {
            val reader = Xml.reader(it)
            var firstRow = Int.MAX_VALUE
            var lastRow = 0
            var firstColumn = Int.MAX_VALUE
            var lastColumn = 0
            var row = 0
            var column = 0
            try {
                loop@ while (reader.hasNext()) {
                    when (reader.next()) {
                        XMLStreamConstants.START_ELEMENT -> when (reader.localName) {
                            "row" -> {
                                row = Xml.attribute(reader, "r")?.toIntOrNull() ?: (row + 1)
                                column = 0
                                if ((row and 0xFF) == 0) op?.checkCancelled()
                            }
                            "c" -> {
                                column = Xml.attribute(reader, "r")?.let { ref -> columnOf(ref) } ?: (column + 1)
                                if (row in 1..limits.maxRows && column in 1..limits.maxColumns) {
                                    firstRow = minOf(firstRow, row)
                                    lastRow = maxOf(lastRow, row)
                                    firstColumn = minOf(firstColumn, column)
                                    lastColumn = maxOf(lastColumn, column)
                                }
                                Xml.skip(reader)
                            }
                        }
                        XMLStreamConstants.END_ELEMENT -> if (reader.localName == "sheetData") break@loop
                    }
                }
            } catch (e: XMLStreamException) {
                throw XlsxFailure.invalidFile("the sheet XML is malformed: ${e.message}", e)
            } finally {
                reader.close()
            }
            if (lastRow == 0) null else CellRange(firstRow, firstColumn, lastRow, lastColumn)
        }

    }

}

/**
 * An xlsx / xlsm workbook read part by part without the POI user model (`stream` mode, roadmap D7, D52): the package
 * level is read on open, each cursor streams one sheet part from the zip, the layout (merges, auto filter) needs one
 * pass over a sheet and is cached, and a sheet whose `dimension` is missing or `A1` gets its exact used range from a
 * scan when it is small or when `info` / `sheetInfo` asks.
 * zh-CN: 不经 POI 用户模型逐部件读取的 xlsx / xlsm 工作簿 (`stream` 模式, 路线图 D7, D52): 打开时读取包级信息, 每个游标从 zip 流式
 * 读取一个工作表部件, 布局 (合并, 自动筛选) 需要遍历工作表一次并缓存; `dimension` 缺失或为 `A1` 的工作表在较小时, 或在 `info` /
 * `sheetInfo` 请求时扫描得到精确已用范围.
 */
class StreamXlsxBook private constructor(
    private val pkg: XlsxPackage,
    override val format: String,
    override val sizeBytes: Long,
) : Book {

    override val mode: String get() = XlsxContract.MODE_STREAM

    override var encryption: BookEncryption? = null

    override val limits: SheetLimits = SheetLimits.XLSX

    override val date1904: Boolean get() = pkg.date1904

    private val styles: XlsxStyles by lazy {
        pkg.stylesPath?.let { path ->
            try {
                pkg.input(path).use { XlsxStyles.read(it) }
            } catch (e: XMLStreamException) {
                throw XlsxFailure.invalidFile("the styles part is malformed: ${e.message}", e)
            }
        } ?: XlsxStyles.EMPTY
    }

    private val strings = SharedStrings(pkg)

    private val layouts = HashMap<Int, SheetLayout>()

    /** Cells to expect across all sheets, for the full / stream decision. zh-CN: 全部工作表的预计单元格数, 用于整载 / 流式判定. */
    val estimatedCells: Long get() = pkg.sheets.sumOf { it.estimatedCells }

    override val sheets: List<SheetMeta>
        get() = pkg.sheets.mapIndexed { i, entry -> SheetMeta(entry.name, i + 1, entry.hidden, entry.used, entry.exact) }

    override fun measure(sheet: SheetMeta, op: Op?): SheetMeta {
        if (sheet.exact) return sheet
        val entry = entry(sheet)
        synchronized(entry) {
            if (!entry.exact) {
                entry.used = entry.path?.let { XlsxSheetReader.scanUsed(pkg.input(it), limits, op) }
                entry.exact = true
            }
        }
        return SheetMeta(sheet.name, sheet.index, sheet.hidden, entry.used, true)
    }

    override fun layout(sheet: SheetMeta, op: Op?): SheetLayout {
        synchronized(layouts) { layouts[sheet.index] }?.let { return it }
        val entry = entry(sheet)
        val merges = ArrayList<CellRange>()
        var autoFilter: String? = null
        entry.path?.takeIf { !entry.chart }?.let { path ->
            pkg.input(path).use { input ->
                val reader = Xml.reader(input)
                try {
                    while (reader.hasNext()) {
                        if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
                        when (reader.localName) {
                            "sheetData" -> {
                                op?.checkCancelled()
                                Xml.skip(reader)
                            }
                            "mergeCell" -> Xml.attribute(reader, "ref")?.let { ref -> runCatching { Ranges.parse(ref, limits) }.getOrNull() }?.let { merges += it }
                            "autoFilter" -> autoFilter = Xml.attribute(reader, "ref")
                        }
                    }
                } catch (e: XMLStreamException) {
                    throw XlsxFailure.invalidFile("the sheet XML is malformed: ${e.message}", e)
                } finally {
                    reader.close()
                }
            }
        }
        val layout = SheetLayout(merges, entry.freezeRows, entry.freezeColumns, autoFilter)
        synchronized(layouts) { layouts[sheet.index] = layout }
        return layout
    }

    override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor {
        val entry = entry(sheet)
        val path = entry.path?.takeIf { !entry.chart } ?: return EmptyCursor
        val rows = XlsxSheetReader(pkg.input(path), strings, styles, date1904, limits, fromRow)
        return object : SheetCursor {
            override fun next(): RawRow? {
                op?.checkCancelled()
                return rows.next()
            }

            override fun close() = rows.close()
        }
    }

    override fun close() {
        pkg.close()
    }

    private fun entry(sheet: SheetMeta): XlsxSheetEntry = pkg.sheets.getOrNull(sheet.index - 1)
        ?: throw XlsxFailure.sheetNotFound("sheet index ${sheet.index} is beyond the ${pkg.sheets.size} sheets")

    companion object {

        fun open(file: File, format: String): StreamXlsxBook {
            val pkg = XlsxPackage.open(file)
            return StreamXlsxBook(pkg, format, file.length())
        }

    }

}

/** A cursor over no rows (chart sheets, missing parts). zh-CN: 没有行的游标 (图表工作表, 缺失的部件). */
internal object EmptyCursor : SheetCursor {

    override fun next(): RawRow? = null

    override fun close() = Unit

}

