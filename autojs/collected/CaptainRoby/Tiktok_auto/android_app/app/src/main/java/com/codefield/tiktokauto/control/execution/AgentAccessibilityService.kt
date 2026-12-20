package com.codefield.tiktokauto.control.execution

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_BACK
import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_HOME
import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_NOTIFICATIONS
import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_QUICK_SETTINGS
import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_RECENTS
import android.accessibilityservice.AccessibilityServiceInfo
import android.accessibilityservice.GestureDescription
import android.content.Intent
import android.graphics.Path
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import java.util.concurrent.ConcurrentHashMap

class AgentAccessibilityService : AccessibilityService() {
    private val pointerIndicatorOverlay by lazy { PointerIndicatorOverlay(this) }

    override fun onServiceConnected() {
        super.onServiceConnected()
        activeService = this
        serviceInfo = serviceInfo.apply {
            eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED or
                AccessibilityEvent.TYPE_WINDOWS_CHANGED
            feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
            flags = AccessibilityServiceInfo.DEFAULT or
                AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS
            notificationTimeout = 350
        }
        ExecutorRuntimeStore.setAccessibilityConnected(true)
        refreshObservedPackageFromActiveWindow()
        Log.i("AgentAccessibility", "Accessibility service connected.")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        recordObservedPackage(resolveObservedPackage(event?.packageName?.toString()))
    }

    override fun onInterrupt() {
        Log.w("AgentAccessibility", "Accessibility service interrupted.")
    }

    override fun onUnbind(intent: Intent?): Boolean {
        if (activeService === this) {
            activeService = null
        }
        ExecutorRuntimeStore.setHudSuppressedForGesture(false)
        ExecutorRuntimeStore.setAccessibilityConnected(false)
        pointerIndicatorOverlay.remove()
        return super.onUnbind(intent)
    }

    private fun executeSafeCommand(
        action: String,
        capability: String?,
        x: Int?,
        y: Int?,
        startX: Int?,
        startY: Int?,
        endX: Int?,
        endY: Int?,
        duration: Int?,
        details: String?,
    ) {
        when (action) {
            "idle" -> {
                recordExecution("idle", details ?: "Remain idle.")
            }

            "back" -> dispatchGlobalAction(
                action = action,
                globalAction = GLOBAL_ACTION_BACK,
                successDetail = details ?: "Executed system back.",
                failureReason = "System back failed.",
            )

            "double_back" -> dispatchDoubleBack(details)

            "home" -> dispatchGlobalAction(
                action = action,
                globalAction = GLOBAL_ACTION_HOME,
                successDetail = details ?: "Returned to launcher.",
                failureReason = "System home failed.",
            )

            "recents" -> dispatchGlobalAction(
                action = action,
                globalAction = GLOBAL_ACTION_RECENTS,
                successDetail = details ?: "Opened recents.",
                failureReason = "System recents failed.",
            )

            "open_notifications" -> dispatchGlobalAction(
                action = action,
                globalAction = GLOBAL_ACTION_NOTIFICATIONS,
                successDetail = details ?: "Opened notifications.",
                failureReason = "Open notifications failed.",
            )

            "open_quick_settings" -> dispatchGlobalAction(
                action = action,
                globalAction = GLOBAL_ACTION_QUICK_SETTINGS,
                successDetail = details ?: "Opened quick settings.",
                failureReason = "Open quick settings failed.",
            )

            "scroll_up" -> dispatchScrollGesture(
                action = action,
                details = details,
                startYRatio = 0.78f,
                endYRatio = 0.28f,
            )

            "scroll_down" -> dispatchScrollGesture(
                action = action,
                details = details,
                startYRatio = 0.30f,
                endYRatio = 0.80f,
            )

            "click" -> dispatchTapGesture(
                action = action,
                x = x,
                y = y,
                pressDurationMs = duration ?: 145,
                details = details,
            )

            "long_press" -> dispatchTapGesture(
                action = action,
                x = x,
                y = y,
                pressDurationMs = duration ?: 520,
                details = details ?: "Executed long press.",
            )

            "drag" -> dispatchDragGesture(
                action = action,
                startX = startX,
                startY = startY,
                endX = endX,
                endY = endY,
                durationMs = duration ?: 550,
                details = details,
            )

            else -> {
                val capabilityHint = capability?.takeIf { it.isNotBlank() }?.let { " (capability=$it)" }.orEmpty()
                recordDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = "Unknown action blocked: $action$capabilityHint",
                )
            }
        }
    }

    private fun refreshObservedPackageFromActiveWindow() {
        recordObservedPackage(resolveObservedPackage(null))
    }

    private fun resolveObservedPackage(eventPackageName: String?): String? {
        val normalizedEventPackage = eventPackageName?.takeIf { it.isNotBlank() }
        if (
            normalizedEventPackage != null &&
            normalizedEventPackage != packageName &&
            !isTransientOverlayPackage(normalizedEventPackage)
        ) {
            return normalizedEventPackage
        }
        return activeWindowPackageName(excludeTransientOverlays = true)
            ?: visibleWindowPackageName(excludeTransientOverlays = true)
            ?: ExecutorRuntimeStore.snapshot().lastObservedPackage
            ?: normalizedEventPackage
    }

    private fun activeWindowPackageName(excludeTransientOverlays: Boolean = false): String? {
        return runCatching {
            rootInActiveWindow?.packageName?.toString()
        }.getOrNull()
            ?.takeIf { it.isNotBlank() }
            ?.takeUnless { excludeTransientOverlays && isTransientOverlayPackage(it) }
    }

    private fun visibleWindowPackageName(excludeTransientOverlays: Boolean = false): String? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            return null
        }
        return runCatching {
            windows
                .asSequence()
                .mapNotNull { window -> window.root?.packageName?.toString() }
                .filter { it.isNotBlank() }
                .firstOrNull { !excludeTransientOverlays || !isTransientOverlayPackage(it) }
        }.getOrNull()
    }

    private fun recordObservedPackage(packageName: String?) {
        if (!packageName.isNullOrBlank()) {
            ExecutorRuntimeStore.setLastObservedPackage(packageName)
        }
    }

    private fun dispatchGlobalAction(
        action: String,
        globalAction: Int,
        successDetail: String,
        failureReason: String,
    ) {
        val ok = performGlobalAction(globalAction)
        if (ok) {
            recordExecution(action, successDetail)
        } else {
            recordDecision(action, DECISION_BLOCKED, failureReason)
            ExecutorRuntimeStore.setLastError(failureReason)
        }
    }

    private fun dispatchDoubleBack(details: String?) {
        val firstOk = performGlobalAction(GLOBAL_ACTION_BACK)
        if (!firstOk) {
            val reason = "First back in double_back failed."
            recordDecision("double_back", DECISION_BLOCKED, reason)
            ExecutorRuntimeStore.setLastError(reason)
            return
        }

        Handler(Looper.getMainLooper()).postDelayed({
            val secondOk = performGlobalAction(GLOBAL_ACTION_BACK)
            if (secondOk) {
                recordExecution("double_back", details ?: "Executed double back.")
            } else {
                val reason = "Second back in double_back failed."
                recordDecision("double_back", DECISION_BLOCKED, reason)
                ExecutorRuntimeStore.setLastError(reason)
            }
        }, 220L)
    }

    private fun dispatchTapGesture(
        action: String,
        x: Int?,
        y: Int?,
        pressDurationMs: Int,
        details: String?,
    ) {
        if (x == null || y == null) {
            val reason = "Pointer action missing coordinates."
            recordDecision(action, DECISION_BLOCKED, reason)
            ExecutorRuntimeStore.setLastError(reason)
            return
        }

        val path = Path().apply {
            moveTo(x.toFloat(), y.toFloat())
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, pressDurationMs.toLong()))
            .build()

        dispatchGestureAfterHudSuppressed(
            action = action,
            gesture = gesture,
            rejectionReason = "System rejected pointer gesture: $action",
            onCompleted = {
                pointerIndicatorOverlay.showTap(x, y, "$action done")
                recordExecution(
                    action,
                    "${details ?: "Executed pointer gesture."} | local_gesture=completed; visual verification pending",
                )
            },
            onCancelled = {
                val reason = "Pointer gesture cancelled: $action"
                recordDecision(action, DECISION_BLOCKED, reason)
                ExecutorRuntimeStore.setLastError(reason)
            },
        )
    }

    private fun dispatchDragGesture(
        action: String,
        startX: Int?,
        startY: Int?,
        endX: Int?,
        endY: Int?,
        durationMs: Int,
        details: String?,
    ) {
        if (startX == null || startY == null || endX == null || endY == null) {
            val reason = "Drag action missing start or end coordinates."
            recordDecision(action, DECISION_BLOCKED, reason)
            ExecutorRuntimeStore.setLastError(reason)
            return
        }

        val path = Path().apply {
            moveTo(startX.toFloat(), startY.toFloat())
            lineTo(endX.toFloat(), endY.toFloat())
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, durationMs.toLong()))
            .build()

        dispatchGestureAfterHudSuppressed(
            action = action,
            gesture = gesture,
            rejectionReason = "System rejected drag gesture.",
            onCompleted = {
                pointerIndicatorOverlay.showDrag(startX, startY, endX, endY, "$action done")
                recordExecution(action, details ?: "Executed drag gesture.")
            },
            onCancelled = {
                val reason = "Drag gesture cancelled."
                recordDecision(action, DECISION_BLOCKED, reason)
                ExecutorRuntimeStore.setLastError(reason)
            },
        )
    }

    private fun dispatchScrollGesture(
        action: String,
        details: String?,
        startYRatio: Float,
        endYRatio: Float,
    ) {
        val metrics = resources.displayMetrics
        val centerX = metrics.widthPixels * 0.5f
        val startY = metrics.heightPixels * startYRatio
        val endY = metrics.heightPixels * endYRatio

        val path = Path().apply {
            moveTo(centerX, startY)
            lineTo(centerX, endY)
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 360))
            .build()

        dispatchGestureAfterHudSuppressed(
            action = action,
            gesture = gesture,
            rejectionReason = "System rejected gesture: $action",
            onCompleted = {
                pointerIndicatorOverlay.showDrag(
                    centerX.toInt(),
                    startY.toInt(),
                    centerX.toInt(),
                    endY.toInt(),
                    "$action done",
                )
                recordExecution(action, details ?: "Executed scroll gesture.")
            },
            onCancelled = {
                val reason = "Scroll gesture cancelled: $action"
                recordDecision(action, DECISION_BLOCKED, reason)
                ExecutorRuntimeStore.setLastError(reason)
            },
        )
    }

    private fun dispatchDiagnosticTap(label: String, xRatio: Float, yRatio: Float) {
        val metrics = resources.displayMetrics
        val x = (metrics.widthPixels * xRatio).toInt()
        val y = (metrics.heightPixels * yRatio).toInt()
        val path = Path().apply {
            moveTo(x.toFloat(), y.toFloat())
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 165L))
            .build()

        dispatchGestureAfterHudSuppressed(
            action = "test_tap",
            gesture = gesture,
            rejectionReason = "System rejected HUD test tap: $label",
            onCompleted = {
                pointerIndicatorOverlay.showTap(x, y, "测试点击 $label")
                recordExecution("test_tap", "HUD test tap completed: $label @ ($x,$y)")
            },
            onCancelled = {
                val reason = "HUD test tap cancelled: $label @ ($x,$y)"
                recordDecision("test_tap", DECISION_BLOCKED, reason)
                ExecutorRuntimeStore.setLastError(reason)
            },
        )
    }

    private fun dispatchGestureAfterHudSuppressed(
        action: String,
        gesture: GestureDescription,
        rejectionReason: String,
        onCompleted: () -> Unit,
        onCancelled: () -> Unit,
    ) {
        val handler = Handler(Looper.getMainLooper())
        ExecutorRuntimeStore.setHudSuppressedForGesture(true)
        handler.postDelayed({
            val ok = dispatchGesture(
                gesture,
                object : AccessibilityService.GestureResultCallback() {
                    override fun onCompleted(gestureDescription: GestureDescription?) {
                        ExecutorRuntimeStore.setHudSuppressedForGesture(false)
                        onCompleted()
                    }

                    override fun onCancelled(gestureDescription: GestureDescription?) {
                        ExecutorRuntimeStore.setHudSuppressedForGesture(false)
                        onCancelled()
                    }
                },
                handler,
            )

            if (!ok) {
                ExecutorRuntimeStore.setHudSuppressedForGesture(false)
                recordDecision(action, DECISION_BLOCKED, rejectionReason)
                ExecutorRuntimeStore.setLastError(rejectionReason)
            }
        }, HUD_SUPPRESS_BEFORE_GESTURE_MS)

        handler.postDelayed({
            ExecutorRuntimeStore.setHudSuppressedForGesture(false)
        }, HUD_SUPPRESS_MAX_MS)
    }

    private fun recordExecution(action: String, details: String) {
        val now = System.currentTimeMillis()
        lastSuccessfulActionAtMs[action] = now
        recordDecision(action, DECISION_EXECUTED, details, now)
        ExecutorRuntimeStore.setLastExecutedCommand(
            action = action,
            details = details,
            timestampMs = now,
        )
        ExecutorRuntimeStore.setLastError(null)
    }

    private fun recordDecision(
        action: String,
        outcome: String,
        reason: String,
        timestampMs: Long = System.currentTimeMillis(),
    ) {
        ExecutorRuntimeStore.setLastDecision(
            action = action,
            outcome = outcome,
            reason = reason,
            timestampMs = timestampMs,
        )
    }

    companion object {
        @Volatile
        private var activeService: AgentAccessibilityService? = null

        @Volatile
        private var diagnosticTapIndex = 0

        private val safeActions = setOf(
            "idle",
            "back",
            "double_back",
            "home",
            "recents",
            "open_notifications",
            "open_quick_settings",
            "scroll_up",
            "scroll_down",
            "click",
            "long_press",
            "drag",
        )
        private val pointerCapabilities = setOf(
            "gesture_tap",
            "gesture_long_press",
            "gesture_drag",
        )
        private val lastSuccessfulActionAtMs = ConcurrentHashMap<String, Long>()
        private val transientOverlayPackages = setOf(
            "com.android.systemui",
            "com.huawei.screenrecorder",
            "com.huawei.hwmultiscreenshot",
            "com.huawei.himovie.overseas",
            "com.hihonor.screenrecorder",
            "com.hihonor.hwmultiscreenshot",
        )
        private val transientOverlayPackageTokens = setOf(
            "screenrecorder",
            "screenrecord",
            "screen_record",
            "recordscreen",
            "hwmultiscreenshot",
            "multiscreenshot",
        )
        private const val PACKAGE_STABILITY_MS = 900L
        private const val IDLE_COOLDOWN_MS = 5000L
        private const val BACK_COOLDOWN_MS = 2200L
        private const val DOUBLE_BACK_COOLDOWN_MS = 3400L
        private const val HOME_COOLDOWN_MS = 2500L
        private const val RECENTS_COOLDOWN_MS = 2800L
        private const val SHELL_COOLDOWN_MS = 2200L
        private const val SCROLL_COOLDOWN_MS = 2600L
        private const val CLICK_COOLDOWN_MS = 3200L
        private const val LONG_PRESS_COOLDOWN_MS = 3600L
        private const val DRAG_COOLDOWN_MS = 4200L
        private const val MIN_X_RATIO = 0.04f
        private const val MAX_X_RATIO = 0.96f
        private const val MIN_Y_RATIO = 0.08f
        private const val MAX_Y_RATIO = 0.92f
        private const val DECISION_EXECUTED = "executed"
        private const val DECISION_BLOCKED = "blocked"
        private const val DECISION_SKIPPED = "skipped"
        private const val HUD_SUPPRESS_BEFORE_GESTURE_MS = 140L
        private const val HUD_SUPPRESS_MAX_MS = 1600L
        private val diagnosticTapPoints = listOf(
            Triple("左上", 0.20f, 0.24f),
            Triple("右上", 0.80f, 0.24f),
            Triple("中心", 0.50f, 0.50f),
            Triple("左下", 0.20f, 0.76f),
            Triple("右下", 0.80f, 0.76f),
        )

        fun runDiagnosticTapFromHud() {
            val service = activeService
            if (service == null) {
                ExecutorRuntimeStore.setLastError("无障碍服务未连接，无法执行测试点击。")
                return
            }
            val point = diagnosticTapPoints[diagnosticTapIndex % diagnosticTapPoints.size]
            diagnosticTapIndex = (diagnosticTapIndex + 1) % diagnosticTapPoints.size
            service.dispatchDiagnosticTap(
                label = point.first,
                xRatio = point.second,
                yRatio = point.third,
            )
        }

        fun maybeExecuteSuggestedCommand(
            action: String?,
            actionLayer: String? = null,
            capability: String? = null,
            x: Int?,
            y: Int?,
            startX: Int? = null,
            startY: Int? = null,
            endX: Int? = null,
            endY: Int? = null,
            duration: Int? = null,
            plannerRule: String?,
            details: String?,
            verificationHint: String? = null,
            allowedActions: List<String> = emptyList(),
            allowedClickRules: List<String> = emptyList(),
            expectedPackageName: String? = null,
        ) {
            if (action.isNullOrBlank()) {
                return
            }

            val now = System.currentTimeMillis()
            val runtime = ExecutorRuntimeStore.snapshot()
            if (!runtime.automationEnabled) {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_SKIPPED,
                    reason = "Controlled automation switch is off.",
                    timestampMs = now,
                )
                return
            }

            val pointerAction = requiresPointerAction(action, capability)
            if (pointerAction && !runtime.clickAutomationEnabled) {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_SKIPPED,
                    reason = "Pointer automation switch is off.",
                    timestampMs = now,
                )
                return
            }

            if (pointerAction && allowedClickRules.isNotEmpty() &&
                (plannerRule.isNullOrBlank() || plannerRule !in allowedClickRules)
            ) {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = "Pointer rule is not whitelisted. rule=${plannerRule ?: "unknown"} allowed=${allowedClickRules.joinToString(" | ")}",
                    timestampMs = now,
                )
                return
            }

            if (allowedActions.isNotEmpty() && action !in allowedActions) {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = "Current profile does not allow $action. allowed=${allowedActions.joinToString(" | ")}",
                    timestampMs = now,
                )
                return
            }

            if (action !in safeActions) {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = "Controlled mode blocked unsupported action: $action",
                    timestampMs = now,
                )
                return
            }

            val service = activeService
            val blockedReason = validateExecution(
                runtime = runtime,
                service = service,
                action = action,
                x = x,
                y = y,
                startX = startX,
                startY = startY,
                endX = endX,
                endY = endY,
                capability = capability,
                now = now,
                expectedPackageName = expectedPackageName,
            )
            if (blockedReason != null) {
                val extra = buildString {
                    if (!actionLayer.isNullOrBlank()) {
                        append("layer=").append(actionLayer)
                    }
                    if (!verificationHint.isNullOrBlank()) {
                        if (isNotEmpty()) append(" | ")
                        append("verify=").append(verificationHint)
                    }
                }
                val finalReason = if (extra.isBlank()) blockedReason else "$blockedReason | $extra"
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = finalReason,
                    timestampMs = now,
                )
                return
            }

            val connectedService = service ?: run {
                ExecutorRuntimeStore.setLastDecision(
                    action = action,
                    outcome = DECISION_BLOCKED,
                    reason = "Accessibility service is disconnected.",
                    timestampMs = now,
                )
                return
            }
            connectedService.executeSafeCommand(
                action = action,
                capability = capability,
                x = x,
                y = y,
                startX = startX,
                startY = startY,
                endX = endX,
                endY = endY,
                duration = duration,
                details = details,
            )
        }

        private fun validateExecution(
            runtime: ExecutorRuntimeState,
            service: AgentAccessibilityService?,
            action: String,
            x: Int?,
            y: Int?,
            startX: Int?,
            startY: Int?,
            endX: Int?,
            endY: Int?,
            capability: String?,
            now: Long,
            expectedPackageName: String?,
        ): String? {
            if (service == null || !runtime.accessibilityConnected) {
                return "Accessibility service is not connected."
            }
            if (!runtime.serviceRunning) {
                return "Executor foreground service is not running."
            }
            if (action != "idle" && !runtime.captureActive) {
                return "Screen capture loop is not active."
            }

            if (!isSystemShellAction(action)) {
                val observedPackage = runtime.lastObservedPackage
                if (action != "idle") {
                    if (observedPackage.isNullOrBlank()) {
                        return "Foreground package is unknown."
                    }
                    if (observedPackage == service.packageName) {
                        return "Still on the control app UI."
                    }
                    val packageChangedAt = runtime.lastObservedPackageChangedAtMs
                    val expectedPackage = expectedPackageName?.takeIf { it.isNotBlank() }
                    if (
                        packageChangedAt != null &&
                        now - packageChangedAt < PACKAGE_STABILITY_MS &&
                        observedPackage != expectedPackage
                    ) {
                        return "Foreground app changed too recently. observed=$observedPackage expected=${expectedPackage ?: "-"} age_ms=${now - packageChangedAt}"
                    }
                }
            }

            if (requiresPointerAction(action, capability)) {
                if (action == "drag") {
                    if (startX == null || startY == null || endX == null || endY == null) {
                        return "Drag action is missing start or end coordinates."
                    }
                    val startInBounds = isWithinSafeBounds(service, startX, startY)
                    val endInBounds = isWithinSafeBounds(service, endX, endY)
                    if (!startInBounds || !endInBounds) {
                        return "Drag coordinates are outside the safe bounds."
                    }
                } else {
                    if (x == null || y == null) {
                        return "Pointer action is missing coordinates."
                    }
                    if (!isWithinSafeBounds(service, x, y)) {
                        return "Pointer coordinates are outside the safe bounds: ($x,$y)"
                    }
                }
            }

            val cooldownMs = cooldownFor(action)
            val lastSuccessAt = lastSuccessfulActionAtMs[action]
            if (cooldownMs > 0 && lastSuccessAt != null) {
                val remainingMs = cooldownMs - (now - lastSuccessAt)
                if (remainingMs > 0) {
                    return "Action cooldown active for ${remainingMs}ms."
                }
            }

            return null
        }

        private fun requiresPointerAction(action: String?, capability: String?): Boolean {
            if (capability in pointerCapabilities) {
                return true
            }
            return action in setOf("click", "long_press", "drag")
        }

        private fun isTransientOverlayPackage(packageName: String?): Boolean {
            val normalized = packageName?.trim()?.lowercase() ?: return false
            if (normalized.isBlank()) {
                return false
            }
            if (normalized in transientOverlayPackages) {
                return true
            }
            return transientOverlayPackageTokens.any { token -> token in normalized }
        }

        private fun isWithinSafeBounds(
            service: AgentAccessibilityService,
            x: Int,
            y: Int,
        ): Boolean {
            val metrics = service.resources.displayMetrics
            val minX = (metrics.widthPixels * MIN_X_RATIO).toInt()
            val maxX = (metrics.widthPixels * MAX_X_RATIO).toInt()
            val minY = (metrics.heightPixels * MIN_Y_RATIO).toInt()
            val maxY = (metrics.heightPixels * MAX_Y_RATIO).toInt()
            return x in minX..maxX && y in minY..maxY
        }

        private fun isSystemShellAction(action: String): Boolean {
            return action in setOf("home", "recents", "open_notifications", "open_quick_settings")
        }

        private fun cooldownFor(action: String): Long {
            return when (action) {
                "idle" -> IDLE_COOLDOWN_MS
                "back" -> BACK_COOLDOWN_MS
                "double_back" -> DOUBLE_BACK_COOLDOWN_MS
                "home" -> HOME_COOLDOWN_MS
                "recents" -> RECENTS_COOLDOWN_MS
                "open_notifications", "open_quick_settings" -> SHELL_COOLDOWN_MS
                "scroll_up", "scroll_down" -> SCROLL_COOLDOWN_MS
                "click" -> CLICK_COOLDOWN_MS
                "long_press" -> LONG_PRESS_COOLDOWN_MS
                "drag" -> DRAG_COOLDOWN_MS
                else -> 0L
            }
        }

        fun resetExecutionWindow() {
            lastSuccessfulActionAtMs.clear()
            ExecutorRuntimeStore.setHudSuppressedForGesture(false)
        }
    }
}
