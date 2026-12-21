package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.content.SharedPreferences
import android.util.AttributeSet
import com.securitycenter.systemhelper.core.pref.Pref
import com.securitycenter.systemhelper.theme.app.ColorSelectBaseActivity
import com.securitycenter.systemhelper.theme.library.ColorSelectionStore
import com.securitycenter.systemhelper.theme.preference.MaterialPreference

class ThemeColorPreference : MaterialPreference, SharedPreferences.OnSharedPreferenceChangeListener {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    init {
        Pref.registerOnSharedPreferenceChangeListener(this)
        summaryProvider = SummaryProvider<ThemeColorPreference> { ColorSelectionStore.getCurrentColorSummary(prefContext) }
    }

    override fun onClick() {
        super.onClick()
        ColorSelectBaseActivity.launch(prefContext)
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences?, key: String?) = notifyChanged()

}
