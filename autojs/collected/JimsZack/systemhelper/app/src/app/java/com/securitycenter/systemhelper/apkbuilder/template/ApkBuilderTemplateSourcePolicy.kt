package com.securitycenter.systemhelper.apkbuilder.template

internal object ApkBuilderTemplateSourcePolicy {

    fun isBuiltInEnabled(
        templateIncluded: Boolean,
        templateAssetAvailable: Boolean,
        userEnabled: Boolean,
    ): Boolean = templateIncluded && templateAssetAvailable && userEnabled

    fun acceptsPackage(
        candidatePackageName: String,
        hostPackageName: String,
        externalPluginPackageName: String,
        builtInEnabled: Boolean,
    ): Boolean = when (candidatePackageName) {
        hostPackageName -> builtInEnabled
        externalPluginPackageName -> true
        else -> false
    }

    fun matchesPreferredPackage(
        candidatePackageName: String,
        preferredPackageName: String?,
        hostPackageName: String,
        externalPluginPackageName: String,
        builtInEnabled: Boolean,
    ): Boolean = preferredPackageName == null ||
            candidatePackageName == preferredPackageName ||
            (builtInEnabled &&
                    candidatePackageName == hostPackageName &&
                    preferredPackageName == externalPluginPackageName)

    fun sourcePriority(candidatePackageName: String, hostPackageName: String, builtInEnabled: Boolean): Int =
        if (builtInEnabled && candidatePackageName == hostPackageName) 0 else 1
}
