package org.autojs.plugin.mlkit.extra

import android.content.Context
import com.google.mlkit.common.MlKit

/**
 * AutoX 插件入口注册类。
 * 在插件独立 ClassLoader 中安全初始化 MLKit 上下文。
 */
object PluginRegistry {

    @JvmStatic
    fun loadDefault(
        context: Context,
        selfContext: Context,
        runtime: Any?,
        topLevelScope: Any?
    ): Any {
        try {
            MlKit.initialize(selfContext)
        } catch (_: IllegalStateException) {
            // 若当前上下文已初始化过 MLKit 则忽略重复初始化异常
        }
        return MlKitExtraPlugin(context, selfContext)
    }
}
