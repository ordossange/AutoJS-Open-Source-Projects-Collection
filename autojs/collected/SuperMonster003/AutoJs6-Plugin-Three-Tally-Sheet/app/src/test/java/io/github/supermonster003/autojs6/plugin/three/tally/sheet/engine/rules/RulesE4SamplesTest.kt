package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/**
 * Writes the workbooks with rules the maintainer opens once in Excel (roadmap P2.5, appendix E E4) through the same
 * [Rules.add] and [Saver.save] path as the `addRule` and `save` operations: an xlsx with all eight conditional format
 * types (with priorities and `stopIfTrue`) and every validation type, and an xls with the subset of D86. Runs only when
 * the environment variable `TALLY_E4_DIR` names the output directory, so ordinary test runs skip it:
 * `$env:TALLY_E4_DIR='<dir>'; .\gradlew.bat :app:testDebugUnitTest --tests '*RulesE4SamplesTest*'`.
 * zh-CN: 经与 `addRule` 和 `save` 操作相同的 [Rules.add] 与 [Saver.save] 路径写出维护者在 Excel 中打开一次的带规则工作簿 (路线图
 * P2.5, 附录 E 的 E4): 一个 xlsx 含全部八种条件格式类型 (含优先级与 `stopIfTrue`) 与每种数据有效性类型, 一个 xls 含 D86 的子集.
 * 只在环境变量 `TALLY_E4_DIR` 指定输出目录时运行, 平常的测试运行会跳过它.
 */
class RulesE4SamplesTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun writeTheRuleSamplesForExcel() {
        val target = System.getenv(ENV_DIR)
        assumeTrue("set $ENV_DIR to write the E4 samples", !target.isNullOrBlank())
        val directory = File(target!!).apply { mkdirs() }
        for ((format, name) in SAMPLES) {
            val xls = format == XlsxContract.FORMAT_XLS
            val file = File(directory, name)
            BookEditor.create(format).use { editor ->
                editor.setCells(options(XlsxContract.KEY_ENTRIES to entries(cells(xls))))
                val formats = if (xls) XLS_CONDITIONAL_FORMATS else CONDITIONAL_FORMATS
                formats.forEach { (range, rule) -> add(editor, XlsxContract.RULE_CONDITIONAL_FORMAT, range, rule) }
                VALIDATIONS.forEach { (range, rule) -> add(editor, XlsxContract.RULE_VALIDATION, range, rule) }
                file.outputStream().use { Saver.save(editor, format, null, true, it, temp.newFolder(), null) }
            }
            BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
                val workbook = (book as PoiBook).workbook
                val read = { kind: String -> Rules.read(book, workbook, options(XlsxContract.KEY_RULE_KIND to kind)) }
                val formats = read(XlsxContract.RULE_CONDITIONAL_FORMAT)
                assertEquals(name, (if (xls) XLS_CONDITIONAL_FORMATS else CONDITIONAL_FORMATS).size, formats.size)
                assertEquals(name, emptyList<Any?>(), formats.filter { (it["rule"] as Map<*, *>)["type"] == "unknown" })
                assertEquals(name, VALIDATIONS.map { it.first }, read(XlsxContract.RULE_VALIDATION).map { it["range"] })
            }
        }
        File(directory, "README.txt").writeText(README, Charsets.UTF_8)
    }

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun add(editor: BookEditor, kind: String, range: String, rule: String) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule))

    private fun entries(cells: List<Pair<String, Any>>) = cells.joinToString(",", "[", "]") { (ref, value) ->
        """{"ref":"$ref","v":${if (value is String) "\"" + value.replace("\"", "'") + "\"" else value}}"""
    }

    private fun cells(xls: Boolean): List<Pair<String, Any>> {
        val cells = ArrayList<Pair<String, Any>>()
        val headers = if (xls) HEADERS.filterKeys { it in "AB" || it >= "J" } else HEADERS
        headers.forEach { (column, text) -> cells += "${column}1" to text }
        val columns = if (xls) "AB" else "ABCDEFGH"
        for (column in columns) {
            val values = if (column in "DE") DUPLICATES else (1..10).toList()
            values.forEachIndexed { i, v -> cells += "$column${i + 2}" to v }
        }
        LIST_SOURCE.forEachIndexed { i, v -> cells += "T${i + 2}" to v }
        return cells
    }

    private companion object {

        const val ENV_DIR = "TALLY_E4_DIR"

        val SAMPLES = listOf(
            XlsxContract.FORMAT_XLSX to "e4-rules.xlsx",
            XlsxContract.FORMAT_XLS to "e4-rules.xls",
        )

        val DUPLICATES = listOf(1, 1, 2, 3, 3, 4, 5, 5, 6, 7)

        val LIST_SOURCE = listOf("北京", "上海", "广州")

        val HEADERS = linkedMapOf(
            "A" to "cellIs + stopIfTrue",
            "B" to "expression MOD=0",
            "C" to "top10 前 3",
            "D" to "duplicateValues",
            "E" to "uniqueValues",
            "F" to "colorScale",
            "G" to "dataBar",
            "H" to "iconSet 3Arrows",
            "J" to "list 是/否/待定",
            "K" to "list 引用 T2:T4",
            "L" to "whole 1-10 (警告)",
            "M" to "decimal > 0.5 (信息)",
            "N" to "date 2024 年内",
            "O" to "time <= 18:00",
            "P" to "textLength <= 5",
            "Q" to "custom ISNUMBER",
            "R" to "any (只有输入提示)",
            "T" to "列表来源",
        )

        /** Column A: the first rule stops the others for 9 and 10. zh-CN: A 列: 第一条规则对 9 与 10 停止其余规则. */
        val CONDITIONAL_FORMATS = listOf(
            "A2:A11" to """{"type":"cellIs","operator":"gt","value":8,"stopIfTrue":true,"style":{"fill":"#9BC2E6"}}""",
            "A2:A11" to """{"type":"cellIs","operator":"between","value":3,"value2":7,"style":{"fill":"#FFC7CE","font":{"color":"#9C0006","bold":true}}}""",
            "A2:A11" to """{"type":"expression","formula":"A2>5","style":{"font":{"italic":true}}}""",
            "B2:B11" to """{"type":"expression","formula":"MOD(B2,2)=0","style":{"fill":"#C6EFCE","border":"thin"}}""",
            "C2:C11" to """{"type":"top10","rank":3,"style":{"fill":"#FFEB9C"}}""",
            "D2:D11" to """{"type":"duplicateValues","style":{"fill":"#FFC7CE"}}""",
            "E2:E11" to """{"type":"uniqueValues","style":{"fill":"#C6EFCE"}}""",
            "F2:F11" to """{"type":"colorScale","colors":["#F8696B","#FFEB84","#63BE7B"],"points":["min",{"type":"percentile","value":50},"max"]}""",
            "G2:G11" to """{"type":"dataBar","color":"#638EC6"}""",
            "H2:H11" to """{"type":"iconSet","set":"3Arrows"}""",
        )

        /** xls (D86): no `stopIfTrue`, only `cellIs` and `expression`. zh-CN: xls (D86): 没有 `stopIfTrue`, 只有 `cellIs` 与 `expression`. */
        val XLS_CONDITIONAL_FORMATS = listOf(
            "A2:A11" to """{"type":"cellIs","operator":"between","value":3,"value2":7,"style":{"fill":"#FFC7CE","font":{"color":"#9C0006","bold":true}}}""",
            "A2:A11" to """{"type":"expression","formula":"A2>5","style":{"font":{"italic":true}}}""",
            "B2:B11" to """{"type":"expression","formula":"MOD(B2,2)=0","style":{"fill":"#C6EFCE","border":"thin"}}""",
        )

        val VALIDATIONS = listOf(
            "J2:J6" to """{"type":"list","values":["是","否","待定"],"prompt":{"title":"选择","text":"从下拉列表中选"},"error":{"title":"无效","text":"只能选列表中的值"}}""",
            "K2:K6" to """{"type":"list","formula":"${'$'}T${'$'}2:${'$'}T${'$'}4"}""",
            "L2:L6" to """{"type":"whole","operator":"between","min":1,"max":10,"error":{"style":"warning","text":"建议输入 1 - 10 的整数"}}""",
            "M2:M6" to """{"type":"decimal","operator":"gt","min":0.5,"error":{"style":"info","text":"建议大于 0.5"}}""",
            "N2:N6" to """{"type":"date","operator":"between","min":"2024-01-01","max":"2024-12-31"}""",
            "O2:O6" to """{"type":"time","operator":"le","max":"18:00"}""",
            "P2:P6" to """{"type":"textLength","operator":"le","max":5,"allowBlank":false}""",
            "Q2:Q6" to """{"type":"custom","formula":"ISNUMBER(Q2)"}""",
            "R2:R6" to """{"type":"any","prompt":{"title":"提示","text":"这里可以输入任何值"},"error":false}""",
        )

        val README = listOf(
            "3-Tally Sheet P2.5 E4: open each workbook once in Excel (double-click).",
            "zh-CN: 3-Tally Sheet P2.5 E4: 每个工作簿用 Excel 双击打开一次.",
            "",
            "Both files / 两个文件:",
            "- Open without a repair prompt. 打开时没有 \"修复\" 提示.",
            "- Home > Conditional Formatting > Manage Rules (开始 > 条件格式 > 管理规则, 选 \"当前工作表\") lists the rules below.",
            "- Data > Data Validation (数据 > 数据验证) on each cell of J2:R6 shows the settings below.",
            "",
            "Conditional formats in e4-rules.xlsx (rows 2 - 11) / e4-rules.xlsx 的条件格式 (第 2 - 11 行):",
            "- A (1 - 10), three rules in this order: > 8 blue fill with \"Stop If True\"; between 3 and 7 pink fill, dark red bold font; formula A2>5 italic.",
            "  Expected: 1 2 plain; 3 4 5 pink bold; 6 7 pink bold italic; 8 italic only; 9 10 blue only (not italic, the first rule stops).",
            "  预期: 1 2 无格式; 3 4 5 粉底深红粗体; 6 7 粉底深红粗斜体; 8 只有斜体; 9 10 只有蓝底 (不是斜体, 第一条规则停止了后续规则).",
            "- B (1 - 10): formula MOD(B2,2)=0, green fill with thin border: 2 4 6 8 10. 偶数绿底细边框.",
            "- C (1 - 10): top 3 yellow fill: 8 9 10. 最大的 3 个黄底.",
            "- D (1 1 2 3 3 4 5 5 6 7): duplicate values pink: 1 1 3 3 5 5. 重复值粉底.",
            "- E (same values / 同上): unique values green: 2 4 6 7. 唯一值绿底.",
            "- F (1 - 10): 3-color scale red (min) / yellow (50th percentile) / green (max). 三色刻度, 1 红, 5 与 6 之间黄, 10 绿.",
            "- G (1 - 10): blue data bars from shortest (1) to full width (10), values shown. 蓝色数据条由短到长, 显示数值.",
            "- H (1 - 10): 3 arrows: 1 - 3 red down, 4 - 7 yellow sideways, 8 - 10 green up. 三向箭头: 1 - 3 红色向下, 4 - 7 黄色水平, 8 - 10 绿色向上.",
            "",
            "Conditional formats in e4-rules.xls (Excel 97-2003, only cellIs and expression) / e4-rules.xls 的条件格式:",
            "- A (1 - 10): between 3 and 7 pink fill, dark red bold font; formula A2>5 italic. xls has no Stop If True flag;",
            "  Excel 97-2003 (and POI, roadmap D86) apply only the first rule that holds.",
            "  Expected: 1 2 plain; 3 4 5 6 7 pink bold (6 7 not italic); 8 9 10 italic only. Colors may be the nearest palette colors.",
            "  If 6 and 7 are italic too, please note it: then Excel does not stop at the first rule for xls (D86 to revisit).",
            "  预期: 1 2 无格式; 3 4 5 6 7 粉底深红粗体 (6 7 不是斜体); 8 9 10 只有斜体. 颜色可能是调色板中最接近的颜色.",
            "  如果 6 7 也是斜体, 请记下: 说明 Excel 对 xls 不在第一条成立的规则处停止 (D86 需要重看).",
            "- B (1 - 10): formula MOD(B2,2)=0, green fill with thin border: 2 4 6 8 10. Manage Rules shows =MOD(B2,2)=0",
            "  (1.0.0 wrote a formula Excel showed as =MOD(C3,2)=0 and every cell of B was green, Q144).",
            "  偶数绿底细边框; 管理规则中显示 =MOD(B2,2)=0 (1.0.0 写出的公式在 Excel 中显示为 =MOD(C3,2)=0, B 列全部绿底, Q144).",
            "- C - H have no rules in the xls. xls 的 C - H 列没有规则.",
            "",
            "Validations in both files (rows 2 - 6) / 两个文件的数据有效性 (第 2 - 6 行):",
            "- J: dropdown 是 / 否 / 待定; input message \"选择\" / \"从下拉列表中选\"; other text is refused with \"无效\" / \"只能选列表中的值\" (Stop).",
            "  下拉列表 是 / 否 / 待定, 选中时显示输入提示, 输入其他文字被拒绝 (停止).",
            "- K: dropdown from T2:T4 (北京 / 上海 / 广州). 下拉来源为 T2:T4.",
            "- L: whole number between 1 and 10; 11 shows a Warning \"建议输入 1 - 10 的整数\" that allows Yes. 整数 1 - 10, 输入 11 弹出警告, 可选 \"是\" 保留.",
            "- M: decimal greater than 0.5; 0.1 shows an Information message \"建议大于 0.5\". 小数大于 0.5, 输入 0.1 弹出信息提示.",
            "- N: date between 2024-01-01 and 2024-12-31; 2025-01-01 is refused. 日期在 2024 年内.",
            "- O: time less than or equal to 18:00:00; 19:00 is refused. 时间不晚于 18:00.",
            "- P: text length <= 5, \"Ignore blank\" unchecked; 123456 is refused. 文本长度不超过 5, 未勾选 \"忽略空值\".",
            "- Q: custom formula ISNUMBER(Q2); abc is refused. The dialog on Q2 shows =ISNUMBER(Q2), on Q3 =ISNUMBER(Q3)",
            "  (1.0.0 wrote an xls whose Q2 showed =ISNUMBER(AG3), Q144).",
            "  自定义公式, 输入 abc 被拒绝; Q2 的对话框显示 =ISNUMBER(Q2), Q3 显示 =ISNUMBER(Q3) (1.0.0 写出的 xls 在 Q2 显示 =ISNUMBER(AG3), Q144).",
            "- R: any value, input message \"提示\" / \"这里可以输入任何值\", no error alert. 任何值, 只有输入提示.",
            "",
        ).joinToString("\r\n")

    }

}
