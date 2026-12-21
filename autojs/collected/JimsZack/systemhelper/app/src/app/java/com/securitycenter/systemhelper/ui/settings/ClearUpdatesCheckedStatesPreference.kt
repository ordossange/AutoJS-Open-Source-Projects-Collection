package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.securitycenter.systemhelper.core.pref.keys.MiscStateKeys
import com.securitycenter.systemhelper.theme.preference.MaterialPreference
import com.securitycenter.systemhelper.util.ViewUtils
import com.securitycenter.systemhelper.R

/**
 * Created by SuperMonster003 on May 8, 2023.
 */
class ClearUpdatesCheckedStatesPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        MiscStateKeys.clearUpdatesCheckedStates()
        ViewUtils.showToast(context, R.string.text_updates_checked_states_cleared)
        super.onClick()
    }

}
