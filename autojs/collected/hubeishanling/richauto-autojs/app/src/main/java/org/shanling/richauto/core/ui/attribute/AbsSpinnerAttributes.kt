package org.shanling.richauto.core.ui.attribute

import android.view.View
import android.widget.AbsSpinner
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class AbsSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AdapterViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AbsSpinner

}
