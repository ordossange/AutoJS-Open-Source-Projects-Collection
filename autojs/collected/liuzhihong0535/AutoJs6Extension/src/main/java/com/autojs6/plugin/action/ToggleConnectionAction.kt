package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.autojs6.plugin.connection.ConnectionState
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.icons.AllIcons

class ToggleConnectionAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val plugin = AutoJs6Plugin.getInstance()
        when (plugin.state) {
            ConnectionState.DISCONNECTED -> plugin.connect()
            ConnectionState.CONNECTED -> plugin.disconnect()
            ConnectionState.CONNECTING -> {}
        }
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val plugin = AutoJs6Plugin.getInstance()
        val p = e.presentation
        when (plugin.state) {
            ConnectionState.DISCONNECTED -> {
                p.text = "Connect"
                p.description = "Connect to AutoJs6 device"
                p.icon = AllIcons.Actions.Execute
            }
            ConnectionState.CONNECTING -> {
                p.text = "Connecting..."
                p.description = "Connecting to AutoJs6 device"
                p.isEnabled = false
                p.icon = AllIcons.General.InlineRefresh
            }
            ConnectionState.CONNECTED -> {
                p.text = "Disconnect"
                p.description = "Disconnect from AutoJs6 device"
                p.icon = AllIcons.Actions.Suspend
            }
        }
    }
}
