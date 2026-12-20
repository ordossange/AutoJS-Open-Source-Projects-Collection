package com.autojs6.plugin.settings

import com.autojs6.plugin.connection.ConnectionMode
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.StoragePathMacros

@State(name = "AutoJs6Settings", storages = [Storage("autojs6-settings.xml")])
class AutoJs6SettingsState : PersistentStateComponent<AutoJs6SettingsState> {
    var connectionMode: ConnectionMode = ConnectionMode.SERVER_LAN
    var deviceIp: String = "192.168.1.100"
    var port: Int = 7347
    var autoConnect: Boolean = false

    override fun getState(): AutoJs6SettingsState = this

    override fun loadState(state: AutoJs6SettingsState) {
        this.connectionMode = state.connectionMode
        this.deviceIp = state.deviceIp
        this.port = state.port
        this.autoConnect = state.autoConnect
    }

    companion object {
        fun getInstance(): AutoJs6SettingsState =
            ApplicationManager.getApplication().getService(AutoJs6SettingsState::class.java)
    }
}
