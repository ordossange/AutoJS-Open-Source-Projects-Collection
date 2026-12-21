package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.CellPoint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatAnchor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat

/**
 * A float with its rectangle in content pixels: x from the left edge of column 1, y from the top edge of row 1, the
 * coordinates [Axis.start] uses. A pane draws it at its own offset, like the cells.
 * zh-CN: 带内容像素矩形的浮动对象: x 自第 1 列左边起, y 自第 1 行上边起, 与 [Axis.start] 的坐标相同. 窗格按自己的偏移绘制它, 与单元格一样.
 */
internal class PlacedFloat(val float: SheetFloat, val left: Float, val top: Float, val right: Float, val bottom: Float) {

    val width: Float get() = right - left

    val height: Float get() = bottom - top

    fun contains(x: Double, y: Double): Boolean = x >= left && x < right && y >= top && y < bottom

    fun intersects(l: Double, t: Double, r: Double, b: Double): Boolean = right > l && left < r && bottom > t && top < b

    override fun toString(): String = "PlacedFloat(${float.index}, $left, $top, $right, $bottom)"

}

/**
 * Turns anchors into content rectangles against the axes of a frame (roadmap D250). Placing again after every frame
 * follows changed column widths and row heights. With sorted rows a float keeps the display row of its top left cell
 * and the height its source rows give.
 * zh-CN: 按帧的轴把锚点换算为内容矩形 (路线图 D250). 每一帧重新放置, 从而跟随列宽与行高的变化. 行排序后浮动对象保持其左上单元格的显示行, 高度
 * 取其源行的高度.
 */
internal object FloatLayout {

    /**
     * Places [floats]; [density] turns dp into pixels, [displayRow] maps a source row to its display row and
     * [sourceRowSize] gives the pixel height of a source row (both only when rows are sorted).
     * zh-CN: 放置 [floats]; [density] 把 dp 换算为像素, [displayRow] 把源行映射到显示行, [sourceRowSize] 给出源行的像素高度 (二者只在行排序时使用).
     */
    fun place(
        floats: List<SheetFloat>, columns: Axis, rows: Axis, density: Float,
        displayRow: ((Int) -> Int)? = null, sourceRowSize: ((Int) -> Float)? = null,
    ): List<PlacedFloat> {
        if (floats.isEmpty()) return emptyList()
        val placer = Placer(columns, rows, density, displayRow, sourceRowSize)
        return floats.map { float ->
            val box = placer.rect(float.anchor)
            PlacedFloat(float, box[0], box[1], maxOf(box[0], box[2]), maxOf(box[1], box[3]))
        }
    }

    private class Placer(
        val columns: Axis, val rows: Axis, val density: Float, val displayRow: ((Int) -> Int)?, val sourceRowSize: ((Int) -> Float)?,
    ) {

        fun rect(anchor: FloatAnchor): FloatArray = when (anchor) {
            is FloatAnchor.TwoCell -> {
                val left = x(anchor.from)
                val top = y(anchor.from)
                floatArrayOf(left, top, x(anchor.to), bottom(anchor.from, anchor.to, top))
            }
            is FloatAnchor.OneCell -> {
                val left = x(anchor.from)
                val top = y(anchor.from)
                floatArrayOf(left, top, left + anchor.width * density, top + anchor.height * density)
            }
            is FloatAnchor.Absolute -> {
                val left = anchor.x * density
                val top = anchor.y * density
                floatArrayOf(left, top, left + anchor.width * density, top + anchor.height * density)
            }
            is FloatAnchor.Child -> {
                val group = rect(anchor.group)
                val width = group[2] - group[0]
                val height = group[3] - group[1]
                floatArrayOf(
                    group[0] + anchor.left * width, group[1] + anchor.top * height,
                    group[0] + anchor.right * width, group[1] + anchor.bottom * height,
                )
            }
        }

        fun x(point: CellPoint): Float = (columns.start(point.column) + point.columnFraction * columns.size(point.column)).toFloat()

        fun y(point: CellPoint): Float {
            val row = displayRow?.invoke(point.row) ?: point.row
            return (rows.start(row) + point.rowFraction * rows.size(row)).toFloat()
        }

        private fun bottom(from: CellPoint, to: CellPoint, top: Float): Float {
            val size = sourceRowSize
            if (displayRow == null || size == null) return y(to)
            // Sorted rows: the source rows give the height. zh-CN: 行已排序: 高度取自源行.
            var height = -from.rowFraction * size(from.row)
            var row = from.row
            while (row < to.row && row - from.row < MAX_SPAN) {
                height += size(row)
                row++
            }
            return top + height + to.rowFraction * size(to.row)
        }

    }

    /** Rows a sorted float may span before its height stops growing. zh-CN: 排序后浮动对象高度计算至多跨越的行数. */
    private const val MAX_SPAN = 100_000

}
