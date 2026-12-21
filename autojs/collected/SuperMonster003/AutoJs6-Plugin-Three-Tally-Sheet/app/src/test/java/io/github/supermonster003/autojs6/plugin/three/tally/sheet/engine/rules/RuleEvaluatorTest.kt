package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * [RuleEvaluator] of roadmap P3.1 (Q5 (a), D87): matches decided by POI with priorities and `stopIfTrue`, merged
 * styles, the approximated color scales, data bars and icon sets, and [RuleEvaluator.invalidate] after an edit.
 * zh-CN: 路线图 P3.1 的 [RuleEvaluator] (Q5 (a), D87): 由 POI 判定的匹配 (含优先级与 `stopIfTrue`), 合并的样式, 近似计算的色阶, 数据条与
 * 图标集, 以及编辑后的 [RuleEvaluator.invalidate].
 */
class RuleEvaluatorTest {

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun cells(editor: BookEditor, entries: String) = editor.setCells(options(XlsxContract.KEY_ENTRIES to entries))

    private fun numbers(editor: BookEditor, column: String, values: List<Any>) =
        cells(editor, values.withIndex().joinToString(",", "[", "]") { (i, v) -> """{"ref":"$column${i + 1}","v":${if (v is String) "\"$v\"" else v}}""" })

    private fun add(editor: BookEditor, range: String, rule: String) = Rules.add(
        editor,
        options(XlsxContract.KEY_RULE_KIND to XlsxContract.RULE_CONDITIONAL_FORMAT, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule),
    )

    private fun evaluator(editor: BookEditor) = RuleEvaluator(editor.workbook, editor.limits)

    @Test
    fun `matching rules merge their styles by priority and stopIfTrue ends the list`() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            BookEditor.create(format).use { editor ->
                numbers(editor, "A", (1..10).toList())
                numbers(editor, "B", (1..10).toList())
                add(editor, "A1:A10", """{"type":"cellIs","operator":"gt","value":8,"style":{"fill":"#FF0000","font":{"color":"#0000FF"}}}""")
                add(editor, "A1:A10", """{"type":"expression","formula":"MOD(A1,2)=0","style":{"fill":"#00FF00","font":{"bold":true}}}""")
                val sheet = editor.workbook.getSheetAt(0)
                val rules = evaluator(editor)
                assertNull(format, rules.evaluate(sheet, 1, 1))
                assertEquals(format, RuleStyle(fill = 0x00FF00, bold = true), rules.evaluate(sheet, 4, 1)?.style)
                assertEquals(format, RuleStyle(fill = 0xFF0000, fontColor = 0x0000FF), rules.evaluate(sheet, 9, 1)?.style)
                // xlsx merges both rules; xls stops at the first rule that holds (D86).
                // zh-CN: xlsx 合并两条规则; xls 在第一条成立的规则处停止 (D86).
                val both = if (format == XlsxContract.FORMAT_XLS) RuleStyle(fill = 0xFF0000, fontColor = 0x0000FF) else RuleStyle(fill = 0xFF0000, fontColor = 0x0000FF, bold = true)
                assertEquals(format, both, rules.evaluate(sheet, 10, 1)?.style)
                assertNull(format, rules.evaluate(sheet, 10, 2))
                assertNull(format, rules.evaluate(sheet, 20, 1))
            }
        }
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "A", (1..10).toList())
            add(editor, "A1:A10", """{"type":"cellIs","operator":"gt","value":8,"stopIfTrue":true,"style":{"fill":"#FF0000"}}""")
            add(editor, "A1:A10", """{"type":"expression","formula":"MOD(A1,2)=0","style":{"font":{"bold":true}}}""")
            val sheet = editor.workbook.getSheetAt(0)
            val rules = evaluator(editor)
            assertEquals(RuleStyle(fill = 0xFF0000), rules.evaluate(sheet, 10, 1)?.style)
            assertEquals(RuleStyle(bold = true), rules.evaluate(sheet, 8, 1)?.style)
        }
    }

    @Test
    fun `top10 duplicates and unique values are decided by POI`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "A", (1..10).toList())
            numbers(editor, "B", listOf(1, 1, 2, 3, 3))
            add(editor, "A1:A10", """{"type":"top10","rank":2,"style":{"fill":"#FF0000"}}""")
            add(editor, "A1:A10", """{"type":"top10","rank":30,"percent":true,"bottom":true,"style":{"font":{"bold":true}}}""")
            add(editor, "B1:B5", """{"type":"duplicateValues","style":{"fill":"#00FF00"}}""")
            add(editor, "B1:B5", """{"type":"uniqueValues","style":{"fill":"#0000FF"}}""")
            val sheet = editor.workbook.getSheetAt(0)
            val rules = evaluator(editor)
            assertEquals(listOf(null, null, null, null, null, null, null, null, 0xFF0000, 0xFF0000), (1..10).map { rules.evaluate(sheet, it, 1)?.style?.fill })
            assertEquals(listOf(true, true, true, null), (1..4).map { rules.evaluate(sheet, it, 1)?.style?.bold })
            assertEquals(listOf(0x00FF00, 0x00FF00, 0x0000FF, 0x00FF00, 0x00FF00), (1..5).map { rules.evaluate(sheet, it, 2)?.style?.fill })
        }
    }

    @Test
    fun `color scales data bars and icon sets are approximated from the numbers of the range`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "A", (1..10).toList())
            numbers(editor, "B", (1..10).toList())
            numbers(editor, "C", listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10))
            numbers(editor, "D", listOf<Any>(10, "n/a", 30))
            add(editor, "A1:A10", """{"type":"colorScale","colors":["#000000","#FF0000","#FFFFFF"],"points":["min",{"type":"percentile","value":50},"max"]}""")
            add(editor, "B1:B10", """{"type":"dataBar","color":"#638EC6","showValue":false,"points":[{"type":"num","value":0},"max"]}""")
            add(editor, "C1:C10", """{"type":"iconSet","set":"3Arrows"}""")
            add(editor, "D1:D3", """{"type":"iconSet","set":"3Flags","reverse":true,"points":[{"type":"num","value":0},{"type":"num","value":10,"gte":false},{"type":"num","value":30}]}""")
            val sheet = editor.workbook.getSheetAt(0)
            val rules = evaluator(editor)
            // Percentile 50 of 1 - 10 is 5.5. zh-CN: 1 - 10 的第 50 百分位数为 5.5.
            assertEquals(0x000000, rules.evaluate(sheet, 1, 1)?.color)
            // 5 is 8 / 9 of the way from black to red, 7 one third from red to white.
            // zh-CN: 5 位于黑色到红色的 8 / 9 处, 7 位于红色到白色的三分之一处.
            assertEquals(0xE30000, rules.evaluate(sheet, 5, 1)?.color)
            assertEquals(0xFF5555, rules.evaluate(sheet, 7, 1)?.color)
            assertEquals(0xFFFFFF, rules.evaluate(sheet, 10, 1)?.color)
            val bar = rules.evaluate(sheet, 5, 2)?.bar!!
            assertEquals(0.5, bar.fraction, 1e-9)
            assertEquals(0x638EC6, bar.color)
            assertEquals(false, bar.showValue)
            assertEquals(1.0, rules.evaluate(sheet, 10, 2)?.bar?.fraction ?: 0.0, 1e-9)
            // Default thresholds 0 / 33 / 67 percent of 1 - 10: 3.97 and 7.03. zh-CN: 默认阈值 0 / 33 / 67 百分比: 3.97 与 7.03.
            assertEquals(listOf(0, 0, 0, 1, 1, 1, 1, 2, 2, 2), (1..10).map { rules.evaluate(sheet, it, 3)?.icon?.index })
            assertEquals("3Arrows", rules.evaluate(sheet, 1, 3)?.icon?.set)
            // 10 is not above the threshold 10 (gte false): icon 0, reversed 2; 30 reaches icon 2, reversed 0.
            // zh-CN: 10 没有超过阈值 10 (gte 为 false): 图标 0, 反转后为 2; 30 达到图标 2, 反转后为 0.
            assertEquals(listOf(2, null, 0), (1..3).map { rules.evaluate(sheet, it, 4)?.icon?.index })
        }
    }

    @Test
    fun `invalidate drops the cached results after an edit`() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            numbers(editor, "A", (1..10).toList())
            add(editor, "A1:A10", """{"type":"cellIs","operator":"gt","value":8,"style":{"fill":"#FF0000"}}""")
            add(editor, "A1:A10", """{"type":"dataBar","points":["min","max"]}""")
            val sheet = editor.workbook.getSheetAt(0)
            val rules = evaluator(editor)
            assertNull(rules.evaluate(sheet, 1, 1)?.style)
            assertEquals(0.0, rules.evaluate(sheet, 1, 1)?.bar?.fraction ?: -1.0, 1e-9)
            cells(editor, """[{"ref":"A1","v":100}]""")
            rules.invalidate(sheet)
            assertEquals(0xFF0000, rules.evaluate(sheet, 1, 1)?.style?.fill)
            assertEquals(1.0, rules.evaluate(sheet, 1, 1)?.bar?.fraction ?: -1.0, 1e-9)
            assertEquals(0.0, rules.evaluate(sheet, 2, 1)?.bar?.fraction ?: -1.0, 1e-9)
        }
    }

}
