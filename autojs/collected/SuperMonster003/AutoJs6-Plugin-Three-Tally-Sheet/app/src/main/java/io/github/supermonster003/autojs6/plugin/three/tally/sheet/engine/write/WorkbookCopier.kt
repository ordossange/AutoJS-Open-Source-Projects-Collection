package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.ConditionalFormats
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleRanges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Validations
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Comments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Links
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.OutputNames
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowMap
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.SheetRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.record.DateWindow1904Record
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.hssf.usermodel.HSSFFont
import org.apache.poi.hssf.usermodel.HSSFPicture
import org.apache.poi.hssf.usermodel.HSSFRichTextString
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.hssf.util.HSSFColor
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.Color
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.SheetVisibility
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellAddress
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.util.Units
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbookType
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Copies workbooks into a new one: for `save` across formats a whole workbook into the other family (roadmap P2.3, D33:
 * xlsx / xlsm to xls and xls to xlsx, [copy]), and for the tools of P2.8 ([start], D91 / D93) several workbooks into one
 * (`merge`), chosen sheets into an output of their own (`split`), or a sheet without some rows (`split`, `dedupe`). The
 * copy keeps the sheets (order, names, visibility, the active sheet), cells (values, formulas with their cached results,
 * rich text), styles (colors mapped to the 56-color xls palette, appendix D Q8 (a)), merges, column widths, row heights,
 * freeze panes, auto filters, hyperlinks, comments, pictures, data validations, defined names and print areas, gridline
 * and right-to-left display; a tool copy also keeps conditional formats ([Plan.rules]).
 *
 * - Going to xls, a cell beyond row 65,536 or column IV fails with `LIMIT_EXCEEDED`, so does a workbook needing more
 *   than 4,000 styles; a formula xls cannot hold (a newer function, a structured reference) keeps its cached value and
 *   is reported in a warning, as are pictures in a format xls cannot hold and not convertible to PNG.
 * - What has no counterpart is dropped with a warning: conditional formats of a `save` copy, tables (their cells stay),
 *   pivot tables, charts and other drawings, sheet protection.
 * - A sheet copied without some rows ([Plan.rows]) keeps the cached values of its formulas, whose references would point
 *   at other rows; so do formulas elsewhere reading such a sheet or a sheet left out of the copy. Merges, comments,
 *   links, pictures, validations, conditional formats and the auto filter move with their rows and are left out with
 *   their removed rows; print areas of such a sheet are dropped with a warning.
 * - Sheets of a later workbook whose names are taken get ` (2)`, ` (3)` and so on, and formulas and names follow the
 *   new names; a defined name an earlier workbook already defines in the same scope is dropped with a warning.
 *
 * zh-CN: 把工作簿复制到一个新工作簿: 跨格式 `save` 时把整个工作簿复制到另一种格式 (路线图 P2.3, D33: xlsx / xlsm 转 xls, xls 转 xlsx,
 * [copy]); P2.8 的工具 ([start], D91 / D93) 把多个工作簿复制到一个 (`merge`), 把选定的 sheet 复制为单独的输出 (`split`), 或复制去掉部分行的
 * sheet (`split`, `dedupe`). 副本保留工作表 (顺序, 名称, 可见性, 活动工作表), 单元格 (值, 公式及其缓存结果, 富文本), 样式 (颜色映射到 xls 的
 * 56 色调色板, 附录 D Q8 (a)), 合并区域, 列宽, 行高, 冻结窗格, 自动筛选, 超链接, 批注, 图片, 数据有效性, 定义的名称与打印区域, 网格线与从右到
 * 左显示; 工具的副本还保留条件格式 ([Plan.rules]). 转为 xls 时, 超出第 65,536 行或 IV 列的单元格报 `LIMIT_EXCEEDED`, 需要超过 4,000 个样式时
 * 同样如此; xls 无法容纳的公式 (较新的函数, 结构化引用) 保留其缓存值并在警告中报告, xls 无法容纳且无法转为 PNG 的图片同样报告. 没有对应物的内容
 * 去掉并给出警告: `save` 副本的条件格式, 表格 (单元格保留), 数据透视表, 图表与其他绘图, 工作表保护. 去掉部分行复制的 sheet ([Plan.rows]) 的
 * 公式保留缓存值, 因为其引用会指向别的行; 其他位置读取这种 sheet 或读取未复制的 sheet 的公式同样如此. 合并区域, 批注, 链接, 图片, 数据有效性,
 * 条件格式与自动筛选随所在行移动, 所在行被去掉时一并去掉; 这种 sheet 的打印区域去掉并给出警告. 后面工作簿中名称已被占用的 sheet 改名为
 * ` (2)`, ` (3)` 等, 公式与名称随新名称改写; 前面工作簿已在同一范围定义过的名称去掉并给出警告.
 */
internal class WorkbookCopier private constructor(
    /** The new workbook; the caller closes it. zh-CN: 新工作簿, 由调用方关闭. */
    val workbook: Workbook,
    private val warnings: MutableList<String>,
    private val op: Op?,
    private val progress: RowProgress?,
    private val label: String,
) {

    private val target = workbook

    private val toXls = target is HSSFWorkbook

    private val family = if (toXls) "xls" else "xlsx"

    private val version: SpreadsheetVersion = target.spreadsheetVersion

    private val formats = target.createDataFormat()

    private val colorMap = DefaultIndexedColorMap()

    private val fontsByKey = HashMap<String, Font>()

    private val stylesByKey = HashMap<String, CellStyle>()

    private val sheetNames = OutputNames.UniqueSheets()

    private var formulasLost = 0

    private var firstLost: String? = null

    private var formulasValued = 0

    private var firstValued: String? = null

    private val dropped = LinkedHashSet<String>()

    private var sources = 0

    private var rows = 0L

    private var date1904 = false

    /**
     * Sheets whose wanted name was taken, as (wanted, given) pairs, in copy order.
     * zh-CN: 想要的名称已被占用的 sheet, 按复制顺序记为 (想要的名称, 实际名称).
     */
    val renamed: MutableList<Pair<String, String>> = ArrayList()

    /**
     * What to copy from one source workbook: the sheets [sheets] (0-based indexes, in output order) named [names] (null
     * or a null item: the source name), the rows [rows] keeps of some of them (by sheet index), conditional formats
     * when [rules], every copied sheet made visible when [visible], and the VBA project of an xlsm source when [macros].
     * zh-CN: 从一个源工作簿复制什么: sheet [sheets] (0 基下标, 按输出顺序), 名称 [names] (为 null 或某项为 null 时取源名称), 其中部分 sheet
     * 保留的行 [rows] (按 sheet 下标), [rules] 时复制条件格式, [visible] 时每个复制的 sheet 都设为可见, [macros] 时复制 xlsm 源的 VBA 工程.
     */
    class Plan(
        val sheets: List<Int>,
        val names: List<String?>? = null,
        val rows: Map<Int, RowMap> = emptyMap(),
        val rules: Boolean = false,
        val visible: Boolean = false,
        val macros: Boolean = false,
    ) {

        companion object {

            /** Every sheet of [source] as it is. zh-CN: [source] 的每个 sheet, 原样复制. */
            fun all(source: Workbook, rules: Boolean = false): Plan = Plan((0 until source.numberOfSheets).toList(), rules = rules)

        }

    }

    /** Copies what [plan] chooses from [source] after the sheets copied so far. zh-CN: 把 [plan] 从 [source] 选出的内容复制到已复制的 sheet 之后. */
    fun add(source: Workbook, plan: Plan = Plan.all(source)) {
        op?.checkCancelled()
        Source(source, plan).copy()
        sources++
    }

    /**
     * Ends the copy: at least one sheet is visible and the warnings are written. Returns [workbook].
     * zh-CN: 结束复制: 至少一个 sheet 可见, 写出警告. 返回 [workbook].
     */
    fun finish(): Workbook {
        val count = target.numberOfSheets
        if (count > 0 && (0 until count).none { target.getSheetVisibility(it) == SheetVisibility.VISIBLE }) {
            target.setSheetVisibility(0, SheetVisibility.VISIBLE)
            target.setActiveSheet(0)
            target.firstVisibleTab = 0
        }
        if (count > 0 && target.getSheetVisibility(target.activeSheetIndex) != SheetVisibility.VISIBLE) {
            val visible = (0 until count).first { target.getSheetVisibility(it) == SheetVisibility.VISIBLE }
            target.setActiveSheet(visible)
            target.firstVisibleTab = visible
        }
        progress?.rows(rows)
        if (formulasLost > 0) {
            warnings += "$formulasLost formulas could not be written as $family formulas and keep their last values (the first at $firstLost)"
        }
        if (formulasValued > 0) {
            warnings += "$formulasValued formulas keep their last values: the rows or sheets they read are not all in this output (the first at $firstValued)"
        }
        if (dropped.isNotEmpty()) warnings += "not kept in $label: ${dropped.joinToString(", ")}"
        return target
    }

    private fun tick() {
        if (++rows % TICK_ROWS == 0L) {
            op?.checkCancelled()
            progress?.rows(rows)
        }
    }

    private fun lost(sheet: Sheet, row: Int, column: Int) {
        if (formulasLost++ == 0) firstLost = "'${sheet.sheetName}'!${CellReference(row, column).formatAsString(false)}"
    }

    private fun valued(sheet: Sheet, row: Int, column: Int) {
        if (formulasValued++ == 0) firstValued = "'${sheet.sheetName}'!${CellReference(row, column).formatAsString(false)}"
    }

    private fun beyond(sheet: Sheet, row: Int, column: Int): XlsxFailure {
        val ref = CellReference(row, column).formatAsString(false)
        return XlsxFailure.limitExceeded(
            "$ref of '${sheet.sheetName}' is beyond the last ${if (row > version.lastRowIndex) "row ${version.maxRows}" else "column ${version.lastColumnName}"} of $family",
        ).at(sheet.sheetName, ref)
    }

    private fun fits(range: CellRangeAddress): Boolean = range.lastRow <= version.lastRowIndex && range.lastColumn <= version.lastColumnIndex

    private fun xssfColor(rgb: Int): XSSFColor = XSSFColor(byteArrayOf((rgb shr 16).toByte(), (rgb shr 8).toByte(), rgb.toByte()), colorMap)

    private fun paletteIndex(rgb: Int): Short =
        (target as HSSFWorkbook).customPalette.findSimilarColor((rgb shr 16) and 0xFF, (rgb shr 8) and 0xFF, rgb and 0xFF)?.index
            ?: HSSFColor.HSSFColorPredefined.AUTOMATIC.index

    /** One source workbook being copied. zh-CN: 正在复制的一个源工作簿. */
    private inner class Source(private val source: Workbook, private val plan: Plan) {

        private val styles = HashMap<Int, CellStyle>()

        private val indexMap = IntArray(source.numberOfSheets) { -1 }

        /** Lowercase source name to the new name, for the renamed sheets. zh-CN: 改名的 sheet 的小写源名称到新名称. */
        private val renames = HashMap<String, String>()

        private val copied = HashSet<String>()

        private val filtered = HashSet<String>()

        private var checkRefs = false

        private var dateShift = 0.0

        private val sameFamily = (source is HSSFWorkbook) == toXls

        private val sourceLastRow = source.spreadsheetVersion.lastRowIndex

        fun copy() {
            val first = sources == 0
            val sourceDate1904 = date1904(source)
            if (first) {
                defaults()
                if (sourceDate1904) {
                    when (target) {
                        is XSSFWorkbook -> (target.ctWorkbook.workbookPr ?: target.ctWorkbook.addNewWorkbookPr()).date1904 = true
                        is HSSFWorkbook -> (target.internalWorkbook.findFirstRecordBySid(DateWindow1904Record.sid) as DateWindow1904Record).windowing = 1
                    }
                }
                date1904 = sourceDate1904
            } else if (sourceDate1904 != date1904) {
                dateShift = if (sourceDate1904) DAYS_1904 else -DAYS_1904
            }
            // Every sheet and name exists before the first formula is parsed, which may refer to any of them.
            // zh-CN: 解析第一个公式之前先建好全部工作表与名称, 公式可能引用其中任何一个.
            for ((k, index) in plan.sheets.withIndex()) {
                val name = source.getSheetName(index)
                val wanted = plan.names?.getOrNull(k) ?: name
                val given = sheetNames.take(wanted)
                if (!given.equals(OutputNames.sheetName(wanted), ignoreCase = true)) renamed += wanted to given
                if (given != name) renames[name.lowercase(Locale.ROOT)] = given
                indexMap[index] = target.numberOfSheets
                target.createSheet(given)
                copied += name.lowercase(Locale.ROOT)
                if (plan.rows.containsKey(index)) filtered += name.lowercase(Locale.ROOT)
            }
            checkRefs = renames.isNotEmpty() || filtered.isNotEmpty() || copied.size < source.numberOfSheets
            names()
            for (index in plan.sheets) {
                op?.checkCancelled()
                val at = indexMap[index]
                sheet(source.getSheetAt(index), target.getSheetAt(at), plan.rows[index])
                target.setSheetVisibility(at, if (plan.visible) SheetVisibility.VISIBLE else source.getSheetVisibility(index))
            }
            if (first && target.numberOfSheets > 0) {
                val active = indexMap.getOrElse(source.activeSheetIndex) { -1 }
                target.setActiveSheet(if (active >= 0) active else 0)
                val tab = indexMap.getOrElse(source.firstVisibleTab) { -1 }
                target.firstVisibleTab = if (tab >= 0) tab else 0
            }
            if (plan.macros) macros()
        }

        /** The default font and cell style of the target take those of the source. zh-CN: 目标的默认字体与默认单元格样式取源的. */
        private fun defaults() {
            val sourceDefault = source.getCellStyleAt(defaultStyleIndex(source))
            val sourceFont = source.getFontAt(sourceDefault.fontIndex)
            val font = target.getFontAt(0)
            fontProps(sourceFont, font)
            // Both maps are keyed by the looks of source objects. zh-CN: 两个映射都以源对象的外观为键.
            fontsByKey[fontKey(sourceFont)] = font
            val style = target.getCellStyleAt(defaultStyleIndex(target))
            styleProps(sourceDefault, style)
            style.setFont(font)
            styles[StyleCache.idOf(sourceDefault)] = style
            stylesByKey[styleKey(sourceDefault)] = style
        }

        /** The VBA project and code names of an xlsm source. zh-CN: xlsm 源的 VBA 工程与代码名称. */
        private fun macros() {
            val from = source as? XSSFWorkbook ?: return
            val to = target as? XSSFWorkbook ?: return
            if (!from.isMacroEnabled) return
            to.setWorkbookType(XSSFWorkbookType.XLSM)
            to.setVBAProject(from)
            from.ctWorkbook.workbookPr?.takeIf { it.isSetCodeName }?.codeName?.let { (to.ctWorkbook.workbookPr ?: to.ctWorkbook.addNewWorkbookPr()).codeName = it }
            for (index in plan.sheets) {
                val code = (from.getSheetAt(index) as XSSFSheet).ctWorksheet.sheetPr?.takeIf { it.isSetCodeName }?.codeName ?: continue
                val sheet = to.getSheetAt(indexMap[index]) as XSSFSheet
                (sheet.ctWorksheet.sheetPr ?: sheet.ctWorksheet.addNewSheetPr()).codeName = code
            }
        }

        /** [formula] for the target, null when it reads a filtered sheet or one not copied. zh-CN: 目标中的 [formula], 读取筛选过或未复制的 sheet 时为 null. */
        private fun formulaText(formula: String): String? {
            if (!checkRefs) return formula
            val refs = SheetRefs.names(formula)
            if (refs.any { it in filtered || it !in copied }) return null
            return SheetRefs.rename(formula, renames)
        }

        private fun sheet(from: Sheet, to: Sheet, map: RowMap?) {
            to.defaultColumnWidth = from.defaultColumnWidth
            to.defaultRowHeight = from.defaultRowHeight
            to.isDisplayGridlines = from.isDisplayGridlines
            to.isDisplayZeros = from.isDisplayZeros
            to.isRightToLeft = from.isRightToLeft
            from.repeatingRows?.let { repeating -> mapRange(repeating, map)?.let { if (fits(it)) to.repeatingRows = it } }
            from.repeatingColumns?.let { if (fits(it)) to.repeatingColumns = it }
            columns(from, to)
            val arrays = LinkedHashMap<String, Pair<CellRangeAddress, String>>()
            for (row in from) {
                if (row.rowNum % CANCEL_ROWS == 0) op?.checkCancelled()
                val at = if (map == null) row.rowNum else map.map(row.rowNum + 1) - 1
                if (at < 0) continue
                tick()
                if (at > version.lastRowIndex) {
                    if (row.physicalNumberOfCells == 0) continue
                    throw beyond(from, row.rowNum, row.firstCellNum.toInt())
                }
                val copy = to.createRow(at)
                if (row.height != from.defaultRowHeight) copy.height = row.height
                if (row.zeroHeight) copy.zeroHeight = true
                if (row.isFormatted) row.rowStyle?.let { copy.rowStyle = style(it) }
                for (cell in row) {
                    if (cell.columnIndex > version.lastColumnIndex) throw beyond(from, row.rowNum, cell.columnIndex)
                    val target = copy.createCell(cell.columnIndex)
                    target.cellStyle = style(cell.cellStyle)
                    when {
                        cell.cellType != CellType.FORMULA -> cachedValue(cell, target)
                        map != null -> {
                            valued(from, cell.rowIndex, cell.columnIndex)
                            cachedValue(cell, target)
                        }
                        cell.isPartOfArrayFormulaGroup -> {
                            val range = cell.arrayFormulaRange
                            arrays.putIfAbsent(range.formatAsString(), range to cell.cellFormula)
                            cachedValue(cell, target)
                        }
                        else -> value(cell, target, from)
                    }
                }
            }
            for ((range, formula) in arrays.values) {
                if (!fits(range)) continue
                val text = formulaText(formula)
                if (text == null) {
                    valued(from, range.firstRow, range.firstColumn)
                    continue
                }
                try {
                    to.setArrayFormula(XlsFutureFunctions.prepare(to.workbook, text), range)
                } catch (e: RuntimeException) {
                    lost(from, range.firstRow, range.firstColumn)
                }
            }
            for (merge in from.mergedRegions) {
                val mapped = if (map == null) merge else mergeRange(merge, map)
                if (mapped == null) continue
                if (fits(mapped)) to.addMergedRegionUnsafe(mapped) else dropped += "merges beyond the sheet"
            }
            from.paneInformation?.takeIf { it.isFreezePane }?.let {
                to.createFreezePane(it.verticalSplitPosition.toInt(), it.horizontalSplitPosition.toInt(), it.verticalSplitLeftColumn.toInt(), it.horizontalSplitTopRow.toInt())
            }
            autoFilter(from)?.let { filter -> mapRange(filter, map)?.let { if (fits(it)) to.setAutoFilter(it) } }
            comments(from, to, map)
            for (link in from.hyperlinkList) {
                val at = if (map == null) link.firstRow else map.map(link.firstRow + 1) - 1
                if (at < 0 || at > version.lastRowIndex || link.firstColumn > version.lastColumnIndex) continue
                Links.put(to, Links.Link(at, link.firstColumn, link.type, link.address, link.label))
            }
            pictures(from, to, map)
            validations(from, to, map)
            if (plan.rules) rules(from, to, map) else if (from.sheetConditionalFormatting.numConditionalFormattings > 0) dropped += "conditional formats"
            if (from.protect) dropped += "sheet protection"
            if (from is XSSFSheet) {
                if (from.tables.isNotEmpty()) dropped += "tables (their cells are kept)"
                if (from.pivotTables.isNotEmpty()) dropped += "pivot tables"
            }
        }

        /**
         * [range] in the target, null when none of its rows is kept. Whole columns stay whole, and a range reaching the
         * last row of the source reaches the last row of the target.
         * zh-CN: [range] 在目标中的位置, 其行都未保留时为 null. 整列保持整列, 延伸到源最后一行的范围延伸到目标最后一行.
         */
        private fun mapRange(range: CellRangeAddress, map: RowMap?): CellRangeAddress? {
            if (map == null || range.firstRow < 0) return range
            val span = map.span(range.firstRow + 1, range.lastRow + 1) ?: return null
            val last = if (range.lastRow >= sourceLastRow) version.lastRowIndex else span.last - 1
            return CellRangeAddress(span.first - 1, last, range.firstColumn, range.lastColumn)
        }

        /** A merge in the target: its first row kept and still two cells or more. zh-CN: 目标中的合并区域: 首行保留且仍至少两个单元格. */
        private fun mergeRange(merge: CellRangeAddress, map: RowMap): CellRangeAddress? {
            val first = map.map(merge.firstRow + 1)
            if (first < 0) return null
            val last = map.map(map.floor(merge.lastRow + 1))
            val range = CellRangeAddress(first - 1, last - 1, merge.firstColumn, merge.lastColumn)
            return if (range.numberOfCells >= 2) range else null
        }

        private fun value(cell: Cell, target: Cell, sheet: Sheet) {
            val text = formulaText(cell.cellFormula)
            if (text == null) {
                valued(sheet, cell.rowIndex, cell.columnIndex)
            } else {
                try {
                    target.cellFormula = XlsFutureFunctions.prepare(target.sheet.workbook, text)
                } catch (e: RuntimeException) {
                    lost(sheet, cell.rowIndex, cell.columnIndex)
                }
            }
            cachedValue(cell, target)
        }

        /** The value of [cell], for a formula its cached result. zh-CN: [cell] 的值, 公式取其缓存结果. */
        private fun cachedValue(cell: Cell, target: Cell) {
            val type = if (cell.cellType == CellType.FORMULA) cell.cachedFormulaResultType else cell.cellType
            when (type) {
                CellType.NUMERIC -> target.setCellValue(shifted(cell, cell.numericCellValue))
                CellType.STRING -> {
                    val rich = cell.richStringCellValue
                    if (cell.cellType == CellType.FORMULA || rich.numFormattingRuns() == 0) target.setCellValue(rich.string) else target.setCellValue(richText(rich))
                }
                CellType.BOOLEAN -> target.setCellValue(cell.booleanCellValue)
                CellType.ERROR -> target.setCellErrorValue(cell.errorCellValue)
                else -> Unit
            }
        }

        /**
         * A date serial moved into the date system of the target when the two differ (a time of day stays).
         * zh-CN: 两者日期系统不同时, 把日期序列值换算到目标的日期系统 (一天中的时间保持不变).
         */
        private fun shifted(cell: Cell, value: Double): Double {
            if (dateShift == 0.0 || value < 1.0) return value
            val style = cell.cellStyle ?: return value
            return if (DateUtil.isADateFormat(style.dataFormat.toInt(), style.dataFormatString)) value + dateShift else value
        }

        private fun columns(from: Sheet, to: Sheet) {
            val defaultWidth = from.defaultColumnWidth * 256
            val last = when (from) {
                is XSSFSheet -> from.ctWorksheet.colsList.flatMap { it.colList }.maxOfOrNull { it.max.toInt() } ?: 0
                else -> SpreadsheetVersion.EXCEL97.maxColumns
            }
            for (c in 0 until minOf(last, version.maxColumns)) {
                val width = from.getColumnWidth(c)
                if (width != defaultWidth) to.setColumnWidth(c, minOf(width, MAX_COLUMN_WIDTH))
                if (from.isColumnHidden(c)) to.setColumnHidden(c, true)
                from.getColumnStyle(c)?.let { if (StyleCache.idOf(it) != defaultStyleIndex(source)) to.setDefaultColumnStyle(c, style(it)) }
            }
        }

        private fun autoFilter(sheet: Sheet): CellRangeAddress? = when (sheet) {
            is XSSFSheet -> sheet.ctWorksheet.takeIf { it.isSetAutoFilter }?.autoFilter?.ref?.let { runCatching { CellRangeAddress.valueOf(it) }.getOrNull() }
            is HSSFSheet -> {
                val index = source.getSheetIndex(sheet)
                source.allNames.firstOrNull { it.sheetIndex == index && it.nameName.equals(FILTER_DATABASE, ignoreCase = true) }
                    ?.refersToFormula?.substringAfterLast('!')?.let { runCatching { CellRangeAddress.valueOf(it.replace("$", "")) }.getOrNull() }
            }
            else -> null
        }

        private fun comments(from: Sheet, to: Sheet, map: RowMap?) {
            for ((address, comment) in from.cellComments) {
                val row = if (map == null) address.row else map.map(address.row + 1) - 1
                if (row < 0) continue
                if (row > version.lastRowIndex || address.column > version.lastColumnIndex) {
                    dropped += "comments beyond the sheet"
                    continue
                }
                val text = comment.string?.string.orEmpty().ifEmpty { " " }
                Comments.set(to, CellRef(row + 1, address.column + 1), text, comment.author)
                to.getCellComment(CellAddress(row, address.column))?.isVisible = comment.isVisible
            }
        }

        private fun pictures(from: Sheet, to: Sheet, map: RowMap?) {
            val pictures: List<Pair<ByteArray, Int>>
            val anchors: List<ClientAnchor>
            when (from) {
                is XSSFSheet -> {
                    val shapes = from.drawingPatriarch?.shapes.orEmpty()
                    val found = shapes.filterIsInstance<XSSFPicture>().mapNotNull { p -> p.clientAnchor?.let { Triple(p.pictureData.data, p.pictureData.pictureType, it) } }
                    if (shapes.any { it !is XSSFPicture } || from.drawingPatriarch?.charts.orEmpty().isNotEmpty()) dropped += "charts and drawings other than pictures"
                    pictures = found.map { it.first to it.second }
                    anchors = found.map { it.third }
                }
                is HSSFSheet -> {
                    val children = from.drawingPatriarch?.children.orEmpty()
                    val found = children.filterIsInstance<HSSFPicture>().mapNotNull { p -> (p.anchor as? HSSFClientAnchor)?.let { Triple(p.pictureData.data, p.pictureData.format, it) } }
                    if (children.any { it !is HSSFPicture && it !is org.apache.poi.hssf.usermodel.HSSFComment }) dropped += "charts and drawings other than pictures"
                    pictures = found.map { it.first to it.second }
                    anchors = found.map { it.third }
                }
                else -> return
            }
            for ((i, picture) in pictures.withIndex()) {
                val anchor = anchors[i]
                val row1 = if (map == null) anchor.row1 else map.map(anchor.row1 + 1) - 1
                if (row1 < 0) continue
                val row2 = if (map == null) anchor.row2 else maxOf(row1, map.map(map.floor(anchor.row2 + 1)) - 1)
                if (row1 > version.lastRowIndex || anchor.col1 > version.lastColumnIndex) {
                    dropped += "pictures beyond the sheet"
                    continue
                }
                var (bytes, type) = picture
                if (toXls && type !in XLS_PICTURES) {
                    val png = runCatching { Images.decode(bytes) }.getOrNull()
                    if (png == null) {
                        dropped += "pictures in formats xls cannot hold"
                        continue
                    }
                    bytes = png.bytes
                    type = png.type
                }
                val copy = target.creationHelper.createClientAnchor()
                copy.setCol1(anchor.col1.toInt())
                copy.row1 = row1
                copy.setCol2(minOf(anchor.col2.toInt(), version.lastColumnIndex))
                copy.row2 = minOf(row2, version.lastRowIndex)
                if (sameFamily) {
                    copy.dx1 = anchor.dx1
                    copy.dy1 = anchor.dy1
                    copy.dx2 = anchor.dx2
                    copy.dy2 = anchor.dy2
                } else {
                    copy.dx1 = dx(from, anchor.dx1, anchor.col1.toInt())
                    copy.dy1 = dy(from, anchor.dy1, anchor.row1)
                    copy.dx2 = dx(from, anchor.dx2, anchor.col2.toInt())
                    copy.dy2 = dy(from, anchor.dy2, anchor.row2)
                }
                copy.anchorType = anchor.anchorType ?: ClientAnchor.AnchorType.MOVE_AND_RESIZE
                val drawing = to.drawingPatriarch ?: to.createDrawingPatriarch()
                drawing.createPicture(copy, target.addPicture(bytes, type))
            }
        }

        /** An x offset in the target's unit: EMU in xlsx, 1/1024 of the column width in xls. zh-CN: 目标单位的横向偏移: xlsx 为 EMU, xls 为列宽的 1/1024. */
        private fun dx(sheet: Sheet, dx: Int, column: Int): Int {
            val pixels = Images.columnPixels(sheet, column)
            return if (toXls) (dx.toDouble() / Units.EMU_PER_PIXEL / pixels * 1023).roundToInt().coerceIn(0, 1023) else (dx / 1024.0 * pixels * Units.EMU_PER_PIXEL).roundToInt()
        }

        /** A y offset in the target's unit: EMU in xlsx, 1/256 of the row height in xls. zh-CN: 目标单位的纵向偏移: xlsx 为 EMU, xls 为行高的 1/256. */
        private fun dy(sheet: Sheet, dy: Int, row: Int): Int {
            val pixels = Images.rowPixels(sheet, row)
            return if (toXls) (dy.toDouble() / Units.EMU_PER_PIXEL / pixels * 255).roundToInt().coerceIn(0, 255) else (dy / 256.0 * pixels * Units.EMU_PER_PIXEL).roundToInt()
        }

        /**
         * Data validations of a copy, through the plugin's own reading and writing (roadmap Q180 (a), D371): xls formulas
         * are read and stored as offsets by [XlsRuleFormulas], so a relative reference keeps the cells it tests in either
         * family, and an edited xls source is read from its records, not from the block POI keeps from loading.
         * zh-CN: 副本的数据有效性, 经插件自己的读取与写入 (路线图 Q180 (a), D371): xls 公式由 [XlsRuleFormulas] 按偏移读取与存储, 因此相对引用在两种
         * 格式中都检查原来的单元格; 编辑过的 xls 源从其记录读取, 而不是 POI 加载时保留的旧块.
         */
        private fun validations(from: Sheet, to: Sheet, map: RowMap?) {
            val limits = if (source is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
            val located = try {
                Validations.list(source, from, limits)
            } catch (e: RuntimeException) {
                if (from.dataValidations.isNotEmpty()) dropped += "data validations the plugin cannot read"
                return
            }
            for (item in located) {
                val ranges = item.ranges
                if (ranges == null || item.rule.type == Validations.UNKNOWN) {
                    dropped += "data validations the plugin cannot read"
                    continue
                }
                val mapped = if (map == null) ranges else ranges.mapNotNull { mapCellRange(it, map, limits) }
                if (mapped.isEmpty()) continue
                if (mapped.any { !fits(RuleRanges.address(it)) }) {
                    dropped += "data validations beyond the sheet"
                    continue
                }
                val formulas = item.rule.formulas.map { formulaText(it) }
                if (formulas.any { it == null }) {
                    dropped += "data validations that read sheets not in this output"
                    continue
                }
                try {
                    Validations.add(target, to, mapped, item.rule.copy(formulas = formulas.map { it!! }), "rule", item.extension)
                } catch (e: RuntimeException) {
                    dropped += "data validations whose rule cannot be converted"
                }
            }
        }

        /**
         * Conditional formats of a tool copy, in their order. On a filtered sheet a rule whose formulas are not plain values
         * is dropped, its references would point at other rows.
         * zh-CN: 工具副本的条件格式, 保持原有顺序. 在筛选过的 sheet 上, 公式不是普通值的规则被去掉, 因为其引用会指向别的行.
         */
        private fun rules(from: Sheet, to: Sheet, map: RowMap?) {
            val limits = if (source is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
            val located = try {
                ConditionalFormats.list(source, from, limits)
            } catch (e: RuntimeException) {
                if (from.sheetConditionalFormatting.numConditionalFormattings > 0) dropped += "conditional formats"
                return
            }
            for (item in located) {
                val ranges = item.ranges
                if (ranges == null || item.rule.type == ConditionalFormats.UNKNOWN) {
                    dropped += "conditional formats the plugin cannot read"
                    continue
                }
                val mapped = if (map == null) ranges else ranges.mapNotNull { mapCellRange(it, map, limits) }
                if (mapped.isEmpty()) continue
                if (map != null && item.rule.formulas.any { isFormula(it) }) {
                    dropped += "conditional formats with formulas on sheets whose rows were filtered"
                    continue
                }
                val formulas = item.rule.formulas.map { formulaText(it) }
                if (formulas.any { it == null }) {
                    dropped += "conditional formats that read sheets not in this output"
                    continue
                }
                try {
                    ConditionalFormats.add(target, to, mapped, item.rule.copy(priority = null, formulas = formulas.map { it!! }), "rule", item.extension)
                } catch (e: XlsxFailure) {
                    dropped += "conditional formats $family cannot hold"
                } catch (e: RuntimeException) {
                    dropped += "conditional formats $family cannot hold"
                }
            }
        }

        private fun mapCellRange(range: CellRange, map: RowMap, limits: SheetLimits): CellRange? {
            val span = map.span(range.firstRow, range.lastRow) ?: return null
            val last = if (range.lastRow >= limits.maxRows) version.maxRows else span.last
            return CellRange(span.first, range.firstColumn, last, range.lastColumn)
        }

        private fun isFormula(text: String): Boolean = RuleValues.operandValue(text).let { it is String && it.startsWith("=") }

        /** Defined names (workbook and sheet scoped) and print areas. zh-CN: 定义的名称 (工作簿与工作表范围) 与打印区域. */
        private fun names() {
            for (index in plan.sheets) {
                val area = source.getPrintArea(index) ?: continue
                if (plan.rows.containsKey(index)) {
                    dropped += "print areas of sheets whose rows were filtered"
                    continue
                }
                runCatching { target.setPrintArea(indexMap[index], area.substringAfter('!')) }
            }
            for (name in source.allNames) {
                if (name.isFunctionName || name.nameName.startsWith("_xlnm.") || name.nameName in BUILT_IN_NAMES) continue
                var formula = name.refersToFormula ?: continue
                val scope = if (name.sheetIndex >= 0) indexMap.getOrElse(name.sheetIndex) { -1 } else -1
                if (name.sheetIndex >= 0 && scope < 0) continue
                if (checkRefs) {
                    val refs = SheetRefs.names(formula)
                    if (refs.any { it in filtered }) {
                        dropped += "names that refer to sheets whose rows were filtered (${name.nameName})"
                        continue
                    }
                    if (refs.any { it !in copied }) {
                        dropped += "names that refer to sheets not in this output (${name.nameName})"
                        continue
                    }
                    formula = SheetRefs.rename(formula, renames)
                }
                if (sources > 0 && target.getNames(name.nameName).any { it.sheetIndex == scope }) {
                    dropped += "names an earlier input already defines (${name.nameName})"
                    continue
                }
                try {
                    // As cell formulas: an xls needs the hidden names of later functions first, and before the name that
                    // calls them, else Excel reads the name as #N/A (Q214 (a), D409, D410).
                    // zh-CN: 与单元格公式相同: xls 要先建好后续新增函数的隐藏名称, 并且排在调用它们的名称之前, 否则 Excel 把该名称读成 #N/A
                    // (Q214 (a), D409, D410).
                    val prepared = XlsFutureFunctions.prepare(target, formula)
                    val copy = target.createName()
                    copy.nameName = name.nameName
                    if (scope >= 0) copy.sheetIndex = scope
                    copy.refersToFormula = prepared
                    name.comment?.let { copy.comment = it }
                } catch (e: RuntimeException) {
                    target.getName(name.nameName)?.takeIf { it.refersToFormula == null }?.let { target.removeName(it) }
                    dropped += "names that cannot be written (${name.nameName})"
                }
            }
        }

        /** The target style for the source [style], made once per distinct look. zh-CN: 源样式 [style] 对应的目标样式, 每种外观只生成一次. */
        private fun style(style: CellStyle): CellStyle = styles.getOrPut(StyleCache.idOf(style)) {
            val key = styleKey(style)
            stylesByKey[key]?.let { return@getOrPut it }
            val limit = if (toXls) StyleCache.MAX_STYLES_XLS else StyleCache.MAX_STYLES_XLSX
            if (target.numCellStyles >= limit) throw XlsxFailure.limitExceeded("the workbook needs more than $limit styles, the most $family holds")
            val created = target.createCellStyle()
            styleProps(style, created)
            created.setFont(font(source.getFontAt(style.fontIndex)))
            stylesByKey[key] = created
            created
        }

        /** The cell look of [style] as text, for sharing one target style. zh-CN: [style] 的单元格外观文本, 用于共用一个目标样式. */
        private fun styleKey(style: CellStyle): String = listOf(
            style.alignment, style.verticalAlignment, style.wrapText, style.indention, rotation(style), style.locked, style.hidden, style.shrinkToFit,
            style.quotePrefixed, style.borderTop, style.borderBottom, style.borderLeft, style.borderRight,
            rgb(borderColor(style, 0)), rgb(borderColor(style, 1)), rgb(borderColor(style, 2)), rgb(borderColor(style, 3)),
            style.fillPattern, rgb(style.fillForegroundColorColor), rgb(style.fillBackgroundColorColor), style.dataFormatString,
            fontKey(source.getFontAt(style.fontIndex)),
        ).joinToString("|")

        private fun styleProps(from: CellStyle, to: CellStyle) {
            to.alignment = from.alignment
            to.verticalAlignment = from.verticalAlignment
            to.wrapText = from.wrapText
            to.indention = if (toXls) minOf(from.indention.toInt(), MAX_INDENT_XLS).toShort() else from.indention
            to.rotation = rotation(from).toShort()
            to.locked = from.locked
            to.hidden = from.hidden
            to.shrinkToFit = from.shrinkToFit
            to.quotePrefixed = from.quotePrefixed
            to.borderTop = from.borderTop
            to.borderBottom = from.borderBottom
            to.borderLeft = from.borderLeft
            to.borderRight = from.borderRight
            for (side in 0..3) {
                val rgb = rgb(borderColor(from, side)) ?: continue
                if (to is XSSFCellStyle) {
                    val color = xssfColor(rgb)
                    when (side) {
                        0 -> to.setTopBorderColor(color)
                        1 -> to.setBottomBorderColor(color)
                        2 -> to.setLeftBorderColor(color)
                        else -> to.setRightBorderColor(color)
                    }
                } else {
                    val index = paletteIndex(rgb)
                    when (side) {
                        0 -> to.topBorderColor = index
                        1 -> to.bottomBorderColor = index
                        2 -> to.leftBorderColor = index
                        else -> to.rightBorderColor = index
                    }
                }
            }
            to.fillPattern = from.fillPattern
            if (from.fillPattern != FillPatternType.NO_FILL) {
                rgb(from.fillForegroundColorColor)?.let { if (to is XSSFCellStyle) to.setFillForegroundColor(xssfColor(it)) else to.fillForegroundColor = paletteIndex(it) }
                rgb(from.fillBackgroundColorColor)?.let { if (to is XSSFCellStyle) to.setFillBackgroundColor(xssfColor(it)) else to.fillBackgroundColor = paletteIndex(it) }
            }
            to.dataFormat = formats.getFormat(from.dataFormatString ?: GENERAL)
        }

        /** Rotation as HSSF reads it: -90 to 90, or 255 for vertical text. zh-CN: HSSF 读法的旋转角: -90 到 90, 竖排为 255. */
        private fun rotation(style: CellStyle): Int {
            val value = style.rotation.toInt()
            return if (style is XSSFCellStyle && value in 91..180) 90 - value else value
        }

        private fun borderColor(style: CellStyle, side: Int): Color? = when (style) {
            is XSSFCellStyle -> when (side) {
                0 -> style.topBorderXSSFColor
                1 -> style.bottomBorderXSSFColor
                2 -> style.leftBorderXSSFColor
                else -> style.rightBorderXSSFColor
            }
            else -> palette(
                when (side) {
                    0 -> style.topBorderColor
                    1 -> style.bottomBorderColor
                    2 -> style.leftBorderColor
                    else -> style.rightBorderColor
                },
            )
        }

        private fun palette(index: Short): HSSFColor? = (source as? HSSFWorkbook)?.customPalette?.getColor(index)

        /** The target font for [font], one per distinct look. zh-CN: [font] 对应的目标字体, 每种外观一个. */
        private fun font(font: Font): Font {
            val key = fontKey(font)
            return fontsByKey.getOrPut(key) { target.createFont().also { fontProps(font, it) } }
        }

        private fun fontKey(font: Font): String = listOf(
            font.fontName, font.fontHeight, font.bold, font.italic, font.underline, font.strikeout, font.typeOffset, font.charSet, rgb(fontColor(font)),
        ).joinToString("|")

        private fun fontProps(from: Font, to: Font) {
            to.fontName = from.fontName
            to.fontHeight = from.fontHeight
            to.bold = from.bold
            to.italic = from.italic
            to.underline = from.underline
            to.strikeout = from.strikeout
            to.typeOffset = from.typeOffset
            to.charSet = from.charSet
            val rgb = rgb(fontColor(from))
            when {
                rgb == null -> if (to is HSSFFont) to.color = HSSFFont.COLOR_NORMAL
                to is XSSFFont -> to.setColor(xssfColor(rgb))
                else -> to.color = paletteIndex(rgb)
            }
        }

        private fun fontColor(font: Font): Color? = when (font) {
            is XSSFFont -> font.xssfColor
            is HSSFFont -> font.getHSSFColor(source as HSSFWorkbook)
            else -> null
        }

        /** A rich text in the target workbook, its runs with converted fonts. zh-CN: 目标工作簿中的富文本, 其片段使用转换后的字体. */
        private fun richText(rich: RichTextString): RichTextString {
            val text = rich.string
            val copy = target.creationHelper.createRichTextString(text)
            for (i in 0 until rich.numFormattingRuns()) {
                val start = rich.getIndexOfFormattingRun(i)
                val font: Font? = when (rich) {
                    is XSSFRichTextString -> rich.getFontOfFormattingRun(i)
                    is HSSFRichTextString -> source.getFontAt(rich.getFontOfFormattingRun(i).toInt())
                    else -> null
                }
                val end = when (rich) {
                    is XSSFRichTextString -> start + rich.getLengthOfFormattingRun(i)
                    else -> if (i + 1 < rich.numFormattingRuns()) rich.getIndexOfFormattingRun(i + 1) else text.length
                }
                if (font != null && start < end && end <= text.length) copy.applyFont(start, end, font(font))
            }
            return copy
        }

        /** `0xRRGGBB` of [color]; null for automatic or no color. zh-CN: [color] 的 `0xRRGGBB`; 自动色或无颜色为 null. */
        private fun rgb(color: Color?): Int? = when (color) {
            is XSSFColor -> if (color.isAuto) null else (color.rgbWithTint ?: color.rgb)?.let { bytes ->
                val n = bytes.size
                if (n < 3) null else ((bytes[n - 3].toInt() and 0xFF) shl 16) or ((bytes[n - 2].toInt() and 0xFF) shl 8) or (bytes[n - 1].toInt() and 0xFF)
            }
            is HSSFColor -> if (color.index == HSSFColor.HSSFColorPredefined.AUTOMATIC.index) null else color.triplet.let { (r, g, b) -> (r.toInt() shl 16) or (g.toInt() shl 8) or b.toInt() }
            else -> null
        }

    }

    companion object {

        /**
         * A new workbook of the other family holding [source]; the caller closes it. Notes on what changed go to [warnings].
         * zh-CN: 承载 [source] 的另一种格式的新工作簿, 由调用方关闭. 有变化之处记入 [warnings].
         */
        fun copy(source: Workbook, toXls: Boolean, warnings: MutableList<String>, op: Op? = null, progress: RowProgress? = null): Workbook {
            val copier = start(toXls, warnings, op, progress)
            try {
                copier.add(source)
                return copier.finish()
            } catch (e: Throwable) {
                runCatching { copier.workbook.close() }
                throw e
            }
        }

        /**
         * A copier into a new xls ([xls]) or xlsx workbook, for [add] and [finish]; the caller closes [workbook], also on
         * failure. [label] names the copy in the warning listing what was not kept.
         * zh-CN: 复制到新的 xls ([xls]) 或 xlsx 工作簿的复制器, 供 [add] 与 [finish] 使用; 调用方关闭 [workbook], 失败时也要关闭. [label] 是警告中
         * 列出未保留内容时对副本的称呼.
         */
        fun start(xls: Boolean, warnings: MutableList<String>, op: Op? = null, progress: RowProgress? = null, label: String? = null): WorkbookCopier {
            val target: Workbook = if (xls) HSSFWorkbook() else XSSFWorkbook()
            return WorkbookCopier(target, warnings, op, progress, label ?: "the ${if (xls) "xls" else "xlsx"} copy")
        }

        /**
         * Whether [workbook] uses the 1904 date system. An xls workbook is asked through its record: the flag of
         * `InternalWorkbook` is read once on load and misses a conversion made in memory.
         * zh-CN: [workbook] 是否使用 1904 日期系统. xls 工作簿经其记录判断: `InternalWorkbook` 的标志只在加载时读取一次, 看不到内存中转换所做的设置.
         */
        fun date1904(workbook: Workbook): Boolean = when (workbook) {
            is XSSFWorkbook -> workbook.isDate1904
            is HSSFWorkbook -> (workbook.internalWorkbook.findFirstRecordBySid(DateWindow1904Record.sid) as? DateWindow1904Record)?.windowing?.toInt() == 1
            else -> false
        }

        /** The cell style cells without one use: 0 in xlsx, 15 in xls. zh-CN: 无样式单元格使用的样式: xlsx 为 0, xls 为 15. */
        fun defaultStyleIndex(workbook: Workbook): Int = if (workbook is HSSFWorkbook) 15 else 0

        private const val CANCEL_ROWS = 1024

        /** Rows between progress reports. zh-CN: 两次进度报告之间的行数. */
        private const val TICK_ROWS = 256L

        /** Days between the epochs of the 1900 and 1904 date systems. zh-CN: 1900 与 1904 日期系统起点之间的天数. */
        private const val DAYS_1904 = 1462.0

        private const val MAX_COLUMN_WIDTH = 255 * 256

        private const val MAX_INDENT_XLS = 15

        private const val GENERAL = "General"

        private const val FILTER_DATABASE = "_FilterDatabase"

        private val XLS_PICTURES = setOf(
            Workbook.PICTURE_TYPE_PNG, Workbook.PICTURE_TYPE_JPEG, Workbook.PICTURE_TYPE_DIB, Workbook.PICTURE_TYPE_EMF,
            Workbook.PICTURE_TYPE_WMF, Workbook.PICTURE_TYPE_PICT,
        )

        /** Built-in names of xls, written by POI from their own APIs. zh-CN: xls 的内置名称, 由 POI 通过各自的接口写出. */
        private val BUILT_IN_NAMES = setOf(
            "Consolidate_Area", "Auto_Open", "Auto_Close", "Extract", "Database", "Criteria", "Print_Area", "Print_Titles",
            "Recorder", "Data_Form", "Auto_Activate", "Auto_Deactivate", "Sheet_Title", FILTER_DATABASE,
        )
    }

}
