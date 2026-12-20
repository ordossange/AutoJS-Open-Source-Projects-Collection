package com.samp.autotools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

import java.util.concurrent.CopyOnWriteArraySet;

/**
 * Centralized thread-safe state, safety interlock, and settings manager for SA-MP AutoX.
 */
public class GameStateManager {

    private static final String PREFS_NAME = "samp_autox_prefs";

    private static final String KEY_FISHING_DIR = "fishing_direction";
    private static final String KEY_FISHING_SENSITIVITY = "fishing_sensitivity";
    private static final String KEY_FISHING_HOLD_MS = "fishing_hold_ms";
    private static final String KEY_FISHING_SCAN_MS = "fishing_scan_ms";
    private static final String KEY_FISHING_TAP_X = "fishing_tap_x";
    private static final String KEY_FISHING_TAP_Y = "fishing_tap_y";
    private static final String KEY_FISHING_ROI_L = "fishing_roi_l";
    private static final String KEY_FISHING_ROI_T = "fishing_roi_t";
    private static final String KEY_FISHING_ROI_R = "fishing_roi_r";
    private static final String KEY_FISHING_ROI_B = "fishing_roi_b";

    private static final String KEY_MINING_WAIT_MS = "mining_wait_ms";
    private static final String KEY_MINING_BTN_X = "mining_btn_x";
    private static final String KEY_MINING_BTN_Y = "mining_btn_y";
    private static final String KEY_MINING_ORE_LIMIT = "mining_ore_limit";
    private static final String KEY_MINING_SENSITIVITY = "mining_sensitivity";

    public enum Mode {
        NONE,
        FISHING,
        MINING
    }

    public enum EngineState {
        IDLE,
        WAITING_MINIGAME,
        FISHING_ACTIVE,
        FISHING_CAUGHT,
        MINING_PRESSING,
        MINING_WAIT,
        MINING_DETECTING,
        STOPPED,
        ERROR
    }

    public enum FishingControlDirection {
        HOLD_MOVES_UP,
        HOLD_MOVES_DOWN
    }

    public enum OreType {
        NONE,
        GREEN,
        PURPLE,
        RED
    }

    public interface StateListener {
        void onStateChanged(GameStateManager manager);
    }

    private static volatile GameStateManager instance;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArraySet<StateListener> listeners = new CopyOnWriteArraySet<>();

    // Live runtime state
    private volatile Mode selectedMode = Mode.FISHING;
    private volatile EngineState engineState = EngineState.IDLE;
    private volatile boolean running = false;
    private volatile boolean screenCaptureActive = false;
    private volatile boolean accessibilityConnected = false;
    private volatile boolean overlayActive = false;

    private volatile int cycleCount = 0;
    private volatile int greenOreCount = 0;
    private volatile int purpleOreCount = 0;
    private volatile int redOreCount = 0;
    private volatile long miningRemainingMs = 0L;

    private volatile String statusMessage = "พร้อมทำงาน (IDLE)";
    private volatile String lastTelemetry = "รอเริ่มระบบ";
    private volatile String lastError = "";

    // Configurable parameters
    private volatile FishingControlDirection fishingControlDirection = FishingControlDirection.HOLD_MOVES_UP;
    private volatile float fishingSensitivity = 0.035f; // normalized deadband (0.01 .. 0.15)
    private volatile int fishingHoldDurationMs = 120;    // 50 .. 300 ms
    private volatile int fishingScanIntervalMs = 65;     // 40 .. 200 ms
    private volatile float fishingTapXRatio = 0.82f;
    private volatile float fishingTapYRatio = 0.76f;
    private volatile float fishingRoiLeft = 0.65f;
    private volatile float fishingRoiTop = 0.16f;
    private volatile float fishingRoiRight = 0.94f;
    private volatile float fishingRoiBottom = 0.84f;

    private volatile long miningWaitDurationMs = 9000L;
    private volatile float miningButtonXRatio = 0.88f;
    private volatile float miningButtonYRatio = 0.42f;
    private volatile int miningOreLimit = 60;
    private volatile float miningDetectionSensitivity = 0.60f;

    private Runnable emergencyStopHook;

    private GameStateManager() {}

    public static GameStateManager getInstance() {
        if (instance == null) {
            synchronized (GameStateManager.class) {
                if (instance == null) {
                    instance = new GameStateManager();
                }
            }
        }
        return instance;
    }

    public void loadSettings(Context context) {
        SharedPreferences prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String dirName = prefs.getString(KEY_FISHING_DIR, FishingControlDirection.HOLD_MOVES_UP.name());
        try {
            fishingControlDirection = FishingControlDirection.valueOf(dirName);
        } catch (IllegalArgumentException ignored) {
            fishingControlDirection = FishingControlDirection.HOLD_MOVES_UP;
        }
        fishingSensitivity = clampFloat(prefs.getFloat(KEY_FISHING_SENSITIVITY, 0.035f), 0.01f, 0.15f);
        fishingHoldDurationMs = clampInt(prefs.getInt(KEY_FISHING_HOLD_MS, 120), 45, 350);
        fishingScanIntervalMs = clampInt(prefs.getInt(KEY_FISHING_SCAN_MS, 65), 35, 250);
        fishingTapXRatio = clampFloat(prefs.getFloat(KEY_FISHING_TAP_X, 0.82f), 0.05f, 0.95f);
        fishingTapYRatio = clampFloat(prefs.getFloat(KEY_FISHING_TAP_Y, 0.76f), 0.05f, 0.95f);
        fishingRoiLeft = clampFloat(prefs.getFloat(KEY_FISHING_ROI_L, 0.65f), 0.0f, 0.85f);
        fishingRoiTop = clampFloat(prefs.getFloat(KEY_FISHING_ROI_T, 0.16f), 0.0f, 0.70f);
        fishingRoiRight = clampFloat(prefs.getFloat(KEY_FISHING_ROI_R, 0.94f), 0.15f, 1.0f);
        fishingRoiBottom = clampFloat(prefs.getFloat(KEY_FISHING_ROI_B, 0.84f), 0.20f, 1.0f);

        miningWaitDurationMs = clampLong(prefs.getLong(KEY_MINING_WAIT_MS, 9000L), 4000L, 20000L);
        miningButtonXRatio = clampFloat(prefs.getFloat(KEY_MINING_BTN_X, 0.88f), 0.05f, 0.95f);
        miningButtonYRatio = clampFloat(prefs.getFloat(KEY_MINING_BTN_Y, 0.42f), 0.05f, 0.95f);
        miningOreLimit = clampInt(prefs.getInt(KEY_MINING_ORE_LIMIT, 60), 1, 999);
        miningDetectionSensitivity = clampFloat(prefs.getFloat(KEY_MINING_SENSITIVITY, 0.60f), 0.25f, 0.95f);
    }

    public void saveSettings(Context context) {
        SharedPreferences prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putString(KEY_FISHING_DIR, fishingControlDirection.name())
                .putFloat(KEY_FISHING_SENSITIVITY, fishingSensitivity)
                .putInt(KEY_FISHING_HOLD_MS, fishingHoldDurationMs)
                .putInt(KEY_FISHING_SCAN_MS, fishingScanIntervalMs)
                .putFloat(KEY_FISHING_TAP_X, fishingTapXRatio)
                .putFloat(KEY_FISHING_TAP_Y, fishingTapYRatio)
                .putFloat(KEY_FISHING_ROI_L, fishingRoiLeft)
                .putFloat(KEY_FISHING_ROI_T, fishingRoiTop)
                .putFloat(KEY_FISHING_ROI_R, fishingRoiRight)
                .putFloat(KEY_FISHING_ROI_B, fishingRoiBottom)
                .putLong(KEY_MINING_WAIT_MS, miningWaitDurationMs)
                .putFloat(KEY_MINING_BTN_X, miningButtonXRatio)
                .putFloat(KEY_MINING_BTN_Y, miningButtonYRatio)
                .putInt(KEY_MINING_ORE_LIMIT, miningOreLimit)
                .putFloat(KEY_MINING_SENSITIVITY, miningDetectionSensitivity)
                .apply();
        notifyListeners();
    }

    public void addListener(StateListener listener) {
        listeners.add(listener);
    }

    public void removeListener(StateListener listener) {
        listeners.remove(listener);
    }

    public void setEmergencyStopHook(Runnable hook) {
        this.emergencyStopHook = hook;
    }

    public void notifyListeners() {
        mainHandler.post(() -> {
            for (StateListener listener : listeners) {
                listener.onStateChanged(this);
            }
        });
    }

    public boolean areRequiredPermissionsGranted(Context context) {
        boolean hasOverlay = Settings.canDrawOverlays(context);
        boolean hasAccessibility = AccessibilityController.isServiceEnabled();
        return hasOverlay && hasAccessibility && screenCaptureActive;
    }

    public synchronized void startSession(Mode mode, String message) {
        this.selectedMode = mode;
        this.running = true;
        this.lastError = "";
        this.engineState = (mode == Mode.FISHING)
                ? EngineState.WAITING_MINIGAME
                : EngineState.MINING_PRESSING;
        this.statusMessage = message;
        notifyListeners();
    }

    public synchronized void updateProgress(EngineState state, String status, String telemetry) {
        if (!running && state != EngineState.STOPPED && state != EngineState.ERROR && state != EngineState.IDLE) {
            return;
        }
        this.engineState = state;
        this.statusMessage = status;
        this.lastTelemetry = telemetry;
        notifyListeners();
    }

    public synchronized void incrementCycle() {
        this.cycleCount++;
        notifyListeners();
    }

    public synchronized void resetSessionCounters() {
        this.cycleCount = 0;
        this.greenOreCount = 0;
        this.purpleOreCount = 0;
        this.redOreCount = 0;
        this.miningRemainingMs = 0L;
        this.lastError = "";
        notifyListeners();
    }

    /**
     * Records a detected ore and checks the safety limit (default 60).
     * @return true if ore limit was reached and emergency stop was triggered.
     */
    public synchronized boolean recordOreAndCheckLimit(OreType oreType) {
        switch (oreType) {
            case GREEN:
                greenOreCount++;
                break;
            case PURPLE:
                purpleOreCount++;
                break;
            case RED:
                redOreCount++;
                break;
            case NONE:
            default:
                break;
        }
        boolean limitReached = greenOreCount >= miningOreLimit
                || purpleOreCount >= miningOreLimit
                || redOreCount >= miningOreLimit;
        if (limitReached) {
            triggerEmergencyStop("ตรวจพบแร่ครบ " + miningOreLimit + " ชิ้นแล้ว ระบบหยุดทำงานอัตโนมัติ");
            return true;
        }
        notifyListeners();
        return false;
    }

    public synchronized void triggerEmergencyStop(String reason) {
        this.running = false;
        this.miningRemainingMs = 0L;
        this.engineState = EngineState.STOPPED;
        this.statusMessage = (reason == null || reason.isEmpty())
                ? "หยุดการทำงานฉุกเฉินแล้ว"
                : reason;
        this.lastTelemetry = "STOPPED";
        AccessibilityController controller = AccessibilityController.getInstance();
        if (controller != null) {
            controller.cancelAllGestures();
        }
        if (emergencyStopHook != null) {
            mainHandler.post(emergencyStopHook);
        }
        notifyListeners();
    }

    public synchronized void reportError(String errorMessage) {
        this.running = false;
        this.miningRemainingMs = 0L;
        this.engineState = EngineState.ERROR;
        this.lastError = errorMessage != null ? errorMessage : "Unknown error";
        this.statusMessage = "ข้อผิดพลาด: " + this.lastError;
        this.lastTelemetry = "ERROR - HALTED";
        AccessibilityController controller = AccessibilityController.getInstance();
        if (controller != null) {
            controller.cancelAllGestures();
        }
        if (emergencyStopHook != null) {
            mainHandler.post(emergencyStopHook);
        }
        notifyListeners();
    }

    // Getters & Setters

    public Mode getSelectedMode() {
        return selectedMode;
    }

    public void setSelectedMode(Mode selectedMode) {
        this.selectedMode = selectedMode;
        notifyListeners();
    }

    public EngineState getEngineState() {
        return engineState;
    }

    public boolean isRunning() {
        return running;
    }

    public boolean isScreenCaptureActive() {
        return screenCaptureActive;
    }

    public void setScreenCaptureActive(boolean screenCaptureActive) {
        this.screenCaptureActive = screenCaptureActive;
        notifyListeners();
    }

    public boolean isAccessibilityConnected() {
        return accessibilityConnected;
    }

    public void setAccessibilityConnected(boolean accessibilityConnected) {
        this.accessibilityConnected = accessibilityConnected;
        notifyListeners();
    }

    public boolean isOverlayActive() {
        return overlayActive;
    }

    public void setOverlayActive(boolean overlayActive) {
        this.overlayActive = overlayActive;
        notifyListeners();
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public int getGreenOreCount() {
        return greenOreCount;
    }

    public int getPurpleOreCount() {
        return purpleOreCount;
    }

    public int getRedOreCount() {
        return redOreCount;
    }

    public long getMiningRemainingMs() {
        return miningRemainingMs;
    }

    public void setMiningRemainingMs(long miningRemainingMs) {
        this.miningRemainingMs = miningRemainingMs;
        notifyListeners();
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public String getLastTelemetry() {
        return lastTelemetry;
    }

    public String getLastError() {
        return lastError;
    }

    public FishingControlDirection getFishingControlDirection() {
        return fishingControlDirection;
    }

    public void setFishingControlDirection(FishingControlDirection fishingControlDirection) {
        this.fishingControlDirection = fishingControlDirection;
    }

    public float getFishingSensitivity() {
        return fishingSensitivity;
    }

    public void setFishingSensitivity(float fishingSensitivity) {
        this.fishingSensitivity = clampFloat(fishingSensitivity, 0.01f, 0.15f);
    }

    public int getFishingHoldDurationMs() {
        return fishingHoldDurationMs;
    }

    public void setFishingHoldDurationMs(int fishingHoldDurationMs) {
        this.fishingHoldDurationMs = clampInt(fishingHoldDurationMs, 45, 350);
    }

    public int getFishingScanIntervalMs() {
        return fishingScanIntervalMs;
    }

    public void setFishingScanIntervalMs(int fishingScanIntervalMs) {
        this.fishingScanIntervalMs = clampInt(fishingScanIntervalMs, 35, 250);
    }

    public float getFishingTapXRatio() {
        return fishingTapXRatio;
    }

    public void setFishingTapXRatio(float fishingTapXRatio) {
        this.fishingTapXRatio = clampFloat(fishingTapXRatio, 0.05f, 0.95f);
    }

    public float getFishingTapYRatio() {
        return fishingTapYRatio;
    }

    public void setFishingTapYRatio(float fishingTapYRatio) {
        this.fishingTapYRatio = clampFloat(fishingTapYRatio, 0.05f, 0.95f);
    }

    public float getFishingRoiLeft() {
        return fishingRoiLeft;
    }

    public float getFishingRoiTop() {
        return fishingRoiTop;
    }

    public float getFishingRoiRight() {
        return fishingRoiRight;
    }

    public float getFishingRoiBottom() {
        return fishingRoiBottom;
    }

    public void setFishingRoi(float left, float top, float right, float bottom) {
        this.fishingRoiLeft = clampFloat(left, 0.0f, 0.85f);
        this.fishingRoiTop = clampFloat(top, 0.0f, 0.70f);
        this.fishingRoiRight = clampFloat(right, Math.min(0.99f, this.fishingRoiLeft + 0.10f), 1.0f);
        this.fishingRoiBottom = clampFloat(bottom, Math.min(0.99f, this.fishingRoiTop + 0.15f), 1.0f);
    }

    public long getMiningWaitDurationMs() {
        return miningWaitDurationMs;
    }

    public void setMiningWaitDurationMs(long miningWaitDurationMs) {
        this.miningWaitDurationMs = clampLong(miningWaitDurationMs, 4000L, 20000L);
    }

    public float getMiningButtonXRatio() {
        return miningButtonXRatio;
    }

    public void setMiningButtonXRatio(float miningButtonXRatio) {
        this.miningButtonXRatio = clampFloat(miningButtonXRatio, 0.05f, 0.95f);
    }

    public float getMiningButtonYRatio() {
        return miningButtonYRatio;
    }

    public void setMiningButtonYRatio(float miningButtonYRatio) {
        this.miningButtonYRatio = clampFloat(miningButtonYRatio, 0.05f, 0.95f);
    }

    public int getMiningOreLimit() {
        return miningOreLimit;
    }

    public void setMiningOreLimit(int miningOreLimit) {
        this.miningOreLimit = clampInt(miningOreLimit, 1, 999);
    }

    public float getMiningDetectionSensitivity() {
        return miningDetectionSensitivity;
    }

    public void setMiningDetectionSensitivity(float miningDetectionSensitivity) {
        this.miningDetectionSensitivity = clampFloat(miningDetectionSensitivity, 0.25f, 0.95f);
    }

    private static float clampFloat(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int clampInt(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static long clampLong(long value, long min, long max) {
        return Math.max(min, Math.min(max, value));
    }
}
