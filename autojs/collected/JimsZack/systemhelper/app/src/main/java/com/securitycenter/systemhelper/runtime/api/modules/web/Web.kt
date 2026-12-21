package com.securitycenter.systemhelper.runtime.api.modules.web

import com.securitycenter.systemhelper.app.GlobalAppContext
import com.securitycenter.systemhelper.annotation.RhinoFunctionBody
import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.web.InjectableWebClient
import com.securitycenter.systemhelper.core.web.InjectableWebView
import com.securitycenter.systemhelper.core.web.destroyOnExitOf
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsUnwrapped
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.ScriptableExtensions.prop
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.exception.WrappedIllegalArgumentException
import com.securitycenter.systemhelper.util.RhinoUtils.coerceString
import com.securitycenter.systemhelper.util.RhinoUtils.withRhinoContext
import org.mozilla.javascript.Context
import android.content.Context as AndroidContext
import okio.ByteString
import com.securitycenter.systemhelper.core.web.WebSocket as CoreWebSocket
import org.mozilla.javascript.NativeObject
import kotlin.reflect.KClass

class Web(scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newInjectableWebView(scriptRuntime: ScriptRuntime, args: Array<out Any?>): InjectableWebView = ensureArgumentsAtMost(args, 2) {
            newInjectableWebViewRhinoWithRuntime(scriptRuntime, *it)
        }

        @JvmStatic
        @RhinoFunctionBody
        fun newInjectableWebViewRhinoWithRuntime(scriptRuntime: ScriptRuntime, vararg args: Any?): InjectableWebView = withRhinoContext(scriptRuntime) { cx ->
            when (args.size) {
                2 -> {
                    val (androidContext, url) = args
                    val niceUrl = when {
                        url.isJsNullish() -> null
                        else -> Context.toString(url)
                    }
                    val contextForWebView = androidContext.jsUnwrapped() as? AndroidContext ?: GlobalAppContext.get()
                    InjectableWebView(contextForWebView, cx, scriptRuntime.topLevelScope.globalThis, niceUrl).destroyOnExitOf(scriptRuntime)
                }
                1 -> when {
                    args[0] is String -> {
                        newInjectableWebViewRhinoWithRuntime(scriptRuntime, scriptRuntime.topLevelScope.prop("activity"), args[0])
                    }
                    else -> newInjectableWebViewRhinoWithRuntime(scriptRuntime, args[0], null)
                }
                0 -> newInjectableWebViewRhinoWithRuntime(scriptRuntime, scriptRuntime.topLevelScope.prop("activity"))
                else -> throw WrappedIllegalArgumentException("Invalid arguments length ${args.size} for web.newInjectableWebView")
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newInjectableWebClient(scriptRuntime: ScriptRuntime, args: Array<out Any?>): InjectableWebClient = ensureArgumentsIsEmpty(args) {
            withRhinoContext(scriptRuntime) { cx -> InjectableWebClient(cx, scriptRuntime.topLevelScope.globalThis) }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newWebSocket(scriptRuntime: ScriptRuntime, args: Array<out Any?>): CoreWebSocket = ensureArgumentsLengthInRange(args, 1..2) {
            val (url, options) = it
            CoreWebSocket(
                scriptRuntime,
                scriptRuntime.http.okhttp,
                coerceString(url),
                isInCurrentThread = parseEventThread(options),
            )
        }

        internal fun parseEventThread(options: Any?): Boolean {
            if (options.isJsNullish()) return false
            require(options is NativeObject) {
                "Argument options for web.newWebSocket must be a JavaScript Object"
            }
            return options.prop("eventThread").takeUnless { it.isJsNullish() }?.let {
                coerceString(it) == "this"
            } ?: false
        }

    }

}
