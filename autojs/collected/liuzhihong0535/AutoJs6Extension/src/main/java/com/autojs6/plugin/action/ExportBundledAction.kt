package com.autojs6.plugin.action

import com.autojs6.plugin.AutoJs6Plugin
import com.autojs6.plugin.util.ScriptBundler
import com.intellij.icons.AllIcons
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.fileChooser.FileChooserFactory
import com.intellij.openapi.fileChooser.FileSaverDescriptor
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.vfs.VirtualFileWrapper
import java.io.File

class ExportBundledAction : AnAction(
    "Export Bundled for AutoJs6",
    "Bundle and save current script as a single file for manual transfer",
    AllIcons.Actions.Download
) {
    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val plugin = AutoJs6Plugin.getInstance()
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE) ?: run {
            plugin.log("warn", "[ExportBundled] No file selected")
            return
        }

        if (!file.extension.isJs()) {
            plugin.log("warn", "[ExportBundled] Not a JS/TS/MJS file")
            return
        }

        val rawContent = String(file.contentsToByteArray(), Charsets.UTF_8)
        val bundledContent = ScriptBundler.bundle(rawContent, file.path)

        if (bundledContent === rawContent) {
            NotificationGroupManager.getInstance()
                .getNotificationGroup("AutoJs6 Notification")
                .createNotification("No imports found in ${file.name}, nothing to bundle.", NotificationType.WARNING)
                .notify(project)
            return
        }

        val defaultName = file.nameWithoutExtension + ".bundled.js"
        val descriptor = FileSaverDescriptor("Save Bundled Script", "Choose where to save the bundled script", "js")
        val parentPath: java.nio.file.Path = file.parent?.let { java.nio.file.Paths.get(it.path) }
            ?: java.nio.file.Paths.get("/")
        val wrapper = FileChooserFactory.getInstance().createSaveFileDialog(descriptor, project)
            .save(parentPath, defaultName) ?: return

        wrapper.file.writeText(bundledContent)
        plugin.log("info", "[ExportBundled] Saved to ${wrapper.file.absolutePath} (${bundledContent.length} bytes)")

        NotificationGroupManager.getInstance()
            .getNotificationGroup("AutoJs6 Notification")
            .createNotification("Bundled script saved to ${wrapper.file.name}", NotificationType.INFORMATION)
            .notify(project)
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun update(e: AnActionEvent) {
        val file = e.getData(CommonDataKeys.VIRTUAL_FILE)
        e.presentation.isEnabledAndVisible = file != null && file.extension.isJs()
    }

    private fun String?.isJs(): Boolean = this == "js" || this == "ts" || this == "mjs"
}
