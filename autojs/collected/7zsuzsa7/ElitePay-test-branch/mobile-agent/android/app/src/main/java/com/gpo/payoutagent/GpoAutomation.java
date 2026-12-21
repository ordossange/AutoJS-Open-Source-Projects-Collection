package com.gpo.payoutagent;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Path;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@SuppressWarnings("NewApi")
public class GpoAutomation {
    static final String GPO_PACKAGE = "com.vj.gcashperaoutlet";

    // MPIN digit tap positions as fraction of screen (xFrac, yFrac)
    // Layout: 1 2 3 / 4 5 6 / 7 8 9 / 0(center) ×(right)
    private static final float[][] MPIN_POS = {
        {0.50f, 0.65f}, // 0 — center, row 4
        {0.28f, 0.33f}, // 1
        {0.50f, 0.33f}, // 2
        {0.72f, 0.33f}, // 3
        {0.28f, 0.43f}, // 4
        {0.50f, 0.43f}, // 5
        {0.72f, 0.43f}, // 6
        {0.28f, 0.54f}, // 7
        {0.50f, 0.54f}, // 8
        {0.72f, 0.54f}  // 9
    };

    private final Context context;
    private final GatewayClient client;
    private final String deviceCode;

    GpoAutomation(Context context, GatewayClient client, String deviceCode) {
        this.context    = context;
        this.client     = client;
        this.deviceCode = deviceCode;
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    static void sleepSafe(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    // ── App launch ─────────────────────────────────────────────────────────────

    // GPO icon fallback coordinate — only used if intent launch fails
    private static final float GPO_ICON_X = 0.12f;
    private static final float GPO_ICON_Y = 0.13f;

    void launchApp(String packageName) throws InterruptedException {
        // Primary: intent launch — permitted because we hold SYSTEM_ALERT_WINDOW
        android.content.pm.PackageManager pm = context.getPackageManager();
        Intent launchIntent = pm.getLaunchIntentForPackage(packageName);
        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            try {
                context.startActivity(launchIntent);
                AgentService.addLog("▶ launched " + packageName + " via intent");
                return;
            } catch (Exception e) {
                AgentService.addLog("⚠ intent launch failed: " + e.getMessage()
                        + " — falling back to home-tap");
            }
        }

        // Fallback: press Home then OCR-find icon label, last resort: fixed coord
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc != null) {
            svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_HOME);
            Thread.sleep(2_000);
        }
        if (!waitAndTapText("GCash P", 5_000)) {
            tapAt(GPO_ICON_X, GPO_ICON_Y);
            AgentService.addLog("▶ fallback icon tap at (" + GPO_ICON_X + "," + GPO_ICON_Y + ")");
        }
    }

    // ── UI detection ───────────────────────────────────────────────────────────

    /** Dumps all visible text nodes to log — call after launchApp to see what's on screen. */
    void dumpScreen() {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) { AgentService.addLog("[dump] accessibility service null"); return; }
        AccessibilityNodeInfo root = svc.getRootInActiveWindow();
        if (root == null) { AgentService.addLog("[dump] root null"); return; }
        StringBuilder sb = new StringBuilder("[dump]");
        collectTexts(root, sb);
        AgentService.addLog(sb.toString());
    }

    private static void collectTexts(AccessibilityNodeInfo node, StringBuilder sb) {
        CharSequence t = node.getText();
        if (t != null && t.length() > 0) sb.append(" | ").append(t);
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) collectTexts(child, sb);
        }
    }

    /** Instant check — no waiting. */
    boolean hasText(String text) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return false;
        AccessibilityNodeInfo root = svc.getRootInActiveWindow();
        return root != null && !root.findAccessibilityNodeInfosByText(text).isEmpty();
    }

    boolean waitForText(String text, long timeoutMs) throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
            if (svc != null) {
                AccessibilityNodeInfo root = svc.getRootInActiveWindow();
                if (root != null && !root.findAccessibilityNodeInfosByText(text).isEmpty()) {
                    return true;
                }
            }
            Thread.sleep(500);
        }
        return false;
    }

    /** Click a node whose text matches label exactly (via accessibility service). */
    boolean clickText(String label) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        return svc != null && svc.clickText(label);
    }

    /** Click a node whose text contains label (case-insensitive). */
    boolean clickTextContains(String label) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return false;
        AccessibilityNodeInfo root = svc.getRootInActiveWindow();
        if (root == null) return false;
        return clickContainsRecursive(root, label.toLowerCase());
    }

    private boolean clickContainsRecursive(AccessibilityNodeInfo node, String lower) {
        CharSequence text = node.getText();
        if (text != null && text.toString().toLowerCase().contains(lower)) {
            AccessibilityNodeInfo target = findClickableAncestorOrSelf(node);
            if (target != null) {
                target.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                return true;
            }
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && clickContainsRecursive(child, lower)) return true;
        }
        return false;
    }

    private static AccessibilityNodeInfo findClickableAncestorOrSelf(AccessibilityNodeInfo node) {
        while (node != null) {
            if (node.isClickable()) return node;
            node = node.getParent();
        }
        return null;
    }

    // ── Text input ─────────────────────────────────────────────────────────────

    /** Sets the first editable field found in the active window. */
    boolean setFirstEditText(String value) {
        return setEditTextByIndex(0, value);
    }

    /** Sets the Nth (0-based) editable field found in the active window. */
    boolean setEditTextByIndex(int index, String value) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return false;
        AccessibilityNodeInfo root = svc.getRootInActiveWindow();
        if (root == null) return false;
        List<AccessibilityNodeInfo> editable = new ArrayList<>();
        collectEditTexts(root, editable);
        if (index < 0 || index >= editable.size()) return false;
        return performSetText(editable.get(index), value);
    }

    private static boolean performSetText(AccessibilityNodeInfo node, String value) {
        node.performAction(AccessibilityNodeInfo.ACTION_CLICK);  // focus first
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, value);
        return node.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args);
    }

    private static void collectEditTexts(AccessibilityNodeInfo node,
                                         List<AccessibilityNodeInfo> out) {
        if (node.isEditable()) out.add(node);
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) collectEditTexts(child, out);
        }
    }

    // ── MPIN entry ─────────────────────────────────────────────────────────────

    void enterMpin(String mpin) throws InterruptedException {
        for (char c : mpin.toCharArray()) {
            tapMpinDigit(c);
            Thread.sleep(250);
        }
    }

    void tapMpinDigit(char digit) {
        if (!Character.isDigit(digit)) return;
        int d = Character.getNumericValue(digit);
        tapAt(MPIN_POS[d][0], MPIN_POS[d][1]);
    }

    // ── Text paste (clipboard → long-press → Paste) ────────────────────────────

    /** Copies text to clipboard, taps the field to focus, long-presses, then pastes. */
    void pasteIntoField(float xFrac, float yFrac, String text) throws InterruptedException {
        ClipboardManager cm = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("", text));
        Thread.sleep(200);

        tapAt(xFrac, yFrac);
        Thread.sleep(500);
        longPressAt(xFrac, yFrac);
        Thread.sleep(800);

        // Paste toolbar is a system window — try text-click first
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc != null) {
            AccessibilityNodeInfo root = svc.getRootInActiveWindow();
            if (root != null && !root.findAccessibilityNodeInfosByText("Paste").isEmpty()) {
                clickText("Paste");
                Thread.sleep(300);
                return;
            }
        }

        // Coordinate fallback: toolbar appears slightly above the long-pressed point
        float pasteY = yFrac - 0.08f;
        tapAt(0.20f, Math.max(pasteY, 0.05f));
        Thread.sleep(300);
    }

    // ── Coordinate tap ─────────────────────────────────────────────────────────

    void tapAt(float xFrac, float yFrac) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return;
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        if (wm == null) return;
        DisplayMetrics dm = new DisplayMetrics();
        wm.getDefaultDisplay().getRealMetrics(dm);
        Path path = new Path();
        path.moveTo(xFrac * dm.widthPixels, yFrac * dm.heightPixels);
        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L))
                .build();
        svc.dispatchGesture(gesture, null, null);
    }

    void longPressAt(float xFrac, float yFrac) {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return;
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        if (wm == null) return;
        DisplayMetrics dm = new DisplayMetrics();
        wm.getDefaultDisplay().getRealMetrics(dm);
        Path path = new Path();
        path.moveTo(xFrac * dm.widthPixels, yFrac * dm.heightPixels);
        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path, 0L, 600L))
                .build();
        svc.dispatchGesture(gesture, null, null);
    }

    // ── OCR-based navigation (works with canRetrieveWindowContent=false) ─────────

    /**
     * Captures a screen bitmap synchronously (blocks up to 5 s).
     * Returns null if API < 30 or service unavailable.
     */
    android.graphics.Bitmap captureScreen() throws InterruptedException {
        if (Build.VERSION.SDK_INT < 30) return null;
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return null;

        CountDownLatch latch = new CountDownLatch(1);
        android.graphics.Bitmap[] result = new android.graphics.Bitmap[1];

        svc.takeScreenshot(android.view.Display.DEFAULT_DISPLAY,
                Executors.newSingleThreadExecutor(),
                new AccessibilityService.TakeScreenshotCallback() {
                    @Override
                    public void onSuccess(AccessibilityService.ScreenshotResult r) {
                        android.hardware.HardwareBuffer hb = r.getHardwareBuffer();
                        if (hb != null) {
                            android.graphics.Bitmap hw =
                                    android.graphics.Bitmap.wrapHardwareBuffer(hb, null);
                            hb.close();
                            if (hw != null) {
                                result[0] = hw.copy(
                                        android.graphics.Bitmap.Config.ARGB_8888, false);
                                hw.recycle();
                            }
                        }
                        latch.countDown();
                    }
                    @Override
                    public void onFailure(int errorCode) {
                        AgentService.addLog("✗ captureScreen code=" + errorCode);
                        latch.countDown();
                    }
                });

        latch.await(5, TimeUnit.SECONDS);
        return result[0];
    }

    /**
     * Runs ML Kit Latin OCR on bitmap and returns the center of the first line
     * whose text contains targetText (case-insensitive), as {xFrac, yFrac}.
     * Returns null if not found.
     */
    private float[] findTextCenter(android.graphics.Bitmap bmp, String targetText) {
        com.google.mlkit.vision.common.InputImage image =
                com.google.mlkit.vision.common.InputImage.fromBitmap(bmp, 0);
        com.google.mlkit.vision.text.TextRecognizer recognizer =
                com.google.mlkit.vision.text.TextRecognition.getClient(
                        com.google.mlkit.vision.text.latin.TextRecognizerOptions.DEFAULT_OPTIONS);

        CountDownLatch latch = new CountDownLatch(1);
        float[][] found = new float[1][];
        String lower = targetText.toLowerCase();

        recognizer.process(image)
                .addOnSuccessListener(visionText -> {
                    outer:
                    for (com.google.mlkit.vision.text.Text.TextBlock block
                            : visionText.getTextBlocks()) {
                        for (com.google.mlkit.vision.text.Text.Line line
                                : block.getLines()) {
                            if (line.getText().toLowerCase().contains(lower)) {
                                android.graphics.Rect box = line.getBoundingBox();
                                if (box != null) {
                                    found[0] = new float[]{
                                            (box.left + box.right) / 2f / bmp.getWidth(),
                                            (box.top  + box.bottom) / 2f / bmp.getHeight()
                                    };
                                }
                                break outer;
                            }
                        }
                    }
                    latch.countDown();
                })
                .addOnFailureListener(e -> {
                    AgentService.addLog("✗ OCR error: " + e.getMessage());
                    latch.countDown();
                });

        try { latch.await(10, TimeUnit.SECONDS); } catch (InterruptedException ignored) {}
        recognizer.close();
        return found[0];
    }

    /**
     * Takes a screenshot, OCR-finds targetText, taps its center.
     * Returns false if text not found in this frame.
     */
    boolean findAndTapText(String targetText) throws InterruptedException {
        android.graphics.Bitmap bmp = captureScreen();
        if (bmp == null) return false;
        float[] center = findTextCenter(bmp, targetText);
        bmp.recycle();
        if (center == null) return false;
        AgentService.addLog("◎ OCR found \"" + targetText
                + "\" at (" + center[0] + "," + center[1] + ")");
        tapAt(center[0], center[1]);
        return true;
    }

    /**
     * Retries findAndTapText every 2 s until found or timeoutMs elapsed.
     * Use for navigation buttons whose position varies with page content.
     */
    boolean waitAndTapText(String targetText, long timeoutMs) throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            if (findAndTapText(targetText)) return true;
            Thread.sleep(2_000);
        }
        AgentService.addLog("⊘ OCR timeout: \"" + targetText + "\" not found");
        return false;
    }

    // ── Screenshot (API 30+, best-effort) ─────────────────────────────────────

    void takeStepScreenshot(long taskId, String step) {
        if (Build.VERSION.SDK_INT < 30) return;
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) return;
        try {
            doScreenshot(svc, taskId, step);
        } catch (Exception e) {
            AgentService.addLog("✗ screenshot error: " + e.getMessage());
        }
    }

    private void doScreenshot(GpoAccessibilityService svc, long taskId, String step) {
        svc.takeScreenshot(android.view.Display.DEFAULT_DISPLAY,
                Executors.newSingleThreadExecutor(),
                new AccessibilityService.TakeScreenshotCallback() {
                    @Override
                    public void onSuccess(AccessibilityService.ScreenshotResult result) {
                        android.hardware.HardwareBuffer hb = result.getHardwareBuffer();
                        if (hb == null) return;
                        android.graphics.Bitmap hw =
                                android.graphics.Bitmap.wrapHardwareBuffer(hb, null);
                        hb.close();
                        if (hw == null) return;
                        android.graphics.Bitmap bmp =
                                hw.copy(android.graphics.Bitmap.Config.ARGB_8888, false);
                        hw.recycle();
                        File f = new File(context.getCacheDir(),
                                "step_" + taskId + "_" + step + ".jpg");
                        try (java.io.FileOutputStream fos = new java.io.FileOutputStream(f)) {
                            bmp.compress(android.graphics.Bitmap.CompressFormat.JPEG, 80, fos);
                            bmp.recycle();
                            client.uploadScreenshot(f, taskId, deviceCode, step);
                        } catch (Exception e) {
                            AgentService.addLog("✗ screenshot save: " + e.getMessage());
                        }
                    }

                    @Override
                    public void onFailure(int errorCode) {
                        AgentService.addLog("✗ screenshot failed code=" + errorCode);
                    }
                });
    }
}
