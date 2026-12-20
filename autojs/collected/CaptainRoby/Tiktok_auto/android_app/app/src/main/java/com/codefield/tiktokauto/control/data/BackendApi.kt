package com.codefield.tiktokauto.control.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface BackendApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("auth/me")
    suspend fun getMe(@Header("Authorization") authorization: String): AuthUser

    @GET("status")
    suspend fun getStatus(@Header("Authorization") authorization: String): StatusResponse

    @GET("leads")
    suspend fun getLeads(@Header("Authorization") authorization: String): List<LeadEntry>

    @GET("analytics/funnel")
    suspend fun getGrowthAnalytics(
        @Header("Authorization") authorization: String,
        @Query("days") days: Int? = null,
    ): GrowthAnalyticsResponse

    @POST("leads/{leadId}/meta")
    suspend fun updateLeadMeta(
        @retrofit2.http.Path("leadId") leadId: String,
        @Header("Authorization") authorization: String,
        @Body request: LeadMetaUpdateRequest,
    ): MessageResponse

    @POST("leads/bulk-meta")
    suspend fun bulkUpdateLeadMeta(
        @Header("Authorization") authorization: String,
        @Body request: LeadBulkMetaUpdateRequest,
    ): BulkMessageResponse

    @POST("leads/{leadId}/timeline")
    suspend fun createLeadTimelineEvent(
        @retrofit2.http.Path("leadId") leadId: String,
        @Header("Authorization") authorization: String,
        @Body request: LeadTimelineCreateRequest,
    ): MessageResponse

    @POST("leads/{leadId}/advice")
    suspend fun generateLeadAdvice(
        @retrofit2.http.Path("leadId") leadId: String,
        @Header("Authorization") authorization: String,
    ): LeadAdviceResponse

    @GET("crm/config")
    suspend fun getCrmConfig(@Header("Authorization") authorization: String): CrmSyncConfig

    @POST("crm/config")
    suspend fun updateCrmConfig(
        @Header("Authorization") authorization: String,
        @Body request: CrmSyncConfigRequest,
    ): CrmSyncConfigResponse

    @POST("crm/sync")
    suspend fun syncCrm(
        @Header("Authorization") authorization: String,
        @Body request: CrmSyncRequest,
    ): CrmSyncResponse

    @GET("profiles")
    suspend fun getProfiles(@Header("Authorization") authorization: String): ProfileCatalogResponse

    @POST("device/heartbeat")
    suspend fun heartbeat(@Body request: DeviceHeartbeatRequest): DeviceHeartbeatResponse

    @POST("device/control/start")
    suspend fun deviceStart(@Body request: DeviceHeartbeatRequest): DeviceHeartbeatResponse

    @POST("device/control/stop")
    suspend fun deviceStop(@Body request: DeviceHeartbeatRequest): DeviceHeartbeatResponse

    @POST("device/execution-report")
    suspend fun executionReport(@Body request: DeviceExecutionReportRequest): MessageResponse

    @POST("analyze")
    suspend fun analyze(@Body request: AnalyzeRequest): DeviceActionCommand

    @POST("control/start")
    suspend fun start(@Header("Authorization") authorization: String): MessageResponse

    @POST("control/stop")
    suspend fun stop(@Header("Authorization") authorization: String): MessageResponse

    @POST("task/configure")
    suspend fun configureTask(
        @Header("Authorization") authorization: String,
        @Body request: TaskConfigureRequest,
    ): TaskConfigureResponse
}

class BackendRepository {
    private val apiCache = mutableMapOf<String, BackendApi>()

    suspend fun login(baseUrl: String, username: String, password: String): LoginResponse {
        return serviceFor(baseUrl).login(LoginRequest(username = username, password = password))
    }

    suspend fun getMe(baseUrl: String, token: String): AuthUser {
        return serviceFor(baseUrl).getMe(bearer(token))
    }

    suspend fun getStatus(baseUrl: String, token: String): StatusResponse {
        return serviceFor(baseUrl).getStatus(bearer(token))
    }

    suspend fun getLeads(baseUrl: String, token: String): List<LeadEntry> {
        return serviceFor(baseUrl).getLeads(bearer(token))
    }

    suspend fun getGrowthAnalytics(baseUrl: String, token: String, days: Int? = null): GrowthAnalyticsResponse {
        return serviceFor(baseUrl).getGrowthAnalytics(bearer(token), days)
    }

    suspend fun updateLeadMeta(
        baseUrl: String,
        token: String,
        leadId: String,
        request: LeadMetaUpdateRequest,
    ): MessageResponse {
        return serviceFor(baseUrl).updateLeadMeta(leadId, bearer(token), request)
    }

    suspend fun bulkUpdateLeadMeta(
        baseUrl: String,
        token: String,
        request: LeadBulkMetaUpdateRequest,
    ): BulkMessageResponse {
        return serviceFor(baseUrl).bulkUpdateLeadMeta(bearer(token), request)
    }

    suspend fun createLeadTimelineEvent(
        baseUrl: String,
        token: String,
        leadId: String,
        request: LeadTimelineCreateRequest,
    ): MessageResponse {
        return serviceFor(baseUrl).createLeadTimelineEvent(leadId, bearer(token), request)
    }

    suspend fun generateLeadAdvice(
        baseUrl: String,
        token: String,
        leadId: String,
    ): LeadAdviceResponse {
        return serviceFor(baseUrl).generateLeadAdvice(leadId, bearer(token))
    }

    suspend fun getCrmConfig(baseUrl: String, token: String): CrmSyncConfig {
        return serviceFor(baseUrl).getCrmConfig(bearer(token))
    }

    suspend fun updateCrmConfig(
        baseUrl: String,
        token: String,
        request: CrmSyncConfigRequest,
    ): CrmSyncConfigResponse {
        return serviceFor(baseUrl).updateCrmConfig(bearer(token), request)
    }

    suspend fun syncCrm(
        baseUrl: String,
        token: String,
        request: CrmSyncRequest,
    ): CrmSyncResponse {
        return serviceFor(baseUrl).syncCrm(bearer(token), request)
    }

    suspend fun getProfiles(baseUrl: String, token: String): ProfileCatalogResponse {
        return serviceFor(baseUrl).getProfiles(bearer(token))
    }

    suspend fun heartbeat(baseUrl: String, request: DeviceHeartbeatRequest): DeviceHeartbeatResponse {
        return serviceFor(baseUrl).heartbeat(request)
    }

    suspend fun deviceStart(baseUrl: String, request: DeviceHeartbeatRequest): DeviceHeartbeatResponse {
        return serviceFor(baseUrl).deviceStart(request)
    }

    suspend fun deviceStop(baseUrl: String, request: DeviceHeartbeatRequest): DeviceHeartbeatResponse {
        return serviceFor(baseUrl).deviceStop(request)
    }

    suspend fun executionReport(baseUrl: String, request: DeviceExecutionReportRequest): MessageResponse {
        return serviceFor(baseUrl).executionReport(request)
    }

    suspend fun analyze(baseUrl: String, request: AnalyzeRequest): DeviceActionCommand {
        return serviceFor(baseUrl).analyze(request)
    }

    suspend fun start(baseUrl: String, token: String): MessageResponse {
        return serviceFor(baseUrl).start(bearer(token))
    }

    suspend fun stop(baseUrl: String, token: String): MessageResponse {
        return serviceFor(baseUrl).stop(bearer(token))
    }

    suspend fun configureTask(
        baseUrl: String,
        token: String,
        request: TaskConfigureRequest,
    ): TaskConfigureResponse {
        return serviceFor(baseUrl).configureTask(bearer(token), request)
    }

    fun readableError(error: Throwable, fallback: String): String {
        if (error is HttpException) {
            val body = error.response()?.errorBody()?.string().orEmpty()
            val detail = "\"detail\"\\s*:\\s*\"([^\"]+)\"".toRegex().find(body)?.groupValues?.getOrNull(1)
            if (!detail.isNullOrBlank()) {
                return detail
            }
        }
        return error.message?.takeIf { it.isNotBlank() } ?: fallback
    }

    private fun bearer(token: String): String = "Bearer $token"

    private fun serviceFor(baseUrl: String): BackendApi {
        val normalized = normalizeBaseUrl(baseUrl)
        return synchronized(apiCache) {
            apiCache.getOrPut(normalized) {
                val logging = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                }
                val client = OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .build()
                Retrofit.Builder()
                    .baseUrl(normalized)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(BackendApi::class.java)
            }
        }
    }

    private fun normalizeBaseUrl(rawBaseUrl: String): String {
        val trimmed = rawBaseUrl.trim().removeSuffix("/")
        require(trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
            "服务地址必须以 http:// 或 https:// 开头。"
        }
        return "$trimmed/"
    }
}
