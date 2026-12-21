package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.widget.CompoundButton
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class CompoundButtonInflater<V : CompoundButton>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ButtonInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
