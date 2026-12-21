package com.securitycenter.systemhelper.runtime.api.modules.threads

import com.securitycenter.systemhelper.app.GlobalAppContext
import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.looper.TimerThread
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.ScriptableObjectExtensions.inquire
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.exception.ScriptInterruptedException
import com.securitycenter.systemhelper.util.RhinoUtils.UNDEFINED
import com.securitycenter.systemhelper.util.RhinoUtils.coerceIntNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceLongNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceObject
import com.securitycenter.systemhelper.util.RhinoUtils.coerceRunnable
import com.securitycenter.systemhelper.util.RhinoUtils.initNewBaseFunction
import com.securitycenter.systemhelper.util.RhinoUtils.undefined
import com.securitycenter.systemhelper.R
import org.mozilla.javascript.BaseFunction
import org.mozilla.javascript.Callable
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeObject
import org.mozilla.javascript.Scriptable
import org.mozilla.javascript.Synchronizer
import org.mozilla.javascript.Undefined
import org.mozilla.javascript.VarScope
import java.util.concurrent.ThreadPoolExecutor
import org.mozilla.javascript.Function as RhinoFunction

@Suppress("unused", "UNUSED_PARAMETER")
class Threads(scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun interrupt(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Undefined = ensureArgumentsOnlyOne(args) {
            undefined {
                if (it is TimerThread && it.isAlive) it.interrupt()
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun start(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Any = ensureArgumentsOnlyOne(args) {
            try {
                scriptRuntime.threads.start(coerceRunnable(scriptRuntime, it))
            } catch (e: Exception) {
                if (!ScriptInterruptedException.causedByInterrupt(Throwable(e))) {
                    if (e.message?.endsWith(GlobalAppContext.get().getString(R.string.error_script_is_on_exiting)) != true) {
                        throw RuntimeException("${e}\n${e.stackTrace}")
                    }
                }
                UNDEFINED
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun pool(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ThreadPoolExecutor = ensureArgumentsAtMost(args, 1) { argList ->
            val (options) = argList
            val opt = coerceObject(options, NativeObject())
            scriptRuntime.threads.internalPool(
                opt.inquire("corePoolSize", ::coerceIntNumber, 0),
                opt.inquire("maxPoolSize", ::coerceIntNumber, 0),
                opt.inquire("keepAliveTime", ::coerceLongNumber, 60000L),
            )
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun sync(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Synchronizer = ensureArgumentsLengthInRange(args, 1..2) {
            val (func, lock) = it
            require(func is Callable) { "Argument \"func\" ${func.jsBrief()} for global.sync must be a JavaScript Function" }
            val target = when (func) {
                is RhinoFunction -> func
                else -> object : BaseFunction() {
                    override fun call(
                        cx: Context,
                        nt: Any?,
                        scope: VarScope,
                        thisObj: Any?,
                        args: Array<out Any?>,
                    ): Any? = func.call(cx, scope, thisObj, args)
                }.also { initNewBaseFunction(scriptRuntime.topLevelScope, it) }
            }
            Synchronizer(target, lock)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun disposable(scriptRuntime: ScriptRuntime, args: Array<out Any?>): VolatileDisposeNativeObject = ensureArgumentsIsEmpty(args) {
            VolatileDisposeNativeObject(scriptRuntime.topLevelScope)
        }

    }

}
