package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.google.android.material.tabs.TabLayout
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.runtime.ScriptRuntime

open class TabLayoutInflater<V: TabLayout>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): HorizontalScrollViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<TabLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): TabLayout {
            return TabLayout(context)
        }
    }

}
