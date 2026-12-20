/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.graphics.BitmapFactory
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal data class OcrLine(val text: String, val x: Int, val y: Int)
internal object LocalOcr {
    suspend fun recognize(photo: PhotoAttachment): String = recognizeResult(photo) { it.text.take(16000) }
    suspend fun lines(photo: PhotoAttachment): List<OcrLine> = recognizeResult(photo) { result ->
        result.textBlocks.flatMap { it.lines }.mapNotNull { line ->
            val box = line.boundingBox ?: return@mapNotNull null
            OcrLine(line.text,(1000.0*box.centerX()/photo.width).toInt().coerceIn(0,1000),
                (1000.0*box.centerY()/photo.height).toInt().coerceIn(0,1000))
        }.take(180)
    }
    private suspend fun <T> recognizeResult(photo: PhotoAttachment, convert: (com.google.mlkit.vision.text.Text) -> T): T = suspendCancellableCoroutine { cont ->
        val bitmap = BitmapFactory.decodeByteArray(photo.jpeg, 0, photo.jpeg.size)
            ?: run { cont.resumeWithException(IllegalArgumentException("Image decode failed")); return@suspendCancellableCoroutine }
        val client = try { TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build()) }
        catch (e: Exception) { bitmap.recycle(); cont.resumeWithException(e); return@suspendCancellableCoroutine }
        val started = AgentMetrics.now()
        try {
            client.process(InputImage.fromBitmap(bitmap, 0)).addOnCompleteListener { task ->
                try {
                    AgentMetrics.record("Local OCR", AgentMetrics.now() - started)
                    if (cont.isActive) {
                        if (task.isSuccessful) cont.resume(convert(task.result))
                        else cont.resumeWithException(task.exception ?: IllegalStateException("OCR failed"))
                    }
                } finally {
                    client.close(); bitmap.recycle()
                }
            }
        } catch (e: Exception) {
            client.close(); bitmap.recycle()
            if (cont.isActive) cont.resumeWithException(e)
        }
    }
}
