package org.shanling.richauto.app.tool

import android.content.Context
import org.shanling.richauto.core.pref.Pref
import org.shanling.richauto.network.DiscoveryService
import org.shanling.richauto.ui.main.drawer.DrawerMenuItemCustomHelper
import org.shanling.richauto.util.ViewUtils

/**
 * 网络发现服务工具类
 */
open class DiscoveryServiceTool(context: Context) : DrawerMenuItemCustomHelper(context) {

    companion object {
        private const val KEY_DISCOVERY_SERVICE_ENABLED = "key_discovery_service_enabled"
        
        @Volatile
        private var instance: DiscoveryService? = null

        fun getInstance(context: Context): DiscoveryService {
            return instance ?: synchronized(this) {
                instance ?: DiscoveryService(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }

    private val discoveryService: DiscoveryService = getInstance(context)

    override val isActive: Boolean
        get() = isRunning()

    override fun toggle(): Boolean {
        return if (isRunning()) {
            stop()
            true
        } else {
            start()
        }
    }

    /**
     * 启动服务
     */
    fun start(): Boolean {
        val success = discoveryService.start()
        if (success) {
            setEnabled(true)
            ViewUtils.showToast(context, "网络发现服务已启动 (端口: ${discoveryService.getPort()})")
        } else {
            ViewUtils.showToast(context, "网络发现服务启动失败")
        }
        return success
    }

    /**
     * 停止服务
     */
    fun stop() {
        discoveryService.stop()
        setEnabled(false)
        ViewUtils.showToast(context, "网络发现服务已停止")
    }

    /**
     * 检查服务是否正在运行
     */
    fun isRunning(): Boolean = discoveryService.isServiceRunning()

    /**
     * 获取服务启用状态（从配置中）
     */
    fun isEnabled(): Boolean {
        return Pref.getBoolean(KEY_DISCOVERY_SERVICE_ENABLED, false)
    }

    /**
     * 设置服务启用状态
     */
    private fun setEnabled(enabled: Boolean) {
        Pref.putBoolean(KEY_DISCOVERY_SERVICE_ENABLED, enabled)
    }

    /**
     * 如果之前启用过，则自动启动服务
     */
    fun startIfEnabled() {
        if (isEnabled() && !isRunning()) {
            discoveryService.start()
        }
    }
}
