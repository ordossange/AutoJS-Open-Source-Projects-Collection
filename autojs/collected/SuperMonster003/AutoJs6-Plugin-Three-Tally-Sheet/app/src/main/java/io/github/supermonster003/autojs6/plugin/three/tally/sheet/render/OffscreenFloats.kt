package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart.ChartRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.FloatCharts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.FloatPictures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PictureDecoder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetContent
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import java.io.Closeable
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * The warnings of the objects a render could not draw (`RENDER_PLACEHOLDER`, the `CHART_UNSUPPORTED_TYPE` of a chart
 * model), one per object, in the order they were met.
 * zh-CN: 渲染无法绘制的对象的警告 (`RENDER_PLACEHOLDER`, 以及图表模型的 `CHART_UNSUPPORTED_TYPE`), 每个对象一条, 按遇到的顺序.
 */
internal class RenderWarnings(private val sheet: String) {

    private val seen = HashSet<String>()

    val list = ArrayList<String>()

    fun add(warning: String?) {
        if (warning != null && seen.add(warning)) list += warning
    }

    /** A placeholder drawn for [float] because of [why]. zh-CN: 因 [why] 为 [float] 画了占位框. */
    fun placeholder(float: SheetFloat, why: String) {
        val kind = if (float.kind == FloatKind.PICTURE) "picture" else "chart"
        add(XlsxWarningCodes.encode(XlsxWarningCodes.RENDER_PLACEHOLDER, "$kind ${float.index}${float.name?.let { " \"$it\"" } ?: ""} on sheet \"$sheet\": $why"))
    }

    /**
     * The placeholders known before drawing: pictures the viewer does not decode (emf, wmf, tiff, svg ...), charts
     * without a model and unsupported chart types.
     * zh-CN: 绘制前即可确定的占位框: 查看器不解码的图片 (emf, wmf, tiff, svg 等), 没有模型的图表, 以及不受支持的图表类型.
     */
    fun known(float: SheetFloat) {
        when (float.kind) {
            FloatKind.PICTURE -> if (!float.decodable) placeholder(float, "${float.format ?: "unknown"} pictures are not drawn")
            FloatKind.CHART -> when (val model = float.chart) {
                is ChartModel -> if (!model.supported) {
                    add(model.warning(sheet))
                    placeholder(float, "the chart type is not supported")
                }
                else -> placeholder(float, "the chart could not be read")
            }
        }
    }

}

/**
 * Pictures for an offscreen render (roadmap P10.1): decoded at once on the calling thread as `PictureCache` decodes
 * them (`PictureDecoder`, about the size drawn, the larger of two sizes), so a render needs no frame loop. Bitmaps
 * beyond [maxBytes] are recycled oldest first; a failed picture keeps the viewer's placeholder and warns.
 * zh-CN: 离屏渲染使用的图片 (路线图 P10.1): 在调用线程上立即解码, 解码方式同 `PictureCache` (`PictureDecoder`, 约为绘制尺寸, 两个尺寸取较大者),
 * 因此渲染不需要帧循环. 超过 [maxBytes] 时从最旧的位图开始回收; 解码失败的图片沿用查看器的占位框并给出警告.
 */
internal class OffscreenPictures(
    private val content: SheetContent,
    private val warnings: RenderWarnings,
    private val maxBytes: Long = MAX_BYTES,
) : FloatPictures, Closeable {

    private class Entry(val bitmap: Bitmap, val width: Int, val height: Int, val full: Boolean)

    private val entries = LinkedHashMap<String, Entry>(16, 0.75f, true)

    private val failures = HashSet<String>()

    private var bytes = 0L

    override fun bitmap(float: SheetFloat, width: Int, height: Int): Bitmap? {
        val key = keyOf(float)
        if (key in failures) return null
        val entry = entries[key]
        if (entry != null && (entry.full || (entry.width >= width && entry.height >= height))) return entry.bitmap
        val w = max(width, entry?.width ?: 0)
        val h = max(height, entry?.height ?: 0)
        val decoded = try {
            content.pictureData(float)?.let { PictureDecoder.decode(it, float.format, w, h) }
        } catch (e: OutOfMemoryError) {
            null
        }
        if (decoded == null) {
            if (entry != null) return entry.bitmap
            failures += key
            warnings.placeholder(float, "the ${float.format ?: "unknown"} picture does not decode")
            return null
        }
        entry?.let { remove(key, it) }
        val next = Entry(decoded.bitmap, w, h, decoded.full)
        entries[key] = next
        bytes += next.bitmap.allocationByteCount
        trim(next)
        return next.bitmap
    }

    override fun failed(float: SheetFloat): Boolean = keyOf(float) in failures

    private fun trim(keep: Entry) {
        val iterator = entries.entries.iterator()
        while (bytes > maxBytes && iterator.hasNext()) {
            val (_, entry) = iterator.next()
            if (entry === keep) continue
            iterator.remove()
            bytes -= entry.bitmap.allocationByteCount
            entry.bitmap.recycle()
        }
    }

    private fun remove(key: String, entry: Entry) {
        entries.remove(key)
        bytes -= entry.bitmap.allocationByteCount
        entry.bitmap.recycle()
    }

    override fun close() {
        for (entry in entries.values) entry.bitmap.recycle()
        entries.clear()
        bytes = 0
    }

    companion object {

        /** Decoded pictures kept between pages. zh-CN: 各页之间保留的已解码图片字节数. */
        const val MAX_BYTES = 32L * 1024 * 1024

        /** Pictures that share data share a bitmap, as in `PictureCache`. zh-CN: 与 `PictureCache` 一样, 共享数据的图片共享位图. */
        fun keyOf(float: SheetFloat): String = float.picture ?: "#${float.index}"

    }

}

/**
 * Charts for an offscreen render (roadmap P10.1): drawn at once as `ChartCache` draws them (a `ChartRenderer` bitmap
 * of the drawn size, scaled down to at most [MAX_PIXELS] and stretched back), never through the viewer's caches. A
 * chart that fails keeps the placeholder and warns.
 * zh-CN: 离屏渲染使用的图表 (路线图 P10.1): 立即绘制, 方式同 `ChartCache` (按绘制尺寸由 `ChartRenderer` 生成位图, 超过 [MAX_PIXELS] 时缩小后再拉伸),
 * 从不经过查看器的缓存. 绘制失败的图表保留占位框并给出警告.
 */
internal class OffscreenCharts(private val density: Float, private val warnings: RenderWarnings) : FloatCharts {

    private val paint = Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG)

    private val target = RectF()

    private val failures = HashSet<Int>()

    override fun draw(canvas: Canvas, float: SheetFloat, left: Float, top: Float, right: Float, bottom: Float): Boolean {
        val model = float.chart as? ChartModel ?: return false
        val width = (right - left).roundToInt()
        val height = (bottom - top).roundToInt()
        if (width <= 0 || height <= 0) return true
        if (float.index in failures) return false
        val pixels = width.toLong() * height
        val scale = if (pixels > MAX_PIXELS) sqrt(MAX_PIXELS.toDouble() / pixels).toFloat() else 1f
        val bitmap = try {
            ChartRenderer(density * scale).render(model, (width * scale).roundToInt(), (height * scale).roundToInt())
        } catch (e: OutOfMemoryError) {
            null
        } catch (e: RuntimeException) {
            null
        }
        if (bitmap == null) {
            failures += float.index
            warnings.placeholder(float, "the chart could not be drawn")
            return false
        }
        try {
            target.set(left, top, right, bottom)
            canvas.drawBitmap(bitmap, null, target, paint)
        } finally {
            bitmap.recycle()
        }
        return true
    }

    companion object {

        /** As `ChartCache.MAX_PIXELS`. zh-CN: 与 `ChartCache.MAX_PIXELS` 相同. */
        const val MAX_PIXELS = 2_097_152

    }

}
