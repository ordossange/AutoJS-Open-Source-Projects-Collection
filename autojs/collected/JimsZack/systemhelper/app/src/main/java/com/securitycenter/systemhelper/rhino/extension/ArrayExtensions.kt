package com.securitycenter.systemhelper.rhino.extension

import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.util.RhinoUtils.getCurrentTopCallScopeOrFallback
import com.securitycenter.systemhelper.util.RhinoUtils.withRhinoContext
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeArray

object ArrayExtensions {

    fun Array<*>.toNativeArray(): NativeArray {
        return withRhinoContext { cx ->
            val scope = cx.getCurrentTopCallScopeOrFallback()
            cx.newArray(scope, this.toList().map { Context.javaToJS(it, scope) }.toTypedArray()) as NativeArray
        }
    }

    fun <T> Array<T>.jsArrayBrief(separator: String = ", ", appendPaddingSpace: Boolean = true) = when (appendPaddingSpace) {
        true -> "[ ${this.joinToString(separator) { it.jsBrief() }} ]"
        else -> "[${this.joinToString(separator) { it.jsBrief() }}]"
    }

}
