package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import android.graphics.Canvas
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.util.LruCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleEvaluator
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.SheetFrame
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * Draws the grid with `android.graphics` (roadmap P3.1): only the visible cells of each pane are drawn, rows come from
 * [rows] (null while a row is being read). Each pane draws grid lines, fills and data bars, borders, text (left
 * aligned text overflows into empty cells on its right like Excel), icons and comment marks, in that order. The grid
 * keeps the light look of a printed sheet in the dark theme too, since cell colors come from the file.
 * zh-CN: 用 `android.graphics` 绘制网格 (路线图 P3.1): 每个窗格只绘制可见的单元格, 行来自 [rows] (正在读取的行为 null). 每个窗格依次绘制网格线,
 * 填充与数据条, 边框, 文本 (左对齐文本像 Excel 一样溢出到右侧的空单元格), 图标与批注角标. 深色主题下网格也保持纸面的浅色外观, 因为单元格颜色来自文件.
 */
internal class GridPainter(private val density: Float) {

    private val gridPaint = Paint().apply {
        color = GRID_LINE
        strokeWidth = 0f
        style = Paint.Style.STROKE
    }

    private val fillPaint = Paint()

    /** Base fills in a translucent background replace the pixels (render to image). zh-CN: 半透明背景下的底色填充直接替换像素 (渲染为图片). */
    private val replacePaint = Paint().apply { xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC) }

    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }

    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)

    // `TextPaint` has a public `density` field of its own, so the size is computed outside `apply`.
    // zh-CN: `TextPaint` 自带公开字段 `density`, 所以字号在 `apply` 之外计算.
    private val headerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).also {
        it.color = HEADER_TEXT
        it.textSize = GridState.HEADER_TEXT_SIZE * density
        it.textAlign = Paint.Align.CENTER
    }

    private val shapePaint = Paint(Paint.ANTI_ALIAS_FLAG)

    private val path = Path()

    private val rect = RectF()

    private val floatPainter = FloatPainter(density)

    private val layouts = LruCache<String, StaticLayout>(LAYOUT_CACHE)

    private val typefaces = HashMap<String, Typeface>()

    private val dashed = DashPathEffect(floatArrayOf(3f * density, 2f * density), 0f)

    private val dotted = DashPathEffect(floatArrayOf(density, density), 0f)

    private val pad = CELL_PADDING * density

    private val vPad = 1.5f * density

    /**
     * Draws [g] at the scroll position of [state]; [highlightRow] marks the selected row instead of the cell. The
     * pictures and charts of the frame take their bitmaps from [pictures] and their drawing from [charts]; without them
     * they show placeholders.
     * zh-CN: 按 [state] 的滚动位置绘制 [g]; [highlightRow] 时标出选中的整行而不是单元格. 帧中的图片从 [pictures] 取位图, 图表由 [charts]
     * 绘制; 缺少时显示占位框.
     */
    fun draw(
        canvas: Canvas, g: GridGeometry, state: GridState, rows: (Int) -> GridRow?, highlightRow: Boolean,
        pictures: FloatPictures? = null, charts: FloatCharts? = null,
    ) {
        val frame = g.frame
        val sx = state.scrollX
        val sy = state.scrollY
        val w = g.width.toFloat()
        val h = g.height.toFloat()
        fillPaint.color = PAGE
        canvas.drawRect(0f, 0f, w, h, fillPaint)
        val fc = g.freezeColumns
        val fr = g.freezeRows
        val left = g.rowHeader + g.frozenWidth
        val top = g.header + g.frozenHeight
        val scrolledX = g.rowHeader - sx
        val scrolledY = g.header - sy
        val fixedX = g.rowHeader.toDouble()
        val fixedY = g.header.toDouble()
        // The scrolled columns, then the frozen ones, each with the scrolled rows and the frozen rows; the panes do not
        // overlap, so the order of the cells and floats of different panes does not change a pixel.
        // zh-CN: 先滚动列, 再冻结列, 各自含滚动行与冻结行; 窗格互不重叠, 所以不同窗格的单元格与浮动层的先后不改变任何像素.
        val scrolledBand = GridBand(fr + 1, frame.rows, top, h, scrolledY)
        val bands = if (fr > 0) listOf(scrolledBand, GridBand(1, fr, g.header, top, fixedY)) else listOf(scrolledBand)
        val selected = state.selectedFloat
        drawArea(canvas, frame, rows, fc + 1, frame.columns, left, w, scrolledX, bands, VIEWER_LOOK, pictures, charts, selected)
        if (fc > 0) drawArea(canvas, frame, rows, 1, fc, g.rowHeader, left, fixedX, bands, VIEWER_LOOK, pictures, charts, selected)
        selection(canvas, g, state, highlightRow)
        headers(canvas, g, state, highlightRow)
        if (fc > 0) {
            borderPaint.pathEffect = null
            borderPaint.color = FREEZE_LINE
            borderPaint.strokeWidth = 1.5f * density
            canvas.drawLine(left, 0f, left, h, borderPaint)
        }
        if (fr > 0) {
            borderPaint.pathEffect = null
            borderPaint.color = FREEZE_LINE
            borderPaint.strokeWidth = 1.5f * density
            canvas.drawLine(0f, top, w, top, borderPaint)
        }
        guide(canvas, g, state)
        thumb(canvas, g, state)
    }

    /**
     * Draws columns [c0] .. [c1] of [frame] between [left] and [right] (canvas pixels, content moved by [dx]) for each
     * band of [bands]: the cells, then the floats of that band (roadmap D250), without anything of [GridState]
     * (selection, guides, scroll bars, freeze lines). [look] chooses the grid lines, the background of the cells and,
     * offscreen (render to image, roadmap P10.1, D252), the column letters above the first band and the row numbers left
     * of [left]; [selected] outlines a float in the viewer.
     * zh-CN: 为 [bands] 中的每个横带绘制 [frame] 的第 [c0] .. [c1] 列, 位于 [left] 与 [right] 之间 (画布像素, 内容按 [dx] 平移): 先画单元格,
     * 再画该横带的浮动层 (路线图 D250), 不涉及 [GridState] 的任何内容 (选区, 参考线, 滚动条, 冻结线). [look] 决定网格线, 单元格底色, 以及离屏
     * (渲染为图片, 路线图 P10.1, D252) 时是否在第一个横带上方画列字母, 在 [left] 左侧画行号; [selected] 在查看器中为一个浮动对象画轮廓.
     */
    fun drawArea(
        canvas: Canvas, frame: SheetFrame, rows: (Int) -> GridRow?, c0: Int, c1: Int, left: Float, right: Float, dx: Double,
        bands: List<GridBand>, look: GridLook, pictures: FloatPictures?, charts: FloatCharts?, selected: Int? = null,
    ) {
        for (band in bands) {
            pane(canvas, frame, rows, band.first, band.last, c0, c1, left, band.top, right, band.bottom, dx, band.dy, look.background, look.gridLines)
        }
        val floats = frame.floats
        if (floats.isNotEmpty()) {
            for (band in bands) {
                if (band.first > band.last) continue
                floatPainter.draw(canvas, floats, left, band.top, right, band.bottom, dx, band.dy, pictures, charts, selected)
            }
        }
        if (look.headings && bands.isNotEmpty()) headings(canvas, frame, c0, c1, left, right, dx, bands, look)
    }

    /**
     * The column letters (or titles) and row numbers of an offscreen render: the bar of [GridLook.header] pixels above
     * the first band, the column of [GridLook.rowHeader] pixels left of [left], drawn as the viewer draws its headers
     * without selection or sort marks.
     * zh-CN: 离屏渲染的列字母 (或标题) 与行号: 第一个横带上方高 [GridLook.header] 像素的标题栏, [left] 左侧宽 [GridLook.rowHeader] 像素的行号列,
     * 画法同查看器的标题栏, 但不画选区与排序标记.
     */
    private fun headings(canvas: Canvas, frame: SheetFrame, c0: Int, c1: Int, left: Float, right: Float, dx: Double, bands: List<GridBand>, look: GridLook) {
        val top = bands.minOf { it.top }
        val bottom = bands.maxOf { it.bottom }
        val headerTop = top - look.header
        val rowLeft = left - look.rowHeader
        val columns = frame.columnAxis
        val axis = frame.rowAxis
        fillPaint.color = HEADER
        canvas.drawRect(left, headerTop, right, top, fillPaint)
        canvas.drawRect(rowLeft, top, left, bottom, fillPaint)
        val metrics = headerPaint.fontMetrics
        val baseline = headerTop + look.header / 2 - (metrics.ascent + metrics.descent) / 2
        if (c0 <= c1 && right > left) {
            canvas.save()
            canvas.clipRect(left, headerTop, right, top)
            for (c in max(c0, columns.indexAt(left - dx))..min(c1, columns.indexAt(right - dx))) {
                val l = (dx + columns.start(c)).toFloat()
                val r = l + columns.size(c)
                if (r - l <= 0f) continue
                canvas.save()
                canvas.clipRect(max(l, left), headerTop, r, top)
                val title = frame.titles?.getOrNull(c - 1)
                headerPaint.typeface = if (title != null) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
                canvas.drawText(title ?: Ranges.columnLetters(c), (l + r) / 2, baseline, headerPaint)
                canvas.restore()
                canvas.drawLine(r, headerTop, r, top, gridPaint)
            }
            canvas.restore()
        }
        headerPaint.typeface = Typeface.DEFAULT
        val rowBaseline = -(metrics.ascent + metrics.descent) / 2
        for (band in bands) {
            if (band.first > band.last || band.bottom <= band.top) continue
            canvas.save()
            canvas.clipRect(rowLeft, band.top, left, band.bottom)
            for (r in max(band.first, axis.indexAt(band.top - band.dy))..min(band.last, axis.indexAt(band.bottom - band.dy))) {
                val t = (band.dy + axis.start(r)).toFloat()
                val b = t + axis.size(r)
                if (b - t <= 0f) continue
                canvas.save()
                canvas.clipRect(rowLeft, max(t, band.top), left, b)
                canvas.drawText(frame.sourceRow(r).toString(), rowLeft + look.rowHeader / 2, (t + b) / 2 + rowBaseline, headerPaint)
                canvas.restore()
                canvas.drawLine(rowLeft, b, left, b, gridPaint)
            }
            canvas.restore()
        }
        fillPaint.color = HEADER_CORNER
        canvas.drawRect(rowLeft, headerTop, left, top, fillPaint)
        borderPaint.pathEffect = null
        borderPaint.color = HEADER_LINE
        borderPaint.strokeWidth = density
        canvas.drawLine(rowLeft, top, right, top, borderPaint)
        canvas.drawLine(left, headerTop, left, bottom, borderPaint)
    }

    /** The line of a resize in progress (roadmap P3.3). zh-CN: 正在进行的尺寸调整的参考线 (路线图 P3.3). */
    private fun guide(canvas: Canvas, g: GridGeometry, state: GridState) {
        val guide = state.guide ?: return
        borderPaint.pathEffect = dashed
        borderPaint.color = SELECTION
        borderPaint.strokeWidth = 1.5f * density
        if (guide.edge is GridEdge.Column) {
            canvas.drawLine(guide.position, 0f, guide.position, g.height.toFloat(), borderPaint)
        } else {
            canvas.drawLine(0f, guide.position, g.width.toFloat(), guide.position, borderPaint)
        }
        borderPaint.pathEffect = null
    }

    /** Whether the fast scroll thumb shows. zh-CN: 是否显示快速滚动滑块. */
    fun hasThumb(g: GridGeometry): Boolean = g.maxScrollY > g.bodyHeight * THUMB_SCREENS

    /** The thumb's vertical track: top, length the thumb travels. zh-CN: 滑块的垂直轨道: 顶端与滑块可移动的长度. */
    fun thumbTrack(g: GridGeometry): Pair<Float, Float> {
        val top = g.header + g.frozenHeight
        return top to (g.height - top - THUMB_LENGTH * density).coerceAtLeast(1f)
    }

    private fun thumb(canvas: Canvas, g: GridGeometry, state: GridState) {
        if (!hasThumb(g)) return
        val (top, travel) = thumbTrack(g)
        val y = top + (state.scrollY / g.maxScrollY).toFloat() * travel
        rect.set(g.width - (THUMB_WIDTH + 2f) * density, y, g.width - 2f * density, y + THUMB_LENGTH * density)
        shapePaint.style = Paint.Style.FILL
        shapePaint.color = THUMB
        canvas.drawRoundRect(rect, THUMB_WIDTH * density / 2, THUMB_WIDTH * density / 2, shapePaint)
    }

    private fun pane(
        canvas: Canvas, frame: SheetFrame, rows: (Int) -> GridRow?,
        r0: Int, r1: Int, c0: Int, c1: Int, left: Float, top: Float, right: Float, bottom: Float, dx: Double, dy: Double,
        base: Int, gridLines: Boolean,
    ) {
        if (r0 > r1 || c0 > c1 || right <= left || bottom <= top) return
        val columns = frame.columnAxis
        val axis = frame.rowAxis
        val cFrom = max(c0, columns.indexAt(left - dx))
        val cTo = min(c1, columns.indexAt(right - dx))
        val rFrom = max(r0, axis.indexAt(top - dy))
        val rTo = min(r1, axis.indexAt(bottom - dy))
        if (cFrom > cTo || rFrom > rTo) return
        fun x(c: Int): Float = (dx + columns.start(c)).toFloat()
        fun y(r: Int): Float = (dy + axis.start(r)).toFloat()
        canvas.save()
        canvas.clipRect(left, top, right, bottom)
        val dataRight = min(right, x(c1 + 1))
        val dataBottom = min(bottom, y(r1 + 1))
        canvas.drawRect(left, top, dataRight, dataBottom, basePaint(base))
        // Grid lines. zh-CN: 网格线.
        if (gridLines) {
            for (c in cFrom..cTo + 1) {
                if (c > c1 + 1) break
                val xc = x(c)
                canvas.drawLine(xc, top, xc, dataBottom, gridPaint)
            }
            for (r in rFrom..rTo + 1) {
                if (r > r1 + 1) break
                val yr = y(r)
                canvas.drawLine(left, yr, dataRight, yr, gridPaint)
            }
        }
        val merges = frame.merges.filter { it.lastRow >= rFrom && it.firstRow <= rTo && it.lastColumn >= cFrom && it.firstColumn <= cTo }
        // Merged areas hide the grid lines inside; their top left cell may lie outside the visible rows. zh-CN: 合并区域遮住内部网格线; 其左上单元格可能不在可见行内.
        for (m in merges) {
            val anchor = rows(frame.sourceRow(m.firstRow))?.cell(m.firstColumn)
            canvas.drawRect(x(m.firstColumn) + 0.5f, y(m.firstRow) + 0.5f, x(m.lastColumn + 1) - 0.5f, y(m.lastRow + 1) - 0.5f, basePaint(anchor?.paint?.fill ?: base))
        }
        val scanFrom = max(c0, cFrom - OVERFLOW_COLUMNS)
        val visible = ArrayList<GridRow?>(rTo - rFrom + 1)
        for (r in rFrom..rTo) visible += rows(frame.sourceRow(r))
        // Fills and data bars. zh-CN: 填充与数据条.
        for (r in rFrom..rTo) {
            val row = visible[r - rFrom] ?: continue
            for (cell in row.cells) {
                val c = cell.column
                if (c < cFrom || c > cTo || covered(merges, r, c)) continue
                if (anchorOf(merges, r, c) != null) continue
                val fill = cell.paint?.fill
                if (fill != null) {
                    fillPaint.color = fill
                    canvas.drawRect(x(c), y(r), x(c + 1), y(r + 1), fillPaint)
                }
                cell.bar?.let { bar(canvas, it, x(c), y(r), x(c + 1), y(r + 1)) }
            }
        }
        for (m in merges) {
            val anchor = rows(frame.sourceRow(m.firstRow))?.cell(m.firstColumn) ?: continue
            anchor.bar?.let { bar(canvas, it, x(m.firstColumn), y(m.firstRow), x(m.lastColumn + 1), y(m.lastRow + 1)) }
        }
        // Borders. zh-CN: 边框.
        for (r in rFrom..rTo) {
            val row = visible[r - rFrom] ?: continue
            for (cell in row.cells) {
                val c = cell.column
                val paint = cell.paint ?: continue
                if (c < cFrom || c > cTo || !paint.hasBorder || covered(merges, r, c) || anchorOf(merges, r, c) != null) continue
                borders(canvas, paint, x(c), y(r), x(c + 1), y(r + 1))
            }
        }
        for (m in merges) {
            val paint = rows(frame.sourceRow(m.firstRow))?.cell(m.firstColumn)?.paint ?: continue
            if (paint.hasBorder) borders(canvas, paint, x(m.firstColumn), y(m.firstRow), x(m.lastColumn + 1), y(m.lastRow + 1))
        }
        // Text, icons and comment marks. zh-CN: 文本, 图标与批注角标.
        for (r in rFrom..rTo) {
            val row = visible[r - rFrom] ?: continue
            val yt = y(r)
            val yb = y(r + 1)
            if (yb - yt <= 0f) continue
            for (cell in row.cells) {
                val c = cell.column
                if (c < scanFrom || c > cTo || covered(merges, r, c) || anchorOf(merges, r, c) != null) continue
                val xl = x(c)
                val xr = x(c + 1)
                if (xr - xl <= 0f) continue
                var extentLeft = xl
                var extentRight = xr
                val align = align(cell, frame)
                if (cell.kind == CellKind.TEXT && cell.paint?.wrap != true && align != HAlign.JUSTIFY) {
                    if (align == HAlign.LEFT || align == HAlign.FILL || align == HAlign.CENTER) {
                        var next = c + 1
                        while (next <= c1 && next - c <= OVERFLOW_COLUMNS && free(row, merges, r, next)) next++
                        extentRight = x(next)
                    }
                    if (align == HAlign.RIGHT || align == HAlign.CENTER) {
                        var previous = c - 1
                        while (previous >= c0 && c - previous <= OVERFLOW_COLUMNS && free(row, merges, r, previous)) previous--
                        extentLeft = x(previous + 1)
                    }
                }
                if (extentRight < left || extentLeft > right) continue
                cell(canvas, cell, frame, align, xl, yt, xr, yb, extentLeft, extentRight)
            }
        }
        for (m in merges) {
            val anchor = rows(frame.sourceRow(m.firstRow))?.cell(m.firstColumn) ?: continue
            val xl = x(m.firstColumn)
            val xr = x(m.lastColumn + 1)
            cell(canvas, anchor, frame, align(anchor, frame), xl, y(m.firstRow), xr, y(m.lastRow + 1), xl, xr)
        }
        canvas.restore()
    }

    /**
     * The paint of a base fill in [color]: the plain fill paint for an opaque color (the viewer), otherwise one that
     * replaces the pixels, so a translucent background still hides the grid lines inside merged areas.
     * zh-CN: 以 [color] 填充底色的画笔: 不透明颜色 (查看器) 用普通填充画笔, 否则用直接替换像素的画笔, 使半透明背景下合并区域内的网格线仍被遮住.
     */
    private fun basePaint(color: Int): Paint = if (color ushr 24 == 0xFF) fillPaint.also { it.color = color } else replacePaint.also { it.color = color }

    private fun free(row: GridRow, merges: List<CellRange>, r: Int, c: Int): Boolean {
        val cell = row.cell(c)
        if (cell != null && (cell.text.isNotEmpty() && cell.showText || cell.icon != null || cell.bar != null)) return false
        return merges.none { r >= it.firstRow && r <= it.lastRow && c >= it.firstColumn && c <= it.lastColumn }
    }

    private fun covered(merges: List<CellRange>, r: Int, c: Int): Boolean =
        merges.any { r >= it.firstRow && r <= it.lastRow && c >= it.firstColumn && c <= it.lastColumn && (r != it.firstRow || c != it.firstColumn) }

    private fun anchorOf(merges: List<CellRange>, r: Int, c: Int): CellRange? = merges.firstOrNull { it.firstRow == r && it.firstColumn == c }

    private fun align(cell: GridCell, frame: SheetFrame): Int {
        val own = cell.paint?.align ?: HAlign.GENERAL
        if (own != HAlign.GENERAL) return own
        val column = frame.aligns?.getOrNull(cell.column - 1) ?: -1
        if (column >= 0 && column != HAlign.GENERAL) return column
        return when (cell.kind) {
            CellKind.NUMBER -> HAlign.RIGHT
            CellKind.BOOLEAN, CellKind.ERROR -> HAlign.CENTER
            else -> HAlign.LEFT
        }
    }

    private fun cell(canvas: Canvas, cell: GridCell, frame: SheetFrame, align: Int, l: Float, t: Float, r: Float, b: Float, extentLeft: Float, extentRight: Float) {
        val paint = cell.paint ?: CellPaint.DEFAULT
        var contentLeft = l + pad + paint.indent * INDENT_WIDTH * density
        val icon = cell.icon
        if (icon != null) {
            val size = min(ICON_SIZE * density, b - t - 2f * density)
            if (size > 2f) {
                val cy = (t + b) / 2
                icon(canvas, icon, l + pad, cy - size / 2, size)
                contentLeft = l + pad + size + 2f * density
            }
        }
        if (cell.comment != null) {
            val mark = COMMENT_MARK * density
            path.reset()
            path.moveTo(r - mark, t)
            path.lineTo(r, t)
            path.lineTo(r, t + mark)
            path.close()
            shapePaint.style = Paint.Style.FILL
            shapePaint.color = COMMENT
            canvas.drawPath(path, shapePaint)
        }
        if (!cell.showText || cell.text.isEmpty()) return
        style(paint, cell.link != null)
        val wrap = paint.wrap || align == HAlign.JUSTIFY
        if (wrap) {
            val width = (r - contentLeft - pad).toInt()
            if (width <= 0) return
            val layout = layout(cell.text, width, paint, cell.link != null, align)
            val height = layout.height.toFloat()
            val top = when (paint.vAlign) {
                VAlign.TOP -> t + vPad
                VAlign.CENTER -> t + (b - t - height) / 2
                else -> b - vPad - height
            }
            canvas.save()
            canvas.clipRect(l, t, r, b)
            canvas.translate(contentLeft, top)
            layout.draw(canvas)
            canvas.restore()
            return
        }
        var text = if (cell.text.indexOf('\n') >= 0 || cell.text.indexOf('\r') >= 0) cell.text.replace("\r\n", " ").replace('\n', ' ').replace('\r', ' ') else cell.text
        var width = textPaint.measureText(text)
        val available = r - contentLeft - pad
        if (cell.kind == CellKind.NUMBER && width > available && extentLeft >= l && extentRight <= r) {
            // A number that does not fit shows #### like Excel. zh-CN: 放不下的数字像 Excel 一样显示 ####.
            val hash = textPaint.measureText("#")
            text = "#".repeat(max(1, (available / hash).toInt()))
            width = textPaint.measureText(text)
        }
        val x = when (align) {
            HAlign.RIGHT -> r - pad - paint.indent * INDENT_WIDTH * density - width
            HAlign.CENTER -> if (icon != null) contentLeft + (r - pad - contentLeft - width) / 2 else (l + r - width) / 2
            else -> contentLeft
        }
        val metrics = textPaint.fontMetrics
        val baseline = when (paint.vAlign) {
            VAlign.TOP -> t + vPad - metrics.ascent
            VAlign.CENTER -> (t + b) / 2 - (metrics.ascent + metrics.descent) / 2
            else -> b - vPad - metrics.descent
        }
        canvas.save()
        canvas.clipRect(if (align == HAlign.LEFT || align == HAlign.FILL) l else extentLeft, t, if (align == HAlign.RIGHT) r else extentRight, b)
        canvas.drawText(text, x, baseline, textPaint)
        canvas.restore()
    }

    private fun style(paint: CellPaint, link: Boolean) {
        textPaint.typeface = typeface(paint.font, paint.bold, paint.italic)
        textPaint.textSize = paint.points * DP_PER_POINT * density
        textPaint.color = paint.color ?: if (link) LINK else TEXT
        textPaint.isUnderlineText = paint.underline || (link && paint.color == null)
        textPaint.isStrikeThruText = paint.strike
    }

    private fun typeface(font: String?, bold: Boolean, italic: Boolean): Typeface {
        val style = when {
            bold && italic -> Typeface.BOLD_ITALIC
            bold -> Typeface.BOLD
            italic -> Typeface.ITALIC
            else -> Typeface.NORMAL
        }
        val name = font ?: DEFAULT_FONT
        if (typefaces.size > MAX_TYPEFACES) typefaces.clear()
        return typefaces.getOrPut("$name|$style") { Typeface.create(name, style) }
    }

    private fun layout(text: String, width: Int, paint: CellPaint, link: Boolean, align: Int): StaticLayout {
        val key = "$width|${paint.font}|${paint.points}|${paint.bold}|${paint.italic}|${paint.underline}|${paint.strike}|${paint.color}|$link|$align|$text"
        layouts.get(key)?.let { return it }
        val copy = TextPaint(textPaint)
        val alignment = when (align) {
            HAlign.CENTER -> Layout.Alignment.ALIGN_CENTER
            HAlign.RIGHT -> Layout.Alignment.ALIGN_OPPOSITE
            else -> Layout.Alignment.ALIGN_NORMAL
        }
        val layout = StaticLayout.Builder.obtain(text, 0, text.length, copy, width)
            .setAlignment(alignment)
            .setIncludePad(false)
            .setMaxLines(MAX_WRAP_LINES)
            .build()
        layouts.put(key, layout)
        return layout
    }

    private fun borders(canvas: Canvas, paint: CellPaint, l: Float, t: Float, r: Float, b: Float) {
        paint.top?.let { line(canvas, it, l, t, r, t, true) }
        paint.bottom?.let { line(canvas, it, l, b, r, b, true) }
        paint.left?.let { line(canvas, it, l, t, l, b, false) }
        paint.right?.let { line(canvas, it, r, t, r, b, false) }
    }

    private fun line(canvas: Canvas, border: BorderLine, x0: Float, y0: Float, x1: Float, y1: Float, horizontal: Boolean) {
        borderPaint.color = border.color
        borderPaint.pathEffect = when (border.dash) {
            1 -> dashed
            2 -> dotted
            else -> null
        }
        if (border.dash == 3) {
            borderPaint.strokeWidth = max(1f, 0.75f * density)
            val offset = density
            if (horizontal) {
                canvas.drawLine(x0, y0 - offset, x1, y1 - offset, borderPaint)
                canvas.drawLine(x0, y0 + offset, x1, y1 + offset, borderPaint)
            } else {
                canvas.drawLine(x0 - offset, y0, x1 - offset, y1, borderPaint)
                canvas.drawLine(x0 + offset, y0, x1 + offset, y1, borderPaint)
            }
        } else {
            borderPaint.strokeWidth = max(1f, border.width * density)
            canvas.drawLine(x0, y0, x1, y1, borderPaint)
        }
        borderPaint.pathEffect = null
    }

    private fun bar(canvas: Canvas, bar: RuleEvaluator.Bar, l: Float, t: Float, r: Float, b: Float) {
        val inset = density
        // Excel 2007 data bars run from 10% to 90% of the cell (the default minLength / maxLength), so the smallest
        // value still shows a bar. zh-CN: Excel 2007 数据条占单元格的 10% 到 90% (默认 minLength / maxLength), 最小值也有一段.
        val fraction = BAR_MIN + (BAR_MAX - BAR_MIN) * bar.fraction.toFloat().coerceIn(0f, 1f)
        val width = (r - l - 2 * inset) * fraction
        if (width <= 0f) return
        fillPaint.color = (bar.color and 0xFFFFFF) or BAR_ALPHA
        canvas.drawRect(l + inset, t + 2 * inset, l + inset + width, b - 2 * inset, fillPaint)
    }

    /**
     * Icon sets drawn as plain shapes by family: arrows turned from down (worst) to up (best), signal bars for ratings,
     * filled quarters, flags, and colored circles from red to green for the rest.
     * zh-CN: 图标集按族绘制为简单图形: 箭头从向下 (最差) 转到向上 (最好), 评级为信号条, 四分饼, 旗帜, 其余为从红到绿的彩色圆.
     */
    private fun icon(canvas: Canvas, icon: RuleEvaluator.Icon, x: Float, y: Float, size: Float) {
        val set = icon.set
        val count = set.firstOrNull()?.digitToIntOrNull()?.coerceAtLeast(2) ?: 3
        val index = icon.index.coerceIn(0, count - 1)
        val t = index.toFloat() / (count - 1)
        val cx = x + size / 2
        val cy = y + size / 2
        val radius = size / 2
        shapePaint.style = Paint.Style.FILL
        shapePaint.pathEffect = null
        when {
            set.contains("Arrows") -> {
                shapePaint.color = if (set.contains("Gray")) ICON_GRAY else ramp(t)
                val angle = Math.toRadians(-90.0 + 180.0 * t)
                arrow(canvas, cx, cy, radius * 0.95f, angle)
            }
            set.contains("Rating") -> {
                val bars = 4
                val filled = if (count == 5) index else index + 1
                val gap = size * 0.08f
                val barWidth = (size - gap * (bars - 1)) / bars
                for (i in 0 until bars) {
                    shapePaint.color = if (i < filled) ICON_RATING else ICON_EMPTY
                    val bx = x + i * (barWidth + gap)
                    val top = y + size * (1f - (i + 1).toFloat() / bars)
                    canvas.drawRect(bx, top, bx + barWidth, y + size, shapePaint)
                }
            }
            set.contains("Quarters") -> {
                shapePaint.color = ICON_QUARTER
                shapePaint.style = Paint.Style.STROKE
                shapePaint.strokeWidth = max(1f, size * 0.08f)
                canvas.drawCircle(cx, cy, radius * 0.9f, shapePaint)
                shapePaint.style = Paint.Style.FILL
                rect.set(cx - radius * 0.9f, cy - radius * 0.9f, cx + radius * 0.9f, cy + radius * 0.9f)
                canvas.drawArc(rect, -90f, 360f * t, true, shapePaint)
            }
            set.contains("Flags") -> {
                shapePaint.color = ramp(t)
                path.reset()
                path.moveTo(x + size * 0.2f, y + size * 0.1f)
                path.lineTo(x + size * 0.9f, y + size * 0.3f)
                path.lineTo(x + size * 0.2f, y + size * 0.5f)
                path.close()
                canvas.drawPath(path, shapePaint)
                shapePaint.color = ICON_GRAY
                canvas.drawRect(x + size * 0.15f, y + size * 0.1f, x + size * 0.25f, y + size * 0.95f, shapePaint)
            }
            set.contains("RedToBlack") -> {
                shapePaint.color = blend(ICON_BLACK, ICON_RED, t)
                canvas.drawCircle(cx, cy, radius * 0.85f, shapePaint)
            }
            set.contains("Signs") && index < count - 1 -> {
                shapePaint.color = ramp(t)
                path.reset()
                if (index == 0) {
                    path.moveTo(cx, y + size * 0.05f)
                    path.lineTo(x + size * 0.95f, cy)
                    path.lineTo(cx, y + size * 0.95f)
                    path.lineTo(x + size * 0.05f, cy)
                } else {
                    path.moveTo(cx, y + size * 0.08f)
                    path.lineTo(x + size * 0.95f, y + size * 0.9f)
                    path.lineTo(x + size * 0.05f, y + size * 0.9f)
                }
                path.close()
                canvas.drawPath(path, shapePaint)
            }
            set.startsWith("3Symbols") -> {
                val circled = set == "3Symbols"
                val color = ramp(t)
                if (circled) {
                    shapePaint.color = color
                    canvas.drawCircle(cx, cy, radius * 0.9f, shapePaint)
                }
                shapePaint.style = Paint.Style.STROKE
                shapePaint.strokeWidth = max(1f, size * 0.14f)
                shapePaint.strokeCap = Paint.Cap.ROUND
                shapePaint.color = if (circled) ICON_WHITE else color
                val k = radius * 0.4f
                when (index) {
                    0 -> {
                        canvas.drawLine(cx - k, cy - k, cx + k, cy + k, shapePaint)
                        canvas.drawLine(cx - k, cy + k, cx + k, cy - k, shapePaint)
                    }
                    count - 1 -> {
                        canvas.drawLine(cx - k, cy, cx - k * 0.2f, cy + k * 0.8f, shapePaint)
                        canvas.drawLine(cx - k * 0.2f, cy + k * 0.8f, cx + k, cy - k * 0.7f, shapePaint)
                    }
                    else -> {
                        canvas.drawLine(cx, cy - k, cx, cy + k * 0.3f, shapePaint)
                        canvas.drawPoint(cx, cy + k, shapePaint)
                    }
                }
                shapePaint.strokeCap = Paint.Cap.BUTT
            }
            else -> {
                shapePaint.color = if (set == "4TrafficLights" && index == 0) ICON_BLACK else ramp(if (set == "4TrafficLights") (index - 1f) / (count - 2) else t)
                canvas.drawCircle(cx, cy, radius * 0.85f, shapePaint)
            }
        }
        shapePaint.style = Paint.Style.FILL
    }

    /** An arrow pointing at [angle] (radians, 0 right, counter clockwise). zh-CN: 指向 [angle] 的箭头 (弧度, 0 为向右, 逆时针). */
    private fun arrow(canvas: Canvas, cx: Float, cy: Float, radius: Float, angle: Double) {
        val c = cos(angle).toFloat()
        val s = -sin(angle).toFloat()
        fun px(u: Float, v: Float) = cx + u * c - v * s
        fun py(u: Float, v: Float) = cy + u * s + v * c
        path.reset()
        path.moveTo(px(radius, 0f), py(radius, 0f))
        path.lineTo(px(0f, radius * 0.9f), py(0f, radius * 0.9f))
        path.lineTo(px(0f, radius * 0.35f), py(0f, radius * 0.35f))
        path.lineTo(px(-radius, radius * 0.35f), py(-radius, radius * 0.35f))
        path.lineTo(px(-radius, -radius * 0.35f), py(-radius, -radius * 0.35f))
        path.lineTo(px(0f, -radius * 0.35f), py(0f, -radius * 0.35f))
        path.lineTo(px(0f, -radius * 0.9f), py(0f, -radius * 0.9f))
        path.close()
        canvas.drawPath(path, shapePaint)
    }

    private fun ramp(t: Float): Int = if (t <= 0.5f) blend(ICON_RED, ICON_YELLOW, t * 2) else blend(ICON_YELLOW, ICON_GREEN, (t - 0.5f) * 2)

    private fun blend(from: Int, to: Int, t: Float): Int {
        val u = t.coerceIn(0f, 1f)
        fun channel(shift: Int): Int {
            val a = (from shr shift) and 0xFF
            val b = (to shr shift) and 0xFF
            return (a + (b - a) * u).toInt() and 0xFF
        }
        return (0xFF shl 24) or (channel(16) shl 16) or (channel(8) shl 8) or channel(0)
    }

    private fun selection(canvas: Canvas, g: GridGeometry, state: GridState, highlightRow: Boolean) {
        val selected = state.selection ?: return
        val frame = g.frame
        if (selected.row > frame.rows || selected.column > frame.columns) return
        val sx = state.scrollX
        val sy = state.scrollY
        if (state.anchor != null && !highlightRow) {
            range(canvas, g, state)
            return
        }
        val merge = frame.mergeAt(selected.row, selected.column)
        val firstRow = merge?.firstRow ?: selected.row
        val lastRow = merge?.lastRow ?: selected.row
        val firstColumn = merge?.firstColumn ?: selected.column
        val lastColumn = merge?.lastColumn ?: selected.column
        val t = g.rowY(firstRow, sy)
        val b = g.rowY(lastRow, sy) + frame.rowAxis.size(lastRow)
        val clipTop = if (firstRow > g.freezeRows) g.header + g.frozenHeight else g.header
        canvas.save()
        if (highlightRow) {
            canvas.clipRect(g.rowHeader, clipTop, g.width.toFloat(), g.height.toFloat())
            fillPaint.color = ROW_HIGHLIGHT
            val right = min(g.width.toFloat(), g.columnX(frame.columns, sx) + frame.columnAxis.size(frame.columns))
            canvas.drawRect(g.rowHeader, t, right, b, fillPaint)
        } else {
            val l = g.columnX(firstColumn, sx)
            val r = g.columnX(lastColumn, sx) + frame.columnAxis.size(lastColumn)
            val clipLeft = if (firstColumn > g.freezeColumns) g.rowHeader + g.frozenWidth else g.rowHeader
            canvas.clipRect(clipLeft, clipTop, g.width.toFloat(), g.height.toFloat())
            borderPaint.pathEffect = null
            borderPaint.color = SELECTION
            borderPaint.strokeWidth = 2f * density
            canvas.drawRect(l, t, r, b, borderPaint)
        }
        canvas.restore()
    }

    /**
     * The selected range while editing (roadmap P3.3): a light fill, its outline and the active cell's outline. A range
     * across the frozen edge is drawn in each pane it covers.
     * zh-CN: 编辑时的所选区域 (路线图 P3.3): 浅色填充, 区域外框与活动单元格外框. 跨越冻结边线的区域在其覆盖的每个窗格中分别绘制.
     */
    private fun range(canvas: Canvas, g: GridGeometry, state: GridState) {
        val frame = g.frame
        val range = state.range() ?: return
        val sx = state.scrollX
        val sy = state.scrollY
        val lastRow = min(range.lastRow, frame.rows)
        val lastColumn = min(range.lastColumn, frame.columns)
        if (range.firstRow > lastRow || range.firstColumn > lastColumn) return
        val panesX = listOf(1 to g.freezeColumns, g.freezeColumns + 1 to frame.columns)
        val panesY = listOf(1 to g.freezeRows, g.freezeRows + 1 to frame.rows)
        for ((columnFrom, columnTo) in panesX) {
            val c0 = max(range.firstColumn, columnFrom)
            val c1 = min(lastColumn, columnTo)
            if (c0 > c1) continue
            for ((rowFrom, rowTo) in panesY) {
                val r0 = max(range.firstRow, rowFrom)
                val r1 = min(lastRow, rowTo)
                if (r0 > r1) continue
                val l = g.columnX(c0, sx)
                val r = g.columnX(c1, sx) + frame.columnAxis.size(c1)
                val t = g.rowY(r0, sy)
                val b = g.rowY(r1, sy) + frame.rowAxis.size(r1)
                canvas.save()
                canvas.clipRect(
                    if (c0 > g.freezeColumns) g.rowHeader + g.frozenWidth else g.rowHeader,
                    if (r0 > g.freezeRows) g.header + g.frozenHeight else g.header,
                    if (c1 <= g.freezeColumns && g.freezeColumns > 0) g.rowHeader + g.frozenWidth else g.width.toFloat(),
                    if (r1 <= g.freezeRows && g.freezeRows > 0) g.header + g.frozenHeight else g.height.toFloat(),
                )
                fillPaint.color = RANGE_FILL
                canvas.drawRect(l, t, r, b, fillPaint)
                borderPaint.pathEffect = null
                borderPaint.color = SELECTION
                borderPaint.strokeWidth = 2f * density
                // Only the sides on the range's own edge. zh-CN: 只画位于区域自身边缘的边.
                if (c0 == range.firstColumn) canvas.drawLine(l, t, l, b, borderPaint)
                if (c1 == lastColumn) canvas.drawLine(r, t, r, b, borderPaint)
                if (r0 == range.firstRow) canvas.drawLine(l, t, r, t, borderPaint)
                if (r1 == lastRow) canvas.drawLine(l, b, r, b, borderPaint)
                canvas.restore()
            }
        }
        val active = state.selection ?: return
        val merge = frame.mergeAt(active.row, active.column)
        val ar0 = merge?.firstRow ?: active.row
        val ar1 = merge?.lastRow ?: active.row
        val ac0 = merge?.firstColumn ?: active.column
        val ac1 = merge?.lastColumn ?: active.column
        canvas.save()
        canvas.clipRect(
            if (ac0 > g.freezeColumns) g.rowHeader + g.frozenWidth else g.rowHeader,
            if (ar0 > g.freezeRows) g.header + g.frozenHeight else g.header,
            g.width.toFloat(),
            g.height.toFloat(),
        )
        borderPaint.strokeWidth = density
        canvas.drawRect(g.columnX(ac0, sx), g.rowY(ar0, sy), g.columnX(ac1, sx) + frame.columnAxis.size(ac1), g.rowY(ar1, sy) + frame.rowAxis.size(ar1), borderPaint)
        canvas.restore()
    }

    private fun headers(canvas: Canvas, g: GridGeometry, state: GridState, highlightRow: Boolean) {
        val frame = g.frame
        val sx = state.scrollX
        val sy = state.scrollY
        val w = g.width.toFloat()
        val h = g.height.toFloat()
        val selected = state.selection
        val range = if (state.anchor != null && !highlightRow) state.range() else null
        fillPaint.color = HEADER
        canvas.drawRect(0f, 0f, w, g.header, fillPaint)
        canvas.drawRect(0f, g.header, g.rowHeader, h, fillPaint)
        val metrics = headerPaint.fontMetrics
        val baseline = g.header / 2 - (metrics.ascent + metrics.descent) / 2
        // Column header bar: frozen columns, then the scrolled ones. zh-CN: 列标题栏: 先冻结列, 再滚动列.
        canvas.save()
        canvas.clipRect(g.rowHeader, 0f, w, g.header)
        val scrolledFrom = max(g.freezeColumns + 1, frame.columnAxis.indexAt(g.frozenWidth + sx))
        val scrolledTo = min(frame.columns, frame.columnAxis.indexAt(g.bodyWidth + sx))
        val columns = (1..g.freezeColumns) + (scrolledFrom..scrolledTo)
        for (c in columns) {
            val l = g.columnX(c, sx)
            val r = l + frame.columnAxis.size(c)
            if (r - l <= 0f) continue
            canvas.save()
            canvas.clipRect(max(l, if (c > g.freezeColumns) g.rowHeader + g.frozenWidth else g.rowHeader), 0f, r, g.header)
            if (if (range != null) c in range.firstColumn..range.lastColumn else selected != null && !highlightRow && selected.column == c) {
                fillPaint.color = HEADER_SELECTED
                canvas.drawRect(l, 0f, r, g.header, fillPaint)
            }
            val title = frame.titles?.getOrNull(c - 1)
            headerPaint.typeface = if (title != null) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
            val label = title ?: Ranges.columnLetters(c)
            val sort = frame.sort
            val sortSpace = if (sort != null && sort.column == c) SORT_MARK * density + 2f * density else 0f
            canvas.drawText(label, (l + r - sortSpace) / 2, baseline, headerPaint)
            if (sortSpace > 0f && sort != null) {
                val m = SORT_MARK * density
                val cx = r - m / 2 - 3f * density
                val cy = g.header / 2
                path.reset()
                if (sort.ascending) {
                    path.moveTo(cx, cy - m / 3)
                    path.lineTo(cx + m / 2, cy + m / 3)
                    path.lineTo(cx - m / 2, cy + m / 3)
                } else {
                    path.moveTo(cx - m / 2, cy - m / 3)
                    path.lineTo(cx + m / 2, cy - m / 3)
                    path.lineTo(cx, cy + m / 3)
                }
                path.close()
                shapePaint.style = Paint.Style.FILL
                shapePaint.color = SELECTION
                canvas.drawPath(path, shapePaint)
            }
            canvas.restore()
            canvas.drawLine(r, 0f, r, g.header, gridPaint)
        }
        canvas.restore()
        // Row number column. zh-CN: 行号列.
        canvas.save()
        canvas.clipRect(0f, g.header, g.rowHeader, h)
        headerPaint.typeface = Typeface.DEFAULT
        val rowFrom = max(g.freezeRows + 1, frame.rowAxis.indexAt(g.frozenHeight + sy))
        val rowTo = min(frame.rows, frame.rowAxis.indexAt(g.bodyHeight + sy))
        val rowList = (1..g.freezeRows) + (rowFrom..rowTo)
        val rowBaseline = -(metrics.ascent + metrics.descent) / 2
        for (r in rowList) {
            val t = g.rowY(r, sy)
            val b = t + frame.rowAxis.size(r)
            if (b - t <= 0f) continue
            canvas.save()
            canvas.clipRect(0f, max(t, if (r > g.freezeRows) g.header + g.frozenHeight else g.header), g.rowHeader, b)
            if (if (range != null) r in range.firstRow..range.lastRow else selected != null && selected.row == r) {
                fillPaint.color = HEADER_SELECTED
                canvas.drawRect(0f, t, g.rowHeader, b, fillPaint)
            }
            canvas.drawText(frame.sourceRow(r).toString(), g.rowHeader / 2, (t + b) / 2 + rowBaseline, headerPaint)
            canvas.restore()
            canvas.drawLine(0f, b, g.rowHeader, b, gridPaint)
        }
        canvas.restore()
        fillPaint.color = HEADER_CORNER
        canvas.drawRect(0f, 0f, g.rowHeader, g.header, fillPaint)
        borderPaint.pathEffect = null
        borderPaint.color = HEADER_LINE
        borderPaint.strokeWidth = density
        canvas.drawLine(0f, g.header, w, g.header, borderPaint)
        canvas.drawLine(g.rowHeader, 0f, g.rowHeader, h, borderPaint)
    }

    companion object {

        /** How the viewer draws its cells. zh-CN: 查看器绘制单元格的方式. */
        private val VIEWER_LOOK = GridLook()

        const val CELL_PADDING = 3f

        const val INDENT_WIDTH = 9f

        const val ICON_SIZE = 14f

        const val DP_PER_POINT = 4f / 3f

        const val DEFAULT_FONT = "sans-serif"

        /** Columns text may overflow into or come from. zh-CN: 文本至多溢出 (或来自) 的列数. */
        private const val OVERFLOW_COLUMNS = 10

        private const val MAX_WRAP_LINES = 50

        private const val LAYOUT_CACHE = 256

        private const val MAX_TYPEFACES = 64

        private const val COMMENT_MARK = 6f

        private const val SORT_MARK = 8f

        const val THUMB_WIDTH = 6f

        const val THUMB_LENGTH = 48f

        /** The thumb shows when the rows are more than this many screens. zh-CN: 行数超过这么多屏时显示滑块. */
        private const val THUMB_SCREENS = 4

        private const val PAGE = 0xFFF8F9FA.toInt()

        private const val GRID_LINE = 0xFFE2E3E3.toInt()

        private const val TEXT = 0xFF000000.toInt()

        private const val LINK = 0xFF0B57D0.toInt()

        private const val HEADER = 0xFFF1F3F4.toInt()

        private const val HEADER_CORNER = 0xFFE8EAED.toInt()

        private const val HEADER_SELECTED = 0xFFD3E3FD.toInt()

        private const val HEADER_TEXT = 0xFF444746.toInt()

        private const val HEADER_LINE = 0xFFC4C7C5.toInt()

        private const val FREEZE_LINE = 0xFFB0B4B8.toInt()

        const val SELECTION = 0xFF1A73E8.toInt()

        private const val ROW_HIGHLIGHT = 0x331A73E8

        private const val RANGE_FILL = 0x221A73E8

        private const val COMMENT = 0xFFD93025.toInt()

        private const val THUMB = 0x99606368.toInt()

        private const val BAR_ALPHA = 0xC0000000.toInt()

        private const val BAR_MIN = 0.1f

        private const val BAR_MAX = 0.9f

        private const val ICON_RED = 0xFFD93025.toInt()

        private const val ICON_YELLOW = 0xFFF9AB00.toInt()

        private const val ICON_GREEN = 0xFF1E8E3E.toInt()

        private const val ICON_GRAY = 0xFF80868B.toInt()

        private const val ICON_BLACK = 0xFF202124.toInt()

        private const val ICON_WHITE = 0xFFFFFFFF.toInt()

        private const val ICON_RATING = 0xFF3C4043.toInt()

        private const val ICON_EMPTY = 0xFFDADCE0.toInt()

        private const val ICON_QUARTER = 0xFF3C4043.toInt()

    }

}

/**
 * One horizontal band of rows for [GridPainter.drawArea]: display rows [first] .. [last] clipped to [top] .. [bottom]
 * (canvas pixels), moved by [dy] from content to canvas.
 * zh-CN: [GridPainter.drawArea] 的一个横带: 显示行 [first] .. [last], 裁剪到 [top] .. [bottom] (画布像素), 以 [dy] 从内容坐标移到画布坐标.
 */
internal class GridBand(val first: Int, val last: Int, val top: Float, val bottom: Float, val dy: Double)

/**
 * How [GridPainter.drawArea] draws: [gridLines], the [background] of the cells (ARGB; the viewer's white by default)
 * and, offscreen only, [headings] with a column letter bar [header] pixels high and a row number column [rowHeader]
 * pixels wide.
 * zh-CN: [GridPainter.drawArea] 的绘制方式: 网格线 [gridLines], 单元格底色 [background] (ARGB; 默认为查看器的白色), 以及仅离屏使用的行列表头
 * [headings]: 高 [header] 像素的列字母栏与宽 [rowHeader] 像素的行号列.
 */
internal class GridLook(
    val gridLines: Boolean = true,
    val background: Int = WHITE,
    val headings: Boolean = false,
    val header: Float = 0f,
    val rowHeader: Float = 0f,
) {

    companion object {

        const val WHITE = 0xFFFFFFFF.toInt()

    }

}
