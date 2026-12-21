package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.hssf.model.HSSFFormulaParser
import org.apache.poi.hssf.model.InternalWorkbook
import org.apache.poi.hssf.record.BOFRecord
import org.apache.poi.hssf.record.BlankRecord
import org.apache.poi.hssf.record.BoolErrRecord
import org.apache.poi.hssf.record.BoundSheetRecord
import org.apache.poi.hssf.record.CRNCountRecord
import org.apache.poi.hssf.record.CRNRecord
import org.apache.poi.hssf.record.CellValueRecordInterface
import org.apache.poi.hssf.record.DateWindow1904Record
import org.apache.poi.hssf.record.DimensionsRecord
import org.apache.poi.hssf.record.EOFRecord
import org.apache.poi.hssf.record.ExtendedFormatRecord
import org.apache.poi.hssf.record.ExternSheetRecord
import org.apache.poi.hssf.record.ExternalNameRecord
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.record.FormatRecord
import org.apache.poi.hssf.record.FormulaRecord
import org.apache.poi.hssf.record.LabelRecord
import org.apache.poi.hssf.record.LabelSSTRecord
import org.apache.poi.hssf.record.MergeCellsRecord
import org.apache.poi.hssf.record.NameCommentRecord
import org.apache.poi.hssf.record.NameRecord
import org.apache.poi.hssf.record.NumberRecord
import org.apache.poi.hssf.record.PaneRecord
import org.apache.poi.hssf.record.Record
import org.apache.poi.hssf.record.RecordFactoryInputStream
import org.apache.poi.hssf.record.SSTRecord
import org.apache.poi.hssf.record.StringRecord
import org.apache.poi.hssf.record.SupBookRecord
import org.apache.poi.hssf.record.WindowTwoRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.filesystem.DocumentEntry
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.formula.ptg.ExpPtg
import org.apache.poi.ss.formula.ptg.TblPtg
import org.apache.poi.ss.usermodel.BuiltinFormats
import org.apache.poi.ss.usermodel.CellType
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.InputStream

/**
 * An xls workbook read record by record without the POI user model (`stream` mode, roadmap D7, D53). The workbook
 * globals (sheets, shared strings, number formats, the 1904 flag, the link table of formula text: external books, external
 * sheets and defined names) are read on open;
 * a cursor jumps to the sheet substream by its BOF offset and turns cell records into rows. Shared formula and data
 * table cells (`ExpPtg`, `TblPtg`) carry no formula text (roadmap D71); the auto filter is not reported.
 * zh-CN: 不经 POI 用户模型逐记录读取的 xls 工作簿 (`stream` 模式, 路线图 D7, D53). 打开时读取工作簿全局记录 (工作表, 共享字符串,
 * 数字格式, 1904 标志, 用于公式文本的链接表: 外部工作簿, 外部工作表与定义名称); 游标按 BOF 偏移跳到工作表子流, 把单元格记录转为行. 共享公式与模拟运算表单元格
 * (`ExpPtg`, `TblPtg`) 不带公式文本 (路线图 D71); 不报告自动筛选.
 */
class StreamXlsBook private constructor(
    private val fs: POIFSFileSystem,
    private val streamName: String,
    private val streamSize: Int,
    private val globals: Globals,
    override val sizeBytes: Long,
    /** The user password of an encrypted workbook (roadmap P2.7). zh-CN: 加密工作簿的用户密码 (路线图 P2.7). */
    private val password: String?,
) : Book {

    internal class Globals(
        val decrypting: Boolean,
        val date1904: Boolean,
        val bounds: List<BoundSheetRecord>,
        val sst: SSTRecord?,
        /**
         * The link table in the order [InternalWorkbook] reads it: external book blocks, the external sheet record, defined
         * names with their comments.
         * zh-CN: 按 [InternalWorkbook] 读取的顺序排列的链接表: 外部工作簿块, 外部工作表记录, 定义名称及其注释.
         */
        val links: List<Record>,
        val xfFormats: IntArray,
        val formats: Map<Int, String>,
    )

    private class Entry(
        val name: String,
        val hidden: Boolean,
        val bof: Int,
        /** Position among the sheet substreams in stream order, 0-based. zh-CN: 在流中各工作表子流中的位置, 0 基. */
        val order: Int,
        val substreamBytes: Int,
        var chart: Boolean = false,
        var used: CellRange? = null,
        var exact: Boolean = true,
    ) {
        val estimatedCells: Long get() = if (exact) used?.cellCount ?: 0L else substreamBytes.toLong() / BYTES_PER_CELL
    }

    override val format: String get() = XlsxContract.FORMAT_XLS

    override val mode: String get() = XlsxContract.MODE_STREAM

    override var encryption: BookEncryption? = null

    /** The workbook stream is encrypted (it has a `FilePass` record). zh-CN: 工作簿流已加密 (带 `FilePass` 记录). */
    val encrypted: Boolean get() = globals.decrypting

    override val limits: SheetLimits = SheetLimits.XLS

    override val date1904: Boolean get() = globals.date1904

    private val entries: List<Entry>

    private val layouts = HashMap<Int, SheetLayout>()

    private var stub: HSSFWorkbook? = null

    init {
        val ordered = BoundSheetRecord.orderByBofPosition(globals.bounds)
        val orderOf = HashMap<BoundSheetRecord, Int>()
        ordered.forEachIndexed { i, record -> orderOf[record] = i }
        entries = globals.bounds.map { record ->
            val order = orderOf[record] ?: 0
            val end = ordered.getOrNull(order + 1)?.positionOfBof ?: streamSize
            Entry(record.sheetname, record.isHidden || record.isVeryHidden, record.positionOfBof, order, (end - record.positionOfBof).coerceAtLeast(0))
        }
        entries.forEach { head(it) }
    }

    /** Cells to expect across all sheets, for the full / stream decision. zh-CN: 全部工作表的预计单元格数, 用于整载 / 流式判定. */
    val estimatedCells: Long get() = entries.sumOf { it.estimatedCells }

    override val sheets: List<SheetMeta>
        get() = entries.mapIndexed { i, entry -> SheetMeta(entry.name, i + 1, entry.hidden, entry.used, entry.exact) }

    override fun measure(sheet: SheetMeta, op: Op?): SheetMeta {
        if (sheet.exact) return sheet
        val entry = entry(sheet)
        synchronized(entry) {
            if (!entry.exact) {
                entry.used = scanUsed(entry, op)
                entry.exact = true
            }
        }
        return SheetMeta(sheet.name, sheet.index, sheet.hidden, entry.used, true)
    }

    override fun layout(sheet: SheetMeta, op: Op?): SheetLayout {
        synchronized(layouts) { layouts[sheet.index] }?.let { return it }
        val entry = entry(sheet)
        val merges = ArrayList<CellRange>()
        var pane: PaneRecord? = null
        var frozen = false
        if (!entry.chart) {
            walk(entry, op) { record ->
                when (record) {
                    is MergeCellsRecord -> for (i in 0 until record.numAreas.toInt()) {
                        val area = record.getAreaAt(i)
                        merges += CellRange(area.firstRow + 1, area.firstColumn + 1, area.lastRow + 1, area.lastColumn + 1)
                    }
                    is PaneRecord -> pane = record
                    is WindowTwoRecord -> frozen = record.freezePanes
                }
                true
            }
        }
        val freeze = pane?.takeIf { frozen }
        val layout = SheetLayout(merges, freeze?.y?.toInt() ?: 0, freeze?.x?.toInt() ?: 0, null)
        synchronized(layouts) { layouts[sheet.index] = layout }
        return layout
    }

    override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor {
        val entry = entry(sheet)
        if (entry.chart) return EmptyCursor
        return XlsCursor(open(entry), fromRow, op)
    }

    override fun close() {
        fs.close()
    }

    private fun entry(sheet: SheetMeta): Entry = entries.getOrNull(sheet.index - 1)
        ?: throw XlsxFailure.sheetNotFound("sheet index ${sheet.index} is beyond the ${entries.size} sheets")

    /** Reads the start of a substream: its kind and `DIMENSIONS`. zh-CN: 读取子流开头: 类型与 `DIMENSIONS`. */
    private fun head(entry: Entry) {
        var dimension: DimensionsRecord? = null
        var first = true
        walk(entry, null) { record ->
            if (first && record is BOFRecord) {
                first = false
                entry.chart = record.type == BOFRecord.TYPE_CHART
                return@walk !entry.chart
            }
            when (record) {
                is DimensionsRecord -> {
                    dimension = record
                    false
                }
                is CellValueRecordInterface -> false
                else -> true
            }
        }
        if (entry.chart) return
        // DIMENSIONS holds the last row and column plus one. zh-CN: DIMENSIONS 存放末行与末列加一.
        val used = dimension?.takeIf { it.lastRow > it.firstRow && it.lastCol > it.firstCol }?.let {
            CellRange(it.firstRow + 1, it.firstCol + 1, it.lastRow, it.lastCol.toInt())
        }
        when {
            used != null -> entry.used = used
            entry.substreamBytes <= SCAN_BYTES -> entry.used = scanUsed(entry, null)
            else -> entry.exact = false
        }
    }

    private fun scanUsed(entry: Entry, op: Op?): CellRange? {
        if (entry.chart) return null
        var firstRow = Int.MAX_VALUE
        var lastRow = -1
        var firstColumn = Int.MAX_VALUE
        var lastColumn = -1
        var count = 0
        walk(entry, op) { record ->
            if (record is CellValueRecordInterface) {
                val row = record.row
                val column = record.column.toInt() and 0xFFFF
                firstRow = minOf(firstRow, row)
                lastRow = maxOf(lastRow, row)
                firstColumn = minOf(firstColumn, column)
                lastColumn = maxOf(lastColumn, column)
                if ((++count and 0xFFF) == 0) op?.checkCancelled()
            }
            true
        }
        return if (lastRow < 0) null else CellRange(firstRow + 1, firstColumn + 1, lastRow + 1, lastColumn + 1)
    }

    /**
     * Visits the records of the sheet substream at depth 1 (embedded chart substreams skipped) until [visit] answers
     * false or the substream ends.
     * zh-CN: 访问工作表子流中深度为 1 的记录 (跳过嵌入图表子流), 直到 [visit] 返回 false 或子流结束.
     */
    private fun walk(entry: Entry, op: Op?, visit: (Record) -> Boolean) {
        val records = open(entry)
        try {
            var depth = 0
            var count = 0
            while (true) {
                val record = records.next() ?: break
                if ((++count and 0xFFF) == 0) op?.checkCancelled()
                when (record) {
                    is BOFRecord -> {
                        depth++
                        if (depth == 1 && !visit(record)) break
                        continue
                    }
                    is EOFRecord -> {
                        depth--
                        if (depth <= 0) break
                        continue
                    }
                }
                if (depth == 1 && !visit(record)) break
            }
        } finally {
            records.close()
        }
    }

    /**
     * Records of one sheet substream from its BOF. A walk from the start of a decrypted stream has already read the BOF
     * and hands it in as [replay].
     * zh-CN: 一个工作表子流自其 BOF 起的记录. 从解密流开头遍历时 BOF 已被读走, 以 [replay] 交回.
     */
    private class SheetRecords(private val input: InputStream, private val records: RecordFactoryInputStream, private var replay: Record? = null) {

        fun next(): Record? = replay?.also { replay = null } ?: records.nextRecord()

        fun close() {
            input.close()
        }

    }

    private fun open(entry: Entry): SheetRecords {
        if (!globals.decrypting) {
            val input = fs.root.createDocumentInputStream(streamName)
            try {
                skipFully(input, entry.bof.toLong())
                val records = RecordFactoryInputStream(input, false)
                val first = records.nextRecord()
                if (first is BOFRecord) return SheetRecords(input, records, first)
                input.close()
            } catch (_: Exception) {
                input.close()
            }
            // A wrong BOF offset: walk from the start instead. zh-CN: BOF 偏移有误: 改为从头遍历.
        }
        val input = fs.root.createDocumentInputStream(streamName)
        try {
            val records = openRecords(input, password)
            var depth = 0
            var top = 0
            while (true) {
                val record = records.nextRecord() ?: throw XlsxFailure.invalidFile("the substream of sheet \"${entry.name}\" is missing")
                when (record) {
                    is BOFRecord -> {
                        if (depth == 0) {
                            if (top == entry.order + 1) return SheetRecords(input, records, record)
                            top++
                        }
                        depth++
                    }
                    is EOFRecord -> depth--
                }
            }
        } catch (e: Throwable) {
            input.close()
            throw e
        }
    }

    private fun formulaText(record: FormulaRecord): String? {
        val ptgs = record.parsedExpression
        if (ptgs.isEmpty() || ptgs[0] is ExpPtg || ptgs[0] is TblPtg) return null
        return try {
            HSSFFormulaParser.toFormulaString(stubWorkbook(), ptgs)
        } catch (_: RuntimeException) {
            null
        }
    }

    @Synchronized
    private fun stubWorkbook(): HSSFWorkbook = stub ?: buildStub().also { stub = it }

    /**
     * Unlike EventWorkbookBuilder.createStubWorkbook, the stub keeps the file's own external books and defined names, so a
     * formula that refers to a name or to another workbook renders, and it has one empty sheet per sheet record, without
     * which no reference to another sheet renders. The sheet records are copies: the stub renames its own. A sheet name POI
     * refuses ends the empty sheets there, so references to it and to later sheets carry no text.
     * zh-CN: 与 EventWorkbookBuilder.createStubWorkbook 不同, 存根保留文件自己的外部工作簿与定义名称, 引用名称或其他工作簿的公式也能
     * 渲染; 并且每个工作表记录对应一个空工作表, 否则引用其他工作表的公式都无法渲染. 工作表记录用副本: 存根会改写自己的记录. POI 拒绝的
     * 工作表名称使空工作表止于该处, 引用它及其后工作表的公式不带文本.
     */
    private fun buildStub(): HSSFWorkbook {
        val workbook = HSSFWorkbook.create(
            InternalWorkbook.createWorkbook(buildList<Record> {
                globals.bounds.forEach { add(it.copy()) }
                globals.sst?.let(::add)
                addAll(globals.links)
                add(EOFRecord.instance)
            }),
        )
        try {
            globals.bounds.forEach { workbook.createSheet(it.sheetname) }
        } catch (_: IllegalArgumentException) {
            // A name Excel would not accept. zh-CN: Excel 不接受的名称.
        }
        return workbook
    }

    private fun formatIndex(xf: Int): Int = if (xf in globals.xfFormats.indices) globals.xfFormats[xf] else 0

    private fun formatString(formatIndex: Int): String = globals.formats[formatIndex] ?: BuiltinFormats.getBuiltinFormat(formatIndex) ?: "General"

    private inner class XlsCursor(private val records: SheetRecords, private val fromRow: Int, private val op: Op?) : SheetCursor {

        private var depth = 0

        private var ended = false

        private var row = -1

        private var cells = ArrayList<CellData>()

        /** A formula with a string result waits for its STRING record. zh-CN: 字符串结果的公式等待其 STRING 记录. */
        private var pendingFormula: FormulaRecord? = null

        private val ready = ArrayDeque<RawRow>()

        override fun next(): RawRow? {
            op?.checkCancelled()
            var count = 0
            while (ready.isEmpty() && !ended) {
                val record = records.next()
                if (record == null) {
                    end()
                    break
                }
                if ((++count and 0xFFF) == 0) op?.checkCancelled()
                when (record) {
                    is BOFRecord -> {
                        depth++
                        continue
                    }
                    is EOFRecord -> {
                        depth--
                        if (depth <= 0) end()
                        continue
                    }
                }
                if (depth != 1) continue
                val pending = pendingFormula
                if (pending != null) {
                    pendingFormula = null
                    add(pending, stringResult(pending, (record as? StringRecord)?.string.orEmpty()))
                    if (record is StringRecord) continue
                }
                if (record !is CellValueRecordInterface || record.row + 1 < fromRow) continue
                if (record is FormulaRecord && record.cachedResultTypeEnum == CellType.STRING && record.hasCachedResultString()) {
                    pendingFormula = record
                    continue
                }
                convert(record)?.let { add(record, it) }
            }
            return ready.removeFirstOrNull()
        }

        override fun close() {
            ended = true
            records.close()
        }

        private fun end() {
            if (ended) return
            ended = true
            pendingFormula?.let { pending ->
                pendingFormula = null
                add(pending, stringResult(pending, ""))
            }
            if (cells.isNotEmpty()) {
                ready += RawRow(row, sorted(cells))
                cells = ArrayList()
            }
            records.close()
        }

        /** Adds a cell; a cell of another row finishes the current one. zh-CN: 添加单元格; 其他行的单元格使当前行完成. */
        private fun add(record: CellValueRecordInterface, cell: CellData) {
            val r = record.row + 1
            if (r > limits.maxRows) throw XlsxFailure.invalidFile("row number $r is out of range")
            if (cells.isNotEmpty() && r != row) {
                ready += RawRow(row, sorted(cells))
                cells = ArrayList()
            }
            row = r
            cells += cell
        }

        private fun sorted(cells: ArrayList<CellData>): List<CellData> {
            for (i in 1 until cells.size) {
                if (cells[i].column < cells[i - 1].column) return cells.sortedBy { it.column }
            }
            return cells
        }

        private fun column(record: CellValueRecordInterface): Int = (record.column.toInt() and 0xFFFF) + 1

        private fun xf(record: CellValueRecordInterface): Int = record.xfIndex.toInt() and 0xFFFF

        private fun stringResult(record: FormulaRecord, text: String): CellData {
            val xf = xf(record)
            val formatIndex = formatIndex(xf)
            return CellData.string(column(record), text, xf, formulaText(record), formatIndex, formatString(formatIndex))
        }

        private fun convert(record: CellValueRecordInterface): CellData? {
            val column = column(record)
            val xf = xf(record)
            val formatIndex = formatIndex(xf)
            val formatString = formatString(formatIndex)
            return when (record) {
                is NumberRecord -> CellData.number(column, record.value, formatIndex, formatString, date1904, xf)
                is LabelSSTRecord -> CellData.string(column, globals.sst?.getString(record.sstIndex)?.string.orEmpty(), xf, null, formatIndex, formatString)
                is LabelRecord -> CellData.string(column, record.value.orEmpty(), xf, null, formatIndex, formatString)
                is BoolErrRecord -> if (record.isBoolean) CellData.boolean(column, record.booleanValue, xf) else CellData.error(column, PoiBook.errorText(record.errorValue), xf)
                is BlankRecord -> CellData.blank(column, xf, null, formatIndex, formatString)
                is FormulaRecord -> {
                    val formula = formulaText(record)
                    when (record.cachedResultTypeEnum) {
                        CellType.NUMERIC -> CellData.number(column, record.value, formatIndex, formatString, date1904, xf, formula)
                        // An empty string result has no STRING record. zh-CN: 空字符串结果没有 STRING 记录.
                        CellType.STRING -> CellData.string(column, "", xf, formula, formatIndex, formatString)
                        CellType.BOOLEAN -> CellData.boolean(column, record.cachedBooleanValue, xf, formula)
                        CellType.ERROR -> CellData.error(column, PoiBook.errorText(record.cachedErrorValue.toByte()), xf, formula)
                        else -> CellData.blank(column, xf, formula, formatIndex, formatString)
                    }
                }
                else -> null
            }
        }

    }

    companion object {

        /** Bytes per cell record of a typical substream. zh-CN: 典型子流中每个单元格记录的字节数. */
        const val BYTES_PER_CELL = 10L

        /** Substreams below this size are scanned for an exact used range. zh-CN: 小于此大小的子流扫描得到精确已用范围. */
        const val SCAN_BYTES = 64 * 1024

        private const val BIFF8 = 0x0600

        /** [password] opens an encrypted workbook (roadmap P2.7). zh-CN: [password] 用于打开加密的工作簿 (路线图 P2.7). */
        fun open(file: File, password: String? = null): StreamXlsBook {
            val fs = POIFSFileSystem(file, true)
            try {
                val name = when {
                    fs.root.hasEntry("Workbook") -> "Workbook"
                    fs.root.hasEntry("WORKBOOK") -> "WORKBOOK"
                    fs.root.hasEntry("Book") -> throw XlsxFailure.unsupportedFormat("Excel 5 / 95 workbooks (BIFF5) are not supported; save the file as xls or xlsx")
                    else -> throw XlsxFailure.invalidFile("the OLE2 compound file is not a workbook")
                }
                val size = (fs.root.getEntry(name) as DocumentEntry).size
                val globals = fs.root.createDocumentInputStream(name).use { readGlobals(it, password) }
                return StreamXlsBook(fs, name, size, globals, file.length(), password)
            } catch (e: Throwable) {
                runCatching { fs.close() }
                throw e
            }
        }

        /**
         * The record stream of [input]; an encrypted stream reads [password] while it is created (roadmap P2.7).
         * zh-CN: [input] 的记录流; 加密的流在创建时读取 [password] (路线图 P2.7).
         */
        private fun openRecords(input: InputStream, password: String?): RecordFactoryInputStream = try {
            XlsCrypto.withPassword(password) { RecordFactoryInputStream(input, false) }
        } catch (e: EncryptedDocumentException) {
            throw PasswordProbe.xls(e, password)
        }

        private fun readGlobals(input: InputStream, password: String?): Globals {
            val records = openRecords(input, password)
            val first = records.nextRecord() as? BOFRecord ?: throw XlsxFailure.invalidFile("the workbook stream does not start with a BOF record")
            if (first.version < BIFF8) throw XlsxFailure.unsupportedFormat("workbooks older than Excel 97 (BIFF8) are not supported; save the file as xls or xlsx")
            var decrypting = false
            var date1904 = false
            val bounds = ArrayList<BoundSheetRecord>()
            var sst: SSTRecord? = null
            val books = ArrayList<Record>()
            val externs = ArrayList<Record>()
            val names = ArrayList<Record>()
            val xfFormats = ArrayList<Int>()
            val formats = HashMap<Int, String>()
            var depth = 1
            while (depth > 0) {
                when (val record = records.nextRecord() ?: break) {
                    is BOFRecord -> depth++
                    is EOFRecord -> depth--
                    is FilePassRecord -> decrypting = true
                    is DateWindow1904Record -> date1904 = record.windowing.toInt() == 1
                    is BoundSheetRecord -> bounds += record
                    is SSTRecord -> sst = record
                    is SupBookRecord, is ExternalNameRecord, is CRNCountRecord, is CRNRecord -> books += record
                    is ExternSheetRecord -> externs += record
                    is NameRecord, is NameCommentRecord -> names += record
                    is FormatRecord -> formats[record.indexCode] = record.formatString
                    is ExtendedFormatRecord -> xfFormats += record.formatIndex.toInt() and 0xFFFF
                }
            }
            return Globals(decrypting, date1904, bounds, sst, books + externs + names, xfFormats.toIntArray(), formats)
        }

        private fun skipFully(input: InputStream, count: Long) {
            var rest = count
            while (rest > 0) {
                val skipped = input.skip(rest)
                if (skipped <= 0) {
                    if (input.read() < 0) throw XlsxFailure.invalidFile("a sheet offset is beyond the workbook stream")
                    rest--
                } else rest -= skipped
            }
        }

    }

}
