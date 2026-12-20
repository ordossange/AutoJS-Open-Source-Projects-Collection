package com.samp.autotools;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.example.R;

import java.util.Locale;

/**
 * Automated fishing minigame controller.
 * Reads screen frames via ScreenCaptureService, analyzes fish vs green target bar via ImageDetection,
 * tracks vertical velocity, and performs adaptive hold/release control via AccessibilityController.
 */
public class FishingService extends Service {

    private static final String TAG = "FishingService";
    private static final String CHANNEL_ID = "samp_autox_worker_channel";
    private static final int NOTIFICATION_ID = 1002;

    public static final String ACTION_START = "com.samp.autotools.action.START_FISHING";
    public static final String ACTION_STOP = "com.samp.autotools.action.STOP_FISHING";

    private HandlerThread workerThread;
    private Handler workerHandler;
    private volatile boolean loopActive = false;

    private int visibleConfirmFrames = 0;
    private int missingFrames = 0;
    private long minigameStartTimeMs = 0L;

    private float lastFishY = 0.5f;
    private long lastFrameTimestampMs = 0L;
    private boolean hasPreviousFishSample = false;

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        workerThread = new HandlerThread("SampAutoXFishingLoop");
        workerThread.start();
        workerHandler = new Handler(workerThread.getLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : ACTION_START;
        if (ACTION_STOP.equals(action)) {
            stopFishingLoop();
            stopSelf();
            return START_NOT_STICKY;
        }

        startForegroundSafely();

        GameStateManager state = GameStateManager.getInstance();
        if (!state.areRequiredPermissionsGranted(this)) {
            state.reportError(getString(R.string.err_missing_permissions));
            stopSelf();
            return START_NOT_STICKY;
        }

        AccessibilityController controller = AccessibilityController.getInstance();
        if (controller != null) {
            controller.resetCancellation();
        }

        resetTrackingState();
        state.startSession(GameStateManager.Mode.FISHING, getString(R.string.status_fishing_searching));
        loopActive = true;
        workerHandler.removeCallbacks(fishingTickRunnable);
        workerHandler.post(fishingTickRunnable);
        return START_STICKY;
    }

    private void startForegroundSafely() {
        Intent openApp = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this, 10, openApp, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("SA-MP AutoX - Auto Fishing")
                .setContentText("กำลังตรวจจับและควบคุมมินิเกมตกปลา")
                .setSmallIcon(R.drawable.ic_fishing)
                .setOngoing(true)
                .setContentIntent(contentIntent)
                .build();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private void resetTrackingState() {
        visibleConfirmFrames = 0;
        missingFrames = 0;
        minigameStartTimeMs = 0L;
        lastFishY = 0.5f;
        lastFrameTimestampMs = 0L;
        hasPreviousFishSample = false;
    }

    private final Runnable fishingTickRunnable = new Runnable() {
        @Override
        public void run() {
            GameStateManager state = GameStateManager.getInstance();
            if (!loopActive || !state.isRunning() || state.getSelectedMode() != GameStateManager.Mode.FISHING) {
                releaseTouchSafely();
                return;
            }

            if (!state.isScreenCaptureActive() || !AccessibilityController.isServiceEnabled()) {
                releaseTouchSafely();
                state.triggerEmergencyStop("ขาดสิทธิ์จับภาพหน้าจอหรือ Accessibility ระหว่างตกปลา");
                stopSelf();
                return;
            }

            ScreenCaptureService captureService = ScreenCaptureService.getInstance();
            if (captureService == null) {
                releaseTouchSafely();
                state.reportError("บริการจับภาพหน้าจอหยุดทำงาน");
                stopSelf();
                return;
            }

            Bitmap frame = null;
            long nextDelayMs = state.getFishingScanIntervalMs();
            try {
                frame = captureService.captureLatestFrame();
                if (frame != null) {
                    ImageDetection.FishingAnalysisResult result =
                            ImageDetection.analyzeFishingFrame(frame, state);
                    nextDelayMs = processFishingAnalysis(result, state, captureService);
                }
            } catch (Exception e) {
                Log.e(TAG, "Fishing loop error", e);
                releaseTouchSafely();
                state.reportError("Auto Fishing Error: " + e.getMessage());
                stopSelf();
                return;
            } finally {
                if (frame != null && !frame.isRecycled()) {
                    frame.recycle();
                }
            }

            if (loopActive && state.isRunning()) {
                workerHandler.postDelayed(this, nextDelayMs);
            }
        }
    };

    private long processFishingAnalysis(
            ImageDetection.FishingAnalysisResult result,
            GameStateManager state,
            ScreenCaptureService captureService
    ) {
        GameStateManager.EngineState currentEngineState = state.getEngineState();
        long now = System.currentTimeMillis();

        if (currentEngineState == GameStateManager.EngineState.WAITING_MINIGAME
                || currentEngineState == GameStateManager.EngineState.FISHING_CAUGHT) {
            if (result.minigameVisible) {
                visibleConfirmFrames++;
                if (visibleConfirmFrames >= 2) {
                    minigameStartTimeMs = now;
                    missingFrames = 0;
                    hasPreviousFishSample = false;
                    state.updateProgress(
                            GameStateManager.EngineState.FISHING_ACTIVE,
                            getString(R.string.status_fishing_playing),
                            "ตรวจพบมินิเกม! เริ่มควบคุมแท่งตกปลา"
                    );
                }
            } else {
                visibleConfirmFrames = 0;
                state.updateProgress(
                        GameStateManager.EngineState.WAITING_MINIGAME,
                        getString(R.string.status_fishing_searching),
                        "กำลังสแกนหาแถบตกปลาสีเขียว..."
                );
            }
            return state.getFishingScanIntervalMs();
        }

        // Currently in FISHING_ACTIVE
        if (!result.minigameVisible) {
            missingFrames++;
            releaseTouchSafely();
            // Confirm minigame ended (5 consecutive missing frames after >= 1.2s active play)
            if (missingFrames >= 5 && (now - minigameStartTimeMs) >= 1200L) {
                state.incrementCycle();
                resetTrackingState();
                state.updateProgress(
                        GameStateManager.EngineState.FISHING_CAUGHT,
                        getString(R.string.status_fishing_caught),
                        "จบรอบที่ #" + state.getCycleCount() + " รอรอบถัดไป..."
                );
                return 900L;
            }
            return state.getFishingScanIntervalMs();
        }

        missingFrames = 0;
        float fishY = result.fishCenterY;
        float velocityY = 0f;
        if (hasPreviousFishSample && lastFrameTimestampMs > 0L) {
            float dtSec = Math.max(0.02f, (now - lastFrameTimestampMs) / 1000f);
            velocityY = (fishY - lastFishY) / dtSec;
        }
        lastFishY = fishY;
        lastFrameTimestampMs = now;
        hasPreviousFishSample = true;

        // Predict fish vertical position 75ms ahead to compensate for touch latency
        float predictedFishY = Math.max(0f, Math.min(1f, fishY + velocityY * 0.075f));
        float error = predictedFishY - result.targetCenterY; // < 0 means fish is above target center
        float deadband = state.getFishingSensitivity();

        boolean shouldHold;
        if (state.getFishingControlDirection() == GameStateManager.FishingControlDirection.HOLD_MOVES_UP) {
            // Hold moves bar/fish UP (toward smaller Y) when fish is above target
            shouldHold = error < -deadband;
        } else {
            // Inverted mode: Hold moves bar/fish DOWN (toward larger Y) when fish is below target
            shouldHold = error > deadband;
        }

        AccessibilityController controller = AccessibilityController.getInstance();
        String actionLabel;
        if (controller != null) {
            float tapX = state.getFishingTapXRatio() * captureService.getCaptureWidth();
            float tapY = state.getFishingTapYRatio() * captureService.getCaptureHeight();

            if (shouldHold) {
                float distanceFactor = Math.min(2.0f, Math.max(0.65f, Math.abs(error) / Math.max(0.02f, deadband * 2.5f)));
                long adaptiveHoldMs = Math.round(state.getFishingHoldDurationMs() * distanceFactor);
                controller.holdTouch(tapX, tapY, adaptiveHoldMs);
                actionLabel = "HOLD (" + adaptiveHoldMs + "ms)";
            } else {
                controller.releaseTouch();
                actionLabel = Math.abs(error) <= deadband ? "LOCKED" : "RELEASE";
            }
        } else {
            actionLabel = "NO_ACCESS";
        }

        String telemetry = String.format(
                Locale.US,
                "Fish: %.2f | Target: %.2f..%.2f | vY: %+.2f | %s",
                fishY, result.targetTopY, result.targetBottomY, velocityY, actionLabel
        );
        state.updateProgress(
                GameStateManager.EngineState.FISHING_ACTIVE,
                getString(R.string.status_fishing_playing),
                telemetry
        );
        return state.getFishingScanIntervalMs();
    }

    private void releaseTouchSafely() {
        AccessibilityController controller = AccessibilityController.getInstance();
        if (controller != null) {
            controller.releaseTouch();
        }
    }

    private void stopFishingLoop() {
        loopActive = false;
        if (workerHandler != null) {
            workerHandler.removeCallbacks(fishingTickRunnable);
        }
        releaseTouchSafely();
    }

    @Override
    public void onDestroy() {
        stopFishingLoop();
        if (workerThread != null) {
            workerThread.quitSafely();
            workerThread = null;
        }
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "SA-MP AutoX Worker",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }
}
