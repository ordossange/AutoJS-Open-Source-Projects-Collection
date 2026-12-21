package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The page layout of a render (roadmap P10.3, D252, D346 - D349): ceilings and `maxScale`, the cut rules, repeated
 * rows, `maxRows` / `maxHeight`, the page limit and the page names.
 * zh-CN: 渲染的分页排版 (路线图 P10.3, D252, D346 - D349): 上限与 `maxScale`, 切点规则, 重复行, `maxRows` / `maxHeight`, 页数上限与页名.
 */
class RenderPlannerTest {

    private fun options(vararg entries: Pair<String, Any?>): RenderOptions {
        val values = MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to 2, *entries))
        return RenderOptions.of(XlsxOptions(values), values)
    }

    private fun geometry(
        columns: Int = 3,
        rows: Int = 10,
        columnWidth: Float = 64f,
        rowHeight: Float = 20f,
        firstRow: Int = 1,
        merges: List<CellRange> = emptyList(),
        freezeRows: Int = 0,
        caption: Boolean = false,
        headings: Boolean = false,
        heights: FloatArray? = null,
    ) = RenderGeometry(
        CellRange(firstRow, 1, firstRow + rows - 1, columns), FloatArray(columns) { columnWidth }, heights ?: FloatArray(rows) { rowHeight },
        merges, freezeRows, caption, headings,
    ) { text, size -> text.length * size * 0.6f }

    /** Pages follow each other without gaps or overlaps and no cut falls inside a merge. zh-CN: 各页首尾相接, 无缺行与重行, 切点不落在合并区域内部. */
    private fun assertContinuous(plan: RenderPlan, geometry: RenderGeometry) {
        assertEquals(geometry.range.firstRow, plan.pages.first().first)
        assertEquals(geometry.range.lastRow, plan.pages.last().last)
        plan.pages.zipWithNext { a, b -> assertEquals("page ${b.index}", a.last + 1, b.first) }
        plan.pages.dropLast(1).forEach { page ->
            geometry.merges.forEach { merge -> assertFalse("page ${page.index} cuts $merge", page.last >= merge.firstRow && page.last < merge.lastRow) }
        }
        plan.pages.forEachIndexed { i, page -> assertEquals(i + 1, page.index) }
    }

    @Test
    fun `a render without pages is one image within the ceilings`() {
        val plan = RenderPlanner.plan(geometry(), options())
        assertEquals(1, plan.pages.size)
        // 3 x 64 dp wide and 10 x 20 dp high, the last grid line included. zh-CN: 宽 3 x 64 dp, 高 10 x 20 dp, 含最后一条网格线.
        assertEquals(193, plan.width)
        val page = plan.pages.single()
        assertEquals(201, page.height)
        assertEquals("image.png", page.name)
        assertEquals("A1:C10", page.range)
        assertEquals(0, page.repeat)
        assertEquals(0, plan.x0)
        assertEquals(0, plan.y0)
        assertEquals("report.webp", RenderPlanner.plan(geometry(), options(XlsxContract.KEY_OUTPUT_NAME to "report.webp")).pages.single().name)
        assertEquals("image.jpg", RenderPlanner.plan(geometry(), options(XlsxContract.KEY_IMAGE_FORMAT to "jpg")).pages.single().name)
    }

    @Test
    fun `headings and the caption take room above and left of the table`() {
        val plan = RenderPlanner.plan(geometry(headings = true, caption = true), options(XlsxContract.KEY_SCALE to 2, XlsxContract.KEY_HEADINGS to true))
        assertEquals(56, plan.caption)
        assertEquals(48, plan.header)
        // The narrowest row number column wins over two digits at 24 px. zh-CN: 最小行号列宽大于 24 px 下两位数字的宽度.
        assertEquals(72, plan.rowHeader)
        assertEquals(72, plan.x0)
        assertEquals(104, plan.y0)
        assertEquals(72 + 385, plan.width)
        assertEquals(104 + 401, plan.pages.single().height)
    }

    @Test
    fun `a render too wide fails with LIMIT_EXCEEDED and the largest scale that fits`() {
        // 100 x 100 dp at scale 2 is 20001 pixels wide; 1.63 gives 16301, 1.64 gives 16401. zh-CN: scale 2 时宽 20001 像素; 1.63 为 16301, 1.64 为 16401.
        val wide = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            RenderPlanner.plan(geometry(columns = 100, columnWidth = 100f), options(XlsxContract.KEY_SCALE to 2))
        }
        assertEquals(1.63, wide.maxScale!!, 1e-9)
        assertTrue(wide.message, wide.message!!.contains("the largest scale that fits is 1.63"))
        // Paging does not help the width. zh-CN: 分页对宽度没有帮助.
        val paged = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            RenderPlanner.plan(geometry(columns = 100, columnWidth = 100f), options(XlsxContract.KEY_SCALE to 2, XlsxContract.KEY_PAGES to true))
        }
        assertEquals(1.63, paged.maxScale!!, 1e-9)
        val hopeless = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            RenderPlanner.plan(geometry(columns = 1000, columnWidth = 100f), options())
        }
        assertNull(hopeless.maxScale)
        assertTrue(hopeless.message, hopeless.message!!.contains("even scale 0.25 does not fit"))
    }

    @Test
    fun `a render too tall or too many pixels fails with LIMIT_EXCEEDED and the largest scale that fits`() {
        val tall = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { RenderPlanner.plan(geometry(rows = 1000), options()) }
        assertEquals(0.81, tall.maxScale!!, 1e-9)
        // 4000 x 5000 dp is 20 million pixels; 0.89 stays below 16 million, 0.9 does not. zh-CN: 4000 x 5000 dp 为 2000 万像素; 0.89 低于 1600 万, 0.9 不是.
        val pixels = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { RenderPlanner.plan(geometry(columns = 40, columnWidth = 100f, rows = 250), options()) }
        assertEquals(0.89, pixels.maxScale!!, 1e-9)
        val fits = RenderPlanner.plan(geometry(columns = 40, columnWidth = 100f, rows = 250), options(XlsxContract.KEY_SCALE to 0.89))
        assertTrue(fits.width.toLong() * fits.pages.single().height <= XlsxContract.MAX_RENDER_PIXELS)
    }

    @Test
    fun `pages split a tall render within the side ceiling`() {
        val geometry = geometry(rows = 1000)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true))
        assertEquals(listOf(1 to 819, 820 to 1000), plan.pages.map { it.first to it.last })
        plan.pages.forEach { assertTrue(it.height <= XlsxContract.MAX_RENDER_SIDE) }
        assertEquals(listOf("image-1.png", "image-2.png"), plan.pages.map { it.name })
        assertContinuous(plan, geometry)
    }

    @Test
    fun `maxRows cuts every page after that many rows and names the pages after outputName`() {
        val geometry = geometry(rows = 100)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 30, XlsxContract.KEY_OUTPUT_NAME to "report.png"))
        assertEquals(listOf("A1:C30", "A31:C60", "A61:C90", "A91:C100"), plan.pages.map { it.range })
        assertEquals(listOf("report-1.png", "report-2.png", "report-3.png", "report-4.png"), plan.pages.map { it.name })
        assertEquals(listOf(601, 601, 601, 201), plan.pages.map { it.height })
        assertContinuous(plan, geometry)
        val bare = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 60, XlsxContract.KEY_OUTPUT_NAME to "report", XlsxContract.KEY_IMAGE_FORMAT to "webp"))
        assertEquals(listOf("report-1.webp", "report-2.webp"), bare.pages.map { it.name })
        assertEquals(listOf(mapOf("index" to 1, "name" to "report-1.webp", "range" to "A1:C60", "width" to 193, "height" to 1201)), bare.document().take(1))
        assertEquals(listOf("index", "name", "range", "width", "height"), bare.document().first().keys.toList())
    }

    @Test
    fun `maxHeight bounds every page`() {
        val geometry = geometry(rows = 100)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_HEIGHT to 201))
        assertEquals(10, plan.pages.size)
        plan.pages.forEach { assertEquals(201, it.height) }
        assertContinuous(plan, geometry)
        val headed = RenderPlanner.plan(geometry(rows = 100, headings = true), options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_HEIGHT to 201, XlsxContract.KEY_HEADINGS to true))
        headed.pages.forEach { assertTrue(it.height <= 201) }
        assertEquals(8, headed.pages.first().last)
    }

    @Test
    fun `frozen rows repeat atop the later pages and maxRows does not count them`() {
        val geometry = geometry(rows = 21, freezeRows = 1)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10))
        assertEquals(listOf(1 to 11, 12 to 21), plan.pages.map { it.first to it.last })
        assertEquals(listOf(0, 1), plan.pages.map { it.repeat })
        assertEquals(listOf(221, 221), plan.pages.map { it.height })
        assertContinuous(plan, geometry)
        val explicit = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10, XlsxContract.KEY_REPEAT_ROWS to 2))
        assertEquals(listOf(1 to 12, 13 to 21), explicit.pages.map { it.first to it.last })
        assertEquals(listOf(0, 2), explicit.pages.map { it.repeat })
        val none = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10, XlsxContract.KEY_REPEAT_ROWS to 0))
        assertEquals(listOf(1 to 10, 11 to 20, 21 to 21), none.pages.map { it.first to it.last })
    }

    @Test
    fun `the default repeated rows are the frozen rows inside the range`() {
        val paged = options(XlsxContract.KEY_PAGES to true)
        assertEquals(0, RenderPlanner.repeatRows(geometry(rows = 20, firstRow = 5, freezeRows = 1), paged))
        assertEquals(2, RenderPlanner.repeatRows(geometry(rows = 20, firstRow = 5, freezeRows = 6), paged))
        assertEquals(0, RenderPlanner.repeatRows(geometry(rows = 20, freezeRows = 3), options()))
        // Frozen rows ending inside a merge repeat nothing; an explicit count there fails. zh-CN: 止于合并区域中间的冻结行不重复; 显式给出的则失败.
        val merged = geometry(rows = 20, freezeRows = 2, merges = listOf(CellRange(2, 1, 3, 2)))
        assertEquals(0, RenderPlanner.repeatRows(merged, paged))
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { RenderPlanner.repeatRows(merged, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_REPEAT_ROWS to 2)) }
        assertEquals(3, RenderPlanner.repeatRows(merged, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_REPEAT_ROWS to 3)))
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { RenderPlanner.repeatRows(geometry(rows = 10), options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_REPEAT_ROWS to 10)) }
    }

    @Test
    fun `pages never cut through a merge`() {
        val merges = listOf(CellRange(9, 1, 12, 1), CellRange(28, 2, 33, 3), CellRange(50, 1, 50, 3))
        val geometry = geometry(rows = 100, merges = merges)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10))
        assertEquals(8, plan.pages[0].last)
        assertEquals(9, plan.pages[1].first)
        assertContinuous(plan, geometry)
        plan.pages.forEach { assertTrue(it.last - it.first + 1 <= 10) }
    }

    @Test
    fun `a merged block taller than maxRows fails with LIMIT_EXCEEDED without maxScale`() {
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            RenderPlanner.plan(geometry(rows = 30, merges = listOf(CellRange(1, 1, 12, 1))), options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10))
        }
        assertNull(failure.maxScale)
        assertTrue(failure.message, failure.message!!.contains("rows 1..12 form a merged block of 12 rows"))
    }

    @Test
    fun `hidden rows count for no page`() {
        val heights = FloatArray(20) { if (it in 4..8) 0f else 20f }
        val geometry = geometry(rows = 20, heights = heights)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 10))
        assertEquals(listOf(1 to 15, 16 to 20), plan.pages.map { it.first to it.last })
        assertEquals(201, plan.pages[0].height)
        assertContinuous(plan, geometry)
    }

    @Test
    fun `more than MAX_RENDER_PAGES pages fail with LIMIT_EXCEEDED`() {
        val limit = RenderPlanner.plan(geometry(rows = 4 * XlsxContract.MAX_RENDER_PAGES), options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 4))
        assertEquals(XlsxContract.MAX_RENDER_PAGES, limit.pages.size)
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            RenderPlanner.plan(geometry(rows = 4 * XlsxContract.MAX_RENDER_PAGES + 1), options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 4))
        }
        assertTrue(failure.message, failure.message!!.contains("more than ${XlsxContract.MAX_RENDER_PAGES} pages"))
        assertNull(failure.maxScale)
    }

    @Test
    fun `fifty thousand rows page within the ceilings`() {
        val merges = (1..500).map { CellRange(it * 100 - 3, 1, it * 100 + 2, 1) }.filter { it.lastRow <= 50_001 }
        val geometry = geometry(rows = 50_001, freezeRows = 1, merges = merges)
        val plan = RenderPlanner.plan(geometry, options(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_SCALE to 0.5))
        assertTrue(plan.pages.size in 2..XlsxContract.MAX_RENDER_PAGES)
        plan.pages.forEach {
            assertTrue(it.height <= XlsxContract.MAX_RENDER_SIDE)
            assertTrue(plan.width.toLong() * it.height <= XlsxContract.MAX_RENDER_PIXELS)
        }
        plan.pages.drop(1).forEach { assertEquals(1, it.repeat) }
        assertContinuous(plan, geometry)
    }

    @Test
    fun `allocation failures carry the largest scale below the asked one`() {
        val failure = RenderPlanner.allocationFailed(geometry(), options(XlsxContract.KEY_SCALE to 2), 385, 401)
        assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, failure.code)
        assertEquals(1.99, failure.maxScale!!, 1e-9)
        assertNull(RenderPlanner.allocationFailed(geometry(), options(XlsxContract.KEY_SCALE to 0.25), 49, 51).maxScale)
    }

}
