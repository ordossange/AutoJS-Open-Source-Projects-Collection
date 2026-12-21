package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Deduper
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.OutputNames
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Splitter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellAddress
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFRichTextString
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
import java.util.Base64
import java.util.zip.ZipInputStream

/**
 * The ods export of roadmap P7.2 (D276, D277, D278): workbooks built with POI go out through [OdsExporter] and come back
 * through the P7.1 import, so every row of the export mapping is checked from both ends; the losses of `ODS_LOSSY`, kept
 * formulas, the save limit, the number kinds and the routes of [Saver], [Converter] and the streaming writer.
 *
 * zh-CN: 路线图 P7.2 的 ods 导出 (D276, D277, D278): 用 POI 构建的工作簿经 [OdsExporter] 写出, 再经 P7.1 的导入读回, 因此导出映射的每一行
 * 都从两端核对; 另测 `ODS_LOSSY` 的损失计数, 保留缓存值的公式, 保存上限, 数字种类, 以及 [Saver], [Converter] 与流式写入器的路径.
 */
class OdsExporterTest {

    @get:Rule
    val temp = TemporaryFolder()

    // ---------------------------------------------------------------- values

    @Test
    fun `values and formulas round trip through ods (D276 values, D274)`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Values")
        val formats = workbook.createDataFormat()
        fun styled(format: String) = workbook.createCellStyle().apply { dataFormat = formats.getFormat(format) }
        val row0 = sheet.createRow(0)
        row0.createCell(0).setCellValue(1.5)
        row0.createCell(1).setCellValue("text")
        row0.createCell(2).setCellValue(true)
        row0.createCell(3).apply { setCellValue(LocalDate.of(2026, 11, 20)); cellStyle = styled("yyyy-mm-dd") }
        row0.createCell(4).apply { setCellValue(LocalDateTime.of(2026, 11, 20, 13, 45, 30)); cellStyle = styled("yyyy-mm-dd hh:mm:ss") }
        row0.createCell(5).apply { setCellValue(1.25); cellStyle = styled("[h]:mm:ss") }
        row0.createCell(6).apply { setCellValue(0.125); cellStyle = styled("0.00%") }
        val row1 = sheet.createRow(1)
        row1.createCell(0).apply { cellFormula = "SUM(A1,G1)"; setCellValue(1.625) }
        row1.createCell(1).apply { cellFormula = "IF(C1,\"yes\",\"no\")"; setCellValue("yes") }
        row1.createCell(2).apply { cellFormula = "Second!A1*2"; setCellValue(84.0) }
        workbook.createSheet("Second").createRow(0).createCell(0).setCellValue(42.0)

        val bytes = export(workbook)
        val content = entry(bytes, "content.xml")
        assertTrue(content, content.contains("of:=SUM([.A1];[.G1])"))
        // Without the declaration LibreOffice cannot resolve the "of:" prefix and every formula is Err:510.
        // zh-CN: 没有该声明时 LibreOffice 解析不了 "of:" 前缀, 每个公式都是 Err:510.
        assertTrue(content, content.contains("xmlns:of=\"urn:oasis:names:tc:opendocument:xmlns:of:1.2\""))
        roundTrip(bytes) { book ->
            val values = sheet(book, "Values")
            val a = values.getRow(0)
            assertEquals(1.5, a.getCell(0).numericCellValue, 0.0)
            assertEquals("text", a.getCell(1).stringCellValue)
            assertTrue(a.getCell(2).booleanCellValue)
            assertTrue(DateUtil.isCellDateFormatted(a.getCell(3)))
            assertEquals(LocalDate.of(2026, 11, 20), a.getCell(3).localDateTimeCellValue.toLocalDate())
            assertEquals(LocalDateTime.of(2026, 11, 20, 13, 45, 30), a.getCell(4).localDateTimeCellValue)
            assertEquals(1.25, a.getCell(5).numericCellValue, 1e-9)
            assertEquals(0.125, a.getCell(6).numericCellValue, 1e-12)
            assertTrue(a.getCell(6).cellStyle.dataFormatString, a.getCell(6).cellStyle.dataFormatString.contains('%'))
            val b = values.getRow(1)
            assertEquals("SUM(A1,G1)", b.getCell(0).cellFormula)
            assertEquals(1.625, b.getCell(0).numericCellValue, 0.0)
            assertEquals("IF(C1,\"yes\",\"no\")", b.getCell(1).cellFormula)
            assertEquals("yes", b.getCell(1).stringCellValue)
            assertEquals("Second!A1*2", b.getCell(2).cellFormula)
            assertEquals(84.0, b.getCell(2).numericCellValue, 0.0)
            assertTrue(book.warnings.toString(), book.warnings.isEmpty())
        }
    }

    @Test
    fun `formulas that cannot be converted keep their cached values with a warning`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Kept")
        sheet.createRow(0).createCell(0).setCellValue(3.0)
        sheet.setArrayFormula("A1*2", CellRangeAddress.valueOf("B1"))
        sheet.getRow(0).getCell(1).setCellValue(6.0)
        val warnings = OdsExporter.export(workbook, ByteArrayOutputStream())
        val kept = warnings.mapNotNull { XlsxWarningCodes.decode(it) }.single { it.first == XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE }.second
        assertTrue(kept, kept.startsWith("1 formulas"))
        assertTrue(kept, kept.endsWith("the first at Kept!B1"))
        roundTrip(export(workbook)) { book ->
            val cell = sheet(book, "Kept").getRow(0).getCell(1)
            assertEquals(CellType.NUMERIC, cell.cellType)
            assertEquals(6.0, cell.numericCellValue, 0.0)
        }
    }

    @Test
    fun `number kinds follow the parts of the format`() {
        fun kind(format: String?, date: Boolean, value: Double) = OdsExporter.numberKind(format, date, value)
        assertEquals(OdsExporter.NumberKind.NUMBER, kind(null, false, 1.0))
        assertEquals(OdsExporter.NumberKind.NUMBER, kind("#,##0.00", false, 1.0))
        assertEquals(OdsExporter.NumberKind.NUMBER, kind("0\"%\"", false, 1.0))
        assertEquals(OdsExporter.NumberKind.NUMBER, kind("0\\%", false, 1.0))
        assertEquals(OdsExporter.NumberKind.PERCENT, kind("0.00%", false, 0.5))
        assertEquals(OdsExporter.NumberKind.PERCENT, kind("[Red]0%", false, 0.5))
        assertEquals(OdsExporter.NumberKind.DATE, kind("yyyy-mm-dd", true, 45000.0))
        assertEquals(OdsExporter.NumberKind.DATE, kind("mmm d", true, 45000.0))
        assertEquals(OdsExporter.NumberKind.DATE_TIME, kind("yyyy-mm-dd", true, 45000.5))
        assertEquals(OdsExporter.NumberKind.DATE_TIME, kind("yyyy-mm-dd hh:mm", true, 45000.0))
        assertEquals(OdsExporter.NumberKind.DURATION, kind("hh:mm", true, 0.5))
        assertEquals(OdsExporter.NumberKind.DURATION, kind("mm:ss", true, 0.01))
        assertEquals(OdsExporter.NumberKind.DURATION, kind("h:mm AM/PM", true, 0.25))
        assertEquals(OdsExporter.NumberKind.DATE_TIME, kind("hh:mm", true, 1.5))
        assertEquals(OdsExporter.NumberKind.DURATION, kind("[h]:mm:ss", true, 1.5))
        assertEquals(OdsExporter.NumberKind.DATE_TIME, kind("[h]:mm:ss", true, -0.5))
        assertEquals(OdsExporter.NumberKind.DATE, kind("\"h\" yyyy-mm-dd", true, 45000.0))
    }

    @Test
    fun `borders map to ODF border strings`() {
        assertNull(OdsExporter.border(null, 0))
        assertNull(OdsExporter.border(BorderStyle.NONE, 0xFF0000))
        assertEquals("0.74pt solid #ff0000", OdsExporter.border(BorderStyle.THIN, 0xFF0000))
        assertEquals("1.76pt double #000000", OdsExporter.border(BorderStyle.DOUBLE, null))
        assertEquals("2.49pt solid #00ff00", OdsExporter.border(BorderStyle.THICK, 0x00FF00))
        assertEquals("0.74pt dashed #000000", OdsExporter.border(BorderStyle.DASHED, 0))
    }

    // ---------------------------------------------------------------- styles and structure

    @Test
    fun `styles and structure round trip through ods (D276 styles and structure)`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Values")
        val bold = workbook.createFont().apply { this.bold = true }
        val italic = workbook.createFont().apply { this.italic = true; fontName = "Times New Roman"; fontHeightInPoints = 14 }
        fun row(index: Int) = sheet.getRow(index) ?: sheet.createRow(index)
        row(0).createCell(2).apply { setCellValue("bold"); cellStyle = workbook.createCellStyle().apply { setFont(bold) } }
        row(1).createCell(2).apply { setCellValue("italic"); cellStyle = workbook.createCellStyle().apply { setFont(italic) } }
        row(2).createCell(2).apply {
            setCellValue("fill")
            cellStyle = workbook.createCellStyle().apply {
                fillPattern = FillPatternType.SOLID_FOREGROUND
                setFillForegroundColor(XSSFColor(byteArrayOf(0xFF.toByte(), 0xFF.toByte(), 0), null))
            }
        }
        row(3).createCell(2).apply {
            setCellValue("border")
            cellStyle = workbook.createCellStyle().apply {
                borderTop = BorderStyle.THIN; borderBottom = BorderStyle.THIN; borderLeft = BorderStyle.THIN; borderRight = BorderStyle.THIN
            }
        }
        row(4).createCell(2).apply {
            setCellValue("aligned")
            cellStyle = workbook.createCellStyle().apply { alignment = HorizontalAlignment.CENTER; verticalAlignment = VerticalAlignment.TOP }
        }
        row(5).createCell(2).apply { setCellValue("wrapped"); cellStyle = workbook.createCellStyle().apply { wrapText = true } }
        row(0).createCell(3).setCellValue("merged")
        sheet.addMergedRegion(CellRangeAddress.valueOf("D1:E2"))
        sheet.setColumnWidth(0, 20 * 256)
        row(0).createCell(5).setCellValue("hidden column")
        sheet.setColumnHidden(5, true)
        row(6).heightInPoints = 30f
        row(7).createCell(0).setCellValue("hidden row")
        row(7).zeroHeight = true
        val anchor = workbook.creationHelper.createClientAnchor().apply { setCol1(1); setRow1(0); setCol2(3); setRow2(3) }
        sheet.createDrawingPatriarch().createCellComment(anchor).apply {
            string = XSSFRichTextString("a comment")
            address = CellAddress("B1")
        }
        sheet.createFreezePane(1, 2)
        sheet.setTabColor(XSSFColor(byteArrayOf(0xC0.toByte(), 0, 0), null))
        workbook.createSheet("Hidden").createRow(0).createCell(0).setCellValue("x")
        workbook.setSheetHidden(1, true)

        roundTrip(export(workbook)) { book ->
            val values = sheet(book, "Values")
            fun style(row: Int) = values.getRow(row).getCell(2).cellStyle
            assertTrue(style(0).font.bold)
            assertTrue(style(1).font.italic)
            assertEquals("Times New Roman", style(1).font.fontName)
            assertEquals(14.toShort(), style(1).font.fontHeightInPoints)
            assertEquals(FillPatternType.SOLID_FOREGROUND, style(2).fillPattern)
            assertEquals("FFFF00", rgb(style(2).fillForegroundColorColor as XSSFColor))
            for (side in listOf(style(3).borderTop, style(3).borderBottom, style(3).borderLeft, style(3).borderRight)) assertEquals(BorderStyle.THIN, side)
            assertEquals(HorizontalAlignment.CENTER, style(4).alignment)
            assertEquals(VerticalAlignment.TOP, style(4).verticalAlignment)
            assertTrue(style(5).wrapText)
            assertEquals(listOf(CellRangeAddress.valueOf("D1:E2")), values.mergedRegions)
            assertEquals("merged", values.getRow(0).getCell(3).stringCellValue)
            assertEquals(sheetWidth(workbook, 0), values.getColumnWidthInPixels(0).toDouble(), 2.0)
            assertTrue(values.isColumnHidden(5))
            assertFalse(values.isColumnHidden(4))
            assertEquals(30.0, values.getRow(6).heightInPoints.toDouble(), 0.6)
            assertTrue(values.getRow(7).zeroHeight)
            assertEquals("a comment", values.getCellComment(CellAddress("B1"))!!.string.string.trim())
            val pane = values.paneInformation
            assertTrue(pane.isFreezePane)
            assertEquals(2, pane.horizontalSplitPosition.toInt())
            assertEquals(1, pane.verticalSplitPosition.toInt())
            assertEquals("C00000", rgb(values.tabColor))
            assertTrue((book.workbook as XSSFWorkbook).isSheetHidden(1))
            assertTrue(book.warnings.toString(), book.warnings.isEmpty())
        }
    }

    @Test
    fun `pictures go out anchored at their top left cell`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Pictures")
        sheet.createRow(0).createCell(0).setCellValue("x")
        val index = workbook.addPicture(PNG, Workbook.PICTURE_TYPE_PNG)
        val anchor = workbook.creationHelper.createClientAnchor().apply { setCol1(2); setRow1(4); setCol2(4); setRow2(8) }
        sheet.createDrawingPatriarch().createPicture(anchor, index)
        roundTrip(export(workbook)) { book ->
            val pictures = sheet(book, "Pictures").drawingPatriarch.shapes.filterIsInstance<XSSFPicture>()
            assertEquals(1, pictures.size)
            assertEquals(4, pictures[0].clientAnchor.row1)
            assertEquals(2, pictures[0].clientAnchor.col1.toInt())
            assertTrue(pictures[0].pictureData.data.contentEquals(PNG))
        }
    }

    @Test
    fun `conditional formats go out with the base cell of their relative references (D278)`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Rules")
        for (r in 0 until 10) sheet.createRow(r).apply { createCell(0).setCellValue(r.toDouble()); createCell(1).setCellValue(r * 2.0) }
        val formatting = sheet.sheetConditionalFormatting
        val greater = formatting.createConditionalFormattingRule(ComparisonOperator.GT, "5").apply {
            createPatternFormatting().setFillBackgroundColor(XSSFColor(byteArrayOf(0xFF.toByte(), 0xC7.toByte(), 0xCE.toByte()), null))
        }
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B2:B10")), greater)
        val expression = formatting.createConditionalFormattingRule("\$A3>4").apply { createFontFormatting().setFontStyle(false, true) }
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("C3:C6")), expression)

        val bytes = export(workbook)
        val content = entry(bytes, "content.xml")
        assertTrue(content, content.contains("style:base-cell-address=\"Rules.B2\""))
        assertTrue(content, content.contains("style:base-cell-address=\"Rules.C3\""))
        roundTrip(bytes) { book ->
            val read = sheet(book, "Rules").sheetConditionalFormatting
            assertEquals(2, read.numConditionalFormattings)
            val formats = (0 until read.numConditionalFormattings).map { read.getConditionalFormattingAt(it) }
            val first = formats.single { it.formattingRanges.toList() == listOf(CellRangeAddress.valueOf("B2:B10")) }.getRule(0)
            assertEquals(ComparisonOperator.GT, first.comparisonOperation)
            assertEquals("5", first.formula1)
            assertEquals("FFC7CE", rgb(first.patternFormatting.fillBackgroundColorColor as XSSFColor))
            val second = formats.single { it.formattingRanges.toList() == listOf(CellRangeAddress.valueOf("C3:C6")) }.getRule(0)
            assertEquals("\$A3>4", second.formula1)
            assertTrue(second.fontFormatting.isBold)
        }
    }

    // ---------------------------------------------------------------- losses

    @Test
    fun `dropped content is counted by kind into ODS_LOSSY`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Lossy")
        val formats = workbook.createDataFormat()
        val row0 = sheet.createRow(0)
        row0.createCell(0).setCellValue(XSSFRichTextString("rich").apply { applyFont(0, 2, workbook.createFont().apply { bold = true }) })
        row0.createCell(1).setCellErrorValue(FormulaError.DIV0.code)
        row0.createCell(2).apply { setCellValue(1234.5); cellStyle = workbook.createCellStyle().apply { dataFormat = formats.getFormat("#,##0.0") } }
        row0.createCell(3).setCellValue("merged")
        row0.createCell(4).setCellValue("covered")
        sheet.addMergedRegion(CellRangeAddress.valueOf("D1:E2"))
        sheet.addMergedRegionUnsafe(CellRangeAddress.valueOf("E2:F3"))
        row0.createCell(6).apply {
            setCellValue("link")
            hyperlink = workbook.creationHelper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com" }
        }
        val validation = sheet.dataValidationHelper.let { it.createValidation(it.createExplicitListConstraint(arrayOf("a", "b")), org.apache.poi.ss.util.CellRangeAddressList(0, 3, 7, 7)) }
        sheet.addValidationData(validation)
        sheet.setAutoFilter(CellRangeAddress.valueOf("A1:C1"))
        workbook.createName().apply { nameName = "Total"; refersToFormula = "Lossy!\$A\$1" }
        sheet.createDrawingPatriarch().createSimpleShape(workbook.creationHelper.createClientAnchor().apply { setCol1(8); setRow1(1); setCol2(9); setRow2(2) } as org.apache.poi.xssf.usermodel.XSSFClientAnchor)
        sheet.protectSheet("secret")

        val warnings = OdsExporter.export(workbook, ByteArrayOutputStream())
        val lossy = warnings.mapNotNull { XlsxWarningCodes.decode(it) }.single { it.first == XlsxWarningCodes.ODS_LOSSY }.second
        for (part in listOf(
            "${OdsImporter.NUMBER_FORMATS} 1", "${OdsImporter.HYPERLINKS} 1", "${OdsImporter.VALIDATIONS} 1", "${OdsImporter.NAMED_RANGES} 1",
            "${OdsImporter.AUTO_FILTERS} 1", "${OdsExporter.RICH_TEXT} 1", "${OdsExporter.ERROR_VALUES} 1", "${OdsExporter.COVERED_VALUES} 1",
            "${OdsExporter.OVERLAPPING_MERGES} 1", "${OdsExporter.DRAWINGS} 1", "${OdsExporter.SHEET_PROTECTION} 1",
        )) {
            assertTrue("$part in $lossy", lossy.contains(part))
        }
        assertTrue(lossy, lossy.startsWith(OdsImporter.NUMBER_FORMATS))
        assertFalse(lossy, Regex("(^|, )${OdsImporter.PICTURES} ").containsMatchIn(lossy))
        roundTrip(export(workbook)) { book ->
            val lossySheet = sheet(book, "Lossy")
            assertEquals("rich", lossySheet.getRow(0).getCell(0).stringCellValue)
            assertEquals("#DIV/0!", lossySheet.getRow(0).getCell(1).stringCellValue)
            assertEquals(1234.5, lossySheet.getRow(0).getCell(2).numericCellValue, 0.0)
            assertEquals(listOf(CellRangeAddress.valueOf("D1:E2")), lossySheet.mergedRegions)
        }
        assertTrue(OdsExporter.export(XSSFWorkbook().apply { createSheet("Plain").createRow(0).createCell(0).setCellValue(1.0) }, ByteArrayOutputStream()).isEmpty())
    }

    // ---------------------------------------------------------------- limits and routes

    @Test
    fun `a save above the ods limit answers LIMIT_EXCEEDED (D277)`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Cells")
        for (r in 0 until 2) sheet.createRow(r).apply { createCell(0).setCellValue(1.0); createCell(1).setCellValue(2.0) }
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { OdsExporter.export(workbook, ByteArrayOutputStream(), maxCells = 3) }
        assertTrue(failure.detail, failure.detail!!.contains("xlsx"))
        OdsExporter.export(workbook, ByteArrayOutputStream(), maxCells = 4)
        assertEquals(0.5, OdsExporter.SAVE_FACTOR, 0.0)
        assertTrue(OdsExporter.limit() <= (XlsxContract.MAX_CELLS_FULL_LOAD * OdsExporter.SAVE_FACTOR).toLong())
        val streamed = SXSSFWorkbook()
        try {
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { OdsExporter.export(streamed, ByteArrayOutputStream()) }
        } finally {
            streamed.dispose()
            streamed.close()
        }
    }

    @Test
    fun `save writes ods and warns about stale formulas without evaluate`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            val sheet = editor.workbook.getSheetAt(0)
            sheet.createRow(0).apply { createCell(0).setCellValue(2.0); createCell(1).apply { cellFormula = "A1*3"; setCellValue(0.0) } }
            editor.stale = true
            val stale = ByteArrayOutputStream()
            val result = Saver.save(editor, XlsxContract.FORMAT_ODS, null, false, stale, temp.newFolder())
            assertEquals(XlsxContract.FORMAT_ODS, result["format"])
            assertEquals(stale.size().toLong(), result["sizeBytes"])
            assertTrue(result["warnings"].toString(), (result["warnings"] as List<*>).contains(Saver.ODS_STALE))
            val evaluated = ByteArrayOutputStream()
            val fresh = Saver.save(editor, XlsxContract.FORMAT_ODS, null, true, evaluated, temp.newFolder())
            assertFalse(fresh["warnings"].toString(), (fresh["warnings"] as List<*>).contains(Saver.ODS_STALE))
            roundTrip(evaluated.toByteArray()) { book ->
                val cell = book.workbook.getSheetAt(0).getRow(0).getCell(1)
                assertEquals("A1*3", cell.cellFormula)
                assertEquals(6.0, cell.numericCellValue, 0.0)
            }
        }
        BookEditor.create(XlsxContract.FORMAT_ODS).use { editor ->
            assertEquals(XlsxContract.FORMAT_ODS, editor.format)
            assertEquals(XlsxContract.FORMAT_ODS, Saver.save(editor, null, null, false, ByteArrayOutputStream(), temp.newFolder())["format"])
        }
    }

    @Test
    fun `convert reads and writes ods, the writer refuses it (Q138)`() {
        val csv = temp.newFile("table.csv").apply { writeText("name,count\napple,3\npear,5\n") }
        val ods = ByteArrayOutputStream()
        val toOds = Converter.run(csv, Converter.Request(format = XlsxContract.FORMAT_ODS, displayName = csv.name), ods, temp.newFolder())
        assertEquals(XlsxContract.FORMAT_ODS, toOds["format"])
        roundTrip(ods.toByteArray()) { book ->
            val sheet = book.workbook.getSheetAt(0)
            assertEquals("apple", sheet.getRow(1).getCell(0).stringCellValue)
            assertEquals(5.0, sheet.getRow(2).getCell(1).numericCellValue, 0.0)
        }
        val odsFile = temp.newFile("table.ods").apply { writeBytes(ods.toByteArray()) }
        val xlsx = ByteArrayOutputStream()
        assertEquals(XlsxContract.FORMAT_XLSX, Converter.run(odsFile, Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = odsFile.name), xlsx, temp.newFolder())["format"])
        XSSFWorkbook(ByteArrayInputStream(xlsx.toByteArray())).use { assertEquals(3.0, it.getSheetAt(0).getRow(1).getCell(1).numericCellValue, 0.0) }
        val back = ByteArrayOutputStream()
        val xlsxFile = temp.newFile("table.xlsx").apply { writeBytes(xlsx.toByteArray()) }
        assertEquals(XlsxContract.FORMAT_ODS, Converter.run(xlsxFile, Converter.Request(format = XlsxContract.FORMAT_ODS, displayName = xlsxFile.name), back, temp.newFolder())["format"])
        roundTrip(back.toByteArray()) { book -> assertEquals("pear", book.workbook.getSheetAt(0).getRow(2).getCell(0).stringCellValue) }

        assertEquals(XlsxContract.FORMAT_ODS, OutputNames.formatOf("part-1.ods"))
        val failure = expectFailure(XlsxErrorCodes.UNSUPPORTED) {
            StreamingWriter.create(XlsxOptions(MapValues(mapOf(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_ODS)))) { ByteArrayOutputStream() }
        }
        assertTrue(failure.detail, failure.detail!!.contains("convert"))
    }

    @Test
    fun `merge, dedupe and split write ods`() {
        fun book(name: String, vararg rows: List<Any>): XSSFWorkbook = XSSFWorkbook().apply {
            val sheet = createSheet(name)
            rows.forEachIndexed { r, values ->
                val row = sheet.createRow(r)
                values.forEachIndexed { c, value -> row.createCell(c).apply { if (value is Number) setCellValue(value.toDouble()) else setCellValue(value.toString()) } }
            }
        }
        val folder = temp.newFolder()
        val first = File(folder, "first.xlsx").apply { writeBytes(ByteArrayOutputStream().also { out -> book("A", listOf("k", "v"), listOf("x", 1)).use { it.write(out) } }.toByteArray()) }
        val second = File(folder, "second.ods").apply { writeBytes(book("B", listOf("k", "v"), listOf("y", 2), listOf("y", 2), listOf("z", 3)).use { export(it) }) }

        // merge: an xlsx and an ods input into one ods. zh-CN: merge: 一个 xlsx 与一个 ods 输入合并为 ods.
        val merged = ByteArrayOutputStream()
        Merger.run(listOf(Merger.Input(first, first.name), Merger.Input(second, second.name)), Merger.Request(XlsxContract.FORMAT_ODS), merged, temp.newFolder())
        roundTrip(merged.toByteArray()) { book ->
            assertEquals(listOf("A", "B"), (0 until book.workbook.numberOfSheets).map { book.workbook.getSheetName(it) })
            assertEquals(1.0, sheet(book, "A").getRow(1).getCell(1).numericCellValue, 0.0)
            assertEquals("z", sheet(book, "B").getRow(3).getCell(0).stringCellValue)
        }

        // dedupe: an ods source gives an ods output. zh-CN: dedupe: ods 源输出 ods.
        val deduped = ByteArrayOutputStream()
        val outcome = Deduper.run(File(folder, "copy.ods").apply { writeBytes(second.readBytes()) }, Deduper.Request(columns = intArrayOf(1), displayName = "copy.ods"), deduped, temp.newFolder())
        assertEquals(1, outcome.removed)
        roundTrip(deduped.toByteArray()) { book ->
            val sheet = book.workbook.getSheetAt(0)
            assertEquals(listOf("k", "y", "z"), (0..2).map { sheet.getRow(it).getCell(0).stringCellValue })
            assertEquals(3.0, sheet.getRow(2).getCell(1).numericCellValue, 0.0)
        }

        // split: one ods per sheet of an ods source. zh-CN: split: ods 源的每个工作表各写一个 ods.
        val mergedFile = File(folder, "merged.ods").apply { writeBytes(merged.toByteArray()) }
        BookOpener.open(mergedFile, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = mergedFile.name)).use { book ->
            val plan = Splitter.plan(book, mergedFile.name, Splitter.Request(by = XlsxContract.SPLIT_BY_SHEET), macros = false)
            assertEquals(listOf("merged-A.ods", "merged-B.ods"), plan.names)
            val outputs = plan.parts.map { ByteArrayOutputStream() }
            Splitter.run(book, (book as PoiBook).workbook, null, plan, outputs, temp.newFolder())
            roundTrip(outputs[0].toByteArray()) { part -> assertEquals("x", part.workbook.getSheetAt(0).getRow(1).getCell(0).stringCellValue) }
            roundTrip(outputs[1].toByteArray()) { part -> assertEquals(4, part.workbook.getSheetAt(0).lastRowNum + 1) }
        }
    }

    // ---------------------------------------------------------------- helpers

    private fun export(workbook: Workbook): ByteArray = ByteArrayOutputStream().also { OdsExporter.export(workbook, it) }.toByteArray()

    private fun roundTrip(bytes: ByteArray, check: (PoiBook) -> Unit) {
        val file = File(temp.newFolder(), "exported.ods")
        file.writeBytes(bytes)
        (BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)) as PoiBook).use { book ->
            assertEquals(XlsxContract.FORMAT_ODS, book.format)
            check(book)
        }
    }

    private fun sheet(book: PoiBook, name: String): XSSFSheet = (book.workbook as XSSFWorkbook).getSheet(name).also { assertNotNull(name, it) }

    private fun sheetWidth(workbook: XSSFWorkbook, column: Int): Double = workbook.getSheetAt(0).getColumnWidthInPixels(column).toDouble()

    private fun entry(bytes: ByteArray, name: String): String {
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (entry.name == name) return zip.readBytes().toString(Charsets.UTF_8)
            }
        }
        fail("no $name")
        throw AssertionError()
    }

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

    private companion object {
        val PNG: ByteArray = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==")
    }

}
