package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.record.CFRuleBase
import org.apache.poi.hssf.usermodel.HSSFConditionalFormattingRule
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.BuiltinFormats
import org.apache.poi.ss.usermodel.PatternFormatting
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorderPr
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STBorderStyle

/** A side of a cell border. zh-CN: 单元格边框的一边. */
internal enum class RuleSide(val key: String) { TOP("top"), BOTTOM("bottom"), LEFT("left"), RIGHT("right") }

internal data class RuleBorder(val style: BorderStyle, val color: Int?)

/**
 * The differential style of a conditional format (roadmap P2.5, D37, D84): the subset Excel applies on top of the cell
 * style, `{ font: { color, bold, italic }, fill, border, numFmt }`, written like the style specs of P2.3 (colors
 * `'#RRGGBB'`, the border names and side objects of `StyleSpec`). xlsx stores it as a `dxf` record of the styles part;
 * xls has no number format in a conditional format and maps colors to the nearest palette entry (as cell styles do),
 * and there `bold: false` and `italic: false` are the same as leaving them out.
 * zh-CN: 条件格式的差异样式 (路线图 P2.5, D37, D84): Excel 叠加在单元格样式之上的子集 `{ font: { color, bold, italic }, fill, border,
 * numFmt }`, 写法与 P2.3 的样式规格相同 (颜色 `'#RRGGBB'`, 边框名称与按边对象同 `StyleSpec`). xlsx 存为样式部件中的 `dxf` 记录; xls
 * 的条件格式没有数字格式, 颜色映射到最接近的调色板颜色 (与单元格样式相同), 并且 `bold: false` 与 `italic: false` 等同于不写.
 */
internal data class RuleStyle(
    val fontColor: Int? = null,
    val bold: Boolean? = null,
    val italic: Boolean? = null,
    val fill: Int? = null,
    val borders: Map<RuleSide, RuleBorder> = emptyMap(),
    val numFmt: String? = null,
) {

    val isEmpty: Boolean get() = fontColor == null && bold == null && italic == null && fill == null && borders.isEmpty() && numFmt == null

    /** The style read back, only the parts that are set. zh-CN: 读回的样式, 只含已设置的部分. */
    fun toMap(): Map<String, Any?> = buildMap {
        if (fontColor != null || bold != null || italic != null) {
            put("font", buildMap {
                fontColor?.let { put("color", RuleArgs.hex(it)) }
                bold?.let { put("bold", it) }
                italic?.let { put("italic", it) }
            })
        }
        fill?.let { put("fill", RuleArgs.hex(it)) }
        if (borders.isNotEmpty()) put("border", borderValue())
        numFmt?.let { put("numFmt", it) }
    }

    private fun borderValue(): Any {
        val values = borders.values.toSet()
        if (borders.size == RuleSide.entries.size && values.size == 1 && values.first().color == null) return NAMES.getValue(values.first().style)
        return RuleSide.entries.filter { it in borders }.associate { side ->
            val border = borders.getValue(side)
            side.key to (border.color?.let { mapOf("style" to NAMES.getValue(border.style), "color" to RuleArgs.hex(it)) } ?: NAMES.getValue(border.style))
        }
    }

    /** The xlsx `dxf` of this style. zh-CN: 此样式的 xlsx `dxf`. */
    fun toDxf(workbook: XSSFWorkbook): CTDxf {
        val dxf = CTDxf.Factory.newInstance()
        if (fontColor != null || bold != null || italic != null) {
            val font = dxf.addNewFont()
            bold?.let { font.addNewB().`val` = it }
            italic?.let { font.addNewI().`val` = it }
            fontColor?.let { font.addNewColor().rgb = argb(it) }
        }
        numFmt?.let { code ->
            val builtin = BuiltinFormats.getBuiltinFormat(code)
            val id = if (builtin >= 0) builtin else workbook.createDataFormat().getFormat(code).toInt()
            dxf.addNewNumFmt().apply {
                numFmtId = id.toLong()
                formatCode = code
            }
        }
        // Excel keeps the color of a solid differential fill in bgColor without a pattern type. zh-CN: Excel 把差异样式实心填充的颜色放在 bgColor, 不写图案类型.
        fill?.let { dxf.addNewFill().addNewPatternFill().addNewBgColor().rgb = argb(it) }
        if (borders.isNotEmpty()) {
            val border = dxf.addNewBorder()
            for ((side, value) in borders) {
                val pr = when (side) {
                    RuleSide.TOP -> border.addNewTop()
                    RuleSide.BOTTOM -> border.addNewBottom()
                    RuleSide.LEFT -> border.addNewLeft()
                    RuleSide.RIGHT -> border.addNewRight()
                }
                pr.style = STBorderStyle.Enum.forInt(value.style.code + 1)
                value.color?.let { pr.addNewColor().rgb = argb(it) }
            }
        }
        return dxf
    }

    /** Sets this style on an xls rule. zh-CN: 把此样式设置到 xls 规则上. */
    fun applyTo(rule: HSSFConditionalFormattingRule, workbook: HSSFWorkbook, label: String) {
        if (numFmt != null) throw XlsxFailure.unsupported("$label.numFmt needs xlsx; xls conditional formats have no number format")
        if (fontColor != null || bold == true || italic == true) {
            val font = rule.createFontFormatting()
            if (bold == true || italic == true) font.setFontStyle(italic == true, bold == true)
            fontColor?.let { font.fontColorIndex = palette(workbook, it) }
        }
        fill?.let {
            val pattern = rule.createPatternFormatting()
            pattern.setFillBackgroundColor(palette(workbook, it))
            pattern.fillPattern = PatternFormatting.SOLID_FOREGROUND
        }
        if (borders.isNotEmpty()) {
            val border = rule.createBorderFormatting()
            for ((side, value) in borders) {
                val color = value.color?.let { palette(workbook, it) }
                when (side) {
                    RuleSide.TOP -> { border.borderTop = value.style; color?.let { border.topBorderColor = it } }
                    RuleSide.BOTTOM -> { border.borderBottom = value.style; color?.let { border.bottomBorderColor = it } }
                    RuleSide.LEFT -> { border.borderLeft = value.style; color?.let { border.leftBorderColor = it } }
                    RuleSide.RIGHT -> { border.borderRight = value.style; color?.let { border.rightBorderColor = it } }
                }
            }
        }
    }

    companion object {

        val KEYS = listOf("font", "fill", "border", "numFmt")

        private val FONT_KEYS = listOf("color", "bold", "italic")

        private const val MAX_NUMBER_FORMAT = 255

        /** The border names of the style specs (P2.3 `StyleSpec`). zh-CN: 样式规格的边框名称 (P2.3 `StyleSpec`). */
        val BORDER_STYLES: Map<String, BorderStyle> = linkedMapOf(
            "none" to BorderStyle.NONE,
            "thin" to BorderStyle.THIN,
            "medium" to BorderStyle.MEDIUM,
            "thick" to BorderStyle.THICK,
            "dashed" to BorderStyle.DASHED,
            "dotted" to BorderStyle.DOTTED,
            "double" to BorderStyle.DOUBLE,
            "hair" to BorderStyle.HAIR,
            "mediumDashed" to BorderStyle.MEDIUM_DASHED,
            "dashDot" to BorderStyle.DASH_DOT,
            "mediumDashDot" to BorderStyle.MEDIUM_DASH_DOT,
            "dashDotDot" to BorderStyle.DASH_DOT_DOT,
            "mediumDashDotDot" to BorderStyle.MEDIUM_DASH_DOT_DOT,
            "slantedDashDot" to BorderStyle.SLANTED_DASH_DOT,
        )

        private val NAMES: Map<BorderStyle, String> = BORDER_STYLES.entries.associate { (name, style) -> style to name }

        fun parse(value: Any?, label: String): RuleStyle {
            val args = RuleArgs.of(value, label)
            args.known(KEYS)
            val font = args.obj("font")?.also { it.known(FONT_KEYS) }
            return RuleStyle(
                fontColor = font?.color("color"),
                bold = font?.boolean("bold"),
                italic = font?.boolean("italic"),
                fill = args.color("fill"),
                borders = args["border"]?.let { borders(it, args.path("border")) } ?: emptyMap(),
                numFmt = args.string("numFmt")?.also {
                    if (it.isEmpty() || it.length > MAX_NUMBER_FORMAT) throw XlsxFailure.invalid("${args.path("numFmt")} must have 1 to $MAX_NUMBER_FORMAT characters")
                },
            )
        }

        private fun borders(value: Any, label: String): Map<RuleSide, RuleBorder> {
            if (value is String) {
                val style = RuleArgs.choice(value, BORDER_STYLES, label)
                return RuleSide.entries.associateWith { RuleBorder(style, null) }
            }
            val sides = value as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be a border style name or an object of sides, not ${RuleArgs.describe(value)}")
            RuleArgs(sides, label).known(RuleSide.entries.map { it.key })
            val borders = LinkedHashMap<RuleSide, RuleBorder>()
            for (side in RuleSide.entries) {
                val sideValue = sides[side.key] ?: continue
                val path = "$label.${side.key}"
                borders[side] = when (sideValue) {
                    is String -> RuleBorder(RuleArgs.choice(sideValue, BORDER_STYLES, path), null)
                    is Map<*, *> -> {
                        val args = RuleArgs(sideValue, path)
                        args.known(listOf("style", "color"))
                        RuleBorder(args.choice("style", BORDER_STYLES) ?: BorderStyle.THIN, args.color("color"))
                    }
                    else -> throw XlsxFailure.invalid("$path must be a border style name or { style, color }, not ${RuleArgs.describe(sideValue)}")
                }
            }
            return borders
        }

        /** The style of an xlsx `dxf`, theme and indexed colors resolved to RGB. zh-CN: xlsx `dxf` 的样式, 主题色与索引色解析为 RGB. */
        fun fromDxf(dxf: CTDxf?, workbook: XSSFWorkbook): RuleStyle {
            if (dxf == null) return RuleStyle()
            val font = if (dxf.isSetFont) dxf.font else null
            val fill = if (dxf.isSetFill && dxf.fill.isSetPatternFill) dxf.fill.patternFill else null
            return RuleStyle(
                fontColor = font?.takeIf { it.sizeOfColorArray() > 0 }?.let { rgb(it.getColorArray(0), workbook) },
                bold = font?.takeIf { it.sizeOfBArray() > 0 }?.getBArray(0)?.let { if (it.isSetVal) it.`val` else true },
                italic = font?.takeIf { it.sizeOfIArray() > 0 }?.getIArray(0)?.let { if (it.isSetVal) it.`val` else true },
                fill = fill?.let { pattern ->
                    when {
                        pattern.isSetBgColor -> rgb(pattern.bgColor, workbook)
                        pattern.isSetFgColor -> rgb(pattern.fgColor, workbook)
                        else -> null
                    }
                },
                borders = if (dxf.isSetBorder) borders(dxf.border, workbook) else emptyMap(),
                numFmt = if (dxf.isSetNumFmt) dxf.numFmt.formatCode else null,
            )
        }

        private fun borders(border: CTBorder, workbook: XSSFWorkbook): Map<RuleSide, RuleBorder> {
            val sides = LinkedHashMap<RuleSide, RuleBorder>()
            fun side(side: RuleSide, set: Boolean, pr: () -> CTBorderPr) {
                if (!set) return
                val value = pr()
                if (!value.isSetStyle) return
                val style = BorderStyle.valueOf((value.style.intValue() - 1).toShort())
                sides[side] = RuleBorder(style, if (value.isSetColor) rgb(value.color, workbook) else null)
            }
            side(RuleSide.TOP, border.isSetTop) { border.top }
            side(RuleSide.BOTTOM, border.isSetBottom) { border.bottom }
            side(RuleSide.LEFT, border.isSetLeft) { border.left }
            side(RuleSide.RIGHT, border.isSetRight) { border.right }
            return sides
        }

        /** The style of an xls rule, [record] being its record. zh-CN: xls 规则的样式, [record] 为其记录. */
        fun fromHssf(rule: HSSFConditionalFormattingRule, record: CFRuleBase, workbook: HSSFWorkbook): RuleStyle {
            val font = rule.fontFormatting
            val pattern = rule.patternFormatting
            val border = rule.borderFormatting
            val borders = LinkedHashMap<RuleSide, RuleBorder>()
            if (border != null) {
                fun side(side: RuleSide, style: BorderStyle, color: Short) {
                    if (style != BorderStyle.NONE) borders[side] = RuleBorder(style, palette(workbook, color))
                }
                side(RuleSide.TOP, border.borderTop, border.topBorderColor)
                side(RuleSide.BOTTOM, border.borderBottom, border.bottomBorderColor)
                side(RuleSide.LEFT, border.borderLeft, border.leftBorderColor)
                side(RuleSide.RIGHT, border.borderRight, border.rightBorderColor)
            }
            return RuleStyle(
                fontColor = font?.let { palette(workbook, it.fontColorIndex) },
                bold = font?.takeIf { it.isFontWeightModified && it.isBold }?.let { true },
                italic = font?.takeIf { it.isFontStyleModified && it.isItalic }?.let { true },
                fill = pattern?.takeIf { it.fillPattern != PatternFormatting.NO_FILL || solid(record) }?.let { palette(workbook, it.fillBackgroundColor) },
                borders = borders,
            )
        }

        /**
         * Whether an xls rule fills solid with its background color though its pattern is none: Excel 16 leaves the pattern
         * unset and sets only the background color (roadmap Q181 (a)), as it does in xlsx (see [toDxf]).
         * zh-CN: xls 规则的图案为 "无" 时是否仍以背景色实心填充: Excel 16 不设置图案, 只设置背景色 (路线图 Q181 (a)), 与它在 xlsx 中的做法相同
         * (见 [toDxf]).
         */
        private fun solid(record: CFRuleBase): Boolean = !record.isPatternStyleModified && record.isPatternBackgroundColorModified

        /** RGB of an xlsx color, null when it is automatic or cannot be resolved. zh-CN: xlsx 颜色的 RGB, 自动色或无法解析时为 null. */
        fun rgb(color: CTColor?, workbook: XSSFWorkbook): Int? {
            if (color == null || (color.isSetAuto && color.auto)) return null
            val styles = workbook.stylesSource
            val resolved = XSSFColor.from(color, styles.indexedColors)
            styles.theme?.inheritFromThemeAsRequired(resolved)
            val bytes = resolved.rgbWithTint ?: resolved.rgb ?: return null
            if (bytes.size < 3) return null
            val offset = bytes.size - 3
            return ((bytes[offset].toInt() and 0xFF) shl 16) or ((bytes[offset + 1].toInt() and 0xFF) shl 8) or (bytes[offset + 2].toInt() and 0xFF)
        }

        fun argb(color: Int): ByteArray =
            byteArrayOf(0xFF.toByte(), (color shr 16).toByte(), (color shr 8).toByte(), color.toByte())

        /** The palette index nearest to [color]. zh-CN: 与 [color] 最接近的调色板索引. */
        fun palette(workbook: HSSFWorkbook, color: Int): Short =
            workbook.customPalette.findSimilarColor((color shr 16) and 0xFF, (color shr 8) and 0xFF, color and 0xFF).index

        /** RGB of palette entry [index], null outside the 56 entries (automatic, unset). zh-CN: 调色板项 [index] 的 RGB, 56 项之外 (自动, 未设置) 为 null. */
        fun palette(workbook: HSSFWorkbook, index: Short): Int? {
            if (index < FIRST_PALETTE || index > LAST_PALETTE) return null
            val triplet = workbook.customPalette.getColor(index)?.triplet ?: return null
            return (triplet[0].toInt() shl 16) or (triplet[1].toInt() shl 8) or triplet[2].toInt()
        }

        private const val FIRST_PALETTE: Short = 8

        private const val LAST_PALETTE: Short = 63

    }

}
