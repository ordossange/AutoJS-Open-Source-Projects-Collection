package com.codefield.tiktokauto.control

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.codefield.tiktokauto.control.data.ProfileOption
import com.codefield.tiktokauto.control.state.AppSection
import com.codefield.tiktokauto.control.state.AppUiState
import com.codefield.tiktokauto.control.ui.theme.Danger
import com.codefield.tiktokauto.control.ui.theme.SlateBlue
import com.codefield.tiktokauto.control.ui.theme.Success
import com.codefield.tiktokauto.control.ui.theme.Warning
import java.io.File

@Composable
fun AppSectionSwitcher(
    selected: AppSection,
    onSelect: (AppSection) -> Unit,
) {
    val sections = AppSection.values().toList()
    Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(sections, key = { it.name }) { section ->
                val selectedSection = selected == section
                AssistChip(
                    onClick = { onSelect(section) },
                    label = { Text(section.title) },
                    leadingIcon = {
                        Icon(
                            imageVector = section.icon,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (selectedSection) SlateBlue.copy(alpha = 0.12f) else Color(0xFFF6F8FB),
                        labelColor = if (selectedSection) SlateBlue else MaterialTheme.colorScheme.onSurface,
                        leadingIconContentColor = if (selectedSection) SlateBlue else MaterialTheme.colorScheme.onSurface,
                    ),
                )
            }
        }
    }
}

@Composable
fun HomeOverviewScreen(
    state: AppUiState,
    screenshotUrl: String,
    onOpenTasks: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SnapshotCard(
            imageUrl = screenshotUrl,
            connected = state.status?.deviceConnected == true,
            showLiveScreenshot = state.executorRuntime.captureActive,
            operatorTakeoverActive = state.executorRuntime.operatorTakeoverActive,
            lastTaskPackage = state.executorRuntime.lastTaskVisiblePackage,
        )
        if (state.refreshing) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }
        if (!state.dashboardMessage.isNullOrBlank()) {
            val isError = state.dashboardMessage.contains("失败") ||
                state.dashboardMessage.contains("error", ignoreCase = true)
            InfoBanner(
                message = state.dashboardMessage,
                tint = if (isError) Danger else SlateBlue,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.TaskAlt,
                title = "累计扫描",
                value = state.status?.processedCount?.toString() ?: "--",
            )
            MetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Security,
                title = "命中线索",
                value = state.leads.size.toString(),
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Smartphone,
                title = "设备连接",
                value = if (state.status?.deviceConnected == true) "在线" else "离线",
                valueColor = if (state.status?.deviceConnected == true) Success else Warning,
            )
            MetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Router,
                title = "当前任务",
                value = if (state.status?.runEnabled == true) "运行中" else "待启动",
                valueColor = if (state.status?.runEnabled == true) SlateBlue else Warning,
            )
        }
        HomeTaskCard(state = state, onOpenTasks = onOpenTasks)
        HomeAgentCard(state = state)
    }
}

@Composable
fun TaskWorkspaceScreen(
    state: AppUiState,
    onProfileChange: (String) -> Unit,
    onTitleChange: (String) -> Unit,
    onGoalChange: (String) -> Unit,
    onTargetPackageChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onReset: () -> Unit,
    onApply: () -> Unit,
    onStart: () -> Unit,
    onStop: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionIntroCard(
            title = "任务中心",
            description = "这里处理任务模板、当前运行配置和规则侧的控制面板。后续的多任务调度、任务模板和会话回放会继续落到这里。",
        )
        TaskConfigurationCard(
            state = state,
            onProfileChange = onProfileChange,
            onTitleChange = onTitleChange,
            onGoalChange = onGoalChange,
            onTargetPackageChange = onTargetPackageChange,
            onNotesChange = onNotesChange,
            onReset = onReset,
            onApply = onApply,
        )
        ControlPanel(
            state = state,
            onStart = onStart,
            onStop = onStop,
        )
    }
}

@Composable
fun LeadsWorkspaceScreen(
    state: AppUiState,
    onSelectLead: (String) -> Unit,
    onToggleLeadBatchSelection: (String) -> Unit,
    onClearLeadBatchSelection: () -> Unit,
    onFilterChange: (String) -> Unit,
    onPriorityFilterChange: (String) -> Unit,
    onStatusChange: (String) -> Unit,
    onTagsChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onFollowUpDueChange: (String) -> Unit,
    onToggleStarred: () -> Unit,
    onBulkStatusChange: (String) -> Unit,
    onBulkTagsChange: (String) -> Unit,
    onApplyBulk: () -> Unit,
    onTimelineSummaryChange: (String) -> Unit,
    onTimelineDetailsChange: (String) -> Unit,
    onAddTimelineEvent: () -> Unit,
    onGenerateLeadAdvice: () -> Unit,
    onSetLeadFollowUpCompleted: (Boolean) -> Unit,
    onSyncCrm: (List<String>) -> Unit,
    onReset: () -> Unit,
    onSave: () -> Unit,
) {
    val filteredLeads = state.leads.filter { lead ->
        val status = lead.meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new"
        val priority = lead.insight?.priority ?: "low"
        (state.leadFilterStatus == "all" || status == state.leadFilterStatus) &&
            (state.leadFilterPriority == "all" || priority == state.leadFilterPriority)
    }
    val selectedLead = filteredLeads.firstOrNull { it.id == state.selectedLeadId }
        ?: state.leads.firstOrNull { it.id == state.selectedLeadId }
    val todoLeads = state.leads
        .filter { lead ->
            val followUpState = lead.meta?.followUpState
            followUpState == "pending" || followUpState == "overdue"
        }
        .sortedWith(
            compareBy<com.codefield.tiktokauto.control.data.LeadEntry> {
                if (it.meta?.followUpState == "overdue") 0 else 1
            }.thenBy { it.meta?.followUpDueAt.orEmpty() }
                .thenByDescending { it.insight?.score ?: 0 }
        )

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionIntroCard(
            title = "线索中心",
            description = "这里承接线索筛选、批量处理、来源证据和跟进时间线。后续继续往 CRM 同步和自动提醒扩展。",
        )
        LeadSummaryCard(state = state)
        LeadFilterCard(
            selectedFilter = state.leadFilterStatus,
            selectedPriority = state.leadFilterPriority,
            leads = state.leads,
            onFilterChange = onFilterChange,
            onPriorityFilterChange = onPriorityFilterChange,
        )
        LeadExportCard(
            filteredLeads = filteredLeads,
            selectedFilter = state.leadFilterStatus,
            selectedPriority = state.leadFilterPriority,
        )
        LeadCrmSyncCard(
            state = state,
            filteredLeads = filteredLeads,
            onSyncCrm = onSyncCrm,
        )
        LeadTodoQueueCard(
            leads = todoLeads,
            selectedLeadId = state.selectedLeadId,
            onSelectLead = onSelectLead,
        )
        LeadBulkActionCard(
            state = state,
            onBulkStatusChange = onBulkStatusChange,
            onBulkTagsChange = onBulkTagsChange,
            onApplyBulk = onApplyBulk,
            onClearSelection = onClearLeadBatchSelection,
        )
        LeadWorkbenchCard(
            state = state,
            selectedLead = selectedLead,
            onStatusChange = onStatusChange,
            onTagsChange = onTagsChange,
            onNotesChange = onNotesChange,
            onToggleStarred = onToggleStarred,
            onReset = onReset,
            onSave = onSave,
        )
        LeadEvidenceCard(selectedLead = selectedLead)
        LeadAdviceCard(
            state = state,
            selectedLead = selectedLead,
            onGenerateLeadAdvice = onGenerateLeadAdvice,
        )
        LeadFollowUpCard(
            state = state,
            selectedLead = selectedLead,
            onDueChange = onFollowUpDueChange,
            onSetCompleted = onSetLeadFollowUpCompleted,
            onSave = onSave,
        )
        LeadTimelineCard(
            state = state,
            selectedLead = selectedLead,
            onSummaryChange = onTimelineSummaryChange,
            onDetailsChange = onTimelineDetailsChange,
            onAddTimelineEvent = onAddTimelineEvent,
        )
        LeadsSection(
            status = state.status,
            leads = filteredLeads,
            selectedLeadId = state.selectedLeadId,
            selectedLeadIds = state.selectedLeadIds,
            onSelectLead = onSelectLead,
            onToggleLeadBatchSelection = onToggleLeadBatchSelection,
            emptyHint = if (state.leads.isNotEmpty()) "当前筛选条件下没有线索。" else "当前还没有线索。",
        )
    }
}

@Composable
fun StrategyWorkspaceScreen(
    state: AppUiState,
    onCrmEnabledChange: (Boolean) -> Unit,
    onCrmTargetNameChange: (String) -> Unit,
    onCrmWebhookUrlChange: (String) -> Unit,
    onCrmAuthTokenChange: (String) -> Unit,
    onAnalyticsWindowChange: (Int) -> Unit,
    onApplyCrmConfig: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionIntroCard(
            title = "增长策略",
            description = "这里聚焦多平台获客策略、渠道 profile 和 AI 赋能能力。",
        )
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "当前获客策略", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "当前任务：${state.status?.taskTitle ?: "未配置"}",
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(
                    text = "当前 profile：${state.status?.taskProfileId ?: "未配置"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
                Text(
                    text = "当前建议动作：${state.executorRuntime.latestSuggestedAction ?: "idle"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
                if (!state.status?.taskGoal.isNullOrBlank()) {
                    Text(
                        text = "任务目标：${state.status?.taskGoal.orEmpty()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    )
                }
                if (!state.status?.taskTargetPackage.isNullOrBlank()) {
                    Text(
                        text = "目标包名：${state.status?.taskTargetPackage.orEmpty()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    )
                }
            }
        }
        GrowthAnalyticsOverviewCard(state = state, onWindowChange = onAnalyticsWindowChange)
        SourceBreakdownCard(state = state)
        ChannelBreakdownCard(state = state)
        CrmSyncConfigCard(
            state = state,
            onEnabledChange = onCrmEnabledChange,
            onTargetNameChange = onCrmTargetNameChange,
            onWebhookUrlChange = onCrmWebhookUrlChange,
            onAuthTokenChange = onCrmAuthTokenChange,
            onApply = onApplyCrmConfig,
        )
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "可用获客 Profile", style = MaterialTheme.typography.titleLarge)
                state.profiles.forEach { profile ->
                    StrategyProfileRow(profile = profile, active = profile.id == state.status?.taskProfileId)
                }
            }
        }
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "AI 赋能方向", style = MaterialTheme.typography.titleLarge)
                StrategyCapabilityRow(
                    title = "多平台线索识别",
                    description = "不仅识别联系方式，还要识别行业、业务类型、合作意图和可触达信号。",
                )
                StrategyCapabilityRow(
                    title = "线索优先级判断",
                    description = "结合主页信息、页面上下文、联系方式质量和历史跟进状态做 AI 评分。",
                )
                StrategyCapabilityRow(
                    title = "跟进建议与话术",
                    description = "围绕不同渠道、不同线索类型生成跟进建议，而不是停在采集层。",
                )
                StrategyCapabilityRow(
                    title = "渠道效果复盘",
                    description = "后续接入会话回放、渠道对比和转化漏斗，支撑商业化运营。",
                )
            }
        }
    }
}

@Composable
private fun HomeTaskCard(
    state: AppUiState,
    onOpenTasks: () -> Unit,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "任务概览", style = MaterialTheme.typography.titleLarge)
            Text(
                text = state.status?.taskTitle ?: "还没有配置任务",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            if (!state.status?.taskGoal.isNullOrBlank()) {
                Text(
                    text = state.status?.taskGoal.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Text(
                text = "当前 profile：${state.status?.taskProfileId ?: "未配置"}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            if (!state.status?.taskTargetPackage.isNullOrBlank()) {
                Text(
                    text = "目标包名：${state.status?.taskTargetPackage.orEmpty()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
            Text(
                text = "首页现在只保留任务摘要，真正的启动、停止和配置入口统一放在“任务”页。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            Button(
                onClick = onOpenTasks,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    if (state.status?.runEnabled == true) {
                        "前往任务页查看运行详情"
                    } else {
                        "前往任务页启动任务"
                    }
                )
            }
            /*
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = onStart,
                    enabled = !state.controlBusy && state.status?.runEnabled != true,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("启动任务")
                }
                OutlinedButton(
                    onClick = onStop,
                    enabled = !state.controlBusy && state.status?.runEnabled == true,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("停止任务")
                }
            }
            */
        }
    }
}

@Composable
private fun HomeAgentCard(state: AppUiState) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "运行概况", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "规划模式：${state.status?.plannerMode ?: "workflow"}",
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                text = "AI 服务：${if (state.status?.aiService?.ready == true) "可用" else "不可用"}",
                style = MaterialTheme.typography.bodyMedium,
                color = if (state.status?.aiService?.ready == true) Success else Warning,
            )
            if (!state.status?.plannerRule.isNullOrBlank()) {
                Text(
                    text = "当前规则：${state.status?.plannerRule.orEmpty()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
            if (!state.status?.plannerReason.isNullOrBlank()) {
                Text(
                    text = state.status?.plannerReason.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
            if (!state.executorRuntime.latestSuggestedAction.isNullOrBlank()) {
                Text(
                    text = "最近建议动作：${state.executorRuntime.latestSuggestedAction}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
        }
    }
}

@Composable
private fun LeadSummaryCard(state: AppUiState) {
    val statusCounts = state.leads.groupingBy { lead ->
        lead.meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new"
    }.eachCount()

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "线索漏斗概览", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Security,
                title = "已采集",
                    value = state.leads.size.toString(),
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Bolt,
                    title = "已跟进",
                value = (statusCounts["contacted"] ?: 0).toString(),
                valueColor = SlateBlue,
            )
        }
        val highPriorityCount = state.leads.count { (it.insight?.priority ?: "low") == "high" }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LeadMetaChip(label = "高优先级 $highPriorityCount", highlighted = highPriorityCount > 0)
            LeadMetaChip(label = "待处理 ${statusCounts["new"] ?: 0}", highlighted = false)
            LeadMetaChip(label = "已确认 ${statusCounts["qualified"] ?: 0}", highlighted = true)
            LeadMetaChip(label = "培育中 ${statusCounts["nurturing"] ?: 0}", highlighted = false)
            LeadMetaChip(label = "已成交 ${statusCounts["won"] ?: 0}", highlighted = false)
        }
        }
    }
}

@Composable
private fun GrowthAnalyticsOverviewCard(
    state: AppUiState,
    onWindowChange: (Int) -> Unit,
) {
    val analytics = state.growthAnalytics
    val summary = analytics?.summary
    val maxFunnelCount = analytics?.funnel?.maxOfOrNull { it.count } ?: 0

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "渠道效果复盘", style = MaterialTheme.typography.titleLarge)
            AnalyticsWindowChips(
                selectedDays = state.analyticsWindowDays,
                onWindowChange = onWindowChange,
            )
            if (summary == null) {
                Text(
                    text = if (state.analyticsBusy) "正在加载漏斗和渠道复盘数据。" else "当前窗口没有复盘数据。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                Text(
                    text = "${analytics.windowLabel ?: "全部"} · ${analytics.windowLeadCount} 条线索",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Security,
                        title = "已采集",
                        value = summary.capturedCount.toString(),
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.TaskAlt,
                        title = "已确认",
                        value = summary.qualifiedCount.toString(),
                        valueColor = SlateBlue,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Router,
                        title = "已联系",
                        value = summary.contactedCount.toString(),
                        valueColor = Success,
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Bolt,
                        title = "已成交",
                        value = summary.wonCount.toString(),
                        valueColor = Success,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LeadMetaChip(label = "高优先级 ${summary.highPriorityCount}", highlighted = summary.highPriorityCount > 0)
                    LeadMetaChip(label = "可触达 ${summary.contactReadyCount}", highlighted = summary.contactReadyCount > 0)
                    LeadMetaChip(label = "待跟进 ${summary.pendingFollowUpCount}", highlighted = summary.pendingFollowUpCount > 0)
                    LeadMetaChip(label = "已逾期 ${summary.overdueFollowUpCount}", highlighted = summary.overdueFollowUpCount > 0)
                }
                analytics.funnel.forEach { stage ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFF7F9FC))
                            .padding(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = stage.label ?: stage.stage ?: "--",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "阶段转化 ${formatPercent(stage.conversionRate)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                                )
                            }
                            Text(
                                text = stage.count.toString(),
                                style = MaterialTheme.typography.titleLarge,
                                color = SlateBlue,
                            )
                        }
                        if (maxFunnelCount > 0) {
                            LinearProgressIndicator(
                                progress = { stage.count.toFloat() / maxFunnelCount.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = SlateBlue,
                                trackColor = Color(0xFFE7ECF5),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SourceBreakdownCard(state: AppUiState) {
    val sources = state.growthAnalytics?.sourceBreakdown.orEmpty()
    val maxLeadCount = sources.maxOfOrNull { it.leadCount } ?: 0

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "来源渠道表现", style = MaterialTheme.typography.titleLarge)
            if (sources.isEmpty()) {
                Text(
                    text = "还没有足够的来源数据。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                sources.forEach { source ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFF7F9FC))
                            .padding(14.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = source.name ?: "未知页面",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "${source.leadCount} 条",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SlateBlue,
                                )
                            }
                            Text(
                                text = "命中率 ${formatPercent(source.targetRate)} · 联系提取率 ${formatPercent(source.contactRate)} · 成交率 ${formatPercent(source.winRate)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                            )
                            if (maxLeadCount > 0) {
                                LinearProgressIndicator(
                                    progress = { source.leadCount.toFloat() / maxLeadCount.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(999.dp)),
                                    color = SlateBlue,
                                    trackColor = Color(0xFFE7ECF5),
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                LeadMetaChip(label = "目标 ${source.targetCount}", highlighted = source.targetCount > 0)
                                LeadMetaChip(label = "可触达 ${source.contactCount}", highlighted = source.contactCount > 0)
                                LeadMetaChip(label = "高优先级 ${source.highPriorityCount}", highlighted = source.highPriorityCount > 0)
                                LeadMetaChip(label = "成交 ${source.wonCount}", highlighted = source.wonCount > 0)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChannelBreakdownCard(state: AppUiState) {
    val channels = state.growthAnalytics?.channelBreakdown.orEmpty()
    val maxLeadCount = channels.maxOfOrNull { it.leadCount } ?: 0

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "推荐触达渠道表现", style = MaterialTheme.typography.titleLarge)
            if (channels.isEmpty()) {
                Text(
                    text = "还没有建议渠道数据，先在线索页生成一批跟进建议。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                channels.forEach { channel ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFF7F9FC))
                            .padding(14.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = channel.name ?: "未生成建议",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "${channel.leadCount} 条",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SlateBlue,
                                )
                            }
                            Text(
                                text = "触达转化 ${formatPercent(channel.contactConversionRate)} · 成交率 ${formatPercent(channel.winRate)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                            )
                            if (maxLeadCount > 0) {
                                LinearProgressIndicator(
                                    progress = { channel.leadCount.toFloat() / maxLeadCount.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(999.dp)),
                                    color = SlateBlue,
                                    trackColor = Color(0xFFE7ECF5),
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                LeadMetaChip(label = "已备首触 ${channel.firstTouchReadyCount}", highlighted = channel.firstTouchReadyCount > 0)
                                LeadMetaChip(label = "已联系 ${channel.contactedCount}", highlighted = channel.contactedCount > 0)
                                LeadMetaChip(label = "培育中 ${channel.nurturingCount}", highlighted = channel.nurturingCount > 0)
                                LeadMetaChip(label = "成交 ${channel.wonCount}", highlighted = channel.wonCount > 0)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LeadWorkbenchCard(
    state: AppUiState,
    selectedLead: com.codefield.tiktokauto.control.data.LeadEntry?,
    onStatusChange: (String) -> Unit,
    onTagsChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onToggleStarred: () -> Unit,
    onReset: () -> Unit,
    onSave: () -> Unit,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "线索工作台", style = MaterialTheme.typography.titleLarge)
            if (!state.leadMessage.isNullOrBlank()) {
                InfoBanner(
                    message = state.leadMessage.orEmpty(),
                    tint = if (state.leadMessage.orEmpty().contains("失败")) Danger else SlateBlue,
                )
            }
            if (selectedLead == null) {
                Text(
                    text = "先从下方列表里选中一条线索，再编辑它的状态、标签和备注。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                val nickname = selectedLead.data.nickname ?: selectedLead.data.douyinId ?: "未知用户"
                val statusOptions = listOf("new" to "待处理", "qualified" to "已确认", "contacted" to "已联系", "nurturing" to "培育中", "won" to "已成交", "archived" to "已归档")
                Text(
                    text = nickname,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = selectedLead.data.contactInfo ?: "未识别到联系方式",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateBlue,
                )
                Text(
                    text = "线索 ID：${selectedLead.id ?: "--"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
                Text(
                    text = "状态",
                    style = MaterialTheme.typography.titleMedium,
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(statusOptions, key = { it.first }) { option ->
                        LeadMetaChip(
                            label = option.second,
                            highlighted = state.leadStatusDraft == option.first,
                            onClick = { onStatusChange(option.first) },
                        )
                    }
                }
                OutlinedTextField(
                    value = state.leadTagsDraft,
                    onValueChange = onTagsChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("标签") },
                    placeholder = { Text("例如：高意向, 直播, 美妆") },
                    enabled = !state.leadMetaBusy,
                )
                OutlinedTextField(
                    value = state.leadNotesDraft,
                    onValueChange = onNotesChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("跟进备注") },
                    minLines = 3,
                    maxLines = 5,
                    enabled = !state.leadMetaBusy,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = onToggleStarred,
                        modifier = Modifier.weight(1f),
                        enabled = !state.leadMetaBusy,
                    ) {
                        Text(if (state.leadStarredDraft) "取消重点" else "标记重点")
                    }
                    OutlinedButton(
                        onClick = onReset,
                        modifier = Modifier.weight(1f),
                        enabled = !state.leadMetaBusy && state.leadEditorDirty,
                    ) {
                        Text("还原")
                    }
                    Button(
                        onClick = onSave,
                        modifier = Modifier.weight(1f),
                        enabled = !state.leadMetaBusy && state.leadEditorDirty,
                    ) {
                        Text(if (state.leadMetaBusy) "保存中" else "保存")
                    }
                }
            }
        }
    }
}

@Composable
private fun LeadEvidenceCard(
    selectedLead: com.codefield.tiktokauto.control.data.LeadEntry?,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "来源证据", style = MaterialTheme.typography.titleLarge)
            if (selectedLead == null) {
                Text(
                    text = "选中线索后，这里会显示来源时间、识别页面、联系方式证据和模型判断理由。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                EvidenceRow(label = "采集时间", value = selectedLead.timestamp)
                EvidenceRow(label = "页面类型", value = selectedLead.data.screenType ?: "未知")
                EvidenceRow(
                    label = "线索评分",
                    value = buildString {
                        append(selectedLead.insight?.score ?: 0)
                        append(" 分")
                        selectedLead.insight?.priorityLabel?.takeIf { it.isNotBlank() }?.let {
                            append(" · ")
                            append(it)
                        }
                    },
                )
                EvidenceRow(label = "联系方式", value = selectedLead.data.contactInfo ?: "未提取")
                EvidenceRow(label = "主页简介", value = selectedLead.data.bio ?: "未提取")
                EvidenceRow(label = "模型判断", value = selectedLead.data.reasoning ?: "暂无判断理由")
                if (!selectedLead.insight?.reasons.isNullOrEmpty()) {
                    EvidenceRow(
                        label = "评分依据",
                        value = selectedLead.insight?.reasons?.joinToString("；").orEmpty(),
                    )
                }
                EvidenceRow(
                    label = "最后更新",
                    value = listOfNotNull(
                        selectedLead.meta?.updatedAt,
                        selectedLead.meta?.updatedBy?.let { "由 $it" },
                    ).joinToString(" · ").ifBlank { "尚未编辑" },
                )
            }
        }
    }
}

@Composable
private fun LeadFilterCard(
    selectedFilter: String,
    selectedPriority: String,
    leads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
    onFilterChange: (String) -> Unit,
    onPriorityFilterChange: (String) -> Unit,
) {
    val filterOptions = listOf(
        "all" to "全部",
        "new" to "待处理",
        "qualified" to "已确认",
        "contacted" to "已联系",
        "nurturing" to "培育中",
        "won" to "已成交",
        "archived" to "已归档",
    )
    val counts = leads.groupingBy { lead ->
        lead.meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new"
    }.eachCount()
    val priorityOptions = listOf(
        "all" to "全部优先级",
        "high" to "高优先级",
        "medium" to "中优先级",
        "low" to "低优先级",
    )
    val priorityCounts = leads.groupingBy { lead ->
        lead.insight?.priority ?: "low"
    }.eachCount()

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "状态筛选", style = MaterialTheme.typography.titleLarge)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filterOptions, key = { it.first }) { option ->
                    val count = if (option.first == "all") leads.size else (counts[option.first] ?: 0)
                    LeadMetaChip(
                        label = "${option.second} $count",
                        highlighted = selectedFilter == option.first,
                        onClick = { onFilterChange(option.first) },
                    )
                }
            }
            Text(
                text = "优先级筛选",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.76f),
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(priorityOptions, key = { it.first }) { option ->
                    val count = if (option.first == "all") leads.size else (priorityCounts[option.first] ?: 0)
                    LeadMetaChip(
                        label = "${option.second} $count",
                        highlighted = selectedPriority == option.first,
                        onClick = { onPriorityFilterChange(option.first) },
                    )
                }
            }
        }
    }
}

@Composable
private fun LeadBulkActionCard(
    state: AppUiState,
    onBulkStatusChange: (String) -> Unit,
    onBulkTagsChange: (String) -> Unit,
    onApplyBulk: () -> Unit,
    onClearSelection: () -> Unit,
) {
    val statusOptions = listOf(
        "new" to "待处理",
        "qualified" to "已确认",
        "contacted" to "已联系",
        "nurturing" to "培育中",
        "won" to "已成交",
        "archived" to "已归档",
    )

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "批量操作", style = MaterialTheme.typography.titleLarge)
            Text(
                text = if (state.selectedLeadIds.isEmpty()) {
                    "先从下方列表勾选要批量处理的线索。"
                } else {
                    "当前已选 ${state.selectedLeadIds.size} 条线索，可批量更新状态或追加标签。"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(statusOptions, key = { it.first }) { option ->
                    LeadMetaChip(
                        label = option.second,
                        highlighted = state.leadBulkStatusDraft == option.first,
                        onClick = { onBulkStatusChange(option.first) },
                    )
                }
            }
            OutlinedTextField(
                value = state.leadBulkTagsDraft,
                onValueChange = onBulkTagsChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("批量追加标签") },
                placeholder = { Text("例如：重点跟进, 直播, 创业") },
                enabled = !state.leadBulkBusy,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = onClearSelection,
                    enabled = !state.leadBulkBusy && state.selectedLeadIds.isNotEmpty(),
                    modifier = Modifier.weight(1f),
                ) {
                    Text("清空选择")
                }
                Button(
                    onClick = onApplyBulk,
                    enabled = !state.leadBulkBusy &&
                        state.selectedLeadIds.isNotEmpty() &&
                        (state.leadBulkStatusDraft.isNotBlank() || state.leadBulkTagsDraft.isNotBlank()),
                    modifier = Modifier.weight(1f),
                ) {
                    Text(if (state.leadBulkBusy) "批量保存中" else "应用批量更新")
                }
            }
        }
    }
}

@Composable
private fun LeadExportCard(
    filteredLeads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
    selectedFilter: String,
    selectedPriority: String,
) {
    val context = LocalContext.current

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "CRM 导出", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "按当前筛选条件导出 CSV，可直接分享给邮箱、企微、表格工具或 CRM 导入流程。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            Text(
                text = "当前导出范围：${filteredLeads.size} 条线索",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
            )
            OutlinedButton(
                onClick = {
                    shareLeadExportCsv(
                        context = context,
                        leads = filteredLeads,
                        selectedFilter = selectedFilter,
                        selectedPriority = selectedPriority,
                    )
                },
                enabled = filteredLeads.isNotEmpty(),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("导出当前筛选结果 CSV")
            }
        }
    }
}

@Composable
private fun LeadCrmSyncCard(
    state: AppUiState,
    filteredLeads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
    onSyncCrm: (List<String>) -> Unit,
) {
    val crmConfig = state.crmConfig
    val syncableLeadIds = filteredLeads.mapNotNull { it.id }

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "CRM 同步", style = MaterialTheme.typography.titleLarge)
            Text(
                text = when {
                    crmConfig?.enabled != true -> "CRM 同步尚未启用，请先到“策略”页填写 Webhook 配置。"
                    syncableLeadIds.isEmpty() -> "当前筛选结果没有可同步线索。"
                    else -> "会把当前筛选结果直接推送到已配置的 CRM Webhook。"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            EvidenceRow(label = "同步目标", value = crmConfig?.targetName ?: "未配置")
            EvidenceRow(label = "上次同步", value = crmConfig?.lastSyncedAt ?: "暂无")
            if (!crmConfig?.lastSyncMessage.isNullOrBlank()) {
                EvidenceRow(
                    label = "最近结果",
                    value = listOfNotNull(crmConfig?.lastSyncStatus, crmConfig?.lastSyncMessage).joinToString(" · "),
                )
            }
            Button(
                onClick = { onSyncCrm(syncableLeadIds) },
                enabled = crmConfig?.enabled == true && !state.crmSyncBusy && syncableLeadIds.isNotEmpty(),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (state.crmSyncBusy) "同步中" else "同步当前筛选结果到 CRM")
            }
        }
    }
}

@Composable
private fun CrmSyncConfigCard(
    state: AppUiState,
    onEnabledChange: (Boolean) -> Unit,
    onTargetNameChange: (String) -> Unit,
    onWebhookUrlChange: (String) -> Unit,
    onAuthTokenChange: (String) -> Unit,
    onApply: () -> Unit,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "CRM 同步配置", style = MaterialTheme.typography.titleLarge)
            if (!state.strategyMessage.isNullOrBlank()) {
                InfoBanner(
                    message = state.strategyMessage.orEmpty(),
                    tint = if (state.strategyMessage.orEmpty().contains("失败")) Danger else SlateBlue,
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "启用 Webhook 同步", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "启用后，可把筛选后的线索批量推送到外部 CRM 或自动化流程。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    )
                }
                Switch(
                    checked = state.crmEnabledDraft,
                    onCheckedChange = onEnabledChange,
                    enabled = !state.crmConfigBusy,
                )
            }
            OutlinedTextField(
                value = state.crmTargetNameDraft,
                onValueChange = onTargetNameChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("目标名称") },
                placeholder = { Text("例如：企业微信线索入口") },
                enabled = !state.crmConfigBusy,
            )
            OutlinedTextField(
                value = state.crmWebhookUrlDraft,
                onValueChange = onWebhookUrlChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Webhook 地址") },
                placeholder = { Text("https://example.com/webhook") },
                enabled = !state.crmConfigBusy,
            )
            OutlinedTextField(
                value = state.crmAuthTokenDraft,
                onValueChange = onAuthTokenChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("鉴权 Token") },
                placeholder = { Text("可选，按 Bearer Token 发送") },
                enabled = !state.crmConfigBusy,
            )
            EvidenceRow(label = "上次同步时间", value = state.crmConfig?.lastSyncedAt ?: "暂无")
            if (!state.crmConfig?.lastSyncMessage.isNullOrBlank()) {
                EvidenceRow(
                    label = "最近同步结果",
                    value = listOfNotNull(
                        state.crmConfig?.lastSyncStatus,
                        state.crmConfig?.lastSyncMessage,
                    ).joinToString(" · "),
                )
            }
            Button(
                onClick = onApply,
                enabled = !state.crmConfigBusy,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (state.crmConfigBusy) "保存中" else "保存 CRM 同步配置")
            }
        }
    }
}

@Composable
private fun LeadTimelineCard(
    state: AppUiState,
    selectedLead: com.codefield.tiktokauto.control.data.LeadEntry?,
    onSummaryChange: (String) -> Unit,
    onDetailsChange: (String) -> Unit,
    onAddTimelineEvent: () -> Unit,
) {
    val timeline = selectedLead?.meta?.timeline.orEmpty().sortedByDescending { it.timestamp.orEmpty() }

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "跟进时间线", style = MaterialTheme.typography.titleLarge)
            if (selectedLead == null) {
                Text(
                    text = "选中一条线索后，这里会展示自动记录的状态变更，以及你手动添加的跟进事件。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                OutlinedTextField(
                    value = state.leadTimelineSummaryDraft,
                    onValueChange = onSummaryChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("跟进摘要") },
                    placeholder = { Text("例如：已加企微，等待对方回复") },
                    enabled = !state.leadTimelineBusy,
                )
                OutlinedTextField(
                    value = state.leadTimelineDetailsDraft,
                    onValueChange = onDetailsChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("跟进详情") },
                    minLines = 2,
                    maxLines = 4,
                    enabled = !state.leadTimelineBusy,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = onAddTimelineEvent,
                        enabled = !state.leadTimelineBusy && state.leadTimelineSummaryDraft.isNotBlank(),
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(if (state.leadTimelineBusy) "记录中" else "记录跟进事件")
                    }
                }
                if (timeline.isEmpty()) {
                    Text(
                        text = "这条线索还没有时间线记录。",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    )
                } else {
                    timeline.forEach { entry ->
                        TimelineEntryCard(entry = entry)
                    }
                }
            }
        }
    }
}

@Composable
private fun LeadAdviceCard(
    state: AppUiState,
    selectedLead: com.codefield.tiktokauto.control.data.LeadEntry?,
    onGenerateLeadAdvice: () -> Unit,
) {
    val advice = selectedLead?.meta?.advice

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "跟进建议与首触话术", style = MaterialTheme.typography.titleLarge)
            if (selectedLead == null) {
                Text(
                    text = "选中一条线索后，这里会生成推荐触达渠道、跟进策略、首触话术和二次跟进话术。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                Button(
                    onClick = onGenerateLeadAdvice,
                    enabled = !state.leadAdviceBusy,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        if (state.leadAdviceBusy) {
                            "生成中"
                        } else if (advice == null) {
                            "生成跟进建议"
                        } else {
                            "重新生成建议"
                        }
                    )
                }
                if (advice == null) {
                    Text(
                        text = "当前还没有生成建议。建议在线索状态和标签初步整理后再生成，会更贴近实际跟进场景。",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                    )
                } else {
                    EvidenceRow(label = "推荐渠道", value = advice.recommendedChannel ?: "待定")
                    EvidenceRow(label = "跟进策略", value = advice.contactStrategy ?: "待定")
                    EvidenceRow(label = "首触话术", value = advice.firstTouchMessage ?: "待定")
                    EvidenceRow(label = "二次跟进", value = advice.followUpMessage ?: "待定")
                    EvidenceRow(label = "推荐下一步", value = advice.nextStep ?: "待定")
                    EvidenceRow(label = "生成依据", value = advice.reasoning ?: "待定")
                    EvidenceRow(
                        label = "生成信息",
                        value = listOfNotNull(
                            advice.source?.let {
                                when (it) {
                                    "vertex_ai" -> "来源：AI"
                                    "qwen_bailian" -> "来源：AI"
                                    "heuristic_fallback" -> "来源：规则兜底"
                                    else -> "来源：$it"
                                }
                            },
                            advice.generatedAt,
                            advice.generatedBy?.let { "由 $it" },
                        ).joinToString(" · ").ifBlank { "暂无" },
                    )
                }
            }
        }
    }
}

@Composable
private fun LeadFollowUpCard(
    state: AppUiState,
    selectedLead: com.codefield.tiktokauto.control.data.LeadEntry?,
    onDueChange: (String) -> Unit,
    onSetCompleted: (Boolean) -> Unit,
    onSave: () -> Unit,
) {
    val meta = selectedLead?.meta
    val followUpState = followUpStateLabel(meta?.followUpState)
    val followUpCompleted = meta?.followUpCompleted == true

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "跟进提醒", style = MaterialTheme.typography.titleLarge)
            if (selectedLead == null) {
                Text(
                    text = "选中一条线索后，这里可以安排下次跟进时间，并把当前线索送入待办队列。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            } else {
                EvidenceRow(label = "当前提醒状态", value = followUpState)
                EvidenceRow(label = "下次跟进时间", value = meta?.followUpDueAt ?: "未设置")
                if (!meta?.followUpCompletedAt.isNullOrBlank()) {
                    EvidenceRow(label = "完成时间", value = meta?.followUpCompletedAt.orEmpty())
                }
                OutlinedTextField(
                    value = state.leadFollowUpDueDraft,
                    onValueChange = onDueChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("下次跟进时间") },
                    placeholder = { Text("例如：2026-04-03 18:30") },
                    supportingText = { Text("格式：YYYY-MM-DD HH:MM。清空后保存即可移除提醒。") },
                    enabled = !state.leadMetaBusy,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = { onSetCompleted(!followUpCompleted) },
                        enabled = !state.leadMetaBusy && !meta?.followUpDueAt.isNullOrBlank(),
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(if (followUpCompleted) "恢复待跟进" else "标记本轮完成")
                    }
                    Button(
                        onClick = onSave,
                        enabled = !state.leadMetaBusy,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(if (state.leadMetaBusy) "保存中" else "保存提醒")
                    }
                }
            }
        }
    }
}

@Composable
private fun LeadTodoQueueCard(
    leads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
    selectedLeadId: String?,
    onSelectLead: (String) -> Unit,
) {
    val overdueCount = leads.count { it.meta?.followUpState == "overdue" }

    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = "跟进待办队列", style = MaterialTheme.typography.titleLarge)
            Text(
                text = if (leads.isEmpty()) {
                    "当前没有待跟进或已逾期的线索。"
                } else {
                    "当前共有 ${leads.size} 条待办，其中已逾期 $overdueCount 条。"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
            if (leads.isEmpty()) {
                Text(
                    text = "在线索工作台里设置下次跟进时间后，这里会自动出现待办队列。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                )
            } else {
                leads.take(8).forEach { lead ->
                    val leadId = lead.id ?: return@forEach
                    val nickname = lead.data.nickname ?: lead.data.douyinId ?: "未知用户"
                    val followUpState = followUpStateLabel(lead.meta?.followUpState)
                    val selected = leadId == selectedLeadId
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(if (selected) SlateBlue.copy(alpha = 0.10f) else Color(0xFFF7F9FC))
                            .clickable { onSelectLead(leadId) }
                            .padding(14.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = nickname,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                LeadMetaChip(
                                    label = followUpState,
                                    highlighted = lead.meta?.followUpState == "overdue",
                                )
                            }
                            Text(
                                text = lead.meta?.followUpDueAt ?: "未设置跟进时间",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (lead.meta?.followUpState == "overdue") Danger else SlateBlue,
                            )
                            Text(
                                text = lead.data.contactInfo ?: lead.data.bio ?: "暂无联系方式和简介",
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TimelineEntryCard(
    entry: com.codefield.tiktokauto.control.data.LeadTimelineEntry,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFFF7F9FC))
            .padding(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "${entry.timestamp ?: "--"} · ${entry.summary ?: "跟进事件"}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
            )
            if (!entry.details.isNullOrBlank()) {
                Text(
                    text = entry.details.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
                )
            }
            val footnote = listOfNotNull(
                entry.actor?.takeIf { it.isNotBlank() },
                entry.eventType?.takeIf { it.isNotBlank() },
            ).joinToString(" · ")
            if (footnote.isNotBlank()) {
                Text(
                    text = footnote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                )
            }
        }
    }
}

@Composable
private fun EvidenceRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.78f),
        )
    }
}

@Composable
private fun LeadMetaChip(
    label: String,
    highlighted: Boolean,
    onClick: (() -> Unit)? = null,
) {
    AssistChip(
        onClick = { onClick?.invoke() },
        label = { Text(label) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (highlighted) SlateBlue.copy(alpha = 0.12f) else Color(0xFFF6F8FB),
            labelColor = if (highlighted) SlateBlue else MaterialTheme.colorScheme.onSurface,
        ),
    )
}

@Composable
private fun StrategyProfileRow(profile: ProfileOption, active: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(if (active) SlateBlue.copy(alpha = 0.10f) else Color(0xFFF7F9FC))
            .padding(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = profile.title ?: profile.id,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (active) SlateBlue else MaterialTheme.colorScheme.onSurface,
            )
            if (!profile.description.isNullOrBlank()) {
                Text(
                    text = profile.description.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
                )
            }
            if (profile.capabilities.isNotEmpty()) {
                Text(
                    text = "能力：${profile.capabilities.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
            if (profile.allowedActions.isNotEmpty()) {
                Text(
                    text = "动作：${profile.allowedActions.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f),
                )
            }
        }
    }
}

@Composable
private fun StrategyCapabilityRow(
    title: String,
    description: String,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFFF7F9FC))
            .padding(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
        }
    }
}

private fun shareLeadExportCsv(
    context: android.content.Context,
    leads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
    selectedFilter: String,
    selectedPriority: String,
) {
    val csv = buildLeadExportCsv(leads)
    val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
    val filename = buildString {
        append("lead_export")
        if (selectedFilter != "all") {
            append("_")
            append(selectedFilter)
        }
        if (selectedPriority != "all") {
            append("_")
            append(selectedPriority)
        }
        append(".csv")
    }
    val exportFile = File(exportDir, filename)
    exportFile.writeText(csv, Charsets.UTF_8)
    val uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        exportFile,
    )
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/csv"
        putExtra(Intent.EXTRA_SUBJECT, "获客线索导出")
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, "导出线索 CSV"))
}

private fun buildLeadExportCsv(
    leads: List<com.codefield.tiktokauto.control.data.LeadEntry>,
): String {
    val header = listOf(
        "lead_id",
        "captured_at",
        "nickname",
        "platform_id",
        "screen_type",
        "contact_info",
        "bio",
        "status",
        "priority",
        "score",
        "tags",
        "starred",
        "notes",
        "follow_up_due_at",
        "follow_up_state",
        "follow_up_completed_at",
        "recommended_channel",
        "first_touch_message",
        "follow_up_message",
        "next_step",
        "reasoning",
    )
    val rows = leads.map { lead ->
        listOf(
            lead.id.orEmpty(),
            lead.timestamp,
            lead.data.nickname.orEmpty(),
            lead.data.douyinId.orEmpty(),
            lead.data.screenType.orEmpty(),
            lead.data.contactInfo.orEmpty(),
            lead.data.bio.orEmpty(),
            lead.meta?.status.orEmpty(),
            lead.insight?.priorityLabel.orEmpty(),
            (lead.insight?.score ?: 0).toString(),
            lead.meta?.tags?.joinToString(" | ").orEmpty(),
            (lead.meta?.starred == true).toString(),
            lead.meta?.notes.orEmpty(),
            lead.meta?.followUpDueAt.orEmpty(),
            followUpStateLabel(lead.meta?.followUpState),
            lead.meta?.followUpCompletedAt.orEmpty(),
            lead.meta?.advice?.recommendedChannel.orEmpty(),
            lead.meta?.advice?.firstTouchMessage.orEmpty(),
            lead.meta?.advice?.followUpMessage.orEmpty(),
            lead.meta?.advice?.nextStep.orEmpty(),
            lead.data.reasoning.orEmpty(),
        )
    }
    return buildString {
        appendLine(header.joinToString(",") { csvEscape(it) })
        rows.forEach { row ->
            appendLine(row.joinToString(",") { csvEscape(it) })
        }
    }
}

private fun csvEscape(value: String): String {
    val escaped = value.replace("\"", "\"\"")
    return "\"$escaped\""
}

private fun followUpStateLabel(state: String?): String = when (state) {
    "pending" -> "待跟进"
    "overdue" -> "已逾期"
    "done" -> "已完成"
    else -> "未设置"
}

private fun formatPercent(value: Double): String = "${value.toFloat()}%"

@Composable
private fun AnalyticsWindowChips(
    selectedDays: Int,
    onWindowChange: (Int) -> Unit,
) {
    val options = listOf(
        0 to "全部",
        1 to "今日",
        7 to "近7天",
        30 to "近30天",
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(options, key = { it.first }) { option ->
            LeadMetaChip(
                label = option.second,
                highlighted = selectedDays == option.first,
                onClick = { onWindowChange(option.first) },
            )
        }
    }
}

@Composable
private fun SectionIntroCard(
    title: String,
    description: String,
) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(text = title, style = MaterialTheme.typography.titleLarge)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f),
            )
        }
    }
}

private val AppSection.title: String
    get() = when (this) {
        AppSection.Home -> "首页"
        AppSection.Tasks -> "任务"
        AppSection.Leads -> "线索"
        AppSection.Strategy -> "策略"
        AppSection.Devices -> "设备"
    }

private val AppSection.icon: androidx.compose.ui.graphics.vector.ImageVector
    get() = when (this) {
        AppSection.Home -> Icons.Outlined.TaskAlt
        AppSection.Tasks -> Icons.Outlined.Router
        AppSection.Leads -> Icons.Outlined.Security
        AppSection.Strategy -> Icons.Outlined.Bolt
        AppSection.Devices -> Icons.Outlined.Smartphone
    }
