package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatTextView
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AppCompatTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatTextView

}
