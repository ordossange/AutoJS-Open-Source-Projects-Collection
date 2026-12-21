package com.autotreajs.cxx.floaty

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.autotreajs.cxx.util.LogCollector

/**
 * ConsoleFloatyWindow - 控制台日志透明悬浮框
 *
 * 半透明浮层显示最近日志，支持拖拽、四边角缩放、点击关闭。
 */
class ConsoleFloatyWindow(private val floatyContext: Context) : FloatyWindow(floatyContext) {

    companion object {
        private const val DEFAULT_W = 320
        private const val DEFAULT_H = 200
        private const val MIN_W = 180
        private const val MIN_H = 120
        private const val MAX_LOG_LINES = 50
        private const val REFRESH_INTERVAL = 800L
        private const val HANDLE_SIZE_DP = 48 // resize handle 触摸目标 48dp

        @Volatile
        var instance: ConsoleFloatyWindow? = null
            private set
    }

    private var logContainer: LinearLayout? = null
    private var titleView: TextView? = null
    private var logTitleText = "控制台"
    private val mainHandler = Handler(Looper.getMainLooper())
    private var onClose: (() -> Unit)? = null

    fun setOnClose(callback: () -> Unit) { onClose = callback }

    // 缩放状态
    private var isResizing = false
    private var resizeStartX = 0f
    private var resizeStartY = 0f
    private var resizeStartW = 0
    private var resizeStartH = 0

    // 拖拽状态（标题栏专用）
    private var dragStartX = 0f
    private var dragStartY = 0f
    private var dragOriginX = 0
    private var dragOriginY = 0
    private var isTitleDragging = false
    private var dragMoved = false

    private val refreshRunnable = object : Runnable {
        override fun run() {
            refreshLogs()
            mainHandler.postDelayed(this, REFRESH_INTERVAL)
        }
    }

    init {
        setWindowId("console_floaty")
        setSize(DEFAULT_W, DEFAULT_H)
        isDraggable = true
        isResizable = true
    }

    fun setCustomTitle(title: String) {
        logTitleText = title
        titleView?.text = title
    }

    override fun onCreateView(): View {
        val container = FrameLayout(floatyContext).apply {
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 12f
                setColor(Color.parseColor("#CC1A1A1A"))
                setStroke(1, Color.parseColor("#33FFFFFF"))
            }
            setPadding(6, 6, 6, 6)
        }

        val innerLayout = LinearLayout(floatyContext).apply {
            orientation = LinearLayout.VERTICAL
        }

        // 标题栏：标题 + 关闭按钮（支持拖拽）
        val titleBar = LinearLayout(floatyContext).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 4, 4, 4)
            setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        dragStartX = event.rawX
                        dragStartY = event.rawY
                        dragOriginX = this@ConsoleFloatyWindow.x
                        dragOriginY = this@ConsoleFloatyWindow.y
                        isTitleDragging = true
                        dragMoved = false
                        true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        if (!isTitleDragging) return@setOnTouchListener false
                        val dx = (event.rawX - dragStartX).toInt()
                        val dy = (event.rawY - dragStartY).toInt()
                        if (!dragMoved && kotlin.math.abs(dx) < 8 && kotlin.math.abs(dy) < 8) {
                            return@setOnTouchListener true
                        }
                        dragMoved = true
                        updatePosition(dragOriginX + dx, dragOriginY + dy)
                        true
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        isTitleDragging = false
                        dragMoved
                    }
                    else -> false
                }
            }
        }

        titleView = TextView(floatyContext).apply {
            text = logTitleText
            textSize = 11f
            setTextColor(Color.parseColor("#AAAACC"))
        }
        titleBar.addView(
            titleView,
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        )

        // 关闭按钮
        val closeBtn = TextView(floatyContext).apply {
            text = "\u2715"
            textSize = 14f
            setTextColor(Color.parseColor("#888888"))
            gravity = Gravity.CENTER
            setPadding(10, 0, 4, 0)
            setOnClickListener { hide() }
        }
        titleBar.addView(
            closeBtn,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        )
        innerLayout.addView(titleBar)

        // 日志滚动区域
        val scrollView = ScrollView(floatyContext).apply {
            setBackgroundColor(Color.TRANSPARENT)
            isVerticalScrollBarEnabled = false
        }

        logContainer = LinearLayout(floatyContext).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 2, 4, 2)
        }

        scrollView.addView(
            logContainer,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        innerLayout.addView(
            scrollView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        container.addView(innerLayout)

        // 右下角 resize handle（48dp 触摸目标）
        val handle = createResizeHandle()
        val handlePx = (HANDLE_SIZE_DP * floatyContext.resources.displayMetrics.density).toInt()
        container.addView(
            handle,
            FrameLayout.LayoutParams(handlePx, handlePx).apply {
                gravity = Gravity.BOTTOM or Gravity.END
                // 不使用负 margin 避免触摸事件分发异常
                rightMargin = 0
                bottomMargin = 0
            }
        )

        return container
    }

    /** 创建右下角缩放拖拽柄，48dp 触摸区域 + 半透明背景 + 三角图标 */
    private fun createResizeHandle(): View {
        return TextView(floatyContext).apply {
            // 半透明圆角背景，使触摸区域可见
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = floatyContext.resources.displayMetrics.density * 6f
                setColor(Color.parseColor("#33FFFFFF"))
            }
            text = "\u25E2"  // ◢ 右下角三角符号
            textSize = 16f
            setTextColor(Color.parseColor("#AAFFFFFF"))
            gravity = Gravity.BOTTOM or Gravity.END
            setPadding(0, 0, 4, 4)
            setOnTouchListener { v, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        // 递归向上阻止所有父视图拦截触摸事件，确保缩放而非拖拽
                        var parent = v.parent
                        while (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true)
                            parent = parent.parent
                        }
                        isResizing = true
                        resizeStartX = event.rawX
                        resizeStartY = event.rawY
                        resizeStartW = windowWidth
                        resizeStartH = windowHeight
                        true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        if (!isResizing) return@setOnTouchListener false
                        val dx = (event.rawX - resizeStartX).toInt()
                        val dy = (event.rawY - resizeStartY).toInt()
                        val newW = (resizeStartW + dx).coerceIn(MIN_W, MAX_SIZE)
                        val newH = (resizeStartH + dy).coerceIn(MIN_H, MAX_SIZE)
                        if (newW != windowWidth || newH != windowHeight) {
                            windowWidth = newW
                            windowHeight = newH
                            cachedParams?.let { p ->
                                p.width = newW
                                p.height = newH
                                rootView?.let { rv ->
                                    try { windowManager.updateViewLayout(rv, p) } catch (_: Exception) {}
                                }
                            }
                        }
                        true
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        // 递归向上恢复父视图拦截
                        var parent = v.parent
                        while (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(false)
                            parent = parent.parent
                        }
                        isResizing = false
                        true
                    }
                    else -> false
                }
            }
        }
    }

    override fun onWindowCreated() {
        instance = this

        val screenHeight = getScreenHeight(floatyContext)
        updatePosition(80, screenHeight - DEFAULT_H - 120)
        refreshLogs()
        mainHandler.postDelayed(refreshRunnable, REFRESH_INTERVAL)
    }

    override fun onWindowDestroyed() {
        if (instance === this) instance = null
        mainHandler.removeCallbacks(refreshRunnable)
        onClose?.invoke()
    }

    private fun refreshLogs() {
        val logs = LogCollector.getLogs().takeLast(MAX_LOG_LINES)
        logContainer?.let { container ->
            container.removeAllViews()
            if (logs.isEmpty()) {
                val emptyView = TextView(floatyContext).apply {
                    text = "暂无日志输出"
                    textSize = 10f
                    setTextColor(Color.parseColor("#666666"))
                    setPadding(8, 20, 8, 20)
                    gravity = Gravity.CENTER
                }
                container.addView(emptyView)
            } else {
                for (entry in logs) {
                    val row = TextView(floatyContext).apply {
                        val color = when (entry.level) {
                            "error" -> Color.parseColor("#FF6B6B")
                            "warn" -> Color.parseColor("#FFD93D")
                            "info" -> Color.parseColor("#6BCB77")
                            "success" -> Color.parseColor("#4D96FF")
                            else -> Color.parseColor("#BBBBBB")
                        }
                        text = "[${entry.time}] ${entry.message}"
                        textSize = 10f
                        setTextColor(color)
                        setPadding(4, 1, 4, 1)
                        maxLines = 2
                    }
                    container.addView(row)
                }
            }
            container.requestLayout()
        }
    }
}
