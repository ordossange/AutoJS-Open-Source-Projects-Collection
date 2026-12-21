package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The options of `planRenderImage` / `renderImage` (host contract "Render To Image", roadmap P10.2 / P10.3, D252, D345).
 * zh-CN: `planRenderImage` / `renderImage` 的选项 (宿主契约 "Render To Image", 路线图 P10.2 / P10.3, D252, D345).
 */
class RenderOptionsTest {

    private fun render(vararg entries: Pair<String, Any?>): RenderOptions {
        val values = MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to 2, *entries))
        return RenderOptions.of(XlsxOptions(values), values)
    }

    @Test
    fun `the defaults draw one png at scale 1 with grid lines on white`() {
        val options = render()
        assertEquals(1.0, options.scale, 0.0)
        assertFalse(options.headings)
        assertTrue(options.gridLines)
        assertEquals(RenderOptions.WHITE, options.background)
        assertEquals(XlsxContract.IMAGE_FORMAT_PNG, options.format)
        assertEquals(XlsxContract.DEFAULT_RENDER_QUALITY, options.quality)
        assertFalse(options.pages)
        assertNull(options.maxRows)
        assertNull(options.maxHeight)
        assertNull(options.repeatRows)
        assertNull(options.outputName)
        assertNull(options.planId)
        assertEquals(XlsxContract.SOURCE_FILE, options.sourceKind)
    }

    @Test
    fun `out of range options fail with INVALID_ARGUMENT`() {
        listOf<Pair<String, Any?>>(
            XlsxContract.KEY_SCALE to 0.2,
            XlsxContract.KEY_SCALE to 4.5,
            XlsxContract.KEY_SCALE to "2",
            XlsxContract.KEY_QUALITY to 101,
            XlsxContract.KEY_QUALITY to -1,
            XlsxContract.KEY_BACKGROUND to "red",
            XlsxContract.KEY_BACKGROUND to "#12345",
            XlsxContract.KEY_IMAGE_FORMAT to "gif",
            XlsxContract.KEY_MAX_ROWS to 0,
            XlsxContract.KEY_MAX_HEIGHT to 0,
            XlsxContract.KEY_MAX_HEIGHT to XlsxContract.MAX_RENDER_SIDE + 1,
            XlsxContract.KEY_REPEAT_ROWS to -1,
            XlsxContract.KEY_SOURCE_KIND to "url",
            XlsxContract.KEY_HEADINGS to "yes",
        ).forEach { entry ->
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { render(entry) }
        }
        assertEquals(0.25, render(XlsxContract.KEY_SCALE to 0.25).scale, 0.0)
        assertEquals(4.0, render(XlsxContract.KEY_SCALE to 4).scale, 0.0)
        assertEquals(XlsxContract.MAX_RENDER_SIDE, render(XlsxContract.KEY_MAX_HEIGHT to XlsxContract.MAX_RENDER_SIDE).maxHeight)
    }

    @Test
    fun `background colors are RRGGBB or AARRGGBB`() {
        assertEquals(0xFF336699.toInt(), render(XlsxContract.KEY_BACKGROUND to "#336699").background)
        assertEquals(0x80336699.toInt(), render(XlsxContract.KEY_BACKGROUND to "#80336699").background)
        assertEquals(0x00000000, render(XlsxContract.KEY_BACKGROUND to "#00000000").background)
        assertEquals(0xFFABCDEF.toInt(), RenderOptions.color("#abcdef"))
    }

    @Test
    fun `the format comes from imageFormat, then from the extension of outputName`() {
        assertEquals(XlsxContract.IMAGE_FORMAT_JPG, render(XlsxContract.KEY_OUTPUT_NAME to "a.JPEG").format)
        assertEquals(XlsxContract.IMAGE_FORMAT_JPG, render(XlsxContract.KEY_OUTPUT_NAME to "a.jpg").format)
        assertEquals(XlsxContract.IMAGE_FORMAT_WEBP, render(XlsxContract.KEY_OUTPUT_NAME to "report.webp").format)
        assertEquals(XlsxContract.IMAGE_FORMAT_PNG, render(XlsxContract.KEY_OUTPUT_NAME to "report").format)
        assertEquals(XlsxContract.IMAGE_FORMAT_PNG, render(XlsxContract.KEY_OUTPUT_NAME to "report.txt").format)
        assertEquals(
            XlsxContract.IMAGE_FORMAT_WEBP,
            render(XlsxContract.KEY_OUTPUT_NAME to "a.jpg", XlsxContract.KEY_IMAGE_FORMAT to XlsxContract.IMAGE_FORMAT_WEBP).format,
        )
        assertNull(render(XlsxContract.KEY_OUTPUT_NAME to "  ").outputName)
        assertNull(RenderOptions.extensionOf(".hidden"))
        assertNull(RenderOptions.extensionOf("name."))
        assertEquals("png", RenderOptions.extensionOf("a.b.png"))
    }

    @Test
    fun `the layout text ignores the style keys`() {
        val base = render(XlsxContract.KEY_RANGE to "A1:C9", XlsxContract.KEY_PAGES to true).layout
        assertEquals(
            base,
            render(
                XlsxContract.KEY_RANGE to "A1:C9", XlsxContract.KEY_PAGES to true,
                XlsxContract.KEY_GRID_LINES to false, XlsxContract.KEY_BACKGROUND to "#000000",
                XlsxContract.KEY_IMAGE_FORMAT to XlsxContract.IMAGE_FORMAT_JPG, XlsxContract.KEY_QUALITY to 10,
                XlsxContract.KEY_PLAN_ID to "abc",
            ).layout,
        )
        // Equal values written differently give the same text. zh-CN: 写法不同但值相同时文本相同.
        assertEquals(render(XlsxContract.KEY_SCALE to 2).layout, render(XlsxContract.KEY_SCALE to 2.0).layout)
        assertEquals(render().layout, render(XlsxContract.KEY_SCALE to 1).layout)
        listOf<Pair<String, Any?>>(
            XlsxContract.KEY_RANGE to "A1:C8",
            XlsxContract.KEY_SCALE to 1.5,
            XlsxContract.KEY_HEADINGS to true,
            XlsxContract.KEY_PAGES to false,
            XlsxContract.KEY_MAX_ROWS to 5,
            XlsxContract.KEY_REPEAT_ROWS to 1,
            XlsxContract.KEY_OUTPUT_NAME to "x.png",
            XlsxContract.KEY_TITLE to "T",
            XlsxContract.KEY_SHEET to "Data",
        ).forEach { (key, value) ->
            val changed = mutableMapOf<String, Any?>(XlsxContract.KEY_RANGE to "A1:C9", XlsxContract.KEY_PAGES to true)
            changed[key] = value
            assertNotEquals(key, base, render(*changed.toList().toTypedArray()).layout)
        }
    }

    @Test
    fun `the run plan id is a digest of the layout and the plan`() {
        val a = render(XlsxContract.KEY_PAGES to true)
        val b = render(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 3)
        val document = """[{"index":1,"name":"image-1.png","range":"A1:B2","width":10,"height":10}]"""
        assertEquals(a.digest(document), render(XlsxContract.KEY_PAGES to true, XlsxContract.KEY_QUALITY to 5).digest(document))
        assertEquals(64, a.digest(document).length)
        assertNotEquals(a.digest(document), b.digest(document))
        assertNotEquals(a.digest(document), a.digest(document.replace("\"height\":10", "\"height\":11")))
    }

}
