package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RawRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetCursor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetLayout
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Xml
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamException
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamReader
import com.github.miachm.sods.SodsBridge
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.text.NumberFormat
import java.text.ParseException
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale
import java.util.zip.ZipFile

/**
 * An ods workbook read row by row from `content.xml` (roadmap P7.4, D246): the streaming counterpart of the full load of
 * [OdsBooks], for workbooks over the ods full-load limit or opened with mode `stream`. Like the streaming xlsx reader it
 * reports values, cached results and formula text, no styles; the cells match those of a full load ([OdsImporter]):
 *
 * - Values are read as SODS reads them (the same attributes, the same text of `text:p` / `text:h` paragraphs, the exact
 *   number of an `office:value` through [SodsBridge.xsdDouble]); dates, times, percentages and currencies get the number
 *   formats a full load gives them.
 * - A formula carries the Excel text of [OdsFormula.toExcel] when POI accepts it, its cached value stays; a formula that
 *   cannot be converted is dropped and only its value is reported.
 * - `table:number-rows-repeated` and `table:number-columns-repeated` are expanded where the run holds content, whatever
 *   its length (SODS skips runs over 10,000); empty runs, such as the trailing filler rows and columns of LibreOffice and
 *   Excel, give no rows. Cells beyond the xlsx sheet size are left out.
 * - Sheets are named, hidden and frozen like those of a full load; merges come from the spans of unrepeated rows.
 *
 * The used range of each sheet ([OdsSheetCount.streamUsed]) is exact, so [measure] has nothing to add. A cursor opens
 * its own stream of `content.xml` and skips the rows before its first one without reading their cells.
 * zh-CN: 从 `content.xml` 逐行读取的 ods 工作簿 (路线图 P7.4, D246): [OdsBooks] 整载的流式对应, 用于超过 ods 整载上限或以 `stream` 模式打开的
 * 工作簿. 与 xlsx 流式读取器一样, 它报告值, 缓存结果与公式文本, 不含样式; 单元格与整载 ([OdsImporter]) 一致:
 *
 * - 值按 SODS 的方式读取 (同样的属性, 同样的 `text:p` / `text:h` 段落文本, `office:value` 经 [SodsBridge.xsdDouble] 得到的精确数值);
 *   日期, 时间, 百分比与货币带有整载给出的数字格式.
 * - POI 接受时, 公式带 [OdsFormula.toExcel] 转换后的 Excel 文本, 缓存值保留; 转不了的公式被丢弃, 只报告其值.
 * - 含内容的 `table:number-rows-repeated` 与 `table:number-columns-repeated` 不论多长都展开 (SODS 跳过超过 10,000 的重复); 空的重复
 *   (例如 LibreOffice 与 Excel 末尾的填充行列) 不产生行. 超出 xlsx 工作表尺寸的单元格不报告.
 * - 工作表的名称, 隐藏与冻结与整载一致; 合并来自未重复行中的跨越.
 *
 * 每个工作表的已用区域 ([OdsSheetCount.streamUsed]) 是精确的, 因此 [measure] 无需补充. 每个游标各自打开 `content.xml` 流, 跳过首行之前的
 * 行时不读取其单元格.
 */
class StreamOdsBook private constructor(
    private val zip: ZipFile,
    /** The decrypted copy this book reads and deletes on [close], null for a plain file. zh-CN: 本工作簿读取并在 [close] 时删除的解密副本, 明文文件时为 null. */
    private val plain: File?,
    /** An empty workbook with the sheet names, for naming sheets and checking formulas. zh-CN: 带各工作表名称的空工作簿, 用于命名工作表与检查公式. */
    private val names: XSSFWorkbook,
    override val sheets: List<SheetMeta>,
    /** The sheet names of the file, which `settings.xml` refers to. zh-CN: 文件中的工作表名称, `settings.xml` 以此引用. */
    private val sourceNames: List<String>,
    private val renamed: Int,
    override val sizeBytes: Long,
) : Book {

    override val format: String get() = XlsxContract.FORMAT_ODS

    override val mode: String get() = XlsxContract.MODE_STREAM

    override val date1904: Boolean get() = false

    override val limits: SheetLimits = SheetLimits.XLSX

    override var encryption: BookEncryption? = null

    private val layouts = HashMap<Int, SheetLayout>()

    private var freezes: Map<String, Freeze>? = null

    private val evaluation: XSSFEvaluationWorkbook by lazy { XSSFEvaluationWorkbook.create(names) }

    /** Renamed sheets are the only difference to the file a value reader reports (D330). zh-CN: 改名的工作表是值读取器唯一要报告的与文件的差异 (D330). */
    override fun infoExtras(): Map<String, Any?> {
        val warning = OdsImporter.lossy(mapOf(OdsImporter.RENAMED_SHEETS to renamed.toLong())) ?: return emptyMap()
        return mapOf("warnings" to listOf(warning))
    }

    override fun layout(sheet: SheetMeta, op: Op?): SheetLayout {
        synchronized(layouts) { layouts[sheet.index] }?.let { return it }
        val freeze = freezes()[sourceNames.getOrNull(sheet.index - 1)]
        val layout = SheetLayout(merges(sheet.index - 1, op), freeze?.rows ?: 0, freeze?.columns ?: 0, null)
        synchronized(layouts) { layouts[sheet.index] = layout }
        return layout
    }

    override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor = Rows(sheet.index - 1, maxOf(fromRow, 1), op)

    override fun close() {
        runCatching { zip.close() }
        runCatching { names.close() }
        plain?.delete()
    }

    // ---------------------------------------------------------------- package

    private fun content(): InputStream {
        val entry = zip.getEntry(OdsCellCounter.CONTENT) ?: throw XlsxFailure.invalidFile("the ods package has no ${OdsCellCounter.CONTENT}")
        return try {
            zip.getInputStream(entry)
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("cannot read the ods package: ${e.message}", e)
        }
    }

    private fun malformed(e: XMLStreamException): XlsxFailure = XlsxFailure.invalidFile("cannot read the ods content: ${e.message}", e)

    /**
     * Moves [reader] onto the start tag of table [index] (from 0), counting tables as [OdsCellCounter] does; false when
     * there are fewer tables.
     * zh-CN: 把 [reader] 移到第 [index] 个 (从 0 起) 表格的开始标签, 表格的计数方式与 [OdsCellCounter] 相同; 表格不足时为 false.
     */
    private fun seek(reader: XMLStreamReader, index: Int): Boolean {
        var seen = 0
        while (reader.hasNext()) {
            if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
            if (reader.namespaceURI != TABLE_NS || reader.localName != "table") continue
            if (seen++ == index) return true
            Xml.skip(reader)
        }
        return false
    }

    // ---------------------------------------------------------------- layout

    /**
     * The merges of table [index]: the spans of rows that are not repeated, as SODS takes them, cut to the xlsx sheet size.
     * zh-CN: 第 [index] 个表格的合并: 与 SODS 一样取未重复行中的跨越, 截到 xlsx 工作表尺寸.
     */
    private fun merges(index: Int, op: Op?): List<CellRange> = content().use { input ->
        val reader = Xml.reader(input)
        try {
            val merges = ArrayList<CellRange>()
            if (!seek(reader, index)) return@use merges
            var depth = 1
            var position = 0L
            var rows = 0
            while (depth > 0 && reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> when {
                        reader.namespaceURI != TABLE_NS -> Xml.skip(reader)
                        reader.localName == "table-row" -> {
                            val repeat = repeat(reader, "number-rows-repeated")
                            val start = position
                            position += repeat
                            if (start >= limits.maxRows) return@use merges
                            spans(reader, start, repeat, merges)
                            if (++rows % CANCEL_CHECK_ROWS == 0) op?.checkCancelled()
                        }
                        else -> depth++
                    }
                    XMLStreamConstants.END_ELEMENT -> depth--
                }
            }
            merges
        } catch (e: XMLStreamException) {
            throw malformed(e)
        } finally {
            runCatching { reader.close() }
        }
    }

    /** The spans of one `table:table-row` at the 0-based [start]. zh-CN: 位于 0 基 [start] 的一个 `table:table-row` 中的跨越. */
    private fun spans(reader: XMLStreamReader, start: Long, repeat: Long, merges: MutableList<CellRange>) {
        var column = 0L
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> {
                    if (reader.namespaceURI == TABLE_NS && reader.localName == "covered-table-cell") {
                        column += repeat(reader, "number-columns-repeated")
                    } else if (reader.namespaceURI == TABLE_NS && reader.localName == "table-cell") {
                        val rows = repeat(reader, "number-rows-spanned")
                        val columns = repeat(reader, "number-columns-spanned")
                        if (repeat == 1L && (rows > 1L || columns > 1L) && column < limits.maxColumns) {
                            merges += CellRange(
                                (start + 1).toInt(),
                                (column + 1).toInt(),
                                minOf(start + rows, limits.maxRows.toLong()).toInt(),
                                minOf(column + columns, limits.maxColumns.toLong()).toInt(),
                            )
                        }
                        column += repeat(reader, "number-columns-repeated")
                    }
                    Xml.skip(reader)
                }
                XMLStreamConstants.END_ELEMENT -> return
            }
        }
    }

    /**
     * The frozen rows and columns of each sheet from `settings.xml`, by the path and rules of the SODS settings parser
     * (split mode 2 with a positive position).
     * zh-CN: 从 `settings.xml` 读取的各工作表冻结行列, 路径与规则同 SODS 的设置解析器 (拆分模式为 2 且位置为正).
     */
    private fun freezes(): Map<String, Freeze> {
        synchronized(layouts) { freezes }?.let { return it }
        val result = HashMap<String, Freeze>()
        zip.getEntry(SETTINGS)?.let { entry ->
            try {
                zip.getInputStream(entry).use { input ->
                    val reader = Xml.reader(input)
                    try {
                        readFreezes(reader, result)
                    } finally {
                        runCatching { reader.close() }
                    }
                }
            } catch (e: IOException) {
                throw XlsxFailure.invalidFile("cannot read the ods package: ${e.message}", e)
            } catch (_: XMLStreamException) {
                // Settings are a view preference: a damaged file loses the freeze, as with SODS. zh-CN: 设置只是视图偏好: 文件损坏时与 SODS 一样失去冻结.
            }
        }
        synchronized(layouts) { freezes = result }
        return result
    }

    private fun readFreezes(reader: XMLStreamReader, result: MutableMap<String, Freeze>) {
        if (!next(reader, "config-item-set", "ooo:view-settings", top = true)) return
        if (!next(reader, "config-item-map-indexed", "Views")) return
        if (!next(reader, "config-item-map-entry", null)) return
        if (!next(reader, "config-item-map-named", "Tables")) return
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> if (reader.namespaceURI == CONFIG_NS && reader.localName == "config-item-map-entry") {
                    val name = Xml.attribute(reader, "name")
                    val freeze = freeze(reader)
                    if (name != null && name !in result) result[name] = freeze
                } else {
                    depth++
                }
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
    }

    /**
     * Moves [reader] to the next `config:<local>` start tag named [name] (any name when null) within the current element,
     * at any depth, skipping those of other names; with [top], within the whole document.
     * zh-CN: 把 [reader] 移到当前元素内 (任意深度) 下一个名为 [name] 的 `config:<local>` 开始标签 (为 null 时不限名称), 跳过其他名称的同类元素;
     * [top] 为 true 时在整个文档内查找.
     */
    private fun next(reader: XMLStreamReader, local: String, name: String?, top: Boolean = false): Boolean {
        var depth = 1
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> if (reader.namespaceURI == CONFIG_NS && reader.localName == local) {
                    if (name == null || Xml.attribute(reader, "name") == name) return true
                    Xml.skip(reader)
                } else {
                    depth++
                }
                XMLStreamConstants.END_ELEMENT -> if (--depth == 0 && !top) return false
            }
        }
        return false
    }

    /** The freeze of one `config:config-item-map-entry`, read to its end tag. zh-CN: 一个 `config:config-item-map-entry` 的冻结, 读到其结束标签. */
    private fun freeze(reader: XMLStreamReader): Freeze {
        val items = HashMap<String, Int>()
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> {
                    val name = Xml.attribute(reader, "name")
                    if (reader.namespaceURI == CONFIG_NS && reader.localName == "config-item" && name in SPLIT_ITEMS) {
                        val text = StringBuilder()
                        var inner = 1
                        while (inner > 0 && reader.hasNext()) {
                            when (reader.next()) {
                                XMLStreamConstants.START_ELEMENT -> inner++
                                XMLStreamConstants.END_ELEMENT -> inner--
                                XMLStreamConstants.CHARACTERS, XMLStreamConstants.CDATA, XMLStreamConstants.SPACE -> text.append(reader.text)
                            }
                        }
                        text.toString().trim().toIntOrNull()?.let { if (name != null && name !in items) items[name] = it }
                    } else {
                        depth++
                    }
                }
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
        val columns = if (items["HorizontalSplitMode"] == 2) items["HorizontalSplitPosition"]?.takeIf { it > 0 } ?: 0 else 0
        val rows = if (items["VerticalSplitMode"] == 2) items["VerticalSplitPosition"]?.takeIf { it > 0 } ?: 0 else 0
        return Freeze(rows, columns)
    }

    private class Freeze(val rows: Int, val columns: Int)

    // ---------------------------------------------------------------- cells

    /** Whether POI accepts [excel] in sheet [index] (from 0), as a full load checks it. zh-CN: POI 是否接受工作表 [index] (从 0 起) 中的 [excel], 与整载的检查方式相同. */
    private fun valid(excel: String, index: Int, row: Int): Boolean = synchronized(names) {
        try {
            FormulaParser.parse(excel, evaluation, FormulaType.CELL, index, row)
            true
        } catch (_: RuntimeException) {
            false
        }
    }

    /** The number formats a full load gives each kind of value ([OdsImporter]). zh-CN: 整载为各类值设置的数字格式 ([OdsImporter]). */
    private enum class Kind(val index: Int, val format: String) {
        GENERAL(0, "General"),
        DATE(164, "yyyy-mm-dd"),
        DATE_TIME(165, "yyyy-mm-dd hh:mm:ss"),
        DURATION(46, "[h]:mm:ss"),
        PERCENT(10, "0.00%"),
        CURRENCY(4, "#,##0.00"),
    }

    /** The rows of table [index] (from 0) from [fromRow] on. zh-CN: 第 [index] 个表格 (从 0 起) 自 [fromRow] 起的各行. */
    private inner class Rows(private val index: Int, private val fromRow: Int, private val op: Op?) : SheetCursor {

        private val input = content()

        private val reader = try {
            Xml.reader(input)
        } catch (e: RuntimeException) {
            input.close()
            throw e
        }

        private val numbers: NumberFormat = NumberFormat.getInstance(Locale.US)

        /** The element depth within the table; -1 before it is found, 0 once it ended. zh-CN: 表格内的元素深度; 找到之前为 -1, 结束后为 0. */
        private var depth = -1

        /** The real 0-based row after the row elements read so far. zh-CN: 已读行元素之后的实际 0 基行号. */
        private var position = 0L

        private var rowElements = 0

        private var cells: List<CellData>? = null

        private var nextRow = 0

        private var lastRow = 0

        override fun next(): RawRow? {
            op?.checkCancelled()
            try {
                while (true) {
                    // The rows of a repeated row element share one immutable list. zh-CN: 重复行元素的各行共用同一个不可变列表.
                    cells?.let { list ->
                        if (nextRow <= lastRow) return RawRow(nextRow++, list)
                        cells = null
                    }
                    if (!advance()) return null
                }
            } catch (e: XMLStreamException) {
                throw malformed(e)
            }
        }

        override fun close() {
            runCatching { reader.close() }
            runCatching { input.close() }
        }

        /** Reads up to the next row with cells; false at the end of the table. zh-CN: 读到下一个含单元格的行; 表格结束时为 false. */
        private fun advance(): Boolean {
            if (depth < 0) depth = if (seek(reader, index)) 1 else 0
            while (depth > 0 && reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> when {
                        reader.namespaceURI != TABLE_NS -> Xml.skip(reader)
                        reader.localName == "table-row" -> {
                            if (++rowElements % CANCEL_CHECK_ROWS == 0) op?.checkCancelled()
                            if (row()) return true
                        }
                        else -> depth++
                    }
                    XMLStreamConstants.END_ELEMENT -> depth--
                }
            }
            depth = 0
            return false
        }

        /** One `table:table-row`, read to its end tag; true when it gives rows. zh-CN: 一个 `table:table-row`, 读到其结束标签; 产生行时为 true. */
        private fun row(): Boolean {
            val repeat = repeat(reader, "number-rows-repeated")
            val start = position
            position += repeat
            if (start >= limits.maxRows) {
                depth = 0
                return false
            }
            val last = minOf(start + repeat, limits.maxRows.toLong())
            if (last < fromRow) {
                Xml.skip(reader)
                return false
            }
            val list = cells(start.toInt())
            if (list.isEmpty()) return false
            cells = list
            nextRow = maxOf(start + 1, fromRow.toLong()).toInt()
            lastRow = last.toInt()
            return true
        }

        /** The cells of one row element at the 0-based [row]. zh-CN: 位于 0 基 [row] 的一个行元素的单元格. */
        private fun cells(row: Int): List<CellData> {
            val list = ArrayList<CellData>()
            var column = 0L
            while (reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> when {
                        reader.namespaceURI != TABLE_NS -> Xml.skip(reader)
                        reader.localName == "covered-table-cell" -> {
                            column += repeat(reader, "number-columns-repeated")
                            Xml.skip(reader)
                        }
                        reader.localName == "table-cell" -> column += cell(row, column, list)
                        else -> Xml.skip(reader)
                    }
                    XMLStreamConstants.END_ELEMENT -> return list
                }
            }
            return list
        }

        /**
         * One `table:table-cell` at [column], read to its end tag; its cells (one per repeated column with content) go
         * to [list]. Returns the columns it covers.
         * zh-CN: 位于 [column] 的一个 `table:table-cell`, 读到其结束标签; 其单元格 (含内容时每个重复列一个) 加入 [list]. 返回它占据的列数.
         */
        private fun cell(row: Int, column: Long, list: MutableList<CellData>): Long {
            var valueType: String? = null
            var value: String? = null
            var dateValue: String? = null
            var timeValue: String? = null
            var booleanValue: String? = null
            var stringValue: String? = null
            var formula: String? = null
            var repeat = 1L
            for (i in 0 until reader.attributeCount) {
                val name = reader.getAttributeLocalName(i)
                when (reader.getAttributeNamespace(i)) {
                    OFFICE_NS -> when (name) {
                        "value-type" -> valueType = reader.getAttributeValue(i)
                        "value" -> value = reader.getAttributeValue(i)
                        "date-value" -> dateValue = reader.getAttributeValue(i)
                        "time-value" -> timeValue = reader.getAttributeValue(i)
                        "boolean-value" -> booleanValue = reader.getAttributeValue(i)
                        "string-value" -> stringValue = reader.getAttributeValue(i)
                    }
                    TABLE_NS -> when (name) {
                        "formula" -> formula = reader.getAttributeValue(i)
                        "number-columns-repeated" -> repeat = reader.getAttributeValue(i).toLongOrNull()?.coerceAtLeast(1L) ?: 1L
                    }
                }
            }
            // SODS holds a percentage or a currency as an object even without a number, so its text is never read and a
            // full load formats the cell; other types hold nothing then and take the text.
            // zh-CN: 百分比与货币即使没有数值, SODS 也持有一个对象, 因此不读取其文本, 整载照样为单元格设置格式; 其他类型此时什么都不持有, 取文本.
            val boxed = valueType == "percentage" || valueType == "currency"
            val kind = when (valueType) {
                "percentage" -> Kind.PERCENT
                "currency" -> Kind.CURRENCY
                else -> Kind.GENERAL
            }
            val parsed: Any? = when (valueType) {
                "float", "percentage", "currency" -> number(value)
                "date" -> date(dateValue)
                "time" -> duration(timeValue)
                "boolean" -> when (booleanValue) {
                    "true" -> true
                    "false" -> false
                    else -> null
                }
                "string" -> stringValue
                else -> null
            }
            val content = if (parsed == null && !boxed || parsed is String) {
                text() ?: parsed
            } else {
                Xml.skip(reader)
                parsed
            }
            if (column >= limits.maxColumns || content == null && formula == null) return repeat
            val first = (column + 1).toInt()
            val template = data(content, kind, formula, row, first) ?: return repeat
            list += template
            val last = minOf(column + repeat, limits.maxColumns.toLong()).toInt()
            for (c in first + 1..last) list += at(template, c)
            return repeat
        }

        /** The cell of [content] and [formula] at the 1-based [column], null when it holds nothing. zh-CN: 1 基 [column] 处 [content] 与 [formula] 的单元格, 什么都没有时为 null. */
        private fun data(content: Any?, kind: Kind, formula: String?, row: Int, column: Int): CellData? {
            val excel = formula?.let { OdsFormula.toExcel(it) }?.takeIf { valid(it, index, row) }
            if (excel != null) {
                (content as? String)?.let { OdsImporter.ERROR_TEXTS[it] }?.let { return CellData.error(column, it.string, 0, excel) }
            }
            return when (content) {
                is String -> CellData.string(column, content, 0, excel, Kind.GENERAL.index, Kind.GENERAL.format)
                is Boolean -> CellData.boolean(column, content, 0, excel)
                is Double -> if (content.isFinite()) {
                    CellData.number(column, content, kind.index, kind.format, false, 0, excel)
                } else {
                    blank(column, kind, excel)
                }
                is LocalDateTime -> {
                    val day = if (content.toLocalTime() == LocalTime.MIDNIGHT) Kind.DATE else Kind.DATE_TIME
                    CellData.number(column, DateUtil.getExcelDate(content, false), day.index, day.format, false, 0, excel)
                }
                is Duration -> CellData.number(
                    column,
                    content.seconds / SECONDS_PER_DAY + content.nano / (SECONDS_PER_DAY * 1e9),
                    Kind.DURATION.index,
                    Kind.DURATION.format,
                    false,
                    0,
                    excel,
                )
                else -> blank(column, kind, excel)
            }
        }

        private fun blank(column: Int, kind: Kind, excel: String?): CellData? = excel?.let { CellData.blank(column, 0, it, kind.index, kind.format) }

        /** The number of an `office:value`, as SODS reads it. zh-CN: 按 SODS 方式读取的 `office:value` 数值. */
        private fun number(text: String?): Double? {
            text ?: return null
            SodsBridge.xsdDouble(text)?.let { return it }
            return try {
                numbers.parse(text).toDouble()
            } catch (_: ParseException) {
                null
            }
        }

        /** The text of the cell's paragraphs, null when empty; the reader ends on the cell's end tag. zh-CN: 单元格段落的文本, 为空时为 null; 读取器结束于单元格的结束标签. */
        private fun text(): String? {
            val text = StringBuilder()
            var paragraphs = 0
            var depth = 1
            var paragraph = 0
            while (depth > 0 && reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> {
                        val namespace = reader.namespaceURI
                        val name = reader.localName
                        if (paragraph == 0) {
                            when {
                                namespace == TEXT_NS && (name == "p" || name == "h") -> {
                                    if (paragraphs++ > 0) text.append(NEW_LINE)
                                    paragraph = ++depth
                                }
                                // Comments and frames are not cell text. zh-CN: 批注与框不属于单元格文本.
                                namespace == OFFICE_NS && name == "annotation" || namespace == DRAW_NS && name == "frame" -> Xml.skip(reader)
                                else -> depth++
                            }
                        } else {
                            depth++
                            if (namespace == TEXT_NS) {
                                when (name) {
                                    "s" -> repeat(OdsCellCounter.textCount(reader).coerceAtMost(MAX_TEXT)) { text.append(' ') }
                                    "tab" -> repeat(OdsCellCounter.textCount(reader).coerceAtMost(MAX_TEXT)) { text.append(TAB) }
                                    "line-break" -> text.append(NEW_LINE)
                                }
                            }
                        }
                    }
                    XMLStreamConstants.END_ELEMENT -> {
                        if (depth == paragraph) paragraph = 0
                        depth--
                    }
                    XMLStreamConstants.CHARACTERS, XMLStreamConstants.CDATA, XMLStreamConstants.SPACE -> if (paragraph > 0) text.append(reader.text)
                }
            }
            return if (text.isEmpty()) null else text.toString()
        }

    }

    companion object {

        /**
         * Opens the plain package [file] with the sheets [count] found in it; [sizeBytes] is the size of the opened file
         * and [plain] the decrypted copy the book owns (deleted on close), null when [file] is the opened file itself.
         * zh-CN: 以 [count] 中的工作表打开明文包 [file]; [sizeBytes] 为所打开文件的大小, [plain] 为工作簿持有的解密副本 (关闭时删除),
         * [file] 就是所打开的文件时为 null.
         */
        internal fun open(file: File, count: OdsCellCount, sizeBytes: Long, plain: File?): StreamOdsBook {
            val zip = try {
                ZipFile(file)
            } catch (e: IOException) {
                throw XlsxFailure.invalidFile("the ods workbook cannot be read: ${e.message}", e)
            }
            val names = XSSFWorkbook()
            var renamed = 0
            // A full load shows every sheet when all are hidden. zh-CN: 全部隐藏时整载显示所有工作表.
            val anyVisible = count.sheets.any { !it.hidden }
            val sheets = count.sheets.mapIndexed { i, sheet ->
                val name = OdsImporter.addSheet(names, sheet.name) { renamed++ }.sheetName
                SheetMeta(name, i + 1, anyVisible && sheet.hidden, sheet.streamUsed, exact = true)
            }
            return StreamOdsBook(zip, plain, names, sheets, count.sheets.map { it.name }, renamed, sizeBytes)
        }

        /** A cell of [template] moved to the 1-based [column]. zh-CN: 移到 1 基 [column] 的 [template] 单元格. */
        private fun at(template: CellData, column: Int): CellData = CellData(
            column, template.type, template.number, template.string, template.formula, template.style, template.formatIndex, template.formatString,
        )

        private fun repeat(reader: XMLStreamReader, name: String): Long = Xml.attribute(reader, name)?.toLongOrNull()?.coerceAtLeast(1L) ?: 1L

        private fun date(text: String?): LocalDateTime? {
            text ?: return null
            return try {
                LocalDateTime.parse(text, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            } catch (_: DateTimeParseException) {
                try {
                    LocalDate.parse(text, DateTimeFormatter.ISO_LOCAL_DATE).atStartOfDay()
                } catch (_: DateTimeParseException) {
                    null
                }
            }
        }

        private fun duration(text: String?): Duration? {
            text ?: return null
            return try {
                Duration.parse(text)
            } catch (_: DateTimeParseException) {
                null
            }
        }

        private const val TABLE_NS = "urn:oasis:names:tc:opendocument:xmlns:table:1.0"
        private const val OFFICE_NS = "urn:oasis:names:tc:opendocument:xmlns:office:1.0"
        private const val TEXT_NS = "urn:oasis:names:tc:opendocument:xmlns:text:1.0"
        private const val DRAW_NS = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0"
        private const val CONFIG_NS = "urn:oasis:names:tc:opendocument:xmlns:config:1.0"

        private const val SETTINGS = "settings.xml"
        private val SPLIT_ITEMS = setOf("HorizontalSplitMode", "VerticalSplitMode", "HorizontalSplitPosition", "VerticalSplitPosition")

        private const val CANCEL_CHECK_ROWS = 256
        private const val SECONDS_PER_DAY = 86_400.0

        /** The most characters one `text:s` or `text:tab` gives (the text limit of an xlsx cell). zh-CN: 一个 `text:s` 或 `text:tab` 最多产生的字符数 (xlsx 单元格的文本上限). */
        private const val MAX_TEXT = 32_767

        private val NEW_LINE = Char(10)
        private val TAB = Char(9)

    }

}
