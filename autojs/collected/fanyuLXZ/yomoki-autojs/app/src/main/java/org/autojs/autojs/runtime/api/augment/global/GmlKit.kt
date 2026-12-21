package org.autojs.autojs.runtime.api.augment.global

import org.autojs.autojs.annotation.RhinoRuntimeFunctionInterface
import org.autojs.autojs.core.image.ImageWrapper
import org.autojs.autojs.extension.AnyExtensions.isJsNullish
import org.autojs.autojs.extension.AnyExtensions.jsBrief
import org.autojs.autojs.runtime.ScriptRuntime
import org.autojs.autojs.runtime.api.OcrResult
import org.autojs.autojs.runtime.api.augment.Augmentable
import org.autojs.autojs.runtime.api.augment.Invokable
import org.autojs.autojs.runtime.exception.WrappedIllegalArgumentException
import org.autojs.autojs.util.RhinoUtils.coerceString
import org.autojs.autojs.extension.FlexibleArray.Companion.ensureArgumentsAtMost
import org.mozilla.javascript.NativeObject

/**
 * Created by SuperMonster003 on Dec 26, 2024.
 * 
 * GmlKit 全局对象，提供 MLKit OCR 功能的兼容性接口
 * 用于支持 a.js 脚本中的 gmlkit.ocr() 调用
 */
@Suppress("unused", "UNUSED_PARAMETER")
class GmlKit(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override val selfAssignmentFunctions = listOf(
        ::ocr.name,
    )

    override fun invoke(vararg args: Any?): NativeObject = ocr(scriptRuntime, args)

    companion object {

        /**
         * OCR 识别函数，兼容 a.js 脚本中的 gmlkit.ocr(image, language) 调用
         * 
         * @param scriptRuntime 脚本运行时
         * @param args 参数数组，第一个参数是图像，第二个参数是语言（可选）
         * @return 包含 text 属性的对象，兼容原有脚本
         */
        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun ocr(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeObject = ensureArgumentsAtMost(args, 2) { argList ->
            val (image, language) = argList
            
            // 验证图像参数
            if (image.isJsNullish()) {
                throw WrappedIllegalArgumentException("Image parameter is required for gmlkit.ocr")
            }
            
            if (image !is ImageWrapper) {
                throw WrappedIllegalArgumentException("First parameter must be an ImageWrapper, got ${image.jsBrief()}")
            }
            
            // 语言参数（可选，默认为中文）
            val lang = when {
                language.isJsNullish() -> "zh"
                else -> coerceString(language, "zh")
            }
            
            try {
                // 使用 MLKit OCR 进行识别
                val results = scriptRuntime.ocrMLKit.recognizeText(image)
                
                // 创建兼容的返回对象
                val resultObj = NativeObject()
                
                // 将识别结果合并为单个文本字符串
                val combinedText = results.joinToString("")
                resultObj.put("text", resultObj, combinedText)
                
                // 添加其他可能需要的属性
                resultObj.put("confidence", resultObj, 1.0) // MLKit 不直接提供置信度，设为默认值
                resultObj.put("results", resultObj, results.toTypedArray())
                
                resultObj
            } catch (e: Exception) {
                // 如果识别失败，返回空结果
                val emptyResult = NativeObject()
                emptyResult.put("text", emptyResult, "")
                emptyResult.put("confidence", emptyResult, 0.0)
                emptyResult.put("results", emptyResult, emptyArray<String>())
                emptyResult
            }
        }
    }
}
