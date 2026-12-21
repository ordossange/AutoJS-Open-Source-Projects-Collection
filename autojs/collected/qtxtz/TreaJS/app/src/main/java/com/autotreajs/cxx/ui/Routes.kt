package com.autotreajs.cxx.ui

/**
 * 集中管理所有页面路由定义
 * 参考 Auto.js Pro 的导航体系：首页、编辑器、示例、控制台、设置
 */
object Routes {
    const val HOME = "home"
    const val EDITOR = "editor"
    const val SAMPLES = "samples"
    const val CONSOLE = "console"
    const val SETTINGS = "settings"
    const val ABOUT = "about"

    /**
     * 构造带参数的编辑器路由
     * @param filePath 要打开的文件路径，为空表示新建文件
     */
    fun editor(filePath: String = "") = if (filePath.isBlank()) {
        EDITOR
    } else {
        "$EDITOR?filePath=$filePath"
    }
}

/**
 * 底部导航项定义
 */
sealed class NavItem(
    val route: String,
    val label: String,
    val icon: String
) {
    object Home : NavItem(Routes.HOME, "脚本", "\uD83D\uDCC1")
    object Samples : NavItem(Routes.SAMPLES, "示例", "\uD83D\uDCA1")
    object Console : NavItem(Routes.CONSOLE, "控制台", "\uD83D\uDDF3")
    object Settings : NavItem(Routes.SETTINGS, "设置", "\u2699\uFE0F")

    companion object {
        val items = listOf(Home, Samples, Console, Settings)
    }
}

/**
 * 页面状态管理 - 用于跨组件通信
 */
object PageState {
    /** 当前打开的脚本文件路径 */
    @Volatile
    var currentScriptPath: String? = null

    /** 是否有脚本正在运行 */
    @Volatile
    var isScriptRunning: Boolean = false

    /** 最近打开的文件列表 */
    val recentFiles = mutableListOf<String>()

    /** 添加最近打开的文件 */
    @Synchronized
    fun addRecentFile(path: String) {
        recentFiles.remove(path)
        recentFiles.add(0, path)
        if (recentFiles.size > 10) {
            recentFiles.removeLast()
        }
    }

    /** 清除最近文件记录 */
    @Synchronized
    fun clearRecentFiles() {
        recentFiles.clear()
    }
}
