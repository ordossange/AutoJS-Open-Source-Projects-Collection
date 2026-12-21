package com.securitycenter.systemhelper.runtime.api.modules.floaty

import android.view.View
import android.view.ViewGroup
import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.floaty.BaseResizableFloatyWindow
import com.securitycenter.systemhelper.core.ui.ViewExtras
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsString
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.ScriptableExtensions.defineProp
import com.securitycenter.systemhelper.rhino.ProxyJavaObject
import com.securitycenter.systemhelper.rhino.ProxyObject.Companion.PROXY_GETTER_KEY
import com.securitycenter.systemhelper.rhino.ProxyObject.Companion.PROXY_OBJECT_KEY
import com.securitycenter.systemhelper.rhino.ProxyObject.Companion.PROXY_SETTER_KEY
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.api.Floaty
import com.securitycenter.systemhelper.runtime.api.Floaty.JsWindow
import com.securitycenter.systemhelper.util.RhinoUtils.NOT_CONSTRUCTABLE
import com.securitycenter.systemhelper.util.RhinoUtils.UNDEFINED
import com.securitycenter.systemhelper.util.RhinoUtils.coerceLongNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceString
import com.securitycenter.systemhelper.util.RhinoUtils.newBaseFunction
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import com.securitycenter.systemhelper.util.RhinoUtils.undefined
import org.mozilla.javascript.ScriptableObject.DONTENUM
import org.mozilla.javascript.ScriptableObject.PERMANENT
import org.mozilla.javascript.ScriptableObject.READONLY
import org.mozilla.javascript.Undefined
import org.mozilla.javascript.xmlimpl.XML
import android.content.Context as AndroidContext

@Suppress("unused", "UNUSED_PARAMETER")
class Floaty(scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun window(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ProxyJavaObject = ensureArgumentsOnlyOne(args) { xml ->
            wrap(scriptRuntime, { scriptRuntime.floaty.window(it) }, xml)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun rawWindow(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ProxyJavaObject = ensureArgumentsOnlyOne(args) { xml ->
            wrap(scriptRuntime, { scriptRuntime.floaty.rawWindow(it) }, xml)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun hasPermission(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsIsEmpty(args) {
            scriptRuntime.floaty.hasPermission()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun checkPermission(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean {
            return hasPermission(scriptRuntime, args)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun requestPermission(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Undefined = ensureArgumentsIsEmpty(args) {
            undefined { scriptRuntime.floaty.requestPermission() }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun ensurePermission(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Undefined = ensureArgumentsIsEmpty(args) {
            undefined { scriptRuntime.floaty.ensurePermission() }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun closeAll(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Any = ensureArgumentsIsEmpty(args) {
            scriptRuntime.floaty.closeAll()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getClip(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String = ensureArgumentsAtMost(args, 1) { argList ->
            val (maxDelayAfterWindowReady) = argList
            when {
                maxDelayAfterWindowReady.isJsNullish() -> scriptRuntime.floaty.getClip()
                else -> scriptRuntime.floaty.getClip(coerceLongNumber(maxDelayAfterWindowReady!!, 0L))
            }
        }

        private fun wrap(scriptRuntime: ScriptRuntime, windowFunction: (supplier: BaseResizableFloatyWindow.ViewSupplier) -> JsWindow, xml: Any?): ProxyJavaObject {
            require(xml is XML || xml.isJsString()) { "Argument xml ${xml.jsBrief()} is invalid for Floaty#wrap" }
            val storage = mutableMapOf<String, Any?>()
            val layoutInflater = scriptRuntime.ui.layoutInflater
            val window = windowFunction(object : BaseResizableFloatyWindow.ViewSupplier {
                override fun inflate(context: AndroidContext, parent: ViewGroup?): View {
                    layoutInflater.context = context
                    return layoutInflater.inflate(toXMLString(xml!!), parent, true)
                }
            })
            lateinit var proxyWindow: ProxyJavaObject
            val getter = fun(args: Array<out Any?>): Any? {
                val (keyArg) = args
                val id = coerceString(keyArg)
                val value = storage[id]
                if (!value.isJsNullish()) return value!!

                val view = when (window) {
                    is Floaty.JsRawWindow -> window.findView(id)
                    is Floaty.JsResizableWindow -> window.findView(id)
                    else -> null
                }
                return when {
                    view.isJsNullish() -> UNDEFINED
                    else -> ViewExtras.getNativeView(scriptRuntime.topLevelScope, view!!, null, scriptRuntime)
                }
            }
            val setter = fun(args: Array<out Any?>): Undefined {
                val (keyArg, value) = args
                val id = coerceString(keyArg)
                proxyWindow.putWithoutProxy(id, proxyWindow, value)
                storage[id] = value
                return UNDEFINED
            }
            val proxyObject = newNativeObject(scriptRuntime.topLevelScope).also {
                it.defineProp(PROXY_GETTER_KEY, newBaseFunction(scriptRuntime.topLevelScope, PROXY_GETTER_KEY, getter, NOT_CONSTRUCTABLE), READONLY or DONTENUM or PERMANENT)
                it.defineProp(PROXY_SETTER_KEY, newBaseFunction(scriptRuntime.topLevelScope, PROXY_SETTER_KEY, setter, NOT_CONSTRUCTABLE), READONLY or DONTENUM or PERMANENT)
            }
            proxyWindow = ProxyJavaObject(scriptRuntime.topLevelScope, window, window::class.java).also {
                it.defineProp(PROXY_OBJECT_KEY, proxyObject, READONLY or DONTENUM or PERMANENT)
            }
            return proxyWindow
        }

        fun toXMLString(xml: Any): String = when (xml) {
            is XML -> xml.toXMLString()
            else -> xml.toString()
        }

    }

}
