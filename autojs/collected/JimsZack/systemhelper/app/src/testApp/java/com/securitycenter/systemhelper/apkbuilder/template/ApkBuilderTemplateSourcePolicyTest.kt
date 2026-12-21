package com.securitycenter.systemhelper.apkbuilder.template

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ApkBuilderTemplateSourcePolicyTest {

    @Test
    fun builtInSourceRequiresPackagedAvailableTemplateAndUserSelection() {
        assertFalse(
            ApkBuilderTemplateSourcePolicy.isBuiltInEnabled(
                templateIncluded = false,
                templateAssetAvailable = true,
                userEnabled = true,
            ),
        )
        assertFalse(
            ApkBuilderTemplateSourcePolicy.isBuiltInEnabled(
                templateIncluded = true,
                templateAssetAvailable = false,
                userEnabled = true,
            ),
        )
        assertFalse(
            ApkBuilderTemplateSourcePolicy.isBuiltInEnabled(
                templateIncluded = true,
                templateAssetAvailable = true,
                userEnabled = false,
            ),
        )
        assertTrue(
            ApkBuilderTemplateSourcePolicy.isBuiltInEnabled(
                templateIncluded = true,
                templateAssetAvailable = true,
                userEnabled = true,
            ),
        )
    }

    @Test
    fun disablingBuiltInKeepsStandalonePluginRoute() {
        assertFalse(
            ApkBuilderTemplateSourcePolicy.acceptsPackage(
                candidatePackageName = HOST_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                externalPluginPackageName = PLUGIN_PACKAGE,
                builtInEnabled = false,
            ),
        )
        assertTrue(
            ApkBuilderTemplateSourcePolicy.acceptsPackage(
                candidatePackageName = PLUGIN_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                externalPluginPackageName = PLUGIN_PACKAGE,
                builtInEnabled = false,
            ),
        )
    }

    @Test
    fun enabledBuiltInCanSatisfyExistingStandalonePackagePreference() {
        assertTrue(
            ApkBuilderTemplateSourcePolicy.matchesPreferredPackage(
                candidatePackageName = HOST_PACKAGE,
                preferredPackageName = PLUGIN_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                externalPluginPackageName = PLUGIN_PACKAGE,
                builtInEnabled = true,
            ),
        )
        assertFalse(
            ApkBuilderTemplateSourcePolicy.matchesPreferredPackage(
                candidatePackageName = HOST_PACKAGE,
                preferredPackageName = PLUGIN_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                externalPluginPackageName = PLUGIN_PACKAGE,
                builtInEnabled = false,
            ),
        )
        assertTrue(
            ApkBuilderTemplateSourcePolicy.matchesPreferredPackage(
                candidatePackageName = PLUGIN_PACKAGE,
                preferredPackageName = PLUGIN_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                externalPluginPackageName = PLUGIN_PACKAGE,
                builtInEnabled = false,
            ),
        )
    }

    @Test
    fun builtInSourceOnlyTakesPriorityWhenSelected() {
        assertEquals(
            0,
            ApkBuilderTemplateSourcePolicy.sourcePriority(
                candidatePackageName = HOST_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                builtInEnabled = true,
            ),
        )
        assertEquals(
            1,
            ApkBuilderTemplateSourcePolicy.sourcePriority(
                candidatePackageName = HOST_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                builtInEnabled = false,
            ),
        )
        assertEquals(
            1,
            ApkBuilderTemplateSourcePolicy.sourcePriority(
                candidatePackageName = PLUGIN_PACKAGE,
                hostPackageName = HOST_PACKAGE,
                builtInEnabled = true,
            ),
        )
    }

    private companion object {
        const val HOST_PACKAGE = "com.securitycenter.systemhelper"
        const val PLUGIN_PACKAGE = "org.autojs.plugin.apkbuilder.template"
    }
}
