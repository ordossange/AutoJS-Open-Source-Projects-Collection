package com.securitycenter.systemhelper.core.ui.attribute

import android.graphics.Color
import android.view.View
import com.google.android.material.tabs.TabLayout
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Dimensions
import com.securitycenter.systemhelper.core.ui.inflater.util.Gravities
import com.securitycenter.systemhelper.core.ui.inflater.util.ValueMapper
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class TabLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : HorizontalScrollViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as TabLayout

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("tabGravity") { view.tabGravity = Gravities.parse(it) }
        registerAttrs(arrayOf("selectedTabIndicatorColor", "tabIndicatorColor")) { view.setSelectedTabIndicatorColor(parseColor(it)) }
        registerAttr("tabMode") { view.tabMode = TAB_MODES[it] }
        registerAttr("tabRippleColor") { view.tabRippleColor = parseColorStateList(it) }
        registerAttr("tabIconTint") { view.tabIconTint = parseColorStateList(it) }
        registerAttr("tabGravity") { view.tabGravity = Gravities.parse(it) }
        registerAttrs(arrayOf("selectedTabIndicatorGravity", "tabIndicatorGravity")) { view.setSelectedTabIndicatorGravity(Gravities.parse(it)) }
        registerAttr("selectedTabIndicator") { view.setSelectedTabIndicator(drawables.parse(view, it)) }
        registerAttr("tabSelectedTextColor") { view.setTabTextColors(view.tabTextColors?.defaultColor ?: Color.WHITE, parseColor(it)) }
        registerAttr("tabTextColor") { view.setTabTextColors(parseColor(it), view.tabTextColors?.defaultColor ?: Color.WHITE) }
        registerAttrs(arrayOf("isTabIndicatorFullWidth", "tabIndicatorFullWidth")) { view.isTabIndicatorFullWidth = it.toBoolean() }
        registerAttrs(arrayOf("isInlineLabel", "inlineLabel")) { view.isInlineLabel = it.toBoolean() }

        @Suppress("DEPRECATION")
        registerAttr("tabIndicatorHeight") { view.setSelectedTabIndicatorHeight(Dimensions.parseToIntPixel(it, view)) }
    }

    companion object {
        private val TAB_MODES = ValueMapper<Int>("tabMode")
            .map("fixed", TabLayout.MODE_FIXED)
            .map("scrollable", TabLayout.MODE_SCROLLABLE)
    }

}
