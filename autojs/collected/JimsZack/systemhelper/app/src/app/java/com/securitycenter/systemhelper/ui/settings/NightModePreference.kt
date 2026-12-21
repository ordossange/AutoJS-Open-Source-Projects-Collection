package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.os.Bundle
import android.util.AttributeSet
import com.afollestad.materialdialogs.MaterialDialog
import com.securitycenter.systemhelper.core.pref.keys.AppearanceKeys
import com.securitycenter.systemhelper.theme.preference.MaterialListPreference
import com.securitycenter.systemhelper.util.StringUtils.key
import com.securitycenter.systemhelper.util.ViewUtils
import com.securitycenter.systemhelper.R

class NightModePreference : MaterialListPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) :
            super(context, attrs, defStyleAttr, defStyleRes, createDefaultBundle(context))

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) :
            super(context, attrs, defStyleAttr, 0, createDefaultBundle(context))

    constructor(context: Context, attrs: AttributeSet?) :
            super(context, attrs, 0, 0, createDefaultBundle(context))

    constructor(context: Context) :
            super(context, null, 0, 0, createDefaultBundle(context))

    override fun onChangeConfirmed(dialog: MaterialDialog) {
        super.onChangeConfirmed(dialog)

        when (dialog.items?.get(dialog.selectedIndex)?.toString()) {
            prefContext.getString(R.string.entry_night_mode_follow_system) -> {
                ViewUtils.setDefaultNightMode(ViewUtils.MODE.FOLLOW)
                AppearanceKeys.AUTO_NIGHT_MODE_ENABLED.set(true)
                AppearanceKeys.NIGHT_MODE_ENABLED.set(ViewUtils.isSystemDarkModeEnabled(prefContext))
            }
            prefContext.getString(R.string.entry_night_mode_always_on) -> {
                ViewUtils.setDefaultNightMode(ViewUtils.MODE.NIGHT)
                AppearanceKeys.AUTO_NIGHT_MODE_ENABLED.set(false)
                AppearanceKeys.NIGHT_MODE_ENABLED.set(true)
            }
            prefContext.getString(R.string.entry_night_mode_always_off) -> {
                ViewUtils.setDefaultNightMode(ViewUtils.MODE.DAY)
                AppearanceKeys.AUTO_NIGHT_MODE_ENABLED.set(false)
                AppearanceKeys.NIGHT_MODE_ENABLED.set(false)
            }
            else -> Unit
        }
    }

    companion object {

        private fun createDefaultBundle(context: Context) = Bundle().apply {
            if (!ViewUtils.AutoNightMode.isFunctional()) {
                putString(key(R.string.key_pref_bundle_default_item), context.getString(R.string.key_night_mode_always_off))
                putIntegerArrayList(key(R.string.key_pref_bundle_disabled_items), arrayListOf(R.string.key_night_mode_follow_system))
            }
        }

    }

}
