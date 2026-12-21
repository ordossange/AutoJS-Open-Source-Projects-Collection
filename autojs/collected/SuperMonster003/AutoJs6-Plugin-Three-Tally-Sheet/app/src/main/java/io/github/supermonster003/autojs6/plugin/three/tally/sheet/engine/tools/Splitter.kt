package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.OutputStream
import java.util.UUID

/**
 * `planSplit` and `split` (roadmap P2.8, D94): one output per sheet (`by: sheet`), per [Request.count] rows (`by: rows`) or
 * per value of a column (`by: column`, in the order the values first appear; empty cells form the group `(blank)`).
 *
 * - Splitting by rows or by column, row 1 is a header repeated at the top of every output (appendix D Q30 (a)); the rows
 *   of an output close up below it. With [Request.header] false (`header: false`, appendix D Q30 (b), D112) row 1 is a
 *   data row like the others: by rows every output takes [Request.count] rows from row 1 on, by column row 1 joins the
 *   group of its value, and no output repeats it. Splitting by sheet copies every sheet, hidden ones made visible, and
 *   ignores `header`.
 * - Output names come from `namePattern` (`{name}`: the source name without its extension, `{index}`: 1-based,
 *   `{value}`: the sheet name, the row range `2-101` or the column value, at most 100 characters), by default
 *   `{name}-{value}` (sheet, column) or `{name}-{index}` (rows); characters a file name cannot hold become `_`, and a
 *   name taken ignoring case gets `-2`, `-3` and so on. The extension of the pattern gives the output format, else the
 *   format of the source (xlsm only while the workbook keeps macros, else xlsx).
 * - A workbook in memory is copied with its styles, merges, rules and sheet settings ([WorkbookCopier]); formulas whose
 *   rows or sheets are not all in an output keep their cached values with a warning. A streamed workbook or a csv / tsv
 *   source is copied by value. csv / tsv outputs from a csv / tsv source of the same format keep its dialect, others are
 *   UTF-8 with a BOM. A workbook output of an encrypted workbook keeps its password; csv / tsv outputs are plain text with
 *   a warning (D90).
 * - The plan holds at most [XlsxContract.MAX_SPLIT_OUTPUTS] outputs; a plan stays valid until the next plan, a write to
 *   the workbook or its close.
 *
 * zh-CN: `planSplit` 与 `split` (路线图 P2.8, D94): 每个 sheet 一个输出 (`by: sheet`), 每 [Request.count] 行一个输出 (`by: rows`), 或某列的每个值
 * 一个输出 (`by: column`, 按值首次出现的顺序; 空单元格归入 `(blank)` 组).
 *
 * - 按行或按列拆分时, 第 1 行是表头, 在每个输出的顶部重复 (附录 D Q30 (a)); 输出中的行在表头下方合拢. [Request.header] 为 false 时
 *   (`header: false`, 附录 D Q30 (b), D112) 第 1 行与其他行一样是数据行: 按行拆分时从第 1 行起每个输出取 [Request.count] 行, 按列拆分时第 1 行
 *   归入其值的组, 没有输出重复它. 按 sheet 拆分时复制每个 sheet, 隐藏的 sheet 设为可见, 忽略 `header`.
 * - 输出名称取自 `namePattern` (`{name}`: 去掉扩展名的源名称, `{index}`: 1 基序号, `{value}`: sheet 名, 行范围 `2-101` 或列值, 至多 100 个字符),
 *   默认为 `{name}-{value}` (sheet, column) 或 `{name}-{index}` (rows); 文件名不能包含的字符改为 `_`, 忽略大小写已被占用的名称加 `-2`, `-3` 等.
 *   模式的扩展名决定输出格式, 否则为源的格式 (只有工作簿保留宏时才是 xlsm, 否则为 xlsx).
 * - 内存中的工作簿连同样式, 合并区域, 规则与 sheet 设置一起复制 ([WorkbookCopier]); 所读的行或 sheet 不全在某个输出中的公式保留缓存值并附警告.
 *   流式读取的工作簿或 csv / tsv 源按值复制. 源为同格式 csv / tsv 时 csv / tsv 输出沿用其方言, 其他为带 BOM 的 UTF-8. 加密工作簿的工作簿输出保留
 *   其密码; csv / tsv 输出为明文并附警告 (D90).
 * - 计划至多 [XlsxContract.MAX_SPLIT_OUTPUTS] 个输出; 计划在下一个计划, 对工作簿的写入或关闭之前有效.
 */
object Splitter {

    class Request(
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        val by: String,
        /** Rows per output below the header (`by: rows`). zh-CN: 表头之下每个输出的行数 (`by: rows`). */
        val count: Int = 0,
        /** The 1-based column (`by: column`). zh-CN: 1 基列号 (`by: column`). */
        val column: Int = 0,
        val namePattern: String? = null,
        /** Row 1 is a header repeated in every output (Q30 (b), D112). zh-CN: 第 1 行是在每个输出中重复的表头 (Q30 (b), D112). */
        val header: Boolean = true,
    ) {

        companion object {

            fun of(options: XlsxOptions, limits: SheetLimits): Request {
                val by = options.choice(XlsxContract.KEY_BY, XlsxContract.SPLIT_BY, XlsxContract.SPLIT_BY_SHEET) ?: XlsxContract.SPLIT_BY_SHEET
                val count = if (by == XlsxContract.SPLIT_BY_ROWS) {
                    val n = options.int(XlsxContract.KEY_COUNT) ?: throw XlsxFailure.invalid("splitting by rows needs ${XlsxContract.KEY_COUNT}, the rows per output")
                    if (n < 1) throw XlsxFailure.invalid("${XlsxContract.KEY_COUNT} must be at least 1, got $n")
                    n
                } else 0
                val column = if (by == XlsxContract.SPLIT_BY_COLUMN) {
                    options.column(limits) ?: throw XlsxFailure.invalid("splitting by column needs ${XlsxContract.KEY_COLUMN}, a column letter")
                } else 0
                return Request(
                    options.sheet(),
                    by,
                    count,
                    column,
                    options.string(XlsxContract.KEY_NAME_PATTERN)?.takeIf(String::isNotBlank),
                    options.boolean(XlsxContract.KEY_HEADER, true),
                )
            }

        }

    }

    /** One output of a plan. zh-CN: 计划中的一个输出. */
    class Part(
        val name: String,
        val format: String,
        /** 1-based sheet indexes, in output order. zh-CN: 1 基 sheet 序号, 按输出顺序. */
        val sheets: List<Int>,
        /** The rows kept of the only sheet, null for every row. zh-CN: 唯一 sheet 保留的行, null 为全部行. */
        val rows: RowMap?,
        /** Rows the output is expected to hold, for progress. zh-CN: 输出预计的行数, 用于进度. */
        val size: Long,
    )

    /** A split plan: the outputs in order and the warnings of the split. zh-CN: 拆分计划: 按顺序的输出与拆分的警告. */
    class Plan(val id: String, val parts: List<Part>, val warnings: List<String>) {

        val names: List<String> get() = parts.map { it.name }

    }

    /**
     * The plan of splitting [book] (read through [book], named [displayName]) as [request] says. [macros] tells whether a
     * copy can keep the macros of the workbook (it is in memory and macro-enabled).
     * zh-CN: 按 [request] 拆分 [book] (名为 [displayName]) 的计划. [macros] 表示复制能否保留工作簿的宏 (在内存中且启用了宏).
     */
    fun plan(book: Book, displayName: String?, request: Request, macros: Boolean, op: Op? = null): Plan {
        val pattern = request.namePattern ?: if (request.by == XlsxContract.SPLIT_BY_ROWS) "{name}-{index}" else "{name}-{value}"
        val named = OutputNames.formatOf(pattern)
        val format = ToolSupport.outputFormat(named, book.format, macros)
        val warnings = ArrayList<String>()
        if (named == XlsxContract.FORMAT_XLSM && format != named) {
            warnings += "the workbook keeps no macros, so the outputs are xlsx instead of xlsm (roadmap D2, D33)"
        }
        val stem = OutputNames.stem(displayName)
        val names = OutputNames.Unique()
        val groups = when (request.by) {
            XlsxContract.SPLIT_BY_SHEET -> book.sheets.map { Group(it.name, listOf(it.index), null, (it.used?.lastRow ?: 0).toLong()) }
            XlsxContract.SPLIT_BY_ROWS -> byRows(book.measure(book.resolve(request.sheet), op), request.count, request.header)
            else -> byColumn(book, book.resolve(request.sheet), request.column, request.header, op)
        }
        if (groups.size > XlsxContract.MAX_SPLIT_OUTPUTS) throw tooMany(groups.size.toLong())
        val parts = groups.mapIndexed { i, group ->
            var filled = OutputNames.fill(pattern, stem, i + 1, group.value)
            if (named != null && named != format) filled = filled.dropLast(named.length + 1)
            Part(names.take(OutputNames.fileName(filled, format)), format, group.sheets, group.rows, group.size)
        }
        if (parts.isEmpty()) {
            val header = request.header || request.by == XlsxContract.SPLIT_BY_SHEET
            warnings += if (header) "the sheet has no rows below its header, so the plan has no outputs" else "the sheet has no rows, so the plan has no outputs"
        }
        return Plan(UUID.randomUUID().toString(), parts, warnings)
    }

    private class Group(val value: String, val sheets: List<Int>, val rows: RowMap?, val size: Long)

    private fun byRows(meta: SheetMeta, count: Int, header: Boolean): List<Group> {
        val last = meta.used?.lastRow ?: 0
        val first = if (header) 2 else 1
        if (last < first) return emptyList()
        val parts = (last - first + count.toLong()) / count
        if (parts > XlsxContract.MAX_SPLIT_OUTPUTS) throw tooMany(parts)
        val groups = ArrayList<Group>()
        var start = first
        while (start <= last) {
            val end = minOf(last.toLong(), start.toLong() + count - 1).toInt()
            val rows = (if (header) RowMap.Builder().add(1, 1) else RowMap.Builder()).add(start, end).build()
            groups += Group("$start-$end", listOf(meta.index), rows, end - start + 1L + (if (header) 1 else 0))
            if (end == last) break
            start = end + 1
        }
        return groups
    }

    private fun byColumn(book: Book, meta: SheetMeta, column: Int, header: Boolean, op: Op?): List<Group> {
        val values = CellValues(book.date1904)
        val groups = LinkedHashMap<String, Runs>()
        val cursor = if (book is CsvBook) book.cursor(1, op, ToolSupport.VERBATIM) else book.cursor(meta, 1, op)
        var read = 0L
        cursor.use {
            while (true) {
                val raw = it.next() ?: break
                if (++read % ValueSink.TICK_ROWS == 0L) op?.checkCancelled()
                if (header && raw.row == 1) continue
                val cell = raw.cells.firstOrNull { cell -> cell.column == column }
                val value = values.text(cell)
                val runs = groups.getOrPut(value) {
                    if (groups.size >= XlsxContract.MAX_SPLIT_OUTPUTS) throw tooMany(groups.size + 1L, more = true)
                    Runs(header)
                }
                runs.add(raw.row)
            }
        }
        return groups.map { (value, runs) -> Group(value, listOf(meta.index), runs.build(), runs.rows + (if (header) 1L else 0L)) }
    }

    /**
     * Ascending rows of one value, as runs after the header row when [header]. zh-CN: 一个值的升序行, 以连续段记录, [header] 时位于表头行之后.
     */
    private class Runs(header: Boolean) {

        private val builder = if (header) RowMap.Builder().add(1, 1) else RowMap.Builder()

        private var first = -1

        private var last = -1

        var rows = 0L
            private set

        fun add(row: Int) {
            rows++
            if (first > 0 && row == last + 1) {
                last = row
                return
            }
            if (first > 0) builder.add(first, last)
            first = row
            last = row
        }

        fun build(): RowMap {
            if (first > 0) builder.add(first, last)
            first = -1
            return builder.build()
        }

    }

    private fun tooMany(count: Long, more: Boolean = false): XlsxFailure =
        XlsxFailure.limitExceeded("the split would write ${if (more) "more than ${count - 1}" else "$count"} outputs; a split writes at most ${XlsxContract.MAX_SPLIT_OUTPUTS}")

    /**
     * Writes the parts of [plan] to [outputs] (one per part, in order; they stay open). [book] is read for values;
     * [workbook] is its POI workbook when it is in memory (a copy keeps styles), else null; [csv] the csv / tsv file it
     * reads, if any. Answers `{outputs: [{name, format, sheets, sizeBytes, warnings}], warnings}`.
     * zh-CN: 把 [plan] 的各部分写到 [outputs] (每部分一个, 按顺序; 保持打开). 从 [book] 读取值; [workbook] 是其在内存中时的 POI 工作簿
     * (复制保留样式), 否则为 null; [csv] 是其读取的 csv / tsv 文件 (如有). 返回 `{outputs: [{name, format, sheets, sizeBytes, warnings}], warnings}`.
     */
    fun run(
        book: Book,
        workbook: Workbook?,
        csv: CsvBook?,
        plan: Plan,
        outputs: List<OutputStream>,
        tempDir: File,
        op: Op? = null,
        progress: RowProgress? = null,
    ): LinkedHashMap<String, Any?> {
        require(outputs.size == plan.parts.size) { "a plan of ${plan.parts.size} outputs got ${outputs.size}" }
        progress?.total(plan.parts.sumOf { it.size }.takeIf { it > 0 } ?: -1L)
        val results = ArrayList<Map<String, Any?>>(plan.parts.size)
        var base = 0L
        for ((i, part) in plan.parts.withIndex()) {
            op?.checkCancelled()
            val partProgress = ToolSupport.offset(progress, base)
            val result = if (workbook != null && ToolSupport.isWorkbook(part.format)) {
                copy(book, workbook, part, outputs[i], tempDir, op, partProgress)
            } else {
                values(book, csv, workbook != null, part, outputs[i], tempDir, op, partProgress)
            }
            results += linkedMapOf<String, Any?>("name" to part.name).apply { putAll(result) }
            base += part.size
            progress?.rows(base)
        }
        return linkedMapOf("outputs" to results, "warnings" to plan.warnings)
    }

    private fun copy(book: Book, workbook: Workbook, part: Part, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val warnings = ArrayList<String>()
        val macros = part.format == XlsxContract.FORMAT_XLSM && (workbook as? XSSFWorkbook)?.isMacroEnabled == true
        val copier = WorkbookCopier.start(part.format == XlsxContract.FORMAT_XLS, warnings, op, progress, "the output ${part.name}")
        try {
            val rows = part.rows?.let { mapOf(part.sheets.first() - 1 to it) } ?: emptyMap()
            copier.add(workbook, WorkbookCopier.Plan(part.sheets.map { it - 1 }, rows = rows, rules = true, visible = true, macros = macros))
            val copied = copier.finish()
            return ToolSupport.writeWorkbook(copied, part.format, ToolSupport.outputPassword(book, part.format), warnings, out, tempDir, op)
        } finally {
            runCatching { copier.workbook.close() }
        }
    }

    private fun values(book: Book, csv: CsvBook?, inMemory: Boolean, part: Part, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val format = part.format
        val warnings = ArrayList<String>()
        val text = ToolSupport.isText(format)
        val sink = if (text) {
            ToolSupport.textWarning(book, format)?.let(warnings::add)
            if (csv != null && csv.format == format) {
                ValueSink.text(format, out, Saver.textCharset(csv), csv.dialect.delimiter, csv.dialect.encoding.hasBom, Saver.lineEnd(csv), op = op, progress = progress)
            } else {
                ValueSink.text(format, out, Charsets.UTF_8, CsvText.defaultDelimiter(format), true, op = op, progress = progress)
            }
        } else {
            if (csv == null && !inMemory) {
                warnings += "the workbook is too large to load in full and was copied by value: formulas keep their results, " +
                    "number formats stay, other styles, merges and sheet settings were not kept"
            }
            ValueSink.workbook(format, ToolSupport.outputPassword(book, format), out, op, progress)
        }
        val parse: CsvParse? = if (text) ToolSupport.VERBATIM else null
        try {
            for (index in part.sheets) {
                val meta = book.sheets[index - 1]
                sink.sheet(meta.name, meta.used?.lastColumn ?: 0)
                ValueSink.copyRows(book, meta, sink, part.rows, op, parse)
            }
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(tempDir)
        warnings += sink.warnings
        if (sink.replaced > 0) warnings += "${sink.replaced} characters cannot be written in the output encoding and were replaced"
        return ToolSupport.result(format, sink.sheets, size, warnings)
    }

}
