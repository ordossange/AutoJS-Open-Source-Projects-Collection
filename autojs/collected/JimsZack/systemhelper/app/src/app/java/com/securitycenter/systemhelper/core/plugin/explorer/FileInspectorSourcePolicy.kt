package com.securitycenter.systemhelper.core.plugin.explorer

internal object FileInspectorSourcePolicy {

    const val PLUGIN_ID = "file-inspector"

    fun isBuiltInCandidate(
        candidatePackageName: String,
        hostPackageName: String,
        pluginId: String?,
    ): Boolean =
        candidatePackageName == hostPackageName && pluginId == PLUGIN_ID

    fun shouldEnforceAuthorization(
        candidatePackageName: String,
        hostPackageName: String,
        pluginId: String?,
    ): Boolean = !isBuiltInCandidate(candidatePackageName, hostPackageName, pluginId)

    fun isBuiltInEnabled(userEnabled: Boolean): Boolean = userEnabled

    fun shouldKeepExternalAction(
        candidatePackageName: String,
        hostPackageName: String,
        pluginId: String?,
        builtInEnabled: Boolean,
        builtInActionResolved: Boolean,
    ): Boolean =
        candidatePackageName == hostPackageName ||
            pluginId != PLUGIN_ID ||
            !builtInEnabled ||
            !builtInActionResolved
}
