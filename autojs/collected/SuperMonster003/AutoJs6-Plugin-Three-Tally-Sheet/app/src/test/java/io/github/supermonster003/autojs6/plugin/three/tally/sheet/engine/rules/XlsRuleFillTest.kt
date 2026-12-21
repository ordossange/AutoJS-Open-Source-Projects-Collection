package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.hssf.util.HSSFColor.HSSFColorPredefined
import org.apache.poi.ss.usermodel.PatternFormatting
import org.apache.poi.ss.util.CellRangeAddress
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/**
 * Roadmap Q181 (a): Excel 16 writes the fill of an xls conditional format as a background color with the pattern left
 * unset, so `getRules` and the viewer read it as a solid fill; a pattern explicitly set to none still fills nothing.
 * `excel-rules.xls` (see `XlsRuleFormulasTest`) fills every rule red through `Interior.Color`, E2:E5 green. The flags
 * follow what Excel 16 shows (`Range.DisplayFormat`, checked with `office_check.py inspect --display`).
 * zh-CN: 路线图 Q181 (a): Excel 16 把 xls 条件格式的填充写成背景色, 不设置图案, 因此 `getRules` 与查看器按实心填充读取; 明确设为 "无" 的图案仍不填充.
 * `excel-rules.xls` (见 `XlsRuleFormulasTest`) 经 `Interior.Color` 把每条规则填成红色, E2:E5 为绿色. 各标志的含义按 Excel 16 的显示
 * (`Range.DisplayFormat`, 用 `office_check.py inspect --display` 核对).
 */
class XlsRuleFillTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun fills(file: File): List<Pair<Any?, Any?>> =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
            Rules.read(book, (book as PoiBook).workbook, options(XlsxContract.KEY_RULE_KIND to XlsxContract.RULE_CONDITIONAL_FORMAT)).map { entry ->
                entry["range"] to ((entry["rule"] as Map<*, *>)["style"] as Map<*, *>?)?.get("fill")
            }
        }

    @Test
    fun `the fill of an xls conditional format written by Excel reads as solid`() {
        val bytes = javaClass.getResourceAsStream("excel-rules.xls")!!.use { it.readBytes() }
        val file = temp.newFile("excel-rules.xls").apply { writeBytes(bytes) }
        assertEquals(
            listOf(
                "B2:B11" to "#FF0000",
                "C3:C6" to "#FF0000",
                "E2:E5" to "#00FF00",
                "G2:G5" to "#FF0000",
                "D5:D7 F2:F3" to "#FF0000",
                "H2:H3 J5:J7" to "#FF0000",
            ),
            fills(file),
        )
        // The viewer paints them: B2 holds 4, B3 holds 5 (`MOD(B2,2)=0`). zh-CN: 查看器绘制它们: B2 为 4, B3 为 5 (`MOD(B2,2)=0`).
        HSSFWorkbook(file.inputStream()).use { workbook ->
            val rules = RuleEvaluator(workbook, SheetLimits.XLS)
            val sheet = workbook.getSheetAt(0)
            assertEquals(listOf(0xFF0000, null), listOf(rules.evaluate(sheet, 2, 2)?.style?.fill, rules.evaluate(sheet, 3, 2)?.style?.fill))
        }
    }

    @Test
    fun `a pattern marked as set to none fills nothing`() {
        val file = temp.newFile("flags.xls")
        HSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            val formatting = sheet.sheetConditionalFormatting
            for ((column, pattern) in listOf(0 to PatternFormatting.NO_FILL, 1 to PatternFormatting.NO_FILL, 2 to PatternFormatting.SOLID_FOREGROUND)) {
                val rule = formatting.createConditionalFormattingRule("TRUE")
                rule.createPatternFormatting().apply {
                    fillPattern = pattern
                    fillBackgroundColor = HSSFColorPredefined.RED.index
                }
                formatting.addConditionalFormatting(arrayOf(CellRangeAddress(0, 2, column, column)), rule)
            }
            // POI leaves a pattern of none unmarked, as Excel does, and Excel shows A red; marked, Excel shows B unfilled.
            // zh-CN: POI 与 Excel 一样不标记 "无" 图案, Excel 把 A 显示为红色; 标记后 Excel 显示 B 不填充.
            sheet.sheet.conditionalFormattingTable.get(1).getRule(0).isPatternStyleModified = true
            file.outputStream().use { workbook.write(it) }
        }
        assertEquals(listOf("A1:A3" to "#FF0000", "B1:B3" to null, "C1:C3" to "#FF0000"), fills(file))
    }

}
