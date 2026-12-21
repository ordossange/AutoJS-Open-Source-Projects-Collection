package org.shanling.richauto.core.automator.filter

import org.shanling.richauto.core.automator.UiObject

/**
 * Created by Stardust on Mar 9, 2017.
 */
interface Filter {

    fun filter(node: UiObject): Boolean

}
