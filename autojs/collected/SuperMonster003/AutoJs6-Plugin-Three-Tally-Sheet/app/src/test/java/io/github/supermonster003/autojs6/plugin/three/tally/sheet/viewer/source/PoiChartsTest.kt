package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.BarDirection
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Roadmap P8.5, D249: the chart floats of a POI sheet carry their models. The viewer draws the cached points and reads
 * the cells (on another sheet too) only for an empty cache; the editor reads every point and series name from the
 * cells, so a changed cell changes only the models of the charts that refer to it. Top-level charts have the index and
 * name of the API; an Excel 2016 chart is an unsupported model.
 * zh-CN: 路线图 P8.5, D249: POI 工作表的图表浮动对象带有模型. 查看器绘制缓存的数据点, 只在缓存为空时读取单元格 (包括其他工作表上的);
 * 编辑器从单元格读取所有数据点与系列名, 因此改动单元格只改变引用它的图表的模型. 顶层图表带有 API 的序号与名称; Excel 2016 图表是不受支持的模型.
 */
class PoiChartsTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun theViewerDrawsTheCachesAndTheEditorTheCells() {
        val file = book()
        charts(file, editing = false) { models ->
            assertEquals(2, models.size)
            val first = models[0]
            assertEquals(1, first.index)
            assertEquals(XlsxContract.CHART_TYPE_COLUMN, first.type)
            assertEquals(listOf(1.0, 2.0, 3.0), first.series[0].values.points)
            assertEquals("Sales", first.series[0].name?.text)
            assertEquals(listOf("Jan", "Feb", "Mar"), first.series[0].categories?.points)
            assertEquals(2, models[1].index)
            assertEquals(listOf(4.0, 5.0, 6.0), models[1].series[0].values.points)
        }
        charts(file, editing = true) { models ->
            val first = models[0]
            assertEquals("the edited cell", listOf(9.0, 2.0, 3.0), first.series[0].values.points)
            assertEquals("Revenue", first.series[0].name?.text)
            assertEquals(1, first.index)
            assertEquals(listOf(4.0, 5.0, 6.0), models[1].series[0].values.points)
        }
    }

    @Test
    fun anEditChangesOnlyTheModelsOfItsCharts() {
        val file = book()
        val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook, editing = true)
        try {
            val sheet = source.sheets.first { it.name == "charts" }
            val before = source.open(sheet).use { content -> models(content) }
            source.book.workbook.getSheet("data").getRow(2).getCell(2).setCellValue(50.0)
            val after = source.open(sheet).use { content -> models(content) }
            assertEquals("chart 1 does not use C3", before[0], after[0])
            assertNotEquals(before[1], after[1])
            assertEquals(listOf(4.0, 50.0, 6.0), after[1].series[0].values.points)
        } finally {
            source.close()
        }
    }

    @Test
    fun anEmptyCacheIsReadFromTheCellsOfTheOtherSheet() {
        val file = book(dropCaches = true)
        charts(file, editing = false) { models ->
            assertEquals(listOf(9.0, 2.0, 3.0), models[0].series[0].values.points)
            assertEquals(listOf(4.0, 5.0, 6.0), models[1].series[0].values.points)
        }
    }

    @Test
    fun anExcel2016ChartIsAnUnsupportedModel() {
        val file = book(chartex = true)
        charts(file, editing = false) { models ->
            assertEquals(2, models.size)
            assertTrue(models[0].supported)
            assertFalse(models[1].supported)
            assertEquals(XlsxContract.CHART_TYPE_OTHER, models[1].type)
            assertTrue(models[1].unsupported.toString(), models[1].unsupported.any { it.startsWith("Excel 2016 chart") })
            assertEquals(2, models[1].index)
        }
    }

    /**
     * Sheet `data` holds months in A2:A4 and two columns of numbers; sheet `charts` holds a column chart of B and one of
     * C. After plotting, B2 becomes 9 and the name in B1 Revenue, so the caches and the cells differ.
     * zh-CN: 工作表 `data` 的 A2:A4 为月份, 另有两列数字; 工作表 `charts` 有分别基于 B 列与 C 列的柱形图. 绘制后 B2 改为 9, B1 的名称改为
     * Revenue, 使缓存与单元格不同.
     */
    private fun book(dropCaches: Boolean = false, chartex: Boolean = false): File {
        val raw = temp.newFile("raw.xlsx")
        XSSFWorkbook().use { book ->
            val data = book.createSheet("data")
            val rows = listOf(listOf("Month", "Sales", "Cost"), listOf("Jan", 1.0, 4.0), listOf("Feb", 2.0, 5.0), listOf("Mar", 3.0, 6.0))
            rows.forEachIndexed { r, values ->
                val row = data.createRow(r)
                values.forEachIndexed { c, v -> if (v is Double) row.createCell(c).setCellValue(v) else row.createCell(c).setCellValue(v as String) }
            }
            val sheet = book.createSheet("charts")
            val drawing = sheet.createDrawingPatriarch()
            for (column in 1..2) {
                val chart = drawing.createChart(XSSFClientAnchor(0, 0, 0, 0, 0, (column - 1) * 12, 8, column * 12))
                val months = XDDFDataSourcesFactory.fromStringCellRange(data, CellRangeAddress(1, 3, 0, 0))
                val numbers = XDDFDataSourcesFactory.fromNumericCellRange(data, CellRangeAddress(1, 3, column, column))
                val plot = chart.createData(ChartTypes.BAR, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT)) as XDDFBarChartData
                plot.barDirection = BarDirection.COL
                plot.addSeries(months, numbers).setTitle(data.getRow(0).getCell(column).stringCellValue, CellReference("data", 0, column, true, true))
                chart.plot(plot)
            }
            data.getRow(1).getCell(1).setCellValue(9.0)
            data.getRow(0).getCell(1).setCellValue("Revenue")
            raw.outputStream().use(book::write)
        }
        if (!dropCaches && !chartex) return raw
        val file = temp.newFile("charts.xlsx")
        ZipFile(raw).use { zip ->
            ZipOutputStream(file.outputStream()).use { out ->
                for (entry in zip.entries()) {
                    var text = zip.getInputStream(entry).use { String(it.readBytes(), Charsets.UTF_8) }
                    if (dropCaches && entry.name.startsWith("xl/charts/chart")) {
                        text = text.replace(Regex("<c:numCache>.*?</c:numCache>", RegexOption.DOT_MATCHES_ALL), "")
                    }
                    if (chartex && entry.name == "xl/drawings/drawing1.xml") text = chartex(text)
                    out.putNextEntry(ZipEntry(entry.name))
                    out.write(text.toByteArray(Charsets.UTF_8))
                    out.closeEntry()
                }
            }
        }
        return file
    }

    /** The second chart frame turned into an Excel 2016 one. zh-CN: 把第二个图表框改成 Excel 2016 图表框. */
    private fun chartex(xml: String): String {
        val data = Regex("<a:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/chart\">\\s*<c:chart ([^>]*?)/>").findAll(xml).toList()
        assertEquals(2, data.size)
        val second = data[1]
        val attributes = second.groupValues[1].replace("xmlns:c=\"http://schemas.openxmlformats.org/drawingml/2006/chart\"", "")
        val replaced = "<a:graphicData uri=\"$CHARTEX\"><cx:chart xmlns:cx=\"$CHARTEX\" $attributes/>"
        return xml.substring(0, second.range.first) + replaced + xml.substring(second.range.last + 1)
    }

    private fun charts(file: File, editing: Boolean, block: (List<ChartModel>) -> Unit) {
        val source = PoiSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL)) as PoiBook, editing = editing)
        try {
            source.open(source.sheets.first { it.name == "charts" }).use { content -> block(models(content)) }
        } finally {
            source.close()
        }
    }

    private fun models(content: SheetContent): List<ChartModel> =
        content.floats().filter { it.kind == FloatKind.CHART }.map { it.chart as ChartModel }

    private companion object {

        const val CHARTEX = "http://schemas.microsoft.com/office/drawing/2014/chartex"

    }

}
