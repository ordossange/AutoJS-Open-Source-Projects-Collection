package org.autojs.plugin.mlkit.extra

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Rect
import android.util.Log
import com.google.gson.Gson
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface
import com.google.mlkit.vision.text.devanagari.DevanagariTextRecognizerOptions
import com.google.mlkit.vision.text.japanese.JapaneseTextRecognizerOptions
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions
import java.util.concurrent.CountDownLatch

/**
 * Google MLKit 日文 (ja) / 韩文 (ko) / 梵文 (sa/hi) 扩展插件核心实现。
 * 全部对外参数与返回值均为 Android/JDK/JSON 类型，确保跨 ClassLoader 调用兼容。
 */
@Suppress("unused")
class MlKitExtraPlugin(
    private val hostContext: Context,
    private val selfContext: Context
) {

    data class BoundsData(
        val left: Int,
        val top: Int,
        val right: Int,
        val bottom: Int
    )

    data class OcrNode(
        val level: Int,
        val confidence: Float? = null,
        val text: String,
        val language: String = "",
        val bounds: BoundsData? = null,
        val children: List<OcrNode>? = null
    )

    private val gson = Gson()

    fun getVersion(): Int = 1

    fun getAssetsScriptDir(): String = "plugin-mlkit-extra"

    @JvmOverloads
    fun ocrJson(bitmap: Bitmap, language: String, rotation: Int = 0): String? {
        val text = processBitmap(bitmap, language, rotation) ?: return null
        return gson.toJson(text.toOcrNode())
    }

    @JvmOverloads
    fun ocrText(bitmap: Bitmap, language: String, rotation: Int = 0): String {
        return processBitmap(bitmap, language, rotation)?.text ?: ""
    }

    @JvmOverloads
    fun ocrFileJson(imagePath: String, language: String, rotation: Int = 0): String? {
        val bitmap = decodeBitmapOrThrow(imagePath)
        return try {
            ocrJson(bitmap, language, rotation)
        } finally {
            bitmap.recycle()
        }
    }

    @JvmOverloads
    fun ocrFileText(imagePath: String, language: String, rotation: Int = 0): String {
        val bitmap = decodeBitmapOrThrow(imagePath)
        return try {
            ocrText(bitmap, language, rotation)
        } finally {
            bitmap.recycle()
        }
    }

    private fun decodeBitmapOrThrow(imagePath: String): Bitmap {
        return BitmapFactory.decodeFile(imagePath)
            ?: throw IllegalArgumentException("Failed to decode image file: $imagePath")
    }

    private fun processBitmap(bitmap: Bitmap, language: String, rotation: Int): Text? {
        val recognizer = TextRecognition.getClient(resolveOptions(language))
        var resultText: Text? = null
        val latch = CountDownLatch(1)
        try {
            recognizer.process(InputImage.fromBitmap(bitmap, rotation))
                .addOnSuccessListener { result ->
                    resultText = result
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "MLKit extra OCR failed for language=$language", e)
                }
                .addOnCompleteListener {
                    latch.countDown()
                }
            latch.await()
        } finally {
            recognizer.close()
        }
        return resultText
    }

    private fun resolveOptions(language: String): TextRecognizerOptionsInterface {
        return when (language.trim().lowercase()) {
            "ja", "japanese" -> JapaneseTextRecognizerOptions.Builder().build()
            "ko", "korean" -> KoreanTextRecognizerOptions.Builder().build()
            "sa", "hi", "devanagari" -> DevanagariTextRecognizerOptions.Builder().build()
            else -> throw IllegalArgumentException(
                "Unsupported language '$language' in mlkit_extra. Supported: ja, ko, sa/hi"
            )
        }
    }

    private fun Rect?.toBoundsData(): BoundsData? =
        this?.let { BoundsData(it.left, it.top, it.right, it.bottom) }

    private fun Text.toOcrNode(): OcrNode {
        return OcrNode(
            level = 0,
            text = text,
            children = textBlocks.map { block ->
                OcrNode(
                    level = 1,
                    text = block.text,
                    language = block.recognizedLanguage,
                    bounds = block.boundingBox.toBoundsData(),
                    children = block.lines.map { line ->
                        OcrNode(
                            level = 2,
                            confidence = line.confidence,
                            text = line.text,
                            language = line.recognizedLanguage,
                            bounds = line.boundingBox.toBoundsData(),
                            children = line.elements.map { elem ->
                                OcrNode(
                                    level = 3,
                                    confidence = elem.confidence,
                                    text = elem.text,
                                    language = elem.recognizedLanguage,
                                    bounds = elem.boundingBox.toBoundsData(),
                                    children = elem.symbols.map { symbol ->
                                        OcrNode(
                                            level = 4,
                                            confidence = symbol.confidence,
                                            text = symbol.text,
                                            language = symbol.recognizedLanguage,
                                            bounds = symbol.boundingBox.toBoundsData(),
                                            children = null
                                        )
                                    }
                                )
                            }
                        )
                    }
                )
            }
        )
    }

    companion object {
        private const val TAG = "MlKitExtraPlugin"
    }
}
