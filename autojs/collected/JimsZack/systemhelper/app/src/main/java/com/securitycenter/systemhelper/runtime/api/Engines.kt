package com.securitycenter.systemhelper.runtime.api

import androidx.annotation.VisibleForTesting
import com.securitycenter.systemhelper.AutoJs
import com.securitycenter.systemhelper.core.debug.DebugHooks
import com.securitycenter.systemhelper.engine.JavaScriptEngine
import com.securitycenter.systemhelper.engine.ScriptEngine
import com.securitycenter.systemhelper.execution.ExecutionConfig
import com.securitycenter.systemhelper.execution.ScriptExecution
import com.securitycenter.systemhelper.rhino.extension.IterableExtensions.toNativeArray
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.script.AutoFileSource
import com.securitycenter.systemhelper.script.JavaScriptSource
import com.securitycenter.systemhelper.script.ScriptLaunchSourceFactory
import com.securitycenter.systemhelper.script.ScriptSource
import com.securitycenter.systemhelper.script.StringScriptSource
import com.securitycenter.systemhelper.script.TypeScriptStringSource
import org.mozilla.javascript.NativeArray

/**
 * Created by Stardust on Aug 4, 2017.
 * Transformed by SuperMonster003 on Oct 26, 2024.
 */
class Engines(private val mScriptRuntime: ScriptRuntime) {

    private lateinit var mScriptEngine: JavaScriptEngine

    val engines: Set<ScriptEngine<out ScriptSource?>>
        get() = AutoJs.instance.scriptEngineService.engines

    fun setCurrentEngine(engine: JavaScriptEngine) {
        check(!::mScriptEngine.isInitialized)
        mScriptEngine = engine
    }

    fun myEngine(): JavaScriptEngine = mScriptEngine

    fun execScript(name: String, script: String, config: ExecutionConfig): ScriptExecution {
        return execScriptInternal(name, script, DebugHooks.markChild(callerEngine(), config))
    }

    fun execScriptFile(path: String, config: ExecutionConfig?): ScriptExecution {
        val launch = ScriptLaunchSourceFactory.createPathLaunch(mScriptRuntime.files.nonNullPath(path))
        return AutoJs.instance.scriptEngineService.execute(
            launch.source,
            DebugHooks.markChild(callerEngine(), createExecScriptFileExecutionConfig(launch, config)),
        )
    }

    // A debugged caller makes its child scripts debuggable too (3-Probe Debugger ROADMAP P1.7, D19); `execAutoFile` runs no
    // JavaScript. zh-CN: 被调试的调用方让其子脚本也可调试 (3-Probe Debugger ROADMAP P1.7, D19); `execAutoFile` 不运行 JavaScript.
    private fun callerEngine(): JavaScriptEngine? = if (::mScriptEngine.isInitialized) mScriptEngine else null

    fun execAutoFile(path: String, config: ExecutionConfig?): ScriptExecution {
        val resolvedPath = mScriptRuntime.files.nonNullPath(path)
        ScriptLaunchSourceFactory.enforcePythonLaunchBoundary(resolvedPath)
        return AutoJs.instance.scriptEngineService.execute(AutoFileSource(resolvedPath), config)
    }

    fun all(): NativeArray = engines.toNativeArray()

    fun stopAll(): Int = AutoJs.instance.scriptEngineService.stopAll()

    fun stopAllAndToast(): Int = AutoJs.instance.scriptEngineService.stopAllAndToast()

    companion object {

        @JvmStatic
        @VisibleForTesting
        fun createExecScriptFileExecutionConfig(
            launch: ScriptLaunchSourceFactory.Launch,
            config: ExecutionConfig?,
        ): ExecutionConfig {
            val base = config ?: ExecutionConfig()
            return launch.createExecutionConfig(
                base = base,
                overrideWorkingDirectory = base.workingDirectory.isBlank() || launch.nodeProjectLaunchSource != null,
            )
        }

        @VisibleForTesting
        @JvmStatic
        fun createExecScriptSource(name: String, script: String): JavaScriptSource {
            return if (
                JavaScriptSource.isCompilerBackedTypeScriptFileName(name) ||
                JavaScriptSource.isTypeScriptDeclarationFileName(name)
            ) {
                TypeScriptStringSource(name, script)
            } else {
                StringScriptSource(name, script)
            }
        }

        private fun execScriptInternal(name: String, script: String, config: ExecutionConfig): ScriptExecution {
            val scriptSource = createExecScriptSource(name, script).apply { prefix = "\$engine/" }
            return AutoJs.instance.scriptEngineService.execute(scriptSource, config)
        }

    }

}
