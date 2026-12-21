package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatSpinner
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AppCompatSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SpinnerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatSpinner

}
