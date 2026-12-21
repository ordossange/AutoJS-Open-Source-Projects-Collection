package com.securitycenter.systemhelper.runtime.api.modules.engines

import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.engine.JavaScriptEngine
import com.securitycenter.systemhelper.engine.ScriptEngine
import com.securitycenter.systemhelper.execution.ExecutionConfig
import com.securitycenter.systemhelper.execution.ScriptExecution
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.toRuntimePath
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.ScriptableExtensions.prop
import com.securitycenter.systemhelper.rhino.extension.ScriptableObjectExtensions.inquire
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.exception.WrappedIllegalArgumentException
import com.securitycenter.systemhelper.script.ScriptSource
import com.securitycenter.systemhelper.util.RhinoUtils.callFunction
import com.securitycenter.systemhelper.util.RhinoUtils.getDeclarationScope
import com.securitycenter.systemhelper.util.RhinoUtils.coerceIntNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceLongNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceString
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import com.securitycenter.systemhelper.util.RhinoUtils.toJsValue
import org.mozilla.javascript.Callable
import org.mozilla.javascript.NativeArray
import org.mozilla.javascript.NativeObject
import org.mozilla.javascript.ScriptableObject

@Suppress("unused")
class Engines(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    init {
        setEngineExecArgv()
    }

    private fun setEngineExecArgv() {
        when (val tag = scriptRuntime.engines.myEngine().getTag(ExecutionConfig.tag)) {
            is ExecutionConfig -> {
                val execArgv = newNativeObject(scriptRuntime.topLevelScope)
                val iterator = tag.arguments.entries.iterator()
                while (iterator.hasNext()) {
                    val entry = iterator.next()
                    // Maps and lists (the mail trigger's event document) become plain objects and arrays;
                    // other values keep their Java identity as before.
                    // zh-CN: Map 与 List (邮件触发的事件文档) 转为普通对象与数组; 其他值保持原来的 Java 身份.
                    execArgv.put(entry.key, execArgv, toJsValue(scriptRuntime.topLevelScope, entry.value))
                }
                scriptRuntime.engines.myEngine().setExecArgv(execArgv)
            }
        }
    }

    companion object : ArgumentGuards() {

        @JvmStatic
        fun emit(scriptRuntime: ScriptRuntime, eventName: String, vararg args: Any?) {
            val engines = scriptRuntime.topLevelScope.prop("engines") as? ScriptableObject ?: return
            val emitFunc = engines.prop("emit") as Callable
            callFunction(scriptRuntime, emitFunc, getDeclarationScope(engines), engines, arrayOf(eventName, *args))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun all(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeArray = ensureArgumentsIsEmpty(args) {
            scriptRuntime.engines.all()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun myEngine(scriptRuntime: ScriptRuntime, args: Array<out Any?>): JavaScriptEngine = ensureArgumentsIsEmpty(args) {
            scriptRuntime.engines.myEngine()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getEngines(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Set<ScriptEngine<out ScriptSource>> = ensureArgumentsIsEmpty(args) {
            scriptRuntime.engines.engines
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun stopAll(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Int = ensureArgumentsIsEmpty(args) {
            scriptRuntime.engines.stopAll()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun stopAllAndToast(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Int = ensureArgumentsIsEmpty(args) {
            scriptRuntime.engines.stopAllAndToast()
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun execScript(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ScriptExecution = ensureArgumentsLengthInRange(args, 2..3) {
            val (name, script, config) = it
            scriptRuntime.engines.execScript(coerceString(name), coerceString(script), fillConfig(scriptRuntime, config))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun execScriptFile(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ScriptExecution = ensureArgumentsLengthInRange(args, 1..2) {
            val (path, config) = it
            scriptRuntime.engines.execScriptFile(coerceString(path), fillConfig(scriptRuntime, config))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun execAutoFile(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ScriptExecution = ensureArgumentsLengthInRange(args, 1..2) {
            val (path, config) = it
            scriptRuntime.engines.execAutoFile(coerceString(path), fillConfig(scriptRuntime, config))
        }

        private fun fillConfig(scriptRuntime: ScriptRuntime, o: Any?): ExecutionConfig {
            val result = ExecutionConfig()
            when (val config = if (o.isJsNullish()) newNativeObject(scriptRuntime.topLevelScope) else o) {
                is ExecutionConfig -> {
                    result.workingDirectory = config.workingDirectory.takeUnless { it.isBlank() } ?: scriptRuntime.files.cwd() ?: ""
                    result.delay = config.delay.takeUnless { it < 0 } ?: 0L
                    result.interval = config.interval.takeUnless { it < 0 } ?: 0L
                    result.loopTimes = config.loopTimes.takeUnless { it < 0 } ?: 1
                    config.arguments.entries.forEach { result.setArgument(it.key, it.value) }
                }
                is ScriptableObject -> {
                    result.workingDirectory = config.inquire(listOf("path", "workingDirectory"), { o, _ -> o.toRuntimePath(scriptRuntime) }, scriptRuntime.files.cwd() ?: "")
                    result.delay = config.inquire("delay", ::coerceLongNumber, 0L)
                    result.interval = config.inquire("interval", ::coerceLongNumber, 0L)
                    result.loopTimes = config.inquire("loopTimes", ::coerceIntNumber, 1)
                    config.inquire("arguments") {
                        require(it is NativeObject) { "Property \"arguments\" of config for Engines#fillConfig must be a JavaScript Object" }
                        it.entries.forEach { (key, value) -> result.setArgument(coerceString(key), value) }
                    }
                }
                else -> throw WrappedIllegalArgumentException("Argument \"config\" ${config.jsBrief()} for Engines#fillConfig is invalid")
            }
            return result
        }

    }

}
