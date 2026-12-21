package com.autotreajs.cxx.floaty

import android.content.Context
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout

/**
 * FloatyWindow - 悬浮窗基类
 * 复刻AutoX悬浮窗，支持拖拽、缩放、位置记忆、尺寸变更
 */
abstract class FloatyWindow(protected val hostContext: Context) {

    companion object {
        const val DEFAULT_WIDTH = 300
        const val DEFAULT_HEIGHT = 300
        const val MIN_SIZE = 100
        const val MAX_SIZE = 800
        private const val DRAG_THRESHOLD = 8f

        /**
         * 动态获取当前屏幕尺寸（替代静态缓存）
         * 每次调用都从系统获取最新值，适配折叠屏、旋转等场景
         */
        fun getScreenWidth(context: Context): Int {
            val metrics = context.resources.displayMetrics
            return metrics.widthPixels
        }

        fun getScreenHeight(context: Context): Int {
            val metrics = context.resources.displayMetrics
            return metrics.heightPixels
        }
    }

    protected var windowManager: WindowManager =
        hostContext.getSystemService(Context.WINDOW_SERVICE) as WindowManager

    protected var rootView: FrameLayout? = null
    internal var contentView: View? = null

    protected var windowWidth = DEFAULT_WIDTH
    protected var windowHeight = DEFAULT_HEIGHT

    protected var x: Int = 0
    protected var y: Int = 200

    protected var isShowing = false
    var isResizable = false
    var isDraggable = true

    private var lastTouchX = 0f
    private var lastTouchY = 0f
    private var isDragging = false
    private var hasMoved = false

    private var windowIdField: String = "floaty_${System.nanoTime()}"

    /** 缓存的 WindowManager.LayoutParams - 避免频繁创建，子类可访问用于 resize */
    protected var cachedParams: WindowManager.LayoutParams? = null

    fun getId(): String = windowIdField
    fun setWindowId(id: String) { windowIdField = id }

    abstract fun onCreateView(): View
    open fun onWindowCreated() {}
    open fun onWindowDestroyed() {}

    fun show() {
        if (isShowing) return
        try {
            contentView = onCreateView()
            rootView = FrameLayout(hostContext).apply {
                addView(
                    contentView,
                    ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                )
                setupTouchListener()
            }

            cachedParams = createWindowParams()
            windowManager.addView(rootView, cachedParams)
            isShowing = true
            FloatyWindowManager.registerWindow(this)
            onWindowCreated()
        } catch (e: Exception) {
            // 悬浮窗创建失败（无权限、ROM限制等），清理状态避免后续问题
            isShowing = false
            rootView = null
            contentView = null
            cachedParams = null
        }
    }

    fun hide() {
        if (!isShowing) return
        isShowing = false
        try { windowManager.removeView(rootView) } catch (e: Exception) { e.printStackTrace() }
        FloatyWindowManager.unregisterWindow(this)
        rootView = null
        contentView = null
        cachedParams = null
        onWindowDestroyed()
    }

    fun updatePosition(newX: Int, newY: Int) {
        // 动态获取屏幕尺寸以确保边界限制正确
        val sw = getScreenWidth(hostContext)
        val sh = getScreenHeight(hostContext)
        this.x = newX.coerceIn(0, (sw - windowWidth).coerceAtLeast(0))
        this.y = newY.coerceIn(0, (sh - windowHeight).coerceAtLeast(0))

        rootView?.let { view ->
            val params = cachedParams ?: return
            params.x = this.x
            params.y = this.y
            try { windowManager.updateViewLayout(view, params) } catch (e: Exception) { e.printStackTrace() }
        }
    }

    fun resize(width: Int, height: Int) {
        this.windowWidth = width.coerceIn(MIN_SIZE, MAX_SIZE)
        this.windowHeight = height.coerceIn(MIN_SIZE, MAX_SIZE)
        updateWindowLayout()
    }

    /**
     * 刷新 WindowManager 布局参数
     * 当悬浮窗内部大小改变（如展开/折叠菜单）时调用
     * @param useMeasured 是否使用测量值覆盖当前窗口尺寸，默认true用于自适应场景。
     *                    设为false时直接使用已设置的windowWidth/windowHeight。
     */
    fun refreshWindowLayout(useMeasured: Boolean = true) {
        rootView?.let { view ->
            if (useMeasured) {
                view.measure(
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                )
                val mw = view.measuredWidth
                val mh = view.measuredHeight
                if (mw > 0 && mh > 0) {
                    this.windowWidth = mw.coerceIn(MIN_SIZE, MAX_SIZE)
                    this.windowHeight = mh.coerceIn(MIN_SIZE, MAX_SIZE)
                }
            }
            updateWindowLayout()
        }
    }

    private fun updateWindowLayout() {
        rootView?.let { view ->
            cachedParams?.let { params ->
                params.width = this.windowWidth
                params.height = this.windowHeight
                try { windowManager.updateViewLayout(view, params) } catch (e: Exception) { e.printStackTrace() }
            }
        }
    }

    open fun setSize(w: Int, h: Int) {
        this.windowWidth = w
        this.windowHeight = h
    }

    private fun setupTouchListener() {
        rootView?.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    lastTouchX = event.rawX
                    lastTouchY = event.rawY
                    isDragging = false
                    hasMoved = false
                    false
                }
                MotionEvent.ACTION_MOVE -> {
                    if (!isDraggable) return@setOnTouchListener false
                    val deltaX = event.rawX - lastTouchX
                    val deltaY = event.rawY - lastTouchY
                    if (!isDragging && (kotlin.math.abs(deltaX) > DRAG_THRESHOLD || kotlin.math.abs(deltaY) > DRAG_THRESHOLD)) {
                        isDragging = true
                    }
                    if (isDragging) {
                        hasMoved = true
                        x += deltaX.toInt()
                        y += deltaY.toInt()
                        lastTouchX = event.rawX
                        lastTouchY = event.rawY
                        // 动态获取屏幕尺寸，适配折叠屏/旋转
                        val sw = getScreenWidth(hostContext)
                        val sh = getScreenHeight(hostContext)
                        // 直接更新cachedParams，避免每次创建新对象
                        rootView?.let { view ->
                            cachedParams?.let { params ->
                                params.x = x.coerceIn(0, (sw - windowWidth).coerceAtLeast(0))
                                params.y = y.coerceIn(0, (sh - windowHeight).coerceAtLeast(0))
                                try { windowManager.updateViewLayout(view, params) } catch (e: Exception) {}
                            }
                        }
                    }
                    // 只有实际拖拽移动时才消费事件，否则透传给子视图（允许按钮点击）
                    hasMoved
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    val handled = isDragging
                    if (!isDragging && !hasMoved) {
                        onWindowClicked()
                    }
                    isDragging = false
                    hasMoved = false
                    handled
                }
                else -> false
            }
        }
    }

    open fun onWindowClicked() {}

    open fun createWindowParams(): WindowManager.LayoutParams {
        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE
        }
        return WindowManager.LayoutParams(
            windowWidth,
            windowHeight,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                    WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = this@FloatyWindow.x
            y = this@FloatyWindow.y
        }
    }
}
