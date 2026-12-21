package com.securitycenter.systemhelper.core.plugin.explorer

import android.content.Context
import androidx.preference.PreferenceManager

internal object FileInspectorSourceStore {

    const val PREFERENCE_KEY = "file_inspector_use_built_in_source"

    fun isBuiltInEnabled(context: Context): Boolean =
        FileInspectorSourcePolicy.isBuiltInEnabled(
            PreferenceManager.getDefaultSharedPreferences(context).getBoolean(PREFERENCE_KEY, false),
        )
}
