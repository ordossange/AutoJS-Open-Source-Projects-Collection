package com.autojs6.plugin.console

import com.autojs6.plugin.AutoJs6Plugin
import com.autojs6.plugin.action.StopAllScriptsAction
import com.autojs6.plugin.action.StopScriptAction
import com.autojs6.plugin.action.ToggleConnectionAction
import com.autojs6.plugin.connection.ConnectionState
import com.intellij.execution.ui.ConsoleViewContentType
import com.intellij.execution.impl.ConsoleViewImpl
import com.intellij.openapi.Disposable
import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.ActionToolbar
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.icons.AllIcons
import com.intellij.openapi.actionSystem.DefaultActionGroup
import com.intellij.openapi.options.ShowSettingsUtil
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.Disposer
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.JBColor
import com.intellij.ui.content.ContentFactory
import java.awt.BorderLayout
import java.awt.Font
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.SwingConstants

class AutoJs6ConsoleView : ToolWindowFactory {

    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val consoleView = ConsoleViewImpl(project, true)

        // Toolbar
        val actionGroup = DefaultActionGroup()
        actionGroup.add(ToggleConnectionAction())
        actionGroup.add(StopScriptAction())
        actionGroup.add(StopAllScriptsAction())
        actionGroup.addSeparator()
        actionGroup.add(object : AnAction("Settings", "Open AutoJs6 connection settings", AllIcons.General.Settings) {
            override fun actionPerformed(e: AnActionEvent) {
                ShowSettingsUtil.getInstance().showSettingsDialog(e.project, "AutoJs6")
            }
            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        })
        val toolbar = ActionManager.getInstance().createActionToolbar("AutoJs6Console", actionGroup, true)
        toolbar.targetComponent = null

        // Status label
        val statusLabel = JLabel("Disconnected")
        statusLabel.font = statusLabel.font.deriveFont(Font.BOLD)
        statusLabel.horizontalAlignment = SwingConstants.RIGHT
        statusLabel.border = javax.swing.border.EmptyBorder(2, 0, 2, 8)

        // Top panel: toolbar + status
        val topPanel = JPanel(BorderLayout())
        topPanel.add(toolbar.component, BorderLayout.CENTER)
        topPanel.add(statusLabel, BorderLayout.EAST)

        val panel = JPanel(BorderLayout())
        panel.add(topPanel, BorderLayout.NORTH)
        panel.add(consoleView.component, BorderLayout.CENTER)

        val content = ContentFactory.getInstance().createContent(panel, "Device Log", false)
        toolWindow.contentManager.addContent(content)

        val plugin = AutoJs6Plugin.getInstance()

        // Update status label on connection state changes
        fun updateStatus(state: ConnectionState) {
            com.intellij.openapi.application.ApplicationManager.getApplication().invokeLater {
                when (state) {
                    ConnectionState.DISCONNECTED -> {
                        statusLabel.text = "Disconnected"
                        statusLabel.foreground = JBColor.GRAY
                    }
                    ConnectionState.CONNECTING -> {
                        statusLabel.text = "Connecting..."
                        statusLabel.foreground = JBColor.BLUE
                    }
                    ConnectionState.CONNECTED -> {
                        statusLabel.text = "Connected"
                        statusLabel.foreground = JBColor.GREEN
                    }
                }
            }
        }
        updateStatus(plugin.state)
        val stateListener: (ConnectionState) -> Unit = { updateStatus(it) }
        plugin.addStateListener(stateListener)

        // Log listener
        val logListener: (String, String) -> Unit = { level, text ->
            com.intellij.openapi.application.ApplicationManager.getApplication().invokeLater {
                val contentType = when (level) {
                    "error", "warn" -> ConsoleViewContentType.ERROR_OUTPUT
                    else -> ConsoleViewContentType.NORMAL_OUTPUT
                }
                consoleView.print(text + "\n", contentType)
            }
        }
        plugin.addLogListener(logListener)

        Disposer.register(toolWindow.disposable, Disposable {
            plugin.removeLogListener(logListener)
            plugin.removeStateListener(stateListener)
            consoleView.dispose()
        })
    }

    override fun shouldBeAvailable(project: Project): Boolean = true
}
