package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * The range check and the `renderImage` options of the viewer's image export (roadmap P12.1, D383).
 * zh-CN: 查看器图片导出的范围检查与 `renderImage` 选项 (路线图 P12.1, D383).
 */
class ViewerExportTest {

    private fun problem(range: String, kind: ExportKind, used: Boolean = false) =
        ViewerExport.problem(ExportSettings(used = used, range = range), kind, SheetLimits.XLSX)

    @Test
    fun aWorkbookTakesTheUsedRangeOrAnyValidRange() {
        assertNull(problem("", ExportKind.FULL, used = true))
        assertNull(problem("not a range", ExportKind.FULL, used = true))
        assertNull(problem("A1:F30", ExportKind.FULL))
        assertNull(problem(" B2:C100000 ", ExportKind.FULL))
        assertEquals(ViewerExport.RangeProblem.MISSING, problem(" ", ExportKind.FULL))
        assertEquals(ViewerExport.RangeProblem.INVALID, problem("B2:", ExportKind.FULL))
    }

    @Test
    fun aPagedFileTakesARangeOfAtMost5000Rows() {
        // The used range is not offered for a paged file. zh-CN: 分页打开的文件不提供已用范围.
        assertEquals(ViewerExport.RangeProblem.MISSING, problem("", ExportKind.PAGED, used = true))
        assertNull(problem("A1:Z5000", ExportKind.PAGED))
        assertNull(problem("A10001:C15000", ExportKind.PAGED))
        assertEquals(ViewerExport.RangeProblem.TOO_MANY_ROWS, problem("A1:Z5001", ExportKind.PAGED))
        assertEquals(ViewerExport.RangeProblem.INVALID, problem("B2:", ExportKind.PAGED))
    }

    @Test
    fun theOptionsCarryTheSheetAndOnlyAChosenRange() {
        val used = ViewerExport.values(ExportSettings(used = true, range = "A1:B2"), 2, "book-image.png")
        assertEquals(2, used[XlsxContract.KEY_SHEET_INDEX])
        assertFalse(used.containsKey(XlsxContract.KEY_RANGE))
        assertEquals(false, used[XlsxContract.KEY_PAGES])
        assertEquals(2.0, used[XlsxContract.KEY_SCALE])
        assertEquals(XlsxContract.IMAGE_FORMAT_PNG, used[XlsxContract.KEY_IMAGE_FORMAT])
        assertEquals("book-image.png", used[XlsxContract.KEY_OUTPUT_NAME])
        val chosen = ViewerExport.values(
            ExportSettings(used = false, range = " A1:B2 ", scale = 4.0, headings = true, format = XlsxContract.IMAGE_FORMAT_WEBP, pages = true),
            1,
            "book-image.webp",
        )
        assertEquals("A1:B2", chosen[XlsxContract.KEY_RANGE])
        assertEquals(true, chosen[XlsxContract.KEY_PAGES])
        assertEquals(true, chosen[XlsxContract.KEY_HEADINGS])
        assertEquals(4.0, chosen[XlsxContract.KEY_SCALE])
    }

}
