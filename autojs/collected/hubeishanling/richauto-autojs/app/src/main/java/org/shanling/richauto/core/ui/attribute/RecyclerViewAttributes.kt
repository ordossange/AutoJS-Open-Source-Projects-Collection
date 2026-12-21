package org.shanling.richauto.core.ui.attribute

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class RecyclerViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as RecyclerView

}
