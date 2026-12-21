package org.autojs.autojs.ui.launcher

import android.content.Context
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import org.autojs.autojs.ui.enhancedfloaty.FloatyService
import org.autojs.autojs.ui.enhancedfloaty.FloatyWindow
import org.autojs.autojs6.R

/**
 * 自定义悬浮窗
 * 显示三个功能：运行状态、开始/停止脚本、关闭悬浮窗
 */
class CustomFloatyWindow(
    private val context: Context,
    private val actionCallback: (Action) -> Unit
) : FloatyWindow() {

    enum class Action {
        START_STOP_SCRIPT,
        CLOSE_FLOATY
    }

    private var statusText: TextView? = null
    private var toggleButton: Button? = null
    private var closeButton: Button? = null

    private var isScriptRunning = false
    private var isDragging = false
    private var initialX = 0
    private var initialY = 0
    private var initialTouchX = 0f
    private var initialTouchY = 0f

    override fun onCreateView(service: FloatyService): View {
        return createFloatyView(service)
    }

    override fun onCreateWindowLayoutParams(): WindowManager.LayoutParams {
        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE
        }

        return WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 100
            y = 100
        }
    }

    override fun onServiceDestroy(service: FloatyService) {
        // 清理资源
    }

    private fun createFloatyView(context: Context): View {
        // 创建主容器
        val container = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundResource(android.R.drawable.dialog_holo_dark_frame)
            setPadding(20, 16, 20, 16)
            elevation = 8f
        }

        // 状态显示文本
        statusText = TextView(context).apply {
            text = "● 未运行"
            textSize = 16f
            setTextColor(Color.parseColor("#FF5722")) // 橙红色表示未运行
            gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }

        // 开始/停止按钮
        toggleButton = Button(context).apply {
            text = "▶ 开始"
            textSize = 14f
            setBackgroundColor(Color.parseColor("#4CAF50")) // 绿色
            setTextColor(Color.WHITE)
            setPadding(24, 12, 24, 12)
            isAllCaps = false
            setOnClickListener {
                if (!isDragging) {
                    actionCallback(Action.START_STOP_SCRIPT)
                }
            }
        }

        // 关闭按钮
        closeButton = Button(context).apply {
            text = "✕ 关闭"
            textSize = 14f
            setBackgroundColor(Color.parseColor("#757575")) // 灰色
            setTextColor(Color.WHITE)
            setPadding(24, 12, 24, 12)
            isAllCaps = false
            setOnClickListener {
                if (!isDragging) {
                    actionCallback(Action.CLOSE_FLOATY)
                }
            }
        }

        // 添加到容器
        container.addView(statusText, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            gravity = Gravity.CENTER
            bottomMargin = 8
        })

        container.addView(toggleButton, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = 8
        })

        container.addView(closeButton, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))

        setupTouchListener(container)
        return container
    }

    private fun setupTouchListener(view: View) {
        view.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    isDragging = false
                    initialX = windowLayoutParams?.x ?: 0
                    initialY = windowLayoutParams?.y ?: 0
                    initialTouchX = event.rawX
                    initialTouchY = event.rawY
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val deltaX = event.rawX - initialTouchX
                    val deltaY = event.rawY - initialTouchY

                    // 如果移动距离超过阈值，认为是拖拽
                    if (Math.abs(deltaX) > 10 || Math.abs(deltaY) > 10) {
                        isDragging = true
                        windowLayoutParams?.let { params ->
                            params.x = initialX + deltaX.toInt()
                            params.y = initialY + deltaY.toInt()
                            updateWindowLayoutParams(params)
                        }
                    }
                    true
                }
                MotionEvent.ACTION_UP -> {
                    // 延迟重置拖拽状态，避免点击事件被误触发
                    view.postDelayed({
                        isDragging = false
                    }, 100)
                    true
                }
                else -> false
            }
        }
    }

    /**
     * 更新脚本运行状态
     */
    fun updateScriptStatus(running: Boolean) {
        isScriptRunning = running
        statusText?.apply {
            text = if (running) "● 运行中" else "● 未运行"
            setTextColor(Color.parseColor(if (running) "#4CAF50" else "#FF5722"))
        }
        toggleButton?.apply {
            text = if (running) "⏸ 停止" else "▶ 开始"
            setBackgroundColor(Color.parseColor(if (running) "#FF9800" else "#4CAF50"))
        }
    }

    /**
     * 关闭悬浮窗
     */
    override fun close() {
        super.close()
    }
}
