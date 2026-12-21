package com.securitycenter.systemhelper.script

import com.securitycenter.systemhelper.BuildConfig

/** Stable host-flavor admission policy for the independent Python Runtime plugin. */
internal object PythonRuntimeChannelPolicy {

    /** The normal SystemHelper app always exposes the host adapter; packaged INRT apps do not. */
    fun isEnabled(isInrt: Boolean): Boolean = !isInrt

    val isEnabledForCurrentBuild: Boolean
        get() = isEnabled(
            isInrt = BuildConfig.isInrt,
        )
}
