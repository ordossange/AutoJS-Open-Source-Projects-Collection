package com.codefield.tiktokauto.control

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.codefield.tiktokauto.control.state.AppSection
import com.codefield.tiktokauto.control.state.AppUiState
import com.codefield.tiktokauto.control.data.BackendRepository
import com.codefield.tiktokauto.control.data.CrmSyncConfig
import com.codefield.tiktokauto.control.data.CrmSyncConfigRequest
import com.codefield.tiktokauto.control.data.CrmSyncRequest
import com.codefield.tiktokauto.control.data.LeadBulkMetaUpdateRequest
import com.codefield.tiktokauto.control.data.LeadEntry
import com.codefield.tiktokauto.control.data.LeadMetaUpdateRequest
import com.codefield.tiktokauto.control.data.LeadTimelineCreateRequest
import com.codefield.tiktokauto.control.data.SessionStore
import com.codefield.tiktokauto.control.data.StatusResponse
import com.codefield.tiktokauto.control.data.TaskConfigureRequest
import com.codefield.tiktokauto.control.data.TaskConfigureResponse
import com.codefield.tiktokauto.control.execution.AgentExecutionService
import com.codefield.tiktokauto.control.execution.ExecutorAuditLogStore
import com.codefield.tiktokauto.control.execution.ExecutorRuntimeStore
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BackendRepository()
    private val sessionStore = SessionStore(application.applicationContext)
    private val appContext = application.applicationContext

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    init {
        ExecutorAuditLogStore.initialize(appContext)
        ExecutorRuntimeStore.replaceAuditEvents(ExecutorAuditLogStore.restoreRecent())
        viewModelScope.launch {
            ExecutorRuntimeStore.state.collect { runtime ->
                _uiState.update { it.copy(executorRuntime = runtime) }
            }
        }
        viewModelScope.launch {
            val snapshot = sessionStore.read()
            _uiState.update {
                it.copy(
                    initialized = true,
                    baseUrl = snapshot.baseUrl,
                    token = snapshot.token,
                )
            }
            if (!snapshot.token.isNullOrBlank()) {
                restoreSession(snapshot.baseUrl, snapshot.token)
            }
        }
    }

    fun updateBaseUrl(value: String) {
        _uiState.update { it.copy(baseUrl = value, authMessage = null) }
    }

    fun updateUsername(value: String) {
        _uiState.update { it.copy(username = value, authMessage = null) }
    }

    fun updatePassword(value: String) {
        _uiState.update { it.copy(password = value, authMessage = null) }
    }

    fun selectSection(section: AppSection) {
        _uiState.update { it.copy(selectedSection = section) }
    }

    fun updateTaskProfileDraft(value: String) {
        _uiState.update { current ->
            if (current.taskProfileDraft == value) {
                current.copy(dashboardMessage = null)
            } else {
                applyProfileDefaults(current, value)
            }
        }
    }

    fun updateTaskTitleDraft(value: String) {
        _uiState.update {
            it.copy(taskTitleDraft = value, taskEditorDirty = true, dashboardMessage = null)
        }
    }

    fun updateTaskGoalDraft(value: String) {
        _uiState.update {
            it.copy(taskGoalDraft = value, taskEditorDirty = true, dashboardMessage = null)
        }
    }

    fun updateTaskTargetPackageDraft(value: String) {
        _uiState.update {
            it.copy(taskTargetPackageDraft = value, taskEditorDirty = true, dashboardMessage = null)
        }
    }

    fun updateTaskNotesDraft(value: String) {
        _uiState.update {
            it.copy(taskNotesDraft = value, taskEditorDirty = true, dashboardMessage = null)
        }
    }

    fun updateCrmEnabledDraft(value: Boolean) {
        _uiState.update {
            it.copy(crmEnabledDraft = value, crmConfigDirty = true, strategyMessage = null)
        }
    }

    fun updateCrmTargetNameDraft(value: String) {
        _uiState.update {
            it.copy(crmTargetNameDraft = value, crmConfigDirty = true, strategyMessage = null)
        }
    }

    fun updateCrmWebhookUrlDraft(value: String) {
        _uiState.update {
            it.copy(crmWebhookUrlDraft = value, crmConfigDirty = true, strategyMessage = null)
        }
    }

    fun updateCrmAuthTokenDraft(value: String) {
        _uiState.update {
            it.copy(crmAuthTokenDraft = value, crmConfigDirty = true, strategyMessage = null)
        }
    }

    fun updateAnalyticsWindowDays(value: Int) {
        _uiState.update { it.copy(analyticsWindowDays = value) }
        refreshGrowthAnalytics()
    }

    fun selectLead(leadId: String) {
        _uiState.update { current ->
            val lead = current.leads.firstOrNull { it.id == leadId }
            syncLeadDrafts(
                current.copy(
                    selectedLeadId = leadId,
                    leadEditorDirty = false,
                    leadTimelineSummaryDraft = "",
                    leadTimelineDetailsDraft = "",
                    leadMessage = null,
                ),
                lead = lead,
                force = true,
            )
        }
    }

    fun toggleLeadBatchSelection(leadId: String) {
        _uiState.update { current ->
            val next = current.selectedLeadIds.toMutableSet()
            if (!next.add(leadId)) {
                next.remove(leadId)
            }
            current.copy(
                selectedLeadIds = next,
                leadMessage = null,
            )
        }
    }

    fun clearLeadBatchSelection() {
        _uiState.update {
            it.copy(
                selectedLeadIds = emptySet(),
                leadBulkStatusDraft = "",
                leadBulkTagsDraft = "",
                leadMessage = null,
            )
        }
    }

    fun updateLeadFilterStatus(value: String) {
        _uiState.update { current ->
            current.copy(leadFilterStatus = value)
        }
    }

    fun updateLeadFilterPriority(value: String) {
        _uiState.update { current ->
            current.copy(leadFilterPriority = value)
        }
    }

    fun updateLeadStatusDraft(value: String) {
        _uiState.update {
            it.copy(leadStatusDraft = value, leadEditorDirty = true, leadMessage = null)
        }
    }

    fun updateLeadTagsDraft(value: String) {
        _uiState.update {
            it.copy(leadTagsDraft = value, leadEditorDirty = true, leadMessage = null)
        }
    }

    fun updateLeadNotesDraft(value: String) {
        _uiState.update {
            it.copy(leadNotesDraft = value, leadEditorDirty = true, leadMessage = null)
        }
    }

    fun updateLeadFollowUpDueDraft(value: String) {
        _uiState.update {
            it.copy(leadFollowUpDueDraft = value, leadEditorDirty = true, leadMessage = null)
        }
    }

    fun updateLeadBulkStatusDraft(value: String) {
        _uiState.update {
            it.copy(leadBulkStatusDraft = value, leadMessage = null)
        }
    }

    fun updateLeadBulkTagsDraft(value: String) {
        _uiState.update {
            it.copy(leadBulkTagsDraft = value, leadMessage = null)
        }
    }

    fun updateLeadTimelineSummaryDraft(value: String) {
        _uiState.update {
            it.copy(leadTimelineSummaryDraft = value, leadMessage = null)
        }
    }

    fun updateLeadTimelineDetailsDraft(value: String) {
        _uiState.update {
            it.copy(leadTimelineDetailsDraft = value, leadMessage = null)
        }
    }

    fun toggleLeadStarredDraft() {
        _uiState.update {
            it.copy(leadStarredDraft = !it.leadStarredDraft, leadEditorDirty = true, leadMessage = null)
        }
    }

    fun setLeadFollowUpCompleted(completed: Boolean) {
        val state = _uiState.value
        val token = state.token ?: return
        val leadId = state.selectedLeadId ?: return
        if (state.leadMetaBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(leadMetaBusy = true, leadMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.updateLeadMeta(
                    baseUrl = state.baseUrl,
                    token = token,
                    leadId = leadId,
                    request = LeadMetaUpdateRequest(
                        followUpCompleted = completed,
                    ),
                )
                _uiState.update {
                    it.copy(
                        leadMetaBusy = false,
                        leadMessage = response.message,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        leadMetaBusy = false,
                        leadMessage = repository.readableError(error, "更新跟进提醒失败。"),
                    )
                }
            }
        }
    }

    fun resetLeadDrafts() {
        _uiState.update { current ->
            val lead = current.leads.firstOrNull { it.id == current.selectedLeadId }
            syncLeadDrafts(current.copy(leadMessage = null), lead = lead, force = true)
        }
    }

    fun resetTaskDrafts() {
        _uiState.update { current ->
            syncTaskDraftsFromStatus(current, current.status, force = true)
        }
    }

    fun startExecutorService() {
        AgentExecutionService.start(appContext)
    }

    fun setAutomationEnabled(enabled: Boolean) {
        ExecutorRuntimeStore.setAutomationEnabled(enabled)
    }

    fun setClickAutomationEnabled(enabled: Boolean) {
        ExecutorRuntimeStore.setClickAutomationEnabled(enabled)
    }

    fun startScreenCapture(resultCode: Int, projectionData: Intent) {
        AgentExecutionService.startCapture(
            context = appContext,
            resultCode = resultCode,
            projectionData = projectionData,
            baseUrl = _uiState.value.baseUrl,
        )
    }

    fun stopExecutorService() {
        AgentExecutionService.stop(appContext)
    }

    fun login() {
        val state = _uiState.value
        if (state.loginBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(loginBusy = true, authMessage = null, dashboardMessage = null) }
            try {
                val response = repository.login(
                    baseUrl = state.baseUrl,
                    username = state.username.trim(),
                    password = state.password,
                )
                sessionStore.saveSession(state.baseUrl, response.accessToken)
                _uiState.update {
                    it.copy(
                        loginBusy = false,
                        token = response.accessToken,
                        user = response.user,
                        password = "",
                    )
                }
                refreshDashboard(showBusy = true)
            } catch (error: Throwable) {
                    _uiState.update {
                        it.copy(
                            loginBusy = false,
                            authMessage = repository.readableError(error, "登录失败，请检查账号信息或后端连接。"),
                        )
                    }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionStore.clearSession()
            ExecutorRuntimeStore.setCurrentSession(null)
            _uiState.update {
                it.copy(
                    token = null,
                    user = null,
                    status = null,
                    profiles = emptyList(),
                    taskEditorDirty = false,
                    taskProfileDraft = "",
                    taskTitleDraft = "",
                    taskGoalDraft = "",
                    taskTargetPackageDraft = "",
                    taskNotesDraft = "",
                    analyticsWindowDays = 0,
                    analyticsBusy = false,
                    growthAnalytics = null,
                    crmConfig = null,
                    crmEnabledDraft = false,
                    crmTargetNameDraft = "",
                    crmWebhookUrlDraft = "",
                    crmAuthTokenDraft = "",
                    crmConfigBusy = false,
                    crmSyncBusy = false,
                    crmConfigDirty = false,
                    leads = emptyList(),
                    selectedLeadId = null,
                    selectedLeadIds = emptySet(),
                    leadFilterStatus = "all",
                    leadFilterPriority = "all",
                    leadStatusDraft = "",
                    leadTagsDraft = "",
                    leadNotesDraft = "",
                    leadStarredDraft = false,
                    leadMetaBusy = false,
                    leadBulkStatusDraft = "",
                    leadBulkTagsDraft = "",
                    leadBulkBusy = false,
                    leadTimelineSummaryDraft = "",
                    leadTimelineDetailsDraft = "",
                    leadTimelineBusy = false,
                    leadAdviceBusy = false,
                    leadEditorDirty = false,
                    dashboardMessage = "已退出登录。",
                    leadMessage = null,
                    strategyMessage = null,
                )
            }
        }
    }

    fun refreshDashboard(showBusy: Boolean = true) {
        val state = _uiState.value
        val token = state.token ?: return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    refreshing = showBusy,
                    analyticsBusy = showBusy,
                    dashboardMessage = if (showBusy) null else it.dashboardMessage,
                )
            }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val userDeferred = async { repository.getMe(state.baseUrl, token) }
                val statusDeferred = async { repository.getStatus(state.baseUrl, token) }
                val leadsDeferred = async { repository.getLeads(state.baseUrl, token) }
                val analyticsDeferred = async {
                    repository.getGrowthAnalytics(
                        state.baseUrl,
                        token,
                        days = state.analyticsWindowDays.takeIf { it > 0 },
                    )
                }
                val profilesDeferred = async { repository.getProfiles(state.baseUrl, token) }
                val crmConfigDeferred = async { repository.getCrmConfig(state.baseUrl, token) }
                val user = userDeferred.await()
                val status = statusDeferred.await()
                val leads = leadsDeferred.await()
                val analytics = analyticsDeferred.await()
                val profiles = profilesDeferred.await()
                val crmConfig = crmConfigDeferred.await()
                ExecutorRuntimeStore.setCurrentSession(status.sessionId)
                ExecutorRuntimeStore.setBackendRunState(
                    runEnabled = status.runEnabled,
                    awaitingStart = status.awaitingStart,
                )
                _uiState.update { current ->
                    val updated = syncCrmDrafts(
                        current.copy(
                            refreshing = false,
                            analyticsBusy = false,
                            user = user,
                            status = status,
                            profiles = profiles.profiles,
                            leads = leads,
                            growthAnalytics = analytics,
                            crmConfig = crmConfig,
                        ),
                        crmConfig = crmConfig,
                        force = !current.crmConfigDirty,
                    )
                    syncLeadSelection(
                        syncTaskDraftsFromStatus(updated, status, force = false),
                        leads = leads,
                    )
                }
            } catch (error: Throwable) {
                handleAuthorizedFailure(error, "刷新数据失败。")
            }
        }
    }

    fun startTask() {
        submitControlAction(
            action = { baseUrl, token -> repository.start(baseUrl, token).message },
            fallback = "启动任务失败。",
        )
    }

    fun stopTask() {
        submitControlAction(
            action = { baseUrl, token -> repository.stop(baseUrl, token).message },
            fallback = "停止任务失败。",
        )
    }

    fun applyTaskConfiguration() {
        val state = _uiState.value
        val token = state.token ?: return
        if (state.taskConfigBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(taskConfigBusy = true, dashboardMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.configureTask(
                    baseUrl = state.baseUrl,
                    token = token,
                    request = TaskConfigureRequest(
                        profileId = state.taskProfileDraft.ifBlank { state.status?.taskProfileId.orEmpty() },
                        title = state.taskTitleDraft.trim().ifBlank { null },
                        goal = state.taskGoalDraft.trim().ifBlank { null },
                        targetPackage = state.taskTargetPackageDraft.trim(),
                        notes = state.taskNotesDraft.trim(),
                    ),
                )
                _uiState.update { current ->
                    val withProfiles = current.copy(
                        taskConfigBusy = false,
                        taskEditorDirty = false,
                        dashboardMessage = response.message,
                        profiles = response.profiles,
                    )
                    syncTaskDraftsFromTaskResponse(withProfiles, response)
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        taskConfigBusy = false,
                        dashboardMessage = repository.readableError(error, "保存任务配置失败。"),
                    )
                }
            }
        }
    }

    fun applyCrmConfiguration() {
        val state = _uiState.value
        val token = state.token ?: return
        if (state.crmConfigBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(crmConfigBusy = true, strategyMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.updateCrmConfig(
                    baseUrl = state.baseUrl,
                    token = token,
                    request = CrmSyncConfigRequest(
                        enabled = state.crmEnabledDraft,
                        targetName = state.crmTargetNameDraft.trim().ifBlank { null },
                        webhookUrl = state.crmWebhookUrlDraft.trim().ifBlank { null },
                        authToken = state.crmAuthTokenDraft.trim().ifBlank { null },
                    ),
                )
                _uiState.update { current ->
                    syncCrmDrafts(
                        current.copy(
                            crmConfigBusy = false,
                            crmConfigDirty = false,
                            strategyMessage = response.message,
                            crmConfig = response.config ?: current.crmConfig,
                        ),
                        response.config ?: current.crmConfig,
                        force = true,
                    )
                }
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        crmConfigBusy = false,
                        strategyMessage = repository.readableError(error, "保存 CRM 同步配置失败。"),
                    )
                }
            }
        }
    }

    fun syncLeadsToCrm(leadIds: List<String>) {
        val state = _uiState.value
        val token = state.token ?: return
        val normalizedIds = leadIds.map { it.trim() }.filter { it.isNotEmpty() }.distinct()
        if (state.crmSyncBusy || normalizedIds.isEmpty()) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(crmSyncBusy = true, leadMessage = null, strategyMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.syncCrm(
                    baseUrl = state.baseUrl,
                    token = token,
                    request = CrmSyncRequest(leadIds = normalizedIds),
                )
                _uiState.update { current ->
                    syncCrmDrafts(
                        current.copy(
                            crmSyncBusy = false,
                            leadMessage = response.message,
                            strategyMessage = response.message,
                            crmConfig = response.config ?: current.crmConfig,
                        ),
                        response.config ?: current.crmConfig,
                        force = true,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        crmSyncBusy = false,
                        leadMessage = repository.readableError(error, "同步到 CRM 失败。"),
                    )
                }
            }
        }
    }

    fun saveLeadMeta() {
        val state = _uiState.value
        val token = state.token ?: return
        val leadId = state.selectedLeadId ?: return
        if (state.leadMetaBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(leadMetaBusy = true, leadMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.updateLeadMeta(
                    baseUrl = state.baseUrl,
                    token = token,
                    leadId = leadId,
                    request = LeadMetaUpdateRequest(
                        status = state.leadStatusDraft.trim().ifBlank { null },
                        tags = parseTags(state.leadTagsDraft),
                        notes = state.leadNotesDraft,
                        starred = state.leadStarredDraft,
                        followUpDueAt = state.leadFollowUpDueDraft,
                    ),
                )
                _uiState.update {
                    it.copy(
                        leadMetaBusy = false,
                        leadEditorDirty = false,
                        leadMessage = response.message,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        leadMetaBusy = false,
                        leadMessage = repository.readableError(error, "保存线索信息失败。"),
                    )
                }
            }
        }
    }

    fun applyBulkLeadMeta() {
        val state = _uiState.value
        val token = state.token ?: return
        val selectedLeadIds = state.selectedLeadIds.toList()
        if (state.leadBulkBusy || selectedLeadIds.isEmpty()) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(leadBulkBusy = true, leadMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.bulkUpdateLeadMeta(
                    baseUrl = state.baseUrl,
                    token = token,
                    request = LeadBulkMetaUpdateRequest(
                        leadIds = selectedLeadIds,
                        status = state.leadBulkStatusDraft.trim().ifBlank { null },
                        addTags = parseTags(state.leadBulkTagsDraft),
                    ),
                )
                _uiState.update {
                    it.copy(
                        leadBulkBusy = false,
                        leadBulkStatusDraft = "",
                        leadBulkTagsDraft = "",
                        leadMessage = response.message,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        leadBulkBusy = false,
                        leadMessage = repository.readableError(error, "批量更新线索失败。"),
                    )
                }
            }
        }
    }

    fun addLeadTimelineEvent() {
        val state = _uiState.value
        val token = state.token ?: return
        val leadId = state.selectedLeadId ?: return
        if (state.leadTimelineBusy || state.leadTimelineSummaryDraft.isBlank()) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(leadTimelineBusy = true, leadMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.createLeadTimelineEvent(
                    baseUrl = state.baseUrl,
                    token = token,
                    leadId = leadId,
                    request = LeadTimelineCreateRequest(
                        summary = state.leadTimelineSummaryDraft.trim(),
                        details = state.leadTimelineDetailsDraft.trim().ifBlank { null },
                    ),
                )
                _uiState.update {
                    it.copy(
                        leadTimelineBusy = false,
                        leadTimelineSummaryDraft = "",
                        leadTimelineDetailsDraft = "",
                        leadMessage = response.message,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        leadTimelineBusy = false,
                        leadMessage = repository.readableError(error, "记录跟进时间线失败。"),
                    )
                }
            }
        }
    }

    fun generateLeadAdvice() {
        val state = _uiState.value
        val token = state.token ?: return
        val leadId = state.selectedLeadId ?: return
        if (state.leadAdviceBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(leadAdviceBusy = true, leadMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val response = repository.generateLeadAdvice(
                    baseUrl = state.baseUrl,
                    token = token,
                    leadId = leadId,
                )
                _uiState.update {
                    it.copy(
                        leadAdviceBusy = false,
                        leadMessage = response.message,
                    )
                }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                _uiState.update {
                    it.copy(
                        leadAdviceBusy = false,
                        leadMessage = repository.readableError(error, "生成跟进建议失败。"),
                    )
                }
            }
        }
    }

    private fun refreshGrowthAnalytics() {
        val state = _uiState.value
        val token = state.token ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(analyticsBusy = true) }
            try {
                val analytics = repository.getGrowthAnalytics(
                    state.baseUrl,
                    token,
                    days = state.analyticsWindowDays.takeIf { it > 0 },
                )
                _uiState.update { it.copy(growthAnalytics = analytics, analyticsBusy = false) }
            } catch (error: Throwable) {
                handleAuthorizedFailure(error, "刷新复盘数据失败。")
            }
        }
    }

    private suspend fun restoreSession(baseUrl: String, token: String) {
        try {
            val user = repository.getMe(baseUrl, token)
            _uiState.update { it.copy(user = user, token = token, baseUrl = baseUrl) }
            refreshDashboard(showBusy = true)
        } catch (error: Throwable) {
            sessionStore.clearSession()
            ExecutorRuntimeStore.setCurrentSession(null)
            _uiState.update {
                    it.copy(
                        token = null,
                        user = null,
                        status = null,
                        profiles = emptyList(),
                        taskEditorDirty = false,
                        taskProfileDraft = "",
                        taskTitleDraft = "",
                        taskGoalDraft = "",
                        taskTargetPackageDraft = "",
                        taskNotesDraft = "",
                        analyticsWindowDays = 0,
                        analyticsBusy = false,
                        growthAnalytics = null,
                        crmConfig = null,
                        crmEnabledDraft = false,
                        crmTargetNameDraft = "",
                        crmWebhookUrlDraft = "",
                        crmAuthTokenDraft = "",
                        crmConfigBusy = false,
                        crmSyncBusy = false,
                        crmConfigDirty = false,
                        leads = emptyList(),
                        selectedLeadId = null,
                        selectedLeadIds = emptySet(),
                        leadFilterStatus = "all",
                        leadFilterPriority = "all",
                        leadStatusDraft = "",
                        leadTagsDraft = "",
                        leadNotesDraft = "",
                        leadStarredDraft = false,
                        leadFollowUpDueDraft = "",
                        leadMetaBusy = false,
                        leadBulkStatusDraft = "",
                        leadBulkTagsDraft = "",
                        leadBulkBusy = false,
                        leadTimelineSummaryDraft = "",
                        leadTimelineDetailsDraft = "",
                        leadTimelineBusy = false,
                        leadAdviceBusy = false,
                        leadEditorDirty = false,
                        authMessage = repository.readableError(error, "登录状态已失效，请重新登录。"),
                        leadMessage = null,
                        strategyMessage = null,
                    )
            }
        }
    }

    private fun syncTaskDraftsFromStatus(
        state: AppUiState,
        status: StatusResponse?,
        force: Boolean,
    ): AppUiState {
        if (status == null) {
            return state
        }
        if (!force && state.taskEditorDirty) {
            return state
        }
        return state.copy(
            taskEditorDirty = false,
            taskProfileDraft = status.taskProfileId.orEmpty(),
            taskTitleDraft = status.taskTitle.orEmpty(),
            taskGoalDraft = status.taskGoal.orEmpty(),
            taskTargetPackageDraft = status.taskTargetPackage.orEmpty(),
            taskNotesDraft = status.taskNotes.orEmpty(),
        )
    }

    private fun syncTaskDraftsFromTaskResponse(
        state: AppUiState,
        response: TaskConfigureResponse,
    ): AppUiState {
        val task = response.task ?: return state
        return state.copy(
            taskEditorDirty = false,
            taskProfileDraft = task.profileId,
            taskTitleDraft = task.title.orEmpty(),
            taskGoalDraft = task.goal.orEmpty(),
            taskTargetPackageDraft = task.targetPackage.orEmpty(),
            taskNotesDraft = task.notes.orEmpty(),
        )
    }

    private fun syncCrmDrafts(
        state: AppUiState,
        crmConfig: CrmSyncConfig?,
        force: Boolean,
    ): AppUiState {
        if (crmConfig == null) {
            return state
        }
        if (!force && state.crmConfigDirty) {
            return state
        }
        return state.copy(
            crmEnabledDraft = crmConfig.enabled,
            crmTargetNameDraft = crmConfig.targetName.orEmpty(),
            crmWebhookUrlDraft = crmConfig.webhookUrl.orEmpty(),
            crmAuthTokenDraft = crmConfig.authToken.orEmpty(),
            crmConfigDirty = false,
        )
    }

    private fun applyProfileDefaults(
        state: AppUiState,
        profileId: String,
    ): AppUiState {
        val selectedProfile = state.profiles.firstOrNull { it.id == profileId }
        if (selectedProfile == null) {
            return state.copy(
                taskProfileDraft = profileId,
                taskEditorDirty = true,
                dashboardMessage = null,
            )
        }

        return state.copy(
            taskProfileDraft = profileId,
            taskTitleDraft = selectedProfile.defaultTitle.orEmpty(),
            taskGoalDraft = selectedProfile.defaultGoal.orEmpty(),
            taskTargetPackageDraft = selectedProfile.defaultTargetPackage
                ?: selectedProfile.targetPackage.orEmpty(),
            taskNotesDraft = selectedProfile.defaultNotes.orEmpty(),
            taskEditorDirty = true,
            dashboardMessage = null,
        )
    }

    private fun submitControlAction(
        action: suspend (String, String) -> String,
        fallback: String,
    ) {
        val state = _uiState.value
        val token = state.token ?: return
        if (state.controlBusy) {
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(controlBusy = true, dashboardMessage = null) }
            try {
                sessionStore.saveBaseUrl(state.baseUrl)
                val message = action(state.baseUrl, token)
                _uiState.update { it.copy(controlBusy = false, dashboardMessage = message) }
                refreshDashboard(showBusy = false)
            } catch (error: Throwable) {
                handleAuthorizedFailure(error, fallback, clearBusy = true)
            }
        }
    }

    private fun handleAuthorizedFailure(
        error: Throwable,
        fallback: String,
        clearBusy: Boolean = false,
    ) {
        val readable = repository.readableError(error, fallback)
        val unauthorized = readable.contains("未登录") ||
            readable.contains("令牌") ||
            readable.contains("过期") ||
            readable.contains("token", ignoreCase = true) ||
            readable.contains("unauthorized", ignoreCase = true) ||
            readable.contains("401")

        viewModelScope.launch {
            if (unauthorized) {
                sessionStore.clearSession()
                ExecutorRuntimeStore.setCurrentSession(null)
                _uiState.update {
                    it.copy(
                        token = null,
                        user = null,
                        status = null,
                        profiles = emptyList(),
                        taskEditorDirty = false,
                        taskProfileDraft = "",
                        taskTitleDraft = "",
                        taskGoalDraft = "",
                        taskTargetPackageDraft = "",
                        taskNotesDraft = "",
                        analyticsWindowDays = 0,
                        analyticsBusy = false,
                        growthAnalytics = null,
                        crmConfig = null,
                        crmEnabledDraft = false,
                        crmTargetNameDraft = "",
                        crmWebhookUrlDraft = "",
                        crmAuthTokenDraft = "",
                        crmConfigBusy = false,
                        crmSyncBusy = false,
                        crmConfigDirty = false,
                        leads = emptyList(),
                        selectedLeadId = null,
                        selectedLeadIds = emptySet(),
                        leadFilterStatus = "all",
                        leadFilterPriority = "all",
                        leadStatusDraft = "",
                        leadTagsDraft = "",
                        leadNotesDraft = "",
                        leadStarredDraft = false,
                        leadFollowUpDueDraft = "",
                        leadMetaBusy = false,
                        leadBulkStatusDraft = "",
                        leadBulkTagsDraft = "",
                        leadBulkBusy = false,
                        leadTimelineSummaryDraft = "",
                        leadTimelineDetailsDraft = "",
                        leadTimelineBusy = false,
                        leadAdviceBusy = false,
                        leadEditorDirty = false,
                        refreshing = false,
                        controlBusy = false,
                        authMessage = readable,
                        leadMessage = null,
                        strategyMessage = null,
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        refreshing = false,
                        analyticsBusy = false,
                        controlBusy = if (clearBusy) false else it.controlBusy,
                        dashboardMessage = readable,
                    )
                }
            }
        }
    }

    private fun syncLeadSelection(
        state: AppUiState,
        leads: List<LeadEntry>,
    ): AppUiState {
        if (leads.isEmpty()) {
            return state.copy(
                selectedLeadId = null,
                selectedLeadIds = emptySet(),
                leadFilterStatus = "all",
                leadFilterPriority = "all",
                leadStatusDraft = "",
                leadTagsDraft = "",
                leadNotesDraft = "",
                leadStarredDraft = false,
                leadFollowUpDueDraft = "",
                leadBulkStatusDraft = "",
                leadBulkTagsDraft = "",
                leadTimelineSummaryDraft = "",
                leadTimelineDetailsDraft = "",
                leadEditorDirty = false,
            )
        }

        val validSelectedIds = state.selectedLeadIds.filterTo(linkedSetOf()) { currentId ->
            leads.any { it.id == currentId }
        }
        val selectedId = state.selectedLeadId?.takeIf { currentId ->
            leads.any { it.id == currentId }
        } ?: leads.firstNotNullOfOrNull { it.id } ?: return state

        val selectedLead = leads.firstOrNull { it.id == selectedId }
        val leadChanged = selectedId != state.selectedLeadId
        return syncLeadDrafts(
            state.copy(
                selectedLeadId = selectedId,
                selectedLeadIds = validSelectedIds,
                leadTimelineSummaryDraft = if (leadChanged) "" else state.leadTimelineSummaryDraft,
                leadTimelineDetailsDraft = if (leadChanged) "" else state.leadTimelineDetailsDraft,
            ),
            lead = selectedLead,
            force = !state.leadEditorDirty,
        )
    }

    private fun syncLeadDrafts(
        state: AppUiState,
        lead: LeadEntry?,
        force: Boolean,
    ): AppUiState {
        if (lead == null) {
            return state
        }
        if (!force && state.leadEditorDirty) {
            return state
        }
        val meta = lead.meta
        return state.copy(
            leadStatusDraft = meta?.status ?: if (lead.data.isTargetCustomer) "qualified" else "new",
            leadTagsDraft = meta?.tags?.joinToString(", ").orEmpty(),
            leadNotesDraft = meta?.notes.orEmpty(),
            leadStarredDraft = meta?.starred ?: lead.data.isTargetCustomer,
            leadFollowUpDueDraft = meta?.followUpDueAt.orEmpty(),
            leadEditorDirty = false,
        )
    }

    private fun parseTags(raw: String): List<String> {
        return raw.split(',', '，')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinctBy { it.lowercase() }
    }
}
