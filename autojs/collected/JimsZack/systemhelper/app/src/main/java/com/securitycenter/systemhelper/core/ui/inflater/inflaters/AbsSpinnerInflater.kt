package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.widget.AbsSpinner
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AbsSpinnerInflater<V : AbsSpinner>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AdapterViewInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
