package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream

/**
 * Roadmap Q179 (a), D370: the formulas of xlsx rules follow the top-left corner of their ranges. `clearRules` moves the
 * relative references when it cuts the corner away (conditional formats and validations, absolute, mixed, whole column
 * and cross-sheet references), and the viewer evaluates each range of a rule with more than one range against the box
 * around all of them, as Excel does, while rules that compare all ranges stay whole.
 * zh-CN: 路线图 Q179 (a), D370: xlsx 规则的公式跟随其区域的左上角. `clearRules` 截掉左上角时移动相对引用 (条件格式与数据有效性, 绝对, 混合,
 * 整列与跨表引用); 查看器对有多个区域的规则按全部区域的外接框求值每个区域, 与 Excel 一致, 比较全部区域的规则保持整体.
 */
class XlsxRuleFormulasTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val cf = XlsxContract.RULE_CONDITIONAL_FORMAT

    private val dv = XlsxContract.RULE_VALIDATION

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun numbers(editor: BookEditor, column: String, values: List<Number>, from: Int = 1) {
        val entries = values.withIndex().joinToString(",", "[", "]") { (i, v) -> """{"ref":"$column${i + from}","v":$v}""" }
        editor.setCells(options(XlsxContract.KEY_ENTRIES to entries))
    }

    private fun add(editor: BookEditor, kind: String, range: String, rule: String) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule))

    private fun clear(editor: BookEditor, range: String, kind: String? = null): Int =
        Rules.clear(editor, options(XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE_KIND to kind))

    private fun read(editor: BookEditor, kind: String): List<Map<String, Any?>> =
        Rules.read(editor.view, editor.workbook, options(XlsxContract.KEY_RULE_KIND to kind))

    private fun reread(editor: BookEditor, kind: String): List<Map<String, Any?>> {
        val out = ByteArrayOutputStream()
        Saver.save(editor, XlsxContract.FORMAT_XLSX, null, true, out, temp.newFolder(), null)
        val file = temp.newFile("rules-${System.nanoTime()}.xlsx").apply { writeBytes(out.toByteArray()) }
        return BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
            Rules.read(book, (book as PoiBook).workbook, options(XlsxContract.KEY_RULE_KIND to kind))
        }
    }

    /** `range` and the formulas of each rule. zh-CN: 每条规则的 `range` 与公式. */
    private fun summary(entries: List<Map<String, Any?>>): List<Pair<Any?, Any?>> = entries.map { entry ->
        val rule = entry["rule"] as Map<*, *>
        entry["range"] to (rule["formula"] ?: rule["value"] ?: rule["min"] ?: rule["values"])
    }

    @Test
    fun `clearRules moves the relative references of xlsx conditional formats with the corner`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.workbook.createSheet("Data")
            numbers(editor, "B", (1..10).toList(), from = 2)
            add(editor, cf, "B2:B11", """{"type":"expression","formula":"MOD(B2,2)=0","style":{"fill":"#00FF00"}}""")
            add(editor, cf, "C2:C11", """{"type":"expression","formula":"AND(${'$'}C2>${'$'}D${'$'}1,C${'$'}2<1,COUNTIF(C:C,C2)>1,Data!C2>0)","style":{"fill":"#00FF00"}}""")
            add(editor, cf, "E2:G5", """{"type":"expression","formula":"F2>0","style":{"fill":"#00FF00"}}""")
            add(editor, cf, "H2:H5", """{"type":"expression","formula":"H2>0","style":{"fill":"#00FF00"}}""")
            assertEquals(4, clear(editor, "B2:C3 E2:E5 H5"))
            val expected = listOf(
                "B4:B11" to "MOD(B4,2)=0",
                "C4:C11" to "AND(${'$'}C4>${'$'}D${'$'}1,C${'$'}2<1,COUNTIF(C:C,C4)>1,Data!C4>0)",
                "F2:G5" to "G2>0",
                // The corner stays, so does the text. zh-CN: 左上角不变, 文本也不变.
                "H2:H4" to "H2>0",
            )
            assertEquals(expected, summary(read(editor, cf)))
            assertEquals(expected, summary(reread(editor, cf)))
            // The cut rule still marks the even numbers. zh-CN: 截过的规则仍标出偶数.
            val sheet = editor.workbook.getSheetAt(0)
            val rules = RuleEvaluator(editor.workbook, editor.limits)
            assertEquals(listOf(null, 0x00FF00, null, 0x00FF00), (4..7).map { rules.evaluate(sheet, it, 2)?.style?.fill })
        }
    }

    @Test
    fun `clearRules moves the relative references of xlsx validations with the corner`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            add(editor, dv, "B2:B11", """{"type":"custom","formula":"ISNUMBER(B2)"}""")
            add(editor, dv, "C2:C11", """{"type":"list","formula":"=${'$'}T${'$'}2:${'$'}T${'$'}4"}""")
            add(editor, dv, "D2:D11", """{"type":"whole","operator":"between","min":"=A2","max":"=${'$'}A${'$'}1"}""")
            assertEquals(3, clear(editor, "B2:D3"))
            val formulas = read(editor, dv).map { entry ->
                val rule = entry["rule"] as Map<*, *>
                entry["range"] to listOf(rule["formula"] ?: rule["min"], rule["max"])
            }
            assertEquals(
                listOf(
                    "B4:B11" to listOf("ISNUMBER(B4)", null),
                    "C4:C11" to listOf("${'$'}T${'$'}2:${'$'}T${'$'}4", null),
                    "D4:D11" to listOf("=A4", "=${'$'}A${'$'}1"),
                ),
                formulas,
            )
        }
    }

    @Test
    fun `the viewer evaluates each range of an xlsx rule against the box around all ranges`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "B", listOf(1, 3), from = 2)
            numbers(editor, "D", listOf(5, 1), from = 5)
            numbers(editor, "F", listOf(1, 1), from = 1)
            numbers(editor, "H", listOf(2, 3), from = 1)
            // Excel reads D5 as D5 and D6 as D6 (anchor B2); POI alone would read them as B2 and B3.
            // zh-CN: Excel 把 D5 读作 D5, D6 读作 D6 (锚点 B2); 单用 POI 会读成 B2 与 B3.
            add(editor, cf, "D5:D6 B2:B3", """{"type":"expression","formula":"B2>2","style":{"fill":"#FF0000"}}""")
            add(editor, cf, "B2:B3 D5:D6", """{"type":"cellIs","operator":"gt","value":"=${'$'}B${'$'}2+B2","style":{"font":{"bold":true}}}""")
            // Duplicates compare cells with each other, so the rule stays whole; POI compares inside each range, Excel
            // across all ranges (not part of Q179). zh-CN: 重复值在单元格之间比较, 所以规则保持整体; POI 在每个区域内比较,
            // Excel 跨全部区域比较 (不属于 Q179).
            add(editor, cf, "F1:F2 H1:H2", """{"type":"duplicateValues","style":{"fill":"#00FF00"}}""")
            val sheet = editor.workbook.getSheetAt(0)
            val rules = RuleEvaluator(editor.workbook, editor.limits)
            fun fill(row: Int, column: Int) = rules.evaluate(sheet, row, column)?.style?.fill
            fun bold(row: Int, column: Int) = rules.evaluate(sheet, row, column)?.style?.bold
            assertEquals(listOf(null, 0xFF0000, 0xFF0000, null), listOf(fill(2, 2), fill(3, 2), fill(5, 4), fill(6, 4)))
            // value > 1 + itself never holds. zh-CN: value > 1 + 自身永不成立.
            assertEquals(listOf(null, null, null, null), listOf(bold(2, 2), bold(3, 2), bold(5, 4), bold(6, 4)))
            assertEquals(listOf(0x00FF00, 0x00FF00, null, null), listOf(fill(1, 6), fill(2, 6), fill(1, 8), fill(2, 8)))
            // The rule texts themselves are left as they are. zh-CN: 规则文本本身不变.
            assertEquals("B2>2", (editor.workbook as XSSFWorkbook).getSheetAt(0).sheetConditionalFormatting.getConditionalFormattingAt(0).getRule(0).formula1)
        }
    }

}
