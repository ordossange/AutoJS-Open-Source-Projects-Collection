package com.codefield.tiktokauto.control.execution

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ExecutorAuditEvent(
    val timestampMs: Long,
    val kind: String,
    val title: String,
    val detail: String? = null,
    val sessionId: String? = null,
)

data class ExecutorRuntimeState(
    val serviceRunning: Boolean = false,
    val accessibilityConnected: Boolean = false,
    val captureActive: Boolean = false,
    val automationEnabled: Boolean = false,
    val clickAutomationEnabled: Boolean = false,
    val overlayVisible: Boolean = false,
    val hudSuppressedForGesture: Boolean = false,
    val operatorTakeoverActive: Boolean = false,
    val operatorTakeoverSinceMs: Long? = null,
    val currentSessionId: String? = null,
    val backendRunEnabled: Boolean = false,
    val backendAwaitingStart: Boolean = true,
    val lastObservedPackage: String? = null,
    val lastObservedPackageChangedAtMs: Long? = null,
    val lastFrameUploadedAtMs: Long? = null,
    val lastTaskFrameAtMs: Long? = null,
    val lastTaskVisiblePackage: String? = null,
    val latestSuggestedAction: String? = null,
    val latestSuggestedLayer: String? = null,
    val latestSuggestedCapability: String? = null,
    val latestSuggestedActionSource: String? = null,
    val latestSuggestedX: Int? = null,
    val latestSuggestedY: Int? = null,
    val latestSuggestedDetails: String? = null,
    val latestSuggestedPlannerRule: String? = null,
    val latestSuggestedScreenType: String? = null,
    val latestSuggestedDecisionReason: String? = null,
    val latestSuggestedDecisionContext: String? = null,
    val latestSuggestedVerificationHint: String? = null,
    val latestSuggestedVerificationState: String? = null,
    val latestSuggestedVerificationSummary: String? = null,
    val latestSuggestedRequiresVisualAnalysis: Boolean? = null,
    val latestAllowedActions: List<String> = emptyList(),
    val latestAllowedClickRules: List<String> = emptyList(),
    val lastDecisionAction: String? = null,
    val lastDecisionOutcome: String? = null,
    val lastDecisionReason: String? = null,
    val lastDecisionAtMs: Long? = null,
    val lastExecutedAction: String? = null,
    val lastExecutedDetails: String? = null,
    val lastExecutedAtMs: Long? = null,
    val lastError: String? = null,
    val auditEvents: List<ExecutorAuditEvent> = emptyList(),
)

object ExecutorRuntimeStore {
    private val _state = MutableStateFlow(ExecutorRuntimeState())
    val state: StateFlow<ExecutorRuntimeState> = _state.asStateFlow()

    fun snapshot(): ExecutorRuntimeState = _state.value

    fun replaceAuditEvents(events: List<ExecutorAuditEvent>) {
        _state.update { current ->
            current.copy(auditEvents = events)
        }
    }

    fun setCurrentSession(sessionId: String?) {
        var changed = false
        _state.update { current ->
            changed = current.currentSessionId != sessionId
            current.copy(currentSessionId = sessionId)
        }
        if (changed && !sessionId.isNullOrBlank()) {
            appendAuditEvent(
                kind = "session",
                title = "Audit session switched",
                detail = sessionId,
            )
        }
    }

    fun setBackendRunState(runEnabled: Boolean, awaitingStart: Boolean) {
        var changed = false
        _state.update { current ->
            changed = current.backendRunEnabled != runEnabled ||
                current.backendAwaitingStart != awaitingStart
            current.copy(
                backendRunEnabled = runEnabled,
                backendAwaitingStart = awaitingStart,
            )
        }
        if (changed) {
            appendAuditEvent(
                kind = "task",
                title = if (runEnabled) "Backend task started" else "Backend task stopped",
                detail = if (awaitingStart) "Waiting for task start." else "Task execution enabled.",
            )
        }
    }

    fun setServiceRunning(running: Boolean) {
        _state.update { current ->
            current.copy(serviceRunning = running)
        }
    }

    fun setAccessibilityConnected(connected: Boolean) {
        _state.update { current ->
            current.copy(accessibilityConnected = connected)
        }
    }

    fun setCaptureActive(active: Boolean) {
        _state.update { current ->
            current.copy(
                captureActive = active,
                operatorTakeoverActive = if (active) current.operatorTakeoverActive else false,
                operatorTakeoverSinceMs = if (active) current.operatorTakeoverSinceMs else null,
            )
        }
    }

    fun setClickAutomationEnabled(enabled: Boolean) {
        var changed = false
        var ignored = false
        _state.update { current ->
            if (enabled && !current.automationEnabled) {
                ignored = true
                return@update current
            }
            changed = current.clickAutomationEnabled != enabled
            current.copy(clickAutomationEnabled = enabled)
        }
        if (ignored) {
            appendAuditEvent(
                kind = "toggle",
                title = "Pointer automation enable ignored",
                detail = "Enable controlled automation first.",
            )
            return
        }
        if (changed) {
            appendAuditEvent(
                kind = "toggle",
                title = if (enabled) "Pointer automation enabled" else "Pointer automation disabled",
            )
        }
    }

    fun setOverlayVisible(visible: Boolean) {
        _state.update { current ->
            current.copy(overlayVisible = visible)
        }
    }

    fun setHudSuppressedForGesture(suppressed: Boolean) {
        _state.update { current ->
            current.copy(hudSuppressedForGesture = suppressed)
        }
    }

    fun setLastObservedPackage(packageName: String?) {
        _state.update { current ->
            val changedAt = if (packageName != current.lastObservedPackage) {
                System.currentTimeMillis()
            } else {
                current.lastObservedPackageChangedAtMs
            }
            current.copy(
                lastObservedPackage = packageName,
                lastObservedPackageChangedAtMs = changedAt,
            )
        }
    }

    fun setLastFrameUploadedAt(timestampMs: Long?) {
        _state.update { current ->
            current.copy(lastFrameUploadedAtMs = timestampMs)
        }
    }

    fun setLastTaskFrame(
        timestampMs: Long?,
        packageName: String?,
    ) {
        _state.update { current ->
            current.copy(
                lastTaskFrameAtMs = timestampMs,
                lastTaskVisiblePackage = packageName ?: current.lastTaskVisiblePackage,
            )
        }
    }

    fun setOperatorTakeover(active: Boolean) {
        var changed = false
        _state.update { current ->
            changed = current.operatorTakeoverActive != active
            current.copy(
                operatorTakeoverActive = active,
                operatorTakeoverSinceMs = when {
                    !active -> null
                    current.operatorTakeoverActive -> current.operatorTakeoverSinceMs
                    else -> System.currentTimeMillis()
                },
            )
        }
        if (changed) {
            appendAuditEvent(
                kind = "takeover",
                title = if (active) "操作员接管已生效" else "操作员接管已解除",
                detail = if (active) {
                    "当前前台是工作台，任务画面与建议动作已冻结。"
                } else {
                    "已回到目标应用，恢复实时任务观察。"
                },
            )
        }
    }

    fun setLatestSuggestedCommand(
        action: String?,
        layer: String? = null,
        capability: String? = null,
        actionSource: String? = null,
        x: Int? = null,
        y: Int? = null,
        details: String?,
        plannerRule: String? = null,
        screenType: String? = null,
        decisionReason: String? = null,
        decisionContext: String? = null,
        verificationHint: String? = null,
        verificationState: String? = null,
        verificationSummary: String? = null,
        requiresVisualAnalysis: Boolean? = null,
        allowedActions: List<String> = emptyList(),
        allowedClickRules: List<String> = emptyList(),
    ) {
        _state.update { current ->
            current.copy(
                latestSuggestedAction = action,
                latestSuggestedLayer = layer,
                latestSuggestedCapability = capability,
                latestSuggestedActionSource = actionSource,
                latestSuggestedX = x,
                latestSuggestedY = y,
                latestSuggestedDetails = details,
                latestSuggestedPlannerRule = plannerRule,
                latestSuggestedScreenType = screenType,
                latestSuggestedDecisionReason = decisionReason,
                latestSuggestedDecisionContext = decisionContext,
                latestSuggestedVerificationHint = verificationHint,
                latestSuggestedVerificationState = verificationState,
                latestSuggestedVerificationSummary = verificationSummary,
                latestSuggestedRequiresVisualAnalysis = requiresVisualAnalysis,
                latestAllowedActions = allowedActions,
                latestAllowedClickRules = allowedClickRules,
            )
        }
        if (!action.isNullOrBlank()) {
            val detailText = buildString {
                if (!layer.isNullOrBlank()) {
                    append("layer=").append(layer)
                }
                if (!capability.isNullOrBlank()) {
                    if (isNotEmpty()) append(" | ")
                    append("capability=").append(capability)
                }
                if (x != null && y != null) {
                    if (isNotEmpty()) append(" | ")
                    append("point=(").append(x).append(",").append(y).append(")")
                }
                if (!details.isNullOrBlank()) {
                    if (isNotEmpty()) append(" | ")
                    append(details)
                }
                if (!verificationHint.isNullOrBlank()) {
                    if (isNotEmpty()) append(" | ")
                    append("verify=").append(verificationHint)
                }
                if (!verificationState.isNullOrBlank()) {
                    if (isNotEmpty()) append(" | ")
                    append("verification_state=").append(verificationState)
                }
            }.ifBlank { null }
            appendAuditEvent(
                kind = "suggestion",
                title = "Backend suggested action: $action",
                detail = detailText,
            )
        }
    }

    fun setLastDecision(
        action: String?,
        outcome: String?,
        reason: String?,
        timestampMs: Long?,
    ) {
        _state.update { current ->
            current.copy(
                lastDecisionAction = action,
                lastDecisionOutcome = outcome,
                lastDecisionReason = reason,
                lastDecisionAtMs = timestampMs,
            )
        }
        if (!action.isNullOrBlank() && !outcome.isNullOrBlank()) {
            appendAuditEvent(
                kind = "decision",
                title = "$outcome | $action",
                detail = reason,
                timestampMs = timestampMs ?: System.currentTimeMillis(),
            )
        }
    }

    fun setLastExecutedCommand(action: String?, details: String?, timestampMs: Long?) {
        _state.update { current ->
            current.copy(
                lastExecutedAction = action,
                lastExecutedDetails = details,
                lastExecutedAtMs = timestampMs,
            )
        }
        if (!action.isNullOrBlank()) {
            appendAuditEvent(
                kind = "execution",
                title = "Executed action: $action",
                detail = details,
                timestampMs = timestampMs ?: System.currentTimeMillis(),
            )
        }
    }

    fun setLastError(message: String?) {
        var shouldAppend = false
        _state.update { current ->
            shouldAppend = !message.isNullOrBlank() && current.lastError != message
            current.copy(lastError = message)
        }
        if (shouldAppend) {
            appendAuditEvent(
                kind = "error",
                title = "Executor error",
                detail = message,
            )
        }
    }

    fun setAutomationEnabled(enabled: Boolean) {
        var changed = false
        var clickWasEnabled = false
        _state.update { current ->
            changed = current.automationEnabled != enabled
            clickWasEnabled = current.clickAutomationEnabled
            current.copy(
                automationEnabled = enabled,
                clickAutomationEnabled = if (enabled) current.clickAutomationEnabled else false,
            )
        }
        if (changed) {
            appendAuditEvent(
                kind = "toggle",
                title = if (enabled) "Controlled automation enabled" else "Controlled automation disabled",
            )
        }
        if (!enabled && clickWasEnabled) {
            appendAuditEvent(
                kind = "toggle",
                title = "Pointer automation disabled",
                detail = "Disabled together with controlled automation.",
            )
        }
    }

    fun appendAuditEvent(
        kind: String,
        title: String,
        detail: String? = null,
        timestampMs: Long = System.currentTimeMillis(),
    ) {
        val event = ExecutorAuditEvent(
            timestampMs = timestampMs,
            kind = kind,
            title = title,
            detail = detail,
            sessionId = _state.value.currentSessionId,
        )
        _state.update { current ->
            current.copy(
                auditEvents = listOf(event) + current.auditEvents.take(19),
            )
        }
        ExecutorAuditLogStore.append(event)
    }
}
