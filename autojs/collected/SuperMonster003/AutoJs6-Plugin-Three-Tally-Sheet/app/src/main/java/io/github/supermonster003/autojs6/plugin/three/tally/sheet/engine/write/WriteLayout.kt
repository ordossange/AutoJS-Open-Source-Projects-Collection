package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.LayoutValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The layout keys of `writeRows` (`XlsxContract.WRITE_LAYOUT_KEYS`, host contract "Layout on writeRows", roadmap D64,
 * appendix D Q22 (b)), which the host sends only with the last chunk of a sheet's write, together with `from` (the first
 * row of the whole write) and `hasHeader` (row `from` is a header row). They are parsed before the chunk is written and
 * applied after it to the written block: rows `from` to the last row written, columns 1 to the last used column of the
 * sheet.
 *
 * zh-CN: `writeRows` 的版式键 (`XlsxContract.WRITE_LAYOUT_KEYS`, 宿主契约 "Layout on writeRows", 路线图 D64, 附录 D Q22 (b)). 宿主只在一个工作表的
 * 写入的最后一块上发送它们, 同时带 `from` (整次写入的首行) 与 `hasHeader` (第 `from` 行是表头行). 在写入该块之前解析, 写入之后应用到写入区块:
 * 第 `from` 行到最后写入的行, 第 1 列到该工作表最后使用的列.
 */
class WriteLayout private constructor(
    private val header: StyleSpec?,
    private val body: StyleSpec?,
    /** `styles.columns` by 1-based column. zh-CN: 按 1 基列号的 `styles.columns`. */
    private val columns: Map<Int, StyleSpec>,
    /** Widths by 1-based column, null for `"auto"`, [LayoutValues.WRITTEN] for `*`. zh-CN: 按 1 基列号的宽度, `"auto"` 为 null, `*` 为 [LayoutValues.WRITTEN]. */
    private val widths: Map<Int, Double?>,
    private val heights: Map<Int, Double>,
    private val merges: List<CellRange>,
    private val freeze: Pair<Int, Int>?,
    /** An A1 `autoFilter`. zh-CN: A1 形式的 `autoFilter`. */
    private val filter: CellRange?,
    /** `autoFilter` is `*`, the block. zh-CN: `autoFilter` 为 `*`, 即写入区块. */
    private val filterBlock: Boolean,
    private val from: Int?,
    private val hasHeader: Boolean,
) {

    private val hasSheetProps: Boolean
        get() = widths.isNotEmpty() || heights.isNotEmpty() || merges.isNotEmpty() || freeze != null || filter != null || filterBlock

    /**
     * Applies the layout to [meta] after a chunk written from [start] to [lastRow] ([start] less one when the chunk held
     * no row), in the order of the contract: `styles.body` (the block without its header row), each `styles.columns`
     * entry (its column over the block's rows, the header row included), `styles.header` (only with `hasHeader`),
     * `columnWidths`, `rowHeights`, `merges`, `freeze`, `autoFilter`. Styles are overlaid on the existing cell styles like
     * `setStyles` with `range`, without its cell ceiling; the rest acts like the `setSheetProps` of the same names. An
     * empty block (no row from `from` on) skips the styles, the `*` widths and the `*` filter.
     * zh-CN: 在从 [start] 写到 [lastRow] 的块 (块中没有行时 [lastRow] 为 [start] 减一) 之后, 按契约顺序把版式应用到 [meta]: `styles.body` (区块中
     * 表头行以外的行), `styles.columns` 的每项 (区块各行中的该列, 含表头行), `styles.header` (仅在 `hasHeader` 时), `columnWidths`, `rowHeights`,
     * `merges`, `freeze`, `autoFilter`. 样式像带 `range` 的 `setStyles` 一样叠加到单元格现有样式之上, 但不受其单元格数上限约束; 其余与同名的
     * `setSheetProps` 相同. 空区块 (从 `from` 起没有行) 跳过样式, `*` 列宽与 `*` 筛选.
     */
    fun apply(editor: BookEditor, meta: SheetMeta, start: Int, lastRow: Int, op: Op? = null) {
        val first = from ?: start
        val rows = lastRow >= first
        val lastColumn = editor.view.measure(editor.view.sheets[meta.index - 1], op).used?.lastColumn ?: 0
        val block = if (rows && lastColumn > 0) CellRange(first, 1, lastRow, lastColumn) else null
        try {
            if (rows) {
                val bodyFirst = if (hasHeader) first + 1 else first
                if (body != null && block != null && bodyFirst <= lastRow) {
                    editor.overlay(meta, CellRange(bodyFirst, 1, lastRow, lastColumn), CellWriter.Choice(body, null), op, bounded = false)
                }
                for ((column, spec) in columns) {
                    editor.overlay(meta, CellRange(first, column, lastRow, column), CellWriter.Choice(spec, null), op, bounded = false)
                }
                if (header != null && hasHeader && block != null) {
                    editor.overlay(meta, CellRange(first, 1, first, lastColumn), CellWriter.Choice(header, null), op, bounded = false)
                }
            }
            if (!hasSheetProps) return
            editor.materialize(op)
            val sheet = editor.sheet(meta)
            val props = SheetProps(editor)
            try {
                for ((column, width) in widths) {
                    val targets = when {
                        column != LayoutValues.WRITTEN -> column..column
                        block != null -> 1..lastColumn
                        else -> IntRange.EMPTY
                    }
                    for (target in targets) {
                        op?.checkCancelled()
                        if (width == null) props.autoWidth(sheet, target - 1) else props.columnWidth(sheet, target - 1, width)
                    }
                }
                for ((row, height) in heights) props.rowHeight(sheet, row, height)
                for (range in merges) props.merge(sheet, range)
                freeze?.let { (frozenRows, frozenColumns) -> props.freeze(sheet, frozenRows, frozenColumns) }
                val filtered = filter ?: block?.takeIf { filterBlock }
                if (filtered != null) sheet.setAutoFilter(SheetProps.address(filtered))
            } finally {
                editor.edited()
            }
        } catch (e: XlsxFailure) {
            throw SheetProps.located(e, meta.name)
        }
    }

    companion object {

        private const val HEADER = "header"

        private const val BODY = "body"

        private const val COLUMNS = "columns"

        private val STYLE_PARTS = setOf(HEADER, BODY, COLUMNS)

        /**
         * The layout keys of [options] for a sheet named [sheet], or null when it has none; malformed keys fail here,
         * before any row is written.
         * zh-CN: [options] 中名为 [sheet] 的工作表的版式键, 没有时为 null; 格式错误的键在这里失败, 早于写入任何行.
         */
        fun of(options: XlsxOptions, limits: SheetLimits, sheet: String): WriteLayout? {
            if (XlsxContract.WRITE_LAYOUT_KEYS.none { options.has(it) }) return null
            return try {
                parse(options, limits)
            } catch (e: XlsxFailure) {
                throw SheetProps.located(e, sheet)
            }
        }

        private fun parse(options: XlsxOptions, limits: SheetLimits): WriteLayout {
            var header: StyleSpec? = null
            var body: StyleSpec? = null
            val columns = LinkedHashMap<Int, StyleSpec>()
            options.string(XlsxContract.KEY_STYLES)?.let { text ->
                val label = XlsxContract.KEY_STYLES
                val map = JsonValues.map(text, label)
                val unknown = map.keys - STYLE_PARTS
                if (unknown.isNotEmpty()) throw XlsxFailure.invalid("'$label' takes $HEADER, $BODY and $COLUMNS; ${unknown.joinToString { "'$it'" }} are unknown")
                header = map[HEADER]?.let { StyleSpec.parse(it, "$label.$HEADER") }
                body = map[BODY]?.let { StyleSpec.parse(it, "$label.$BODY") }
                map[COLUMNS]?.let { value ->
                    val specs = value as? Map<*, *> ?: throw XlsxFailure.invalid("'$label.$COLUMNS' must be an object keyed by column letters")
                    for ((key, spec) in specs) {
                        columns[LayoutValues.column(key.toString(), limits, "$label.$COLUMNS")] = StyleSpec.parse(spec, "$label.$COLUMNS.$key")
                    }
                }
            }
            val widths = options.string(XlsxContract.KEY_COLUMN_WIDTHS)?.let { LayoutValues.columnWidths(it, limits, XlsxContract.KEY_COLUMN_WIDTHS, written = true) }
            val heights = options.string(XlsxContract.KEY_ROW_HEIGHTS)?.let { LayoutValues.rowHeights(it, limits, XlsxContract.KEY_ROW_HEIGHTS) }
            val merges = options.string(XlsxContract.KEY_MERGES)?.let { LayoutValues.merges(it, limits, XlsxContract.KEY_MERGES) }
            val freeze = options.string(XlsxContract.KEY_FREEZE)?.let { LayoutValues.freeze(it, limits, XlsxContract.KEY_FREEZE) }
            val filterText = options.string(XlsxContract.KEY_AUTO_FILTER)
            val filterBlock = filterText == XlsxContract.AUTO_FILTER_USED_RANGE
            val filter = filterText?.takeUnless { filterBlock }?.let { text ->
                try {
                    Ranges.parse(text, limits)
                } catch (e: XlsxFailure) {
                    throw e.at(null, text)
                }
            }
            return WriteLayout(
                header = header,
                body = body,
                columns = columns,
                widths = widths.orEmpty(),
                heights = heights.orEmpty(),
                merges = merges.orEmpty(),
                freeze = freeze,
                filter = filter,
                filterBlock = filterBlock,
                from = options.row(XlsxContract.KEY_FROM, limits),
                hasHeader = options.boolean(XlsxContract.KEY_HAS_HEADER, false),
            )
        }

    }

}
