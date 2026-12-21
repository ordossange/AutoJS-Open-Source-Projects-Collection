package com.autotreajs.cxx.service

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.accessibilityservice.GestureDescription
import android.content.Context
import android.graphics.Path
import android.graphics.Rect
import android.os.Build
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class TreaJsAccessibilityService : AccessibilityService() {

    companion object {
        @Volatile
        private var instance: TreaJsAccessibilityService? = null

        fun getInstance(): TreaJsAccessibilityService? = instance
    }

    // ======== 录制功能 ========
    data class RecordedAction(
        val type: String,       // "click", "longClick", "swipe"
        val x1: Float, val y1: Float,
        val x2: Float = 0f, val y2: Float = 0f,
        val duration: Long = 0,
        val timestamp: Long = System.currentTimeMillis()
    ) {
        fun toScript(): String = when (type) {
            "click" -> "shell('input tap ${x1.toInt()} ${y1.toInt()}'); sleep(300);"
            "longClick" -> "shell('input swipe ${x1.toInt()} ${y1.toInt()} ${x1.toInt()} ${y1.toInt()} $duration'); sleep(500);"
            "swipe" -> "shell('input swipe ${x1.toInt()} ${y1.toInt()} ${x2.toInt()} ${y2.toInt()} $duration'); sleep(500);"
            else -> ""
        }
    }

    private val recordedActions = mutableListOf<RecordedAction>()

    @Volatile
    var isRecording: Boolean = false
        private set

    fun startRecording() {
        recordedActions.clear()
        isRecording = true
    }

    fun stopRecording(): List<RecordedAction> {
        isRecording = false
        return recordedActions.toList()
    }

    fun stopRecordingAndGenerateScript(): String {
        isRecording = false
        val actions = recordedActions.toList()
        if (actions.isEmpty()) return "// 没有录制到操作"
        return buildString {
            appendLine("// TreaJs 录制脚本 - ${actions.size} 个操作")
            appendLine("// 录制时间: ${java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())}")
            appendLine()
            for (action in actions) {
                appendLine(action.toScript())
            }
            appendLine("toast('脚本执行完毕');")
        }
    }
    // ======== 录制功能结束 ========

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
        configureService()
    }

    private fun configureService() {
        serviceInfo = serviceInfo.apply {
            // 配置事件监听类型
            eventTypes = AccessibilityEvent.TYPES_ALL_MASK
            // 反馈类型
            feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
            // 通知超时
            notificationTimeout = 100
            // 标记
            flags = AccessibilityServiceInfo.FLAG_INCLUDE_NOT_IMPORTANT_VIEWS or
                    AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS or
                    AccessibilityServiceInfo.FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY or
                    AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS or
                    AccessibilityServiceInfo.DEFAULT
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        // 框架在事件分发时自动维护 rootInActiveWindow，
        // 此处无需缓存根节点，直接通过 AccessibilityService.rootInActiveWindow 读取即可
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }

    // ============ 节点查找方法 ============

    /**
     * 按文本模糊查找节点（兼容旧API）
     */
    fun findNode(text: String): AccessibilityNodeInfo? {
        val root = rootInActiveWindow ?: return null
        return UiSelector().textContains(text).findOne(root)
    }

    /**
     * 使用 UiSelector 查找第一个匹配节点
     */
    fun findNode(selector: UiSelector): AccessibilityNodeInfo? {
        val root = rootInActiveWindow ?: return null
        return selector.findOne(root)
    }

    /**
     * 使用 UiSelector 查找所有匹配节点
     */
    fun findAllNodes(selector: UiSelector): List<AccessibilityNodeInfo> {
        val root = rootInActiveWindow ?: return emptyList()
        return selector.findAll(root)
    }

    /**
     * 按文本查找所有匹配节点（兼容旧API）
     */
    fun findAllNodes(text: String): List<AccessibilityNodeInfo> {
        val root = rootInActiveWindow ?: return emptyList()
        return UiSelector().textContains(text).findAll(root)
    }

    /**
     * 按 id 查找节点
     */
    fun findNodeById(id: String): AccessibilityNodeInfo? {
        val root = rootInActiveWindow ?: return null
        return UiSelector().id(id).findOne(root)
    }

    /**
     * 检查节点是否存在
     */
    fun exists(text: String): Boolean {
        val root = rootInActiveWindow ?: return false
        return UiSelector().textContains(text).exists(root)
    }

    /**
     * 阻塞等待节点出现
     */
    fun waitFor(text: String, timeoutMs: Long = 5000): Boolean {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (System.currentTimeMillis() < deadline) {
            val root = rootInActiveWindow
            if (root != null && UiSelector().textContains(text).exists(root)) return true
            try { Thread.sleep(100) } catch (_: InterruptedException) { break }
        }
        return false
    }

    // ============ 操作方法 ============

    /**
     * 查找并点击（兼容旧API）
     */
    fun findAndClick(text: String): Boolean {
        val root = rootInActiveWindow ?: return false
        return UiSelector().textContains(text).findAndClick(root)
    }

    /**
     * 使用 UiSelector 查找并点击
     */
    fun findAndClick(selector: UiSelector): Boolean {
        val root = rootInActiveWindow ?: return false
        return selector.findAndClick(root)
    }

    fun click(x: Int, y: Int): Boolean {
        if (isRecording) {
            recordedActions.add(RecordedAction("click", x.toFloat(), y.toFloat()))
        }
        return performGesture(GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(Path().apply {
                moveTo(x.toFloat(), y.toFloat())
            }, 0, 1))
            .build())
    }

    fun longClick(x: Int, y: Int, durationMs: Long = 800): Boolean {
        if (isRecording) {
            recordedActions.add(RecordedAction("longClick", x.toFloat(), y.toFloat(), duration = durationMs))
        }
        return performGesture(GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(Path().apply {
                moveTo(x.toFloat(), y.toFloat())
            }, 0, durationMs))
            .build())
    }

    fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, durationMs: Long = 300): Boolean {
        if (isRecording) {
            recordedActions.add(RecordedAction("swipe", x1.toFloat(), y1.toFloat(), x2.toFloat(), y2.toFloat(), durationMs))
        }
        return performGesture(GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(Path().apply {
                moveTo(x1.toFloat(), y1.toFloat())
                lineTo(x2.toFloat(), y2.toFloat())
            }, 0, durationMs))
            .build())
    }

    /**
     * 通过无障碍事件向目标节点写入文本。
     *
     * 旧实现用 `rootInActiveWindow.className?.contains("EditText")` 作为兜底，
     * 这判断的是根窗口的类名，几乎永远不命中。改为优先按 [nodeId] 定位；
     * 未提供 [nodeId] 时尝试 [AccessibilityNodeInfo.FOCUS_INPUT] 焦点。
     */
    fun inputText(text: String, nodeId: String? = null): Boolean {
        val node = when {
            nodeId != null -> findNodeById(nodeId)
            else -> rootInActiveWindow?.findFocus(AccessibilityNodeInfo.FOCUS_INPUT)
        } ?: return false

        val args = android.os.Bundle()
        args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text)
        val result = node.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)
        try { node.recycle() } catch (_: Exception) {}
        return result
    }

    fun pasteText(text: String): Boolean {
        val focusedNode = rootInActiveWindow?.findFocus(AccessibilityNodeInfo.FOCUS_INPUT)
            ?: return false
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        clipboard.setPrimaryClip(android.content.ClipData.newPlainText("treaJs", text))
        val result = focusedNode.performAction(AccessibilityNodeInfo.ACTION_PASTE)
        try { focusedNode.recycle() } catch (_: Exception) {}
        return result
    }

    fun scrollForward(): Boolean {
        return rootInActiveWindow?.performAction(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD) == true
    }

    fun scrollBackward(): Boolean {
        return rootInActiveWindow?.performAction(AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD) == true
    }

    fun pressBack(): Boolean {
        return performGlobalAction(GLOBAL_ACTION_BACK)
    }

    fun pressHome(): Boolean {
        return performGlobalAction(GLOBAL_ACTION_HOME)
    }

    fun pressRecents(): Boolean {
        return performGlobalAction(GLOBAL_ACTION_RECENTS)
    }

    fun openNotifications(): Boolean {
        return performGlobalAction(GLOBAL_ACTION_NOTIFICATIONS)
    }

    fun openQuickSettings(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            performGlobalAction(GLOBAL_ACTION_QUICK_SETTINGS)
        } else false
    }

    fun lockScreen(): Boolean {
        return performGlobalAction(GLOBAL_ACTION_LOCK_SCREEN)
    }

    // --- 手势支持 ---

    private fun performGesture(gesture: GestureDescription): Boolean {
        return dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) {
                super.onCompleted(gestureDescription)
            }
            override fun onCancelled(gestureDescription: GestureDescription?) {
                super.onCancelled(gestureDescription)
            }
        }, null)
    }

    // --- 节点信息获取 ---

    fun getCurrentPackageName(): String? {
        return rootInActiveWindow?.packageName?.toString()
    }

    fun getCurrentClassName(): String? {
        return rootInActiveWindow?.className?.toString()
    }

    fun getBounds(): Rect? {
        return rootInActiveWindow?.let {
            val rect = Rect()
            it.getBoundsInScreen(rect)
            rect
        }
    }

    fun getNodeCount(): Int {
        return countNodes(rootInActiveWindow)
    }

    private fun countNodes(node: AccessibilityNodeInfo?): Int {
        node ?: return 0
        var count = 1
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            count += countNodes(child)
            // countNodes 不会向外部交出节点所有权，所有子节点都可回收
            try { child.recycle() } catch (_: Exception) {}
        }
        return count
    }

    fun dumpWindowHierarchy(): String {
        val sb = StringBuilder()
        dumpNode(rootInActiveWindow, 0, sb)
        return sb.toString()
    }

    private fun dumpNode(node: AccessibilityNodeInfo?, depth: Int, sb: StringBuilder) {
        node ?: return
        val indent = "  ".repeat(depth)
        sb.appendLine("${indent}[${node.className}] id=${node.viewIdResourceName} text=\"${node.text}\" bounds=${node.getBounds()}")
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            dumpNode(child, depth + 1, sb)
            // dumpNode 同样不向外部暴露节点，子节点全部可回收
            try { child.recycle() } catch (_: Exception) {}
        }
    }

    private fun AccessibilityNodeInfo.getBounds(): String {
        val rect = Rect()
        getBoundsInScreen(rect)
        return "(${rect.left},${rect.top}-${rect.right},${rect.bottom})"
    }
}
