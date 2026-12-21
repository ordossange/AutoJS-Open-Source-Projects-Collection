package org.shanling.richauto.core.automator.filter

import org.shanling.richauto.core.automator.UiObject

/**
 * Created by Stardust on Mar 9, 2017.
 */
interface KeyGetter {

    fun getKey(nodeInfo: UiObject): String?

}
