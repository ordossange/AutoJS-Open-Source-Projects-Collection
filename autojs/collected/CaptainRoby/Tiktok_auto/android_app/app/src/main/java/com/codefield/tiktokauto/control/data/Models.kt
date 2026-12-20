package com.codefield.tiktokauto.control.data

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String,
)

data class TaskConfigureRequest(
    @SerializedName("profile_id") val profileId: String,
    @SerializedName("title") val title: String? = null,
    @SerializedName("goal") val goal: String? = null,
    @SerializedName("target_package") val targetPackage: String? = null,
    @SerializedName("notes") val notes: String? = null,
)

data class LeadMetaUpdateRequest(
    @SerializedName("status") val status: String? = null,
    @SerializedName("tags") val tags: List<String>? = null,
    @SerializedName("notes") val notes: String? = null,
    @SerializedName("starred") val starred: Boolean? = null,
    @SerializedName("follow_up_due_at") val followUpDueAt: String? = null,
    @SerializedName("follow_up_completed") val followUpCompleted: Boolean? = null,
)

data class LeadBulkMetaUpdateRequest(
    @SerializedName("lead_ids") val leadIds: List<String>,
    @SerializedName("status") val status: String? = null,
    @SerializedName("add_tags") val addTags: List<String>? = null,
    @SerializedName("starred") val starred: Boolean? = null,
)

data class LeadTimelineCreateRequest(
    @SerializedName("summary") val summary: String,
    @SerializedName("details") val details: String? = null,
    @SerializedName("event_type") val eventType: String = "follow_up",
)

data class CrmSyncConfigRequest(
    @SerializedName("enabled") val enabled: Boolean,
    @SerializedName("target_name") val targetName: String? = null,
    @SerializedName("webhook_url") val webhookUrl: String? = null,
    @SerializedName("auth_token") val authToken: String? = null,
)

data class CrmSyncRequest(
    @SerializedName("lead_ids") val leadIds: List<String>,
)

data class AuthUser(
    @SerializedName("id") val id: String,
    @SerializedName("username") val username: String,
    @SerializedName("display_name") val displayName: String,
    @SerializedName("role") val role: String,
    @SerializedName("status") val status: String,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("approved_at") val approvedAt: String? = null,
    @SerializedName("approved_by") val approvedBy: String? = null,
    @SerializedName("last_login_at") val lastLoginAt: String? = null,
)

data class LoginResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("token_type") val tokenType: String,
    @SerializedName("user") val user: AuthUser,
)

data class AnalyzeRequest(
    @SerializedName("screenshot_base64") val screenshotBase64: String,
    @SerializedName("package_name") val packageName: String,
    @SerializedName("activity_name") val activityName: String,
    @SerializedName("timestamp") val timestamp: Double,
    @SerializedName("device_token") val deviceToken: String? = null,
)

data class DeviceHeartbeatRequest(
    @SerializedName("package_name") val packageName: String? = null,
    @SerializedName("activity_name") val activityName: String? = null,
    @SerializedName("timestamp") val timestamp: Double,
    @SerializedName("device_token") val deviceToken: String? = null,
)

data class DeviceHeartbeatResponse(
    @SerializedName("message") val message: String,
    @SerializedName("run_enabled") val runEnabled: Boolean = false,
    @SerializedName("awaiting_start") val awaitingStart: Boolean = false,
    @SerializedName("session_id") val sessionId: String? = null,
)

data class DeviceExecutionReportRequest(
    @SerializedName("action") val action: String? = null,
    @SerializedName("outcome") val outcome: String? = null,
    @SerializedName("reason") val reason: String? = null,
    @SerializedName("planner_rule") val plannerRule: String? = null,
    @SerializedName("package_name") val packageName: String? = null,
    @SerializedName("activity_name") val activityName: String? = null,
    @SerializedName("x") val x: Int? = null,
    @SerializedName("y") val y: Int? = null,
    @SerializedName("startX") val startX: Int? = null,
    @SerializedName("startY") val startY: Int? = null,
    @SerializedName("endX") val endX: Int? = null,
    @SerializedName("endY") val endY: Int? = null,
    @SerializedName("timestamp") val timestamp: Double,
    @SerializedName("device_token") val deviceToken: String? = null,
)

data class DeviceActionCommand(
    @SerializedName("action") val action: String,
    @SerializedName("x") val x: Int? = null,
    @SerializedName("y") val y: Int? = null,
    @SerializedName("startX") val startX: Int? = null,
    @SerializedName("startY") val startY: Int? = null,
    @SerializedName("endX") val endX: Int? = null,
    @SerializedName("endY") val endY: Int? = null,
    @SerializedName("duration") val duration: Int? = null,
    @SerializedName("text") val text: String? = null,
    @SerializedName("details") val details: String? = null,
    @SerializedName("sleep_ms") val sleepMs: Int = 1000,
    @SerializedName("planner_mode") val plannerMode: String? = null,
    @SerializedName("planner_rule") val plannerRule: String? = null,
    @SerializedName("screen_type") val screenType: String? = null,
    @SerializedName("decision_reason") val decisionReason: String? = null,
    @SerializedName("decision_context") val decisionContext: String? = null,
    @SerializedName("target_locked") val targetLocked: Boolean? = null,
    @SerializedName("allowed_actions") val allowedActions: List<String> = emptyList(),
    @SerializedName("allowed_click_rules") val allowedClickRules: List<String> = emptyList(),
    @SerializedName("action_layer") val actionLayer: String? = null,
    @SerializedName("action_capability") val actionCapability: String? = null,
    @SerializedName("action_source") val actionSource: String? = null,
    @SerializedName("verification_hint") val verificationHint: String? = null,
    @SerializedName("verification_state") val verificationState: String? = null,
    @SerializedName("verification_summary") val verificationSummary: String? = null,
    @SerializedName("requires_visual_analysis") val requiresVisualAnalysis: Boolean? = null,
)

data class AiServiceStatus(
    @SerializedName("provider") val provider: String? = null,
    @SerializedName("ready") val ready: Boolean = false,
    @SerializedName("network_ok") val networkOk: Boolean? = null,
    @SerializedName("model_ok") val modelOk: Boolean? = null,
    @SerializedName("checked_at") val checkedAt: String? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("last_error") val lastError: String? = null,
)

data class AgentSignal(
    @SerializedName("timestamp") val timestamp: String? = null,
    @SerializedName("timestamp_ms") val timestampMs: Long? = null,
    @SerializedName("package_name") val packageName: String? = null,
    @SerializedName("activity_name") val activityName: String? = null,
    @SerializedName("action") val action: String? = null,
    @SerializedName("action_layer") val actionLayer: String? = null,
    @SerializedName("action_capability") val actionCapability: String? = null,
    @SerializedName("action_source") val actionSource: String? = null,
    @SerializedName("details") val details: String? = null,
    @SerializedName("sleep_ms") val sleepMs: Int? = null,
    @SerializedName("planner_mode") val plannerMode: String? = null,
    @SerializedName("planner_rule") val plannerRule: String? = null,
    @SerializedName("screen_type") val screenType: String? = null,
    @SerializedName("decision_reason") val decisionReason: String? = null,
    @SerializedName("decision_context") val decisionContext: String? = null,
    @SerializedName("verification_hint") val verificationHint: String? = null,
    @SerializedName("verification_state") val verificationState: String? = null,
    @SerializedName("verification_summary") val verificationSummary: String? = null,
    @SerializedName("requires_visual_analysis") val requiresVisualAnalysis: Boolean? = null,
    @SerializedName("target_locked") val targetLocked: Boolean? = null,
    @SerializedName("allowed_actions") val allowedActions: List<String> = emptyList(),
    @SerializedName("allowed_click_rules") val allowedClickRules: List<String> = emptyList(),
)

data class PlannerHistoryEntry(
    @SerializedName("timestamp") val timestamp: String? = null,
    @SerializedName("action") val action: String? = null,
    @SerializedName("planner_rule") val plannerRule: String? = null,
    @SerializedName("planner_reason") val plannerReason: String? = null,
    @SerializedName("decision_context") val decisionContext: String? = null,
    @SerializedName("screen_type") val screenType: String? = null,
    @SerializedName("verification_state") val verificationState: String? = null,
    @SerializedName("verification_summary") val verificationSummary: String? = null,
    @SerializedName("package_name") val packageName: String? = null,
    @SerializedName("target_locked") val targetLocked: Boolean? = null,
)

data class StatusResponse(
    @SerializedName("agent_mode") val agentMode: String? = null,
    @SerializedName("agent_architecture") val agentArchitecture: String? = null,
    @SerializedName("planner_mode") val plannerMode: String? = null,
    @SerializedName("planner_summary") val plannerSummary: String? = null,
    @SerializedName("active_profile_id") val activeProfileId: String? = null,
    @SerializedName("available_profiles") val availableProfiles: List<String> = emptyList(),
    @SerializedName("task_profile_id") val taskProfileId: String? = null,
    @SerializedName("task_title") val taskTitle: String? = null,
    @SerializedName("task_goal") val taskGoal: String? = null,
    @SerializedName("task_target_package") val taskTargetPackage: String? = null,
    @SerializedName("task_notes") val taskNotes: String? = null,
    @SerializedName("allowed_actions") val allowedActions: List<String> = emptyList(),
    @SerializedName("allowed_click_rules") val allowedClickRules: List<String> = emptyList(),
    @SerializedName("planner_rule") val plannerRule: String? = null,
    @SerializedName("planner_reason") val plannerReason: String? = null,
    @SerializedName("decision_context") val decisionContext: String? = null,
    @SerializedName("executor_phase") val executorPhase: String? = null,
    @SerializedName("current_target_locked") val currentTargetLocked: Boolean = false,
    @SerializedName("last_screen_type") val lastScreenType: String? = null,
    @SerializedName("last_package_name") val lastPackageName: String? = null,
    @SerializedName("last_planned_action") val lastPlannedAction: String? = null,
    @SerializedName("verification_state") val verificationState: String? = null,
    @SerializedName("verification_summary") val verificationSummary: String? = null,
    @SerializedName("last_visible_user_count") val lastVisibleUserCount: Int? = null,
    @SerializedName("planner_updated_at") val plannerUpdatedAt: String? = null,
    @SerializedName("state") val state: String = "",
    @SerializedName("processed_count") val processedCount: Int = 0,
    @SerializedName("queue_length") val queueLength: Int = 0,
    @SerializedName("current_keyword") val currentKeyword: String? = null,
    @SerializedName("last_active") val lastActive: String? = null,
    @SerializedName("device_connected") val deviceConnected: Boolean = false,
    @SerializedName("last_device_seen") val lastDeviceSeen: String? = null,
    @SerializedName("ai_service") val aiService: AiServiceStatus? = null,
    @SerializedName("latest_agent_signal") val latestAgentSignal: AgentSignal? = null,
    @SerializedName("planner_history") val plannerHistory: List<PlannerHistoryEntry> = emptyList(),
    @SerializedName("run_enabled") val runEnabled: Boolean = false,
    @SerializedName("awaiting_start") val awaitingStart: Boolean = false,
    @SerializedName("session_id") val sessionId: String? = null,
)

data class LeadPayload(
    @SerializedName("screen_type") val screenType: String? = null,
    @SerializedName("nickname") val nickname: String? = null,
    @SerializedName("douyin_id") val douyinId: String? = null,
    @SerializedName("bio") val bio: String? = null,
    @SerializedName("contact_info") val contactInfo: String? = null,
    @SerializedName("reasoning") val reasoning: String? = null,
    @SerializedName("is_target_customer") val isTargetCustomer: Boolean = false,
)

data class LeadMeta(
    @SerializedName("status") val status: String? = null,
    @SerializedName("tags") val tags: List<String> = emptyList(),
    @SerializedName("notes") val notes: String? = null,
    @SerializedName("starred") val starred: Boolean? = null,
    @SerializedName("updated_at") val updatedAt: String? = null,
    @SerializedName("updated_by") val updatedBy: String? = null,
    @SerializedName("follow_up_due_at") val followUpDueAt: String? = null,
    @SerializedName("follow_up_completed") val followUpCompleted: Boolean = false,
    @SerializedName("follow_up_completed_at") val followUpCompletedAt: String? = null,
    @SerializedName("follow_up_state") val followUpState: String? = null,
    @SerializedName("timeline") val timeline: List<LeadTimelineEntry> = emptyList(),
    @SerializedName("advice") val advice: LeadAdvice? = null,
)

data class LeadTimelineEntry(
    @SerializedName("timestamp") val timestamp: String? = null,
    @SerializedName("actor") val actor: String? = null,
    @SerializedName("event_type") val eventType: String? = null,
    @SerializedName("summary") val summary: String? = null,
    @SerializedName("details") val details: String? = null,
)

data class LeadAdvice(
    @SerializedName("recommended_channel") val recommendedChannel: String? = null,
    @SerializedName("contact_strategy") val contactStrategy: String? = null,
    @SerializedName("first_touch_message") val firstTouchMessage: String? = null,
    @SerializedName("follow_up_message") val followUpMessage: String? = null,
    @SerializedName("next_step") val nextStep: String? = null,
    @SerializedName("reasoning") val reasoning: String? = null,
    @SerializedName("source") val source: String? = null,
    @SerializedName("generated_at") val generatedAt: String? = null,
    @SerializedName("generated_by") val generatedBy: String? = null,
)

data class LeadInsight(
    @SerializedName("score") val score: Int = 0,
    @SerializedName("priority") val priority: String? = null,
    @SerializedName("priority_label") val priorityLabel: String? = null,
    @SerializedName("reasons") val reasons: List<String> = emptyList(),
)

data class LeadEntry(
    @SerializedName("id") val id: String? = null,
    @SerializedName("timestamp") val timestamp: String,
    @SerializedName("data") val data: LeadPayload,
    @SerializedName("meta") val meta: LeadMeta? = null,
    @SerializedName("insight") val insight: LeadInsight? = null,
)

data class MessageResponse(
    @SerializedName("message") val message: String,
)

data class BulkMessageResponse(
    @SerializedName("message") val message: String,
    @SerializedName("updated_count") val updatedCount: Int = 0,
    @SerializedName("requested_count") val requestedCount: Int = 0,
)

data class LeadAdviceResponse(
    @SerializedName("message") val message: String,
    @SerializedName("lead") val lead: LeadEntry? = null,
    @SerializedName("advice") val advice: LeadAdvice? = null,
)

data class CrmSyncConfig(
    @SerializedName("enabled") val enabled: Boolean = false,
    @SerializedName("target_name") val targetName: String? = null,
    @SerializedName("webhook_url") val webhookUrl: String? = null,
    @SerializedName("auth_token") val authToken: String? = null,
    @SerializedName("last_synced_at") val lastSyncedAt: String? = null,
    @SerializedName("last_sync_status") val lastSyncStatus: String? = null,
    @SerializedName("last_sync_message") val lastSyncMessage: String? = null,
)

data class CrmSyncConfigResponse(
    @SerializedName("message") val message: String,
    @SerializedName("config") val config: CrmSyncConfig? = null,
)

data class CrmSyncResponse(
    @SerializedName("message") val message: String,
    @SerializedName("synced_count") val syncedCount: Int = 0,
    @SerializedName("config") val config: CrmSyncConfig? = null,
)

data class AnalyticsSummary(
    @SerializedName("captured_count") val capturedCount: Int = 0,
    @SerializedName("qualified_count") val qualifiedCount: Int = 0,
    @SerializedName("contacted_count") val contactedCount: Int = 0,
    @SerializedName("nurturing_count") val nurturingCount: Int = 0,
    @SerializedName("won_count") val wonCount: Int = 0,
    @SerializedName("archived_count") val archivedCount: Int = 0,
    @SerializedName("high_priority_count") val highPriorityCount: Int = 0,
    @SerializedName("contact_ready_count") val contactReadyCount: Int = 0,
    @SerializedName("overdue_follow_up_count") val overdueFollowUpCount: Int = 0,
    @SerializedName("pending_follow_up_count") val pendingFollowUpCount: Int = 0,
)

data class FunnelStageMetric(
    @SerializedName("stage") val stage: String? = null,
    @SerializedName("label") val label: String? = null,
    @SerializedName("count") val count: Int = 0,
    @SerializedName("conversion_rate") val conversionRate: Double = 0.0,
)

data class SourcePerformanceMetric(
    @SerializedName("name") val name: String? = null,
    @SerializedName("lead_count") val leadCount: Int = 0,
    @SerializedName("target_count") val targetCount: Int = 0,
    @SerializedName("contact_count") val contactCount: Int = 0,
    @SerializedName("high_priority_count") val highPriorityCount: Int = 0,
    @SerializedName("qualified_count") val qualifiedCount: Int = 0,
    @SerializedName("won_count") val wonCount: Int = 0,
    @SerializedName("target_rate") val targetRate: Double = 0.0,
    @SerializedName("contact_rate") val contactRate: Double = 0.0,
    @SerializedName("win_rate") val winRate: Double = 0.0,
)

data class ChannelPerformanceMetric(
    @SerializedName("name") val name: String? = null,
    @SerializedName("lead_count") val leadCount: Int = 0,
    @SerializedName("first_touch_ready_count") val firstTouchReadyCount: Int = 0,
    @SerializedName("contacted_count") val contactedCount: Int = 0,
    @SerializedName("nurturing_count") val nurturingCount: Int = 0,
    @SerializedName("won_count") val wonCount: Int = 0,
    @SerializedName("high_priority_count") val highPriorityCount: Int = 0,
    @SerializedName("contact_conversion_rate") val contactConversionRate: Double = 0.0,
    @SerializedName("win_rate") val winRate: Double = 0.0,
)

data class GrowthAnalyticsResponse(
    @SerializedName("window_days") val windowDays: Int = 0,
    @SerializedName("window_label") val windowLabel: String? = null,
    @SerializedName("window_lead_count") val windowLeadCount: Int = 0,
    @SerializedName("summary") val summary: AnalyticsSummary? = null,
    @SerializedName("funnel") val funnel: List<FunnelStageMetric> = emptyList(),
    @SerializedName("source_breakdown") val sourceBreakdown: List<SourcePerformanceMetric> = emptyList(),
    @SerializedName("channel_breakdown") val channelBreakdown: List<ChannelPerformanceMetric> = emptyList(),
)

data class TaskSnapshot(
    @SerializedName("profile_id") val profileId: String,
    @SerializedName("title") val title: String? = null,
    @SerializedName("goal") val goal: String? = null,
    @SerializedName("target_package") val targetPackage: String? = null,
    @SerializedName("notes") val notes: String? = null,
)

data class ProfileOption(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("target_package") val targetPackage: String? = null,
    @SerializedName("capabilities") val capabilities: List<String> = emptyList(),
    @SerializedName("allowed_actions") val allowedActions: List<String> = emptyList(),
    @SerializedName("allowed_click_rules") val allowedClickRules: List<String> = emptyList(),
    @SerializedName("default_title") val defaultTitle: String? = null,
    @SerializedName("default_goal") val defaultGoal: String? = null,
    @SerializedName("default_target_package") val defaultTargetPackage: String? = null,
    @SerializedName("default_notes") val defaultNotes: String? = null,
)

data class ProfileCatalogResponse(
    @SerializedName("active_profile_id") val activeProfileId: String? = null,
    @SerializedName("profiles") val profiles: List<ProfileOption> = emptyList(),
    @SerializedName("task") val task: TaskSnapshot? = null,
)

data class TaskConfigureResponse(
    @SerializedName("message") val message: String,
    @SerializedName("active_profile_id") val activeProfileId: String? = null,
    @SerializedName("profiles") val profiles: List<ProfileOption> = emptyList(),
    @SerializedName("task") val task: TaskSnapshot? = null,
)
