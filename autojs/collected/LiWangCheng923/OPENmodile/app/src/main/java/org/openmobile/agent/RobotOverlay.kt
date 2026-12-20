/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.graphics.*
import android.os.Handler
import android.os.Looper
import android.view.*
import android.widget.*
import android.graphics.drawable.GradientDrawable
import kotlin.math.*

internal class RobotOverlay(
    private val service: AccessibilityService,
    private val english: () -> Boolean,
    private val onStop: () -> Unit,
    private val onNext: () -> Unit,
    private val onReply: () -> Unit,
    private val onPause: () -> Unit,
    private val onResume: () -> Unit,
    private val onChat: (String) -> Unit,
    private val onVoice: () -> Unit,
    private val onSpeech: (Boolean) -> Unit,
    private val onClearChat: () -> Unit
) {
    private val wm = service.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private val handler = Handler(Looper.getMainLooper())
    private var container: LinearLayout? = null
    private var params: WindowManager.LayoutParams? = null
    private var face: Face? = null
    private var menu: LinearLayout? = null
    private var commandPanel: LinearLayout? = null
    private var statusLabel: TextView? = null
    private var chatText: TextView? = null
    private var chatScroll: ScrollView? = null
    private var chatInput: EditText? = null
    private var voiceAt: Long? = null
    private var collapsedX = 0
    private var collapsedY = 0
    private var chatBusy = false
    private var chatButton: Button? = null
    private var expression = "idle"
    private var running = false
    private var nextAvailable = false
    private var replyAvailable = false
    private var status = ""
    private val fade = Runnable {
        if (commandPanel?.visibility != View.VISIBLE && !running && !chatBusy) {
            container?.alpha = .78f
        }
    }
    private fun dp(v: Int) = (v * service.resources.displayMetrics.density).roundToInt()
    private fun tr(zh: String, en: String) = if (english()) en else zh
    private fun bg(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color); cornerRadius = dp(radius).toFloat()
    }
    private fun wake() {
        container?.alpha = 1f
        handler.removeCallbacks(fade)
        handler.postDelayed(fade, 5000)
    }
    private fun button(text: String, click: () -> Unit) = Button(service).apply {
        this.text = text
        isAllCaps = false
        textSize = 14f
        minHeight = dp(48)
        minimumHeight = dp(48)
        setPadding(dp(12), dp(8), dp(12), dp(8))
        setTextColor(Color.WHITE)
        background = bg(Color.rgb(35, 73, 63), 16)
        setOnClickListener { wake(); click() }
    }
    fun show(): Boolean {
        if (container != null) { wake(); return true }
        val outer = LinearLayout(service).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.END
            setPadding(dp(5), dp(5), dp(5), dp(5))
        }
        val screenWidth = service.resources.displayMetrics.widthPixels
        val panelWidth = minOf(dp(360), (screenWidth - dp(20)).coerceAtLeast(dp(180)))
        val inputPanel = LinearLayout(service).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(10), dp(12), dp(12))
            background = bg(Color.rgb(242, 247, 244), 20)
            visibility = View.GONE
        }
        fun row() = LinearLayout(service).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
        }
        fun action(row: LinearLayout, view: View) {
            row.addView(view, LinearLayout.LayoutParams(0, dp(48), 1f).apply {
                marginStart = dp(3); marginEnd = dp(3); topMargin = dp(6)
            })
        }
        val titleRow = row()
        titleRow.addView(TextView(service).apply {
            text = tr("手机助手", "Phone assistant"); textSize = 17f; setTextColor(Color.rgb(25,52,45))
        }, LinearLayout.LayoutParams(0, -2, 1f))
        titleRow.addView(button(tr("收起", "Close")) { closeCommand() }, LinearLayout.LayoutParams(-2, dp(48)))
        inputPanel.addView(titleRow, LinearLayout.LayoutParams(-1, -2))
        val label = TextView(service).apply {
            setTextColor(Color.rgb(35,73,63)); textSize = 13f
            maxLines = 3
            setPadding(dp(6), dp(6), dp(6), dp(8))
        }
        inputPanel.addView(label, LinearLayout.LayoutParams(-1, -2))
        statusLabel = label
        val transcript = TextView(service).apply {
            setTextColor(Color.rgb(25,52,45)); textSize = 15f
            text = tr("有什么需要我完成的？", "What can I help you with?")
            setTextIsSelectable(true)
            setPadding(dp(4), dp(4), dp(4), dp(8))
        }
        val transcriptScroll = ScrollView(service).apply { addView(transcript); isFillViewport = true }
        val transcriptHeight = minOf(dp(170), (service.resources.displayMetrics.heightPixels / 5).coerceAtLeast(dp(92)))
        inputPanel.addView(transcriptScroll, LinearLayout.LayoutParams(-1, transcriptHeight))
        chatText = transcript; chatScroll = transcriptScroll
        val input = EditText(service).apply {
            hint = tr("消息或手机操作指令", "Message or phone command")
            textSize = 16f
            setTextColor(Color.rgb(25, 52, 45))
            setHintTextColor(Color.rgb(85, 110, 102))
            minHeight = dp(52); minLines = 1; maxLines = 2
            inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE
        }
        chatInput = input
        val composer = row()
        composer.addView(input, LinearLayout.LayoutParams(0, -2, 1f))
        val sendChat = button(tr("发送", "Send")) {
            val text = input.text.toString().trim()
            if (text.isNotEmpty()) {
                input.text.clear()
                voiceAt?.let { AgentMetrics.record("Voice accepted to command", AgentMetrics.now() - it) }
                voiceAt = null
                // The same input routes ordinary AI chat and explicit device commands.
                if (ContextIntent.device(SemanticTaskRouter.kind(service,text))) closeCommand()
                else {
                    val imm = service.getSystemService(Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
                    imm.hideSoftInputFromWindow(input.windowToken, 0); input.clearFocus()
                }
                onChat(text)
            }
        }
        chatButton = sendChat
        composer.addView(sendChat, LinearLayout.LayoutParams(-2, dp(52)).apply { marginStart = dp(6) })
        inputPanel.addView(composer, LinearLayout.LayoutParams(-1, -2))
        val voiceRow = row()
        action(voiceRow, button(tr("语音", "Voice")) { closeCommand(); onVoice() })
        action(voiceRow, button(tr("清空", "Clear")) { onClearChat() })
        val speak = CheckBox(service).apply {
            text = tr("朗读", "Speak"); textSize = 13f; setTextColor(Color.rgb(25,52,45))
            setOnCheckedChangeListener { _, checked -> onSpeech(checked) }
        }
        action(voiceRow, speak)
        inputPanel.addView(voiceRow)
        val taskRow = row()
        action(taskRow, button(tr("暂停", "Pause")) { closeCommand(); onPause() })
        action(taskRow, button(tr("继续", "Resume")) { closeCommand(); onResume() })
        action(taskRow, button(tr("停止", "Stop")) { onStop() })
        inputPanel.addView(taskRow)
        val optional = row()
        val next = button(tr("下一条", "Next")) { closeCommand(); onNext() }.apply { tag = "next" }
        val reply = button(tr("回复", "Reply")) { closeCommand(); onReply() }.apply { tag = "reply" }
        action(optional, next); action(optional, reply)
        next.visibility = if (nextAvailable) View.VISIBLE else View.GONE
        reply.visibility = if (replyAvailable) View.VISIBLE else View.GONE
        optional.visibility = if (nextAvailable || replyAvailable) View.VISIBLE else View.GONE
        inputPanel.addView(optional)
        input.onFocusChangeListener = View.OnFocusChangeListener { _, focused ->
            // Keep the composer near the top while the IME occupies the lower half of the screen.
            transcriptScroll.layoutParams = transcriptScroll.layoutParams.apply {
                height = if (focused) dp(76) else transcriptHeight
            }
            voiceRow.visibility = if (focused) View.GONE else View.VISIBLE
            taskRow.visibility = if (focused) View.GONE else View.VISIBLE
            optional.visibility = if (!focused && (nextAvailable || replyAvailable)) View.VISIBLE else View.GONE
        }
        inputPanel.isFocusableInTouchMode = true
        menu = optional
        outer.addView(inputPanel, LinearLayout.LayoutParams(panelWidth, -2))
        commandPanel = inputPanel
        val robot = Face(service)
        outer.addView(robot, LinearLayout.LayoutParams(dp(78), dp(84)).apply { gravity = Gravity.END })
        face = robot
        val lp = WindowManager.LayoutParams(
            -2, -2, WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = (service.resources.displayMetrics.widthPixels - dp(95)).coerceAtLeast(0)
            y = dp(160)
            softInputMode = WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        }
        params = lp
        var startX = 0; var startY = 0; var touchX = 0f; var touchY = 0f
        robot.setOnTouchListener { _, e ->
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    wake(); startX = lp.x; startY = lp.y
                    touchX = e.rawX; touchY = e.rawY; true
                }
                MotionEvent.ACTION_MOVE -> {
                    if (commandPanel?.visibility != View.VISIBLE) {
                        val dm = service.resources.displayMetrics
                        lp.x = (startX + (e.rawX - touchX).toInt()).coerceIn(0, (dm.widthPixels - outer.width).coerceAtLeast(0))
                        lp.y = (startY + (e.rawY - touchY).toInt()).coerceIn(0, (dm.heightPixels - outer.height).coerceAtLeast(0))
                        runCatching { wm.updateViewLayout(outer, lp) }
                    }; true
                }
                MotionEvent.ACTION_UP -> {
                    if (abs(e.rawX - touchX) + abs(e.rawY - touchY) < dp(12)) {
                        openCommand()
                        expression = if (running) "working" else "happy"
                        robot.invalidate()
                        robot.performClick()
                    } else if (commandPanel?.visibility != View.VISIBLE) snapEdge()
                    wake()
                    if (e.eventTime >= e.downTime) AgentMetrics.record("Robot input-to-dispatch", android.os.SystemClock.uptimeMillis() - e.eventTime)
                    true
                }
                else -> true
            }
        }
        return try {
            wm.addView(outer, lp); container = outer; update(running, status, nextAvailable, replyAvailable); wake(); true
        } catch (_: Exception) { hide(); false }
    }
    private fun clamp() {
        val v = container ?: return
        val p = params ?: return
        val dm = service.resources.displayMetrics
        p.x = p.x.coerceIn(0, (dm.widthPixels - v.width).coerceAtLeast(0))
        p.y = p.y.coerceIn(0, (dm.heightPixels - v.height).coerceAtLeast(0))
        runCatching { wm.updateViewLayout(v, p) }
    }
    private fun snapEdge() {
        val v = container ?: return
        val p = params ?: return
        val screen = service.resources.displayMetrics.widthPixels
        val right = (screen - v.width).coerceAtLeast(0)
        p.x = if (p.x + v.width / 2 < screen / 2) 0 else right
        runCatching { wm.updateViewLayout(v, p) }
    }
    fun showTranscript(text: String, busy: Boolean) {
        chatBusy = busy
        wake()
        chatText?.text = text.ifBlank { tr("开始一段对话", "Start a conversation") }
        chatButton?.isEnabled = !busy
        chatScroll?.post { chatScroll?.fullScroll(View.FOCUS_DOWN) }
        face?.invalidate()
    }
    fun acceptVoice(text: String) {
        chatInput?.setText(text)
        chatInput?.setSelection(text.length)
        voiceAt = AgentMetrics.now()
        openCommand()
    }
    private fun openCommand() {
        val v = container ?: return
        val p = params ?: return
        if (commandPanel?.visibility == View.VISIBLE) return
        collapsedX = p.x; collapsedY = p.y
        commandPanel?.visibility = View.VISIBLE
        face?.visibility = View.GONE
        p.flags = p.flags and WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE.inv()
        p.x = dp(4); p.y = dp(8)
        runCatching { wm.updateViewLayout(v, p) }
        commandPanel?.requestFocus()
        v.post { clamp() }
        container?.alpha = 1f
        handler.removeCallbacks(fade)
    }
    fun collapse() { closeCommand() }
    // Briefly remove the robot from touch hit testing when an authorized visual gesture is dispatched.
    var gestureWindowHidden=false
        private set
    fun setGestureHidden(hidden: Boolean) {
        gestureWindowHidden=false
        container?.visibility = if (hidden) View.INVISIBLE else View.VISIBLE
        val p=params;val v=container
        if(p!=null&&v!=null){
            p.flags=if(hidden)p.flags or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE else p.flags and WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE.inv()
            gestureWindowHidden=runCatching{wm.updateViewLayout(v,p)}.isSuccess&&hidden
        }
        if (!hidden) face?.invalidate()
    }
    private fun closeCommand() {
        val v = container ?: return
        val p = params ?: return
        if (commandPanel?.visibility != View.VISIBLE) return
        val imm = service.getSystemService(Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
        imm.hideSoftInputFromWindow(v.windowToken, 0)
        chatInput?.clearFocus()
        commandPanel?.visibility = View.GONE
        face?.visibility = View.VISIBLE
        p.x = collapsedX; p.y = collapsedY
        p.flags = p.flags or WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
        runCatching { wm.updateViewLayout(v, p) }
        v.post { clamp() }
        wake()
    }
    fun update(active: Boolean, message: String, canNext: Boolean = false, canReply: Boolean = false) {
        running = active; status = message; nextAvailable = canNext; replyAvailable = canReply
        wake()
        expression = when {
            active -> "working"
            message.contains("暂停") || message.contains("paused", true) -> "paused"
            message.contains("失败") || message.contains("未知") || message.contains("failed", true) -> "error"
            message.contains("完成") || message.contains("completed", true) -> "happy"
            else -> "idle"
        }
        statusLabel?.text = message
        menu?.findViewWithTag<View>("next")?.visibility = if (canNext) View.VISIBLE else View.GONE
        menu?.findViewWithTag<View>("reply")?.visibility = if (canReply) View.VISIBLE else View.GONE
        menu?.visibility = if (chatInput?.hasFocus() != true && (canNext || canReply)) View.VISIBLE else View.GONE
        face?.invalidate()
    }
    fun hide() {
        handler.removeCallbacks(fade)
        container?.let { runCatching { wm.removeView(it) } }
        container = null; params = null; face = null; menu = null; commandPanel = null; statusLabel = null
        chatInput = null; chatText = null; chatScroll = null; chatButton = null; voiceAt = null
    }
    private inner class Face(ctx: Context) : View(ctx) {
        private val p = Paint(Paint.ANTI_ALIAS_FLAG)
        private val startMotion = android.os.SystemClock.uptimeMillis()
        private val ink = Color.rgb(22, 54, 45)
        private val shell = Color.rgb(190, 216, 205)
        private val trim = Color.rgb(99, 145, 129)
        private val glow = Color.rgb(163, 244, 207)
        private val amber = Color.rgb(244, 188, 94)
        private val coral = Color.rgb(255, 183, 154)
        init { contentDescription = tr("悬浮机器人，点击展开", "Floating robot, tap for controls"); isClickable = true }
        override fun performClick(): Boolean { super.performClick(); return true }
        override fun onAttachedToWindow() { super.onAttachedToWindow(); invalidate() }
        override fun onVisibilityChanged(changedView: View, visibility: Int) {
            super.onVisibilityChanged(changedView, visibility)
            if (visibility == View.VISIBLE) invalidate()
        }
        override fun onWindowVisibilityChanged(visibility: Int) {
            super.onWindowVisibilityChanged(visibility)
            if (visibility == View.VISIBLE) invalidate()
        }
        private fun rounded(c: Canvas, l: Float, t: Float, r: Float, b: Float, rad: Float, color: Int) {
            p.color = color; p.style = Paint.Style.FILL; c.drawRoundRect(l,t,r,b,rad,rad,p)
        }
        private fun circle(c: Canvas, x: Float, y: Float, radius: Float, color: Int) {
            p.color = color; p.style = Paint.Style.FILL; c.drawCircle(x,y,radius,p)
        }
        private fun arm(c: Canvas, left: Boolean, angle: Float) {
            val x = if (left) 27f else 73f
            c.save(); c.rotate(if (left) angle else -angle, x, 70f)
            rounded(c, if (left) 15f else 73f, 66f, if (left) 29f else 87f, 91f, 6f, trim)
            rounded(c, if (left) 18f else 76f, 69f, if (left) 26f else 84f, 82f, 4f, shell)
            c.restore()
        }
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val animated = android.animation.ValueAnimator.areAnimatorsEnabled()
            val t = if (animated) android.os.SystemClock.uptimeMillis() - startMotion else 0L
            val busy = running || chatBusy
            val happy = !busy && expression == "happy"
            val error = !busy && expression == "error"
            val paused = !busy && expression == "paused"
            val bob = if (paused) 0f else RobotMotion.bob(t, busy, happy)
            val tilt = if (paused) 0f else RobotMotion.tilt(t, busy, error)
            val swing = if (paused) 0f else RobotMotion.arm(t, busy, happy)
            val pulse = RobotMotion.pulse(t, busy)
            val lamp = when { error -> coral; paused -> amber; busy -> amber; else -> glow }
            canvas.save(); canvas.scale(width / 100f, height / 108f)
            // Soft contact/hover shadow remains fixed while the chassis bobs.
            p.style = Paint.Style.FILL; p.color = Color.argb(38, 22, 54, 45)
            canvas.drawOval(29f + bob, 101f, 71f - bob, 107f, p)
            canvas.translate(0f, bob)
            arm(canvas, true, swing); arm(canvas, false, -swing)
            rounded(canvas, 30f, 93f, 48f, 101f, 4f, trim)
            rounded(canvas, 52f, 93f, 70f, 101f, 4f, trim)
            rounded(canvas, 28f, 61f, 72f, 97f, 14f, shell)
            rounded(canvas, 37f, 72f, 63f, 90f, 7f, ink)
            circle(canvas, 50f, 81f, 6f + pulse * 1.3f, lamp)
            circle(canvas, 50f, 81f, 3f, Color.rgb(237, 251, 239))
            // Head and antenna move as a linked assembly around the neck.
            canvas.save(); canvas.rotate(tilt, 50f, 65f)
            p.color = trim; p.strokeWidth = 3f; p.strokeCap = Paint.Cap.ROUND
            canvas.drawLine(50f, 20f, 50f, 9f, p)
            circle(canvas, 50f, 8f, 4f + pulse * 0.7f, lamp)
            rounded(canvas, 8f, 18f, 92f, 72f, 17f, trim)
            rounded(canvas, 10f, 20f, 90f, 70f, 15f, shell)
            rounded(canvas, 17f, 27f, 83f, 63f, 10f, ink)
            rounded(canvas, 23f, 29f, 77f, 31f, 1f, Color.rgb(65, 99, 88))
            p.style = Paint.Style.STROKE; p.strokeWidth = 2.7f; p.strokeCap = Paint.Cap.ROUND
            p.color = if (error) coral else glow
            when {
                busy -> {
                    // Traveling eye glints and a small progress orbit, not a frozen spinner.
                    val look = (2.7 * sin(RobotMotion.phase(t, 1800L))).toFloat()
                    val blink = RobotMotion.blink(t)
                    for (x in listOf(33f, 67f)) {
                        rounded(canvas, x + look - 4f, 43f - 6f * blink,
                            x + look + 4f, 43f + 6f * blink, 4f, glow)
                    }
                    val a = (RobotMotion.phase(t, 1200L) * 180 / PI).toFloat()
                    p.style = Paint.Style.STROKE; p.color = amber; p.strokeWidth = 2.4f
                    canvas.drawArc(42f, 49f, 58f, 59f, a, 245f, false, p)
                }
                paused -> {
                    canvas.drawLine(34f, 36f, 34f, 49f, p); canvas.drawLine(66f, 36f, 66f, 49f, p)
                    canvas.drawLine(44f, 54f, 56f, 54f, p)
                }
                error -> {
                    for (x in listOf(34f,66f)) {
                        canvas.drawLine(x-4,38f,x+4,46f,p); canvas.drawLine(x+4,38f,x-4,46f,p)
                    }
                    canvas.drawArc(43f,49f,57f,60f,190f,160f,false,p)
                }
                else -> {
                    val blink = RobotMotion.blink(t)
                    for (x in listOf(34f, 66f)) {
                        canvas.save(); canvas.scale(1f, blink, x, 42f)
                        canvas.drawArc(x-6f, 35f, x+6f, 47f, 190f, 160f, false, p)
                        canvas.restore()
                    }
                    val smile = if (happy) 9f else 6f
                    canvas.drawArc(50f-smile, 43f, 50f+smile, 56f, 10f, 160f, false, p)
                }
            }
            p.style = Paint.Style.FILL
            canvas.restore(); canvas.restore()
            if (animated && isAttachedToWindow && isShown && windowVisibility == View.VISIBLE) {
                postInvalidateDelayed(RobotMotion.delay(busy || happy || error, AssistantPreferences.powerSaver(service)))
            }
        }
    }
}
