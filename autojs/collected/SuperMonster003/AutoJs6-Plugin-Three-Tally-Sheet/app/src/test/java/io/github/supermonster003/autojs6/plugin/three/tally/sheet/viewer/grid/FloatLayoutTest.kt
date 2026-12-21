package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.CellPoint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatAnchor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P8.4, D250: anchors become content rectangles against the axes of a frame, follow changed sizes, and keep
 * the display row of their top left cell after sorting.
 * zh-CN: 路线图 P8.4, D250: 锚点按帧的轴换算为内容矩形, 跟随尺寸变化, 排序后保持其左上单元格的显示行.
 */
class FloatLayoutTest {

    private val columns = PrefixAxis(floatArrayOf(100f, 200f, 0f, 50f, 100f))

    private val rows = PrefixAxis(floatArrayOf(40f, 80f, 40f, 40f, 40f, 40f))

    @Test
    fun twoCellAnchorsUseCellFractions() {
        val placed = place(FloatAnchor.TwoCell(CellPoint(2, 0.5f, 2, 0.25f), CellPoint(4, 0.5f, 4, 0f)))
        assertRect(placed, 200f, 60f, 325f, 160f)
    }

    @Test
    fun oneCellAndAbsoluteAnchorsScaleByDensity() {
        val one = place(FloatAnchor.OneCell(CellPoint(2, 0f, 3, 0.5f), 40f, 10f))
        assertRect(one, 100f, 140f, 180f, 160f)
        val absolute = place(FloatAnchor.Absolute(15f, 20f, 30f, 5f))
        assertRect(absolute, 30f, 40f, 90f, 50f)
    }

    @Test
    fun childrenTakeFractionsOfTheirGroup() {
        val group = FloatAnchor.TwoCell(CellPoint(1, 0f, 1, 0f), CellPoint(2, 0f, 3, 0f))
        val placed = place(FloatAnchor.Child(group, 0.5f, 0f, 1f, 0.5f))
        assertRect(placed, 50f, 0f, 100f, 60f)
    }

    @Test
    fun placingAgainFollowsChangedSizes() {
        val anchor = FloatAnchor.TwoCell(CellPoint(2, 0.5f, 2, 0f), CellPoint(3, 0f, 3, 0f))
        val wider = PrefixAxis(floatArrayOf(150f, 300f, 0f, 50f, 100f))
        val placed = FloatLayout.place(listOf(float(anchor)), wider, rows, DENSITY).single()
        assertRect(placed, 300f, 40f, 450f, 120f)
    }

    @Test
    fun sortedRowsKeepTheTopLeftDisplayRowAndTheSourceHeight() {
        // Source row 2 shows as display row 5; source rows 2 and 3 are 80 and 40 pixels high.
        // zh-CN: 源行 2 显示为第 5 行; 源行 2 与 3 高 80 与 40 像素.
        val anchor = FloatAnchor.TwoCell(CellPoint(1, 0f, 2, 0.5f), CellPoint(2, 0f, 4, 0f))
        val sizes = floatArrayOf(40f, 80f, 40f, 40f, 40f, 40f)
        val display = PrefixAxis(floatArrayOf(40f, 40f, 40f, 40f, 80f, 40f))
        val placed = FloatLayout.place(
            listOf(float(anchor)), columns, display, DENSITY,
            displayRow = { if (it == 2) 5 else it }, sourceRowSize = { sizes[it - 1] },
        ).single()
        // Display row 5 starts at 160 and is 80 high; the height is 80 / 2 + 40 = 80.
        // zh-CN: 第 5 个显示行起于 160, 高 80; 高度为 80 / 2 + 40 = 80.
        assertRect(placed, 0f, 200f, 100f, 280f)
    }

    @Test
    fun hitsAndOverlapsUseTheContentRectangle() {
        val placed = place(FloatAnchor.Absolute(0f, 0f, 50f, 25f))
        assertTrue(placed.contains(0.0, 0.0))
        assertTrue(placed.contains(99.9, 49.9))
        assertFalse(placed.contains(100.0, 10.0))
        assertTrue(placed.intersects(99.0, 49.0, 200.0, 200.0))
        assertFalse(placed.intersects(100.0, 0.0, 200.0, 200.0))
    }

    private fun place(anchor: FloatAnchor): PlacedFloat = FloatLayout.place(listOf(float(anchor)), columns, rows, DENSITY).single()

    private fun float(anchor: FloatAnchor) = SheetFloat(0, FloatKind.PICTURE, anchor, picture = "p", format = "png")

    private fun assertRect(placed: PlacedFloat, left: Float, top: Float, right: Float, bottom: Float) {
        assertEquals("left", left, placed.left, EPSILON)
        assertEquals("top", top, placed.top, EPSILON)
        assertEquals("right", right, placed.right, EPSILON)
        assertEquals("bottom", bottom, placed.bottom, EPSILON)
    }

    private companion object {

        const val DENSITY = 2f

        const val EPSILON = 0.001f

    }

}
