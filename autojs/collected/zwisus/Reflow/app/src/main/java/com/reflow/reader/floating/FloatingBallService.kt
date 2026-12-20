package com.reflow.reader.floating

import android.annotation.SuppressLint
import android.animation.ValueAnimator
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.IBinder
import android.provider.Settings
import android.util.DisplayMetrics
import android.util.Log
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.reflow.reader.MainActivity
import com.reflow.reader.R
import com.reflow.reader.data.AppPreferences
import kotlin.math.hypot
import kotlin.math.roundToInt

/**
 * The native replacement for the AutoJS floaty window: one slim, draggable pill
 * that magnetically parks on the nearest screen edge and re-opens Reflow on tap.
 */
class FloatingBallService : Service() {
    private lateinit var windowManager: WindowManager
    private lateinit var prefs: AppPreferences
    private var dockView: View? = null
    private var dockParams: WindowManager.LayoutParams? = null
    private var dockAnimation: ValueAnimator? = null
    private var isForeground = false
    private var screenWidth = 0
    private var screenHeight = 0

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        prefs = AppPreferences(this)
        isRunning = true
        ensureChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PREPARE -> {
                // We were started with startForegroundService from the foreground
                // Activity. Honour the contract, then get out of the way while the
                // user is still inside Reflow.
                promoteToForeground()
                hideDock()
                demoteFromForeground()
            }

            ACTION_SHOW -> {
                if (!Settings.canDrawOverlays(this) || !prefs.isFloatyEnabled()) {
                    hideDock()
                    stopSelf()
                    return START_NOT_STICKY
                }
                promoteToForeground()
                showDock()
                Log.d(TAG, "dock shown")
            }

            ACTION_HIDE -> {
                hideDock()
                demoteFromForeground()
            }

            else -> {
                if (!prefs.isFloatyEnabled() || !Settings.canDrawOverlays(this)) stopSelf()
            }
        }
        return START_NOT_STICKY
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        if (dockView != null) {
            hideDock()
            showDock()
        }
    }

    private fun promoteToForeground() {
        if (isForeground) return
        val notification = buildNotification()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE,
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
        isForeground = true
    }

    private fun demoteFromForeground() {
        if (!isForeground) return
        stopForeground(STOP_FOREGROUND_REMOVE)
        isForeground = false
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun showDock() {
        if (dockView != null) return
        if (!Settings.canDrawOverlays(this)) {
            stopSelf()
            return
        }
        updateScreenBounds()
        val width = dp(44)
        val height = dp(88)
        val maxY = (screenHeight - height).coerceAtLeast(0)
        val savedY = prefs.loadDockY()
        val initialY = if (savedY < 0) ((screenHeight - height) / 2) else savedY.coerceIn(0, maxY)
        val params = WindowManager.LayoutParams(
            width,
            height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = if (prefs.loadDockRight()) (screenWidth - width).coerceAtLeast(0) else 0
            y = initialY
        }

        val root = FrameLayout(this)
        val pill = FrameLayout(this).apply {
            layoutParams = FrameLayout.LayoutParams(dp(36), dp(76), Gravity.CENTER)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.argb(247, 34, 84, 72), Color.argb(247, 16, 51, 44)),
            ).apply {
                cornerRadius = dp(19).toFloat()
                setStroke(dp(1).coerceAtLeast(1), Color.argb(56, 255, 245, 225))
            }
            elevation = dp(5).toFloat()
        }
        val mark = ImageView(this).apply {
            setImageResource(R.drawable.ic_flow_mark)
            setColorFilter(Color.rgb(255, 244, 221))
            layoutParams = FrameLayout.LayoutParams(dp(24), dp(24), Gravity.CENTER)
            contentDescription = "打开 Reflow"
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES
        }
        pill.addView(mark)
        root.addView(pill)

        val touchSlop = ViewConfiguration.get(this).scaledTouchSlop
        var downRawX = 0f
        var downRawY = 0f
        var startX = 0
        var startY = 0
        var downTime = 0L
        var moved = false

        root.setOnTouchListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    dockAnimation?.cancel()
                    downRawX = event.rawX
                    downRawY = event.rawY
                    startX = params.x
                    startY = params.y
                    downTime = event.eventTime
                    moved = false
                    true
                }

                MotionEvent.ACTION_MOVE -> {
                    val dx = event.rawX - downRawX
                    val dy = event.rawY - downRawY
                    if (!moved && hypot(dx.toDouble(), dy.toDouble()) > touchSlop) moved = true
                    if (moved) {
                        params.x = (startX + dx).roundToInt().coerceIn(0, (screenWidth - width).coerceAtLeast(0))
                        params.y = (startY + dy).roundToInt().coerceIn(0, maxY)
                        runCatching { windowManager.updateViewLayout(root, params) }
                    }
                    true
                }

                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    val isTap = !moved &&
                        event.actionMasked == MotionEvent.ACTION_UP &&
                        event.eventTime - downTime < 350
                    if (isTap) {
                        root.performClick()
                    } else {
                        snapToNearestEdge(root, params, event.rawX >= screenWidth / 2f)
                    }
                    true
                }

                else -> false
            }
        }
        root.setOnClickListener { launchReflow() }

        runCatching {
            windowManager.addView(root, params)
            dockView = root
            dockParams = params
        }.onFailure {
            Log.w(TAG, "Unable to add floating dock", it)
            hideDock()
            stopSelf()
        }
    }

    private fun snapToNearestEdge(
        root: View,
        params: WindowManager.LayoutParams,
        wantsRight: Boolean,
    ) {
        val targetX = if (wantsRight) (screenWidth - params.width).coerceAtLeast(0) else 0
        val targetSide = wantsRight
        prefs.saveDockRight(targetSide)
        prefs.saveDockY(params.y)
        dockAnimation?.cancel()
        dockAnimation = ValueAnimator.ofInt(params.x, targetX).apply {
            duration = 190L
            interpolator = DecelerateInterpolator()
            addUpdateListener { animator ->
                params.x = animator.animatedValue as Int
                runCatching { windowManager.updateViewLayout(root, params) }
            }
            start()
        }
    }

    private fun updateScreenBounds() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val bounds = windowManager.currentWindowMetrics.bounds
            screenWidth = bounds.width()
            screenHeight = bounds.height()
        } else {
            val metrics = DisplayMetrics()
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay.getRealMetrics(metrics)
            screenWidth = metrics.widthPixels
            screenHeight = metrics.heightPixels
        }
    }

    private fun hideDock() {
        dockAnimation?.cancel()
        dockAnimation = null
        val view = dockView
        dockView = null
        dockParams = null
        if (view != null) {
            runCatching { windowManager.removeViewImmediate(view) }
                .onFailure { Log.w(TAG, "Unable to remove floating dock", it) }
        }
    }

    private fun launchReflow() {
        val intent = packageManager.getLaunchIntentForPackage(packageName)?.apply {
            addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP or
                    Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            )
        } ?: return
        runCatching { startActivity(intent) }
            .onFailure { Log.w(TAG, "Unable to open Reflow from dock", it) }
    }

    override fun onDestroy() {
        hideDock()
        isForeground = false
        isRunning = false
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun ensureChannel() {
        val manager = getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            "后台悬浮条",
            NotificationManager.IMPORTANCE_LOW,
        ).apply {
            description = "离开 Reflow 后在屏幕边缘保留一个返回入口"
            setShowBadge(false)
        }
        manager.createNotificationChannel(channel)
    }

    private fun buildNotification(): android.app.Notification {
        ensureChannel()
        val launchIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_SINGLE_TOP or
                Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        }
        val pendingIntent = PendingIntent.getActivity(
            this,
            20,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setColor(Color.rgb(31, 90, 75))
            .setContentTitle("后台悬浮条已开启")
            .setContentText("离开 Reflow 后，点按屏幕边缘的悬浮条即可返回")
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setShowWhen(false)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .build()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density + 0.5f).toInt().coerceAtLeast(1)

    companion object {
        private const val TAG = "ReflowFloaty"
        private const val CHANNEL_ID = "reflow_floating_dock"
        private const val NOTIFICATION_ID = 4102
        private const val ACTION_PREPARE = "com.reflow.reader.floating.PREPARE"
        private const val ACTION_SHOW = "com.reflow.reader.floating.SHOW"
        private const val ACTION_HIDE = "com.reflow.reader.floating.HIDE"

        @Volatile
        var isRunning: Boolean = false
            private set

        /** Called from Activity.onStart, while the app is in the foreground. */
        fun onAppForeground(context: Context) {
            val prefs = AppPreferences(context)
            if (!prefs.isFloatyEnabled() || !Settings.canDrawOverlays(context)) {
                if (isRunning) stop(context)
                return
            }
            if (isRunning) {
                hide(context)
            } else {
                prepare(context)
            }
        }

        /** Called from Activity.onStop when the app goes to the background. */
        fun onAppBackground(context: Context) {
            val prefs = AppPreferences(context)
            if (!prefs.isFloatyEnabled() || !Settings.canDrawOverlays(context)) {
                if (isRunning) stop(context)
                return
            }
            show(context)
        }

        fun prepare(context: Context) {
            val intent = Intent(context, FloatingBallService::class.java).setAction(ACTION_PREPARE)
            runCatching { ContextCompat.startForegroundService(context, intent) }
        }

        fun show(context: Context) {
            val intent = Intent(context, FloatingBallService::class.java).setAction(ACTION_SHOW)
            runCatching {
                if (isRunning) context.startService(intent)
                else ContextCompat.startForegroundService(context, intent)
            }
        }

        fun hide(context: Context) {
            if (!isRunning) return
            val intent = Intent(context, FloatingBallService::class.java).setAction(ACTION_HIDE)
            runCatching { context.startService(intent) }
        }

        fun stop(context: Context) {
            if (!isRunning) return
            runCatching { context.stopService(Intent(context, FloatingBallService::class.java)) }
        }
    }
}
