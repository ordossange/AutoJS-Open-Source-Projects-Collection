package com.securitycenter.systemhelper.apkbuilder.template

import android.content.Context
import androidx.preference.PreferenceManager
import com.securitycenter.systemhelper.BuildConfig
import org.autojs.plugin.apkbuilder.template.impl.ApkBuilderTemplateMetadata

object ApkBuilderTemplateSourceStore {

    const val PREFERENCE_KEY = "apk_builder_template_use_built_in_source"

    fun isBuiltInEnabled(context: Context): Boolean {
        val selected = PreferenceManager.getDefaultSharedPreferences(context)
            .getBoolean(PREFERENCE_KEY, false)
        return ApkBuilderTemplateSourcePolicy.isBuiltInEnabled(
            templateIncluded = BuildConfig.APK_BUILDER_BUILT_IN_TEMPLATE_INCLUDED,
            templateAssetAvailable = ApkBuilderTemplateMetadata.hasTemplateAsset(context),
            userEnabled = selected,
        )
    }
}
