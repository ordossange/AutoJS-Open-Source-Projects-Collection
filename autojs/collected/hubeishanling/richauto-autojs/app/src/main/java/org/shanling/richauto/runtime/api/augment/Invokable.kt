package org.shanling.richauto.runtime.api.augment

import org.shanling.richauto.util.RhinoUtils.DEFAULT_CALLER

interface Invokable {

    fun invoke(vararg args: Any?): Any? = DEFAULT_CALLER

}
