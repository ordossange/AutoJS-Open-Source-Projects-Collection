package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import java.math.BigDecimal
import java.math.MathContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * A column of a memory table: the row [key] (a column letter for array rows, a property name for object rows), the
 * header [title], the [width] in dp and the alignment.
 * zh-CN: 内存表的一列: 行键 [key] (数组行为列字母, 对象行为属性名), 表头标题 [title], 宽度 [width] (dp) 与对齐方式.
 */
internal class MemoryColumn(val key: String, val title: String? = null, val width: Float? = null, val align: Int? = null)

/**
 * The rows a script hands to `xlsx.view` (roadmap P3.4): array rows or object rows as `RowJson` decodes them, shown in
 * [columns] order. With `header: true` the first array row becomes the column titles (roadmap D99).
 * zh-CN: 脚本交给 `xlsx.view` 的行 (路线图 P3.4): `RowJson` 解码得到的数组行或对象行, 按 [columns] 的顺序显示. `header: true` 时第一个数组行成为
 * 列标题 (路线图 D99).
 */
internal class MemoryTable private constructor(val columns: List<MemoryColumn>, val rows: List<Any?>) {

    /** The value of [column] (1-based) in [row]. zh-CN: [row] 中第 [column] 列 (1 基) 的值. */
    fun value(row: Any?, column: Int): Any? {
        val spec = columns.getOrNull(column - 1) ?: return null
        return when (row) {
            is Map<*, *> -> row[spec.key]
            is List<*> -> letterIndex(spec.key)?.let { row.getOrNull(it - 1) }
            else -> null
        }
    }

    companion object {

        fun of(rows: List<Any?>, specs: List<MemoryColumn>?, header: Boolean): MemoryTable {
            val objects = rows.firstOrNull { it != null } is Map<*, *>
            if (!specs.isNullOrEmpty()) {
                if (header && !objects && rows.isNotEmpty()) {
                    val titles = rows[0] as? List<*>
                    val titled = specs.map { spec ->
                        if (spec.title != null) spec else MemoryColumn(spec.key, letterIndex(spec.key)?.let { titles?.getOrNull(it - 1)?.let(::text) }, spec.width, spec.align)
                    }
                    return MemoryTable(titled, rows.drop(1))
                }
                return MemoryTable(specs, rows)
            }
            if (objects) {
                val keys = LinkedHashSet<String>()
                for (row in rows) {
                    (row as? Map<*, *>)?.keys?.forEach { key -> if (keys.size < SheetLimits.XLSX.maxColumns) keys += key.toString() }
                }
                return MemoryTable(keys.map { MemoryColumn(it, it) }, rows)
            }
            val width = rows.maxOfOrNull { (it as? List<*>)?.size ?: 0 }?.coerceAtMost(SheetLimits.XLSX.maxColumns) ?: 0
            if (header && rows.isNotEmpty()) {
                val titles = rows[0] as? List<*>
                return MemoryTable((1..width).map { MemoryColumn(Ranges.columnLetters(it), titles?.getOrNull(it - 1)?.let(::text)) }, rows.drop(1))
            }
            return MemoryTable((1..width).map { MemoryColumn(Ranges.columnLetters(it)) }, rows)
        }

        private fun letterIndex(key: String): Int? = runCatching { Ranges.columnIndex(key) }.getOrNull()

        /** The text a memory table shows for [value]. zh-CN: 内存表为 [value] 显示的文本. */
        fun text(value: Any?): String = when (value) {
            null -> ""
            is String -> value
            is Boolean -> if (value) "TRUE" else "FALSE"
            is Double -> number(value)
            is Float -> number(value.toDouble())
            is Number -> value.toString()
            is RowDate -> date(value.epochMillis)
            is Map<*, *> -> value.entries.joinToString(", ", "{", "}") { "${it.key}: ${text(it.value)}" }
            is List<*> -> value.joinToString(", ", "[", "]") { text(it) }
            else -> value.toString()
        }

        fun kind(value: Any?): Int = when (value) {
            null -> CellKind.BLANK
            is Number, is RowDate -> CellKind.NUMBER
            is Boolean -> CellKind.BOOLEAN
            else -> CellKind.TEXT
        }

        private fun number(value: Double): String = when {
            !value.isFinite() -> value.toString()
            value == Math.floor(value) && Math.abs(value) < 1e15 -> value.toLong().toString()
            // 15 significant digits as Excel shows them, so 0.1 + 0.2 reads 0.3. zh-CN: 与 Excel 一样显示 15 位有效数字, 0.1 + 0.2 显示为 0.3.
            else -> BigDecimal(value).round(MathContext(15)).stripTrailingZeros().toPlainString()
        }

        private fun date(millis: Double): String {
            val date = Date(millis.toLong())
            val calendar = Calendar.getInstance().apply { time = date }
            val midnight = calendar.get(Calendar.HOUR_OF_DAY) == 0 && calendar.get(Calendar.MINUTE) == 0 && calendar.get(Calendar.SECOND) == 0
            return SimpleDateFormat(if (midnight) "yyyy-MM-dd" else "yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(date)
        }

    }

}

/** A memory table as a one-sheet source. zh-CN: 作为单工作表来源的内存表. */
internal class MemorySource(val table: MemoryTable, sheetName: String) : ViewerSource {

    override val sheets: List<ViewerSheet> = listOf(ViewerSheet(sheetName, 1, false))

    override val limits: SheetLimits get() = SheetLimits.XLSX

    override val memory: Boolean get() = true

    override fun open(sheet: ViewerSheet): SheetContent = object : SheetContent {

        override val sheet: ViewerSheet = sheet

        override val freezeRows: Int get() = 0

        override val freezeColumns: Int get() = 0

        override val merges: List<CellRange> get() = emptyList()

        override val rowCount: Int get() = table.rows.size

        override val columnCount: Int get() = table.columns.size

        override val styled: Boolean get() = false

        override fun column(column: Int): ColumnSpec? = table.columns.getOrNull(column - 1)?.let { ColumnSpec(it.title ?: it.key, it.width, it.align) }

        override fun row(row: Int): GridRow {
            val source = table.rows.getOrNull(row - 1) ?: return GridRow.empty(row)
            val cells = ArrayList<GridCell>(table.columns.size)
            for (column in 1..table.columns.size) {
                val value = table.value(source, column) ?: continue
                cells += GridCell(column, MemoryTable.text(value), value, MemoryTable.kind(value))
            }
            return GridRow(row, cells.toTypedArray())
        }

    }

    override fun close() = Unit

}
