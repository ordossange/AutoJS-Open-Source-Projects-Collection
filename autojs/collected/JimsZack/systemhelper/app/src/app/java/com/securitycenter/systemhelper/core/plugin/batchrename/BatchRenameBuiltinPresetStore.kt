package com.securitycenter.systemhelper.core.plugin.batchrename

import android.content.Context
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.presets.PresetStore
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.settings.KeyValueEditor
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.settings.KeyValueStore

internal object BatchRenameBuiltinPresetStore {

    fun create(context: Context): PresetStore =
        PresetStore(SharedPreferencesKeyValueStore(context.applicationContext))

    private class SharedPreferencesKeyValueStore(context: Context) : KeyValueStore {

        private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

        override fun getString(key: String): String? = preferences.getString(key, null)

        override fun edit(block: KeyValueEditor.() -> Unit) {
            val editor = preferences.edit()
            object : KeyValueEditor {
                override fun putString(key: String, value: String) {
                    editor.putString(key, value)
                }

                override fun remove(key: String) {
                    editor.remove(key)
                }
            }.block()
            check(editor.commit()) { "Could not persist built-in Batch Rename presets" }
        }
    }

    private const val PREFERENCES_NAME = "batch-rename-built-in"
}
