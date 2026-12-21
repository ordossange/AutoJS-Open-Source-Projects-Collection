package com.autotreajs.cxx.floaty

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Outline
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.ViewOutlineProvider
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.autotreajs.cxx.R
import com.autotreajs.cxx.util.PrefUtils
import java.nio.charset.StandardCharsets
import java.io.File
import kotlin.math.cos
import kotlin.math.sin

/**
 * 菜单操作回调 - 解耦 CircularMenu 与 TreaJsApp 全局单例
 */
interface MenuActionCallback {
    fun onToast(message: String)
    fun onStopAllScripts()
    fun onExecuteScript(scriptPath: String, code: String)
    fun onConsoleLog(message: String)
}

/**
 * CircularMenu - 悬浮球扇形展开菜单
 *
 * 中心悬浮球 + 6个菜单项扇形展开（弧形排列，约150°）
 * 功能：主界面 / 运行脚本 / 停止脚本 / 控制台 / 录制 / 关闭
 */
class CircularMenu(
    private val menuContext: Context,
    private val callback: MenuActionCallback
) : FloatyWindow(menuContext) {

    companion object {
        // 尺寸常量（单位 px）
        private const val MENU_SIZE = 72
        private const val FAN_ITEM = 44
        private const val FAN_RADIUS = 135
        // 展开区域总大小
        private const val EXPAND_W = 310
        private const val EXPAND_H = 280

        private const val STATE_COLLAPSED = 0
        private const val STATE_EXPANDED = 1
        private const val STATE_SCRIPT_LIST = 2
        private const val ANIM_DURATION = 200L
    }

    // 扇形菜单数据
    private data class FanItem(
        val icon: String,
        val label: String,
        val action: () -> Unit
    )

    private var state = STATE_COLLAPSED
    private var actionButton: View? = null
    private var centerIconView: ImageView? = null
    private var fanItems = mutableListOf<View>()
    private var isRecording = false
    private var consoleFloaty: ConsoleFloatyWindow? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    // 扇形展开区域中心（悬浮球中心在展开区域中的坐标）
    private val ballCx = EXPAND_W / 2
    private val ballCy = EXPAND_H - MENU_SIZE / 2 - 16

    init {
        setWindowId("circular_menu")
        setSize(MENU_SIZE, MENU_SIZE)
        isDraggable = true
    }

    // ==== 构建菜单项列表 ====

    private fun buildFanItems(): List<FanItem> = listOf(
        FanItem("\uD83C\uDFE0", "主界面") {
            val intent = Intent(menuContext, com.autotreajs.cxx.ui.MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            }
            menuContext.startActivity(intent)
        },
        FanItem("\u25B6", "运行") {
            // 展开最近脚本列表或直接运行
            runRecentScriptAsync()
        },
        FanItem("\u23F9", "停止") {
            callback.onStopAllScripts()
            callback.onToast("所有脚本已停止")
        },
        FanItem("\uD83D\uDCBB", "控制台") {
            toggleConsoleFloaty()
        },
        FanItem("\u26A1", "录制") {
            toggleRecording()
        },
        FanItem("\u2715", "关闭") {
            callback.onToast("悬浮菜单已关闭")
            com.autotreajs.cxx.service.TreaJsFloatyService.hideCircularMenu(menuContext)
        }
    )

    // ==== 生命周期 ====

    override fun onCreateView(): View {
        val container = FrameLayout(menuContext).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        actionButton = createCenterBall()
        container.addView(actionButton, FrameLayout.LayoutParams(MENU_SIZE, MENU_SIZE).apply {
            gravity = Gravity.CENTER
        })
        container.setOnClickListener {
            // 折叠状态点击 → 展开
            if (state == STATE_COLLAPSED) expand()
        }
        return container
    }

    // ==== 中心悬浮球 ====

    private fun createCenterBall(): View {
        return FrameLayout(menuContext).apply {
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(if (isRecording) Color.parseColor("#FF5722") else Color.parseColor("#00FFFFFF"))
                setStroke(3, if (isRecording) Color.parseColor("#E64A19") else Color.parseColor("#FF4081"))
            }
            centerIconView = ImageView(menuContext).apply {
                setImageDrawable(ContextCompat.getDrawable(menuContext, R.drawable.ico))
                scaleType = ImageView.ScaleType.CENTER_CROP
                // 通过 ViewOutlineProvider 将 ImageView 自身裁剪为圆形
                outlineProvider = object : ViewOutlineProvider() {
                    override fun getOutline(view: View, outline: Outline) {
                        outline.setOval(0, 0, view.width, view.height)
                    }
                }
                clipToOutline = true
            }
            addView(centerIconView, FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            ).apply {
                leftMargin = 4
                topMargin = 4
                rightMargin = 4
                bottomMargin = 4
            })
        }
    }

    // ==== 扇形展开 / 折叠 ====

    private fun expand() {
        if (state != STATE_COLLAPSED) return
        state = STATE_EXPANDED

        // 清除旧扇形
        fanItems.forEach { rootView?.removeView(it) }
        fanItems.clear()

        // 总是重建中心球，避免视图重附加导致的 IllegalStateException
        // actionButton 在 onCreateView 时被添加到 container 内部，
        // removeAllViews 只移除 container 但 actionButton.parent 仍存在
        actionButton = createCenterBall().apply {
            isClickable = true
            isFocusable = true
            setOnClickListener {
                // 展开状态点击中心球 → 收起
                if (state == STATE_EXPANDED || state == STATE_SCRIPT_LIST) {
                    collapse()
                }
            }
        }

        // 先更新窗口尺寸，展开后重新钳制位置防止超出屏幕
        windowWidth = EXPAND_W
        windowHeight = EXPAND_H
        refreshWindowLayout(useMeasured = false)
        updatePosition(x, y)

        val items = buildFanItems()
        // 扇形角度：从左上到右上，6项均分约160度
        val startAngle = 175.0
        val endAngle = 5.0
        val angleStep = if (items.size > 1) (endAngle - startAngle) / (items.size - 1) else 0.0

        rootView?.let { root ->
            root.removeAllViews()
            root.addView(actionButton!!, FrameLayout.LayoutParams(MENU_SIZE, MENU_SIZE).apply {
                gravity = Gravity.TOP or Gravity.START
                leftMargin = ballCx - MENU_SIZE / 2
                topMargin = ballCy - MENU_SIZE / 2
            })

            for (i in items.indices) {
                val angleDeg = startAngle + angleStep * i
                val angleRad = Math.toRadians(angleDeg)
                val itemX = ballCx + (FAN_RADIUS * cos(angleRad)).toInt() - FAN_ITEM / 2
                val itemY = ballCy - (FAN_RADIUS * sin(angleRad)).toInt() - FAN_ITEM / 2

                val fanView = createFanButton(items[i])
                fanItems.add(fanView)

                // 初始状态：缩小并定位在中心球位置
                fanView.scaleX = 0.2f
                fanView.scaleY = 0.2f
                fanView.alpha = 0f
                fanView.translationX = (ballCx - itemX - FAN_ITEM / 2).toFloat()
                fanView.translationY = (ballCy - itemY - FAN_ITEM / 2).toFloat()

                root.addView(fanView, FrameLayout.LayoutParams(FAN_ITEM, FAN_ITEM).apply {
                    gravity = Gravity.TOP or Gravity.START
                    leftMargin = itemX
                    topMargin = itemY
                })
            }
        }

        // 扇形展开动画：从中心依次弹出
        for (i in fanItems.indices) {
            val view = fanItems[i]
            view.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .translationX(0f)
                .translationY(0f)
                .setDuration(ANIM_DURATION + i * 30)
                .setInterpolator(OvershootInterpolator(0.6f))
                .start()
        }
    }

    private fun collapse() {
        if (state == STATE_COLLAPSED) return
        val prevState = state
        state = STATE_COLLAPSED

        if (fanItems.isEmpty() || prevState == STATE_SCRIPT_LIST) {
            doCollapseLayout()
            return
        }

        // 收缩动画：扇形项收回到中心球并消失
        val itemsToAnimate = fanItems.toList()
        if (itemsToAnimate.isEmpty()) {
            doCollapseLayout()
            return
        }
        for (i in itemsToAnimate.indices) {
            val view = itemsToAnimate[i]
            view.animate()
                .scaleX(0.2f)
                .scaleY(0.2f)
                .alpha(0f)
                .translationX(0f)
                .translationY(0f)
                .setDuration(150)
                .setInterpolator(DecelerateInterpolator())
                .setListener(if (i == itemsToAnimate.lastIndex) object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        doCollapseLayout()
                    }
                } else null)
                .start()
        }
    }

    private fun doCollapseLayout() {
        fanItems.forEach { rootView?.removeView(it) }
        fanItems.clear()
        rootView?.let { root ->
            root.removeAllViews()
            actionButton = createCenterBall()
            // 重建后需设置点击监听，确保折叠后可再次展开
            val ball = actionButton!!
            ball.isClickable = true
            ball.isFocusable = true
            ball.setOnClickListener {
                if (state == STATE_COLLAPSED) expand()
            }
            root.addView(ball, FrameLayout.LayoutParams(MENU_SIZE, MENU_SIZE).apply {
                gravity = Gravity.CENTER
            })
            windowWidth = MENU_SIZE
            windowHeight = MENU_SIZE
            refreshWindowLayout()
        }
    }

    // ==== 扇形按钮 ====

    private fun createFanButton(item: FanItem): View {
        val outer = FrameLayout(menuContext).apply {
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.parseColor("#E8282828"))
                setStroke(1, Color.parseColor("#44FF4081"))
            }
            isClickable = true
            isFocusable = true
            setOnClickListener {
                android.util.Log.d("CircularMenu", "扇形按钮点击: ${item.label}")
                collapse()
                item.action()
            }
        }

        val innerLayout = LinearLayout(menuContext).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        val iconView = TextView(menuContext).apply {
            text = item.icon
            textSize = 16f
            gravity = Gravity.CENTER
        }
        val labelView = TextView(menuContext).apply {
            text = item.label
            textSize = 9f
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#CCCCCC"))
        }

        innerLayout.addView(iconView)
        innerLayout.addView(labelView)

        outer.addView(innerLayout, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        ).apply { gravity = Gravity.CENTER })

        return outer
    }

    // ==== 控制台浮窗切换 ====

    private fun toggleConsoleFloaty() {
        if (consoleFloaty != null) {
            consoleFloaty?.hide()
            consoleFloaty = null
            callback.onToast("控制台悬浮窗已关闭")
        } else {
            consoleFloaty = ConsoleFloatyWindow(menuContext).also { w ->
                w.setOnClose {
                    consoleFloaty = null
                }
                w.show()
            }
            callback.onToast("控制台悬浮窗已开启")
        }
    }

    // ==== 脚本运行 ====

    private fun runRecentScriptAsync() {
        Thread {
            val dirPath = PrefUtils.scriptDirPath
            val dir = File(dirPath)
            android.util.Log.d("CircularMenu", "扫描脚本目录: $dirPath, 存在=${dir.exists()}")
            val scripts = dir.listFiles { f -> f.name.endsWith(".js") }
                ?.sortedByDescending { it.lastModified() }
                ?.toList() ?: emptyList()
            android.util.Log.d("CircularMenu", "找到脚本数量: ${scripts.size}")

            mainHandler.post {
                if (scripts.isEmpty()) {
                    callback.onToast("暂无脚本，请先创建")
                    val intent = Intent(menuContext, com.autotreajs.cxx.ui.MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    menuContext.startActivity(intent)
                    return@post
                }
                if (scripts.size == 1) {
                    executeScriptFile(scripts[0])
                } else {
                    showScriptListDialog(scripts)
                }
            }
        }.apply { isDaemon = true }.start()
    }

    private fun executeScriptFile(file: File) {
        android.util.Log.d("CircularMenu", "executeScriptFile: ${file.absolutePath}")
        Thread {
            try {
                val code = file.readText(StandardCharsets.UTF_8)
                android.util.Log.d("CircularMenu", "脚本内容长度: ${code.length}, 前50字: ${code.take(50)}")
                callback.onExecuteScript(file.absolutePath, code)
                mainHandler.post {
                    callback.onToast("运行: ${file.name}")
                }
            } catch (e: Exception) {
                android.util.Log.e("CircularMenu", "executeScriptFile失败: ${e.message}", e)
                mainHandler.post {
                    callback.onToast("运行失败: ${e.message}")
                }
            }
        }.apply { isDaemon = true }.start()
    }

    private fun showScriptListDialog(scripts: List<File>) {
        state = STATE_SCRIPT_LIST
        fanItems.forEach { rootView?.removeView(it) }
        fanItems.clear()

        val outerContainer = FrameLayout(menuContext).apply {
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 14f
                setColor(Color.parseColor("#E0202020"))
                setStroke(1, Color.parseColor("#44FF4081"))
            }
            setPadding(4, 4, 4, 4)
        }
        val scrollView = ScrollView(menuContext)
        val container = LinearLayout(menuContext).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
        }

        val title = TextView(menuContext).apply {
            text = "选择脚本运行"
            textSize = 13f
            setTextColor(Color.parseColor("#FF4081"))
            setPadding(4, 4, 4, 8)
            gravity = Gravity.CENTER
        }
        container.addView(title)

        for (file in scripts.take(10)) {
            val item = LinearLayout(menuContext).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(10, 7, 10, 7)
                isClickable = true; isFocusable = true
                background = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = 6f
                    setColor(Color.TRANSPARENT)
                }
                setOnClickListener {
                    collapse()
                    executeScriptFile(file)
                }
            }
            val name = TextView(menuContext).apply {
                text = file.name; textSize = 12f; setTextColor(Color.WHITE)
            }
            val info = TextView(menuContext).apply {
                text = "${file.length() / 1024}KB · ${java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date(file.lastModified()))}"
                textSize = 10f; setTextColor(Color.GRAY)
            }
            item.addView(name)
            item.addView(info)
            container.addView(item)
        }

        scrollView.addView(container)
        outerContainer.addView(scrollView)

        rootView?.let { root ->
            root.removeAllViews()
            root.addView(outerContainer, FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).apply { gravity = Gravity.CENTER })
            windowWidth = 260
            windowHeight = (200 + scripts.size.coerceAtMost(10) * 45).coerceAtMost(560)
            refreshWindowLayout()
        }
    }

    // ==== 录制 ====

    private fun toggleRecording() {
        val accSvc = com.autotreajs.cxx.service.TreaJsAccessibilityService.getInstance()
        if (accSvc == null) {
            callback.onToast("请先开启无障碍服务")
            return
        }
        if (isRecording) {
            isRecording = false
            val script = accSvc.stopRecordingAndGenerateScript()
            val dir = File(PrefUtils.scriptDirPath)
            if (!dir.exists()) dir.mkdirs()
            val file = File(dir, "record_${System.currentTimeMillis() % 100000}.js")
            file.writeText(script, StandardCharsets.UTF_8)
            callback.onConsoleLog("录制的脚本:\n$script")
            callback.onToast("录制完成！已保存: ${file.name}")
            updateCenterBallState(false)
        } else {
            isRecording = true
            accSvc.startRecording()
            callback.onToast("开始录制操作...")
            updateCenterBallState(true)
        }
    }

    private fun updateCenterBallState(recording: Boolean) {
        actionButton?.background = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(if (recording) Color.parseColor("#FF5722") else Color.parseColor("#00FFFFFF"))
            setStroke(3, if (recording) Color.parseColor("#E64A19") else Color.parseColor("#FF4081"))
        }
    }

    override fun onWindowCreated() {
        val savedX = PrefUtils.floatingWindowX
        val savedY = PrefUtils.floatingWindowY
        if (savedX >= 0 && savedY >= 0) updatePosition(savedX, savedY)
    }

    override fun onWindowClicked() {
        if (state == STATE_EXPANDED || state == STATE_SCRIPT_LIST) collapse()
    }

    override fun onWindowDestroyed() {
        PrefUtils.floatingWindowX = x
        PrefUtils.floatingWindowY = y
        // 清理控制台悬浮窗
        consoleFloaty?.hide()
        consoleFloaty = null
        collapse()
    }
}
