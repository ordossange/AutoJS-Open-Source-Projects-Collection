package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ColumnAutoWidth
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellRangeAddress
import kotlin.math.roundToInt

/** What a command changed, which decides how the grid refreshes. zh-CN: 命令改动了什么, 决定表格如何刷新. */
internal enum class ChangeKind {

    /** Cell values (formulas are evaluated again). zh-CN: 单元格的值 (公式重新计算). */
    VALUES,

    /** Cell styles. zh-CN: 单元格样式. */
    STYLE,

    /** Column widths or row heights. zh-CN: 列宽或行高. */
    LAYOUT,

    /** Rows or columns inserted or deleted. zh-CN: 插入或删除了行或列. */
    STRUCTURE,

    /** Sheets added, removed, renamed or moved. zh-CN: 新建, 删除, 重命名或移动了工作表. */
    SHEETS,

    /** Charts inserted, changed or deleted (roadmap P8.6). zh-CN: 插入, 修改或删除了图表 (路线图 P8.6). */
    CHARTS,

}

/**
 * One undoable edit of the viewer's editor (roadmap P3.2, P3.3). A command refers to its sheet by 0-based index and to
 * cells by position, so it still applies to the workbook a checkpoint restores. [prepare] runs before [apply] and tells
 * whether undoing needs a checkpoint of the whole workbook; a command without one undoes itself through [revert].
 * zh-CN: 查看器编辑器中一次可撤销的编辑 (路线图 P3.2, P3.3). 命令以 0 基索引引用工作表, 以位置引用单元格, 因此对检查点还原出的工作簿同样适用.
 * [prepare] 在 [apply] 之前执行, 返回撤销是否需要整个工作簿的检查点; 不需要检查点的命令经 [revert] 自行撤销.
 */
internal sealed class EditCommand {

    /** The 0-based sheet the command works on. zh-CN: 命令所在的 0 基工作表. */
    abstract val sheet: Int

    abstract val kind: ChangeKind

    /** The cells whose values or styles changed, for recalculation and the selection; null for the whole sheet. zh-CN: 值或样式改动的单元格, 用于重算与选区; null 表示整个工作表. */
    open val area: CellArea? get() = null

    /** The 0-based sheet to show after the command is undone. zh-CN: 撤销命令之后显示的 0 基工作表. */
    open val undoSheet: Int get() = sheet

    open fun prepare(editor: BookEditor): Boolean = false

    abstract fun apply(editor: BookEditor)

    open fun revert(editor: BookEditor) {
        throw IllegalStateException("${javaClass.simpleName} is undone from a checkpoint")
    }

    protected fun sheetOf(editor: BookEditor, index: Int = sheet): Sheet = editor.workbook.getSheetAt(index)

    /** Writes [input] into the 0-based cell as typing it would. zh-CN: 按输入的方式把 [input] 写入 0 基单元格. */
    protected fun write(editor: BookEditor, target: Sheet, row: Int, column: Int, input: CellInput) {
        val r = row + 1
        val c = column + 1
        when (input) {
            CellInput.Blank -> editor.cells.writeEntry(target, r, c, null, null, null)
            is CellInput.Formula -> editor.cells.writeEntry(target, r, c, null, input.text, null)
            is CellInput.Text -> editor.cells.writeEntry(target, r, c, input.text, null, null)
            is CellInput.Bool -> editor.cells.writeEntry(target, r, c, input.value, null, null)
            is CellInput.Number -> {
                editor.cells.writeEntry(target, r, c, input.value, null, null)
                val format = input.format
                if (format != null) {
                    val cell = target.getRow(row).getCell(column)
                    cell.cellStyle = editor.styles.overlay(cell.cellStyle, StyleSpec.numberFormat(format))
                }
            }
        }
    }

    /** Sets one cell to [input]. zh-CN: 把一个单元格设为 [input]. */
    class SetCell(override val sheet: Int, val row: Int, val column: Int, val input: CellInput) : EditCommand() {

        override val kind get() = ChangeKind.VALUES

        override val area get() = CellArea.cell(row, column)

        private var snapshot: CellSnapshot? = null

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            snapshot = CellSnapshot.capture(target, area)
            write(editor, target, row, column, input)
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            snapshot?.restore(sheetOf(editor), values = true)
            editor.valuesEdited()
        }

    }

    /** Clears the contents of [area], keeping the styles (the Delete key of a spreadsheet application). zh-CN: 清除 [area] 的内容并保留样式 (电子表格应用的 Delete 键). */
    class Clear(override val sheet: Int, override val area: CellArea) : EditCommand() {

        override val kind get() = ChangeKind.VALUES

        private var snapshot: CellSnapshot? = null

        override fun prepare(editor: BookEditor): Boolean {
            snapshot = CellSnapshot.capture(sheetOf(editor), area, EditLimits.SNAPSHOT_CELLS)
            return snapshot == null
        }

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            val rows = if (area.lastRow - area.firstRow + 1 > target.physicalNumberOfRows) target.filter { it.rowNum in area.rows } else area.rows.mapNotNull { target.getRow(it) }
            for (row in rows) {
                for (cell in row.toList()) {
                    if (cell.columnIndex !in area.columns) continue
                    if (cell.isPartOfArrayFormulaGroup) throw XlsxFailure.invalid("${cell.address} is part of an array formula, which only changes as a whole")
                    cell.setBlank()
                }
            }
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            snapshot?.restore(sheetOf(editor), values = true)
            editor.valuesEdited()
        }

    }

    /**
     * Pastes into [area] (roadmap P3.2, D142). Copied cells ([PasteSource.Cells]) fill the area tile by tile: a full
     * paste writes values, formulas moved with their relative references, styles and the merged regions of the copy; a
     * paste of values writes the cached values and keeps the target's styles. Text from the system clipboard
     * ([PasteSource.Text]) is written as typed. The paste is refused when it would reach beyond the sheet or change part
     * of a merged region (only the top-left cell of a merged region reaching outside may be covered, the cell it shows).
     * zh-CN: 粘贴到 [area] (路线图 P3.2, D142). 复制的单元格 ([PasteSource.Cells]) 逐块铺满该区域: 完整粘贴写入值, 相对引用随之偏移的公式,
     * 样式与复制区域内的合并区域; 仅粘贴值时写入缓存值并保留目标的样式. 系统剪贴板的文本 ([PasteSource.Text]) 按输入的方式写入. 粘贴会超出工作表,
     * 或会改动合并区域的一部分时拒绝 (伸出区域之外的合并区域只允许覆盖其左上角, 即它显示的那个单元格).
     */
    class Paste(override val sheet: Int, override val area: CellArea, val source: PasteSource) : EditCommand() {

        override val kind get() = ChangeKind.VALUES

        /** The paste lays styles over the target (a full paste of copied cells). zh-CN: 粘贴会改动目标的样式 (复制单元格的完整粘贴). */
        val restyles: Boolean get() = source is PasteSource.Cells && !source.valuesOnly

        private var snapshot: CellSnapshot? = null

        override fun prepare(editor: BookEditor): Boolean {
            val target = sheetOf(editor)
            val version = editor.workbook.spreadsheetVersion
            if (area.lastRow > version.lastRowIndex || area.lastColumn > version.lastColumnIndex) throw PasteRefused(PasteRefused.Reason.BEYOND_SHEET)
            if (area.cellCount > EditLimits.MAX_RANGE_CELLS) throw XlsxFailure.limitExceeded("pasting ${area.cellCount} cells; the editor pastes at most ${EditLimits.MAX_RANGE_CELLS}")
            val regions = target.mergedRegions.map { CellArea(it.firstRow, it.firstColumn, it.lastRow, it.lastColumn) }
            val outside = ArrayList<CellArea>()
            var inside = false
            for (region in regions) {
                if (!region.meets(area)) continue
                if (region.within(area)) {
                    inside = true
                    continue
                }
                // Only the cell the region shows may be covered. zh-CN: 只允许覆盖合并区域显示的那个单元格.
                val shown = maxOf(region.firstRow, area.firstRow) == region.firstRow && maxOf(region.firstColumn, area.firstColumn) == region.firstColumn &&
                    minOf(region.lastRow, area.lastRow) == region.firstRow && minOf(region.lastColumn, area.lastColumn) == region.firstColumn
                if (!shown) throw PasteRefused(PasteRefused.Reason.MERGED_PART)
                outside += region
            }
            val merges = if (restyles) tileMerges() else emptyList()
            if (merges.any { merge -> outside.any { it.meets(merge) } }) throw PasteRefused(PasteRefused.Reason.MERGED_PART)
            snapshot = CellSnapshot.capture(target, area, EditLimits.SNAPSHOT_CELLS)
            return snapshot == null || (restyles && (inside || merges.isNotEmpty()))
        }

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            when (source) {
                is PasteSource.Cells -> pasteCells(editor, target, source)
                is PasteSource.Text -> source.inputs.forEachIndexed { r, line ->
                    line.forEachIndexed { c, input -> if (input != null) write(editor, target, area.firstRow + r, area.firstColumn + c, input) }
                }
            }
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            snapshot?.restore(sheetOf(editor), values = true)
            editor.valuesEdited()
        }

        private fun pasteCells(editor: BookEditor, target: Sheet, source: PasteSource.Cells) {
            val clip = source.clip
            val workbook = editor.workbook
            val same = clip.from(workbook)
            // csv and tsv keep values only, so formulas are pasted as their results. zh-CN: csv 与 tsv 只保存值, 因此公式按其结果粘贴.
            val mover = if (source.valuesOnly || editor.source != null) null else FormulaMover(workbook)
            val styles = if (source.valuesOnly) null else styles(editor, clip, same)
            if (styles != null) {
                val contained = target.mergedRegions.withIndex()
                    .filter { (_, it) -> CellArea(it.firstRow, it.firstColumn, it.lastRow, it.lastColumn).within(area) }
                    .map { it.index }
                if (contained.isNotEmpty()) target.removeMergedRegions(contained)
            }
            for (row in area.rows) {
                val r = (row - area.firstRow) % clip.rows
                for (column in area.columns) {
                    val c = (column - area.firstColumn) % clip.columns
                    val copied = clip.cell(r, c)
                    val existing = target.getRow(row)?.getCell(column)
                    if (existing != null && existing.isPartOfArrayFormulaGroup) {
                        throw XlsxFailure.invalid("${existing.address} is part of an array formula, which only changes as a whole")
                    }
                    if (copied == null) {
                        // An empty source cell clears the target; a full paste also drops its style. zh-CN: 空的源单元格清除目标; 完整粘贴同时去掉其样式.
                        if (existing == null) continue
                        if (styles != null) {
                            existing.row.removeCell(existing)
                        } else {
                            if (existing.cellType == CellType.FORMULA) existing.removeFormula()
                            existing.setBlank()
                        }
                        continue
                    }
                    val cell = existing ?: (target.getRow(row) ?: target.createRow(row)).createCell(column)
                    val formula = copied.formula?.let { mover?.moved(it, sheet, clip.firstRow + r, row - clip.firstRow - r, column - clip.firstColumn - c) }
                    val written = formula != null && try {
                        cell.setCellFormula(formula)
                        true
                    } catch (_: RuntimeException) {
                        false
                    }
                    if (!written && cell.cellType == CellType.FORMULA) cell.removeFormula()
                    putValue(cell, copied, rich = same && styles != null, formula = written)
                    if (styles != null) cell.cellStyle = styles[copied.style]
                }
            }
            if (styles != null) {
                for (merge in tileMerges()) target.addMergedRegion(CellRangeAddress(merge.firstRow, merge.lastRow, merge.firstColumn, merge.lastColumn))
            }
        }

        /** The merged regions of the copy, placed in every tile. zh-CN: 复制区域中的合并区域, 放到每一块中. */
        private fun tileMerges(): List<CellArea> {
            val clip = (source as? PasteSource.Cells)?.clip ?: return emptyList()
            if (clip.merges.isEmpty()) return emptyList()
            val placed = ArrayList<CellArea>()
            for (top in area.firstRow..area.lastRow step clip.rows) {
                for (left in area.firstColumn..area.lastColumn step clip.columns) {
                    for (merge in clip.merges) {
                        val moved = CellArea(top + merge.firstRow, left + merge.firstColumn, top + merge.lastRow, left + merge.lastColumn)
                        if (moved.lastRow <= area.lastRow && moved.lastColumn <= area.lastColumn) placed += moved
                    }
                }
            }
            return placed
        }

        /**
         * The target styles of the copied ones: the same style in the workbook the cells were copied from, otherwise the
         * style spec laid over the default style (an indent above xls' 15 is cut to 15).
         * zh-CN: 复制样式对应的目标样式: 在复制来源工作簿中直接使用同一样式, 否则把样式规格叠加到默认样式上 (xls 中超过 15 的缩进改为 15).
         */
        private fun styles(editor: BookEditor, clip: CellClip, same: Boolean): List<CellStyle> {
            val workbook = editor.workbook
            val base = workbook.getCellStyleAt(0)
            val xls = workbook is HSSFWorkbook
            return clip.styles.map { style ->
                if (same && style.index < workbook.numCellStyles) return@map workbook.getCellStyleAt(style.index)
                val spec = style.spec.toMutableMap()
                if (xls) (spec["indent"] as? Int)?.let { spec["indent"] = it.coerceAtMost(StyleSpec.MAX_INDENT_XLS) }
                val parsed = runCatching { StyleSpec.parse(spec, "style") }.getOrNull() ?: return@map base
                editor.styles.overlay(base, parsed)
            }
        }

        private fun putValue(cell: Cell, copied: ClipCell, rich: Boolean, formula: Boolean) {
            when (copied.type) {
                CellType.NUMERIC -> cell.setCellValue(copied.number)
                CellType.STRING -> {
                    val text = copied.rich?.takeIf { rich }
                    if (text != null) cell.setCellValue(text) else cell.setCellValue(copied.string.orEmpty())
                }
                CellType.BOOLEAN -> cell.setCellValue(copied.bool)
                CellType.ERROR -> cell.setCellErrorValue(copied.error)
                else -> if (!formula) cell.setBlank()
            }
        }

        companion object {

            /**
             * Where [clip] pastes for the selection [selected]: the whole selection when it is a whole multiple of the copy
             * in both directions (tiles), otherwise the size of the copy at its top-left cell (as in Excel).
             * zh-CN: 选区为 [selected] 时 [clip] 的粘贴位置: 选区在两个方向上都是复制区域的整数倍时为整个选区 (逐块铺满), 否则为从选区左上角开始的复制区域大小
             * (同 Excel).
             */
            fun target(selected: CellArea, clip: CellClip): CellArea {
                val rows = selected.lastRow - selected.firstRow + 1
                val columns = selected.lastColumn - selected.firstColumn + 1
                if (rows % clip.rows == 0 && columns % clip.columns == 0) return selected
                return CellArea(selected.firstRow, selected.firstColumn, selected.firstRow + clip.rows - 1, selected.firstColumn + clip.columns - 1)
            }

        }

    }

    /** Inserts or deletes [count] rows or columns at 0-based [at]. zh-CN: 在 0 基 [at] 处插入或删除 [count] 行或列. */
    class Lines(override val sheet: Int, val axis: RowColumnOps.Axis, val at: Int, val count: Int, val insert: Boolean) : EditCommand() {

        override val kind get() = ChangeKind.STRUCTURE

        // Deleting loses cells, so it is undone from a checkpoint; inserting is undone by deleting the empty lines again.
        // zh-CN: 删除会丢失单元格, 因此经检查点撤销; 插入的撤销是再删除这些空行或空列.
        override fun prepare(editor: BookEditor): Boolean = !insert

        override fun apply(editor: BookEditor) {
            val ops = RowColumnOps(editor)
            if (insert) ops.insert(sheetOf(editor), axis, at + 1, count) else ops.delete(sheetOf(editor), axis, at + 1, count)
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            RowColumnOps(editor).delete(sheetOf(editor), axis, at + 1, count)
            editor.valuesEdited()
        }

    }

    /**
     * Adds a sheet before 0-based [at] (null: at the end); undoing shows the 0-based sheet [current] again.
     * zh-CN: 在 0 基 [at] 之前新建工作表 (null 为末尾); 撤销后重新显示 0 基工作表 [current].
     */
    class AddSheet(private val at: Int?, private val name: String?, private val current: Int) : EditCommand() {

        private var added = -1

        override val sheet get() = added

        override val undoSheet get() = current

        override val kind get() = ChangeKind.SHEETS

        override fun apply(editor: BookEditor) {
            added = SheetOps(editor).add(name, at?.plus(1)) - 1
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            SheetOps(editor).remove(added)
            editor.valuesEdited()
        }

    }

    /** Deletes the 0-based sheet [index]; undone from a checkpoint. zh-CN: 删除 0 基工作表 [index]; 经检查点撤销. */
    class DeleteSheet(private val index: Int) : EditCommand() {

        private var after = 0

        override val sheet get() = after

        override val undoSheet get() = index

        override val kind get() = ChangeKind.SHEETS

        override fun prepare(editor: BookEditor): Boolean = true

        override fun apply(editor: BookEditor) {
            SheetOps(editor).remove(index)
            after = index.coerceAtMost(editor.workbook.numberOfSheets - 1)
            editor.valuesEdited()
        }

    }

    /** Renames the 0-based sheet [sheet]; formulas that refer to it follow. zh-CN: 重命名 0 基工作表 [sheet]; 引用它的公式随之更新. */
    class RenameSheet(override val sheet: Int, private val name: String) : EditCommand() {

        private var old: String? = null

        override val kind get() = ChangeKind.SHEETS

        override fun apply(editor: BookEditor) {
            old = editor.workbook.getSheetName(sheet)
            SheetOps(editor).rename(sheet, name)
            editor.valuesEdited()
        }

        override fun revert(editor: BookEditor) {
            SheetOps(editor).rename(sheet, old ?: return)
            editor.valuesEdited()
        }

    }

    /** Moves the 0-based sheet [from] to 0-based [to]. zh-CN: 把 0 基工作表 [from] 移到 0 基位置 [to]. */
    class MoveSheet(private val from: Int, private val to: Int) : EditCommand() {

        override val sheet get() = to

        override val undoSheet get() = from

        override val kind get() = ChangeKind.SHEETS

        override fun apply(editor: BookEditor) {
            SheetOps(editor).move(from, to + 1)
            editor.edited()
        }

        override fun revert(editor: BookEditor) {
            SheetOps(editor).move(to, from + 1)
            editor.edited()
        }

    }

    /** Lays [patch] over the style of every cell of [area], making cells where none exist. zh-CN: 在 [area] 中每个单元格的样式上叠加 [patch], 没有单元格的位置新建单元格. */
    class StyleRange(override val sheet: Int, override val area: CellArea, val patch: StylePatch) : EditCommand() {

        override val kind get() = ChangeKind.STYLE

        private var snapshot: CellSnapshot? = null

        override fun prepare(editor: BookEditor): Boolean {
            if (area.cellCount > EditLimits.MAX_RANGE_CELLS) {
                throw XlsxFailure.limitExceeded("${area.cellCount} cells are more than the ${EditLimits.MAX_RANGE_CELLS} a style change covers")
            }
            snapshot = CellSnapshot.capture(sheetOf(editor), area)
            return false
        }

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            for (r in area.rows) {
                val row = target.getRow(r) ?: target.createRow(r)
                for (c in area.columns) {
                    val cell = row.getCell(c) ?: row.createCell(c)
                    val style = patch.style(editor, cell.cellStyle, r, c, area)
                    if (style !== cell.cellStyle) cell.cellStyle = style
                }
            }
            editor.edited()
        }

        override fun revert(editor: BookEditor) {
            snapshot?.restore(sheetOf(editor), values = false)
            editor.edited()
        }

    }

    /**
     * Sets the width of 0-based [columns] in 1/256 characters, or fits them to their contents when [units] is null.
     * zh-CN: 把 0 基 [columns] 的宽度设为 [units] (1/256 字符), [units] 为 null 时按内容自动调整.
     */
    class ColumnWidth(override val sheet: Int, val columns: IntRange, val units: Int?) : EditCommand() {

        override val kind get() = ChangeKind.LAYOUT

        private var old: IntArray? = null

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            old = IntArray(columns.count()) { target.getColumnWidth(columns.first + it) }
            val auto = if (units == null) ColumnAutoWidth(editor.poi) else null
            for (column in columns) {
                val width = units ?: auto!!.width(target, column)?.let { (it * 256).roundToInt() } ?: (target.defaultColumnWidth * 256)
                target.setColumnWidth(column, width.coerceIn(MIN_WIDTH, MAX_WIDTH))
            }
            editor.edited()
        }

        override fun revert(editor: BookEditor) {
            val target = sheetOf(editor)
            old?.forEachIndexed { index, width -> target.setColumnWidth(columns.first + index, width) }
            editor.edited()
        }

        companion object {

            const val MIN_WIDTH = 0

            const val MAX_WIDTH = 255 * 256

        }

    }

    /** Sets the height of 0-based [rows] in twips; -1 is the default height. zh-CN: 把 0 基 [rows] 的高度设为 [twips] (缇); -1 为默认行高. */
    class RowHeight(override val sheet: Int, val rows: IntRange, val twips: Int) : EditCommand() {

        override val kind get() = ChangeKind.LAYOUT

        private var old: ShortArray? = null

        private var existed: BooleanArray? = null

        override fun prepare(editor: BookEditor): Boolean {
            if (rows.count() > EditLimits.MAX_RANGE_CELLS) {
                throw XlsxFailure.limitExceeded("${rows.count()} rows are more than the ${EditLimits.MAX_RANGE_CELLS} a height change covers")
            }
            return false
        }

        override fun apply(editor: BookEditor) {
            val target = sheetOf(editor)
            val default = target.defaultRowHeight
            old = ShortArray(rows.count()) { target.getRow(rows.first + it)?.height?.takeIf { h -> h != default } ?: -1 }
            existed = BooleanArray(rows.count()) { target.getRow(rows.first + it) != null }
            for (r in rows) {
                val row = target.getRow(r) ?: target.createRow(r)
                row.height = twips.toShort()
            }
            editor.edited()
        }

        override fun revert(editor: BookEditor) {
            val target = sheetOf(editor)
            val heights = old ?: return
            for ((index, r) in rows.withIndex()) {
                val row = target.getRow(r) ?: continue
                if (existed?.get(index) == false && row.physicalNumberOfCells == 0) {
                    target.removeRow(row)
                } else {
                    row.height = heights[index]
                }
            }
            editor.edited()
        }

    }

}

/** A style change of a range (roadmap P3.3). zh-CN: 范围的样式改动 (路线图 P3.3). */
internal sealed class StylePatch {

    abstract fun style(editor: BookEditor, base: CellStyle, row: Int, column: Int, area: CellArea): CellStyle

    /** The same [spec] over every cell. zh-CN: 每个单元格叠加同一个 [spec]. */
    data class Spec(val spec: StyleSpec) : StylePatch() {

        override fun style(editor: BookEditor, base: CellStyle, row: Int, column: Int, area: CellArea): CellStyle = editor.styles.overlay(base, spec)

    }

    /** A border preset: no borders, every edge, or only the outline of the range. zh-CN: 边框预设: 无边框, 全部边框, 或只有范围外框. */
    data class Borders(val preset: BorderPreset) : StylePatch() {

        override fun style(editor: BookEditor, base: CellStyle, row: Int, column: Int, area: CellArea): CellStyle {
            val spec = when (preset) {
                BorderPreset.NONE -> NONE
                BorderPreset.ALL -> ALL
                BorderPreset.OUTLINE -> {
                    var mask = 0
                    if (row == area.firstRow) mask = mask or TOP
                    if (row == area.lastRow) mask = mask or BOTTOM
                    if (column == area.firstColumn) mask = mask or LEFT
                    if (column == area.lastColumn) mask = mask or RIGHT
                    if (mask == 0) return base
                    OUTLINES.getOrPut(mask) { outline(mask) }
                }
            }
            return editor.styles.overlay(base, spec)
        }

        companion object {

            private const val TOP = 1

            private const val BOTTOM = 2

            private const val LEFT = 4

            private const val RIGHT = 8

            private val NONE = StyleSpec.parse(mapOf("border" to "none"), "border")

            private val ALL = StyleSpec.parse(mapOf("border" to "thin"), "border")

            private val OUTLINES = HashMap<Int, StyleSpec>()

            private fun outline(mask: Int): StyleSpec {
                val sides = LinkedHashMap<String, Any?>()
                if (mask and TOP != 0) sides["top"] = "thin"
                if (mask and BOTTOM != 0) sides["bottom"] = "thin"
                if (mask and LEFT != 0) sides["left"] = "thin"
                if (mask and RIGHT != 0) sides["right"] = "thin"
                return StyleSpec.parse(mapOf("border" to sides), "border")
            }

        }

    }

}

internal enum class BorderPreset { NONE, ALL, OUTLINE }
