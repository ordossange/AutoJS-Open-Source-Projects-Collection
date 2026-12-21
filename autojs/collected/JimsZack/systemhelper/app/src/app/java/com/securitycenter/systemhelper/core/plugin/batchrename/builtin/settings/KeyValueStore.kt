// Modified for SystemHelper; derived from AutoJs6-Plugin-Batch-Rename at 4b2d21966451216962eafb4a11ece4899df6f80a (MPL-2.0).
package com.securitycenter.systemhelper.core.plugin.batchrename.builtin.settings

internal interface KeyValueStore {
    fun getString(key: String): String?
    fun edit(block: KeyValueEditor.() -> Unit)
}

internal interface KeyValueEditor {
    fun putString(key: String, value: String)
    fun remove(key: String)
}
