package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ImageData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ImageTranscoder
import org.apache.poi.ss.usermodel.Workbook
import java.io.ByteArrayOutputStream

/**
 * Converts an image other than PNG or JPEG (GIF, first frame; BMP; WebP; HEIF on API 28+) to PNG with `BitmapFactory`
 * for `addImage` (roadmap D36, D75). Images above [MAX_PIXELS] fail with `LIMIT_EXCEEDED` before they are decoded.
 * zh-CN: 为 `addImage` 用 `BitmapFactory` 把 PNG 与 JPEG 以外的图片 (GIF 取首帧, BMP, WebP, API 28+ 的 HEIF) 转为 PNG (路线图 D36,
 * D75). 超过 [MAX_PIXELS] 的图片在解码前报 `LIMIT_EXCEEDED`.
 */
internal object BitmapImageTranscoder : ImageTranscoder {

    const val MAX_PIXELS = 50_000_000L

    override fun toPng(bytes: ByteArray): ImageData {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            throw XlsxFailure.unsupportedFormat("the image is neither PNG nor JPEG and cannot be decoded on this device")
        }
        val pixels = bounds.outWidth.toLong() * bounds.outHeight
        if (pixels > MAX_PIXELS) {
            throw XlsxFailure.limitExceeded("the image has ${bounds.outWidth} x ${bounds.outHeight} pixels; at most $MAX_PIXELS are converted to PNG")
        }
        val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            ?: throw XlsxFailure.unsupportedFormat("the image is neither PNG nor JPEG and cannot be decoded on this device")
        try {
            val out = ByteArrayOutputStream()
            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)) throw XlsxFailure.internal("converting the image to PNG failed")
            return ImageData(out.toByteArray(), Workbook.PICTURE_TYPE_PNG, bitmap.width, bitmap.height)
        } finally {
            bitmap.recycle()
        }
    }

}
