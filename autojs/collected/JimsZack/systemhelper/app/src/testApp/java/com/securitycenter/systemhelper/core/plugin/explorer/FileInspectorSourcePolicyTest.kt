package com.securitycenter.systemhelper.core.plugin.explorer

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FileInspectorSourcePolicyTest {

    @Test
    fun onlyTheHostPackageAndFileInspectorIdentityCanUseTheBuiltInSource() {
        assertTrue(
            FileInspectorSourcePolicy.isBuiltInCandidate(
                candidatePackageName = "com.example.host",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
            ),
        )
        assertFalse(
            FileInspectorSourcePolicy.isBuiltInCandidate(
                candidatePackageName = "com.example.external",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
            ),
        )
        assertFalse(
            FileInspectorSourcePolicy.isBuiltInCandidate(
                candidatePackageName = "com.example.host",
                hostPackageName = "com.example.host",
                pluginId = "other-plugin",
            ),
        )
    }

    @Test
    fun authorizationIsBypassedOnlyForTheHostFileInspectorService() {
        assertFalse(
            FileInspectorSourcePolicy.shouldEnforceAuthorization(
                candidatePackageName = "com.example.host",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
            ),
        )
        assertTrue(
            FileInspectorSourcePolicy.shouldEnforceAuthorization(
                candidatePackageName = "com.example.external",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
            ),
        )
        assertTrue(
            FileInspectorSourcePolicy.shouldEnforceAuthorization(
                candidatePackageName = "com.example.host",
                hostPackageName = "com.example.host",
                pluginId = "other-plugin",
            ),
        )
    }

    @Test
    fun builtInSourceRemainsOffUntilExplicitlyEnabled() {
        assertFalse(FileInspectorSourcePolicy.isBuiltInEnabled(userEnabled = false))
        assertTrue(FileInspectorSourcePolicy.isBuiltInEnabled(userEnabled = true))
    }

    @Test
    fun standalonePluginRemainsTheFallbackUntilABuiltInActionIsResolved() {
        assertTrue(
            FileInspectorSourcePolicy.shouldKeepExternalAction(
                candidatePackageName = "com.example.external",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
                builtInEnabled = true,
                builtInActionResolved = false,
            ),
        )
        assertFalse(
            FileInspectorSourcePolicy.shouldKeepExternalAction(
                candidatePackageName = "com.example.external",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
                builtInEnabled = true,
                builtInActionResolved = true,
            ),
        )
        assertTrue(
            FileInspectorSourcePolicy.shouldKeepExternalAction(
                candidatePackageName = "com.example.external",
                hostPackageName = "com.example.host",
                pluginId = FileInspectorSourcePolicy.PLUGIN_ID,
                builtInEnabled = false,
                builtInActionResolved = true,
            ),
        )
    }
}
