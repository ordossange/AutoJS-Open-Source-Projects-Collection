package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import org.apache.poi.ss.usermodel.Sheet
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * Measures one line of text in pixels at 96 dpi. The plugin installs an Android `Paint` measurer; without one (unit
 * tests) [TextMeasurers.ESTIMATE] estimates widths from character classes. Never AWT (roadmap D28).
 * zh-CN: 以 96 dpi 的像素测量一行文字. 插件安装基于 Android `Paint` 的测量器; 没有时 (单元测试) 由 [TextMeasurers.ESTIMATE] 按字符类别估算
 * 宽度. 从不使用 AWT (路线图 D28).
 */
fun interface TextMeasurer {

    fun width(text: String, font: String, points: Double, bold: Boolean, italic: Boolean): Float

}

object TextMeasurers {

    /** The measurer installed by the runtime (Android `Paint`). zh-CN: 运行时安装的测量器 (Android `Paint`). */
    @Volatile
    var installed: TextMeasurer? = null

    fun current(): TextMeasurer = installed ?: ESTIMATE

    /**
     * Character class estimate in em: wide (CJK, full width, emoji) 1.0, `M` / `W` 0.85, other capitals 0.62, digits
     * 0.5, narrow marks 0.28, the rest 0.5; bold adds 7 percent.
     * zh-CN: 按字符类别估算的 em 宽度: 宽字符 (CJK, 全角, emoji) 1.0, `M` / `W` 0.85, 其他大写字母 0.62, 数字 0.5, 窄字符 0.28, 其余 0.5;
     * 粗体加 7%.
     */
    val ESTIMATE = TextMeasurer { text, _, points, bold, _ ->
        var em = 0.0
        var index = 0
        while (index < text.length) {
            val code = text.codePointAt(index)
            em += when {
                isWide(code) -> 1.0
                code == 'M'.code || code == 'W'.code -> 0.85
                code in 'A'.code..'Z'.code -> 0.62
                code in '0'.code..'9'.code -> 0.5
                code < 0x80 && NARROW.indexOf(code.toChar()) >= 0 -> 0.28
                else -> 0.5
            }
            index += Character.charCount(code)
        }
        (em * points * PIXELS_PER_POINT * if (bold) 1.07 else 1.0).toFloat()
    }

    private const val NARROW = " .,:;'|!il1jtfrI()[]{}\""

    const val PIXELS_PER_POINT = 96.0 / 72.0

    fun isWide(code: Int): Boolean = code in 0x1100..0x115F || code in 0x2E80..0xA4CF || code in 0xAC00..0xD7A3 ||
        code in 0xF900..0xFAFF || code in 0xFE30..0xFE4F || code in 0xFF00..0xFF60 || code in 0xFFE0..0xFFE6 ||
        code in 0x1F300..0x1FAFF || code in 0x20000..0x3FFFD

}

/**
 * `autoWidth` (roadmap D28): the width of a column from the displayed text of its cells, measured in each cell's font
 * and expressed in characters of the workbook's default font as Excel does (the width of `0` plus 5 pixels of padding).
 * Cells inside a merge across several columns are left out, multi-line text counts its widest line, rotated text its
 * projected width; at most [MAX_ROWS] cells of the column are measured.
 * zh-CN: `autoWidth` (路线图 D28): 依据列中单元格的显示文本计算列宽, 文本按各单元格的字体测量, 再按 Excel 的方式换算为工作簿默认字体的字符数
 * (`0` 的宽度, 另加 5 像素留白). 跨多列合并区域内的单元格不计入, 多行文本取最宽的一行, 旋转文本取投影宽度; 每列至多测量 [MAX_ROWS] 个单元格.
 */
class ColumnAutoWidth(private val poi: PoiBook, private val measurer: TextMeasurer = TextMeasurers.current()) {

    private val workbook = poi.workbook

    private val values = CellValues(poi.date1904)

    private val digit: Float = workbook.getFontAt(0).let { font ->
        measurer.width("0", font.fontName, font.fontHeightInPoints.toDouble(), font.bold, font.italic).takeIf { it > 0f } ?: 7f
    }

    /**
     * The width of 0-based [column] in characters (at most 255), or null when no cell of it has text.
     * zh-CN: 0 基列 [column] 的宽度 (字符数, 至多 255); 没有带文本的单元格时为 null.
     */
    fun width(sheet: Sheet, column: Int, rows: IntRange? = null): Double? {
        val spans = sheet.mergedRegions.filter { it.firstColumn <= column && it.lastColumn >= column && it.lastColumn > it.firstColumn }
        var widest = 0.0
        var measured = 0
        for (row in sheet) {
            if (rows != null && row.rowNum !in rows) continue
            val cell = row.getCell(column) ?: continue
            if (spans.any { it.isInRange(row.rowNum, column) }) continue
            if (++measured > MAX_ROWS) break
            val text = values.text(poi.convert(cell))
            if (text.isEmpty()) continue
            val style = cell.cellStyle
            val font = workbook.getFontAt(style.fontIndex)
            val points = font.fontHeightInPoints.toDouble()
            val lines = text.split('\n')
            val lineWidth = lines.maxOf { line -> measurer.width(line, font.fontName, points, font.bold, font.italic).toDouble() }
            val lineHeight = points * TextMeasurers.PIXELS_PER_POINT * LINE_SPACING
            val pixels = when (val rotation = style.rotation.toInt()) {
                0 -> lineWidth
                StyleSpec.VERTICAL_TEXT -> lineHeight * lines.size
                else -> {
                    val degrees = if (rotation in 91..180) 90 - rotation else rotation
                    val radians = Math.toRadians(degrees.toDouble())
                    abs(cos(radians)) * lineWidth + abs(sin(radians)) * lineHeight * lines.size
                }
            }
            widest = max(widest, pixels + style.indention * INDENT_PIXELS * digit / DIGIT_PIXELS)
        }
        if (widest <= 0.0) return null
        val characters = (widest + PADDING_PIXELS * digit / DIGIT_PIXELS) / digit
        return min(MAX_WIDTH, ceil(characters * 256) / 256)
    }

    companion object {

        /** Cells measured per column at most. zh-CN: 每列至多测量的单元格数. */
        const val MAX_ROWS = 100_000

        const val MAX_WIDTH = 255.0

        /** Padding and digit width of Excel at 96 dpi (Calibri 11). zh-CN: Excel 在 96 dpi 下的留白与数字宽度 (Calibri 11). */
        private const val PADDING_PIXELS = 5.0

        private const val DIGIT_PIXELS = 7.0

        private const val INDENT_PIXELS = 9.0

        private const val LINE_SPACING = 1.2

    }

}
