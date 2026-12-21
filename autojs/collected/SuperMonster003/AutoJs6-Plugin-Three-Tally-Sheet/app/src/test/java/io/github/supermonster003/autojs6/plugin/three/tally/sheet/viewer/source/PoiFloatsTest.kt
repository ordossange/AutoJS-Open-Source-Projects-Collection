package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream
import org.apache.poi.hssf.usermodel.HSSFChildAnchor
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Roadmap P8.4, D250: `SheetContent.floats()` of a POI sheet gives its pictures and charts in drawing order with
 * two-cell, one-cell, absolute and group anchors, offsets as fractions of the cell sizes the file sets, picture bytes
 * for saving, and a sheet extent that covers them.
 * zh-CN: 路线图 P8.4, D250: POI 工作表的 `SheetContent.floats()` 按绘制顺序给出图片与图表, 支持两格, 单格, 绝对与组合锚点, 偏移为文件所设单元格
 * 尺寸的比例, 提供可保存的图片字节, 工作表范围覆盖它们.
 */
class PoiFloatsTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun xlsxGivesEveryAnchorKindInDrawingOrder() {
        open(xlsx()) { content ->
            val floats = content.floats()
            assertEquals(5, floats.size)
            assertEquals(listOf(0, 1, 2, 3, 4), floats.map { it.index })

            val two = floats[0].anchor as FloatAnchor.TwoCell
            assertPoint(CellPoint(2, 0.5f, 3, 0.25f), two.from)
            assertPoint(CellPoint(4, 0f, 6, 0f), two.to)
            assertEquals(FloatKind.PICTURE, floats[0].kind)
            assertEquals("png", floats[0].format)
            assertEquals("image/png", floats[0].mimeType)
            assertArrayEquals(PNG, content.pictureData(floats[0]))

            val one = floats[1].anchor as FloatAnchor.OneCell
            assertPoint(CellPoint(5, 0f, 1, 0f), one.from)
            assertEquals(100f, one.width, EPSILON)
            assertEquals(50f, one.height, EPSILON)

            val absolute = floats[2].anchor as FloatAnchor.Absolute
            assertEquals(30f, absolute.x, EPSILON)
            assertEquals(40f, absolute.y, EPSILON)
            assertEquals(60f, absolute.width, EPSILON)
            assertEquals(20f, absolute.height, EPSILON)
            assertEquals("jpeg", floats[2].format)
            assertArrayEquals(JPEG, content.pictureData(floats[2]))

            val child = floats[3].anchor as FloatAnchor.Child
            assertEquals(0.5f, child.left, EPSILON)
            assertEquals(0f, child.top, EPSILON)
            assertEquals(1f, child.right, EPSILON)
            assertEquals(0.5f, child.bottom, EPSILON)
            assertPoint(CellPoint(7, 0f, 7, 0f), (child.group as FloatAnchor.TwoCell).from)

            assertEquals(FloatKind.CHART, floats[4].kind)
            assertEquals("Sales", floats[4].title)
            assertNull(content.pictureData(floats[4]))

            // The floats reach column 10 and row 12 of an otherwise empty sheet. zh-CN: 浮动对象延伸到原本为空的工作表的第 10 列与第 12 行.
            assertEquals(12, content.rowCount)
            assertEquals(10, content.columnCount)
        }
    }

    @Test
    fun xlsGivesPicturesAndGroups() {
        open(xls()) { content ->
            val floats = content.floats()
            assertEquals(2, floats.size)
            val two = floats[0].anchor as FloatAnchor.TwoCell
            assertPoint(CellPoint(2, 0.5f, 3, 0.25f), two.from)
            assertPoint(CellPoint(4, 0f, 6, 0f), two.to)
            assertEquals("png", floats[0].format)
            assertArrayEquals(PNG, content.pictureData(floats[0]))
            val child = floats[1].anchor as FloatAnchor.Child
            assertEquals(0.5f, child.left, EPSILON)
            assertEquals(0f, child.top, EPSILON)
            assertEquals(1f, child.right, EPSILON)
            assertEquals(0.5f, child.bottom, EPSILON)
            assertEquals("jpeg", floats[1].format)
            assertTrue(content.rowCount >= 8)
            assertTrue(content.columnCount >= 8)
        }
    }

    /**
     * A chart in the viewer takes the series colors of the workbook theme, as `getChart` reads them (roadmap Q162): the
     * Excel fixture writes every series color as a scheme color (accent1, accent2, ...), which reads as no color without
     * the theme.
     * zh-CN: 查看器中的图表取工作簿主题的系列颜色, 与 `getChart` 的读取一致 (路线图 Q162): Excel 夹具把每个系列颜色写成配色方案颜色 (accent1,
     * accent2, ...), 没有主题时读作没有颜色.
     */
    @Test
    fun chartSeriesTakeTheColorsOfTheWorkbookTheme() {
        val file = temp.newFile("charts.xlsx").apply { writeBytes(RepositoryFiles.path("samples/fixtures/office/excel-charts.xlsx").toFile().readBytes()) }
        val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook)
        try {
            source.open(source.sheets.first { it.name == "Charts" }).use { content ->
                val models = content.floats().mapNotNull { it.chart as? ChartModel }.filter { it.type !in ChartModel.ROUND_TYPES && it.series.isNotEmpty() }
                assertTrue("charts: ${models.size}", models.isNotEmpty())
                for (model in models) {
                    assertEquals("${model.title}", EXCEL_ACCENTS.take(model.series.size), model.series.map { it.color })
                }
            }
        } finally {
            source.close()
        }
    }

    @Test
    fun fileNamesAreSafe() {
        val anchor = FloatAnchor.Absolute(0f, 0f, 1f, 1f)
        assertEquals("a_b.png", SheetFloat(0, FloatKind.PICTURE, anchor, name = "a/b", picture = "p", format = "png").fileName)
        assertEquals("picture3.jpg", SheetFloat(2, FloatKind.PICTURE, anchor, picture = "p", format = "jpeg").fileName)
        assertEquals("image/bmp", SheetFloat(0, FloatKind.PICTURE, anchor, picture = "p", format = "dib").mimeType)
    }

    // Workbooks. zh-CN: 工作簿.

    /**
     * Column B is 140 dp wide and row 3 is 40 dp high (others 56 dp and 20 dp). Pictures 2 and 3 are turned into a
     * one-cell and an absolute anchor in the drawing XML, which POI does not write itself.
     * zh-CN: B 列宽 140 dp, 第 3 行高 40 dp (其余为 56 dp 与 20 dp). 图片 2 与 3 在绘图 XML 中改为单格锚点与绝对锚点, POI 自己不会写出这两种.
     */
    private fun xlsx(): File {
        val raw = temp.newFile("raw.xlsx")
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("floats")
            sheet.setColumnWidth(1, 20 * 256)
            sheet.createRow(2).heightInPoints = 30f
            val png = book.addPicture(PNG, Workbook.PICTURE_TYPE_PNG)
            val jpeg = book.addPicture(JPEG, Workbook.PICTURE_TYPE_JPEG)
            val drawing = sheet.createDrawingPatriarch()
            drawing.createPicture(XSSFClientAnchor(emu(70), emu(10), 0, 0, 1, 2, 3, 5), png)
            drawing.createPicture(XSSFClientAnchor(0, 0, 0, 0, 4, 0, 6, 3), png)
            drawing.createPicture(XSSFClientAnchor(0, 0, 0, 0, 0, 0, 1, 1), jpeg)
            val group = drawing.createGroup(XSSFClientAnchor(0, 0, 0, 0, 6, 6, 8, 8))
            group.setCoordinates(0, 0, 1000, 1000)
            val child = group.createPicture(XSSFClientAnchor(), jpeg)
            val xfrm = child.ctPicture.spPr.xfrm
            xfrm.off.x = 500L
            xfrm.off.y = 0L
            xfrm.ext.cx = 500L
            xfrm.ext.cy = 500L
            val chart = drawing.createChart(XSSFClientAnchor(0, 0, 0, 0, 8, 8, 10, 12))
            chart.setTitleText("Sales")
            raw.outputStream().use(book::write)
        }
        val file = temp.newFile("floats.xlsx")
        patch(raw, file)
        return file
    }

    private fun patch(from: File, to: File) {
        ZipFile(from).use { zip ->
            ZipOutputStream(to.outputStream()).use { out ->
                for (entry in zip.entries()) {
                    var bytes = zip.getInputStream(entry).use { it.readBytes() }
                    if (entry.name == "xl/drawings/drawing1.xml") bytes = anchors(String(bytes, Charsets.UTF_8)).toByteArray(Charsets.UTF_8)
                    out.putNextEntry(ZipEntry(entry.name))
                    out.write(bytes)
                    out.closeEntry()
                }
            }
        }
    }

    private fun anchors(xml: String): String {
        val all = Regex("<xdr:twoCellAnchor[^>]*>.*?</xdr:twoCellAnchor>", RegexOption.DOT_MATCHES_ALL).findAll(xml).toList()
        assertTrue("anchors in the drawing", all.size >= 3)
        val one = all[1].value
            .replace(Regex("<xdr:twoCellAnchor[^>]*>"), "<xdr:oneCellAnchor>")
            .replace("</xdr:twoCellAnchor>", "</xdr:oneCellAnchor>")
            .replace(Regex("<xdr:to>.*?</xdr:to>", RegexOption.DOT_MATCHES_ALL), "<xdr:ext cx=\"${emu(100)}\" cy=\"${emu(50)}\"/>")
        val absolute = all[2].value
            .replace(Regex("<xdr:twoCellAnchor[^>]*>"), "<xdr:absoluteAnchor>")
            .replace("</xdr:twoCellAnchor>", "</xdr:absoluteAnchor>")
            .replace(
                Regex("<xdr:from>.*?</xdr:from>\\s*<xdr:to>.*?</xdr:to>", RegexOption.DOT_MATCHES_ALL),
                "<xdr:pos x=\"${emu(30)}\" y=\"${emu(40)}\"/><xdr:ext cx=\"${emu(60)}\" cy=\"${emu(20)}\"/>",
            )
        return xml.substring(0, all[1].range.first) + one + xml.substring(all[1].range.last + 1, all[2].range.first) + absolute +
            xml.substring(all[2].range.last + 1)
    }

    private fun xls(): File {
        val file = temp.newFile("floats.xls")
        HSSFWorkbook().use { book ->
            val sheet = book.createSheet("floats")
            sheet.setColumnWidth(1, 20 * 256)
            sheet.createRow(2).heightInPoints = 30f
            val png = book.addPicture(PNG, Workbook.PICTURE_TYPE_PNG)
            val jpeg = book.addPicture(JPEG, Workbook.PICTURE_TYPE_JPEG)
            val patriarch = sheet.createDrawingPatriarch()
            patriarch.createPicture(HSSFClientAnchor(512, 64, 0, 0, 1, 2, 3, 5), png)
            val group = patriarch.createGroup(HSSFClientAnchor(0, 0, 0, 0, 6, 6, 8, 8))
            group.setCoordinates(0, 0, 1000, 1000)
            group.createPicture(HSSFChildAnchor(500, 0, 1000, 500), jpeg)
            file.outputStream().use(book::write)
        }
        return file
    }

    private fun open(file: File, block: (SheetContent) -> Unit) {
        val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook)
        try {
            source.open(source.sheets.first()).use(block)
        } finally {
            source.close()
        }
    }

    private fun assertPoint(expected: CellPoint, actual: CellPoint) {
        assertEquals("column", expected.column, actual.column)
        assertEquals("column fraction", expected.columnFraction, actual.columnFraction, EPSILON)
        assertEquals("row", expected.row, actual.row)
        assertEquals("row fraction", expected.rowFraction, actual.rowFraction, EPSILON)
    }

    private fun emu(dp: Int): Int = dp * 9525

    private companion object {

        const val EPSILON = 0.001f

        /** accent1 to accent6 of the theme of `excel-charts.xlsx`. zh-CN: `excel-charts.xlsx` 主题的 accent1 到 accent6. */
        val EXCEL_ACCENTS = listOf(0x156082, 0xE97132, 0x196B24, 0x0F9ED5, 0xA02B93, 0x4EA72E)

        val PNG = byteArrayOf(0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A, 1, 2, 3)

        val JPEG = byteArrayOf(0xFF.toByte(), 0xD8.toByte(), 0xFF.toByte(), 0xE0.toByte(), 4, 5, 6)

    }

}
