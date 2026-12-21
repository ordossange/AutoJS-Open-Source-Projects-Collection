package com.securitycenter.systemhelper.ui.edit.editor.ace

import com.securitycenter.systemhelper.BuildConfig

object AceEditorTestHooks {

    @Volatile
    var forceLargeFileNativeRoute: Boolean = false

    fun shouldForceLargeFileNativeRoute(): Boolean = BuildConfig.DEBUG && forceLargeFileNativeRoute
}
