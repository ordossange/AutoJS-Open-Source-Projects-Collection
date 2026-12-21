package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile
import org.autojs.plugin.xlsx.api.XlsxContract as C

/**
 * The chart engine of roadmap P8.1 - P8.3 (D248, D251, D258, D265): every type and option written as chart XML, the
 * spec checks, the charts of the Excel and LibreOffice fixtures read field by field, remove and update with their
 * parts, and the streaming writer. With the environment variable `TALLY_CHART_OFFICE` naming a folder, the last test
 * also writes the files `office_check.py` opens in Excel and LibreOffice.
 * zh-CN: 路线图 P8.1 - P8.3 的图表引擎 (D248, D251, D258, D265): 每种类型与选项写出的图表 XML, 规格校验, 逐字段读取 Excel 与 LibreOffice
 * 夹具中的图表, 删除与更新及其部件, 以及流式写入器. 环境变量 `TALLY_CHART_OFFICE` 指向一个目录时, 最后一个测试还会写出供
 * `office_check.py` 在 Excel 与 LibreOffice 中打开的文件.
 */
class ChartEngineTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    // The data of the office fixtures (office_check.py CHART_DATA) on sheet Data, a target column on sheet Other.
    // zh-CN: office 夹具的数据 (office_check.py 的 CHART_DATA) 在 Data 表, Other 表有一列目标值.
    private val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
    private val north = listOf(12.0, 18.0, 15.0, 22.0, 27.0, 25.0)
    private val south = listOf(8.0, 11.0, 14.0, 13.0, 16.0, 21.0)
    private val east = listOf(5.0, 9.0, 7.0, 12.0, 10.0, 14.0)
    private val xs = listOf(1.5, 2.5, 3.0, 4.5, 5.0, 6.5)
    private val ys = listOf(3.0, 7.0, 4.0, 9.0, 6.0, 8.0)
    private val sizes = listOf(10.0, 25.0, 15.0, 30.0, 20.0, 12.0)
    private val targets = listOf(20.0, 20.0, 22.0, 24.0, 26.0, 28.0)

    private val dataRows: List<List<Any?>> = listOf(listOf<Any?>("Month", "North", "South", "East", null, "X", "Y", "Size")) +
        (0 until 6).map { listOf(months[it], north[it], south[it], east[it], null, xs[it], ys[it], sizes[it]) }

    private fun editor(): BookEditor {
        val editor = BookEditor.create(C.FORMAT_XLSX)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_RENAME, C.KEY_SHEET to "Sheet1", C.KEY_NAME to "Data"))
        editor.writeRows(options(C.KEY_SHEET to "Data", C.KEY_ROW_START to 1), dataRows)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_ADD, C.KEY_NAME to "Other"))
        editor.writeRows(options(C.KEY_SHEET to "Other", C.KEY_ROW_START to 1), listOf(listOf<Any?>("Week", "Target")) + (0 until 6).map { listOf("W${it + 1}", targets[it]) })
        return editor
    }

    private fun add(editor: BookEditor, spec: String, sheet: String = "Data") = ChartOps.add(editor, options(C.KEY_CHART to spec, C.KEY_SHEET to sheet))

    private fun update(editor: BookEditor, index: Int, spec: String, sheet: String = "Data") =
        ChartOps.update(editor, options(C.KEY_CHART to spec, C.KEY_INDEX to index, C.KEY_SHEET to sheet))

    private fun remove(editor: BookEditor, index: Int, sheet: String = "Data") = ChartOps.remove(editor, options(C.KEY_INDEX to index, C.KEY_SHEET to sheet))

    private fun save(editor: BookEditor): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, C.FORMAT_XLSX, null, true, out, temp.newFolder(), null)
        return out.toByteArray()
    }

    /**
     * Read by the central directory: the streaming writer puts zip64 data descriptors after the entries, which [java.util.zip.ZipInputStream] misreads.
     * zh-CN: 按中央目录读取: 流式写出器在条目后写 zip64 数据描述符, [java.util.zip.ZipInputStream] 会读错.
     */
    private fun entries(bytes: ByteArray): Map<String, ByteArray> {
        val file = temp.newFile()
        file.writeBytes(bytes)
        val out = LinkedHashMap<String, ByteArray>()
        ZipFile(file).use { zip ->
            for (entry in zip.entries()) out[entry.name] = zip.getInputStream(entry).use { it.readBytes() }
        }
        return out
    }

    private fun text(bytes: ByteArray, name: String): String = String(entries(bytes)[name] ?: error("no $name in ${entries(bytes).keys}"), Charsets.UTF_8)

    /** The XML of chart part [n] with the namespace prefixes of the elements dropped. zh-CN: 第 [n] 个图表部件的 XML, 去掉元素的命名空间前缀. */
    private fun chartXml(bytes: ByteArray, n: Int = 1): String = plain(text(bytes, "xl/charts/chart$n.xml"))

    /** Also writes the booleans as Excel does (POI writes `true` / `false`, both valid `xsd:boolean`). zh-CN: 布尔值也改成 Excel 的写法 (POI 写 `true` / `false`, 两者都是合法的 `xsd:boolean`). */
    private fun plain(xml: String): String = xml.replace(Regex("<(/?)[A-Za-z][A-Za-z0-9]*:"), "<$1")
        .replace("val=\"true\"", "val=\"1\"").replace("val=\"false\"", "val=\"0\"")

    private fun count(xml: String, needle: String): Int = xml.windowed(needle.length).count { it == needle }

    private fun assertHas(xml: String, needle: String, label: String) = assertTrue("$label: missing $needle", needle in xml)

    private fun assertLacks(xml: String, needle: String, label: String) = assertFalse("$label: unexpected $needle", needle in xml)

    /** A cached number `<v>` as XMLBeans writes a double. zh-CN: XMLBeans 写出的双精度缓存数值 `<v>`. */
    private fun cached(xml: String, value: Double, label: String) =
        assertTrue("$label: no cached $value", Regex("<v>${Regex.escape(value.toString())}</v>|<v>${value.toLong()}</v>").containsMatchIn(xml))

    private fun open(bytes: ByteArray, mode: String = C.MODE_FULL): Book {
        val file = temp.newFile("chart-${++files}.xlsx").apply { writeBytes(bytes) }
        return BookOpener.open(file, BookOpener.Request(mode = mode, displayName = file.name))
    }

    private fun fixture(name: String): File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()

    private fun infos(book: Book, sheet: String = "Data"): List<Map<String, Any?>> = ChartOps.read(book, (book as? PoiBook)?.workbook, options(C.KEY_SHEET to sheet))

    /** `getCharts` on the workbook an editor holds in memory, as `WorkbookBinder` asks it. zh-CN: 对编辑器内存中的工作簿调用 `getCharts`, 与 `WorkbookBinder` 的做法相同. */
    private fun infos(editor: BookEditor, sheet: String = "Data"): List<Map<String, Any?>> = ChartOps.read(editor.view, editor.workbook, options(C.KEY_SHEET to sheet))

    private fun models(bytes: ByteArray, sheet: String): List<ChartModel> =
        XSSFWorkbook(ByteArrayInputStream(bytes)).use { workbook -> Charts.read(workbook, workbook.getSheet(sheet), SheetLimits.XLSX) }

    private fun models(file: File, sheet: String): List<ChartModel> = models(file.readBytes(), sheet)

    @Suppress("UNCHECKED_CAST")
    private fun seriesOf(info: Map<String, Any?>) = info["series"] as List<Map<String, Any?>>

    private val series3 = """"categories":"A2:A7","series":[{"name":"B1","values":"B2:B7"},{"name":"C1","values":"C2:C7"},{"name":"D1","values":"D2:D7"}]"""

    private val series1 = """"categories":"A2:A7","series":[{"name":"B1","values":"B2:B7"}]"""

    private val scatter = """"series":[{"name":"G1","x":"F2:F7","values":"G2:G7"}]"""

    private val bubble = """"series":[{"name":"H1","x":"F2:F7","values":"G2:G7","size":"H2:H7"}]"""

    // ---- P8.1: writing -----------------------------------------------------------------------------------------------

    @Test
    fun everyTypeWritesItsPlotWithReferencesAndCaches() {
        val cases = listOf(
            "column" to """{"type":"column",$series3}""",
            "bar" to """{"type":"bar",$series3}""",
            "line" to """{"type":"line",$series3}""",
            "area" to """{"type":"area",$series3}""",
            "radar" to """{"type":"radar",$series3}""",
            "pie" to """{"type":"pie",$series1}""",
            "doughnut" to """{"type":"doughnut",$series1}""",
            "scatter" to """{"type":"scatter",$scatter}""",
            "bubble" to """{"type":"bubble",$bubble}""",
        )
        for ((type, spec) in cases) {
            val bytes = editor().use { editor ->
                val model = add(editor, spec)
                assertEquals(type, 1, model.index)
                assertEquals(type, "Chart 1", model.name)
                save(editor)
            }
            val x = chartXml(bytes)
            assertHas(x, "<plotVisOnly val=\"1\"/>", type)
            assertHas(x, "<dispBlanksAs val=\"gap\"/>", type)
            assertHas(x, "<legendPos val=\"r\"/>", type)
            assertHas(x, "<autoTitleDeleted val=\"1\"/>", type)
            assertLacks(x, "<tx/>", type)
            assertLacks(x, "<cat/>", type)
            when (type) {
                "scatter", "bubble" -> {
                    assertHas(x, if (type == "scatter") "<scatterChart>" else "<bubbleChart>", type)
                    assertHas(x, "<xVal><numRef><f>Data!\$F\$2:\$F\$7</f>", type)
                    assertHas(x, "<yVal><numRef><f>Data!\$G\$2:\$G\$7</f>", type)
                    xs.forEach { cached(x, it, "$type x") }
                    ys.forEach { cached(x, it, "$type y") }
                    assertEquals("$type value axes", 2, count(x, "<valAx>"))
                    assertLacks(x, "<catAx>", type)
                    if (type == "scatter") {
                        assertHas(x, "<scatterStyle val=\"lineMarker\"/>", type)
                        assertHas(x, "<smooth val=\"0\"/>", type)
                        assertHas(x, "<f>Data!\$G\$1</f>", type)
                    } else {
                        assertHas(x, "<bubbleSize><numRef><f>Data!\$H\$2:\$H\$7</f>", type)
                        sizes.forEach { cached(x, it, "bubble size") }
                        assertHas(x, "<f>Data!\$H\$1</f>", type)
                    }
                }
                else -> {
                    assertHas(x, "<cat><strRef><f>Data!\$A\$2:\$A\$7</f>", type)
                    months.forEach { assertHas(x, "<v>$it</v>", "$type category") }
                    assertHas(x, "<val><numRef><f>Data!\$B\$2:\$B\$7</f>", type)
                    north.forEach { cached(x, it, "$type North") }
                    assertHas(x, "<tx><strRef><f>Data!\$B\$1</f>", type)
                    assertHas(x, "<v>North</v>", type)
                    val round = type == "pie" || type == "doughnut"
                    assertEquals("$type series", if (round) 1 else 3, count(x, "<ser>"))
                    if (!round) {
                        assertHas(x, "<val><numRef><f>Data!\$D\$2:\$D\$7</f>", type)
                        east.forEach { cached(x, it, "$type East") }
                    }
                    if (round) {
                        assertLacks(x, "<catAx>", type)
                        assertLacks(x, "<valAx>", type)
                        assertHas(x, "<varyColors val=\"1\"/>", type)
                        assertEquals("$type colored slices", 6, count(x, "<dPt>"))
                    } else {
                        assertEquals("$type category axis", 1, count(x, "<catAx>"))
                        assertEquals("$type value axis", 1, count(x, "<valAx>"))
                    }
                    when (type) {
                        "column", "bar" -> {
                            assertHas(x, "<barChart>", type)
                            assertHas(x, "<barDir val=\"${if (type == "bar") "bar" else "col"}\"/>", type)
                            assertHas(x, "<grouping val=\"clustered\"/>", type)
                            assertLacks(x, "<overlap", type)
                        }
                        "line" -> {
                            assertHas(x, "<lineChart>", type)
                            assertHas(x, "<grouping val=\"standard\"/>", type)
                            assertEquals("line smooth off on every series (D265)", 3, count(x, "<smooth val=\"0\"/>"))
                            assertEquals("line markers", 3, count(x, "<symbol val=\"circle\"/>"))
                        }
                        "area" -> {
                            assertHas(x, "<areaChart>", type)
                            assertHas(x, "<grouping val=\"standard\"/>", type)
                        }
                        "radar" -> {
                            assertHas(x, "<radarChart>", type)
                            assertHas(x, "<radarStyle val=\"marker\"/>", type)
                        }
                        "pie" -> assertHas(x, "<pieChart>", type)
                        "doughnut" -> {
                            assertHas(x, "<doughnutChart>", type)
                            assertHas(x, "<holeSize val=\"50\"/>", type)
                        }
                    }
                }
            }
            val drawing = plain(text(bytes, "xl/drawings/drawing1.xml"))
            assertHas(drawing, "name=\"Chart 1\"", type)
        }
    }

    @Test
    fun optionsReachTheChartXml() {
        val specs = listOf(
            """{"type":"column",$series3,"stacked":true,"title":"Sales"}""",
            """{"type":"bar",$series3,"stacked":"percent","legend":"bottom"}""",
            """{"type":"line",$series3,"stacked":true,"smooth":true,"legend":"top"}""",
            """{"type":"area",$series3,"stacked":"percent","legend":false}""",
            """{"type":"doughnut",$series1,"holeSize":30,"legend":"left","dataLabels":true}""",
            """{"type":"column",$series1,"axes":{"x":{"title":"Month"},"y":{"title":"Units","min":0,"max":40}}}""",
            """{"type":"scatter",$scatter,"smooth":true,"axes":{"x":{"min":1,"max":7},"y":{"title":"Y value"}}}""",
            """{"type":"line","categories":"A2:A7","series":[{"name":"B1","values":"B2:B7","color":"#FF8800"},{"name":"Other!B1","values":"Other!B2:B7"},{"name":"Plan","values":"C2:C7"}]}""",
            """{"type":"pie",$series1,"varyColors":false,"dataLabels":true}""",
        )
        val bytes = editor().use { editor ->
            specs.forEachIndexed { i, spec -> assertEquals(i + 1, add(editor, spec).index) }
            save(editor)
        }
        chartXml(bytes, 1).let { x ->
            assertHas(x, "<grouping val=\"stacked\"/>", "stacked column")
            val overlap = x.indexOf("<overlap val=\"100\"/>")
            assertTrue("stacked column: overlap 100 before the first axId", overlap > 0 && overlap < x.indexOf("<axId"))
            assertHas(x, "<t>Sales</t>", "title")
            assertHas(x, "<autoTitleDeleted val=\"0\"/>", "title")
        }
        chartXml(bytes, 2).let { x ->
            assertHas(x, "<barDir val=\"bar\"/>", "percent bar")
            assertHas(x, "<grouping val=\"percentStacked\"/>", "percent bar")
            assertHas(x, "<overlap val=\"100\"/>", "percent bar")
            assertHas(x, "<legendPos val=\"b\"/>", "legend bottom")
        }
        chartXml(bytes, 3).let { x ->
            assertHas(x, "<grouping val=\"stacked\"/>", "stacked line")
            assertEquals("smooth line", 3, count(x, "<smooth val=\"1\"/>"))
            assertLacks(x, "<overlap", "stacked line")
            assertHas(x, "<legendPos val=\"t\"/>", "legend top")
        }
        chartXml(bytes, 4).let { x ->
            assertHas(x, "<grouping val=\"percentStacked\"/>", "percent area")
            assertLacks(x, "<legend>", "legend false")
        }
        chartXml(bytes, 5).let { x ->
            assertHas(x, "<holeSize val=\"30\"/>", "doughnut hole")
            assertHas(x, "<legendPos val=\"l\"/>", "legend left")
            assertHas(x, "<dLbls>", "data labels")
            assertHas(x, "<showVal val=\"1\"/>", "data labels")
        }
        chartXml(bytes, 6).let { x ->
            val category = x.substring(x.indexOf("<catAx>"), x.indexOf("</catAx>"))
            val value = x.substring(x.indexOf("<valAx>"), x.indexOf("</valAx>"))
            assertHas(category, "<t>Month</t>", "x axis title")
            assertHas(value, "<t>Units</t>", "y axis title")
            assertTrue("y min", Regex("<min val=\"0(\\.0)?\"/>").containsMatchIn(value))
            assertTrue("y max", Regex("<max val=\"40(\\.0)?\"/>").containsMatchIn(value))
            assertLacks(category, "<min ", "x axis of a category chart has no bounds")
        }
        chartXml(bytes, 7).let { x ->
            assertHas(x, "<smooth val=\"1\"/>", "smooth scatter")
            val first = x.substring(x.indexOf("<valAx>"), x.indexOf("</valAx>"))
            assertTrue("scatter x min", Regex("<min val=\"1(\\.0)?\"/>").containsMatchIn(first))
            assertTrue("scatter x max", Regex("<max val=\"7(\\.0)?\"/>").containsMatchIn(first))
            assertHas(x, "<t>Y value</t>", "scatter y title")
        }
        chartXml(bytes, 8).let { x ->
            assertHas(x, "<srgbClr val=\"FF8800\"/>", "series color")
            assertHas(x, "<val><numRef><f>Other!\$B\$2:\$B\$7</f>", "series on another sheet")
            targets.forEach { cached(x, it, "Other target") }
            assertHas(x, "<tx><strRef><f>Other!\$B\$1</f>", "name on another sheet")
            assertHas(x, "<v>Target</v>", "name on another sheet")
            assertHas(x, "<tx><v>Plan</v></tx>", "literal series name (D286)")
        }
        chartXml(bytes, 9).let { x ->
            assertHas(x, "<varyColors val=\"0\"/>", "pie without varied colors")
            assertEquals("pie without varied colors", 0, count(x, "<dPt>"))
            assertHas(x, "<showVal val=\"1\"/>", "pie data labels")
        }
        // The frames are named Chart 1 to Chart 9 with distinct ids. zh-CN: 图表框依次命名为 Chart 1 到 Chart 9, id 互不相同.
        val drawing = plain(text(bytes, "xl/drawings/drawing1.xml"))
        assertEquals((1..9).map { "Chart $it" }, Regex("<cNvPr id=\"\\d+\" name=\"([^\"]+)\"").findAll(drawing).map { it.groupValues[1] }.toList())
        val ids = Regex("<cNvPr id=\"(\\d+)\"").findAll(drawing).map { it.groupValues[1] }.toList()
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun specErrorsNameTheKey() {
        val cases = listOf(
            """{"type":"funnel","series":[{"values":"B2:B7"}]}""" to "chart.type",
            """{"series":[{"values":"B2:B7"}]}""" to "chart.type",
            """{"type":"column"}""" to "chart.series",
            """{"type":"column","series":[]}""" to "chart.series",
            """{"type":"column","series":[{"values":"B2:B7"}],"colour":1}""" to "chart.colour",
            """{"type":"column","series":[{"name":"B1"}]}""" to "chart.series[0].values",
            """{"type":"column","series":[{"values":"B2:B7","size":"H2:H7"}]}""" to "chart.series[0].size",
            """{"type":"column","series":[{"values":"B2:B7","x":"F2:F7"}]}""" to "chart.series[0].x",
            """{"type":"column","series":[{"values":"Missing!B2:B7"}]}""" to "chart.series[0].values",
            """{"type":"column","series":[{"values":"B2:B7","color":"red"}]}""" to "chart.series[0].color",
            """{"type":"pie","series":[{"values":"B2:B7"}],"stacked":true}""" to "chart.stacked",
            """{"type":"column","series":[{"values":"B2:B7"}],"stacked":"full"}""" to "chart.stacked",
            """{"type":"column","series":[{"values":"B2:B7"}],"smooth":true}""" to "chart.smooth",
            """{"type":"column","series":[{"values":"B2:B7"}],"holeSize":40}""" to "chart.holeSize",
            """{"type":"doughnut","series":[{"values":"B2:B7"}],"holeSize":5}""" to "chart.holeSize",
            """{"type":"bubble","series":[{"x":"F2:F7","values":"G2:G7"}]}""" to "size",
            """{"type":"column","series":[{"values":"B2:B7"}],"legend":"middle"}""" to "chart.legend",
            """{"type":"column","series":[{"values":"B2:B7"}],"axes":{"y":{"min":5,"max":1}}}""" to "chart.axes.y",
            """{"type":"column","series":[{"values":"B2:B7"}],"axes":{"x":{"min":1}}}""" to "chart.axes.x",
            """{"type":"column","series":[{"values":"B2:B7"}],"axes":{"z":{}}}""" to "chart.axes.z",
            """{"type":"pie","series":[{"values":"B2:B7"}],"axes":{"y":{"title":"t"}}}""" to "chart.axes",
            """{"type":"column","series":[{"values":"B2:B7"}],"anchor":"Data!A1:B2"}""" to "chart.anchor",
            """{"type":"column","series":[{"values":"B2:B7"}],"anchor":{"from":"A1:B2"}}""" to "chart.anchor.from",
            """{"type":"column","series":[{"values":"B2:B7"}],"anchor":{"from":"A1","width":0}}""" to "chart.anchor.width",
            """{"type":"column","series":[{"values":"B2:B7"}],"dataLabels":"yes"}""" to "chart.dataLabels",
            """{"type":"column","series":""" + (0..C.MAX_CHART_SERIES).joinToString(",", "[", "]") { """{"values":"B2:B7"}""" } + "}" to "chart.series",
            "[1]" to "chart",
        )
        editor().use { editor ->
            for ((spec, key) in cases) {
                val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { add(editor, spec) }
                assertTrue("$spec: \"${failure.detail}\" names $key", failure.detail.orEmpty().contains(key))
            }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { ChartOps.add(editor, options(C.KEY_SHEET to "Data")) }
            assertTrue("a refused spec adds nothing", infos(editor).isEmpty())
        }
    }

    @Test
    fun formatsWithoutChartsAndStreamModeAreRefused() {
        BookEditor.create(C.FORMAT_XLS).use { editor ->
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.add(editor, options(C.KEY_CHART to """{"type":"column","series":[{"values":"A1:A2"}]}""")) }
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.read(editor.view, editor.workbook, options()) }
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.remove(editor, options(C.KEY_INDEX to 1)) }
        }
        val csv = temp.newFile("plain.csv").apply { writeText("a,b\r\n1,2\r\n") }
        BookOpener.open(csv, BookOpener.Request(displayName = csv.name)).use { book ->
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.read(book, null, options()) }
            BookEditor.of(book).use { editor ->
                expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.add(editor, options(C.KEY_CHART to """{"type":"column","series":[{"values":"A1:A2"}]}""")) }
            }
        }
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series1}""")
            save(editor)
        }
        open(bytes, C.MODE_STREAM).use { book -> expectFailure(XlsxErrorCodes.UNSUPPORTED) { ChartOps.read(book, null, options(C.KEY_SHEET to "Data")) } }
        val text = ByteArrayOutputStream()
        StreamingWriter.create(options(C.KEY_FORMAT to C.FORMAT_CSV)) { text }.let { writer ->
            try {
                writer.addSheet(options())
                expectFailure(XlsxErrorCodes.UNSUPPORTED) { writer.addChart(options(C.KEY_CHART to """{"type":"column","series":[{"values":"A1:A2"}]}""")) }
            } finally {
                writer.discard()
            }
        }
    }

    // ---- P8.2: reading, removing, updating ---------------------------------------------------------------------------

    @Test
    fun getChartsAnswersWhatAddChartWrote() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series3,"title":"Sales","anchor":"E2:L20"}""")
            val second = add(editor, """{"type":"bubble",$bubble}""")
            // Two columns right of column H (the rightmost referenced), moved below the chart at E2:L20 (D285).
            // zh-CN: 在被引用的最右列 H 右侧两列处, 因与 E2:L20 的图表重叠而移到其下方 (D285).
            assertTrue("default anchor ${second.anchor!!.range}", second.anchor!!.range.firstColumn == 10 && second.anchor!!.range.firstRow == 22)
            add(editor, """{"type":"pie",$series1,"anchor":{"from":"C30","width":320,"height":200}}""")
            save(editor)
        }
        open(bytes).use { book ->
            val infos = infos(book)
            assertEquals(3, infos.size)
            val column = infos[0]
            assertEquals(1, column["index"])
            assertEquals("Chart 1", column["name"])
            assertEquals("column", column["type"])
            assertEquals(false, column["threeD"])
            assertEquals("Sales", column["title"])
            assertEquals("E2:L20", column["anchor"])
            assertEquals("Data!\$A\$2:\$A\$7", column["categories"])
            assertEquals(
                listOf("B", "C", "D").map { mapOf("name" to "Data!\$${it}\$1", "values" to "Data!\$${it}\$2:\$${it}\$7", "x" to null, "size" to null) },
                seriesOf(column),
            )
            assertEquals(true, column["supported"])
            val bubbleInfo = infos[1]
            assertEquals(2, bubbleInfo["index"])
            assertEquals("bubble", bubbleInfo["type"])
            assertTrue("bubble anchor ${bubbleInfo["anchor"]}", (bubbleInfo["anchor"] as String).startsWith("J22:"))
            assertNull(bubbleInfo["title"])
            assertEquals(
                listOf(mapOf("name" to "Data!\$H\$1", "values" to "Data!\$G\$2:\$G\$7", "x" to "Data!\$F\$2:\$F\$7", "size" to "Data!\$H\$2:\$H\$7")),
                seriesOf(bubbleInfo),
            )
            val pie = infos[2]
            assertEquals("Chart 3", pie["name"])
            assertTrue("pixel anchor ${pie["anchor"]}", (pie["anchor"] as String).startsWith("C30:"))
            assertTrue("other sheets have no charts", infos(book, "Other").isEmpty())
        }
        val models = models(bytes, "Data")
        val column = models[0]
        assertEquals(north, column.series[0].values.numbers())
        assertEquals(months, column.series[0].categories!!.labels())
        assertEquals("North", column.series[0].name!!.text)
        val pie = models[2].anchor!!
        assertEquals(320.0, pie.width, 0.5)
        assertEquals(200.0, pie.height, 0.5)
        assertEquals(sizes, models[1].series[0].size!!.numbers())
    }

    private class Expected(
        val title: String,
        val type: String,
        val stacking: ChartStacking = ChartStacking.NONE,
        val series: Int = 3,
        val smooth: Boolean = false,
        val threeD: Boolean = false,
        val unsupported: String? = null,
    )

    private val eight = listOf(
        Expected("column-clustered", "column"),
        Expected("column-stacked", "column", ChartStacking.STACKED),
        Expected("bar-percent", "bar", ChartStacking.PERCENT),
        Expected("line", "line"),
        Expected("line-smooth", "line", smooth = true),
        Expected("pie", "pie", series = 1),
        Expected("doughnut", "doughnut", series = 1),
        Expected("area", "area"),
        Expected("scatter", "scatter", series = 1),
        Expected("radar", "radar"),
        Expected("bubble", "bubble", series = 1),
    )

    private val threeD = listOf(
        Expected("column-3d", "column", threeD = true),
        Expected("pie-3d", "pie", series = 1, threeD = true),
        Expected("line-3d", "line", threeD = true),
        Expected("area-3d", "area", threeD = true),
        Expected("surface", "other", threeD = true, unsupported = "surface3DChart"),
        Expected("stock-hlc", "other", unsupported = "stockChart"),
    )

    /** The anchor of the [index]-th fixture chart (office_check.py `grid`). zh-CN: 第 [index] 个夹具图表的锚点 (office_check.py 的 `grid`). */
    private fun grid(index: Int): String {
        val first = ('A'..'Z').toList()
        val start = (index % 3) * 9
        val top = (index / 3) * 16 + 1
        return "${first[start]}$top:${first[start + 7]}${top + 14}"
    }

    /** [slots]: the grid cell of each chart (LibreOffice's 3D fixture leaves the surface cell empty). zh-CN: [slots] 为每个图表的格位 (LibreOffice 的三维夹具空出 surface 的格位). */
    private fun checkFixture(file: String, expected: List<Expected>, slots: List<Int> = expected.indices.toList()) {
        val excel = file.startsWith("excel")
        val models = models(fixture(file), "Charts")
        assertEquals(file, expected.map { it.title }, models.map { it.title })
        models.forEachIndexed { i, model ->
            val want = expected[i]
            val label = "$file ${want.title}"
            assertEquals(label, i + 1, model.index)
            assertNotNull(label, model.name)
            assertEquals(label, want.type, model.type)
            assertEquals("$label threeD", want.threeD, model.threeD)
            assertEquals("$label supported", want.unsupported == null, model.supported)
            assertEquals("$label anchor", grid(slots[i]), model.anchor?.range?.let { it.toA1() })
            if (want.unsupported != null) {
                assertTrue("$label unsupported ${model.unsupported}", want.unsupported in model.unsupported)
                assertEquals("$label info", false, model.info(SheetLimits.XLSX)["supported"])
                return@forEachIndexed
            }
            assertEquals("$label groups", 1, model.groups.size)
            assertEquals("$label stacking", want.stacking, model.stacking)
            assertEquals("$label series", want.series, model.series.size)
            assertEquals("$label smooth", want.smooth, model.series.all { it.smooth })
            val first = model.series[0]
            when (want.type) {
                "scatter", "bubble" -> {
                    assertEquals("$label x", "Data!\$F\$2:\$F\$7", first.x?.ref)
                    assertEquals("$label x cache", xs, first.x!!.numbers())
                    assertEquals("$label values", "Data!\$G\$2:\$G\$7", first.values.ref)
                    assertEquals("$label values cache", ys, first.values.numbers())
                    if (want.type == "bubble") {
                        assertEquals("$label size", "Data!\$H\$2:\$H\$7", first.size?.ref)
                        assertEquals("$label size cache", sizes, first.size!!.numbers())
                    }
                    // Excel took literal series names from the spec; LibreOffice took the header cells.
                    // zh-CN: Excel 的系列名是规格里的字面文本; LibreOffice 取表头单元格.
                    val name = first.name!!
                    if (excel) {
                        assertNull("$label name ref", name.ref)
                        assertEquals("$label name", if (want.type == "scatter") "Y" else "Bubbles", name.text)
                    } else {
                        assertEquals("$label name", if (want.type == "scatter") "Data!\$G\$1" else "Data!\$H\$1", name.ref)
                        assertEquals("$label name", if (want.type == "scatter") "Y" else "Size", name.text)
                    }
                    assertNotNull("$label value axis x", model.x)
                    assertNotNull("$label value axis y", model.y)
                }
                else -> {
                    assertEquals("$label categories", "Data!\$A\$2:\$A\$7", first.categories?.ref)
                    assertEquals("$label category cache", months, first.categories!!.labels())
                    assertEquals("$label values", "Data!\$B\$2:\$B\$7", first.values.ref)
                    assertEquals("$label values cache", north, first.values.numbers())
                    assertEquals("$label name", "Data!\$B\$1", first.name?.ref)
                    assertEquals("$label name", "North", first.name?.text)
                    if (want.series == 3) {
                        assertEquals("$label third", "Data!\$D\$2:\$D\$7", model.series[2].values.ref)
                        assertEquals("$label third cache", east, model.series[2].values.numbers())
                    }
                    if (want.type == "pie" || want.type == "doughnut") {
                        assertNull("$label axes", model.x)
                    } else {
                        assertNotNull("$label category axis", model.x)
                        assertNotNull("$label value axis", model.y)
                    }
                    if (want.type == "doughnut") assertNotNull("$label hole", model.groups[0].holeSize)
                }
            }
        }
    }

    @Test
    fun excelAndLibreOfficeChartsReadFieldByField() {
        checkFixture("excel-charts.xlsx", eight)
        checkFixture("lo-charts.xlsx", eight)
        checkFixture("excel-charts-3d.xlsx", threeD)
        // LibreOffice has no surface chart. zh-CN: LibreOffice 没有曲面图.
        checkFixture("lo-charts-3d.xlsx", threeD.filter { it.title != "surface" }, listOf(0, 1, 2, 3, 5))
        // The info document of an unsupported chart. zh-CN: 不受支持图表的 info 文档.
        BookOpener.open(fixture("excel-charts-3d.xlsx"), BookOpener.Request(displayName = "excel-charts-3d.xlsx")).use { book ->
            val infos = infos(book, "Charts")
            assertEquals(6, infos.size)
            assertEquals("other", infos[5]["type"])
            assertEquals(false, infos[5]["supported"])
            assertEquals(true, infos[4]["threeD"])
            assertEquals("column", infos[0]["type"])
            assertEquals(true, infos[0]["threeD"])
            assertTrue("the data sheet has no charts", infos(book, "Data").isEmpty())
        }
    }

    @Test
    fun removeShiftsLaterChartsUpAndPrunesTheParts() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series1,"title":"A"}""")
            add(editor, """{"type":"pie",$series1,"title":"B"}""")
            add(editor, """{"type":"line",$series1,"title":"C"}""")
            save(editor)
        }
        val removed = open(bytes).use { book ->
            BookEditor.of(book).use { editor ->
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { remove(editor, 4) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { remove(editor, 0) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { remove(editor, 1, "Other") }
                remove(editor, 2)
                assertEquals(listOf("A", "C"), infos(editor).map { it["title"] })
                assertEquals(listOf(1, 2), infos(editor).map { it["index"] })
                // A chart added after the removal takes a free part and a fresh name. zh-CN: 删除后新加的图表取空闲部件与新名称.
                val again = add(editor, """{"type":"area",$series1,"title":"D"}""")
                assertEquals(3, again.index)
                assertEquals("Chart 4", again.name)
                save(editor)
            }
        }
        val parts = entries(removed).keys
        assertEquals(3, parts.count { Regex("xl/charts/chart\\d+\\.xml").matches(it) })
        assertEquals(listOf("A", "C", "D"), models(removed, "Data").map { it.title })
        assertEquals(listOf("Chart 1", "Chart 3", "Chart 4"), models(removed, "Data").map { it.name })
        val types = text(removed, "[Content_Types].xml")
        parts.filter { it.startsWith("xl/charts/chart") }.forEach { assertHas(types, "/$it", "content type") }
        assertEquals(3, Regex("drawingml\\.chart\\+xml").findAll(types).count())

        // An Excel chart takes its style and color parts with it. zh-CN: Excel 图表连同其样式与配色部件一起删除.
        val fixture = fixture("excel-charts.xlsx").readBytes()
        val pruned = open(fixture).use { book ->
            BookEditor.of(book).use { editor ->
                remove(editor, 1, "Charts")
                assertEquals(eight.drop(1).map { it.title }, infos(editor, "Charts").map { it["title"] })
                save(editor)
            }
        }
        val before = entries(fixture).keys
        val after = entries(pruned).keys
        for (kind in listOf("chart", "style", "colors")) {
            val pattern = Regex("xl/charts/$kind\\d+\\.xml")
            assertEquals(kind, before.count { pattern.matches(it) } - 1, after.count { pattern.matches(it) })
        }
        assertEquals(10, after.count { Regex("xl/charts/_rels/chart\\d+\\.xml\\.rels").matches(it) })
        assertEquals(eight.drop(1).map { it.title }, models(pruned, "Charts").map { it.title })
        // Removing every chart leaves an empty drawing that still opens. zh-CN: 删光图表后留下的空绘图仍可打开.
        val empty = open(pruned).use { book ->
            BookEditor.of(book).use { editor ->
                repeat(10) { remove(editor, 1, "Charts") }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { remove(editor, 1, "Charts") }
                save(editor)
            }
        }
        assertEquals(0, entries(empty).keys.count { it.startsWith("xl/charts/") })
        assertTrue(models(empty, "Charts").isEmpty())
    }

    @Test
    fun updateOverlaysTheGivenKeys() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series3,"title":"Sales","anchor":"E2:L20","legend":"bottom"}""")
            add(editor, """{"type":"pie",$series1}""")
            val changed = update(editor, 1, """{"type":"line","series":[{"name":"C1","values":"C2:C7"}],"smooth":true}""")
            assertEquals(1, changed.index)
            assertEquals("Chart 1", changed.name)
            save(editor)
        }
        models(bytes, "Data")[0].let { model ->
            assertEquals("line", model.type)
            assertEquals("Sales", model.title)
            assertEquals("kept legend", C.CHART_LEGEND_BOTTOM, model.legend)
            assertEquals("kept categories", "Data!\$A\$2:\$A\$7", model.categories)
            assertEquals(1, model.series.size)
            assertEquals("Data!\$C\$2:\$C\$7", model.series[0].values.ref)
            assertEquals(south, model.series[0].values.numbers())
            assertTrue(model.series[0].smooth)
            assertEquals("kept anchor", "E2:L20", model.anchor!!.range.let { it.toA1() })
        }
        assertEquals(1, count(chartXml(bytes, 1), "<lineChart>"))
        assertEquals(0, count(chartXml(bytes, 1), "<barChart>"))
        val moved = open(bytes).use { book ->
            BookEditor.of(book).use { editor ->
                update(editor, 1, """{"anchor":"B30:H45","title":"","legend":false,"axes":{"y":{"min":0,"max":30}}}""")
                update(editor, 2, """{"type":"doughnut","holeSize":40,"dataLabels":true}""")
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { update(editor, 3, """{"title":"x"}""") }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { update(editor, 2, """{"type":"bubble"}""") }
                save(editor)
            }
        }
        models(moved, "Data").let { (line, doughnut) ->
            assertEquals("line", line.type)
            assertEquals("B30:H45", line.anchor!!.range.let { it.toA1() })
            assertNull(line.title)
            assertNull(line.legend)
            assertEquals(0.0, line.y!!.min!!, 0.0)
            assertEquals(30.0, line.y!!.max!!, 0.0)
            assertEquals("Data!\$C\$2:\$C\$7", line.series[0].values.ref)
            assertEquals("doughnut", doughnut.type)
            assertEquals(40, doughnut.groups[0].holeSize)
            assertTrue(doughnut.dataLabels)
            assertEquals("kept series", "Data!\$B\$2:\$B\$7", doughnut.series[0].values.ref)
        }
        // Fixture charts: an unsupported one is refused, a 3D one is rewritten as 2D (D287), the others survive.
        // zh-CN: 夹具图表: 不受支持的拒绝更新, 三维图改写为二维 (D287), 其他图表不受影响.
        val fixture = fixture("excel-charts-3d.xlsx").readBytes()
        val updated = open(fixture).use { book ->
            BookEditor.of(book).use { editor ->
                expectFailure(XlsxErrorCodes.UNSUPPORTED) { update(editor, 6, """{"title":"stock"}""", "Charts") }
                expectFailure(XlsxErrorCodes.UNSUPPORTED) { update(editor, 5, """{"type":"line"}""", "Charts") }
                update(editor, 1, """{"type":"bar","series":[{"name":"D1","values":"Data!D2:D7"}],"stacked":true}""", "Charts")
                save(editor)
            }
        }
        models(updated, "Charts").let { models ->
            assertEquals(threeD.map { it.title }, models.map { it.title })
            val bar = models[0]
            assertEquals("bar", bar.type)
            assertFalse(bar.threeD)
            assertEquals(ChartStacking.STACKED, bar.stacking)
            assertEquals("Data!\$D\$2:\$D\$7", bar.series.single().values.ref)
            assertEquals(east, bar.series.single().values.numbers())
            assertEquals("kept categories", "Data!\$A\$2:\$A\$7", bar.categories)
            assertEquals("kept anchor", grid(0), bar.anchor!!.range.let { it.toA1() })
            assertEquals("the other 3D charts stay 3D", listOf(true, true, true), models.subList(1, 4).map { it.threeD })
            assertEquals("surface and stock stay unsupported", listOf(false, false), models.subList(4, 6).map { it.supported })
        }
    }

    // ---- P8.3: the streaming writer ----------------------------------------------------------------------------------

    @Test
    fun theStreamingWriterAddsChartsByReference() {
        val writer = StreamingWriter.create(options()) { ByteArrayOutputStream() }
        val out = ByteArrayOutputStream()
        try {
            writer.addSheet(options(C.KEY_NAME to "Data"))
            writer.addRows(dataRows, CellWriter.Choice.NONE)
            val first = writer.addChart(options(C.KEY_CHART to """{"type":"column",$series3,"title":"Streamed"}"""))
            assertEquals(1, first.index)
            assertEquals("Chart 1", first.name)
            writer.addSheet(options(C.KEY_NAME to "More"))
            val second = writer.addChart(options(C.KEY_CHART to """{"type":"scatter","series":[{"name":"Data!G1","x":"Data!F2:F7","values":"Data!G2:G7"}]}"""))
            assertEquals(1, second.index)
            writer.addRows(listOf(listOf("late", 1.0)), CellWriter.Choice.NONE)
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addChart(options(C.KEY_CHART to """{"type":"column","series":[{"values":"Later!B2:B7"}]}""")) }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addChart(options()) }
            writer.finish(out, temp.newFolder(), null)
        } catch (e: Throwable) {
            writer.discard()
            throw e
        }
        val bytes = out.toByteArray()
        val x = chartXml(bytes, 1)
        assertHas(x, "<val><numRef><f>Data!\$B\$2:\$B\$7</f>", "writer values")
        assertHas(x, "<cat><strRef><f>Data!\$A\$2:\$A\$7</f>", "writer categories")
        assertLacks(x, "<pt idx=", "writer charts keep references only (D251)")
        // Read back, the empty caches are filled from the cells. zh-CN: 读回时空缓存从单元格补齐.
        val data = models(bytes, "Data").single()
        assertEquals("Streamed", data.title)
        assertEquals(north, data.series[0].values.numbers())
        assertEquals(months, data.series[0].categories!!.labels())
        assertEquals("North", data.series[0].name!!.text)
        val more = models(bytes, "More").single()
        assertEquals("scatter", more.type)
        assertEquals(ys, more.series[0].values.numbers())
        open(bytes).use { book -> assertEquals(listOf("column"), infos(book).map { it["type"] }) }
    }

    // ---- files for office_check.py -----------------------------------------------------------------------------------

    /**
     * Writes the files `office_check.py` opens in Excel and LibreOffice into the folder of `TALLY_CHART_OFFICE`:
     * `tally-charts.xlsx` (the 11 charts of `--spec charts`, titled by spec id), `tally-options.xlsx` (the options),
     * `tally-removed.xlsx` and `tally-updated.xlsx` (Excel and LibreOffice fixtures after removing and updating), and
     * `tally-writer-100k.xlsx` (100,000 streamed rows with one chart over all of them, P8.3).
     * zh-CN: 把 `office_check.py` 在 Excel 与 LibreOffice 中打开的文件写入 `TALLY_CHART_OFFICE` 所指目录: `tally-charts.xlsx`
     * (`--spec charts` 的 11 个图表, 标题为规格 id), `tally-options.xlsx` (各选项), `tally-removed.xlsx` 与 `tally-updated.xlsx`
     * (Excel 与 LibreOffice 夹具删除与更新之后), 以及 `tally-writer-100k.xlsx` (流式写 10 万行加一个覆盖全部行的图表, P8.3).
     */
    @Test
    fun officeCheckFiles() {
        val folder = System.getenv("TALLY_CHART_OFFICE")
        assumeTrue("TALLY_CHART_OFFICE is not set", !folder.isNullOrEmpty())
        val dir = File(folder!!).apply { mkdirs() }
        val ids = listOf(
            "column-clustered" to """"type":"column",$series3""",
            "column-stacked" to """"type":"column",$series3,"stacked":true""",
            "bar-percent" to """"type":"bar",$series3,"stacked":"percent"""",
            "line" to """"type":"line",$series3""",
            "line-smooth" to """"type":"line",$series3,"smooth":true""",
            "pie" to """"type":"pie",$series1""",
            "doughnut" to """"type":"doughnut",$series1""",
            "area" to """"type":"area",$series3""",
            "scatter" to """"type":"scatter",$scatter""",
            "radar" to """"type":"radar",$series3""",
            "bubble" to """"type":"bubble",$bubble""",
        )
        editor().use { editor ->
            SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_ADD, C.KEY_NAME to "Charts"))
            ids.forEachIndexed { i, (id, body) ->
                val refs = body.replace(Regex("\"([A-H]\\d+(:[A-H]\\d+)?)\"")) { "\"Data!${it.groupValues[1]}\"" }
                add(editor, """{$refs,"title":"$id","anchor":"${grid(i)}"}""", "Charts")
            }
            dir.resolve("tally-charts.xlsx").writeBytes(save(editor))
        }
        editor().use { editor ->
            listOf(
                """{"type":"column",$series3,"stacked":true,"title":"Stacked","dataLabels":true}""",
                """{"type":"bar",$series3,"stacked":"percent","legend":"bottom"}""",
                """{"type":"line",$series3,"stacked":true,"smooth":true,"legend":"top"}""",
                """{"type":"area",$series3,"stacked":"percent","legend":false}""",
                """{"type":"doughnut",$series1,"holeSize":30,"legend":"left","dataLabels":true}""",
                """{"type":"column",$series1,"axes":{"x":{"title":"Month"},"y":{"title":"Units","min":0,"max":40}}}""",
                """{"type":"scatter",$scatter,"smooth":true,"axes":{"x":{"min":1,"max":7},"y":{"title":"Y value"}}}""",
                """{"type":"line","categories":"A2:A7","series":[{"name":"B1","values":"B2:B7","color":"#FF8800"},{"name":"Other!B1","values":"Other!B2:B7"},{"name":"Plan","values":"C2:C7"}]}""",
                """{"type":"pie",$series1,"varyColors":false,"dataLabels":true}""",
                """{"type":"radar",$series3,"legend":"bottom","axes":{"y":{"min":0,"max":30}}}""",
                """{"type":"bubble",$bubble,"dataLabels":true,"anchor":{"from":"A40","width":600,"height":360}}""",
            ).forEach { add(editor, it) }
            dir.resolve("tally-options.xlsx").writeBytes(save(editor))
        }
        val removed = open(fixture("excel-charts.xlsx").readBytes()).use { book ->
            BookEditor.of(book).use { editor ->
                remove(editor, 2, "Charts")
                remove(editor, 5, "Charts")
                add(editor, """{"type":"column","categories":"Data!A2:A7","series":[{"name":"Data!C1","values":"Data!C2:C7"}],"title":"added"}""", "Charts")
                save(editor)
            }
        }
        dir.resolve("tally-removed.xlsx").writeBytes(removed)
        val updated = open(fixture("lo-charts.xlsx").readBytes()).use { book ->
            BookEditor.of(book).use { editor ->
                update(editor, 1, """{"type":"line","series":[{"name":"Data!D1","values":"Data!D2:D7"}],"smooth":true}""", "Charts")
                update(editor, 6, """{"type":"doughnut","holeSize":35}""", "Charts")
                update(editor, 9, """{"anchor":"A70:H85","axes":{"y":{"min":0,"max":12}}}""", "Charts")
                save(editor)
            }
        }
        dir.resolve("tally-updated.xlsx").writeBytes(updated)
        val total = 100_000
        val writer = StreamingWriter.create(options()) { ByteArrayOutputStream() }
        dir.resolve("tally-writer-100k.xlsx").outputStream().buffered().use { out ->
            writer.addSheet(options(C.KEY_NAME to "Rows"))
            writer.addRows(listOf(listOf("id", "value")), CellWriter.Choice.NONE)
            writer.addChart(options(C.KEY_CHART to """{"type":"line","title":"Rows","series":[{"name":"B1","values":"B2:B${total + 1}"}],"anchor":"D2:K20"}"""))
            for (start in 0 until total step 1_000) {
                writer.addRows((start until start + 1_000).map { listOf(it.toDouble(), (it % 997).toDouble()) }, CellWriter.Choice.NONE)
            }
            writer.finish(out, temp.newFolder(), null)
        }
    }

}
