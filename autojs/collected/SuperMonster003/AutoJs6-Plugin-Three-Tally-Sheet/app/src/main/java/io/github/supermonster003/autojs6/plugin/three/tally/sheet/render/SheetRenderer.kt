package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.PaintTextMeasurer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.SheetFrame
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.Axis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellPaint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.FloatLayout
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridBand
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridLook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridPainter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PrefixAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.UniformAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetContent
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.FilterOutputStream
import java.io.OutputStream
import kotlin.math.max
import kotlin.math.min

/**
 * A sheet laid out for a render (roadmap P10.1): the [range] to draw, column widths (dp, measured as the viewer
 * measures them) and row sizes as the viewer reads them, the floats, and the [geometry] the planner pages at any scale.
 * zh-CN: 为渲染排好版的工作表 (路线图 P10.1): 要绘制的范围 [range], 列宽 (dp, 测量方式同查看器) 与按查看器方式读取的行高, 浮动对象, 以及规划器在任意比例下
 * 分页所用的 [geometry].
 */
internal class RenderLayout(
    val source: RenderSource,
    val range: CellRange,
    val rows: Int,
    val columns: Int,
    val widths: FloatArray,
    val sizes: FloatArray?,
    val titles: Array<String?>?,
    val aligns: IntArray?,
    val floats: List<SheetFloat>,
    val geometry: RenderGeometry,
) {

    val content: SheetContent get() = source.content

}

/**
 * Renders a sheet to images (roadmap P10.1 - P10.3, D252): source -> pixel size of the range -> bitmap -> cell layer and
 * float layer (the viewer's `GridPainter` through its offscreen entry, pictures and charts drawn at once) -> png / jpg /
 * webp. Every check of [op] may end the render with `CANCELLED`.
 * zh-CN: 把工作表渲染为图片 (路线图 P10.1 - P10.3, D252): 来源 -> 范围的像素尺寸 -> 位图 -> 单元格层与浮动层 (经查看器 `GridPainter` 的离屏入口, 图片与图表
 * 立即绘制) -> png / jpg / webp. 每次检查 [op] 都可能以 `CANCELLED` 结束渲染.
 */
internal class SheetRenderer(private val op: Op?) {

    /**
     * Lays [source] out: measures the columns right after opening as the viewer does, reads up to the end of the range
     * (all of the sheet without a range or for whole columns), then the late layout (freeze panes of a stream).
     * zh-CN: 为 [source] 排版: 与查看器一样在打开后立即测量列宽, 读取到范围末尾 (未给范围或为整列时读完整张表), 然后读取后到的版式 (流式文件的冻结窗格).
     */
    fun layout(source: RenderSource, options: XlsxOptions, render: RenderOptions): RenderLayout {
        val content = source.content
        val limits = source.limits
        val specs = (1..content.columnCount).map { content.column(it) }
        val titles = specs.map { it?.title }.takeIf { list -> list.any { it != null } }?.toTypedArray()
        val aligns = specs.map { it?.align ?: -1 }.takeIf { list -> list.any { it >= 0 } }?.toIntArray()
        var widths = measure(content, titles, specs.map { it?.width })
        val asked = options.range(limits)
        val wholeColumns = asked != null && asked.firstRow == 1 && asked.lastRow == limits.maxRows
        val wholeRows = asked != null && asked.firstColumn == 1 && asked.lastColumn == limits.maxColumns
        if (asked == null || wholeColumns) {
            while (!content.complete) {
                op?.checkCancelled()
                if (!content.loadMore()) break
            }
        } else {
            content.reach(asked.lastRow)
        }
        op?.checkCancelled()
        content.lateLayout()
        val used = CellRange(1, 1, max(content.rowCount, 1), max(content.columnCount, 1))
        // Whole rows or columns end at the used range (D346); no range is the sheet from A1 to its last used cell (Q194).
        // zh-CN: 整行或整列在已用范围处结束 (D346); 未给范围时为从 A1 到最后一个已用单元格的整张表 (Q194).
        val range = when {
            asked == null -> used
            else -> CellRange(
                asked.firstRow,
                asked.firstColumn,
                if (wholeColumns) max(used.lastRow, asked.firstRow) else asked.lastRow,
                if (wholeRows) max(used.lastColumn, asked.firstColumn) else asked.lastColumn,
            )
        }
        val rows = max(content.rowCount, range.lastRow)
        val columns = max(content.columnCount, range.lastColumn)
        if (widths.size < columns) {
            val old = widths.size
            widths = widths.copyOf(columns).also { for (i in old until columns) it[i] = content.defaultColumnWidth }
        }
        val sizes = content.rowSizes()
        val rangeColumns = FloatArray(range.columnCount) { widths[range.firstColumn - 1 + it] }
        val rangeRows = FloatArray(range.rowCount) { i ->
            val row = range.firstRow + i
            if (sizes != null && row - 1 < sizes.size) sizes[row - 1] else content.defaultRowHeight
        }
        val digits = Paint(Paint.ANTI_ALIAS_FLAG)
        val geometry = RenderGeometry(
            range, rangeColumns, rangeRows, content.merges, content.freezeRows, source.caption != null, render.headings,
        ) { text, size ->
            digits.textSize = size
            digits.measureText(text)
        }
        return RenderLayout(source, range, rows, columns, widths, sizes, titles, aligns, content.floats(), geometry)
    }

    /** The pages of [layout] at the scale of [render]. zh-CN: [layout] 在 [render] 的比例下的分页. */
    fun plan(layout: RenderLayout, render: RenderOptions): RenderPlan = RenderPlanner.plan(layout.geometry, render)

    /**
     * Draws the pages of [plan] into [outputs] (one per page, in order) and answers the result document
     * `{format, pages: [{index, range, width, height, sizeBytes}], warnings}`.
     * zh-CN: 把 [plan] 的各页画进 [outputs] (每页一个, 按顺序), 返回结果文档 `{format, pages: [{index, range, width, height, sizeBytes}], warnings}`.
     */
    fun render(layout: RenderLayout, render: RenderOptions, plan: RenderPlan, outputs: List<OutputStream>, progress: RowProgress?): Map<String, Any?> {
        require(outputs.size == plan.pages.size) { "${outputs.size} outputs for ${plan.pages.size} pages" }
        val f = plan.scale.toFloat()
        val content = layout.content
        val frame = frame(layout, f)
        val range = layout.range
        val warnings = RenderWarnings(content.sheet.name)
        known(frame, range, warnings)
        val rows = rowReader(content)
        val painter = GridPainter(f)
        val jpg = render.format == XlsxContract.IMAGE_FORMAT_JPG
        val background = if (jpg) opaque(render.background) else render.background
        val look = GridLook(render.gridLines, background, render.headings, plan.header.toFloat(), plan.rowHeader.toFloat())
        val total = plan.pages.sumOf { (it.last - it.first + 1).toLong() }
        progress?.total(total)
        var done = 0L
        val pages = ArrayList<Map<String, Any?>>(plan.pages.size)
        OffscreenPictures(content, warnings).use { pictures ->
            val charts = OffscreenCharts(f, warnings)
            for ((k, page) in plan.pages.withIndex()) {
                op?.checkCancelled()
                val bitmap = try {
                    Bitmap.createBitmap(plan.width, page.height, Bitmap.Config.ARGB_8888)
                } catch (e: OutOfMemoryError) {
                    throw RenderPlanner.allocationFailed(layout.geometry, render, plan.width, page.height)
                } catch (e: IllegalArgumentException) {
                    throw RenderPlanner.allocationFailed(layout.geometry, render, plan.width, page.height)
                }
                try {
                    bitmap.eraseColor(background)
                    val canvas = Canvas(bitmap)
                    source(layout.source.caption, canvas, plan, f)
                    val bands = bands(frame.rowAxis, range, page, plan)
                    painter.drawArea(
                        canvas, frame, rows, range.firstColumn, range.lastColumn, plan.x0.toFloat(), plan.width.toFloat(),
                        plan.x0 - frame.columnAxis.start(range.firstColumn), bands, look, pictures, charts,
                    )
                    op?.checkCancelled()
                    val counted = CountingStream(outputs[k])
                    if (!bitmap.compress(format(render.format), render.quality, counted)) {
                        throw XlsxFailure.io("page ${page.index} could not be encoded as ${render.format}")
                    }
                    counted.flush()
                    pages += linkedMapOf(
                        "index" to page.index, "range" to page.range, "width" to plan.width, "height" to page.height, "sizeBytes" to counted.count,
                    )
                } finally {
                    bitmap.recycle()
                }
                done += page.last - page.first + 1
                progress?.rows(done)
            }
        }
        return linkedMapOf("format" to render.format, "pages" to pages, "warnings" to warnings.list)
    }

    /** The frame the painter draws, its axes at [f] pixels per dp as the viewer builds them. zh-CN: 绘制所用的帧, 轴按每 dp [f] 像素构建, 与查看器相同. */
    fun frame(layout: RenderLayout, f: Float): SheetFrame {
        val content = layout.content
        val widths = layout.widths
        val columnAxis = PrefixAxis(FloatArray(layout.columns) { widths[it] * f })
        val sizes = layout.sizes
        val rowAxis = if (sizes == null) {
            UniformAxis(layout.rows, content.defaultRowHeight * f)
        } else {
            PrefixAxis(FloatArray(layout.rows) { i -> (if (i < sizes.size) sizes[i] else content.defaultRowHeight) * f })
        }
        val placed = if (layout.floats.isEmpty()) emptyList() else FloatLayout.place(layout.floats, columnAxis, rowAxis, f)
        return SheetFrame(
            0, content.sheet, layout.rows, layout.columns, true, 0, 0, false, content.merges, columnAxis, rowAxis, null, null,
            layout.titles, layout.aligns, null, content.styled, content.sortLimit, layout.source.limits, content.truncated, placed,
        )
    }

    /** The placeholders known before drawing, for the floats inside [range]. zh-CN: 范围 [range] 内的浮动对象中绘制前即可确定的占位框. */
    private fun known(frame: SheetFrame, range: CellRange, warnings: RenderWarnings) {
        if (frame.floats.isEmpty()) return
        val left = frame.columnAxis.start(range.firstColumn)
        val right = frame.columnAxis.start(range.lastColumn + 1)
        val top = frame.rowAxis.start(range.firstRow)
        val bottom = frame.rowAxis.start(range.lastRow + 1)
        for (placed in frame.floats) {
            if (placed.right <= left || placed.left >= right || placed.bottom <= top || placed.top >= bottom) continue
            if (placed.right - placed.left < 1f || placed.bottom - placed.top < 1f) continue
            warnings.known(placed.float)
        }
    }

    /** Rows read through a cache of [ROW_CACHE] rows; cancellation is checked as rows load. zh-CN: 经 [ROW_CACHE] 行缓存读取的行; 读取行时检查取消. */
    private fun rowReader(content: SheetContent): (Int) -> GridRow? {
        val cache = object : LinkedHashMap<Int, GridRow>(256, 0.75f, true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Int, GridRow>): Boolean = size > ROW_CACHE
        }
        var loads = 0
        return { row ->
            cache[row] ?: run {
                if (++loads % CANCEL_ROWS == 0) op?.checkCancelled()
                val read = if (row in 1..content.rowCount) content.row(row) else GridRow.empty(row)
                cache[row] = read
                read
            }
        }
    }

    /** The repeated rows of [page], then its body (D347). zh-CN: [page] 的重复行, 然后是主体 (D347). */
    private fun bands(axis: Axis, range: CellRange, page: RenderPage, plan: RenderPlan): List<GridBand> {
        val bands = ArrayList<GridBand>(2)
        var y = plan.y0.toFloat()
        if (page.repeat > 0) {
            val first = range.firstRow
            val last = first + page.repeat - 1
            val height = (axis.start(last + 1) - axis.start(first)).toFloat()
            bands += GridBand(first, last, y, y + height, y - axis.start(first))
            y += height
        }
        bands += GridBand(page.first, page.last, y, page.height.toFloat(), y - axis.start(page.first))
        return bands
    }

    /** The `title` line of a rows source above the table. zh-CN: 行数组来源画在表格上方的 `title` 行. */
    private fun source(caption: String?, canvas: Canvas, plan: RenderPlan, f: Float) {
        if (caption == null || plan.caption <= 0) return
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CAPTION_COLOR
            textSize = CAPTION_TEXT * f
            typeface = Typeface.DEFAULT_BOLD
        }
        val metrics = paint.fontMetrics
        val baseline = plan.caption / 2f - (metrics.ascent + metrics.descent) / 2
        canvas.save()
        canvas.clipRect(0f, 0f, plan.width.toFloat(), plan.caption.toFloat())
        canvas.drawText(caption.substringBefore('\n'), CAPTION_PADDING * f, baseline, paint)
        canvas.restore()
    }

    /** Column widths in dp as `ViewerDocument` measures them. zh-CN: 按 `ViewerDocument` 的方式测量的列宽 (dp). */
    private fun measure(content: SheetContent, titles: Array<String?>?, given: List<Float?>): FloatArray {
        val count = content.columnCount
        val widths = FloatArray(count)
        val auto = BooleanArray(count) { given[it] == null }
        titles?.forEachIndexed { i, title -> if (title != null && auto[i]) widths[i] = PaintTextMeasurer.width(title, GridPainter.DEFAULT_FONT, HEADER_POINTS, true, false) }
        val spanning = content.merges.filter { it.firstColumn != it.lastColumn }
        for (r in 1..min(content.rowCount, AUTO_WIDTH_ROWS)) {
            val row = content.row(r)
            for (cell in row.cells) {
                val i = cell.column - 1
                if (i >= count || !auto[i] || cell.text.isEmpty() || cell.paint?.wrap == true) continue
                if (spanning.any { r >= it.firstRow && r <= it.lastRow && cell.column >= it.firstColumn && cell.column <= it.lastColumn }) continue
                val width = textWidth(cell)
                if (width > widths[i]) widths[i] = width
            }
        }
        for (i in 0 until count) {
            widths[i] = when {
                !auto[i] -> given[i]!!
                widths[i] <= 0f -> content.defaultColumnWidth
                else -> (widths[i] + 2 * GridPainter.CELL_PADDING + 2f).coerceIn(MIN_AUTO_WIDTH, MAX_AUTO_WIDTH)
            }
        }
        return widths
    }

    private fun textWidth(cell: GridCell): Float {
        val paint = cell.paint ?: CellPaint.DEFAULT
        val line = cell.text.substringBefore('\n')
        val text = PaintTextMeasurer.width(line, paint.font ?: GridPainter.DEFAULT_FONT, paint.points.toDouble(), paint.bold, paint.italic)
        return text + paint.indent * GridPainter.INDENT_WIDTH + if (cell.icon != null) GridPainter.ICON_SIZE + 2f else 0f
    }

    /** Counts the bytes written (`sizeBytes`). zh-CN: 统计写出的字节数 (`sizeBytes`). */
    private class CountingStream(output: OutputStream) : FilterOutputStream(output) {

        var count = 0L
            private set

        override fun write(b: Int) {
            out.write(b)
            count++
        }

        override fun write(b: ByteArray, off: Int, len: Int) {
            out.write(b, off, len)
            count += len
        }

        override fun close() = flush()

    }

    companion object {

        /** As `ViewerDocument.AUTO_WIDTH_ROWS`. zh-CN: 与 `ViewerDocument.AUTO_WIDTH_ROWS` 相同. */
        const val AUTO_WIDTH_ROWS = 200

        const val MIN_AUTO_WIDTH = 40f

        const val MAX_AUTO_WIDTH = 400f

        const val HEADER_POINTS = 11.0

        /** Caption text size in dp. zh-CN: 标题文字大小 (dp). */
        const val CAPTION_TEXT = 14f

        /** Caption left padding in dp. zh-CN: 标题左侧留白 (dp). */
        const val CAPTION_PADDING = 6f

        const val CAPTION_COLOR = 0xFF202124.toInt()

        /** Rows kept read while drawing. zh-CN: 绘制时保留的已读行数. */
        const val ROW_CACHE = 4096

        /** Rows read between checks for cancellation. zh-CN: 每读取这么多行检查一次取消. */
        const val CANCEL_ROWS = 256

        fun format(format: String): Bitmap.CompressFormat = when (format) {
            XlsxContract.IMAGE_FORMAT_JPG -> Bitmap.CompressFormat.JPEG
            XlsxContract.IMAGE_FORMAT_WEBP -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                Bitmap.CompressFormat.WEBP_LOSSY
            } else {
                @Suppress("DEPRECATION")
                Bitmap.CompressFormat.WEBP
            }
            else -> Bitmap.CompressFormat.PNG
        }

        /** [color] over white, for jpg which has no alpha (D349). zh-CN: [color] 叠加在白色上, 用于没有 alpha 的 jpg (D349). */
        fun opaque(color: Int): Int {
            val alpha = color ushr 24
            if (alpha == 0xFF) return color
            fun mix(shift: Int): Int {
                val c = (color shr shift) and 0xFF
                return (c * alpha + 0xFF * (0xFF - alpha) + 127) / 0xFF
            }
            return (0xFF shl 24) or (mix(16) shl 16) or (mix(8) shl 8) or mix(0)
        }

    }

}
