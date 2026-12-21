package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.content.Intent
import android.util.AttributeSet
import com.securitycenter.systemhelper.theme.preference.MaterialPreference
import com.securitycenter.systemhelper.ui.edit.keyboard.SymbolsSettingsActivity
import com.securitycenter.systemhelper.util.IntentUtils.startSafely
import com.securitycenter.systemhelper.util.ViewUtils

class EditorShortcutInputPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        if (handleUnavailableClickIfNeeded()) {
            return
        }
        Intent(prefContext, SymbolsSettingsActivity::class.java).startSafely(prefContext, true) {
            ViewUtils.showToast(prefContext, it.message, true)
        }
    }
}
