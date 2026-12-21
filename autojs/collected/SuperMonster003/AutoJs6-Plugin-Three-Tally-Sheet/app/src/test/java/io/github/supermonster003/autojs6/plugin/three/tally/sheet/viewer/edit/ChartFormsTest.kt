package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForms.Problem
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForms.SeriesLayout
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/**
 * The chart dialog of the editor without a device (roadmap P8.6, D239): the fields turned into series references,
 * the problems the dialog shows, the fields of a new chart and where it goes, the spec of an insert and of a change
 * (only the changed keys), the fields read back from a chart, the preview model, and the chart commands with undo,
 * redo and saving.
 * zh-CN: 不依赖设备的编辑器图表对话框测试 (路线图 P8.6, D239): 字段转换为系列引用, 对话框显示的问题, 新图表的字段与位置, 插入与修改的规格 (只含改过的键),
 * 由图表读回的字段, 预览模型, 以及图表命令的撤销, 重做与保存.
 */
class ChartFormsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val limits = SheetLimits.XLSX

    private val data = ChartForm(range = "A1:D7", firstRow = true, firstColumn = true)

    private fun ref(a1: String, sheet: String = "Data") = ChartRefs.format(sheet, ChartRefs.parseOrNull(a1, limits)!!.range)

    /** Month, North, South, East and six months on sheet Data; sheet Other is empty. zh-CN: Data 表有 Month, North, South, East 与六个月, Other 表为空. */
    private fun workbookFile(): File {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Data")
        val header = sheet.createRow(0)
        listOf("Month", "North", "South", "East").forEachIndexed { i, text -> header.createCell(i).setCellValue(text) }
        val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
        for (r in 0 until 6) {
            val row = sheet.createRow(r + 1)
            row.createCell(0).setCellValue(months[r])
            for (c in 1..3) row.createCell(c).setCellValue((r + 1) * c * 2.0)
        }
        workbook.createSheet("Other")
        val file = temp.newFile("charts.xlsx")
        file.outputStream().use { workbook.write(it) }
        workbook.close()
        return file
    }

    private fun editor(file: File = workbookFile()): BookEditor = BookEditor.of(PoiBook.open(file, XlsxContract.FORMAT_XLSX, false))

    private fun charts(editor: BookEditor, sheet: Int = 0): List<ChartModel> {
        val workbook = editor.workbook as XSSFWorkbook
        return Charts.read(workbook, workbook.getSheetAt(sheet) as XSSFSheet, editor.limits)
    }

    private fun insertSpec(form: ChartForm): String =
        ChartForms.insertSpec(form, ChartForms.layout(form, "Data", limits).layout!!, ChartForms.place(form, "Data", limits))

    @Test
    fun columnsGiveOneSeriesPerColumn() {
        val laid = ChartForms.layout(data, "Data", limits)
        assertNull(laid.problem)
        val layout = laid.layout!!
        assertEquals(ref("A2:A7"), layout.categories)
        assertEquals(
            listOf(
                SeriesLayout(ref("B1"), ref("B2:B7"), null),
                SeriesLayout(ref("C1"), ref("C2:C7"), null),
                SeriesLayout(ref("D1"), ref("D2:D7"), null),
            ),
            layout.series,
        )
        // Without the first row and column there are no names and no categories. zh-CN: 不取首行与首列时没有名称与分类.
        val bare = ChartForms.layout(data.copy(range = "B2:C7", firstRow = false, firstColumn = false), "Data", limits).layout!!
        assertNull(bare.categories)
        assertEquals(listOf(SeriesLayout(null, ref("B2:B7"), null), SeriesLayout(null, ref("C2:C7"), null)), bare.series)
    }

    @Test
    fun rowsGiveOneSeriesPerRowAndOtherSheetsKeepTheirName() {
        val layout = ChartForms.layout(data.copy(range = "A1:G3", byRows = true), "Data", limits).layout!!
        assertEquals(ref("B1:G1"), layout.categories)
        assertEquals(listOf(SeriesLayout(ref("A2"), ref("B2:G2"), null), SeriesLayout(ref("A3"), ref("B3:G3"), null)), layout.series)
        val other = ChartForms.layout(data.copy(range = "Other!A1:B4"), "Data", limits).layout!!
        assertEquals(ref("A2:A4", "Other"), other.categories)
        assertEquals(listOf(SeriesLayout(ref("B1", "Other"), ref("B2:B4", "Other"), null)), other.series)
    }

    @Test
    fun bubblePairsValuesWithSizes() {
        val bubble = data.copy(type = XlsxContract.CHART_TYPE_BUBBLE)
        assertEquals(Problem.BUBBLE_PAIRS, ChartForms.layout(bubble, "Data", limits).problem)
        val layout = ChartForms.layout(bubble.copy(range = "A1:E7"), "Data", limits).layout!!
        assertEquals(ref("A2:A7"), layout.categories)
        assertEquals(
            listOf(SeriesLayout(ref("B1"), ref("B2:B7"), ref("C2:C7")), SeriesLayout(ref("D1"), ref("D2:D7"), ref("E2:E7"))),
            layout.series,
        )
    }

    @Test
    fun fieldsTellWhatIsWrong() {
        fun problem(form: ChartForm) = ChartForms.layout(form, "Data", limits).problem
        assertEquals(Problem.RANGE_INVALID, problem(data.copy(range = "")))
        assertEquals(Problem.RANGE_INVALID, problem(data.copy(range = "not a range")))
        // 26 x 5000 = 130000 cells, over the 100000 the dialog takes. zh-CN: 26 x 5000 = 130000 个单元格, 超过对话框接受的 100000 个.
        assertEquals(Problem.RANGE_INVALID, problem(data.copy(range = "A1:Z5000")))
        assertEquals(Problem.NO_DATA, problem(data.copy(range = "A1")))
        assertEquals(Problem.NO_DATA, problem(data.copy(range = "A1:D1")))
        // Columns B to IW: 256 series, one more than a chart holds. zh-CN: B 至 IW 列: 256 个系列, 比图表的上限多一个.
        assertEquals(Problem.TOO_MANY_SERIES, problem(data.copy(range = "A1:IW2")))
        assertNull(problem(data.copy(range = "A1:IV2")))
        val edited = data.copy(from = "F1", width = "480", height = "288")
        assertNull(ChartForms.anchorProblem(edited, limits))
        assertEquals(Problem.FROM_INVALID, ChartForms.anchorProblem(edited.copy(from = "F1:G2"), limits))
        assertEquals(Problem.FROM_INVALID, ChartForms.anchorProblem(edited.copy(from = ""), limits))
        assertEquals(Problem.SIZE_INVALID, ChartForms.anchorProblem(edited.copy(width = "0"), limits))
        assertEquals(Problem.SIZE_INVALID, ChartForms.anchorProblem(edited.copy(height = "1.5"), limits))
        assertEquals(Problem.SIZE_INVALID, ChartForms.anchorProblem(edited.copy(height = (ChartSpec.MAX_PIXELS.toInt() + 1).toString()), limits))
    }

    @Test
    fun newChartsTakeTheSelectionCutToTheUsedRange() {
        // Whole columns A:D over 7 used rows. zh-CN: 整列 A:D, 已用 7 行.
        val columns = ChartForms.insert(CellRange(1, 1, limits.maxRows, 4), "Data", 7, 8, limits)
        assertEquals("A1:D7", columns.range)
        assertTrue(columns.firstRow)
        assertTrue(columns.firstColumn)
        assertEquals(XlsxContract.CHART_TYPE_COLUMN, columns.type)
        val row = ChartForms.insert(CellRange(3, 1, 3, 4), "Data", 7, 8, limits)
        assertEquals("A3:D3", row.range)
        assertFalse(row.firstRow)
        assertTrue(row.firstColumn)
        val none = ChartForms.insert(null, "Data", 7, 8, limits)
        assertEquals("", none.range)
        assertFalse(none.firstRow)
        assertFalse(none.firstColumn)
    }

    @Test
    fun newChartsGoRightOfTheirData() {
        assertEquals(CellRef(1, 6), ChartForms.place(data, "Data", limits))
        assertEquals(CellRef(3, 6), ChartForms.place(data.copy(range = "Data!B3:D7"), "Data", limits))
        assertEquals(CellRef(1, 6), ChartForms.place(data.copy(range = "A:D"), "Data", limits))
        // Data on another sheet or no range: near the top left. zh-CN: 数据在其他工作表或没有区域: 放在左上附近.
        assertEquals(CellRef(2, 2), ChartForms.place(data.copy(range = "Other!A1:B4"), "Data", limits))
        assertEquals(CellRef(2, 2), ChartForms.place(data.copy(range = ""), "Data", limits))
        assertEquals(CellRef(1, limits.maxColumns), ChartForms.place(data.copy(range = "XFC1:XFD5"), "Data", limits))
    }

    @Test
    fun insertedChartsReadBackAsTheirFields() {
        val editor = editor()
        val form = data.copy(title = "Sales", legend = XlsxContract.CHART_LEGEND_BOTTOM, dataLabels = true)
        ChartOps.add(editor, ChartForms.options(0, insertSpec(form), null))
        val model = charts(editor).single()
        assertEquals(1, model.index)
        assertEquals(3, model.series.size)
        val back = ChartForms.edit(model, "Data", limits)
        assertEquals(XlsxContract.CHART_TYPE_COLUMN, back.type)
        assertEquals("Sales", back.title)
        assertEquals("A1:D7", back.range)
        assertFalse(back.byRows)
        assertTrue(back.firstRow)
        assertTrue(back.firstColumn)
        assertEquals(XlsxContract.CHART_LEGEND_BOTTOM, back.legend)
        assertTrue(back.dataLabels)
        assertEquals("F1", back.from)
        assertEquals(ChartSpec.DEFAULT_WIDTH.toInt().toString(), back.width)
        assertEquals(ChartSpec.DEFAULT_HEIGHT.toInt().toString(), back.height)
        // Series the fields cannot describe leave the range empty, keeping the data. zh-CN: 字段无法描述的系列使区域为空, 数据保持不变.
        ChartOps.add(
            editor,
            ChartForms.options(0, """{"type":"line","series":[{"values":"Data!B2:B7"},{"values":"Data!D3:D5"}]}""", null),
        )
        val odd = ChartForms.edit(charts(editor)[1], "Data", limits)
        assertEquals("", odd.range)
        assertEquals(XlsxContract.CHART_TYPE_LINE, odd.type)
    }

    @Test
    fun changesSpecOnlyWhatTheUserChanged() {
        val editor = editor()
        ChartOps.add(editor, ChartForms.options(0, insertSpec(data.copy(title = "Sales")), null))
        val initial = ChartForms.edit(charts(editor).single(), "Data", limits)
        assertNull(ChartForms.updateSpec(initial, initial, null))
        val title = JSONObject(ChartForms.updateSpec(initial, initial.copy(title = "Totals"), null)!!)
        assertEquals(setOf(ChartSpec.KEY_TITLE), title.keys().asSequence().toSet())
        val hidden = JSONObject(ChartForms.updateSpec(initial, initial.copy(legend = null), null)!!)
        assertEquals(false, hidden.get(ChartSpec.KEY_LEGEND))
        // A narrower range writes the series and the categories again. zh-CN: 缩小区域会重写系列与分类.
        val narrower = initial.copy(range = "A1:C7")
        val data = JSONObject(ChartForms.updateSpec(initial, narrower, ChartForms.layout(narrower, "Data", limits).layout)!!)
        assertEquals(setOf(ChartSpec.KEY_SERIES, ChartSpec.KEY_CATEGORIES), data.keys().asSequence().toSet())
        assertEquals(2, data.getJSONArray(ChartSpec.KEY_SERIES).length())
        val moved = initial.copy(from = "H2", width = "400")
        val anchor = JSONObject(ChartForms.updateSpec(initial, moved, null)!!).getJSONObject(ChartSpec.KEY_ANCHOR)
        assertEquals("H2", anchor.getString(ChartSpec.KEY_FROM))
        assertEquals(400, anchor.getInt(ChartSpec.KEY_WIDTH))
        assertEquals(ChartSpec.DEFAULT_HEIGHT.toInt(), anchor.getInt(ChartSpec.KEY_HEIGHT))
        val spec = ChartForms.updateSpec(initial, narrower.copy(title = "Totals", from = "H2"), ChartForms.layout(narrower, "Data", limits).layout)!!
        ChartOps.update(editor, ChartForms.options(0, spec, 1))
        val changed = charts(editor).single()
        assertEquals("Totals", changed.title)
        assertEquals(2, changed.series.size)
        val range = changed.anchor!!.range
        assertEquals(CellRef(2, 8), CellRef(range.firstRow, range.firstColumn))
        // Only the changed keys: the legend the dialog did not touch stays. zh-CN: 只含改过的键: 对话框没动过的图例保持不变.
        assertEquals(initial.legend, changed.legend)
    }

    @Test
    fun previewsDrawFromTheCellsWithoutChangingTheWorkbook() {
        val editor = editor()
        val preview = ChartForms.preview(editor, 0, insertSpec(data), null)
        assertTrue(preview.supported)
        assertEquals(3, preview.series.size)
        assertTrue(charts(editor).isEmpty())
        ChartOps.add(editor, ChartForms.options(0, insertSpec(data.copy(title = "Sales")), null))
        assertEquals("Sales", ChartForms.preview(editor, 0, null, 1).title)
        assertEquals("Totals", ChartForms.preview(editor, 0, """{"title":"Totals"}""", 1).title)
        assertEquals("Sales", charts(editor).single().title)
    }

    @Test
    fun chartCommandsUndoRedoAndSave() {
        val session = EditSession(editor(), temp.newFolder())
        val added = session.run(ChartAdd(0, insertSpec(data.copy(title = "Sales"))), false) as EditSession.Outcome.Applied
        assertEquals(ChangeKind.CHARTS, added.change.kind)
        assertEquals(1, charts(session.editor).size)
        assertNotNull(session.undo())
        assertTrue(charts(session.editor).isEmpty())
        assertNotNull(session.redo())
        assertEquals("Sales", charts(session.editor).single().title)

        session.run(ChartUpdate(0, 1, """{"title":"Totals","type":"line"}"""), false)
        assertEquals(XlsxContract.CHART_TYPE_LINE, charts(session.editor).single().type)
        session.undo()
        assertEquals("Sales", charts(session.editor).single().title)
        session.redo()
        assertEquals("Totals", charts(session.editor).single().title)

        session.run(ChartRemove(0, 1), false)
        assertTrue(charts(session.editor).isEmpty())
        session.undo()
        assertEquals(1, charts(session.editor).size)
        session.redo()
        assertTrue(charts(session.editor).isEmpty())
        session.undo()

        val saved = temp.newFile("saved.xlsx")
        saved.outputStream().use { Saver.save(session.editor, XlsxContract.FORMAT_XLSX, null, true, it, temp.newFolder()) }
        session.close()
        val reopened = editor(saved)
        val chart = charts(reopened).single()
        assertEquals("Totals", chart.title)
        assertEquals(XlsxContract.CHART_TYPE_LINE, chart.type)
        assertEquals(3, chart.series.size)
        reopened.close()
    }

}
