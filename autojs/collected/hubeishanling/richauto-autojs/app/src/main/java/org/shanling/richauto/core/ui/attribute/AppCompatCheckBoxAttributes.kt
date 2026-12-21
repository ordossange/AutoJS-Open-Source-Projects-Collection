package org.shanling.richauto.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatCheckBox
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class AppCompatCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatCheckBox

}
