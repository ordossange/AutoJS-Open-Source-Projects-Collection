package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RawRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetCursor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetLayout
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.Closeable

/**
 * The writing side of one workbook (roadmap P2.3): `writeRows`, `setCells` and `setStyles` on the POI workbook of
 * [poi], whose [view] the reading calls of the handle then use.
 *
 * A csv or tsv file is edited as an overlay (roadmap D56): an empty in-memory XSSF workbook with one sheet of the same
 * name holds only the rows written after the [textRecords] records of the file, and [view] reads the file first and the
 * overlay after it. A write that reaches a record of the file, any structural change and a save to a workbook format
 * first import the file into the overlay ([materialize]); until then a save to the same text format copies the file and
 * appends the new rows, so appending to a large csv file neither loads nor rewrites it.
 *
 * zh-CN: 一个工作簿的写入一侧 (路线图 P2.3): 在 [poi] 的 POI 工作簿上执行 `writeRows`, `setCells` 与 `setStyles`, 句柄的读取调用随后
 * 使用其 [view]. csv 或 tsv 文件按叠加方式编辑 (路线图 D56): 一个空的内存 XSSF 工作簿, 含一个同名工作表, 只承载写在文件的
 * [textRecords] 条记录之后的行, [view] 先读文件, 再读叠加层. 写入触及文件中的记录, 任何结构性修改, 以及保存为工作簿格式时, 先把
 * 文件导入叠加层 ([materialize]); 在此之前保存为同一种文本格式时复制文件并追加新行, 因此向大 csv 文件追加时既不整体载入也不重写.
 */
class BookEditor private constructor(
    val poi: PoiBook,
    /** The csv or tsv file under the overlay, null for a workbook. zh-CN: 叠加层下的 csv 或 tsv 文件, 工作簿为 null. */
    val source: CsvBook?,
    /** Records of [source], empty records included. zh-CN: [source] 的记录数, 含空记录. */
    val textRecords: Int,
) : Closeable {

    init {
        // A new text of an inline string cell would not be kept (Q229 (a), D412). zh-CN: 内联字符串单元格的新文字不会被保存 (Q229 (a), D412).
        (poi.workbook as? XSSFWorkbook)?.let(InlineStrings::share)
    }

    val workbook: Workbook get() = poi.workbook

    val styles = StyleCache(poi.workbook)

    val cells = CellWriter(styles, poi.date1904, poi.limits)

    /** The format the workbook was opened or created with. zh-CN: 工作簿打开或新建时的格式. */
    val format: String get() = source?.format ?: poi.format

    val limits: SheetLimits get() = poi.limits

    /** The file of [source] is in the workbook (always true without one). zh-CN: [source] 的文件已在工作簿中 (没有时恒为 true). */
    var materialized: Boolean = source == null
        private set

    /** The book the reading calls use. zh-CN: 读取调用使用的工作簿. */
    val view: Book = if (source == null) poi else Overlay(source)

    /** The POI sheet of [meta] (a sheet of [view]). zh-CN: [meta] (属于 [view] 的工作表) 对应的 POI 工作表. */
    fun sheet(meta: SheetMeta): Sheet = workbook.getSheetAt(meta.index - 1)

    /**
     * `writeRows`: the chunk [rows] (arrays from column 1, objects by their keys) from `rowStart` on, after a header row
     * when `header` is true; then the layout keys of the last chunk of a sheet's write ([WriteLayout], appendix D Q22 (b)).
     * Answers the rows written, the header row included (host contract "Row Chunks", D63).
     * zh-CN: `writeRows`: 从 `rowStart` 起写入行块 [rows] (数组从第 1 列开始, 对象按键), `header` 为 true 时先写表头行; 然后应用一个工作表的
     * 写入的最后一块所带的版式键 ([WriteLayout], 附录 D Q22 (b)). 返回写入的行数, 含表头行 (宿主契约 "Row Chunks", D63).
     */
    fun writeRows(options: XlsxOptions, rows: List<Any?>, op: Op? = null): Int {
        val meta = view.resolve(options.sheet())
        val start = options.int(XlsxContract.KEY_ROW_START) ?: ((view.measure(meta, op).used?.lastRow ?: 0) + 1)
        if (start < 1) throw XlsxFailure.rangeInvalid("${XlsxContract.KEY_ROW_START} starts at 1, got $start").at(meta.name)
        val given = options.stringArray(XlsxContract.KEY_HEADER_NAMES)?.map { it.orEmpty() }
        val names = given ?: (rows.firstOrNull { it is Map<*, *> } as Map<*, *>?)?.keys?.map { it.toString() }
        val headed = options.boolean(XlsxContract.KEY_HEADER, false) && !names.isNullOrEmpty()
        val total = rows.size + if (headed) 1 else 0
        val layout = WriteLayout.of(options, limits, meta.name)
        if (total == 0) {
            layout?.apply(this, meta, start, start - 1, op)
            return 0
        }
        val last = start.toLong() + total - 1
        if (last > limits.maxRows) {
            throw XlsxFailure.limitExceeded("rows $start to $last are beyond the ${limits.maxRows} rows of the format").at(meta.name)
        }
        val write = CellWriter.Write(
            style = CellWriter.choice(options.string(XlsxContract.KEY_STYLE), options.int(XlsxContract.KEY_STYLE_ID)),
            dateFormat = options.string(XlsxContract.KEY_DATE_FORMAT)?.let { StyleSpec.numberFormat(it, XlsxContract.KEY_DATE_FORMAT) },
            formulas = options.boolean(XlsxContract.KEY_FORMULAS, false),
        )
        if (start <= textRecords) materialize(op)
        val sheet = sheet(meta)
        var row = start
        try {
            if (headed) cells.writeHeader(sheet, row++, names!!)
            for (value in rows) {
                op?.checkCancelled()
                when (value) {
                    is List<*> -> value.forEachIndexed { index, item -> cells.write(sheet, row, index + 1, item, write) }
                    is Map<*, *> -> (names ?: value.keys.map { it.toString() }).forEachIndexed { index, name ->
                        // A name without a key stays blank. zh-CN: 没有对应键的名称留空.
                        cells.write(sheet, row, index + 1, value[name], write)
                    }
                    null -> Unit
                    else -> throw XlsxFailure.invalid("a row must be an array or an object").at(meta.name, CellRef(row, 1).toA1())
                }
                row++
            }
        } finally {
            valuesEdited()
        }
        layout?.apply(this, meta, start, start + total - 1, op)
        return total
    }

    /**
     * `setCells`: the `entries` `[{ref, v, f, style}]` of one sheet; `style` is a style id. Answers the entries set.
     * zh-CN: `setCells`: 一个工作表的 `entries` `[{ref, v, f, style}]`; `style` 为样式 id. 返回设置的条目数.
     */
    fun setCells(options: XlsxOptions, op: Op? = null): Int {
        val meta = view.resolve(options.sheet())
        val text = options.string(XlsxContract.KEY_ENTRIES) ?: throw XlsxFailure.invalid("setCells needs ${XlsxContract.KEY_ENTRIES}")
        val entries = JsonValues.list(text, XlsxContract.KEY_ENTRIES).mapIndexed { index, raw -> entry(raw, index, meta) }
        if (entries.isEmpty()) return 0
        if (entries.any { it.ref.row <= textRecords }) materialize(op)
        val sheet = sheet(meta)
        try {
            for (entry in entries) {
                op?.checkCancelled()
                cells.writeEntry(sheet, entry.ref.row, entry.ref.column, entry.value, entry.formula, entry.style)
            }
        } finally {
            valuesEdited()
        }
        return entries.size
    }

    /**
     * `setStyles`: registers `style` (or checks `styleId`) and answers its id; with `range` also lays it over every
     * cell of the range (cells are created where missing), at most `MAX_CELLS_FULL_LOAD` cells.
     * zh-CN: `setStyles`: 注册 `style` (或校验 `styleId`) 并返回其 id; 带 `range` 时还把它叠加到范围内的每个单元格上 (缺少的单元格会新建),
     * 至多 `MAX_CELLS_FULL_LOAD` 个单元格.
     */
    fun setStyles(options: XlsxOptions, op: Op? = null): Int {
        if (!options.has(XlsxContract.KEY_STYLE) && !options.has(XlsxContract.KEY_STYLE_ID)) {
            throw XlsxFailure.invalid("setStyles needs ${XlsxContract.KEY_STYLE} or ${XlsxContract.KEY_STYLE_ID}")
        }
        val choice = CellWriter.choice(options.string(XlsxContract.KEY_STYLE), options.int(XlsxContract.KEY_STYLE_ID))
        val id = choice.spec?.let { styles.register(it) } ?: choice.id!!.also { styles.styleAt(it) }
        val range = options.range(limits) ?: return id
        val meta = view.resolve(options.sheet())
        overlay(meta, range, choice, op)
        return id
    }

    /**
     * Lays [choice] over the style of every cell of [range] in [meta] (cells are created where missing); when [bounded],
     * at most `MAX_CELLS_FULL_LOAD` cells (`setStyles`), otherwise any block (the layout of `writeRows` over the rows it
     * wrote, [WriteLayout]).
     * zh-CN: 把 [choice] 叠加到 [meta] 中 [range] 内每个单元格的样式上 (缺少的单元格会新建); [bounded] 为 true 时至多 `MAX_CELLS_FULL_LOAD` 个
     * 单元格 (`setStyles`), 否则不限 (`writeRows` 的版式作用于其写入的行, [WriteLayout]).
     */
    fun overlay(meta: SheetMeta, range: CellRange, choice: CellWriter.Choice, op: Op? = null, bounded: Boolean = true) {
        if (choice.isEmpty) return
        if (bounded && range.cellCount > XlsxContract.MAX_CELLS_FULL_LOAD) {
            throw XlsxFailure.limitExceeded("${range.toA1(limits)} holds ${range.cellCount} cells; a style is laid over at most ${XlsxContract.MAX_CELLS_FULL_LOAD}").at(meta.name)
        }
        if (range.firstRow <= textRecords) materialize(op)
        val sheet = sheet(meta)
        try {
            for (r in range.firstRow..range.lastRow) {
                op?.checkCancelled()
                val row = sheet.getRow(r - 1) ?: sheet.createRow(r - 1)
                for (c in range.firstColumn..range.lastColumn) {
                    val cell = row.getCell(c - 1) ?: row.createCell(c - 1)
                    val style = cells.choose(cell.cellStyle, choice)
                    if (style !== cell.cellStyle) cell.cellStyle = style
                }
            }
        } finally {
            edited()
        }
    }

    /**
     * Imports the records of [source] into the overlay sheet (no-op for a workbook or once done). Fields become cells
     * as the file was opened (`parseNumbers`, `parseBooleans`); an empty field is no cell. [progress] gets the cells
     * made so far now and then (the viewer's whole csv load, D465).
     * zh-CN: 把 [source] 的记录导入叠加层工作表 (工作簿或已导入时不做任何事). 字段按文件打开时的设置 (`parseNumbers`, `parseBooleans`)
     * 成为单元格; 空字段不成为单元格. [progress] 不时得到已生成的单元格数 (查看器整份载入 csv, D465).
     */
    fun materialize(op: Op? = null, progress: ((Long) -> Unit)? = null) {
        val csv = source ?: return
        if (materialized) return
        val sheet = workbook.getSheetAt(0)
        var made = 0L
        var reported = 0L
        csv.cursor(1, op, csv.parse).use { cursor ->
            while (true) {
                val raw = cursor.next() ?: break
                if (raw.row > textRecords) break
                if (raw.cells.isEmpty()) continue
                if (progress != null) {
                    made += raw.cells.size
                    if (made - reported >= PROGRESS_CELLS) {
                        reported = made
                        progress(made)
                    }
                }
                val row = sheet.getRow(raw.row - 1) ?: sheet.createRow(raw.row - 1)
                for (data in raw.cells) {
                    val cell = row.createCell(data.column - 1)
                    try {
                        when (data.type) {
                            XlsxContract.CELL_TYPE_NUMBER -> cell.setCellValue(data.number)
                            XlsxContract.CELL_TYPE_BOOLEAN -> cell.setCellValue(data.number != 0.0)
                            else -> cell.setCellValue(data.string.orEmpty())
                        }
                    } catch (e: IllegalArgumentException) {
                        throw XlsxFailure.limitExceeded("a field holds more than ${CellWriter.MAX_TEXT} characters")
                            .at(sheet.sheetName, CellRef(raw.row, data.column).toA1())
                    }
                }
            }
        }
        materialized = true
        poi.invalidate()
    }

    /**
     * Values or the structure changed since the formulas were last evaluated, so a save with `evaluate` evaluates them
     * again ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Evaluator], roadmap D57); an
     * opened workbook saved without such edits keeps the cached results it came with.
     * zh-CN: 自上次计算公式以来值或结构有改动, 因此带 `evaluate` 的保存重新计算公式 ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Evaluator],
     * 路线图 D57); 没有此类改动的已打开工作簿保存时保留其原有的缓存结果.
     */
    var stale: Boolean = false

    /**
     * Values or the structure changed since the chart caches were last refreshed, so the next save rewrites them from
     * the cells ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartCaches], roadmap Q163).
     * zh-CN: 自上次刷新图表缓存以来值或结构有改动, 因此下一次保存按单元格重写它们 ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartCaches],
     * 路线图 Q163).
     */
    var chartsStale: Boolean = false

    /** Called after every edit. zh-CN: 每次编辑之后调用. */
    fun edited() {
        poi.invalidate()
    }

    /**
     * Called after an edit of values or structure (cells, rows, columns, sheets); marks the formulas [stale].
     * zh-CN: 在改动值或结构 (单元格, 行, 列, 工作表) 的编辑之后调用; 把公式标记为 [stale].
     */
    fun valuesEdited() {
        stale = true
        chartsStale = true
        edited()
    }

    override fun close() {
        poi.close()
    }

    /**
     * The records of [source] as text cells (no number or boolean parsing) followed by the overlay rows, for rewriting
     * the file in another text format without changing a field such as `007` or `1.50`; the overlay alone once
     * [materialized].
     * zh-CN: [source] 的记录作为文本单元格 (不解析数字与布尔值), 其后是叠加层的行; 用于以另一种文本格式重写文件而不改动 `007` 或 `1.50`
     * 这样的字段; [materialized] 之后只有叠加层.
     */
    fun verbatimCursor(op: Op? = null): SheetCursor =
        if (materialized || source == null) poi.cursor(poi.sheets[0], 1, op) else joined(1, op, VERBATIM)

    private fun joined(fromRow: Int, op: Op?, parse: CsvParse): SheetCursor {
        val csv = source!!
        return object : SheetCursor {
            private var text: SheetCursor? = if (fromRow <= textRecords) csv.cursor(fromRow, op, parse) else null

            private var added: SheetCursor? = null

            override fun next(): RawRow? {
                text?.let { cursor ->
                    val row = cursor.next()
                    if (row != null && row.row <= textRecords) return row
                    cursor.close()
                    text = null
                }
                val cursor = added ?: poi.cursor(poi.sheets[0], maxOf(fromRow, textRecords + 1), op).also { added = it }
                return cursor.next()
            }

            override fun close() {
                text?.close()
                added?.close()
            }
        }
    }

    private class Entry(val ref: CellRef, val value: Any?, val formula: String?, val style: Int?)

    private fun entry(raw: Any?, index: Int, meta: SheetMeta): Entry {
        val label = "${XlsxContract.KEY_ENTRIES}[$index]"
        val map = raw as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be an object {ref, v, f, style}").at(meta.name)
        val unknown = map.keys.filter { it !in ENTRY_KEYS }
        if (unknown.isNotEmpty()) throw XlsxFailure.invalid("$label takes ref, v, f and style; ${unknown.joinToString { "'$it'" }} are unknown").at(meta.name)
        val refText = map["ref"] as? String ?: throw XlsxFailure.invalid("$label needs a 'ref' string").at(meta.name)
        val ref = try {
            Ranges.cell(refText, limits)
        } catch (e: XlsxFailure) {
            throw e.at(meta.name, refText)
        }
        val formula = when (val f = map[XlsxContract.FIELD_FORMULA]) {
            null -> null
            is String -> f
            else -> throw XlsxFailure.invalid("the 'f' of $label must be a string").at(meta.name, refText)
        }
        val style = when (val s = map[XlsxContract.FIELD_STYLE]) {
            null -> null
            is Double -> if (s == Math.floor(s) && s >= 0 && s <= Int.MAX_VALUE) s.toInt() else throw XlsxFailure.invalid("the 'style' of $label must be a style id").at(meta.name, refText)
            else -> throw XlsxFailure.invalid("the 'style' of $label must be a style id").at(meta.name, refText)
        }
        return Entry(ref, map[XlsxContract.FIELD_VALUE], formula, style)
    }

    /**
     * The csv or tsv file followed by the overlay rows, or the overlay alone once [materialized] (roadmap D56).
     * zh-CN: csv 或 tsv 文件, 其后是叠加层的行; [materialized] 之后只有叠加层 (路线图 D56).
     */
    private inner class Overlay(private val csv: CsvBook) : Book {

        override val format: String get() = csv.format

        override val mode: String get() = XlsxContract.MODE_FULL

        override val date1904: Boolean get() = false

        override val limits: SheetLimits get() = csv.limits

        override val sizeBytes: Long get() = csv.sizeBytes

        override val sheets: List<SheetMeta>
            get() {
                if (materialized) return poi.sheets
                val text = csv.measure(csv.sheets[0]).used
                val added = poi.sheets[0].used
                return listOf(SheetMeta(csv.sheets[0].name, 1, false, union(text, added)))
            }

        override fun infoExtras(): Map<String, Any?> = csv.infoExtras()

        override fun layout(sheet: SheetMeta, op: Op?): SheetLayout = poi.layout(poi.sheets[sheet.index - 1], op)

        override fun measure(sheet: SheetMeta, op: Op?): SheetMeta = sheets[sheet.index - 1]

        override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor =
            if (materialized) poi.cursor(poi.sheets[sheet.index - 1], fromRow, op) else joined(fromRow, op, csv.parse)

        override fun cell(sheet: SheetMeta, ref: CellRef, op: Op?): CellData? =
            if (materialized || ref.row > textRecords) poi.cell(poi.sheets[sheet.index - 1], ref, op) else csv.cell(csv.sheets[0], ref, op)

        override fun close() = Unit

    }

    companion object {

        private val VERBATIM = CsvParse(numbers = false, booleans = false)

        /** Cells between two reports of [materialize]. zh-CN: [materialize] 两次报告之间的单元格数. */
        private const val PROGRESS_CELLS = 2048L

        private val ENTRY_KEYS = setOf("ref", XlsxContract.FIELD_VALUE, XlsxContract.FIELD_FORMULA, XlsxContract.FIELD_STYLE)

        /**
         * The editor of an opened [book]: a POI workbook is edited in place, a csv or tsv file through an overlay
         * (counting its records once); a workbook opened in mode `stream` is `READ_ONLY`.
         * zh-CN: 已打开的 [book] 的编辑器: POI 工作簿就地编辑, csv 或 tsv 文件经叠加层编辑 (统计一次其记录数); 以 `stream` 模式打开的
         * 工作簿报 `READ_ONLY`.
         */
        fun of(book: Book, op: Op? = null): BookEditor = when (book) {
            is PoiBook -> BookEditor(book, null, 0)
            is CsvBook -> {
                val records = book.cursor(1, op, book.parse).use { cursor ->
                    var last = 0
                    while (true) last = (cursor.next() ?: break).row
                    last
                }
                val workbook = XSSFWorkbook()
                workbook.createSheet(book.sheets[0].name)
                BookEditor(PoiBook.wrap(workbook, book.format, 0L), book, records)
            }
            else -> throw XlsxFailure.readOnly("a workbook opened in mode '${book.mode}' cannot be written")
        }

        /** `create`: an empty workbook of [format]. zh-CN: `create`: [format] 格式的空工作簿. */
        fun create(format: String): BookEditor {
            if (format == XlsxContract.FORMAT_XLSM) {
                throw XlsxFailure.unsupported("a new workbook has no macros to keep; create xlsx and save it as xlsx (roadmap D33)")
            }
            return BookEditor(PoiBook.create(format), null, 0)
        }

        /**
         * An editor over [book] in place of [previous], for the viewer's undo of a structural edit, which reloads the
         * workbook from a checkpoint (roadmap P3.2): the format, the csv or tsv source with its record count, the import
         * state and the encryption carry over, the formulas count as stale. [previous] is left open.
         * zh-CN: 代替 [previous] 的 [book] 编辑器, 供查看器撤销结构编辑时使用 (从检查点重新载入工作簿, 路线图 P3.2): 沿用格式, csv 或
         * tsv 源及其记录数, 导入状态与加密方式, 公式视为过期. [previous] 保持打开.
         */
        fun restored(previous: BookEditor, book: PoiBook): BookEditor {
            book.encryption = previous.poi.encryption
            return BookEditor(book, previous.source, previous.textRecords).also {
                it.materialized = previous.materialized
                it.stale = true
                it.chartsStale = true
            }
        }

        private fun union(a: CellRange?, b: CellRange?): CellRange? = when {
            a == null -> b
            b == null -> a
            else -> CellRange(minOf(a.firstRow, b.firstRow), minOf(a.firstColumn, b.firstColumn), maxOf(a.lastRow, b.lastRow), maxOf(a.lastColumn, b.lastColumn))
        }

    }

}
