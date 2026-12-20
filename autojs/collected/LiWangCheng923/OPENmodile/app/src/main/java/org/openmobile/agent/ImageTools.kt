/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.net.Uri
import android.util.Base64
import kotlinx.coroutines.ensureActive
import java.io.ByteArrayOutputStream
import kotlin.coroutines.coroutineContext
import kotlin.math.max
import kotlin.math.roundToInt

data class PhotoAttachment(val jpeg: ByteArray, val width: Int, val height: Int) {
    fun dataUrl(): String = "data:image/jpeg;base64," + Base64.encodeToString(jpeg, Base64.NO_WRAP)
}
data class GeneratedPicture(val png: ByteArray, val width: Int, val height: Int)

object ImageTools {
    // The user explicitly chooses a single image. Do not retain its URI or EXIF metadata.
    suspend fun prepare(ctx: Context, uri: Uri): PhotoAttachment {
        val data = ctx.contentResolver.openInputStream(uri)?.use { input ->
            val out = ByteArrayOutputStream()
            val buf = ByteArray(65536)
            while (true) {
                coroutineContext.ensureActive()
                val n = input.read(buf)
                if (n < 0) break
                if (n == 0) continue
                require(out.size() + n <= 20 * 1024 * 1024) { "请选择小于 20 MB 的静态图片" }
                out.write(buf, 0, n)
            }
            out.toByteArray()
        } ?: error("无法读取图片")
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(data, 0, data.size, options)
        val w = options.outWidth; val h = options.outHeight
        require(w > 0 && h > 0 && w.toLong() * h <= 60_000_000L) { "图片无法解码或尺寸过大" }
        var sample = 1
        while (max(w, h) / sample > 3200) sample *= 2
        val bitmap = BitmapFactory.decodeByteArray(data, 0, data.size, BitmapFactory.Options().apply { inSampleSize = sample })
            ?: error("无法解码图片")
        val aspect = minOf(1.0, 1600.0 / max(bitmap.width, bitmap.height))
        val bw = max(1, (bitmap.width * aspect).roundToInt())
        val bh = max(1, (bitmap.height * aspect).roundToInt())
        val scaled = Bitmap.createScaledBitmap(bitmap, bw, bh, true)
        val flat = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888)
        try {
            Canvas(flat).apply { drawColor(Color.WHITE); drawBitmap(scaled, 0f, 0f, null) }
            val bytes = ByteArrayOutputStream()
            check(flat.compress(Bitmap.CompressFormat.JPEG, 84, bytes)) { "图片编码失败" }
            require(bytes.size() <= 3 * 1024 * 1024) { "压缩后图片仍过大" }
            return PhotoAttachment(bytes.toByteArray(), bw, bh)
        } finally {
            flat.recycle()
            if (scaled !== bitmap) scaled.recycle()
            bitmap.recycle()
        }
    }

    fun prepareCameraPreview(bitmap: Bitmap): PhotoAttachment {
        val ratio = minOf(1.0, 1600.0 / max(bitmap.width, bitmap.height))
        val w = max(1, (bitmap.width * ratio).roundToInt())
        val h = max(1, (bitmap.height * ratio).roundToInt())
        val scaled = Bitmap.createScaledBitmap(bitmap, w, h, true)
        val out = ByteArrayOutputStream()
        try {
            check(scaled.compress(Bitmap.CompressFormat.JPEG, 84, out))
            require(out.size() <= 3 * 1024 * 1024)
            return PhotoAttachment(out.toByteArray(), w, h)
        } finally { if (scaled !== bitmap) scaled.recycle() }
    }

    fun decodeGenerated(base64: String): GeneratedPicture {
        require(base64.length <= 24_000_000) { "模型返回图片过大" }
        val bytes = Base64.decode(base64, Base64.DEFAULT)
        val info = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, info)
        require(info.outWidth in 1..4096 && info.outHeight in 1..4096 &&
            info.outWidth.toLong() * info.outHeight <= 12_000_000L) { "生成图片格式或尺寸不受支持" }
        val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: error("生成图片无法解码")
        try {
            val out = ByteArrayOutputStream()
            check(bmp.compress(Bitmap.CompressFormat.PNG, 100, out))
            require(out.size() <= 32 * 1024 * 1024) { "生成图片导出过大" }
            return GeneratedPicture(out.toByteArray(), bmp.width, bmp.height)
        } finally { bmp.recycle() }
    }
}
