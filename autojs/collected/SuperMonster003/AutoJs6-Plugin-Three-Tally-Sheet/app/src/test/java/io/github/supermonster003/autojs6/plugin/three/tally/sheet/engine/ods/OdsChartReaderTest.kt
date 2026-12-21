package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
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
import java.io.File
import java.util.zip.ZipFile

/**
 * The ods chart import of roadmap P7.6: the eleven charts of the LibreOffice and Excel fixtures
 * (samples/fixtures/office/lo-charts.ods and excel-charts.ods) read into [ChartModel]s and rebuilt as XSSF charts, the
 * ODF range addresses, and the objects and classes the model has no place for.
 *
 * zh-CN: 路线图 P7.6 的 ods 图表导入: LibreOffice 与 Excel 夹具 (samples/fixtures/office/lo-charts.ods 与 excel-charts.ods) 中的
 * 11 个图表读成 [ChartModel] 并重建为 XSSF 图表, ODF 范围地址, 以及模型容纳不了的对象与类别.
 */
class OdsChartReaderTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `the chart fixtures map to the eight chart types`() {
        for (name in FIXTURES) {
            val charts = charts(name)
            assertEquals(name, 11, charts.size)
            charts.forEach { assertEquals(name, OdsChart.Kind.CHART, it.kind) }
            assertEquals(name, TYPES, charts.map { it.model!!.type })
            assertEquals(name, TITLES, charts.map { it.model!!.title })
            assertEquals(name, List(11) { emptyList<String>() }, charts.map { it.details })
            // Neither fixture shows a legend. zh-CN: 两个夹具都不显示图例.
            assertEquals(name, List(11) { null }, charts.map { it.model!!.legend })
        }
    }

    @Test
    fun `series references become A1 references of the workbook sheets`() {
        for (name in FIXTURES) {
            val model = chart(name, "column-clustered")
            assertEquals(name, 1, model.groups.size)
            assertEquals(name, listOf("B", "C", "D").map { "Data!\$$it\$2:\$$it\$7" }, model.series.map { it.values.ref })
            assertEquals(name, listOf("B", "C", "D").map { "Data!\$$it\$1" }, model.series.map { it.name?.ref })
            assertEquals(name, List(3) { "Data!\$A\$2:\$A\$7" }, model.series.map { it.categories?.ref })
            model.series.forEach { assertTrue(name, it.values.points.isEmpty()) }
            assertNotNull(name, model.x)
            assertNotNull(name, model.y)
            assertTrue(name, model.y!!.gridlines)
            assertFalse(name, model.x!!.gridlines)
            assertNull(name, model.y2)
        }
    }

    @Test
    fun `stacking, orientation and smoothing come from the plot or series styles`() {
        for (name in FIXTURES) {
            assertEquals(name, ChartStacking.NONE, chart(name, "column-clustered").stacking)
            assertEquals(name, ChartStacking.STACKED, chart(name, "column-stacked").stacking)
            val percent = chart(name, "bar-percent")
            assertEquals(name, XlsxContract.CHART_TYPE_BAR, percent.type)
            assertEquals(name, ChartStacking.PERCENT, percent.stacking)
            assertEquals(name, listOf(false, false, false), chart(name, "line").series.map { it.smooth })
            assertEquals(name, listOf(true, true, true), chart(name, "line-smooth").series.map { it.smooth })
        }
    }

    @Test
    fun `colors follow the series styles`() {
        assertEquals(listOf(0x004586, 0xFF420E, 0xFFD320), chart(LO, "column-clustered").series.map { it.color })
        assertEquals(listOf(0x156082, 0xE97132, 0x196B24), chart(EXCEL, "column-clustered").series.map { it.color })
        // LibreOffice draws lines without symbols, Excel with them. zh-CN: LibreOffice 的折线不带符号, Excel 的带.
        val loLine = chart(LO, "line")
        assertEquals(listOf(0x004586, 0xFF420E, 0xFFD320), loLine.series.map { it.color })
        assertFalse(loLine.groups.single().markers)
        val excelLine = chart(EXCEL, "line")
        assertEquals(listOf(0x156082, 0xE97132, 0x196B24), excelLine.series.map { it.color })
        assertTrue(excelLine.groups.single().markers)
        // The Excel scatter has neither fill nor stroke: automatic markers and no line. zh-CN: Excel 的散点图既无填充也无线条: 自动标记, 不画线.
        val excelScatter = chart(EXCEL, "scatter").series.single()
        assertNull(excelScatter.color)
        assertEquals(false, excelScatter.line)
        val loScatter = chart(LO, "scatter")
        assertEquals(0x004586, loScatter.series.single().color)
        assertEquals(true, loScatter.series.single().line)
        assertTrue(loScatter.groups.single().markers)
        chart(LO, "column-clustered").series.forEach { assertNull(it.line) }
    }

    @Test
    fun `pie and doughnut keep the colors of their points`() {
        val expected = mapOf(
            LO to listOf(0x004586, 0xFF420E, 0xFFD320, 0x579D1C, 0x7E0021, 0x83CAFF),
            EXCEL to listOf(0x156082, 0xE97132, 0x196B24, 0x0F9ED5, 0xA02B93, 0x4EA72E),
        )
        for (name in FIXTURES) {
            for (title in listOf("pie", "doughnut")) {
                val model = chart(name, title)
                val group = model.groups.single()
                assertTrue("$name $title", group.varyColors)
                val series = group.series.single()
                assertNull("$name $title", series.color)
                assertEquals("$name $title", expected.getValue(name), (0 until 6).map { series.pointColors[it] })
                assertNull("$name $title", model.x)
                assertNull("$name $title", model.y)
            }
        }
        assertEquals(50, chart(EXCEL, "doughnut").groups.single().holeSize)
        assertNull(chart(LO, "doughnut").groups.single().holeSize)
        assertEquals(XlsxContract.CHART_TYPE_DOUGHNUT, chart(LO, "doughnut").groups.single().type)
    }

    @Test
    fun `Excel area series are put back in order`() {
        for (name in FIXTURES) {
            assertEquals(name, listOf("B", "C", "D").map { "Data!\$$it\$2:\$$it\$7" }, chart(name, "area").series.map { it.values.ref })
        }
        assertEquals(listOf(0x156082, 0xE97132, 0x196B24), chart(EXCEL, "area").series.map { it.color })
    }

    @Test
    fun `scatter and bubble read x, y and size from their domains`() {
        for (name in FIXTURES) {
            val scatter = chart(name, "scatter").series.single()
            assertEquals(name, "Data!\$F\$2:\$F\$7", scatter.x?.ref)
            assertEquals(name, "Data!\$G\$2:\$G\$7", scatter.values.ref)
            // ODF lists the bubble domains y then x, Excel x then y. zh-CN: ODF 的气泡图定义域依次为 y 与 x, Excel 为 x 与 y.
            val bubble = chart(name, "bubble").series.single()
            assertEquals(name, "Data!\$F\$2:\$F\$7", bubble.x?.ref)
            assertEquals(name, "Data!\$G\$2:\$G\$7", bubble.values.ref)
            assertEquals(name, "Data!\$H\$2:\$H\$7", bubble.size?.ref)
        }
        assertNull(chart(EXCEL, "bubble").series.single().name)
        assertEquals("Data!\$H\$1", chart(LO, "bubble").series.single().name?.ref)
    }

    @Test
    fun `ODF range addresses are read with their sheets`() {
        fun one(text: String): Pair<String?, CellRange> = OdsAddresses.parse(text)!!.single().let { it.sheet to it.range }
        assertEquals("Data" to CellRange(2, 1, 7, 1), one("Data.A2:Data.A7"))
        assertEquals("Data" to CellRange(2, 2, 7, 2), one("Data.\$B\$2:.\$B\$7"))
        assertEquals("Data" to CellRange(1, 2, 1, 2), one("\$Data.\$B\$1"))
        assertEquals("Q 1" to CellRange(1, 2, 1, 2), one("'Q 1'.B1"))
        assertEquals("It's" to CellRange(3, 3, 4, 4), one("'It''s'.C3:'It''s'.D4"))
        assertEquals("a.b" to CellRange(1, 1, 2, 1), one("'a.b'.A1:'a.b'.A2"))
        assertEquals("Data" to CellRange(2, 1, 7, 3), one("Data.C7:Data.A2"))
        assertEquals(null to CellRange(5, 27, 5, 27), one("AA5"))
        assertEquals("Sheet" to CellRange(1, 16384, 1048576, 16384), one("Sheet.XFD1:Sheet.XFD1048576"))
        val two = OdsAddresses.parse("A.A1:A.A2 B.B1:B.B2")!!
        assertEquals(listOf("A", "B"), two.map { it.sheet })
        assertEquals(emptyList<OdsAddresses.Range>(), OdsAddresses.parse(""))
        assertEquals(emptyList<OdsAddresses.Range>(), OdsAddresses.parse(null))
        for (bad in listOf("Data.A2:Other.A7", "Data.A:A", "'Open.A1", "Data.A0", "Data.XFE1", "Data.A1048577", "Data.1A")) {
            assertNull(bad, OdsAddresses.parse(bad))
        }
    }

    @Test
    fun `other classes and objects are reported without throwing`() {
        val stock = read(content("chart:stock", series("Data.B2:Data.B7")))
        assertEquals(OdsChart.Kind.UNSUPPORTED, stock.kind)
        assertNull(stock.model)
        assertEquals(listOf("chart:stock"), stock.details)
        val empty = read(content("chart:bar", ""))
        assertEquals(OdsChart.Kind.UNSUPPORTED, empty.kind)
        val formula = OdsChartReader.read(ByteArrayInputStream(FORMULA.toByteArray()), null, false) { it }
        assertEquals(OdsChart.Kind.NOT_CHART, formula.kind)
        // Kept as a chart, with what it lost in the details. zh-CN: 仍作为图表保留, 丢失的内容写在细节中.
        val missing = read(content("chart:bar", series("Gone.B2:Gone.B7") + series("Data.C2:Data.C7")))
        assertEquals(OdsChart.Kind.CHART, missing.kind)
        assertEquals(listOf("Data!\$C\$2:\$C\$7"), missing.model!!.series.map { it.values.ref })
        assertTrue(missing.details.toString(), "references to missing sheets" in missing.details)
        val filled = read(content("chart:filled-radar", series("Data.B2:Data.B7")))
        assertEquals(XlsxContract.CHART_TYPE_RADAR, filled.model!!.type)
        assertEquals(listOf("filled radar"), filled.details)
        val threeD = read(content("chart:bar", series("Data.B2:Data.B7"), plot = """<style:chart-properties chart:three-dimensional="true"/>"""))
        assertTrue(threeD.model!!.threeD)
        assertEquals(listOf("3-D"), threeD.details)
        val mixed = read(content("chart:bar", series("Data.B2:Data.B7") + series("Data.C2:Data.C7", "chart:line", secondary = true)))
        assertEquals(listOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_LINE), mixed.model!!.groups.map { it.type })
        assertEquals(listOf(false, true), mixed.model!!.groups.map { it.secondary })
        assertEquals(listOf("1 plots after the first"), mixed.details)
        val surface = read(content("chart:bar", series("Data.B2:Data.B7") + series("Data.C2:Data.C7", "chart:surface")))
        assertEquals(1, surface.model!!.series.size)
        assertEquals(listOf("series of chart:surface"), surface.details)
    }

    @Test
    fun `references to the object's own table become literal points`() {
        val table = """
            <table:table table:name="local-table">
              <table:table-header-rows><table:table-row><table:table-cell/><table:table-cell office:value-type="string"><text:p>Sales</text:p></table:table-cell></table:table-row></table:table-header-rows>
              <table:table-rows>
                <table:table-row><table:table-cell office:value-type="string"><text:p>North</text:p></table:table-cell><table:table-cell office:value-type="float" office:value="12"/></table:table-row>
                <table:table-row><table:table-cell office:value-type="string"><text:p>South</text:p></table:table-cell><table:table-cell office:value-type="float" office:value="7.5"/></table:table-row>
              </table:table-rows>
            </table:table>
        """.trimIndent()
        val read = OdsChartReader.read(
            ByteArrayInputStream(
                content(
                    "chart:bar",
                    series("local-table.B2:local-table.B3", label = "local-table.B1"),
                    categories = "local-table.A2:local-table.A3",
                    table = table,
                ).toByteArray(),
            ),
            null,
            false,
        ) { null }
        val series = read.model!!.series.single()
        assertNull(series.values.ref)
        assertEquals(listOf(12.0, 7.5), series.values.points)
        assertEquals("Sales", series.name?.text)
        assertEquals(listOf("North", "South"), series.categories?.points)
        assertTrue(read.details.toString(), read.details.isEmpty())
    }

    @Test
    fun `the import rebuilds the charts as XSSF charts`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val workbook = book.workbook as XSSFWorkbook
                val models = workbook.sheetIterator().asSequence().toList().flatMap { Charts.read(workbook, workbook.getSheet(it.sheetName), SheetLimits.XLSX) }
                assertEquals(name, TYPES, models.map { it.type })
                assertEquals(name, TITLES, models.map { it.title })
                val column = models.first()
                assertEquals(name, listOf("B", "C", "D").map { "Data!\$$it\$2:\$$it\$7" }, column.series.map { it.values.ref })
                assertEquals(name, 6, column.series.first().values.points.size)
                assertEquals(name, ChartStacking.PERCENT, models[2].stacking)
                assertTrue(name, models[4].series.all { it.smooth })
                val lossy = book.warnings.mapNotNull { XlsxWarningCodes.decode(it) }.filter { it.first == XlsxWarningCodes.ODS_LOSSY }.joinToString { it.second }
                for (kind in listOf(OdsImporter.CHARTS, OdsImporter.CHART_DETAILS, OdsImporter.EMBEDDED_OBJECTS)) {
                    assertFalse("$name: $lossy", Regex("(^|, )$kind ").containsMatchIn(lossy))
                }
            }
        }
        // Excel names its frames, LibreOffice does not. zh-CN: Excel 为框命名, LibreOffice 不命名.
        open(EXCEL).use { book ->
            val workbook = book.workbook as XSSFWorkbook
            val names = workbook.sheetIterator().asSequence().toList().flatMap { Charts.frames(workbook.getSheet(it.sheetName)) }.map { it.name }
            assertEquals(TITLES, names)
        }
        open(LO).use { book ->
            val workbook = book.workbook as XSSFWorkbook
            val names = workbook.sheetIterator().asSequence().toList().flatMap { Charts.frames(workbook.getSheet(it.sheetName)) }.map { it.name }
            assertEquals(11, names.toSet().size)
            names.forEach { assertTrue(it.toString(), it!!.startsWith("Chart ")) }
        }
    }

    // ---- helpers -----------------------------------------------------------------------------------------------------

    private fun fixture(name: String): File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()

    private fun charts(name: String): List<OdsChart> {
        val file = fixture(name)
        val frames = OdsCellCounter.count(file).sheets.flatMap { it.frames }
        return ZipFile(file).use { zip ->
            val objects = OdsObjects(zip)
            frames.map { frame -> objects.read(frame.href) { it } }
        }
    }

    private fun chart(name: String, title: String): ChartModel = charts(name).map { it.model!! }.single { it.title == title }

    private fun open(name: String): PoiBook {
        val file = File(temp.newFolder(), name)
        fixture(name).copyTo(file)
        return BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = name)) as PoiBook
    }

    private fun read(content: String): OdsChart = OdsChartReader.read(ByteArrayInputStream(content.toByteArray()), null, false) { if (it == "Data") "Data" else null }

    private fun series(values: String, cls: String? = null, secondary: Boolean = false, label: String? = null): String =
        "<chart:series chart:values-cell-range-address=\"$values\"" +
            (cls?.let { " chart:class=\"$it\"" } ?: "") +
            (if (secondary) " chart:attached-axis=\"secondary-y\"" else "") +
            (label?.let { " chart:label-cell-address=\"$it\"" } ?: "") +
            "/>"

    private fun content(cls: String, series: String, plot: String = "", categories: String? = null, table: String = ""): String {
        val axis = categories?.let { "<chart:axis chart:dimension=\"x\" chart:name=\"primary-x\"><chart:categories table:cell-range-address=\"$it\"/></chart:axis>" } ?: ""
        return """<?xml version="1.0" encoding="UTF-8"?>
<office:document-content $NAMESPACES>
<office:automatic-styles><style:style style:name="plot" style:family="chart">$plot</style:style></office:automatic-styles>
<office:body><office:chart><chart:chart chart:class="$cls"><chart:plot-area chart:style-name="plot">$axis$series</chart:plot-area>$table</chart:chart></office:chart></office:body>
</office:document-content>"""
    }

    companion object {

        const val LO = "lo-charts.ods"

        const val EXCEL = "excel-charts.ods"

        val FIXTURES = listOf(LO, EXCEL)

        val TITLES = listOf("column-clustered", "column-stacked", "bar-percent", "line", "line-smooth", "pie", "doughnut", "area", "scatter", "radar", "bubble")

        val TYPES = listOf(
            XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_LINE,
            XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_PIE, XlsxContract.CHART_TYPE_DOUGHNUT, XlsxContract.CHART_TYPE_AREA,
            XlsxContract.CHART_TYPE_SCATTER, XlsxContract.CHART_TYPE_RADAR, XlsxContract.CHART_TYPE_BUBBLE,
        )

        private const val NAMESPACES = "xmlns:office=\"urn:oasis:names:tc:opendocument:xmlns:office:1.0\" " +
            "xmlns:style=\"urn:oasis:names:tc:opendocument:xmlns:style:1.0\" " +
            "xmlns:text=\"urn:oasis:names:tc:opendocument:xmlns:text:1.0\" " +
            "xmlns:table=\"urn:oasis:names:tc:opendocument:xmlns:table:1.0\" " +
            "xmlns:chart=\"urn:oasis:names:tc:opendocument:xmlns:chart:1.0\""

        private const val FORMULA = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><math xmlns=\"http://www.w3.org/1998/Math/MathML\"><mi>x</mi></math>"

    }

}
