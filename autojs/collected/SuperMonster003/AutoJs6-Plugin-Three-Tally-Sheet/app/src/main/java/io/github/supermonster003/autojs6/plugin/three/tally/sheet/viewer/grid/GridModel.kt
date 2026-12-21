package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleEvaluator

/** Horizontal alignment of a cell (Excel's kinds). zh-CN: 单元格的水平对齐 (Excel 的种类). */
internal object HAlign {
    const val GENERAL = 0
    const val LEFT = 1
    const val CENTER = 2
    const val RIGHT = 3
    const val FILL = 4
    const val JUSTIFY = 5
}

/** Vertical alignment of a cell. zh-CN: 单元格的垂直对齐. */
internal object VAlign {
    const val TOP = 0
    const val CENTER = 1
    const val BOTTOM = 2
}

/** The value kind that decides the general alignment. zh-CN: 决定常规对齐的值类别. */
internal object CellKind {
    const val BLANK = 0
    const val TEXT = 1
    const val NUMBER = 2
    const val BOOLEAN = 3
    const val ERROR = 4
}

/**
 * One border line of a cell: [width] in dp, [color] as ARGB and [dash] (0 solid, 1 dashed, 2 dotted, 3 double).
 * zh-CN: 单元格的一条边框线: [width] 为 dp, [color] 为 ARGB, [dash] (0 实线, 1 虚线, 2 点线, 3 双线).
 */
internal class BorderLine(@JvmField val width: Float, @JvmField val color: Int, @JvmField val dash: Int)

/**
 * How a cell is drawn, resolved from its cell style (and from the differential style of a conditional format) on the
 * document thread; [points] is the font size in points, colors are ARGB with null for the default.
 * zh-CN: 单元格的绘制方式, 在文档线程上由单元格样式 (以及条件格式的差异样式) 解析而来; [points] 为字号 (磅), 颜色为 ARGB, null 表示默认.
 */
internal class CellPaint(
    @JvmField val font: String? = null,
    @JvmField val points: Float = DEFAULT_POINTS,
    @JvmField val bold: Boolean = false,
    @JvmField val italic: Boolean = false,
    @JvmField val underline: Boolean = false,
    @JvmField val strike: Boolean = false,
    @JvmField val color: Int? = null,
    @JvmField val fill: Int? = null,
    @JvmField val align: Int = HAlign.GENERAL,
    @JvmField val vAlign: Int = VAlign.BOTTOM,
    @JvmField val wrap: Boolean = false,
    @JvmField val indent: Int = 0,
    @JvmField val top: BorderLine? = null,
    @JvmField val bottom: BorderLine? = null,
    @JvmField val left: BorderLine? = null,
    @JvmField val right: BorderLine? = null,
) {

    val hasBorder: Boolean get() = top != null || bottom != null || left != null || right != null

    fun copy(
        bold: Boolean = this.bold,
        italic: Boolean = this.italic,
        color: Int? = this.color,
        fill: Int? = this.fill,
        align: Int = this.align,
        top: BorderLine? = this.top,
        bottom: BorderLine? = this.bottom,
        left: BorderLine? = this.left,
        right: BorderLine? = this.right,
    ) = CellPaint(font, points, bold, italic, underline, strike, color, fill, align, vAlign, wrap, indent, top, bottom, left, right)

    companion object {

        const val DEFAULT_POINTS = 11f

        val DEFAULT = CellPaint()

    }

}

/**
 * One cell as the grid draws it: the displayed [text], the plain [value] (for sorting, copying and `select` events), the
 * [paint], the [formula], the hyperlink [link] (an address, or `#Sheet!A1` for a place in the workbook), the [comment]
 * and the data [bar] / [icon] of conditional formats; [showText] is false when a bar or icon hides the value.
 * zh-CN: 网格绘制的单元格: 显示文本 [text], 普通值 [value] (用于排序, 复制与 `select` 事件), [paint], 公式 [formula], 超链接 [link]
 * (地址, 或指向工作簿内位置的 `#Sheet!A1`), 批注 [comment], 条件格式的数据条 [bar] / 图标 [icon]; 数据条或图标隐藏数值时 [showText] 为 false.
 */
internal class GridCell(
    @JvmField val column: Int,
    @JvmField val text: String,
    @JvmField val value: Any?,
    @JvmField val kind: Int,
    @JvmField val paint: CellPaint? = null,
    @JvmField val formula: String? = null,
    @JvmField val link: String? = null,
    @JvmField val comment: String? = null,
    @JvmField val commentAuthor: String? = null,
    @JvmField val bar: RuleEvaluator.Bar? = null,
    @JvmField val icon: RuleEvaluator.Icon? = null,
    @JvmField val showText: Boolean = true,
) {

    val isEmpty: Boolean get() = text.isEmpty() && paint?.fill == null && paint?.hasBorder != true && bar == null && icon == null && comment == null

}

/** One row of cells sorted by column (sparse). zh-CN: 按列排序的一行单元格 (稀疏). */
internal class GridRow(@JvmField val row: Int, @JvmField val cells: Array<GridCell>) {

    fun cell(column: Int): GridCell? {
        var low = 0
        var high = cells.size - 1
        while (low <= high) {
            val mid = (low + high) ushr 1
            val c = cells[mid].column
            when {
                c < column -> low = mid + 1
                c > column -> high = mid - 1
                else -> return cells[mid]
            }
        }
        return null
    }

    /** The text of the row as tab separated values up to [columns]. zh-CN: 该行到 [columns] 列为止的制表符分隔文本. */
    fun tabText(columns: Int): String {
        val last = minOf(columns, cells.lastOrNull()?.column ?: 0)
        return (1..last).joinToString("\t") { cell(it)?.text.orEmpty() }
    }

    companion object {

        private val NONE = emptyArray<GridCell>()

        fun empty(row: Int) = GridRow(row, NONE)

    }

}

/**
 * Sizes of the rows or columns of a sheet in pixels, 1-based: [start] of index n is the offset of its leading edge,
 * `start(count + 1)` is [total]. Offsets are doubles: a million rows at 60 pixels pass the 24 bits a float holds exactly.
 * zh-CN: 工作表各行或各列的像素尺寸, 1 基: 索引 n 的 [start] 是其前缘的偏移, `start(count + 1)` 等于 [total]. 偏移用 double: 一百万行每行 60
 * 像素已超出 float 能精确表示的 24 位.
 */
internal interface Axis {

    val count: Int

    val total: Double

    fun start(index: Int): Double

    fun size(index: Int): Float = (start(index + 1) - start(index)).toFloat()

    /** The index whose span holds [offset], clamped to 1..count. zh-CN: 跨度包含 [offset] 的索引, 限定在 1..count. */
    fun indexAt(offset: Double): Int

}

/** All indices the same [size]. zh-CN: 所有索引同为 [size]. */
internal class UniformAxis(override val count: Int, private val size: Float) : Axis {

    override val total: Double get() = count.toDouble() * size

    override fun start(index: Int): Double = (index.coerceIn(1, count + 1) - 1).toDouble() * size

    override fun indexAt(offset: Double): Int = if (count == 0 || size <= 0f) 1 else ((offset / size).toLong() + 1).coerceIn(1, count.toLong()).toInt()

}

/** Variable sizes through prefix sums; hidden indices have size 0. zh-CN: 通过前缀和支持不同尺寸; 隐藏的索引尺寸为 0. */
internal class PrefixAxis(sizes: FloatArray) : Axis {

    private val prefix = DoubleArray(sizes.size + 1).also { prefix ->
        for (i in sizes.indices) prefix[i + 1] = prefix[i] + sizes[i]
    }

    override val count: Int = sizes.size

    override val total: Double get() = prefix[count]

    override fun start(index: Int): Double = prefix[index.coerceIn(1, count + 1) - 1]

    override fun indexAt(offset: Double): Int {
        if (count == 0) return 1
        // The last index whose start is <= offset, skipping zero sized ones. zh-CN: 起点 <= offset 的最后一个索引, 跳过尺寸为 0 的索引.
        var low = 0
        var high = count - 1
        while (low < high) {
            val mid = (low + high + 1) ushr 1
            if (prefix[mid] <= offset) low = mid else high = mid - 1
        }
        while (low < count - 1 && prefix[low + 1] - prefix[low] <= 0.0 && prefix[low + 1] <= offset) low++
        return low + 1
    }

}
