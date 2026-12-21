package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartCaches
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Evaluator
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetCursor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.FilterOutputStream
import java.io.IOException
import java.io.OutputStream
import java.io.RandomAccessFile
import java.math.BigDecimal
import java.nio.charset.Charset
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

/**
 * `save` (roadmap P2.3, D33): writes the workbook of a [BookEditor] to an output stream (the temporary descriptor the
 * host later moves over the target) and answers the result document `{format, sheets: [{name, rows, cols}], sizeBytes,
 * warnings}`.
 *
 * - The format is `format` or else the format the workbook was opened or created with.
 * - xlsx / xlsm / xls: POI writes the workbook; an xlsm workbook keeps `vbaProject.bin`, a workbook without macros is
 *   not saved as xlsm (`UNSUPPORTED`), and an xlsm workbook saved as xlsx drops its macro parts with a warning. Saving
 *   across xlsx and xls writes a copy converted by [WorkbookCopier], with warnings for what does not carry over.
 * - csv / tsv: an overlay that still holds only appended rows copies the file and appends them in the file's encoding,
 *   delimiter and line end (roadmap D56); everything else is written record by record from the first visible sheet.
 * - ods (roadmap P7.2, D276, D277): [OdsExporter] writes the workbook through SODS; what ods cannot hold is counted into
 *   an `ODS_LOSSY` warning, and a workbook above [OdsExporter.limit] cells is refused with `LIMIT_EXCEEDED`. ods has no
 *   mark to recalculate on opening, so without `evaluate` a workbook with stale formulas gets a warning instead.
 * - [password] encrypts the output (roadmap P2.7, D81; the binder takes it from [CryptoWriter.savePassword], which keeps
 *   the password a workbook was opened with unless the request replaces or removes it): xlsx / xlsm with agile AES-256 /
 *   SHA-512 from a temporary plain file, xls through HSSF, keeping the `FilePass` method of an encrypted source (a copy
 *   converted from xlsx gets RC4 CryptoAPI). csv and tsv cannot be encrypted (`UNSUPPORTED`, D15); a workbook opened with
 *   a password and saved as csv / tsv gets a warning.
 * - `evaluate` (roadmap P2.4, D14, D57): when values or the structure changed since the last evaluation
 *   ([BookEditor.stale]), [Evaluator] first evaluates every formula and stores the results as cached values, so text
 *   output and conversions carry them too; its warnings join the result. Without `evaluate` such a workbook is marked to
 *   be recalculated when Excel opens it, and a converted copy keeps that mark.
 * - Chart caches (roadmap Q163): after values or the structure changed ([BookEditor.chartsStale]) or formulas were
 *   evaluated, [ChartCaches] rewrites the existing `numCache` / `strCache` of every chart from the cells before the
 *   workbook is written.
 *
 * zh-CN: `save` (路线图 P2.3, D33): 把 [BookEditor] 的工作簿写到输出流 (宿主随后用它替换目标文件的临时描述符), 并返回结果文档
 * `{format, sheets: [{name, rows, cols}], sizeBytes, warnings}`.
 * - 格式为 `format`, 否则为工作簿打开或新建时的格式.
 * - xlsx / xlsm / xls: 由 POI 写出; xlsm 工作簿保留 `vbaProject.bin`, 不含宏的工作簿不能保存为 xlsm (`UNSUPPORTED`), xlsm 工作簿
 *   保存为 xlsx 时去掉宏部件并给出警告. 在 xlsx 与 xls 之间保存时写出由 [WorkbookCopier] 转换的副本, 不能保留的内容给出警告.
 * - csv / tsv: 仍只承载追加行的叠加层复制原文件, 按文件的编码, 分隔符与行尾追加新行 (路线图 D56); 其他情况从第一个可见工作表逐条写出记录.
 * - ods (路线图 P7.2, D276, D277): 由 [OdsExporter] 经 SODS 写出; ods 容纳不了的内容计入 `ODS_LOSSY` 警告, 超过 [OdsExporter.limit]
 *   个单元格的工作簿以 `LIMIT_EXCEEDED` 拒绝. ods 没有打开时重算的标记, 所以不带 `evaluate` 时公式已过期的工作簿改为给出警告.
 * - [password] 加密输出 (路线图 P2.7, D81; Binder 从 [CryptoWriter.savePassword] 取得, 它沿用工作簿打开时的密码, 除非请求更换或
 *   去除): xlsx / xlsm 先写出明文临时文件, 再以 agile AES-256 / SHA-512 加密; xls 由 HSSF 写出, 加密源文件沿用其 `FilePass` 方式
 *   (由 xlsx 转换的副本用 RC4 CryptoAPI).
 *   csv 与 tsv 不能加密 (`UNSUPPORTED`, D15); 以密码打开的工作簿保存为 csv / tsv 时给出警告.
 * - `evaluate` (路线图 P2.4, D14, D57): 自上次计算以来值或结构有改动时 ([BookEditor.stale]), 先由 [Evaluator] 计算每个公式并把结果存为
 *   缓存值, 文本输出与格式转换因此也带上结果; 其警告并入结果文档. 不带 `evaluate` 时, 这样的工作簿被标记为在 Excel 打开时重算,
 *   转换得到的副本保留该标记.
 * - 图表缓存 (路线图 Q163): 值或结构有改动后 ([BookEditor.chartsStale]) 或计算过公式后, 写出工作簿之前由 [ChartCaches] 按单元格重写
 *   每个图表已有的 `numCache` / `strCache`.
 */
object Saver {

    /**
     * Saves [editor] as [format] (null: the workbook's own format) to [out], which stays open. [tempDir] holds the
     * intermediate files of macro removal and encryption.
     * zh-CN: 把 [editor] 以 [format] (null 为工作簿自身的格式) 保存到 [out], [out] 保持打开. [tempDir] 存放去除宏与加密的中间文件.
     */
    fun save(
        editor: BookEditor,
        format: String?,
        password: String?,
        evaluate: Boolean,
        out: OutputStream,
        tempDir: File,
        op: Op? = null,
        progress: RowProgress? = null,
    ): LinkedHashMap<String, Any?> {
        val target = format ?: editor.format
        val output = Counting(out, op)
        val warnings = ArrayList<String>()
        if (evaluate && editor.stale) {
            warnings += Evaluator.evaluate(editor, op).warnings
            // New results may change what charts show, also for a recalculation without edits (Recalc). zh-CN: 新结果可能改变图表显示的内容, 没有编辑的重算 (Recalc) 也是如此.
            editor.chartsStale = true
        }
        // Chart caches follow the cells (and the results just evaluated) before any format writes them (Q163).
        // zh-CN: 在任何格式写出之前, 图表缓存先跟上单元格 (以及刚算出的结果) (Q163).
        ChartCaches.refreshIfStale(editor)
        val sheets = when (target) {
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV -> {
                if (password != null) throw XlsxFailure.unsupported("$target files cannot be encrypted (roadmap D15)")
                CryptoWriter.saveWarning(editor.poi, target)?.let(warnings::add)
                saveText(editor, target, output, warnings, op, progress)
            }
            XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS ->
                saveWorkbook(editor, target, password, evaluate, output, tempDir, warnings, op, progress)
            XlsxContract.FORMAT_ODS -> saveOds(editor, password, evaluate, output, tempDir, warnings, op, progress)
            else -> throw XlsxFailure.invalid("cannot save as '$target'")
        }
        output.flush()
        return linkedMapOf(
            "format" to target,
            "sheets" to sheets.map { linkedMapOf("name" to it.name, "rows" to (it.used?.lastRow ?: 0), "cols" to (it.used?.lastColumn ?: 0)) },
            "sizeBytes" to output.count,
            "warnings" to warnings,
        )
    }

    private fun saveWorkbook(
        editor: BookEditor,
        target: String,
        password: String?,
        evaluate: Boolean,
        out: OutputStream,
        tempDir: File,
        warnings: MutableList<String>,
        op: Op?,
        progress: RowProgress?,
    ): List<SheetMeta> {
        editor.materialize(op)
        // POI writes a whole workbook at once, without a hook per row: the rows count when the copy across formats makes
        // them and when the write ends (roadmap appendix D Q43 (a), D120).
        // zh-CN: POI 一次写出整个工作簿, 没有逐行的钩子: 行数在跨格式复制生成它们时与写出结束时计入 (路线图附录 D Q43 (a), D120).
        val sheets = editor.view.sheets.map { editor.view.measure(it, op) }
        val total = sheets.sumOf { (it.used?.lastRow ?: 0).toLong() }
        progress?.total(total)
        val source = editor.workbook
        val xls = target == XlsxContract.FORMAT_XLS
        val macros = source is XSSFWorkbook && source.isMacroEnabled
        if (target == XlsxContract.FORMAT_XLSM && !macros) {
            throw XlsxFailure.unsupported("only a workbook opened from xlsm is saved as xlsm; a workbook without macros is saved as xlsx (roadmap D2, D33)")
        }
        // Saving across xlsx and xls writes a converted copy and leaves the open workbook as it is (roadmap D78).
        // zh-CN: 在 xlsx 与 xls 之间保存时写出转换后的副本, 打开的工作簿保持不变 (路线图 D78).
        val converted = if ((source is HSSFWorkbook) != xls) WorkbookCopier.copy(source, xls, warnings, op, progress) else null
        try {
            if (converted != null && (macros || (source as? HSSFWorkbook)?.directory?.hasEntry(XLS_MACROS) == true)) {
                warnings += "the macros were dropped: they do not carry over between xls and xlsx"
            }
            writeWorkbook(editor, converted ?: source, target, macros && target == XlsxContract.FORMAT_XLSX, password, evaluate, out, tempDir, warnings, op)
        } finally {
            converted?.close()
        }
        progress?.rows(total)
        return sheets
    }

    /**
     * Writes the workbook as ods through [OdsExporter] (roadmap P7.2, D276). Formulas left stale cannot be marked for
     * recalculation as xlsx can, so they keep their old cached values with a warning (D280).
     * zh-CN: 经 [OdsExporter] 把工作簿写为 ods (路线图 P7.2, D276). 过期公式无法像 xlsx 那样标记为打开时重算, 因此保留旧的缓存值并给出警告 (D280).
     */
    private fun saveOds(
        editor: BookEditor,
        password: String?,
        evaluate: Boolean,
        out: OutputStream,
        tempDir: File,
        warnings: MutableList<String>,
        op: Op?,
        progress: RowProgress?,
    ): List<SheetMeta> {
        editor.materialize(op)
        val sheets = editor.view.sheets.map { editor.view.measure(it, op) }
        val total = sheets.sumOf { (it.used?.lastRow ?: 0).toLong() }
        progress?.total(total)
        if (!evaluate && editor.stale) warnings += ODS_STALE
        warnings += OdsExporter.write(editor.workbook, out, password, tempDir, op)
        progress?.rows(total)
        return sheets
    }

    private fun writeWorkbook(
        editor: BookEditor,
        workbook: Workbook,
        target: String,
        dropMacros: Boolean,
        password: String?,
        evaluate: Boolean,
        out: OutputStream,
        tempDir: File,
        warnings: MutableList<String>,
        op: Op?,
    ) {
        val xls = target == XlsxContract.FORMAT_XLS
        // Formulas left stale, or a source already marked, are recalculated when Excel opens the file (roadmap D57).
        // zh-CN: 未计算的过期公式, 或已带标记的源工作簿, 在 Excel 打开文件时重算 (路线图 D57).
        if ((!evaluate && editor.stale) || editor.workbook.forceFormulaRecalculation) workbook.setForceFormulaRecalculation(true)
        op?.checkCancelled()
        if (xls) {
            // Calls of functions added since Excel 2007 get Excel's encoding, whichever way they came in (Q168).
            // zh-CN: 无论从哪条路径写入, 对 Excel 2007 起新增函数的调用都改为 Excel 的编码 (Q168).
            XlsFutureFunctions.normalize(workbook as HSSFWorkbook)
            // Without a password HSSF drops the `FilePass` record of an encrypted source. zh-CN: 不带密码时 HSSF 去掉加密源文件的 `FilePass` 记录.
            XlsCrypto.write(workbook, out, password)
            return
        }
        if (password == null && !dropMacros) {
            workbook.write(out)
            return
        }
        tempDir.mkdirs()
        val plain = File.createTempFile("save-", ".xlsx", tempDir)
        val stripped = if (dropMacros && password != null) File.createTempFile("save-", ".xlsx", tempDir) else null
        try {
            plain.outputStream().buffered().use { workbook.write(it) }
            op?.checkCancelled()
            if (dropMacros) {
                warnings += "the macros were dropped: xlsx cannot hold them; save as xlsm to keep them"
                if (stripped == null) {
                    dropMacros(plain, out)
                    return
                }
                stripped.outputStream().buffered().use { dropMacros(plain, it) }
            }
            OoxmlCrypto.encrypt(stripped ?: plain, out, password!!, tempDir, op)
        } finally {
            plain.delete()
            stripped?.delete()
        }
    }

    /**
     * Copies the xlsm package [source] into [out] as an xlsx package: the VBA parts, their relationship and their content
     * types are left out and the workbook part gets the xlsx content type.
     * zh-CN: 把 xlsm 包 [source] 作为 xlsx 包复制到 [out]: 去掉 VBA 部件及其关系与内容类型, 工作簿部件改为 xlsx 的内容类型.
     */
    fun dropMacros(source: File, out: OutputStream) {
        ZipFile(source).use { zip ->
            val target = ZipOutputStream(NonClosing(out))
            for (entry in zip.entries()) {
                val name = entry.name
                if (VBA_PARTS.any { name.equals(it, ignoreCase = true) } || VBA_SIGNATURE.matches(name)) continue
                val bytes = zip.getInputStream(entry).use { it.readBytes() }
                val content = when {
                    name == CONTENT_TYPES -> contentTypes(String(bytes, Charsets.UTF_8)).toByteArray(Charsets.UTF_8)
                    name.endsWith(".rels") -> relationships(String(bytes, Charsets.UTF_8)).toByteArray(Charsets.UTF_8)
                    else -> bytes
                }
                target.putNextEntry(ZipEntry(name))
                target.write(content)
                target.closeEntry()
            }
            target.finish()
            target.flush()
        }
    }

    private fun contentTypes(xml: String): String = xml
        .replace(MACRO_MAIN, XLSX_MAIN)
        .replace(Regex("""<Override\b[^>]*PartName="/xl/vba(Project|Data)[^"]*"[^>]*/>""", RegexOption.IGNORE_CASE), "")
        .replace(Regex("""<Default\b[^>]*ContentType="$VBA_CONTENT_TYPE"[^>]*/>"""), "")
        .replace(Regex("""<Override\b[^>]*ContentType="$VBA_CONTENT_TYPE"[^>]*/>"""), "")

    private fun relationships(xml: String): String =
        xml.replace(Regex("""<Relationship\b[^>]*Type="$VBA_RELATIONSHIP"[^>]*/>"""), "")

    private fun saveText(editor: BookEditor, target: String, out: OutputStream, warnings: MutableList<String>, op: Op?, progress: RowProgress?): List<SheetMeta> {
        val csv = editor.source
        if (csv != null && !editor.materialized && target == csv.format) {
            val measured = editor.view.measure(editor.view.sheets[0], op)
            progress?.total((measured.used?.lastRow ?: 0).toLong())
            append(editor, csv, measured, out, warnings, op, progress)
            return listOf(measured)
        }
        val view = editor.view
        val meta = view.resolve(SheetSelector.FirstVisible)
        if (view.sheets.size > 1) warnings += "only the sheet \"${meta.name}\" was written; a $target file holds one sheet"
        val writer = if (csv != null) {
            val charset = textCharset(csv)
            val delimiter = if (target == csv.format) csv.dialect.delimiter else CsvText.defaultDelimiter(target)
            CsvWriter(NonClosing(out), charset, delimiter, csv.dialect.encoding.hasBom, lineEnd = lineEnd(csv))
        } else {
            CsvWriter(NonClosing(out), Charsets.UTF_8, CsvText.defaultDelimiter(target))
        }
        val measured = view.measure(meta, op)
        progress?.total((measured.used?.lastRow ?: 0).toLong())
        val cursor = if (csv != null && !editor.materialized) editor.verbatimCursor(op) else view.cursor(meta, 1, op)
        writer.use { records(it, cursor, 1, measured.used?.lastColumn ?: 0, view.date1904, op, progress) }
        if (writer.replaced > 0) warnings += "${writer.replaced} characters the encoding ${writer.charset.name()} cannot hold were written as '?'"
        return listOf(measured)
    }

    /**
     * Copies the file of [csv] and appends the overlay rows after it (roadmap D56); [measured] is the sheet with them.
     * zh-CN: 复制 [csv] 的文件并在其后追加叠加层的行 (路线图 D56); [measured] 是包含这些行的工作表.
     */
    private fun append(
        editor: BookEditor,
        csv: CsvBook,
        measured: SheetMeta,
        out: OutputStream,
        warnings: MutableList<String>,
        op: Op?,
        progress: RowProgress?,
    ) {
        val charset = textCharset(csv)
        val lineEnd = lineEnd(csv)
        csv.file.inputStream().use { input ->
            val buffer = ByteArray(64 * 1024)
            while (true) {
                op?.checkCancelled()
                val read = input.read(buffer)
                if (read < 0) break
                out.write(buffer, 0, read)
            }
        }
        progress?.rows(editor.textRecords.toLong())
        val added = editor.poi.sheets[0].used
        if (added == null || added.lastRow <= editor.textRecords) return
        if (needsLineEnd(csv, charset)) out.write(lineEnd.toByteArray(charset))
        val width = measured.used?.lastColumn ?: 0
        val writer = CsvWriter(NonClosing(out), charset, csv.dialect.delimiter, bom = false, lineEnd = lineEnd)
        writer.use { records(it, editor.poi.cursor(editor.poi.sheets[0], editor.textRecords + 1, op), editor.textRecords + 1, width, false, op, progress) }
        if (writer.replaced > 0) warnings += "${writer.replaced} characters the encoding ${writer.charset.name()} cannot hold were written as '?'"
    }

    /**
     * Writes the rows of [cursor] from [firstRow] on, every record [width] fields wide (the used columns of the sheet,
     * so trailing empty fields survive, as LibreOffice writes them; roadmap D56), wider rows in full. [progress] gets the
     * number of the last row written.
     * zh-CN: 从 [firstRow] 起写出 [cursor] 的行, 每条记录 [width] 个字段 (工作表已用的列数, 因此末尾的空字段得以保留, 与 LibreOffice 的写法
     * 一致; 路线图 D56), 更宽的行完整写出. [progress] 收到最后写出的行号.
     */
    private fun records(writer: CsvWriter, cursor: SheetCursor, firstRow: Int, width: Int, date1904: Boolean, op: Op?, progress: RowProgress? = null) {
        cursor.use {
            var next = firstRow
            while (true) {
                op?.checkCancelled()
                val row = cursor.next() ?: break
                while (next < row.row) {
                    writer.writeRecord(arrayOfNulls<String>(width).asList())
                    next++
                }
                val last = maxOf(width, row.cells.maxOfOrNull { it.column } ?: 0)
                val fields = arrayOfNulls<String>(last)
                for (cell in row.cells) fields[cell.column - 1] = text(cell, date1904)
                writer.writeRecord(fields.asList())
                next = row.row + 1
                progress?.rows(row.row.toLong())
            }
        }
        writer.flush()
    }

    /**
     * A cell as csv text: numbers in plain decimal notation, dates and times by their number format, booleans as `TRUE`
     * / `FALSE`, errors by their code.
     * zh-CN: 单元格的 csv 文本: 数字为普通十进制写法, 日期与时间按其数字格式, 布尔值为 `TRUE` / `FALSE`, 错误为错误码.
     */
    fun text(cell: CellData, date1904: Boolean): String? = when (cell.type) {
        XlsxContract.CELL_TYPE_NUMBER -> plain(cell.number)
        XlsxContract.CELL_TYPE_DATE -> DATES.get()!!.formatRawCellContents(cell.number, cell.formatIndex, cell.formatString ?: CellWriter.DEFAULT_DATE_FORMAT, date1904)
        XlsxContract.CELL_TYPE_BOOLEAN -> if (cell.number != 0.0) "TRUE" else "FALSE"
        XlsxContract.CELL_TYPE_BLANK -> null
        else -> cell.string
    }

    /** A date serial as csv text in `yyyy-mm-dd hh:mm:ss`. zh-CN: 日期序列号的 csv 文本, 格式为 `yyyy-mm-dd hh:mm:ss`. */
    internal fun dateText(serial: Double, date1904: Boolean): String =
        DATES.get()!!.formatRawCellContents(serial, -1, CellWriter.DEFAULT_DATE_FORMAT, date1904)

    internal fun plain(value: Double): String = when {
        value == 0.0 -> "0"
        value.isNaN() || value.isInfinite() -> value.toString()
        else -> BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }

    /** The charset to write [csv] in; a plain `UTF-16` follows the mark of the file (big endian without one). zh-CN: 写 [csv] 所用的字符集; 普通的 `UTF-16` 按文件的标记确定字节序 (没有标记时为大端). */
    internal fun textCharset(csv: CsvBook): Charset {
        val charset = csv.dialect.encoding.charset
        if (!charset.name().equals("UTF-16", ignoreCase = true)) return charset
        val head = ByteArray(2)
        val read = csv.file.inputStream().use { it.read(head) }
        return if (read == 2 && head[0] == 0xFF.toByte() && head[1] == 0xFE.toByte()) Charsets.UTF_16LE else Charsets.UTF_16BE
    }

    /** The line end of the first record of [csv] (CRLF when the file has none). zh-CN: [csv] 第一条记录的行尾 (文件没有时为 CRLF). */
    fun lineEnd(csv: CsvBook): String {
        val reader = CsvText.reader(csv.file.inputStream(), csv.dialect.encoding)
        reader.use {
            val chars = CharArray(LINE_END_PROBE)
            var length = 0
            while (length < chars.size) {
                val read = it.read(chars, length, chars.size - length)
                if (read < 0) break
                length += read
            }
            var quoted = false
            for (i in 0 until length) {
                when (chars[i]) {
                    '"' -> quoted = !quoted
                    '\n' -> if (!quoted) return "\n"
                    '\r' -> if (!quoted) return if (i + 1 < length && chars[i + 1] == '\n') CsvWriter.CRLF else "\r"
                }
            }
        }
        return CsvWriter.CRLF
    }

    /** The file of [csv] has text and does not end with a line break. zh-CN: [csv] 的文件有内容且不以换行结尾. */
    private fun needsLineEnd(csv: CsvBook, charset: Charset): Boolean {
        val length = csv.file.length()
        if (length <= csv.dialect.encoding.bomLength) return false
        val wide = charset == Charsets.UTF_16LE || charset == Charsets.UTF_16BE
        if (wide && length < 2) return false
        RandomAccessFile(csv.file, "r").use { file ->
            val tail = ByteArray(if (wide) 2 else 1)
            file.seek(length - tail.size)
            file.readFully(tail)
            val unit = when (charset) {
                Charsets.UTF_16LE -> (tail[0].toInt() and 0xFF) or ((tail[1].toInt() and 0xFF) shl 8)
                Charsets.UTF_16BE -> ((tail[0].toInt() and 0xFF) shl 8) or (tail[1].toInt() and 0xFF)
                else -> tail[0].toInt() and 0xFF
            }
            return unit != '\n'.code && unit != '\r'.code
        }
    }

    /** Counts the bytes written and stops a cancelled save. zh-CN: 统计写出的字节数, 并中止已取消的保存. */
    internal class Counting(out: OutputStream, private val op: Op?) : FilterOutputStream(out) {

        var count: Long = 0
            private set

        override fun write(b: Int) {
            out.write(b)
            count++
        }

        override fun write(b: ByteArray, off: Int, len: Int) {
            op?.checkCancelled()
            out.write(b, off, len)
            count += len
        }

        override fun close() {
            flush()
        }

    }

    /** Leaves the stream of the caller open. zh-CN: 保持调用方的流打开. */
    private class NonClosing(out: OutputStream) : FilterOutputStream(out) {

        override fun write(b: ByteArray, off: Int, len: Int) {
            out.write(b, off, len)
        }

        @Throws(IOException::class)
        override fun close() {
            flush()
        }

    }

    private const val LINE_END_PROBE = 64 * 1024

    private const val CONTENT_TYPES = "[Content_Types].xml"

    private const val MACRO_MAIN = "application/vnd.ms-excel.sheet.macroEnabled.main+xml"

    private const val XLSX_MAIN = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"

    /** The storage of the macros in an xls file. zh-CN: xls 文件中存放宏的存储. */
    private const val XLS_MACROS = "_VBA_PROJECT_CUR"

    /** The warning of an ods save with stale formulas (roadmap D280). zh-CN: 带过期公式保存为 ods 时的警告 (路线图 D280). */
    internal const val ODS_STALE = "the formulas changed since they were last evaluated keep their old values in the ods file, which has no " +
        "mark to recalculate them on opening; save with evaluate: true to store the new results"

    private const val VBA_CONTENT_TYPE = "application/vnd.ms-office.vbaProject"

    private const val VBA_RELATIONSHIP = "http://schemas.microsoft.com/office/2006/relationships/vbaProject"

    private val VBA_PARTS = listOf("xl/vbaProject.bin", "xl/_rels/vbaProject.bin.rels", "xl/vbaData.xml")

    private val VBA_SIGNATURE = Regex("""xl/vbaProjectSignature[^/]*\.bin""", RegexOption.IGNORE_CASE)

    /** DataFormatter is not thread safe. zh-CN: DataFormatter 不是线程安全的. */
    private val DATES = object : ThreadLocal<DataFormatter>() {
        override fun initialValue() = DataFormatter(Locale.ROOT)
    }

}
