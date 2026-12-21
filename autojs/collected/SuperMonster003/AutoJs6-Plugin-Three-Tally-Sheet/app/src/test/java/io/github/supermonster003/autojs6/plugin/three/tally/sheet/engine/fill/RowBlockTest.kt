package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.FORMATS
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.cell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.set
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.value
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.AreaReference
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
 * Row blocks and the references that follow them (roadmap P9.2): copies with values, styles, heights, merges, comments
 * and links; totals over the block, absolute areas inside it and relative references per copy; empty blocks; nested
 * blocks; row conditions; conditional formats, validations, names, tables, the auto filter and chart series.
 * zh-CN: 行块及随之调整的引用 (路线图 P9.2): 带值, 样式, 行高, 合并, 批注与链接的副本; 块的合计, 块内绝对区域与各副本的相对引用; 空块; 嵌套块;
 * 行条件; 条件格式, 有效性, 名称, 表格, 自动筛选与图表系列.
 */
class RowBlockTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val support by lazy { FillTestSupport(temp) }

    private class Filled(val report: FillReport, val workbook: Workbook) {
        val sheet: Sheet get() = workbook.getSheetAt(0)
        fun text(ref: String): Any? = value(sheet, ref)
        fun number(ref: String): Double = cell(sheet, ref)!!.numericCellValue
    }

    /** Builds a template on Sheet1, fills it, saves it with the formulas evaluated and opens it again. zh-CN: 构建, 填充, 保存 (并计算) 后重新打开. */
    private fun filled(format: String, data: Map<String, Any?>, missing: String = XlsxContract.MISSING_BLANK, build: (Workbook, Sheet) -> Unit): Filled {
        val editor = support.editor(format) { workbook -> build(workbook, workbook.createSheet("Sheet1")) }
        val report = support.fill(editor, data, missing)
        return Filled(report, support.saved(editor))
    }

    private fun invoice(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Invoice {{no}}")
        set(sheet, "A3", "Item")
        set(sheet, "B3", "Qty")
        set(sheet, "C3", "Price")
        set(sheet, "D3", "Amount")
        set(sheet, "A4", "{{#items}}{{name}}")
        set(sheet, "B4", "{{qty}}")
        set(sheet, "C4", "{{price}}{{/items}}")
        set(sheet, "D4", "=B4*C4")
        set(sheet, "C5", "Total")
        set(sheet, "D5", "=SUM(D4:D4)")
        set(sheet, "C6", "Tax")
        set(sheet, "D6", "=D5*0.1")
    }

    private fun item(name: String, qty: Double, price: Double) = mapOf("name" to name, "qty" to qty, "price" to price)

    private val items = listOf(item("Pen", 2.0, 1.5), item("Book", 1.0, 12.0), item("Bag", 3.0, 4.0))

    private fun warned(filled: Filled, code: String) = filled.report.all().any { it.startsWith(code) }

    // Invoice. zh-CN: 发票.

    @Test
    fun invoiceCopiesTheRowPerItem() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("no" to "A-7", "items" to items), build = ::invoice)
            assertEquals(format, "Invoice A-7", out.text("A1"))
            assertEquals(format, listOf("Pen", "Book", "Bag"), listOf(out.text("A4"), out.text("A5"), out.text("A6")))
            assertEquals(format, 3.0, out.number("B6"), 0.0)
            assertEquals(format, 4.0, out.number("C6"), 0.0)
            assertEquals(format, "Total", out.text("C7"))
            assertEquals(format, "Tax", out.text("C8"))
        }
    }

    @Test
    fun relativeReferencesMoveWithEachCopy() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items), build = ::invoice)
            assertEquals(format, "=B4*C4", out.text("D4"))
            assertEquals(format, "=B5*C5", out.text("D5"))
            assertEquals(format, "=B6*C6", out.text("D6"))
            assertEquals(format, listOf(3.0, 12.0, 12.0), listOf(out.number("D4"), out.number("D5"), out.number("D6")))
        }
    }

    @Test
    fun totalOverTheBlockGrowsOverTheCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items), build = ::invoice)
            assertEquals(format, "=SUM(D4:D6)", out.text("D7"))
            assertEquals(format, 27.0, out.number("D7"), 1e-9)
            assertEquals(format, "=D7*0.1", out.text("D8"))
            assertEquals(format, 2.7, out.number("D8"), 1e-9)
        }
    }

    @Test
    fun oneItemCopiesNothing() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items.take(1)), build = ::invoice)
            assertEquals(format, "Pen", out.text("A4"))
            assertEquals(format, "=SUM(D4:D4)", out.text("D5"))
            assertEquals(format, 3.0, out.number("D5"), 1e-9)
        }
    }

    @Test
    fun absoluteAreaInsideTheBlockGrows() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                set(sheet, "E4", "=D4/SUM(\$D\$4:\$D\$4)")
            }
            assertEquals(format, "=D6/SUM(\$D\$4:\$D\$6)", out.text("E6"))
            assertEquals(format, 12.0 / 27.0, out.number("E5"), 1e-9)
        }
    }

    @Test
    fun runningTotalKeepsItsAbsoluteStart() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                set(sheet, "E4", "=SUM(\$D\$4:D4)")
            }
            assertEquals(format, "=SUM(\$D\$4:D6)", out.text("E6"))
            assertEquals(format, listOf(3.0, 15.0, 27.0), listOf(out.number("E4"), out.number("E5"), out.number("E6")))
        }
    }

    @Test
    fun referenceToARowBelowMovesDown() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                set(sheet, "A10", "Rate")
                set(sheet, "B10", 2.0)
                set(sheet, "E4", "=D4*\$B\$10")
            }
            assertEquals(format, "Rate", out.text("A12"))
            assertEquals(format, "=D6*\$B\$12", out.text("E6"))
            assertEquals(format, 24.0, out.number("E6"), 1e-9)
        }
    }

    @Test
    fun valuesOfTheRootStayVisibleInsideTheBlock() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("currency" to "EUR", "items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                set(sheet, "E4", "{{currency}}")
            }
            assertEquals(format, listOf("EUR", "EUR", "EUR"), listOf(out.text("E4"), out.text("E5"), out.text("E6")))
        }
    }

    @Test
    fun formulaOnAnotherSheetGrows() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                set(workbook.createSheet("Summary"), "A1", "=SUM(Sheet1!D4:D4)")
            }
            assertEquals(format, "=SUM(Sheet1!D4:D6)", value(out.workbook.getSheet("Summary"), "A1"))
            assertEquals(format, 27.0, cell(out.workbook.getSheet("Summary"), "A1")!!.numericCellValue, 1e-9)
        }
    }

    // Empty blocks. zh-CN: 空块.

    @Test
    fun emptyArrayDeletesTheBlockRows() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to emptyList<Any>()), build = ::invoice)
            assertEquals(format, "Total", out.text("C4"))
            assertEquals(format, "Tax", out.text("C5"))
            assertNull(format, out.sheet.getRow(5))
        }
    }

    @Test
    fun totalOverAnEmptyBlockReadsZero() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to emptyList<Any>()), build = ::invoice)
            val total = out.text("D4") as String
            assertFalse(format, "#REF" in total)
            assertTrue(format, total.startsWith("=SUM(D"))
            assertEquals(format, 0.0, out.number("D4"), 0.0)
            assertEquals(format, "=D4*0.1", out.text("D5"))
            assertEquals(format, 0.0, out.number("D5"), 0.0)
        }
    }

    @Test
    fun referenceFromAnotherSheetToAnEmptyBlockReadsZero() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to emptyList<Any>())) { workbook, sheet ->
                invoice(workbook, sheet)
                set(workbook.createSheet("Summary"), "A1", "=Sheet1!D4+1")
            }
            val formula = value(out.workbook.getSheet("Summary"), "A1") as String
            assertFalse(format, "#REF" in formula)
            assertEquals(format, 1.0, cell(out.workbook.getSheet("Summary"), "A1")!!.numericCellValue, 0.0)
        }
    }

    @Test
    fun missingBlockIsEmptyAndWarnsForBlank() {
        for (format in FORMATS) {
            val out = filled(format, emptyMap(), build = ::invoice)
            assertEquals(format, "Total", out.text("C4"))
            assertTrue(format, warned(out, XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        }
    }

    @Test
    fun missingBlockStaysVerbatimForKeep() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("no" to 1.0), XlsxContract.MISSING_KEEP, ::invoice)
            assertEquals(format, "{{#items}}{{name}}", out.text("A4"))
            assertEquals(format, "{{price}}{{/items}}", out.text("C4"))
            assertEquals(format, "Total", out.text("C5"))
            assertTrue(format, warned(out, XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        }
    }

    @Test
    fun missingBlockFailsForError() {
        for (format in FORMATS) {
            val editor = support.editor(format) { invoice(it, it.createSheet("Sheet1")) }
            val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { support.fill(editor, mapOf("no" to 1.0), XlsxContract.MISSING_ERROR) }
            assertTrue(format, "items" in failure.message.orEmpty())
            assertTrue(format, "A4" in failure.message.orEmpty())
        }
    }

    @Test
    fun falseValueDeletesAndTrueValueKeepsABlock() {
        for (format in FORMATS) {
            val build = { _: Workbook, sheet: Sheet ->
                set(sheet, "A1", "{{#paid}}Paid{{/paid}}")
                set(sheet, "A2", "End")
            }
            val paid = filled(format, mapOf("paid" to true), build = build)
            assertEquals(format, "Paid", paid.text("A1"))
            assertEquals(format, "End", paid.text("A2"))
            val unpaid = filled(format, mapOf("paid" to false), build = build)
            assertEquals(format, "End", unpaid.text("A1"))
        }
    }

    @Test
    fun objectValueIsOneItemWithItsScope() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("city" to mapOf("name" to "Paris"))) { _, sheet -> set(sheet, "A1", "{{#city}}{{name}}{{/city}}") }
            assertEquals(format, "Paris", out.text("A1"))
        }
    }

    // Multi-row blocks. zh-CN: 多行块.

    @Test
    fun multiRowBlockCopiesItsMerges() {
        for (format in FORMATS) {
            val people = listOf(
                mapOf("name" to "Ann", "phone" to "1", "mail" to "a@x"),
                mapOf("name" to "Bob", "phone" to "2", "mail" to "b@x"),
                mapOf("name" to "Cy", "phone" to "3", "mail" to "c@x"),
            )
            val out = filled(format, mapOf("people" to people)) { _, sheet ->
                set(sheet, "A1", "Name")
                set(sheet, "A2", "{{#people}}{{name}}")
                set(sheet, "B2", "{{phone}}")
                set(sheet, "B3", "{{mail}}{{/people}}")
                sheet.addMergedRegion(CellRangeAddress.valueOf("A2:A3"))
                set(sheet, "A4", "End")
            }
            assertEquals(format, listOf("Ann", "Bob", "Cy"), listOf(out.text("A2"), out.text("A4"), out.text("A6")))
            assertEquals(format, listOf("a@x", "b@x", "c@x"), listOf(out.text("B3"), out.text("B5"), out.text("B7")))
            assertEquals(format, "End", out.text("A8"))
            val merges = out.sheet.mergedRegions.map { it.formatAsString() }.toSet()
            assertEquals(format, setOf("A2:A3", "A4:A5", "A6:A7"), merges)
        }
    }

    @Test
    fun copiesKeepStylesAndHeights() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                val bold = workbook.createCellStyle().apply { setFont(workbook.createFont().apply { bold = true }) }
                cell(sheet, "A4")!!.cellStyle = bold
                sheet.getRow(3).heightInPoints = 30f
            }
            val style = out.sheet.getRow(3).getCell(0).cellStyle.index
            assertEquals(format, style, out.sheet.getRow(5).getCell(0).cellStyle.index)
            assertEquals(format, 30f, out.sheet.getRow(5).heightInPoints, 0.01f)
            assertTrue(format, out.workbook.getFontAt(out.sheet.getRow(5).getCell(0).cellStyle.fontIndex).bold)
        }
    }

    @Test
    fun copiesKeepCommentsAndLinks() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                val helper = workbook.creationHelper
                val anchor = helper.createClientAnchor().apply {
                    setCol1(1)
                    row1 = 3
                    setCol2(3)
                    row2 = 6
                }
                val comment = sheet.createDrawingPatriarch().createCellComment(anchor)
                comment.string = helper.createRichTextString("check")
                cell(sheet, "B4")!!.cellComment = comment
                cell(sheet, "A4")!!.hyperlink = helper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com/" }
            }
            for (row in 3..5) {
                assertEquals("$format $row", "check", out.sheet.getCellComment(CellAddress(row, 1))?.string?.string)
                assertEquals("$format $row", "https://example.com/", out.sheet.getRow(row).getCell(0).hyperlink?.address)
            }
            assertNull(format, out.sheet.getCellComment(CellAddress(6, 1)))
        }
    }

    // Nested blocks and conditions. zh-CN: 嵌套块与条件.

    private fun orders(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A3", "{{#orders}}Order {{id}}")
        set(sheet, "A4", "{{#lines}}{{sku}}")
        set(sheet, "B4", "{{qty}}{{/lines}}")
        set(sheet, "A5", "Subtotal")
        set(sheet, "B5", "=SUM(B4:B4)")
        set(sheet, "C5", "{{/orders}}")
        set(sheet, "A6", "Total")
        set(sheet, "B6", "=SUMIF(A3:A5,\"Subtotal\",B3:B5)")
    }

    private val ordersData = mapOf(
        "orders" to listOf(
            mapOf("id" to "1", "lines" to listOf(mapOf("sku" to "a", "qty" to 1.0), mapOf("sku" to "b", "qty" to 2.0))),
            mapOf("id" to "2", "lines" to listOf(mapOf("sku" to "c", "qty" to 5.0))),
            mapOf("id" to "3", "lines" to emptyList<Any>()),
        ),
    )

    @Test
    fun nestedBlocksExpandPerOuterItem() {
        for (format in FORMATS) {
            val out = filled(format, ordersData, build = ::orders)
            val column = (3..12).map { out.text("A$it") }
            assertEquals(format, listOf("Order 1", "a", "b", "Subtotal", "Order 2", "c", "Subtotal", "Order 3", "Subtotal", "Total"), column)
        }
    }

    @Test
    fun nestedSubtotalsCoverTheirOwnLines() {
        for (format in FORMATS) {
            val out = filled(format, ordersData, build = ::orders)
            assertEquals(format, "=SUM(B4:B5)", out.text("B6"))
            assertEquals(format, 3.0, out.number("B6"), 0.0)
            assertEquals(format, "=SUM(B8:B8)", out.text("B9"))
            assertEquals(format, 5.0, out.number("B9"), 0.0)
            assertEquals(format, 0.0, out.number("B11"), 0.0)
            assertFalse(format, "#REF" in (out.text("B11") as String))
        }
    }

    @Test
    fun totalOverTheOuterBlockGrowsOverEveryOrder() {
        for (format in FORMATS) {
            val out = filled(format, ordersData, build = ::orders)
            assertEquals(format, "=SUMIF(A3:A11,\"Subtotal\",B3:B11)", out.text("B12"))
            assertEquals(format, 8.0, out.number("B12"), 0.0)
        }
    }

    @Test
    fun rowConditionKeepsOrDeletesItsRows() {
        for (format in FORMATS) {
            val build = { _: Workbook, sheet: Sheet ->
                set(sheet, "A1", "Head")
                set(sheet, "A2", "{{?vip}}VIP")
                set(sheet, "A3", "Discount{{/vip}}")
                set(sheet, "A4", "{{^vip}}Regular")
                set(sheet, "B4", "{{/vip}}")
                set(sheet, "A5", "End")
            }
            val vip = filled(format, mapOf("vip" to true), build = build)
            assertEquals(format, listOf("Head", "VIP", "Discount", "End"), (1..4).map { vip.text("A$it") })
            val regular = filled(format, mapOf("vip" to false), build = build)
            assertEquals(format, listOf("Head", "Regular", "End"), (1..3).map { regular.text("A$it") })
        }
    }

    @Test
    fun conditionInsideABlockUsesTheItem() {
        for (format in FORMATS) {
            val data = mapOf("items" to listOf(mapOf("name" to "a", "note" to "n1"), mapOf("name" to "b"), mapOf("name" to "c", "note" to "n3")))
            val out = filled(format, data) { _, sheet ->
                set(sheet, "A1", "{{#items}}{{name}}")
                set(sheet, "A2", "{{?note}}Note: {{note}}")
                set(sheet, "B2", "{{/note}}")
                set(sheet, "A3", "-{{/items}}")
                set(sheet, "A4", "End")
            }
            assertEquals(format, listOf("a", "Note: n1", "-", "b", "-", "c", "Note: n3", "-", "End"), (1..9).map { out.text("A$it") })
        }
    }

    @Test
    fun siblingBlocksExpandIndependently() {
        for (format in FORMATS) {
            val data = mapOf("a" to listOf(mapOf("v" to 1.0), mapOf("v" to 2.0)), "b" to listOf(mapOf("v" to 10.0), mapOf("v" to 20.0), mapOf("v" to 30.0)))
            val out = filled(format, data) { _, sheet ->
                set(sheet, "A1", "{{#a}}{{v}}{{/a}}")
                set(sheet, "A2", "=SUM(A1:A1)")
                set(sheet, "A3", "{{#b}}{{v}}{{/b}}")
                set(sheet, "A4", "=SUM(A3:A3)")
            }
            assertEquals(format, "=SUM(A1:A2)", out.text("A3"))
            assertEquals(format, 3.0, out.number("A3"), 0.0)
            assertEquals(format, "=SUM(A4:A6)", out.text("A7"))
            assertEquals(format, 60.0, out.number("A7"), 0.0)
        }
    }

    // Ranges that grow. zh-CN: 随之扩展的范围.

    @Test
    fun conditionalFormatGrowsOverTheCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                val formatting = sheet.sheetConditionalFormatting
                val rule = formatting.createConditionalFormattingRule(ComparisonOperator.GT, "10")
                rule.createFontFormatting().fontColorIndex = IndexedColors.RED.index
                formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("D4")), rule)
            }
            val formatting = out.sheet.sheetConditionalFormatting
            assertEquals(format, 1, formatting.numConditionalFormattings)
            assertEquals(format, listOf("D4:D6"), formatting.getConditionalFormattingAt(0).formattingRanges.map { it.formatAsString() })
        }
    }

    @Test
    fun validationGrowsOverTheCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                val helper = sheet.dataValidationHelper
                sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("1", "2", "3")), CellRangeAddressList(3, 3, 1, 1)))
            }
            val regions = out.sheet.dataValidations.flatMap { v -> v.regions.cellRangeAddresses.map { it.formatAsString() } }
            assertEquals(format, listOf("B4:B6"), regions)
        }
    }

    @Test
    fun validationBelowTheBlockMovesDown() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                val helper = sheet.dataValidationHelper
                sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("x", "y")), CellRangeAddressList(9, 9, 0, 0)))
            }
            val regions = out.sheet.dataValidations.flatMap { v -> v.regions.cellRangeAddresses.map { it.formatAsString() } }
            assertEquals(format, listOf("A12"), regions)
        }
    }

    @Test
    fun validationOnAnEmptyBlockGoesAway() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to emptyList<Any>())) { workbook, sheet ->
                invoice(workbook, sheet)
                val helper = sheet.dataValidationHelper
                sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("1", "2")), CellRangeAddressList(3, 3, 1, 1)))
            }
            val regions = out.sheet.dataValidations.flatMap { v -> v.regions.cellRangeAddresses.map { it.formatAsString() } }
            assertFalse(format, regions.any { it == "B4" || it == "B3" })
        }
    }

    @Test
    fun namedRangeGrowsOverTheCopies() {
        for (format in FORMATS) {
            val out = filled(format, mapOf("items" to items)) { workbook, sheet ->
                invoice(workbook, sheet)
                workbook.createName().apply {
                    nameName = "Amounts"
                    refersToFormula = "Sheet1!\$D\$4:\$D\$4"
                }
                set(sheet, "F1", "=SUM(Amounts)")
            }
            assertEquals(format, "Sheet1!\$D\$4:\$D\$6", out.workbook.getName("Amounts").refersToFormula)
            assertEquals(format, 27.0, out.number("F1"), 1e-9)
        }
    }

    @Test
    fun tableTakesTheCopiesAsDataRows() {
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("items" to items)) { workbook, sheet ->
            invoice(workbook, sheet)
            (sheet as XSSFSheet).createTable(AreaReference("A3:D4", SpreadsheetVersion.EXCEL2007)).apply {
                name = "Items"
                displayName = "Items"
                if (!ctTable.isSetAutoFilter) ctTable.addNewAutoFilter()
                ctTable.autoFilter.ref = "A3:D4"
            }
        }
        val table = (out.sheet as XSSFSheet).tables.single()
        assertEquals("A3:D6", table.area.formatAsString())
        assertEquals("A3:D6", table.ctTable.autoFilter.ref)
    }

    @Test
    fun tableKeepsOneBlankDataRowForAnEmptyBlock() {
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("items" to emptyList<Any>())) { workbook, sheet ->
            invoice(workbook, sheet)
            (sheet as XSSFSheet).createTable(AreaReference("A3:D4", SpreadsheetVersion.EXCEL2007)).apply {
                name = "Items"
                displayName = "Items"
            }
        }
        val table = (out.sheet as XSSFSheet).tables.single()
        assertEquals("A3:D4", table.area.formatAsString())
        assertNull(out.text("A4"))
        assertEquals("Total", out.text("C5"))
        assertEquals(0.0, out.number("D5"), 0.0)
    }

    @Test
    fun sheetAutoFilterGrowsOverTheCopies() {
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("items" to items)) { workbook, sheet ->
            invoice(workbook, sheet)
            sheet.setAutoFilter(CellRangeAddress.valueOf("A3:D4"))
        }
        assertEquals("A3:D6", (out.sheet as XSSFSheet).ctWorksheet.autoFilter.ref)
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
        val chart = drawing.createChart(drawing.createAnchor(0, 0, 0, 0, 6, 1, 12, 15))
        val data = chart.createData(ChartTypes.BAR, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT))
        data.addSeries(
            XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress.valueOf(categories)),
            XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress.valueOf(values)),
        )
        chart.plot(data)
    }

    @Test
    fun chartSeriesGrowsOverTheCopies() {
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("items" to items)) { workbook, sheet ->
            invoice(workbook, sheet)
            chart(sheet, "A4", "D4")
        }
        assertEquals(listOf("Sheet1!\$A\$4:\$A\$6", "Sheet1!\$D\$4:\$D\$6"), chartFormulas(out.sheet))
    }

    @Test
    fun chartSeriesBelowTheBlockMovesDown() {
        val out = filled(XlsxContract.FORMAT_XLSX, mapOf("items" to items)) { workbook, sheet ->
            invoice(workbook, sheet)
            set(sheet, "A10", "x")
            set(sheet, "B10", 1.0)
            chart(sheet, "A10", "B10")
        }
        assertEquals(listOf("Sheet1!\$A\$12", "Sheet1!\$B\$12"), chartFormulas(out.sheet))
    }

    @Test
    fun blockBeyondTheSheetFailsWithLimitExceeded() {
        val editor = support.editor(XlsxContract.FORMAT_XLS) { invoice(it, it.createSheet("Sheet1")) }
        val many = List(70_000) { item("x", 1.0, 1.0) }
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { support.fill(editor, mapOf("items" to many)) }
        assertTrue("A4" in failure.message.orEmpty() || failure.message.orEmpty().contains("items"))
    }

    @Test
    fun manyItemsCopyQuickly() {
        val many = List(2_000) { item("n$it", it.toDouble(), 1.0) }
        val editor = support.editor(XlsxContract.FORMAT_XLSX) { invoice(it, it.createSheet("Sheet1")) }
        support.fill(editor, mapOf("items" to many))
        val sheet = editor.workbook.getSheetAt(0)
        assertEquals("n1999", value(sheet, "A2003"))
        assertEquals("=B2003*C2003", value(sheet, "D2003"))
        assertEquals("=SUM(D4:D2003)", value(sheet, "D2004"))
        assertNotNull(sheet.getRow(2004))
    }

}
