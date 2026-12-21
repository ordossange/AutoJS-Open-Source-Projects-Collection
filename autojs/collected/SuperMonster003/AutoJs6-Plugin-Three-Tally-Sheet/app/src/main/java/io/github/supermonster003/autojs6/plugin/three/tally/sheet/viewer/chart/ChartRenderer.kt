package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PointF
import android.graphics.RectF
import android.graphics.Typeface
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartGroup
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSeries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * What [ChartRenderer.draw] placed, in canvas pixels: the [title], the legend swatches, the [plot] rectangle with its
 * value scale ([values]; [xValues] for scatter and bubble), the number of [categories] (going up the plot for
 * [horizontal] bars) and, for pie, doughnut and radar, the circle at ([centerX], [centerY]) with [radius].
 * zh-CN: [ChartRenderer.draw] 放置的内容, 单位为画布像素: 标题 [title], 图例色块, 绘图区 [plot] 及其数值刻度 ([values]; scatter 与 bubble
 * 另有 [xValues]), 分类数 [categories] ([horizontal] 条形图中自下而上), 以及 pie, doughnut 与 radar 的圆心 ([centerX], [centerY]) 与
 * 半径 [radius].
 */
internal data class ChartLayout(
    val frame: RectF,
    val title: RectF? = null,
    val legend: List<LegendItem> = emptyList(),
    val plot: RectF = RectF(),
    val values: ChartScale? = null,
    val xValues: ChartScale? = null,
    val categories: Int = 0,
    val horizontal: Boolean = false,
    /** The points sit on the category ticks, the first and last at the plot edges ([ChartAxis.midCat], Q162). zh-CN: 数据点落在分类刻度上, 首尾两点在绘图区边缘 ([ChartAxis.midCat], Q162). */
    val midCat: Boolean = false,
    val centerX: Float = 0f,
    val centerY: Float = 0f,
    val radius: Float = 0f,
)

/** One legend entry: its text, color (0xAARRGGBB) and swatch. zh-CN: 一个图例项: 文本, 颜色 (0xAARRGGBB) 与色块. */
internal data class LegendItem(val label: String, val color: Int, val swatch: RectF)

/**
 * Draws a [ChartModel] with `android.graphics` only (roadmap P8.5, D249), so it runs on any thread and onto any
 * canvas: the float layer of the viewer ([ChartCache]), an offscreen bitmap ([render]) and the render-to-image of
 * roadmap P10. Sizes follow [density] (pixels per dp, 1 dp = 1/96 inch, the unit of the sheet): text is 9 pt and
 * titles 14 pt, as in Excel.
 *
 * It draws the title, the legend (top, bottom, left, right), category and value axes with rounded ticks that keep the
 * min / max of the model, gridlines, data labels, series colors (the Office palette for a series without its own,
 * D248), stacking and percent stacking, smoothed lines and markers, the doughnut hole and bubble sizes; a combination
 * chart draws its groups one over another on the axes of the first group. It does not draw 3-D effects (a 3-D chart is
 * drawn as its 2-D type), gradient or pattern fills, trendlines, error bars or a secondary axis (secondary groups use
 * the primary scale). The points are the [ChartData.points][io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData.points]
 * of the model: the caller fills empty caches from the cells first. An unsupported model is drawn as a placeholder
 * with what made it unsupported and its title. One renderer per thread (paints are reused).
 * zh-CN: 只用 `android.graphics` 绘制 [ChartModel] (路线图 P8.5, D249), 因此可在任意线程, 画到任意画布: 查看器的浮动层 ([ChartCache]),
 * 离屏位图 ([render]) 以及路线图 P10 的渲染为图片. 尺寸按 [density] (每 dp 的像素数, 1 dp = 1/96 英寸, 即工作表的单位) 计算: 文字 9 磅,
 * 标题 14 磅, 与 Excel 相同.
 *
 * 绘制标题, 图例 (上下左右), 分类轴与数值轴 (刻度自动取整, 保留模型的 min / max), 网格线, 数据标签, 系列颜色 (系列无自身颜色时用 Office 调色板,
 * D248), 堆叠与百分比堆叠, 折线的平滑与标记, 圆环孔径与气泡大小; 组合图在第一组的坐标轴上逐组叠画. 不画三维效果 (三维图表按二维类型画), 渐变与
 * 图案填充, 趋势线, 误差线与次坐标轴 (次坐标轴的组使用主轴刻度). 数据点取模型的 `ChartData.points`: 调用方先从单元格补齐空缓存. 不支持的模型画成
 * 占位框, 显示不支持的原因与标题. 每个线程一个渲染器 (画笔会复用).
 */
internal class ChartRenderer(private val density: Float) {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }

    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    private val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = pt(TEXT_PT)
        color = TEXT
    }

    private val heading = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = pt(TITLE_PT)
        color = TEXT
        typeface = Typeface.DEFAULT_BOLD
    }

    private val path = Path()

    private val gap = dp(GAP_DP)

    private val lineWidth = pt(LINE_PT)

    private val markerRadius = pt(MARKER_PT) / 2

    /** [model] on a new bitmap of [width] x [height] pixels. zh-CN: 把 [model] 画到 [width] x [height] 像素的新位图上. */
    fun render(model: ChartModel, width: Int, height: Int): Bitmap {
        val bitmap = Bitmap.createBitmap(width.coerceAtLeast(1), height.coerceAtLeast(1), Bitmap.Config.ARGB_8888)
        draw(Canvas(bitmap), model, 0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat())
        return bitmap
    }

    /**
     * Draws [model] into the rectangle from ([left], [top]) to ([right], [bottom]) of [canvas], clipped to it.
     * zh-CN: 把 [model] 画到 [canvas] 上从 ([left], [top]) 到 ([right], [bottom]) 的矩形中, 并裁剪到该矩形.
     */
    fun draw(canvas: Canvas, model: ChartModel, left: Float, top: Float, right: Float, bottom: Float): ChartLayout {
        val frame = RectF(left, top, right, bottom)
        val saved = canvas.save()
        try {
            canvas.clipRect(frame)
            fill.color = if (model.supported) BACKGROUND else PLACEHOLDER
            canvas.drawRect(frame, fill)
            val layout = if (model.supported) chart(canvas, model, frame) else placeholder(canvas, model, frame)
            val half = dp(1f) / 2
            stroke.color = BORDER
            stroke.strokeWidth = dp(1f)
            canvas.drawRect(frame.left + half, frame.top + half, frame.right - half, frame.bottom - half, stroke)
            return layout
        } finally {
            canvas.restoreToCount(saved)
        }
    }

    // Placeholder. zh-CN: 占位框.

    private fun placeholder(canvas: Canvas, model: ChartModel, frame: RectF): ChartLayout {
        val width = frame.width() - 2 * dp(PAD_DP)
        val what = model.unsupported.joinToString(", ").ifEmpty { model.type }
        val name = model.title?.takeIf { it.isNotBlank() } ?: model.name?.takeIf { it.isNotBlank() }
        val lines = listOfNotNull(name?.let { heading to it }, text to what)
        var y = frame.centerY() - lines.sumOf { it.first.fontSpacing.toDouble() }.toFloat() / 2
        var titleRect: RectF? = null
        for ((paint, line) in lines) {
            val shown = fit(line, paint, width)
            if (paint === heading) {
                val w = paint.measureText(shown)
                titleRect = RectF(frame.centerX() - w / 2, y, frame.centerX() + w / 2, y + paint.fontSpacing)
            }
            centered(canvas, shown, frame.centerX(), y - paint.ascent(), paint)
            y += paint.fontSpacing
        }
        return ChartLayout(frame, titleRect)
    }

    // Frame, title and legend. zh-CN: 外框, 标题与图例.

    private fun chart(canvas: Canvas, model: ChartModel, frame: RectF): ChartLayout {
        val pad = dp(PAD_DP)
        val area = RectF(frame.left + pad, frame.top + pad, frame.right - pad, frame.bottom - pad)
        var titleRect: RectF? = null
        val title = model.title?.takeIf { it.isNotBlank() }
        if (title != null && area.height() > heading.fontSpacing * 2) {
            val shown = fit(title, heading, area.width())
            val w = heading.measureText(shown)
            titleRect = RectF(area.centerX() - w / 2, area.top, area.centerX() + w / 2, area.top + heading.fontSpacing)
            centered(canvas, shown, area.centerX(), area.top - heading.ascent(), heading)
            area.top += heading.fontSpacing + gap
        }
        val legend = legend(canvas, model, area)
        val first = model.groups.firstOrNull()
        val plot = when {
            first == null || area.width() < dp(MIN_PLOT_DP) || area.height() < dp(MIN_PLOT_DP) -> ChartLayout(frame, plot = RectF(area))
            first.type in ChartModel.ROUND_TYPES -> round(canvas, model, first, area, frame)
            first.type == XlsxContract.CHART_TYPE_RADAR -> radar(canvas, model, area, frame)
            first.type in ChartModel.XY_TYPES -> xy(canvas, model, area, frame)
            else -> category(canvas, model, area, frame)
        }
        return plot.copy(title = titleRect, legend = legend)
    }

    private class Entry(val label: String, val color: Int, val line: Boolean)

    /** Categories with their point colors for pie and doughnut, the series otherwise. zh-CN: pie 与 doughnut 为各分类及其数据点颜色, 其余为各系列. */
    private fun entries(model: ChartModel): List<Entry> {
        val first = model.groups.firstOrNull() ?: return emptyList()
        if (first.type in ChartModel.ROUND_TYPES) {
            val series = first.series.firstOrNull() ?: return emptyList()
            val labels = series.categories?.let { data -> data.points.map { ChartScale.label(it, data.formatCode) } }.orEmpty()
            return (0 until series.values.points.size).map { i ->
                Entry(labels.getOrNull(i)?.takeIf { it.isNotEmpty() } ?: (i + 1).toString(), pointColor(model, first, series, 0, i), false)
            }
        }
        val entries = ArrayList<Entry>()
        for (group in model.groups) {
            for (series in group.series) {
                val i = entries.size
                entries += Entry(seriesName(series, i), seriesColor(model, series, i), group.type in LINE_TYPES)
            }
        }
        return entries
    }

    /** Draws the legend at its side of [area] and takes its room from [area]. zh-CN: 在 [area] 的相应一侧绘制图例, 并从 [area] 中扣除其空间. */
    private fun legend(canvas: Canvas, model: ChartModel, area: RectF): List<LegendItem> {
        val position = model.legend ?: return emptyList()
        val entries = entries(model)
        if (entries.isEmpty()) return emptyList()
        val lineHeight = text.fontSpacing * LEGEND_LINE
        val widths = entries.map { swatchWidth(it) + gap + text.measureText(it.label) }
        val items = ArrayList<LegendItem>()
        when (position) {
            XlsxContract.CHART_LEGEND_LEFT, XlsxContract.CHART_LEGEND_RIGHT -> {
                val width = min(widths.max(), area.width() * LEGEND_SIDE)
                val rows = min(entries.size, floor(area.height() / lineHeight).toInt())
                if (rows <= 0 || width <= dp(SWATCH_DP)) return emptyList()
                val x = if (position == XlsxContract.CHART_LEGEND_LEFT) area.left else area.right - width
                var y = area.centerY() - rows * lineHeight / 2
                for (k in 0 until rows) {
                    items += item(canvas, entries[k], x, y, width, lineHeight)
                    y += lineHeight
                }
                if (position == XlsxContract.CHART_LEGEND_LEFT) area.left += width + dp(PAD_DP) else area.right -= width + dp(PAD_DP)
            }
            else -> {
                val itemGap = dp(LEGEND_GAP_DP)
                val rows = ArrayList<List<Int>>()
                var row = ArrayList<Int>()
                var used = 0f
                for (k in entries.indices) {
                    val w = min(widths[k], area.width())
                    if (row.isNotEmpty() && used + itemGap + w > area.width()) {
                        rows += row
                        row = ArrayList()
                        used = 0f
                    }
                    used += (if (row.isEmpty()) 0f else itemGap) + w
                    row += k
                }
                if (row.isNotEmpty()) rows += row
                val shown = rows.take(max(1, floor(area.height() * LEGEND_BAND / lineHeight).toInt()))
                val height = shown.size * lineHeight
                var y = if (position == XlsxContract.CHART_LEGEND_TOP) area.top else area.bottom - height
                for (line in shown) {
                    val total = line.sumOf { min(widths[it], area.width()).toDouble() }.toFloat() + itemGap * (line.size - 1)
                    var x = area.centerX() - total / 2
                    for (k in line) {
                        val w = min(widths[k], area.width())
                        items += item(canvas, entries[k], x, y, w, lineHeight)
                        x += w + itemGap
                    }
                    y += lineHeight
                }
                if (position == XlsxContract.CHART_LEGEND_TOP) area.top += height + gap else area.bottom -= height + gap
            }
        }
        return items
    }

    private fun swatchWidth(entry: Entry): Float = dp(SWATCH_DP) * (if (entry.line) 2 else 1)

    private fun item(canvas: Canvas, entry: Entry, x: Float, y: Float, width: Float, lineHeight: Float): LegendItem {
        val size = dp(SWATCH_DP)
        val cy = y + lineHeight / 2
        val swatch = RectF(x, cy - size / 2, x + swatchWidth(entry), cy + size / 2)
        if (entry.line) {
            stroke.color = entry.color
            stroke.strokeWidth = lineWidth
            canvas.drawLine(swatch.left, cy, swatch.right, cy, stroke)
            fill.color = entry.color
            canvas.drawCircle(swatch.centerX(), cy, markerRadius, fill)
        } else {
            fill.color = entry.color
            canvas.drawRect(swatch, fill)
        }
        val label = fit(entry.label, text, width - swatch.width() - gap)
        canvas.drawText(label, swatch.right + gap, cy - (text.ascent() + text.descent()) / 2, text)
        return LegendItem(entry.label, entry.color, swatch)
    }

    // Category plots: column, bar, line, area. zh-CN: 分类绘图: column, bar, line, area.

    /** A point of a series from [from] to [to] (bars and areas start at [from]). zh-CN: 系列中从 [from] 到 [to] 的一个数据点 (柱与面积从 [from] 开始). */
    private class Span(val from: Double, val to: Double)

    /**
     * The category axis and value scale: categories go right (or up for [horizontal] bars) in slots of equal size. With
     * [midCat] the slots are centered on the points and the first and last points sit on the plot edges (Q162).
     * zh-CN: 分类轴与数值刻度: 各分类按等宽的槽向右 ([horizontal] 条形图向上) 排列. [midCat] 时各槽以数据点为中心, 首尾两点落在绘图区边缘 (Q162).
     */
    private class CategoryFrame(val plot: RectF, val count: Int, val scale: ChartScale, val horizontal: Boolean, val midCat: Boolean = false) {

        val slot: Float = (if (horizontal) plot.height() else plot.width()) / (if (midCat) count - 1 else count)

        private val shift: Float = if (midCat) -0.5f else 0f

        /** The position [fraction] of the way through slot [i] along the category axis. zh-CN: 沿分类轴第 [i] 个槽内 [fraction] 处的位置. */
        fun along(i: Int, fraction: Float): Float =
            if (horizontal) plot.bottom - slot * (i + fraction + shift) else plot.left + slot * (i + fraction + shift)

        fun value(v: Double): Float {
            val f = scale.fraction(v).toFloat()
            return if (horizontal) plot.left + f * plot.width() else plot.bottom - f * plot.height()
        }

        fun point(i: Int, v: Double): PointF = if (horizontal) PointF(value(v), along(i, 0.5f)) else PointF(along(i, 0.5f), value(v))

        fun bar(i: Int, a: Float, b: Float, from: Double, to: Double): RectF {
            val p = along(i, a)
            val q = along(i, b)
            val u = value(from)
            val v = value(to)
            return if (horizontal) RectF(min(u, v), min(p, q), max(u, v), max(p, q)) else RectF(min(p, q), min(u, v), max(p, q), max(u, v))
        }

    }

    private fun category(canvas: Canvas, model: ChartModel, area: RectF, frame: RectF): ChartLayout {
        val groups = model.groups.filter { it.type !in ChartModel.ROUND_TYPES && it.type != XlsxContract.CHART_TYPE_RADAR }
        val horizontal = groups.first().type == XlsxContract.CHART_TYPE_BAR
        val count = max(1, categoryCount(groups))
        val labels = categoryLabels(groups, count)
        val xAxis = model.x ?: CATEGORY_AXIS
        val yAxis = model.y ?: VALUE_AXIS
        val spans = groups.map { spans(it, count) }
        val percent = groups.any { stackingOf(it) == ChartStacking.PERCENT }
        var lo = Double.POSITIVE_INFINITY
        var hi = Double.NEGATIVE_INFINITY
        groups.forEachIndexed { g, group ->
            val stacked = stackingOf(group) != ChartStacking.NONE
            for (list in spans[g]) for (span in list) {
                if (span == null) continue
                lo = min(lo, span.to)
                hi = max(hi, span.to)
                if (stacked) {
                    lo = min(lo, span.from)
                    hi = max(hi, span.from)
                }
            }
        }
        val length = if (horizontal) area.width() else area.height()
        val scale = ChartScale.nice(lo, hi, yAxis.min, yAxis.max, ticksFor(length, horizontal), pad = !percent)
        val asPercent = percent || model.series.firstOrNull()?.values?.formatCode?.contains('%') == true
        val valueLabels = if (yAxis.visible) scale.ticks.map { ChartScale.tick(it, scale.step, asPercent) } else emptyList()
        val valueWidth = valueLabels.maxOfOrNull { text.measureText(it) } ?: 0f
        val textHeight = text.fontSpacing
        val plot: RectF
        if (!horizontal) {
            var left = area.left
            if (yAxis.title != null) left += textHeight + gap
            if (valueLabels.isNotEmpty()) left += valueWidth + gap
            var bottom = area.bottom
            if (xAxis.title != null) bottom -= textHeight + gap
            if (xAxis.visible) bottom -= textHeight + gap
            plot = RectF(left, area.top + textHeight / 2, area.right - gap, bottom)
        } else {
            val categoryWidth = if (xAxis.visible) min(labels.maxOf { text.measureText(it) }, area.width() * CATEGORY_SIDE) else 0f
            var left = area.left
            if (xAxis.title != null) left += textHeight + gap
            if (categoryWidth > 0) left += categoryWidth + gap
            var bottom = area.bottom
            if (yAxis.title != null) bottom -= textHeight + gap
            if (valueLabels.isNotEmpty()) bottom -= textHeight + gap
            plot = RectF(left, area.top + gap, area.right - max(gap, valueWidth / 2), bottom)
        }
        // midCat puts the points on the axis ends; bars keep their slots, as a bar cut in half reads badly (Q162).
        // zh-CN: midCat 把数据点放在坐标轴两端; 柱形保持各自的槽, 因为被切掉一半的柱不易阅读 (Q162).
        val midCat = yAxis.midCat && count > 1 && groups.none { it.type == XlsxContract.CHART_TYPE_COLUMN || it.type == XlsxContract.CHART_TYPE_BAR }
        val layout = ChartLayout(frame, plot = plot, values = scale, categories = count, horizontal = horizontal, midCat = midCat)
        if (plot.width() < dp(MIN_PLOT_DP) || plot.height() < dp(MIN_PLOT_DP)) return layout
        val f = CategoryFrame(plot, count, scale, horizontal, midCat)

        // Gridlines. zh-CN: 网格线.
        stroke.color = GRID
        stroke.strokeWidth = dp(1f)
        if (yAxis.gridlines) {
            for (t in scale.ticks) {
                val p = f.value(t)
                if (horizontal) canvas.drawLine(p, plot.top, p, plot.bottom, stroke) else canvas.drawLine(plot.left, p, plot.right, p, stroke)
            }
        }
        if (xAxis.gridlines) {
            // Between categories, or on the points with midCat. zh-CN: 位于分类之间, midCat 时位于数据点上.
            for (i in 0..(if (midCat) count - 1 else count)) {
                val p = f.along(i, if (midCat) 0.5f else 0f)
                if (horizontal) canvas.drawLine(plot.left, p, plot.right, p, stroke) else canvas.drawLine(p, plot.top, p, plot.bottom, stroke)
            }
        }

        // Series, group by group. zh-CN: 系列, 逐组绘制.
        val starts = seriesStarts(model)
        groups.forEachIndexed { g, group ->
            val start = starts[model.groups.indexOf(group)]
            when (group.type) {
                XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR -> bars(canvas, model, f, group, spans[g], start)
                XlsxContract.CHART_TYPE_AREA -> areas(canvas, model, f, group, spans[g], start)
                else -> lines(canvas, model, f, group, spans[g], start)
            }
        }

        // Axis line, labels and titles. zh-CN: 轴线, 标签与标题.
        if (xAxis.visible) {
            stroke.color = AXIS
            stroke.strokeWidth = dp(1f)
            val base = f.value(scale.base)
            if (horizontal) canvas.drawLine(base, plot.top, base, plot.bottom, stroke) else canvas.drawLine(plot.left, base, plot.right, base, stroke)
            categoryLabels(canvas, f, labels)
        }
        if (valueLabels.isNotEmpty()) {
            scale.ticks.forEachIndexed { k, t ->
                val p = f.value(t)
                if (horizontal) {
                    centered(canvas, valueLabels[k], p, plot.bottom + gap - text.ascent(), text)
                } else {
                    text.textAlign = Paint.Align.RIGHT
                    canvas.drawText(valueLabels[k], plot.left - gap, p - (text.ascent() + text.descent()) / 2, text)
                    text.textAlign = Paint.Align.LEFT
                }
            }
        }
        val categoryTitle = xAxis.title?.takeIf { xAxis.visible }
        val valueTitle = yAxis.title?.takeIf { yAxis.visible }
        if (horizontal) {
            categoryTitle?.let { sideTitle(canvas, it, area.left, plot) }
            valueTitle?.let { centered(canvas, fit(it, text, plot.width()), plot.centerX(), area.bottom - text.descent(), text) }
        } else {
            valueTitle?.let { sideTitle(canvas, it, area.left, plot) }
            categoryTitle?.let { centered(canvas, fit(it, text, plot.width()), plot.centerX(), area.bottom - text.descent(), text) }
        }

        if (model.dataLabels) {
            groups.forEachIndexed { g, group -> categoryDataLabels(canvas, f, group, spans[g]) }
        }
        return layout
    }

    /** The number of categories: the longest values or categories of the groups. zh-CN: 分类数: 各组中最长的数值或分类. */
    private fun categoryCount(groups: List<ChartGroup>): Int = groups.maxOfOrNull { g ->
        g.series.maxOfOrNull { s -> max(s.values.points.size, s.categories?.points?.size ?: 0) } ?: 0
    } ?: 0

    private fun categoryLabels(groups: List<ChartGroup>, count: Int): List<String> {
        val data = groups.asSequence().flatMap { it.series.asSequence() }.mapNotNull { it.categories }.firstOrNull { it.points.isNotEmpty() }
        val labels = data?.let { d -> d.points.map { ChartScale.label(it, d.formatCode) } }.orEmpty()
        return List(count) { i -> labels.getOrNull(i)?.takeIf { it.isNotEmpty() } ?: (i + 1).toString() }
    }

    private fun stackingOf(group: ChartGroup): ChartStacking = if (group.type in ChartModel.STACKING_TYPES) group.stacking else ChartStacking.NONE

    /**
     * The spans of each series of [group] over [count] categories: from zero (or the running total of a stack) to the
     * value; percent stacks give fractions of the category total. A blank point of an area counts as zero, of other
     * plots it is left out.
     * zh-CN: [group] 中各系列在 [count] 个分类上的区间: 从零 (堆叠时为累计值) 到数值; 百分比堆叠给出占分类合计的比例. 面积图的空白点按零计,
     * 其他绘图的空白点不画.
     */
    private fun spans(group: ChartGroup, count: Int): List<Array<Span?>> {
        val area = group.type == XlsxContract.CHART_TYPE_AREA
        val values = group.series.map { s -> s.values.numbers() }
        val stacking = stackingOf(group)
        val point = { list: List<Double?>, i: Int -> list.getOrNull(i)?.takeIf { it.isFinite() } ?: (if (area) 0.0 else null) }
        if (stacking == ChartStacking.NONE) {
            return values.map { list -> Array(count) { i -> point(list, i)?.let { Span(0.0, it) } } }
        }
        val totals = DoubleArray(count) { i -> values.sumOf { abs(point(it, i) ?: 0.0) } }
        val positive = DoubleArray(count)
        val negative = DoubleArray(count)
        return values.map { list ->
            Array(count) { i ->
                val raw = point(list, i)
                if (raw == null) {
                    null
                } else {
                    val v = if (stacking == ChartStacking.PERCENT) (if (totals[i] == 0.0) 0.0 else raw / totals[i]) else raw
                    if (v >= 0) {
                        val from = positive[i]
                        positive[i] += v
                        Span(from, positive[i])
                    } else {
                        val from = negative[i]
                        negative[i] += v
                        Span(from, negative[i])
                    }
                }
            }
        }
    }

    /** The bar of series [s] of [k] in a slot: clustered with Excel's gap of 150 %, or one stacked bar. zh-CN: 第 [s] 个 (共 [k] 个) 系列在槽内的柱: 按 Excel 150% 间隙并排, 或堆叠成一根. */
    private fun barSlot(stacked: Boolean, s: Int, k: Int): Pair<Float, Float> = if (stacked) {
        (GAP_WIDTH / 2) / (1 + GAP_WIDTH) to (GAP_WIDTH / 2 + 1) / (1 + GAP_WIDTH)
    } else {
        (GAP_WIDTH / 2 + s) / (k + GAP_WIDTH) to (GAP_WIDTH / 2 + s + 1) / (k + GAP_WIDTH)
    }

    private fun bars(canvas: Canvas, model: ChartModel, f: CategoryFrame, group: ChartGroup, spans: List<Array<Span?>>, start: Int) {
        val stacked = stackingOf(group) != ChartStacking.NONE
        val saved = canvas.save()
        canvas.clipRect(f.plot)
        group.series.forEachIndexed { s, series ->
            val color = seriesColor(model, series, start + s)
            val (a, b) = barSlot(stacked, s, group.series.size)
            for (i in 0 until f.count) {
                val span = spans[s][i] ?: continue
                fill.color = series.pointColors[i]?.let { it or OPAQUE } ?: color
                canvas.drawRect(f.bar(i, a, b, if (stacked) span.from else f.scale.base, span.to), fill)
            }
        }
        canvas.restoreToCount(saved)
    }

    private fun areas(canvas: Canvas, model: ChartModel, f: CategoryFrame, group: ChartGroup, spans: List<Array<Span?>>, start: Int) {
        if (f.count < 2) return
        val stacked = stackingOf(group) != ChartStacking.NONE
        val saved = canvas.save()
        canvas.clipRect(f.plot)
        group.series.forEachIndexed { s, series ->
            fill.color = seriesColor(model, series, start + s)
            path.reset()
            for (i in 0 until f.count) {
                val p = f.point(i, spans[s][i]?.to ?: 0.0)
                if (i == 0) path.moveTo(p.x, p.y) else path.lineTo(p.x, p.y)
            }
            for (i in f.count - 1 downTo 0) {
                val p = f.point(i, if (stacked) spans[s][i]?.from ?: 0.0 else f.scale.base)
                path.lineTo(p.x, p.y)
            }
            path.close()
            canvas.drawPath(path, fill)
        }
        canvas.restoreToCount(saved)
    }

    /** Lines (and scatter or bubble groups combined with category plots, by position). zh-CN: 折线 (以及与分类绘图组合的 scatter 或 bubble 组, 按位置). */
    private fun lines(canvas: Canvas, model: ChartModel, f: CategoryFrame, group: ChartGroup, spans: List<Array<Span?>>, start: Int) {
        val saved = canvas.save()
        canvas.clipRect(RectF(f.plot).apply { inset(-markerRadius - lineWidth, -markerRadius - lineWidth) })
        val line = group.type == XlsxContract.CHART_TYPE_LINE
        group.series.forEachIndexed { s, series ->
            val color = seriesColor(model, series, start + s)
            val points = (0 until f.count).map { i -> spans[s][i]?.let { f.point(i, it.to) } }
            if (series.line ?: (line || series.smooth || !group.markers)) polyline(canvas, points, color, series.smooth, closed = false)
            if (group.markers && f.slot >= markerRadius) markers(canvas, points, color)
        }
        canvas.restoreToCount(saved)
    }

    private fun categoryLabels(canvas: Canvas, f: CategoryFrame, labels: List<String>) {
        val textHeight = text.fontSpacing
        if (f.horizontal) {
            val stride = max(1, ceil(textHeight / f.slot).toInt())
            val width = f.plot.left - gap - (f.plot.left - gap - f.plot.width()).coerceAtLeast(0f)
            text.textAlign = Paint.Align.RIGHT
            var i = 0
            while (i < f.count) {
                val y = f.along(i, 0.5f)
                canvas.drawText(fit(labels[i], text, min(width, f.plot.left - gap)), f.plot.left - gap, y - (text.ascent() + text.descent()) / 2, text)
                i += stride
            }
            text.textAlign = Paint.Align.LEFT
        } else {
            val widest = labels.maxOf { text.measureText(it) }
            val stride = max(1, ceil((widest + gap) / f.slot).toInt())
            val width = f.slot * stride - gap
            var i = 0
            while (i < f.count) {
                centered(canvas, fit(labels[i], text, width), f.along(i, 0.5f), f.plot.bottom + gap - text.ascent(), text)
                i += stride
            }
        }
    }

    private fun categoryDataLabels(canvas: Canvas, f: CategoryFrame, group: ChartGroup, spans: List<Array<Span?>>) {
        val stacked = stackingOf(group) != ChartStacking.NONE
        val bar = group.type == XlsxContract.CHART_TYPE_COLUMN || group.type == XlsxContract.CHART_TYPE_BAR
        text.color = LABEL
        group.series.forEachIndexed { s, series ->
            val raw = series.values.numbers()
            val code = series.values.formatCode
            var last: RectF? = null
            for (i in 0 until f.count) {
                val span = spans[s][i] ?: continue
                val value = raw.getOrNull(i) ?: continue
                val label = ChartScale.general(value, code)
                val w = text.measureText(label)
                val (cx, baseline) = if (bar) {
                    val (a, b) = barSlot(stacked, s, group.series.size)
                    val r = f.bar(i, a, b, if (stacked) span.from else f.scale.base, span.to)
                    when {
                        stacked -> r.centerX() to r.centerY() - (text.ascent() + text.descent()) / 2
                        f.horizontal && span.to >= span.from -> r.right + gap + w / 2 to r.centerY() - (text.ascent() + text.descent()) / 2
                        f.horizontal -> r.left - gap - w / 2 to r.centerY() - (text.ascent() + text.descent()) / 2
                        span.to >= f.scale.base -> r.centerX() to r.top - gap - text.descent()
                        else -> r.centerX() to r.bottom + gap - text.ascent()
                    }
                } else {
                    val p = f.point(i, span.to)
                    p.x to p.y - markerRadius - gap - text.descent()
                }
                val box = RectF(cx - w / 2, baseline + text.ascent(), cx + w / 2, baseline + text.descent())
                if (last != null && RectF.intersects(last, box)) continue
                centered(canvas, label, cx, baseline, text)
                last = box
            }
        }
        text.color = TEXT
    }

    // Scatter and bubble. zh-CN: scatter 与 bubble.

    private fun xy(canvas: Canvas, model: ChartModel, area: RectF, frame: RectF): ChartLayout {
        val groups = model.groups.filter { it.type in ChartModel.XY_TYPES }
        val xAxis = model.x ?: CATEGORY_AXIS
        val yAxis = model.y ?: VALUE_AXIS
        class Points(val x: List<Double?>, val y: List<Double?>, val size: List<Double?>)
        val data = groups.map { group ->
            group.series.map { s ->
                val y = s.values.numbers()
                val xs = s.x?.takeIf { d -> d.points.isNotEmpty() && d.points.none { it is String } }?.numbers()
                Points(xs ?: List(y.size) { (it + 1).toDouble() }, y, s.size?.numbers().orEmpty())
            }
        }
        var xLo = Double.POSITIVE_INFINITY
        var xHi = Double.NEGATIVE_INFINITY
        var yLo = Double.POSITIVE_INFINITY
        var yHi = Double.NEGATIVE_INFINITY
        var maxSize = 0.0
        for (list in data) for (p in list) {
            for (i in p.y.indices) {
                val x = p.x.getOrNull(i)?.takeIf { it.isFinite() } ?: continue
                val y = p.y[i]?.takeIf { it.isFinite() } ?: continue
                xLo = min(xLo, x)
                xHi = max(xHi, x)
                yLo = min(yLo, y)
                yHi = max(yHi, y)
                p.size.getOrNull(i)?.takeIf { it.isFinite() && it > 0 }?.let { maxSize = max(maxSize, it) }
            }
        }
        val xScale = ChartScale.nice(xLo, xHi, xAxis.min, xAxis.max, ticksFor(area.width(), true))
        val yScale = ChartScale.nice(yLo, yHi, yAxis.min, yAxis.max, ticksFor(area.height(), false))
        val xPercent = groups.firstOrNull()?.series?.firstOrNull()?.x?.formatCode?.contains('%') == true
        val yPercent = model.series.firstOrNull()?.values?.formatCode?.contains('%') == true
        val xLabels = if (xAxis.visible) xScale.ticks.map { ChartScale.tick(it, xScale.step, xPercent) } else emptyList()
        val yLabels = if (yAxis.visible) yScale.ticks.map { ChartScale.tick(it, yScale.step, yPercent) } else emptyList()
        val textHeight = text.fontSpacing
        var left = area.left
        if (yAxis.title != null) left += textHeight + gap
        if (yLabels.isNotEmpty()) left += (yLabels.maxOfOrNull { text.measureText(it) } ?: 0f) + gap
        var bottom = area.bottom
        if (xAxis.title != null) bottom -= textHeight + gap
        if (xLabels.isNotEmpty()) bottom -= textHeight + gap
        val lastWidth = xLabels.lastOrNull()?.let { text.measureText(it) / 2 } ?: 0f
        val plot = RectF(left, area.top + textHeight / 2, area.right - max(gap, lastWidth), bottom)
        val layout = ChartLayout(frame, plot = plot, values = yScale, xValues = xScale)
        if (plot.width() < dp(MIN_PLOT_DP) || plot.height() < dp(MIN_PLOT_DP)) return layout
        val px = { v: Double -> plot.left + xScale.fraction(v).toFloat() * plot.width() }
        val py = { v: Double -> plot.bottom - yScale.fraction(v).toFloat() * plot.height() }

        stroke.color = GRID
        stroke.strokeWidth = dp(1f)
        if (yAxis.gridlines) for (t in yScale.ticks) canvas.drawLine(plot.left, py(t), plot.right, py(t), stroke)
        if (xAxis.gridlines) for (t in xScale.ticks) canvas.drawLine(px(t), plot.top, px(t), plot.bottom, stroke)

        val starts = seriesStarts(model)
        val bubbleRadius = min(plot.width(), plot.height()) * BUBBLE_SCALE / 2
        val saved = canvas.save()
        canvas.clipRect(RectF(plot).apply { inset(-markerRadius - lineWidth, -markerRadius - lineWidth) })
        groups.forEachIndexed { g, group ->
            val start = starts[model.groups.indexOf(group)]
            group.series.forEachIndexed { s, series ->
                val color = seriesColor(model, series, start + s)
                val p = data[g][s]
                val points = p.y.indices.map { i ->
                    val x = p.x.getOrNull(i)?.takeIf { it.isFinite() }
                    val y = p.y[i]?.takeIf { it.isFinite() }
                    if (x == null || y == null) null else PointF(px(x), py(y))
                }
                if (group.type == XlsxContract.CHART_TYPE_BUBBLE) {
                    for (i in points.indices) {
                        val point = points[i] ?: continue
                        val size = p.size.getOrNull(i)?.takeIf { it.isFinite() && it > 0 } ?: continue
                        val r = (bubbleRadius * sqrt(size / maxSize)).toFloat()
                        val c = series.pointColors[i]?.let { it or OPAQUE } ?: color
                        fill.color = c
                        canvas.drawCircle(point.x, point.y, r, fill)
                        stroke.color = darker(c)
                        stroke.strokeWidth = dp(1f)
                        canvas.drawCircle(point.x, point.y, r, stroke)
                    }
                } else {
                    if (series.line ?: (series.smooth || !group.markers)) polyline(canvas, points, color, series.smooth, closed = false)
                    if (group.markers) markers(canvas, points, color)
                }
            }
        }
        canvas.restoreToCount(saved)

        if (xAxis.visible) {
            stroke.color = AXIS
            stroke.strokeWidth = dp(1f)
            canvas.drawLine(plot.left, py(yScale.base), plot.right, py(yScale.base), stroke)
        }
        xScale.ticks.forEachIndexed { k, t -> if (k < xLabels.size) centered(canvas, xLabels[k], px(t), plot.bottom + gap - text.ascent(), text) }
        if (yLabels.isNotEmpty()) {
            text.textAlign = Paint.Align.RIGHT
            yScale.ticks.forEachIndexed { k, t -> canvas.drawText(yLabels[k], plot.left - gap, py(t) - (text.ascent() + text.descent()) / 2, text) }
            text.textAlign = Paint.Align.LEFT
        }
        yAxis.title?.takeIf { yAxis.visible }?.let { sideTitle(canvas, it, area.left, plot) }
        xAxis.title?.takeIf { xAxis.visible }?.let { centered(canvas, fit(it, text, plot.width()), plot.centerX(), area.bottom - text.descent(), text) }

        if (model.dataLabels) {
            text.color = LABEL
            groups.forEachIndexed { g, group ->
                group.series.forEachIndexed { s, series ->
                    val p = data[g][s]
                    var last: RectF? = null
                    for (i in p.y.indices) {
                        val x = p.x.getOrNull(i)?.takeIf { it.isFinite() } ?: continue
                        val y = p.y[i]?.takeIf { it.isFinite() } ?: continue
                        val label = ChartScale.general(y, series.values.formatCode)
                        val w = text.measureText(label)
                        val baseline = if (group.type == XlsxContract.CHART_TYPE_BUBBLE) {
                            py(y) - (text.ascent() + text.descent()) / 2
                        } else {
                            py(y) - markerRadius - gap - text.descent()
                        }
                        val box = RectF(px(x) - w / 2, baseline + text.ascent(), px(x) + w / 2, baseline + text.descent())
                        if (last != null && RectF.intersects(last, box)) continue
                        centered(canvas, label, px(x), baseline, text)
                        last = box
                    }
                }
            }
            text.color = TEXT
        }
        return layout
    }

    // Pie and doughnut. zh-CN: pie 与 doughnut.

    private fun round(canvas: Canvas, model: ChartModel, group: ChartGroup, area: RectF, frame: RectF): ChartLayout {
        val radius = (min(area.width(), area.height()) - 2 * gap) / 2
        val cx = area.centerX()
        val cy = area.centerY()
        val plot = RectF(cx - radius, cy - radius, cx + radius, cy + radius)
        val layout = ChartLayout(frame, plot = plot, centerX = cx, centerY = cy, radius = radius)
        if (radius < dp(MIN_PLOT_DP) / 2) return layout
        val start = seriesStarts(model)[0]
        if (group.type == XlsxContract.CHART_TYPE_PIE) {
            val series = group.series.firstOrNull() ?: return layout
            ring(canvas, model, group, series, start, cx, cy, 0f, radius, model.dataLabels)
        } else {
            val count = max(1, group.series.size)
            val hole = radius * (group.holeSize ?: DEFAULT_HOLE).coerceIn(MIN_HOLE, MAX_HOLE) / 100f
            val width = (radius - hole) / count
            group.series.forEachIndexed { s, series ->
                val inner = hole + s * width
                ring(canvas, model, group, series, start + s, cx, cy, inner, inner + width, model.dataLabels)
            }
        }
        return layout
    }

    /** Slices of [series] from 12 o'clock clockwise, between radii [inner] and [outer]. zh-CN: [series] 的扇区, 从 12 点方向顺时针, 位于半径 [inner] 与 [outer] 之间. */
    private fun ring(canvas: Canvas, model: ChartModel, group: ChartGroup, series: ChartSeries, index: Int, cx: Float, cy: Float, inner: Float, outer: Float, labels: Boolean) {
        val values = series.values.numbers().map { abs(it?.takeIf { v -> v.isFinite() } ?: 0.0) }
        val total = values.sum()
        if (total <= 0) {
            stroke.color = GRID
            stroke.strokeWidth = dp(1f)
            canvas.drawCircle(cx, cy, outer, stroke)
            return
        }
        var angle = START_ANGLE
        for ((i, v) in values.withIndex()) {
            if (v <= 0) continue
            val sweep = (v / total * 360).toFloat()
            wedge(cx, cy, inner, outer, angle, sweep)
            fill.color = pointColor(model, group, series, index, i)
            canvas.drawPath(path, fill)
            stroke.color = BACKGROUND
            stroke.strokeWidth = dp(1f)
            canvas.drawPath(path, stroke)
            angle += sweep
        }
        if (!labels) return
        text.color = LABEL
        angle = START_ANGLE
        val radius = if (inner > 0) (inner + outer) / 2 else outer * PIE_LABEL
        val raw = series.values.numbers()
        for ((i, v) in values.withIndex()) {
            if (v <= 0) continue
            val sweep = (v / total * 360).toFloat()
            val mid = Math.toRadians((angle + sweep / 2).toDouble())
            val x = cx + radius * cos(mid).toFloat()
            val y = cy + radius * sin(mid).toFloat()
            centered(canvas, ChartScale.general(raw[i] ?: 0.0, series.values.formatCode), x, y - (text.ascent() + text.descent()) / 2, text)
            angle += sweep
        }
        text.color = TEXT
    }

    private fun wedge(cx: Float, cy: Float, inner: Float, outer: Float, start: Float, sweep: Float) {
        path.reset()
        if (sweep >= FULL_CIRCLE) {
            path.addCircle(cx, cy, outer, Path.Direction.CW)
            if (inner > 0) path.addCircle(cx, cy, inner, Path.Direction.CCW)
            return
        }
        val o = RectF(cx - outer, cy - outer, cx + outer, cy + outer)
        if (inner <= 0f) {
            path.moveTo(cx, cy)
            path.arcTo(o, start, sweep)
        } else {
            path.arcTo(o, start, sweep, true)
            path.arcTo(RectF(cx - inner, cy - inner, cx + inner, cy + inner), start + sweep, -sweep)
        }
        path.close()
    }

    // Radar. zh-CN: radar.

    private fun radar(canvas: Canvas, model: ChartModel, area: RectF, frame: RectF): ChartLayout {
        val groups = model.groups.filter { it.type == XlsxContract.CHART_TYPE_RADAR }
        val count = max(1, categoryCount(groups))
        val labels = categoryLabels(groups, count)
        val xAxis = model.x ?: CATEGORY_AXIS
        val yAxis = model.y ?: VALUE_AXIS
        val textHeight = text.fontSpacing
        val labelWidth = if (xAxis.visible) min(labels.maxOf { text.measureText(it) }, area.width() * CATEGORY_SIDE) else 0f
        var radius = min(area.width() / 2 - labelWidth - gap, area.height() / 2 - textHeight - gap)
        if (radius < min(area.width(), area.height()) * RADAR_MIN) radius = min(area.width(), area.height()) * RADAR_MIN
        val cx = area.centerX()
        val cy = area.centerY()
        var lo = Double.POSITIVE_INFINITY
        var hi = Double.NEGATIVE_INFINITY
        for (group in groups) for (series in group.series) for (v in series.values.numbers()) {
            if (v == null || !v.isFinite()) continue
            lo = min(lo, v)
            hi = max(hi, v)
        }
        val scale = ChartScale.nice(lo, hi, yAxis.min, yAxis.max, ticksFor(radius, false).coerceAtMost(RADAR_TICKS))
        val layout = ChartLayout(frame, plot = RectF(cx - radius, cy - radius, cx + radius, cy + radius), values = scale, categories = count,
            centerX = cx, centerY = cy, radius = radius)
        if (radius < dp(MIN_PLOT_DP) / 2) return layout
        val angle = { i: Int -> -PI / 2 + 2 * PI * i / count }
        val at = { i: Int, r: Float -> PointF(cx + r * cos(angle(i)).toFloat(), cy + r * sin(angle(i)).toFloat()) }
        val radiusOf = { v: Double -> (scale.fraction(v).coerceIn(0.0, 1.0) * radius).toFloat() }

        stroke.color = GRID
        stroke.strokeWidth = dp(1f)
        if (yAxis.gridlines) {
            for (t in scale.ticks) {
                val r = radiusOf(t)
                if (count < 3) {
                    canvas.drawCircle(cx, cy, r, stroke)
                    continue
                }
                path.reset()
                for (i in 0 until count) at(i, r).let { if (i == 0) path.moveTo(it.x, it.y) else path.lineTo(it.x, it.y) }
                path.close()
                canvas.drawPath(path, stroke)
            }
        }
        for (i in 0 until count) at(i, radius).let { canvas.drawLine(cx, cy, it.x, it.y, stroke) }

        val starts = seriesStarts(model)
        for (group in groups) {
            val start = starts[model.groups.indexOf(group)]
            group.series.forEachIndexed { s, series ->
                val color = seriesColor(model, series, start + s)
                val values = series.values.numbers()
                val points = (0 until count).map { i -> values.getOrNull(i)?.takeIf { it.isFinite() }?.let { at(i, radiusOf(it)) } }
                if (series.line != false) polyline(canvas, points, color, smooth = false, closed = count >= 3 && points.none { it == null })
                if (group.markers) markers(canvas, points, color)
            }
        }

        if (xAxis.visible) {
            for (i in 0 until count) {
                val a = angle(i)
                val p = at(i, radius + gap)
                val c = cos(a)
                val s = sin(a)
                text.textAlign = when {
                    c > ALIGN_EDGE -> Paint.Align.LEFT
                    c < -ALIGN_EDGE -> Paint.Align.RIGHT
                    else -> Paint.Align.CENTER
                }
                val baseline = when {
                    s < -ALIGN_EDGE -> p.y - text.descent()
                    s > ALIGN_EDGE -> p.y - text.ascent()
                    else -> p.y - (text.ascent() + text.descent()) / 2
                }
                canvas.drawText(fit(labels[i], text, labelWidth.coerceAtLeast(dp(MIN_PLOT_DP))), p.x, baseline, text)
            }
            text.textAlign = Paint.Align.LEFT
        }
        if (yAxis.visible) {
            for (t in scale.ticks) {
                canvas.drawText(ChartScale.tick(t, scale.step, false), cx + gap, cy - radiusOf(t) - (text.ascent() + text.descent()) / 2, text)
            }
        }
        if (model.dataLabels) {
            text.color = LABEL
            for (group in groups) for (series in group.series) {
                val values = series.values.numbers()
                for (i in 0 until count) {
                    val v = values.getOrNull(i)?.takeIf { it.isFinite() } ?: continue
                    val p = at(i, radiusOf(v))
                    centered(canvas, ChartScale.general(v, series.values.formatCode), p.x, p.y - markerRadius - gap - text.descent(), text)
                }
            }
            text.color = TEXT
        }
        return layout
    }

    // Shared drawing. zh-CN: 公共绘制.

    /** Lines through the points, broken at blanks; [smooth] passes Catmull-Rom curves through them. zh-CN: 穿过各点的线, 在空白处断开; [smooth] 用穿过各点的 Catmull-Rom 曲线. */
    private fun polyline(canvas: Canvas, points: List<PointF?>, color: Int, smooth: Boolean, closed: Boolean) {
        path.reset()
        val run = ArrayList<PointF>()
        val flush = {
            if (run.size >= 2) {
                path.moveTo(run[0].x, run[0].y)
                if (!smooth) {
                    for (k in 1 until run.size) path.lineTo(run[k].x, run[k].y)
                } else {
                    for (k in 0 until run.size - 1) {
                        val p0 = run[max(0, k - 1)]
                        val p1 = run[k]
                        val p2 = run[k + 1]
                        val p3 = run[min(run.size - 1, k + 2)]
                        path.cubicTo(
                            p1.x + (p2.x - p0.x) / 6, p1.y + (p2.y - p0.y) / 6,
                            p2.x - (p3.x - p1.x) / 6, p2.y - (p3.y - p1.y) / 6,
                            p2.x, p2.y,
                        )
                    }
                }
                if (closed) path.close()
            }
            run.clear()
        }
        for (p in points) if (p == null) flush() else run += p
        flush()
        stroke.color = color
        stroke.strokeWidth = lineWidth
        canvas.drawPath(path, stroke)
    }

    private fun markers(canvas: Canvas, points: List<PointF?>, color: Int) {
        fill.color = color
        for (p in points) if (p != null) canvas.drawCircle(p.x, p.y, markerRadius, fill)
    }

    /** A title turned a quarter left, centered on [plot] at [left]. zh-CN: 逆时针转 90 度的标题, 位于 [left] 处并在 [plot] 上居中. */
    private fun sideTitle(canvas: Canvas, title: String, left: Float, plot: RectF) {
        val x = left + text.fontSpacing / 2
        val y = plot.centerY()
        val saved = canvas.save()
        canvas.rotate(-90f, x, y)
        centered(canvas, fit(title, text, plot.height()), x, y - (text.ascent() + text.descent()) / 2, text)
        canvas.restoreToCount(saved)
    }

    private fun centered(canvas: Canvas, line: String, x: Float, baseline: Float, paint: Paint) {
        val align = paint.textAlign
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText(line, x, baseline, paint)
        paint.textAlign = align
    }

    /** [line] cut with `...` to [width]. zh-CN: 截短到 [width] 并加 `...` 的 [line]. */
    private fun fit(line: String, paint: Paint, width: Float): String {
        if (width <= 0f) return ""
        if (paint.measureText(line) <= width) return line
        val room = width - paint.measureText(ELLIPSIS)
        if (room <= 0f) return ""
        val n = paint.breakText(line, true, room, null)
        return if (n <= 0) "" else line.substring(0, n) + ELLIPSIS
    }

    /** Ticks for an axis of [length] pixels: one per 36 dp vertically, 64 dp horizontally. zh-CN: [length] 像素长的坐标轴的刻度数: 纵向每 36 dp, 横向每 64 dp 一个. */
    private fun ticksFor(length: Float, horizontal: Boolean): Int =
        (length / dp(if (horizontal) TICK_X_DP else TICK_Y_DP)).toInt().coerceIn(MIN_TICKS, MAX_TICKS)

    private fun dp(value: Float): Float = value * density

    /** Points at 96 dpi: 1 pt = 4/3 dp. zh-CN: 96 dpi 下的磅: 1 磅 = 4/3 dp. */
    private fun pt(value: Float): Float = value * 4f / 3f * density

    companion object {

        private const val TITLE_PT = 14f
        private const val TEXT_PT = 9f
        private const val LINE_PT = 2.25f
        private const val MARKER_PT = 5f

        private const val PAD_DP = 8f
        private const val GAP_DP = 4f
        private const val SWATCH_DP = 8f
        private const val LEGEND_GAP_DP = 12f
        private const val MIN_PLOT_DP = 8f
        private const val TICK_X_DP = 64f
        private const val TICK_Y_DP = 36f
        private const val MIN_TICKS = 2
        private const val MAX_TICKS = 10
        private const val RADAR_TICKS = 6

        private const val LEGEND_LINE = 1.25f
        /** The most a side legend takes of the width. zh-CN: 侧边图例最多占用的宽度比例. */
        private const val LEGEND_SIDE = 0.35f
        /** The most a top or bottom legend takes of the height. zh-CN: 上下图例最多占用的高度比例. */
        private const val LEGEND_BAND = 0.3f
        private const val CATEGORY_SIDE = 0.3f
        /** Excel's gap between clusters, in bar widths. zh-CN: Excel 的簇间距, 以柱宽计. */
        private const val GAP_WIDTH = 1.5f
        /** The largest bubble is this part of the shorter plot side across. zh-CN: 最大气泡的直径占绘图区较短边的比例. */
        private const val BUBBLE_SCALE = 0.25f
        private const val DEFAULT_HOLE = 50
        private const val MIN_HOLE = 10
        private const val MAX_HOLE = 90
        private const val PIE_LABEL = 0.65f
        private const val RADAR_MIN = 0.25f
        private const val ALIGN_EDGE = 0.2
        private const val START_ANGLE = -90f
        private const val FULL_CIRCLE = 359.99f
        private const val ELLIPSIS = "..."

        private const val BACKGROUND = 0xFFFFFFFF.toInt()
        private const val PLACEHOLDER = 0xFFF2F2F2.toInt()
        private const val BORDER = 0xFFD9D9D9.toInt()
        private const val TEXT = 0xFF595959.toInt()
        private const val LABEL = 0xFF404040.toInt()
        private const val GRID = 0xFFD9D9D9.toInt()
        private const val AXIS = 0xFFBFBFBF.toInt()

        private val CATEGORY_AXIS = ChartAxis()
        private val VALUE_AXIS = ChartAxis(gridlines = true)

        private val LINE_TYPES = setOf(XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_SCATTER, XlsxContract.CHART_TYPE_RADAR)

        /** The index in [ChartModel.series] of the first series of each group. zh-CN: 各组第一个系列在 [ChartModel.series] 中的序号. */
        fun seriesStarts(model: ChartModel): IntArray {
            val starts = IntArray(model.groups.size)
            var n = 0
            model.groups.forEachIndexed { g, group ->
                starts[g] = n
                n += group.series.size
            }
            return starts
        }

        /**
         * The color (0xAARRGGBB) of series [index] of the chart: its own, else the theme palette of the chart (the Office
         * palette without one, Q162).
         * zh-CN: 图表第 [index] 个系列的颜色 (0xAARRGGBB): 自身的颜色, 否则取图表的主题调色板 (没有主题时为 Office 调色板, Q162).
         */
        fun seriesColor(model: ChartModel, series: ChartSeries, index: Int): Int = (series.color ?: model.autoColor(index)) or OPAQUE

        /**
         * The color of point [point]: its `c:dPt` color, else by point with varied colors of pie and doughnut, else the
         * series color (Q162).
         * zh-CN: 第 [point] 个数据点的颜色: 其 `c:dPt` 颜色, 否则 pie 与 doughnut 按点变色时逐点取色, 否则为系列颜色 (Q162).
         */
        fun pointColor(model: ChartModel, group: ChartGroup, series: ChartSeries, index: Int, point: Int): Int {
            series.pointColors[point]?.let { return it or OPAQUE }
            return if (group.varyColors && group.type in ChartModel.ROUND_TYPES) model.autoColor(point) or OPAQUE else seriesColor(model, series, index)
        }

        fun seriesName(series: ChartSeries, index: Int): String = series.name?.text?.takeIf { it.isNotBlank() } ?: "Series ${index + 1}"

        private const val OPAQUE = 0xFF000000.toInt()

        private fun darker(color: Int): Int {
            val r = (color shr 16 and 0xFF) * 3 / 4
            val g = (color shr 8 and 0xFF) * 3 / 4
            val b = (color and 0xFF) * 3 / 4
            return OPAQUE or (r shl 16) or (g shl 8) or b
        }

    }

}
