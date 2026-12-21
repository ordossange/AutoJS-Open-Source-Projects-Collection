package com.securitycenter.systemhelper.engine

import android.content.Context
import com.securitycenter.systemhelper.AutoJs
import com.securitycenter.systemhelper.core.console.GlobalConsole
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceExplicitRunner
import com.securitycenter.systemhelper.core.plugin.jvm.RemoteJvmSourceHost
import com.securitycenter.systemhelper.core.plugin.lua.AndroidLuaRuntimeFailureMessages
import com.securitycenter.systemhelper.core.plugin.lua.LuaRuntimeBinderCallLane
import com.securitycenter.systemhelper.core.plugin.python.PythonInteractiveInputAuthorization
import com.securitycenter.systemhelper.core.plugin.python.PythonLongRunningExecutionAuthorization
import com.securitycenter.systemhelper.core.plugin.python.PythonLongRunningExecutionRegistry
import com.securitycenter.systemhelper.core.plugin.python.PythonRuntimeExecutionCoordinator
import com.securitycenter.systemhelper.core.plugin.quickjs.QuickJsRuntimePluginClient
import com.securitycenter.systemhelper.execution.ExecutionConfig
import com.securitycenter.systemhelper.execution.ScriptExecution
import com.securitycenter.systemhelper.execution.ScriptExecutionListener
import com.securitycenter.systemhelper.script.AutoJs4ScriptSource
import com.securitycenter.systemhelper.script.JavaScriptSource
import com.securitycenter.systemhelper.script.JvmFileSource
import com.securitycenter.systemhelper.script.LuaScriptSource
import com.securitycenter.systemhelper.script.PythonRuntimeChannelPolicy
import com.securitycenter.systemhelper.script.PythonScriptSource
import com.securitycenter.systemhelper.script.ScriptSource
import com.securitycenter.systemhelper.ui.jvm.JvmSourcePluginUi
import com.securitycenter.systemhelper.ui.python.PythonRuntimePluginUi
import com.securitycenter.systemhelper.BuildConfig

/**
 * The script engines only SystemHelper has (docs/inrt-slim/ROADMAP.md D40, D53, D58; P6.12, P6.23, P6.27), registered with
 * [HostEngines] by `FlavorRegistrations`: the Python Runtime engine (when the Python channel is enabled for this build), the
 * QuickJS Runtime, AutoJs4 Runtime and Lua Runtime engines, the JVM source engine (when the experimental JVM source feature
 * is enabled for this build), the Lua failure texts, the Python and JVM source checks before an interactive run, the
 * explicit run of a JVM source file, and the process-wide tables of their clients for the memory gate.
 * zh-CN: 只有 SystemHelper 才有的脚本引擎 (docs/inrt-slim/ROADMAP.md D40, D53, D58; P6.12, P6.23, P6.27), 由 `FlavorRegistrations` 登记到
 * [HostEngines]: Python Runtime 引擎 (本构建启用了 Python 通道时), QuickJS Runtime, AutoJs4 Runtime 与 Lua Runtime 引擎, JVM 源码引擎
 * (本构建启用了实验性 JVM 源码功能时), Lua 的失败文案, 交互运行前的 Python 与 JVM 源码检查, JVM 源码文件的显式运行, 以及供内存门禁使用的
 * 各客户端的进程级表.
 *
 * Created by Claude (Opus 5.5) on Nov 26, 2026.
 */
object AppHostEngines : HostEngines.Delegate {

    override fun registerEngines(manager: ScriptEngineManager, context: Context, globalConsole: () -> GlobalConsole) {
        if (PythonRuntimeChannelPolicy.isEnabledForCurrentBuild) {
            manager.registerEngine(PythonScriptSource.ENGINE) {
                PythonPluginScriptEngine(context, globalConsole())
            }
        }
        manager.registerEngine(JavaScriptSource.ENGINE_QUICKJS) {
            QuickJsPluginScriptEngine(context, globalConsole())
        }
        manager.registerEngine(AutoJs4ScriptSource.ENGINE) {
            AutoJs4PluginScriptEngine(context, globalConsole())
        }
        manager.registerEngine(LuaScriptSource.ENGINE) {
            LuaPluginScriptEngine(context)
        }
        if (BuildConfig.JVM_SOURCE_EXPERIMENTAL_ENABLED) {
            manager.registerEngine(JvmFileSource.ENGINE) {
                // Created when a JVM source file runs, after AutoJs is built. zh-CN: 在 JVM 源码文件运行时创建, 此时 AutoJs 已创建.
                val appUtils = AutoJs.instance.appUtils
                RemoteJvmScriptEngine(
                    RemoteJvmSourceHost.createAndroid(
                        context = context,
                        featureEnabled = BuildConfig.JVM_SOURCE_EXPERIMENTAL_ENABLED,
                        hostVersionCode = BuildConfig.VERSION_CODE.toLong(),
                        launchPackage = appUtils::launchPackage,
                        hasResumedActivity = { appUtils.currentActivity != null },
                    ),
                    globalConsole(),
                )
            }
        }
    }

    override fun failureMessage(context: Context, failure: Throwable): String? =
        AndroidLuaRuntimeFailureMessages.resolve(context, failure)

    override fun ensureInteractiveLaunch(context: Context, source: ScriptSource): Boolean = when {
        source is JvmFileSource -> JvmSourcePluginUi.ensureAvailableForInteractiveLaunch(context, source.sourceKind)
        source.engineName == PythonScriptSource.ENGINE -> PythonRuntimePluginUi.ensureAvailableForInteractiveLaunch(context)
        else -> true
    }

    override fun executeExplicitly(source: ScriptSource, listener: ScriptExecutionListener?, config: ExecutionConfig): ScriptExecution? =
        (source as? JvmFileSource)?.let {
            JvmSourceExplicitRunner.runJvmSourceExplicit(
                file = it.file,
                listener = listener,
                config = config,
                overriddenFullPath = it.overriddenFullPath,
                originUri = it.originUri,
            )
        }

    override fun authorizeInteractiveExecution(config: ExecutionConfig, context: Context, engineName: String) {
        if (engineName == PythonScriptSource.ENGINE) {
            PythonInteractiveInputAuthorization.authorizeForeground(config, context)
            PythonLongRunningExecutionAuthorization.authorizeForeground(config, context)
        }
    }

    override fun addBridgeCounts(counts: MutableMap<String, Int>) {
        counts["QuickJsRuntimePluginClient.connectionPool"] = QuickJsRuntimePluginClient.pooledConnectionCount()
        counts["LuaRuntimeBinderCallLane.inFlight"] = LuaRuntimeBinderCallLane.inFlightCalls()
        PythonRuntimeExecutionCoordinator.snapshot().let { queue ->
            counts["PythonRuntimeExecutionCoordinator.active"] = if (queue.active) 1 else 0
            counts["PythonRuntimeExecutionCoordinator.pending"] = queue.pendingExecutions
        }
        counts["PythonLongRunningExecutionRegistry.records"] = PythonLongRunningExecutionRegistry.recordCount()
    }

}
