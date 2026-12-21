package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleBorder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleEvaluator
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleSide
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleStyle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.BorderLine
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellPaint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.HAlign
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.VAlign
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.hssf.usermodel.HSSFCellStyle
import org.apache.poi.hssf.usermodel.HSSFFont
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.hssf.util.HSSFColor
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.Color
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFFont
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * A workbook loaded into the POI user model: random access to every row, cell styles, merges, hyperlinks, comments and
 * conditional formats (roadmap D38, D87). Conditional formats are evaluated only for cells the file holds (D96).
 * zh-CN: 载入 POI 用户模型的工作簿: 可随机访问任意行, 带单元格样式, 合并, 超链接, 批注与条件格式 (路线图 D38, D87). 条件格式只对文件中存在的单元格
 * 求值 (D96).
 */
internal class PoiSource(val book: PoiBook, private var owns: Boolean = true, private val editing: Boolean = false) : ViewerSource {

    private val workbook = book.workbook

    private val values = CellValues(book.date1904)

    private val rules by lazy { RuleEvaluator(workbook, book.limits) }

    /** Resolved paints by cell style index. zh-CN: 按单元格样式索引缓存的已解析绘制方式. */
    private val paints = HashMap<Int, CellPaint>()

    override val sheets: List<ViewerSheet> = book.sheets.map { ViewerSheet(it.name, it.index, it.hidden) }

    override val limits: SheetLimits get() = book.limits

    override val format: String get() = book.format

    override fun open(sheet: ViewerSheet): SheetContent = Content(sheet, workbook.getSheetAt(sheet.index - 1))

    override fun close() {
        if (owns) book.close()
    }

    /**
     * Hands the workbook over to the caller (the cell editor, roadmap P3.2): closing this source no longer closes it.
     * zh-CN: 把工作簿交给调用方 (单元格编辑器, 路线图 P3.2): 关闭本来源不再关闭工作簿.
     */
    fun release(): PoiBook {
        owns = false
        return book
    }

    private inner class Content(override val sheet: ViewerSheet, private val poi: Sheet) : SheetContent {

        private val meta = book.sheets[sheet.index - 1]

        private val layout = book.layout(meta)

        override val freezeRows: Int get() = layout.freezeRows

        override val freezeColumns: Int get() = layout.freezeColumns

        override val merges: List<CellRange> get() = layout.merges

        private val drawing = PoiFloats(poi, book.limits, live = editing)

        // Rows and columns reach the floats too (roadmap D250). While editing, empty rows and columns follow the used
        // range so cells can be typed beyond it (roadmap P3.2).
        // zh-CN: 行列也延伸到浮动对象 (路线图 D250). 编辑时在已用范围之后留出空行与空列, 以便在其外输入 (路线图 P3.2).
        override val padded: Boolean get() = editing

        override val rowCount: Int = maxOf(meta.used?.lastRow ?: 0, layout.merges.maxOfOrNull { it.lastRow } ?: 0, drawing.lastRow)
            .coerceAtMost(book.limits.maxRows)
            .let { if (editing) (it + EDIT_ROWS).coerceAtMost(book.limits.maxRows) else it }

        override val columnCount: Int = maxOf(meta.used?.lastColumn ?: 0, layout.merges.maxOfOrNull { it.lastColumn } ?: 0, drawing.lastColumn)
            .coerceAtMost(book.limits.maxColumns)
            .let { if (editing) (it + EDIT_COLUMNS).coerceAtMost(book.limits.maxColumns) else it }

        override fun floats(): List<SheetFloat> = drawing.floats

        override fun pictureData(float: SheetFloat): ByteArray? = drawing.pictureData(float)

        override val defaultRowHeight: Float = Images.defaultRowPoints(poi) * SheetContent.DP_PER_POINT

        private val defaultWidthUnits = poi.defaultColumnWidth * 256

        private val ruled = poi.sheetConditionalFormatting.numConditionalFormattings > 0

        private val links: Map<Long, String> by lazy {
            poi.hyperlinkList.mapNotNull { link ->
                val address = link.address?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
                val target = if (link.type == HyperlinkType.DOCUMENT) "#" + address.removePrefix("#") else address
                key(link.firstRow + 1, link.firstColumn + 1) to target
            }.toMap()
        }

        private val comments: Map<Long, Pair<String, String?>> by lazy {
            poi.cellComments.entries.associate { (address, comment) ->
                key(address.row + 1, address.column + 1) to (comment.string?.string.orEmpty() to comment.author?.takeIf { it.isNotBlank() })
            }
        }

        override val defaultColumnWidth: Float = widthDp(defaultWidthUnits)

        override fun column(column: Int): ColumnSpec? {
            if (poi.isColumnHidden(column - 1)) return ColumnSpec(width = 0f)
            val units = poi.getColumnWidth(column - 1)
            return if (units != defaultWidthUnits) ColumnSpec(width = widthDp(units)) else null
        }

        override fun rowSizes(): FloatArray? {
            if (rowCount == 0) return null
            val sizes = FloatArray(rowCount) { defaultRowHeight }
            var custom = false
            for (row in poi) {
                if (row.rowNum >= rowCount) continue
                val height = Images.rowPoints(poi, row) * SheetContent.DP_PER_POINT
                if (height != defaultRowHeight) custom = true
                sizes[row.rowNum] = height
            }
            return if (custom) sizes else null
        }

        override fun row(row: Int): GridRow {
            val poiRow = poi.getRow(row - 1) ?: return GridRow.empty(row)
            val cells = ArrayList<GridCell>(maxOf(poiRow.physicalNumberOfCells, 0))
            for (cell in poiRow) convert(cell, row)?.let { cells += it }
            return GridRow(row, cells.toTypedArray())
        }

        override fun plainRow(row: Int): GridRow {
            val poiRow = poi.getRow(row - 1) ?: return GridRow.empty(row)
            val cells = ArrayList<GridCell>(maxOf(poiRow.physicalNumberOfCells, 0))
            for (cell in poiRow) {
                val data = book.convert(cell)
                if (data.isBlank) continue
                cells += GridCell(cell.columnIndex + 1, values.text(data), values.value(data), kindOf(data.type), formula = data.formula)
            }
            return GridRow(row, cells.toTypedArray())
        }

        private fun convert(cell: Cell, row: Int): GridCell? {
            val column = cell.columnIndex + 1
            val data = book.convert(cell)
            val styleIndex = data.style
            val key = key(row, column)
            val link = links[key]
            val comment = comments[key]
            val look = if (ruled && !data.isBlank) rules.evaluate(poi, row, column) else null
            val base = if (styleIndex == 0 && look == null) null else paints.getOrPut(styleIndex) { paint(cell.cellStyle) }
            if (data.isBlank && link == null && comment == null && look == null && (base == null || (base.fill == null && !base.hasBorder))) return null
            var text = values.text(data)
            var paint = base
            if (look != null) {
                val style = look.style
                if (style != null) {
                    paint = overlay(paint ?: CellPaint.DEFAULT, style)
                    style.numFmt?.let { format -> text = values.text(CellData(column, data.type, data.number, data.string, data.formula, data.style, RULE_FORMAT_INDEX, format)) }
                }
                look.color?.let { paint = (paint ?: CellPaint.DEFAULT).copy(fill = opaque(it)) }
            }
            val showText = (look?.bar?.showValue ?: true) && (look?.icon?.showValue ?: true)
            return GridCell(
                column, text, values.value(data), kindOf(data.type), paint, data.formula, link, comment?.first, comment?.second,
                look?.bar, look?.icon, showText,
            )
        }

    }

    private fun overlay(base: CellPaint, style: RuleStyle): CellPaint = base.copy(
        bold = style.bold ?: base.bold,
        italic = style.italic ?: base.italic,
        color = style.fontColor?.let(::opaque) ?: base.color,
        fill = style.fill?.let(::opaque) ?: base.fill,
        top = style.borders[RuleSide.TOP]?.let(::line) ?: base.top,
        bottom = style.borders[RuleSide.BOTTOM]?.let(::line) ?: base.bottom,
        left = style.borders[RuleSide.LEFT]?.let(::line) ?: base.left,
        right = style.borders[RuleSide.RIGHT]?.let(::line) ?: base.right,
    )

    private fun line(border: RuleBorder): BorderLine? = line(border.style, border.color)

    private fun paint(style: CellStyle): CellPaint {
        val font = workbook.getFontAt(style.fontIndex)
        val fill = if (style.fillPattern == FillPatternType.NO_FILL) null else rgb(style.fillForegroundColorColor) ?: rgb(style.fillBackgroundColorColor)
        return CellPaint(
            font = font.fontName,
            points = (font.fontHeight / 20f).takeIf { it > 0f } ?: CellPaint.DEFAULT_POINTS,
            bold = font.bold,
            italic = font.italic,
            underline = font.underline != Font.U_NONE,
            strike = font.strikeout,
            color = fontColor(font)?.let(::opaque),
            fill = fill?.let(::opaque),
            align = when (style.alignment) {
                HorizontalAlignment.LEFT -> HAlign.LEFT
                HorizontalAlignment.CENTER, HorizontalAlignment.CENTER_SELECTION, HorizontalAlignment.DISTRIBUTED -> HAlign.CENTER
                HorizontalAlignment.RIGHT -> HAlign.RIGHT
                HorizontalAlignment.FILL -> HAlign.FILL
                HorizontalAlignment.JUSTIFY -> HAlign.JUSTIFY
                else -> HAlign.GENERAL
            },
            vAlign = when (style.verticalAlignment) {
                VerticalAlignment.TOP -> VAlign.TOP
                VerticalAlignment.CENTER, VerticalAlignment.JUSTIFY, VerticalAlignment.DISTRIBUTED -> VAlign.CENTER
                else -> VAlign.BOTTOM
            },
            wrap = style.wrapText,
            indent = style.indention.toInt(),
            top = line(style.borderTop, borderColor(style, RuleSide.TOP)),
            bottom = line(style.borderBottom, borderColor(style, RuleSide.BOTTOM)),
            left = line(style.borderLeft, borderColor(style, RuleSide.LEFT)),
            right = line(style.borderRight, borderColor(style, RuleSide.RIGHT)),
        )
    }

    private fun fontColor(font: Font): Int? = when (font) {
        is XSSFFont -> rgb(font.xssfColor)
        is HSSFFont -> rgb(font.getHSSFColor(workbook as HSSFWorkbook))
        else -> null
    }

    private fun borderColor(style: CellStyle, side: RuleSide): Int? = when (style) {
        is XSSFCellStyle -> rgb(
            when (side) {
                RuleSide.TOP -> style.topBorderXSSFColor
                RuleSide.BOTTOM -> style.bottomBorderXSSFColor
                RuleSide.LEFT -> style.leftBorderXSSFColor
                RuleSide.RIGHT -> style.rightBorderXSSFColor
            },
        )
        is HSSFCellStyle -> RuleStyle.palette(
            workbook as HSSFWorkbook,
            when (side) {
                RuleSide.TOP -> style.topBorderColor
                RuleSide.BOTTOM -> style.bottomBorderColor
                RuleSide.LEFT -> style.leftBorderColor
                RuleSide.RIGHT -> style.rightBorderColor
            },
        )
        else -> null
    }

    companion object {

        /** A format index no built-in format uses, for the number format of a conditional format. zh-CN: 内置格式不用的格式索引, 用于条件格式的数字格式. */
        private const val RULE_FORMAT_INDEX = 1000

        /** Empty rows and columns after the used range while editing. zh-CN: 编辑时已用范围之后的空行与空列数. */
        const val EDIT_ROWS = 100

        const val EDIT_COLUMNS = 26

        private fun key(row: Int, column: Int): Long = (row.toLong() shl 20) or column.toLong()

        fun widthDp(units: Int): Float = units / 256f * MAX_DIGIT_WIDTH

        /** POI column width units for [dp]. zh-CN: [dp] 对应的 POI 列宽单位. */
        fun widthUnits(dp: Float): Int = (dp / MAX_DIGIT_WIDTH * 256f).toInt()

        /** Width of the digits of Calibri 11 at 96 dpi, Excel's unit of column widths. zh-CN: 96 dpi 下 Calibri 11 数字的宽度, Excel 列宽的单位. */
        private const val MAX_DIGIT_WIDTH = 7f

        private fun opaque(rgb: Int): Int = rgb or 0xFF000000.toInt()

        fun rgb(color: Color?): Int? = when (color) {
            is XSSFColor -> if (color.isAuto) null else (color.rgbWithTint ?: color.rgb)?.let { bytes ->
                val n = bytes.size
                if (n < 3) null else ((bytes[n - 3].toInt() and 0xFF) shl 16) or ((bytes[n - 2].toInt() and 0xFF) shl 8) or (bytes[n - 1].toInt() and 0xFF)
            }
            is HSSFColor -> if (color.index == HSSFColor.HSSFColorPredefined.AUTOMATIC.index) null else color.triplet.let { (r, g, b) -> (r.toInt() shl 16) or (g.toInt() shl 8) or b.toInt() }
            else -> null
        }

        fun line(style: BorderStyle, rgb: Int?): BorderLine? {
            val color = opaque(rgb ?: 0)
            return when (style) {
                BorderStyle.NONE -> null
                BorderStyle.HAIR -> BorderLine(0.5f, color, 2)
                BorderStyle.THIN -> BorderLine(1f, color, 0)
                BorderStyle.DOTTED -> BorderLine(1f, color, 2)
                BorderStyle.DASHED, BorderStyle.DASH_DOT, BorderStyle.DASH_DOT_DOT -> BorderLine(1f, color, 1)
                BorderStyle.MEDIUM -> BorderLine(2f, color, 0)
                BorderStyle.MEDIUM_DASHED, BorderStyle.MEDIUM_DASH_DOT, BorderStyle.MEDIUM_DASH_DOT_DOT, BorderStyle.SLANTED_DASH_DOT -> BorderLine(2f, color, 1)
                BorderStyle.THICK -> BorderLine(3f, color, 0)
                BorderStyle.DOUBLE -> BorderLine(3f, color, 3)
            }
        }

        fun kindOf(type: String): Int = when (type) {
            XlsxContract.CELL_TYPE_NUMBER, XlsxContract.CELL_TYPE_DATE -> CellKind.NUMBER
            XlsxContract.CELL_TYPE_STRING -> CellKind.TEXT
            XlsxContract.CELL_TYPE_BOOLEAN -> CellKind.BOOLEAN
            XlsxContract.CELL_TYPE_ERROR -> CellKind.ERROR
            else -> CellKind.BLANK
        }

    }

}
