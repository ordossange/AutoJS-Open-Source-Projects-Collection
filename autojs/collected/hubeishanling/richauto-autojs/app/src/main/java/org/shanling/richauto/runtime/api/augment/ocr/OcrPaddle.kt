package org.shanling.richauto.runtime.api.augment.ocr

import org.shanling.richauto.annotation.RhinoRuntimeFunctionInterface
import org.shanling.richauto.apkbuilder.ApkBuilder
import org.shanling.richauto.core.image.ImageWrapper
import org.shanling.richauto.extension.ScriptableObjectExtensions.inquire
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.OcrResult
import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.api.augment.Invokable
import org.shanling.richauto.runtime.api.augment.ocr.Ocr.Companion.OcrMode
import org.shanling.richauto.util.RhinoUtils.coerceBoolean
import org.shanling.richauto.util.RhinoUtils.coerceIntNumber
import org.shanling.richauto.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.NativeArray
import org.mozilla.javascript.NativeObject

class OcrPaddle(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override val key = OcrMode.PADDLE.value

    override val selfAssignmentFunctions = listOf(
        ::recognizeText.name,
        ::detect.name,
    )

    override fun invoke(vararg args: Any?): NativeArray = recognizeText(scriptRuntime, args)

    companion object {

        private const val DEFAULT_CPU_THREAD_NUM = 4
        private const val DEFAULT_USE_SLIM = true

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun recognizeText(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeArray = ensureArgumentsAtMost(args, 3) {
            Ocr.commonRecognizeText(scriptRuntime, OcrMode.PADDLE, *it)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun detect(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeArray = ensureArgumentsAtMost(args, 3) {
            Ocr.commonDetect(scriptRuntime, OcrMode.PADDLE, *it)
        }

        fun recognizeTextInternal(scriptRuntime: ScriptRuntime, image: ImageWrapper, options: NativeObject): List<String> {
            ApkBuilder.Libs.PADDLE_OCR.ensureLibFiles(OcrMode.PADDLE.value)
            val (cpuThreadNum, useSlim) = getOptions(options)
            return scriptRuntime.ocrPaddle.recognizeText(image, cpuThreadNum, useSlim)
        }

        fun detectInternal(scriptRuntime: ScriptRuntime, image: ImageWrapper, options: NativeObject): List<OcrResult> {
            ApkBuilder.Libs.PADDLE_OCR.ensureLibFiles(OcrMode.PADDLE.value)
            val (cpuThreadNum, useSlim) = getOptions(options)
            return scriptRuntime.ocrPaddle.detect(image, cpuThreadNum, useSlim).map { result ->
                OcrResult(result.label, result.confidence, result.bounds)
            }
        }

        private fun getOptions(options: NativeObject): OcrOptions {
            val opt = options as? NativeObject ?: newNativeObject()
            val cpuThreadNum = opt.inquire("cpuThreadNum", ::coerceIntNumber, DEFAULT_CPU_THREAD_NUM)
            val useSlim = opt.inquire("useSlim", ::coerceBoolean, DEFAULT_USE_SLIM)
            return OcrOptions(cpuThreadNum, useSlim)
        }

        data class OcrOptions(val cpuThreadNum: Int, val useSlim: Boolean)

    }

}