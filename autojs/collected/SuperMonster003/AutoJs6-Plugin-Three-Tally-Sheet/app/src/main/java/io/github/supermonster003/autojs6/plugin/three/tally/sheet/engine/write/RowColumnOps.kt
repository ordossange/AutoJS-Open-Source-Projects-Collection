package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.X14Rules
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Comments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Links
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaShifter
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Row
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.AreaReference
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFTable
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.xssf.usermodel.helpers.XSSFColumnShifter
import org.autojs.plugin.xlsx.api.XlsxContract
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst

/**
 * `rowColumnOps` (roadmap P2.3): insert and delete rows or columns, clear a range, sort a range by one column. Answers
 * the 1-based index of the sheet.
 *
 * - Inserting and deleting move what lies below or right of the place as Excel does: cells and their formulas (and the
 *   references to them anywhere in the workbook), merges, comments, hyperlinks, pictures, column widths, the auto filter,
 *   tables and data validations of an xlsx sheet. A merge, table or picture across the place grows (insert) or shrinks
 *   (delete); references to deleted cells become `#REF!`. Inserting fails with `LIMIT_EXCEEDED` when it would push
 *   cells off the sheet; splitting an array formula or deleting the header row of a table alone fails with
 *   `INVALID_ARGUMENT`.
 * - `clear` empties the range like Excel's Clear All: values, formulas, styles, comments, hyperlinks and the merges
 *   inside it; pictures stay.
 * - `sort` orders the rows of the range by `column` (a letter inside the range), ascending unless `desc`, keeping the
 *   first row when `hasHeader`: numbers, then text (ignoring case), then booleans, then errors; empty cells always last;
 *   equal keys keep their order. Values, formulas (relative references moved with the row), styles, comments and
 *   hyperlinks inside the range move with their row. A range with merged cells or array formulas fails with
 *   `INVALID_ARGUMENT`.
 *
 * zh-CN: `rowColumnOps` (路线图 P2.3): 插入与删除行或列, 清除范围, 按一列排序范围. 返回工作表的 1 基索引. 插入与删除像 Excel 那样移动位置下方
 * 或右侧的内容: 单元格及其公式 (以及工作簿中对它们的引用), 合并区域, 批注, 超链接, 图片, 列宽, 以及 xlsx 工作表的自动筛选, 表格与数据有效性.
 * 跨越该位置的合并区域, 表格或图片随之增大 (插入) 或缩小 (删除); 对已删除单元格的引用变为 `#REF!`. 插入会把单元格挤出工作表时报
 * `LIMIT_EXCEEDED`; 拆开数组公式或单独删除表格的标题行报 `INVALID_ARGUMENT`. `clear` 像 Excel 的 "全部清除" 那样清空范围: 值, 公式, 样式,
 * 批注, 超链接以及范围内的合并区域; 图片保留. `sort` 按 `column` (范围内的列字母) 排序范围内的行, 默认升序, `desc` 为降序, `hasHeader`
 * 时保留首行: 数字, 然后文本 (不区分大小写), 然后布尔值, 然后错误值; 空单元格总在最后; 键相同的行保持原顺序. 范围内的值, 公式 (相对引用随行
 * 移动), 样式, 批注与超链接随行移动. 含合并单元格或数组公式的范围报 `INVALID_ARGUMENT`.
 */
class RowColumnOps(private val editor: BookEditor) {

    private val limits get() = editor.limits

    fun apply(options: XlsxOptions, op: Op? = null): Int {
        val kind = options.choice(XlsxContract.KEY_ROW_COLUMN_OP, XlsxContract.ROW_COLUMN_OPS, null)
            ?: throw XlsxFailure.invalid("rowColumnOps needs ${XlsxContract.KEY_ROW_COLUMN_OP}")
        val meta = editor.view.resolve(options.sheet())
        editor.materialize(op)
        val sheet = editor.sheet(meta)
        try {
            when (kind) {
                XlsxContract.ROW_COLUMN_OP_INSERT_ROWS -> insert(sheet, Axis.ROWS, at(options, Axis.ROWS), count(options))
                XlsxContract.ROW_COLUMN_OP_DELETE_ROWS -> delete(sheet, Axis.ROWS, at(options, Axis.ROWS), count(options))
                XlsxContract.ROW_COLUMN_OP_INSERT_COLUMNS -> insert(sheet, Axis.COLUMNS, at(options, Axis.COLUMNS), count(options))
                XlsxContract.ROW_COLUMN_OP_DELETE_COLUMNS -> delete(sheet, Axis.COLUMNS, at(options, Axis.COLUMNS), count(options))
                XlsxContract.ROW_COLUMN_OP_CLEAR -> clear(sheet, options.range(limits))
                XlsxContract.ROW_COLUMN_OP_SORT -> sort(
                    sheet, options.range(limits),
                    options.string(XlsxContract.KEY_COLUMN) ?: throw XlsxFailure.invalid("sort needs ${XlsxContract.KEY_COLUMN}"),
                    options.boolean(XlsxContract.KEY_DESC, false),
                    options.boolean(XlsxContract.KEY_HAS_HEADER, false),
                )
                else -> throw XlsxFailure.invalid("unknown ${XlsxContract.KEY_ROW_COLUMN_OP} '$kind'")
            }
        } catch (e: XlsxFailure) {
            throw SheetProps.located(e, meta.name)
        } finally {
            editor.valuesEdited()
        }
        return meta.index
    }

    /** Inserts [count] empty rows or columns before 1-based [at]. zh-CN: 在 1 基 [at] 之前插入 [count] 个空行或空列. */
    fun insert(sheet: Sheet, axis: Axis, at: Int, count: Int) {
        val size = axis.size(sheet)
        if (count < 1) throw XlsxFailure.invalid("${XlsxContract.KEY_COUNT} must be at least 1, got $count")
        if (at < 1 || at.toLong() + count - 1 > size) {
            throw XlsxFailure.limitExceeded("inserting $count ${axis.noun} at ${axis.label(at)} goes beyond the sheet, which has $size")
        }
        val extent = extent(sheet, axis)
        if (extent >= at - 1 && extent + count > size - 1) {
            throw XlsxFailure.limitExceeded("inserting $count ${axis.noun} would push cells beyond the last of the sheet's $size ${axis.noun}")
        }
        shift(sheet, Shift(axis, at - 1, count, true, size - 1))
    }

    /** Deletes [count] rows or columns from 1-based [at]. zh-CN: 从 1 基 [at] 起删除 [count] 行或列. */
    fun delete(sheet: Sheet, axis: Axis, at: Int, count: Int) {
        val size = axis.size(sheet)
        if (count < 1) throw XlsxFailure.invalid("${XlsxContract.KEY_COUNT} must be at least 1, got $count")
        if (at < 1 || at.toLong() + count - 1 > size) throw XlsxFailure.invalid("deleting $count ${axis.noun} at ${axis.label(at)} goes beyond the sheet, which has $size")
        shift(sheet, Shift(axis, at - 1, count, false, size - 1))
    }

    private fun shift(sheet: Sheet, s: Shift) {
        val arrays = arrayFormulas(sheet)
        for (array in arrays) {
            val (first, last) = s.axis.bounds(array)
            val split = if (s.insert) first < s.at && last >= s.at else last >= s.at && first <= s.end && !(first >= s.at && last <= s.end)
            if (split) throw XlsxFailure.invalid("this would change part of the array formula in ${array.formatAsString()}").at(sheet.sheetName, array.formatAsString())
        }
        val tables = (sheet as? XSSFSheet)?.tables.orEmpty()
        if (!s.insert && s.axis == Axis.ROWS) {
            for (table in tables) {
                val area = table.area ?: continue
                val first = area.firstCell.row
                if (table.headerRowCount > 0 && s.deleted(first) && s.span(first, area.lastCell.row) != null) {
                    throw XlsxFailure.invalid("this would delete the header row of the table '${table.name}' alone").at(sheet.sheetName, area.formatAsString())
                }
            }
        }
        val shifter = shifter(sheet, s)
        val moving = movingArrays(sheet, s, arrays, shifter)
        if (!s.insert) {
            for (array in arrays) {
                val (first, last) = s.axis.bounds(array)
                if (first >= s.at && last <= s.end) sheet.removeArrayFormula(cellAt(sheet, array.firstRow, array.firstColumn))
            }
            Comments.take(sheet) { row, column -> s.deleted(s.axis.pick(row, column)) }
            Links.take(sheet) { row, column -> s.deleted(s.axis.pick(row, column)) }
            removeBlock(sheet, s)
        }
        for (array in moving) sheet.removeArrayFormula(cellAt(sheet, array.from.firstRow, array.from.firstColumn))
        val merges = sheet.mergedRegions
        if (merges.isNotEmpty()) sheet.removeMergedRegions(merges.indices.toList())
        // POI moves the offsets of xls rule formulas as if they were rows and columns, leaves xls validations and the texts of
        // xlsx validations where they were, and moves xlsx conditional formats by their top-left cell alone (Q180 (a), Q212 (a),
        // Q232 (a), D372, D405, D407). zh-CN: POI 把 xls 规则公式的偏移当作行列移动, 不移动 xls 有效性与 xlsx 有效性的文本, 并只按左上角单元格
        // 移动 xlsx 条件格式 (Q180 (a), Q212 (a), Q232 (a), D372, D405, D407).
        val rules = (sheet.workbook as? HSSFWorkbook)?.let { XlsRuleShift.hold(it) }
        val xlsxRules = (sheet.workbook as? XSSFWorkbook)?.let { XlsxRuleShift.hold(it) }
        when (s.axis) {
            Axis.ROWS -> moveRows(sheet, s)
            Axis.COLUMNS -> moveColumns(sheet, s, shifter)
        }
        rules?.restore(sheet.workbook.getSheetIndex(sheet), s)
        for (array in moving) sheet.setArrayFormula(array.formula, array.to)
        for (merge in merges) {
            val moved = s.move(merge) ?: continue
            if (moved.numberOfCells >= 2) sheet.addMergedRegionUnsafe(moved)
        }
        anchors(sheet, s)
        if (s.axis == Axis.COLUMNS) columnProps(sheet, s)
        if (sheet is XSSFSheet) {
            autoFilter(sheet, s)
            tables(sheet, tables, s)
            validations(sheet, s)
            extensionRules(sheet, s)
        }
        xlsxRules?.restore(sheet.workbook.getSheetIndex(sheet), s)
    }

    /**
     * The shifter POI applies to the formulas of the workbook for [s] (the cells after the place move), null when no cell
     * moves.
     * zh-CN: POI 针对 [s] 对工作簿公式应用的移位器 (位置之后的单元格移动), 没有单元格移动时为 null.
     */
    private fun shifter(sheet: Sheet, s: Shift): FormulaShifter? {
        val (first, last, n) = when {
            s.insert && s.at <= s.last - s.count -> Triple(s.at, s.last - s.count, s.count)
            !s.insert && s.end < s.last -> Triple(s.end + 1, s.last, -s.count)
            else -> return null
        }
        val workbook = sheet.workbook
        val index = FormulaText.of(workbook)?.shiftIndex(workbook.getSheetIndex(sheet)) ?: return null
        return when (s.axis) {
            Axis.ROWS -> FormulaShifter.createForRowShift(index, sheet.sheetName, first, last, n, workbook.spreadsheetVersion)
            Axis.COLUMNS -> FormulaShifter.createForColumnShift(index, sheet.sheetName, first, last, n, workbook.spreadsheetVersion)
        }
    }

    /** An array formula moving from [from] to [to], its text already adjusted. zh-CN: 从 [from] 移到 [to] 的数组公式, 文本已调整. */
    private class MovingArray(val from: CellRangeAddress, val to: CellRangeAddress, val formula: String)

    /**
     * The array formulas of [arrays] that move. They are taken off and set again at their new place, their references
     * adjusted by [shifter] like every other formula: POI refuses to move rows holding part of one, blanks the single-cell
     * ones it moves, and leaves the ranges of moved columns as they were. Fails before anything changes when a formula
     * cannot be adjusted.
     * zh-CN: [arrays] 中会移动的数组公式. 它们先被取下, 再在新位置重新设置, 其引用像其他公式一样用 [shifter] 调整: POI 拒绝移动含数组公式一部分
     * 的行, 会清空它移动的单单元格数组公式, 并且不更新所移动列中的范围. 有公式无法调整时在任何改动之前失败.
     */
    private fun movingArrays(sheet: Sheet, s: Shift, arrays: List<CellRangeAddress>, shifter: FormulaShifter?): List<MovingArray> {
        if (shifter == null) return emptyList()
        val text = FormulaText.of(sheet.workbook)
        val sheetIndex = sheet.workbook.getSheetIndex(sheet)
        return arrays.mapNotNull { array ->
            val to = s.move(array)?.takeIf { it.formatAsString() != array.formatAsString() } ?: return@mapNotNull null
            val formula = cellAt(sheet, array.firstRow, array.firstColumn).cellFormula
            val adjusted = text?.shifted(formula, FormulaType.ARRAY, sheetIndex, array.firstRow, shifter)
                ?: throw XlsxFailure.unsupported("the array formula {=$formula} cannot be moved").at(sheet.sheetName, array.formatAsString())
            MovingArray(array, to, adjusted)
        }
    }

    private fun moveRows(sheet: Sheet, s: Shift) {
        if (s.insert) {
            if (s.at <= s.last - s.count) sheet.shiftRows(s.at, s.last - s.count, s.count, true, true)
        } else if (s.end < s.last) {
            sheet.shiftRows(s.end + 1, s.last, -s.count, true, true)
        }
    }

    /**
     * Moves the cells of each row within its own extent (POI's `shiftColumns` walks every column of the sheet for each
     * row), then updates the formulas, names, conditional formats and comments as for a shift to the sheet's last column.
     * zh-CN: 逐行在其自身范围内移动单元格 (POI 的 `shiftColumns` 会为每一行遍历工作表的每一列), 然后按移到工作表最后一列的方式更新公式, 名称,
     * 条件格式与批注.
     */
    private fun moveColumns(sheet: Sheet, s: Shift, shifter: FormulaShifter?) {
        for (row in sheet) {
            val lastCell = row.lastCellNum - 1
            if (s.insert) {
                if (lastCell >= s.at) row.shiftCellsRight(s.at, lastCell, s.count)
            } else if (lastCell > s.end) {
                row.shiftCellsLeft(s.end + 1, lastCell, s.count)
            }
        }
        if (s.insert) HssfCellSlots.reseat(sheet, s.at + s.count, s.count) else HssfCellSlots.reseat(sheet, s.at, -s.count)
        if (shifter != null) {
            when (sheet) {
                is XSSFSheet -> XSSFColumnShifter(sheet).run {
                    updateFormulas(shifter)
                    updateConditionalFormatting(shifter)
                    updateHyperlinks(shifter)
                    updateNamedRanges(shifter)
                }
                // What HSSFSheet.shiftColumns does after moving the cells (POI's HSSFColumnShifter leaves these unimplemented):
                // the formulas and conditional formats of every sheet, then the names.
                // zh-CN: 即 HSSFSheet.shiftColumns 移动单元格之后所做的 (POI 的 HSSFColumnShifter 未实现这些): 更新每个工作表的公式与条件格式,
                // 然后更新名称.
                is HSSFSheet -> {
                    val workbook = sheet.workbook as HSSFWorkbook
                    val internal = workbook.internalWorkbook
                    for (i in 0 until workbook.numberOfSheets) {
                        workbook.getSheetAt(i).sheet.updateFormulasAfterCellShift(shifter, internal.checkExternSheet(i).toInt())
                    }
                    internal.updateNamesAfterCellShift(shifter)
                }
            }
        }
        // Comments in the order that never lands one on another that has not moved yet.
        // zh-CN: 批注按不会落到尚未移动的批注上的顺序移动.
        val comments = sheet.cellComments.values.filter { it.column >= s.at }
        for (comment in if (s.insert) comments.sortedByDescending { it.column } else comments.sortedBy { it.column }) {
            comment.setAddress(comment.row, s.point(comment.column))
        }
        if (sheet is HSSFSheet) {
            for (link in sheet.hyperlinkList) {
                val span = s.span(link.firstColumn, link.lastColumn) ?: continue
                link.firstColumn = span.first
                link.lastColumn = span.last
            }
        }
    }

    /** Removes the cells of the deleted block. zh-CN: 删除被删块中的单元格. */
    private fun removeBlock(sheet: Sheet, s: Shift) {
        when (s.axis) {
            Axis.ROWS -> sheet.filter { s.deleted(it.rowNum) }.forEach { sheet.removeRow(it) }
            Axis.COLUMNS -> for (row in sheet) {
                row.filter { s.deleted(it.columnIndex) }.forEach { row.removeCell(it) }
            }
        }
    }

    /** Moves or resizes the pictures, shapes and comment boxes. zh-CN: 移动或缩放图片, 形状与批注框. */
    private fun anchors(sheet: Sheet, s: Shift) {
        when (sheet) {
            is XSSFSheet -> {
                val drawing = sheet.drawingPatriarch?.ctDrawing ?: return
                for (anchor in drawing.twoCellAnchorList) {
                    marker(anchor.from, s)
                    marker(anchor.to, s)
                }
                for (anchor in drawing.oneCellAnchorList) marker(anchor.from, s)
            }
            is HSSFSheet -> {
                val patriarch = sheet.drawingPatriarch ?: return
                for (shape in patriarch.children) {
                    val anchor = shape.anchor as? HSSFClientAnchor ?: continue
                    if (s.axis == Axis.ROWS) {
                        if (s.deleted(anchor.row1)) anchor.dy1 = 0
                        if (s.deleted(anchor.row2)) anchor.dy2 = 0
                        anchor.row1 = s.point(anchor.row1)
                        anchor.row2 = s.point(anchor.row2)
                    } else {
                        if (s.deleted(anchor.col1.toInt())) anchor.dx1 = 0
                        if (s.deleted(anchor.col2.toInt())) anchor.dx2 = 0
                        anchor.setCol1(s.point(anchor.col1.toInt()))
                        anchor.setCol2(s.point(anchor.col2.toInt()))
                    }
                }
            }
        }
    }

    private fun marker(marker: CTMarker, s: Shift) {
        if (s.axis == Axis.ROWS) {
            if (s.deleted(marker.row)) marker.rowOff = 0L
            marker.row = s.point(marker.row)
        } else {
            if (s.deleted(marker.col)) marker.colOff = 0L
            marker.col = s.point(marker.col)
        }
    }

    /** Column widths, hidden state and default styles. zh-CN: 列宽, 隐藏状态与默认样式. */
    private fun columnProps(sheet: Sheet, s: Shift) {
        when (sheet) {
            is XSSFSheet -> {
                val worksheet = sheet.ctWorksheet
                for (cols in worksheet.colsList) {
                    for (i in cols.sizeOfColArray() - 1 downTo 0) {
                        val col = cols.getColArray(i)
                        val span = s.span((col.min - 1).toInt(), (col.max - 1).toInt())
                        if (span == null) {
                            cols.removeCol(i)
                        } else {
                            col.min = span.first + 1L
                            col.max = span.last + 1L
                        }
                    }
                }
                // POI's ColumnHelper reads and extends only the first `<cols>`, so fold the shifted ones back into one
                // instead of removing the empty ones (no `<cols>` at all made the next width call throw); an empty one
                // is dropped when the sheet is written.
                // zh-CN: POI 的 ColumnHelper 只读写第一个 `<cols>`, 所以把移动后的各 `<cols>` 合回一个, 而不是删掉空的
                // (一个 `<cols>` 都不剩时, 下一次设列宽会抛异常); 空的 `<cols>` 在写出工作表时会被去掉.
                sheet.columnHelper.cleanColumns()
            }
            is HSSFSheet -> {
                val workbook = sheet.workbook as HSSFWorkbook
                val default = Column(sheet.defaultColumnWidth * 256, false, null)
                val before = (0..s.last).map { Column(sheet.getColumnWidth(it), sheet.isColumnHidden(it), sheet.getColumnStyle(it)?.index) }
                for (c in 0..s.last) {
                    val source = when {
                        c < s.at -> c
                        s.insert -> if (c <= s.end) null else c - s.count
                        else -> (c + s.count).takeIf { it <= s.last }
                    }
                    val wanted = source?.let { before[it] } ?: default
                    if (wanted == before[c]) continue
                    if (wanted.width != before[c].width) sheet.setColumnWidth(c, wanted.width)
                    if (wanted.hidden != before[c].hidden) sheet.setColumnHidden(c, wanted.hidden)
                    if (wanted.style != before[c].style) sheet.setDefaultColumnStyle(c, workbook.getCellStyleAt((wanted.style ?: DEFAULT_XF).toInt()))
                }
            }
        }
    }

    private data class Column(val width: Int, val hidden: Boolean, val style: Short?)

    private fun autoFilter(sheet: XSSFSheet, s: Shift) {
        val worksheet = sheet.ctWorksheet
        if (!worksheet.isSetAutoFilter) return
        val ref = worksheet.autoFilter.ref ?: return
        val moved = runCatching { CellRangeAddress.valueOf(ref) }.getOrNull()?.let { s.move(it) }
        if (moved == null) worksheet.unsetAutoFilter() else worksheet.autoFilter.ref = moved.formatAsString()
    }

    private fun tables(sheet: XSSFSheet, tables: List<XSSFTable>, s: Shift) {
        val version = sheet.workbook.spreadsheetVersion
        for (table in tables) {
            val area = table.area ?: continue
            val first = area.firstCell
            val last = area.lastCell
            val range = CellRangeAddress(first.row, last.row, first.col.toInt(), last.col.toInt())
            val moved = s.move(range)
            if (moved == null) {
                sheet.removeTable(table)
                continue
            }
            if (s.axis == Axis.COLUMNS) {
                val inside = first.col < s.at && s.at <= last.col
                if (s.insert && inside) {
                    val names = table.columns.map { it.name.lowercase() }.toMutableSet()
                    var n = table.columnCount + 1
                    for (i in 0 until moved.lastColumn - range.lastColumn) {
                        while ("column$n" in names) n++
                        val name = "Column$n"
                        names += name.lowercase()
                        table.createColumn(name, s.at - first.col + i)
                        if (table.headerRowCount > 0) cellAt(sheet, first.row, s.at + i).setCellValue(name)
                    }
                } else if (!s.insert) {
                    val from = maxOf(first.col.toInt(), s.at)
                    val to = minOf(last.col.toInt(), s.end)
                    for (c in to downTo from) table.removeColumn(c - first.col)
                }
            }
            table.setArea(AreaReference(CellReference(moved.firstRow, moved.firstColumn), CellReference(moved.lastRow, moved.lastColumn), version))
            val ct = table.ctTable
            if (ct.isSetAutoFilter) {
                val lastData = moved.lastRow - table.totalsRowCount
                ct.autoFilter.ref = AreaReference(
                    CellReference(moved.firstRow, moved.firstColumn), CellReference(maxOf(lastData, moved.firstRow), moved.lastColumn), version,
                ).formatAsString()
            }
        }
    }

    private fun validations(sheet: XSSFSheet, s: Shift) {
        val worksheet = sheet.ctWorksheet
        if (!worksheet.isSetDataValidations) return
        val validations = worksheet.dataValidations
        for (i in validations.sizeOfDataValidationArray() - 1 downTo 0) {
            val validation = validations.getDataValidationArray(i)
            val refs = validation.sqref.orEmpty().flatMap { it.toString().split(' ') }.filter { it.isNotBlank() }.mapNotNull { text ->
                runCatching { CellRangeAddress.valueOf(text) }.getOrNull()?.let { s.move(it) }?.formatAsString()
            }
            if (refs.isEmpty()) validations.removeDataValidation(i) else validation.sqref = refs
        }
        if (validations.sizeOfDataValidationArray() == 0) worksheet.unsetDataValidations() else validations.count = validations.sizeOfDataValidationArray().toLong()
    }

    /**
     * Moves the ranges of the x14 conditional formats and validations of [sheet] (Q233 (b), D413), as [validations] does
     * for the 2007 validations; the ranges of the companions of data bars follow those of their 2007 rules.
     * zh-CN: 移动 [sheet] 中 x14 条件格式与有效性的区域 (Q233 (b), D413), 与 [validations] 处理 2007 有效性的方式相同; 数据条配套规则的区域随其
     * 2007 规则移动.
     */
    private fun extensionRules(sheet: XSSFSheet, s: Shift) {
        val worksheet = sheet.ctWorksheet
        var removed = false
        for (entry in X14Rules.formattings(worksheet) + X14Rules.validations(worksheet)) {
            val refs = entry.sqref.mapNotNull { text -> runCatching { CellRangeAddress.valueOf(text) }.getOrNull()?.let { s.move(it) }?.formatAsString() }
            if (refs.isEmpty()) {
                entry.remove()
                removed = true
            } else if (refs != entry.sqref) {
                entry.setSqref(refs)
            }
        }
        if (removed) X14Rules.tidy(worksheet)
    }

    /** The last row or column holding a cell, merge, comment or hyperlink (0-based), -1 for none. zh-CN: 含单元格, 合并区域, 批注或超链接的最后一行或列 (0 基), 没有时为 -1. */
    private fun extent(sheet: Sheet, axis: Axis): Int {
        var max = -1
        for (row in sheet) {
            if (row.physicalNumberOfCells == 0) continue
            max = maxOf(max, if (axis == Axis.ROWS) row.rowNum else row.lastCellNum - 1)
        }
        for (merge in sheet.mergedRegions) max = maxOf(max, axis.bounds(merge).second)
        for (address in sheet.cellComments.keys) max = maxOf(max, axis.pick(address.row, address.column))
        for (link in sheet.hyperlinkList) max = maxOf(max, if (axis == Axis.ROWS) link.lastRow else link.lastColumn)
        return max
    }

    /**
     * `clear`: Excel's Clear All on [range] (default the used range).
     * zh-CN: `clear`: 对 [range] (默认已用范围) 执行 Excel 的 "全部清除".
     */
    fun clear(sheet: Sheet, range: CellRange?) {
        val area = SheetProps.address(range ?: PoiBook.usedRange(sheet) ?: return)
        for (array in arrayFormulas(sheet)) {
            if (!array.intersects(area)) continue
            if (!contains(area, array)) throw XlsxFailure.invalid("this would change part of the array formula in ${array.formatAsString()}").at(sheet.sheetName, array.formatAsString())
            sheet.removeArrayFormula(cellAt(sheet, array.firstRow, array.firstColumn))
        }
        val merges = sheet.mergedRegions.withIndex().filter { contains(area, it.value) }.map { it.index }
        if (merges.isNotEmpty()) sheet.removeMergedRegions(merges)
        Comments.take(sheet) { row, column -> area.isInRange(row, column) }
        Links.take(sheet) { row, column -> area.isInRange(row, column) }
        val columns = area.firstColumn..area.lastColumn
        for (row in sheet) {
            if (row.rowNum !in area.firstRow..area.lastRow) continue
            row.filter { it.columnIndex in columns }.forEach { row.removeCell(it) }
        }
    }

    /**
     * `sort`: orders the rows of [range] (default the used range) by [column].
     * zh-CN: `sort`: 按 [column] 对 [range] (默认已用范围) 的行排序.
     */
    fun sort(sheet: Sheet, range: CellRange?, column: String, desc: Boolean, hasHeader: Boolean) {
        val area = SheetProps.address(range ?: PoiBook.usedRange(sheet) ?: return)
        val key = Ranges.columnIndex(column, limits) - 1
        if (key !in area.firstColumn..area.lastColumn) throw XlsxFailure.invalid("the sort column $column is outside ${area.formatAsString()}")
        sheet.mergedRegions.firstOrNull { it.intersects(area) }?.let {
            throw XlsxFailure.invalid("a range with merged cells (${it.formatAsString()}) cannot be sorted").at(sheet.sheetName, it.formatAsString())
        }
        arrayFormulas(sheet).firstOrNull { it.intersects(area) }?.let {
            throw XlsxFailure.invalid("a range with an array formula (${it.formatAsString()}) cannot be sorted").at(sheet.sheetName, it.formatAsString())
        }
        val first = area.firstRow + if (hasHeader) 1 else 0
        val last = minOf(area.lastRow, sheet.lastRowNum)
        if (first >= last) return
        val columns = area.firstColumn..area.lastColumn
        val rows = (first..last).map { r -> sheet.getRow(r)?.let { row -> row.filter { it.columnIndex in columns }.map { Snap.of(it) } }.orEmpty() }
        val keys = rows.map { cells -> SortKey.of(cells.firstOrNull { it.column == key }) }
        val order = rows.indices.sortedWith { a, b -> SortKey.compare(keys[a], keys[b], desc) }
        val moves = order.withIndex().filter { (target, source) -> target != source }.map { (target, source) -> (first + source) to (first + target) }
        if (moves.isEmpty()) return
        val text = FormulaText.of(sheet.workbook)
        val sheetIndex = sheet.workbook.getSheetIndex(sheet)
        // Every moved formula first, so a formula that cannot be moved leaves the sheet as it was.
        // zh-CN: 先处理全部要移动的公式, 无法移动的公式使工作表保持原样.
        val formulas = HashMap<Pair<Int, Int>, String>()
        for ((source, target) in moves) {
            for (snap in rows[source - first]) {
                val formula = snap.formula ?: continue
                formulas[target to snap.column] = text?.copiedToRow(formula, sheetIndex, source, target)
                    ?: throw XlsxFailure.unsupported("the formula $formula cannot be moved").at(sheet.sheetName, CellReference(source, snap.column).formatAsString(false))
            }
        }
        val targets = moves.associate { it }
        val notes = Comments.take(sheet) { row, c -> row in targets && c in columns }
        val links = Links.take(sheet) { row, c -> row in targets && c in columns }
        for ((source, target) in moves) {
            val row = sheet.getRow(target) ?: sheet.createRow(target)
            row.filter { it.columnIndex in columns }.forEach { row.removeCell(it) }
            for (snap in rows[source - first]) snap.write(row.createCell(snap.column), formulas[target to snap.column])
        }
        notes.forEach { Comments.put(sheet, it, targets[it.row] ?: it.row, it.column) }
        links.forEach { Links.put(sheet, it, targets[it.row] ?: it.row, it.column) }
    }

    /** A cell's content and style, for writing it to another row. zh-CN: 单元格的内容与样式, 用于写到另一行. */
    private class Snap(
        val column: Int,
        val style: CellStyle,
        val type: CellType,
        val number: Double,
        val text: RichTextString?,
        val bool: Boolean,
        val error: Byte,
        val formula: String?,
    ) {

        /** The type of the value (the cached result of a formula). zh-CN: 值的类型 (公式为缓存结果的类型). */
        val valueType: CellType get() = type

        fun write(cell: Cell, movedFormula: String?) {
            cell.cellStyle = style
            if (movedFormula != null) cell.cellFormula = movedFormula
            when (type) {
                CellType.NUMERIC -> cell.setCellValue(number)
                CellType.STRING -> if (movedFormula != null) cell.setCellValue(text?.string.orEmpty()) else cell.setCellValue(text)
                CellType.BOOLEAN -> cell.setCellValue(bool)
                CellType.ERROR -> cell.setCellErrorValue(error)
                else -> Unit
            }
        }

        companion object {

            fun of(cell: Cell): Snap {
                val formula = if (cell.cellType == CellType.FORMULA) cell.cellFormula else null
                val type = if (formula != null) cell.cachedFormulaResultType else cell.cellType
                return Snap(
                    cell.columnIndex, cell.cellStyle, type,
                    if (type == CellType.NUMERIC) cell.numericCellValue else 0.0,
                    if (type == CellType.STRING) cell.richStringCellValue.let { if (it is XSSFRichTextString) XSSFRichTextString(it.ctRst.copy() as CTRst) else it } else null,
                    type == CellType.BOOLEAN && cell.booleanCellValue,
                    if (type == CellType.ERROR) cell.errorCellValue else 0,
                    formula,
                )
            }

        }

    }

    /** Excel's sort order: numbers, text, booleans, errors; blanks last both ways. zh-CN: Excel 的排序次序: 数字, 文本, 布尔值, 错误值; 空值无论升降序都在最后. */
    private class SortKey(val rank: Int, val number: Double, val text: String) {

        companion object {

            private val BLANK = SortKey(4, 0.0, "")

            fun of(snap: Snap?): SortKey = when (snap?.valueType) {
                CellType.NUMERIC -> SortKey(0, snap.number, "")
                CellType.STRING -> SortKey(1, 0.0, snap.text?.string.orEmpty())
                CellType.BOOLEAN -> SortKey(2, if (snap.bool) 1.0 else 0.0, "")
                CellType.ERROR -> SortKey(3, 0.0, "")
                else -> BLANK
            }

            fun compare(a: SortKey, b: SortKey, desc: Boolean): Int {
                if (a.rank == 4 || b.rank == 4) return a.rank.compareTo(b.rank).let { if (a.rank == b.rank) 0 else it }
                val base = when {
                    a.rank != b.rank -> a.rank.compareTo(b.rank)
                    a.rank == 1 -> a.text.compareTo(b.text, ignoreCase = true)
                    else -> a.number.compareTo(b.number)
                }
                return if (desc) -base else base
            }

        }

    }

    private fun at(options: XlsxOptions, axis: Axis): Int =
        options.int(XlsxContract.KEY_AT) ?: throw XlsxFailure.invalid("${axis.verb} needs ${XlsxContract.KEY_AT}")

    private fun count(options: XlsxOptions): Int = options.int(XlsxContract.KEY_COUNT) ?: 1

    /** Rows or columns. zh-CN: 行或列. */
    enum class Axis(val noun: String, val verb: String) {

        ROWS("rows", "a row operation"),

        COLUMNS("columns", "a column operation");

        fun size(sheet: Sheet): Int = sheet.workbook.spreadsheetVersion.let { if (this == ROWS) it.maxRows else it.maxColumns }

        fun pick(row: Int, column: Int): Int = if (this == ROWS) row else column

        fun bounds(range: CellRangeAddress): Pair<Int, Int> =
            if (this == ROWS) range.firstRow to range.lastRow else range.firstColumn to range.lastColumn

        fun label(at: Int): String = if (this == ROWS) "row $at" else "column ${Ranges.columnLetters(at)}"

    }

    /**
     * Inserting ([insert]) or deleting [count] rows or columns at 0-based [at] on a sheet whose last index is [last].
     * zh-CN: 在最后索引为 [last] 的工作表的 0 基 [at] 处插入 ([insert]) 或删除 [count] 行或列.
     */
    class Shift(val axis: Axis, val at: Int, val count: Int, val insert: Boolean, val last: Int) {

        val end: Int get() = at + count - 1

        fun deleted(index: Int): Boolean = !insert && index in at..end

        /** Where index [index] goes; a deleted one lands on [at]. zh-CN: 索引 [index] 的去向; 被删除的落到 [at]. */
        fun point(index: Int): Int = when {
            index < at -> index
            insert -> minOf(index + count, last)
            index > end -> index - count
            else -> at
        }

        /** Where the span [first]..[lastIndex] goes, null when it is deleted or pushed off. zh-CN: 跨度 [first]..[lastIndex] 的去向, 被删除或挤出时为 null. */
        fun span(first: Int, lastIndex: Int): IntRange? = if (insert) {
            when {
                first >= at -> if (first + count > last) null else (first + count)..minOf(lastIndex + count, last)
                lastIndex >= at -> first..minOf(lastIndex + count, last)
                else -> first..lastIndex
            }
        } else {
            when {
                lastIndex < at -> first..lastIndex
                first > end -> (first - count)..(lastIndex - count)
                first >= at && lastIndex <= end -> null
                else -> (if (first < at) first else at)..(if (lastIndex > end) lastIndex - count else at - 1)
            }
        }

        fun move(range: CellRangeAddress): CellRangeAddress? {
            val (first, lastIndex) = axis.bounds(range)
            val span = span(first, lastIndex) ?: return null
            return if (axis == Axis.ROWS) {
                CellRangeAddress(span.first, span.last, range.firstColumn, range.lastColumn)
            } else {
                CellRangeAddress(range.firstRow, range.lastRow, span.first, span.last)
            }
        }

    }

    private companion object {

        /** The default cell format of an xls workbook. zh-CN: xls 工作簿的默认单元格格式. */
        const val DEFAULT_XF: Short = 15

        fun contains(outer: CellRangeAddress, inner: CellRangeAddress): Boolean =
            inner.firstRow >= outer.firstRow && inner.lastRow <= outer.lastRow && inner.firstColumn >= outer.firstColumn && inner.lastColumn <= outer.lastColumn

        fun cellAt(sheet: Sheet, row: Int, column: Int): Cell {
            val poiRow: Row = sheet.getRow(row) ?: sheet.createRow(row)
            return poiRow.getCell(column) ?: poiRow.createCell(column)
        }

        /** The array formula ranges of [sheet]. zh-CN: [sheet] 的数组公式范围. */
        fun arrayFormulas(sheet: Sheet): List<CellRangeAddress> {
            val found = LinkedHashMap<String, CellRangeAddress>()
            for (row in sheet) {
                for (cell in row) {
                    if (cell.cellType != CellType.FORMULA || !cell.isPartOfArrayFormulaGroup) continue
                    val range = cell.arrayFormulaRange
                    found.putIfAbsent(range.formatAsString(), range)
                }
            }
            return found.values.toList()
        }

    }

}
