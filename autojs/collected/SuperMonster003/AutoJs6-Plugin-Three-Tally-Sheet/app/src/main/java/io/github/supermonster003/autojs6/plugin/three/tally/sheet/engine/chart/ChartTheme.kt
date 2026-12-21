package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlObject
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * The color scheme of a workbook theme (`a:theme/a:themeElements/a:clrScheme`) and the DrawingML colors of a chart part
 * resolved against it (roadmap Q162): `a:srgbClr`, `a:sysClr`, `a:scrgbClr` and `a:schemeClr`, with the transforms
 * `lumMod`, `lumOff`, `satMod`, `satOff`, `tint` and `shade` applied in document order. A scheme name (dk1, lt1, dk2, lt2,
 * accent1 to accent6, hlink, folHlink) is looked up directly; tx1, bg1, tx2 and bg2 go through the color map of the chart
 * (`c:clrMapOvr`), else tx1 = dk1, bg1 = lt1, tx2 = dk2 and bg2 = lt2 as in a spreadsheet. `tint` and `shade` work on
 * linear components with the gamma 2.3 of LibreOffice, so the colors match its rendering.
 * zh-CN: 工作簿主题的配色方案 (`a:theme/a:themeElements/a:clrScheme`), 以及据此解析的图表部件 DrawingML 颜色 (路线图 Q162): `a:srgbClr`,
 * `a:sysClr`, `a:scrgbClr` 与 `a:schemeClr`, 按文档顺序应用 `lumMod`, `lumOff`, `satMod`, `satOff`, `tint` 与 `shade` 变换. 配色名 (dk1, lt1,
 * dk2, lt2, accent1 到 accent6, hlink, folHlink) 直接查找; tx1, bg1, tx2 与 bg2 经图表的颜色映射 (`c:clrMapOvr`), 没有时与电子表格一样
 * tx1 = dk1, bg1 = lt1, tx2 = dk2, bg2 = lt2. `tint` 与 `shade` 按 LibreOffice 的 2.3 伽马在线性分量上计算, 颜色与其渲染一致.
 */
internal class ChartTheme(private val scheme: Map<String, Int>) {

    /** accent1 to accent6 (0xRRGGBB), empty unless all six are there. zh-CN: accent1 到 accent6 (0xRRGGBB), 六个不全时为空. */
    val accents: List<Int> = (1..6).mapNotNull { scheme["accent$it"] }.takeIf { it.size == 6 }.orEmpty()

    /** The color of scheme name [name] under [map] (null: the default map). zh-CN: [map] (null 为默认映射) 下配色名 [name] 的颜色. */
    fun scheme(name: String, map: Map<String, String>? = null): Int? {
        val mapped = map?.get(name) ?: DEFAULT_MAP[name] ?: name
        return scheme[mapped]
    }

    companion object {

        /** The color map of a spreadsheet, which has no `p:clrMap`. zh-CN: 电子表格的颜色映射 (没有 `p:clrMap`). */
        val DEFAULT_MAP: Map<String, String> = mapOf("bg1" to "lt1", "tx1" to "dk1", "bg2" to "lt2", "tx2" to "dk2")

        private val SYSTEM = mapOf("window" to 0xFFFFFF, "windowText" to 0x000000)

        private val FILLS = setOf("solidFill", "gradFill", "pattFill", "blipFill", "grpFill")

        /** LibreOffice's gamma of DrawingML color transforms (oox `DEC_GAMMA`). zh-CN: LibreOffice 的 DrawingML 颜色变换伽马 (oox 的 `DEC_GAMMA`). */
        private const val GAMMA = 2.3

        /**
         * The theme of [workbook], null without one or when its part does not parse. The part is parsed as untyped XML
         * through a cursor, so a lite schema without the theme types still reads it (D265).
         * zh-CN: [workbook] 的主题, 没有主题或部件解析失败时为 null. 部件经游标按无类型 XML 解析, 因此缺少主题类型的 lite schema 也能读取 (D265).
         */
        fun of(workbook: XSSFWorkbook): ChartTheme? = try {
            workbook.theme?.packagePart?.inputStream?.use { stream -> parse(XNode.of(XmlObject.Factory.parse(stream))) }
        } catch (e: Exception) {
            null
        } catch (e: LinkageError) {
            null
        }

        /** The theme of a parsed theme part ([root] holds `a:theme`). zh-CN: 已解析的主题部件的主题 ([root] 含 `a:theme`). */
        fun parse(root: XNode): ChartTheme? {
            val clrScheme = root.find("clrScheme") ?: return null
            val colors = LinkedHashMap<String, Int>()
            for (entry in clrScheme.children) {
                val node = entry.children.firstOrNull() ?: continue
                color(node, null, null)?.let { colors[entry.name] = it }
            }
            return if (colors.isEmpty()) null else ChartTheme(colors)
        }

        /**
         * The color map override of a chart part (`c:clrMapOvr`, attributes such as `tx1="dk1"`), null without one.
         * zh-CN: 图表部件的颜色映射覆盖 (`c:clrMapOvr`, 例如 `tx1="dk1"` 的属性), 没有时为 null.
         */
        fun map(chartSpace: XNode): Map<String, String>? = chartSpace.child("clrMapOvr")?.attrs?.takeIf { it.isNotEmpty() }

        /**
         * The solid fill color of [node] (an `spPr` or an `a:ln`), null without a solid fill or for a scheme color
         * without a theme.
         * zh-CN: [node] (`spPr` 或 `a:ln`) 的纯色填充颜色; 没有纯色填充, 或配色没有主题可查时为 null.
         */
        fun fill(node: XNode, theme: ChartTheme?, map: Map<String, String>?): Int? {
            val color = node.child("solidFill")?.children?.firstOrNull() ?: return null
            return color(color, theme, map)
        }

        /** [node] (`a:ln`) has a fill of its own: true for a fill, false for `a:noFill`, null for neither. zh-CN: [node] (`a:ln`) 自带填充: 有填充为 true, `a:noFill` 为 false, 都没有为 null. */
        fun filled(node: XNode): Boolean? = when {
            node.child("noFill") != null -> false
            node.children.any { it.name in FILLS } -> true
            else -> null
        }

        /** The color of a color element ([node]) with its transforms. zh-CN: 颜色元素 [node] 的颜色, 含其变换. */
        fun color(node: XNode, theme: ChartTheme?, map: Map<String, String>?): Int? {
            val base = when (node.name) {
                "srgbClr" -> node.attr("val")?.toIntOrNull(16)
                "sysClr" -> node.attr("lastClr")?.toIntOrNull(16) ?: SYSTEM[node.attr("val")]
                "schemeClr" -> node.attr("val")?.let { theme?.scheme(it, map) }
                "scrgbClr" -> scrgb(node)
                else -> null
            } ?: return null
            return transform(base and 0xFFFFFF, node.children)
        }

        /** `a:scrgbClr`: linear r, g, b in thousandths of a percent. zh-CN: `a:scrgbClr`: 以千分之一百分比表示的线性 r, g, b. */
        private fun scrgb(node: XNode): Int? {
            val parts = listOf("r", "g", "b").map { (node.attr(it)?.toDoubleOrNull() ?: return null) / 100_000.0 }
            return rgb(parts.map { gamma(it.coerceIn(0.0, 1.0), 1 / GAMMA) })
        }

        private fun transform(rgb: Int, mods: List<XNode>): Int {
            if (mods.isEmpty()) return rgb
            var c = doubleArrayOf(((rgb shr 16) and 0xFF) / 255.0, ((rgb shr 8) and 0xFF) / 255.0, (rgb and 0xFF) / 255.0)
            for (mod in mods) {
                val v = (mod.attr("val")?.toDoubleOrNull() ?: continue) / 100_000.0
                c = when (mod.name) {
                    "lumMod" -> hsl(c) { it[2] *= v }
                    "lumOff" -> hsl(c) { it[2] += v }
                    "satMod" -> hsl(c) { it[1] *= v }
                    "satOff" -> hsl(c) { it[1] += v }
                    // A tint of v keeps v of the color and adds white, a shade keeps v and adds black (ECMA-376 20.1.2.3.34, .31).
                    // zh-CN: tint v 保留 v 的颜色并加白, shade v 保留 v 并加黑 (ECMA-376 20.1.2.3.34, .31).
                    "tint" -> DoubleArray(3) { i -> gamma(1 - (1 - gamma(c[i], GAMMA)) * v.coerceIn(0.0, 1.0), 1 / GAMMA) }
                    "shade" -> DoubleArray(3) { i -> gamma(gamma(c[i], GAMMA) * v.coerceIn(0.0, 1.0), 1 / GAMMA) }
                    else -> c
                }
            }
            return rgb(c.toList())
        }

        private fun gamma(value: Double, power: Double): Double = value.coerceIn(0.0, 1.0).pow(power)

        private fun rgb(c: List<Double>): Int =
            c.fold(0) { acc, part -> (acc shl 8) or (part.coerceIn(0.0, 1.0) * 255).roundToInt() }

        /** Applies [change] to the hue, saturation and lightness of [c] (each 0 to 1). zh-CN: 对 [c] 的色相, 饱和度与亮度 (均为 0 到 1) 应用 [change]. */
        private inline fun hsl(c: DoubleArray, change: (DoubleArray) -> Unit): DoubleArray {
            val hi = max(c[0], max(c[1], c[2]))
            val lo = min(c[0], min(c[1], c[2]))
            val l = (hi + lo) / 2
            val d = hi - lo
            val s = if (d == 0.0) 0.0 else d / (1 - abs(2 * l - 1))
            val h = when {
                d == 0.0 -> 0.0
                hi == c[0] -> ((c[1] - c[2]) / d).mod(6.0) / 6
                hi == c[1] -> ((c[2] - c[0]) / d + 2) / 6
                else -> ((c[0] - c[1]) / d + 4) / 6
            }
            val hsl = doubleArrayOf(h, s, l)
            change(hsl)
            val sat = hsl[1].coerceIn(0.0, 1.0)
            val light = hsl[2].coerceIn(0.0, 1.0)
            val chroma = (1 - abs(2 * light - 1)) * sat
            val h6 = hsl[0] * 6
            val x = chroma * (1 - abs(h6.mod(2.0) - 1))
            val (r, g, b) = when (h6.toInt()) {
                0 -> Triple(chroma, x, 0.0)
                1 -> Triple(x, chroma, 0.0)
                2 -> Triple(0.0, chroma, x)
                3 -> Triple(0.0, x, chroma)
                4 -> Triple(x, 0.0, chroma)
                else -> Triple(chroma, 0.0, x)
            }
            val m = light - chroma / 2
            return doubleArrayOf(r + m, g + m, b + m)
        }

    }

}
