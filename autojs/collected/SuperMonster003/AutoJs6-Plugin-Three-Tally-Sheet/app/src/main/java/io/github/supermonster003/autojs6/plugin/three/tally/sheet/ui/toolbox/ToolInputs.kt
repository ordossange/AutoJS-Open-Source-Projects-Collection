package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import androidx.annotation.StringRes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.InputStream

/** One sheet of an input, with the texts of its row 1 for choosing columns. zh-CN: 输入的一个 sheet, 带第 1 行文本, 用于选择列. */
internal class SheetInfo(val name: String, val index: Int, val hidden: Boolean, val columns: Int, val headers: List<String>) {

    /** `A: Name` for column [column] (1-based), the letters alone without a header text. zh-CN: 第 [column] 列 (1 基) 的 `A: 名称`, 无表头文本时只有列字母. */
    fun columnLabel(column: Int): String {
        val letters = Ranges.columnLetters(column)
        val text = headers.getOrNull(column - 1)?.trim().orEmpty()
        return if (text.isEmpty()) letters else "$letters: $text"
    }

}

/** The dialect detected in a csv / tsv input. zh-CN: 在 csv / tsv 输入中探测到的方言. */
internal class CsvInfo(val encoding: String, val bom: Boolean, val confidence: Double, val delimiter: Char)

/**
 * What the wizard knows of an input (roadmap P4.2): its format, whether it is encrypted and still [locked] (no password,
 * so no sheets), its sheets and, for csv / tsv, the detected dialect.
 * zh-CN: 向导对一个输入的了解 (路线图 P4.2): 格式, 是否加密且仍 [locked] (没有密码, 因此没有 sheet 信息), sheet 列表, 以及 csv / tsv 的探测结果.
 */
internal class InputInfo(
    val format: String,
    val encrypted: Boolean,
    val locked: Boolean,
    val sheets: List<SheetInfo>,
    val csv: CsvInfo?,
) {

    val text: Boolean get() = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

}

/**
 * Reads what the wizard shows of an input: a plain local file in place (opened in mode `stream`, which changes nothing),
 * anything else (a document of the system picker, an encrypted package the engine would decrypt in place) as a copy in
 * the given folder.
 * zh-CN: 读取向导显示的输入信息: 未加密的本地文件原地读取 (以 `stream` 模式打开, 不做任何改动), 其他 (系统选择器给出的文档, 引擎会原地解密的加密包)
 * 复制到给定目录后读取.
 */
internal object ToolInspector {

    /** Row 1 is read for at most this many columns. zh-CN: 第 1 行最多读取的列数. */
    const val MAX_HEADER_COLUMNS = 256

    fun inspect(source: ToolSource, open: (ToolSource) -> InputStream, dir: File, op: Op? = null): InputInfo {
        dir.deleteRecursively()
        val local = source.uri.takeIf { it.scheme == "file" }?.path?.let(::File)?.takeIf { it.isFile }
        var file = local ?: ToolRunner.copy(source, dir, open, op)
        val sniffed = FormatSniffer.sniff(file, null, source.displayName)
        if (sniffed.encrypted) {
            if (source.password == null) return InputInfo(sniffed.format, encrypted = true, locked = true, sheets = emptyList(), csv = null)
            if (file === local) file = ToolRunner.copy(source, dir, open, op)
        }
        val csv = if (!sniffed.encrypted && (sniffed.format == XlsxContract.FORMAT_CSV || sniffed.format == XlsxContract.FORMAT_TSV)) {
            file.inputStream().use { input ->
                val dialect = CsvText.dialect(CsvText.sample(input), sniffed.format, null, null)
                CsvInfo(dialect.encoding.name, dialect.encoding.hasBom, dialect.encoding.confidence, dialect.delimiter)
            }
        } else {
            null
        }
        val request = BookOpener.Request(mode = XlsxContract.MODE_STREAM, displayName = source.displayName, password = source.password)
        val sheets = try {
            BookOpener.open(file, request, op).use { book -> book.sheets.map { sheetOf(book, it, op) } }
        } catch (e: XlsxFailure) {
            // A package that turns out to need a password (an xls with a write protection, for example) stays locked.
            // zh-CN: 实际需要密码的包 (例如带写保护的 xls) 保持锁定状态.
            if (source.password == null && e.code == XlsxErrorCodes.PASSWORD_REQUIRED) {
                return InputInfo(sniffed.format, encrypted = true, locked = true, sheets = emptyList(), csv = null)
            }
            throw e
        } finally {
            if (file !== local) dir.deleteRecursively()
        }
        return InputInfo(sniffed.format, encrypted = sniffed.encrypted || source.password != null, locked = false, sheets = sheets, csv = csv)
    }

    private fun sheetOf(book: Book, meta: io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta, op: Op?): SheetInfo {
        val values = CellValues(book.date1904, trim = true)
        val headers = runCatching {
            book.cursor(meta, 1, op).use { cursor ->
                val row = cursor.next()?.takeIf { it.row == 1 } ?: return@use emptyList()
                val texts = Array(minOf(row.cells.maxOfOrNull { it.column } ?: 0, MAX_HEADER_COLUMNS)) { "" }
                row.cells.forEach { cell -> if (cell.column in 1..texts.size) texts[cell.column - 1] = values.text(cell) }
                texts.toList()
            }
        }.getOrDefault(emptyList())
        val columns = minOf(maxOf(meta.used?.lastColumn ?: 0, headers.size), MAX_HEADER_COLUMNS)
        return SheetInfo(meta.name, meta.index, meta.hidden, columns, headers)
    }

}

/**
 * Why a task or an inspection stopped, for the wizard, the home card and the notification: a localized [message] and,
 * when there is one, the engine error [code] with its English [detail] for the details line.
 * zh-CN: 任务或检查停止的原因, 供向导, 首页卡片与通知显示: 本地化的 [message], 以及 (如有) 引擎错误码 [code] 与英文 [detail], 显示在详情行.
 */
internal class TaskFailure(@param:StringRes val message: Int, val code: String? = null, val detail: String? = null) {

    /** The details line: `CODE: detail`, the code alone or the detail alone. zh-CN: 详情行: `CODE: detail`, 只有错误码或只有说明. */
    val details: String?
        get() = when {
            code != null && !detail.isNullOrBlank() -> "$code: $detail"
            code != null -> code
            !detail.isNullOrBlank() -> detail
            else -> null
        }

    val cancelled: Boolean get() = code == XlsxErrorCodes.CANCELLED

    companion object {

        /**
         * The failure of [error]: an output folder that cannot be written says so, an engine failure is told by its code
         * (`XlsxFailure.of` turns other throwables into `IO_ERROR`, `LIMIT_EXCEEDED` or `INTERNAL`).
         * zh-CN: [error] 对应的失败: 无法写入输出目录时如实说明, 引擎失败按错误码区分 (其他异常经 `XlsxFailure.of` 转为 `IO_ERROR`,
         * `LIMIT_EXCEEDED` 或 `INTERNAL`).
         */
        fun of(error: Throwable): TaskFailure = when (error) {
            is OutputFailure -> TaskFailure(R.string.wizard_error_output, detail = error.message)
            else -> XlsxFailure.of(error).let { failure -> TaskFailure(messageOf(failure.code), failure.code, failure.detail) }
        }

        fun cancelled(): TaskFailure = TaskFailure(R.string.wizard_error_cancelled, XlsxErrorCodes.CANCELLED)

        @StringRes
        fun messageOf(code: String): Int = when (code) {
            XlsxErrorCodes.INVALID_FILE -> R.string.wizard_error_invalid_file
            XlsxErrorCodes.UNSUPPORTED_FORMAT -> R.string.wizard_error_unsupported_format
            XlsxErrorCodes.PASSWORD_REQUIRED -> R.string.wizard_error_password_required
            XlsxErrorCodes.WRONG_PASSWORD -> R.string.wizard_error_wrong_password
            XlsxErrorCodes.LIMIT_EXCEEDED -> R.string.wizard_error_too_large
            XlsxErrorCodes.CANCELLED -> R.string.wizard_error_cancelled
            XlsxErrorCodes.IO_ERROR -> R.string.wizard_error_io
            XlsxErrorCodes.UNSUPPORTED -> R.string.wizard_error_unsupported
            XlsxErrorCodes.INVALID_ARGUMENT -> R.string.wizard_error_invalid_options
            XlsxErrorCodes.SHEET_NOT_FOUND -> R.string.wizard_error_sheet_not_found
            XlsxErrorCodes.FILE_NOT_FOUND -> R.string.wizard_error_read
            else -> R.string.wizard_error_internal
        }

    }

}
