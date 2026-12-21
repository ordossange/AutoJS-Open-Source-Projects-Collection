package org.shanling.richauto.core.automator.filter

import org.shanling.richauto.core.automator.UiObject

/**
 * Created by SuperMonster003 on Jun 10, 2022.
 */
 
interface KeysGetter {

    fun getKeys(nodeInfo: UiObject): List<CharSequence?>
    
}
