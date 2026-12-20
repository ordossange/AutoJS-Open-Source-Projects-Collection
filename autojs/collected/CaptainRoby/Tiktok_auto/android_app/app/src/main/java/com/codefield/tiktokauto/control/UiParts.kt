package com.codefield.tiktokauto.control

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.codefield.tiktokauto.control.data.LeadEntry
import com.codefield.tiktokauto.control.data.PlannerHistoryEntry
import com.codefield.tiktokauto.control.data.StatusResponse
import com.codefield.tiktokauto.control.state.AppUiState
import com.codefield.tiktokauto.control.ui.theme.Aqua
import com.codefield.tiktokauto.control.ui.theme.SlateBlue
import com.codefield.tiktokauto.control.ui.theme.Success
import com.codefield.tiktokauto.control.ui.theme.Warning

@Composable
fun SnapshotCard(
    imageUrl: String,
    connected: Boolean,
    showLiveScreenshot: Boolean,
    operatorTakeoverActive: Boolean,
    lastTaskPackage: String?,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (operatorTakeoverActive) "任务快照" else "实时截图",
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = when {
                            operatorTakeoverActive -> {
                                if (lastTaskPackage.isNullOrBlank()) {
                                    "当前在工作台前台，尚未记录到任务画面。返回目标应用后会开始同步实时任务画面。"
                                } else {
                                    "当前在工作台前台，已冻结最近一次任务画面。最近任务应用：$lastTaskPackage。返回目标应用后会恢复实时画面。"
                                }
                            }
                            showLiveScreenshot -> "当前设备正在同步手机页面，控制台每 5 秒自动轮询。"
                            connected -> "设备已连接，但尚未开始同步页面，当前显示默认壁纸。"
                            else -> "设备未连接，当前显示默认壁纸。"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                    )
                }
                AssistChip(
                    onClick = {},
                    label = { Text(if (connected) "在线" else "离线") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Smartphone,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (connected) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                        labelColor = if (connected) Success else Warning,
                    ),
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFF5F7FB)),
                contentAlignment = Alignment.Center,
            ) {
                if (!showLiveScreenshot) {
                    SnapshotWallpaper()
                } else {
                    SubcomposeAsyncImage(
                        model = imageUrl,
                        contentDescription = "实时设备截图",
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.FillWidth,
                        loading = {
                            SnapshotWallpaper()
                        },
                        error = {
                            SnapshotWallpaper()
                        },
                        success = {
                            SubcomposeAsyncImageContent()
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun SnapshotWallpaper() {
    Box(contentAlignment = Alignment.BottomStart) {
        Image(
            painter = painterResource(id = R.drawable.home_snapshot_wallpaper),
            contentDescription = "默认首页壁纸",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth,
        )
        Box(
            modifier = Modifier
                .padding(14.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color.Black.copy(alpha = 0.38f))
                .padding(horizontal = 12.dp, vertical = 8.dp),
        ) {
            Text(
                text = "等待手机页面同步",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White,
            )
        }
    }
}

@Composable
fun TaskConfigurationCard(
    state: AppUiState,
    onProfileChange: (String) -> Unit,
    onTitleChange: (String) -> Unit,
    onGoalChange: (String) -> Unit,
    onTargetPackageChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onReset: () -> Unit,
    onApply: () -> Unit,
) {
    val editingLocked = state.status?.runEnabled == true

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "任务配置", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "这里定义当前 profile 和任务目标。运行中不允许切换，避免把执行器中途切到另一套规则。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            if (editingLocked) {
                Text(
                    text = "当前任务正在运行，先 Stop 再修改配置。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Warning,
                )
            }

            if (state.profiles.isEmpty()) {
                Text(
                    text = "当前还没有可用 profile。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Warning,
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "选择 Profile", style = MaterialTheme.typography.titleMedium)
                    state.profiles.forEach { profile ->
                        val selected = profile.id == state.taskProfileDraft
                        val defaultPackage = profile.defaultTargetPackage ?: profile.targetPackage
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (selected) SlateBlue.copy(alpha = 0.10f) else Color(0xFFF7F9FC))
                                .clickable(enabled = !editingLocked) { onProfileChange(profile.id) }
                                .padding(14.dp),
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = profile.title ?: profile.id,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (selected) SlateBlue else MaterialTheme.colorScheme.onSurface,
                                )
                                if (!profile.description.isNullOrBlank()) {
                                    Text(
                                        text = profile.description.orEmpty(),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                                    )
                                }
                                Text(
                                    text = if (defaultPackage.isNullOrBlank()) {
                                        "默认包名：任意前台应用"
                                    } else {
                                        "默认包名：$defaultPackage"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                                )
                                if (profile.capabilities.isNotEmpty()) {
                                    Text(
                                        text = "能力：${profile.capabilities.joinToString(" · ")}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                                    )
                                }
                                if (profile.allowedActions.isNotEmpty()) {
                                    Text(
                                        text = "允许动作：${profile.allowedActions.joinToString(" · ")}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                                    )
                                }
                                if (profile.allowedClickRules.isNotEmpty()) {
                                    Text(
                                        text = "允许点击规则：${profile.allowedClickRules.joinToString(" · ")}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            OutlinedTextField(
                value = state.taskTitleDraft,
                onValueChange = onTitleChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("任务标题") },
                singleLine = true,
                enabled = !editingLocked,
            )
            OutlinedTextField(
                value = state.taskGoalDraft,
                onValueChange = onGoalChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("任务目标") },
                minLines = 2,
                maxLines = 4,
                enabled = !editingLocked,
            )
            OutlinedTextField(
                value = state.taskTargetPackageDraft,
                onValueChange = onTargetPackageChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("目标包名") },
                singleLine = true,
                enabled = !editingLocked,
            )
            OutlinedTextField(
                value = state.taskNotesDraft,
                onValueChange = onNotesChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("附加说明") },
                minLines = 2,
                maxLines = 4,
                enabled = !editingLocked,
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = onReset,
                    enabled = !editingLocked && !state.taskConfigBusy && state.taskEditorDirty,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("还原")
                }
                Button(
                    onClick = onApply,
                    enabled = !editingLocked && !state.taskConfigBusy && state.taskProfileDraft.isNotBlank(),
                    modifier = Modifier.weight(1f),
                ) {
                    Text(if (state.taskConfigBusy) "保存中" else "保存任务配置")
                }
            }
        }
    }
}

@Composable
fun ControlPanel(
    state: AppUiState,
    onStart: () -> Unit,
    onStop: () -> Unit,
) {
    val executorPhase = state.status?.executorPhase ?: state.status?.state ?: "未知"
    val plannerMode = state.status?.plannerMode ?: "workflow"
    val plannerSummary = state.status?.plannerSummary
        ?: "当前仍以确定性执行内核为主，规划器尚未接管实际动作编排。"
    val taskTitle = state.status?.taskTitle ?: "未配置任务"
    val taskGoal = state.status?.taskGoal
    val taskTargetPackage = state.status?.taskTargetPackage
    val taskNotes = state.status?.taskNotes
    val allowedActions = state.status?.allowedActions.orEmpty()
    val allowedClickRules = state.status?.allowedClickRules.orEmpty()
    val plannerRule = state.status?.plannerRule ?: "未记录"
    val plannerReason = state.status?.plannerReason
    val decisionContext = state.status?.decisionContext
    val verificationState = state.status?.verificationState
    val verificationSummary = state.status?.verificationSummary
    val lastScreenType = state.status?.lastScreenType
    val lastPackageName = state.status?.lastPackageName
    val lastVisibleUserCount = state.status?.lastVisibleUserCount

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "控制面板", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "当前任务：$taskTitle",
                style = MaterialTheme.typography.bodyLarge,
            )
            if (!taskGoal.isNullOrBlank()) {
                Text(
                    text = taskGoal,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!taskTargetPackage.isNullOrBlank()) {
                Text(
                    text = "目标包名：$taskTargetPackage",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!taskNotes.isNullOrBlank()) {
                Text(
                    text = taskNotes,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (allowedActions.isNotEmpty()) {
                Text(
                    text = "当前 profile 允许动作：${allowedActions.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (allowedClickRules.isNotEmpty()) {
                Text(
                    text = "当前允许点击规则：${allowedClickRules.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            Text(text = "执行阶段：$executorPhase", style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "规划模式：$plannerMode",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f),
            )
            Text(
                text = "队列长度：${state.status?.queueLength ?: 0} · 最后活跃：${state.status?.lastActive ?: "-"}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
            )
            Text(
                text = "规划规则：$plannerRule",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f),
            )
            if (!verificationState.isNullOrBlank()) {
                Text(
                    text = "动作校验状态：${verificationStateLabel(verificationState)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f),
                )
            }
            if (!verificationSummary.isNullOrBlank()) {
                Text(
                    text = verificationSummary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!plannerReason.isNullOrBlank()) {
                Text(
                    text = plannerReason,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!decisionContext.isNullOrBlank()) {
                Text(
                    text = decisionContext,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!lastScreenType.isNullOrBlank() || !lastPackageName.isNullOrBlank()) {
                Text(
                    text = "最近识别：${lastScreenType ?: "未识别"} · 包名：${lastPackageName ?: "未知"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (lastVisibleUserCount != null) {
                Text(
                    text = "最近可见候选数：$lastVisibleUserCount",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            Text(
                text = plannerSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
            )
            Text(
                text = "AI 服务：${if (state.status?.aiService?.ready == true) "可用" else "不可用"}",
                style = MaterialTheme.typography.bodyMedium,
            )
            if (!state.status?.aiService?.message.isNullOrBlank()) {
                Text(
                    text = state.status?.aiService?.message.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                )
            }
            if (!state.status?.latestAgentSignal?.details.isNullOrBlank()) {
                Divider()
                Text(
                    text = "最近动作：${state.status?.latestAgentSignal?.action.orEmpty()}",
                    style = MaterialTheme.typography.titleMedium,
                )
                if (!state.status?.latestAgentSignal?.plannerRule.isNullOrBlank()) {
                    Text(
                        text = "最近规则：${state.status?.latestAgentSignal?.plannerRule.orEmpty()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.status?.latestAgentSignal?.verificationState.isNullOrBlank()) {
                    Text(
                        text = "最近校验：${verificationStateLabel(state.status?.latestAgentSignal?.verificationState)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.status?.latestAgentSignal?.verificationSummary.isNullOrBlank()) {
                    Text(
                        text = state.status?.latestAgentSignal?.verificationSummary.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.status?.latestAgentSignal?.screenType.isNullOrBlank()) {
                    Text(
                        text = "最近屏幕：${state.status?.latestAgentSignal?.screenType.orEmpty()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                if (!state.status?.latestAgentSignal?.decisionReason.isNullOrBlank()) {
                    Text(
                        text = state.status?.latestAgentSignal?.decisionReason.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
                Text(
                    text = state.status?.latestAgentSignal?.details.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
            }
            if (!state.status?.plannerHistory.isNullOrEmpty()) {
                Divider()
                Text(text = "最近规划轨迹", style = MaterialTheme.typography.titleMedium)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    state.status?.plannerHistory?.take(4)?.forEach { entry ->
                        PlannerHistoryRow(entry = entry)
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ElevatedButton(
                    onClick = onStart,
                    enabled = !state.controlBusy && state.status?.runEnabled != true,
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(imageVector = Icons.Outlined.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.size(6.dp))
                    Text("Start")
                }
                OutlinedButton(
                    onClick = onStop,
                    enabled = !state.controlBusy && state.status?.runEnabled == true,
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(imageVector = Icons.Outlined.Stop, contentDescription = null)
                    Spacer(modifier = Modifier.size(6.dp))
                    Text("Stop")
                }
            }
        }
    }
}

@Composable
private fun PlannerHistoryRow(entry: PlannerHistoryEntry) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFFF7F9FC))
            .padding(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "${entry.timestamp ?: "--"} · ${entry.action ?: "idle"} · ${entry.plannerRule ?: "unknown_rule"}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
            )
            if (!entry.plannerReason.isNullOrBlank()) {
                Text(
                    text = entry.plannerReason.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
                )
            }
            if (!entry.decisionContext.isNullOrBlank()) {
                Text(
                    text = entry.decisionContext.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
            if (!entry.verificationState.isNullOrBlank()) {
                Text(
                    text = "校验：${verificationStateLabel(entry.verificationState)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
            if (!entry.verificationSummary.isNullOrBlank()) {
                Text(
                    text = entry.verificationSummary.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
        }
    }
}

@Composable
fun LeadsSection(status: StatusResponse?, leads: List<LeadEntry>) {
    LeadsSection(
        status = status,
        leads = leads,
        selectedLeadId = null,
        selectedLeadIds = emptySet(),
        onSelectLead = {},
        onToggleLeadBatchSelection = {},
    )
}

@Composable
fun LeadsSection(
    status: StatusResponse?,
    leads: List<LeadEntry>,
    selectedLeadId: String?,
    selectedLeadIds: Set<String>,
    onSelectLead: (String) -> Unit,
    onToggleLeadBatchSelection: (String) -> Unit,
    emptyHint: String = "当前还没有线索。",
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(text = "已采集线索", style = MaterialTheme.typography.titleLarge)
            Text(
                text = when {
                    leads.isNotEmpty() -> "最新线索会在这里出现，并按优先级评分排序。"
                    status?.awaitingStart == true -> "设备已连接，等待点击 Start。"
                    else -> emptyHint
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
            )
            if (leads.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFF7F9FC))
                        .padding(18.dp),
                ) {
                    Text(text = "暂无线索数据")
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    val groupedLeads = leads.groupBy { lead ->
                        lead.meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new"
                    }
                    val orderedStatuses = listOf("new", "qualified", "contacted", "nurturing", "won", "archived")
                    orderedStatuses.forEach { status ->
                        val entries = groupedLeads[status]
                            .orEmpty()
                            .sortedWith(
                                compareByDescending<LeadEntry> { it.insight?.score ?: 0 }
                                    .thenByDescending { it.meta?.starred == true }
                                    .thenByDescending { it.timestamp }
                            )
                        if (entries.isEmpty()) {
                            return@forEach
                        }
                        Text(
                            text = "${statusDisplayName(status)} · ${entries.size}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.78f),
                        )
                        entries.forEach { lead ->
                            LeadCard(
                                lead = lead,
                                selected = lead.id != null && lead.id == selectedLeadId,
                                batchSelected = lead.id != null && selectedLeadIds.contains(lead.id),
                                onClick = {
                                    lead.id?.let(onSelectLead)
                                },
                                onToggleBatchSelection = {
                                    lead.id?.let(onToggleLeadBatchSelection)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LeadCard(
    lead: LeadEntry,
    selected: Boolean = false,
    batchSelected: Boolean = false,
    onClick: (() -> Unit)? = null,
    onToggleBatchSelection: (() -> Unit)? = null,
) {
    val nickname = lead.data.nickname ?: lead.data.douyinId ?: "未知用户"
    val contact = lead.data.contactInfo ?: "未识别到联系方式"
    val bio = lead.data.bio ?: lead.data.reasoning ?: "暂无简介"
    val insightLabel = lead.insight?.priorityLabel ?: "待评估"
    val insightScore = lead.insight?.score ?: 0
    val statusLabel = when (lead.meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new") {
        "qualified" -> "已确认"
        "contacted" -> "已联系"
        "nurturing" -> "培育中"
        "won" -> "已成交"
        "archived" -> "已归档"
        else -> "待处理"
    }
    Card(
        modifier = if (onClick != null) Modifier.clickable { onClick() } else Modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) SlateBlue.copy(alpha = 0.08f) else Color(0xFFF8FAFD),
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Aqua.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = nickname.take(1).uppercase(), color = Aqua, fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.size(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = nickname,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = lead.timestamp,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text(text = statusLabel) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (selected) SlateBlue.copy(alpha = 0.16f) else if (lead.data.isTargetCustomer) Success.copy(alpha = 0.12f) else Warning.copy(alpha = 0.12f),
                        labelColor = if (selected) SlateBlue else if (lead.data.isTargetCustomer) Success else Warning,
                    ),
                )
                AssistChip(
                    onClick = {},
                    label = { Text(text = "$insightLabel $insightScore") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = when (lead.insight?.priority) {
                            "high" -> Success.copy(alpha = 0.12f)
                            "medium" -> SlateBlue.copy(alpha = 0.12f)
                            else -> Color(0xFFF1F4FA)
                        },
                        labelColor = when (lead.insight?.priority) {
                            "high" -> Success
                            "medium" -> SlateBlue
                            else -> MaterialTheme.colorScheme.onSurface
                        },
                    ),
                )
                AssistChip(
                    onClick = { onToggleBatchSelection?.invoke() },
                    label = { Text(text = if (batchSelected) "已选中" else "加入批量") },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (batchSelected) SlateBlue.copy(alpha = 0.12f) else Color(0xFFF1F4FA),
                        labelColor = if (batchSelected) SlateBlue else MaterialTheme.colorScheme.onSurface,
                    ),
                )
            }
            Text(text = contact, color = SlateBlue, fontWeight = FontWeight.Medium)
            if (!lead.meta?.tags.isNullOrEmpty()) {
                Text(
                    text = "标签：${lead.meta?.tags?.joinToString(" · ").orEmpty()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
            Text(
                text = bio,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
            )
            if (!lead.meta?.notes.isNullOrBlank()) {
                Text(
                    text = "备注：${lead.meta?.notes.orEmpty()}",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
        }
    }
}

@Composable
fun MetricCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    value: String,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(icon, contentDescription = null, tint = SlateBlue)
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
            )
            Text(text = value, style = MaterialTheme.typography.headlineMedium, color = valueColor)
        }
    }
}

private fun statusDisplayName(status: String): String = when (status) {
    "qualified" -> "已确认"
    "contacted" -> "已联系"
    "nurturing" -> "培育中"
    "won" -> "已成交"
    "archived" -> "已归档"
    else -> "待处理"
}

private fun verificationStateLabel(state: String?): String = when (state) {
    "awaiting_transition" -> "等待过渡"
    "retrying" -> "重试中"
    "fallback" -> "Fallback 中"
    "settled" -> "已达成"
    "steady" -> "正常推进"
    else -> state ?: "未知"
}

@Composable
fun InfoBanner(message: String, tint: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(tint.copy(alpha = 0.10f))
            .padding(14.dp),
    ) {
        Text(text = message, color = tint, style = MaterialTheme.typography.bodyMedium)
    }
}
