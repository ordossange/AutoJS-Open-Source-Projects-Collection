package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.formula.WorkbookEvaluatorProvider
import org.apache.poi.ss.formula.eval.StringValueEval
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

/**
 * Roadmap Q233 (b), decision D413: conditional formats and data validations Excel keeps in the x14 extensions of a
 * worksheet (those whose formulas read another sheet) are read, checked, moved, cleared and copied like the others, and
 * stay in the extensions when the workbook is saved. The workbook `excel-x14-rules.xlsx` was saved by Excel 16 from
 * `excel_make_x14.ps1` (shared notes of the task): on Data, x14 rules D6:D8, C2:C4 C8:C10 and B2:B10, x14 validations
 * F2:F10, J2:J5 and G2:G10 next to the 2007 rules E2:E10, A1:A12 (a data bar with its x14 companion) and H4:H6; on
 * Other, an x14 rule and validation reading Data. Each expected text after a move is the formula most cells of the
 * rule get in Excel 16 (`excel_shift_x14.ps1`), as in [RuleMoveExcelTest].
 * zh-CN: 路线图 Q233 (b), 决策 D413: Excel 保存在工作表 x14 扩展中的条件格式与数据有效性 (公式读取别的工作表的规则) 与其他规则一样读取, 校验, 移动,
 * 清除与复制, 保存工作簿时仍留在扩展中. 工作簿 `excel-x14-rules.xlsx` 由 Excel 16 按 `excel_make_x14.ps1` (任务的共享笔记) 保存: Data 上有 x14 规则
 * D6:D8, C2:C4 C8:C10 与 B2:B10, x14 有效性 F2:F10, J2:J5 与 G2:G10, 以及 2007 规则 E2:E10, A1:A12 (数据条及其 x14 配套规则) 与 H4:H6; Other 上
 * 有读取 Data 的 x14 规则与有效性. 移动后的每条期望文本是 Excel 16 中该规则多数单元格得到的公式 (`excel_shift_x14.ps1`), 与 [RuleMoveExcelTest] 相同.
 */
class X14RulesTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun fixture(): File = temp.newFile("excel-x14-${++files}.xlsx").apply {
        writeBytes(this@X14RulesTest.javaClass.getResourceAsStream("excel-x14-rules.xlsx")!!.use { it.readBytes() })
    }

    private fun open(file: File): BookEditor = BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)))

    private fun saved(editor: BookEditor, format: String? = null): File {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return temp.newFile("saved-${++files}.${format ?: "xlsx"}").apply { writeBytes(out.toByteArray()) }
    }

    /** Copies [file] to the folder of `TALLY_X14_DIR`, when set, for the Excel 16 check. zh-CN: 设置了 `TALLY_X14_DIR` 时把 [file] 复制过去, 供 Excel 16 核对. */
    private fun keep(file: File, name: String) {
        val dir = System.getenv("TALLY_X14_DIR") ?: return
        file.copyTo(File(dir, name), overwrite = true)
    }

    /** `CF range type formulas` and `DV range formulas` of [sheet]. zh-CN: [sheet] 的 `CF 区域 类型 公式` 与 `DV 区域 公式`. */
    private fun rules(workbook: Workbook, sheet: String): List<String> {
        val limits = SheetLimits.XLSX
        val formats = ConditionalFormats.list(workbook, workbook.getSheet(sheet), limits).map { "CF ${it.rawRange} ${it.rule.type} ${it.rule.formulas.joinToString(" | ")}".trim() }
        val validations = Validations.list(workbook, workbook.getSheet(sheet), limits).map { "DV ${it.rawRange} ${it.rule.formulas.joinToString(" | ")}" }
        return formats + validations
    }

    private fun all(workbook: Workbook): List<String> = rules(workbook, "Data") + rules(workbook, "Other")

    private fun sheetXml(file: File, sheet: Int): String = ZipFile(file).use { it.getInputStream(it.getEntry("xl/worksheets/sheet$sheet.xml")).readBytes().toString(Charsets.UTF_8) }

    private val base = listOf(
        "CF D6:D8 expression D6>Other!B6",
        "CF E2:E10 expression E2<>E1",
        "CF C2:C4 C8:C10 cellIs Other!\$B\$5",
        "CF B2:B10 cellIs Other!\$B\$2 | Other!\$B\$4",
        "CF A1:A12 dataBar",
        "DV H4:H6 H4<>H3",
        "DV F2:F10 F2>Other!B2",
        "DV J2:J5 Other!\$A\$1:\$A\$3",
        "DV G2:G10 Other!\$B\$1 | Other!\$B\$10",
        "CF C1:C5 expression C1>Data!\$A\$3",
        "DV D1:D5 D1<Data!B\$2",
    )

    @Test
    fun `rules of the extensions are read with their styles and priorities`() {
        open(fixture()).use { editor ->
            assertEquals(base, all(editor.workbook))
            val data = editor.workbook.getSheet("Data")
            val formats = ConditionalFormats.list(editor.workbook, data, SheetLimits.XLSX)
            assertEquals(listOf(1, 2, 3, 4, 5), formats.map { it.rule.priority })
            assertEquals(listOf(true, false, true, true, false), formats.map { it.extension })
            assertEquals(0xFF0000, formats[0].rule.style.fill)
            assertEquals(0x0000FF, formats[2].rule.style.fontColor)
            assertEquals(true, formats[2].rule.style.bold)
            assertEquals("gt", formats[2].rule.operator)
            assertEquals(0x92D050, formats[3].rule.style.fill)
            assertTrue(formats[3].rule.stopIfTrue)
            assertEquals("between", formats[3].rule.operator)
            // getRules answers them like any other rule. zh-CN: getRules 像其他规则一样返回它们.
            val read = Rules.read(editor.view, editor.workbook, options(XlsxContract.KEY_RULE_KIND to XlsxContract.RULE_VALIDATION, XlsxContract.KEY_SHEET to "Data"))
            val whole = read.first { it["range"] == "G2:G10" }["rule"] as Map<*, *>
            assertEquals("whole", whole["type"])
            assertEquals("between", whole["operator"])
            assertEquals("Out", (whole["error"] as Map<*, *>)["title"])
            assertEquals("A whole number", (whole["prompt"] as Map<*, *>)["text"])
            val list = read.first { it["range"] == "J2:J5" }["rule"] as Map<*, *>
            assertEquals("list", list["type"])
        }
    }

    @Test
    fun `the editor checks input and offers the list of an x14 validation`() {
        open(fixture()).use { editor ->
            editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"G2","v":50},{"ref":"G3","v":5},{"ref":"F2","v":1},{"ref":"F3","v":9},{"ref":"J2","v":"b"},{"ref":"J3","v":"z"}]""", XlsxContract.KEY_SHEET to "Data"))
            val validator = RuleValidator(editor.workbook, editor.workbook.creationHelper.createFormulaEvaluator() as WorkbookEvaluatorProvider)
            fun valid(ref: String) = validator.isValidCell(CellReference("Data", CellReference(ref).row, CellReference(ref).col.toInt(), false, false))
            assertEquals(listOf(false, true), listOf("G2", "G3").map { valid(it) })
            assertEquals(listOf(false, true), listOf("F2", "F3").map { valid(it) })
            assertEquals(listOf(true, false), listOf("J2", "J3").map { valid(it) })
            assertEquals(listOf("a", "b", "c"), validator.getValidationValuesForCell(CellReference("Data", 2, 9, false, false))?.map { (it as StringValueEval).stringValue })
        }
    }

    @Test
    fun `the viewer shows the formats of the extensions`() {
        open(fixture()).use { editor ->
            val rules = RuleEvaluator(editor.workbook, editor.limits)
            val data = editor.workbook.getSheet("Data")
            // B2:B4 lie between Other!B2 and Other!B4, C8:C10 are above Other!B5. zh-CN: B2:B4 介于 Other!B2 与 Other!B4 之间, C8:C10 大于 Other!B5.
            assertEquals(0x92D050, rules.evaluate(data, 3, 2)?.style?.fill)
            assertNull(rules.evaluate(data, 6, 2)?.style?.fill)
            assertEquals(0x0000FF, rules.evaluate(data, 9, 3)?.style?.fontColor)
            assertNull(rules.evaluate(data, 3, 3)?.style)
            // Other C1:C5 is above Data!A3 from C4 on (C has 1..12). zh-CN: Other 的 C1:C5 自 C4 起大于 Data!A3 (C 列为 1..12).
            val other = editor.workbook.getSheet("Other")
            assertNull(rules.evaluate(other, 3, 3)?.style)
            assertEquals(0xFF0000, rules.evaluate(other, 4, 3)?.style?.fill)
            // The data bar is drawn once. zh-CN: 数据条只画一次.
            assertTrue(rules.evaluate(data, 12, 1)?.bar != null)
        }
    }

    private val ops = listOf(
        // Excel splits E: E3 `E3<>E1`, E4:E11 `E4<>E3`. zh-CN: Excel 拆分 E: E3 为 `E3<>E1`, E4:E11 为 `E4<>E3`.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 2) to listOf(
            "CF D7:D9 expression D7>Other!B6",
            "CF E3:E11 expression E3<>E2",
            "CF C3:C5 C9:C11 cellIs Other!\$B\$5",
            "CF B3:B11 cellIs Other!\$B\$2 | Other!\$B\$4",
            "CF A1:A13 dataBar",
            "DV H5:H7 H5<>H4",
            "DV F3:F11 F3>Other!B2",
            "DV J3:J6 Other!\$A\$1:\$A\$3",
            "DV G3:G11 Other!\$B\$1 | Other!\$B\$10",
            "CF C1:C5 expression C1>Data!\$A\$4",
            "DV D1:D5 D1<Data!B\$3",
        ),
        // Excel: E3 `E3<>#REF!`, H3 `H3<>#REF!`, F2 `F2>Other!B2`. zh-CN: Excel: E3 为 `E3<>#REF!`, H3 为 `H3<>#REF!`, F2 为 `F2>Other!B2`.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_DELETE_ROWS, 3) to listOf(
            "CF D5:D7 expression D5>Other!B6",
            "CF E2:E9 expression E2<>E1",
            "CF C2:C3 C7:C9 cellIs Other!\$B\$5",
            "CF B2:B9 cellIs Other!\$B\$2 | Other!\$B\$4",
            "CF A1:A11 dataBar",
            "DV H3:H5 H3<>H2",
            "DV F2:F9 F2>Other!B3",
            "DV J2:J4 Other!\$A\$1:\$A\$3",
            "DV G2:G9 Other!\$B\$1 | Other!\$B\$10",
            "CF C1:C5 expression C1>Data!#REF!",
            "DV D1:D5 D1<Data!B\$2",
        ),
        // Excel widens the data bar to A1:B12 (the new column takes the format of the one on its left); the plugin leaves
        // it, as it leaves a rule above an inserted row. zh-CN: Excel 把数据条扩到 A1:B12 (新列沿用左边一列的格式); 插件保持不变, 与紧接规则下方
        // 插入行时相同.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 2) to listOf(
            "CF E6:E8 expression E6>Other!C6",
            "CF F2:F10 expression F2<>F1",
            "CF D2:D4 D8:D10 cellIs Other!\$B\$5",
            "CF C2:C10 cellIs Other!\$B\$2 | Other!\$B\$4",
            "CF A1:A12 dataBar",
            "DV I4:I6 I4<>I3",
            "DV G2:G10 G2>Other!C2",
            "DV K2:K5 Other!\$A\$1:\$A\$3",
            "DV H2:H10 Other!\$B\$1 | Other!\$B\$10",
            "CF C1:C5 expression C1>Data!\$A\$3",
            "DV D1:D5 D1<Data!C\$2",
        ),
        Triple("Data", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 2) to listOf(
            "CF C6:C8 expression C6>Other!B6",
            "CF D2:D10 expression D2<>D1",
            "CF B2:B4 B8:B10 cellIs Other!\$B\$5",
            "CF A1:A12 dataBar",
            "DV G4:G6 G4<>G3",
            "DV E2:E10 E2>Other!B2",
            "DV I2:I5 Other!\$A\$1:\$A\$3",
            "DV F2:F10 Other!\$B\$1 | Other!\$B\$10",
            "CF C1:C5 expression C1>Data!\$A\$3",
            "DV D1:D5 D1<Data!#REF!",
        ),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 1) to listOf(
            "CF D6:D8 expression D6>Other!B7",
            "CF E2:E10 expression E2<>E1",
            "CF C2:C4 C8:C10 cellIs Other!\$B\$6",
            "CF B2:B10 cellIs Other!\$B\$3 | Other!\$B\$5",
            "CF A1:A12 dataBar",
            "DV H4:H6 H4<>H3",
            "DV F2:F10 F2>Other!B3",
            "DV J2:J5 Other!\$A\$2:\$A\$4",
            "DV G2:G10 Other!\$B\$2 | Other!\$B\$11",
            "CF C2:C6 expression C2>Data!\$A\$3",
            "DV D2:D6 D2<Data!B\$2",
        ),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 1) to listOf(
            "CF D6:D8 expression D6>Other!A6",
            "CF E2:E10 expression E2<>E1",
            "CF C2:C4 C8:C10 cellIs Other!\$A\$5",
            "CF B2:B10 cellIs Other!\$A\$2 | Other!\$A\$4",
            "CF A1:A12 dataBar",
            "DV H4:H6 H4<>H3",
            "DV F2:F10 F2>Other!A2",
            "DV J2:J5 Other!#REF!",
            "DV G2:G10 Other!\$A\$1 | Other!\$A\$10",
            "CF B1:B5 expression B1>Data!\$A\$3",
            "DV C1:C5 C1<Data!B\$2",
        ),
        // On Other the reference to Data keeps its column offset, as in Q213 (b). zh-CN: Other 上指向 Data 的引用保持列偏移, 与 Q213 (b) 相同.
        Triple("Other", XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 1) to listOf(
            "CF D6:D8 expression D6>Other!C6",
            "CF E2:E10 expression E2<>E1",
            "CF C2:C4 C8:C10 cellIs Other!\$C\$5",
            "CF B2:B10 cellIs Other!\$C\$2 | Other!\$C\$4",
            "CF A1:A12 dataBar",
            "DV H4:H6 H4<>H3",
            "DV F2:F10 F2>Other!C2",
            "DV J2:J5 Other!\$B\$1:\$B\$3",
            "DV G2:G10 Other!\$C\$1 | Other!\$C\$10",
            "CF D1:D5 expression D1>Data!\$A\$3",
            "DV E1:E5 E1<Data!C\$2",
        ),
    )

    @Test
    fun `rules of the extensions move as Excel moves them and stay there on save`() {
        val failures = ArrayList<String>()
        for ((op, expected) in ops) {
            val (sheet, kind, at) = op
            val name = "$sheet-$kind-$at"
            val file = open(fixture()).use { editor ->
                RowColumnOps(editor).apply(options(XlsxContract.KEY_ROW_COLUMN_OP to kind, XlsxContract.KEY_AT to at, XlsxContract.KEY_COUNT to 1, XlsxContract.KEY_SHEET to sheet))
                val now = all(editor.workbook)
                if (now != expected) failures += "$name\n  expected $expected\n  actual   $now"
                saved(editor)
            }
            keep(file, "moved-$name.xlsx")
            open(file).use { again -> if (all(again.workbook) != expected) failures += "$name saved\n  actual   ${all(again.workbook)}" }
            // The x14 rules are still in the extensions. zh-CN: x14 规则仍在扩展中.
            val xml = sheetXml(file, 1)
            if ("<x14:conditionalFormattings>" !in xml || "<x14:dataValidations" !in xml) failures += "$name lost the x14 extensions"
        }
        assertEquals(failures.joinToString("\n"), 0, failures.size)
    }

    @Test
    fun `deleting every cell of an x14 rule removes it and empty extensions go`() {
        open(fixture()).use { editor ->
            RowColumnOps(editor).apply(options(XlsxContract.KEY_ROW_COLUMN_OP to XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, XlsxContract.KEY_AT to 2, XlsxContract.KEY_COUNT to 9, XlsxContract.KEY_SHEET to "Data"))
            val worksheet = (editor.workbook as XSSFWorkbook).getSheet("Data").ctWorksheet
            assertEquals(listOf("CF A1:A12 dataBar"), rules(editor.workbook, "Data"))
            assertFalse(X14Rules.validations(worksheet).isNotEmpty())
            // Only the data bar companion is left. zh-CN: 只剩数据条的配套规则.
            assertEquals(1, X14Rules.formattings(worksheet).size)
            assertTrue(worksheet.extLst.extArray.none { it.uri == X14Rules.VALIDATIONS_URI })
        }
    }

    @Test
    fun `clearing and adding rules reaches the extensions`() {
        open(fixture()).use { editor ->
            fun clear(kind: String?, range: String) = Rules.clear(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_SHEET to "Data"))
            assertEquals(1, clear(XlsxContract.RULE_VALIDATION, "J2:J5"))
            assertEquals(1, clear(XlsxContract.RULE_CONDITIONAL_FORMAT, "D7"))
            assertEquals(1, clear(XlsxContract.RULE_CONDITIONAL_FORMAT, "B4:B10"))
            // A new validation takes the cells out of the x14 one. zh-CN: 新的有效性把这些单元格从 x14 有效性中移出.
            Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to XlsxContract.RULE_VALIDATION, XlsxContract.KEY_RANGE to "F2:F5", XlsxContract.KEY_SHEET to "Data",
                XlsxContract.KEY_RULE to """{"type":"whole","operator":"gt","value":0}"""))
            val expected = listOf(
                "CF D6 D8 expression D6>Other!B6",
                "CF E2:E10 expression E2<>E1",
                "CF C2:C4 C8:C10 cellIs Other!\$B\$5",
                "CF B2:B3 cellIs Other!\$B\$2 | Other!\$B\$4",
                "CF A1:A12 dataBar",
                "DV H4:H6 H4<>H3",
                "DV F2:F5 0",
                "DV F6:F10 F6>Other!B6",
                "DV G2:G10 Other!\$B\$1 | Other!\$B\$10",
            )
            assertEquals(expected, rules(editor.workbook, "Data"))
            val file = saved(editor)
            keep(file, "cleared.xlsx")
            open(file).use { assertEquals(expected, rules(it.workbook, "Data")) }
        }
    }

    @Test
    fun `tools copy rules of the extensions back into the extensions`() {
        val source = fixture()
        val converted = ByteArrayOutputStream()
        Converter.run(source, Converter.Request(XlsxContract.FORMAT_XLSX, displayName = "x14.xlsx"), converted, temp.newFolder())
        val copy = temp.newFile("copy.xlsx").apply { writeBytes(converted.toByteArray()) }
        keep(copy, "converted.xlsx")
        open(copy).use { assertEquals(base, all(it.workbook)) }

        val extra = BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.workbook.createSheet("Extra")
            editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":1}]""", XlsxContract.KEY_SHEET to "Extra"))
            saved(editor)
        }
        val merged = ByteArrayOutputStream()
        Merger.run(listOf(Merger.Input(source, "x14.xlsx"), Merger.Input(extra, "extra.xlsx")), Merger.Request(XlsxContract.FORMAT_XLSX), merged, temp.newFolder())
        val mergedFile = temp.newFile("merged.xlsx").apply { writeBytes(merged.toByteArray()) }
        keep(mergedFile, "merged.xlsx")
        open(mergedFile).use { editor ->
            val worksheet = (editor.workbook as XSSFWorkbook).getSheetAt(0).ctWorksheet
            val formats = ConditionalFormats.list(editor.workbook, editor.workbook.getSheetAt(0), SheetLimits.XLSX)
            // The copied x14 rules stay in the extension, the 2007 ones in the 2007 elements.
            // zh-CN: 复制的 x14 规则留在扩展中, 2007 规则留在 2007 元素中.
            assertEquals(listOf(true, false, true, true, false), formats.map { it.extension })
            assertEquals(3, X14Rules.validations(worksheet).size)
            assertEquals(1, worksheet.dataValidations.sizeOfDataValidationArray())
        }

        // An ods copy reports the validations it loses, those of the extensions included.
        // zh-CN: ods 副本报告其丢失的有效性, 含扩展中的有效性.
        val ods = ByteArrayOutputStream()
        val result = Converter.run(source, Converter.Request(XlsxContract.FORMAT_ODS, displayName = "x14.xlsx"), ods, temp.newFolder())
        val warnings = (result["warnings"] as List<*>).joinToString("\n")
        assertTrue(warnings, "data validations 5" in warnings)
    }

    @Test
    fun `an x14 rule read through the bridge of the viewer keeps its formula`() {
        val book = BookOpener.open(fixture(), BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = "x14.xlsx")) as PoiBook
        book.use {
            val formats = ConditionalFormats.read(it.workbook, it.workbook.getSheet("Other"), SheetLimits.XLSX)
            assertEquals("C1:C5", formats.single()["range"])
            assertEquals("C1>Data!\$A\$3", (formats.single()["rule"] as Map<*, *>)["formula"])
        }
    }

}
