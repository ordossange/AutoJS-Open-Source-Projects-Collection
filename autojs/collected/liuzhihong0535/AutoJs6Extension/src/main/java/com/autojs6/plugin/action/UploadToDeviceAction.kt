package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.autojs6.plugin.connection.ConnectionState
import com.intellij.icons.AllIcons
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.editor.Document
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.vfs.VfsUtil

class UploadToDeviceAction : AnAction(
    "Upload to AutoJs6",
    "Upload current file to AutoJs6 device",
    AllIcons.Actions.Upload
) {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val plugin = AutoJs6Plugin.getInstance()
        if (plugin.state != ConnectionState.CONNECTED) {
            NotificationGroupManager.getInstance()
                .getNotificationGroup("AutoJs6 Notification")
                .createNotification("Not connected to AutoJs6 device.", NotificationType.WARNING)
                .notify(project)
            return
        }

        val file = e.getData(CommonDataKeys.VIRTUAL_FILE) ?: return
        val document: Document? = FileDocumentManager.getInstance().getDocument(file)
        if (document == null) return
        val content = document.text

        val projectBasePath = project.basePath?.let { java.io.File(it).name } ?: "AutoJs6"
        val relativePath = VfsUtil.getRelativePath(file, project.baseDir) ?: file.name
        val defaultPath = "/sdcard/脚本/$projectBasePath/$relativePath"
        val remotePath = Messages.showInputDialog(
            project,
            "Remote path on device:",
            "Upload to AutoJs6",
            null,
            defaultPath,
            null,
            null
        ) ?: return

        val jsonContent = content.toJsonLiteral()
        val script = """
            files.createWithDirs("$remotePath");
            files.write("$remotePath", $jsonContent);
            console.log("[Upload] Saved to $remotePath (" + ${content.length} + " bytes)");
        """.trimIndent()
        plugin.log("info", "[Upload] Writing $remotePath (${content.length} bytes)...")
        plugin.runScript(script, "__upload__", remotePath)
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE)
        val connected = AutoJs6Plugin.getInstance().state == ConnectionState.CONNECTED
        e.presentation.isEnabledAndVisible = file != null && connected
    }
}

private fun String.toJsonLiteral(): String {
    val sb = StringBuilder()
    sb.append("\"")
    for (c in this) {
        when (c) {
            '"' -> sb.append("\\\"")
            '\\' -> sb.append("\\\\")
            '\n' -> sb.append("\\n")
            '\r' -> sb.append("\\r")
            '\t' -> sb.append("\\t")
            else -> sb.append(c)
        }
    }
    sb.append("\"")
    return sb.toString()
}
