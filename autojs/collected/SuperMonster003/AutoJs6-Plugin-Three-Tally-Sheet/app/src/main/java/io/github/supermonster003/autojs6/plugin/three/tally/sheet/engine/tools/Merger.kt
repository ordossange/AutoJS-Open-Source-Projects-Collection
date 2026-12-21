package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetCursor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.OutputStream

/**
 * `merge` (roadmap P2.8, D91 / D92): two to [XlsxContract.MAX_MERGE_INPUTS] inputs into one output.
 *
 * - Mode `sheets` (default, D91): every sheet of every input, in input order, goes into a workbook output with its styles,
 *   merges, formulas and sheet settings ([WorkbookCopier]); a sheet whose name is taken gets ` (2)`, ` (3)` and so on, and
 *   the formulas of its input follow the new name. `sheetNames` names the sheets of each input (an input with several
 *   sheets gets the name, then the name with ` (2)` and so on). Inputs too large to load in full together
 *   ([XlsxContract.MAX_CELLS_FULL_LOAD] cells in all) are copied by value with a warning. An xlsm output keeps the macros
 *   of the first xlsm input (needs one); csv / tsv outputs are `UNSUPPORTED` (use mode `rows`).
 * - Mode `rows` (D92): the first visible sheet of every input is appended below the rows so far, by value ([ValueSink]).
 *   With `header` (default true) row 1 of every input is its header: the output has one header row, columns are matched
 *   by header text (trimmed; a repeated text by its occurrence), a header text missing so far adds a column at the end
 *   (with a warning), and columns without a header text keep their position. Without `header` every row is appended and
 *   columns keep their positions. Gaps between rows of an input stay. csv / tsv outputs are UTF-8 with a BOM.
 *
 * `passwords` gives each input its password (`""`: none). Without `outputPassword` a workbook output is encrypted with the
 * password of the first input opened with one, with a warning (appendix D Q31 (a)), and a csv / tsv output is plain text
 * with a warning (D90). `outputPassword` (appendix D Q31 (c), D113) decides it instead, without a warning: a password
 * encrypts a workbook output (as `encrypt` does, D81) and is `INVALID_ARGUMENT` for a csv / tsv output; null or `""`
 * writes the output in plain.
 * zh-CN: `merge` (路线图 P2.8, D91 / D92): 把 2 到 [XlsxContract.MAX_MERGE_INPUTS] 个输入合并为一个输出.
 *
 * - `sheets` 模式 (默认, D91): 每个输入的每个 sheet 按输入顺序进入工作簿输出, 样式, 合并区域, 公式与 sheet 设置一并带过去 ([WorkbookCopier]);
 *   名称已被占用的 sheet 改名为 ` (2)`, ` (3)` 等, 其所在输入的公式随新名称改写. `sheetNames` 为每个输入的 sheet 命名 (有多个 sheet 的输入依次
 *   取该名称, 该名称加 ` (2)` 等). 合计放不进完整载入上限 ([XlsxContract.MAX_CELLS_FULL_LOAD] 个单元格) 的输入按值复制并附警告. xlsm 输出保留
 *   第一个 xlsm 输入的宏 (需要至少一个); csv / tsv 输出报 `UNSUPPORTED` (请用 `rows` 模式).
 * - `rows` 模式 (D92): 每个输入的第一个可见 sheet 按值追加到已有行之下 ([ValueSink]). `header` (默认 true) 时每个输入的第 1 行是表头: 输出只有
 *   一行表头, 列按表头文本匹配 (去掉首尾空白; 重复的文本按出现次序), 之前没有的表头文本在末尾新增一列 (附警告), 没有表头文本的列保持原位置.
 *   不带 `header` 时每一行都追加, 列保持原位置. 输入内部行之间的空行保留. csv / tsv 输出为带 BOM 的 UTF-8.
 *
 * `passwords` 给出各输入的密码 (`""` 为无). 不带 `outputPassword` 时, 工作簿输出以第一个带密码打开的输入的密码加密并附警告 (附录 D Q31 (a)),
 * csv / tsv 输出为明文并附警告 (D90). 带 `outputPassword` 时由它决定, 不附警告 (附录 D Q31 (c), D113): 密码加密工作簿输出 (与 `encrypt` 相同,
 * D81), 对 csv / tsv 输出报 `INVALID_ARGUMENT`; null 或 `""` 输出明文.
 */
object Merger {

    /** One input: a file the tool may change (an encrypted package is decrypted in place). zh-CN: 一个输入: 工具可以改动的文件 (加密包会被原地解密). */
    class Input(val file: File, val displayName: String? = null, val password: String? = null)

    class Request(
        /** The output format. zh-CN: 输出格式. */
        val format: String,
        val mode: String = XlsxContract.MERGE_MODE_SHEETS,
        val header: Boolean = true,
        /** One sheet name per input (mode `sheets`), null items keep the source names. zh-CN: 每个输入一个 sheet 名称 (`sheets` 模式), 为 null 的项保留源名称. */
        val sheetNames: List<String?>? = null,
        /**
         * `outputPassword` was given (Q31 (c), D113); false leaves the output password to the inputs (Q31 (a)).
         * zh-CN: 给出了 `outputPassword` (Q31 (c), D113); false 时输出密码由输入决定 (Q31 (a)).
         */
        val ownPassword: Boolean = false,
        /** The given `outputPassword`, null for plain output. zh-CN: 给出的 `outputPassword`, null 为明文输出. */
        val outputPassword: String? = null,
    ) {

        companion object {

            /** The request of a `merge` call of [inputs] inputs. zh-CN: [inputs] 个输入的 `merge` 调用的请求. */
            fun of(options: XlsxOptions, inputs: Int): Request {
                val names = options.stringArray(XlsxContract.KEY_SHEET_NAMES)
                if (names != null && names.size != inputs) {
                    throw XlsxFailure.invalid("${XlsxContract.KEY_SHEET_NAMES} must name one sheet per input ($inputs), got ${names.size}")
                }
                val format = options.format() ?: throw XlsxFailure.invalid("${XlsxContract.KEY_FORMAT} is missing")
                // A null value given for the key means plain output, as the host sends `outputPassword: null` (as for `save`, Q16 (a)).
                // zh-CN: 给出键而值为 null 表示明文输出, 宿主对 `outputPassword: null` 照此发送 (同 `save` 的 Q16 (a)).
                val own = options.has(XlsxContract.KEY_OUTPUT_PASSWORD) || options.explicitNull(XlsxContract.KEY_OUTPUT_PASSWORD)
                val password = if (own) PasswordProbe.given(options.string(XlsxContract.KEY_OUTPUT_PASSWORD)) else null
                if (password != null && ToolSupport.isText(format)) throw XlsxFailure.invalid("'${XlsxContract.KEY_OUTPUT_PASSWORD}' is not available for a $format target")
                return Request(
                    format = format,
                    mode = options.choice(XlsxContract.KEY_MERGE_MODE, XlsxContract.MERGE_MODES, XlsxContract.MERGE_MODE_SHEETS) ?: XlsxContract.MERGE_MODE_SHEETS,
                    header = options.boolean(XlsxContract.KEY_HEADER, true),
                    sheetNames = names?.map { it?.takeIf(String::isNotBlank) },
                    ownPassword = own,
                    outputPassword = password,
                )
            }

            /** The passwords of [inputs] inputs (`""` and null: none). zh-CN: [inputs] 个输入的密码 (`""` 与 null 为无). */
            fun passwords(options: XlsxOptions, inputs: Int): List<String?> {
                val list = options.stringArray(XlsxContract.KEY_PASSWORDS) ?: return List(inputs) { null }
                if (list.size != inputs) throw XlsxFailure.invalid("${XlsxContract.KEY_PASSWORDS} must give one entry per input ($inputs), got ${list.size}")
                return list.map { it?.takeIf(String::isNotEmpty) }
            }

        }

    }

    /**
     * Merges [inputs] as [request] says and writes the result to [out], which stays open. Answers the result document
     * `{format, sheets, sizeBytes, warnings}`.
     * zh-CN: 按 [request] 合并 [inputs], 把结果写到 [out], [out] 保持打开. 返回结果文档 `{format, sheets, sizeBytes, warnings}`.
     */
    fun run(inputs: List<Input>, request: Request, out: OutputStream, tempDir: File, op: Op? = null, progress: RowProgress? = null): LinkedHashMap<String, Any?> {
        op?.checkCancelled()
        if (inputs.size < 2 || inputs.size > XlsxContract.MAX_MERGE_INPUTS) {
            throw XlsxFailure.invalid("merge takes 2 to ${XlsxContract.MAX_MERGE_INPUTS} inputs, got ${inputs.size}")
        }
        val rowsMode = request.mode == XlsxContract.MERGE_MODE_ROWS
        if (rowsMode) {
            if (request.format == XlsxContract.FORMAT_XLSM) throw XlsxFailure.unsupported("merge in mode rows copies values, which hold no macros; merge into xlsx")
        } else if (ToolSupport.isText(request.format)) {
            throw XlsxFailure.unsupported("merge in mode sheets writes a workbook; merge into ${request.format} with mode rows")
        }
        // Each input is opened once in mode stream first: it checks every input and its password before anything is written,
        // and keeps the password of an OOXML package, which the first open decrypts in place.
        // zh-CN: 每个输入先以 stream 模式打开一次: 在写出任何内容之前检查每个输入及其密码, 并记下 OOXML 包的密码 (第一次打开会原地解密).
        val parse = if (ToolSupport.isText(request.format)) ToolSupport.VERBATIM else CsvParse()
        val probes = inputs.mapIndexed { index, input -> probe(index, input, rowsMode && request.header, parse, op) }
        val total = probes.sumOf { it.rows }
        progress?.total(total.takeIf { it > 0 } ?: -1L)
        val warnings = ArrayList<String>()
        val password = if (request.ownPassword) request.outputPassword else password(probes, request.format, warnings)
        return if (rowsMode) rows(probes, request, password, warnings, out, tempDir, op, progress) else sheets(probes, request, password, warnings, out, tempDir, op, progress)
    }

    /** What the first open of an input found. zh-CN: 第一次打开输入时得到的信息. */
    private class Probe(
        val index: Int,
        val input: Input,
        val format: String,
        /** The password the input was opened with, null for a plain input. zh-CN: 打开输入所用的密码, 未加密的输入为 null. */
        val password: String?,
        val cells: Long,
        val rows: Long,
        /** Rows mode: the first visible sheet's name and row 1. zh-CN: rows 模式: 第一个可见 sheet 的名称与第 1 行. */
        val sheetName: String,
        val header: List<CellData>,
        val date1904: Boolean,
    )

    private fun probe(index: Int, input: Input, header: Boolean, parse: CsvParse, op: Op?): Probe {
        val book = open(input, XlsxContract.MODE_STREAM, parse, op)
        book.use {
            val meta = book.resolve(SheetSelector.FirstVisible)
            val row1 = if (header) firstRow(book, meta, parse, op) else emptyList()
            return Probe(
                index = index,
                input = input,
                format = book.format,
                password = book.encryption?.password,
                cells = ToolSupport.estimatedCells(book),
                rows = ToolSupport.rowsOf(book.sheets),
                sheetName = meta.name,
                header = row1,
                date1904 = book.date1904,
            )
        }
    }

    private fun firstRow(book: Book, meta: SheetMeta, parse: CsvParse, op: Op?): List<CellData> =
        cursor(book, meta, parse, op).use { cursor -> cursor.next()?.takeIf { it.row == 1 }?.cells?.filterNot { it.isBlank }.orEmpty() }

    private fun cursor(book: Book, meta: SheetMeta, parse: CsvParse, op: Op?): SheetCursor =
        if (book is CsvBook) book.cursor(1, op, parse) else book.cursor(meta, 1, op)

    private fun open(input: Input, mode: String, parse: CsvParse, op: Op?): Book =
        BookOpener.open(input.file, BookOpener.Request(mode = mode, displayName = input.displayName, password = input.password, parse = parse), op)

    private fun request(input: Input, parse: CsvParse): BookOpener.Request =
        BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = input.displayName, password = input.password, parse = parse)

    /**
     * The output password without `outputPassword` (Q31 (a), D90), with its warning.
     * zh-CN: 不带 `outputPassword` 时输出的密码 (Q31 (a), D90) 及其警告.
     */
    private fun password(probes: List<Probe>, format: String, warnings: MutableList<String>): String? {
        val first = probes.firstOrNull { it.password != null } ?: return null
        if (ToolSupport.isText(format)) {
            warnings += "some inputs were opened with a password; $format is written as plain text"
            return null
        }
        warnings += "the output is encrypted with the password of input ${first.index + 1}, the first input opened with a password"
        return first.password
    }

    private fun sheets(
        probes: List<Probe>,
        request: Request,
        password: String?,
        leading: List<String>,
        out: OutputStream,
        tempDir: File,
        op: Op?,
        progress: RowProgress?,
    ): LinkedHashMap<String, Any?> {
        val target = request.format
        if (target == XlsxContract.FORMAT_XLSM && probes.none { it.format == XlsxContract.FORMAT_XLSM }) throw macrosNeeded()
        if (probes.sumOf { it.cells } <= XlsxContract.MAX_CELLS_FULL_LOAD) {
            try {
                return copySheets(probes, request, password, leading, out, tempDir, op, progress)
            } catch (e: TooLarge) {
                // Nothing was written to [out] yet; the copy starts again by value. zh-CN: 尚未向 [out] 写出任何内容; 改为按值重新复制.
            }
        }
        return valueSheets(probes, request, password, leading, out, tempDir, op, progress)
    }

    /** Thrown when an input does not load in full. zh-CN: 输入无法完整载入时抛出. */
    private class TooLarge(cause: XlsxFailure) : RuntimeException(cause)

    private fun copySheets(
        probes: List<Probe>,
        request: Request,
        password: String?,
        leading: List<String>,
        out: OutputStream,
        tempDir: File,
        op: Op?,
        progress: RowProgress?,
    ): LinkedHashMap<String, Any?> {
        val target = request.format
        val warnings = ArrayList<String>()
        val copier = WorkbookCopier.start(target == XlsxContract.FORMAT_XLS, warnings, op, progress, "the merged workbook")
        try {
            var macrosFrom = -1
            val macrosLeft = ArrayList<Int>()
            for (probe in probes) {
                op?.checkCancelled()
                val editor = try {
                    ToolSupport.openEditor(probe.input.file, request(probe.input, CsvParse()), op)
                } catch (e: XlsxFailure) {
                    if (e.code == XlsxErrorCodes.LIMIT_EXCEEDED) throw TooLarge(e)
                    throw e
                }
                try {
                    val workbook = editor.poi.workbook
                    val macros = (workbook as? XSSFWorkbook)?.isMacroEnabled == true
                    val keep = macros && target == XlsxContract.FORMAT_XLSM && macrosFrom < 0
                    if (keep) macrosFrom = probe.index else if (macros) macrosLeft += probe.index + 1
                    val count = workbook.numberOfSheets
                    val name = request.sheetNames?.getOrNull(probe.index)
                    copier.add(workbook, WorkbookCopier.Plan((0 until count).toList(), names = name?.let { n -> List(count) { n } }, rules = true, macros = keep))
                } finally {
                    ToolSupport.close(editor)
                }
            }
            if (target == XlsxContract.FORMAT_XLSM && macrosFrom < 0) throw macrosNeeded()
            val workbook = copier.finish()
            val notes = ArrayList(leading)
            ToolSupport.renamedWarning(copier.renamed)?.let(notes::add)
            if (macrosLeft.isNotEmpty()) {
                notes += if (target == XlsxContract.FORMAT_XLSM) {
                    "only the macros of input ${macrosFrom + 1} were kept; the macros of input ${macrosLeft.joinToString(", ")} were not"
                } else {
                    "$target holds no macros; the macros of input ${macrosLeft.joinToString(", ")} were not kept"
                }
            }
            return ToolSupport.writeWorkbook(workbook, target, password, notes + warnings, out, tempDir, op)
        } finally {
            runCatching { copier.workbook.close() }
        }
    }

    private fun valueSheets(
        probes: List<Probe>,
        request: Request,
        password: String?,
        leading: List<String>,
        out: OutputStream,
        tempDir: File,
        op: Op?,
        progress: RowProgress?,
    ): LinkedHashMap<String, Any?> {
        val target = request.format
        if (target == XlsxContract.FORMAT_XLSM) {
            throw XlsxFailure.unsupported("the inputs are too large to load in full together, so their macros cannot be copied; merge into xlsx")
        }
        val warnings = ArrayList(leading)
        warnings += "the inputs are too large to load in full together and were copied by value: formulas keep their results, " +
            "number formats stay, other styles, merges and sheet settings were not kept"
        val sink = ValueSink.workbook(target, password, out, op, progress)
        val names = OutputNames.UniqueSheets()
        val renamed = ArrayList<Pair<String, String>>()
        try {
            for (probe in probes) {
                open(probe.input, XlsxContract.MODE_STREAM, CsvParse(), op).use { book ->
                    for (meta in book.sheets) {
                        val wanted = request.sheetNames?.getOrNull(probe.index) ?: meta.name
                        val given = names.take(wanted)
                        if (!given.equals(OutputNames.sheetName(wanted), ignoreCase = true)) renamed += wanted to given
                        sink.sheet(given)
                        ValueSink.copyRows(book, meta, sink, null, op)
                    }
                }
            }
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        ToolSupport.renamedWarning(renamed)?.let(warnings::add)
        val size = sink.finish(tempDir)
        warnings += sink.warnings
        return ToolSupport.result(target, sink.sheets, size, warnings)
    }

    private fun rows(
        probes: List<Probe>,
        request: Request,
        password: String?,
        leading: List<String>,
        out: OutputStream,
        tempDir: File,
        op: Op?,
        progress: RowProgress?,
    ): LinkedHashMap<String, Any?> {
        val target = request.format
        val text = ToolSupport.isText(target)
        val warnings = ArrayList(leading)
        val layout = Layout.of(probes, request.header)
        layout.warning?.let(warnings::add)
        val sink = if (text) {
            ValueSink.text(target, out, Charsets.UTF_8, CsvText.defaultDelimiter(target), true, op = op, progress = progress)
        } else {
            ValueSink.workbook(target, password, out, op, progress)
        }
        val parse = if (text) ToolSupport.VERBATIM else CsvParse()
        try {
            sink.sheet(probes.first().sheetName, layout.width)
            var next = 1
            if (request.header) {
                if (layout.header.isNotEmpty()) sink.row(1, layout.header, probes.first().date1904)
                next = 2
            }
            val start = if (request.header) 2 else 1
            for (probe in probes) {
                op?.checkCancelled()
                open(probe.input, XlsxContract.MODE_STREAM, parse, op).use { book ->
                    val meta = book.resolve(SheetSelector.FirstVisible)
                    val offset = next - start
                    var last = -1
                    cursor(book, meta, parse, op).use {
                        while (true) {
                            val raw = it.next() ?: break
                            if (raw.row < start) continue
                            val at = offset + raw.row
                            sink.row(at, raw.cells.map { cell -> ToolSupport.at(cell, layout.column(probe.index, cell.column)) }, book.date1904)
                            last = at
                        }
                    }
                    if (last >= 0) next = last + 1
                }
            }
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(tempDir)
        warnings += sink.warnings
        if (sink.replaced > 0) warnings += "${sink.replaced} characters cannot be written in UTF-8 and were replaced"
        return ToolSupport.result(target, sink.sheets, size, warnings)
    }

    /**
     * The columns of a rows-mode merge: the first input keeps its columns; a later input's column with a header text goes
     * to the column of that text (or a new one at the end), one without keeps its position within the first input's
     * width and gets a new column beyond it.
     * zh-CN: rows 模式合并的列: 第一个输入保持原列; 后面输入中带表头文本的列放到该文本所在的列 (或末尾新增的列), 没有表头文本的列在第一个输入的
     * 宽度之内保持原位置, 超出时新增一列.
     */
    private class Layout(
        /** The output header row. zh-CN: 输出的表头行. */
        val header: List<CellData>,
        /** The columns the header names. zh-CN: 表头覆盖的列数. */
        val width: Int,
        private val named: List<Map<Int, Int>>,
        private val firstWidth: Int,
        private val positional: Boolean,
        val warning: String?,
    ) {

        private var next = width

        private val extra = HashMap<Long, Int>()

        /** The output column of 1-based [column] of input [input]. zh-CN: 输入 [input] 的 1 基第 [column] 列在输出中的列. */
        fun column(input: Int, column: Int): Int {
            if (positional || input == 0) return column
            named[input][column]?.let { return it }
            if (column <= firstWidth) return column
            return extra.getOrPut((input.toLong() shl 32) or column.toLong()) { ++next }
        }

        companion object {

            fun of(probes: List<Probe>, header: Boolean): Layout {
                if (!header) return Layout(emptyList(), 0, emptyList(), 0, true, null)
                val first = probes.first()
                val cells = ArrayList<CellData>(first.header)
                val columns = HashMap<String, Int>()
                keys(first).forEach { (key, column) -> columns.putIfAbsent(key, column) }
                val firstWidth = first.header.maxOfOrNull { it.column } ?: 0
                var width = firstWidth
                val named = ArrayList<Map<Int, Int>>()
                named += emptyMap()
                var added = 0
                var firstAdded: String? = null
                var differ = false
                val firstKeys = columns.keys.toSet()
                for (probe in probes.drop(1)) {
                    val map = HashMap<Int, Int>()
                    val seen = HashSet<String>()
                    for ((key, column) in keys(probe)) {
                        seen += key
                        val at = columns[key] ?: run {
                            width++
                            columns[key] = width
                            probe.header.first { it.column == column }.let { cells += ToolSupport.at(it, width) }
                            added++
                            if (firstAdded == null) firstAdded = "\"${key.substringBefore(OCCURRENCE)}\" from input ${probe.index + 1}"
                            width
                        }
                        map[column] = at
                    }
                    if (seen != firstKeys) differ = true
                    named += map
                }
                val warning = when {
                    added > 0 -> "the inputs do not share one header: $added columns were added for header texts the first input does not have " +
                        "(the first: $firstAdded), and rows without them leave them empty"
                    differ -> "the inputs do not share one header: columns were matched by header text, and rows of inputs without some of them leave them empty"
                    else -> null
                }
                return Layout(cells, width, named, firstWidth, false, warning)
            }

            /** The header texts of [probe] as keys (a repeated text with its occurrence) and their columns. zh-CN: [probe] 的表头文本键 (重复的文本带出现次序) 及其列. */
            private fun keys(probe: Probe): List<Pair<String, Int>> {
                val counts = HashMap<String, Int>()
                val keys = ArrayList<Pair<String, Int>>()
                for (cell in probe.header.sortedBy { it.column }) {
                    val text = Saver.text(cell, probe.date1904)?.trim().orEmpty()
                    if (text.isEmpty()) continue
                    val n = counts.merge(text, 1, Int::plus)!!
                    keys += (if (n == 1) text else "$text$OCCURRENCE$n") to cell.column
                }
                return keys
            }

            /** Separates a header text from its occurrence in a key. zh-CN: 键中分隔表头文本与出现次序的字符. */
            private val OCCURRENCE = 0.toChar()

        }

    }

    private fun macrosNeeded(): XlsxFailure =
        XlsxFailure.unsupported("merge into xlsm needs an xlsm input with macros; merge into xlsx instead (roadmap D2, D33)")

}
