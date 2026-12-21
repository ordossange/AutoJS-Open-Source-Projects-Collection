package com.securitycenter.systemhelper.ui.settings.transfer

import android.content.Context
import android.content.Intent
import android.util.AttributeSet
import com.securitycenter.systemhelper.theme.preference.MaterialPreference

/**
 * Settings > Config > "Manage SystemHelper settings" (docs/settings/ROADMAP.md D4), after the shortcut backup.
 * zh-CN: 设置 > 配置 > "管理 SystemHelper 设置" (ROADMAP D4), 位于快捷方式备份之后.
 */
class SettingsTransferPreference(context: Context, attrs: AttributeSet?) : MaterialPreference(context, attrs) {
    override fun onClick() {
        context.startActivity(Intent(context, SettingsTransferActivity::class.java))
    }
}
