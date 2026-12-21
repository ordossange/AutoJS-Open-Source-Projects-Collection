package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.text.TextPaint
import android.text.TextUtils
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat

/**
 * Bitmaps of pictures for the float layer. The grid asks a cache that loads them in the background and answers null
 * meanwhile; drawing offscreen (render to image, roadmap P10) answers with a bitmap decoded at once.
 * zh-CN: 浮动层所用的图片位图. 网格向后台加载的缓存请求, 加载期间得到 null; 离屏绘制 (渲染为图片, 路线图 P10) 当场解码并返回位图.
 */
internal fun interface FloatPictures {

    /**
     * The bitmap of picture [float] to fill a [width] x [height] pixel rectangle, or null while it loads.
     * zh-CN: 填满 [width] x [height] 像素矩形的图片 [float] 位图, 加载期间为 null.
     */
    fun bitmap(float: SheetFloat, width: Int, height: Int): Bitmap?

    /** Whether picture [float] failed to decode, so its placeholder names the format. zh-CN: 图片 [float] 是否解码失败, 失败时占位框标出格式. */
    fun failed(float: SheetFloat): Boolean = false

}

/**
 * Draws charts into the float layer (roadmap P8.5); false leaves the chart to the placeholder.
 * zh-CN: 在浮动层中绘制图表 (路线图 P8.5); 返回 false 时由占位框代替.
 */
internal fun interface FloatCharts {

    fun draw(canvas: Canvas, float: SheetFloat, left: Float, top: Float, right: Float, bottom: Float): Boolean

}

/**
 * The float layer (roadmap D250): pictures and charts above the cells, below the headers and freeze lines, clipped to
 * one pane at a time. Uses android.graphics only, so render to image (roadmap P10) and the editor draw the same layer
 * offscreen.
 * zh-CN: 浮动层 (路线图 D250): 图片与图表位于单元格之上, 标题栏与冻结线之下, 每次裁剪到一个窗格. 只使用 android.graphics, 渲染为图片
 * (路线图 P10) 与编辑器在离屏时绘制同一层.
 */
internal class FloatPainter(private val density: Float) {

    private val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG)

    private val fillPaint = Paint()

    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }

    // `TextPaint` has a public `density` field of its own, so the size is computed outside `apply`.
    // zh-CN: `TextPaint` 自带公开字段 `density`, 所以字号在 `apply` 之外计算.
    private val labelPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).also {
        it.color = LABEL
        it.textSize = LABEL_SIZE * density
        it.textAlign = Paint.Align.CENTER
    }

    private val rect = RectF()

    /**
     * Draws the [floats] that meet the clip rectangle [clipLeft] .. [clipBottom] (screen pixels), moved by [dx], [dy]
     * from content to screen; [selected] (a [SheetFloat.index]) gets a selection outline.
     * zh-CN: 绘制与裁剪矩形 [clipLeft] .. [clipBottom] (屏幕像素) 相交的 [floats], 以 [dx], [dy] 从内容坐标移到屏幕坐标; [selected]
     * (一个 [SheetFloat.index]) 带选中轮廓.
     */
    fun draw(
        canvas: Canvas, floats: List<PlacedFloat>, clipLeft: Float, clipTop: Float, clipRight: Float, clipBottom: Float,
        dx: Double, dy: Double, pictures: FloatPictures?, charts: FloatCharts? = null, selected: Int? = null,
    ) {
        if (floats.isEmpty() || clipRight <= clipLeft || clipBottom <= clipTop) return
        val l = clipLeft - dx
        val t = clipTop - dy
        val r = clipRight - dx
        val b = clipBottom - dy
        var saved = false
        for (placed in floats) {
            if (!placed.intersects(l, t, r, b)) continue
            if (!saved) {
                canvas.save()
                canvas.clipRect(clipLeft, clipTop, clipRight, clipBottom)
                saved = true
            }
            val left = (placed.left + dx).toFloat()
            val top = (placed.top + dy).toFloat()
            val right = (placed.right + dx).toFloat()
            val bottom = (placed.bottom + dy).toFloat()
            one(canvas, placed.float, left, top, right, bottom, pictures, charts)
            if (placed.float.index == selected) outline(canvas, left, top, right, bottom)
        }
        if (saved) canvas.restore()
    }

    /** Draws one float at a screen rectangle. zh-CN: 在屏幕矩形处绘制一个浮动对象. */
    fun one(canvas: Canvas, float: SheetFloat, left: Float, top: Float, right: Float, bottom: Float, pictures: FloatPictures?, charts: FloatCharts?) {
        if (right - left < 1f || bottom - top < 1f) return
        when (float.kind) {
            FloatKind.PICTURE -> {
                val bitmap = if (float.decodable && pictures != null) {
                    pictures.bitmap(float, (right - left).toInt().coerceAtLeast(1), (bottom - top).toInt().coerceAtLeast(1))
                } else {
                    null
                }
                if (bitmap != null && !bitmap.isRecycled) {
                    rect.set(left, top, right, bottom)
                    canvas.drawBitmap(bitmap, null, rect, bitmapPaint)
                } else {
                    val label = if (!float.decodable || pictures?.failed(float) == true) (float.format ?: "?").uppercase() else null
                    placeholder(canvas, left, top, right, bottom, label, PICTURE_FILL)
                }
            }
            FloatKind.CHART -> {
                if (charts?.draw(canvas, float, left, top, right, bottom) != true) {
                    placeholder(canvas, left, top, right, bottom, float.title ?: float.name ?: CHART_LABEL, CHART_FILL)
                }
            }
        }
    }

    private fun placeholder(canvas: Canvas, left: Float, top: Float, right: Float, bottom: Float, label: String?, fill: Int) {
        fillPaint.color = fill
        canvas.drawRect(left, top, right, bottom, fillPaint)
        linePaint.color = PLACEHOLDER_LINE
        linePaint.strokeWidth = density
        val inset = density / 2
        canvas.drawRect(left + inset, top + inset, right - inset, bottom - inset, linePaint)
        if (label.isNullOrEmpty()) return
        val width = right - left - 2 * LABEL_PADDING * density
        if (width <= 0f || bottom - top < labelPaint.textSize) return
        val text = TextUtils.ellipsize(label, labelPaint, width, TextUtils.TruncateAt.END).toString()
        val baseline = (top + bottom) / 2 - (labelPaint.ascent() + labelPaint.descent()) / 2
        canvas.drawText(text, (left + right) / 2, baseline, labelPaint)
    }

    private fun outline(canvas: Canvas, left: Float, top: Float, right: Float, bottom: Float) {
        linePaint.color = GridPainter.SELECTION
        linePaint.strokeWidth = OUTLINE * density
        canvas.drawRect(left, top, right, bottom, linePaint)
        val half = HANDLE * density / 2
        for (x in floatArrayOf(left, (left + right) / 2, right)) {
            for (y in floatArrayOf(top, (top + bottom) / 2, bottom)) {
                if (x == (left + right) / 2 && y == (top + bottom) / 2) continue
                fillPaint.color = HANDLE_FILL
                canvas.drawRect(x - half, y - half, x + half, y + half, fillPaint)
                linePaint.strokeWidth = density
                canvas.drawRect(x - half, y - half, x + half, y + half, linePaint)
            }
        }
    }

    companion object {

        private const val PICTURE_FILL = 0xFFF1F3F4.toInt()

        private const val CHART_FILL = 0xFFFFFFFF.toInt()

        private const val PLACEHOLDER_LINE = 0xFFDADCE0.toInt()

        private const val LABEL = 0xFF5F6368.toInt()

        private const val HANDLE_FILL = 0xFFFFFFFF.toInt()

        private const val LABEL_SIZE = 12f

        private const val LABEL_PADDING = 4f

        private const val OUTLINE = 2f

        private const val HANDLE = 7f

        /** Shown on a chart placeholder without a title or name; not translated, like a format name. zh-CN: 无标题与名称的图表占位框所示文字; 与格式名一样不翻译. */
        private const val CHART_LABEL = "Chart"

    }

}
