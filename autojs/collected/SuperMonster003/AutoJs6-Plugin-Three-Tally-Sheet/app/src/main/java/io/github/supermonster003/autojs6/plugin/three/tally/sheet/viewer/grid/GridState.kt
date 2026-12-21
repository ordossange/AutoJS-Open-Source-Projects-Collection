package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import android.graphics.Paint
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.SheetFrame
import kotlin.math.max
import kotlin.math.min

/** What a touch on the grid hit. zh-CN: 网格上的一次触摸命中的对象. */
internal sealed interface GridHit {

    /** A display cell (the top left cell of a merge). zh-CN: 显示单元格 (合并区域的左上单元格). */
    data class Cell(val row: Int, val column: Int) : GridHit

    data class ColumnHeader(val column: Int) : GridHit

    data class RowHeader(val row: Int) : GridHit

}

/** The edge after a column or row in the header bars, which a drag resizes (roadmap P3.3). zh-CN: 标题栏中某列或某行之后的边线, 拖动它可调整尺寸 (路线图 P3.3). */
internal sealed interface GridEdge {

    data class Column(val column: Int) : GridEdge

    data class Row(val row: Int) : GridEdge

}

/** The line a resize in progress shows at screen [position] (x for a column, y for a row). zh-CN: 调整尺寸期间在屏幕 [position] 处显示的参考线 (列为 x, 行为 y). */
internal class GridGuide(val edge: GridEdge, val position: Float)

/**
 * Where the parts of the grid lie for one frame and one viewport, in pixels: the column header bar, the row number
 * column, the frozen panes and the scrolled body. Frozen panes wider or taller than [MAX_FROZEN] of the body are not
 * frozen on this screen, so a phone can still scroll a sheet frozen at column K.
 * zh-CN: 某一帧与某一视口下网格各部分的位置 (像素): 列标题栏, 行号列, 冻结窗格与滚动主体. 冻结窗格的宽或高超过主体的 [MAX_FROZEN] 时在本屏幕上
 * 不冻结, 这样手机仍能滚动冻结到 K 列的工作表.
 */
internal class GridGeometry(val frame: SheetFrame, val width: Int, val height: Int, val header: Float, val rowHeader: Float) {

    val bodyWidth: Float = (width - rowHeader).coerceAtLeast(0f)

    val bodyHeight: Float = (height - header).coerceAtLeast(0f)

    val freezeColumns: Int

    val freezeRows: Int

    val frozenWidth: Float

    val frozenHeight: Float

    init {
        val columns = min(frame.freezeColumns, frame.columns)
        val columnsWidth = frame.columnAxis.start(columns + 1).toFloat()
        if (columns > 0 && columnsWidth <= bodyWidth * MAX_FROZEN) {
            freezeColumns = columns
            frozenWidth = columnsWidth
        } else {
            freezeColumns = 0
            frozenWidth = 0f
        }
        val rows = min(frame.freezeRows, frame.rows)
        val rowsHeight = frame.rowAxis.start(rows + 1).toFloat()
        if (rows > 0 && rowsHeight <= bodyHeight * MAX_FROZEN) {
            freezeRows = rows
            frozenHeight = rowsHeight
        } else {
            freezeRows = 0
            frozenHeight = 0f
        }
    }

    val maxScrollX: Double = max(0.0, frame.columnAxis.total - bodyWidth)

    val maxScrollY: Double = max(0.0, frame.rowAxis.total - bodyHeight)

    /** Screen x of the left edge of [column]. zh-CN: [column] 左边缘的屏幕 x. */
    fun columnX(column: Int, scrollX: Double): Float =
        (rowHeader + frame.columnAxis.start(column) - if (column > freezeColumns) scrollX else 0.0).toFloat()

    /** Screen y of the top edge of display [row]. zh-CN: 显示行 [row] 上边缘的屏幕 y. */
    fun rowY(row: Int, scrollY: Double): Float =
        (header + frame.rowAxis.start(row) - if (row > freezeRows) scrollY else 0.0).toFloat()

    /** The column under screen [x], or null outside the columns. zh-CN: 屏幕 [x] 处的列, 不在任何列上时为 null. */
    fun columnAt(x: Float, scrollX: Double): Int? {
        val offset = x - rowHeader
        if (offset < 0f || frame.columns == 0) return null
        val content = if (offset < frozenWidth) offset.toDouble() else offset + scrollX
        if (content >= frame.columnAxis.total) return null
        return frame.columnAxis.indexAt(content)
    }

    /** The display row under screen [y], or null outside the rows. zh-CN: 屏幕 [y] 处的显示行, 不在任何行上时为 null. */
    fun rowAt(y: Float, scrollY: Double): Int? {
        val offset = y - header
        if (offset < 0f || frame.rows == 0) return null
        val content = if (offset < frozenHeight) offset.toDouble() else offset + scrollY
        if (content >= frame.rowAxis.total) return null
        return frame.rowAxis.indexAt(content)
    }

    companion object {

        const val MAX_FROZEN = 0.6f

    }

}

/**
 * Scroll position, selection and viewport of the grid. Scrolling is in pixels against the whole axes; the frozen panes
 * stay put while the body moves.
 * zh-CN: 网格的滚动位置, 选择与视口. 滚动以像素计, 相对于整个轴; 主体移动时冻结窗格保持不动.
 */
@Stable
internal class GridState(val density: Float) {

    var scrollX by mutableDoubleStateOf(0.0)
        private set

    var scrollY by mutableDoubleStateOf(0.0)
        private set

    /** The selected display cell. zh-CN: 选中的显示单元格. */
    var selection by mutableStateOf<CellRef?>(null)

    /**
     * The other corner of the selected range while editing (roadmap P3.3); null selects [selection] alone.
     * zh-CN: 编辑时所选区域的另一角 (路线图 P3.3); null 表示只选中 [selection].
     */
    var anchor by mutableStateOf<CellRef?>(null)

    /** The guide of a resize in progress. zh-CN: 正在进行的尺寸调整的参考线. */
    var guide by mutableStateOf<GridGuide?>(null)

    /**
     * The [SheetFloat.index][io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat.index]
     * of the selected picture or chart (roadmap P8.4), or null.
     * zh-CN: 选中的图片或图表的 [SheetFloat.index][io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat.index]
     * (路线图 P8.4), 未选中时为 null.
     */
    var selectedFloat by mutableStateOf<Int?>(null)

    var width by mutableIntStateOf(0)
        private set

    var height by mutableIntStateOf(0)
        private set

    /** The frame the grid shows now; set on every composition. zh-CN: 网格当前显示的帧; 每次组合时设置. */
    var frame: SheetFrame? = null
        set(value) {
            field = value
            clamp()
        }

    val header: Float = HEADER_HEIGHT * density

    private val digits = Paint(Paint.ANTI_ALIAS_FLAG).apply { textSize = HEADER_TEXT_SIZE * density }

    private var cached: GridGeometry? = null

    fun resize(width: Int, height: Int) {
        if (this.width == width && this.height == height) return
        this.width = width
        this.height = height
        clamp()
    }

    /** Width of the row number column for [rows] rows. zh-CN: [rows] 行时行号列的宽度. */
    fun rowHeaderWidth(rows: Int): Float {
        val text = max(rows, 1).toString().replace(Regex("[0-9]"), "8")
        return max(MIN_ROW_HEADER * density, digits.measureText(text) + ROW_HEADER_PADDING * density)
    }

    fun geometry(): GridGeometry? {
        val frame = frame ?: return null
        val rowHeader = rowHeaderWidth(frame.rows)
        cached?.let { if (it.frame === frame && it.width == width && it.height == height && it.rowHeader == rowHeader) return it }
        return GridGeometry(frame, width, height, header, rowHeader).also { cached = it }
    }

    /** Scrolls by [dx], [dy] pixels; true when the position changed. zh-CN: 滚动 [dx], [dy] 像素; 位置改变时返回 true. */
    fun scrollBy(dx: Double, dy: Double): Boolean {
        val g = geometry() ?: return false
        val x = (scrollX + dx).coerceIn(0.0, g.maxScrollX)
        val y = (scrollY + dy).coerceIn(0.0, g.maxScrollY)
        val changed = x != scrollX || y != scrollY
        scrollX = x
        scrollY = y
        return changed
    }

    fun scrollTo(x: Double, y: Double) {
        val g = geometry() ?: return
        scrollX = x.coerceIn(0.0, g.maxScrollX)
        scrollY = y.coerceIn(0.0, g.maxScrollY)
    }

    fun reset() {
        scrollX = 0.0
        scrollY = 0.0
        selection = null
        anchor = null
        guide = null
        selectedFloat = null
    }

    /**
     * The selected display range, from [anchor] to [selection] (a merge at either corner widens it), or null without a
     * selection.
     * zh-CN: 所选的显示区域, 从 [anchor] 到 [selection] (任一角上的合并区域会扩大它), 没有选择时为 null.
     */
    fun range(): CellRange? {
        val selected = selection ?: return null
        val other = anchor ?: selected
        var firstRow = min(selected.row, other.row)
        var lastRow = max(selected.row, other.row)
        var firstColumn = min(selected.column, other.column)
        var lastColumn = max(selected.column, other.column)
        frame?.let { frame ->
            for (corner in listOf(selected, other)) {
                val merge = frame.mergeAt(corner.row, corner.column) ?: continue
                firstRow = min(firstRow, merge.firstRow)
                lastRow = max(lastRow, merge.lastRow)
                firstColumn = min(firstColumn, merge.firstColumn)
                lastColumn = max(lastColumn, merge.lastColumn)
            }
        }
        return CellRange(firstRow, firstColumn, lastRow, lastColumn)
    }

    /** Selects display [row], [column] alone. zh-CN: 只选中显示单元格 [row], [column]. */
    fun select(row: Int, column: Int) {
        anchor = null
        selection = CellRef(row, column)
    }

    /** The display rows on screen (frozen rows first). zh-CN: 屏幕上的显示行 (冻结行在前). */
    fun visibleRows(): IntArray {
        val g = geometry() ?: return IntArray(0)
        val frame = g.frame
        if (frame.rows == 0) return IntArray(0)
        val from = max(g.freezeRows + 1, frame.rowAxis.indexAt(g.frozenHeight + scrollY))
        val to = min(frame.rows, frame.rowAxis.indexAt(g.bodyHeight + scrollY))
        return ((1..g.freezeRows) + (from..to)).toIntArray()
    }

    /**
     * The column or row edge near screen [x], [y] in the header bars, or null. A touch within [EDGE_TOUCH] dp of the
     * edge after a column (or row) takes that edge.
     * zh-CN: 标题栏中靠近屏幕 [x], [y] 的列或行边线, 或 null. 触点离某列 (或行) 之后的边线不超过 [EDGE_TOUCH] dp 时命中该边线.
     */
    fun edge(x: Float, y: Float): GridEdge? {
        val g = geometry() ?: return null
        val frame = g.frame
        val touch = EDGE_TOUCH * density
        if (y < g.header && x >= g.rowHeader) {
            val near = g.columnAt(x, scrollX) ?: frame.columns.takeIf { it > 0 && x > g.columnX(it, scrollX) } ?: return null
            for (c in intArrayOf(near, near - 1)) {
                if (c < 1) continue
                val right = g.columnX(c, scrollX) + frame.columnAxis.size(c)
                if (kotlin.math.abs(right - x) <= touch) return GridEdge.Column(c)
            }
            return null
        }
        if (x < g.rowHeader && y >= g.header) {
            val near = g.rowAt(y, scrollY) ?: frame.rows.takeIf { it > 0 && y > g.rowY(it, scrollY) } ?: return null
            for (r in intArrayOf(near, near - 1)) {
                if (r < 1) continue
                val bottom = g.rowY(r, scrollY) + frame.rowAxis.size(r)
                if (kotlin.math.abs(bottom - y) <= touch) return GridEdge.Row(r)
            }
        }
        return null
    }

    /** The size of [edge]'s column or row in pixels. zh-CN: [edge] 所属列或行的像素尺寸. */
    fun sizeOf(edge: GridEdge): Float {
        val frame = geometry()?.frame ?: return 0f
        return when (edge) {
            is GridEdge.Column -> frame.columnAxis.size(edge.column)
            is GridEdge.Row -> frame.rowAxis.size(edge.row)
        }
    }

    /** Shows the guide of [edge] resized to [size] pixels. zh-CN: 显示 [edge] 调整为 [size] 像素时的参考线. */
    fun showGuide(edge: GridEdge, size: Float) {
        val g = geometry() ?: return
        guide = GridGuide(edge, when (edge) {
            is GridEdge.Column -> g.columnX(edge.column, scrollX) + size
            is GridEdge.Row -> g.rowY(edge.row, scrollY) + size
        })
    }

    /** Scrolls the least so display cell [row], [column] is in view. zh-CN: 以最小的滚动量使显示单元格 [row], [column] 可见. */
    fun reveal(row: Int, column: Int) {
        val g = geometry() ?: return
        val frame = g.frame
        var x = scrollX
        var y = scrollY
        if (column > g.freezeColumns && column <= frame.columns) {
            val left = frame.columnAxis.start(column) - g.frozenWidth
            val right = frame.columnAxis.start(column + 1) - g.bodyWidth
            if (left < x) x = left else if (right > x) x = min(left, right)
        }
        if (row > g.freezeRows && row <= frame.rows) {
            val top = frame.rowAxis.start(row) - g.frozenHeight
            val bottom = frame.rowAxis.start(row + 1) - g.bodyHeight
            if (top < y) y = top else if (bottom > y) y = min(top, bottom)
        }
        scrollTo(x, y)
    }

    fun hit(x: Float, y: Float): GridHit? {
        val g = geometry() ?: return null
        if (y < g.header) {
            if (x < g.rowHeader) return null
            return g.columnAt(x, scrollX)?.let { GridHit.ColumnHeader(it) }
        }
        val row = g.rowAt(y, scrollY) ?: return null
        if (x < g.rowHeader) return GridHit.RowHeader(row)
        val column = g.columnAt(x, scrollX) ?: return null
        val merge = g.frame.mergeAt(row, column)
        return if (merge != null) GridHit.Cell(merge.firstRow, merge.firstColumn) else GridHit.Cell(row, column)
    }

    /**
     * The topmost picture or chart under screen [x], [y] (roadmap P8.4), or null; the headers cover floats. A float
     * crossing a freeze line is hit in both panes, as it is drawn.
     * zh-CN: 屏幕 [x], [y] 处最上层的图片或图表 (路线图 P8.4), 没有时为 null; 标题栏遮住浮动对象. 跨越冻结线的浮动对象在两个窗格中都能点中,
     * 与绘制一致.
     */
    fun floatAt(x: Float, y: Float): PlacedFloat? {
        val g = geometry() ?: return null
        val floats = g.frame.floats
        if (floats.isEmpty() || x < g.rowHeader || y < g.header) return null
        val offsetX = x - g.rowHeader
        val offsetY = y - g.header
        val contentX = if (offsetX < g.frozenWidth) offsetX.toDouble() else offsetX + scrollX
        val contentY = if (offsetY < g.frozenHeight) offsetY.toDouble() else offsetY + scrollY
        return floats.lastOrNull { it.contains(contentX, contentY) }
    }

    private fun clamp() {
        val g = geometry() ?: return
        if (scrollX > g.maxScrollX) scrollX = g.maxScrollX
        if (scrollY > g.maxScrollY) scrollY = g.maxScrollY
    }

    companion object {

        const val HEADER_HEIGHT = 24f

        const val HEADER_TEXT_SIZE = 12f

        const val MIN_ROW_HEADER = 36f

        const val ROW_HEADER_PADDING = 12f

        /** How near an edge in the header bars a touch takes it, in dp. zh-CN: 触点距标题栏边线多近 (dp) 时命中该边线. */
        const val EDGE_TOUCH = 10f

    }

}
