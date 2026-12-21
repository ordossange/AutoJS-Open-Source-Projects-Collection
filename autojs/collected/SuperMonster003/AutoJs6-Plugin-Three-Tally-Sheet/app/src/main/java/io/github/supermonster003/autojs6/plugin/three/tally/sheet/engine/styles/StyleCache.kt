package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFCellStyle
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFWorkbook

/**
 * The styles of one workbook as specs (roadmap D36, P2.3): [register] turns a spec into a style id (`createStyle`,
 * `setStyles` without a range), [overlay] lays a spec over an existing style (`setStyles` with a range, the `style` of
 * a write, the date format of a date). Both are cached by spec key and base style, so the number of styles grows with
 * the distinct specs and never with the cells written. A new style beyond `MAX_STYLES_XLSX` (64,000) or
 * `MAX_STYLES_XLS` (4,000) fails with `LIMIT_EXCEEDED`; in xls a color maps to the nearest of the 56 palette colors
 * (appendix D Q8 (a)).
 *
 * An XSSF style is copied by its cell format record only: POI's `cloneStyleFrom` also overwrites the last cell style
 * format of the workbook (a named style such as "Comma") with the source's.
 *
 * zh-CN: 一个工作簿的样式规格层 (路线图 D36, P2.3): [register] 把规格转为样式 id (`createStyle`, 不带范围的 `setStyles`), [overlay]
 * 把规格叠加到已有样式上 (带范围的 `setStyles`, 写入的 `style`, 日期值的日期格式). 两者都按规格键与基础样式缓存, 样式数随不同规格的个数
 * 增长, 不随写入的单元格数增长. 新样式超过 `MAX_STYLES_XLSX` (64,000) 或 `MAX_STYLES_XLS` (4,000) 时报 `LIMIT_EXCEEDED`; xls 中的颜色
 * 映射到 56 色调色板中最接近的颜色 (附录 D Q8 (a)). XSSF 样式只复制其单元格格式记录: POI 的 `cloneStyleFrom` 还会用源样式的格式覆盖
 * 工作簿最后一个单元格样式格式 (例如 "Comma" 这样的命名样式).
 */
class StyleCache(private val workbook: Workbook) {

    private val xls = workbook is HSSFWorkbook

    val maxStyles: Int = if (xls) MAX_STYLES_XLS else MAX_STYLES_XLSX

    private val registered = HashMap<Int, StyleSpec>()

    /** Spec key, then base style id, to the overlaid style id. zh-CN: 规格键, 再按基础样式 id, 映射到叠加后的样式 id. */
    private val overlays = HashMap<String, HashMap<Int, Int>>()

    private val fonts = HashMap<String, Int>()

    private val dataFormat = workbook.createDataFormat()

    private val colorMap = DefaultIndexedColorMap()

    /** Styles of the workbook. zh-CN: 工作簿中的样式数. */
    val count: Int get() = workbook.numCellStyles

    /** The id of a style made of the default style and [spec]. zh-CN: 由默认样式与 [spec] 构成的样式的 id. */
    fun register(spec: StyleSpec): Int {
        val style = overlay(workbook.getCellStyleAt(0), spec)
        val id = idOf(style)
        if (id != 0) registered[id] = spec
        return id
    }

    /** The spec [id] was registered with, if [register] made it. zh-CN: [id] 注册时的规格 (若由 [register] 生成). */
    fun registeredSpec(id: Int): StyleSpec? = registered[id]

    /** The style of [id]; `INVALID_ARGUMENT` when the workbook has no such style. zh-CN: [id] 对应的样式; 不存在时报 `INVALID_ARGUMENT`. */
    fun styleAt(id: Int): CellStyle {
        if (id < 0 || id >= workbook.numCellStyles) throw XlsxFailure.invalid("style id $id is not a style of this workbook (0 to ${workbook.numCellStyles - 1})")
        return workbook.getCellStyleAt(id)
    }

    /** [base] with [spec] laid over it; [base] itself when [spec] is empty. zh-CN: 叠加 [spec] 之后的 [base]; [spec] 为空时即 [base]. */
    fun overlay(base: CellStyle, spec: StyleSpec): CellStyle {
        if (spec.isEmpty) return base
        val baseId = idOf(base)
        val byBase = overlays.getOrPut(spec.key) { HashMap() }
        byBase[baseId]?.let { return workbook.getCellStyleAt(it) }
        if (xls && spec.indent != null && spec.indent > StyleSpec.MAX_INDENT_XLS) {
            throw XlsxFailure.invalid("indent ${spec.indent} is beyond ${StyleSpec.MAX_INDENT_XLS}, the largest indent of xls")
        }
        if (workbook.numCellStyles >= maxStyles) {
            throw XlsxFailure.limitExceeded("the workbook already holds ${workbook.numCellStyles} styles; ${if (xls) "xls" else "xlsx"} allows $maxStyles")
        }
        val style = copyOf(base)
        apply(style, spec)
        byBase[baseId] = idOf(style)
        return style
    }

    /** The style has a date or time number format. zh-CN: 样式带日期或时间数字格式. */
    fun isDateStyle(style: CellStyle): Boolean = DateUtil.isADateFormat(style.dataFormat.toInt() and 0xFFFF, style.dataFormatString)

    private fun copyOf(base: CellStyle): CellStyle {
        val created = workbook.createCellStyle()
        return when (created) {
            is XSSFCellStyle -> {
                created.coreXf.set((base as XSSFCellStyle).coreXf)
                // A fresh object, so the cached font and alignment of the new style follow the copied record.
                // zh-CN: 重新取对象, 使新样式缓存的字体与对齐跟随复制来的记录.
                workbook.getCellStyleAt(idOf(created))
            }
            is HSSFCellStyle -> created.apply { cloneStyleFrom(base) }
            else -> created.apply { cloneStyleFrom(base) }
        }
    }

    private fun apply(style: CellStyle, spec: StyleSpec) {
        spec.font?.let { style.setFont(font(workbook.getFontAt(style.fontIndex), it)) }
        spec.fill?.let { fill ->
            if (fill == StyleSpec.NO_FILL) {
                style.fillPattern = FillPatternType.NO_FILL
            } else {
                when (style) {
                    is XSSFCellStyle -> style.setFillForegroundColor(xssfColor(fill))
                    else -> style.fillForegroundColor = paletteIndex(fill)
                }
                style.fillPattern = FillPatternType.SOLID_FOREGROUND
            }
        }
        for ((side, border) in spec.borders) {
            when (side) {
                StyleSpec.Side.TOP -> style.borderTop = border.style
                StyleSpec.Side.BOTTOM -> style.borderBottom = border.style
                StyleSpec.Side.LEFT -> style.borderLeft = border.style
                StyleSpec.Side.RIGHT -> style.borderRight = border.style
            }
            val color = border.color ?: continue
            if (style is XSSFCellStyle) {
                val xssf = xssfColor(color)
                when (side) {
                    StyleSpec.Side.TOP -> style.setTopBorderColor(xssf)
                    StyleSpec.Side.BOTTOM -> style.setBottomBorderColor(xssf)
                    StyleSpec.Side.LEFT -> style.setLeftBorderColor(xssf)
                    StyleSpec.Side.RIGHT -> style.setRightBorderColor(xssf)
                }
            } else {
                val index = paletteIndex(color)
                when (side) {
                    StyleSpec.Side.TOP -> style.topBorderColor = index
                    StyleSpec.Side.BOTTOM -> style.bottomBorderColor = index
                    StyleSpec.Side.LEFT -> style.leftBorderColor = index
                    StyleSpec.Side.RIGHT -> style.rightBorderColor = index
                }
            }
        }
        spec.align?.let { style.alignment = it }
        spec.valign?.let { style.verticalAlignment = it }
        spec.wrap?.let { style.wrapText = it }
        spec.indent?.let { style.indention = it.toShort() }
        spec.rotation?.let { style.rotation = it.toShort() }
        spec.numFmt?.let { style.dataFormat = dataFormat.getFormat(it) }
    }

    private fun font(base: Font, spec: StyleSpec.FontSpec): Font {
        val key = "${base.index}|${spec.key}"
        fonts[key]?.let { return workbook.getFontAt(it) }
        val font = workbook.createFont()
        if (font is XSSFFont && base is XSSFFont) {
            font.ctFont.set(base.ctFont)
        } else {
            font.fontName = base.fontName
            font.fontHeight = base.fontHeight
            font.bold = base.bold
            font.italic = base.italic
            font.underline = base.underline
            font.strikeout = base.strikeout
            font.typeOffset = base.typeOffset
            font.charSet = base.charSet
            font.color = base.color
        }
        spec.name?.let { font.fontName = it }
        spec.size?.let { font.fontHeight = Math.round(it * 20).toInt().toShort() }
        spec.bold?.let { font.bold = it }
        spec.italic?.let { font.italic = it }
        spec.underline?.let { font.underline = it }
        spec.strike?.let { font.strikeout = it }
        spec.color?.let { color ->
            if (font is XSSFFont) font.setColor(xssfColor(color)) else font.color = paletteIndex(color)
        }
        fonts[key] = font.index
        return font
    }

    private fun xssfColor(rgb: Int): XSSFColor =
        XSSFColor(byteArrayOf((rgb shr 16).toByte(), (rgb shr 8).toByte(), rgb.toByte()), colorMap)

    private fun paletteIndex(rgb: Int): Short {
        val palette = (workbook as HSSFWorkbook).customPalette
        val color = palette.findSimilarColor((rgb shr 16) and 0xFF, (rgb shr 8) and 0xFF, rgb and 0xFF)
        return color?.index ?: org.apache.poi.hssf.util.HSSFColor.HSSFColorPredefined.AUTOMATIC.index
    }

    companion object {

        const val MAX_STYLES_XLSX = 64_000

        const val MAX_STYLES_XLS = 4_000

        fun idOf(style: CellStyle): Int = style.index.toInt() and 0xFFFF

        /** Whether [workbook] is XSSF. zh-CN: [workbook] 是否为 XSSF. */
        fun isXssf(workbook: Workbook): Boolean = workbook is XSSFWorkbook

    }

}
