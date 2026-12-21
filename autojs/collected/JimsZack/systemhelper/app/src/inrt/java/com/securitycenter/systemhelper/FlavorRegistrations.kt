package com.securitycenter.systemhelper

import android.app.Application

/**
 * The inrt copy of the start-up registrations (docs/inrt-slim/ROADMAP.md S2): a packaged application keeps the defaults of
 * the registration points (for example [com.securitycenter.systemhelper.runtime.api.ActivityShortForms.PACKAGED_APP],
 * [com.securitycenter.systemhelper.engine.NodeBridgePluginModules.PACKAGED_APP] and the empty service slots of
 * [com.securitycenter.systemhelper.runtime.ScriptRuntimeHostServices], P6.25, D62, D63). The signatures match the app flavor copy.
 * zh-CN: 启动注册的 inrt 副本 (docs/inrt-slim/ROADMAP.md S2): 打包应用沿用各注册点的默认值 (例如
 * [com.securitycenter.systemhelper.runtime.api.ActivityShortForms.PACKAGED_APP], [com.securitycenter.systemhelper.engine.NodeBridgePluginModules.PACKAGED_APP]
 * 与 [com.securitycenter.systemhelper.runtime.ScriptRuntimeHostServices] 的空服务槽位, P6.25, D62, D63). 签名与 app 风味副本一致.
 */
object FlavorRegistrations {

    /** A packaged application registers nothing. zh-CN: 打包应用不登记任何内容. */
    @JvmStatic
    fun install(@Suppress("UNUSED_PARAMETER") application: Application) = Unit

    /** A packaged application has no host page to set up. zh-CN: 打包应用没有需要准备的宿主页面. */
    @JvmStatic
    fun initializeMainProcess(@Suppress("UNUSED_PARAMETER") application: Application) = Unit

    /** A packaged application has none of the host's start-up maintenance. zh-CN: 打包应用没有宿主的启动维护. */
    @JvmStatic
    fun scheduleMaintenance(@Suppress("UNUSED_PARAMETER") application: Application) = Unit

}
