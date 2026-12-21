package org.shanling.richauto.runtime.api.augment.plugins

import android.util.Log
import org.shanling.richauto.annotation.RhinoRuntimeFunctionInterface
import org.shanling.richauto.extension.FlexibleArray
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.api.augment.Invokable
import org.shanling.richauto.runtime.exception.WrappedIllegalArgumentException
import org.shanling.richauto.util.RhinoUtils.callFunction
import org.shanling.richauto.util.RhinoUtils.coerceString
import org.shanling.richauto.util.RhinoUtils.js_require
import org.mozilla.javascript.BaseFunction
import org.mozilla.javascript.ScriptableObject
import kotlin.text.RegexOption.IGNORE_CASE

@Suppress("unused", "UNUSED_PARAMETER")
class Plugins(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override val selfAssignmentFunctions = listOf(
        ::load.name,
    )

    override fun invoke(vararg args: Any?): Any? = ensureArgumentsOnlyOne(args) { o ->
        load(scriptRuntime, arrayOf(o))
    }

    companion object : FlexibleArray() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun load(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Any? = ensureArgumentsOnlyOne(args) { o ->
            val name = coerceString(o)
            val asPackageName = name.contains('.') && !name.matches(Regex(".+\\.js", IGNORE_CASE))
            val isApkPath = name.endsWith(".apk", ignoreCase = true)
            
            when {
                asPackageName || isApkPath -> {
                    Log.d("Plugins.load", "加载插件: $name")
                    val plugin = scriptRuntime.plugins.load(name)
                    
                    // 检查是否是内存插件
                    val moduleExported = if (plugin.mainScriptPath.startsWith("memory://")) {
                        Log.d("Plugins.load", "使用内存 require 加载: ${plugin.mainScriptPath}")
                        val global = scriptRuntime.topLevelScope
                        val memoryRequire = global.get("__memory_require__", global)
                        
                        if (memoryRequire != null && memoryRequire is org.mozilla.javascript.BaseFunction) {
                            // 提取模块ID（去除 memory:/// 前缀）
                            val moduleId = plugin.mainScriptPath.removePrefix("memory:///")
                            Log.d("Plugins.load", "调用内存 require: $moduleId")
                            callFunction(scriptRuntime, memoryRequire, global, global, arrayOf(moduleId))
                        } else {
                            Log.e("Plugins.load", "__memory_require__ 未找到或类型错误")
                            throw IllegalStateException("Memory module loader not available")
                        }
                    } else {
                        js_require(scriptRuntime, plugin.mainScriptPath)
                    }
                    
                    // 检查 module.exports 的类型
                    when (moduleExported) {
                        is BaseFunction -> {
                            // 如果是函数，不传参数调用（registry 已通过 $registry 全局变量访问）
                            // 这样开发模式和插件模式的代码就完全一致了
                            Log.d("Plugins.load", "module.exports 是函数，调用它（不传参数，使用全局 \$registry）")
                            val global = scriptRuntime.topLevelScope
                            val scope = moduleExported.parentScope ?: global
                            callFunction(scriptRuntime, moduleExported, scope, global, emptyArray())
                        }
                        is ScriptableObject -> {
                            // 如果是对象，直接返回
                            Log.d("Plugins.load", "module.exports 是对象，直接返回")
                            moduleExported
                        }
                        else -> {
                            // 其他类型也直接返回
                            Log.d("Plugins.load", "module.exports 是其他类型: ${moduleExported?.javaClass?.simpleName}")
                            moduleExported
                        }
                    }
                }
                scriptRuntime.files.isDir("./plugins") -> {
                    /* As project-level plugins name. */
                    js_require(scriptRuntime, "./plugins/$name")
                }
                else -> listOf(
                    "A directory named \"plugins\" containing module \"$name\"",
                    "must be found in the root directory of current project",
                ).joinToString(" ").let { s -> throw WrappedIllegalArgumentException(s) }
            }
        }

    }

}
