package org.autojs.plugin.tesseract

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.googlecode.tesseract.android.TessBaseAPI

/**
 * Tesseract OCR 插件核心暴露类。
 * 注意所有方法签名仅使用 Android/JDK 标准类型，确保跨 ClassLoader 反射调用安全。
 */
@Suppress("unused")
class TesseractPlugin(
    private val hostContext: Context,
    private val selfContext: Context
) {

    fun getVersion(): Int = 1

    fun getAssetsScriptDir(): String = "plugin-tesseract"

    fun createApi(): TessBaseAPI = TessBaseAPI()

    @JvmOverloads
    fun createAndInit(
        dataPath: String,
        language: String,
        ocrEngineMode: Int = TessBaseAPI.OEM_DEFAULT
    ): TessBaseAPI {
        val api = TessBaseAPI()
        val ok = api.init(dataPath, language, ocrEngineMode)
        if (!ok) {
            api.recycle()
            throw IllegalStateException("Tesseract init failed: dataPath=$dataPath, language=$language")
        }
        return api
    }

    @JvmOverloads
    fun recognizeBitmap(
        bitmap: Bitmap,
        dataPath: String,
        language: String,
        pageSegMode: Int = TessBaseAPI.PageSegMode.PSM_AUTO,
        ocrEngineMode: Int = TessBaseAPI.OEM_DEFAULT
    ): String {
        val api = createAndInit(dataPath, language, ocrEngineMode)
        return try {
            api.setPageSegMode(pageSegMode)
            api.setImage(bitmap)
            api.utF8Text ?: ""
        } finally {
            api.recycle()
        }
    }

    @JvmOverloads
    fun recognizeFile(
        imagePath: String,
        dataPath: String,
        language: String,
        pageSegMode: Int = TessBaseAPI.PageSegMode.PSM_AUTO,
        ocrEngineMode: Int = TessBaseAPI.OEM_DEFAULT
    ): String {
        val bitmap = BitmapFactory.decodeFile(imagePath)
            ?: throw IllegalArgumentException("Failed to decode image file: $imagePath")
        return try {
            recognizeBitmap(bitmap, dataPath, language, pageSegMode, ocrEngineMode)
        } finally {
            bitmap.recycle()
        }
    }
}
