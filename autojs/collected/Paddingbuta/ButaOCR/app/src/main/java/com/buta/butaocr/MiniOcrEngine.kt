package com.buta.butaocr

import android.content.Context
import android.graphics.Bitmap
import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import java.io.File
import java.io.FileOutputStream
import java.nio.FloatBuffer
import java.util.Collections
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayInputStream
class MiniOcrEngine(private val context: Context) {

    private var env: OrtEnvironment? = null
    private var recSession: OrtSession? = null
    private var dictList: List<String> = emptyList()

    private val recImgH = 48
    private val recImgW = 320

    private fun copyAssetIfNeeded(assetPath: String, outName: String): String {
        val outDir = File(context.filesDir, "ocr")
        if (!outDir.exists()) {
            outDir.mkdirs()
        }

        val outFile = File(outDir, outName)
        if (!outFile.exists()) {
            context.assets.open(assetPath).use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            }
        }
        return outFile.absolutePath
    }

    private fun readAssetLines(assetPath: String): List<String> {
        return context.assets.open(assetPath)
            .bufferedReader(Charsets.UTF_8)
            .useLines { it.toList() }
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    }

    fun init(): String {
        return try {
            val recPath = copyAssetIfNeeded("ocr/rec.onnx", "rec.onnx")
            dictList = readAssetLines("ocr/dict.txt")

            env = OrtEnvironment.getEnvironment()
            val sessionOptions = OrtSession.SessionOptions()
            recSession = env!!.createSession(recPath, sessionOptions)

            val inputNames = recSession!!.inputNames.joinToString(", ")
            val outputNames = recSession!!.outputNames.joinToString(", ")

            "模型加载成功\n输入: $inputNames\n输出: $outputNames\n字典条数: ${dictList.size}"
        } catch (e: Exception) {
            "模型加载失败: ${e.javaClass.simpleName}: ${e.message}"
        }
    }

    fun recognizeBase64PngReal(imageBase64: String): String {
        if (recSession == null || env == null) {
            throw IllegalStateException("模型未初始化")
        }

        val imageBytes = Base64.decode(imageBase64, Base64.DEFAULT)
        val inputStream = ByteArrayInputStream(imageBytes)
        val bitmap = BitmapFactory.decodeStream(inputStream)
            ?: throw IllegalArgumentException("无法从 base64 解码图片")

        val inputBitmap = resizeForRec(bitmap, recImgW, recImgH)
        val inputTensor = bitmapToTensor(inputBitmap)

        val inputName = recSession!!.inputNames.iterator().next()
        val inputs = Collections.singletonMap(inputName, inputTensor)

        recSession!!.run(inputs).use { results ->
            val output = results[0].value
            val text = decodeOutput(output)
            inputTensor.close()
            return text
        }
    }

    private fun resizeForRec(src: Bitmap, targetW: Int, targetH: Int): Bitmap {
        return Bitmap.createScaledBitmap(src, targetW, targetH, true)
    }

    private fun bitmapToTensor(bitmap: Bitmap): OnnxTensor {
        val width = bitmap.width
        val height = bitmap.height

        val floatValues = FloatArray(1 * 3 * height * width)
        val pixels = IntArray(width * height)
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height)

        var rIndex = 0
        var gIndex = height * width
        var bIndex = 2 * height * width

        for (y in 0 until height) {
            for (x in 0 until width) {
                val px = pixels[y * width + x]

                val r = ((px shr 16) and 0xFF) / 255.0f
                val g = ((px shr 8) and 0xFF) / 255.0f
                val b = (px and 0xFF) / 255.0f

                floatValues[rIndex++] = (r - 0.5f) / 0.5f
                floatValues[gIndex++] = (g - 0.5f) / 0.5f
                floatValues[bIndex++] = (b - 0.5f) / 0.5f
            }
        }

        val shape = longArrayOf(1, 3, height.toLong(), width.toLong())
        return OnnxTensor.createTensor(env, FloatBuffer.wrap(floatValues), shape)
    }

    private fun decodeOutput(output: Any?): String {
        val probs = output as? Array<Array<FloatArray>>
            ?: throw IllegalStateException("输出类型不符合预期: ${output?.javaClass?.name}")

        val sb = StringBuilder()
        var lastIndex = -1

        for (t in probs[0].indices) {
            val step = probs[0][t]
            var maxIdx = 0
            var maxVal = step[0]

            for (i in 1 until step.size) {
                if (step[i] > maxVal) {
                    maxVal = step[i]
                    maxIdx = i
                }
            }

            if (maxIdx == 0) {
                lastIndex = -1
                continue
            }

            if (maxIdx == lastIndex) {
                continue
            }

            val dictIdx = maxIdx - 1
            if (dictIdx in dictList.indices) {
                sb.append(dictList[dictIdx])
            }

            lastIndex = maxIdx
        }

        return sb.toString().trim()
    }

    fun release() {
        try {
            recSession?.close()
        } catch (_: Exception) {
        }

        try {
            env?.close()
        } catch (_: Exception) {
        }
    }
}