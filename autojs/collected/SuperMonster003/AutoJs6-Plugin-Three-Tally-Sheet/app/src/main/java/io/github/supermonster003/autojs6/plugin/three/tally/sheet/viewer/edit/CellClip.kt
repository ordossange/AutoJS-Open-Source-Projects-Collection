package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleStyle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.SheetRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.FormulaText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import java.lang.ref.WeakReference
import java.util.concurrent.atomic.AtomicLong
import org.apache.poi.hssf.usermodel.HSSFFont
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.Area3DPtg
import org.apache.poi.ss.formula.ptg.Area3DPxg
import org.apache.poi.ss.formula.ptg.AreaErrPtg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Deleted3DPxg
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.Ref3DPtg
import org.apache.poi.ss.formula.ptg.Ref3DPxg
import org.apache.poi.ss.formula.ptg.RefErrorPtg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFFont

/**
 * Cells copied in the viewer's editor (roadmap P3.2, D142): values, formulas with their cached results, styles and the
 * merged regions inside the copied area, kept for pasting into this or another workbook while the process lives.
 * Styles are kept twice: as the style index of the source workbook, used while that workbook is still the one edited,
 * and as a style spec ([StyleSpec], appendix B.2), laid over the default style of another workbook. [text] is what the
 * system clipboard gets (tab separated display texts), null when it is too long for it.
 * zh-CN: 查看器编辑器中复制的单元格 (路线图 P3.2, D142): 值, 公式及其缓存结果, 样式, 以及复制区域内的合并区域, 在进程存活期间可粘贴到本工作簿或
 * 其他工作簿. 样式保存两份: 源工作簿中的样式索引 (该工作簿仍在编辑时使用), 以及样式规格 ([StyleSpec], 附录 B.2), 叠加到其他工作簿的默认样式上.
 * [text] 是放入系统剪贴板的文本 (制表符分隔的显示文本), 太长时为 null.
 */
internal class CellClip private constructor(
    /** Tells this copy from other ones on the system clipboard. zh-CN: 在系统剪贴板上区分本次复制与其他复制. */
    val id: Long,
    val rows: Int,
    val columns: Int,
    /** The 0-based top-left cell the cells were copied from. zh-CN: 复制来源区域的 0 基左上角. */
    val firstRow: Int,
    val firstColumn: Int,
    /** Row-major cells, null where the source had no cell. zh-CN: 按行排列的单元格, 来源没有单元格处为 null. */
    private val cells: Array<ClipCell?>,
    val styles: List<ClipStyle>,
    /** Merged regions inside the copied area, relative to its top-left cell. zh-CN: 复制区域内的合并区域, 相对于其左上角. */
    val merges: List<CellArea>,
    @Volatile private var workbook: WeakReference<Workbook>?,
    val text: String?,
) {

    val cellCount: Long get() = rows.toLong() * columns

    fun cell(row: Int, column: Int): ClipCell? = cells[row * columns + column]

    /** [workbook] is the one the cells were copied from, so style indices and rich text apply as they are. zh-CN: [workbook] 即复制来源, 样式索引与富文本可以直接使用. */
    fun from(workbook: Workbook): Boolean = this.workbook?.get() === workbook

    /**
     * The source workbook closes: drop what refers into it (rich text holds its string and style tables), so the copy
     * stays usable for other workbooks without keeping it in memory.
     * zh-CN: 源工作簿关闭: 丢弃指向它内部的内容 (富文本持有其字符串表与样式表), 使这份复制仍可粘贴到其他工作簿, 又不让源工作簿留在内存中.
     */
    fun release() {
        workbook = null
        cells.forEach { it?.rich = null }
    }

    companion object {

        /** Characters of [text] at most; a longer copy stays inside the editor. zh-CN: [text] 的字符数上限; 更长的复制只留在编辑器中. */
        const val MAX_TEXT = 250_000

        private val ids = AtomicLong(System.currentTimeMillis())

        /**
         * Copies [area] of the 0-based [sheet]; `LIMIT_EXCEEDED` above [EditLimits.MAX_RANGE_CELLS] cells. A cell of an
         * array formula is copied as its value.
         * zh-CN: 复制 0 基工作表 [sheet] 的 [area]; 超过 [EditLimits.MAX_RANGE_CELLS] 个单元格时报 `LIMIT_EXCEEDED`. 数组公式中的单元格复制为值.
         */
        fun capture(editor: BookEditor, sheet: Int, area: CellArea): CellClip {
            if (area.cellCount > EditLimits.MAX_RANGE_CELLS) throw XlsxFailure.limitExceeded("copying ${area.cellCount} cells; the editor copies at most ${EditLimits.MAX_RANGE_CELLS}")
            val workbook = editor.workbook
            val source = workbook.getSheetAt(sheet)
            val rows = area.lastRow - area.firstRow + 1
            val columns = area.lastColumn - area.firstColumn + 1
            val cells = arrayOfNulls<ClipCell>(rows * columns)
            val styleIndex = HashMap<Int, Int>()
            val styles = ArrayList<ClipStyle>()
            val values = CellValues(editor.poi.date1904)
            val texts = HashMap<Int, String>()
            for (row in rowsIn(source, area)) {
                for (cell in row) {
                    if (cell.columnIndex !in area.columns) continue
                    val index = (row.rowNum - area.firstRow) * columns + cell.columnIndex - area.firstColumn
                    val style = cell.cellStyle
                    val id = style.index.toInt() and 0xFFFF
                    val clipStyle = styleIndex.getOrPut(id) {
                        styles += ClipStyle(id, describe(workbook, style))
                        styles.size - 1
                    }
                    cells[index] = ClipCell.of(cell, clipStyle)
                    texts[index] = values.text(editor.poi.convert(cell))
                }
            }
            val merges = source.mergedRegions.filter {
                it.firstRow >= area.firstRow && it.lastRow <= area.lastRow && it.firstColumn >= area.firstColumn && it.lastColumn <= area.lastColumn
            }.map { CellArea(it.firstRow - area.firstRow, it.firstColumn - area.firstColumn, it.lastRow - area.firstRow, it.lastColumn - area.firstColumn) }
            return CellClip(
                id = ids.incrementAndGet(),
                rows = rows,
                columns = columns,
                firstRow = area.firstRow,
                firstColumn = area.firstColumn,
                cells = cells,
                styles = styles,
                merges = merges,
                workbook = WeakReference(workbook),
                text = tabText(rows, columns, texts),
            )
        }

        private fun rowsIn(sheet: Sheet, area: CellArea) =
            if (area.lastRow - area.firstRow + 1 > sheet.physicalNumberOfRows) sheet.filter { it.rowNum in area.rows } else area.rows.mapNotNull { sheet.getRow(it) }

        /**
         * Tab separated text as spreadsheet applications put it on the clipboard: a field holding a tab, a line break or
         * a quote is quoted; null beyond [MAX_TEXT] characters.
         * zh-CN: 与电子表格应用放入剪贴板的相同的制表符分隔文本: 含制表符, 换行或引号的字段加引号; 超过 [MAX_TEXT] 个字符时为 null.
         */
        private fun tabText(rows: Int, columns: Int, texts: Map<Int, String>): String? {
            val out = StringBuilder()
            for (row in 0 until rows) {
                if (row > 0) out.append('\n')
                for (column in 0 until columns) {
                    if (column > 0) out.append('\t')
                    val text = texts[row * columns + column] ?: continue
                    if (text.any { it == '\t' || it == '\n' || it == '\r' } || text.startsWith('"')) {
                        out.append('"').append(text.replace("\"", "\"\"")).append('"')
                    } else {
                        out.append(text)
                    }
                }
                if (out.length > MAX_TEXT) return null
            }
            return out.toString()
        }

        /**
         * [style] of [workbook] as a style spec object (appendix B.2), for laying it over the default style of another
         * workbook; what a spec cannot say (patterns other than solid fills, protection, shrinking) is left out.
         * zh-CN: 把 [workbook] 的 [style] 写成样式规格对象 (附录 B.2), 以便叠加到其他工作簿的默认样式上; 规格无法表达的内容 (纯色以外的填充图案,
         * 保护, 缩小字体填充) 省略.
         */
        fun describe(workbook: Workbook, style: CellStyle): Map<String, Any> {
            val spec = LinkedHashMap<String, Any>()
            val font = workbook.getFontAt(style.fontIndex)
            val fontSpec = LinkedHashMap<String, Any>()
            font.fontName?.trim()?.takeIf { it.isNotEmpty() && it.length <= MAX_FONT_NAME }?.let { fontSpec["name"] = it }
            (font.fontHeight / 20.0).takeIf { it > 0.0 && it <= StyleSpec.MAX_FONT_SIZE }?.let { fontSpec["size"] = it }
            fontSpec["bold"] = font.bold
            fontSpec["italic"] = font.italic
            StyleSpec.UNDERLINES.entries.firstOrNull { it.value == font.underline }?.let { fontSpec["underline"] = it.key }
            fontSpec["strike"] = font.strikeout
            val fontColor = when (font) {
                is XSSFFont -> PoiSource.rgb(font.xssfColor)
                is HSSFFont -> PoiSource.rgb(font.getHSSFColor(workbook as HSSFWorkbook))
                else -> null
            }
            fontColor?.let { fontSpec["color"] = StyleSpec.hex(it) }
            spec["font"] = fontSpec
            if (style.fillPattern == FillPatternType.NO_FILL) {
                spec["fill"] = "none"
            } else {
                (PoiSource.rgb(style.fillForegroundColorColor) ?: PoiSource.rgb(style.fillBackgroundColorColor))?.let { spec["fill"] = StyleSpec.hex(it) }
            }
            val borders = LinkedHashMap<String, Any>()
            for ((side, border) in listOf("top" to style.borderTop, "bottom" to style.borderBottom, "left" to style.borderLeft, "right" to style.borderRight)) {
                val name = StyleSpec.BORDER_STYLES.entries.firstOrNull { it.value == border }?.key ?: continue
                val color = if (border == BorderStyle.NONE) null else borderColor(workbook, style, side)
                borders[side] = if (color == null) name else mapOf("style" to name, "color" to StyleSpec.hex(color))
            }
            spec["border"] = borders
            StyleSpec.ALIGNS.entries.firstOrNull { it.value == style.alignment }?.let { spec["align"] = it.key }
            StyleSpec.VALIGNS.entries.firstOrNull { it.value == style.verticalAlignment }?.let { spec["valign"] = it.key }
            spec["wrap"] = style.wrapText
            style.dataFormatString?.takeIf { it.isNotEmpty() && it.length <= MAX_NUMBER_FORMAT }?.let { spec["numFmt"] = it }
            spec["indent"] = style.indention.toInt().coerceIn(0, StyleSpec.MAX_INDENT)
            val rotation = style.rotation.toInt().let { if (style is XSSFCellStyle && it in 91..180) 90 - it else it }
            if (rotation in -90..90 || rotation == StyleSpec.VERTICAL_TEXT) spec["rotation"] = rotation
            return spec
        }

        private fun borderColor(workbook: Workbook, style: CellStyle, side: String): Int? = when (style) {
            is XSSFCellStyle -> PoiSource.rgb(
                when (side) {
                    "top" -> style.topBorderXSSFColor
                    "bottom" -> style.bottomBorderXSSFColor
                    "left" -> style.leftBorderXSSFColor
                    else -> style.rightBorderXSSFColor
                },
            )
            else -> (workbook as? HSSFWorkbook)?.let {
                RuleStyle.palette(
                    it,
                    when (side) {
                        "top" -> style.topBorderColor
                        "bottom" -> style.bottomBorderColor
                        "left" -> style.leftBorderColor
                        else -> style.rightBorderColor
                    },
                )
            }
        }

        private const val MAX_FONT_NAME = 31

        private const val MAX_NUMBER_FORMAT = 255

    }

}

/**
 * One copied cell: the value (for a formula its cached result), the formula without `=` and the index into
 * [CellClip.styles].
 * zh-CN: 一个复制的单元格: 值 (公式为其缓存结果), 不含 `=` 的公式, 以及 [CellClip.styles] 中的索引.
 */
internal class ClipCell private constructor(
    /** NUMERIC, STRING, BOOLEAN, ERROR or BLANK. zh-CN: NUMERIC, STRING, BOOLEAN, ERROR 或 BLANK. */
    val type: CellType,
    val number: Double,
    val string: String?,
    /** The rich text of a string with formatting runs, valid in the source workbook only. zh-CN: 带格式片段的字符串的富文本, 只在源工作簿中有效. */
    @Volatile var rich: RichTextString?,
    val bool: Boolean,
    val error: Byte,
    val formula: String?,
    val style: Int,
) {

    companion object {

        fun of(cell: Cell, style: Int): ClipCell {
            val formula = if (cell.cellType == CellType.FORMULA && !cell.isPartOfArrayFormulaGroup) cell.cellFormula else null
            val type = if (cell.cellType == CellType.FORMULA) cell.cachedFormulaResultType else cell.cellType
            val rich = if (type == CellType.STRING) cell.richStringCellValue else null
            return ClipCell(
                type = if (type == CellType.FORMULA || type == CellType._NONE) CellType.BLANK else type,
                number = if (type == CellType.NUMERIC) cell.numericCellValue else 0.0,
                string = rich?.string,
                rich = rich?.takeIf { it.numFormattingRuns() > 0 },
                bool = type == CellType.BOOLEAN && cell.booleanCellValue,
                error = if (type == CellType.ERROR) cell.errorCellValue else 0,
                formula = formula,
                style = style,
            )
        }

    }

}

/** A copied style: its index in the source workbook and its spec object. zh-CN: 复制的样式: 在源工作簿中的索引及其规格对象. */
internal class ClipStyle(val index: Int, val spec: Map<String, Any>)

/** The editor's clipboard, shared by the viewers of the process (D142). zh-CN: 编辑器的剪贴板, 进程内的查看器共用 (D142). */
internal object EditClipboard {

    @Volatile
    var clip: CellClip? = null

    /** [workbook] closes; see [CellClip.release]. zh-CN: [workbook] 即将关闭; 见 [CellClip.release]. */
    fun release(workbook: Workbook) {
        clip?.takeIf { it.from(workbook) }?.release()
    }

}

/** What [EditCommand.Paste] pastes. zh-CN: [EditCommand.Paste] 粘贴的内容. */
internal sealed class PasteSource {

    /** Cells copied in the editor; [valuesOnly] writes their values and keeps the target's styles. zh-CN: 编辑器中复制的单元格; [valuesOnly] 时只写入值, 保留目标的样式. */
    class Cells(val clip: CellClip, val valuesOnly: Boolean) : PasteSource()

    /** Text from the system clipboard as typed inputs by row; null leaves a cell as it is (skipped). zh-CN: 系统剪贴板的文本, 按行排列的输入; null 表示保持该单元格不变 (已跳过). */
    class Text(val inputs: List<List<CellInput?>>) : PasteSource()

}

/** A paste the editor refuses (D142). zh-CN: 编辑器拒绝的粘贴 (D142). */
internal class PasteRefused(val reason: Reason) : RuntimeException(reason.name) {

    enum class Reason {

        /** The pasted cells would reach beyond the last row or column of the format. zh-CN: 粘贴的单元格会超出该格式的最后一行或一列. */
        BEYOND_SHEET,

        /** The paste would change part of a merged region. zh-CN: 粘贴会改动合并区域的一部分. */
        MERGED_PART,

    }

}

/**
 * Formulas of copied cells moved to where they are pasted (D142): relative references follow, references to other
 * sheets included (as in Excel; POI's copy shifters move only references to the copied sheet), and a reference pushed
 * off the sheet becomes `#REF!`. A formula naming a sheet this workbook lacks, or one that does not parse here, gives
 * null and the cell gets the cached value.
 * zh-CN: 把复制单元格的公式移到粘贴位置 (D142): 相对引用随之偏移, 包括指向其他工作表的引用 (与 Excel 相同; POI 的复制偏移只移动指向被复制工作表的
 * 引用), 被移出工作表的引用变为 `#REF!`. 公式引用本工作簿没有的工作表, 或在此无法解析时返回 null, 该单元格改写缓存值.
 */
internal class FormulaMover(private val workbook: Workbook) {

    private val text = FormulaText.of(workbook)

    private val version = workbook.spreadsheetVersion

    /**
     * [formula] of a cell on 0-based row [fromRow] as it reads on sheet [sheet] moved by [rows] and [columns].
     * zh-CN: 第 [fromRow] 行 (0 基) 单元格的公式 [formula] 在工作表 [sheet] 中移动 [rows] 行, [columns] 列之后的写法.
     */
    fun moved(formula: String, sheet: Int, fromRow: Int, rows: Int, columns: Int): String? {
        val text = text ?: return null
        if (SheetRefs.names(formula).any { workbook.getSheetIndex(it) < 0 }) return null
        val ptgs = try {
            text.parse(formula, FormulaType.CELL, sheet, fromRow.coerceIn(0, version.lastRowIndex))
        } catch (_: RuntimeException) {
            return null
        }
        if (rows == 0 && columns == 0) return formula
        var changed = false
        for (index in ptgs.indices) {
            val ptg = ptgs[index]
            val moved = move(ptg, rows, columns) ?: continue
            if (moved !== ptg) ptgs[index] = moved
            changed = true
        }
        if (!changed) return formula
        return try {
            text.render(ptgs)
        } catch (_: RuntimeException) {
            null
        }
    }

    /** [ptg] moved in place, or its `#REF!` replacement; null when it is not a cell reference or stays. zh-CN: 原地移动后的 [ptg], 或替代它的 `#REF!`; 不是单元格引用或不动时为 null. */
    private fun move(ptg: Ptg, rows: Int, columns: Int): Ptg? {
        when (ptg) {
            is RefPtgBase -> {
                val row = if (ptg.isRowRelative) ptg.row + rows else ptg.row
                val column = if (ptg.isColRelative) ptg.column + columns else ptg.column
                if (row == ptg.row && column == ptg.column) return null
                if (row !in 0..version.lastRowIndex || column !in 0..version.lastColumnIndex) return deleted(ptg)
                ptg.row = row
                ptg.column = column
                return ptg
            }
            is AreaPtgBase -> {
                val firstRow = if (ptg.isFirstRowRelative) ptg.firstRow + rows else ptg.firstRow
                val lastRow = if (ptg.isLastRowRelative) ptg.lastRow + rows else ptg.lastRow
                val firstColumn = if (ptg.isFirstColRelative) ptg.firstColumn + columns else ptg.firstColumn
                val lastColumn = if (ptg.isLastColRelative) ptg.lastColumn + columns else ptg.lastColumn
                if (firstRow == ptg.firstRow && lastRow == ptg.lastRow && firstColumn == ptg.firstColumn && lastColumn == ptg.lastColumn) return null
                val rowRange = 0..version.lastRowIndex
                val columnRange = 0..version.lastColumnIndex
                if (firstRow !in rowRange || lastRow !in rowRange || firstColumn !in columnRange || lastColumn !in columnRange) return deleted(ptg)
                ptg.firstRow = firstRow
                ptg.lastRow = lastRow
                ptg.firstColumn = firstColumn
                ptg.lastColumn = lastColumn
                return ptg
            }
            else -> return null
        }
    }

    private fun deleted(ptg: Ptg): Ptg = when (ptg) {
        is Ref3DPtg -> DeletedRef3DPtg(ptg.externSheetIndex)
        is Ref3DPxg -> Deleted3DPxg(ptg.externalWorkbookNumber, ptg.sheetName)
        is Area3DPtg -> DeletedArea3DPtg(ptg.externSheetIndex)
        is Area3DPxg -> Deleted3DPxg(ptg.externalWorkbookNumber, ptg.sheetName)
        is AreaPtgBase -> AreaErrPtg()
        else -> RefErrorPtg()
    }

}

/**
 * Tab separated text from the system clipboard as rows of fields, as spreadsheet applications put it there: one
 * trailing line break is dropped and a field starting with a quote may hold tabs, line breaks and doubled quotes.
 * zh-CN: 把系统剪贴板中的制表符分隔文本拆成若干行字段, 与电子表格应用放入剪贴板的格式相同: 去掉末尾的一个换行, 以引号开头的字段可以包含制表符,
 * 换行与成对的引号.
 */
internal object TabText {

    fun parse(text: String): List<List<String>> {
        val end = when {
            text.endsWith("\r\n") -> text.length - 2
            text.endsWith('\n') || text.endsWith('\r') -> text.length - 1
            else -> text.length
        }
        val rows = ArrayList<List<String>>()
        var fields = ArrayList<String>()
        val field = StringBuilder()
        var index = 0
        var start = true
        while (index < end) {
            val char = text[index]
            if (start && char == '"') {
                // A quoted field ends at a quote that is not doubled. zh-CN: 引号字段在不成对的引号处结束.
                index++
                while (index < end) {
                    val inner = text[index]
                    if (inner == '"') {
                        if (index + 1 < end && text[index + 1] == '"') {
                            field.append('"')
                            index += 2
                            continue
                        }
                        index++
                        break
                    }
                    field.append(inner)
                    index++
                }
                start = false
                continue
            }
            start = false
            when (char) {
                '\t' -> {
                    fields.add(field.toString())
                    field.setLength(0)
                    start = true
                }
                '\r', '\n' -> {
                    fields.add(field.toString())
                    field.setLength(0)
                    rows.add(fields)
                    fields = ArrayList()
                    if (char == '\r' && index + 1 < end && text[index + 1] == '\n') index++
                    start = true
                }
                else -> field.append(char)
            }
            index++
        }
        if (end > 0) {
            fields.add(field.toString())
            rows.add(fields)
        }
        return rows
    }

}
