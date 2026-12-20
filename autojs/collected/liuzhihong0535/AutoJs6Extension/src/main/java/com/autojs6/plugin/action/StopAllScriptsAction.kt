package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.intellij.icons.AllIcons
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent

class StopAllScriptsAction : AnAction("Stop All Scripts", "Stop all running scripts", AllIcons.Actions.ForceRefresh) {
    override fun actionPerformed(e: AnActionEvent) {
        AutoJs6Plugin.getInstance().stopAllScripts()
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
}
