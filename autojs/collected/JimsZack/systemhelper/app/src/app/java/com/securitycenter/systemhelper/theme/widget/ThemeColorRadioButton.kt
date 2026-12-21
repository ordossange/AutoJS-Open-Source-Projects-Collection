package com.securitycenter.systemhelper.theme.widget

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatRadioButton
import com.securitycenter.systemhelper.theme.ThemeColor
import com.securitycenter.systemhelper.theme.ThemeColorHelper
import com.securitycenter.systemhelper.theme.ThemeColorManager
import com.securitycenter.systemhelper.theme.ThemeColorMutable

/**
 * Created by SuperMonster003 on May 6, 2025.
 */
class ThemeColorRadioButton : AppCompatRadioButton, ThemeColorMutable {

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context.withWidgetFallbackStyle(defStyleAttr, defStyleRes), attrs, defStyleAttr) {
        init()
    }

    private fun init() {
        ThemeColorManager.add(this)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        ThemeColorHelper.onAttachedToWindow(this)
    }

    override fun setThemeColor(color: ThemeColor) {
        ThemeColorHelper.setColorPrimary(this, color.colorPrimary, true)
    }

}
