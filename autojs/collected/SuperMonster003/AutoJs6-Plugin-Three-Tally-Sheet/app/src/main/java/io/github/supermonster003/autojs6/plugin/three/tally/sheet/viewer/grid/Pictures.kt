package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import android.util.LruCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

/**
 * Decodes picture bytes at about the size they are drawn (roadmap D250): png, jpeg, gif (first frame) and bmp, with a
 * file header added to the bare DIB data of xls. Uses android.graphics only, for the grid and for drawing offscreen.
 * zh-CN: 按大约的绘制尺寸解码图片字节 (路线图 D250): png, jpeg, gif (第一帧) 与 bmp, xls 中不带文件头的 DIB 数据会补上文件头. 只使用
 * android.graphics, 供网格与离屏绘制使用.
 */
internal object PictureDecoder {

    /**
     * A decoded bitmap; [full] when no larger decode would give more detail (the source size or the pixel limit).
     * zh-CN: 解码得到的位图; [full] 表示更大的解码也不会更清晰 (已达源尺寸或像素上限).
     */
    class Decoded(val bitmap: Bitmap, val full: Boolean)

    /** At most this many pixels per bitmap (8 MiB in ARGB_8888). zh-CN: 每张位图至多这么多像素 (ARGB_8888 下 8 MiB). */
    const val MAX_PIXELS = 2_097_152

    /**
     * Decodes [bytes] in [format] to fill about [width] x [height] pixels, or null when they do not decode.
     * zh-CN: 把 [format] 格式的 [bytes] 解码为大约 [width] x [height] 像素, 无法解码时为 null.
     */
    fun decode(bytes: ByteArray, format: String?, width: Int, height: Int): Decoded? = try {
        val data = if (format == "dib" || format == "bmp") withBmpHeader(bytes) else bytes
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(data, 0, data.size, bounds)
        val sourceWidth = bounds.outWidth
        val sourceHeight = bounds.outHeight
        if (sourceWidth <= 0 || sourceHeight <= 0) {
            null
        } else {
            var targetWidth = min(width.coerceAtLeast(1), sourceWidth)
            var targetHeight = min(height.coerceAtLeast(1), sourceHeight)
            var full = targetWidth == sourceWidth && targetHeight == sourceHeight
            val pixels = targetWidth.toLong() * targetHeight
            if (pixels > MAX_PIXELS) {
                val scale = sqrt(MAX_PIXELS.toDouble() / pixels)
                targetWidth = (targetWidth * scale).toInt().coerceAtLeast(1)
                targetHeight = (targetHeight * scale).toInt().coerceAtLeast(1)
                full = true
            }
            var sample = 1
            while (sourceWidth / (sample * 2) >= targetWidth && sourceHeight / (sample * 2) >= targetHeight) sample *= 2
            val options = BitmapFactory.Options().apply { inSampleSize = sample }
            val decoded = BitmapFactory.decodeByteArray(data, 0, data.size, options)
            when {
                decoded == null -> null
                decoded.width.toLong() * decoded.height > targetWidth.toLong() * targetHeight * SCALE_ABOVE -> {
                    val scaled = Bitmap.createScaledBitmap(decoded, targetWidth, targetHeight, true)
                    if (scaled !== decoded) decoded.recycle()
                    Decoded(scaled, full)
                }
                else -> Decoded(decoded, full)
            }
        }
    } catch (e: OutOfMemoryError) {
        // One picture too large for the heap shows its placeholder instead. zh-CN: 堆容纳不下的单张图片改为显示占位框.
        Log.w(TAG, "picture too large", e)
        null
    } catch (e: RuntimeException) {
        Log.w(TAG, "picture failed", e)
        null
    }

    /**
     * Adds the 14-byte BITMAPFILEHEADER that DIB data stored in xls lacks; data with one already is returned as is.
     * zh-CN: 为 xls 中存储的 DIB 数据补上缺少的 14 字节 BITMAPFILEHEADER; 已带文件头的数据原样返回.
     */
    fun withBmpHeader(bytes: ByteArray): ByteArray {
        if (bytes.size >= 2 && bytes[0] == 'B'.code.toByte() && bytes[1] == 'M'.code.toByte()) return bytes
        if (bytes.size < 12) return bytes
        val infoSize = int32(bytes, 0)
        val colors: Int
        val entry: Int
        var masks = 0
        if (infoSize == CORE_HEADER) {
            val bits = int16(bytes, 10)
            colors = if (bits in 1..8) 1 shl bits else 0
            entry = 3
        } else {
            if (bytes.size < 36 || infoSize < CORE_HEADER) return bytes
            val bits = int16(bytes, 14)
            val compression = int32(bytes, 16)
            val used = int32(bytes, 32)
            colors = if (used in 1..256) used else if (bits in 1..8) 1 shl bits else 0
            entry = 4
            if (compression == BI_BITFIELDS && infoSize == INFO_HEADER) masks = 12
        }
        val offset = FILE_HEADER + infoSize + masks + colors * entry
        val size = FILE_HEADER + bytes.size
        val out = ByteArray(size)
        out[0] = 'B'.code.toByte()
        out[1] = 'M'.code.toByte()
        putInt32(out, 2, size)
        putInt32(out, 10, offset)
        System.arraycopy(bytes, 0, out, FILE_HEADER, bytes.size)
        return out
    }

    private fun int16(b: ByteArray, at: Int): Int = (b[at].toInt() and 0xFF) or ((b[at + 1].toInt() and 0xFF) shl 8)

    private fun int32(b: ByteArray, at: Int): Int = int16(b, at) or (int16(b, at + 2) shl 16)

    private fun putInt32(b: ByteArray, at: Int, value: Int) {
        for (i in 0 until 4) b[at + i] = (value ushr (8 * i)).toByte()
    }

    private const val TAG = "TallyPictures"

    /** A decode with more pixels than this times the target is scaled down to it. zh-CN: 像素数超过目标这么多倍的解码结果会缩放到目标尺寸. */
    private const val SCALE_ABOVE = 1.5

    private const val FILE_HEADER = 14

    private const val CORE_HEADER = 12

    private const val INFO_HEADER = 40

    private const val BI_BITFIELDS = 3

}

/**
 * The pictures of the open document for the grid (roadmap D250): an LRU of decoded bitmaps within [maxBytes] (32 MiB),
 * filled in the background one picture at a time, so at most one picture's bytes are in memory besides the cache. The
 * grid asks while drawing and calls [flush] after each frame; requests for pictures no longer on screen are dropped.
 * [load] reads and decodes one picture off the main thread and answers on the main thread; [changed] redraws the grid.
 * Main thread only.
 * zh-CN: 已打开文档供网格使用的图片 (路线图 D250): 已解码位图的 LRU, 总量不超过 [maxBytes] (32 MiB), 在后台逐张填充, 因此缓存之外至多只有一张
 * 图片的字节在内存中. 网格在绘制时请求, 每帧之后调用 [flush]; 已不在屏幕上的图片请求会被丢弃. [load] 在主线程之外读取并解码一张图片, 并在主线程
 * 上回答; [changed] 使网格重绘. 只在主线程使用.
 */
internal class PictureCache(
    private val load: (float: SheetFloat, width: Int, height: Int, done: (PictureDecoder.Decoded?) -> Unit) -> Unit,
    private val changed: () -> Unit,
    maxBytes: Int = MAX_BYTES,
) : FloatPictures {

    private class Entry(val bitmap: Bitmap, val full: Boolean)

    private class Request(val float: SheetFloat, val width: Int, val height: Int)

    private val entries = object : LruCache<String, Entry>(maxBytes) {
        override fun sizeOf(key: String, value: Entry): Int = value.bitmap.allocationByteCount
    }

    private val failures = HashSet<String>()

    private val pending = LinkedHashMap<String, Request>()

    /** The largest size each picture was drawn at in this frame. zh-CN: 本帧中每张图片绘制时的最大尺寸. */
    private val drawn = HashMap<String, Request>()

    private var epoch = 0

    /** The picture loading now. zh-CN: 正在加载的图片. */
    private var loading: String? = null

    /** Bytes the cached bitmaps take. zh-CN: 已缓存位图占用的字节数. */
    val size: Int get() = entries.size()

    /** Pictures decoded since the last [clear], for tests. zh-CN: 自上次 [clear] 以来解码的图片数, 供测试使用. */
    var decodes = 0
        private set

    /** Whether no picture is waiting or loading, for tests. zh-CN: 是否没有等待或正在加载的图片, 供测试使用. */
    val idle: Boolean get() = loading == null && pending.isEmpty()

    /**
     * The cached bitmap of [float] in any size; whether it suits the sizes drawn is decided in [flush], so a picture
     * shown twice at different sizes is decoded once for the larger.
     * zh-CN: [float] 已缓存的任意尺寸位图; 是否适合所绘制的尺寸在 [flush] 中判断, 因此以不同尺寸显示两次的图片只按较大的尺寸解码一次.
     */
    override fun bitmap(float: SheetFloat, width: Int, height: Int): Bitmap? {
        val key = keyOf(float)
        val seen = drawn[key]
        if (seen == null || seen.width < width || seen.height < height) {
            drawn[key] = Request(float, max(width, seen?.width ?: 0), max(height, seen?.height ?: 0))
        }
        return entries.get(key)?.bitmap
    }

    override fun failed(float: SheetFloat): Boolean = keyOf(float) in failures

    /** Starts loading the pictures the last frame asked for. zh-CN: 开始加载上一帧请求的图片. */
    fun flush() {
        if (drawn.isEmpty() && pending.isEmpty()) return
        for ((key, request) in drawn) {
            val entry = entries.get(key)
            when {
                key == loading -> Unit
                entry != null && suits(entry, request.width, request.height) -> pending.remove(key)
                entry == null && key in failures -> Unit
                else -> pending[key] = request
            }
        }
        pending.keys.retainAll(drawn.keys)
        drawn.clear()
        next()
    }

    /** Forgets every bitmap, for another document or sheet. zh-CN: 丢弃全部位图, 用于其他文档或工作表. */
    fun clear() {
        epoch++
        loading = null
        entries.evictAll()
        failures.clear()
        pending.clear()
        drawn.clear()
        decodes = 0
    }

    private fun next() {
        if (loading != null) return
        val iterator = pending.entries.iterator()
        if (!iterator.hasNext()) return
        val (key, request) = iterator.next()
        iterator.remove()
        loading = key
        val started = epoch
        load(request.float, request.width, request.height) { decoded ->
            if (started != epoch) return@load
            loading = null
            decodes++
            if (decoded != null) {
                entries.put(key, Entry(decoded.bitmap, decoded.full))
            } else if (entries.get(key) == null) {
                failures += key
            }
            changed()
            next()
        }
    }

    /**
     * A cached bitmap suits a size it can fill without looking soft (unless it is [Entry.full]) and without wasting
     * memory on more than twice the pixels in each direction.
     * zh-CN: 缓存的位图适合某个尺寸, 条件是填充时不显得模糊 (除非已是 [Entry.full]), 且两个方向都不超过两倍像素以免浪费内存.
     */
    private fun suits(entry: Entry, width: Int, height: Int): Boolean {
        val bitmap = entry.bitmap
        val small = !entry.full && (bitmap.width < width * MIN_RATIO || bitmap.height < height * MIN_RATIO)
        val large = bitmap.width > max(width, 1) * MAX_RATIO && bitmap.height > max(height, 1) * MAX_RATIO
        return !small && !large
    }

    private fun keyOf(float: SheetFloat): String = float.picture ?: "#${float.index}"

    companion object {

        /** The cache limit of roadmap D250. zh-CN: 路线图 D250 的缓存上限. */
        const val MAX_BYTES = 32 * 1024 * 1024

        private const val MIN_RATIO = 0.75f

        private const val MAX_RATIO = 2f

    }

}
