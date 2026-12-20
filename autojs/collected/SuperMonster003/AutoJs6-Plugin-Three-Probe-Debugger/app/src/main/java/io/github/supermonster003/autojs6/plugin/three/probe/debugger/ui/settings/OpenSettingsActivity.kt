package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home.HomeActivity
import org.autojs.plugin.debug.adapter.api.DebugAdapterActions

/**
 * The `OPEN_SETTINGS` entry of the debug adapter contract (roadmap P4.2, decision T150): AutoJs6's "Settings" button of
 * the debugging service starts it (exported behind the plugin permission, `debugAdapterSettingsVersion` 1); it opens the
 * settings destination of [HomeActivity] and finishes without a screen of its own. A separate activity keeps the four
 * launcher aliases the only aliases of the home screen.
 * zh-CN: 调试适配器契约的 `OPEN_SETTINGS` 入口 (路线图 P4.2, 决策 T150): AutoJs6 调试服务的 "设置" 按钮启动它 (在插件权限后导出,
 * `debugAdapterSettingsVersion` 为 1); 它打开 [HomeActivity] 的设置目的地后结束, 自身不显示界面. 独立的 Activity 使首页仍只有四个启动器 alias.
 */
class OpenSettingsActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runCatching {
            startActivity(Intent(this, HomeActivity::class.java).setAction(DebugAdapterActions.OPEN_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
        finish()
    }

}
