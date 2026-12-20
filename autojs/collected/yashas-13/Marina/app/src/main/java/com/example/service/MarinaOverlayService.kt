package com.example.service

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView
import com.example.MainActivity
import com.example.ai.MarinaAgentBrain
import com.example.ai.ScreenStatePayload
import com.example.data.model.ActionType
import com.example.voice.VoiceCommandManager
import com.example.voice.VoiceState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MarinaOverlayService : Service() {

    private var windowManager: WindowManager? = null
    private var overlayView: View? = null
    private var isExpanded = false
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val mainHandler = Handler(Looper.getMainLooper())

    private var tvAiStatus: TextView? = null
    private var tvThought: TextView? = null
    private var tvAction: TextView? = null
    private var tvPackageNodes: TextView? = null
    private var btnAiStep: Button? = null
    private var isRunningAiAction = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForegroundNotification()
        setupOverlayView()
        observeControllerState()
        DeviceActionController.setOverlayActive(true)
    }

    private fun startForegroundNotification() {
        val channelId = "marina_overlay_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Marina AI Floating Overlay",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Controls active mobile automation and device actions"
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )

        val notification: Notification = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, channelId)
                .setContentTitle("Marina AI Overlay Active")
                .setContentText("Tap to return to Marina AI workspace")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentIntent(pendingIntent)
                .build()
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
                .setContentTitle("Marina AI Overlay Active")
                .setContentText("Tap to return to Marina AI workspace")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentIntent(pendingIntent)
                .build()
        }

        startForeground(1001, notification)
    }

    private fun observeControllerState() {
        serviceScope.launch {
            DeviceActionController.liveScreenNodes.collect { nodes ->
                updateStatusHeader()
            }
        }
        serviceScope.launch {
            DeviceActionController.activePackageName.collect { pkg ->
                updateStatusHeader()
            }
        }
        serviceScope.launch {
            DeviceActionController.lastResult.collect { result ->
                if (result != null) {
                    tvAction?.text = "Action: ${result.actionType.name} -> ${if (result.success) "SUCCESS" else "FAILED"}"
                }
            }
        }
        serviceScope.launch {
            VoiceCommandManager.voiceState.collect { vState ->
                when (vState) {
                    VoiceState.LISTENING -> {
                        tvAiStatus?.text = "🎙 VOICE: LISTENING..."
                        tvAiStatus?.setTextColor(Color.parseColor("#38BDF8"))
                    }
                    VoiceState.PROCESSING -> {
                        tvAiStatus?.text = "🎙 VOICE: PROCESSING..."
                        tvAiStatus?.setTextColor(Color.parseColor("#F59E0B"))
                    }
                    VoiceState.EXECUTED -> {
                        tvAiStatus?.text = "✔ VOICE: ROUTINE DISPATCHED"
                        tvAiStatus?.setTextColor(Color.parseColor("#34D399"))
                    }
                    else -> {}
                }
            }
        }
        serviceScope.launch {
            VoiceCommandManager.spokenText.collect { text ->
                if (text.isNotBlank()) {
                    tvThought?.text = "🎙 Voice: \"$text\""
                }
            }
        }
    }

    private fun updateStatusHeader() {
        val pkg = DeviceActionController.activePackageName.value
        val nodeCount = DeviceActionController.liveScreenNodes.value.size
        val isAccess = DeviceActionController.isAccessibilityConnected.value
        val accessStr = if (isAccess) "ONLINE" else "STANDBY"
        tvPackageNodes?.text = "Target: ${pkg.substringAfterLast('.')} ($nodeCount nodes) • Access: $accessStr"
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupOverlayView() {
        if (!DeviceActionController.canDrawOverlays(this)) return

        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager

        val layoutType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            layoutType,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 40
            y = 280
        }

        // Root container
        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.START
            setPadding(4, 4, 4, 4)
        }

        // Floating Pill Badge (Cyberpunk Neon Pill)
        val pillBadge = FrameLayout(this).apply {
            val bg = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 40f
                setColor(Color.parseColor("#0F172A"))
                setStroke(3, Color.parseColor("#38BDF8"))
            }
            background = bg
            setPadding(28, 14, 28, 14)
        }

        val pillRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val statusDot = View(this).apply {
            val dotBg = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.parseColor("#34D399"))
            }
            background = dotBg
            val lp = LinearLayout.LayoutParams(18, 18).apply {
                setMargins(0, 0, 14, 0)
            }
            layoutParams = lp
        }

        val pillText = TextView(this).apply {
            text = "⚡ MARINA OS"
            setTextColor(Color.parseColor("#38BDF8"))
            textSize = 12f
            paint.isFakeBoldText = true
        }

        pillRow.addView(statusDot)
        pillRow.addView(pillText)
        pillBadge.addView(pillRow)

        // Expanded Control Panel (Floating HUD Deck)
        val expandedPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
            val panelBg = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 20f
                setColor(Color.parseColor("#090D16"))
                setStroke(2, Color.parseColor("#38BDF8"))
            }
            background = panelBg
            setPadding(20, 16, 20, 16)
        }

        // AI Status Bar & Node Telemetry
        val statusHeader = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 0, 4, 8)
        }

        tvAiStatus = TextView(this).apply {
            text = "● AI STATUS: READY (GEMINI FLASH)"
            setTextColor(Color.parseColor("#34D399"))
            textSize = 11f
            paint.isFakeBoldText = true
        }

        tvPackageNodes = TextView(this).apply {
            text = "Target: Launcher (3 nodes) • Access: ONLINE"
            setTextColor(Color.parseColor("#94A3B8"))
            textSize = 10f
            setPadding(0, 2, 0, 4)
        }

        tvThought = TextView(this).apply {
            text = "Thought: Awaiting next autonomous or manual trigger..."
            setTextColor(Color.parseColor("#E2E8F0"))
            textSize = 11f
            maxLines = 2
        }

        tvAction = TextView(this).apply {
            text = "Action: Idle"
            setTextColor(Color.parseColor("#38BDF8"))
            textSize = 10f
            setPadding(0, 2, 0, 6)
        }

        statusHeader.addView(tvAiStatus)
        statusHeader.addView(tvPackageNodes)
        statusHeader.addView(tvThought)
        statusHeader.addView(tvAction)
        expandedPanel.addView(statusHeader)

        // Autonomous Control Row
        val aiActionRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 4, 0, 8)
        }

        fun createPillButton(text: String, bgColorHex: String, textColorHex: String = "#FFFFFF", onClick: () -> Unit): Button {
            return Button(this).apply {
                this.text = text
                textSize = 10f
                setTextColor(Color.parseColor(textColorHex))
                val btnBg = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = 14f
                    setColor(Color.parseColor(bgColorHex))
                }
                background = btnBg
                setPadding(18, 6, 18, 6)
                val lp = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(4, 0, 4, 0)
                }
                layoutParams = lp
                setOnClickListener { onClick() }
            }
        }

        btnAiStep = createPillButton("⚡ Run AI Step", "#38BDF8", "#090D16") {
            triggerAiAutonomousStep()
        }
        val btnInspect = createPillButton("🔍 Scan Nodes", "#6366F1") {
            val nodes = DeviceActionController.captureLiveScreenHierarchy()
            tvThought?.text = "Captured ${nodes.size} UI elements on current active window."
            updateStatusHeader()
        }

        val btnVoice = createPillButton("🎙 Voice", "#10B981", "#090D16") {
            if (VoiceCommandManager.isListening.value) {
                VoiceCommandManager.stopListening()
                tvThought?.text = "Voice listening stopped."
            } else {
                VoiceCommandManager.startListening(this)
                tvThought?.text = "🎙 Listening for commands (e.g. 'Go Home', 'Swipe Up')..."
            }
        }

        aiActionRow.addView(btnAiStep)
        aiActionRow.addView(btnInspect)
        aiActionRow.addView(btnVoice)
        expandedPanel.addView(aiActionRow)

        // Manual System Action Scroll Row
        val scrollView = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }
        val buttonRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 4, 0, 4)
        }

        // System Navigation buttons
        buttonRow.addView(createPillButton("◀ Back", "#4F46E5") {
            DeviceActionController.executeAction(ActionType.GO_BACK, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("⌂ Home", "#0284C7") {
            DeviceActionController.executeAction(ActionType.GO_HOME, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("▢ Minimize All", "#7C3AED") {
            DeviceActionController.executeAction(ActionType.MINIMIZE_ALL, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("▲ Swipe Up", "#059669") {
            DeviceActionController.executeAction(ActionType.SWIPE_UP, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("▼ Swipe Down", "#059669") {
            DeviceActionController.executeAction(ActionType.SWIPE_DOWN, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("🎯 Tap Center", "#EA580C") {
            DeviceActionController.executeAction(ActionType.TAP, this, x = 540f, y = 960f, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("🔔 Notif", "#0D9488") {
            DeviceActionController.executeAction(ActionType.NOTIFICATIONS, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("📸 Snip", "#0891B2") {
            DeviceActionController.executeAction(ActionType.TAKE_SCREENSHOT, this, source = "OVERLAY_HUD")
        })

        buttonRow.addView(createPillButton("✕ Close", "#DC2626") {
            stopSelf()
        })

        scrollView.addView(buttonRow)
        expandedPanel.addView(scrollView)

        rootLayout.addView(pillBadge)
        rootLayout.addView(expandedPanel)

        // Drag and Click handling
        var initialX = 0
        var initialY = 0
        var initialTouchX = 0f
        var initialTouchY = 0f
        var isMoving = false

        pillBadge.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = params.x
                    initialY = params.y
                    initialTouchX = event.rawX
                    initialTouchY = event.rawY
                    isMoving = false
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = (event.rawX - initialTouchX).toInt()
                    val dy = (event.rawY - initialTouchY).toInt()
                    if (Math.abs(dx) > 10 || Math.abs(dy) > 10) {
                        isMoving = true
                        params.x = initialX + dx
                        params.y = initialY + dy
                        windowManager?.updateViewLayout(rootLayout, params)
                    }
                    true
                }
                MotionEvent.ACTION_UP -> {
                    if (!isMoving) {
                        // Toggle expand / collapse
                        isExpanded = !isExpanded
                        expandedPanel.visibility = if (isExpanded) View.VISIBLE else View.GONE
                        pillText.text = if (isExpanded) "⚡ MARINA OS [COLLAPSE]" else "⚡ MARINA OS"
                    }
                    true
                }
                else -> false
            }
        }

        overlayView = rootLayout
        try {
            windowManager?.addView(overlayView, params)
        } catch (_: Exception) {}

        updateStatusHeader()
    }

    private fun triggerAiAutonomousStep() {
        if (isRunningAiAction) return
        isRunningAiAction = true
        tvAiStatus?.text = "● AI STATUS: REASONING..."
        tvAiStatus?.setTextColor(Color.parseColor("#F59E0B"))

        serviceScope.launch {
            try {
                // 1. Capture live screen nodes
                val liveNodes = DeviceActionController.captureLiveScreenHierarchy()
                val pkg = DeviceActionController.activePackageName.value

                val payload = ScreenStatePayload(
                    goal = "Inspect screen state, interact with relevant visible nodes, or perform requested navigation",
                    screen_resolution = listOf(1080, 2400),
                    current_package = pkg,
                    ui_elements = liveNodes
                )

                // 2. Query Agent Brain
                val plan = MarinaAgentBrain.decideNextAction(payload, "gemini-2.0-flash")

                tvThought?.text = "Thought: ${plan.thought}"
                tvAction?.text = "Action: ${plan.actionType}(${plan.params})"
                tvAiStatus?.text = "● AI STATUS: DISPATCHING..."

                // 3. Dispatch action live
                val success = MarinaAgentBrain.executeActionPlan(plan, this@MarinaOverlayService, liveNodes)

                delay(300)
                tvAiStatus?.text = if (success) "● AI STATUS: ACTION SUCCESS" else "● AI STATUS: ACTION FAILED"
                tvAiStatus?.setTextColor(if (success) Color.parseColor("#34D399") else Color.parseColor("#EF4444"))
            } catch (e: Exception) {
                tvAiStatus?.text = "● AI ERROR: ${e.message}"
                tvAiStatus?.setTextColor(Color.parseColor("#EF4444"))
            } finally {
                isRunningAiAction = false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        DeviceActionController.setOverlayActive(false)
        serviceScope.cancel()
        if (overlayView != null) {
            try {
                windowManager?.removeView(overlayView)
            } catch (_: Exception) {}
            overlayView = null
        }
    }
}
