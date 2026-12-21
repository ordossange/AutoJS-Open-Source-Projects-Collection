package com.securitycenter.systemhelper.core.plugin.center

import com.securitycenter.systemhelper.util.StringUtils.str
import com.securitycenter.systemhelper.R

enum class PluginMechanism(private val displayNameRes: Int) {
    AIDL(R.string.text_plugin_mechanism_aidl),
    SDK(R.string.text_plugin_mechanism_sdk),
    ;

    val displayName: String
        get() = str(displayNameRes)
}

enum class PluginActivatedState {
    NOT_SUPPORTED,
    UNKNOWN,
    RECOMMENDED,
    DONE,
}

sealed class PluginEnabledState {
    data object READY : PluginEnabledState()
    data object DISABLED : PluginEnabledState()
    data class ERROR(val error: PluginError) : PluginEnabledState()
}
