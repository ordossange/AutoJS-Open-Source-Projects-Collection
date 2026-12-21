package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import android.widget.AbsSpinner
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AbsSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AdapterViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AbsSpinner

}
