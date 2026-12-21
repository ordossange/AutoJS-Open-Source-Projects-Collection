package com.securitycenter.systemhelper.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.securitycenter.systemhelper.network.UpdateChecker
import com.securitycenter.systemhelper.network.UpdateChecker.PromptMode
import com.securitycenter.systemhelper.theme.preference.MaterialPreference

/**
 * Created by SuperMonster003 on Apr 21, 2025.
 */
class CheckForUpdatesWithLocalVersionIgnoredPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        UpdateChecker.Builder(context)
            .setPromptMode(PromptMode.DIALOG)
            .build()
            .checkNow(true)
        super.onClick()
    }

}
