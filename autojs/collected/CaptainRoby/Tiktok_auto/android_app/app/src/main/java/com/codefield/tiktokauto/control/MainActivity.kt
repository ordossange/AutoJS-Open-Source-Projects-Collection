package com.codefield.tiktokauto.control

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ExitToApp
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.codefield.tiktokauto.control.data.AuthUser
import com.codefield.tiktokauto.control.state.AppSection
import com.codefield.tiktokauto.control.state.AppUiState
import com.codefield.tiktokauto.control.ui.theme.Danger
import com.codefield.tiktokauto.control.ui.theme.Mist
import com.codefield.tiktokauto.control.ui.theme.SlateBlue
import com.codefield.tiktokauto.control.ui.theme.Success
import com.codefield.tiktokauto.control.ui.theme.TiktokAutoTheme
import com.codefield.tiktokauto.control.ui.theme.Warning
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<AppViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TiktokAutoTheme {
                val uiState by viewModel.uiState.collectAsState()
                AppScreen(
                    state = uiState,
                    onUsernameChange = viewModel::updateUsername,
                    onPasswordChange = viewModel::updatePassword,
                    onLogin = viewModel::login,
                    onSelectSection = viewModel::selectSection,
                    onRefresh = { viewModel.refreshDashboard(showBusy = true) },
                    onAutoRefresh = { viewModel.refreshDashboard(showBusy = false) },
                    onStart = viewModel::startTask,
                    onStop = viewModel::stopTask,
                    onTaskProfileDraftChange = viewModel::updateTaskProfileDraft,
                    onTaskTitleDraftChange = viewModel::updateTaskTitleDraft,
                    onTaskGoalDraftChange = viewModel::updateTaskGoalDraft,
                    onTaskTargetPackageDraftChange = viewModel::updateTaskTargetPackageDraft,
                    onTaskNotesDraftChange = viewModel::updateTaskNotesDraft,
                    onCrmEnabledDraftChange = viewModel::updateCrmEnabledDraft,
                    onCrmTargetNameDraftChange = viewModel::updateCrmTargetNameDraft,
                    onCrmWebhookUrlDraftChange = viewModel::updateCrmWebhookUrlDraft,
                    onCrmAuthTokenDraftChange = viewModel::updateCrmAuthTokenDraft,
                    onAnalyticsWindowChange = viewModel::updateAnalyticsWindowDays,
                    onApplyCrmConfig = viewModel::applyCrmConfiguration,
                    onTaskReset = viewModel::resetTaskDrafts,
                    onApplyTaskConfig = viewModel::applyTaskConfiguration,
                    onSelectLead = viewModel::selectLead,
                    onToggleLeadBatchSelection = viewModel::toggleLeadBatchSelection,
                    onClearLeadBatchSelection = viewModel::clearLeadBatchSelection,
                    onLeadFilterChange = viewModel::updateLeadFilterStatus,
                    onLeadPriorityFilterChange = viewModel::updateLeadFilterPriority,
                    onLeadStatusDraftChange = viewModel::updateLeadStatusDraft,
                    onLeadTagsDraftChange = viewModel::updateLeadTagsDraft,
                    onLeadNotesDraftChange = viewModel::updateLeadNotesDraft,
                    onLeadFollowUpDueDraftChange = viewModel::updateLeadFollowUpDueDraft,
                    onLeadStarToggle = viewModel::toggleLeadStarredDraft,
                    onLeadBulkStatusDraftChange = viewModel::updateLeadBulkStatusDraft,
                    onLeadBulkTagsDraftChange = viewModel::updateLeadBulkTagsDraft,
                    onApplyLeadBulkUpdate = viewModel::applyBulkLeadMeta,
                    onLeadTimelineSummaryDraftChange = viewModel::updateLeadTimelineSummaryDraft,
                    onLeadTimelineDetailsDraftChange = viewModel::updateLeadTimelineDetailsDraft,
                    onAddLeadTimelineEvent = viewModel::addLeadTimelineEvent,
                    onGenerateLeadAdvice = viewModel::generateLeadAdvice,
                    onSetLeadFollowUpCompleted = viewModel::setLeadFollowUpCompleted,
                    onSyncLeadsToCrm = viewModel::syncLeadsToCrm,
                    onLeadReset = viewModel::resetLeadDrafts,
                    onSaveLeadMeta = viewModel::saveLeadMeta,
                    onStartExecutor = viewModel::startExecutorService,
                    onSetAutomationEnabled = viewModel::setAutomationEnabled,
                    onSetClickAutomationEnabled = viewModel::setClickAutomationEnabled,
                    onStartScreenCapture = viewModel::startScreenCapture,
                    onStopExecutor = viewModel::stopExecutorService,
                    onLogout = viewModel::logout,
                )
            }
        }
    }
}

@Composable
private fun AppScreen(
    state: AppUiState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
    onSelectSection: (AppSection) -> Unit,
    onRefresh: () -> Unit,
    onAutoRefresh: () -> Unit,
    onStart: () -> Unit,
    onStop: () -> Unit,
    onTaskProfileDraftChange: (String) -> Unit,
    onTaskTitleDraftChange: (String) -> Unit,
    onTaskGoalDraftChange: (String) -> Unit,
    onTaskTargetPackageDraftChange: (String) -> Unit,
    onTaskNotesDraftChange: (String) -> Unit,
    onCrmEnabledDraftChange: (Boolean) -> Unit,
    onCrmTargetNameDraftChange: (String) -> Unit,
    onCrmWebhookUrlDraftChange: (String) -> Unit,
    onCrmAuthTokenDraftChange: (String) -> Unit,
    onAnalyticsWindowChange: (Int) -> Unit,
    onApplyCrmConfig: () -> Unit,
    onTaskReset: () -> Unit,
    onApplyTaskConfig: () -> Unit,
    onSelectLead: (String) -> Unit,
    onToggleLeadBatchSelection: (String) -> Unit,
    onClearLeadBatchSelection: () -> Unit,
    onLeadFilterChange: (String) -> Unit,
    onLeadPriorityFilterChange: (String) -> Unit,
    onLeadStatusDraftChange: (String) -> Unit,
    onLeadTagsDraftChange: (String) -> Unit,
    onLeadNotesDraftChange: (String) -> Unit,
    onLeadFollowUpDueDraftChange: (String) -> Unit,
    onLeadStarToggle: () -> Unit,
    onLeadBulkStatusDraftChange: (String) -> Unit,
    onLeadBulkTagsDraftChange: (String) -> Unit,
    onApplyLeadBulkUpdate: () -> Unit,
    onLeadTimelineSummaryDraftChange: (String) -> Unit,
    onLeadTimelineDetailsDraftChange: (String) -> Unit,
    onAddLeadTimelineEvent: () -> Unit,
    onGenerateLeadAdvice: () -> Unit,
    onSetLeadFollowUpCompleted: (Boolean) -> Unit,
    onSyncLeadsToCrm: (List<String>) -> Unit,
    onLeadReset: () -> Unit,
    onSaveLeadMeta: () -> Unit,
    onStartExecutor: () -> Unit,
    onSetAutomationEnabled: (Boolean) -> Unit,
    onSetClickAutomationEnabled: (Boolean) -> Unit,
    onStartScreenCapture: (Int, Intent) -> Unit,
    onStopExecutor: () -> Unit,
    onLogout: () -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize(), color = Mist) {
        when {
            !state.initialized -> LoadingScreen()
            state.token == null || state.user == null -> LoginScreen(
                state = state,
                onUsernameChange = onUsernameChange,
                onPasswordChange = onPasswordChange,
                onLogin = onLogin,
            )
            state.user.status != "approved" -> PendingScreen(user = state.user, onLogout = onLogout)
            else -> DashboardScreen(
                state = state,
                onSelectSection = onSelectSection,
                onRefresh = onRefresh,
                onAutoRefresh = onAutoRefresh,
                onStart = onStart,
                onStop = onStop,
                onTaskProfileDraftChange = onTaskProfileDraftChange,
                onTaskTitleDraftChange = onTaskTitleDraftChange,
                onTaskGoalDraftChange = onTaskGoalDraftChange,
                onTaskTargetPackageDraftChange = onTaskTargetPackageDraftChange,
                onTaskNotesDraftChange = onTaskNotesDraftChange,
                onCrmEnabledDraftChange = onCrmEnabledDraftChange,
                onCrmTargetNameDraftChange = onCrmTargetNameDraftChange,
                onCrmWebhookUrlDraftChange = onCrmWebhookUrlDraftChange,
                onCrmAuthTokenDraftChange = onCrmAuthTokenDraftChange,
                onAnalyticsWindowChange = onAnalyticsWindowChange,
                onApplyCrmConfig = onApplyCrmConfig,
                onTaskReset = onTaskReset,
                onApplyTaskConfig = onApplyTaskConfig,
                onSelectLead = onSelectLead,
                onToggleLeadBatchSelection = onToggleLeadBatchSelection,
                onClearLeadBatchSelection = onClearLeadBatchSelection,
                onLeadFilterChange = onLeadFilterChange,
                onLeadPriorityFilterChange = onLeadPriorityFilterChange,
                onLeadStatusDraftChange = onLeadStatusDraftChange,
                onLeadTagsDraftChange = onLeadTagsDraftChange,
                onLeadNotesDraftChange = onLeadNotesDraftChange,
                onLeadFollowUpDueDraftChange = onLeadFollowUpDueDraftChange,
                onLeadStarToggle = onLeadStarToggle,
                onLeadBulkStatusDraftChange = onLeadBulkStatusDraftChange,
                onLeadBulkTagsDraftChange = onLeadBulkTagsDraftChange,
                onApplyLeadBulkUpdate = onApplyLeadBulkUpdate,
                onLeadTimelineSummaryDraftChange = onLeadTimelineSummaryDraftChange,
                onLeadTimelineDetailsDraftChange = onLeadTimelineDetailsDraftChange,
                onAddLeadTimelineEvent = onAddLeadTimelineEvent,
                onGenerateLeadAdvice = onGenerateLeadAdvice,
                onSetLeadFollowUpCompleted = onSetLeadFollowUpCompleted,
                onSyncLeadsToCrm = onSyncLeadsToCrm,
                onLeadReset = onLeadReset,
                onSaveLeadMeta = onSaveLeadMeta,
                onStartExecutor = onStartExecutor,
                onSetAutomationEnabled = onSetAutomationEnabled,
                onSetClickAutomationEnabled = onSetClickAutomationEnabled,
                onStartScreenCapture = onStartScreenCapture,
                onStopExecutor = onStopExecutor,
                onLogout = onLogout,
            )
        }
    }
}

@Composable
private fun LoadingScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "正在初始化 AI 获客工作台")
        }
    }
}

@Composable
private fun LoginScreen(
    state: AppUiState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFFF6FBFF), Color(0xFFEFF4FF))))
                    .padding(22.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AssistChip(
                        onClick = {},
                        label = { Text("商用获客") },
                        leadingIcon = {
                            Icon(Icons.Outlined.Router, contentDescription = null, modifier = Modifier.size(18.dp))
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color.White.copy(alpha = 0.7f),
                            labelColor = SlateBlue,
                        ),
                    )
                    Text(text = "AI 获客工作台", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        text = "聚焦多平台获客任务、线索沉淀、执行器联动和商业化工作流。",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(text = "登录", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(
                        value = state.username,
                        onValueChange = onUsernameChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("用户名") },
                        singleLine = true,
                    )
                    OutlinedTextField(
                        value = state.password,
                        onValueChange = onPasswordChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("密码") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                    )
                    if (!state.authMessage.isNullOrBlank()) {
                        InfoBanner(message = state.authMessage, tint = Danger)
                    }
                    Button(
                        onClick = onLogin,
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !state.loginBusy && state.baseUrl.isNotBlank() && state.username.isNotBlank(),
                    ) {
                        if (state.loginBusy) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = Color.White,
                            )
                        } else {
                            Text("进入获客工作台")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PendingScreen(user: AuthUser, onLogout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(text = "账号待审核", style = MaterialTheme.typography.titleLarge)
                Text(text = "当前用户：${user.displayName} / ${user.username}")
                Text(
                    text = "这个版本只允许已审核账号进入控制台。",
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                )
                OutlinedButton(onClick = onLogout) {
                    Text("退出登录")
                }
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun DashboardScreen(
    state: AppUiState,
    onSelectSection: (AppSection) -> Unit,
    onRefresh: () -> Unit,
    onAutoRefresh: () -> Unit,
    onStart: () -> Unit,
    onStop: () -> Unit,
    onTaskProfileDraftChange: (String) -> Unit,
    onTaskTitleDraftChange: (String) -> Unit,
    onTaskGoalDraftChange: (String) -> Unit,
    onTaskTargetPackageDraftChange: (String) -> Unit,
    onTaskNotesDraftChange: (String) -> Unit,
    onCrmEnabledDraftChange: (Boolean) -> Unit,
    onCrmTargetNameDraftChange: (String) -> Unit,
    onCrmWebhookUrlDraftChange: (String) -> Unit,
    onCrmAuthTokenDraftChange: (String) -> Unit,
    onAnalyticsWindowChange: (Int) -> Unit,
    onApplyCrmConfig: () -> Unit,
    onTaskReset: () -> Unit,
    onApplyTaskConfig: () -> Unit,
    onSelectLead: (String) -> Unit,
    onToggleLeadBatchSelection: (String) -> Unit,
    onClearLeadBatchSelection: () -> Unit,
    onLeadFilterChange: (String) -> Unit,
    onLeadPriorityFilterChange: (String) -> Unit,
    onLeadStatusDraftChange: (String) -> Unit,
    onLeadTagsDraftChange: (String) -> Unit,
    onLeadNotesDraftChange: (String) -> Unit,
    onLeadFollowUpDueDraftChange: (String) -> Unit,
    onLeadStarToggle: () -> Unit,
    onLeadBulkStatusDraftChange: (String) -> Unit,
    onLeadBulkTagsDraftChange: (String) -> Unit,
    onApplyLeadBulkUpdate: () -> Unit,
    onLeadTimelineSummaryDraftChange: (String) -> Unit,
    onLeadTimelineDetailsDraftChange: (String) -> Unit,
    onAddLeadTimelineEvent: () -> Unit,
    onGenerateLeadAdvice: () -> Unit,
    onSetLeadFollowUpCompleted: (Boolean) -> Unit,
    onSyncLeadsToCrm: (List<String>) -> Unit,
    onLeadReset: () -> Unit,
    onSaveLeadMeta: () -> Unit,
    onStartExecutor: () -> Unit,
    onSetAutomationEnabled: (Boolean) -> Unit,
    onSetClickAutomationEnabled: (Boolean) -> Unit,
    onStartScreenCapture: (Int, Intent) -> Unit,
    onStopExecutor: () -> Unit,
    onLogout: () -> Unit,
) {
    val screenshotTick = remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(state.token) {
        while (true) {
            onAutoRefresh()
            screenshotTick.longValue = System.currentTimeMillis()
            delay(5000)
        }
    }

    Scaffold(
        containerColor = Mist,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "AI 获客工作台",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "${state.user?.displayName ?: ""} · ${state.baseUrl}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onRefresh, enabled = !state.refreshing) {
                        Icon(Icons.Outlined.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("刷新")
                    }
                    TextButton(onClick = onLogout) {
                        Icon(Icons.Outlined.ExitToApp, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("退出")
                    }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppSectionSwitcher(
                        selected = state.selectedSection,
                        onSelect = onSelectSection,
                    )

                    val screenshotUrl = buildScreenshotUrl(
                        baseUrl = state.baseUrl,
                        token = state.token.orEmpty(),
                        tick = screenshotTick.longValue,
                    )
                    when (state.selectedSection) {
                        AppSection.Home -> {
                            HomeOverviewScreen(
                                state = state,
                                screenshotUrl = screenshotUrl,
                                onOpenTasks = { onSelectSection(AppSection.Tasks) },
                            )
                        }
                        AppSection.Tasks -> {
                            TaskWorkspaceScreen(
                                state = state,
                                onProfileChange = onTaskProfileDraftChange,
                                onTitleChange = onTaskTitleDraftChange,
                                onGoalChange = onTaskGoalDraftChange,
                                onTargetPackageChange = onTaskTargetPackageDraftChange,
                                onNotesChange = onTaskNotesDraftChange,
                                onReset = onTaskReset,
                                onApply = onApplyTaskConfig,
                                onStart = onStart,
                                onStop = onStop,
                            )
                        }
                        AppSection.Leads -> {
                            LeadsWorkspaceScreen(
                                state = state,
                                onSelectLead = onSelectLead,
                                onToggleLeadBatchSelection = onToggleLeadBatchSelection,
                                onClearLeadBatchSelection = onClearLeadBatchSelection,
                                onFilterChange = onLeadFilterChange,
                                onPriorityFilterChange = onLeadPriorityFilterChange,
                                onStatusChange = onLeadStatusDraftChange,
                                onTagsChange = onLeadTagsDraftChange,
                                onNotesChange = onLeadNotesDraftChange,
                                onFollowUpDueChange = onLeadFollowUpDueDraftChange,
                                onToggleStarred = onLeadStarToggle,
                                onBulkStatusChange = onLeadBulkStatusDraftChange,
                                onBulkTagsChange = onLeadBulkTagsDraftChange,
                                onApplyBulk = onApplyLeadBulkUpdate,
                                onTimelineSummaryChange = onLeadTimelineSummaryDraftChange,
                                onTimelineDetailsChange = onLeadTimelineDetailsDraftChange,
                                onAddTimelineEvent = onAddLeadTimelineEvent,
                                onGenerateLeadAdvice = onGenerateLeadAdvice,
                                onSetLeadFollowUpCompleted = onSetLeadFollowUpCompleted,
                                onSyncCrm = onSyncLeadsToCrm,
                                onReset = onLeadReset,
                                onSave = onSaveLeadMeta,
                            )
                        }
                        AppSection.Strategy -> {
                            StrategyWorkspaceScreen(
                                state = state,
                                onCrmEnabledChange = onCrmEnabledDraftChange,
                                onCrmTargetNameChange = onCrmTargetNameDraftChange,
                                onCrmWebhookUrlChange = onCrmWebhookUrlDraftChange,
                                onCrmAuthTokenChange = onCrmAuthTokenDraftChange,
                                onAnalyticsWindowChange = onAnalyticsWindowChange,
                                onApplyCrmConfig = onApplyCrmConfig,
                            )
                        }
                        AppSection.Devices -> {
                            ExecutorShellScreen(
                                state = state,
                                onStartExecutor = onStartExecutor,
                                onSetAutomationEnabled = onSetAutomationEnabled,
                                onSetClickAutomationEnabled = onSetClickAutomationEnabled,
                                onStartScreenCapture = onStartScreenCapture,
                                onStopExecutor = onStopExecutor,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun buildScreenshotUrl(baseUrl: String, token: String, tick: Long): String {
    val normalized = baseUrl.trim().removeSuffix("/")
    return "$normalized/screenshot?token=${Uri.encode(token)}&t=$tick"
}
