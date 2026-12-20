package com.codefield.tiktokauto.control

import android.Manifest
import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.text.format.DateFormat
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.codefield.tiktokauto.control.execution.AgentAccessibilityService
import com.codefield.tiktokauto.control.state.AppUiState
import com.codefield.tiktokauto.control.ui.theme.SlateBlue
import com.codefield.tiktokauto.control.ui.theme.Success
import com.codefield.tiktokauto.control.ui.theme.Warning

@Composable
fun ExecutorShellScreen(
    state: AppUiState,
    onStartExecutor: () -> Unit,
    onSetAutomationEnabled: (Boolean) -> Unit,
    onSetClickAutomationEnabled: (Boolean) -> Unit,
    onStartScreenCapture: (Int, Intent) -> Unit,
    onStopExecutor: () -> Unit,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var overlayGranted by remember { mutableStateOf(Settings.canDrawOverlays(context)) }
    var notificationsEnabled by remember { mutableStateOf(NotificationManagerCompat.from(context).areNotificationsEnabled()) }
    var notificationPermissionGranted by remember { mutableStateOf(hasNotificationPermission(context)) }
    var accessibilityEnabled by remember { mutableStateOf(isAccessibilityServiceEnabled(context)) }
    val accessibilityConnected = state.executorRuntime.accessibilityConnected
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) {
        notificationsEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
        notificationPermissionGranted = hasNotificationPermission(context)
    }
    val screenCaptureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        val data = result.data
        if (result.resultCode == Activity.RESULT_OK && data != null) {
            onStartScreenCapture(result.resultCode, data)
        }
    }

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                overlayGranted = Settings.canDrawOverlays(context)
                notificationsEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
                notificationPermissionGranted = hasNotificationPermission(context)
                accessibilityEnabled = isAccessibilityServiceEnabled(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "执行器底座", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "这里负责把同一个 App 切到执行器运行面。默认只推帧和展示建议动作；只有你手动开启总开关后，才允许执行 back、double_back、scroll 和白名单点击这类受控动作。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AssistChip(
                        onClick = {},
                        label = { Text(if (state.executorRuntime.serviceRunning) "前台服务运行中" else "前台服务未启动") },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (state.executorRuntime.serviceRunning) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                            labelColor = if (state.executorRuntime.serviceRunning) Success else Warning,
                        ),
                    )
                    AssistChip(
                        onClick = {},
                        label = {
                            Text(
                                when {
                                    accessibilityConnected -> "辅助服务已连接"
                                    accessibilityEnabled -> "辅助服务已启用未连接"
                                    else -> "辅助服务未启用"
                                },
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (accessibilityConnected) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                            labelColor = if (accessibilityConnected) Success else Warning,
                        ),
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text(if (state.executorRuntime.captureActive) "正在推帧" else "未推帧") },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (state.executorRuntime.captureActive) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                            labelColor = if (state.executorRuntime.captureActive) Success else Warning,
                        ),
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text(if (state.executorRuntime.automationEnabled) "动作执行已开启" else "动作执行已关闭") },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (state.executorRuntime.automationEnabled) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                            labelColor = if (state.executorRuntime.automationEnabled) Success else Warning,
                        ),
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text(if (state.executorRuntime.clickAutomationEnabled) "白名单点击已开启" else "白名单点击已关闭") },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (state.executorRuntime.clickAutomationEnabled) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                            labelColor = if (state.executorRuntime.clickAutomationEnabled) Success else Warning,
                        ),
                    )
                }
                Text(
                    text = "最近观察到的包名：${state.executorRuntime.lastObservedPackage ?: "暂无"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                Text(
                    text = "当前会话：${state.executorRuntime.currentSessionId ?: "暂无"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                Text(
                    text = "悬浮 HUD：${if (state.executorRuntime.overlayVisible) "已显示" else "未显示"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                Text(
                    text = if (state.executorRuntime.operatorTakeoverActive) {
                        "操作员接管：已生效，当前在工作台前台，任务画面已冻结。"
                    } else {
                        "操作员接管：未生效，当前为实时任务观察。"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                if (!state.executorRuntime.lastTaskVisiblePackage.isNullOrBlank()) {
                    Text(
                        text = "最近任务应用：${state.executorRuntime.lastTaskVisiblePackage}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.lastFrameUploadedAtMs != null) {
                    Text(
                        text = "最近同步时间：${formatTimestamp(state.executorRuntime.lastFrameUploadedAtMs)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.lastTaskFrameAtMs != null) {
                    Text(
                        text = "最近任务画面时间：${formatTimestamp(state.executorRuntime.lastTaskFrameAtMs)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedAction.isNullOrBlank()) {
                    Text(
                        text = "后端建议动作：${state.executorRuntime.latestSuggestedAction}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (
                    !state.executorRuntime.latestSuggestedLayer.isNullOrBlank() ||
                    !state.executorRuntime.latestSuggestedCapability.isNullOrBlank()
                ) {
                    Text(
                        text = buildString {
                            append("动作层级：")
                            append(state.executorRuntime.latestSuggestedLayer ?: "--")
                            if (!state.executorRuntime.latestSuggestedCapability.isNullOrBlank()) {
                                append(" · capability=")
                                append(state.executorRuntime.latestSuggestedCapability)
                            }
                            if (!state.executorRuntime.latestSuggestedActionSource.isNullOrBlank()) {
                                append(" · source=")
                                append(state.executorRuntime.latestSuggestedActionSource)
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.latestSuggestedX != null && state.executorRuntime.latestSuggestedY != null) {
                    Text(
                        text = "建议坐标：(${state.executorRuntime.latestSuggestedX}, ${state.executorRuntime.latestSuggestedY})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedDetails.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.latestSuggestedDetails.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedPlannerRule.isNullOrBlank()) {
                    Text(
                        text = "后端规则：${state.executorRuntime.latestSuggestedPlannerRule}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedScreenType.isNullOrBlank()) {
                    Text(
                        text = "识别屏幕：${state.executorRuntime.latestSuggestedScreenType}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedDecisionReason.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.latestSuggestedDecisionReason.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedDecisionContext.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.latestSuggestedDecisionContext.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedVerificationState.isNullOrBlank()) {
                    Text(
                        text = "动作校验状态：${verificationStateLabel(state.executorRuntime.latestSuggestedVerificationState)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.latestSuggestedVerificationSummary.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.latestSuggestedVerificationSummary.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (
                    !state.executorRuntime.latestSuggestedVerificationHint.isNullOrBlank() ||
                    state.executorRuntime.latestSuggestedRequiresVisualAnalysis != null
                ) {
                    Text(
                        text = buildString {
                            append("执行校验：")
                            append(state.executorRuntime.latestSuggestedVerificationHint ?: "--")
                            state.executorRuntime.latestSuggestedRequiresVisualAnalysis?.let { required ->
                                append(" · visual=")
                                append(if (required) "yes" else "no")
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.latestAllowedActions.isNotEmpty()) {
                    Text(
                        text = "当前 profile 允许动作：${state.executorRuntime.latestAllowedActions.joinToString(" · ")}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.latestAllowedClickRules.isNotEmpty()) {
                    Text(
                        text = "当前允许点击规则：${state.executorRuntime.latestAllowedClickRules.joinToString(" · ")}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.lastError.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.lastError.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Warning,
                    )
                }
                if (!state.executorRuntime.lastDecisionAction.isNullOrBlank()) {
                    Text(
                        text = "最近动作决策：${state.executorRuntime.lastDecisionOutcome ?: "--"} · ${state.executorRuntime.lastDecisionAction}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (!state.executorRuntime.lastDecisionReason.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.lastDecisionReason.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.lastDecisionAtMs != null) {
                    Text(
                        text = "最近决策时间：${formatTimestamp(state.executorRuntime.lastDecisionAtMs)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.executorRuntime.lastExecutedAction.isNullOrBlank()) {
                    Text(
                        text = "最近已执行动作：${state.executorRuntime.lastExecutedAction}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (!state.executorRuntime.lastExecutedDetails.isNullOrBlank()) {
                    Text(
                        text = state.executorRuntime.lastExecutedDetails.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (state.executorRuntime.lastExecutedAtMs != null) {
                    Text(
                        text = "最近执行时间：${formatTimestamp(state.executorRuntime.lastExecutedAtMs)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !notificationPermissionGranted) {
                                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                onStartExecutor()
                            }
                        },
                        enabled = !state.executorRuntime.serviceRunning,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("启动执行器")
                    }
                    OutlinedButton(
                        onClick = onStopExecutor,
                        enabled = state.executorRuntime.serviceRunning,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("停止执行器")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { onSetAutomationEnabled(true) },
                        enabled = !state.executorRuntime.automationEnabled,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("允许安全动作")
                    }
                    OutlinedButton(
                        onClick = { onSetAutomationEnabled(false) },
                        enabled = state.executorRuntime.automationEnabled,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("关闭动作执行")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { onSetClickAutomationEnabled(true) },
                        enabled = state.executorRuntime.automationEnabled && !state.executorRuntime.clickAutomationEnabled,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("允许白名单点击")
                    }
                    OutlinedButton(
                        onClick = { onSetClickAutomationEnabled(false) },
                        enabled = state.executorRuntime.clickAutomationEnabled,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("关闭白名单点击")
                    }
                }
            }
        }

        PermissionCard(
            icon = Icons.Outlined.AdminPanelSettings,
            title = "辅助服务",
            description = "执行器识别当前屏幕所在应用，需要先启用无障碍服务。当前只监听窗口切换，尽量减轻设置页卡顿。",
            statusLabel = when {
                accessibilityConnected -> "已连接"
                accessibilityEnabled -> "已启用未连接"
                else -> "待启用"
            },
            statusOk = accessibilityConnected,
            buttonLabel = "打开辅助功能设置",
            onClick = { openAccessibilitySettings(context) },
        )

        PermissionCard(
            icon = Icons.Outlined.Layers,
            title = "悬浮层权限",
            description = "执行器现在会用它承载迷你 HUD 和快速停机控件。部分华为机型如果没直接看到本应用，可退回应用详情页继续开启。",
            statusLabel = if (overlayGranted) "已授权" else "待授权",
            statusOk = overlayGranted,
            buttonLabel = "打开悬浮层设置",
            onClick = { openOverlaySettings(context) },
        )

        PermissionCard(
            icon = Icons.Outlined.NotificationsActive,
            title = "通知权限",
            description = "前台服务通知需要通知权限。Android 13 及以上请先授权，再启动执行器。",
            statusLabel = if (notificationsEnabled && notificationPermissionGranted) "已开启" else "待开启",
            statusOk = notificationsEnabled && notificationPermissionGranted,
            buttonLabel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !notificationPermissionGranted) {
                "请求通知权限"
            } else {
                "打开通知设置"
            },
            onClick = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !notificationPermissionGranted) {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    openNotificationSettings(context)
                }
            },
        )

        PermissionCard(
            icon = Icons.Outlined.Visibility,
            title = "录屏推帧",
            description = "授权后，执行器会持续截取当前屏幕并上报到后端 /analyze。默认只推帧；只有在你手动开启受控动作后，才可能执行 back、double_back、scroll 这类安全动作。",
            statusLabel = if (state.executorRuntime.captureActive) "已推帧" else "待授权",
            statusOk = state.executorRuntime.captureActive,
            buttonLabel = if (state.executorRuntime.captureActive) "重新授权录屏" else "授权并开始推帧",
            onClick = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !notificationPermissionGranted) {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    val manager = context.getSystemService(MediaProjectionManager::class.java)
                    screenCaptureLauncher.launch(manager.createScreenCaptureIntent())
                }
            },
        )

        PermissionCard(
            icon = Icons.Outlined.OpenInNew,
            title = "受控动作执行",
            description = "默认关闭。开启后只会执行 idle、back、double_back、scroll_up、scroll_down 这几类受控动作；且必须满足推帧已开启、前台不是本应用、界面已稳定、未命中冷却等前置条件。",
            statusLabel = if (state.executorRuntime.automationEnabled) "已开启" else "默认关闭",
            statusOk = state.executorRuntime.automationEnabled,
            buttonLabel = if (state.executorRuntime.automationEnabled) "关闭动作执行" else "允许安全动作",
            onClick = { onSetAutomationEnabled(!state.executorRuntime.automationEnabled) },
        )

        PermissionCard(
            icon = Icons.Outlined.OpenInNew,
            title = "白名单点击",
            description = "默认关闭。只有当前 profile 允许 click、你已开启受控动作执行、且这里也手动开启后，执行器才会按后端给出的坐标做点击。坐标超范围、包名不稳定、仍停留在本应用时都会被拦截。",
            statusLabel = if (state.executorRuntime.clickAutomationEnabled) "已开启" else "默认关闭",
            statusOk = state.executorRuntime.clickAutomationEnabled,
            buttonLabel = if (state.executorRuntime.clickAutomationEnabled) "关闭白名单点击" else "允许白名单点击",
            onClick = { onSetClickAutomationEnabled(!state.executorRuntime.clickAutomationEnabled) },
            enabled = state.executorRuntime.automationEnabled || state.executorRuntime.clickAutomationEnabled,
        )

        AuditStreamCard(
            currentSessionId = state.executorRuntime.currentSessionId,
            events = state.executorRuntime.auditEvents,
        )
    }
}

@Composable
private fun AuditStreamCard(
    currentSessionId: String?,
    events: List<com.codefield.tiktokauto.control.execution.ExecutorAuditEvent>,
) {
    val context = LocalContext.current
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(text = "本地审计流", style = MaterialTheme.typography.titleLarge)
            if (!currentSessionId.isNullOrBlank()) {
                Text(
                    text = "当前会话：$currentSessionId",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = {
                        val text = com.codefield.tiktokauto.control.execution.ExecutorAuditLogStore.exportAsPlainText()
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "获客执行器审计日志")
                            putExtra(Intent.EXTRA_TEXT, text)
                        }
                        context.startActivity(Intent.createChooser(intent, "导出审计日志"))
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("导出审计文本")
                }
                OutlinedButton(
                    onClick = {
                        com.codefield.tiktokauto.control.execution.ExecutorAuditLogStore.clear()
                        com.codefield.tiktokauto.control.execution.ExecutorRuntimeStore.replaceAuditEvents(emptyList())
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("清空本地审计")
                }
            }
            if (events.isEmpty()) {
                Text(
                    text = "执行器还没有记录到本地事件。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                val grouped = events.groupBy { it.sessionId ?: "未归档" }.entries.toList()
                grouped.take(3).forEach { entry ->
                    Text(
                        text = "会话：${entry.key}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    entry.value.take(4).forEach { event ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "${formatTimestamp(event.timestampMs)} · ${event.title}",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            if (!event.detail.isNullOrBlank()) {
                                Text(
                                    text = event.detail.orEmpty(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PermissionCard(
    icon: ImageVector,
    title: String,
    description: String,
    statusLabel: String,
    statusOk: Boolean,
    buttonLabel: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SlateBlue.copy(alpha = 0.10f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(icon, contentDescription = null, tint = SlateBlue)
                }
                Spacer(modifier = Modifier.size(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    )
                }
                AssistChip(
                    onClick = {},
                    label = { Text(statusLabel) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (statusOk) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                        labelColor = if (statusOk) Success else Warning,
                    ),
                )
            }
            OutlinedButton(onClick = onClick, enabled = enabled, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Outlined.OpenInNew, contentDescription = null)
                Spacer(modifier = Modifier.size(8.dp))
                Text(buttonLabel)
            }
        }
    }
}

private fun isAccessibilityServiceEnabled(context: Context): Boolean {
    val enabled = Settings.Secure.getInt(context.contentResolver, Settings.Secure.ACCESSIBILITY_ENABLED, 0) == 1
    if (!enabled) {
        return false
    }
    val expected = ComponentName(context, AgentAccessibilityService::class.java).flattenToString()
    val enabledServices = Settings.Secure.getString(
        context.contentResolver,
        Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES,
    ).orEmpty()
    return enabledServices.split(':').any { it.equals(expected, ignoreCase = true) }
}

private fun openAccessibilitySettings(context: Context) {
    context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
}

private fun openOverlaySettings(context: Context) {
    val manufacturer = Build.MANUFACTURER.orEmpty().lowercase()
    val appDetailsIntent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.parse("package:${context.packageName}")
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    if (manufacturer.contains("huawei") || manufacturer.contains("honor")) {
        context.startActivity(appDetailsIntent)
        return
    }

    val packageIntent = Intent(
        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
        Uri.parse("package:${context.packageName}"),
    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    val genericIntent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    val launched = runCatching {
        context.startActivity(packageIntent)
        true
    }.getOrElse {
        runCatching {
            context.startActivity(genericIntent)
            true
        }.getOrDefault(false)
    }

    if (!launched) {
        context.startActivity(appDetailsIntent)
    }
}

private fun openNotificationSettings(context: Context) {
    val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        }
    } else {
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:${context.packageName}")
        }
    }.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}

private fun hasNotificationPermission(context: Context): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        return true
    }
    return ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.POST_NOTIFICATIONS,
    ) == PackageManager.PERMISSION_GRANTED
}

private fun formatTimestamp(timestampMs: Long?): String {
    if (timestampMs == null) {
        return "--"
    }
    return DateFormat.format("HH:mm:ss", timestampMs).toString()
}

private fun verificationStateLabel(state: String?): String = when (state) {
    "awaiting_transition" -> "等待过渡"
    "retrying" -> "重试中"
    "fallback" -> "Fallback 中"
    "settled" -> "已达成"
    "steady" -> "正常推进"
    else -> state ?: "未知"
}
