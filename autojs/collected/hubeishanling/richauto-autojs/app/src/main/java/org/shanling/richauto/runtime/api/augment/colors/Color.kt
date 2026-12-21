package org.shanling.richauto.runtime.api.augment.colors

import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.api.augment.Versatile
import org.shanling.richauto.runtime.exception.WrappedIllegalArgumentException

/**
 * Created by SuperMonster003 on May 26, 2024.
 */
object Color : Augmentable(), Versatile {

    init {
        originateKeyName()
    }

    override fun invoke(vararg args: Any?): ColorNativeObject = ensureArgumentsLengthInRange(args, 0..4) {
        when (it.size) {
            0 -> ColorNativeObject()
            1 -> ColorNativeObject(it[0])
            3 -> ColorNativeObject(it[0], it[1], it[2])
            4 -> ColorNativeObject(it[0], it[1], it[2], it[3])
            else -> throw WrappedIllegalArgumentException("Invalid arguments length ${it.size} for Color")
        }
    }

}
