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
 * Automated mining controller.
 * Presses N once per cycle, locks out duplicate presses during the ~9-second mining animation,
 * detects completion notification and ore color (Green/Purple/Red), and halts at 60 ores.
 */
public class MiningService extends Service {

    private static final String TAG = "MiningService";
    private static final String CHANNEL_ID = "samp_autox_worker_channel";
    private static final int NOTIFICATION_ID = 1003;

    public static final String ACTION_START = "com.samp.autotools.action.START_MINING";
    public static final String ACTION_STOP = "com.samp.autotools.action.STOP_MINING";

    private HandlerThread workerThread;
    private Handler workerHandler;
    private volatile boolean loopActive = false;

    private long waitEndTimeMs = 0L;
    private boolean pressInFlight = false;
    private ImageDetection.OreColorStats baselineSnapshot = null;

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        workerThread = new HandlerThread("SampAutoXMiningLoop");
        workerThread.start();
        workerHandler = new Handler(workerThread.getLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : ACTION_START;
        if (ACTION_STOP.equals(action)) {
            stopMiningLoop();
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

        pressInFlight = false;
        waitEndTimeMs = 0L;
        state.startSession(GameStateManager.Mode.MINING, getString(R.string.status_mining_pressing));
        loopActive = true;
        workerHandler.removeCallbacks(miningTickRunnable);
        workerHandler.post(miningTickRunnable);
        return START_STICKY;
    }

    private void startForegroundSafely() {
        Intent openApp = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this, 11, openApp, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("SA-MP AutoX - Auto Mining")
                .setContentText("กำลังขุดแร่และตรวจจับชนิดแร่อัตโนมัติ")
                .setSmallIcon(R.drawable.ic_mining)
                .setOngoing(true)
                .setContentIntent(contentIntent)
                .build();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private final Runnable miningTickRunnable = new Runnable() {
        @Override
        public void run() {
            GameStateManager state = GameStateManager.getInstance();
            if (!loopActive || !state.isRunning() || state.getSelectedMode() != GameStateManager.Mode.MINING) {
                return;
            }

            if (!state.isScreenCaptureActive() || !AccessibilityController.isServiceEnabled()) {
                state.triggerEmergencyStop("ขาดสิทธิ์จับภาพหน้าจอหรือ Accessibility ระหว่างขุดแร่");
                stopSelf();
                return;
            }

            ScreenCaptureService captureService = ScreenCaptureService.getInstance();
            AccessibilityController controller = AccessibilityController.getInstance();
            if (captureService == null || controller == null) {
                state.reportError("บริการควบคุมหรือจับภาพหน้าจอไม่พร้อมใช้งาน");
                stopSelf();
                return;
            }

            try {
                GameStateManager.EngineState engineState = state.getEngineState();

                if (engineState == GameStateManager.EngineState.MINING_PRESSING) {
                    if (!pressInFlight) {
                        pressInFlight = true;
                        float btnX = state.getMiningButtonXRatio() * captureService.getCaptureWidth();
                        float btnY = state.getMiningButtonYRatio() * captureService.getCaptureHeight();

                        state.updateProgress(
                                GameStateManager.EngineState.MINING_PRESSING,
                                getString(R.string.status_mining_pressing),
                                String.format(Locale.US, "กดปุ่ม N ที่ (%.0f, %.0f)", btnX, btnY)
                        );

                        boolean dispatched = controller.performTap(btnX, btnY, 90L, 2500L, success -> {
                            pressInFlight = false;
                            if (!loopActive || !state.isRunning()) {
                                return;
                            }
                            if (success) {
                                baselineSnapshot = null;
                                waitEndTimeMs = System.currentTimeMillis() + state.getMiningWaitDurationMs();
                                state.setMiningRemainingMs(state.getMiningWaitDurationMs());
                                state.updateProgress(
                                        GameStateManager.EngineState.MINING_WAIT,
                                        getString(R.string.status_mining_digging),
                                        "เริ่มขุดแร่ (ล็อกการกดปุ่ม N)"
                                );
                            }
                        });
                        if (!dispatched) {
                            pressInFlight = false;
                        }
                    }
                    scheduleNext(250L);
                    return;
                }

                if (engineState == GameStateManager.EngineState.MINING_WAIT) {
                    if (baselineSnapshot == null) {
                        Bitmap baseFrame = captureService.captureLatestFrame();
                        if (baseFrame != null) {
                            try {
                                baselineSnapshot = ImageDetection.captureMiningColorSnapshot(baseFrame);
                            } finally {
                                if (!baseFrame.isRecycled()) {
                                    baseFrame.recycle();
                                }
                            }
                        }
                    }
                    long remaining = Math.max(0L, waitEndTimeMs - System.currentTimeMillis());
                    state.setMiningRemainingMs(remaining);
                    if (remaining > 0L) {
                        state.updateProgress(
                                GameStateManager.EngineState.MINING_WAIT,
                                getString(R.string.status_mining_digging),
                                String.format(Locale.US, "กำลังขุดแร่... เหลือ %.1f วินาที", remaining / 1000f)
                        );
                        scheduleNext(250L);
                    } else {
                        state.updateProgress(
                                GameStateManager.EngineState.MINING_DETECTING,
                                getString(R.string.status_mining_checking),
                                "กำลังอ่านแจ้งเตือนและตรวจจับสีแร่..."
                        );
                        scheduleNext(150L);
                    }
                    return;
                }

                if (engineState == GameStateManager.EngineState.MINING_DETECTING) {
                    GameStateManager.OreType detectedOre = detectOreAcrossBurst(captureService, state);
                    state.incrementCycle();

                    if (detectedOre != GameStateManager.OreType.NONE) {
                        boolean limitReached = state.recordOreAndCheckLimit(detectedOre);
                        if (limitReached) {
                            stopMiningLoop();
                            stopSelf();
                            return;
                        }
                        state.updateProgress(
                                GameStateManager.EngineState.MINING_PRESSING,
                                "ได้รับแร่: " + formatOreName(detectedOre) + " | เริ่มรอบใหม่",
                                "รอบที่ #" + state.getCycleCount() + " -> " + formatOreName(detectedOre)
                        );
                    } else {
                        state.updateProgress(
                                GameStateManager.EngineState.MINING_PRESSING,
                                "ขุดเสร็จแล้ว (ไม่พบข้อความสีแร่) | เริ่มรอบใหม่",
                                "รอบที่ #" + state.getCycleCount() + " เสร็จสิ้น"
                        );
                    }
                    scheduleNext(650L);
                }
            } catch (Exception e) {
                Log.e(TAG, "Mining loop error", e);
                state.reportError("Auto Mining Error: " + e.getMessage());
                stopSelf();
            }
        }
    };

    private GameStateManager.OreType detectOreAcrossBurst(
            ScreenCaptureService captureService,
            GameStateManager state
    ) {
        for (int attempt = 0; attempt < 3; attempt++) {
            if (!loopActive || !state.isRunning()) {
                return GameStateManager.OreType.NONE;
            }
            Bitmap frame = null;
            try {
                frame = captureService.captureLatestFrame();
                if (frame != null) {
                    ImageDetection.MiningAnalysisResult result =
                            ImageDetection.analyzeMiningNotificationWithBaseline(
                                    frame,
                                    baselineSnapshot,
                                    state.getMiningDetectionSensitivity()
                            );
                    if (result.detectedOre != GameStateManager.OreType.NONE) {
                        return result.detectedOre;
                    }
                }
            } finally {
                if (frame != null && !frame.isRecycled()) {
                    frame.recycle();
                }
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException ignored) {
                break;
            }
        }
        return GameStateManager.OreType.NONE;
    }

    private String formatOreName(GameStateManager.OreType ore) {
        switch (ore) {
            case GREEN:
                return "สีเขียว";
            case PURPLE:
                return "สีม่วง";
            case RED:
                return "สีแดง";
            default:
                return "-";
        }
    }

    private void scheduleNext(long delayMs) {
        if (loopActive && GameStateManager.getInstance().isRunning()) {
            workerHandler.postDelayed(miningTickRunnable, delayMs);
        }
    }

    private void stopMiningLoop() {
        loopActive = false;
        pressInFlight = false;
        if (workerHandler != null) {
            workerHandler.removeCallbacks(miningTickRunnable);
        }
    }

    @Override
    public void onDestroy() {
        stopMiningLoop();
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
