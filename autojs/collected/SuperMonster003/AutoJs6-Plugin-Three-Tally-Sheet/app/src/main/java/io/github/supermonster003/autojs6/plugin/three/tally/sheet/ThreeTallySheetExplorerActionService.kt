package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.ExplorerCatalog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.ExplorerToolActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.pluginRuntimeFields
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.toPluginInfo
import org.autojs.plugin.common.api.PluginCapabilityKeys
import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.explorer.api.ExplorerActionCapabilityKeys
import org.autojs.plugin.explorer.api.ExplorerActionPluginIds
import org.autojs.plugin.explorer.api.IExplorerActionPlugin
import org.autojs.plugin.explorer.api.IExplorerArchiveSession

/**
 * The Explorer Action service of roadmap D40 (`org.autojs.plugin.EXPLORER_ACTION`, engine `explorer-action`). Its
 * catalog holds the file manager tools of roadmap P3.5 ([ExplorerCatalog]: convert to xlsx, convert to csv, merge
 * selected, split sheets, change csv encoding), which run in [ExplorerToolActivity]. It opens no archive and describes
 * no file.
 * zh-CN: 路线图 D40 的 Explorer Action 服务 (`org.autojs.plugin.EXPLORER_ACTION`, engine `explorer-action`). 目录中是路线图 P3.5
 * 的文件管理器工具 ([ExplorerCatalog]: 转换为 xlsx, 转换为 csv, 合并所选, 拆分 sheet, CSV 转码), 在 [ExplorerToolActivity] 中执行.
 * 不打开压缩包, 也不描述文件.
 */
class ThreeTallySheetExplorerActionService : Service() {

    override fun onBind(intent: Intent?): IBinder = binder

    private val binder = object : IExplorerActionPlugin.Stub() {

        override fun getInfo(): PluginInfo {
            enforcePluginPermission()
            return applicationContext.explorerPluginInfo()
        }

        override fun getActionCatalog(): Bundle {
            enforcePluginPermission()
            return catalog()
        }

        override fun openArchive(source: ParcelFileDescriptor?, request: Bundle?): IExplorerArchiveSession? {
            enforcePluginPermission()
            source?.close()
            return null
        }

        override fun openArchiveV11(source: ParcelFileDescriptor?, request: Bundle?): Bundle? {
            enforcePluginPermission()
            source?.close()
            return null
        }

        override fun getHostFileInfo(source: ParcelFileDescriptor?, request: Bundle?): Bundle? {
            enforcePluginPermission()
            source?.close()
            return null
        }

    }

    private fun enforcePluginPermission() = enforceCallingOrSelfPermission(
        ThreeTallySheetContract.PLUGIN_PERMISSION,
        "3-Tally Sheet file menu entries require the AutoJs6 plugin permission",
    )

    internal companion object {

        /**
         * The catalog: the protocol version, the menu group and the tools of roadmap P3.5 ([ExplorerCatalog]).
         * zh-CN: 目录: 协议版本, 菜单组与路线图 P3.5 的工具 ([ExplorerCatalog]).
         */
        fun catalog(): Bundle = ExplorerCatalog.catalog()

        private fun capabilities(): Bundle = Bundle().apply {
            putLong(PluginCapabilityKeys.REQUIRES_HOST_VERSION, ThreeTallySheetContract.REQUIRED_HOST_VERSION)
            putInt(ExplorerActionCapabilityKeys.PROTOCOL_VERSION, ThreeTallySheetContract.EXPLORER_PROTOCOL_VERSION)
        }

        /**
         * The plugin identity with the Explorer Action engine (the AutoJs4 Runtime form).
         * zh-CN: 带 Explorer Action engine 的插件身份 (AutoJs4 Runtime 同款).
         */
        fun Context.explorerPluginInfo(): PluginInfo = pluginRuntimeFields().toPluginInfo().apply {
            engine = ExplorerActionPluginIds.ENGINE
            supportedAbis = emptyArray()
            capabilities = capabilities()
        }

    }

}
