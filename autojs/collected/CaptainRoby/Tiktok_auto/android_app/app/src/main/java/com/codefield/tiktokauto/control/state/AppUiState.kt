package com.codefield.tiktokauto.control.state

import com.codefield.tiktokauto.control.data.AuthUser
import com.codefield.tiktokauto.control.data.CrmSyncConfig
import com.codefield.tiktokauto.control.data.GrowthAnalyticsResponse
import com.codefield.tiktokauto.control.data.LeadEntry
import com.codefield.tiktokauto.control.data.ProfileOption
import com.codefield.tiktokauto.control.data.SessionStore
import com.codefield.tiktokauto.control.data.StatusResponse
import com.codefield.tiktokauto.control.execution.ExecutorRuntimeState

enum class AppSection {
    Home,
    Tasks,
    Leads,
    Strategy,
    Devices,
}

data class AppUiState(
    val initialized: Boolean = false,
    val loginBusy: Boolean = false,
    val refreshing: Boolean = false,
    val controlBusy: Boolean = false,
    val taskConfigBusy: Boolean = false,
    val taskEditorDirty: Boolean = false,
    val selectedSection: AppSection = AppSection.Home,
    val executorRuntime: ExecutorRuntimeState = ExecutorRuntimeState(),
    val baseUrl: String = SessionStore.DEFAULT_BASE_URL,
    val username: String = "",
    val password: String = "",
    val user: AuthUser? = null,
    val token: String? = null,
    val status: StatusResponse? = null,
    val profiles: List<ProfileOption> = emptyList(),
    val taskProfileDraft: String = "",
    val taskTitleDraft: String = "",
    val taskGoalDraft: String = "",
    val taskTargetPackageDraft: String = "",
    val taskNotesDraft: String = "",
    val analyticsWindowDays: Int = 0,
    val analyticsBusy: Boolean = false,
    val growthAnalytics: GrowthAnalyticsResponse? = null,
    val crmConfig: CrmSyncConfig? = null,
    val crmEnabledDraft: Boolean = false,
    val crmTargetNameDraft: String = "",
    val crmWebhookUrlDraft: String = "",
    val crmAuthTokenDraft: String = "",
    val crmConfigBusy: Boolean = false,
    val crmSyncBusy: Boolean = false,
    val crmConfigDirty: Boolean = false,
    val leads: List<LeadEntry> = emptyList(),
    val selectedLeadId: String? = null,
    val selectedLeadIds: Set<String> = emptySet(),
    val leadFilterStatus: String = "all",
    val leadFilterPriority: String = "all",
    val leadStatusDraft: String = "",
    val leadTagsDraft: String = "",
    val leadNotesDraft: String = "",
    val leadStarredDraft: Boolean = false,
    val leadFollowUpDueDraft: String = "",
    val leadMetaBusy: Boolean = false,
    val leadBulkStatusDraft: String = "",
    val leadBulkTagsDraft: String = "",
    val leadBulkBusy: Boolean = false,
    val leadTimelineSummaryDraft: String = "",
    val leadTimelineDetailsDraft: String = "",
    val leadTimelineBusy: Boolean = false,
    val leadAdviceBusy: Boolean = false,
    val leadEditorDirty: Boolean = false,
    val authMessage: String? = null,
    val dashboardMessage: String? = null,
    val leadMessage: String? = null,
    val strategyMessage: String? = null,
)
