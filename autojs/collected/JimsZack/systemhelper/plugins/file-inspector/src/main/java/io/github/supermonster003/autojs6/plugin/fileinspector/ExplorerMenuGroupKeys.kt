package io.github.supermonster003.autojs6.plugin.fileinspector

import org.autojs.plugin.explorer.api.ExplorerActionCatalogKeys

/**
 * Catalog-level keys that name the plugin's first-level menu in the host's file and directory menus (AutoJs6 6.8.1+,
 * Explorer Action protocol v27 `menuGroupLabel`, host docs/dev/explorer-action-protocol-v27.md). They have the form of
 * an action label: a string resource of this plugin and the text used when the host cannot read it. The string keys are
 * also defined by the host's source-validated Explorer Action API; this adapter keeps the source module's catalog builder
 * independent of that API's other catalog types.
 */
internal object ExplorerMenuGroupKeys {
    const val RESOURCE_NAME = ExplorerActionCatalogKeys.MENU_GROUP_LABEL_RESOURCE_NAME
    const val FALLBACK = ExplorerActionCatalogKeys.MENU_GROUP_LABEL_FALLBACK

    fun entries(resourceName: String, fallback: String): List<Pair<String, String>> =
        listOf(RESOURCE_NAME to resourceName, FALLBACK to fallback)
}
