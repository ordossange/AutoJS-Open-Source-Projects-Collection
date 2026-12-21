package org.shanling.richauto.core.automator.search

import org.shanling.richauto.core.automator.UiObject
import org.shanling.richauto.core.automator.filter.Filter

interface SearchAlgorithm {

    fun search(root: UiObject, filter: Filter, limit: Int = Int.MAX_VALUE): ArrayList<UiObject>

}