package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.record.DVRecord
import org.apache.poi.hssf.record.aggregates.DataValidityTable
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.PatternFormatting
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Relative references in the formulas of xls conditional formats and validations (Q144 (a), D321 - D323): the plugin
 * stores the tokens Excel stores, reads back the text it was given and what Excel wrote, reads a file of 1.0.0 as
 * Excel shows it, anchors a rule of several ranges at the top-left corner of their box, keeps whole rows and columns,
 * references to other sheets and the other members of a validation, and the viewer evaluates each range as Excel does.
 *
 * `excel-rules.xls` next to this class was written by Excel 16 through its object model: Sheet1 holds `row + column`
 * (1-based) in A1:T12; conditional formats B2:B11 `MOD(B2,2)=0`, C3:C6 `B2>0`, E2:E5 greater than `$A$1+E$1+$A2`,
 * G2:G5 `SUM(A:A)+SUM(2:2)>0`, D5:D7 F2:F3 `D5>1` and H2:H3 J5:J7 `$A2>1` (each entered at the first cell of its first
 * range); validations Q2:Q6 custom `ISNUMBER(Q2)`, K2:K6 list `$T$2:$T$4`, L3:L6 custom `L2<>""`, M5:M7 O2:O3 custom
 * `M5>0` (entered at M5), P2:P4 whole number between `$A$1` and `P1`, S5:S7 list `T2:T4`. Excel's own save as xls drops
 * a rule that refers to another sheet, so the file has none (D323).
 *
 * zh-CN: xls 条件格式与有效性公式中的相对引用 (Q144 (a), D321 - D323): 插件存储与 Excel 相同的记号, 读回给定的文本与 Excel 写入的内容,
 * 按 Excel 的显示读取 1.0.0 的文件, 多区域规则锚定在外接框左上角, 保留整行整列, 跨表引用与有效性的其他成员, 查看器按 Excel 的方式求值每个
 * 区域.
 *
 * 本类旁边的 `excel-rules.xls` 由 Excel 16 经对象模型写出: Sheet1 的 A1:T12 为 `行 + 列` (1 基); 条件格式 B2:B11 `MOD(B2,2)=0`,
 * C3:C6 `B2>0`, E2:E5 大于 `$A$1+E$1+$A2`, G2:G5 `SUM(A:A)+SUM(2:2)>0`, D5:D7 F2:F3 `D5>1` 与 H2:H3 J5:J7 `$A2>1` (都在第一个区域
 * 的首个单元格输入); 有效性 Q2:Q6 自定义 `ISNUMBER(Q2)`, K2:K6 列表 `$T$2:$T$4`, L3:L6 自定义 `L2<>""`, M5:M7 O2:O3 自定义 `M5>0`
 * (在 M5 输入), P2:P4 整数介于 `$A$1` 与 `P1`, S5:S7 列表 `T2:T4`. Excel 自己另存为 xls 时会去掉引用其他工作表的规则, 因此文件中没有这类
 * 规则 (D323).
 */
class XlsRuleFormulasTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private val cf = XlsxContract.RULE_CONDITIONAL_FORMAT

    private val dv = XlsxContract.RULE_VALIDATION

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun open(file: File): Book = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name))

    private fun file(bytes: ByteArray) = temp.newFile("rules-${++files}.xls").apply { writeBytes(bytes) }

    private fun reopen(editor: BookEditor): Book {
        val out = ByteArrayOutputStream()
        Saver.save(editor, XlsxContract.FORMAT_XLS, null, true, out, temp.newFolder(), null)
        return open(file(out.toByteArray()))
    }

    private fun write(workbook: HSSFWorkbook): File = file(ByteArrayOutputStream().also { workbook.write(it) }.toByteArray())

    /** An xls of Sheet1 and Sheet2, each holding `row + column` (1-based) in A1:T12. zh-CN: 含 Sheet1 与 Sheet2 的 xls, A1:T12 为 `行 + 列`. */
    private fun blank(): File = HSSFWorkbook().use { workbook ->
        for (name in listOf("Sheet1", "Sheet2")) {
            val sheet = workbook.createSheet(name)
            for (r in 0 until 12) {
                val row = sheet.createRow(r)
                for (c in 0 until 20) row.createCell(c).setCellValue((r + c + 2).toDouble())
            }
        }
        write(workbook)
    }

    private fun excel(): File = file(javaClass.getResourceAsStream("excel-rules.xls")!!.use { it.readBytes() })

    private fun add(editor: BookEditor, kind: String, range: String, rule: String) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule))

    private fun read(book: Book, kind: String): List<Map<String, Any?>> =
        Rules.read(book, (book as PoiBook).workbook, options(XlsxContract.KEY_RULE_KIND to kind))

    private fun read(editor: BookEditor, kind: String): List<Map<String, Any?>> =
        Rules.read(editor.view, editor.workbook, options(XlsxContract.KEY_RULE_KIND to kind))

    /** Each rule as its range and its formula members. zh-CN: 每条规则表示为其区域与公式成员. */
    private fun formulas(entries: List<Map<String, Any?>>): List<Pair<Any?, List<Any?>>> = entries.map { entry ->
        val rule = entry["rule"] as Map<*, *>
        entry["range"] to listOf("formula", "value", "value2", "min", "max").mapNotNull { rule[it] }
    }

    private fun sheet(editor: BookEditor) = editor.workbook.getSheetAt(0) as HSSFSheet

    private fun validations(sheet: HSSFSheet): List<DVRecord> {
        val table = sheet.sheet.records.firstOrNull { it is DataValidityTable } as DataValidityTable? ?: return emptyList()
        return ArrayList<DVRecord>().also { records -> table.visitContainedRecords { if (it is DVRecord) records += it } }
    }

    /** The references of [ptgs] as `RefNPtg(65535R,255R)`: row, column, R relative, A absolute. zh-CN: [ptgs] 中的引用. */
    private fun refs(ptgs: Array<Ptg>?): List<String> = ptgs.orEmpty().mapNotNull { ptg ->
        fun flag(relative: Boolean) = if (relative) "R" else "A"
        when (ptg) {
            is RefPtgBase -> "${ptg.javaClass.simpleName}(${ptg.row}${flag(ptg.isRowRelative)},${ptg.column}${flag(ptg.isColRelative)})"
            is AreaPtgBase -> "${ptg.javaClass.simpleName}(${ptg.firstRow}${flag(ptg.isFirstRowRelative)},${ptg.firstColumn}${flag(ptg.isFirstColRelative)}:" +
                "${ptg.lastRow}${flag(ptg.isLastRowRelative)},${ptg.lastColumn}${flag(ptg.isLastColRelative)})"
            else -> null
        }
    }

    private val fill = """"style":{"fill":"#FF0000"}"""

    /** The rules of `excel-rules.xls` as the plugin takes them. zh-CN: 插件接收的 `excel-rules.xls` 规则. */
    private val excelFormats = listOf(
        "B2:B11" to """{"type":"expression","formula":"MOD(B2,2)=0",$fill}""",
        "C3:C6" to """{"type":"expression","formula":"B2>0",$fill}""",
        "E2:E5" to "{\"type\":\"cellIs\",\"operator\":\"gt\",\"value\":\"=\$A\$1+E\$1+\$A2\",$fill}",
        "G2:G5" to """{"type":"expression","formula":"SUM(A:A)+SUM(2:2)>0",$fill}""",
        "D5:D7 F2:F3" to """{"type":"expression","formula":"D2>1",$fill}""",
        "H2:H3 J5:J7" to "{\"type\":\"expression\",\"formula\":\"\$A2>1\",$fill}",
    )

    private val excelValidations = listOf(
        "Q2:Q6" to """{"type":"custom","formula":"ISNUMBER(Q2)"}""",
        "K2:K6" to "{\"type\":\"list\",\"formula\":\"\$T\$2:\$T\$4\"}",
        "L3:L6" to """{"type":"custom","formula":"L2<>\"\""}""",
        "M5:M7 O2:O3" to """{"type":"custom","formula":"M2>0"}""",
        "P2:P4" to "{\"type\":\"whole\",\"operator\":\"between\",\"min\":\"=\$A\$1\",\"max\":\"=P1\"}",
        "S5:S7" to """{"type":"list","formula":"T2:T4"}""",
    )

    /** What the rules of `excel-rules.xls` read back as: the texts Excel shows. zh-CN: `excel-rules.xls` 的规则读回的内容, 即 Excel 显示的文本. */
    private val excelFormatTexts = listOf(
        "B2:B11" to listOf("MOD(B2,2)=0"),
        "C3:C6" to listOf("B2>0"),
        "E2:E5" to listOf("=\$A\$1+E\$1+\$A2"),
        // A whole row reads back as POI writes it. zh-CN: 整行按 POI 的写法读回.
        "G2:G5" to listOf("SUM(A:A)+SUM(\$A2:\$IV2)>0"),
        // Both are anchored at the top-left corner of the box of the ranges (D322). zh-CN: 都锚定在区域外接框的左上角 (D322).
        "D5:D7 F2:F3" to listOf("D2>1"),
        "H2:H3 J5:J7" to listOf("\$A2>1"),
    )

    private val excelValidationTexts = listOf(
        "Q2:Q6" to listOf("ISNUMBER(Q2)"),
        "K2:K6" to listOf("\$T\$2:\$T\$4"),
        "L3:L6" to listOf("L2<>\"\""),
        "M5:M7 O2:O3" to listOf("M2>0"),
        "P2:P4" to listOf("=\$A\$1", "=P1"),
        "S5:S7" to listOf("T2:T4"),
    )

    @Test
    fun `the plugin stores the references Excel stores`() {
        val excel = HSSFWorkbook(excel().inputStream())
        val excelSheet = excel.getSheetAt(0)
        BookEditor.of(open(blank())).use { editor ->
            excelFormats.forEach { (range, rule) -> add(editor, cf, range, rule) }
            excelValidations.forEach { (range, rule) -> add(editor, dv, range, rule) }
            val sheet = sheet(editor)
            assertEquals(excelSheet.sheetConditionalFormatting.numConditionalFormattings, sheet.sheetConditionalFormatting.numConditionalFormattings)
            for (i in excelFormats.indices) {
                val expected = XlsRuleFormulas.formatting(excelSheet, i).getRule(0)
                val actual = XlsRuleFormulas.formatting(sheet, i).getRule(0)
                assertEquals(excelFormats[i].first, refs(expected.parsedExpression1), refs(actual.parsedExpression1))
                assertEquals(excelFormats[i].first, refs(expected.parsedExpression2), refs(actual.parsedExpression2))
            }
            // Relative 2D references are offsets in RefN / AreaN tokens, absolute ones keep the cell.
            // zh-CN: 相对二维引用是 RefN / AreaN 记号中的偏移, 绝对引用保留单元格本身.
            assertEquals(listOf("RefNPtg(65535R,255R)"), refs(XlsRuleFormulas.formatting(sheet, 1).getRule(0).parsedExpression1))
            assertEquals(listOf("RefPtg(0A,0A)", "RefNPtg(0A,0R)", "RefNPtg(0R,0A)"), refs(XlsRuleFormulas.formatting(sheet, 2).getRule(0).parsedExpression1))
            assertEquals(listOf("AreaNPtg(0A,250R:65535A,250R)", "AreaNPtg(0R,0A:0R,255A)"), refs(XlsRuleFormulas.formatting(sheet, 3).getRule(0).parsedExpression1))
            fun byRange(records: List<DVRecord>) = records.associateBy { record -> record.cellRangeAddress.cellRangeAddresses.joinToString(" ") { it.formatAsString() } }
            val expected = byRange(validations(excelSheet as HSSFSheet))
            val actual = byRange(validations(sheet))
            assertEquals(expected.keys, actual.keys)
            for ((range, record) in expected) {
                assertEquals(range, refs(record.formula1), refs(actual.getValue(range).formula1))
                assertEquals(range, refs(record.formula2), refs(actual.getValue(range).formula2))
            }
            assertEquals(listOf("AreaNPtg(65533R,1R:65535R,1R)"), refs(actual.getValue("S5:S7").formula1))
            assertEquals(excelFormatTexts, formulas(read(editor, cf)))
            assertEquals(excelValidationTexts, formulas(read(editor, dv)))
            assertEquals(excelFormatTexts, reopen(editor).use { formulas(read(it, cf)) })
            assertEquals(excelValidationTexts, reopen(editor).use { formulas(read(it, dv)) })
        }
    }

    @Test
    fun `rules written by Excel read back as Excel shows them and stay when rules are added`() {
        BookEditor.of(open(excel())).use { editor ->
            assertEquals(excelFormatTexts, formulas(read(editor, cf)))
            assertEquals(excelValidationTexts, formulas(read(editor, dv)))
            // Inserting at priority 1 rebuilds the list of the sheet; the other rules keep their stored formulas.
            // zh-CN: 在优先级 1 插入会重建工作表的规则列表; 其他规则保留其已存储的公式.
            add(editor, cf, "R2:R4", """{"type":"expression","formula":"R1<>R2","priority":1,$fill}""")
            add(editor, dv, "A12", """{"type":"custom","formula":"A11>0"}""")
            val formats = reopen(editor).use { formulas(read(it, cf)) }
            assertEquals(listOf("R2:R4" to listOf("R1<>R2")) + excelFormatTexts, formats)
            val validations = reopen(editor).use { formulas(read(it, dv)) }
            assertEquals(excelValidationTexts + ("A12" to listOf("A11>0")), validations)
        }
    }

    @Test
    fun `a file of 1_0_0 reads back as Excel and LibreOffice show it`() {
        // 1.0.0 stored the tokens POI parses: the cell itself with relative flags, which is read as an offset (D321).
        // zh-CN: 1.0.0 存储 POI 解析出的记号: 单元格本身加相对标志, 按偏移读取 (D321).
        val file = HSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val formatting = sheet.sheetConditionalFormatting
            val rule = formatting.createConditionalFormattingRule("MOD(B2,2)=0")
            rule.createPatternFormatting().apply {
                fillBackgroundColor = IndexedColors.RED.index
                fillPattern = PatternFormatting.SOLID_FOREGROUND
            }
            formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B2:B11")), rule)
            val helper = sheet.dataValidationHelper
            sheet.addValidationData(helper.createValidation(helper.createCustomConstraint("ISNUMBER(Q2)"), CellRangeAddressList(1, 5, 16, 16)))
            for (r in 0 until 12) sheet.createRow(r).createCell(1).setCellValue((r + 1).toDouble())
            write(workbook)
        }
        open(file).use { book ->
            assertEquals(listOf("B2:B11" to listOf("MOD(C3,2)=0")), formulas(read(book, cf)))
            assertEquals(listOf("Q2:Q6" to listOf("ISNUMBER(AG3)")), formulas(read(book, dv)))
            // The viewer shows the same: B3 (3) looks at the empty C4, so MOD(0,2)=0 holds. zh-CN: 查看器的显示相同: B3 (3) 看的是空的 C4, 因此成立.
            val workbook = (book as PoiBook).workbook
            val rules = RuleEvaluator(workbook, book.limits)
            assertNotNull(rules.evaluate(workbook.getSheetAt(0), 3, 2))
        }
    }

    @Test
    fun `cutting cells out of a rule keeps what its formula refers to`() {
        BookEditor.of(open(blank())).use { editor ->
            add(editor, cf, "B2:B11", """{"type":"expression","formula":"MOD(B2,2)=0",$fill}""")
            add(editor, dv, "C2:C11", """{"type":"custom","formula":"B2>C2"}""")
            Rules.clear(editor, options(XlsxContract.KEY_RANGE to "B2:C3"))
            // The tokens are offsets, so the text follows the new top-left corner (D322). zh-CN: 记号是偏移, 文本随新的左上角变化 (D322).
            assertEquals(listOf("B4:B11" to listOf("MOD(B4,2)=0")), reopen(editor).use { formulas(read(it, cf)) })
            assertEquals(listOf("C4:C11" to listOf("B4>C4")), reopen(editor).use { formulas(read(it, dv)) })
        }
    }

    @Test
    fun `references to other sheets keep their offsets and absolute cells`() {
        BookEditor.of(open(blank())).use { editor ->
            add(editor, cf, "H2:H5", """{"type":"expression","formula":"Sheet2!H2>0",$fill}""")
            add(editor, cf, "I2:I5", "{\"type\":\"expression\",\"formula\":\"Sheet2!\$I\$2+Sheet2!I1:J2>0\",$fill}")
            add(editor, dv, "N2:N4", """{"type":"custom","formula":"Sheet2!M1>0"}""")
            val sheet = sheet(editor)
            assertEquals(listOf("Ref3DPtg(0R,0R)"), refs(XlsRuleFormulas.formatting(sheet, 0).getRule(0).parsedExpression1))
            assertEquals(listOf("Ref3DPtg(1A,8A)", "Area3DPtg(65535R,0R:0R,1R)"), refs(XlsRuleFormulas.formatting(sheet, 1).getRule(0).parsedExpression1))
            assertEquals(listOf("Ref3DPtg(65535R,255R)"), refs(validations(sheet).single().formula1))
            assertEquals(
                listOf("H2:H5" to listOf("Sheet2!H2>0"), "I2:I5" to listOf("Sheet2!\$I\$2+Sheet2!I1:J2>0")),
                reopen(editor).use { formulas(read(it, cf)) },
            )
            assertEquals(listOf("N2:N4" to listOf("Sheet2!M1>0")), reopen(editor).use { formulas(read(it, dv)) })
        }
    }

    @Test
    fun `a validation keeps its other members when its formulas are stored`() {
        BookEditor.of(open(blank())).use { editor ->
            add(
                editor, dv, "S5:S7",
                """{"type":"list","formula":"T2:T4","showDropdown":false,"allowBlank":false,""" +
                    """"prompt":{"title":"Pick","text":"From the column to the right"},"error":{"title":"Oops","text":"Not listed","style":"warning"}}""",
            )
            add(editor, dv, "U2:U3", """{"type":"list","values":["a","b"]}""")
            val rules = reopen(editor).use { read(it, dv) }.map { it["rule"] as Map<*, *> }
            assertEquals("T2:T4", rules[0]["formula"])
            assertEquals(false, rules[0]["showDropdown"])
            assertEquals(false, rules[0]["allowBlank"])
            assertEquals(mapOf("title" to "Pick", "text" to "From the column to the right"), rules[0]["prompt"])
            assertEquals(mapOf("title" to "Oops", "text" to "Not listed", "style" to "warning"), rules[0]["error"])
            assertEquals(listOf("a", "b"), rules[1]["values"])
        }
        // A record without relative references is kept as POI built it. zh-CN: 没有相对引用的记录保持 POI 建立时的样子.
        HSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val helper = sheet.dataValidationHelper
            sheet.addValidationData(helper.createValidation(helper.createFormulaListConstraint("\$A\$1:\$A\$3"), CellRangeAddressList(1, 3, 1, 1)))
            val record = validations(sheet).single()
            assertSame(record, XlsRuleFormulas.storeValidation(record))
        }
    }

    @Test
    fun `the viewer evaluates each range of an xls rule from its own cells`() {
        BookEditor.of(open(blank())).use { editor ->
            // B holds 3 - 13 from B1, so B2 = 4 and C3 looks at B2. zh-CN: B 列自 B1 起为 3 - 13, 因此 B2 = 4, C3 看 B2.
            add(editor, cf, "B2:B11", """{"type":"expression","formula":"MOD(B2,2)=0",$fill}""")
            add(editor, cf, "C3:C6", """{"type":"expression","formula":"B2>5",$fill}""")
            // D5 = 9, D6 = 10, F2 = 8, F3 = 9: the rule asks each cell itself. zh-CN: 规则检查每个单元格本身.
            add(editor, cf, "D5:D6 F2:F3", """{"type":"expression","formula":"D2>8",$fill}""")
            val sheet = sheet(editor)
            val rules = RuleEvaluator(editor.workbook, editor.limits)
            assertEquals(listOf(true, false, true, false), (2..5).map { rules.evaluate(sheet, it, 2) != null })
            assertEquals(listOf(false, false, true, true), (3..6).map { rules.evaluate(sheet, it, 3) != null })
            assertEquals(listOf(true, true), (5..6).map { rules.evaluate(sheet, it, 4) != null })
            assertEquals(listOf(false, true), (2..3).map { rules.evaluate(sheet, it, 6) != null })
        }
        open(excel()).use { book ->
            val workbook = (book as PoiBook).workbook
            // Excel leaves the pattern of the fill unset, which the plugin reads as no fill (Q181); set it so the look shows.
            // zh-CN: Excel 不设置填充的图案, 插件将其读作无填充 (Q181); 此处设置它, 以便显示效果.
            workbook.getSheetAt(0).sheetConditionalFormatting.getConditionalFormattingAt(0).getRule(0).patternFormatting!!.fillPattern = PatternFormatting.SOLID_FOREGROUND
            val rules = RuleEvaluator(workbook, book.limits)
            // B2 = 4, B3 = 5. zh-CN: B2 = 4, B3 = 5.
            assertNotNull(rules.evaluate(workbook.getSheetAt(0), 2, 2))
            assertNull(rules.evaluate(workbook.getSheetAt(0), 3, 2))
        }
    }

}
