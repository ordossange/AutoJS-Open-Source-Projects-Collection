package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxValues
import org.autojs.plugin.xlsx.api.XlsxContract
import java.security.MessageDigest

/**
 * The options of `planRenderImage` and `renderImage` (host contract "Render To Image", roadmap P10.2 / P10.3, D252):
 * the layout keys that fix the pages ([layout] holds their canonical text for the plan id, D345) and the style keys
 * that may change between plan and render.
 * zh-CN: `planRenderImage` 与 `renderImage` 的选项 (宿主契约 "Render To Image", 路线图 P10.2 / P10.3, D252): 决定分页的布局键 ([layout]
 * 保存其规范文本, 用于计划 id, D345), 以及计划与渲染之间可以改变的样式键.
 */
internal class RenderOptions(
    /** Pixels per dp. zh-CN: 每 dp 的像素数. */
    val scale: Double,
    val headings: Boolean,
    val gridLines: Boolean,
    /** ARGB. zh-CN: ARGB 颜色. */
    val background: Int,
    /** One of `IMAGE_FORMATS`. zh-CN: `IMAGE_FORMATS` 之一. */
    val format: String,
    val quality: Int,
    val pages: Boolean,
    val maxRows: Int?,
    val maxHeight: Int?,
    val repeatRows: Int?,
    val outputName: String?,
    val planId: String?,
    /** `file` or `rows`. zh-CN: `file` 或 `rows`. */
    val sourceKind: String,
    /** The canonical text of the layout keys. zh-CN: 布局键的规范文本. */
    val layout: String,
) {

    /**
     * The `planId` of a run plan (D345): SHA-256 of [layout] and the `renderPlan` [document], so a render whose input or
     * layout keys changed after the plan finds a different id.
     * zh-CN: run 计划的 `planId` (D345): [layout] 与 `renderPlan` 文档 [document] 的 SHA-256, 因此计划之后输入或布局键发生变化的渲染会得到不同的 id.
     */
    fun digest(document: String): String {
        val sha = MessageDigest.getInstance("SHA-256")
        sha.update(layout.toByteArray(Charsets.UTF_8))
        sha.update(0.toByte())
        sha.update(document.toByteArray(Charsets.UTF_8))
        return sha.digest().joinToString("") { "%02x".format(it) }
    }

    companion object {

        /**
         * Reads and checks the options of [options]; [values] gives the raw layout keys for [layout]. Out of range values
         * fail with `INVALID_ARGUMENT`.
         * zh-CN: 读取并检查 [options] 中的选项; [values] 提供生成 [layout] 所需的原始布局键. 超出范围的值以 `INVALID_ARGUMENT` 失败.
         */
        fun of(options: XlsxOptions, values: XlsxValues): RenderOptions {
            val scale = options.double(XlsxContract.KEY_SCALE) ?: 1.0
            if (scale < XlsxContract.MIN_RENDER_SCALE || scale > XlsxContract.MAX_RENDER_SCALE) {
                throw XlsxFailure.invalid("${XlsxContract.KEY_SCALE} $scale is outside ${XlsxContract.MIN_RENDER_SCALE}..${XlsxContract.MAX_RENDER_SCALE}")
            }
            val headings = options.boolean(XlsxContract.KEY_HEADINGS, false)
            val gridLines = options.boolean(XlsxContract.KEY_GRID_LINES, true)
            val background = options.string(XlsxContract.KEY_BACKGROUND)?.let(::color) ?: WHITE
            val outputName = options.string(XlsxContract.KEY_OUTPUT_NAME)?.takeIf { it.isNotBlank() }
            val format = options.choice(XlsxContract.KEY_IMAGE_FORMAT, XlsxContract.IMAGE_FORMATS, null)
                ?: outputName?.let(::formatOf)
                ?: XlsxContract.IMAGE_FORMAT_PNG
            val quality = options.int(XlsxContract.KEY_QUALITY, 0..100, XlsxContract.DEFAULT_RENDER_QUALITY)
            val pages = options.boolean(XlsxContract.KEY_PAGES, false)
            val maxRows = options.int(XlsxContract.KEY_MAX_ROWS)?.also {
                if (it < 1) throw XlsxFailure.invalid("${XlsxContract.KEY_MAX_ROWS} $it must be at least 1")
            }
            val maxHeight = options.int(XlsxContract.KEY_MAX_HEIGHT)?.also {
                if (it < 1 || it > XlsxContract.MAX_RENDER_SIDE) throw XlsxFailure.invalid("${XlsxContract.KEY_MAX_HEIGHT} $it is outside 1..${XlsxContract.MAX_RENDER_SIDE}")
            }
            val repeatRows = options.int(XlsxContract.KEY_REPEAT_ROWS)?.also {
                if (it < 0) throw XlsxFailure.invalid("${XlsxContract.KEY_REPEAT_ROWS} $it must not be negative")
            }
            val planId = options.string(XlsxContract.KEY_PLAN_ID)
            val kind = options.choice(XlsxContract.KEY_SOURCE_KIND, XlsxContract.SOURCE_KINDS, XlsxContract.SOURCE_FILE) ?: XlsxContract.SOURCE_FILE
            val parsed = mapOf(
                XlsxContract.KEY_SCALE to number(scale),
                XlsxContract.KEY_HEADINGS to headings.toString(),
                XlsxContract.KEY_PAGES to pages.toString(),
                XlsxContract.KEY_MAX_ROWS to maxRows?.toString(),
                XlsxContract.KEY_MAX_HEIGHT to maxHeight?.toString(),
                XlsxContract.KEY_REPEAT_ROWS to repeatRows?.toString(),
                XlsxContract.KEY_OUTPUT_NAME to outputName,
                XlsxContract.KEY_SOURCE_KIND to kind,
                XlsxContract.KEY_HEADER to options.boolean(XlsxContract.KEY_HEADER, false).toString(),
            )
            val layout = StringBuilder()
            for (key in XlsxContract.RENDER_LAYOUT_KEYS.sorted()) {
                val text = if (key in parsed) parsed[key] else raw(values[key])
                layout.append(key).append('=')
                if (text == null) layout.append('-') else layout.append(text.length).append(':').append(text)
                layout.append('\n')
            }
            return RenderOptions(
                scale, headings, gridLines, background, format, quality, pages, maxRows, maxHeight, repeatRows, outputName, planId, kind, layout.toString(),
            )
        }

        /** `#RRGGBB` or `#AARRGGBB` as ARGB. zh-CN: 把 `#RRGGBB` 或 `#AARRGGBB` 转为 ARGB. */
        fun color(text: String): Int {
            if (!COLOR.matches(text)) throw XlsxFailure.invalid("${XlsxContract.KEY_BACKGROUND} \"$text\" is not #RRGGBB or #AARRGGBB")
            val value = text.substring(1).toLong(16)
            return (if (text.length == 7) value or 0xFF000000L else value).toInt()
        }

        /** The image format the extension of [name] names, or null. zh-CN: [name] 的扩展名所指的图片格式, 没有时为 null. */
        fun formatOf(name: String): String? = when (extensionOf(name)?.lowercase()) {
            "png" -> XlsxContract.IMAGE_FORMAT_PNG
            "jpg", "jpeg" -> XlsxContract.IMAGE_FORMAT_JPG
            "webp" -> XlsxContract.IMAGE_FORMAT_WEBP
            else -> null
        }

        /** The extension of [name] without the dot, or null. zh-CN: [name] 不含点的扩展名, 没有时为 null. */
        fun extensionOf(name: String): String? {
            val dot = name.lastIndexOf('.')
            return if (dot <= 0 || dot == name.length - 1) null else name.substring(dot + 1)
        }

        private fun number(value: Double): String = if (value == Math.floor(value) && Math.abs(value) < 1e15) value.toLong().toString() else value.toString()

        private fun raw(value: Any?): String? = when (value) {
            null -> null
            is IntArray -> value.joinToString(",")
            is Array<*> -> value.joinToString(",") { it?.toString() ?: "" }
            is List<*> -> value.joinToString(",") { it?.toString() ?: "" }
            is Double -> number(value)
            is Float -> number(value.toDouble())
            else -> value.toString()
        }

        private val COLOR = Regex("#([0-9A-Fa-f]{6}|[0-9A-Fa-f]{8})")

        const val WHITE = 0xFFFFFFFF.toInt()

    }

}
