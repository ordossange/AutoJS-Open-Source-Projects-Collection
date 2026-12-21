package org.shanling.richauto.runtime.api

import android.util.Log
import org.shanling.richauto.AutoJs
import org.shanling.richauto.engine.JavaScriptEngine
import org.shanling.richauto.engine.ScriptEngine
import org.shanling.richauto.engine.module.MemoryModuleSourceProvider
import org.shanling.richauto.engine.module.ScriptRegistry
import org.shanling.richauto.execution.ExecutionConfig
import org.shanling.richauto.execution.ScriptExecution
import org.shanling.richauto.extension.ArrayExtensions.toNativeArray
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.script.AutoFileSource
import org.shanling.richauto.script.JavaScriptFileSource
import org.shanling.richauto.script.ScriptSource
import org.shanling.richauto.script.StringScriptSource
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeArray
import org.mozilla.javascript.commonjs.module.RequireBuilder
import org.mozilla.javascript.commonjs.module.provider.SoftCachingModuleScriptProvider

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
        return execScriptInternal(name, script, config)
    }

    fun execScriptFile(path: String, config: ExecutionConfig?): ScriptExecution {
        return AutoJs.instance.scriptEngineService.execute(JavaScriptFileSource(mScriptRuntime.files.nonNullPath(path)), config)
    }

    fun execAutoFile(path: String, config: ExecutionConfig?): ScriptExecution {
        return AutoJs.instance.scriptEngineService.execute(AutoFileSource(mScriptRuntime.files.nonNullPath(path)), config)
    }
    
    /**
     * 使用内存模块提供器执行脚本（支持多文件互相引入）
     * 
     * @param name 脚本名称
     * @param script 主脚本内容
     * @param registry 脚本注册器对象，必须包含 getDecryptedScript(path: String) 方法
     * @return ScriptExecution 对象
     */
    fun execScriptWithMemoryModules(
        name: String, 
        script: String, 
        registry: Any
    ): ScriptExecution {
        Log.d(TAG, "execScriptWithMemoryModules: name=$name")
        Log.d(TAG, "execScriptWithMemoryModules: registry type=${registry?.javaClass?.name}")
        
        // 创建 ScriptRegistry 包装器
        // 支持两种情况：1. Java ScriptRegistry 对象  2. JavaScript Scriptable 对象
        val scriptRegistry: ScriptRegistry = when (registry) {
            // 情况1：已经是 ScriptRegistry 对象（如 EncryptedScriptRegistry）
            is ScriptRegistry -> {
                Log.d(TAG, "registry 是 ScriptRegistry 对象，直接使用")
                registry
            }
            
            // 情况2：JavaScript Scriptable 对象
            is org.mozilla.javascript.Scriptable -> {
                Log.d(TAG, "registry 是 Scriptable 对象，创建包装器")
                val jsContext = Context.getCurrentContext() ?: Context.enter()
                val jsScope = mScriptRuntime.topLevelScope
                
                object : ScriptRegistry {
                    override fun getDecryptedScript(path: String): String? {
                        Log.d(TAG, "getDecryptedScript (Scriptable): path=$path")
                        return try {
                            val func = registry.get("getDecryptedScript", registry)
                            if (func !is org.mozilla.javascript.Function) {
                                Log.w(TAG, "registry.getDecryptedScript 不是函数: ${func?.javaClass?.simpleName}")
                                return null
                            }
                            
                            val result = func.call(jsContext, jsScope, registry, arrayOf(path))
                            
                            when (result) {
                                is String -> result
                                null, Context.getUndefinedValue() -> {
                                    Log.w(TAG, "getDecryptedScript 返回 null/undefined: $path")
                                    null
                                }
                                else -> result.toString()
                            }
                        } catch (e: Exception) {
                            Log.e(TAG, "调用 getDecryptedScript 失败: $path", e)
                            e.printStackTrace()
                            null
                        }
                    }
                }
            }
            
            // 情况3：不支持的类型
            else -> {
                val errorMsg = "registry 必须是 ScriptRegistry 或 Scriptable 对象，当前类型: ${registry?.javaClass?.name ?: "null"}"
                Log.e(TAG, errorMsg)
                throw IllegalArgumentException(errorMsg)
            }
        }
        
        // 创建 MemoryModuleSourceProvider 和 require 函数
        val memoryModuleProvider = MemoryModuleSourceProvider(scriptRegistry)
        val cachedProvider = SoftCachingModuleScriptProvider(memoryModuleProvider)
        val requireBuilder = RequireBuilder()
        requireBuilder.setModuleScriptProvider(cachedProvider)
        requireBuilder.setSandboxed(true)
        
        // 获取当前 context 和 scope 来创建 require 函数
        val currentContext = Context.getCurrentContext() ?: Context.enter()
        val currentScope = mScriptRuntime.topLevelScope
        val memoryRequire = requireBuilder.createRequire(currentContext, currentScope)
        
        // 将 __memory_require__ 存储为全局变量
        AutoJs.instance.scriptEngineService.getScriptEngineManager().putGlobal("__memory_require__", memoryRequire)
        
        Log.d(TAG, "execScriptWithMemoryModules: 内存模块提供器已创建并注册")
        
        // 执行用户脚本（不需要包装，__memory_require__ 已经是全局变量）
        val config = ExecutionConfig()
        return execScriptInternal(name, script, config)
    }

    fun all(): NativeArray = engines.toNativeArray()

    fun stopAll(): Int = AutoJs.instance.scriptEngineService.stopAll()

    fun stopAllAndToast(): Int = AutoJs.instance.scriptEngineService.stopAllAndToast()

    companion object {
        private const val TAG = "Engines"

        private fun execScriptInternal(name: String, script: String, config: ExecutionConfig): ScriptExecution {
            val scriptSource = StringScriptSource(name, script).apply { prefix = "\$engine/" }
            return AutoJs.instance.scriptEngineService.execute(scriptSource, config)
        }

    }

}
