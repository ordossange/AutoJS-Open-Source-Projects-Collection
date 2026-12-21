package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.JsonValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Layout options sent as JSON documents (host contract "JSON Documents"): `columnWidths` (`{"A": 12, "B": "auto"}`),
 * `freeze` (`{"rows": 1, "cols": 0}`), `rowHeights` (`{"1": 24}`) and `merges` (`["A1:C1"]`), as the writer `addSheet`
 * and the layout keys of `writeRows` send them (roadmap P2.3, appendix D Q22 (b)).
 * zh-CN: 以 JSON 文档发送的版式选项 (宿主契约 "JSON Documents"): `columnWidths` (`{"A": 12, "B": "auto"}`), `freeze`
 * (`{"rows": 1, "cols": 0}`), `rowHeights` (`{"1": 24}`) 与 `merges` (`["A1:C1"]`), 即写入器 `addSheet` 与 `writeRows` 的版式键发送的形式
 * (路线图 P2.3, 附录 D Q22 (b)).
 */
object LayoutValues {

    const val AUTO = "auto"

    /**
     * The key of [columnWidths] for `*` (`XlsxContract.WRITTEN_COLUMNS`): every column of the block `writeRows` wrote.
     * zh-CN: [columnWidths] 中表示 `*` (`XlsxContract.WRITTEN_COLUMNS`) 的键: `writeRows` 写入区块的每一列.
     */
    const val WRITTEN = 0

    /**
     * `columnWidths` by 1-based column: a width in characters (0 to 255), or null for `"auto"`. A key is column
     * letters or a 1-based column number; with [written] the only key may also be `*`, answered as [WRITTEN].
     * zh-CN: 按 1 基列号的 `columnWidths`: 以字符数计的宽度 (0 到 255), `"auto"` 为 null. 键为列字母或 1 基列号; [written] 为 true 时
     * 唯一的键也可以是 `*`, 以 [WRITTEN] 返回.
     */
    fun columnWidths(json: String, limits: SheetLimits, label: String, written: Boolean = false): LinkedHashMap<Int, Double?> {
        val widths = LinkedHashMap<Int, Double?>()
        val map = JsonValues.map(json, label)
        for ((key, value) in map) {
            val column = if (written && key == XlsxContract.WRITTEN_COLUMNS) {
                if (map.size > 1) throw XlsxFailure.invalid("'$label' key '${XlsxContract.WRITTEN_COLUMNS}' stands for every written column and takes no other key")
                WRITTEN
            } else {
                column(key, limits, label)
            }
            widths[column] = when {
                value == AUTO -> null
                value is Double && value >= 0.0 && value <= ColumnAutoWidth.MAX_WIDTH -> value
                else -> throw XlsxFailure.invalid("'$label.$key' must be 0 to ${ColumnAutoWidth.MAX_WIDTH.toInt()} characters or '$AUTO', got $value")
            }
        }
        return widths
    }

    /**
     * `freeze` as rows and columns; each is a whole number inside the sheet (0 to the last row or column less one).
     * zh-CN: `freeze` 的行数与列数; 均为工作表范围内的整数 (0 到最后一行或一列减一).
     */
    fun freeze(json: String, limits: SheetLimits, label: String): Pair<Int, Int> {
        val map = JsonValues.map(json, label)
        val unknown = map.keys - setOf(ROWS, COLS)
        if (unknown.isNotEmpty()) throw XlsxFailure.invalid("'$label' takes $ROWS and $COLS; ${unknown.joinToString { "'$it'" }} are unknown")
        return count(map[ROWS], limits.maxRows, "$label.$ROWS") to count(map[COLS], limits.maxColumns, "$label.$COLS")
    }

    /**
     * `rowHeights` by 1-based sheet row: a height in points, 0 to 409.
     * zh-CN: 按 1 基工作表行号的 `rowHeights`: 以磅计的高度, 0 到 409.
     */
    fun rowHeights(json: String, limits: SheetLimits, label: String): LinkedHashMap<Int, Double> {
        val heights = LinkedHashMap<Int, Double>()
        for ((key, value) in JsonValues.map(json, label)) {
            val row = key.trim().toIntOrNull() ?: throw XlsxFailure.invalid("'$label' key \"$key\" is not a row number")
            if (row < 1) throw XlsxFailure.rangeInvalid("'$label' row $row: rows count from 1")
            if (row > limits.maxRows) throw XlsxFailure.rangeInvalid("'$label' row $row is beyond the last row ${limits.maxRows} of the format")
            if (value !is Double || !(value >= 0.0 && value <= SheetProps.MAX_ROW_HEIGHT)) {
                throw XlsxFailure.invalid("'$label.$key' must be 0 to ${SheetProps.MAX_ROW_HEIGHT.toInt()} points, got $value")
            }
            heights[row] = value
        }
        return heights
    }

    /** `merges`: an array of A1 ranges. zh-CN: `merges`: A1 范围的数组. */
    fun merges(json: String, limits: SheetLimits, label: String): List<CellRange> =
        JsonValues.list(json, label).mapIndexed { index, value ->
            val text = value as? String ?: throw XlsxFailure.invalid("'$label[$index]' must be an A1 range string, got $value")
            try {
                Ranges.parse(text, limits)
            } catch (e: XlsxFailure) {
                throw e.at(null, text)
            }
        }

    /** A column key: letters or a 1-based column number. zh-CN: 列键: 列字母或 1 基列号. */
    fun column(key: String, limits: SheetLimits, label: String): Int {
        val text = key.trim()
        text.toIntOrNull()?.let { number ->
            if (number < 1 || number > limits.maxColumns) throw XlsxFailure.invalid("'$label' column $number is outside 1..${limits.maxColumns}")
            return number
        }
        return try {
            Ranges.columnIndex(text.uppercase(), limits)
        } catch (e: XlsxFailure) {
            throw XlsxFailure.invalid("'$label' key \"$key\" is not a column: ${e.detail ?: e.code}")
        }
    }

    private fun count(value: Any?, limit: Int, label: String): Int {
        if (value == null) return 0
        if (value !is Double || value != Math.floor(value) || value < 0 || value >= limit) {
            throw XlsxFailure.invalid("'$label' must be a whole number from 0 to ${limit - 1}, got $value")
        }
        return value.toInt()
    }

    private const val ROWS = "rows"

    private const val COLS = "cols"

}
