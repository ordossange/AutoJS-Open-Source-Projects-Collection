package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartGroup
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSeries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Xml
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

/**
 * The ods chart export of roadmap P7.6: [OdsChartWriter] alone, the charts of the LibreOffice and Excel fixtures saved
 * as ods and read back, charts of all eight types added with `addChart` and saved as ods, and the parts ODF cannot hold.
 *
 * zh-CN: 路线图 P7.6 的 ods 图表导出: 单独的 [OdsChartWriter], LibreOffice 与 Excel 夹具中的图表另存为 ods 后读回, 用 `addChart` 添加的
 * 全部 8 种类型图表另存为 ods, 以及 ODF 容纳不了的部分.
 */
class OdsChartWriterTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `the chart fixtures survive an ods save`() {
        for (name in OdsChartReaderTest.FIXTURES) {
            val before = open(fixture(name)).use { book -> models(book) to export(book.workbook as XSSFWorkbook, name) }
            val (models, exported) = before
            val after = open(exported).use { book ->
                assertNoChartLosses(name, book.warnings)
                models(book)
            }
            assertEquals(name, OdsChartReaderTest.TYPES, after.map { it.type })
            for ((i, model) in models.withIndex()) {
                assertEquals("$name ${model.title}", project(model), project(after[i]))
                val a = model.anchor!!
                val b = after[i].anchor!!
                assertEquals("$name ${model.title} x", a.x, b.x, 1.0)
                assertEquals("$name ${model.title} y", a.y, b.y, 1.0)
                assertEquals("$name ${model.title} width", a.width, b.width, 1.0)
                assertEquals("$name ${model.title} height", a.height, b.height, 1.0)
            }
        }
    }

    @Test
    fun `charts added with addChart are saved as ods for all eight types`() {
        val workbook = dataWorkbook()
        val sheet = workbook.getSheet("Data")
        for (spec in SPECS) Charts.add(workbook, sheet, ChartSpec.parse(spec, SheetLimits.XLSX), SheetLimits.XLSX)
        val out = ByteArrayOutputStream()
        val warnings = OdsExporter.export(workbook, out)
        assertNoChartLosses("addChart", warnings)
        val file = File(temp.newFolder(), "charts.ods").apply { writeBytes(out.toByteArray()) }
        ZipFile(file).use { zip ->
            val content = zip.getInputStream(zip.getEntry("content.xml")).use { String(it.readBytes(), Charsets.UTF_8) }
            val manifest = zip.getInputStream(zip.getEntry("META-INF/manifest.xml")).use { String(it.readBytes(), Charsets.UTF_8) }
            val classes = (1..SPECS.size).map { n ->
                val part = zip.getEntry("Object $n/content.xml")
                assertNotNull("Object $n", part)
                assertTrue("Object $n", content.contains("xlink:href=\"./Object $n\""))
                assertTrue("Object $n", manifest.contains("Object $n/content.xml"))
                val xml = zip.getInputStream(part).use { String(it.readBytes(), Charsets.UTF_8) }
                wellFormed(xml)
                Regex("<chart:chart [^>]*chart:class=\"chart:([a-z]+)\"").find(xml)!!.groupValues[1]
            }
            assertEquals(listOf("bar", "bar", "line", "area", "circle", "ring", "scatter", "bubble", "radar"), classes)
            assertNull(zip.getEntry("Object ${SPECS.size + 1}/content.xml"))
        }
        open(file).use { book ->
            val models = models(book)
            assertEquals(TYPES, models.map { it.type })
            assertEquals(SPECS.indices.map { "chart ${it + 1}" }, models.map { it.title })
            val stacked = models[1]
            assertEquals(listOf("Data!\$B\$2:\$B\$5", "Data!\$C\$2:\$C\$5"), stacked.series.map { it.values.ref })
            assertEquals(listOf(listOf(1.0, 2.0, 3.0, 4.0), listOf(5.0, 6.0, 7.0, 8.0)), stacked.series.map { it.values.numbers() })
            assertEquals(listOf("North", "South"), stacked.series.map { it.name?.text })
            assertEquals("Data!\$A\$2:\$A\$5", stacked.categories)
            assertEquals(70, models[5].groups.first().holeSize)
            val bubble = models[7].series.single()
            assertEquals("Data!\$B\$2:\$B\$5", bubble.x?.ref)
            assertEquals("Data!\$C\$2:\$C\$5", bubble.values.ref)
            assertEquals("Data!\$D\$2:\$D\$5", bubble.size?.ref)
        }
    }

    @Test
    fun `literal points are read from the object's own table`() {
        val model = ChartModel(
            type = XlsxContract.CHART_TYPE_COLUMN,
            groups = listOf(
                ChartGroup(
                    XlsxContract.CHART_TYPE_COLUMN,
                    listOf(
                        ChartSeries(ChartData(null, listOf(12.0, 7.5, null)), ChartText(null, "Sales"), categories = ChartData(null, listOf("North", "South", "East")), color = 0x3366CC),
                        ChartSeries(ChartData("Missing!\$B\$2:\$B\$4", listOf(1.0, 2.0, 3.0)), ChartText(null, "Cost"), categories = ChartData(null, listOf("North", "South", "East"))),
                    ),
                ),
            ),
            title = "Literal",
        )
        val parts = OdsChartWriter.write(model, "120mm", "80mm", SheetLimits.XLSX) { if (it == null) "Data" else null }!!
        assertTrue(parts.details.toString(), parts.details.isEmpty())
        val read = OdsChartReader.read(ByteArrayInputStream(parts.content), ByteArrayInputStream(parts.styles), false) { null }
        val series = read.model!!.series
        assertEquals(listOf(null, null), series.map { it.values.ref })
        assertEquals(listOf(listOf(12.0, 7.5, null), listOf(1.0, 2.0, 3.0)), series.map { it.values.points })
        assertEquals(listOf("Sales", "Cost"), series.map { it.name?.text })
        assertEquals(listOf("North", "South", "East"), series.first().categories?.points)
        assertEquals(0x3366CC, series.first().color)
        assertEquals("Literal", read.model!!.title)
        assertTrue(read.details.toString(), read.details.isEmpty())
    }

    @Test
    fun `what ODF cannot hold is reported without throwing`() {
        fun group(type: String, secondary: Boolean = false) = ChartGroup(type, listOf(ChartSeries(ChartData("Data!\$B\$2:\$B\$5", listOf(1.0, 2.0, 3.0, 4.0)))), secondary = secondary)
        val sheets: (String?) -> String? = { if (it == null || it == "Data") "Data" else null }
        val combo = ChartModel(XlsxContract.CHART_TYPE_COLUMN, listOf(group(XlsxContract.CHART_TYPE_COLUMN), group(XlsxContract.CHART_TYPE_LINE, true), group(XlsxContract.CHART_TYPE_PIE)))
        val parts = OdsChartWriter.write(combo, "10cm", "6cm", SheetLimits.XLSX, sheets)!!
        assertEquals(listOf("plot of pie after the first"), parts.details)
        val read = OdsChartReader.read(ByteArrayInputStream(parts.content), null, false) { it }
        assertEquals(listOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_LINE), read.model!!.groups.map { it.type })
        assertTrue(read.model!!.groups[1].secondary)

        val scatter3d = ChartModel(XlsxContract.CHART_TYPE_SCATTER, listOf(group(XlsxContract.CHART_TYPE_SCATTER)), threeD = true, unsupported = listOf("trendline"))
        assertEquals(listOf("trendline", "3-D"), OdsChartWriter.write(scatter3d, "10cm", "6cm", SheetLimits.XLSX, sheets)!!.details)
        assertNull(OdsChartWriter.write(combo.copy(type = XlsxContract.CHART_TYPE_OTHER), "10cm", "6cm", SheetLimits.XLSX, sheets))
        assertNull(OdsChartWriter.write(combo.copy(supported = false), "10cm", "6cm", SheetLimits.XLSX, sheets))

        // A surface chart has no model type: the save drops it and counts it. zh-CN: 曲面图没有模型类型: 保存时丢弃并计数.
        val workbook = dataWorkbook()
        val sheet = workbook.getSheet("Data")
        val chart = sheet.createDrawingPatriarch().createChart(XSSFClientAnchor(0, 0, 0, 0, 6, 1, 12, 15))
        val surface = chart.createData(ChartTypes.SURFACE, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT))
        surface.addSeries(XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress(1, 4, 0, 0)), XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress(1, 4, 1, 1)))
        chart.plot(surface)
        Charts.add(workbook, sheet, ChartSpec.parse(SPECS.first(), SheetLimits.XLSX), SheetLimits.XLSX)
        val warnings = OdsExporter.export(workbook, ByteArrayOutputStream())
        val lossy = warnings.mapNotNull { XlsxWarningCodes.decode(it) }.single { it.first == XlsxWarningCodes.ODS_LOSSY }.second
        assertTrue(lossy, Regex("(^|, )${OdsImporter.CHARTS} 1(,|$)").containsMatchIn(lossy))
    }

    @Test
    fun `text is escaped and characters XML does not allow are dropped`() {
        val title = "<a & \"b\">" + Char(1) + "\nline 2"
        val model = ChartModel(
            XlsxContract.CHART_TYPE_PIE,
            listOf(ChartGroup(XlsxContract.CHART_TYPE_PIE, listOf(ChartSeries(ChartData(null, listOf(1.0, 2.0)), ChartText(null, "x & y"), categories = ChartData(null, listOf("<1>", "2")), pointColors = mapOf(1 to 0xFF0000))), varyColors = true)),
            title = title,
        )
        val parts = OdsChartWriter.write(model, "10cm", "6cm", SheetLimits.XLSX) { null }!!
        wellFormed(String(parts.content, Charsets.UTF_8))
        val read = OdsChartReader.read(ByteArrayInputStream(parts.content), null, false) { null }.model!!
        assertEquals("<a & \"b\">\nline 2", read.title)
        assertEquals("x & y", read.series.single().name?.text)
        assertEquals(listOf("<1>", "2"), read.series.single().categories?.points)
        assertEquals(mapOf(1 to 0xFF0000), read.series.single().pointColors)
    }

    // ---- helpers -----------------------------------------------------------------------------------------------------

    private fun fixture(name: String): File = File(temp.newFolder(), name).also { RepositoryFiles.path("samples/fixtures/office/$name").toFile().copyTo(it) }

    private fun open(file: File): PoiBook = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)) as PoiBook

    private fun models(book: PoiBook): List<ChartModel> {
        val workbook = book.workbook as XSSFWorkbook
        return workbook.sheetIterator().asSequence().toList().flatMap { Charts.read(workbook, workbook.getSheet(it.sheetName), SheetLimits.XLSX) }
    }

    private fun export(workbook: XSSFWorkbook, name: String): File {
        val out = ByteArrayOutputStream()
        val warnings = OdsExporter.export(workbook, out)
        assertNoChartLosses(name, warnings)
        return File(temp.newFolder(), "exported-$name").apply { writeBytes(out.toByteArray()) }
    }

    private fun assertNoChartLosses(name: String, warnings: List<String>) {
        val lossy = warnings.mapNotNull { XlsxWarningCodes.decode(it) }.filter { it.first == XlsxWarningCodes.ODS_LOSSY }.joinToString { it.second }
        for (kind in listOf(OdsImporter.CHARTS, OdsImporter.CHART_DETAILS, OdsImporter.EMBEDDED_OBJECTS)) {
            assertFalse("$name: $lossy", Regex("(^|, )$kind ").containsMatchIn(lossy))
        }
    }

    /** What a save as ods keeps of a model. zh-CN: 另存为 ods 时模型中保留的内容. */
    private fun project(model: ChartModel): List<Any?> = listOf(
        model.type, model.title, model.legend, model.threeD, model.dataLabels,
        model.groups.map { listOf(it.type, it.stacking, it.varyColors, it.holeSize, it.markers, it.secondary) },
        model.series.map { listOf(it.values.ref, it.values.numbers(), it.name?.ref, it.name?.text, it.categories?.ref, it.x?.ref, it.size?.ref, it.color, it.smooth, it.pointColors, it.line) },
        listOf(model.x, model.y, model.y2).map { axis -> axis?.let { listOf(it.title, it.min, it.max, it.gridlines, it.visible) } },
    )

    private fun wellFormed(xml: String) {
        val reader = Xml.reader(ByteArrayInputStream(xml.toByteArray(Charsets.UTF_8)))
        while (reader.hasNext()) reader.next()
        reader.close()
    }

    /** Sheet `Data`: months in A, three number columns B to D with a header row. zh-CN: `Data` 工作表: A 列为月份, B 至 D 三列数字, 带表头行. */
    private fun dataWorkbook(): XSSFWorkbook = XSSFWorkbook().apply {
        val sheet = createSheet("Data")
        val rows = listOf(
            listOf("Month", "North", "South", "Size"),
            listOf("Jan", 1.0, 5.0, 9.0),
            listOf("Feb", 2.0, 6.0, 10.0),
            listOf("Mar", 3.0, 7.0, 11.0),
            listOf("Apr", 4.0, 8.0, 12.0),
        )
        rows.forEachIndexed { r, values ->
            val row = sheet.createRow(r)
            values.forEachIndexed { c, v -> if (v is Double) row.createCell(c).setCellValue(v) else row.createCell(c).setCellValue(v as String) }
        }
    }

    private companion object {

        private const val SERIES = """[{"name":"B1","values":"B2:B5"},{"name":"C1","values":"C2:C5"}]"""

        val SPECS = listOf(
            """{"type":"column","title":"chart 1","categories":"A2:A5","series":$SERIES}""",
            """{"type":"bar","title":"chart 2","categories":"A2:A5","series":$SERIES,"stacked":true}""",
            """{"type":"line","title":"chart 3","categories":"A2:A5","series":$SERIES,"smooth":true}""",
            """{"type":"area","title":"chart 4","categories":"A2:A5","series":$SERIES,"stacked":"percent"}""",
            """{"type":"pie","title":"chart 5","categories":"A2:A5","series":[{"name":"B1","values":"B2:B5"}]}""",
            """{"type":"doughnut","title":"chart 6","categories":"A2:A5","series":[{"name":"B1","values":"B2:B5"}],"holeSize":70}""",
            """{"type":"scatter","title":"chart 7","series":[{"name":"C1","x":"B2:B5","values":"C2:C5"}]}""",
            """{"type":"bubble","title":"chart 8","series":[{"name":"C1","x":"B2:B5","values":"C2:C5","size":"D2:D5"}]}""",
            """{"type":"radar","title":"chart 9","categories":"A2:A5","series":$SERIES}""",
        )

        val TYPES = listOf(
            XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_AREA,
            XlsxContract.CHART_TYPE_PIE, XlsxContract.CHART_TYPE_DOUGHNUT, XlsxContract.CHART_TYPE_SCATTER, XlsxContract.CHART_TYPE_BUBBLE,
            XlsxContract.CHART_TYPE_RADAR,
        )
    }
}
