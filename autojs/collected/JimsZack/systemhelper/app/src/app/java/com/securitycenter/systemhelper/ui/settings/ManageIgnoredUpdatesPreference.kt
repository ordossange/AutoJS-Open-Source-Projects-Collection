package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.content.SharedPreferences
import android.util.AttributeSet
import androidx.preference.Preference.SummaryProvider
import com.securitycenter.systemhelper.core.pref.Pref
import com.securitycenter.systemhelper.core.pref.keys.UpdatesKeys
import com.securitycenter.systemhelper.theme.preference.MaterialPreference
import com.securitycenter.systemhelper.util.UpdateUtils
import com.securitycenter.systemhelper.R

/**
 * Created by SuperMonster003 on Sep 25, 2022.
 */
class ManageIgnoredUpdatesPreference : MaterialPreference, SharedPreferences.OnSharedPreferenceChangeListener {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    init {
        Pref.registerOnSharedPreferenceChangeListener(this)
        summaryProvider = SummaryProvider<ManageIgnoredUpdatesPreference> {
            UpdatesKeys.ignoredUpdates().let {
                prefContext.resources.getQuantityString(R.plurals.text_items_total_sum_with_colon, it.size, it.size)
            }
        }
    }

    override fun onClick() {
        UpdateUtils.manageIgnoredUpdates(prefContext)
        super.onClick()
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences?, key: String?) = notifyChanged()

}
