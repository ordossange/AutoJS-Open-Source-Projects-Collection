package org.shanling.richauto.theme.widget

import android.content.Context
import android.util.AttributeSet
import com.google.android.material.textfield.TextInputLayout
import org.shanling.richauto.theme.ThemeColor
import org.shanling.richauto.theme.ThemeColorHelper
import org.shanling.richauto.theme.ThemeColorManager
import org.shanling.richauto.theme.ThemeColorMutable

/**
 * Created by SuperMonster003 on May 6, 2025.
 */
class ThemeColorTextInputLayout : TextInputLayout, ThemeColorMutable {

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init()
    }

    private fun init() {
        ThemeColorManager.add(this)
    }

    override fun onGlobalLayout() {
        super.onGlobalLayout()

        val editText = editText ?: return
        ThemeColorHelper.setThemeColorPrimary(editText, true)
    }

    override fun setThemeColor(color: ThemeColor) {
        ThemeColorHelper.setColorPrimary(this, color.colorPrimary, true)
    }

}
