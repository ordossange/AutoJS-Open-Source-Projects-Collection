package com.gpo.payoutagent;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.io.ByteArrayOutputStream;

/**
 * Drives the GPO payout app UI on behalf of AgentService.
 *
 * v0.1.0 skeleton — event callbacks and helper methods are defined but the
 * actual UI navigation is not implemented yet. Wire this into
 * AgentService.executeGpoPayout() once the GPO app flow is mapped out.
 *
 * Usage from AgentService:
 *   GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
 *   if (svc != null) svc.fillAndSubmitPayout(task);
 */
public class GpoAccessibilityService extends AccessibilityService {
    private static final String TAG = "GpoA11y";

    private static volatile GpoAccessibilityService instance;

    public static GpoAccessibilityService getInstance() {
        return instance;
    }

    @Override
    protected void onServiceConnected() {
        instance = this;
        AccessibilityServiceInfo info = new AccessibilityServiceInfo();
        info.eventTypes = AccessibilityEvent.TYPES_ALL_MASK;
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
        info.flags = AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
                | AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
        info.notificationTimeout = 100;
        setServiceInfo(info);
        Log.i(TAG, "Accessibility service connected");
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // TODO: detect GPO app screens and drive UI interaction
    }

    @Override
    public void onInterrupt() {
        Log.w(TAG, "Accessibility service interrupted");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        instance = null;
    }

    // ── Helper stubs (fill in when implementing real automation) ──────────────

    /** Find a node by resource-id suffix and set its text. */
    public boolean setText(String resourceIdSuffix, String value) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return false;
        for (AccessibilityNodeInfo node :
                root.findAccessibilityNodeInfosByViewId(
                        getPackageName() + ":id/" + resourceIdSuffix)) {
            android.os.Bundle args = new android.os.Bundle();
            args.putCharSequence(
                    AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, value);
            node.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args);
            return true;
        }
        return false;
    }

    // ── 远程看屏 / 点控(无障碍原生能力，无需 MediaProjection 授权) ────────────

    public interface ShotCb { void onShot(byte[] jpeg, int w, int h); }

    /** 截屏(Android 11+)→ JPEG。回调在主线程。 */
    public void takeScreenshotJpeg(final ShotCb cb) {
        if (Build.VERSION.SDK_INT < 30) { cb.onShot(null, 0, 0); return; }
        try {
            takeScreenshot(Display.DEFAULT_DISPLAY, getMainExecutor(), new TakeScreenshotCallback() {
                @Override public void onSuccess(ScreenshotResult sr) {
                    try {
                        Bitmap hw = Bitmap.wrapHardwareBuffer(sr.getHardwareBuffer(), sr.getColorSpace());
                        Bitmap bmp = hw.copy(Bitmap.Config.ARGB_8888, false);
                        try { sr.getHardwareBuffer().close(); } catch (Throwable ignore) {}
                        ByteArrayOutputStream bos = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, 55, bos);
                        cb.onShot(bos.toByteArray(), bmp.getWidth(), bmp.getHeight());
                    } catch (Throwable t) { cb.onShot(null, 0, 0); }
                }
                @Override public void onFailure(int errorCode) { cb.onShot(null, 0, 0); }
            });
        } catch (Throwable t) { cb.onShot(null, 0, 0); }
    }

    public boolean tap(int x, int y) {
        try {
            Path p = new Path(); p.moveTo(x, y);
            GestureDescription g = new GestureDescription.Builder()
                    .addStroke(new GestureDescription.StrokeDescription(p, 0, 50)).build();
            return dispatchGesture(g, null, null);
        } catch (Throwable t) { return false; }
    }

    public boolean swipe(int x1, int y1, int x2, int y2, int ms) {
        try {
            Path p = new Path(); p.moveTo(x1, y1); p.lineTo(x2, y2);
            GestureDescription g = new GestureDescription.Builder()
                    .addStroke(new GestureDescription.StrokeDescription(p, 0, Math.max(50, ms))).build();
            return dispatchGesture(g, null, null);
        } catch (Throwable t) { return false; }
    }

    public void pressBack() { performGlobalAction(GLOBAL_ACTION_BACK); }
    public void pressHome() { performGlobalAction(GLOBAL_ACTION_HOME); }

    /** Click a node whose text matches label; walks up to clickable ancestor if needed. */
    public boolean clickText(String label) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return false;
        for (AccessibilityNodeInfo node : root.findAccessibilityNodeInfosByText(label)) {
            AccessibilityNodeInfo target = node;
            while (target != null && !target.isClickable()) target = target.getParent();
            if (target != null) {
                target.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                return true;
            }
        }
        return false;
    }

    /** 点击"文字包含 needle"的可点节点(模糊匹配，用于卡多宝菜单标签不确定时)。 */
    public boolean clickTextContains(String needle) {
        return clickContainsRec(getRootInActiveWindow(), needle);
    }
    private boolean clickContainsRec(AccessibilityNodeInfo n, String needle) {
        if (n == null) return false;
        CharSequence t = n.getText();
        if (t != null && t.toString().contains(needle)) {
            AccessibilityNodeInfo tgt = n;
            while (tgt != null && !tgt.isClickable()) tgt = tgt.getParent();
            if (tgt != null) { tgt.performAction(AccessibilityNodeInfo.ACTION_CLICK); return true; }
        }
        for (int i = 0; i < n.getChildCount(); i++)
            if (clickContainsRec(n.getChild(i), needle)) return true;
        return false;
    }

    /** 真实屏幕像素尺寸 {宽,高}(含系统栏，与 screencap 坐标一致)——STK 系统窗口靠坐标点击。 */
    public int[] screenSize() {
        android.view.WindowManager wm = (android.view.WindowManager) getSystemService(WINDOW_SERVICE);
        android.util.DisplayMetrics dm = new android.util.DisplayMetrics();
        wm.getDefaultDisplay().getRealMetrics(dm);
        return new int[]{ dm.widthPixels, dm.heightPixels };
    }

    /** 抓取当前窗口所有可见文字(诊断用：切卡失败时回报真实菜单)。 */
    public String dumpVisibleText() {
        StringBuilder sb = new StringBuilder();
        collectText(getRootInActiveWindow(), sb, 0);
        String s = sb.toString().trim();
        return s.length() > 300 ? s.substring(0, 300) : s;
    }
    private void collectText(AccessibilityNodeInfo n, StringBuilder sb, int depth) {
        if (n == null || depth > 40) return;
        CharSequence t = n.getText(); CharSequence d = n.getContentDescription();
        CharSequence v = (t != null && t.length() > 0) ? t : d;
        if (v != null && v.length() > 0) { if (sb.length() > 0) sb.append(" | "); sb.append(v); }
        for (int i = 0; i < n.getChildCount(); i++) collectText(n.getChild(i), sb, depth + 1);
    }
}
