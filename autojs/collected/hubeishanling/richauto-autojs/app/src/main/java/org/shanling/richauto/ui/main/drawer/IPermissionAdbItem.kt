package org.shanling.richauto.ui.main.drawer

interface IPermissionAdbItem : IPermissionItem {

    fun requestWithAdb(): Boolean

    fun revokeWithAdb(): Boolean

}
