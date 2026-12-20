package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.intellij.icons.AllIcons
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent

class StopScriptAction : AnAction("Stop Script", "Stop current running script", AllIcons.Actions.Pause) {
    override fun actionPerformed(e: AnActionEvent) {
        AutoJs6Plugin.getInstance().stopScript()
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
}
