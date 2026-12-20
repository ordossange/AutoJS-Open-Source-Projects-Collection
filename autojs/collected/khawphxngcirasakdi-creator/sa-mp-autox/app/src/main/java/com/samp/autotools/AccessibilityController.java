package com.samp.autotools;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Controls real touch taps and hold/release gestures on screen via Android AccessibilityService.
 */
public class AccessibilityController extends AccessibilityService {

    private static final String TAG = "AccessibilityCtrl";
    private static volatile AccessibilityController instance;

    private final AtomicBoolean gestureInFlight = new AtomicBoolean(false);
    private final AtomicBoolean emergencyCancelled = new AtomicBoolean(false);
    private final AtomicLong lastTapTimestampMs = new AtomicLong(0L);

    private GestureDescription.StrokeDescription activeHoldStroke;
    private float holdX;
    private float holdY;

    public interface ActionCallback {
        void onComplete(boolean success);
    }

    public static AccessibilityController getInstance() {
        return instance;
    }

    public static boolean isServiceEnabled() {
        return instance != null;
    }

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        emergencyCancelled.set(false);
        gestureInFlight.set(false);
        GameStateManager.getInstance().setAccessibilityConnected(true);
        Log.i(TAG, "AccessibilityController connected");
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Touch automation uses ScreenCapture + dispatchGesture without scraping hierarchy.
    }

    @Override
    public void onInterrupt() {
        cancelAllGestures();
    }

    @Override
    public boolean onUnbind(android.content.Intent intent) {
        cancelAllGestures();
        instance = null;
        GameStateManager.getInstance().setAccessibilityConnected(false);
        if (GameStateManager.getInstance().isRunning()) {
            GameStateManager.getInstance().triggerEmergencyStop("สิทธิ์ Accessibility ถูกปิดการทำงาน");
        }
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        cancelAllGestures();
        instance = null;
        GameStateManager.getInstance().setAccessibilityConnected(false);
        super.onDestroy();
    }

    public void resetCancellation() {
        emergencyCancelled.set(false);
    }

    /**
     * Immediately stops any ongoing hold gesture and blocks queued actions.
     */
    public synchronized void cancelAllGestures() {
        emergencyCancelled.set(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && activeHoldStroke != null) {
            try {
                GestureDescription.StrokeDescription releaseStroke =
                        activeHoldStroke.continueStroke(buildPointPath(holdX, holdY), 0, 15, false);
                GestureDescription releaseDesc = new GestureDescription.Builder()
                        .addStroke(releaseStroke)
                        .build();
                dispatchGesture(releaseDesc, null, null);
            } catch (Exception e) {
                Log.w(TAG, "Failed graceful stroke release", e);
            }
        }
        activeHoldStroke = null;
        gestureInFlight.set(false);
    }

    /**
     * Dispatches a single tap at screen pixel coordinates (x, y) with anti-spam cooldown protection.
     */
    public boolean performTap(float x, float y, long durationMs, long minCooldownMs, ActionCallback callback) {
        if (emergencyCancelled.get() || !GameStateManager.getInstance().isRunning()) {
            if (callback != null) callback.onComplete(false);
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - lastTapTimestampMs.get() < minCooldownMs) {
            if (callback != null) callback.onComplete(false);
            return false;
        }
        if (!gestureInFlight.compareAndSet(false, true)) {
            if (callback != null) callback.onComplete(false);
            return false;
        }
        lastTapTimestampMs.set(now);

        float safeX = Math.max(1f, x);
        float safeY = Math.max(1f, y);
        long safeDuration = Math.max(25L, Math.min(durationMs, 400L));

        try {
            GestureDescription.StrokeDescription stroke =
                    new GestureDescription.StrokeDescription(buildPointPath(safeX, safeY), 0, safeDuration);
            GestureDescription gesture = new GestureDescription.Builder()
                    .addStroke(stroke)
                    .build();

            boolean accepted = dispatchGesture(gesture, new GestureResultCallback() {
                @Override
                public void onCompleted(GestureDescription gestureDescription) {
                    gestureInFlight.set(false);
                    if (callback != null) callback.onComplete(true);
                }

                @Override
                public void onCancelled(GestureDescription gestureDescription) {
                    gestureInFlight.set(false);
                    if (callback != null) callback.onComplete(false);
                }
            }, null);

            if (!accepted) {
                gestureInFlight.set(false);
                if (callback != null) callback.onComplete(false);
            }
            return accepted;
        } catch (Exception e) {
            gestureInFlight.set(false);
            Log.e(TAG, "Error dispatching tap", e);
            GameStateManager.getInstance().reportError("แตะหน้าจอไม่สำเร็จ: " + e.getMessage());
            if (callback != null) callback.onComplete(false);
            return false;
        }
    }

    /**
     * Starts or continues a continuous touch-and-hold at (x, y) for fishing bar control.
     * On API 26+, uses willContinue strokes for smooth holding without lifting finger.
     */
    public synchronized boolean holdTouch(float x, float y, long stepDurationMs) {
        if (emergencyCancelled.get() || !GameStateManager.getInstance().isRunning()) {
            return false;
        }
        float safeX = Math.max(1f, x);
        float safeY = Math.max(1f, y);
        long safeDuration = Math.max(40L, Math.min(stepDurationMs, 350L));

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                if (gestureInFlight.get()) {
                    return true;
                }
                gestureInFlight.set(true);
                holdX = safeX;
                holdY = safeY;
                GestureDescription.StrokeDescription nextStroke;
                if (activeHoldStroke == null) {
                    nextStroke = new GestureDescription.StrokeDescription(
                            buildPointPath(safeX, safeY), 0, safeDuration, true);
                } else {
                    nextStroke = activeHoldStroke.continueStroke(
                            buildPointPath(safeX, safeY), 0, safeDuration, true);
                }
                activeHoldStroke = nextStroke;
                GestureDescription gesture = new GestureDescription.Builder()
                        .addStroke(nextStroke)
                        .build();
                boolean accepted = dispatchGesture(gesture, new GestureResultCallback() {
                    @Override
                    public void onCompleted(GestureDescription gestureDescription) {
                        gestureInFlight.set(false);
                    }

                    @Override
                    public void onCancelled(GestureDescription gestureDescription) {
                        gestureInFlight.set(false);
                        activeHoldStroke = null;
                    }
                }, null);
                if (!accepted) {
                    gestureInFlight.set(false);
                    activeHoldStroke = null;
                }
                return accepted;
            } else {
                return performTap(safeX, safeY, safeDuration, 10L, null);
            }
        } catch (Exception e) {
            gestureInFlight.set(false);
            activeHoldStroke = null;
            Log.e(TAG, "Error holding touch", e);
            return false;
        }
    }

    /**
     * Releases any sustained hold gesture immediately.
     */
    public synchronized void releaseTouch() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && activeHoldStroke != null) {
            try {
                GestureDescription.StrokeDescription finalStroke =
                        activeHoldStroke.continueStroke(buildPointPath(holdX, holdY), 0, 15, false);
                GestureDescription releaseDesc = new GestureDescription.Builder()
                        .addStroke(finalStroke)
                        .build();
                dispatchGesture(releaseDesc, new GestureResultCallback() {
                    @Override
                    public void onCompleted(GestureDescription gestureDescription) {
                        gestureInFlight.set(false);
                    }

                    @Override
                    public void onCancelled(GestureDescription gestureDescription) {
                        gestureInFlight.set(false);
                    }
                }, null);
            } catch (Exception e) {
                gestureInFlight.set(false);
                Log.w(TAG, "Release stroke error", e);
            }
            activeHoldStroke = null;
        }
    }

    public boolean isHolding() {
        return activeHoldStroke != null;
    }

    private Path buildPointPath(float x, float y) {
        Path path = new Path();
        path.moveTo(x, y);
        path.lineTo(x + 0.5f, y + 0.5f);
        return path;
    }
}
