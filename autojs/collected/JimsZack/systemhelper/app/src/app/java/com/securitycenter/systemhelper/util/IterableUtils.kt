package com.securitycenter.systemhelper.util

import com.securitycenter.systemhelper.util.StringUtils.looseKey

object IterableUtils {

    @JvmStatic
    fun Iterable<String>.containsLoosely(value: String): Boolean {
        val key = value.looseKey()
        return any { it.looseKey() == key }
    }

}