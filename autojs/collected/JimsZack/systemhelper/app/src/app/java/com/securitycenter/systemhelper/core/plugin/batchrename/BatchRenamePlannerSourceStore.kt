package com.securitycenter.systemhelper.core.plugin.batchrename

import android.content.Context
import androidx.preference.PreferenceManager

internal object BatchRenamePlannerSourceStore {

    const val PREFERENCE_KEY = "batch_rename_use_built_in_planner"

    fun isBuiltInEnabled(context: Context): Boolean =
        PreferenceManager.getDefaultSharedPreferences(context).getBoolean(PREFERENCE_KEY, false)
}
