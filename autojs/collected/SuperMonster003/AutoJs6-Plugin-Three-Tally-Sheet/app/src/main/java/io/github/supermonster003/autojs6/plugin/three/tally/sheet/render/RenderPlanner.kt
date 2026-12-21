package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min

/**
 * What the planner needs of a sheet, in dp: the [range], the widths of its [columns] and the heights of its [rows]
 * (index 0 is the first of the range; hidden ones are 0), the [merges] of the sheet, its [freezeRows], whether a
 * [caption] line and [headings] are drawn, and [measure], the width in pixels of a text at a text size in pixels (the
 * row numbers).
 * zh-CN: 规划器需要的工作表信息 (单位 dp): 范围 [range], 其各列宽度 [columns] 与各行高度 [rows] (索引 0 为范围的第一列 / 行; 隐藏的为 0),
 * 工作表的合并区域 [merges], 冻结行数 [freezeRows], 是否画标题行 [caption] 与行列表头 [headings], 以及 [measure]: 文字在某个像素字号下的像素宽度
 * (用于行号).
 */
internal class RenderGeometry(
    val range: CellRange,
    val columns: FloatArray,
    val rows: FloatArray,
    val merges: List<CellRange>,
    val freezeRows: Int,
    val caption: Boolean,
    val headings: Boolean,
    val measure: (text: String, size: Float) -> Float,
)

/**
 * One page of a plan: body rows [first] .. [last] (sheet rows) below [repeat] repeated rows (the first rows of the
 * range; 0 on the first page), [height] pixels high.
 * zh-CN: 计划中的一页: 主体为工作表行 [first] .. [last], 其上方是 [repeat] 个重复行 (范围的前几行; 第一页为 0), 高 [height] 像素.
 */
internal class RenderPage(val index: Int, val first: Int, val last: Int, val repeat: Int, val height: Int, val name: String, val range: String)

/**
 * A plan at [scale]: every page is [width] pixels wide; the table starts at [x0], [y0] below a [caption] line and a
 * column letter bar [header] pixels high, right of a row number column [rowHeader] pixels wide.
 * zh-CN: 按 [scale] 得到的计划: 每页宽 [width] 像素; 表格从 [x0], [y0] 开始, 上方是标题行 [caption] 与高 [header] 像素的列字母栏, 左侧是宽
 * [rowHeader] 像素的行号列.
 */
internal class RenderPlan(
    val scale: Double,
    val width: Int,
    val x0: Int,
    val y0: Int,
    val caption: Int,
    val header: Int,
    val rowHeader: Int,
    val pages: List<RenderPage>,
) {

    /** `renderPlan`: `[{index, name, range, width, height}]`. zh-CN: `renderPlan`: `[{index, name, range, width, height}]`. */
    fun document(): List<Map<String, Any?>> = pages.map {
        linkedMapOf("index" to it.index, "name" to it.name, "range" to it.range, "width" to width, "height" to it.height)
    }

}

/**
 * Lays a render out into pages (roadmap P10.3, D252, D346 - D349): without `pages` one image within the ceilings;
 * with `pages` cuts by rows only, never through a merge, repeats the first rows of the range atop the later pages and
 * keeps each page within the ceilings, `maxRows` and `maxHeight`. A render beyond the ceilings fails with
 * `LIMIT_EXCEEDED` carrying the largest scale that fits ([XlsxFailure.maxScale]) when a smaller scale helps. Pure
 * arithmetic, so the JVM tests check it.
 * zh-CN: 把一次渲染排成若干页 (路线图 P10.3, D252, D346 - D349): 不分页时为上限内的一张图片; 分页时只按行切分, 不切开合并区域, 在后续各页
 * 顶部重复范围的前几行, 每页都在上限, `maxRows` 与 `maxHeight` 之内. 超出上限的渲染以 `LIMIT_EXCEEDED` 失败, 缩小比例有用时带上可容纳的最大
 * 比例 ([XlsxFailure.maxScale]). 只做算术, 因此由 JVM 测试检查.
 */
internal object RenderPlanner {

    /** Column letter bar height in dp (the viewer's header). zh-CN: 列字母栏高度 (dp, 与查看器标题栏相同). */
    const val HEADER = 24f

    /** Row header text size in dp. zh-CN: 行号文字大小 (dp). */
    const val HEADER_TEXT = 12f

    /** Narrowest row number column in dp. zh-CN: 行号列的最小宽度 (dp). */
    const val MIN_ROW_HEADER = 36f

    /** Padding around the row numbers in dp. zh-CN: 行号两侧的留白 (dp). */
    const val ROW_HEADER_PADDING = 12f

    /** Caption line height in dp. zh-CN: 标题行高度 (dp). */
    const val CAPTION = 28f

    private class Attempt(val plan: RenderPlan?, val error: String?, val scalable: Boolean)

    fun plan(geometry: RenderGeometry, options: RenderOptions): RenderPlan {
        val repeat = repeatRows(geometry, options)
        val first = attempt(geometry, options, repeat, options.scale)
        first.plan?.let { return it }
        val best = if (first.scalable) maxScale(geometry, options, repeat) else null
        val hint = when {
            !first.scalable -> ""
            best != null -> "; the largest scale that fits is $best"
            else -> "; even scale ${XlsxContract.MIN_RENDER_SCALE} does not fit"
        }
        throw XlsxFailure.limitExceeded(first.error + hint).also { it.maxScale = best }
    }

    /**
     * `LIMIT_EXCEEDED` for a bitmap of [scale] that could not be allocated, with the largest scale below it that fits
     * the plan, if any (D252).
     * zh-CN: 按 [scale] 分配位图失败时的 `LIMIT_EXCEEDED`, 带上低于它且计划可容纳的最大比例 (如有, D252).
     */
    fun allocationFailed(geometry: RenderGeometry, options: RenderOptions, width: Int, height: Int): XlsxFailure {
        val repeat = repeatRows(geometry, options)
        val best = maxScale(geometry, options, repeat)
        val hint = if (best != null) "; the largest scale that fits is $best" else ""
        return XlsxFailure.limitExceeded("no memory for a bitmap of $width x $height pixels$hint").also { it.maxScale = best }
    }

    /**
     * The rows repeated atop the later pages (D347): `repeatRows` when given (below the rows of the range, not ending
     * inside a merge, else `INVALID_ARGUMENT`), else the frozen rows inside the range, none when they end inside a merge;
     * 0 without `pages`.
     * zh-CN: 在后续各页顶部重复的行数 (D347): 给出 `repeatRows` 时取其值 (须少于范围的行数, 且不能止于合并区域中间, 否则为 `INVALID_ARGUMENT`),
     * 否则为范围内的冻结行, 止于合并区域中间时不重复; 不分页时为 0.
     */
    fun repeatRows(geometry: RenderGeometry, options: RenderOptions): Int {
        if (!options.pages) return 0
        val range = geometry.range
        val explicit = options.repeatRows
        val count = if (explicit != null) {
            if (explicit >= range.rowCount) {
                throw XlsxFailure.invalid("${XlsxContract.KEY_REPEAT_ROWS} $explicit must be below the ${range.rowCount} rows of the range")
            }
            explicit
        } else {
            (geometry.freezeRows - range.firstRow + 1).coerceIn(0, max(0, range.rowCount - 1))
        }
        if (count == 0) return 0
        val end = range.firstRow + count - 1
        val split = merges(geometry).any { it.firstRow <= end && it.lastRow > end }
        if (!split) return count
        if (explicit != null) throw XlsxFailure.invalid("${XlsxContract.KEY_REPEAT_ROWS} $explicit ends inside a merged region")
        return 0
    }

    private fun merges(geometry: RenderGeometry): List<CellRange> {
        val range = geometry.range
        return geometry.merges.filter {
            it.lastColumn >= range.firstColumn && it.firstColumn <= range.lastColumn && it.lastRow >= range.firstRow && it.firstRow <= range.lastRow
        }
    }

    /** The largest scale in hundredths below the asked one that fits, or null. zh-CN: 低于所请求比例且可容纳的最大比例 (精确到百分之一), 没有时为 null. */
    private fun maxScale(geometry: RenderGeometry, options: RenderOptions, repeat: Int): Double? {
        var high = ceil(options.scale * 100 - 1e-9).toInt() - 1
        var low = (XlsxContract.MIN_RENDER_SCALE * 100).toInt()
        if (high < low) return null
        if (attempt(geometry, options, repeat, low / 100.0).plan == null) return null
        while (low < high) {
            val mid = (low + high + 1) ushr 1
            if (attempt(geometry, options, repeat, mid / 100.0).plan != null) low = mid else high = mid - 1
        }
        return low / 100.0
    }

    /** Pixels an image needs for a table [extent] pixels long: the last grid line included. zh-CN: 长 [extent] 像素的表格所需的像素数, 含最后一条网格线. */
    fun edge(extent: Double): Int = floor(extent + 1e-6).toInt() + 1

    private fun attempt(geometry: RenderGeometry, options: RenderOptions, repeat: Int, scale: Double): Attempt {
        val f = scale.toFloat()
        val range = geometry.range
        val header = if (geometry.headings) ceil(HEADER * f).toInt() else 0
        val rowHeader = if (geometry.headings) {
            val digits = "8".repeat(range.lastRow.toString().length)
            ceil(max(MIN_ROW_HEADER * f, geometry.measure(digits, HEADER_TEXT * f) + ROW_HEADER_PADDING * f)).toInt()
        } else {
            0
        }
        val caption = if (geometry.caption) ceil(CAPTION * f).toInt() else 0
        val x0 = rowHeader
        val y0 = caption + header
        var tableWidth = 0.0
        for (w in geometry.columns) tableWidth += w * f
        val width = x0 + edge(tableWidth)
        if (width > XlsxContract.MAX_RENDER_SIDE) {
            return Attempt(null, "the render is $width pixels wide, above ${XlsxContract.MAX_RENDER_SIDE}", true)
        }
        val heights = DoubleArray(geometry.rows.size) { (geometry.rows[it] * f).toDouble() }
        if (!options.pages) {
            val height = y0 + edge(heights.sum())
            if (height > XlsxContract.MAX_RENDER_SIDE || width.toLong() * height > XlsxContract.MAX_RENDER_PIXELS) {
                return Attempt(null, "the render is $width x $height pixels, above ${XlsxContract.MAX_RENDER_SIDE} pixels a side or ${XlsxContract.MAX_RENDER_PIXELS} pixels", true)
            }
            val name = options.outputName ?: "image.${extension(options)}"
            val page = RenderPage(1, range.firstRow, range.lastRow, 0, height, name, range.toA1())
            return Attempt(RenderPlan(scale, width, x0, y0, caption, header, rowHeader, listOf(page)), null, false)
        }
        val ceiling = min(min(XlsxContract.MAX_RENDER_SIDE.toLong(), XlsxContract.MAX_RENDER_PIXELS / width), (options.maxHeight ?: XlsxContract.MAX_RENDER_SIDE).toLong()).toInt()
        val budget = ceiling - y0
        val n = heights.size
        // A cut after index i is forbidden inside a merge, and inside the repeated rows of the first page.
        // zh-CN: 合并区域内部, 以及第一页的重复行内部, 禁止在索引 i 之后切分.
        val forbidden = BooleanArray(n)
        for (m in merges(geometry)) {
            for (row in max(m.firstRow, range.firstRow) until min(m.lastRow, range.lastRow)) forbidden[row - range.firstRow] = true
        }
        for (i in 0 until repeat - 1) forbidden[i] = true
        var repeatHeight = 0.0
        for (i in 0 until repeat) repeatHeight += heights[i]
        val maxRows = options.maxRows
        val cuts = ArrayList<IntArray>()
        var start = 0
        while (start < n) {
            val firstPage = cuts.isEmpty()
            val above = if (firstPage) 0.0 else repeatHeight
            var body = 0.0
            var count = 0
            var lastGood = -1
            var i = start
            while (i < n) {
                val nextBody = body + heights[i]
                val counted = heights[i] > 0 && !(firstPage && i < repeat)
                val nextCount = count + if (counted) 1 else 0
                if (edge(above + nextBody) > budget || (maxRows != null && nextCount > maxRows)) break
                body = nextBody
                count = nextCount
                if (i == n - 1 || !forbidden[i]) lastGood = i
                i++
            }
            if (lastGood < start) return blocked(geometry, heights, forbidden, start, firstPage, repeat, above, budget, maxRows)
            cuts += intArrayOf(start, lastGood)
            if (cuts.size > XlsxContract.MAX_RENDER_PAGES) {
                return Attempt(null, "the render needs more than ${XlsxContract.MAX_RENDER_PAGES} pages", true)
            }
            start = lastGood + 1
            // Hidden rows left at the end join the last page. zh-CN: 末尾剩下的隐藏行并入最后一页.
            if (start < n && (start until n).all { heights[it] <= 0.0 }) {
                cuts[cuts.size - 1][1] = n - 1
                start = n
            }
        }
        if (cuts.isEmpty()) cuts += intArrayOf(0, n - 1)
        val paged = cuts.size
        val stem = options.outputName?.let { name -> RenderOptions.extensionOf(name)?.let { name.substring(0, name.length - it.length - 1) } ?: name } ?: "image"
        val ext = options.outputName?.let(RenderOptions::extensionOf) ?: extension(options)
        val pages = cuts.mapIndexed { k, (from, to) ->
            val rep = if (k == 0) 0 else repeat
            var body = 0.0
            for (i in from..to) body += heights[i]
            val height = y0 + edge((if (k == 0) 0.0 else repeatHeight) + body)
            val pageRange = CellRange(range.firstRow + from, range.firstColumn, range.firstRow + to, range.lastColumn)
            RenderPage(k + 1, pageRange.firstRow, pageRange.lastRow, rep, height, "$stem-${k + 1}.$ext", pageRange.toA1())
        }
        check(pages.size == paged)
        return Attempt(RenderPlan(scale, width, x0, y0, caption, header, rowHeader, pages), null, false)
    }

    /** Why nothing from index [start] fits on a page. zh-CN: 从索引 [start] 起没有任何内容能放进一页的原因. */
    private fun blocked(
        geometry: RenderGeometry, heights: DoubleArray, forbidden: BooleanArray, start: Int, firstPage: Boolean, repeat: Int, above: Double, budget: Int,
        maxRows: Int?,
    ): Attempt {
        val range = geometry.range
        var end = start
        while (end < heights.size - 1 && forbidden[end]) end++
        var count = 0
        for (i in start..end) if (heights[i] > 0 && !(firstPage && i < repeat)) count++
        val rows = if (start == end) "row ${range.firstRow + start}" else "rows ${range.firstRow + start}..${range.firstRow + end}"
        if (maxRows != null && count > maxRows) {
            return Attempt(null, "$rows form a merged block of $count rows, more than ${XlsxContract.KEY_MAX_ROWS} $maxRows", false)
        }
        val repeated = if (above > 0) " below the repeated rows" else ""
        return Attempt(null, "$rows do not fit$repeated in the $budget pixels a page has for the table", true)
    }

    private fun extension(options: RenderOptions): String = options.format

}
