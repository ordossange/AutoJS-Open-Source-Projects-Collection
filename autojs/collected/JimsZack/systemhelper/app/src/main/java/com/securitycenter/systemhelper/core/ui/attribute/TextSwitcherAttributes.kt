package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import android.widget.TextSwitcher
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Strings
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class TextSwitcherAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewSwitcherAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as TextSwitcher

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("text", "nextText")) { view.setText(Strings.parse(view, it)) }
        registerAttr("currentText") { view.setCurrentText(Strings.parse(view, it)) }
    }

}
