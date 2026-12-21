package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import org.autojs.plugin.xlsx.api.XlsxContract as C

/**
 * The chart fields of roadmap Q162 read from the Excel and LibreOffice fixtures (`samples/fixtures/office`): theme colors,
 * per-point colors, the ribbon color of 3-D lines, series line visibility and `crossBetween`, kept by `updateChart` and
 * a save; and the [ChartTheme] color transforms.
 * zh-CN: 从 Excel 与 LibreOffice 夹具 (`samples/fixtures/office`) 读取路线图 Q162 的图表字段: 主题色, 逐点颜色, 三维折线的色带颜色, 系列线条
 * 可见性与 `crossBetween`, 并经 `updateChart` 与保存保留; 以及 [ChartTheme] 的颜色变换.
 */
class ChartStyleTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun fixture(name: String): File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()

    private fun models(bytes: ByteArray, sheet: String = CHARTS): List<ChartModel> =
        XSSFWorkbook(ByteArrayInputStream(bytes)).use { workbook -> Charts.read(workbook, workbook.getSheet(sheet), SheetLimits.XLSX) }

    private fun models(name: String): List<ChartModel> = models(fixture(name).readBytes())

    private fun open(bytes: ByteArray): Book {
        val file = temp.newFile("style-${++files}.xlsx").apply { writeBytes(bytes) }
        return BookOpener.open(file, BookOpener.Request(displayName = file.name))
    }

    private fun save(editor: BookEditor): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, C.FORMAT_XLSX, null, true, out, temp.newFolder(), null)
        return out.toByteArray()
    }

    private fun update(editor: BookEditor, index: Int, spec: String) =
        ChartOps.update(editor, options(C.KEY_CHART to spec, C.KEY_INDEX to index, C.KEY_SHEET to CHARTS))

    private fun points(colors: List<Int>): Map<Int, Int> = colors.withIndex().associate { it.index to it.value }

    private fun hex(colors: List<Int?>): List<String?> = colors.map { c -> c?.let { "%06X".format(it) } }

    @Test
    fun seriesColorsResolveAgainstTheWorkbookTheme() {
        val excel = models("excel-charts.xlsx")
        assertEquals(11, excel.size)
        for (model in excel) {
            assertEquals("${model.title} palette", hex(EXCEL_ACCENTS), hex(model.palette))
            if (model.type in ChartModel.ROUND_TYPES) continue
            // Every Excel series color is accent1, accent2, ... of the theme (a:schemeClr). zh-CN: Excel 的系列颜色都是主题的 accent1, accent2, ... (a:schemeClr).
            assertEquals("${model.title} colors", hex(EXCEL_ACCENTS.take(model.series.size)), hex(model.series.map { it.color }))
        }
        val lo = models("lo-charts.xlsx")
        for (model in lo) {
            assertEquals("${model.title} palette", hex(LO_ACCENTS), hex(model.palette))
            if (model.type in ChartModel.ROUND_TYPES) continue
            assertEquals("${model.title} colors", hex(LO_SERIES.take(model.series.size)), hex(model.series.map { it.color }))
        }
        // Without a theme a scheme color is no color and the palette is the Office one. zh-CN: 没有主题时配色读作没有颜色, 调色板为 Office 调色板.
        // From the bytes: a workbook opened on the file writes it back when closed. zh-CN: 从字节打开: 在文件上打开的工作簿关闭时会写回文件.
        XSSFWorkbook(ByteArrayInputStream(fixture("excel-charts.xlsx").readBytes())).use { workbook ->
            val chart = (workbook.getSheet(CHARTS) as XSSFSheet).drawingPatriarch!!.charts[0]
            val model = ChartReader.read(chart.ctChartSpace)
            assertTrue(model.palette.isEmpty())
            assertEquals(listOf(null, null, null), model.series.map { it.color })
            assertEquals(ChartModel.paletteColor(1), model.autoColor(1))
        }
        assertEquals(EXCEL_ACCENTS[1], excel[0].autoColor(7))
    }

    @Test
    fun piesAndDoughnutsReadTheirPointColors() {
        for ((file, index, colors) in listOf(
            Triple("lo-charts.xlsx", 5, LO_POINTS),
            Triple("lo-charts.xlsx", 6, LO_POINTS),
            Triple("lo-charts-3d.xlsx", 1, LO_POINTS),
            Triple("excel-charts.xlsx", 5, EXCEL_ACCENTS),
            Triple("excel-charts.xlsx", 6, EXCEL_ACCENTS),
            Triple("excel-charts-3d.xlsx", 1, EXCEL_ACCENTS),
        )) {
            val model = models(file)[index]
            val label = "$file ${model.title}"
            assertTrue(label, model.type in ChartModel.ROUND_TYPES)
            assertEquals(label, points(colors), model.series[0].pointColors)
            assertEquals(label, colors[3], model.series[0].pointColor(3))
        }
        // LibreOffice also fills the series; Excel leaves the series without a fill. zh-CN: LibreOffice 还给系列填色; Excel 的系列没有填充.
        assertEquals(LO_SERIES[0], models("lo-charts.xlsx")[5].series[0].color)
        assertNull(models("excel-charts.xlsx")[5].series[0].color)
        // Points of a line keep the series color; bars without c:dPt have none. zh-CN: 折线的数据点沿用系列颜色; 没有 c:dPt 的柱形没有逐点颜色.
        val lo = models("lo-charts.xlsx")
        assertTrue(lo[0].series.all { it.pointColors.isEmpty() })
        assertTrue(lo[3].series.all { it.pointColors.isEmpty() })
    }

    @Test
    fun threeDLinesTakeTheRibbonFillNotTheOutline() {
        // LibreOffice outlines the 3-D ribbons in black (a:ln 000000). zh-CN: LibreOffice 给三维色带描黑色轮廓 (a:ln 000000).
        val lo = models("lo-charts-3d.xlsx")[2]
        assertEquals("line", lo.type)
        assertTrue(lo.threeD)
        assertEquals(hex(LO_SERIES), hex(lo.series.map { it.color }))
        assertTrue(lo.series.all { it.line == null })
        val excel = models("excel-charts-3d.xlsx")[2]
        assertEquals(hex(EXCEL_ACCENTS.take(3)), hex(excel.series.map { it.color }))
        assertTrue(excel.series.all { it.line == null })
    }

    @Test
    fun seriesLinesShowOrHideAsWritten() {
        val lo = models("lo-charts.xlsx")
        val excel = models("excel-charts.xlsx")
        // LibreOffice writes its scatter with lines and markers (a:ln solidFill); Excel's has markers only (a:ln noFill).
        // zh-CN: LibreOffice 的散点图带线条与标记 (a:ln solidFill); Excel 的只有标记 (a:ln noFill).
        assertEquals("scatter", lo[8].type)
        assertEquals(listOf(true), lo[8].series.map { it.line })
        assertEquals(listOf(false), excel[8].series.map { it.line })
        for (models in listOf(lo, excel)) {
            for (i in listOf(3, 4, 9)) assertTrue("${models[i].title} line", models[i].series.all { it.line == true })
            // Bars, areas and pies have no series line. zh-CN: 柱形, 面积与饼图没有系列线条.
            for (i in listOf(0, 5, 7)) assertTrue("${models[i].title} no line", models[i].series.all { it.line == null })
        }
    }

    @Test
    fun crossBetweenPlacesTheFirstAndLastPoints() {
        val lo = models("lo-charts.xlsx")
        val excel = models("excel-charts.xlsx")
        assertEquals(ChartAxis.BETWEEN, lo[0].y?.crossBetween)
        assertFalse(lo[0].y!!.midCat)
        for (i in listOf(3, 4, 7, 9)) {
            assertEquals("lo ${lo[i].title}", ChartAxis.MID_CAT, lo[i].y?.crossBetween)
            assertTrue("lo ${lo[i].title}", lo[i].y!!.midCat)
            // The category axis has no crossBetween of its own. zh-CN: 分类轴自身没有 crossBetween.
            assertNull("lo ${lo[i].title} x", lo[i].x?.crossBetween)
        }
        assertEquals(ChartAxis.MID_CAT, excel[7].y?.crossBetween)
        assertEquals(ChartAxis.MID_CAT, models("lo-charts-3d.xlsx")[2].y?.crossBetween)
        assertEquals(ChartAxis.BETWEEN, models("excel-charts-3d.xlsx")[2].y?.crossBetween)
    }

    @Test
    fun updateChartAndSaveKeepTheNewFields() {
        for (file in listOf("lo-charts.xlsx", "excel-charts.xlsx", "lo-charts-3d.xlsx", "excel-charts-3d.xlsx")) {
            val before = models(file)
            val bytes = open(fixture(file).readBytes()).use { book ->
                BookEditor.of(book).use { editor ->
                    // A title change writes every supported chart again from its model. zh-CN: 修改标题会按模型重写每个受支持的图表.
                    before.forEachIndexed { i, model -> if (model.supported) update(editor, i + 1, """{"title":"T${i + 1}"}""") }
                    save(editor)
                }
            }
            val after = models(bytes)
            before.forEachIndexed { i, old ->
                val new = after[i]
                val label = "$file ${old.title}"
                if (!old.supported) return@forEachIndexed
                assertEquals(label, "T${i + 1}", new.title)
                assertEquals("$label palette", hex(old.palette), hex(new.palette))
                assertEquals("$label colors", hex(old.series.map { it.color }), hex(new.series.map { it.color }))
                assertEquals("$label points", old.series.map { it.pointColors }, new.series.map { it.pointColors })
                if (!old.threeD) assertEquals("$label lines", old.series.map { it.line }, new.series.map { it.line })
                if (old.type in ChartModel.CATEGORY_TYPES) assertEquals("$label crossBetween", old.y?.crossBetween, new.y?.crossBetween)
            }
        }
        // A pie that becomes a doughnut keeps its slice colors; a line that becomes a column drops midCat.
        // zh-CN: 饼图改为圆环图时保留扇区颜色; 折线图改为柱形图时去掉 midCat.
        val bytes = open(fixture("lo-charts.xlsx").readBytes()).use { book ->
            BookEditor.of(book).use { editor ->
                update(editor, 6, """{"type":"doughnut"}""")
                update(editor, 4, """{"type":"column"}""")
                update(editor, 9, """{"type":"bubble","series":[{"x":"Data!F2:F7","values":"Data!G2:G7","size":"Data!H2:H7"}]}""")
                save(editor)
            }
        }
        val changed = models(bytes)
        assertEquals("doughnut", changed[5].type)
        assertEquals(points(LO_POINTS), changed[5].series[0].pointColors)
        assertEquals("column", changed[3].type)
        assertEquals(ChartAxis.BETWEEN, changed[3].y?.crossBetween)
        assertTrue(changed[3].series.all { it.line == null })
        // Series given anew take the theme palette. zh-CN: 重新给出的系列取主题调色板.
        assertEquals("bubble", changed[8].type)
        assertEquals(LO_ACCENTS[0], changed[8].series[0].color)
    }

    @Test
    fun themeTransformsMatchOffice() {
        val theme = ChartTheme.parse(XNode.of(XmlObject.Factory.parse(THEME)))!!
        assertEquals(listOf(0x4472C4, 0xED7D31, 0xA5A5A5, 0xFFC000, 0x5B9BD5, 0x70AD47), theme.accents)
        assertEquals(0x000000, theme.scheme("tx1"))
        assertEquals(0x44546A, theme.scheme("tx2"))
        assertEquals(0xFFFFFF, theme.scheme("bg1"))
        // A chart color map can swap text and background. zh-CN: 图表的颜色映射可以交换文本与背景.
        assertEquals(0xFFFFFF, theme.scheme("tx1", mapOf("tx1" to "lt1")))
        fun color(xml: String, map: Map<String, String>? = null): Int? =
            ChartTheme.color(XNode.of(XmlObject.Factory.parse(el(xml))).children[0], theme, map)
        // Excel's "darker 25%" and "lighter 40%" of accent1 (2F5597, 8FAADC). zh-CN: Excel 中 accent1 的 "深色 25%" 与 "浅色 40%" (2F5597, 8FAADC).
        assertClose(0x2F5597, color("""<a:schemeClr val="accent1"><a:lumMod val="75000"/></a:schemeClr>"""))
        assertClose(0x8FAADC, color("""<a:schemeClr val="accent1"><a:lumMod val="60000"/><a:lumOff val="40000"/></a:schemeClr>"""))
        assertClose(0xB4C7E7, color("""<a:schemeClr val="accent1"><a:lumMod val="40000"/><a:lumOff val="60000"/></a:schemeClr>"""))
        // tint and shade work on linear components (gamma 2.3). zh-CN: tint 与 shade 在线性分量上计算 (伽马 2.3).
        assertClose(0xBDBDBD, color("""<a:srgbClr val="FFFFFF"><a:shade val="50000"/></a:srgbClr>"""))
        assertEquals(0x000000, color("""<a:srgbClr val="4472C4"><a:shade val="0"/></a:srgbClr>"""))
        assertEquals(0xFFFFFF, color("""<a:srgbClr val="4472C4"><a:tint val="0"/></a:srgbClr>"""))
        assertEquals(0x4472C4, color("""<a:srgbClr val="4472C4"><a:tint val="100000"/></a:srgbClr>"""))
        assertEquals(0x4472C4, color("""<a:srgbClr val="4472C4"><a:alpha val="50000"/></a:srgbClr>"""))
        assertEquals(0xFF0000, color("""<a:scrgbClr r="100000" g="0" b="0"/>"""))
        assertEquals(0x000000, color("""<a:sysClr val="windowText"/>"""))
        assertEquals(0x123456, color("""<a:sysClr val="window" lastClr="123456"/>"""))
        assertEquals(0xFFFFFF, color("""<a:schemeClr val="tx1"/>""", mapOf("tx1" to "lt1")))
        assertNull(color("""<a:schemeClr val="accent9"/>"""))
        assertNull(ChartTheme.color(XNode.of(XmlObject.Factory.parse(el("""<a:schemeClr val="accent1"/>"""))).children[0], null, null))
        // A theme short of six accents has no palette. zh-CN: 不足六个强调色的主题没有调色板.
        assertTrue(ChartTheme(mapOf("accent1" to 1, "accent2" to 2)).accents.isEmpty())
    }

    /** [xml] with the DrawingML namespace declared on its root element. zh-CN: 在根元素上声明 DrawingML 命名空间的 [xml]. */
    private fun el(xml: String): String = xml.replaceFirst(Regex("^<a:(\\w+)"), "<a:$1 xmlns:a=\"$A_NS\"")

    /** Office and this transform may round a channel the other way. zh-CN: Office 与本变换对某个通道的舍入可能相反. */
    private fun assertClose(expected: Int, actual: Int?) {
        val label = "%06X vs %s".format(expected, actual?.let { "%06X".format(it) })
        assertTrue(label, actual != null)
        for (shift in listOf(16, 8, 0)) {
            assertTrue(label, kotlin.math.abs(((expected shr shift) and 0xFF) - ((actual!! shr shift) and 0xFF)) <= 1)
        }
    }

    private companion object {

        const val CHARTS = "Charts"

        const val A_NS = "http://schemas.openxmlformats.org/drawingml/2006/main"

        /** The theme accents of the LibreOffice fixtures. zh-CN: LibreOffice 夹具的主题强调色. */
        val LO_ACCENTS = listOf(0x18A303, 0x0369A3, 0xA33E03, 0x8E03A3, 0xC99C00, 0xC9211E)

        /** The theme accents of the Excel fixtures (Office 2023). zh-CN: Excel 夹具的主题强调色 (Office 2023). */
        val EXCEL_ACCENTS = listOf(0x156082, 0xE97132, 0x196B24, 0x0F9ED5, 0xA02B93, 0x4EA72E)

        /** LibreOffice's own series colors, written as a:srgbClr. zh-CN: LibreOffice 自己的系列颜色, 写成 a:srgbClr. */
        val LO_SERIES = listOf(0x004586, 0xFF420E, 0xFFD320)

        /** LibreOffice's slice colors (c:dPt). zh-CN: LibreOffice 的扇区颜色 (c:dPt). */
        val LO_POINTS = listOf(0x004586, 0xFF420E, 0xFFD320, 0x579D1C, 0x7E0021, 0x83CAFF)

        val THEME = """<a:theme xmlns:a="$A_NS" name="t"><a:themeElements><a:clrScheme name="t">""" +
            """<a:dk1><a:sysClr val="windowText" lastClr="000000"/></a:dk1><a:lt1><a:sysClr val="window" lastClr="FFFFFF"/></a:lt1>""" +
            """<a:dk2><a:srgbClr val="44546A"/></a:dk2><a:lt2><a:srgbClr val="E7E6E6"/></a:lt2>""" +
            """<a:accent1><a:srgbClr val="4472C4"/></a:accent1><a:accent2><a:srgbClr val="ED7D31"/></a:accent2>""" +
            """<a:accent3><a:srgbClr val="A5A5A5"/></a:accent3><a:accent4><a:srgbClr val="FFC000"/></a:accent4>""" +
            """<a:accent5><a:srgbClr val="5B9BD5"/></a:accent5><a:accent6><a:srgbClr val="70AD47"/></a:accent6>""" +
            """<a:hlink><a:srgbClr val="0563C1"/></a:hlink><a:folHlink><a:srgbClr val="954F72"/></a:folHlink>""" +
            """</a:clrScheme></a:themeElements></a:theme>"""

    }

}
