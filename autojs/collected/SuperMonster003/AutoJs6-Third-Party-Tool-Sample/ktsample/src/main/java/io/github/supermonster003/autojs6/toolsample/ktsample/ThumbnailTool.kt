package io.github.supermonster003.autojs6.toolsample.ktsample

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import org.autojs.plugin.tool.api.PluginToolCall
import org.autojs.plugin.tool.api.PluginToolErrorCodes
import org.autojs.plugin.tool.api.PluginToolException
import org.autojs.plugin.tool.api.PluginToolLimits
import org.autojs.plugin.tool.api.PluginToolResult
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import kotlin.math.roundToInt

/** `thumbnail` (write): scales an image parameter (a file or the screen) down and returns it as the file output `thumbnail`. */
object ThumbnailTool {

    fun run(call: PluginToolCall): PluginToolResult {
        val input = call.requireInput("image")
        // AutoJs6 fills in the defaults of catalog.json; the fallback only keeps the tool usable on its own.
        val maxSize = call.arguments.optInt("maxSize", 256)
        // Image inputs stay below the 8 MiB descriptor ceiling, so the bytes fit in memory and can be decoded twice.
        val bytes = input.readBytes(PluginToolLimits.MAX_DESCRIPTOR_BYTES.toLong())
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) unreadable()
        val options = BitmapFactory.Options().apply { inSampleSize = sampleSize(bounds.outWidth, bounds.outHeight, maxSize) }
        val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options) ?: unreadable()
        call.throwIfCancelled()

        val (width, height) = fit(bounds.outWidth, bounds.outHeight, maxSize)
        val result = JSONObject()
            .put("width", width)
            .put("height", height)
            .put("sourceWidth", bounds.outWidth)
            .put("sourceHeight", bounds.outHeight)
            .put("source", input.source)
        // Callers name the outputs they want; encoding a PNG nobody asked for would be wasted work.
        val png = if (call.wantsOutput("thumbnail")) {
            val scaled = Bitmap.createScaledBitmap(decoded, width, height, true)
            ByteArrayOutputStream().also { scaled.compress(Bitmap.CompressFormat.PNG, 100, it) }.toByteArray().also {
                if (scaled !== decoded) scaled.recycle()
                result.put("bytes", it.size)
            }
        } else {
            null
        }
        decoded.recycle()
        val summary = PluginToolResult(result).withText("${width}x$height thumbnail of a ${bounds.outWidth}x${bounds.outHeight} image")
        return png?.let { summary.withOutput("thumbnail", "image/png", it) } ?: summary
    }

    /** The size that fits [width] x [height] into [maxSize] on its longest side, keeping the aspect ratio; never larger. */
    fun fit(width: Int, height: Int, maxSize: Int): Pair<Int, Int> {
        val longest = maxOf(width, height)
        if (longest <= maxSize) return width to height
        val scale = maxSize.toDouble() / longest
        return maxOf(1, (width * scale).roundToInt()) to maxOf(1, (height * scale).roundToInt())
    }

    /** The largest power of two that still decodes at least [maxSize] pixels on the longest side. */
    fun sampleSize(width: Int, height: Int, maxSize: Int): Int {
        var size = 1
        while (maxOf(width, height) / (size * 2) >= maxSize) size *= 2
        return size
    }

    private fun unreadable(): Nothing = throw PluginToolException(PluginToolErrorCodes.INPUT_UNREADABLE, "the image could not be decoded")
}
