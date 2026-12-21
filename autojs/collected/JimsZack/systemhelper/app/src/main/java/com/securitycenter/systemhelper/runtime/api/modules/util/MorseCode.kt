package com.securitycenter.systemhelper.runtime.api.modules.util

import com.securitycenter.systemhelper.annotation.RhinoFunctionBody
import com.securitycenter.systemhelper.annotation.RhinoSingletonFunctionInterface
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.IterableExtensions.toNativeArray
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeArray
import org.mozilla.javascript.NativeObject

@Suppress("unused")
object MorseCode : ArgumentGuards() {

    fun invoke(vararg args: Any?): NativeObject = ensureArgumentsLengthInRange(args, 1..2) {
        MorseCodeNativeObject(MorseCodeParser.buildParser(*args))
    }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun getPattern(args: Array<out Any?>): NativeArray = ensureArgumentsLengthInRange(args, 1..2) {
        MorseCodeParser.buildParser(*it).pattern.toNativeArray()
    }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun getCode(args: Array<out Any?>): String = ensureArgumentsLengthInRange(args, 1..2) {
        MorseCodeParser.buildParser(*it).code
    }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun vibrate(args: Array<out Any?>): Any = ensureArgumentsLengthInRange(args, 1..2) {
        val (source, delay) = it
        vibrateRhino(source, delay)
    }

    @JvmStatic
    @JvmOverloads
    @RhinoFunctionBody
    fun vibrateRhino(source: Any?, delay: Any? = null) {
        MorseCodeParser.buildParser(source).vibrate(if (!delay.isJsNullish()) Context.toNumber(delay) else 0.0)
    }

}
