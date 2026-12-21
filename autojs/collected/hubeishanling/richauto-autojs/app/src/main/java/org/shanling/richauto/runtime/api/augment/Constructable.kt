package org.shanling.richauto.runtime.api.augment

import org.shanling.richauto.util.RhinoUtils.DEFAULT_CONSTRUCTOR

interface Constructable {

    fun construct(vararg args: Any?): Any? = DEFAULT_CONSTRUCTOR

}
