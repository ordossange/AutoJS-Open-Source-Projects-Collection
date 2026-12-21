package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.FontUnderline
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.VerticalAlignment

/**
 * A style spec of roadmap D36 / appendix B.2: `{ font: { name, size, bold, italic, underline, strike, color }, fill,
 * border, align, valign, wrap, numFmt, indent, rotation }`. Every property is optional; a property left out keeps the
 * value of the style the spec is laid over ([StyleCache.overlay]). Unknown keys and wrong values fail with
 * `INVALID_ARGUMENT` (the host only checks the shape). [key] is a canonical text of the spec, so equal specs share one
 * workbook style.
 *
 * - colors are `#RRGGBB`; `fill` may also be `none`;
 * - `border` is a border style name for the four sides, or `{ top, bottom, left, right }` with a style name or
 *   `{ style, color }` per side; names: [BORDER_STYLES];
 * - `underline`: a Boolean, or `single`, `double`, `singleAccounting`, `doubleAccounting`, `none`;
 * - `align`: `left`, `center`, `right`, `general`, `justify`, `fill`, `centerAcross`, `distributed`; `valign`: `top`,
 *   `middle`, `bottom`, `justify`, `distributed`;
 * - `size` in points, above 0 and at most 409; `indent` 0 to 250 (xls 0 to 15, checked by the cache); `rotation`
 *   -90 to 90, or 255 for vertical text.
 *
 * zh-CN: 路线图 D36 / 附录 B.2 的样式规格. 每个属性都可省略; 省略的属性保持被叠加样式的值 ([StyleCache.overlay]). 未知键与错误取值报
 * `INVALID_ARGUMENT` (宿主只检查形状). [key] 是规格的规范文本, 相同的规格共用一个工作簿样式. 颜色为 `#RRGGBB`, `fill` 还可为 `none`;
 * `border` 为四边共用的边框样式名, 或 `{ top, bottom, left, right }`, 每边为样式名或 `{ style, color }`; `underline` 为布尔值或下划线
 * 名称; `size` 以磅为单位, 大于 0 且至多 409; `indent` 0 到 250 (xls 为 0 到 15, 由缓存检查); `rotation` 为 -90 到 90, 或 255 (竖排).
 */
class StyleSpec private constructor(
    val font: FontSpec?,
    /** Fill color `0xRRGGBB`, or [NO_FILL]. zh-CN: 填充色 `0xRRGGBB`, 或 [NO_FILL]. */
    val fill: Int?,
    val borders: Map<Side, BorderSpec>,
    val align: HorizontalAlignment?,
    val valign: VerticalAlignment?,
    val wrap: Boolean?,
    val numFmt: String?,
    val indent: Int?,
    val rotation: Int?,
) {

    enum class Side { TOP, BOTTOM, LEFT, RIGHT }

    class FontSpec(
        val name: String?,
        val size: Double?,
        val bold: Boolean?,
        val italic: Boolean?,
        val underline: Byte?,
        val strike: Boolean?,
        val color: Int?,
    ) {
        val key: String = canonical(
            "name" to name, "size" to size, "bold" to bold, "italic" to italic, "underline" to underline, "strike" to strike,
            "color" to color?.let(::hex),
        )
    }

    class BorderSpec(val style: BorderStyle, val color: Int?)

    val key: String = canonical(
        "font" to font?.key?.let { "{$it}" },
        "fill" to fill?.let { if (it == NO_FILL) "none" else hex(it) },
        "border" to borders.entries.sortedBy { it.key }.joinToString(",") { (side, border) ->
            side.name.lowercase() + ":" + border.style.name + (border.color?.let { "/" + hex(it) } ?: "")
        }.ifEmpty { null },
        "align" to align?.name,
        "valign" to valign?.name,
        "wrap" to wrap,
        "numFmt" to numFmt,
        "indent" to indent,
        "rotation" to rotation,
    )

    val isEmpty: Boolean get() = key.isEmpty()

    /** This spec with the properties [other] gives taking precedence. zh-CN: 以 [other] 给出的属性优先的本规格. */
    fun then(other: StyleSpec): StyleSpec {
        if (other.isEmpty) return this
        if (isEmpty) return other
        val mergedFont = when {
            other.font == null -> font
            font == null -> other.font
            else -> FontSpec(
                other.font.name ?: font.name, other.font.size ?: font.size, other.font.bold ?: font.bold, other.font.italic ?: font.italic,
                other.font.underline ?: font.underline, other.font.strike ?: font.strike, other.font.color ?: font.color,
            )
        }
        return StyleSpec(
            mergedFont, other.fill ?: fill, borders + other.borders, other.align ?: align, other.valign ?: valign, other.wrap ?: wrap,
            other.numFmt ?: numFmt, other.indent ?: indent, other.rotation ?: rotation,
        )
    }

    override fun equals(other: Any?): Boolean = other is StyleSpec && other.key == key

    override fun hashCode(): Int = key.hashCode()

    override fun toString(): String = "StyleSpec($key)"

    companion object {

        /** [fill] value of `fill: 'none'`. zh-CN: `fill: 'none'` 对应的 [fill] 值. */
        const val NO_FILL = -1

        const val MAX_FONT_SIZE = 409.0

        const val MAX_INDENT = 250

        const val MAX_INDENT_XLS = 15

        const val VERTICAL_TEXT = 255

        private const val MAX_FONT_NAME = 31

        private const val MAX_NUMBER_FORMAT = 255

        val EMPTY = StyleSpec(null, null, emptyMap(), null, null, null, null, null, null)

        private val KEYS = setOf("font", "fill", "border", "align", "valign", "wrap", "numFmt", "indent", "rotation")

        private val FONT_KEYS = setOf("name", "size", "bold", "italic", "underline", "strike", "color")

        private val SIDES = linkedMapOf("top" to Side.TOP, "bottom" to Side.BOTTOM, "left" to Side.LEFT, "right" to Side.RIGHT)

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

        val ALIGNS: Map<String, HorizontalAlignment> = linkedMapOf(
            "general" to HorizontalAlignment.GENERAL,
            "left" to HorizontalAlignment.LEFT,
            "center" to HorizontalAlignment.CENTER,
            "right" to HorizontalAlignment.RIGHT,
            "fill" to HorizontalAlignment.FILL,
            "justify" to HorizontalAlignment.JUSTIFY,
            "centerAcross" to HorizontalAlignment.CENTER_SELECTION,
            "distributed" to HorizontalAlignment.DISTRIBUTED,
        )

        val VALIGNS: Map<String, VerticalAlignment> = linkedMapOf(
            "top" to VerticalAlignment.TOP,
            "middle" to VerticalAlignment.CENTER,
            "bottom" to VerticalAlignment.BOTTOM,
            "justify" to VerticalAlignment.JUSTIFY,
            "distributed" to VerticalAlignment.DISTRIBUTED,
        )

        val UNDERLINES: Map<String, Byte> = linkedMapOf(
            "none" to FontUnderline.NONE.byteValue,
            "single" to FontUnderline.SINGLE.byteValue,
            "double" to FontUnderline.DOUBLE.byteValue,
            "singleAccounting" to FontUnderline.SINGLE_ACCOUNTING.byteValue,
            "doubleAccounting" to FontUnderline.DOUBLE_ACCOUNTING.byteValue,
        )

        /** Only a number format (`dateFormat` of a write). zh-CN: 只含数字格式的规格 (写入的 `dateFormat`). */
        fun numberFormat(format: String, label: String = "numFmt"): StyleSpec =
            StyleSpec(null, null, emptyMap(), null, null, null, checkNumberFormat(format, label), null, null)

        /** Parses a spec object (a `Map` decoded from JSON). zh-CN: 解析规格对象 (由 JSON 解码得到的 `Map`). */
        fun parse(value: Any?, label: String): StyleSpec {
            val map = value as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be a style spec object, not ${describe(value)}")
            unknown(map, KEYS, label)
            return StyleSpec(
                font = map["font"]?.let { font(it, "$label.font") },
                fill = map["fill"]?.let { fill ->
                    if (fill == "none") NO_FILL else color(fill, "$label.fill")
                },
                borders = map["border"]?.let { borders(it, "$label.border") } ?: emptyMap(),
                align = map["align"]?.let { choice(it, ALIGNS, "$label.align") },
                valign = map["valign"]?.let { choice(it, VALIGNS, "$label.valign") },
                wrap = map["wrap"]?.let { boolean(it, "$label.wrap") },
                numFmt = map["numFmt"]?.let { checkNumberFormat(it as? String ?: throw XlsxFailure.invalid("$label.numFmt must be a String, not ${describe(it)}"), "$label.numFmt") },
                indent = map["indent"]?.let { whole(it, 0..MAX_INDENT, "$label.indent") },
                rotation = map["rotation"]?.let { value ->
                    val rotation = whole(value, -90..VERTICAL_TEXT, "$label.rotation")
                    if (rotation > 90 && rotation != VERTICAL_TEXT) throw XlsxFailure.invalid("$label.rotation $rotation must be -90 to 90, or 255 for vertical text")
                    rotation
                },
            )
        }

        fun hex(color: Int): String = "#" + String.format("%06X", color and 0xFFFFFF)

        private fun font(value: Any, label: String): FontSpec {
            val map = value as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be an object, not ${describe(value)}")
            unknown(map, FONT_KEYS, label)
            return FontSpec(
                name = map["name"]?.let { name ->
                    val text = (name as? String)?.trim() ?: throw XlsxFailure.invalid("$label.name must be a String, not ${describe(name)}")
                    if (text.isEmpty() || text.length > MAX_FONT_NAME) throw XlsxFailure.invalid("$label.name must have 1 to $MAX_FONT_NAME characters")
                    text
                },
                size = map["size"]?.let { size ->
                    val points = (size as? Number)?.toDouble()?.takeIf { it.isFinite() } ?: throw XlsxFailure.invalid("$label.size must be a number, not ${describe(size)}")
                    if (points <= 0.0 || points > MAX_FONT_SIZE) throw XlsxFailure.invalid("$label.size $points must be above 0 and at most ${MAX_FONT_SIZE.toInt()}")
                    // Fonts store twentieths of a point. zh-CN: 字体以 1/20 磅存储.
                    Math.round(points * 20) / 20.0
                },
                bold = map["bold"]?.let { boolean(it, "$label.bold") },
                italic = map["italic"]?.let { boolean(it, "$label.italic") },
                underline = map["underline"]?.let { underline ->
                    when (underline) {
                        true -> FontUnderline.SINGLE.byteValue
                        false -> FontUnderline.NONE.byteValue
                        else -> choice(underline, UNDERLINES, "$label.underline")
                    }
                },
                strike = map["strike"]?.let { boolean(it, "$label.strike") },
                color = map["color"]?.let { color(it, "$label.color") },
            )
        }

        private fun borders(value: Any, label: String): Map<Side, BorderSpec> {
            if (value is String) {
                val style = choice(value, BORDER_STYLES, label)
                return Side.entries.associateWith { BorderSpec(style, null) }
            }
            val map = value as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be a border style name or an object of sides, not ${describe(value)}")
            unknown(map, SIDES.keys, label)
            val borders = LinkedHashMap<Side, BorderSpec>()
            for ((name, side) in SIDES) {
                val sideValue = map[name] ?: continue
                borders[side] = when (sideValue) {
                    is String -> BorderSpec(choice(sideValue, BORDER_STYLES, "$label.$name"), null)
                    is Map<*, *> -> {
                        unknown(sideValue, setOf("style", "color"), "$label.$name")
                        val style = sideValue["style"]?.let { choice(it, BORDER_STYLES, "$label.$name.style") } ?: BorderStyle.THIN
                        BorderSpec(style, sideValue["color"]?.let { color(it, "$label.$name.color") })
                    }
                    else -> throw XlsxFailure.invalid("$label.$name must be a border style name or { style, color }, not ${describe(sideValue)}")
                }
            }
            return borders
        }

        private fun checkNumberFormat(format: String, label: String): String {
            if (format.isEmpty() || format.length > MAX_NUMBER_FORMAT) throw XlsxFailure.invalid("$label must have 1 to $MAX_NUMBER_FORMAT characters")
            return format
        }

        private fun color(value: Any, label: String): Int {
            val text = value as? String ?: throw XlsxFailure.invalid("$label must be a color '#RRGGBB', not ${describe(value)}")
            if (text.length != 7 || text[0] != '#' || text.drop(1).any { Character.digit(it, 16) < 0 }) {
                throw XlsxFailure.invalid("$label \"$text\" is not a color '#RRGGBB'")
            }
            return text.substring(1).toInt(16)
        }

        private fun boolean(value: Any, label: String): Boolean = value as? Boolean ?: throw XlsxFailure.invalid("$label must be a Boolean, not ${describe(value)}")

        private fun whole(value: Any, range: IntRange, label: String): Int {
            val number = (value as? Number)?.toDouble() ?: throw XlsxFailure.invalid("$label must be a whole number, not ${describe(value)}")
            if (!number.isFinite() || number != Math.floor(number) || number < range.first || number > range.last) {
                throw XlsxFailure.invalid("$label $number must be a whole number from ${range.first} to ${range.last}")
            }
            return number.toInt()
        }

        private fun <T> choice(value: Any, allowed: Map<String, T>, label: String): T {
            val text = value as? String ?: throw XlsxFailure.invalid("$label must be a String, not ${describe(value)}")
            return allowed[text] ?: throw XlsxFailure.invalid("$label \"$text\" is not one of ${allowed.keys.joinToString(", ")}")
        }

        private fun unknown(map: Map<*, *>, known: Set<String>, label: String) {
            val extra = map.keys.map { it.toString() }.filter { it !in known }
            if (extra.isNotEmpty()) throw XlsxFailure.invalid("$label does not know ${extra.joinToString(", ")}; known: ${known.joinToString(", ")}")
        }

        private fun describe(value: Any?): String = value?.javaClass?.simpleName ?: "null"

        private fun canonical(vararg entries: Pair<String, Any?>): String =
            entries.filter { it.second != null }.joinToString(";") { (name, value) -> "$name=$value" }

    }

}
