package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.X14Rules
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.FormulaText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps.Axis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.record.DVRecord
import org.apache.poi.hssf.record.aggregates.DataValidityTable
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.ss.formula.FormulaShifter
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.Area2DPtgBase
import org.apache.poi.ss.formula.ptg.Area3DPtg
import org.apache.poi.ss.formula.ptg.Area3DPxg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.RefNPtg
import org.apache.poi.ss.formula.ptg.RefPtg
import org.apache.poi.ss.formula.ptg.Ref3DPtg
import org.apache.poi.ss.formula.ptg.Ref3DPxg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.AreaReference
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlCursor
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellFormulaType

/**
 * Keeps the references of a workbook in step with the rows and columns a fill copies and deletes (roadmap P9.2, P9.3).
 * [RowColumnOps] moves what lies after an insertion or a deletion; this adds what a fill needs on top of it: an area
 * ending on the last row or column of a block grows over the copies ([expand]), a reference falling wholly in deleted
 * rows or columns points at the last row or column of the sheet instead of turning into #REF! ([repoint]), and the
 * chart series, which [RowColumnOps] leaves where they are, move too ([inserted], [deleted]).
 * zh-CN: 使工作簿中的引用与填充所复制和删除的行列保持一致 (路线图 P9.2, P9.3). [RowColumnOps] 移动插入或删除位置之后的内容; 这里补上填充
 * 额外需要的: 末行或末列落在块上的区域扩展到各份副本 ([expand]), 整个落在被删行列中的引用改指向工作表的最后一行或列, 而不是变成 #REF!
 * ([repoint]), 以及 [RowColumnOps] 不移动的图表系列也随之移动 ([inserted], [deleted]).
 */
internal class FillRefs(private val workbook: Workbook) {

    val text: FormulaText = FormulaText.of(workbook) ?: throw XlsxFailure.unsupported("template filling supports xlsx and xls workbooks")

    private val version = workbook.spreadsheetVersion

    /** The sheet the references point into. zh-CN: 引用所指向的工作表. */
    private class Target(val sheet: Sheet, val index: Int, val extern: Int)

    /** Changes one reference to the target sheet; answers whether it changed. zh-CN: 修改一个指向目标工作表的引用; 返回是否有改动. */
    private interface Edit {
        fun area(p: AreaPtgBase): Boolean
        fun ref(p: RefPtgBase): Boolean
    }

    private fun target(sheet: Sheet): Target {
        val index = workbook.getSheetIndex(sheet)
        return Target(sheet, index, text.shiftIndex(index))
    }

    fun max(axis: Axis): Int = if (axis == Axis.ROWS) version.lastRowIndex else version.lastColumnIndex

    /**
     * Turns the shared formulas of an xlsx workbook into plain ones, so that a formula can change without dragging the
     * cells that share it along (POI keeps the shared text on the first cell only).
     * zh-CN: 把 xlsx 工作簿的共享公式转为普通公式, 使改动一个公式时不会牵连共享它的单元格 (POI 只在首个单元格上保存共享文本).
     */
    fun unshare() {
        if (workbook !is XSSFWorkbook) return
        for (sheet in workbook) {
            val dependents = ArrayList<Pair<org.apache.poi.xssf.usermodel.XSSFCell, String>>()
            val masters = ArrayList<Pair<org.apache.poi.xssf.usermodel.XSSFCell, String>>()
            for (row in sheet) {
                for (cell in row) {
                    if (cell.cellType != CellType.FORMULA) continue
                    val xssf = cell as org.apache.poi.xssf.usermodel.XSSFCell
                    val f = xssf.ctCell.f ?: continue
                    if (f.t != STCellFormulaType.SHARED) continue
                    val formula = runCatching { cell.cellFormula }.getOrNull() ?: continue
                    if (f.stringValue.isNullOrEmpty()) dependents += xssf to formula else masters += xssf to formula
                }
            }
            for ((cell, formula) in dependents + masters) {
                cell.ctCell.f = CTCellFormula.Factory.newInstance().apply { stringValue = formula }
            }
        }
    }

    // ---------------------------------------------------------------- expand

    /**
     * After [count] rows or columns were inserted right after the block [first]..[last] on [axis]: areas whose last row
     * or column falls in the block grow by [count], from cells outside the block of any sheet, names, chart series,
     * conditional formats, validations, tables and the auto filter. Formulas of cells [inside] the block grow only
     * absolute areas (`$D$5:$D$5`); their relative references move with each copy instead.
     * zh-CN: 在块 [first]..[last] 之后紧接着插入了 [count] 行或列: 末行或末列落在块中的区域扩展 [count], 范围包括任意工作表上块外单元格的公式,
     * 名称, 图表系列, 条件格式, 有效性, 表格与自动筛选. 块内 ([inside]) 单元格的公式只扩展绝对引用的区域 (`$D$5:$D$5`), 相对引用改为随各份副本移动.
     */
    fun expand(sheet: Sheet, axis: Axis, first: Int, last: Int, count: Int, inside: (row: Int, column: Int) -> Boolean) {
        val target = target(sheet)
        val outside = growing(axis, first, last, count, absoluteOnly = false)
        val within = growing(axis, first, last, count, absoluteOnly = true)
        cells(target, colon = true) { host, row, column -> if (host == target.index && inside(row, column)) within else outside }
        names(target, outside)
        charts { formula, series -> chartFormula(formula, series, target, outside) }
        val grow = { range: CellRangeAddress -> grown(range, axis, first, last, count) }
        conditionalFormats(sheet, grow)
        validations(sheet, grow)
        if (sheet is XSSFSheet && axis == Axis.ROWS) {
            tables(sheet, first, last, count)
            autoFilter(sheet, grow)
        }
    }

    private fun growing(axis: Axis, first: Int, last: Int, count: Int, absoluteOnly: Boolean) = object : Edit {
        override fun area(p: AreaPtgBase): Boolean {
            val end = if (axis == Axis.ROWS) p.lastRow else p.lastColumn
            if (end !in first..last) return false
            if (absoluteOnly && (if (axis == Axis.ROWS) p.isLastRowRelative else p.isLastColRelative)) return false
            val grown = minOf(end + count, max(axis))
            if (axis == Axis.ROWS) p.lastRow = grown else p.lastColumn = grown
            return true
        }

        override fun ref(p: RefPtgBase): Boolean = false
    }

    private fun grown(range: CellRangeAddress, axis: Axis, first: Int, last: Int, count: Int): CellRangeAddress? {
        val end = if (axis == Axis.ROWS) range.lastRow else range.lastColumn
        if (end !in first..last) return null
        val grown = minOf(end + count, max(axis))
        return if (axis == Axis.ROWS) {
            CellRangeAddress(range.firstRow, grown, range.firstColumn, range.lastColumn)
        } else {
            CellRangeAddress(range.firstRow, range.lastRow, range.firstColumn, grown)
        }
    }

    /** Tables whose last row is in the block take the copies as data rows. zh-CN: 末行在块中的表格把各份副本作为数据行. */
    private fun tables(sheet: XSSFSheet, first: Int, last: Int, count: Int) {
        for (table in sheet.tables) {
            val area = table.area ?: continue
            val lastRow = area.lastCell.row
            if (lastRow !in first..last) continue
            val firstCell = area.firstCell
            val lastColumn = area.lastCell.col.toInt()
            val grownRow = minOf(lastRow + count, version.lastRowIndex)
            table.setArea(AreaReference(CellReference(firstCell.row, firstCell.col.toInt()), CellReference(grownRow, lastColumn), version))
            val ct = table.ctTable
            if (ct.isSetAutoFilter) {
                val lastData = maxOf(grownRow - table.totalsRowCount, firstCell.row)
                ct.autoFilter.ref = AreaReference(CellReference(firstCell.row, firstCell.col.toInt()), CellReference(lastData, lastColumn), version).formatAsString()
            }
        }
    }

    private fun autoFilter(sheet: XSSFSheet, map: (CellRangeAddress) -> CellRangeAddress?) {
        val worksheet = sheet.ctWorksheet
        if (!worksheet.isSetAutoFilter) return
        val ref = worksheet.autoFilter.ref ?: return
        val range = runCatching { CellRangeAddress.valueOf(ref) }.getOrNull() ?: return
        map(range)?.let { worksheet.autoFilter.ref = it.formatAsString() }
    }

    // ---------------------------------------------------------------- delete

    /**
     * Before the [runs] of rows or columns (0-based, disjoint) are deleted: references falling wholly in one run point at
     * the last row or column of the sheet, which stays blank, so that a total over an empty block reads 0 and not #REF!.
     * zh-CN: 在删除各段行或列 [runs] (0 基, 互不相交) 之前: 整个落在某一段中的引用改指向工作表的最后一行或列 (始终为空), 使空块的合计为 0
     * 而不是 #REF!.
     */
    fun repoint(sheet: Sheet, axis: Axis, runs: List<IntRange>) {
        if (runs.isEmpty()) return
        val target = target(sheet)
        val sorted = runs.sortedBy { it.first }
        fun runOf(index: Int): IntRange? {
            var low = 0
            var high = sorted.size - 1
            while (low <= high) {
                val mid = (low + high) ushr 1
                val run = sorted[mid]
                when {
                    index < run.first -> high = mid - 1
                    index > run.last -> low = mid + 1
                    else -> return run
                }
            }
            return null
        }
        val end = max(axis)
        val edit = object : Edit {
            override fun area(p: AreaPtgBase): Boolean {
                val lo = if (axis == Axis.ROWS) p.firstRow else p.firstColumn
                val hi = if (axis == Axis.ROWS) p.lastRow else p.lastColumn
                val run = runOf(lo) ?: return false
                if (hi > run.last) return false
                if (axis == Axis.ROWS) {
                    p.firstRow = end
                    p.lastRow = end
                } else {
                    p.firstColumn = end
                    p.lastColumn = end
                }
                return true
            }

            override fun ref(p: RefPtgBase): Boolean {
                val index = if (axis == Axis.ROWS) p.row else p.column
                if (runOf(index) == null) return false
                if (axis == Axis.ROWS) p.row = end else p.column = end
                return true
            }
        }
        cells(target, colon = false) { host, row, column -> if (host == target.index && runOf(axis.pick(row, column)) != null) null else edit }
        names(target, edit)
        charts { formula, _ -> chartFormula(formula, false, target, edit) }
    }

    // ---------------------------------------------------------------- moves RowColumnOps leaves

    /** After [RowColumnOps] inserted [count] rows or columns at 0-based [at]. zh-CN: [RowColumnOps] 在 0 基 [at] 处插入 [count] 行或列之后. */
    fun inserted(sheet: Sheet, axis: Axis, at: Int, count: Int) = moved(sheet, RowColumnOps.Shift(axis, at, count, true, max(axis)))

    /** After [RowColumnOps] deleted [count] rows or columns at 0-based [at]. zh-CN: [RowColumnOps] 在 0 基 [at] 处删除 [count] 行或列之后. */
    fun deleted(sheet: Sheet, axis: Axis, at: Int, count: Int) = moved(sheet, RowColumnOps.Shift(axis, at, count, false, max(axis)))

    private fun moved(sheet: Sheet, s: RowColumnOps.Shift) {
        val target = target(sheet)
        val range = when {
            s.insert && s.at <= s.last - s.count -> Triple(s.at, s.last - s.count, s.count)
            !s.insert && s.end < s.last -> Triple(s.end + 1, s.last, -s.count)
            else -> null
        }
        if (range != null) {
            val (from, to, n) = range
            val shifter = if (s.axis == Axis.ROWS) {
                FormulaShifter.createForRowShift(target.extern, sheet.sheetName, from, to, n, version)
            } else {
                FormulaShifter.createForColumnShift(target.extern, sheet.sheetName, from, to, n, version)
            }
            charts { formula, _ ->
                parse(formula, FormulaType.NAMEDRANGE, 0, 0)?.takeIf { shifter.adjustFormula(it, -1) }?.let { text.render(it) }
            }
        }
        // xls validations move with RowColumnOps since Q212 (a) (decision D405). zh-CN: Q212 (a) 起 xls 有效性由 RowColumnOps 移动 (决策 D405).
    }

    // ---------------------------------------------------------------- holders

    private fun parse(formula: String, type: FormulaType, sheetIndex: Int, row: Int): Array<Ptg>? =
        runCatching { text.parse(formula, type, sheetIndex, row) }.getOrNull()

    /**
     * Edits the references to [target] in each cell formula of the workbook that [editAt] gives an edit for (host sheet
     * index, 0-based row and column). Array formulas and formulas with structured or external references (`[`) are left
     * alone: tables grow with their areas.
     * zh-CN: 对 [editAt] 给出修改方式 (所在工作表索引, 0 基行列) 的每个单元格公式修改其中指向 [target] 的引用. 数组公式与含结构化或外部引用
     * (`[`) 的公式保持不变: 表格随其区域扩展.
     */
    private fun cells(target: Target, colon: Boolean, editAt: (host: Int, row: Int, column: Int) -> Edit?) {
        val xssf = workbook as? XSSFWorkbook
        val validation = xssf?.cellFormulaValidation
        xssf?.cellFormulaValidation = false
        try {
            val name = target.sheet.sheetName
            for (i in 0 until workbook.numberOfSheets) {
                val sheet = workbook.getSheetAt(i)
                for (row in sheet) {
                    for (cell in row) {
                        if (cell.cellType != CellType.FORMULA || cell.isPartOfArrayFormulaGroup) continue
                        val formula = cell.cellFormula
                        if ('[' in formula || (colon && ':' !in formula)) continue
                        if (i != target.index && !formula.contains(name, ignoreCase = true)) continue
                        val edit = editAt(i, cell.rowIndex, cell.columnIndex) ?: continue
                        val ptgs = parse(formula, FormulaType.CELL, i, cell.rowIndex) ?: continue
                        if (apply(ptgs, target, i, edit)) cell.cellFormula = text.render(ptgs)
                    }
                }
            }
        } finally {
            if (validation != null) xssf.cellFormulaValidation = validation
        }
    }

    private fun names(target: Target, edit: Edit) {
        val name = target.sheet.sheetName
        for (defined in workbook.allNames) {
            if (defined.isFunctionName) continue
            val formula = runCatching { defined.refersToFormula }.getOrNull() ?: continue
            if ('[' in formula || !formula.contains(name, ignoreCase = true)) continue
            val ptgs = parse(formula, FormulaType.NAMEDRANGE, maxOf(defined.sheetIndex, 0), 0) ?: continue
            if (apply(ptgs, target, -1, edit)) defined.refersToFormula = text.render(ptgs)
        }
    }

    /**
     * Rewrites the references (`c:f`) of every xlsx chart with [edit], which answers the new text or null to keep it;
     * `series` tells the data of a series (values, categories, x, y, bubble sizes) from titles and series names.
     * zh-CN: 用 [edit] 改写每个 xlsx 图表的引用 (`c:f`), [edit] 返回新文本或 null (保持不变); `series` 区分系列数据 (值, 分类, x, y,
     * 气泡大小) 与标题和系列名.
     */
    private fun charts(edit: (formula: String, series: Boolean) -> String?) {
        if (workbook !is XSSFWorkbook) return
        for (sheet in workbook) {
            val drawing = (sheet as? XSSFSheet)?.drawingPatriarch ?: continue
            for (chart in drawing.charts) {
                chart.ctChartSpace.newCursor().use { cursor ->
                    while (cursor.toNextToken() != XmlCursor.TokenType.NONE) {
                        if (!cursor.isStart) continue
                        val name = cursor.name
                        if (name.localPart != "f" || name.namespaceURI != CHART_NS) continue
                        cursor.push()
                        val series = cursor.toParent() && cursor.toParent() && cursor.name.localPart in SERIES_DATA
                        cursor.pop()
                        edit(cursor.textValue, series)?.let { cursor.textValue = it }
                    }
                }
            }
        }
    }

    /**
     * Applies [edit] to a chart reference. A series of one cell in the block grows like an area, since a chart drawn
     * from a one-row template is meant to cover every item.
     * zh-CN: 对图表引用应用 [edit]. 落在块中的单格系列也像区域一样扩展, 因为从单行模板画出的图表本就要覆盖每一项.
     */
    private fun chartFormula(formula: String, series: Boolean, target: Target, edit: Edit): String? {
        val ptgs = parse(formula, FormulaType.NAMEDRANGE, 0, 0) ?: return null
        if (series && ptgs.size == 1 && (ptgs[0] is Ref3DPxg)) {
            val bang = formula.lastIndexOf('!')
            val area = if (bang > 0) parse(formula + ":" + formula.substring(bang + 1), FormulaType.NAMEDRANGE, 0, 0) else null
            if (area != null && apply(area, target, -1, edit)) return text.render(area)
        }
        return if (apply(ptgs, target, -1, edit)) text.render(ptgs) else null
    }

    private fun conditionalFormats(sheet: Sheet, map: (CellRangeAddress) -> CellRangeAddress?) {
        val formatting = sheet.sheetConditionalFormatting
        for (i in 0 until formatting.numConditionalFormattings) {
            val cf = formatting.getConditionalFormattingAt(i)
            var changed = false
            val ranges = cf.formattingRanges.map { range -> map(range)?.also { changed = true } ?: range }
            if (changed) cf.formattingRanges = ranges.toTypedArray()
        }
        if (sheet is XSSFSheet) extensionRules(sheet, map)
    }

    /**
     * The ranges of the x14 conditional formats and validations of [sheet] (Q233 (b), D413), as for the 2007 ones.
     * zh-CN: [sheet] 中 x14 条件格式与有效性的区域 (Q233 (b), D413), 与 2007 规则相同.
     */
    private fun extensionRules(sheet: XSSFSheet, map: (CellRangeAddress) -> CellRangeAddress?) {
        val worksheet = sheet.ctWorksheet
        for (entry in X14Rules.formattings(worksheet) + X14Rules.validations(worksheet)) {
            var changed = false
            val mapped = entry.sqref.map { ref ->
                val range = runCatching { CellRangeAddress.valueOf(ref) }.getOrNull()
                range?.let(map)?.also { changed = true }?.formatAsString() ?: ref
            }
            if (changed) entry.setSqref(mapped)
        }
    }

    private fun validations(sheet: Sheet, map: (CellRangeAddress) -> CellRangeAddress?) {
        when (sheet) {
            is XSSFSheet -> {
                val worksheet = sheet.ctWorksheet
                if (!worksheet.isSetDataValidations) return
                for (validation in worksheet.dataValidations.dataValidationArray) {
                    val refs = validation.sqref.orEmpty().flatMap { it.toString().split(' ') }.filter { it.isNotBlank() }
                    var changed = false
                    val mapped = refs.map { ref ->
                        val range = runCatching { CellRangeAddress.valueOf(ref) }.getOrNull()
                        range?.let(map)?.also { changed = true }?.formatAsString() ?: ref
                    }
                    if (changed) validation.sqref = mapped
                }
            }
            is HSSFSheet -> xlsValidations(sheet, map)
        }
    }

    /**
     * Maps the ranges of the xls validation records in place (the sheet keeps its own reference to the record block, see
     * `Validations`); a deleted range points at the last row or column, since a record cannot lose all its ranges.
     * zh-CN: 原地映射 xls 有效性记录的范围 (工作表自己保留着记录块的引用, 见 `Validations`); 记录不能没有范围, 被删除的范围改指向最后一行或列.
     */
    private fun xlsValidations(sheet: HSSFSheet, map: (CellRangeAddress) -> CellRangeAddress?) {
        val table = sheet.sheet.records.firstOrNull { it is DataValidityTable } as DataValidityTable? ?: return
        table.visitContainedRecords { record ->
            if (record !is DVRecord) return@visitContainedRecords
            val list = record.cellRangeAddress
            for (i in 0 until list.countRanges()) {
                val range = list.getCellRangeAddress(i)
                val mapped = map(range) ?: continue
                range.firstRow = mapped.firstRow
                range.lastRow = mapped.lastRow
                range.firstColumn = mapped.firstColumn
                range.lastColumn = mapped.lastColumn
            }
        }
    }

    /**
     * Applies [edit] to the references of [ptgs] that point into [target]: 3D references naming it, and plain ones in a
     * cell formula of the sheet itself ([host]).
     * zh-CN: 对 [ptgs] 中指向 [target] 的引用应用 [edit]: 指名该工作表的三维引用, 以及该工作表自身 ([host]) 单元格公式中的普通引用.
     */
    private fun apply(ptgs: Array<Ptg>, target: Target, host: Int, edit: Edit): Boolean {
        var changed = false
        for (ptg in ptgs) {
            val on = when (ptg) {
                is Area3DPxg -> local(ptg.externalWorkbookNumber, ptg.sheetName, ptg.lastSheetName, target)
                is Ref3DPxg -> local(ptg.externalWorkbookNumber, ptg.sheetName, ptg.lastSheetName, target)
                is Area3DPtg -> ptg.externSheetIndex == target.extern
                is Ref3DPtg -> ptg.externSheetIndex == target.extern
                is Area2DPtgBase, is RefPtg, is RefNPtg -> host == target.index
                else -> false
            }
            if (!on) continue
            val edited = when (ptg) {
                is AreaPtgBase -> edit.area(ptg)
                is RefPtgBase -> edit.ref(ptg)
                else -> false
            }
            changed = edited || changed
        }
        return changed
    }

    private fun local(book: Int, sheet: String?, lastSheet: String?, target: Target): Boolean =
        book < 1 && lastSheet == null && sheet != null && sheet.equals(target.sheet.sheetName, ignoreCase = true)

    private companion object {
        const val CHART_NS = "http://schemas.openxmlformats.org/drawingml/2006/chart"

        /** The elements holding the data of a series. zh-CN: 存放系列数据的元素. */
        val SERIES_DATA = setOf("val", "cat", "xVal", "yVal", "bubbleSize")
    }

}
