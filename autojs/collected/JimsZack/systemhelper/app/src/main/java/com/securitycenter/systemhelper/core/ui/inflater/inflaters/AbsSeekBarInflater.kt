package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.widget.AbsSeekBar
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AbsSeekBarInflater<V : AbsSeekBar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ProgressBarInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
