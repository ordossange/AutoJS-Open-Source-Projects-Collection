package com.autotreajs.cxx.api

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.autotreajs.cxx.floaty.FloatyWindow
import com.autotreajs.cxx.floaty.FloatyWindowManager
import com.autotreajs.cxx.service.TreaJsFloatyService
import com.autotreajs.cxx.permission.PermissionManager
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsFloatyModule - 悬浮窗API
 * 对应AutoX的 floaty 对象
 * 支持: 菜单球、控制台、自定义文字/布局悬浮窗
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsFloatyModule(
    private val context: Context,
    @Suppress("unused") private val handler: Handler
) {
    private val windowIdGen = AtomicLong(0)
    private val customWindows = ConcurrentHashMap<Long, FloatyWindow>()

    fun showFloatyWindow() {
        handler.post {
            if (!PermissionManager.hasOverlayPermission(context)) {
                PermissionManager.requestOverlayPermission(context)
                return@post
            }
            TreaJsFloatyService.showCircularMenu(context)
        }
    }

    fun hideFloatyWindow() {
        handler.post { TreaJsFloatyService.hideCircularMenu(context) }
    }

    // ---- 自定义文字悬浮窗 ----

    fun rawWindow(
        text: String = "",
        x: Int = 100,
        y: Int = 200,
        width: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
        height: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
        textSize: Float = 14f,
        textColor: String = "#FFFFFF",
        bgColor: String = "#CC333333",
        cornerRadius: Float = 8f,
        padding: Int = 12,
        alpha: Float = 0.9f,
        draggable: Boolean = true
    ): Long {
        if (!PermissionManager.hasOverlayPermission(context)) return -1

        val id = windowIdGen.getAndIncrement()
        val parsedTextColor = parseHexColor(textColor, Color.WHITE)
        val parsedBgColor = parseHexColor(bgColor, Color.parseColor("#CC333333"))

        val window = object : FloatyWindow(context) {
            override fun onCreateView(): View {
                return TextView(context).apply {
                    this.text = text
                    this.textSize = textSize
                    setTextColor(parsedTextColor)
                    gravity = Gravity.CENTER
                    setPadding(padding, padding, padding, padding)
                    setOnClickListener {
                        // 点击可关闭
                    }
                    background = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        setCornerRadius(cornerRadius * context.resources.displayMetrics.density)
                        setColor(parsedBgColor)
                    }
                }
            }
        }.apply {
            setWindowId("floaty_custom_$id")
            setSize(width, height)
            isDraggable = draggable
            updatePosition(x, y)
            show()
        }

        customWindows[id] = window
        FloatyWindowManager.registerWindow(window)
        return id
    }

    /** 更新自定义悬浮窗文字 */
    fun updateRawWindow(windowId: Long, text: String): Boolean {
        val window = customWindows[windowId] ?: return false
        handler.post {
            val contentView = window.contentView as? TextView
            contentView?.text = text
        }
        return true
    }

    /** 关闭自定义悬浮窗 */
    fun closeRawWindow(windowId: Long) {
        val window = customWindows.remove(windowId) ?: return
        handler.post {
            FloatyWindowManager.unregisterWindow(window)
            window.hide()
        }
    }

    /** 移动自定义悬浮窗 */
    fun moveRawWindow(windowId: Long, x: Int, y: Int) {
        customWindows[windowId]?.updatePosition(x, y)
    }

    fun close() {
        handler.post {
            customWindows.values.toList().forEach {
                FloatyWindowManager.unregisterWindow(it)
                it.hide()
            }
            customWindows.clear()
            FloatyWindowManager.closeAll()
        }
    }

    /** 销毁释放所有窗口 */
    fun dispose() {
        close()
    }

    // ---- 颜色解析 ----

    private fun parseHexColor(hex: String, default: Int): Int {
        return try {
            val s = hex.trimStart('#')
            when (s.length) {
                6 -> Color.parseColor("#$s")
                8 -> Color.parseColor("#$s")
                else -> default
            }
        } catch (_: Exception) { default }
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        val module = this
        return object {
            fun show() = module.showFloatyWindow()
            fun hide() = module.hideFloatyWindow()
            fun close() = module.close()

            fun rawWindow(
                text: String, x: Int, y: Int,
                width: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
                height: Int = ViewGroup.LayoutParams.WRAP_CONTENT,
                textSize: Float = 14f, textColor: String = "#FFFFFF",
                bgColor: String = "#CC333333", cornerRadius: Float = 8f,
                padding: Int = 12, alpha: Float = 0.9f, draggable: Boolean = true
            ) = module.rawWindow(text, x, y, width, height, textSize, textColor, bgColor, cornerRadius, padding, alpha, draggable)

            fun updateRawWindow(id: Long, text: String) = module.updateRawWindow(id, text)
            fun closeRawWindow(id: Long) = module.closeRawWindow(id)
            fun moveRawWindow(id: Long, x: Int, y: Int) = module.moveRawWindow(id, x, y)
        }
    }
}
