package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.FORMATS
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.cell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.set
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.value
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellAddress
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.xmlbeans.XmlCursor
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * The expansion order of D253 and the references that follow it (roadmap P9.3): nested row blocks up to the depth
 * limit, column blocks and column conditions (alone, side by side and crossed with row blocks), and a sheet per item
 * (names, order, removal, row blocks and formulas inside, references from other sheets, charts).
 * zh-CN: D253 的展开顺序及随之调整的引用 (路线图 P9.3): 至多到深度上限的嵌套行块, 列块与列条件 (单独, 并排, 与行块交叉), 以及每项一个 sheet
 * (名称, 顺序, 删除, 表内的行块与公式, 其他工作表的引用, 图表).
 */
class BlockCombinationTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val support by lazy { FillTestSupport(temp) }

    private class Filled(val report: FillReport, val workbook: Workbook) {
        val sheet: Sheet get() = workbook.getSheetAt(0)
        val names: List<String> get() = (0 until workbook.numberOfSheets).map { workbook.getSheetName(it) }
        fun text(ref: String): Any? = value(sheet, ref)
        fun number(ref: String): Double = cell(sheet, ref)!!.numericCellValue
        fun text(sheet: String, ref: String): Any? = value(workbook.getSheet(sheet), ref)
        fun number(sheet: String, ref: String): Double = cell(workbook.getSheet(sheet), ref)!!.numericCellValue
        fun warned(code: String) = report.all().any { it.startsWith(code) }
    }

    /** Builds a template on Sheet1, fills it, saves it with the formulas evaluated and opens it again. zh-CN: 构建, 填充, 保存 (并计算) 后重新打开. */
    private fun filled(format: String, data: Map<String, Any?>, missing: String = XlsxContract.MISSING_BLANK, build: (Workbook, Sheet) -> Unit): Filled =
        book(format, data, missing) { workbook -> build(workbook, workbook.createSheet("Sheet1")) }

    /** Like [filled], with [build] making every sheet. zh-CN: 同 [filled], 由 [build] 创建全部工作表. */
    private fun book(format: String, data: Map<String, Any?>, missing: String = XlsxContract.MISSING_BLANK, build: (Workbook) -> Unit): Filled {
        val editor = support.editor(format, build)
        val report = support.fill(editor, data, missing)
        return Filled(report, support.saved(editor))
    }

    private val months = listOf("Jan", "Feb", "Mar")

    // Nested row blocks. zh-CN: 嵌套行块.

    private fun levels(depth: Int): (Workbook, Sheet) -> Unit = { _, sheet ->
        val names = listOf("a", "b", "c", "d", "e").take(depth)
        for ((i, name) in names.withIndex()) {
            val inner = if (i == names.size - 1) "{{/$name}}" else ""
            set(sheet, "A${i + 1}", "{{#$name}}$name{{n}}$inner")
        }
        for ((i, name) in names.dropLast(1).asReversed().withIndex()) set(sheet, "${'B' + i}$depth", "{{/$name}}")
    }

    @Test
    fun fourNestedRowBlocksExpand() {
        val d = { n: String, inner: Any? -> if (inner == null) mapOf("n" to n) else mapOf("n" to n, "x" to inner) }
        val data = mapOf(
            "a" to listOf(
                mapOf("n" to "1", "b" to listOf(mapOf("n" to "1", "c" to listOf(mapOf("n" to "1", "d" to listOf(d("1", null), d("2", null))))))),
                mapOf("n" to "2", "b" to listOf(mapOf("n" to "1", "c" to listOf(mapOf("n" to "1", "d" to listOf(d("1", null))))))),
            ),
        )
        for (format in FORMATS) {
            val out = filled(format, data, build = levels(4))
            assertEquals(format, listOf("a1", "b1", "c1", "d1", "d2", "a2", "b1", "c1", "d1"), (1..9).map { out.text("A$it") })
            assertNull(format, out.text("A10"))
        }
    }

    @Test
    fun fifthNestedBlockFails() {
        for (format in FORMATS) {
            val editor = support.editor(format) { levels(5)(it, it.createSheet("Sheet1")) }
            val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { support.fill(editor, mapOf("a" to emptyList<Any>())) }
            assertTrue(format, failure.message.orEmpty().contains("5 deep"))
        }
    }

    private fun ordersWithNotes(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A3", "{{#orders}}Order {{id}}")
        set(sheet, "A4", "{{?note}}Note {{note}}")
        set(sheet, "B4", "{{/note}}")
        set(sheet, "A5", "{{#lines}}{{sku}}")
        set(sheet, "B5", "{{qty}}{{/lines}}")
        set(sheet, "A6", "Subtotal")
        set(sheet, "B6", "=SUM(B5:B5)")
        set(sheet, "C6", "{{/orders}}")
        set(sheet, "A7", "Total")
        set(sheet, "B7", "=SUMIF(A3:A6,\"Subtotal\",B3:B6)")
    }

    @Test
    fun rowConditionInsideNestedBlockKeepsTotalsRight() {
        val data = mapOf(
            "orders" to listOf(
                mapOf("id" to "1", "note" to "gift", "lines" to listOf(mapOf("sku" to "a", "qty" to 1.0), mapOf("sku" to "b", "qty" to 2.0))),
                mapOf("id" to "2", "lines" to listOf(mapOf("sku" to "c", "qty" to 5.0))),
            ),
        )
        for (format in FORMATS) {
            val out = filled(format, data, build = ::ordersWithNotes)
            assertEquals(format, listOf("Order 1", "Note gift", "a", "b", "Subtotal", "Order 2", "c", "Subtotal", "Total"), (3..11).map { out.text("A$it") })
            assertEquals(format, 3.0, out.number("B7"), 0.0)
            assertEquals(format, 5.0, out.number("B10"), 0.0)
            assertEquals(format, "=SUMIF(A3:A10,\"Subtotal\",B3:B10)", out.text("B11"))
            assertEquals(format, 8.0, out.number("B11"), 0.0)
        }
    }

    // Column blocks. zh-CN: 列块.

    private fun header(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Product")
        set(sheet, "B1", "{{>months}}{{.}}{{/months}}")
        set(sheet, "C1", "Total")
    }

    @Test
    fun columnBlockRepeatsItsColumnPerItem() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months), build = ::header)
            assertEquals(format, listOf("Product", "Jan", "Feb", "Mar", "Total"), listOf("A1", "B1", "C1", "D1", "E1").map { out.text(it) })
        }
    }

    @Test
    fun columnBlockCopiesWidthsAndStyles() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months)) { workbook, sheet ->
                header(workbook, sheet)
                sheet.setColumnWidth(1, 5000)
                val filledStyle = workbook.createCellStyle().apply {
                    fillForegroundColor = IndexedColors.YELLOW.index
                    fillPattern = FillPatternType.SOLID_FOREGROUND
                }
                cell(sheet, "B1")!!.cellStyle = filledStyle
            }
            for (column in 1..3) {
                assertEquals("$format $column", 5000, out.sheet.getColumnWidth(column))
                assertEquals("$format $column", FillPatternType.SOLID_FOREGROUND, out.sheet.getRow(0).getCell(column).cellStyle.fillPattern)
            }
            assertTrue(format, out.sheet.getColumnWidth(4) != 5000)
        }
    }

    @Test
    fun columnBlockCopiesItsMerges() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("quarters" to listOf("Q1", "Q2"))) { _, sheet ->
                set(sheet, "B1", "{{>quarters}}{{.}}")
                set(sheet, "C1", "{{/quarters}}")
                set(sheet, "B2", "Plan")
                set(sheet, "C2", "Actual")
                sheet.addMergedRegion(CellRangeAddress.valueOf("B1:C1"))
                set(sheet, "D1", "End")
            }
            assertEquals(format, setOf("B1:C1", "D1:E1"), out.sheet.mergedRegions.map { it.formatAsString() }.toSet())
            assertEquals(format, listOf("Q1", "Plan", "Actual", "Q2", "Plan", "Actual", "End"), listOf("B1", "B2", "C2", "D1", "D2", "E2", "F1").map { out.text(it) })
        }
    }

    @Test
    fun totalRightOfColumnBlockGrows() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("values" to listOf(1.0, 2.0, 3.0))) { _, sheet ->
                set(sheet, "B2", "{{>values}}{{.}}{{/values}}")
                set(sheet, "C2", "=SUM(B2:B2)")
            }
            assertEquals(format, "=SUM(B2:D2)", out.text("E2"))
            assertEquals(format, 6.0, out.number("E2"), 0.0)
        }
    }

    @Test
    fun relativeReferencesMoveWithEachColumnCopy() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("values" to listOf(1.0, 2.0, 3.0))) { _, sheet ->
                set(sheet, "B1", "{{>values}}{{.}}{{/values}}")
                set(sheet, "B2", "=B1*2")
            }
            assertEquals(format, listOf("=B1*2", "=C1*2", "=D1*2"), listOf("B2", "C2", "D2").map { out.text(it) })
            assertEquals(format, listOf(2.0, 4.0, 6.0), listOf("B2", "C2", "D2").map { out.number(it) })
        }
    }

    @Test
    fun absoluteAreaInsideColumnBlockGrows() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("values" to listOf(1.0, 2.0, 3.0))) { _, sheet ->
                set(sheet, "B1", "{{>values}}{{.}}{{/values}}")
                set(sheet, "B2", "=B1/SUM(\$B\$1:\$B\$1)")
            }
            assertEquals(format, "=D1/SUM(\$B\$1:\$D\$1)", out.text("D2"))
            assertEquals(format, 0.5, out.number("D2"), 1e-12)
        }
    }

    @Test
    fun shorterRowsOfAColumnBlockLeaveTheRestBlank() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months, "short" to listOf("x"))) { _, sheet ->
                set(sheet, "B1", "{{>months}}{{.}}{{/months}}")
                set(sheet, "B2", "{{>short}}{{.}}{{/short}}")
            }
            assertEquals(format, listOf("Jan", "Feb", "Mar"), listOf("B1", "C1", "D1").map { out.text(it) })
            assertEquals(format, listOf("x", null, null), listOf("B2", "C2", "D2").map { out.text(it) })
        }
    }

    @Test
    fun sameColumnsOnTwoRowsRepeatTogether() {
        for (format in FORMATS) {
            val people = listOf(mapOf("name" to "Ann", "age" to 30.0), mapOf("name" to "Bob", "age" to 40.0))
            val out = filled(format, mapOf("people" to people)) { _, sheet ->
                set(sheet, "B1", "{{>people}}{{name}}{{/people}}")
                set(sheet, "B2", "{{>people}}{{age}}{{/people}}")
                set(sheet, "D2", "=SUM(B2:B2)")
            }
            assertEquals(format, listOf("Ann", "Bob", 30.0, 40.0), listOf(out.text("B1"), out.text("C1"), out.number("B2"), out.number("C2")))
            assertEquals(format, "=SUM(B2:C2)", out.text("E2"))
            assertEquals(format, 70.0, out.number("E2"), 0.0)
        }
    }

    @Test
    fun sideBySideColumnBlocksExpandIndependently() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("a" to listOf("a1", "a2"), "b" to listOf("b1", "b2", "b3"))) { _, sheet ->
                set(sheet, "B1", "{{>a}}{{.}}{{/a}}")
                set(sheet, "C1", "|")
                set(sheet, "D1", "{{>b}}{{.}}{{/b}}")
                set(sheet, "E1", "End")
            }
            assertEquals(format, listOf("a1", "a2", "|", "b1", "b2", "b3", "End"), listOf("B1", "C1", "D1", "E1", "F1", "G1", "H1").map { out.text(it) })
        }
    }

    @Test
    fun emptyColumnBlockDeletesItsColumns() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to emptyList<Any>())) { workbook, sheet ->
                header(workbook, sheet)
                set(sheet, "B2", 5.0)
                set(sheet, "C2", "=SUM(B2:B2)")
            }
            assertEquals(format, listOf("Product", "Total"), listOf(out.text("A1"), out.text("B1")))
            assertEquals(format, 0.0, out.number("B2"), 0.0)
            assertFalse(format, "#REF" in (out.text("B2") as String))
            assertNull(format, out.text("C1"))
        }
    }

    @Test
    fun columnBlockCopiesCommentsAndLinks() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months)) { workbook, sheet ->
                header(workbook, sheet)
                set(sheet, "B2", "link")
                val helper = workbook.creationHelper
                val anchor = helper.createClientAnchor().apply {
                    setCol1(1)
                    row1 = 0
                    setCol2(3)
                    row2 = 3
                }
                val comment = sheet.createDrawingPatriarch().createCellComment(anchor)
                comment.string = helper.createRichTextString("month")
                cell(sheet, "B1")!!.cellComment = comment
                cell(sheet, "B2")!!.hyperlink = helper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com/" }
            }
            for (column in 1..3) {
                assertEquals("$format $column", "month", out.sheet.getCellComment(CellAddress(0, column))?.string?.string)
                assertEquals("$format $column", "https://example.com/", out.sheet.getRow(1).getCell(column).hyperlink?.address)
            }
            assertNull(format, out.sheet.getCellComment(CellAddress(0, 4)))
        }
    }

    @Test
    fun columnLoopVariablesCountTheColumns() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months)) { _, sheet ->
                set(sheet, "B1", "{{>months}}{{\$number}}{{/months}}")
                set(sheet, "B2", "{{>months}}{{\$index}}{{/months}}")
            }
            assertEquals(format, listOf(1.0, 2.0, 3.0), listOf("B1", "C1", "D1").map { out.number(it) })
            assertEquals(format, listOf(0.0, 1.0, 2.0), listOf("B2", "C2", "D2").map { out.number(it) })
        }
    }

    @Test
    fun missingColumnBlockIsEmptyForBlank() {
        for (format in FORMATS) {
            val out = filled(format, emptyMap(), build = ::header)
            assertEquals(format, listOf("Product", "Total"), listOf(out.text("A1"), out.text("B1")))
            assertTrue(format, out.warned(XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        }
    }

    @Test
    fun missingColumnBlockStaysVerbatimForKeep() {
        for (format in FORMATS) {
            val out = filled(format, emptyMap(), XlsxContract.MISSING_KEEP, build = ::header)
            assertEquals(format, listOf("Product", "{{>months}}{{.}}{{/months}}", "Total"), listOf("A1", "B1", "C1").map { out.text(it) })
            assertTrue(format, out.warned(XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        }
    }

    @Test
    fun missingColumnBlockFailsForError() {
        for (format in FORMATS) {
            val editor = support.editor(format) { header(it, it.createSheet("Sheet1")) }
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { support.fill(editor, emptyMap(), XlsxContract.MISSING_ERROR) }
        }
    }

    @Test
    fun xlsColumnBlockBeyondTheSheetFailsWithLimitExceeded() {
        val editor = support.editor(XlsxContract.FORMAT_XLS) { header(it, it.createSheet("Sheet1")) }
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { support.fill(editor, mapOf("months" to List(300) { "m$it" })) }
        assertTrue(failure.message.orEmpty().contains("column block"))
    }

    // Column conditions. zh-CN: 列条件.

    private fun extra(sheet: Sheet, tag: String) {
        set(sheet, "A1", "Name")
        set(sheet, "B1", "{{$tag}}Extra{{/${tag.drop(2)}}}")
        set(sheet, "C1", "End")
        set(sheet, "B2", "x")
    }

    @Test
    fun columnConditionKeepsOrDeletesItsColumn() {
        for (format in FORMATS) {
            val shown = filled(format, mapOf("show" to true)) { _, sheet -> extra(sheet, "?>show") }
            assertEquals(format, listOf("Name", "Extra", "End", "x"), listOf("A1", "B1", "C1", "B2").map { shown.text(it) })
            val hidden = filled(format, mapOf("show" to false)) { _, sheet -> extra(sheet, "?>show") }
            assertEquals(format, listOf("Name", "End", null), listOf("A1", "B1", "B2").map { hidden.text(it) })
        }
    }

    @Test
    fun invertedColumnConditionKeepsItsColumnWhenFalse() {
        for (format in FORMATS) {
            val shown = filled(format, mapOf("hide" to false)) { _, sheet -> extra(sheet, "^>hide") }
            assertEquals(format, listOf("Extra", "End"), listOf("B1", "C1").map { shown.text(it) })
            val hidden = filled(format, mapOf("hide" to true)) { _, sheet -> extra(sheet, "^>hide") }
            assertEquals(format, "End", hidden.text("B1"))
        }
    }

    private fun badges(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Name")
        set(sheet, "B1", "Badge")
        set(sheet, "C1", "End")
        set(sheet, "A2", "{{#people}}{{name}}")
        set(sheet, "B2", "{{?>vip}}VIP{{/vip}}{{/people}}")
    }

    @Test
    fun columnConditionInsideRowBlockClearsTheFalseRows() {
        val people = listOf(mapOf("name" to "Ann", "vip" to true), mapOf("name" to "Bob", "vip" to false))
        for (format in FORMATS) {
            val out = filled(format, mapOf("people" to people), build = ::badges)
            assertEquals(format, listOf("Name", "Badge", "End"), listOf("A1", "B1", "C1").map { out.text(it) })
            assertEquals(format, listOf("Ann", "VIP", "Bob", null), listOf("A2", "B2", "A3", "B3").map { out.text(it) })
        }
    }

    @Test
    fun columnConditionFalseOnEveryRowDeletesTheColumn() {
        val people = listOf(mapOf("name" to "Ann", "vip" to false), mapOf("name" to "Bob"))
        for (format in FORMATS) {
            val out = filled(format, mapOf("people" to people), build = ::badges)
            assertEquals(format, listOf("Name", "End"), listOf("A1", "B1").map { out.text(it) })
            assertEquals(format, listOf("Ann", null, "Bob", null), listOf("A2", "B2", "A3", "B3").map { out.text(it) })
        }
    }

    // References following column blocks. zh-CN: 随列块调整的引用.

    @Test
    fun conditionalFormatGrowsOverTheColumnCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months)) { workbook, sheet ->
                header(workbook, sheet)
                val formatting = sheet.sheetConditionalFormatting
                val rule = formatting.createConditionalFormattingRule(ComparisonOperator.EQUAL, "\"Feb\"")
                rule.createFontFormatting().fontColorIndex = IndexedColors.RED.index
                formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B1")), rule)
            }
            val formatting = out.sheet.sheetConditionalFormatting
            assertEquals(format, listOf("B1:D1"), formatting.getConditionalFormattingAt(0).formattingRanges.map { it.formatAsString() })
        }
    }

    @Test
    fun validationGrowsOverTheColumnCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("months" to months)) { workbook, sheet ->
                header(workbook, sheet)
                val helper = sheet.dataValidationHelper
                sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("1", "2")), CellRangeAddressList(1, 1, 1, 1)))
            }
            val regions = out.sheet.dataValidations.flatMap { v -> v.regions.cellRangeAddresses.map { it.formatAsString() } }
            assertEquals(format, listOf("B2:D2"), regions)
        }
    }

    @Test
    fun namedRangeGrowsOverTheColumnCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("values" to listOf(1.0, 2.0, 3.0))) { workbook, sheet ->
                set(sheet, "B1", "{{>values}}{{.}}{{/values}}")
                workbook.createName().apply {
                    nameName = "Values"
                    refersToFormula = "Sheet1!\$B\$1:\$B\$1"
                }
                set(sheet, "A3", "=SUM(Values)")
            }
            assertEquals(format, "Sheet1!\$B\$1:\$D\$1", out.workbook.getName("Values").refersToFormula)
            assertEquals(format, 6.0, out.number("A3"), 0.0)
        }
    }

    private fun chartFormulas(sheet: Sheet): List<String> {
        val chart = (sheet as XSSFSheet).drawingPatriarch!!.charts.single()
        val formulas = ArrayList<String>()
        chart.ctChartSpace.newCursor().use { cursor ->
            while (cursor.toNextToken() != XmlCursor.TokenType.NONE) {
                if (cursor.isStart && cursor.name.localPart == "f") formulas += cursor.textValue
            }
        }
        return formulas
    }

    private fun chart(sheet: Sheet, categories: String, values: String) {
        val drawing = (sheet as XSSFSheet).createDrawingPatriarch()
        val chart = drawing.createChart(drawing.createAnchor(0, 0, 0, 0, 1, 5, 8, 20))
        val data = chart.createData(ChartTypes.BAR, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT))
        data.addSeries(
            XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress.valueOf(categories)),
            XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress.valueOf(values)),
        )
        chart.plot(data)
    }

    @Test
    fun chartSeriesGrowsOverTheColumnCopies() {
        val people = listOf(mapOf("name" to "Ann", "age" to 30.0), mapOf("name" to "Bob", "age" to 40.0), mapOf("name" to "Cy", "age" to 50.0))
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("people" to people)) { _, sheet ->
            set(sheet, "B1", "{{>people}}{{name}}{{/people}}")
            set(sheet, "B2", "{{>people}}{{age}}{{/people}}")
            chart(sheet, "B1", "B2")
        }
        assertEquals(listOf("Sheet1!\$B\$1:\$D\$1", "Sheet1!\$B\$2:\$D\$2"), chartFormulas(out.sheet))
    }

    // Row blocks crossed with column blocks. zh-CN: 行块与列块交叉.

    private fun crossTab(workbook: Workbook, sheet: Sheet) {
        header(workbook, sheet)
        set(sheet, "A2", "{{#products}}{{name}}")
        set(sheet, "B2", "{{>sales}}{{.}}{{/sales}}{{/products}}")
        set(sheet, "C2", "=SUM(B2:B2)")
        set(sheet, "A3", "Total")
        set(sheet, "B3", "=SUM(B2:B2)")
        set(sheet, "C3", "=SUM(C2:C2)")
    }

    private val crossData = mapOf(
        "months" to months,
        "products" to listOf(mapOf("name" to "A", "sales" to listOf(1.0, 2.0, 3.0)), mapOf("name" to "B", "sales" to listOf(4.0, 5.0, 6.0))),
    )

    @Test
    fun crossTabMultipliesRowsAndColumns() {
        for (format in FORMATS) {
            val out = filled(format, crossData, build = ::crossTab)
            assertEquals(format, listOf("Product", "Jan", "Feb", "Mar", "Total"), listOf("A1", "B1", "C1", "D1", "E1").map { out.text(it) })
            assertEquals(format, listOf("A", 1.0, 2.0, 3.0), listOf(out.text("A2"), out.number("B2"), out.number("C2"), out.number("D2")))
            assertEquals(format, listOf("B", 4.0, 5.0, 6.0), listOf(out.text("A3"), out.number("B3"), out.number("C3"), out.number("D3")))
            assertEquals(format, listOf(6.0, 15.0), listOf(out.number("E2"), out.number("E3")))
        }
    }

    @Test
    fun crossTabTotalsCoverBothDirections() {
        for (format in FORMATS) {
            val out = filled(format, crossData, build = ::crossTab)
            assertEquals(format, listOf("=SUM(B2:B3)", "=SUM(C2:C3)", "=SUM(D2:D3)"), listOf("B4", "C4", "D4").map { out.text(it) })
            assertEquals(format, listOf(5.0, 7.0, 9.0), listOf("B4", "C4", "D4").map { out.number(it) })
            assertEquals(format, listOf("=SUM(B2:D2)", "=SUM(B3:D3)", "=SUM(E2:E3)"), listOf("E2", "E3", "E4").map { out.text(it) })
            assertEquals(format, 21.0, out.number("E4"), 0.0)
        }
    }

    @Test
    fun crossTabRowWithFewerItemsLeavesBlanks() {
        val data = mapOf(
            "months" to months,
            "products" to listOf(mapOf("name" to "A", "sales" to listOf(1.0, 2.0, 3.0)), mapOf("name" to "B", "sales" to listOf(4.0))),
        )
        for (format in FORMATS) {
            val out = filled(format, data, build = ::crossTab)
            assertEquals(format, listOf(4.0, null, null), listOf(out.number("B3"), out.text("C3"), out.text("D3")))
            assertEquals(format, 4.0, out.number("E3"), 0.0)
            assertEquals(format, 10.0, out.number("E4"), 0.0)
        }
    }

    // A sheet per item. zh-CN: 每项一个 sheet.

    private val people = listOf(
        mapOf("name" to "Ann", "score" to 3.0),
        mapOf("name" to "Bob", "score" to 5.0),
        mapOf("name" to "Cy", "score" to 8.0),
    )

    private fun perPerson(workbook: Workbook) {
        val sheet = workbook.createSheet("{{#people}}{{name}}")
        set(sheet, "A1", "{{name}}")
        set(sheet, "B1", "{{score}}")
        set(sheet, "C1", "{{\$number}}")
        set(sheet, "B2", "=B1*2")
        set(workbook.createSheet("Summary"), "A1", "Summary")
    }

    @Test
    fun sheetPerItemMakesOneSheetEachInOrder() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to people), build = ::perPerson)
            assertEquals(format, listOf("Ann", "Bob", "Cy", "Summary"), out.names)
            assertEquals(format, listOf("Ann", "Bob", "Cy"), listOf("Ann", "Bob", "Cy").map { out.text(it, "A1") })
            assertEquals(format, listOf(1.0, 2.0, 3.0), listOf("Ann", "Bob", "Cy").map { out.number(it, "C1") })
        }
    }

    @Test
    fun sheetPerItemFormulasStayOnTheirOwnSheet() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to people), build = ::perPerson)
            assertEquals(format, listOf("=B1*2", "=B1*2"), listOf(out.text("Ann", "B2"), out.text("Cy", "B2")))
            assertEquals(format, listOf(6.0, 10.0, 16.0), listOf("Ann", "Bob", "Cy").map { out.number(it, "B2") })
        }
    }

    @Test
    fun sheetPerItemNumbersRepeatedNames() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to listOf(mapOf("name" to "Ann"), mapOf("name" to "Ann"), mapOf("name" to "ann"))), build = ::perPerson)
            assertEquals(format, listOf("Ann", "Ann (2)", "ann (3)", "Summary"), out.names)
        }
    }

    @Test
    fun sheetPerItemReplacesInvalidCharactersAndCutsLongNames() {
        for (format in FORMATS) {
            val long = "x".repeat(40)
            val out = book(format, mapOf("people" to listOf(mapOf("name" to "A/B?"), mapOf("name" to long), mapOf("name" to ""))), build = ::perPerson)
            assertEquals(format, listOf("A_B_", "x".repeat(31), "Sheet", "Summary"), out.names)
        }
    }

    @Test
    fun sheetPerItemObjectIsOneSheet() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to mapOf("name" to "Solo", "score" to 1.0)), build = ::perPerson)
            assertEquals(format, listOf("Solo", "Summary"), out.names)
            assertEquals(format, 2.0, out.number("Solo", "B2"), 0.0)
        }
    }

    @Test
    fun sheetPerItemWithoutItemsIsRemoved() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to emptyList<Any>()), build = ::perPerson)
            assertEquals(format, listOf("Summary"), out.names)
        }
    }

    @Test
    fun sheetPerItemStaysVerbatimForKeep() {
        for (format in FORMATS) {
            val out = book(format, emptyMap(), XlsxContract.MISSING_KEEP, build = ::perPerson)
            assertEquals(format, listOf("{{#people}}{{name}}", "Summary"), out.names)
            assertEquals(format, "{{name}}", out.text("{{#people}}{{name}}", "A1"))
            assertTrue(format, out.warned(XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        }
    }

    @Test
    fun removingTheOnlySheetFails() {
        for (format in FORMATS) {
            val editor = support.editor(format) { set(it.createSheet("{{#people}}{{name}}"), "A1", "{{name}}") }
            val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { support.fill(editor, mapOf("people" to emptyList<Any>())) }
            assertTrue(format, failure.message.orEmpty().contains("{{#people}}"))
        }
    }

    @Test
    fun payslipPerPersonExpandsItsOwnRows() {
        val staff = listOf(
            mapOf("name" to "Ann", "items" to listOf(mapOf("label" to "Base", "amount" to 100.0), mapOf("label" to "Bonus", "amount" to 20.0))),
            mapOf("name" to "Bob", "items" to listOf(mapOf("label" to "Base", "amount" to 90.0), mapOf("label" to "Bonus", "amount" to 10.0), mapOf("label" to "Extra", "amount" to 5.0))),
        )
        for (format in FORMATS) {
            val out = book(format, mapOf("staff" to staff)) { workbook ->
                val sheet = workbook.createSheet("{{#staff}}{{name}}")
                set(sheet, "A1", "{{name}}")
                set(sheet, "A3", "{{#items}}{{label}}")
                set(sheet, "B3", "{{amount}}{{/items}}")
                set(sheet, "A4", "Total")
                set(sheet, "B4", "=SUM(B3:B3)")
            }
            assertEquals(format, listOf("Ann", "Bob"), out.names)
            assertEquals(format, "=SUM(B3:B4)", out.text("Ann", "B5"))
            assertEquals(format, 120.0, out.number("Ann", "B5"), 0.0)
            assertEquals(format, "=SUM(B3:B5)", out.text("Bob", "B6"))
            assertEquals(format, 105.0, out.number("Bob", "B6"), 0.0)
            assertEquals(format, "Extra", out.text("Bob", "A5"))
        }
    }

    @Test
    fun otherSheetsFollowTheRenamedFirstSheet() {
        for (format in FORMATS) {
            val out = book(format, mapOf("people" to people)) { workbook ->
                perPerson(workbook)
                set(workbook.getSheet("Summary"), "B1", "='{{#people}}{{name}}'!B1")
            }
            assertEquals(format, "=Ann!B1", out.text("Summary", "B1"))
            assertEquals(format, 3.0, out.number("Summary", "B1"), 0.0)
        }
    }

    @Test
    fun sheetPerItemCopiesItsChart() {
        val out = book(XlsxContract.FORMAT_XLSX, mapOf("people" to people)) { workbook ->
            perPerson(workbook)
            chart(workbook.getSheetAt(0), "A1", "B1")
        }
        assertEquals(listOf("Ann!\$A\$1", "Ann!\$B\$1"), chartFormulas(out.workbook.getSheet("Ann")))
        assertEquals(listOf("Bob!\$A\$1", "Bob!\$B\$1"), chartFormulas(out.workbook.getSheet("Bob")))
        assertNotNull(out.workbook.getSheet("Cy"))
    }

    @Test
    fun sheetPerItemWithCrossTabInside() {
        val regions = listOf(
            mapOf("name" to "North", "months" to listOf("Jan", "Feb"), "products" to listOf(mapOf("name" to "A", "sales" to listOf(1.0, 2.0)))),
            mapOf("name" to "South", "months" to months, "products" to listOf(mapOf("name" to "A", "sales" to listOf(3.0, 4.0, 5.0)), mapOf("name" to "B", "sales" to listOf(6.0, 7.0, 8.0)))),
        )
        for (format in FORMATS) {
            val out = book(format, mapOf("regions" to regions)) { workbook -> crossTab(workbook, workbook.createSheet("{{#regions}}{{name}}")) }
            assertEquals(format, listOf("North", "South"), out.names)
            assertEquals(format, "Total", out.text("North", "D1"))
            assertEquals(format, 3.0, out.number("North", "D3"), 0.0)
            assertEquals(format, "Total", out.text("South", "E1"))
            assertEquals(format, 33.0, out.number("South", "E4"), 0.0)
        }
    }

}
