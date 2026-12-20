package io.github.supermonster003.autojs6.toolsample.ktsample

import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.tool.api.PluginToolCall
import org.autojs.plugin.tool.api.PluginToolErrorCodes
import org.autojs.plugin.tool.api.PluginToolException
import org.autojs.plugin.tool.api.PluginToolProviderService
import org.autojs.plugin.tool.api.PluginToolResult

/**
 * The plugin tool provider of this sample. PluginToolProviderService answers the Binder calls of AutoJs6 (version checks,
 * worker threads, cancel, limits); this class only says who the plugin is, which tools it has and how they run.
 */
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        description = getString(R.string.plugin_description)
        instruction = "plugins.tools.call(\"ktsample_hash\", {file: \"a.txt\"})"
        author = "SuperMonster003"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
        id = "toolsample-kotlin"
        engine = "toolsample"
        variant = "kotlin"
        supportedAbis = arrayOf("noarch")
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        "thumbnail" -> ThumbnailTool.run(call)
        "split" -> SplitTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
