package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartGroup
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSeries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatAnchor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Roadmap P8.5 on a device (D249): each of the eight chart types, a combination chart and an unsupported chart drawn
 * offscreen, checked at key pixels: the number and heights of bars, the angles of slices, the points a line passes
 * through, bubble sizes and legend entries.
 * zh-CN: 在设备上验证路线图 P8.5 (D249): 离屏绘制八种图表类型, 一个组合图与一个不支持的图表, 并检查关键像素: 柱的数量与高度, 扇区角度, 折线经过的点,
 * 气泡大小与图例项.
 */
@RunWith(AndroidJUnit4::class)
class ChartRendererDeviceTest {

    private val renderer = ChartRenderer(DENSITY)

    @Test
    fun columnBarsHaveTheirCountAndHeights() {
        val model = chart(
            XlsxContract.CHART_TYPE_COLUMN,
            group(XlsxContract.CHART_TYPE_COLUMN, series(10.0, 20.0, 30.0, name = "A"), series(5.0, 15.0, 25.0, name = "B")),
            title = "Column",
        )
        val (bitmap, layout) = draw(model)
        assertNotNull(layout.title)
        assertEquals(listOf("A", "B"), layout.legend.map { it.label })
        assertEquals(listOf(color(0), color(1)), layout.legend.map { it.color })
        assertTrue("legend on the right", layout.legend.all { it.swatch.left > layout.plot.right })
        val plot = layout.plot
        val scale = layout.values!!
        val base = plot.bottom - scale.fraction(0.0).toFloat() * plot.height()
        assertEquals("bars of A", 3, runs(bitmap, base - 3, plot.left, plot.right, color(0)))
        assertEquals("bars of B", 3, runs(bitmap, base - 3, plot.left, plot.right, color(1)))
        val values = arrayOf(doubleArrayOf(10.0, 20.0, 30.0), doubleArrayOf(5.0, 15.0, 25.0))
        for (s in 0..1) for (i in 0..2) {
            val x = plot.left + plot.width() / 3 * (i + (0.75f + s + 0.5f) / 3.5f)
            val top = topOf(bitmap, x, base - 3, color(s))
            val expected = plot.bottom - scale.fraction(values[s][i]).toFloat() * plot.height()
            assertNear("top of bar $s/$i", expected, top, 2f)
        }
        // 3-D variants are drawn as their 2-D type. zh-CN: 三维变体按二维类型绘制.
        val flat = renderer.render(model.copy(threeD = true, groups = model.groups.map { it.copy(threeD = true) }), WIDTH, HEIGHT)
        assertTrue(flat.sameAs(bitmap))
    }

    @Test
    fun columnDataLabelsSitAboveTheBars() {
        val model = chart(XlsxContract.CHART_TYPE_COLUMN, group(XlsxContract.CHART_TYPE_COLUMN, series(10.0, 20.0)), dataLabels = true, legend = null)
        val (bitmap, layout) = draw(model)
        assertTrue(layout.legend.isEmpty())
        val plot = layout.plot
        val scale = layout.values!!
        for (i in 0..1) {
            val x = plot.left + plot.width() / 2 * (i + 0.5f)
            val top = plot.bottom - scale.fraction(if (i == 0) 10.0 else 20.0).toFloat() * plot.height()
            val dark = count(bitmap, x - 12, top - 22, x + 12, top - 2) { dark(it) }
            assertTrue("label above bar $i: $dark dark pixels", dark > 5)
        }
    }

    @Test
    fun barsGoRightFromTheBottomCategoryUp() {
        val model = chart(XlsxContract.CHART_TYPE_BAR, group(XlsxContract.CHART_TYPE_BAR, series(10.0, 20.0, 40.0)), legend = XlsxContract.CHART_LEGEND_BOTTOM)
        val (bitmap, layout) = draw(model)
        assertTrue(layout.horizontal)
        assertTrue("legend at the bottom", layout.legend.single().swatch.top > layout.plot.bottom)
        val plot = layout.plot
        val scale = layout.values!!
        val base = plot.left + scale.fraction(0.0).toFloat() * plot.width()
        assertEquals("bars", 3, columnRuns(bitmap, base + 3, plot.top, plot.bottom, color(0)))
        val values = doubleArrayOf(10.0, 20.0, 40.0)
        for (i in 0..2) {
            val y = plot.bottom - plot.height() / 3 * (i + 0.5f)
            var x = base + 3
            while (x < plot.right && near(bitmap.at(x + 1, y), color(0))) x++
            val expected = plot.left + scale.fraction(values[i]).toFloat() * plot.width()
            assertNear("end of bar $i", expected, x, 2f)
        }
    }

    @Test
    fun linesPassThroughTheirPoints() {
        val values = doubleArrayOf(10.0, 30.0, 20.0, 40.0)
        val model = chart(XlsxContract.CHART_TYPE_LINE, group(XlsxContract.CHART_TYPE_LINE, series(*values.toTypedArray()), markers = false))
        val (bitmap, layout) = draw(model)
        val points = categoryPoints(layout, values)
        for ((i, p) in points.withIndex()) assertTrue("point $i", near(bitmap.at(p.first, p.second), color(0)))
        for (i in 0 until 3) {
            val mx = (points[i].first + points[i + 1].first) / 2
            val my = (points[i].second + points[i + 1].second) / 2
            assertTrue("segment $i", near(bitmap.at(mx, my), color(0)))
        }
        assertFalse("above the peak", near(bitmap.at(points[1].first, points[1].second - 20), color(0)))
        // A smoothed line still passes through every point. zh-CN: 平滑后的折线仍经过每个点.
        val smooth = renderer.render(chart(XlsxContract.CHART_TYPE_LINE, group(XlsxContract.CHART_TYPE_LINE, series(*values.toTypedArray(), smooth = true), markers = false)), WIDTH, HEIGHT)
        for ((i, p) in points.withIndex()) assertTrue("smooth point $i", near(smooth.at(p.first, p.second), color(0)))
    }

    @Test
    fun areasFillDownToTheBaseAndStack() {
        val (bitmap, layout) = draw(chart(XlsxContract.CHART_TYPE_AREA, group(XlsxContract.CHART_TYPE_AREA, series(10.0, 20.0, 10.0))))
        val plot = layout.plot
        val scale = layout.values!!
        val x = plot.left + plot.width() / 3 * 1.5f
        val y = { v: Double -> plot.bottom - scale.fraction(v).toFloat() * plot.height() }
        assertTrue("inside", near(bitmap.at(x, y(10.0)), color(0)))
        assertFalse("above", near(bitmap.at(x, y(20.0) - 8), color(0)))
        val stacked = chart(
            XlsxContract.CHART_TYPE_AREA,
            group(XlsxContract.CHART_TYPE_AREA, series(10.0, 10.0, 10.0), series(10.0, 10.0, 10.0), stacking = ChartStacking.STACKED),
        )
        val (b2, l2) = draw(stacked)
        val s2 = l2.values!!
        val y2 = { v: Double -> l2.plot.bottom - s2.fraction(v).toFloat() * l2.plot.height() }
        val x2 = l2.plot.left + l2.plot.width() / 3 * 1.5f
        assertTrue("lower series", near(b2.at(x2, y2(5.0)), color(0)))
        assertTrue("upper series", near(b2.at(x2, y2(15.0)), color(1)))
        assertFalse("above the stack", near(b2.at(x2, y2(20.0) - 8), color(1)))
    }

    @Test
    fun percentStacksFillTheAxis() {
        val model = chart(
            XlsxContract.CHART_TYPE_COLUMN,
            group(XlsxContract.CHART_TYPE_COLUMN, series(1.0, 3.0), series(3.0, 1.0), stacking = ChartStacking.PERCENT),
        )
        val (bitmap, layout) = draw(model)
        val plot = layout.plot
        val scale = layout.values!!
        assertEquals(1.0, scale.max, 1e-9)
        val x = plot.left + plot.width() / 2 * 0.5f
        val base = plot.bottom - scale.fraction(0.0).toFloat() * plot.height()
        assertNear("first part", plot.bottom - scale.fraction(0.25).toFloat() * plot.height(), topOf(bitmap, x, base - 3, color(0)), 2f)
        assertNear("whole stack", plot.top, topOf(bitmap, x, base - plot.height() * 0.5f, color(1)), 2f)
    }

    @Test
    fun pieSlicesHaveTheirAngles() {
        val model = chart(
            XlsxContract.CHART_TYPE_PIE,
            group(XlsxContract.CHART_TYPE_PIE, series(1.0, 1.0, 2.0, categories = text("a", "b", "c")), varyColors = true),
        )
        val (bitmap, layout) = draw(model)
        assertEquals(listOf("a", "b", "c"), layout.legend.map { it.label })
        // From 12 o'clock clockwise: a from -90 to 0 degrees, b to 90, c to 270. zh-CN: 从 12 点方向顺时针: a 为 -90 到 0 度, b 到 90 度, c 到 270 度.
        val slices = listOf(-45f to 0, 45f to 1, 180f to 2, -5f to 0, 5f to 1, 85f to 1, 95f to 2, 265f to 2, 275f to 0)
        for ((angle, slice) in slices) {
            val (x, y) = polar(layout, angle, 0.6f)
            assertTrue("angle $angle", near(bitmap.at(x, y), color(slice)))
        }
        assertFalse("outside", near(bitmap.at(layout.centerX + layout.radius + 4, layout.centerY), color(1)))
    }

    @Test
    fun doughnutRingsLeaveTheHole() {
        val model = chart(
            XlsxContract.CHART_TYPE_DOUGHNUT,
            group(XlsxContract.CHART_TYPE_DOUGHNUT, series(1.0, 1.0), series(1.0, 3.0), varyColors = true, holeSize = 50),
        )
        val (bitmap, layout) = draw(model)
        assertEquals(2, layout.legend.size)
        assertEquals(Color.WHITE, bitmap.at(layout.centerX, layout.centerY))
        assertEquals(Color.WHITE, polar(layout, 45f, 0.4f).let { (x, y) -> bitmap.at(x, y) })
        // The first series is the inner ring: half and half; the outer ring: a quarter and three quarters.
        // zh-CN: 第一个系列是内环: 各占一半; 外环: 四分之一与四分之三.
        assertTrue(polar(layout, 45f, 0.62f).let { (x, y) -> near(bitmap.at(x, y), color(0)) })
        assertTrue(polar(layout, 45f, 0.88f).let { (x, y) -> near(bitmap.at(x, y), color(1)) })
        assertTrue(polar(layout, -45f, 0.88f).let { (x, y) -> near(bitmap.at(x, y), color(0)) })
        assertTrue(polar(layout, 135f, 0.62f).let { (x, y) -> near(bitmap.at(x, y), color(1)) })
    }

    @Test
    fun scatterMarksItsPointsAndJoinsThemWithoutMarkers() {
        val x = doubleArrayOf(1.0, 2.0, 3.0, 4.0)
        val y = doubleArrayOf(2.0, 4.0, 6.0, 8.0)
        val marked = chart(XlsxContract.CHART_TYPE_SCATTER, group(XlsxContract.CHART_TYPE_SCATTER, xy(x, y)))
        val (bitmap, layout) = draw(marked)
        assertNotNull(layout.xValues)
        val points = xyPoints(layout, x, y)
        for ((i, p) in points.withIndex()) assertTrue("marker $i", near(bitmap.at(p.first, p.second), color(0)))
        val mid = { list: List<Pair<Float, Float>> -> (list[0].first + list[1].first) / 2 to (list[0].second + list[1].second) / 2 }
        assertFalse("no line with markers", mid(points).let { (mx, my) -> near(bitmap.at(mx, my), color(0)) })
        val lined = chart(XlsxContract.CHART_TYPE_SCATTER, group(XlsxContract.CHART_TYPE_SCATTER, xy(x, y), markers = false))
        val (b2, l2) = draw(lined)
        val p2 = xyPoints(l2, x, y)
        assertTrue("line without markers", mid(p2).let { (mx, my) -> near(b2.at(mx, my), color(0)) })
    }

    @Test
    fun radarClosesItsPolygon() {
        val model = chart(
            XlsxContract.CHART_TYPE_RADAR,
            group(XlsxContract.CHART_TYPE_RADAR, series(4.0, 4.0, 4.0, 4.0, 4.0, categories = text("a", "b", "c", "d", "e"))),
        )
        val (bitmap, layout) = draw(model)
        assertEquals(5, layout.categories)
        assertEquals(1, layout.legend.size)
        val r = layout.values!!.fraction(4.0).toFloat()
        val vertices = (0 until 5).map { i -> polar(layout, -90f + 72f * i, r) }
        for ((i, v) in vertices.withIndex()) assertTrue("vertex $i", near(bitmap.at(v.first, v.second), color(0)))
        for (i in 0 until 5) {
            val a = vertices[i]
            val b = vertices[(i + 1) % 5]
            assertTrue("edge $i", near(bitmap.at((a.first + b.first) / 2, (a.second + b.second) / 2), color(0)))
        }
        assertFalse("not filled", near(bitmap.at(layout.centerX + 3, layout.centerY + 3), color(0)))
    }

    @Test
    fun bubbleAreasFollowTheirSizes() {
        val x = doubleArrayOf(1.0, 2.0, 3.0)
        val y = doubleArrayOf(1.0, 2.0, 3.0)
        val model = chart(XlsxContract.CHART_TYPE_BUBBLE, group(XlsxContract.CHART_TYPE_BUBBLE, xy(x, y, sizes = doubleArrayOf(1.0, 4.0, 9.0))))
        val (bitmap, layout) = draw(model)
        val largest = minOf(layout.plot.width(), layout.plot.height()) * 0.25f / 2
        val points = xyPoints(layout, x, y)
        for ((i, p) in points.withIndex()) {
            var dx = 0f
            while (near(bitmap.at(p.first + dx + 1, p.second), color(0))) dx++
            assertNear("radius $i", largest * (i + 1) / 3, dx, 3f)
        }
    }

    @Test
    fun combinationChartsDrawGroupByGroup() {
        val model = chart(
            XlsxContract.CHART_TYPE_COLUMN,
            group(XlsxContract.CHART_TYPE_COLUMN, series(10.0, 20.0, 30.0, name = "Columns")),
            group(XlsxContract.CHART_TYPE_LINE, series(15.0, 25.0, 35.0, name = "Line"), markers = false),
        )
        val (bitmap, layout) = draw(model)
        assertEquals(listOf("Columns", "Line"), layout.legend.map { it.label })
        assertEquals(color(1), layout.legend[1].color)
        val plot = layout.plot
        val base = plot.bottom - layout.values!!.fraction(0.0).toFloat() * plot.height()
        assertEquals(3, runs(bitmap, base - 3, plot.left, plot.right, color(0)))
        for ((i, p) in categoryPoints(layout, doubleArrayOf(15.0, 25.0, 35.0)).withIndex()) {
            assertTrue("line point $i over the columns", near(bitmap.at(p.first, p.second), color(1)))
        }
    }

    @Test
    fun themeColorsPointColorsLinesAndMidCatFollowTheModel() {
        // Series without their own color take the theme palette; c:dPt colors single bars and slices (Q162).
        // zh-CN: 没有自身颜色的系列取主题调色板; c:dPt 为单个柱与扇区着色 (Q162).
        val palette = listOf(0x18A303, 0x0369A3, 0xA33E03, 0x8E03A3, 0xC99C00, 0xC9211E)
        val opaque = { c: Int -> c or 0xFF000000.toInt() }
        val red = 0xFF0000
        val column = chart(XlsxContract.CHART_TYPE_COLUMN, group(XlsxContract.CHART_TYPE_COLUMN, series(10.0, 20.0, 30.0, name = "A").copy(pointColors = mapOf(1 to red))))
            .copy(palette = palette)
        val (bitmap, layout) = draw(column)
        assertEquals(listOf(opaque(palette[0])), layout.legend.map { it.color })
        val plot = layout.plot
        val base = plot.bottom - layout.values!!.fraction(0.0).toFloat() * plot.height()
        assertEquals("bars in the theme color", 2, runs(bitmap, base - 3, plot.left, plot.right, opaque(palette[0])))
        assertTrue("the bar of its own color", near(bitmap.at(plot.left + plot.width() / 3 * 1.5f, base - 3), opaque(red)))
        val pie = chart(
            XlsxContract.CHART_TYPE_PIE,
            group(XlsxContract.CHART_TYPE_PIE, series(1.0, 1.0, 2.0, categories = text("a", "b", "c")).copy(pointColors = mapOf(0 to red)), varyColors = true),
        ).copy(palette = palette)
        val (pieBitmap, pieLayout) = draw(pie)
        assertEquals(listOf(opaque(red), opaque(palette[1]), opaque(palette[2])), pieLayout.legend.map { it.color })
        assertTrue("slice a", polar(pieLayout, -45f, 0.6f).let { (x, y) -> near(pieBitmap.at(x, y), opaque(red)) })
        assertTrue("slice b", polar(pieLayout, 45f, 0.6f).let { (x, y) -> near(pieBitmap.at(x, y), opaque(palette[1])) })

        // A line series written without its line shows its markers only; a scatter series written with it is joined.
        // zh-CN: 写明不画线的折线系列只显示标记; 写明画线的散点系列连成线.
        val values = doubleArrayOf(10.0, 30.0, 20.0, 40.0)
        val mid = { list: List<Pair<Float, Float>> -> (list[0].first + list[1].first) / 2 to (list[0].second + list[1].second) / 2 }
        val (hidden, hiddenLayout) = draw(chart(XlsxContract.CHART_TYPE_LINE, group(XlsxContract.CHART_TYPE_LINE, series(*values.toTypedArray()).copy(line = false))))
        val hiddenPoints = categoryPoints(hiddenLayout, values)
        for ((i, p) in hiddenPoints.withIndex()) assertTrue("marker $i", near(hidden.at(p.first, p.second), color(0)))
        assertFalse("no line", mid(hiddenPoints).let { (x, y) -> near(hidden.at(x, y), color(0)) })
        val x = doubleArrayOf(1.0, 2.0, 3.0, 4.0)
        val y = doubleArrayOf(2.0, 4.0, 6.0, 8.0)
        val (lined, linedLayout) = draw(chart(XlsxContract.CHART_TYPE_SCATTER, group(XlsxContract.CHART_TYPE_SCATTER, xy(x, y).copy(line = true))))
        assertTrue("line with markers", mid(xyPoints(linedLayout, x, y)).let { (mx, my) -> near(lined.at(mx, my), color(0)) })

        // midCat puts the first and last points on the plot edges; bars keep their slots.
        // zh-CN: midCat 把首尾两点放在绘图区边缘; 柱形保持各自的槽.
        val line = chart(XlsxContract.CHART_TYPE_LINE, group(XlsxContract.CHART_TYPE_LINE, series(*values.toTypedArray()), markers = false))
        val (edges, edgesLayout) = draw(line.copy(y = line.y!!.copy(crossBetween = ChartAxis.MID_CAT)))
        assertTrue(edgesLayout.midCat)
        val area = edgesLayout.plot
        val scale = edgesLayout.values!!
        val first = area.bottom - scale.fraction(values.first()).toFloat() * area.height()
        val last = area.bottom - scale.fraction(values.last()).toFloat() * area.height()
        assertTrue("first point on the left edge", near(edges.at(area.left + 1, first), color(0)))
        assertTrue("last point on the right edge", near(edges.at(area.right - 1, last), color(0)))
        assertFalse("between keeps half a slot", draw(line).second.midCat)
        assertFalse("bars keep their slots", draw(column.copy(y = column.y!!.copy(crossBetween = ChartAxis.MID_CAT))).second.midCat)
    }

    @Test
    fun unsupportedChartsShowAPlaceholder() {
        val model = ChartModel(
            type = XlsxContract.CHART_TYPE_OTHER,
            groups = emptyList(),
            title = "Prices",
            supported = false,
            unsupported = listOf("stockChart"),
        )
        val (bitmap, layout) = draw(model)
        assertNotNull(layout.title)
        assertTrue(layout.legend.isEmpty())
        assertNull(layout.values)
        assertEquals(PLACEHOLDER, bitmap.at(20f, 20f))
        val text = count(bitmap, 0f, HEIGHT * 0.3f, WIDTH.toFloat(), HEIGHT * 0.7f) { dark(it) }
        assertTrue("title and reason: $text dark pixels", text > 50)
    }

    @Test
    fun aCacheRendersInTheBackgroundAndAgainForAChangedModel() {
        val handler = Handler(Looper.getMainLooper())
        var changes = 0
        lateinit var cache: ChartCache
        main { cache = ChartCache(DENSITY, post = { handler.post(it) }, changed = { changes++ }) }
        val model = chart(XlsxContract.CHART_TYPE_COLUMN, group(XlsxContract.CHART_TYPE_COLUMN, series(1.0, 2.0)))
        val float = SheetFloat(0, FloatKind.CHART, FloatAnchor.Absolute(0f, 0f, 200f, 150f), chart = model)
        val canvas = Canvas(Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888))
        val draw = { f: SheetFloat ->
            var drawn = false
            main { drawn = cache.draw(canvas, f, 0f, 0f, WIDTH.toFloat(), HEIGHT.toFloat()) }
            drawn
        }
        assertFalse("placeholder before the first render", draw(float))
        await { cache.idle }
        assertTrue(draw(float))
        main {
            assertEquals(1, cache.renders)
            assertTrue(cache.idle)
            assertTrue(cache.size > 0)
        }
        val reopened = SheetFloat(0, FloatKind.CHART, float.anchor, chart = model.copy())
        assertTrue("an equal model keeps the bitmap", draw(reopened))
        main {
            assertTrue(cache.idle)
            assertEquals(1, cache.renders)
        }
        val edited = SheetFloat(0, FloatKind.CHART, float.anchor, chart = model.copy(title = "Edited"))
        assertTrue("old bitmap while the new one renders", draw(edited))
        await { cache.idle }
        main { assertEquals(2, cache.renders) }
        assertTrue(changes >= 2)
        val other = SheetFloat(1, FloatKind.PICTURE, float.anchor, picture = "x")
        assertFalse("not a chart", draw(other))
        main { cache.shutdown() }
    }

    // Drawing and pixels. zh-CN: 绘制与像素.

    private fun draw(model: ChartModel): Pair<Bitmap, ChartLayout> {
        val bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888)
        val layout = renderer.draw(Canvas(bitmap), model, 0f, 0f, WIDTH.toFloat(), HEIGHT.toFloat())
        return bitmap to layout
    }

    private fun Bitmap.at(x: Float, y: Float): Int = getPixel(x.roundToInt().coerceIn(0, width - 1), y.roundToInt().coerceIn(0, height - 1))

    /** Runs of [color] along row [y] from [left] to [right]. zh-CN: 第 [y] 行从 [left] 到 [right] 之间 [color] 的连续段数. */
    private fun runs(bitmap: Bitmap, y: Float, left: Float, right: Float, color: Int): Int {
        var count = 0
        var inside = false
        var x = left.roundToInt()
        while (x <= right.roundToInt()) {
            val hit = near(bitmap.at(x.toFloat(), y), color)
            if (hit && !inside) count++
            inside = hit
            x++
        }
        return count
    }

    private fun columnRuns(bitmap: Bitmap, x: Float, top: Float, bottom: Float, color: Int): Int {
        var count = 0
        var inside = false
        var y = top.roundToInt()
        while (y <= bottom.roundToInt()) {
            val hit = near(bitmap.at(x, y.toFloat()), color)
            if (hit && !inside) count++
            inside = hit
            y++
        }
        return count
    }

    /** The topmost row of [color] going up from ([x], [from]). zh-CN: 从 ([x], [from]) 向上连续为 [color] 的最上一行. */
    private fun topOf(bitmap: Bitmap, x: Float, from: Float, color: Int): Float {
        var y = from
        if (!near(bitmap.at(x, y), color)) fail("no $color at ($x, $y)")
        while (y > 0 && near(bitmap.at(x, y - 1), color)) y--
        return y
    }

    private fun count(bitmap: Bitmap, left: Float, top: Float, right: Float, bottom: Float, test: (Int) -> Boolean): Int {
        var n = 0
        var y = top.roundToInt().coerceAtLeast(0)
        while (y < bottom.roundToInt().coerceAtMost(bitmap.height)) {
            var x = left.roundToInt().coerceAtLeast(0)
            while (x < right.roundToInt().coerceAtMost(bitmap.width)) {
                if (test(bitmap.getPixel(x, y))) n++
                x++
            }
            y++
        }
        return n
    }

    private fun categoryPoints(layout: ChartLayout, values: DoubleArray): List<Pair<Float, Float>> {
        val plot = layout.plot
        val scale = layout.values!!
        return values.mapIndexed { i, v ->
            plot.left + plot.width() / layout.categories * (i + 0.5f) to plot.bottom - scale.fraction(v).toFloat() * plot.height()
        }
    }

    private fun xyPoints(layout: ChartLayout, x: DoubleArray, y: DoubleArray): List<Pair<Float, Float>> {
        val plot = layout.plot
        return x.indices.map { i ->
            plot.left + layout.xValues!!.fraction(x[i]).toFloat() * plot.width() to plot.bottom - layout.values!!.fraction(y[i]).toFloat() * plot.height()
        }
    }

    /** The point at [degrees] (clockwise from 3 o'clock) and [fraction] of the radius. zh-CN: 位于 [degrees] 度 (从 3 点方向顺时针) 与半径 [fraction] 处的点. */
    private fun polar(layout: ChartLayout, degrees: Float, fraction: Float): Pair<Float, Float> {
        val a = Math.toRadians(degrees.toDouble())
        val r = layout.radius * fraction
        return layout.centerX + r * cos(a).toFloat() to layout.centerY + r * sin(a).toFloat()
    }

    private fun near(pixel: Int, color: Int): Boolean = abs(Color.red(pixel) - Color.red(color)) <= SLACK &&
        abs(Color.green(pixel) - Color.green(color)) <= SLACK && abs(Color.blue(pixel) - Color.blue(color)) <= SLACK

    private fun dark(pixel: Int): Boolean = Color.red(pixel) < DARK && Color.green(pixel) < DARK && Color.blue(pixel) < DARK

    private fun assertNear(label: String, expected: Float, actual: Float, slack: Float) {
        assertTrue("$label: expected $expected, got $actual", abs(expected - actual) <= slack)
    }

    private fun main(block: () -> Unit) = InstrumentationRegistry.getInstrumentation().runOnMainSync(block)

    private fun await(probe: () -> Boolean) {
        val end = SystemClock.uptimeMillis() + TIMEOUT
        while (SystemClock.uptimeMillis() < end) {
            var done = false
            main { done = probe() }
            if (done) return
            SystemClock.sleep(STEP)
        }
        fail("timed out")
    }

    // Models. zh-CN: 模型.

    private fun chart(
        type: String,
        vararg groups: ChartGroup,
        title: String? = null,
        legend: String? = XlsxContract.CHART_LEGEND_RIGHT,
        dataLabels: Boolean = false,
    ) = ChartModel(type, groups.toList(), title = title, legend = legend, dataLabels = dataLabels, x = ChartAxis(), y = ChartAxis(gridlines = true))

    private fun group(
        type: String,
        vararg series: ChartSeries,
        stacking: ChartStacking = ChartStacking.NONE,
        varyColors: Boolean = false,
        holeSize: Int? = null,
        markers: Boolean = true,
    ) = ChartGroup(type, series.toList(), stacking = stacking, varyColors = varyColors, holeSize = holeSize, markers = markers)

    private fun series(vararg values: Double, name: String? = null, categories: ChartData? = null, smooth: Boolean = false) =
        ChartSeries(ChartData(null, values.toList()), name = name?.let { ChartText(null, it) }, categories = categories, smooth = smooth)

    private fun series(vararg values: Double?, smooth: Boolean = false) = ChartSeries(ChartData(null, values.toList()), smooth = smooth)

    private fun xy(x: DoubleArray, y: DoubleArray, sizes: DoubleArray? = null) = ChartSeries(
        ChartData(null, y.toList()),
        x = ChartData(null, x.toList()),
        size = sizes?.let { ChartData(null, it.toList()) },
    )

    private fun text(vararg labels: String) = ChartData(null, labels.toList())

    private fun color(index: Int): Int = ChartModel.paletteColor(index) or 0xFF000000.toInt()

    companion object {

        private const val DENSITY = 2f
        private const val WIDTH = 640
        private const val HEIGHT = 400
        private const val SLACK = 24
        private const val DARK = 140
        private const val PLACEHOLDER = 0xFFF2F2F2.toInt()
        private const val TIMEOUT = 10_000L
        private const val STEP = 20L

    }

}
