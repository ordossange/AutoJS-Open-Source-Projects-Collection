package com.yuanmeng.auto;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.List;

public class AutoJsAccessibilityService extends AccessibilityService {

    private static final String TAG = "YuanMengAuto";
    private static AutoJsAccessibilityService instance;
    private static String currentPackage = "";

    public static AutoJsAccessibilityService getInstance() {
        return instance;
    }

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        instance = this;

        AccessibilityServiceInfo info = new AccessibilityServiceInfo();
        info.eventTypes = AccessibilityEvent.TYPES_ALL_MASK;
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
        info.flags = AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS
                | AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS
                | AccessibilityServiceInfo.FLAG_REQUEST_FILTER_KEY_EVENTS
                | AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
        info.notificationTimeout = 100;
        setServiceInfo(info);

        Log.i(TAG, "AccessibilityService connected");
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // 更新当前包名
        if (event.getPackageName() != null) {
            currentPackage = event.getPackageName().toString();
        }
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        instance = null;
        Log.i(TAG, "AccessibilityService destroyed");
    }

    /**
     * 获取当前前台应用包名
     */
    public String getCurrentPackage() {
        return currentPackage;
    }

    /**
     * 执行点击操作
     */
    public boolean performClick(int x, int y) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Path path = new Path();
            path.moveTo(x, y);

            GestureDescription.Builder builder = new GestureDescription.Builder();
            builder.addStroke(new GestureDescription.StrokeDescription(path, 0, 50));

            GestureDescription gesture = builder.build();
            return dispatchGesture(gesture, null, null);
        } else {
            // 低版本使用点击节点方式
            return clickAtPosition(x, y);
        }
    }

    /**
     * 执行滑动操作
     */
    public boolean performSwipe(int x1, int y1, int x2, int y2, long duration) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            Path path = new Path();
            path.moveTo(x1, y1);
            path.lineTo(x2, y2);

            GestureDescription.Builder builder = new GestureDescription.Builder();
            builder.addStroke(new GestureDescription.StrokeDescription(path, 0, duration));

            GestureDescription gesture = builder.build();
            return dispatchGesture(gesture, null, null);
        }
        return false;
    }

    /**
     * 执行返回操作
     */
    public boolean performBack() {
        return performGlobalAction(GLOBAL_ACTION_BACK);
    }

    /**
     * 执行Home操作
     */
    public boolean performHome() {
        return performGlobalAction(GLOBAL_ACTION_HOME);
    }

    /**
     * 执行最近任务操作
     */
    public boolean performRecents() {
        return performGlobalAction(GLOBAL_ACTION_RECENTS);
    }

    /**
     * 执行通知栏操作
     */
    public boolean performNotifications() {
        return performGlobalAction(GLOBAL_ACTION_NOTIFICATIONS);
    }

    /**
     * 执行快捷设置操作
     */
    public boolean performQuickSettings() {
        return performGlobalAction(GLOBAL_ACTION_QUICK_SETTINGS);
    }

    /**
     * 执行电源对话框操作
     */
    public boolean performPowerDialog() {
        return performGlobalAction(GLOBAL_ACTION_POWER_DIALOG);
    }

    /**
     * 锁屏 (Android 9+)
     */
    public boolean performLockScreen() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            return performGlobalAction(GLOBAL_ACTION_LOCK_SCREEN);
        }
        return false;
    }

    /**
     * 截图 (Android 9+)
     */
    public boolean performTakeScreenshot() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            return performGlobalAction(GLOBAL_ACTION_TAKE_SCREENSHOT);
        }
        return false;
    }

    /**
     * 通过坐标点击节点 (低版本兼容)
     */
    private boolean clickAtPosition(int x, int y) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        AccessibilityNodeInfo node = findNodeAtPosition(root, x, y);
        if (node != null) {
            return performClickOnNode(node);
        }
        return false;
    }

    /**
     * 在指定位置查找可点击的节点
     */
    private AccessibilityNodeInfo findNodeAtPosition(AccessibilityNodeInfo root, int x, int y) {
        List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByViewId("");

        for (int i = nodes.size() - 1; i >= 0; i--) {
            AccessibilityNodeInfo node = nodes.get(i);
            Rect bounds = new Rect();
            node.getBoundsInScreen(bounds);

            if (bounds.contains(x, y)) {
                if (node.isClickable()) {
                    return node;
                }
                // 向上查找可点击的父节点
                AccessibilityNodeInfo parent = node.getParent();
                while (parent != null) {
                    if (parent.isClickable()) {
                        return parent;
                    }
                    parent = parent.getParent();
                }
            }
        }
        return null;
    }

    /**
     * 在节点上执行点击
     */
    private boolean performClickOnNode(AccessibilityNodeInfo node) {
        if (node == null) {
            return false;
        }

        // 尝试直接点击
        if (node.isClickable()) {
            return node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
        }

        // 尝试通过无障碍操作点击
        return node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
    }

    /**
     * 通过文本查找节点并点击
     */
    public boolean clickByText(String text) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByText(text);
        for (AccessibilityNodeInfo node : nodes) {
            if (performClickOnNode(node)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 通过ID查找节点并点击
     */
    public boolean clickById(String id) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByViewId(id);
        for (AccessibilityNodeInfo node : nodes) {
            if (performClickOnNode(node)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 通过描述查找节点并点击
     */
    public boolean clickByDesc(String description) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByText(description);
        for (AccessibilityNodeInfo node : nodes) {
            if (node.getContentDescription() != null &&
                node.getContentDescription().toString().contains(description)) {
                if (performClickOnNode(node)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 滚动查找文本
     */
    public boolean scrollAndClick(String text, int maxScrolls) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        for (int i = 0; i < maxScrolls; i++) {
            List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByText(text);
            if (!nodes.isEmpty()) {
                return performClickOnNode(nodes.get(0));
            }

            // 向下滚动
            scrollForward();
        }
        return false;
    }

    /**
     * 向前滚动
     */
    public boolean scrollForward() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        return scrollNode(root, true);
    }

    /**
     * 向后滚动
     */
    public boolean scrollBackward() {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return false;
        }

        return scrollNode(root, false);
    }

    private boolean scrollNode(AccessibilityNodeInfo node, boolean forward) {
        if (node == null) {
            return false;
        }

        if (node.isScrollable()) {
            return node.performAction(forward ?
                AccessibilityNodeInfo.ACTION_SCROLL_FORWARD :
                AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        }

        // 递归查找可滚动节点
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (scrollNode(child, forward)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取根节点
     */
    public AccessibilityNodeInfo getRootNode() {
        return getRootInActiveWindow();
    }

    /**
     * 查找所有匹配文本的节点
     */
    public List<AccessibilityNodeInfo> findNodesByText(String text) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return null;
        }
        return root.findAccessibilityNodeInfosByText(text);
    }

    /**
     * 查找所有匹配ID的节点
     */
    public List<AccessibilityNodeInfo> findNodesById(String id) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return null;
        }
        return root.findAccessibilityNodeInfosByViewId(id);
    }
}
