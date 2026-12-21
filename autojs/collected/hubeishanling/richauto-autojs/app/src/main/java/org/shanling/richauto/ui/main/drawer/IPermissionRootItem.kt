package org.shanling.richauto.ui.main.drawer

interface IPermissionRootItem : IPermissionItem {

    fun requestWithRoot(): Boolean

    fun revokeWithRoot(): Boolean

}
