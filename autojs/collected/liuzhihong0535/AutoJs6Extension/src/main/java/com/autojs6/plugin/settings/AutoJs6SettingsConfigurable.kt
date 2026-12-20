package com.autojs6.plugin.settings

import com.autojs6.plugin.connection.ConnectionMode
import com.intellij.openapi.options.Configurable
import com.intellij.openapi.options.ConfigurationException
import java.awt.GridBagConstraints
import java.awt.GridBagLayout
import javax.swing.*

class AutoJs6SettingsConfigurable : Configurable {
    private var panel: JPanel? = null
    private var modeCombo: JComboBox<ConnectionMode>? = null
    private var ipField: JTextField? = null
    private var portField: JTextField? = null
    private var autoConnectCheck: JCheckBox? = null

    override fun getDisplayName(): String = "AutoJs6"

    override fun createComponent(): JComponent {
        val p = JPanel(GridBagLayout())
        panel = p
        val gc = GridBagConstraints()
        gc.fill = GridBagConstraints.HORIZONTAL
        gc.anchor = GridBagConstraints.WEST
        gc.insets = java.awt.Insets(4, 8, 4, 8)

        // Connection Mode
        gc.gridx = 0; gc.gridy = 0; gc.weightx = 0.0
        p.add(JLabel("Connection Mode:"), gc)
        gc.gridx = 1; gc.weightx = 1.0
        modeCombo = JComboBox(ConnectionMode.entries.toTypedArray())
        p.add(modeCombo!!, gc)

        // Device IP
        gc.gridx = 0; gc.gridy = 1; gc.weightx = 0.0
        p.add(JLabel("Device IP:"), gc)
        gc.gridx = 1; gc.weightx = 1.0
        ipField = JTextField("192.168.1.100", 20)
        p.add(ipField!!, gc)

        // Port
        gc.gridx = 0; gc.gridy = 2; gc.weightx = 0.0
        p.add(JLabel("Port:"), gc)
        gc.gridx = 1; gc.weightx = 1.0
        portField = JTextField("7347", 10)
        p.add(portField!!, gc)

        // Auto Connect
        gc.gridx = 0; gc.gridy = 3; gc.gridwidth = 2; gc.weightx = 1.0
        autoConnectCheck = JCheckBox("Auto connect on IDE start")
        p.add(autoConnectCheck!!, gc)

        return p
    }

    override fun isModified(): Boolean {
        val state = AutoJs6SettingsState.getInstance()
        return modeCombo!!.selectedItem != state.connectionMode ||
                ipField!!.text != state.deviceIp ||
                portField!!.text.toIntOrNull() != state.port ||
                autoConnectCheck!!.isSelected != state.autoConnect
    }

    @Throws(ConfigurationException::class)
    override fun apply() {
        val state = AutoJs6SettingsState.getInstance()
        state.connectionMode = modeCombo!!.selectedItem as ConnectionMode
        state.deviceIp = ipField!!.text.trim()
        state.port = portField!!.text.toIntOrNull() ?: 7347
        state.autoConnect = autoConnectCheck!!.isSelected
    }

    override fun reset() {
        val state = AutoJs6SettingsState.getInstance()
        modeCombo!!.selectedItem = state.connectionMode
        ipField!!.text = state.deviceIp
        portField!!.text = state.port.toString()
        autoConnectCheck!!.isSelected = state.autoConnect
    }
}
