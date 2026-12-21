package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.graphics.Paint
import android.graphics.Typeface
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.TextMeasurer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.TextMeasurers
import java.util.concurrent.ConcurrentHashMap

/**
 * Measures text with `android.graphics.Paint` for `autoWidth` (roadmap D28). A font the device lacks (Calibri, SimSun)
 * falls back to the system default of the same style, so widths follow what the viewer draws on this device.
 * zh-CN: 用 `android.graphics.Paint` 为 `autoWidth` 测量文字 (路线图 D28). 设备缺少的字体 (Calibri, 宋体) 回落到同样式的系统默认字体,
 * 因此宽度与查看器在本机上绘制的一致.
 */
internal object PaintTextMeasurer : TextMeasurer {

    private val paints = object : ThreadLocal<Paint>() {
        override fun initialValue(): Paint = Paint(Paint.ANTI_ALIAS_FLAG)
    }

    private val typefaces = ConcurrentHashMap<String, Typeface>()

    /** Font names held at most; workbooks rarely use more than a few. zh-CN: 至多缓存的字体名数; 工作簿很少用到多于几种字体. */
    private const val MAX_TYPEFACES = 64

    override fun width(text: String, font: String, points: Double, bold: Boolean, italic: Boolean): Float {
        val style = when {
            bold && italic -> Typeface.BOLD_ITALIC
            bold -> Typeface.BOLD
            italic -> Typeface.ITALIC
            else -> Typeface.NORMAL
        }
        if (typefaces.size > MAX_TYPEFACES) typefaces.clear()
        val paint = paints.get()!!
        paint.typeface = typefaces.getOrPut("$font|$style") { Typeface.create(font, style) }
        paint.textSize = (points * TextMeasurers.PIXELS_PER_POINT).toFloat()
        return paint.measureText(text)
    }

}
