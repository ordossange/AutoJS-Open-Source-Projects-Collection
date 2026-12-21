package com.securitycenter.systemhelper.ui.main.drawer

interface IPermissionRootItem : IPermissionItem {

    fun requestWithRoot(): Boolean

    fun revokeWithRoot(): Boolean

}
