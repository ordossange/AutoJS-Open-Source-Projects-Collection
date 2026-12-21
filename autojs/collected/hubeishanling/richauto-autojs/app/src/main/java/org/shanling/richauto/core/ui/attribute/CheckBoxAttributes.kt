package org.shanling.richauto.core.ui.attribute

import android.view.View
import android.widget.CheckBox
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class CheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CompoundButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as CheckBox

}
