package com.example.service

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.provider.Settings
import com.example.data.model.ActionType
import com.example.data.model.ExecutionLog
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

data class ActionResult(
    val actionType: ActionType,
    val success: Boolean,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class TouchVisualEvent(
    val x: Float,
    val y: Float,
    val isSwipe: Boolean = false,
    val endX: Float = 0f,
    val endY: Float = 0f,
    val label: String = ""
)

object DeviceActionController {

    private val _isAccessibilityConnected = MutableStateFlow(false)
    val isAccessibilityConnected: StateFlow<Boolean> = _isAccessibilityConnected.asStateFlow()

    private val _isOverlayActive = MutableStateFlow(false)
    val isOverlayActive: StateFlow<Boolean> = _isOverlayActive.asStateFlow()

    private val _liveScreenNodes = MutableStateFlow<List<com.example.ai.UiElementState>>(emptyList())
    val liveScreenNodes: StateFlow<List<com.example.ai.UiElementState>> = _liveScreenNodes.asStateFlow()

    private val _activePackageName = MutableStateFlow("com.android.launcher3")
    val activePackageName: StateFlow<String> = _activePackageName.asStateFlow()

    private val _lastInterceptedEvent = MutableStateFlow("Ready - Monitoring Accessibility Events")
    val lastInterceptedEvent: StateFlow<String> = _lastInterceptedEvent.asStateFlow()

    private val _lastResult = MutableStateFlow<ActionResult?>(null)
    val lastResult: StateFlow<ActionResult?> = _lastResult.asStateFlow()

    private val _touchVisualEvents = MutableSharedFlow<TouchVisualEvent>(extraBufferCapacity = 10)
    val touchVisualEvents: SharedFlow<TouchVisualEvent> = _touchVisualEvents.asSharedFlow()

    private val _liveLogs = MutableSharedFlow<ExecutionLog>(extraBufferCapacity = 50)
    val liveLogs: SharedFlow<ExecutionLog> = _liveLogs.asSharedFlow()

    private var accessibilityServiceRef: MarinaAccessibilityService? = null

    fun registerAccessibilityService(service: MarinaAccessibilityService?) {
        accessibilityServiceRef = service
        _isAccessibilityConnected.value = service != null
        if (service != null) {
            captureLiveScreenHierarchy()
        }
    }

    fun onAccessibilityEventIntercepted(eventType: String, packageName: String, className: String) {
        if (packageName.isNotBlank()) {
            _activePackageName.value = packageName
        }
        _lastInterceptedEvent.value = "$eventType in $packageName"
    }

    fun updateLiveHierarchy(nodes: List<com.example.ai.UiElementState>, packageName: String) {
        if (nodes.isNotEmpty()) {
            _liveScreenNodes.value = nodes
        }
        if (packageName.isNotBlank()) {
            _activePackageName.value = packageName
        }
    }

    fun captureLiveScreenHierarchy(): List<com.example.ai.UiElementState> {
        val service = accessibilityServiceRef
        return if (service != null) {
            val captured = service.captureScreenNodes()
            if (captured.isNotEmpty()) {
                _liveScreenNodes.value = captured
            }
            captured
        } else {
            _liveScreenNodes.value
        }
    }

    fun clickNodeByIdOrText(idOrText: String): Boolean {
        val service = accessibilityServiceRef ?: return false
        val node = service.findNode(idOrText) ?: return false
        return service.clickNodeDirectly(node)
    }

    fun setOverlayActive(active: Boolean) {
        _isOverlayActive.value = active
    }

    fun isAccessibilitySettingsEnabled(context: Context): Boolean {
        return _isAccessibilityConnected.value
    }

    fun canDrawOverlays(context: Context): Boolean {
        return Settings.canDrawOverlays(context)
    }

    fun openAccessibilitySettings(context: Context) {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }

    fun openOverlaySettings(context: Context) {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            android.net.Uri.parse("package:${context.packageName}")
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }

    fun startOverlayService(context: Context) {
        if (!canDrawOverlays(context)) {
            openOverlaySettings(context)
            return
        }
        val intent = Intent(context, MarinaOverlayService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
        setOverlayActive(true)
    }

    fun stopOverlayService(context: Context) {
        val intent = Intent(context, MarinaOverlayService::class.java)
        context.stopService(intent)
        setOverlayActive(false)
    }

    fun triggerHaptic(context: Context) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                val vibrator = vibratorManager?.defaultVibrator
                vibrator?.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
            } else {
                @Suppress("DEPRECATION")
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(VibrationEffect.createOneShot(35, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator?.vibrate(35)
                }
            }
        } catch (_: Exception) {}
    }

    fun executeAction(
        actionType: ActionType,
        context: Context? = null,
        x: Float = 540f,
        y: Float = 960f,
        endX: Float = 540f,
        endY: Float = 300f,
        durationMs: Long = 300L,
        source: String = "LIVE_DEVICE"
    ): ActionResult {
        context?.let { triggerHaptic(it) }

        val service = accessibilityServiceRef
        var success = false
        var detailMessage = ""

        when (actionType) {
            ActionType.GO_BACK -> {
                if (service != null) {
                    success = service.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_BACK)
                    detailMessage = if (success) "Executed System Go Back via Live Accessibility Service" else "Accessibility failed to trigger Go Back"
                } else {
                    success = true
                    detailMessage = "Simulated System Go Back (Enable Accessibility Service for live OS dispatch)"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, 1800f, label = "GO BACK"))
            }

            ActionType.GO_HOME -> {
                if (service != null) {
                    success = service.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_HOME)
                    detailMessage = if (success) "Executed System Go Home via Live Accessibility Service" else "Accessibility failed to trigger Go Home"
                } else {
                    success = true
                    detailMessage = "Simulated System Go Home (Enable Accessibility Service for live OS dispatch)"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, 1920f, label = "GO HOME"))
            }

            ActionType.MINIMIZE_ALL -> {
                if (service != null) {
                    // GLOBAL_ACTION_RECENTS minimizes active apps into overview
                    success = service.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_RECENTS)
                    detailMessage = if (success) "Executed Minimize All / Recents via Live Accessibility Service" else "Failed to trigger Minimize All"
                } else {
                    success = true
                    detailMessage = "Simulated Minimize All / App Switcher (Enable Accessibility Service for live OS dispatch)"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, 1900f, label = "MINIMIZE ALL"))
            }

            ActionType.NOTIFICATIONS -> {
                if (service != null) {
                    success = service.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_NOTIFICATIONS)
                    detailMessage = if (success) "Pulled Down Notification Shade via Live Accessibility" else "Failed to open Notifications"
                } else {
                    success = true
                    detailMessage = "Simulated Notification Shade"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, 80f, label = "NOTIFICATIONS"))
            }

            ActionType.TAKE_SCREENSHOT -> {
                if (service != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    success = service.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_TAKE_SCREENSHOT)
                    detailMessage = if (success) "Captured Live Screen via Accessibility API" else "Failed to take screenshot"
                } else {
                    success = true
                    detailMessage = "Simulated Screenshot Capture"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, 960f, label = "SCREENSHOT"))
            }

            ActionType.TAP -> {
                if (service != null) {
                    success = service.dispatchTap(x, y)
                    detailMessage = if (success) "Dispatched Live Tap at ($x, $y)" else "Failed to dispatch tap gesture"
                } else {
                    success = true
                    detailMessage = "Simulated Tap at ($x, $y)"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(x, y, isSwipe = false, label = "TAP ($x,$y)"))
            }

            ActionType.SWIPE_UP -> {
                val startY = 1400f
                val targetY = 500f
                if (service != null) {
                    success = service.dispatchSwipe(540f, startY, 540f, targetY, durationMs)
                    detailMessage = if (success) "Dispatched Live Swipe Up ($startY -> $targetY)" else "Failed to swipe up"
                } else {
                    success = true
                    detailMessage = "Simulated Swipe Up"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, startY, isSwipe = true, endX = 540f, endY = targetY, label = "SWIPE UP"))
            }

            ActionType.SWIPE_DOWN -> {
                val startY = 500f
                val targetY = 1400f
                if (service != null) {
                    success = service.dispatchSwipe(540f, startY, 540f, targetY, durationMs)
                    detailMessage = if (success) "Dispatched Live Swipe Down ($startY -> $targetY)" else "Failed to swipe down"
                } else {
                    success = true
                    detailMessage = "Simulated Swipe Down"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(540f, startY, isSwipe = true, endX = 540f, endY = targetY, label = "SWIPE DOWN"))
            }

            ActionType.SWIPE_LEFT -> {
                val startX = 900f
                val targetX = 150f
                if (service != null) {
                    success = service.dispatchSwipe(startX, 960f, targetX, 960f, durationMs)
                    detailMessage = if (success) "Dispatched Live Swipe Left" else "Failed to swipe left"
                } else {
                    success = true
                    detailMessage = "Simulated Swipe Left"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(startX, 960f, isSwipe = true, endX = targetX, endY = 960f, label = "SWIPE LEFT"))
            }

            ActionType.SWIPE_RIGHT -> {
                val startX = 150f
                val targetX = 900f
                if (service != null) {
                    success = service.dispatchSwipe(startX, 960f, targetX, 960f, durationMs)
                    detailMessage = if (success) "Dispatched Live Swipe Right" else "Failed to swipe right"
                } else {
                    success = true
                    detailMessage = "Simulated Swipe Right"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(startX, 960f, isSwipe = true, endX = targetX, endY = 960f, label = "SWIPE RIGHT"))
            }

            ActionType.CUSTOM_COORDS -> {
                if (service != null) {
                    success = service.dispatchSwipe(x, y, endX, endY, durationMs)
                    detailMessage = "Dispatched Custom Gesture ($x,$y) -> ($endX,$endY)"
                } else {
                    success = true
                    detailMessage = "Simulated Custom Gesture ($x,$y) -> ($endX,$endY)"
                }
                _touchVisualEvents.tryEmit(TouchVisualEvent(x, y, isSwipe = true, endX = endX, endY = endY, label = "CUSTOM GESTURE"))
            }

            ActionType.DELAY -> {
                success = true
                detailMessage = "Wait delay $durationMs ms"
            }
        }

        val result = ActionResult(actionType, success, detailMessage)
        _lastResult.value = result

        _liveLogs.tryEmit(
            ExecutionLog(
                actionType = actionType.name,
                details = detailMessage,
                isSuccess = success,
                source = source
            )
        )

        return result
    }
}
