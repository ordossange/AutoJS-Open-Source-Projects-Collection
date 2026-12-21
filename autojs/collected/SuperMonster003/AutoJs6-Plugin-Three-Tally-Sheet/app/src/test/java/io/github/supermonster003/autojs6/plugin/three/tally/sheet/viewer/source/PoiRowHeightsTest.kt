package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import java.io.File
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Row heights of sheets read through POI (decision D352): a worksheet without `<sheetFormatPr>` reads a default row height
 * of 0 in POI, which drew every row of such a file 0 high in the viewer and in rendered images.
 *
 * zh-CN: 经 POI 读取的 sheet 的行高 (决策 D352): 没有 `<sheetFormatPr>` 的工作表在 POI 中默认行高为 0, 这曾使查看器与渲染图片把此类文件的每一行画成 0 高.
 */
class PoiRowHeightsTest {

    @get:Rule
    val folder = TemporaryFolder()

    @Test
    fun anXlsxSheetWithoutAFormatUsesExcelsDefaultRowHeight() {
        val file = write("bare.xlsx", XSSFWorkbook()) { sheet ->
            sheet as XSSFSheet
            sheet.ctWorksheet.unsetSheetFormatPr()
            sheet.getRow(1).heightInPoints = 30f
            sheet.getRow(2).zeroHeight = true
            sheet.getRow(3).ctRow.apply { ht = 0.0; customHeight = true }
        }
        read(file) { content, poi ->
            assertEquals("precondition: POI reads no default", 0f, poi.defaultRowHeightInPoints)
            assertEquals(20f, content.defaultRowHeight)
            assertArrayEquals(floatArrayOf(20f, 40f, 0f, 0f, 20f), content.rowSizes(), 0.001f)
            assertEquals(20.0, Images.rowPixels(poi, 0), 0.001)
            assertEquals(20.0, Images.rowPixels(poi, 99), 0.001)
            assertEquals(40.0, Images.rowPixels(poi, 1), 0.001)
        }
    }

    @Test
    fun aDefaultRowHeightTheFileSetsIsKept() {
        val file = write("format.xlsx", XSSFWorkbook()) { sheet ->
            sheet.defaultRowHeightInPoints = 18f
            sheet.getRow(1).heightInPoints = 30f
        }
        read(file) { content, _ ->
            assertEquals(24f, content.defaultRowHeight)
            assertArrayEquals(floatArrayOf(24f, 40f, 24f, 24f, 24f), content.rowSizes(), 0.001f)
        }
    }

    @Test
    fun xlsRowsKeepTheirHeights() {
        val file = write("rows.xls", HSSFWorkbook()) { sheet ->
            sheet.getRow(1).heightInPoints = 30f
            sheet.getRow(2).zeroHeight = true
        }
        read(file) { content, poi ->
            // A new xls sheet's default is POI's 255 twips (12.75 points), which the file keeps.
            // zh-CN: 新建 xls 工作表的默认行高是 POI 的 255 缇 (12.75 点), 文件保留此值.
            assertEquals(12.75f, poi.defaultRowHeightInPoints)
            assertEquals(17f, content.defaultRowHeight)
            assertArrayEquals(floatArrayOf(17f, 40f, 0f, 17f, 17f), content.rowSizes(), 0.001f)
            assertEquals(40.0, Images.rowPixels(poi, 1), 0.001)
        }
    }

    /** Writes a workbook whose sheet `a` has a value in each of A1:A5, after [shape] adjusts the sheet. */
    private fun write(name: String, workbook: Workbook, shape: (Sheet) -> Unit): File {
        val file = folder.root.resolve(name)
        workbook.use { book ->
            val sheet = book.createSheet("a")
            repeat(5) { sheet.createRow(it).createCell(0).setCellValue(it + 1.0) }
            shape(sheet)
            file.outputStream().use { book.write(it) }
        }
        return file
    }

    private fun read(file: File, block: (SheetContent, Sheet) -> Unit) {
        val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook)
        try {
            source.open(source.sheets.first { it.name == "a" }).use { content -> block(content, source.book.workbook.getSheet("a")) }
        } finally {
            source.close()
        }
    }
}
