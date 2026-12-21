package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session

import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.JsonValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.HAlign
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.MemoryColumn
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import org.autojs.plugin.xlsx.api.XlsxContract

/** What a tap selects and reports (roadmap P3.4, Q35). zh-CN: 点按选中并上报的对象 (路线图 P3.4, Q35). */
internal enum class Selectable { NONE, ROW, CELL }

/**
 * The `openViewer` options of host contract "Viewer Sessions": `sourceKind`, `title`, `sheet` / `sheetIndex`, `header`,
 * `columns` or `columnSpecs` (roadmap Q21 (a), `columnSpecs` wins), `selectable`, `password`, `displayName`,
 * `sourceFormat`, `encoding` and `delimiter`.
 * zh-CN: 宿主契约 "Viewer Sessions" 的 `openViewer` 选项: `sourceKind`, `title`, `sheet` / `sheetIndex`, `header`, `columns` 或
 * `columnSpecs` (路线图 Q21 (a), `columnSpecs` 优先), `selectable`, `password`, `displayName`, `sourceFormat`, `encoding` 与
 * `delimiter`.
 */
internal class SessionOptions(
    val rows: Boolean,
    val title: String?,
    val displayName: String?,
    val sheet: SheetSelector,
    val header: Boolean,
    val columns: List<MemoryColumn>?,
    val selectable: Selectable,
    val file: FileOptions,
) {

    companion object {

        fun of(request: Bundle?, options: XlsxOptions, hasSource: Boolean): SessionOptions {
            val kind = options.choice(XlsxContract.KEY_SOURCE_KIND, listOf(XlsxContract.SOURCE_FILE, XlsxContract.SOURCE_ROWS), null)
                ?: if (hasSource) XlsxContract.SOURCE_FILE else XlsxContract.SOURCE_ROWS
            val rows = kind == XlsxContract.SOURCE_ROWS
            if (!rows && !hasSource) throw XlsxFailure.invalid("openViewer with sourceKind 'file' needs a source descriptor")
            if (rows && hasSource) throw XlsxFailure.invalid("openViewer with sourceKind 'rows' takes no source descriptor")
            val columns = columns(options)
            if (!rows) columns?.forEach { column ->
                if (letterIndex(column.key) == null) throw XlsxFailure.invalid("column key '${column.key}' must be a column letter for a file")
            }
            return SessionOptions(
                rows = rows,
                title = options.string(XlsxContract.KEY_TITLE),
                displayName = options.string(XlsxContract.KEY_DISPLAY_NAME),
                sheet = options.sheet(),
                header = options.boolean(XlsxContract.KEY_HEADER, false),
                columns = columns,
                selectable = selectable(XlsxBundles.values(request)[XlsxContract.KEY_SELECTABLE]),
                file = FileOptions.of(options),
            )
        }

        /**
         * `selectable`: contract 1 sends a Boolean (true selects rows); the strings `'row'`, `'cell'` and `'none'` are
         * read as well (roadmap Q35 (a)).
         * zh-CN: `selectable`: 契约 1 发送布尔 (true 表示选行); 也接受字符串 `'row'`, `'cell'` 与 `'none'` (路线图 Q35 (a)).
         */
        private fun selectable(value: Any?): Selectable = when (value) {
            null, false -> Selectable.NONE
            true -> Selectable.ROW
            "row" -> Selectable.ROW
            "cell" -> Selectable.CELL
            "none" -> Selectable.NONE
            else -> throw XlsxFailure.invalid("${XlsxContract.KEY_SELECTABLE} must be a Boolean, 'row', 'cell' or 'none'")
        }

        private fun columns(options: XlsxOptions): List<MemoryColumn>? {
            val limit = SheetLimits.XLSX.maxColumns
            options.string(XlsxContract.KEY_COLUMN_SPECS)?.let { text ->
                val list = JsonValues.list(text, XlsxContract.KEY_COLUMN_SPECS)
                if (list.size > limit) throw XlsxFailure.limitExceeded("${list.size} columns exceed the $limit of a sheet")
                return list.mapIndexed { index, item -> spec(item, "${XlsxContract.KEY_COLUMN_SPECS}[$index]") }.takeIf { it.isNotEmpty() }
            }
            val numbers = options.intArray(XlsxContract.KEY_COLUMNS) ?: return null
            if (numbers.size > limit) throw XlsxFailure.limitExceeded("${numbers.size} columns exceed the $limit of a sheet")
            return numbers.mapIndexed { index, number ->
                if (number !in 1..limit) throw XlsxFailure.rangeInvalid("${XlsxContract.KEY_COLUMNS}[$index] $number is outside 1..$limit")
                MemoryColumn(Ranges.columnLetters(number))
            }.takeIf { it.isNotEmpty() }
        }

        private fun spec(item: Any?, label: String): MemoryColumn {
            val map = item as? Map<*, *> ?: throw XlsxFailure.invalid("'$label' must be an object")
            val key = when (val raw = map["key"]) {
                is String -> raw.takeIf { it.isNotEmpty() } ?: throw XlsxFailure.invalid("'$label.key' is empty")
                is Number -> {
                    val number = raw.toDouble()
                    if (number != Math.floor(number) || number < 1 || number > SheetLimits.XLSX.maxColumns) {
                        throw XlsxFailure.rangeInvalid("'$label.key' $raw is not a column number")
                    }
                    Ranges.columnLetters(number.toInt())
                }
                else -> throw XlsxFailure.invalid("'$label.key' must be a string or a column number")
            }
            val title = map["title"]?.let { it as? String ?: throw XlsxFailure.invalid("'$label.title' must be a string") }
            val width = map["width"]?.let {
                val number = (it as? Number)?.toDouble() ?: throw XlsxFailure.invalid("'$label.width' must be a number")
                if (!number.isFinite() || number < 0 || number > MAX_WIDTH) throw XlsxFailure.rangeInvalid("'$label.width' $number is outside 0..$MAX_WIDTH dp")
                number.toFloat()
            }
            val align = map["align"]?.let {
                when (it) {
                    "left" -> HAlign.LEFT
                    "center" -> HAlign.CENTER
                    "right" -> HAlign.RIGHT
                    else -> throw XlsxFailure.invalid("'$label.align' must be 'left', 'center' or 'right'")
                }
            }
            return MemoryColumn(key, title, width, align)
        }

        fun letterIndex(key: String): Int? =
            if (key.isNotEmpty() && key.length <= 3 && key.all { it in 'A'..'Z' || it in 'a'..'z' }) runCatching { Ranges.columnIndex(key) }.getOrNull() else null

        /** The sheet of [sheets] [selector] names, as `Book.resolve` does. zh-CN: [selector] 在 [sheets] 中所指的工作表, 规则同 `Book.resolve`. */
        fun resolve(sheets: List<ViewerSheet>, selector: SheetSelector): ViewerSheet = when (selector) {
            is SheetSelector.Name -> sheets.firstOrNull { it.name == selector.name }
                ?: sheets.firstOrNull { it.name.equals(selector.name, ignoreCase = true) }
                ?: throw XlsxFailure.sheetNotFound("no sheet named \"${selector.name}\"").at(selector.name)
            is SheetSelector.Index -> sheets.getOrNull(selector.index - 1)
                ?: throw XlsxFailure.sheetNotFound("sheet index ${selector.index} is beyond the ${sheets.size} sheets")
            SheetSelector.FirstVisible -> sheets.firstOrNull { !it.hidden } ?: sheets.firstOrNull()
                ?: throw XlsxFailure.sheetNotFound("the workbook has no sheet")
        }

        /** The widest column a script may ask for, in dp. zh-CN: 脚本可指定的最大列宽 (dp). */
        const val MAX_WIDTH = 2000.0

    }

}

/**
 * How a file of a session is read: `password`, `sourceFormat`, `encoding` and `delimiter`.
 * zh-CN: 会话文件的读取方式: `password`, `sourceFormat`, `encoding` 与 `delimiter`.
 */
internal class FileOptions(val password: String?, val format: String?, val encoding: String?, val delimiter: String?) {

    /** These options with the keys [options] gives replacing them (an `update` with a new file). zh-CN: 以 [options] 给出的键覆盖后的选项 (`update` 换文件时). */
    fun with(options: XlsxOptions): FileOptions {
        val next = of(options)
        return FileOptions(next.password ?: password, next.format, next.encoding ?: encoding, next.delimiter ?: delimiter)
    }

    companion object {

        fun of(options: XlsxOptions) = FileOptions(
            password = options.string(XlsxContract.KEY_PASSWORD),
            format = options.format(XlsxContract.KEY_SOURCE_FORMAT),
            encoding = options.string(XlsxContract.KEY_ENCODING),
            delimiter = options.string(XlsxContract.KEY_DELIMITER),
        )

    }

}
