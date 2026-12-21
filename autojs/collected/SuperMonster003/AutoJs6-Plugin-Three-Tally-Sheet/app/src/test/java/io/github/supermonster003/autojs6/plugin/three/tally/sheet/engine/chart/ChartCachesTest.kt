package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Recalc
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
import org.apache.poi.xssf.usermodel.XSSFChart
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.util.zip.ZipInputStream
import org.autojs.plugin.xlsx.api.XlsxContract as C

/**
 * The chart caches of roadmap Q163: a save after an edit rewrites every `numCache` / `strCache` from the cells
 * ([ChartCaches] through [Saver]), `getCharts` on an edited workbook reads them refreshed, references without a cache
 * keep none (D290) and unresolvable ones keep theirs; the time for 20 charts is printed as `TALLY_CHART_CACHES`.
 * zh-CN: 路线图 Q163 的图表缓存: 编辑后保存时按单元格重写每个 `numCache` / `strCache` (经 [Saver] 调用 [ChartCaches]), 对已编辑的工作簿
 * 调用 `getCharts` 读到刷新后的缓存, 没有缓存的引用仍不加缓存 (D290), 无法解析的引用保留原缓存; 20 个图表的耗时以 `TALLY_CHART_CACHES`
 * 打印.
 */
class ChartCachesTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
    private val north = listOf(12.0, 18.0, 15.0, 22.0, 27.0, 25.0)
    private val south = listOf(8.0, 11.0, 14.0, 13.0, 16.0, 21.0)
    private val east = listOf(5.0, 9.0, 7.0, 12.0, 10.0, 14.0)

    private val dataRows: List<List<Any?>> = listOf(listOf<Any?>("Month", "North", "South", "East")) +
        (0 until 6).map { listOf(months[it], north[it], south[it], east[it]) }

    private val series3 = """"categories":"A2:A7","series":[{"name":"B1","values":"B2:B7"},{"name":"C1","values":"C2:C7"},{"name":"D1","values":"D2:D7"}]"""

    private fun editor(rows: List<List<Any?>> = dataRows): BookEditor {
        val editor = BookEditor.create(C.FORMAT_XLSX)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_RENAME, C.KEY_SHEET to "Sheet1", C.KEY_NAME to "Data"))
        editor.writeRows(options(C.KEY_SHEET to "Data", C.KEY_ROW_START to 1), rows)
        return editor
    }

    private fun add(editor: BookEditor, spec: String) = ChartOps.add(editor, options(C.KEY_CHART to spec, C.KEY_SHEET to "Data"))

    private fun write(editor: BookEditor, row: Int, vararg values: Any?) =
        editor.writeRows(options(C.KEY_SHEET to "Data", C.KEY_ROW_START to row), listOf(values.toList()))

    private fun save(editor: BookEditor): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, C.FORMAT_XLSX, null, true, out, temp.newFolder(), null)
        return out.toByteArray()
    }

    private fun open(bytes: ByteArray): Book {
        val file = temp.newFile("caches-${++files}.xlsx").apply { writeBytes(bytes) }
        return BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name))
    }

    private fun models(bytes: ByteArray): List<ChartModel> =
        XSSFWorkbook(ByteArrayInputStream(bytes)).use { workbook -> Charts.read(workbook, workbook.getSheet("Data"), SheetLimits.XLSX) }

    private fun infos(book: Book): List<Map<String, Any?>> = ChartOps.read(book, (book as? PoiBook)?.workbook, options(C.KEY_SHEET to "Data"))

    private fun infos(editor: BookEditor): List<Map<String, Any?>> = ChartOps.read(editor.view, editor.workbook, options(C.KEY_SHEET to "Data"))

    private fun charts(editor: BookEditor): List<XSSFChart> = (editor.workbook.getSheet("Data") as XSSFSheet).drawingPatriarch!!.charts

    /** The XML of chart part [n] with the namespace prefixes of the elements dropped. zh-CN: 第 [n] 个图表部件的 XML, 去掉元素的命名空间前缀. */
    private fun chartXml(bytes: ByteArray, n: Int = 1): String {
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (entry.name == "xl/charts/chart$n.xml") return String(zip.readBytes(), Charsets.UTF_8).replace(Regex("<(/?)[A-Za-z][A-Za-z0-9]*:"), "<$1")
            }
        }
        error("no chart $n")
    }

    @Test
    fun aSaveAfterAnEditRewritesTheCaches() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"line",$series3,"title":"Sales"}""")
            // The rows written before the chart set the flag; a refresh clears it. zh-CN: 添加图表之前写入的行设置了标记, 刷新后清除.
            assertTrue(editor.chartsStale)
            assertTrue(ChartCaches.refreshIfStale(editor) > 0)
            assertFalse(editor.chartsStale)
            // A value, a category and a series name change after the chart was added. zh-CN: 添加图表后改动一个值, 一个分类与一个系列名.
            write(editor, 1, "Month", "Nord")
            write(editor, 2, "January", 100.5)
            write(editor, 7, "Jun", 25.0, null)
            assertTrue(editor.chartsStale)
            save(editor).also { assertFalse("the save refreshed the caches", editor.chartsStale) }
        }
        val model = models(bytes).single()
        assertEquals(listOf(100.5) + north.drop(1), model.series[0].values.numbers())
        assertEquals(listOf("January") + months.drop(1), model.series[0].categories!!.labels())
        assertEquals("Nord", model.series[0].name!!.text)
        // An emptied cell leaves its point out of the cache, the count stays. zh-CN: 清空的单元格不写入缓存数据点, 点数不变.
        assertEquals(6, model.series[1].values.points.size)
        assertEquals(south.dropLast(1) + listOf(null), model.series[1].values.points)
        assertEquals(east, model.series[2].values.numbers())
        val xml = chartXml(bytes)
        assertTrue(xml, "<numCache><formatCode>General</formatCode><ptCount val=\"6\"/><pt idx=\"0\"><v>100.5</v></pt>" in xml)
        assertTrue(xml, "<strCache><ptCount val=\"1\"/><pt idx=\"0\"><v>Nord</v></pt></strCache>" in xml)
        // The view mode reads the caches first (D251) and shows the saved values. zh-CN: 查看模式优先读缓存 (D251), 显示保存的值.
        open(bytes).use { book ->
            assertEquals(listOf("Sales"), infos(book).map { it["title"] })
            BookEditor.of(book).use { editor -> assertFalse("an opened workbook starts with fresh caches", editor.chartsStale) }
        }
    }

    @Test
    fun aTitleLinkedToACellFollowsItInGetCharts() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series3,"title":"Sales"}""")
            write(editor, 10, "Old title")
            ChartCaches.refreshIfStale(editor)
            // A title that shows cell A10, as Excel writes it. zh-CN: 显示 A10 单元格的标题, 与 Excel 的写法相同.
            val tx = charts(editor)[0].ctChart.title.tx
            tx.unsetRich()
            tx.addNewStrRef().apply {
                f = "Data!\$A\$10"
                addNewStrCache().apply {
                    addNewPtCount().`val` = 1
                    addNewPt().apply {
                        idx = 0
                        v = "Old title"
                    }
                }
            }
            assertEquals(listOf("Old title"), infos(editor).map { it["title"] })
            write(editor, 10, "New title")
            // getCharts refreshes an edited workbook first (WorkbookBinder). zh-CN: getCharts 先刷新已编辑的工作簿 (WorkbookBinder).
            assertEquals(listOf("Old title"), infos(editor).map { it["title"] })
            assertTrue(ChartCaches.refreshIfStale(editor) > 0)
            assertEquals(0, ChartCaches.refreshIfStale(editor))
            assertEquals(listOf("New title"), infos(editor).map { it["title"] })
            write(editor, 10, "Saved title")
            save(editor)
        }
        open(bytes).use { book -> assertEquals(listOf("Saved title"), infos(book).map { it["title"] }) }
    }

    @Test
    fun referencesWithoutACacheOrATargetKeepWhatTheyHave() {
        // The streaming writer keeps references only (D290). zh-CN: 流式写入器只保留引用 (D290).
        val writer = StreamingWriter.create(options()) { ByteArrayOutputStream() }
        val out = ByteArrayOutputStream()
        try {
            writer.addSheet(options(C.KEY_NAME to "Data"))
            writer.addRows(dataRows, CellWriter.Choice.NONE)
            writer.addChart(options(C.KEY_CHART to """{"type":"column",$series3}"""))
            writer.finish(out, temp.newFolder(), null)
        } catch (e: Throwable) {
            writer.discard()
            throw e
        }
        val streamed = open(out.toByteArray()).use { book ->
            BookEditor.of(book).use { editor ->
                write(editor, 2, "January", 100.0)
                save(editor)
            }
        }
        // POI leaves an empty cache element (no count, no point) for each reference without points; it stays empty. zh-CN: POI 给没有数据点的
        // 引用留下空的缓存元素 (没有点数与数据点), 保持为空.
        val xml = chartXml(streamed)
        assertTrue(xml, "<numCache" in xml)
        assertFalse(xml, "<pt idx=" in xml)
        // Read back, the empty caches are filled from the cells. zh-CN: 读回时空缓存从单元格补齐.
        assertEquals(listOf(100.0) + north.drop(1), models(streamed).single().series[0].values.numbers())

        // A reference to a missing sheet keeps its cache. zh-CN: 指向不存在的工作表的引用保留原缓存.
        val gone = editor().use { editor ->
            add(editor, """{"type":"column",$series3}""")
            charts(editor)[0].ctChart.plotArea.barChartArray[0].serArray[1].`val`.numRef.f = "Gone!\$C\$2:\$C\$7"
            write(editor, 2, "Jan", 1.0, 2.0, 3.0)
            save(editor)
        }
        val model = models(gone).single()
        assertEquals(listOf(1.0) + north.drop(1), model.series[0].values.numbers())
        assertEquals(south, model.series[1].values.numbers())
        assertEquals(listOf(3.0) + east.drop(1), model.series[2].values.numbers())
    }

    @Test
    fun aRecalculationRewritesTheCachesOfChartsOverFormulas() {
        val bytes = editor().use { editor ->
            add(editor, """{"type":"column",$series3}""")
            // B2 becomes a formula whose cached result is still the old value, as another program may leave it.
            // zh-CN: B2 改为公式, 其缓存结果仍是旧值, 其他程序可能留下这样的文件.
            val sheet = editor.workbook.getSheet("Data")
            sheet.getRow(1).createCell(4).setCellValue(50.0)
            sheet.getRow(1).getCell(1).apply {
                cellFormula = "E2*2"
                setCellValue(north[0])
            }
            val out = ByteArrayOutputStream()
            Saver.save(editor, C.FORMAT_XLSX, null, false, out, temp.newFolder(), null)
            out.toByteArray()
        }
        assertEquals(north, models(bytes).single().series[0].values.numbers())
        val source = temp.newFile("recalc.xlsx").apply { writeBytes(bytes) }
        val out = ByteArrayOutputStream()
        Recalc.run(source, source.name, null, out, temp.newFolder())
        assertEquals(listOf(100.0) + north.drop(1), models(out.toByteArray()).single().series[0].values.numbers())
    }

    @Test
    fun twentyChartsRefreshInMilliseconds() {
        for (points in listOf(6, 1_000)) {
            val rows = listOf(listOf<Any?>("Month", "North", "South", "East")) +
                (0 until points).map { listOf("M$it", it * 1.5, it * 0.5, (it % 7).toDouble()) }
            editor(rows).use { editor ->
                val last = points + 1
                val spec = """"categories":"A2:A$last","series":[{"name":"B1","values":"B2:B$last"},{"name":"C1","values":"C2:C$last"},{"name":"D1","values":"D2:D$last"}]"""
                repeat(CHARTS) { add(editor, """{"type":"line",$spec,"title":"C$it"}""") }
                val workbook = editor.workbook as XSSFWorkbook
                // Warm-up, then the best of five. zh-CN: 预热后取五次中的最短耗时.
                assertEquals(CHARTS * 9, ChartCaches.refresh(workbook, editor.limits))
                val times = (1..5).map {
                    val start = System.nanoTime()
                    ChartCaches.refresh(workbook, editor.limits)
                    (System.nanoTime() - start) / 1e6
                }
                write(editor, 2, "M0", 99.0)
                val saved = (1..3).map { round ->
                    if (round > 1) write(editor, 2, "M0", 99.0 + round)
                    val start = System.nanoTime()
                    save(editor)
                    (System.nanoTime() - start) / 1e6
                }
                val plain = (1..3).map {
                    val start = System.nanoTime()
                    save(editor)
                    (System.nanoTime() - start) / 1e6
                }
                println(
                    "TALLY_CHART_CACHES charts=$CHARTS points=$points caches=${CHARTS * 9} refreshMs=%.1f saveEditedMs=%.1f saveUneditedMs=%.1f"
                        .format(times.min(), saved.min(), plain.min()),
                )
                assertTrue("20 charts of $points points refresh within 2 s", times.min() < 2_000)
            }
        }
    }

    private companion object {

        const val CHARTS = 20

    }

}
