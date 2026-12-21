package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.DataValidationEvaluator
import org.apache.poi.ss.formula.WorkbookEvaluatorProvider
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference

/**
 * POI's validation checks, fed with the validations as the plugin reads them (roadmap Q180 (a), decision D371). POI
 * alone reads xls validations from the block the sheet loaded, which `Validations` replaces on every change, and
 * renders their offsets as plain references; for every format it evaluates a rule with more than one range against the
 * range that holds the cell. Here each rule comes from `Validations.list` (its text anchored at the box around all its
 * ranges, D322) and is evaluated against that box, so the editor checks input the way Excel does.
 * zh-CN: 使用插件读取的有效性的 POI 有效性检查 (路线图 Q180 (a), 决策 D371). 单用 POI 时, xls 有效性取自工作表加载时的块 (`Validations`
 * 每次修改都会替换这个块), 并把其中的偏移当作普通引用输出; 对任何格式, 有多个区域的规则都按包含该单元格的区域求值. 这里每条规则取自
 * `Validations.list` (文本锚定在其全部区域的外接框, D322), 并按这个外接框求值, 因此编辑器检查输入的方式与 Excel 一致.
 */
internal class RuleValidator(
    private val book: Workbook,
    provider: WorkbookEvaluatorProvider,
) : DataValidationEvaluator(book, provider) {

    /** A rule of a sheet, its ranges, and the box around them (zero-based). zh-CN: 工作表的一条规则, 其区域与外接框 (从零开始). */
    private class Entry(val ranges: List<CellRange>, val box: CellRangeAddress, val rule: DvRule)

    private val sheets = HashMap<String, List<Entry>>()

    private val limits = if (book is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX

    override fun clearAllCachedValues() {
        super.clearAllCachedValues()
        sheets.clear()
    }

    override fun getValidationContextForCell(cell: CellReference): DataValidationContext? {
        val name = cell.sheetName ?: return null
        val entries = sheets.getOrPut(name) { entries(name) }
        val row = cell.row + 1
        val column = cell.col + 1
        val entry = entries.firstOrNull { e -> e.ranges.any { row in it.firstRow..it.lastRow && column in it.firstColumn..it.lastColumn } } ?: return null
        val validation = try {
            Validations.validation(entry.ranges, entry.rule)
        } catch (e: RuntimeException) {
            return null
        }
        return DataValidationContext(validation, this, entry.box, cell)
    }

    private fun entries(name: String): List<Entry> {
        val sheet = book.getSheet(name) ?: return emptyList()
        val located = try {
            Validations.list(book, sheet, limits)
        } catch (e: RuntimeException) {
            return emptyList()
        }
        return located.mapNotNull { item ->
            val ranges = item.ranges?.takeIf { it.isNotEmpty() } ?: return@mapNotNull null
            // A rule the plugin cannot read checks nothing. zh-CN: 插件读不懂的规则不做检查.
            if (item.rule.type == Validations.UNKNOWN) return@mapNotNull null
            val box = CellRangeAddress(
                ranges.minOf { it.firstRow } - 1, ranges.maxOf { it.lastRow } - 1,
                ranges.minOf { it.firstColumn } - 1, ranges.maxOf { it.lastColumn } - 1,
            )
            Entry(ranges, box, item.rule)
        }
    }

}
