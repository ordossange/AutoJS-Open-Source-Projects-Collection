package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsCalendarView
import org.shanling.richauto.runtime.ScriptRuntime

class JsCalendarViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CalendarViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCalendarView

}