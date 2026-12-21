package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatCheckBox
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AppCompatCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatCheckBox

}
