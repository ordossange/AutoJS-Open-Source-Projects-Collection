package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.WorkbookEvaluatorProvider
import org.apache.poi.ss.formula.eval.StringValueEval
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream

/**
 * Roadmap Q180 (a), D371 / D372: the paths that read xls rule formulas through POI go through the plugin. Copies take
 * validations from `Validations` (offsets read and stored as offsets), the editor checks input with [RuleValidator]
 * (each rule evaluated against the box around its ranges), and inserting or deleting rows and columns moves the formulas
 * of xls conditional formats the way Excel does, the expected texts taken from Excel 2016 (where Excel splits a rule, the
 * one formula of most of its cells).
 * zh-CN: 路线图 Q180 (a), D371 / D372: 经 POI 读取 xls 规则公式的路径改走插件. 副本的数据有效性取自 `Validations` (按偏移读取与存储), 编辑器用
 * [RuleValidator] 检查输入 (每条规则按其区域的外接框求值), 插入或删除行列时 xls 条件格式的公式按 Excel 的方式移动, 期望文本取自 Excel 2016 (Excel
 * 拆分规则时取其多数单元格的那个公式).
 */
class XlsRulePathsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val cf = XlsxContract.RULE_CONDITIONAL_FORMAT

    private val dv = XlsxContract.RULE_VALIDATION

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun cells(editor: BookEditor, sheet: String?, json: String) =
        editor.setCells(options(XlsxContract.KEY_ENTRIES to json, XlsxContract.KEY_SHEET to sheet))

    private fun add(editor: BookEditor, kind: String, range: String, rule: String, sheet: String? = null) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule, XlsxContract.KEY_SHEET to sheet))

    private fun expression(formula: String) = """{"type":"expression","formula":"${formula.replace("\"", "\\\"")}","style":{"fill":"#00FF00"}}"""

    private fun rowColumn(editor: BookEditor, op: String, at: Int, sheet: String? = null) =
        RowColumnOps(editor).apply(options(XlsxContract.KEY_ROW_COLUMN_OP to op, XlsxContract.KEY_AT to at, XlsxContract.KEY_COUNT to 1, XlsxContract.KEY_SHEET to sheet))

    /** `range` and formula of each conditional format of [sheet], read now and after saving. zh-CN: [sheet] 中每个条件格式的 `range` 与公式, 当前读取与保存后读取. */
    private fun formats(editor: BookEditor, sheet: String): List<Pair<Any?, Any?>> {
        val now = summary(Rules.read(editor.view, editor.workbook, options(XlsxContract.KEY_RULE_KIND to cf, XlsxContract.KEY_SHEET to sheet)))
        val out = ByteArrayOutputStream()
        Saver.save(editor, XlsxContract.FORMAT_XLS, null, true, out, temp.newFolder(), null)
        val file = temp.newFile("shift-${System.nanoTime()}.xls").apply { writeBytes(out.toByteArray()) }
        val saved = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
            summary(Rules.read(book, (book as PoiBook).workbook, options(XlsxContract.KEY_RULE_KIND to cf, XlsxContract.KEY_SHEET to sheet)))
        }
        assertEquals("saved", now, saved)
        return now
    }

    private fun summary(entries: List<Map<String, Any?>>): List<Pair<Any?, Any?>> = entries.map { entry ->
        entry["range"] to (entry["rule"] as Map<*, *>)["formula"]
    }

    /** The workbook of Excel's experiment: two rules on Data!A2:A10, one on Data!D6:D8 reading Other. zh-CN: Excel 实验用的工作簿. */
    private fun experiment(): BookEditor = BookEditor.create(XlsxContract.FORMAT_XLS).also { editor ->
        editor.workbook.createSheet("Data")
        editor.workbook.createSheet("Other")
        cells(editor, "Data", """[{"ref":"A1","v":1}]""")
        add(editor, cf, "A2:A10", expression("A2<>A1"), "Data")
        add(editor, cf, "A2:A10", expression("AND(A2>${'$'}C${'$'}5,SUM(B2:B3)>0,A${'$'}2>0)"), "Data")
        add(editor, cf, "D6:D8", expression("D6>Other!B6"), "Data")
    }

    @Test
    fun `inserting a row above xls conditional formats moves their formulas as Excel does`() {
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 2, "Data")
            // Excel: A3 `A3<>A1`, A4:A11 `A4<>A3` (POI moved the area offsets to SUM(B3:B5) and the other sheet to #REF!).
            // zh-CN: Excel: A3 为 `A3<>A1`, A4:A11 为 `A4<>A3` (POI 把区域偏移移成 SUM(B3:B5), 把其他工作表移成 #REF!).
            assertEquals(
                listOf(
                    "A3:A11" to "A3<>A2",
                    "A3:A11" to "AND(A3>${'$'}C${'$'}6,SUM(B3:B4)>0,A${'$'}3>0)",
                    "D7:D9" to "D7>Other!B6",
                ),
                formats(editor, "Data"),
            )
        }
    }

    @Test
    fun `inserting a row inside xls conditional formats keeps what most cells get`() {
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 5, "Data")
            // Excel: A6 `A6<>A4` and A4:A5 `SUM(B4:B6)`, the other cells keep the formula with ${'$'}C${'$'}6.
            // zh-CN: Excel: A6 为 `A6<>A4`, A4:A5 为 `SUM(B4:B6)`, 其余单元格保持公式并使用 ${'$'}C${'$'}6.
            assertEquals(
                listOf(
                    "A2:A11" to "A2<>A1",
                    "A2:A11" to "AND(A2>${'$'}C${'$'}6,SUM(B2:B3)>0,A${'$'}2>0)",
                    "D7:D9" to "D7>Other!B6",
                ),
                formats(editor, "Data"),
            )
        }
    }

    @Test
    fun `deleting a row of xls conditional formats moves their formulas as Excel does`() {
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_DELETE_ROWS, 3, "Data")
            // Excel: A2 `SUM(B2:B2)`, A3 `A3<>#REF!`, A4:A9 `A4<>A3` with ${'$'}C${'$'}4. zh-CN: Excel: A2 为 `SUM(B2:B2)`, A3 为 `A3<>#REF!`, A4:A9 为 `A4<>A3` 并使用 ${'$'}C${'$'}4.
            assertEquals(
                listOf(
                    "A2:A9" to "A2<>A1",
                    "A2:A9" to "AND(A2>${'$'}C${'$'}4,SUM(B2:B3)>0,A${'$'}2>0)",
                    "D5:D7" to "D5>Other!B6",
                ),
                formats(editor, "Data"),
            )
        }
    }

    @Test
    fun `inserting a column before xls conditional formats moves their formulas`() {
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 1, "Data")
            // Excel writes `E6>Other!C6`: inserting columns in the sheet of a rule keeps the column offset of references to
            // other sheets, and the plugin follows it (Q213 (b), D406). zh-CN: Excel 写成 `E6>Other!C6`: 在规则所在工作表插入列时保持指向
            // 其他工作表的引用的列偏移, 插件照此处理 (Q213 (b), D406).
            assertEquals(
                listOf(
                    "B2:B10" to "B2<>B1",
                    "B2:B10" to "AND(B2>${'$'}D${'$'}5,SUM(C2:C3)>0,B${'$'}2>0)",
                    "E6:E8" to "E6>Other!C6",
                ),
                formats(editor, "Data"),
            )
        }
    }

    @Test
    fun `moving the cells of another sheet moves the references to them`() {
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 1, "Other")
            assertEquals("D6>Other!B7", formats(editor, "Data")[2].second)
        }
        experiment().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 1, "Other")
            assertEquals("D6>Other!C6", formats(editor, "Data")[2].second)
            // The rules reading only Data stay as they were. zh-CN: 只读取 Data 的规则保持不变.
            assertEquals("A2<>A1", formats(editor, "Data")[0].second)
        }
    }

    @Test
    fun `xls conditional formats keep the cells they compare across row and column moves`() {
        fun book(): BookEditor = BookEditor.create(XlsxContract.FORMAT_XLS).also { editor ->
            editor.workbook.createSheet("Other")
            add(editor, cf, "C2:C5", expression("C2>A2"))
            add(editor, cf, "F8:F9", expression("F8>F2"))
            add(editor, cf, "H2:H3", expression("H2>Other!B2"))
            add(editor, cf, "J2:J3", expression("J2>${'$'}A${'$'}1"))
        }
        val sheet = BookEditor.create(XlsxContract.FORMAT_XLS).use { it.workbook.getSheetName(0) }
        // Expected texts from Excel, inserting columns keeping the column offset of references to other sheets (Q213 (b)).
        // zh-CN: 期望文本取自 Excel, 插入列时保持指向其他工作表的引用的列偏移 (Q213 (b)).
        book().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS, 2, sheet)
            assertEquals(
                listOf("D2:D5" to "D2>A2", "G8:G9" to "G8>G2", "I2:I3" to "I2>Other!C2", "K2:K3" to "K2>${'$'}A${'$'}1"),
                formats(editor, sheet),
            )
        }
        book().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 5, sheet)
            assertEquals(
                listOf("C2:C6" to "C2>A2", "F9:F10" to "F9>F2", "H2:H3" to "H2>Other!B2", "J2:J3" to "J2>${'$'}A${'$'}1"),
                formats(editor, sheet),
            )
        }
        book().use { editor ->
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_INSERT_ROWS, 1, sheet)
            assertEquals(
                listOf("C3:C6" to "C3>A3", "F9:F10" to "F9>F3", "H3:H4" to "H3>Other!B2", "J3:J4" to "J3>${'$'}A${'$'}2"),
                formats(editor, sheet),
            )
        }
        book().use { editor ->
            // The cell every rule cell compares with is deleted. zh-CN: 所有规则单元格比较的单元格被删除.
            rowColumn(editor, XlsxContract.ROW_COLUMN_OP_DELETE_ROWS, 1, sheet)
            assertEquals(
                listOf("C1:C4" to "C1>A1", "F7:F8" to "F7>F1", "H1:H2" to "H1>Other!B2", "J1:J2" to "J1>#REF!"),
                formats(editor, sheet),
            )
        }
    }

    /** Formulas of the validations of each sheet of [book] as the plugin reads them. zh-CN: 插件读取的 [book] 各工作表的有效性公式. */
    private fun validations(book: Workbook): List<Pair<String, List<String>>> {
        val limits = if (book is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
        return (0 until book.numberOfSheets).flatMap { i ->
            Validations.list(book, book.getSheetAt(i), limits).map { it.rawRange to it.rule.formulas }
        }
    }

    @Test
    fun `copies take the validations of an xls source as the plugin reads them`() {
        BookEditor.create(XlsxContract.FORMAT_XLS).use { editor ->
            add(editor, dv, "B2:B5", """{"type":"custom","formula":"ISNUMBER(B2)"}""")
            add(editor, dv, "C2:C5 E2:E5", """{"type":"custom","formula":"C2>D2"}""")
            add(editor, dv, "F2:F5", """{"type":"whole","operator":"between","min":"=A2","max":"=${'$'}A${'$'}1"}""")
            val expected = listOf(
                "B2:B5" to listOf("ISNUMBER(B2)"),
                "C2:C5 E2:E5" to listOf("C2>D2"),
                "F2:F5" to listOf("A2", "${'$'}A${'$'}1"),
            )
            assertEquals(expected, validations(editor.workbook))
            // POI read these from the block the sheet loaded with (empty here) and rendered the offsets as references.
            // zh-CN: POI 从工作表加载时的块读取 (此处为空), 并把偏移输出为引用.
            for (toXls in listOf(true, false)) {
                val warnings = ArrayList<String>()
                WorkbookCopier.copy(editor.workbook, toXls, warnings).use { copy ->
                    assertEquals("toXls=$toXls", expected, validations(copy))
                    assertEquals("toXls=$toXls", emptyList<String>(), warnings)
                }
            }
            val combined = WorkbookCopier.start(true, ArrayList()).apply { add(editor.workbook) }.finish()
            combined.use { assertEquals(expected, validations(it)) }
        }
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            add(editor, dv, "C2:C5", """{"type":"custom","formula":"C2>D2"}""")
            WorkbookCopier.copy(editor.workbook, true, ArrayList()).use { copy ->
                assertEquals(listOf("C2:C5" to listOf("C2>D2")), validations(copy))
            }
        }
    }

    @Test
    fun `the editor checks xls input against each rule as Excel does`() {
        BookEditor.create(XlsxContract.FORMAT_XLS).use { editor ->
            cells(editor, null, """[{"ref":"B2","v":1},{"ref":"B3","v":3},{"ref":"D5","v":5},{"ref":"D6","v":1},
                {"ref":"E1","v":5},{"ref":"E2","v":20},{"ref":"F1","v":"a"},{"ref":"F2","v":"c"},
                {"ref":"G2","v":5},{"ref":"H2","v":1},{"ref":"G3","v":1},{"ref":"H3","v":5}]""")
            // POI alone evaluated D5 and D6 as B2 and B3. zh-CN: 单用 POI 时 D5 与 D6 按 B2 与 B3 求值.
            add(editor, dv, "D5:D6 B2:B3", """{"type":"custom","formula":"B2>2"}""")
            add(editor, dv, "E1:E3", """{"type":"whole","operator":"between","min":1,"max":10}""")
            add(editor, dv, "F1:F3", """{"type":"list","values":["a","b"]}""")
            add(editor, dv, "G2:G4", """{"type":"custom","formula":"G2>H2"}""")
            val evaluator = editor.workbook.creationHelper.createFormulaEvaluator() as WorkbookEvaluatorProvider
            val validator = RuleValidator(editor.workbook, evaluator)
            val name = editor.workbook.getSheetName(0)
            fun valid(ref: String) = validator.isValidCell(CellReference(name, CellReference(ref).row, CellReference(ref).col.toInt(), false, false))
            assertEquals(listOf(false, true, true, false), listOf("B2", "B3", "D5", "D6").map { valid(it) })
            assertEquals(listOf(true, false), listOf("E1", "E2").map { valid(it) })
            assertEquals(listOf(true, false), listOf("F1", "F2").map { valid(it) })
            assertEquals(listOf(true, false), listOf("G2", "G3").map { valid(it) })
            assertEquals(listOf("a", "b"), validator.getValidationValuesForCell(CellReference(name, 0, 5, false, false))?.map { (it as StringValueEval).stringValue })
        }
    }

}
