package org.shanling.richauto.core.ui.inflater.inflaters

import android.widget.CompoundButton
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class CompoundButtonInflater<V : CompoundButton>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ButtonInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
