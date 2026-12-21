package com.securitycenter.systemhelper.apkbuilder.template

import com.securitycenter.systemhelper.core.plugin.center.PluginAbiUtils

internal object ApkBuilderTemplateAbiPolicy {

    fun isCompatible(
        supportedAbis: Collection<String>?,
        deviceAbis: Collection<String>,
    ): Boolean {
        return !PluginAbiUtils.hasMismatchWithDevice(supportedAbis, deviceAbis)
    }
}
