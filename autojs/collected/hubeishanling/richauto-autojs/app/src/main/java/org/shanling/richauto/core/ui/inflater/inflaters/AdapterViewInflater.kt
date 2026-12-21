package org.shanling.richauto.core.ui.inflater.inflaters

import android.widget.AdapterView
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class AdapterViewInflater<V : AdapterView<*>>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewGroupInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
