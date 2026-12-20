package com.example.service

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.graphics.Rect
import android.os.Build
import android.os.Bundle
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.example.ai.UiElementState

class MarinaAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        DeviceActionController.registerAccessibilityService(this)
        captureScreenNodes()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        val eventTypeName = AccessibilityEvent.eventTypeToString(event.eventType)
        val pkg = event.packageName?.toString() ?: ""
        val cls = event.className?.toString() ?: ""

        DeviceActionController.onAccessibilityEventIntercepted(
            eventType = eventTypeName,
            packageName = pkg,
            className = cls
        )

        // On window content or state change, refresh live screen node hierarchy
        when (event.eventType) {
            AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED,
            AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED,
            AccessibilityEvent.TYPE_VIEW_SCROLLED -> {
                captureScreenNodes()
            }
        }
    }

    override fun onInterrupt() {
        DeviceActionController.registerAccessibilityService(null)
    }

    override fun onDestroy() {
        super.onDestroy()
        DeviceActionController.registerAccessibilityService(null)
    }

    /**
     * Traverses the active window and collects a clean hierarchy of visible, actionable UI elements
     */
    fun captureScreenNodes(): List<UiElementState> {
        val rootNode = rootInActiveWindow ?: return emptyList()
        val collectedElements = mutableListOf<UiElementState>()

        try {
            traverseNode(rootNode, collectedElements)
            DeviceActionController.updateLiveHierarchy(
                nodes = collectedElements,
                packageName = rootNode.packageName?.toString() ?: ""
            )
        } catch (_: Exception) {}

        return collectedElements
    }

    private fun traverseNode(node: AccessibilityNodeInfo?, list: MutableList<UiElementState>) {
        if (node == null) return

        if (node.isVisibleToUser) {
            val text = node.text?.toString() ?: node.contentDescription?.toString() ?: ""
            val viewId = node.viewIdResourceName?.toString() ?: ""
            val isClickable = node.isClickable
            val isEditable = node.isEditable

            val rect = Rect()
            node.getBoundsInScreen(rect)

            // Only capture meaningful interactive nodes or nodes with readable labels
            if ((text.isNotBlank() || viewId.isNotBlank() || isClickable || isEditable) &&
                rect.width() > 0 && rect.height() > 0
            ) {
                val idStr = if (viewId.isNotBlank()) {
                    viewId.substringAfterLast(":id/").substringAfterLast("/")
                } else {
                    "node_${list.size + 1}"
                }

                list.add(
                    UiElementState(
                        id = idStr,
                        text = if (text.isNotBlank()) text else idStr,
                        bounds = listOf(rect.left, rect.top, rect.right, rect.bottom),
                        className = node.className?.toString() ?: ""
                    )
                )
            }
        }

        val childCount = node.childCount
        for (i in 0 until childCount) {
            val child = node.getChild(i) ?: continue
            traverseNode(child, list)
        }
    }

    /**
     * Finds an AccessibilityNodeInfo by either text or resource ID
     */
    fun findNode(textOrId: String): AccessibilityNodeInfo? {
        val root = rootInActiveWindow ?: return null

        // Try searching by view ID first
        val byId = root.findAccessibilityNodeInfosByViewId(textOrId)
        if (!byId.isNullOrEmpty()) return byId[0]

        // Try searching by text
        val byText = root.findAccessibilityNodeInfosByText(textOrId)
        if (!byText.isNullOrEmpty()) return byText[0]

        return null
    }

    /**
     * Clicks a target UI node directly through the accessibility framework
     */
    fun clickNodeDirectly(target: AccessibilityNodeInfo): Boolean {
        var current: AccessibilityNodeInfo? = target
        while (current != null) {
            if (current.isClickable) {
                return current.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            }
            current = current.parent
        }
        return false
    }

    /**
     * Types text into a focused or target editable node
     */
    fun inputNodeText(target: AccessibilityNodeInfo, text: String): Boolean {
        val arguments = Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text)
        }
        return target.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, arguments)
    }

    fun dispatchTap(x: Float, y: Float): Boolean {
        val path = Path().apply {
            moveTo(x, y)
        }
        val stroke = GestureDescription.StrokeDescription(path, 0, 80L)
        val gesture = GestureDescription.Builder()
            .addStroke(stroke)
            .build()
        return dispatchGesture(gesture, null, null)
    }

    fun dispatchSwipe(startX: Float, startY: Float, endX: Float, endY: Float, durationMs: Long): Boolean {
        val path = Path().apply {
            moveTo(startX, startY)
            lineTo(endX, endY)
        }
        val stroke = GestureDescription.StrokeDescription(path, 0, durationMs.coerceAtLeast(150L))
        val gesture = GestureDescription.Builder()
            .addStroke(stroke)
            .build()
        return dispatchGesture(gesture, null, null)
    }

    fun performGlobalActionCode(action: Int): Boolean {
        return performGlobalAction(action)
    }
}
