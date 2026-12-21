package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ColumnAutoWidth
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.LayoutValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.xssf.streaming.GZIPSheetDataWriter
import org.apache.poi.xssf.streaming.SXSSFEvaluationWorkbook
import org.apache.poi.xssf.streaming.SXSSFSheet
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.streaming.SheetDataWriter
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.FileInputStream
import java.io.FilterInputStream
import java.io.InputStream
import java.io.OutputStream
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * The writer of `createWriter` (roadmap P2.3, D79): rows go out as they arrive and are not kept, so a script writes more
 * rows than a workbook in memory holds. xlsx goes through SXSSF (a window of [ROW_WINDOW] rows, rows above it in
 * compressed temporary files of the cache directory, styles shared by [StyleCache] instead of one per cell), csv and tsv
 * are written to the output directly. `addSheet` starts a sheet (one for csv and tsv), `addRows` appends one chunk after
 * the last written row and is atomic (a chunk that fails leaves no row of it), [finish] completes the file and [discard]
 * drops it.
 *
 * Rows follow `writeRows`: arrays from column 1, objects by the `headerNames` of the sheet or, without them, by the keys
 * of the first object row, which also become the header row when the sheet is still empty (host contract "Row Chunks").
 * `addSheet` with `header` false writes no header row: `headerNames` then only order the columns of object rows
 * (roadmap appendix D Q12 (b)). [rowCount] counts data rows of every sheet, header rows excluded (D63). The writer does not evaluate formulas: SXSSF
 * keeps only the window in memory, so a workbook with formulas is marked for recalculation when it is opened.
 *
 * zh-CN: `createWriter` 的写入器 (路线图 P2.3, D79): 行到达即写出且不保留, 因此脚本可写入超过内存工作簿容量的行. xlsx 经 SXSSF
 * 写出 (窗口 [ROW_WINDOW] 行, 窗口之上的行进入缓存目录中的压缩临时文件, 样式由 [StyleCache] 共用而非逐单元格新建), csv 与 tsv 直接写到
 * 输出. `addSheet` 开始一个工作表 (csv 与 tsv 只有一个), `addRows` 在最后写入的行之后追加一块且具有原子性 (失败的块不留下任何行),
 * [finish] 完成文件, [discard] 丢弃文件.
 * 行的规则与 `writeRows` 相同: 数组从第 1 列开始, 对象按工作表的 `headerNames` 写入, 没有时按第一个对象行的键写入, 工作表仍为空时
 * 这些键同时成为表头行 (宿主契约 "Row Chunks"). `addSheet` 的 `header` 为 false 时不写表头行, `headerNames` 只决定对象行的列序
 * (路线图附录 D Q12 (b)). [rowCount] 统计所有工作表的数据行, 不含表头行 (D63). 写入器不计算公式: SXSSF 只在
 * 内存中保留窗口, 因此含公式的工作簿标记为打开时重新计算.
 */
sealed class StreamingWriter(val format: String) {

    /** Data rows written to every sheet, header rows excluded (D63). zh-CN: 所有工作表写入的数据行, 不含表头行 (D63). */
    var rowCount: Long = 0L
        protected set

    protected val warnings = LinkedHashSet<String>()

    /**
     * The output is a workbook, written from its start when the writer finishes; text is written as rows arrive.
     * zh-CN: 输出为工作簿, 在写入器完成时从头写出; 文本随行到达而写出.
     */
    abstract val workbook: Boolean

    /** Starts a sheet and answers its `sheetInfo`. zh-CN: 开始一个工作表并返回其 `sheetInfo`. */
    abstract fun addSheet(options: XlsxOptions): LinkedHashMap<String, Any?>

    /**
     * Appends [rows] to the current sheet with the call [style]; answers [rowCount].
     * zh-CN: 以调用样式 [style] 向当前工作表追加 [rows]; 返回 [rowCount].
     */
    abstract fun addRows(rows: List<Any?>, style: CellWriter.Choice): Long

    /**
     * Completes the file into [out] and answers the `result` document; [tempDir] holds the files of encryption.
     * [progress] gets the rows of every sheet as the total and the rows written so far (roadmap appendix D Q43 (a),
     * D120): an xlsx writer counts the rows of each sheet as they go into the package, a csv / tsv writer has written
     * all of them already.
     * zh-CN: 把文件完成到 [out] 并返回 `result` 文档; [tempDir] 存放加密所需的文件. [progress] 收到所有工作表的行数作为总数, 以及已写出的
     * 行数 (路线图附录 D Q43 (a), D120): xlsx 写入器在各工作表的行写入包时计数, csv / tsv 写入器此时已写完全部行.
     */
    abstract fun finish(out: OutputStream, tempDir: File, op: Op?, progress: RowProgress? = null): LinkedHashMap<String, Any?>

    /** Drops what the writer holds; idempotent. zh-CN: 丢弃写入器持有的内容; 可重复调用. */
    abstract fun discard()

    /**
     * `writer.addChart` (roadmap P8.3, D251): adds the chart of `chart` to the current sheet; a csv / tsv writer is
     * `UNSUPPORTED`.
     * zh-CN: `writer.addChart` (路线图 P8.3, D251): 把 `chart` 的图表加到当前工作表; csv / tsv 写入器报 `UNSUPPORTED`.
     */
    open fun addChart(options: XlsxOptions): ChartModel =
        throw XlsxFailure.unsupported("$format files hold no charts; write xlsx to add charts (roadmap D251)")

    /** A sheet being written. zh-CN: 正在写入的工作表. */
    protected open class Target(val name: String, val index: Int) {

        /** Column names of object rows. zh-CN: 对象行的列名. */
        var names: List<String>? = null

        /**
         * The sheet heads object rows with a header row (`addSheet` key `header`, default true; false writes none, roadmap
         * appendix D Q12 (b)).
         * zh-CN: 工作表为对象行写表头行 (`addSheet` 的 `header` 键, 默认 true; false 时不写, 路线图附录 D Q12 (b)).
         */
        var header: Boolean = true

        var lastRow: Int = 0

        var lastColumn: Int = 0

    }

    protected val targets = ArrayList<Target>()

    /**
     * The column names a chunk writes objects by and whether they make a header row first: the `headerNames` of the
     * sheet, or the keys of the first object row, which head the sheet when nothing is written yet.
     * zh-CN: 一块行写入对象所按的列名, 以及是否先写表头行: 工作表的 `headerNames`, 或第一个对象行的键; 工作表尚无内容时这些键成为表头.
     */
    protected fun namesOf(target: Target, rows: List<Any?>): Pair<List<String>?, Boolean> {
        target.names?.let { return it to false }
        val keys = (rows.firstOrNull { it is Map<*, *> } as Map<*, *>?)?.keys?.map { it.toString() } ?: return null to false
        return keys to (target.header && target.lastRow == 0 && keys.isNotEmpty())
    }

    /** Keeps the names a chunk took from its keys for the later chunks. zh-CN: 保留一块从键得到的列名, 供后续各块使用. */
    protected fun keep(target: Target, names: List<String>?) {
        if (target.names == null && !names.isNullOrEmpty()) target.names = names
    }

    protected fun checkRows(target: Target, total: Int) {
        val last = target.lastRow.toLong() + total
        if (last > LIMITS.maxRows) {
            throw XlsxFailure.limitExceeded("rows ${target.lastRow + 1} to $last are beyond the ${LIMITS.maxRows} rows of the format").at(target.name)
        }
    }

    protected fun sheetInfo(target: Target, freeze: Pair<Int, Int>?, autoFilter: String?): LinkedHashMap<String, Any?> =
        linkedMapOf<String, Any?>("name" to target.name, "index" to target.index, "rows" to target.lastRow, "cols" to target.lastColumn).apply {
            if (target.lastRow > 0 && target.lastColumn > 0) put("dimension", CellRange(1, 1, target.lastRow, target.lastColumn).toA1(LIMITS))
            put("hidden", false)
            put("merges", emptyList<String>())
            if (freeze != null && (freeze.first > 0 || freeze.second > 0)) put("freeze", linkedMapOf("rows" to freeze.first, "cols" to freeze.second))
            autoFilter?.let { put("autoFilter", it) }
        }

    protected fun result(sizeBytes: Long): LinkedHashMap<String, Any?> = linkedMapOf(
        "format" to format,
        "sheets" to targets.map { linkedMapOf("name" to it.name, "rows" to it.lastRow, "cols" to it.lastColumn) },
        "sizeBytes" to sizeBytes,
        "warnings" to warnings.toList(),
    )

    protected fun checkName(name: String) {
        if (name.isEmpty() || name.length > XlsxContract.MAX_SHEET_NAME_CHARS) {
            throw XlsxFailure.invalid("a sheet name has 1 to ${XlsxContract.MAX_SHEET_NAME_CHARS} characters, \"$name\" has ${name.length}")
        }
        name.firstOrNull { it in FORBIDDEN }?.let { throw XlsxFailure.invalid("a sheet name cannot contain '$it': \"$name\"") }
        if (name.startsWith('\'') || name.endsWith('\'')) throw XlsxFailure.invalid("a sheet name cannot start or end with an apostrophe: \"$name\"")
        targets.firstOrNull { it.name.equals(name, ignoreCase = true) }?.let { throw XlsxFailure.invalid("a sheet named \"${it.name}\" already exists") }
    }

    /** The xlsx writer over SXSSF. zh-CN: 基于 SXSSF 的 xlsx 写入器. */
    private class WorkbookStream(private val password: String?) : StreamingWriter(XlsxContract.FORMAT_XLSX) {

        override val workbook: Boolean get() = true

        /** The [RowProgress] of [finish] and the rows it has put into the package. zh-CN: [finish] 的 [RowProgress] 及已写入包的行数. */
        private var injecting: RowProgress? = null

        private var injected = 0L

        // SXSSF reads the temporary XML of each sheet once, when it writes the package; counting its rows there is the
        // progress of close (D120). zh-CN: SXSSF 只在写出包时读取各工作表的临时 XML 一次; 在那里数行即为 close 的进度 (D120).
        private val book = object : SXSSFWorkbook(null, -1, true, false) {
            override fun createSheetDataWriter(): SheetDataWriter = RowCountingSheetData(::rowInjected)
        }

        private val evaluation by lazy { SXSSFEvaluationWorkbook.create(book) }

        // SXSSF stores a formula without parsing it; parsing first turns a bad formula into FORMULA_ERROR at its cell.
        // zh-CN: SXSSF 不解析就保存公式; 先行解析使错误的公式在其单元格处报 FORMULA_ERROR.
        private val cells = CellWriter(StyleCache(book), false, LIMITS) { cell, text ->
            FormulaParser.parse(text, evaluation, FormulaType.CELL, book.getSheetIndex(cell.sheet), cell.rowIndex)
        }

        private val autoWidths by lazy { ColumnAutoWidth(PoiBook.wrap(book, XlsxContract.FORMAT_XLSX, 0L)) }

        private var current: Sheetwork? = null

        private var disposed = false

        private inner class Sheetwork(name: String, index: Int, val sheet: SXSSFSheet) : Target(name, index) {

            /** Widest text of each `"auto"` column so far (0-based column to characters). zh-CN: 各 `"auto"` 列至今最宽的文本 (0 基列到字符数). */
            val auto = LinkedHashMap<Int, Double>()

            var filterWritten = false

        }

        override fun addSheet(options: XlsxOptions): LinkedHashMap<String, Any?> {
            checkOpen()
            val name = options.string(XlsxContract.KEY_NAME) ?: unique()
            checkName(name)
            val widths = options.string(XlsxContract.KEY_COLUMN_WIDTHS)?.let { LayoutValues.columnWidths(it, LIMITS, XlsxContract.KEY_COLUMN_WIDTHS) }
            val freeze = options.string(XlsxContract.KEY_FREEZE)?.let { LayoutValues.freeze(it, LIMITS, XlsxContract.KEY_FREEZE) }
            val filter = options.string(XlsxContract.KEY_AUTO_FILTER)
            val filterRange = filter?.takeIf { it != XlsxContract.AUTO_FILTER_USED_RANGE }?.let { Ranges.parse(it, LIMITS) }
            val names = headerNames(options)
            current?.let(::endSheet)
            val sheet = try {
                book.createSheet(name)
            } catch (e: IllegalArgumentException) {
                throw XlsxFailure.invalid("cannot add the sheet \"$name\": ${e.message}")
            }
            val target = Sheetwork(name, targets.size + 1, sheet)
            target.header = options.boolean(XlsxContract.KEY_HEADER, true)
            targets += target
            current = target
            target.names = names
            if (names != null && target.header) {
                cells.writeHeader(sheet, 1, names)
                target.lastRow = 1
                target.lastColumn = names.size
            }
            widths?.forEach { (column, width) ->
                if (width == null) target.auto[column - 1] = 0.0 else sheet.setColumnWidth(column - 1, (width * 256).roundToInt())
            }
            freeze?.let { (rows, cols) -> if (rows > 0 || cols > 0) sheet.createFreezePane(cols, rows) }
            filterRange?.let { sheet.setAutoFilter(SheetProps.address(it)) }
            target.filterWritten = filter == XlsxContract.AUTO_FILTER_USED_RANGE
            if (target.lastRow > 0) measure(target, 0..0)
            return sheetInfo(target, freeze, filterRange?.toA1(LIMITS) ?: filter)
        }

        override fun addRows(rows: List<Any?>, style: CellWriter.Choice): Long {
            checkOpen()
            val target = current ?: implicitSheet()
            val (names, headed) = namesOf(target, rows)
            val total = rows.size + if (headed) 1 else 0
            if (total == 0) return rowCount
            checkRows(target, total)
            val sheet = target.sheet
            val write = CellWriter.Write(style = style)
            val first = target.lastRow + 1
            var row = first
            var widest = target.lastColumn
            val formulas = cells.wroteFormulas
            try {
                if (headed) {
                    cells.writeHeader(sheet, row++, names!!)
                    widest = max(widest, names.size)
                }
                for (value in rows) {
                    when (value) {
                        is List<*> -> {
                            value.forEachIndexed { index, item -> cells.write(sheet, row, index + 1, item, write) }
                            widest = max(widest, value.size)
                        }
                        is Map<*, *> -> {
                            val columns = names ?: value.keys.map { it.toString() }
                            // A name without a key stays blank. zh-CN: 没有对应键的名称留空.
                            columns.forEachIndexed { index, name -> cells.write(sheet, row, index + 1, value[name], write) }
                            widest = max(widest, columns.size)
                        }
                        null -> Unit
                        else -> throw XlsxFailure.invalid("a row must be an array or an object").at(target.name, CellRef(row, 1).toA1())
                    }
                    row++
                }
            } catch (e: Throwable) {
                // The rows of the chunk are still in the window: removing them leaves the sheet as it was.
                // zh-CN: 该块的行仍在窗口中: 删除它们即可使工作表恢复原状.
                for (index in first - 1 until row) sheet.getRow(index)?.let(sheet::removeRow)
                cells.wroteFormulas = formulas
                throw e
            }
            keep(target, names)
            target.lastRow = row - 1
            target.lastColumn = widest
            measure(target, first - 1 until row - 1)
            sheet.flushRows(ROW_WINDOW)
            rowCount += rows.size
            return rowCount
        }

        override fun finish(out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
            checkOpen()
            try {
                current?.let(::endSheet)
                current = null
                if (targets.isEmpty()) implicitSheet()
                progress?.total(targets.sumOf { it.lastRow.toLong() })
                injecting = progress
                // SXSSF cannot evaluate a workbook it does not hold; Excel recalculates it on open (D79).
                // zh-CN: SXSSF 无法计算未全部持有的工作簿; 由 Excel 在打开时重新计算 (D79).
                if (cells.wroteFormulas) book.setForceFormulaRecalculation(true)
                op?.checkCancelled()
                val counted = Saver.Counting(out, op)
                CryptoWriter.write(XlsxContract.FORMAT_XLSX, password, counted, tempDir, op) { book.write(it) }
                counted.flush()
                return result(counted.count)
            } finally {
                discard()
            }
        }

        /**
         * The chart goes on the XSSF sheet under the SXSSF sheet, which SXSSF writes with its drawing; the series keep
         * references only (their rows may be flushed already), and a reader computes the caches (D251).
         * zh-CN: 图表加在 SXSSF 工作表之下的 XSSF 工作表上, SXSSF 连同其绘图一起写出; 系列只保留引用 (其行可能已被冲刷), 缓存由读取方计算 (D251).
         */
        override fun addChart(options: XlsxOptions): ChartModel {
            checkOpen()
            val target = current ?: implicitSheet()
            val text = options.string(XlsxContract.KEY_CHART) ?: throw XlsxFailure.invalid("addChart needs ${XlsxContract.KEY_CHART}")
            return try {
                val spec = ChartSpec.parse(text, LIMITS)
                val xssf = book.xssfWorkbook
                Charts.add(xssf, xssf.getSheet(target.name), spec, LIMITS, cache = false, usedColumns = target.lastColumn)
            } catch (e: XlsxFailure) {
                throw e.at(target.name)
            }
        }

        private fun rowInjected() {
            injecting?.rows(++injected)
        }

        override fun discard() {
            if (disposed) return
            disposed = true
            // close deletes the temporary files of the sheets (dispose) first. zh-CN: close 会先删除各工作表的临时文件 (dispose).
            runCatching { book.close() }
        }

        private fun checkOpen() {
            if (disposed) throw XlsxFailure.sessionClosed("the writer is closed")
        }

        private fun implicitSheet(): Sheetwork {
            val name = unique()
            val target = Sheetwork(name, targets.size + 1, book.createSheet(name))
            targets += target
            current = target
            return target
        }

        private fun unique(): String = generateSequence(1) { it + 1 }.map { "Sheet$it" }.first { name -> targets.none { it.name.equals(name, ignoreCase = true) } }

        /** Widens the `"auto"` columns by the window rows [rows] (0-based). zh-CN: 按窗口中的行 [rows] (0 基) 加宽 `"auto"` 列. */
        private fun measure(target: Sheetwork, rows: IntRange) {
            if (target.auto.isEmpty()) return
            val measured = rows.first until minOf(rows.last + 1, ColumnAutoWidth.MAX_ROWS)
            if (measured.isEmpty()) return
            for ((column, widest) in target.auto) {
                autoWidths.width(target.sheet, column, measured)?.let { if (it > widest) target.auto[column] = it }
            }
        }

        /** Applies the auto widths and the `*` filter of [target]. zh-CN: 应用 [target] 的自动列宽与 `*` 筛选. */
        private fun endSheet(target: Sheetwork) {
            for ((column, width) in target.auto) {
                if (width > 0.0) target.sheet.setColumnWidth(column, (width * 256).roundToInt())
            }
            if (target.filterWritten && target.lastRow > 0 && target.lastColumn > 0) {
                target.sheet.setAutoFilter(SheetProps.address(CellRange(1, 1, target.lastRow, target.lastColumn)))
            }
        }

    }

    /** The csv / tsv writer: one sheet, records written as chunks arrive. zh-CN: csv / tsv 写入器: 一个工作表, 记录随块到达写出. */
    private class TextStream(format: String, options: XlsxOptions, output: () -> OutputStream) : StreamingWriter(format) {

        override val workbook: Boolean get() = false

        private val counted = Saver.Counting(output(), null)

        private val writer = CsvWriter(
            counted,
            charset = options.string(XlsxContract.KEY_ENCODING)?.let(EncodingDetector::forName) ?: Charsets.UTF_8,
            delimiter = options.string(XlsxContract.KEY_DELIMITER)?.let(CsvText::delimiter) ?: CsvText.defaultDelimiter(format),
            bom = options.boolean(XlsxContract.KEY_BOM, true),
        )

        private var closed = false

        override fun addSheet(options: XlsxOptions): LinkedHashMap<String, Any?> {
            checkOpen()
            if (targets.isNotEmpty()) throw XlsxFailure.unsupported("a $format file holds one sheet")
            LAYOUT_KEYS.firstOrNull { options.has(it) }?.let { throw XlsxFailure.invalid("a $format file has no layout; '$it' applies to xlsx") }
            val name = options.string(XlsxContract.KEY_NAME) ?: DEFAULT_SHEET
            checkName(name)
            val target = Target(name, 1)
            target.header = options.boolean(XlsxContract.KEY_HEADER, true)
            val names = headerNames(options)
            target.names = names
            if (names != null && target.header) {
                write(listOf(names))
                target.lastRow = 1
                target.lastColumn = names.size
            }
            targets += target
            return sheetInfo(target, null, null)
        }

        override fun addRows(rows: List<Any?>, style: CellWriter.Choice): Long {
            checkOpen()
            val target = targets.firstOrNull() ?: Target(DEFAULT_SHEET, 1).also { targets += it }
            if (!style.isEmpty) warnings += styleWarning
            val (names, headed) = namesOf(target, rows)
            val total = rows.size + if (headed) 1 else 0
            if (total == 0) return rowCount
            checkRows(target, total)
            // Every record of the chunk is made before any is written, so a bad value leaves the file as it was.
            // zh-CN: 先生成该块的全部记录再写出, 因此错误的值不会改动文件.
            val records = ArrayList<List<String?>>(total)
            var row = target.lastRow + 1
            if (headed) {
                records += names!!
                row++
            }
            for (value in rows) {
                records += when (value) {
                    is List<*> -> value.mapIndexed { index, item -> field(item, target, row, index + 1) }
                    is Map<*, *> -> (names ?: value.keys.map { it.toString() }).mapIndexed { index, name -> field(value[name], target, row, index + 1) }
                    null -> emptyList()
                    else -> throw XlsxFailure.invalid("a row must be an array or an object").at(target.name, CellRef(row, 1).toA1())
                }
                row++
            }
            write(records)
            keep(target, names)
            target.lastRow = row - 1
            target.lastColumn = max(target.lastColumn, records.maxOf { it.size })
            rowCount += rows.size
            return rowCount
        }

        override fun finish(out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
            checkOpen()
            if (targets.isEmpty()) targets += Target(DEFAULT_SHEET, 1)
            writer.flush()
            val rows = targets.sumOf { it.lastRow.toLong() }
            progress?.total(rows)
            progress?.rows(rows)
            if (writer.replaced > 0) warnings += "${writer.replaced} characters the encoding ${writer.charset.name()} cannot hold were written as '?'"
            closed = true
            return result(counted.count)
        }

        override fun discard() {
            if (closed) return
            closed = true
            runCatching { writer.flush() }
        }

        private fun write(records: List<List<String?>>) {
            records.forEach(writer::writeRecord)
        }

        private fun checkOpen() {
            if (closed) throw XlsxFailure.sessionClosed("the writer is closed")
        }

        private fun field(value: Any?, target: Target, row: Int, column: Int): String? {
            if (column > LIMITS.maxColumns) {
                throw XlsxFailure.limitExceeded("column $column is beyond the ${LIMITS.maxColumns} columns of the format").at(target.name, CellRef(row, LIMITS.maxColumns).toA1())
            }
            return when (value) {
                null -> null
                is String -> value
                is Double -> Saver.plain(value)
                is Number -> Saver.plain(value.toDouble())
                is Boolean -> if (value) "TRUE" else "FALSE"
                is RowDate -> {
                    val serial = if (value.epochMillis.isFinite()) CellDates.epochMillisToSerial(Math.round(value.epochMillis), false) else null
                    if (serial == null || serial < 0.0) {
                        throw XlsxFailure.invalid("the date is outside the 1900 date system").at(target.name, CellRef(row, column).toA1())
                    }
                    Saver.dateText(serial, false)
                }
                is Map<*, *> -> {
                    val unknown = value.keys.filter { it !in CELL_KEYS }
                    if (unknown.isNotEmpty()) {
                        throw XlsxFailure.invalid("a cell object takes v, f and style; ${unknown.joinToString { "'$it'" }} are unknown").at(target.name, CellRef(row, column).toA1())
                    }
                    if (value[XlsxContract.FIELD_FORMULA] != null) warnings += "$format has no formulas; their values were written as given"
                    if (value[XlsxContract.FIELD_STYLE] != null) warnings += styleWarning
                    val inner = value[XlsxContract.FIELD_VALUE]
                    if (inner is Map<*, *> || inner is List<*>) {
                        throw XlsxFailure.invalid("the 'v' of a cell object must be a number, a string, a boolean, a date or null").at(target.name, CellRef(row, column).toA1())
                    }
                    field(inner, target, row, column)
                }
                is List<*> -> throw XlsxFailure.invalid("a cell value cannot be an array").at(target.name, CellRef(row, column).toA1())
                else -> throw XlsxFailure.invalid("a cell value cannot be ${value.javaClass.simpleName}").at(target.name, CellRef(row, column).toA1())
            }
        }

        private val styleWarning: String get() = "$format has no styles; the styles were left out"

    }

    /**
     * The temporary sheet XML of SXSSF (gzip, like the default of the writer) that reports each `<row` element it gives
     * out to [onRow].
     * zh-CN: SXSSF 的临时工作表 XML (gzip, 与写入器的默认一致), 每给出一个 `<row` 元素就报告给 [onRow].
     */
    private class RowCountingSheetData(private val onRow: () -> Unit) : GZIPSheetDataWriter() {

        override fun decorateInputStream(fis: FileInputStream): InputStream = RowCounter(super.decorateInputStream(fis), onRow)

    }

    /**
     * Counts the `<row` elements of sheet XML read through it. Text and attribute values escape `<`, so the five bytes
     * `<row` followed by a space, `>` or `/` start a row element only.
     * zh-CN: 统计经由它读取的工作表 XML 中的 `<row` 元素. 文本与属性值会转义 `<`, 因此 `<row` 后跟空格, `>` 或 `/` 只可能是行元素的开头.
     */
    internal class RowCounter(input: InputStream, private val onRow: () -> Unit) : FilterInputStream(input) {

        private var matched = 0

        override fun read(): Int {
            val b = super.read()
            if (b >= 0) scan(b)
            return b
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            val read = super.read(b, off, len)
            for (i in off until off + maxOf(read, 0)) scan(b[i].toInt() and 0xFF)
            return read
        }

        private fun scan(b: Int) {
            matched = when {
                matched == ROW.size -> {
                    if (b == ' '.code || b == '>'.code || b == '/'.code) onRow()
                    if (b == '<'.code) 1 else 0
                }
                b == ROW[matched].toInt() -> matched + 1
                b == '<'.code -> 1
                else -> 0
            }
        }

        private companion object {
            val ROW = "<row".toByteArray(Charsets.US_ASCII)
        }

    }

    companion object {

        /** Rows SXSSF keeps in memory after each chunk. zh-CN: 每块之后 SXSSF 在内存中保留的行数. */
        const val ROW_WINDOW = 100

        private val LIMITS = SheetLimits.XLSX

        private const val DEFAULT_SHEET = "Sheet1"

        private const val FORBIDDEN = "\\/?*[]:"

        private val LAYOUT_KEYS = listOf(XlsxContract.KEY_COLUMN_WIDTHS, XlsxContract.KEY_FREEZE, XlsxContract.KEY_AUTO_FILTER)

        private val CELL_KEYS = setOf(XlsxContract.FIELD_VALUE, XlsxContract.FIELD_FORMULA, XlsxContract.FIELD_STYLE)

        /**
         * A writer for the `format` of [options] (xlsx by default); [text] opens the output of a csv / tsv writer, which
         * is not closed by the writer.
         * zh-CN: 按 [options] 的 `format` (默认 xlsx) 创建写入器; [text] 打开 csv / tsv 写入器的输出, 写入器不关闭它.
         */
        fun create(options: XlsxOptions, text: () -> OutputStream): StreamingWriter {
            val format = options.format() ?: XlsxContract.FORMAT_XLSX
            val password = PasswordProbe.given(options.string(XlsxContract.KEY_PASSWORD))
            return when (format) {
                XlsxContract.FORMAT_XLSX -> WorkbookStream(password)
                XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV -> {
                    if (password != null) throw XlsxFailure.unsupported("csv and tsv files cannot be encrypted (roadmap D15)")
                    TextStream(format, options, text)
                }
                XlsxContract.FORMAT_XLS -> throw XlsxFailure.unsupportedFormat("xls has no streaming writer; create a workbook with create and save it as xls")
                XlsxContract.FORMAT_XLSM -> throw XlsxFailure.unsupported("the writer writes xlsx; only a workbook opened from xlsm is saved as xlsm (roadmap D2, D33)")
            XlsxContract.FORMAT_ODS -> throw XlsxFailure.unsupported("the writer cannot write ods; write xlsx and convert it to ods with convert (roadmap Q138)")
                else -> throw XlsxFailure.unsupportedFormat("the writer cannot write '$format'")
            }
        }

        private fun headerNames(options: XlsxOptions): List<String>? =
            options.stringArray(XlsxContract.KEY_HEADER_NAMES)?.map { it.orEmpty() }?.takeIf { it.isNotEmpty() }

    }

}
