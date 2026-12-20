package org.autojs.plugin.tesseract

import android.content.Context

/**
 * AutoX 插件入口注册类。
 * 通过反射被宿主 App 的 Plugin.load() 调用。
 */
object PluginRegistry {

    @JvmStatic
    fun loadDefault(
        context: Context,
        selfContext: Context,
        runtime: Any?,
        topLevelScope: Any?
    ): Any {
        return TesseractPlugin(context, selfContext)
    }
}
