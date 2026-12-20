package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.autojs6.plugin.connection.ConnectionState
import com.autojs6.plugin.util.ScriptBundler
import com.intellij.icons.AllIcons
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys

class RunScriptAction : AnAction("Run on AutoJs6", "Push and run current script on AutoJs6 device", AllIcons.Actions.Execute) {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: run {
            AutoJs6Plugin.getInstance().log("error", "[RunScript] No project context available")
            return
        }
        val plugin = AutoJs6Plugin.getInstance()
        plugin.log("info", "[RunScript] Action triggered, state=${plugin.state}")
        if (plugin.state != ConnectionState.CONNECTED) {
            NotificationGroupManager.getInstance()
                .getNotificationGroup("AutoJs6 Notification")
                .createNotification("Not connected to AutoJs6 device. Please connect first.", NotificationType.WARNING)
                .notify(project)
            return
        }
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE)
        if (file == null) {
            plugin.log("warn", "[RunScript] No file selected (VIRTUAL_FILE is null)")
            return
        }
        plugin.log("info", "[RunScript] File: ${file.name}, extension: ${file.extension}, path: ${file.path}")
        if (!file.extension.isJs()) {
            plugin.log("warn", "[RunScript] File extension '${file.extension}' is not JS/TS/MJS, skipping")
            return
        }
        val rawContent = String(file.contentsToByteArray(), Charsets.UTF_8)
        val content = ScriptBundler.bundle(rawContent, file.path)
        plugin.log("info", "[RunScript] Sending ${file.name} (${content.length} bytes, bundled=${content !== rawContent}")
        plugin.runScript(content, file.name, file.path)
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE)
        e.presentation.isEnabledAndVisible = file != null && file.extension.isJs()
    }

    private fun String?.isJs(): Boolean = this == "js" || this == "ts" || this == "mjs"
}
