package com.codefield.tiktokauto.control.execution

import android.content.Context
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class ExecutionHudOverlay(
    private val context: Context,
    private val onToggleTask: () -> Unit,
    private val onTestClick: () -> Unit,
    private val onStop: () -> Unit,
) {
    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager

    private var container: LinearLayout? = null
    private var titleView: TextView? = null
    private var detailView: TextView? = null
    private var toggleButton: Button? = null
    private var layoutParams: WindowManager.LayoutParams? = null
    private var hiddenForCapture = false
    private var dragStartX = 0
    private var dragStartY = 0
    private var touchStartRawX = 0f
    private var touchStartRawY = 0f

    fun render(state: ExecutorRuntimeState) {
        if (!state.serviceRunning || !Settings.canDrawOverlays(context)) {
            remove()
            return
        }

        val attached = runCatching {
            ensureAttached()
        }.getOrElse { error ->
            ExecutorRuntimeStore.setOverlayVisible(false)
            ExecutorRuntimeStore.setLastError("HUD 初始化失败：${error.message ?: "未知错误"}")
            return
        }
        if (!attached) {
            return
        }
        titleView?.text = buildTitle(state)
        detailView?.text = buildDetail(state)
        toggleButton?.text = if (state.backendRunEnabled) "停止任务" else "启动任务"
        applySuppressedState(hiddenForCapture || state.hudSuppressedForGesture)
        ExecutorRuntimeStore.setOverlayVisible(true)
    }

    fun setHiddenForCapture(hidden: Boolean) {
        hiddenForCapture = hidden
        applySuppressedState(hidden)
    }

    fun remove() {
        val attached = container ?: run {
            ExecutorRuntimeStore.setOverlayVisible(false)
            return
        }
        runCatching { windowManager.removeView(attached) }
        container = null
        titleView = null
        detailView = null
        toggleButton = null
        layoutParams = null
        hiddenForCapture = false
        ExecutorRuntimeStore.setOverlayVisible(false)
    }

    private fun applySuppressedState(suppressed: Boolean) {
        val view = container ?: return
        view.visibility = if (suppressed) View.GONE else View.VISIBLE

        val params = layoutParams ?: return
        val nextFlags = if (suppressed) {
            params.flags or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
        } else {
            params.flags and WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE.inv()
        }
        if (params.flags != nextFlags) {
            params.flags = nextFlags
            runCatching {
                windowManager.updateViewLayout(view, params)
            }.onFailure { error ->
                ExecutorRuntimeStore.setLastError("HUD 触摸状态切换失败：${error.message ?: "未知错误"}")
            }
        }
    }

    private fun ensureAttached(): Boolean {
        if (container != null) {
            return true
        }

        val padding = dp(12)
        val background = GradientDrawable().apply {
            cornerRadius = dp(18).toFloat()
            setColor(0xE61B2230.toInt())
            setStroke(dp(1), 0x33FFFFFF)
        }

        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
            this.background = background
        }

        val title = TextView(context).apply {
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 13f
            setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 0, 0, dp(4))
        }
        val detail = TextView(context).apply {
            setTextColor(0xCCFFFFFF.toInt())
            textSize = 11f
        }
        val actions = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.END
        }
        val toggle = Button(context).apply {
            textSize = 11f
            text = "启动任务"
            setOnClickListener { onToggleTask() }
        }
        val testClick = Button(context).apply {
            textSize = 11f
            text = "测试点击"
            setOnClickListener { onTestClick() }
        }
        val stop = Button(context).apply {
            textSize = 11f
            text = "停止设备"
            setOnClickListener { onStop() }
        }

        actions.addView(toggle)
        actions.addView(testClick)
        actions.addView(stop)
        root.addView(title)
        root.addView(detail)
        root.addView(actions)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                @Suppress("DEPRECATION")
                WindowManager.LayoutParams.TYPE_PHONE
            },
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = dp(12)
            y = dp(72)
        }

        installDragHandle(title, root, params)
        windowManager.addView(root, params)
        container = root
        titleView = title
        detailView = detail
        toggleButton = toggle
        layoutParams = params
        applySuppressedState(hiddenForCapture)
        return true
    }

    private fun installDragHandle(
        title: TextView,
        root: LinearLayout,
        params: WindowManager.LayoutParams,
    ) {
        title.setOnTouchListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    dragStartX = params.x
                    dragStartY = params.y
                    touchStartRawX = event.rawX
                    touchStartRawY = event.rawY
                    true
                }

                MotionEvent.ACTION_MOVE -> {
                    val metrics = context.resources.displayMetrics
                    val maxX = (metrics.widthPixels - root.width.coerceAtLeast(dp(160))).coerceAtLeast(0)
                    val maxY = (metrics.heightPixels - root.height.coerceAtLeast(dp(120))).coerceAtLeast(dp(32))
                    params.x = (dragStartX + (event.rawX - touchStartRawX)).toInt().coerceIn(0, maxX)
                    params.y = (dragStartY + (event.rawY - touchStartRawY)).toInt().coerceIn(dp(32), maxY)
                    runCatching {
                        windowManager.updateViewLayout(root, params)
                    }.onFailure { error ->
                        ExecutorRuntimeStore.setLastError("HUD 拖动失败：${error.message ?: "未知错误"}")
                    }
                    true
                }

                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_CANCEL -> true

                else -> false
            }
        }
    }

    private fun buildTitle(state: ExecutorRuntimeState): String {
        val label = when {
            !state.captureActive -> "未开始推帧"
            state.operatorTakeoverActive -> "工作台前台"
            state.clickAutomationEnabled && state.automationEnabled -> "动作+点击"
            state.automationEnabled -> "安全动作"
            else -> "观察模式"
        }
        return "获客 HUD | $label"
    }

    private fun buildDetail(state: ExecutorRuntimeState): String {
        val actionText = buildActionSummary(state)
        val executionText = buildExecutionSummary(state)
        val verificationText = buildVerificationSummary(state)
        return buildString {
            append("前台应用：")
            append(shortenPackage(state.lastObservedPackage))
            append('\n')
            if (state.operatorTakeoverActive) {
                if (state.lastTaskVisiblePackage.isNullOrBlank()) {
                    append("任务状态：工作台前台，等待回到任务应用")
                } else {
                    append("任务状态：工作台前台，已冻结任务画面")
                    append('\n')
                    append("最近任务：")
                    append(shortenPackage(state.lastTaskVisiblePackage))
                }
                append('\n')
            } else {
                append("任务状态：实时任务观察中")
                append('\n')
            }
            append("建议动作：")
            append(actionText)
            append('\n')
            append("执行结果：")
            append(executionText)
            append('\n')
            append("校验方式：")
            append(verificationText)
        }
    }

    private fun buildActionSummary(state: ExecutorRuntimeState): String {
        val action = translateAction(state.latestSuggestedAction)
        return buildString {
            append(action)
            state.latestSuggestedLayer?.let { layer ->
                append(" [").append(layer).append(']')
            }
            state.latestSuggestedCapability?.let { capability ->
                append(" · ").append(translateCapability(capability))
            }
            if (state.latestSuggestedX != null && state.latestSuggestedY != null) {
                append(" @ ")
                append(state.latestSuggestedX)
                append(',')
                append(state.latestSuggestedY)
            }
        }
    }

    private fun buildExecutionSummary(state: ExecutorRuntimeState): String {
        val outcome = translateOutcome(state.lastDecisionOutcome)
        val action = state.lastExecutedAction ?: state.lastDecisionAction
        val actionLabel = if (action.isNullOrBlank()) {
            "暂无"
        } else {
            translateAction(action)
        }
        return buildString {
            append(outcome)
            append(" · ")
            append(actionLabel)
        }
    }

    private fun buildVerificationSummary(state: ExecutorRuntimeState): String {
        val verificationState = translateVerificationState(state.latestSuggestedVerificationState)
        val verification = translateVerification(state.latestSuggestedVerificationHint)
        val visual = when (state.latestSuggestedRequiresVisualAnalysis) {
            true -> "需要视觉复核"
            false -> "无需视觉复核"
            null -> null
        }
        return buildString {
            append(verificationState)
            append(" · ")
            append(verification)
            if (!visual.isNullOrBlank()) {
                append(" · ")
                append(visual)
            }
        }
    }

    private fun shortenPackage(packageName: String?): String {
        if (packageName.isNullOrBlank()) {
            return "未知"
        }
        val segments = packageName.split('.')
        return if (segments.size >= 2) {
            "${segments[segments.lastIndex - 1]}.${segments.last()}"
        } else {
            packageName
        }
    }

    private fun translateAction(action: String?): String {
        return when (action) {
            "idle" -> "等待"
            "back" -> "返回"
            "double_back" -> "连续返回"
            "home" -> "回桌面"
            "recents" -> "最近任务"
            "open_notifications" -> "打开通知栏"
            "open_quick_settings" -> "打开快捷设置"
            "scroll_up" -> "上滑"
            "scroll_down" -> "下滑"
            "click" -> "点击"
            "long_press" -> "长按"
            "drag" -> "拖动"
            null -> "等待"
            else -> action
        }
    }

    private fun translateCapability(capability: String): String {
        return when (capability) {
            "noop" -> "空操作"
            "global_back" -> "系统返回"
            "global_home" -> "系统桌面"
            "global_recents" -> "系统最近任务"
            "global_notifications" -> "通知栏"
            "global_quick_settings" -> "快捷设置"
            "gesture_swipe" -> "手势滑动"
            "gesture_tap" -> "手势点击"
            "gesture_long_press" -> "手势长按"
            "gesture_drag" -> "手势拖动"
            else -> capability
        }
    }

    private fun translateOutcome(outcome: String?): String {
        return when (outcome) {
            "executed" -> "已执行"
            "blocked" -> "已拦截"
            "skipped" -> "已跳过"
            null -> "等待执行"
            else -> outcome
        }
    }

    private fun translateVerification(verification: String?): String {
        return when (verification) {
            "none", null -> "无需校验"
            "package_stable" -> "前台应用稳定"
            "ui_transition" -> "界面切换确认"
            "visual_reconfirm" -> "视觉二次确认"
            else -> verification
        }
    }

    private fun translateVerificationState(state: String?): String {
        return when (state) {
            "awaiting_transition" -> "等待过渡"
            "retrying" -> "重试中"
            "fallback" -> "Fallback 中"
            "settled" -> "已达成"
            "steady", null -> "正常推进"
            else -> state
        }
    }

    private fun dp(value: Int): Int {
        return (value * context.resources.displayMetrics.density).toInt()
    }
}
