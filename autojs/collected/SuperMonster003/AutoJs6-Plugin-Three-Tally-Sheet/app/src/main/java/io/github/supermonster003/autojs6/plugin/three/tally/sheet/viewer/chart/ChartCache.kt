package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.Log
import android.util.LruCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.FloatCharts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.RejectedExecutionException
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * The drawn charts of the open sheet for the float layer (roadmap P8.5): bitmaps rendered by [ChartRenderer] on a
 * thread of their own, kept in an LRU within [maxBytes] (an eighth of the heap limit, 24 - 96 MiB; see [budget]), so
 * scrolling only copies bitmaps; each new bitmap is uploaded to the GPU before it is first drawn. A chart is drawn
 * again when its size changes or its model is replaced by one with other content (an edit reopens the sheet with new
 * models; a chart whose model is equal keeps its bitmap); meanwhile the old bitmap is shown stretched, and before the first one the float layer shows its placeholder. [post] runs a block on
 * the main thread; [changed] redraws the grid. Main thread only, apart from the renders.
 * zh-CN: 已打开工作表中供浮动层使用的已绘制图表 (路线图 P8.5): 由 [ChartRenderer] 在专用线程上渲染的位图, 保存在总量不超过 [maxBytes]
 * (堆上限的八分之一, 24 - 96 MiB; 见 [budget]) 的 LRU 中, 因此滚动时只复制位图; 新位图在第一次绘制前先上传到 GPU. 图表尺寸变化或模型被替换为内容不同的模型 (编辑后重新打开工作表会得到新模型; 模型相等的图表沿用原位图) 时重新绘制; 期间拉伸显示旧位图,
 * 第一张位图出来之前浮动层显示占位框. [post] 在主线程上运行代码块; [changed] 使网格重绘. 除渲染外只在主线程使用.
 */
internal class ChartCache(
    private val density: Float,
    private val post: (() -> Unit) -> Unit,
    private val changed: () -> Unit,
    maxBytes: Int = budget(Runtime.getRuntime().maxMemory()),
) : FloatCharts {

    private class Entry(var model: ChartModel, val width: Int, val height: Int, val bitmap: Bitmap)

    private val entries = object : LruCache<Int, Entry>(maxBytes) {
        override fun sizeOf(key: Int, value: Entry): Int = value.bitmap.allocationByteCount
    }

    /** Models that failed to render at a size, so they are not tried again every frame. zh-CN: 在某尺寸下渲染失败的模型, 避免每帧重试. */
    private val failures = HashMap<Int, Triple<ChartModel, Int, Int>>()

    /** What is being rendered for each chart. zh-CN: 每个图表正在渲染的内容. */
    private val pending = HashMap<Int, Triple<ChartModel, Int, Int>>()

    private val executor: ExecutorService = Executors.newSingleThreadExecutor { runnable -> Thread(runnable, "tally-charts").apply { isDaemon = true } }

    private val paint = Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG)

    private val target = RectF()

    private var epoch = 0

    /** Bytes the cached bitmaps take. zh-CN: 已缓存位图占用的字节数. */
    val size: Int get() = entries.size()

    /** Charts rendered since the last [clear], for tests. zh-CN: 自上次 [clear] 以来渲染的图表数, 供测试使用. */
    var renders = 0
        private set

    /** Whether no chart is being rendered, for tests. zh-CN: 是否没有正在渲染的图表, 供测试使用. */
    val idle: Boolean get() = pending.isEmpty()

    override fun draw(canvas: Canvas, float: SheetFloat, left: Float, top: Float, right: Float, bottom: Float): Boolean {
        val model = float.chart as? ChartModel ?: return false
        val width = (right - left).roundToInt()
        val height = (bottom - top).roundToInt()
        if (width <= 0 || height <= 0) return true
        val key = float.index
        val entry = entries.get(key)
        // An equal model of a reopened sheet keeps the bitmap; only charts whose content changed are drawn again.
        // zh-CN: 重新打开工作表得到的相等模型沿用原位图; 只有内容变了的图表重新绘制.
        if (entry != null && entry.model !== model && entry.model == model) entry.model = model
        if (entry == null || entry.model !== model || abs(entry.width - width) > 1 || abs(entry.height - height) > 1) request(key, model, width, height)
        if (entry == null) return false
        target.set(left, top, right, bottom)
        canvas.drawBitmap(entry.bitmap, null, target, paint)
        return true
    }

    /** Forgets every bitmap, for another document or sheet. zh-CN: 丢弃全部位图, 用于其他文档或工作表. */
    fun clear() {
        epoch++
        entries.evictAll()
        failures.clear()
        pending.clear()
        renders = 0
    }

    /** Stops the render thread when the document closes. zh-CN: 文档关闭时停止渲染线程. */
    fun shutdown() {
        clear()
        executor.shutdownNow()
    }

    private fun request(key: Int, model: ChartModel, width: Int, height: Int) {
        val wanted = Triple(model, width, height)
        val busy = pending[key]
        if (busy != null && busy.first === model && busy.second == width && busy.third == height) return
        val failed = failures[key]
        if (failed != null && failed.first === model && failed.second == width && failed.third == height) return
        // A render already running for another size finishes first and asks again. zh-CN: 正在按其他尺寸渲染时先等其完成, 之后再请求.
        if (busy != null) return
        pending[key] = wanted
        val started = epoch
        val pixels = width.toLong() * height
        val scale = if (pixels > MAX_PIXELS) sqrt(MAX_PIXELS.toDouble() / pixels).toFloat() else 1f
        try {
            executor.execute {
                val bitmap = try {
                    ChartRenderer(density * scale).render(model, (width * scale).roundToInt(), (height * scale).roundToInt())
                } catch (e: OutOfMemoryError) {
                    Log.w(TAG, "chart too large", e)
                    null
                } catch (e: RuntimeException) {
                    Log.w(TAG, "chart failed", e)
                    null
                }
                post {
                    if (started != epoch) return@post
                    pending.remove(key)
                    renders++
                    if (bitmap != null) {
                        // Uploaded on the render thread between frames, not in the frame that first draws it.
                        // zh-CN: 在帧与帧之间由 RenderThread 上传, 而不是在第一次绘制它的那一帧里.
                        bitmap.prepareToDraw()
                        entries.put(key, Entry(model, width, height, bitmap))
                        failures.remove(key)
                    } else {
                        failures[key] = wanted
                    }
                    changed()
                }
            }
        } catch (_: RejectedExecutionException) {
            pending.remove(key)
        }
    }

    companion object {

        private const val TAG = "TallyCharts"

        /** The least cache limit. zh-CN: 缓存上限的最小值. */
        const val MAX_BYTES = 24 * 1024 * 1024

        /** The greatest cache limit. zh-CN: 缓存上限的最大值. */
        const val MAX_BUDGET = 96 * 1024 * 1024

        /**
         * The cache limit for a heap limit of [maxMemory] bytes: an eighth of it within [MAX_BYTES] - [MAX_BUDGET], so
         * that twenty charts of six columns by fourteen rows fit at 420 dpi with the large heap of the plugin (576 MiB,
         * 72 MiB here; such a chart takes about 1.8 MiB, so 24 MiB held only thirteen of them).
         * zh-CN: 堆上限为 [maxMemory] 字节时的缓存上限: 其八分之一, 限制在 [MAX_BYTES] - [MAX_BUDGET] 之间, 使插件的大堆 (576 MiB, 此时为
         * 72 MiB) 在 420 dpi 下能放下二十个六列十四行的图表 (每个约 1.8 MiB, 24 MiB 只放得下十三个).
         */
        fun budget(maxMemory: Long): Int = (maxMemory / 8).coerceIn(MAX_BYTES.toLong(), MAX_BUDGET.toLong()).toInt()

        /** At most this many pixels per chart bitmap (8 MiB in ARGB_8888); larger charts are stretched. zh-CN: 每张图表位图至多这么多像素 (ARGB_8888 下 8 MiB); 更大的图表拉伸显示. */
        const val MAX_PIXELS = 2_097_152

    }

}
