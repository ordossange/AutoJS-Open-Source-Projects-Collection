package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.widget.AdapterView
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AdapterViewInflater<V : AdapterView<*>>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewGroupInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
