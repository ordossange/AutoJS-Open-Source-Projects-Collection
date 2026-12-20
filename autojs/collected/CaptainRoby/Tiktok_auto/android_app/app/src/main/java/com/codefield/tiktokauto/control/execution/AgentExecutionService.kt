package com.codefield.tiktokauto.control.execution

import android.app.Activity
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.Bitmap
import android.graphics.PixelFormat
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.Image
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.Looper
import android.os.SystemClock
import android.util.Base64
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.codefield.tiktokauto.control.BuildConfig
import com.codefield.tiktokauto.control.MainActivity
import com.codefield.tiktokauto.control.R
import com.codefield.tiktokauto.control.data.AnalyzeRequest
import com.codefield.tiktokauto.control.data.BackendRepository
import com.codefield.tiktokauto.control.data.DeviceActionCommand
import com.codefield.tiktokauto.control.data.DeviceExecutionReportRequest
import com.codefield.tiktokauto.control.data.DeviceHeartbeatRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer

class AgentExecutionService : Service() {
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val repository = BackendRepository()
    private val mainHandler = Handler(Looper.getMainLooper())
    private var hudOverlay: ExecutionHudOverlay? = null

    private var captureThread: HandlerThread? = null
    private var captureHandler: Handler? = null
    private var imageReader: ImageReader? = null
    private var virtualDisplay: VirtualDisplay? = null
    private var mediaProjection: MediaProjection? = null
    private var projectionCallback: MediaProjection.Callback? = null
    private var currentBaseUrl: String? = null
    private var lastUploadElapsedMs: Long = 0L
    private val deviceApiToken: String?
        get() = BuildConfig.DEVICE_API_TOKEN.takeIf { it.isNotBlank() }

    @Volatile
    private var uploadInFlight = false

    @Volatile
    private var taskToggleInFlight = false

    @Volatile
    private var hudHiddenForCapture = false
    private var hudHiddenAtElapsedMs: Long = 0L

    override fun onCreate() {
        super.onCreate()
        ExecutorAuditLogStore.initialize(this)
        ExecutorRuntimeStore.replaceAuditEvents(ExecutorAuditLogStore.restoreRecent())
        ensureNotificationChannel()
        hudOverlay = ExecutionHudOverlay(
            context = this,
            onToggleTask = { toggleBackendTaskFromHud() },
            onTestClick = { AgentAccessibilityService.runDiagnosticTapFromHud() },
            onStop = {
                stopExecutor("HUD 快速停机")
            },
        )
        ExecutorRuntimeStore.setServiceRunning(true)
        ExecutorRuntimeStore.setLastError(null)
        ExecutorRuntimeStore.appendAuditEvent(
            kind = "service",
            title = "执行器前台服务已启动",
        )
        serviceScope.launch(Dispatchers.Main.immediate) {
            ExecutorRuntimeStore.state.collect { runtime ->
                hudOverlay?.render(runtime)
                if (runtime.serviceRunning) {
                    runCatching {
                        NotificationManagerCompat.from(this@AgentExecutionService)
                            .notify(NOTIFICATION_ID, buildNotification())
                    }
                }
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            stopExecutor("通知栏停机")
            return START_NOT_STICKY
        }

        val preparingMediaProjection = intent?.action == ACTION_START_CAPTURE
        promoteForeground(includeMediaProjection = preparingMediaProjection || mediaProjection != null)
        ExecutorRuntimeStore.setServiceRunning(true)

        try {
            when (intent?.action) {
                ACTION_START_CAPTURE -> handleStartCapture(intent)
                ACTION_STOP_CAPTURE -> stopCaptureInternal(clearError = false)
            }
        } catch (error: SecurityException) {
            stopCaptureInternal(clearError = false)
            ExecutorRuntimeStore.setLastError("录屏初始化被系统拒绝：${error.message ?: "请重试授权"}")
        } catch (error: Throwable) {
            stopCaptureInternal(clearError = false)
            ExecutorRuntimeStore.setLastError("录屏初始化失败：${error.message ?: "未知错误"}")
        }

        return START_STICKY
    }

    override fun onDestroy() {
        stopCaptureInternal(clearError = false)
        stopForeground(STOP_FOREGROUND_REMOVE)
        ExecutorRuntimeStore.setServiceRunning(false)
        ExecutorRuntimeStore.setAutomationEnabled(false)
        ExecutorRuntimeStore.setClickAutomationEnabled(false)
        AgentAccessibilityService.resetExecutionWindow()
        hudOverlay?.remove()
        hudOverlay = null
        ExecutorRuntimeStore.appendAuditEvent(
            kind = "service",
            title = "执行器前台服务已停止",
        )
        serviceScope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun hideHudForCleanCapture(now: Long) {
        hudHiddenForCapture = true
        hudHiddenAtElapsedMs = now
        mainHandler.post {
            hudOverlay?.setHiddenForCapture(true)
        }
        mainHandler.postDelayed(
            {
                if (
                    hudHiddenForCapture &&
                    SystemClock.elapsedRealtime() - hudHiddenAtElapsedMs >= HUD_HIDE_MAX_MS
                ) {
                    restoreHudAfterCleanCapture()
                }
            },
            HUD_HIDE_MAX_MS
        )
    }

    private fun restoreHudAfterCleanCapture() {
        if (!hudHiddenForCapture) {
            return
        }
        hudHiddenForCapture = false
        hudHiddenAtElapsedMs = 0L
        mainHandler.post {
            hudOverlay?.setHiddenForCapture(false)
        }
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return
        }
        val manager = getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.agent_execution_channel_name),
            NotificationManager.IMPORTANCE_LOW,
        ).apply {
            description = getString(R.string.agent_execution_channel_description)
        }
        manager.createNotificationChannel(channel)
    }

    private fun promoteForeground(includeMediaProjection: Boolean) {
        val notification = buildNotification()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            var typeMask = ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
            if (includeMediaProjection) {
                typeMask = typeMask or ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION
            }
            startForeground(NOTIFICATION_ID, notification, typeMask)
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    private fun buildNotification(): Notification {
        val runtime = ExecutorRuntimeStore.snapshot()
        val openIntent = PendingIntent.getActivity(
            this,
            1001,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val stopIntent = PendingIntent.getService(
            this,
            1002,
            Intent(this, AgentExecutionService::class.java).setAction(ACTION_STOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )

        val contentText = if (runtime.captureActive) {
            if (runtime.operatorTakeoverActive) {
                "当前在工作台前台，仅维持设备心跳，任务画面已冻结。"
            } else if (runtime.automationEnabled) {
                if (runtime.clickAutomationEnabled) {
                    "正在推帧，安全动作与白名单点击均已允许。"
                } else {
                    "正在推帧，且只允许执行 back/scroll 等受控安全动作。"
                }
            } else {
                "正在向后端推送截图帧，当前仅展示建议动作。"
            }
        } else {
            "执行器底座已启动，尚未开始录屏推帧。"
        }

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .setContentTitle("获客执行器已启动")
            .setContentText(contentText)
            .setOngoing(true)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .setContentIntent(openIntent)
            .addAction(0, "停止", stopIntent)
            .build()
    }

    private fun handleStartCapture(intent: Intent) {
        val resultCode = intent.getIntExtra(EXTRA_CAPTURE_RESULT_CODE, Activity.RESULT_CANCELED)
        val projectionData = readProjectionData(intent)
        val baseUrl = intent.getStringExtra(EXTRA_BASE_URL)?.trim().orEmpty()

        if (resultCode != Activity.RESULT_OK || projectionData == null) {
            ExecutorRuntimeStore.setLastError("录屏授权未完成。")
            return
        }
        if (baseUrl.isBlank()) {
            ExecutorRuntimeStore.setLastError("服务地址为空，无法开始推帧。")
            return
        }

        currentBaseUrl = baseUrl
        startCapture(resultCode, projectionData)
    }

    private fun readProjectionData(intent: Intent): Intent? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_CAPTURE_DATA, Intent::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_CAPTURE_DATA)
        }
    }

    private fun startCapture(resultCode: Int, projectionData: Intent) {
        stopCaptureInternal(clearError = true)

        val projectionManager = getSystemService(MediaProjectionManager::class.java)
        val projection = projectionManager.getMediaProjection(resultCode, projectionData)
        if (projection == null) {
            ExecutorRuntimeStore.setLastError("无法建立录屏会话。")
            return
        }

        val metrics = resources.displayMetrics
        val width = metrics.widthPixels.coerceAtLeast(720)
        val height = metrics.heightPixels.coerceAtLeast(1280)
        val density = metrics.densityDpi

        val thread = HandlerThread("agent-projection-capture").apply { start() }
        val handler = Handler(thread.looper)
        val reader = ImageReader.newInstance(width, height, PixelFormat.RGBA_8888, 2)

        val callback = object : MediaProjection.Callback() {
            override fun onStop() {
                stopCaptureInternal(clearError = false)
                ExecutorRuntimeStore.setLastError("录屏会话已结束。")
            }
        }
        try {
            projection.registerCallback(callback, handler)
            val display = projection.createVirtualDisplay(
                "agent-executor-display",
                width,
                height,
                density,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                reader.surface,
                null,
                handler,
            )

            captureThread = thread
            captureHandler = handler
            imageReader = reader
            virtualDisplay = display
            mediaProjection = projection
            projectionCallback = callback

            reader.setOnImageAvailableListener({ availableReader ->
                processLatestImage(availableReader)
            }, handler)

            ExecutorRuntimeStore.setCaptureActive(true)
            ExecutorRuntimeStore.setLastError(null)
            ExecutorRuntimeStore.appendAuditEvent(
                kind = "capture",
                title = "录屏推帧已启动",
                detail = "MediaProjection 会话已建立。",
            )
            promoteForeground(includeMediaProjection = true)
        } catch (error: Throwable) {
            runCatching { reader.close() }
            runCatching { projection.unregisterCallback(callback) }
            runCatching { projection.stop() }
            runCatching { thread.quitSafely() }
            throw error
        }
    }

    private fun processLatestImage(reader: ImageReader) {
        val image = reader.acquireLatestImage() ?: return
        try {
            val now = SystemClock.elapsedRealtime()
            if (uploadInFlight || now - lastUploadElapsedMs < FRAME_UPLOAD_INTERVAL_MS) {
                return
            }

            val runtime = ExecutorRuntimeStore.snapshot()
            val observedPackage = runtime.lastObservedPackage ?: packageName
            val operatorTakeover = runtime.accessibilityConnected && observedPackage == packageName
            val baseUrl = currentBaseUrl
            if (baseUrl.isNullOrBlank()) {
                restoreHudAfterCleanCapture()
                ExecutorRuntimeStore.setLastError("服务地址为空，推帧已跳过。")
                return
            }

            if (operatorTakeover) {
                restoreHudAfterCleanCapture()
                lastUploadElapsedMs = now
                uploadInFlight = true
                ExecutorRuntimeStore.setOperatorTakeover(true)

                serviceScope.launch {
                    val sentAt = System.currentTimeMillis()
                    try {
                        val response = repository.heartbeat(
                            baseUrl = baseUrl,
                            request = DeviceHeartbeatRequest(
                                packageName = observedPackage,
                                activityName = "",
                                timestamp = sentAt / 1000.0,
                                deviceToken = deviceApiToken,
                            ),
                        )
                        ExecutorRuntimeStore.setCaptureActive(true)
                        ExecutorRuntimeStore.setCurrentSession(response.sessionId)
                        ExecutorRuntimeStore.setBackendRunState(
                            runEnabled = response.runEnabled,
                            awaitingStart = response.awaitingStart,
                        )
                        ExecutorRuntimeStore.setLastFrameUploadedAt(sentAt)
                        ExecutorRuntimeStore.setLastError(null)
                    } catch (error: Throwable) {
                        ExecutorRuntimeStore.setLastError(
                            repository.readableError(error, "设备心跳失败，请检查后端连接。"),
                        )
                    } finally {
                        uploadInFlight = false
                    }
                }
                return
            }

            if (!hudHiddenForCapture && runtime.overlayVisible) {
                hideHudForCleanCapture(now)
                return
            }
            if (hudHiddenForCapture && now - hudHiddenAtElapsedMs < HUD_HIDE_SETTLE_MS) {
                return
            }

            val encoded = encodeImage(image).also {
                restoreHudAfterCleanCapture()
            } ?: return
            lastUploadElapsedMs = now
            uploadInFlight = true
            ExecutorRuntimeStore.setOperatorTakeover(false)

            serviceScope.launch {
                val sentAt = System.currentTimeMillis()
                try {
                    val response = repository.analyze(
                        baseUrl = baseUrl,
                        request = AnalyzeRequest(
                            screenshotBase64 = encoded,
                            packageName = observedPackage,
                            activityName = "",
                            timestamp = sentAt / 1000.0,
                            deviceToken = deviceApiToken,
                        ),
                    )
                    ExecutorRuntimeStore.setCaptureActive(true)
                    ExecutorRuntimeStore.setLastFrameUploadedAt(sentAt)
                    ExecutorRuntimeStore.setLastTaskFrame(
                        timestampMs = sentAt,
                        packageName = observedPackage,
                    )
                    ExecutorRuntimeStore.setLatestSuggestedCommand(
                        action = response.action,
                        layer = response.actionLayer,
                        capability = response.actionCapability,
                        actionSource = response.actionSource,
                        x = response.x,
                        y = response.y,
                        details = response.details,
                        plannerRule = response.plannerRule,
                        screenType = response.screenType,
                        decisionReason = response.decisionReason,
                        decisionContext = response.decisionContext,
                        verificationHint = response.verificationHint,
                        verificationState = response.verificationState,
                        verificationSummary = response.verificationSummary,
                        requiresVisualAnalysis = response.requiresVisualAnalysis,
                        allowedActions = response.allowedActions,
                        allowedClickRules = response.allowedClickRules,
                    )
                    ExecutorRuntimeStore.setLastError(null)
                    AgentAccessibilityService.maybeExecuteSuggestedCommand(
                        action = response.action,
                        actionLayer = response.actionLayer,
                        capability = response.actionCapability,
                        x = response.x,
                        y = response.y,
                        startX = response.startX,
                        startY = response.startY,
                        endX = response.endX,
                        endY = response.endY,
                        duration = response.duration,
                        plannerRule = response.plannerRule,
                        details = response.details,
                        verificationHint = response.verificationHint,
                        allowedActions = response.allowedActions,
                        allowedClickRules = response.allowedClickRules,
                        expectedPackageName = observedPackage,
                    )
                    scheduleExecutionReport(
                        baseUrl = baseUrl,
                        command = response,
                        observedPackage = observedPackage,
                    )
                } catch (error: Throwable) {
                    ExecutorRuntimeStore.setLastError(
                        repository.readableError(error, "推帧失败，请检查后端连接。"),
                    )
                } finally {
                    uploadInFlight = false
                }
            }
        } finally {
            image.close()
        }
    }

    private fun toggleBackendTaskFromHud() {
        val baseUrl = currentBaseUrl
        if (baseUrl.isNullOrBlank()) {
            ExecutorRuntimeStore.setLastError("服务地址为空，无法切换任务。")
            return
        }

        val runtime = ExecutorRuntimeStore.snapshot()
        if (taskToggleInFlight) {
            return
        }
        taskToggleInFlight = true
        serviceScope.launch {
            try {
                val sentAt = System.currentTimeMillis()
                val request = DeviceHeartbeatRequest(
                    packageName = runtime.lastObservedPackage,
                    activityName = "",
                    timestamp = sentAt / 1000.0,
                    deviceToken = deviceApiToken,
                )
                val response = if (runtime.backendRunEnabled) {
                    repository.deviceStop(baseUrl, request)
                } else {
                    repository.deviceStart(baseUrl, request)
                }
                ExecutorRuntimeStore.setCurrentSession(response.sessionId)
                ExecutorRuntimeStore.setBackendRunState(
                    runEnabled = response.runEnabled,
                    awaitingStart = response.awaitingStart,
                )
                if (response.runEnabled) {
                    ExecutorRuntimeStore.setAutomationEnabled(true)
                    ExecutorRuntimeStore.setClickAutomationEnabled(true)
                } else {
                    ExecutorRuntimeStore.setClickAutomationEnabled(false)
                    ExecutorRuntimeStore.setAutomationEnabled(false)
                }
                ExecutorRuntimeStore.setLastError(null)
            } catch (error: Throwable) {
                ExecutorRuntimeStore.setLastError(
                    repository.readableError(error, "任务切换失败，请检查后端连接。"),
                )
            } finally {
                taskToggleInFlight = false
            }
        }
    }

    private fun scheduleExecutionReport(
        baseUrl: String,
        command: DeviceActionCommand,
        observedPackage: String,
    ) {
        if (command.action.isBlank() || command.action == "idle") {
            return
        }
        serviceScope.launch {
            delay(EXECUTION_REPORT_DELAY_MS)
            val runtime = ExecutorRuntimeStore.snapshot()
            val action = runtime.lastDecisionAction ?: command.action
            val outcome = runtime.lastDecisionOutcome ?: "unknown"
            val reason = runtime.lastDecisionReason
                ?: runtime.lastExecutedDetails
                ?: "No local execution decision was recorded."
            try {
                repository.executionReport(
                    baseUrl = baseUrl,
                    request = DeviceExecutionReportRequest(
                        action = action,
                        outcome = outcome,
                        reason = reason,
                        plannerRule = command.plannerRule,
                        packageName = observedPackage,
                        activityName = "",
                        x = command.x,
                        y = command.y,
                        startX = command.startX,
                        startY = command.startY,
                        endX = command.endX,
                        endY = command.endY,
                        timestamp = System.currentTimeMillis() / 1000.0,
                        deviceToken = deviceApiToken,
                    ),
                )
            } catch (error: Throwable) {
                ExecutorRuntimeStore.setLastError(
                    repository.readableError(error, "执行回执上报失败。"),
                )
            }
        }
    }

    private fun encodeImage(image: Image): String? {
        val plane = image.planes.firstOrNull() ?: return null
        val width = image.width
        val height = image.height
        val pixelStride = plane.pixelStride
        val rowStride = plane.rowStride
        val rowPadding = rowStride - pixelStride * width

        val bitmap = Bitmap.createBitmap(
            width + rowPadding / pixelStride,
            height,
            Bitmap.Config.ARGB_8888,
        )
        val buffer: ByteBuffer = plane.buffer
        bitmap.copyPixelsFromBuffer(buffer)

        val cropped = Bitmap.createBitmap(bitmap, 0, 0, width, height)
        bitmap.recycle()

        return ByteArrayOutputStream().use { stream ->
            cropped.compress(Bitmap.CompressFormat.JPEG, 72, stream)
            cropped.recycle()
            Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP)
        }
    }

    private fun stopCaptureInternal(clearError: Boolean) {
        val wasActive = ExecutorRuntimeStore.snapshot().captureActive
        restoreHudAfterCleanCapture()
        imageReader?.setOnImageAvailableListener(null, null)
        imageReader?.close()
        imageReader = null

        virtualDisplay?.release()
        virtualDisplay = null

        projectionCallback?.let { callback ->
            mediaProjection?.unregisterCallback(callback)
        }
        projectionCallback = null

        mediaProjection?.stop()
        mediaProjection = null

        captureThread?.quitSafely()
        captureThread = null
        captureHandler = null

        uploadInFlight = false
        ExecutorRuntimeStore.setCaptureActive(false)
        if (wasActive) {
            ExecutorRuntimeStore.appendAuditEvent(
                kind = "capture",
                title = "录屏推帧已停止",
            )
        }
        if (clearError) {
            ExecutorRuntimeStore.setLastError(null)
        }
    }

    private fun stopExecutor(reason: String) {
        ExecutorRuntimeStore.appendAuditEvent(
            kind = "service",
            title = reason,
        )
        stopCaptureInternal(clearError = false)
        ExecutorRuntimeStore.setAutomationEnabled(false)
        ExecutorRuntimeStore.setClickAutomationEnabled(false)
        AgentAccessibilityService.resetExecutionWindow()
        stopSelf()
    }

    companion object {
        private const val CHANNEL_ID = "agent_execution_channel"
        private const val NOTIFICATION_ID = 32001
        private const val ACTION_START = "com.codefield.tiktokauto.control.execution.START"
        private const val ACTION_STOP = "com.codefield.tiktokauto.control.execution.STOP"
        private const val ACTION_START_CAPTURE = "com.codefield.tiktokauto.control.execution.START_CAPTURE"
        private const val ACTION_STOP_CAPTURE = "com.codefield.tiktokauto.control.execution.STOP_CAPTURE"
        private const val EXTRA_CAPTURE_RESULT_CODE = "extra_capture_result_code"
        private const val EXTRA_CAPTURE_DATA = "extra_capture_data"
        private const val EXTRA_BASE_URL = "extra_base_url"
        private const val FRAME_UPLOAD_INTERVAL_MS = 1800L
        private const val EXECUTION_REPORT_DELAY_MS = 1200L
        private const val HUD_HIDE_SETTLE_MS = 120L
        private const val HUD_HIDE_MAX_MS = 900L

        fun start(context: Context) {
            val intent = Intent(context, AgentExecutionService::class.java).setAction(ACTION_START)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun startCapture(
            context: Context,
            resultCode: Int,
            projectionData: Intent,
            baseUrl: String,
        ) {
            val intent = Intent(context, AgentExecutionService::class.java)
                .setAction(ACTION_START_CAPTURE)
                .putExtra(EXTRA_CAPTURE_RESULT_CODE, resultCode)
                .putExtra(EXTRA_CAPTURE_DATA, projectionData)
                .putExtra(EXTRA_BASE_URL, baseUrl)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stop(context: Context) {
            val intent = Intent(context, AgentExecutionService::class.java).setAction(ACTION_STOP)
            context.startService(intent)
        }
    }
}
