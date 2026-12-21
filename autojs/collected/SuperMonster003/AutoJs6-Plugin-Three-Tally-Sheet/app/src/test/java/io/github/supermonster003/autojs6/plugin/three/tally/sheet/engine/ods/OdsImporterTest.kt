package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.Sheet
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.Style
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.ConditionalFormats
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * The ods import of roadmap P7.1: every row of the D245 mapping against the LibreOffice and Excel fixtures of
 * samples/fixtures/office (the office_check FEATURES spec) and workbooks SODS writes, the losses of `ODS_LOSSY`, kept
 * formulas, the full-load limit and the sniffing of ods packages.
 *
 * zh-CN: 路线图 P7.1 的 ods 导入: D245 映射的每一行, 针对 samples/fixtures/office 中的 LibreOffice 与 Excel 夹具 (office_check 的
 * FEATURES 规格) 以及 SODS 写出的工作簿; 另测 `ODS_LOSSY` 的损失计数, 保留缓存值的公式, 整载上限与 ods 包的嗅探.
 */
class OdsImporterTest {

    @get:Rule
    val temp = TemporaryFolder()

    // ---------------------------------------------------------------- format

    @Test
    fun `ods packages are sniffed by their mimetype and report the format ods`() {
        for (name in FIXTURES) {
            val copy = copy(name, "renamed.bin")
            assertEquals(name, XlsxContract.FORMAT_ODS, FormatSniffer.sniff(copy, null, null).format)
            open(name).use { book ->
                assertEquals(name, XlsxContract.FORMAT_ODS, book.format)
                assertEquals(name, XlsxContract.FORMAT_ODS, book.info()["format"])
                assertEquals(name, XlsxContract.MODE_FULL, book.mode)
                assertEquals(name, listOf("Values", "Second", "Hidden"), book.sheets.map { it.name })
            }
        }
        val encrypted = FormatSniffer.sniff(copy("lo-encrypted-odf12.ods"), null, null)
        assertEquals(XlsxContract.FORMAT_ODS, encrypted.format)
        assertTrue(encrypted.encrypted)
        assertFalse(encrypted.ooxmlEncrypted)
    }

    @Test
    fun `ods templates are refused`() {
        val template = temp.newFile("template.ots")
        template.writeBytes(rewrite(fixture("lo-features.ods").readBytes()) { path, data ->
            if (path == "mimetype") "application/vnd.oasis.opendocument.spreadsheet-template".toByteArray() else data
        })
        expectFailure(XlsxErrorCodes.UNSUPPORTED_FORMAT) { FormatSniffer.sniff(template, null, template.name) }
    }

    // ---------------------------------------------------------------- values

    @Test
    fun `values map to cells with the default formats of their types (D245 values)`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val values = sheet(book, "Values")
                val b1 = values.getRow(0).getCell(1)
                assertEquals(name, 1234.5, b1.numericCellValue, 0.0)

                val b2 = values.getRow(1).getCell(1)
                assertTrue(name, DateUtil.isCellDateFormatted(b2))
                assertEquals(name, "yyyy-mm-dd", b2.cellStyle.dataFormatString)
                assertEquals(name, LocalDateTime.of(2026, 11, 18, 0, 0), b2.localDateTimeCellValue)

                val b3 = values.getRow(2).getCell(1)
                assertEquals(name, "[h]:mm:ss", b3.cellStyle.dataFormatString)
                assertEquals(name, (13 * 3600 + 45 * 60 + 30) / 86400.0, b3.numericCellValue, 1e-12)

                val b4 = values.getRow(3).getCell(1)
                assertEquals(name, CellType.BOOLEAN, b4.cellType)
                assertTrue(name, b4.booleanCellValue)

                val b5 = values.getRow(4).getCell(1)
                assertEquals(name, "0.00%", b5.cellStyle.dataFormatString)
                assertEquals(name, 0.125, b5.numericCellValue, 0.0)

                val b6 = values.getRow(5).getCell(1)
                assertEquals(name, "#,##0.00", b6.cellStyle.dataFormatString)
                assertEquals(name, 99.95, b6.numericCellValue, 0.0)

                val b7 = values.getRow(6).getCell(1)
                assertEquals(name, CellType.STRING, b7.cellType)
                assertTrue(name, b7.stringCellValue.any { it.code > 0x2e80 } && b7.stringCellValue.any { it in 'A'..'z' })

                val b9 = values.getRow(8).getCell(1)
                assertTrue(name, b9.stringCellValue.contains('\n'))
            }
        }
    }

    @Test
    fun `a date with a time of day keeps the time in its format`() {
        val book = SpreadSheet()
        val sheet = Sheet("Times", 2, 2)
        book.appendSheet(sheet)
        sheet.getRange("A1").value = LocalDateTime.of(2026, 11, 19, 8, 30, 15)
        sheet.getRange("A2").value = LocalDate.of(2026, 11, 19)
        openBytes(save(book)).use { poi ->
            val times = sheet(poi, "Times")
            assertEquals("yyyy-mm-dd hh:mm:ss", times.getRow(0).getCell(0).cellStyle.dataFormatString)
            assertEquals(LocalDateTime.of(2026, 11, 19, 8, 30, 15), times.getRow(0).getCell(0).localDateTimeCellValue)
            assertEquals("yyyy-mm-dd", times.getRow(1).getCell(0).cellStyle.dataFormatString)
        }
    }

    // ---------------------------------------------------------------- formulas

    @Test
    fun `formulas are converted to Excel syntax with their cached values`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val b8 = sheet(book, "Values").getRow(7).getCell(1)
                assertEquals(name, CellType.FORMULA, b8.cellType)
                assertEquals(name, "SUM(B1,B6)", b8.cellFormula)
                assertEquals(name, 1334.45, b8.numericCellValue, 1e-9)

                val a2 = sheet(book, "Second").getRow(1).getCell(0)
                assertEquals(name, "Values!B1*2", a2.cellFormula)
                assertEquals(name, 2469.0, a2.numericCellValue, 0.0)
                assertTrue(name, book.warnings.none { XlsxWarningCodes.decode(it)?.first == XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE })
            }
        }
    }

    @Test
    fun `formulas that cannot be converted keep their cached values with a warning`() {
        val book = SpreadSheet()
        val sheet = Sheet("Kept", 3, 3)
        book.appendSheet(sheet)
        sheet.getRange("A1").value = 1.0
        sheet.getRange("A2").value = 2.0
        sheet.getRange("B1").value = 5.0
        sheet.getRange("B1").formula = "of:=SUM([.A1]~[.A2])"
        sheet.getRange("B2").value = "kept text"
        sheet.getRange("B2").formula = "of:=ORG.OPENOFFICE.STYLE(\"Accent\")"
        sheet.getRange("C1").value = "#DIV/0!"
        sheet.getRange("C1").formula = "of:=1/0"
        openBytes(save(book)).use { poi ->
            val kept = sheet(poi, "Kept")
            assertEquals(CellType.NUMERIC, kept.getRow(0).getCell(1).cellType)
            assertEquals(5.0, kept.getRow(0).getCell(1).numericCellValue, 0.0)
            assertEquals("kept text", kept.getRow(1).getCell(1).stringCellValue)
            val c1 = kept.getRow(0).getCell(2)
            assertEquals("1/0", c1.cellFormula)
            assertEquals(CellType.ERROR, c1.cachedFormulaResultType)
            assertEquals(FormulaError.DIV0.code, c1.errorCellValue)
            val warning = poi.warnings.mapNotNull { XlsxWarningCodes.decode(it) }.single { it.first == XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE }
            assertTrue(warning.second, warning.second.startsWith("2 formulas"))
            assertTrue(warning.second, warning.second.endsWith("the first at Kept!B1"))
        }
    }

    // ---------------------------------------------------------------- styles

    @Test
    fun `cell styles map to fonts, fills, borders, alignment and wrapping (D245 styles)`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val values = sheet(book, "Values")
                fun style(row: Int): XSSFCellStyle = values.getRow(row).getCell(2).cellStyle
                assertTrue(name, style(0).font.bold)
                assertTrue(name, style(1).font.italic)
                assertEquals(name, Font.U_SINGLE, style(2).font.underline)
                assertTrue(name, style(3).font.strikeout)
                assertEquals(name, "Times New Roman", style(4).font.fontName)
                assertEquals(name, 14.toShort(), style(4).font.fontHeightInPoints)
                assertEquals(name, "FF0000", rgb(style(5).font.xssfColor))
                assertEquals(name, FillPatternType.SOLID_FOREGROUND, style(6).fillPattern)
                assertEquals(name, "FFFF00", rgb(style(6).fillForegroundColorColor as XSSFColor))
                for (side in listOf(style(7).borderTop, style(7).borderBottom, style(7).borderLeft, style(7).borderRight)) {
                    assertEquals(name, BorderStyle.THIN, side)
                }
                assertEquals(name, "000000", rgb(style(7).topBorderXSSFColor))
                assertEquals(name, BorderStyle.NONE, style(6).borderTop)
                assertEquals(name, HorizontalAlignment.CENTER, style(8).alignment)
                assertEquals(name, VerticalAlignment.TOP, style(8).verticalAlignment)
                assertTrue(name, style(9).wrapText)
                assertFalse(name, style(8).wrapText)
            }
        }
    }

    // ---------------------------------------------------------------- structure

    @Test
    fun `merges, sizes and hidden rows, columns and sheets carry over (D245 structure)`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val workbook = book.workbook as XSSFWorkbook
                val values = sheet(book, "Values")
                assertEquals(name, listOf(CellRangeAddress(0, 1, 3, 4)), values.mergedRegions)
                // Excel keeps widths in characters and writes them as 2.942 cm and 3.852 cm. zh-CN: Excel 以字符数保存列宽, 写出为 2.942 cm 与 3.852 cm.
                val widths = if (name.startsWith("excel")) 29.4217 to 38.5233 else 30.0 to 40.0
                assertEquals(name, widths.first / 25.4 * 96, values.getColumnWidthInPixels(0).toDouble(), 2.0)
                assertEquals(name, widths.second / 25.4 * 96, values.getColumnWidthInPixels(1).toDouble(), 2.0)
                assertEquals(name, 12.0 / 25.4 * 72, values.getRow(2).heightInPoints.toDouble(), 0.6)
                assertTrue(name, values.isColumnHidden(5))
                assertFalse(name, values.isColumnHidden(4))
                assertTrue(name, values.getRow(11).zeroHeight)
                assertFalse(name, values.getRow(10)?.zeroHeight ?: false)
                assertTrue(name, workbook.isSheetHidden(2))
                assertFalse(name, workbook.isSheetHidden(0))
                assertEquals(name, 0, workbook.activeSheetIndex)
                assertEquals(name, "C00000", rgb(values.tabColor))
                assertTrue(name, book.sheets[2].hidden)
            }
        }
    }

    @Test
    fun `freeze panes carry over`() {
        val book = SpreadSheet()
        book.appendSheet(Sheet("Frozen", 10, 10).apply { freezeRows(1); freezeColumns(1); getRange("A1").value = "x" })
        book.appendSheet(Sheet("Rows", 10, 10).apply { freezeRows(3); getRange("A1").value = "y" })
        openBytes(save(book)).use { poi ->
            val frozen = sheet(poi, "Frozen").paneInformation
            assertTrue(frozen.isFreezePane)
            assertEquals(1, frozen.horizontalSplitPosition.toInt())
            assertEquals(1, frozen.verticalSplitPosition.toInt())
            val rows = sheet(poi, "Rows").paneInformation
            assertEquals(3, rows.horizontalSplitPosition.toInt())
            assertEquals(0, rows.verticalSplitPosition.toInt())
            assertEquals(1, poi.layout(poi.sheets[0]).freezeRows)
        }
    }

    @Test
    fun `comments, pictures and conditional formats carry over (D245 structure)`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val values = sheet(book, "Values")
                val comment = values.getCellComment(org.apache.poi.ss.util.CellAddress(0, 1))
                assertNotNull(name, comment)
                assertTrue(name, comment!!.string.string.trim().endsWith("comment"))

                val pictures = values.drawingPatriarch.shapes.filterIsInstance<XSSFPicture>()
                assertEquals(name, 1, pictures.size)
                val anchor = pictures[0].clientAnchor
                assertEquals(name, 1, anchor.row1)
                assertEquals(name, 6, anchor.col1.toInt())

                val formatting = values.sheetConditionalFormatting
                assertEquals(name, 1, formatting.numConditionalFormattings)
                val format = formatting.getConditionalFormattingAt(0)
                assertEquals(name, listOf(CellRangeAddress.valueOf("B20:B29")), format.formattingRanges.toList())
                val rule = format.getRule(0)
                assertEquals(name, ComparisonOperator.GT, rule.comparisonOperation)
                assertEquals(name, "5", rule.formula1)
                assertEquals(name, "FFC7CE", rgb(rule.patternFormatting.fillBackgroundColorColor as XSSFColor))
            }
        }
    }

    @Test
    fun `dropped content is counted by kind into info warnings`() {
        for (name in FIXTURES) {
            open(name).use { book ->
                val lossy = book.warnings.mapNotNull { XlsxWarningCodes.decode(it) }.single { it.first == XlsxWarningCodes.ODS_LOSSY }.second
                // The chart of the fixture is rebuilt as an XSSF chart (roadmap P7.6). zh-CN: 夹具中的图表重建为 XSSF 图表 (路线图 P7.6).
                assertFalse("$name: $lossy", Regex("(^|, )${OdsImporter.CHARTS} ").containsMatchIn(lossy))
                assertFalse("$name: $lossy", lossy.contains(OdsImporter.CHART_DETAILS))
                val workbook = book.workbook as XSSFWorkbook
                val charts = Charts.read(workbook, sheet(book, "Values"), SheetLimits.XLSX)
                assertEquals(name, listOf(XlsxContract.CHART_TYPE_COLUMN), charts.map { it.type })
                assertTrue("$name: $lossy", lossy.contains(OdsImporter.NUMBER_FORMATS))
                assertFalse("$name: $lossy", Regex("(^|, )${OdsImporter.PICTURES} ").containsMatchIn(lossy))
                assertFalse("$name: $lossy", lossy.contains(OdsImporter.CONDITIONAL_FORMATS))
                assertEquals(name, book.warnings, book.info()["warnings"])
            }
        }
        val renamed = SpreadSheet()
        renamed.appendSheet(Sheet("a:b", 1, 1).apply { getRange("A1").value = 1.0 })
        renamed.appendSheet(Sheet("a_b", 1, 1).apply { getRange("A1").value = 2.0 })
        openBytes(save(renamed)).use { poi ->
            // Both sheets change names: "a:b" becomes "a_b", which then pushes the second sheet to "a_b (2)".
            // zh-CN: 两张表都改了名: "a:b" 变为 "a_b", 第二张表因此改为 "a_b (2)".
            assertEquals(listOf("a_b", "a_b (2)"), poi.sheets.map { it.name })
            assertEquals(listOf(XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "${OdsImporter.RENAMED_SHEETS} 2")), poi.warnings)
        }
        val plain = SpreadSheet().apply { appendSheet(Sheet("Plain", 2, 2).apply { getRange("A1").value = 1.0 }) }
        openBytes(save(plain)).use { poi ->
            assertTrue(poi.warnings.isEmpty())
            assertFalse(poi.info().containsKey("warnings"))
        }
    }

    @Test
    fun `losses are listed in a fixed order`() {
        assertNull(OdsImporter.lossy(emptyMap()))
        assertNull(OdsImporter.lossy(mapOf(OdsImporter.CHARTS to 0L)))
        assertEquals(
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "number formats 3, hyperlinks 2, data validations 4, named ranges 1, auto filters 1, charts 2"),
            OdsImporter.lossy(
                linkedMapOf(
                    OdsImporter.CHARTS to 2L, OdsImporter.AUTO_FILTERS to 1L, OdsImporter.NAMED_RANGES to 1L,
                    OdsImporter.VALIDATIONS to 4L, OdsImporter.HYPERLINKS to 2L, OdsImporter.NUMBER_FORMATS to 3L,
                ),
            ),
        )
        assertTrue(XlsxWarningCodes.isKnown(XlsxWarningCodes.ODS_LOSSY))
    }

    @Test
    fun `hyperlinks, validations, named ranges and filters are counted before the import`() {
        val content = """
            <office:document-content xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0"
                xmlns:table="urn:oasis:names:tc:opendocument:xmlns:table:1.0" xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0"
                xmlns:xlink="http://www.w3.org/1999/xlink">
              <office:body><office:spreadsheet>
                <table:content-validations><table:content-validation table:name="val1" table:condition="of:cell-content-is-whole-number()"/></table:content-validations>
                <table:table table:name="Links">
                  <table:table-row>
                    <table:table-cell office:value-type="string"><text:p><text:a xlink:href="https://example.com">link</text:a></text:p></table:table-cell>
                    <table:table-cell table:content-validation-name="val1" table:number-columns-repeated="3"/>
                  </table:table-row>
                </table:table>
                <table:named-expressions><table:named-range table:name="Area" table:cell-range-address="${'$'}Links.${'$'}A${'$'}1"/></table:named-expressions>
                <table:database-ranges><table:database-range table:target-range-address="Links.A1:Links.B1" table:display-filter-buttons="true"/></table:database-ranges>
              </office:spreadsheet></office:body>
            </office:document-content>
        """.trimIndent()
        val count = OdsCellCounter.count(ByteArrayInputStream(content.toByteArray()))
        assertEquals(1L, count.sheets.single().links)
        assertEquals(3L, count.sheets.single().validations)
        assertEquals(1, count.namedRanges)
        assertEquals(1, count.filters)
    }

    // ---------------------------------------------------------------- units and rules

    @Test
    fun `ODF lengths and borders convert to pixels and POI borders`() {
        assertEquals(96.0, OdsImporter.pixels("1in")!!, 1e-9)
        assertEquals(37.795, OdsImporter.pixels("1cm")!!, 1e-3)
        assertEquals(37.795, OdsImporter.pixels("10mm")!!, 1e-3)
        assertEquals(16.0, OdsImporter.pixels("12pt")!!, 1e-9)
        assertEquals(16.0, OdsImporter.pixels("1pc")!!, 1e-9)
        assertEquals(5.0, OdsImporter.pixels("5px")!!, 1e-9)
        assertEquals(37.795, OdsImporter.pixels("0.3937in")!!, 1e-2)
        assertNull(OdsImporter.pixels("wide"))
        assertNull(OdsImporter.pixels(null))

        assertEquals(BorderStyle.THIN to 0x000000, OdsImporter.border("0.74pt solid #000000"))
        assertEquals(BorderStyle.THIN to 0x000000, OdsImporter.border("thin solid #000000"))
        assertEquals(BorderStyle.MEDIUM to 0xFF0000, OdsImporter.border("1.5pt solid #ff0000"))
        assertEquals(BorderStyle.THICK to null, OdsImporter.border("2.5pt solid"))
        assertEquals(BorderStyle.DASHED to 0x0000FF, OdsImporter.border("0.5pt dashed #0000ff"))
        assertEquals(BorderStyle.MEDIUM_DASHED to null, OdsImporter.border("1.2pt dashed"))
        assertEquals(BorderStyle.DOTTED to null, OdsImporter.border("0.5pt dotted"))
        assertEquals(BorderStyle.DOUBLE to 0x000000, OdsImporter.border("2pt double #000000"))
        assertEquals(BorderStyle.DASH_DOT to null, OdsImporter.border("0.5pt dash-dot"))
        assertEquals(BorderStyle.DASH_DOT_DOT to null, OdsImporter.border("0.5pt dash-dot-dot"))
        assertEquals(BorderStyle.MEDIUM to 0x123456, OdsImporter.border("0.06cm solid #123456"))
        assertNull(OdsImporter.border("none"))
        assertNull(OdsImporter.border("0.74pt hidden #000000"))
        assertNull(OdsImporter.border(null))
    }

    @Test
    fun `conditions SODS keeps map to conditional format rules`() {
        val fill = Style().apply { backgroundColor = com.github.miachm.sods.Color(255, 199, 206); isBold = true }
        val gt = OdsImporter.rule("cell-content()>5", fill)!!
        assertEquals(ConditionalFormats.CELL_IS, gt.type)
        assertEquals("gt", gt.operator)
        assertEquals(listOf("5"), gt.formulas)
        assertEquals(0xFFC7CE, gt.style.fill)
        assertEquals(true, gt.style.bold)
        assertNull(gt.style.italic)
        assertEquals("gt", OdsImporter.rule("of:cell-content()>5", fill)!!.operator)
        assertEquals("le", OdsImporter.rule("cell-content()<=[.A1]", fill)!!.operator)
        assertEquals(listOf("A1"), OdsImporter.rule("cell-content()<=[.A1]", fill)!!.formulas)
        assertEquals("ne", OdsImporter.rule("cell-content()!=\"x\"", null)!!.operator)
        assertEquals("ne", OdsImporter.rule("cell-content()<>0", null)!!.operator)
        assertEquals("eq", OdsImporter.rule("cell-content()=1", null)!!.operator)
        assertEquals("lt", OdsImporter.rule("cell-content()<1", null)!!.operator)
        assertEquals("ge", OdsImporter.rule("cell-content()>=1", null)!!.operator)
        val between = OdsImporter.rule("of:cell-content-is-between(1;[\$Other.B2])", null)!!
        assertEquals("between", between.operator)
        assertEquals(listOf("1", "Other!B2"), between.formulas)
        val notBetween = OdsImporter.rule("cell-content-is-not-between(MIN(1;2),10)", null)!!
        assertEquals("notBetween", notBetween.operator)
        assertEquals(listOf("MIN(1,2)", "10"), notBetween.formulas)
        val expression = OdsImporter.rule("is-true-formula(MOD(ROW([.A1]);2)=0)", null)!!
        assertEquals(ConditionalFormats.EXPRESSION, expression.type)
        assertEquals(listOf("MOD(ROW(A1),2)=0"), expression.formulas)
        assertNull(OdsImporter.rule("cell-content-is-whole-number()", null))
        assertNull(OdsImporter.rule("is-true-formula(ORG.OPENOFFICE.STYLE(\"x\"))", null))
        assertNull(OdsImporter.rule("cell-content-is-between(1)", null))
    }

    // ---------------------------------------------------------------- limit

    @Test
    fun `an ods workbook over half the full-load limit fails in full mode and streams in auto mode`() {
        val cells = OdsCellCounter.count(fixture("lo-features.ods")).cells
        assertTrue(cells > 20)
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { open("lo-features.ods", XlsxContract.MODE_FULL, maxCells = cells * 2 - 2) }
        assertTrue(failure.detail, failure.detail!!.contains("mode 'stream'"))
        openBook("lo-features.ods", XlsxContract.MODE_AUTO, maxCells = cells * 2 - 2).use {
            assertTrue(it is StreamOdsBook)
            assertEquals(XlsxContract.MODE_STREAM, it.mode)
        }
        open("lo-features.ods", XlsxContract.MODE_FULL, maxCells = cells * 2).use { assertEquals(XlsxContract.FORMAT_ODS, it.format) }
        openBook("lo-features.ods", XlsxContract.MODE_AUTO, maxCells = cells * 2).use { assertEquals(XlsxContract.MODE_FULL, it.mode) }
        openBook("lo-features.ods", XlsxContract.MODE_STREAM, maxCells = cells * 2).use { assertEquals(XlsxContract.MODE_STREAM, it.mode) }
        assertEquals(0.5, OdsBooks.LOAD_FACTOR, 0.0)
    }

    @Test
    fun `broken ods packages answer INVALID_FILE`() {
        val broken = temp.newFile("broken.ods")
        broken.writeBytes(rewrite(fixture("lo-features.ods").readBytes()) { path, data ->
            if (path == "content.xml") data.copyOf(data.size / 2) else data
        })
        expectFailure(XlsxErrorCodes.INVALID_FILE) { BookOpener.open(broken, BookOpener.Request(displayName = broken.name)) }
    }

    // ---------------------------------------------------------------- helpers

    private fun fixture(name: String): File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()

    private fun copy(name: String, target: String = name): File {
        val file = File(temp.newFolder(), target)
        fixture(name).copyTo(file)
        return file
    }

    private fun open(
        name: String,
        mode: String = XlsxContract.MODE_FULL,
        maxCells: Long = XlsxContract.MAX_CELLS_FULL_LOAD,
        password: String? = null,
    ): PoiBook = openBook(name, mode, maxCells, password) as PoiBook

    private fun openBook(
        name: String,
        mode: String = XlsxContract.MODE_FULL,
        maxCells: Long = XlsxContract.MAX_CELLS_FULL_LOAD,
        password: String? = null,
    ): Book {
        val file = copy(name)
        return BookOpener.open(file, BookOpener.Request(mode = mode, displayName = name, password = password, maxCells = maxCells))
    }

    private fun openBytes(bytes: ByteArray): PoiBook {
        val file = File(temp.newFolder(), "built.ods")
        file.writeBytes(bytes)
        return BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)) as PoiBook
    }

    private fun sheet(book: PoiBook, name: String): XSSFSheet = (book.workbook as XSSFWorkbook).getSheet(name)

    private fun save(book: SpreadSheet): ByteArray = ByteArrayOutputStream().also { book.save(it) }.toByteArray()

    private fun rgb(color: XSSFColor?): String? = color?.rgb?.joinToString("") { "%02X".format(it.toInt() and 0xFF) }?.takeLast(6)

    private fun expectFailure(code: String, block: () -> Unit): XlsxFailure {
        try {
            block()
        } catch (e: XlsxFailure) {
            assertEquals(e.toString(), code, e.code)
            return e
        }
        fail("expected $code")
        throw AssertionError()
    }

    /** Rewrites a zip package entry by entry, `mimetype` stored first. zh-CN: 逐条目改写 zip 包, `mimetype` 以存储方式放在最前. */
    private fun rewrite(bytes: ByteArray, transform: (String, ByteArray) -> ByteArray): ByteArray {
        val entries = linkedMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                entries[entry.name] = zip.readBytes()
            }
        }
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { zip ->
            for ((path, data) in entries) {
                val transformed = transform(path, data)
                val entry = ZipEntry(path)
                if (path == "mimetype") {
                    entry.method = ZipEntry.STORED
                    entry.size = transformed.size.toLong()
                    entry.crc = CRC32().apply { update(transformed) }.value
                }
                zip.putNextEntry(entry)
                zip.write(transformed)
                zip.closeEntry()
            }
        }
        return out.toByteArray()
    }

    private companion object {
        val FIXTURES = listOf("lo-features.ods", "excel-features.ods")
    }

}
