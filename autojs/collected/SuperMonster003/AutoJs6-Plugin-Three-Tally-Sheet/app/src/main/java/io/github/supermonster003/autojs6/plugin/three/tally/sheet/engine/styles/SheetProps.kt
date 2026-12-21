package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellRangeAddress
import org.autojs.plugin.xlsx.api.XlsxContract
import kotlin.math.roundToInt

/**
 * `setSheetProps` and `addImage` (roadmap P2.3, D13, D28, D36): column width (or `autoWidth`), row height, merge and
 * unmerge, freeze panes, auto filter, hyperlink and comment of one sheet. The single property functions also serve the
 * layout keys of `writeRows` (appendix D Q22 (b)).
 * zh-CN: `setSheetProps` 与 `addImage` (路线图 P2.3, D13, D28, D36): 一个工作表的列宽 (或 `autoWidth`), 行高, 合并与取消合并, 冻结窗格,
 * 自动筛选, 超链接与批注. 各单项函数也供 `writeRows` 的版式键使用 (附录 D Q22 (b)).
 */
class SheetProps(private val editor: BookEditor) {

    private val limits get() = editor.limits

    private val autoWidths by lazy { ColumnAutoWidth(editor.poi) }

    /** `setSheetProps`: `prop` plus its keys. zh-CN: `setSheetProps`: `prop` 及其键. */
    fun apply(options: XlsxOptions, op: Op? = null) {
        val prop = options.choice(XlsxContract.KEY_PROP, XlsxContract.PROPS, null)
            ?: throw XlsxFailure.invalid("setSheetProps needs ${XlsxContract.KEY_PROP}")
        val meta = editor.view.resolve(options.sheet())
        editor.materialize(op)
        val sheet = editor.sheet(meta)
        try {
            when (prop) {
                XlsxContract.PROP_COLUMN_WIDTH -> {
                    val column = options.column(limits) ?: throw XlsxFailure.invalid("columnWidth needs ${XlsxContract.KEY_COLUMN}")
                    val width = options.double(XlsxContract.KEY_WIDTH)
                    val auto = options.boolean(XlsxContract.KEY_AUTO_WIDTH, false)
                    when {
                        width != null && auto -> throw XlsxFailure.invalid("give ${XlsxContract.KEY_WIDTH} or ${XlsxContract.KEY_AUTO_WIDTH}, not both")
                        auto -> autoWidth(sheet, column - 1)
                        width != null -> columnWidth(sheet, column - 1, width)
                        else -> throw XlsxFailure.invalid("columnWidth needs ${XlsxContract.KEY_WIDTH} or ${XlsxContract.KEY_AUTO_WIDTH}")
                    }
                }
                XlsxContract.PROP_ROW_HEIGHT -> rowHeight(
                    sheet,
                    options.row(XlsxContract.KEY_ROW, limits) ?: throw XlsxFailure.invalid("rowHeight needs ${XlsxContract.KEY_ROW}"),
                    options.double(XlsxContract.KEY_HEIGHT) ?: throw XlsxFailure.invalid("rowHeight needs ${XlsxContract.KEY_HEIGHT}"),
                )
                XlsxContract.PROP_MERGE -> merge(sheet, range(options, prop))
                XlsxContract.PROP_UNMERGE -> unmerge(sheet, range(options, prop))
                XlsxContract.PROP_FREEZE -> freeze(sheet, options.int(XlsxContract.KEY_ROWS) ?: 0, options.int(XlsxContract.KEY_COLS) ?: 0)
                XlsxContract.PROP_AUTO_FILTER -> autoFilter(
                    sheet,
                    options.string(XlsxContract.KEY_RANGE) ?: throw XlsxFailure.invalid("autoFilter needs ${XlsxContract.KEY_RANGE}"),
                )
                XlsxContract.PROP_HYPERLINK -> Links.set(
                    sheet, ref(options, XlsxContract.KEY_REF, prop),
                    options.string(XlsxContract.KEY_URL) ?: throw XlsxFailure.invalid("hyperlink needs ${XlsxContract.KEY_URL}"),
                    options.string(XlsxContract.KEY_LABEL), editor.styles,
                )
                XlsxContract.PROP_COMMENT -> Comments.set(
                    sheet, ref(options, XlsxContract.KEY_REF, prop),
                    options.string(XlsxContract.KEY_TEXT) ?: throw XlsxFailure.invalid("comment needs ${XlsxContract.KEY_TEXT}"),
                    options.string(XlsxContract.KEY_AUTHOR),
                )
                else -> throw XlsxFailure.invalid("unknown ${XlsxContract.KEY_PROP} '$prop'")
            }
        } catch (e: XlsxFailure) {
            throw located(e, meta.name)
        } finally {
            editor.edited()
        }
    }

    /** `addImage` with the bytes of the image file. zh-CN: 以图片文件的字节执行 `addImage`. */
    fun addImage(options: XlsxOptions, bytes: ByteArray, op: Op? = null) {
        val from = ref(options, XlsxContract.KEY_ANCHOR_FROM, "addImage")
        val to = options.string(XlsxContract.KEY_ANCHOR_TO)?.let { ref(options, XlsxContract.KEY_ANCHOR_TO, "addImage") }
        val width = options.double(XlsxContract.KEY_WIDTH)
        val height = options.double(XlsxContract.KEY_HEIGHT)
        val meta = editor.view.resolve(options.sheet())
        val image = Images.decode(bytes)
        editor.materialize(op)
        try {
            Images.add(editor.sheet(meta), image, from, to, width, height)
        } catch (e: XlsxFailure) {
            throw located(e, meta.name)
        } finally {
            editor.edited()
        }
    }

    /** Width of 0-based [column] in characters, 0 to 255. zh-CN: 0 基列 [column] 的宽度 (字符数), 0 到 255. */
    fun columnWidth(sheet: Sheet, column: Int, width: Double) {
        if (!(width >= 0.0 && width <= ColumnAutoWidth.MAX_WIDTH)) {
            throw XlsxFailure.invalid("a column width is 0 to ${ColumnAutoWidth.MAX_WIDTH.toInt()} characters, got $width")
        }
        sheet.setColumnWidth(column, (width * 256).roundToInt())
    }

    /** `autoWidth` of 0-based [column]; a column without text keeps its width. zh-CN: 0 基列 [column] 的自动列宽; 没有文本的列保持原宽. */
    fun autoWidth(sheet: Sheet, column: Int, rows: IntRange? = null) {
        autoWidths.width(sheet, column, rows)?.let { columnWidth(sheet, column, it) }
    }

    /** Height of 1-based [row] in points, 0 to 409. zh-CN: 1 基行 [row] 的高度 (磅), 0 到 409. */
    fun rowHeight(sheet: Sheet, row: Int, height: Double) {
        if (!(height >= 0.0 && height <= MAX_ROW_HEIGHT)) throw XlsxFailure.invalid("a row height is 0 to $MAX_ROW_HEIGHT points, got $height")
        val poiRow = sheet.getRow(row - 1) ?: sheet.createRow(row - 1)
        poiRow.heightInPoints = height.toFloat()
    }

    /** Merges [range]; the values of every cell stay. zh-CN: 合并 [range]; 各单元格的值保持不变. */
    fun merge(sheet: Sheet, range: CellRange) {
        if (range.cellCount < 2) throw XlsxFailure.invalid("a merge spans at least two cells, ${range.toA1(limits)} is one").at(sheet.sheetName, range.toA1(limits))
        val address = address(range)
        sheet.mergedRegions.firstOrNull { it.intersects(address) }?.let {
            throw XlsxFailure.invalid("${range.toA1(limits)} overlaps the merge ${it.formatAsString()}").at(sheet.sheetName, range.toA1(limits))
        }
        try {
            sheet.addMergedRegion(address)
        } catch (e: IllegalStateException) {
            throw XlsxFailure.invalid("${range.toA1(limits)} cannot be merged: ${e.message}").at(sheet.sheetName, range.toA1(limits))
        }
    }

    /** Removes every merge that intersects [range]; answers how many. zh-CN: 删除与 [range] 相交的全部合并区域; 返回个数. */
    fun unmerge(sheet: Sheet, range: CellRange): Int {
        val address = address(range)
        val indices = sheet.mergedRegions.withIndex().filter { it.value.intersects(address) }.map { it.index }
        if (indices.isNotEmpty()) sheet.removeMergedRegions(indices)
        return indices.size
    }

    /** Freezes [rows] top rows and [cols] left columns; 0 and 0 removes the panes. zh-CN: 冻结顶部 [rows] 行与左侧 [cols] 列; 均为 0 时取消冻结. */
    fun freeze(sheet: Sheet, rows: Int, cols: Int) {
        if (rows !in 0 until limits.maxRows) throw XlsxFailure.invalid("${XlsxContract.KEY_ROWS} $rows is outside 0..${limits.maxRows - 1}")
        if (cols !in 0 until limits.maxColumns) throw XlsxFailure.invalid("${XlsxContract.KEY_COLS} $cols is outside 0..${limits.maxColumns - 1}")
        sheet.createFreezePane(cols, rows)
    }

    /** Auto filter on an A1 range, or on the used range for `*` (nothing on an empty sheet). zh-CN: 在 A1 范围上设置自动筛选, `*` 为已用范围 (空表不做任何事). */
    fun autoFilter(sheet: Sheet, text: String) {
        val range = if (text == XlsxContract.AUTO_FILTER_USED_RANGE) PoiBook.usedRange(sheet) ?: return else Ranges.parse(text, limits)
        sheet.setAutoFilter(address(range))
    }

    private fun range(options: XlsxOptions, prop: String): CellRange =
        options.range(limits) ?: throw XlsxFailure.invalid("$prop needs ${XlsxContract.KEY_RANGE}")

    private fun ref(options: XlsxOptions, key: String, label: String): CellRef {
        val text = options.string(key) ?: throw XlsxFailure.invalid("$label needs $key")
        return try {
            Ranges.cell(text, limits)
        } catch (e: XlsxFailure) {
            throw e.at(null, text)
        }
    }

    companion object {

        const val MAX_ROW_HEIGHT = 409.0

        fun address(range: CellRange) = CellRangeAddress(range.firstRow - 1, range.lastRow - 1, range.firstColumn - 1, range.lastColumn - 1)

        /** [e] with [sheet] filled in when it names none. zh-CN: 未指明工作表时补上 [sheet] 的 [e]. */
        fun located(e: XlsxFailure, sheet: String): XlsxFailure = if (e.sheet == null) e.at(sheet, e.ref) else e

    }

}
