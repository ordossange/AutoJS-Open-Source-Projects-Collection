package com.securitycenter.systemhelper.runtime.api.modules.barcode

import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.image.ImageWrapper
import com.securitycenter.systemhelper.rhino.extension.ScriptableObjectExtensions.inquire
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.api.WrappedBarcode
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.BarcodeDetectData
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.Parseable
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.Companion.detectAllInternal
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.Companion.detectInternal
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.Companion.recognizeTextInternal
import com.securitycenter.systemhelper.runtime.api.modules.barcode.Barcode.Companion.recognizeTextsInternal
import com.securitycenter.systemhelper.runtime.exception.WrappedIllegalArgumentException
import com.securitycenter.systemhelper.util.RhinoUtils.coerceBoolean
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.NativeObject
import org.autojs.plugin.mlkit.barcode.api.BarcodeFormats
import com.securitycenter.systemhelper.runtime.api.modules.images.Images as AugmentableImages

class QrCode(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun invoke(vararg args: Any?): Any? = ensureArgumentsAtMost(args, 3) { argList ->
        when {
            Barcode.shouldTakeAsAll(argList) -> recognizeTexts(scriptRuntime, argList)
            else -> recognizeText(scriptRuntime, argList)
        }
    }

    companion object : Parseable {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun recognizeText(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Any? = ensureArgumentsAtMost(args, 3) { argList ->
            recognizeTextInternal(scriptRuntime, argList, ::parse)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun recognizeTexts(scriptRuntime: ScriptRuntime, args: Array<out Any?>): List<String> = ensureArgumentsAtMost(args, 3) { argList ->
            recognizeTextsInternal(scriptRuntime, argList, ::parse)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun detect(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Any? = ensureArgumentsAtMost(args, 3) { argList ->
            detectInternal(scriptRuntime, argList, ::parse)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun detectAll(scriptRuntime: ScriptRuntime, args: Array<out Any?>): List<WrappedBarcode> = ensureArgumentsAtMost(args, 3) { argList ->
            detectAllInternal(scriptRuntime, argList, ::parse)
        }

        override fun parse(scriptRuntime: ScriptRuntime, args: Array<out Any?>): BarcodeDetectData = unwrapArguments(args) { argList ->
            val (arg0, arg1, arg2) = argList

            when (arg0) {
                is String -> {

                    // @Signature
                    // detectAll(imgPath: string): QrCode.Result[];
                    // detectAll(imgPath: string, options: DetectOptions): QrCode.Result[];

                    val imgPath = arg0
                    val img = AugmentableImages.read(scriptRuntime, arrayOf(imgPath)) ?: throw WrappedIllegalArgumentException(
                        "Invalid image of path \"$imgPath\" for qrcode.detectAll(img, options?)",
                    )

                    // @Overload
                    // detectAll(img: ImageWrapper): QrCode.Result[];
                    // detectAll(img: ImageWrapper, options: DetectOptions): QrCode.Result[];
                    parseOwnedImage(scriptRuntime, img, arg1, arg2)
                }
                !is ImageWrapper -> {
                    // @Signature detectAll(options?: DetectOptions): QrCode.Result[];

                    // @Overload detectAll(img: ImageWrapper, options?: DetectOptions): QrCode.Result[];
                    val capt = AugmentableImages.captureScreen(scriptRuntime, emptyArray())
                    require(capt is ImageWrapper) { "Failed to capture a valid image for qrcode" }
                    parseOwnedImage(scriptRuntime, capt, arg0, arg1)
                }
                else -> {

                    // @Signature detectAll(img: ImageWrapper, options?: DetectOptions): QrCode.Result[];

                    val img = arg0
                    val opt = arg1 as? NativeObject ?: newNativeObject(scriptRuntime.topLevelScope)

                    val formats = listOf(BarcodeFormats.FORMAT_QR_CODE).toIntArray()
                    val enableAllPotentialBarcodes = opt.inquire("enableAllPotentialQrCodes") { coerceBoolean(it, false) }
                        ?: opt.inquire("enableAllPotentialBarcodes", ::coerceBoolean, false)

                    BarcodeDetectData(img, formats, enableAllPotentialBarcodes, opt)
                }
            }
        }

        private fun parseOwnedImage(
            scriptRuntime: ScriptRuntime,
            image: ImageWrapper,
            options: Any?,
            isAll: Any?,
        ): BarcodeDetectData {
            val ownedImage = image.oneShot()
            return try {
                parse(scriptRuntime, arrayOf(ownedImage, options, isAll))
            } catch (throwable: Throwable) {
                ownedImage.shoot()
                throw throwable
            }
        }

    }

}
