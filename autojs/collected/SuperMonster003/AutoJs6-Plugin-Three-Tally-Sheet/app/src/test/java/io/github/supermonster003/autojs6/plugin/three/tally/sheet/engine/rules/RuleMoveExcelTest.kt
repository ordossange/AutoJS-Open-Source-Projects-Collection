package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream

/**
 * Roadmap Q212 (a), Q213 (b), Q232 (a), decisions D405 - D407: inserting or deleting rows and columns moves the
 * conditional formats and data validations of xls and xlsx workbooks the way Excel 16 moves them. The workbook is the
 * one of the Excel experiment (rules on Data reading Data and Other); each expected text is the formula most cells of
 * the rule get in Excel, which splits a rule where its cells disagree (Excel keeps the column offsets of references to
 * another sheet when columns are inserted in the sheet of the rule, Q213 (b)). Where Excel gives a row inserted right
 * below a rule the rule of the row above, the plugin leaves the rule as it was (`K3:K4` on inserting row 5).
 * zh-CN: 路线图 Q212 (a), Q213 (b), Q232 (a), 决策 D405 - D407: 插入或删除行列时, xls 与 xlsx 工作簿的条件格式与数据有效性按 Excel 16 的方式移动.
 * 工作簿即 Excel 实验所用的 (Data 上读取 Data 与 Other 的规则); 每条期望文本是 Excel 中规则多数单元格得到的公式, Excel 会在单元格结果不同处拆分规则
 * (在规则所在工作表插入列时, Excel 保持指向其他工作表的引用的列偏移, Q213 (b)). Excel 让紧接规则下方插入的行沿用上一行的规则, 插件则保持规则不变
 * (插入第 5 行时的 `K3:K4`).
 */
class RuleMoveExcelTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun add(editor: BookEditor, kind: String, range: String, rule: String) = Rules.add(
        editor,
        options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule, XlsxContract.KEY_SHEET to "Data"),
    )

    private fun cf(editor: BookEditor, range: String, formula: String) =
        add(editor, XlsxContract.RULE_CONDITIONAL_FORMAT, range, """{"type":"expression","formula":"$formula","style":{"fill":"#FF0000"}}""")

    private fun dv(editor: BookEditor, range: String, rule: String) = add(editor, XlsxContract.RULE_VALIDATION, range, rule)

    /** The workbook of excel_shift_rules.ps1, in [format]. zh-CN: excel_shift_rules.ps1 所建的工作簿, 格式为 [format]. */
    private fun experiment(format: String): BookEditor = BookEditor.create(format).also { editor ->
        editor.workbook.createSheet("Data")
        editor.workbook.createSheet("Other")
        val data = (1..12).joinToString(",") { r -> """{"ref":"A$r","v":$r},{"ref":"B$r","v":$r},{"ref":"C$r","v":$r}""" }
        editor.setCells(options(XlsxContract.KEY_ENTRIES to "[$data]", XlsxContract.KEY_SHEET to "Data"))
        val other = (1..12).joinToString(",") { r -> """{"ref":"B$r","v":$r}""" }
        editor.setCells(options(XlsxContract.KEY_ENTRIES to "[$other]", XlsxContract.KEY_SHEET to "Other"))
        cf(editor, "D6:D8", "D6>Other!B6")
        cf(editor, "E2:E10", "E2<>E1")
        dv(editor, "F2:F10", """{"type":"custom","formula":"F2>Other!B2"}""")
        dv(editor, "G2:G10", """{"type":"whole","operator":"between","min":"=${'$'}C${'$'}5","max":"=G1+10"}""")
        dv(editor, "H4:H6", """{"type":"custom","formula":"H4<>H3"}""")
        dv(editor, "J2:J5", """{"type":"list","formula":"${'$'}A${'$'}1:${'$'}A${'$'}3"}""")
        dv(editor, "K3:K4", """{"type":"custom","formula":"SUM(${'$'}B${'$'}2:${'$'}B${'$'}3)>0"}""")
        dv(editor, "L6:L8", """{"type":"custom","formula":"L6>Other!${'$'}B${'$'}6"}""")
    }

    /** `kind range formulas` of every rule of Data. zh-CN: Data 中每条规则的 `种类 区域 公式`. */
    private fun rules(book: Workbook, view: Book): List<String> {
        val formats = Rules.read(view, book, options(XlsxContract.KEY_RULE_KIND to XlsxContract.RULE_CONDITIONAL_FORMAT, XlsxContract.KEY_SHEET to "Data"))
            .map { "CF ${it["range"]} ${(it["rule"] as Map<*, *>)["formula"]}" }
        val limits = if (book is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
        val validations = Validations.list(book, book.getSheet("Data"), limits).map { "DV ${it.rawRange} ${it.rule.formulas.joinToString(" | ")}" }
        return formats + validations
    }

    /** The rules of Data after [op] at [at] on [sheet], read now and after saving in [format]. zh-CN: 在 [sheet] 的 [at] 处执行 [op] 后 Data 的规则. */
    private fun after(format: String, sheet: String, op: String, at: Int): List<String> = experiment(format).use { editor ->
        RowColumnOps(editor).apply(options(XlsxContract.KEY_ROW_COLUMN_OP to op, XlsxContract.KEY_AT to at, XlsxContract.KEY_COUNT to 1, XlsxContract.KEY_SHEET to sheet))
        val now = rules(editor.workbook, editor.view)
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        val file = temp.newFile("move-${System.nanoTime()}.$format").apply { writeBytes(out.toByteArray()) }
        val saved = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
            rules((book as PoiBook).workbook, book)
        }
        assertEquals("$format saved", now, saved)
        now
    }

    private val base = listOf(
        "CF D6:D8 D6>Other!B6",
        "CF E2:E10 E2<>E1",
        "DV F2:F10 F2>Other!B2",
        "DV G2:G10 \$C\$5 | G1+10",
        "DV H4:H6 H4<>H3",
        "DV J2:J5 \$A\$1:\$A\$3",
        "DV K3:K4 SUM(\$B\$2:\$B\$3)>0",
        "DV L6:L8 L6>Other!\$B\$6",
    )

    /** Expected rules: [base] with the entries at the given indexes replaced or dropped (null). */
    private fun base(vararg changes: Pair<Int, String?>): List<String> {
        val map = changes.toMap()
        return base.indices.mapNotNull { if (it in map) map[it] else base[it] }
    }

    private val ops = listOf(
        // Excel: E3 `E3<>E1`, G3 `G1+10`, the other cells as here. zh-CN: Excel: E3 为 `E3<>E1`, G3 为 `G1+10`, 其余单元格同此处.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 2) to listOf(
            "CF D7:D9 D7>Other!B6",
            "CF E3:E11 E3<>E2",
            "DV F3:F11 F3>Other!B2",
            "DV G3:G11 \$C\$6 | G2+10",
            "DV H5:H7 H5<>H4",
            "DV J3:J6 \$A\$1:\$A\$4",
            "DV K4:K5 SUM(\$B\$3:\$B\$4)>0",
            "DV L7:L9 L7>Other!\$B\$6",
        ),
        // Excel: E6 `E6<>E4`, F2:F5 `F2>Other!B2`, G6 `G4+10`, H6 `H6<>H4`, K3:K5. zh-CN: Excel: E6 为 `E6<>E4`, F2:F5 为 `F2>Other!B2`, G6 为
        // `G4+10`, H6 为 `H6<>H4`, 有效性为 K3:K5.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 5) to listOf(
            "CF D7:D9 D7>Other!B6",
            "CF E2:E11 E2<>E1",
            "DV F2:F11 F2>Other!B1",
            "DV G2:G11 \$C\$6 | G1+10",
            "DV H4:H7 H4<>H3",
            "DV J2:J6 \$A\$1:\$A\$3",
            "DV K3:K4 SUM(\$B\$2:\$B\$3)>0",
            "DV L7:L9 L7>Other!\$B\$6",
        ),
        // Excel: E3 `E3<>#REF!`, F2 `F2>Other!B2`, G3 `#REF!+10`, H3 `H3<>#REF!`. zh-CN: Excel: E3 为 `E3<>#REF!`, F2 为 `F2>Other!B2`, G3 为
        // `#REF!+10`, H3 为 `H3<>#REF!`.
        Triple("Data", XlsxContract.ROW_COLUMN_OP_DELETE_ROWS, 3) to listOf(
            "CF D5:D7 D5>Other!B6",
            "CF E2:E9 E2<>E1",
            "DV F2:F9 F2>Other!B3",
            "DV G2:G9 \$C\$4 | G1+10",
            "DV H3:H5 H3<>H2",
            "DV J2:J4 \$A\$1:\$A\$2",
            "DV K3 SUM(\$B\$2:\$B\$2)>0",
            "DV L5:L7 L5>Other!\$B\$6",
        ),
        Triple("Data", XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 2) to listOf(
            "CF E6:E8 E6>Other!C6",
            "CF F2:F10 F2<>F1",
            "DV G2:G10 G2>Other!C2",
            "DV H2:H10 \$D\$5 | H1+10",
            "DV I4:I6 I4<>I3",
            "DV K2:K5 \$A\$1:\$A\$3",
            "DV L3:L4 SUM(\$C\$2:\$C\$3)>0",
            "DV M6:M8 M6>Other!\$B\$6",
        ),
        Triple("Data", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 2) to listOf(
            "CF C6:C8 C6>Other!B6",
            "CF D2:D10 D2<>D1",
            "DV E2:E10 E2>Other!B2",
            "DV F2:F10 \$B\$5 | F1+10",
            "DV G4:G6 G4<>G3",
            "DV I2:I5 \$A\$1:\$A\$3",
            "DV J3:J4 SUM(#REF!)>0",
            "DV K6:K8 K6>Other!\$B\$6",
        ),
        Triple("Data", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 7) to listOf(
            "CF D6:D8 D6>Other!B6",
            "CF E2:E10 E2<>E1",
            "DV F2:F10 F2>Other!B2",
            "DV G4:G6 G4<>G3",
            "DV I2:I5 \$A\$1:\$A\$3",
            "DV J3:J4 SUM(\$B\$2:\$B\$3)>0",
            "DV K6:K8 K6>Other!\$B\$6",
        ),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 1) to
            base(0 to "CF D6:D8 D6>Other!C6", 2 to "DV F2:F10 F2>Other!C2", 7 to "DV L6:L8 L6>Other!\$C\$6"),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 1) to
            base(0 to "CF D6:D8 D6>Other!A6", 2 to "DV F2:F10 F2>Other!A2", 7 to "DV L6:L8 L6>Other!\$A\$6"),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS, 2) to
            base(0 to "CF D6:D8 D6>Other!#REF!", 2 to "DV F2:F10 F2>Other!#REF!", 7 to "DV L6:L8 L6>Other!#REF!"),
        Triple("Other", XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 1) to
            base(0 to "CF D6:D8 D6>Other!B7", 2 to "DV F2:F10 F2>Other!B3", 7 to "DV L6:L8 L6>Other!\$B\$7"),
    )

    private fun check(format: String) {
        experiment(format).use { assertEquals("$format base", base, rules(it.workbook, it.view)) }
        val failures = ArrayList<String>()
        for ((op, expected) in ops) {
            val (sheet, kind, at) = op
            val actual = after(format, sheet, kind, at)
            if (actual != expected) failures += "$format $sheet $kind $at\n  expected $expected\n  actual   $actual"
        }
        assertEquals(failures.joinToString("\n"), 0, failures.size)
    }

    @Test
    fun `xls rules move as Excel moves them`() = check(XlsxContract.FORMAT_XLS)

    @Test
    fun `xlsx rules move as Excel moves them`() = check(XlsxContract.FORMAT_XLSX)

}
