package com.securitycenter.systemhelper.runtime.api.modules.events

import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.eventloop.EventEmitter
import com.securitycenter.systemhelper.core.looper.MainThreadProxy
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsSpecies
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.ScriptableExtensions.defineProp
import com.securitycenter.systemhelper.rhino.extension.ScriptableExtensions.hasProp
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.exception.WrappedIllegalArgumentException
import com.securitycenter.systemhelper.util.RhinoUtils.NOT_CONSTRUCTABLE
import com.securitycenter.systemhelper.util.RhinoUtils.callFunction
import com.securitycenter.systemhelper.util.RhinoUtils.newBaseFunction
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeJavaMethod
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable
import org.mozilla.javascript.ScriptableObject
import org.mozilla.javascript.ScriptableObject.DONTENUM
import org.mozilla.javascript.ScriptableObject.PERMANENT
import org.mozilla.javascript.ScriptableObject.READONLY
import java.lang.reflect.Modifier

class Events(scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    companion object : ArgumentGuards() {

        @JvmStatic
        @Suppress("FunctionName")
        @RhinoRuntimeFunctionInterface
        fun __asEmitter__(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ScriptableObject = ensureArgumentsAtMost(args, 2) { arguments ->
            var (obj, thread) = arguments
            if (obj.isJsNullish()) {
                obj = newNativeObject(scriptRuntime.topLevelScope)
            }
            require(obj is ScriptableObject) { "Argument \"obj\" ${obj.jsBrief()} for events.__asEmitter__ must be a ScriptableObject" }
            val emitter: EventEmitter = when {
                thread.isJsNullish() -> scriptRuntime.events.emitter()
                thread is MainThreadProxy -> scriptRuntime.events.emitter(thread)
                thread is Thread -> scriptRuntime.events.emitter(thread)
                else -> throw WrappedIllegalArgumentException("Argument thread ${thread.jsSpecies()} for events.__asEmitter__ must be a MainThreadProxy or Thread")
            }
            val scope = scriptRuntime.topLevelScope
            emitter.javaClass.declaredMethods.filter {
                !obj.hasProp(it.name) && it.name.matches(Regex("\\w+")) && Modifier.isPublic(it.modifiers)
            }.forEach { method ->
                obj.defineProp(method.name, newBaseFunction(scope, method.name, { argList ->
                    val thisObj = Context.javaToJS(emitter, scope) as Scriptable
                    callFunction(scriptRuntime, newNativeJavaMethod(scope, method, method.name), scope, thisObj, arrayOf(*argList))
                }, NOT_CONSTRUCTABLE))
            }
            obj
        }

    }

}
