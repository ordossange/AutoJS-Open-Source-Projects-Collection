package com.autotreajs.cxx.service

import android.view.accessibility.AccessibilityNodeInfo

/**
 * UiSelector - 链式UI节点选择器（Auto.js风格）
 *
 * 支持对文本/描述/id/类名/包名进行:
 * - equals / contains / startsWith / endsWith / matches(regex)
 *
 * 使用示例:
 * ```
 * val node = UiSelector()
 *     .text("确定")
 *     .clickable(true)
 *     .findOne(service)
 * ```
 */
class UiSelector {

    // ---- 匹配模式 ----
    enum class MatchMode { EQUALS, CONTAINS, STARTS_WITH, ENDS_WITH, MATCHES }

    // ---- 过滤条件 ----
    private data class TextFilter(val text: String, val mode: MatchMode = MatchMode.CONTAINS)
    private data class DescFilter(val desc: String, val mode: MatchMode = MatchMode.EQUALS)
    private data class IdFilter(val id: String, val mode: MatchMode = MatchMode.EQUALS)
    private data class ClassNameFilter(val name: String, val mode: MatchMode = MatchMode.EQUALS)
    private data class PackageNameFilter(val name: String, val mode: MatchMode = MatchMode.EQUALS)

    private var textFilter: TextFilter? = null
    private var descFilter: DescFilter? = null
    private var idFilter: IdFilter? = null
    private var classNameFilter: ClassNameFilter? = null
    private var packageNameFilter: PackageNameFilter? = null
    private var clickableFilter: Boolean? = null
    private var enabledFilter: Boolean? = null
    private var scrollableFilter: Boolean? = null
    private var checkableFilter: Boolean? = null
    private var checkedFilter: Boolean? = null
    private var focusableFilter: Boolean? = null
    private var focusedFilter: Boolean? = null
    private var longClickableFilter: Boolean? = null
    private var depthMin: Int? = null
    private var depthMax: Int? = null

    // ============ 文本 ============
    fun text(text: String) = apply { textFilter = TextFilter(text, MatchMode.EQUALS) }
    fun textContains(text: String) = apply { textFilter = TextFilter(text, MatchMode.CONTAINS) }
    fun textStartsWith(text: String) = apply { textFilter = TextFilter(text, MatchMode.STARTS_WITH) }
    fun textEndsWith(text: String) = apply { textFilter = TextFilter(text, MatchMode.ENDS_WITH) }
    fun textMatches(regex: String) = apply { textFilter = TextFilter(regex, MatchMode.MATCHES) }

    // ============ 描述 ============
    fun desc(desc: String) = apply { descFilter = DescFilter(desc, MatchMode.EQUALS) }
    fun descContains(desc: String) = apply { descFilter = DescFilter(desc, MatchMode.CONTAINS) }
    fun descStartsWith(desc: String) = apply { descFilter = DescFilter(desc, MatchMode.STARTS_WITH) }
    fun descEndsWith(desc: String) = apply { descFilter = DescFilter(desc, MatchMode.ENDS_WITH) }
    fun descMatches(regex: String) = apply { descFilter = DescFilter(regex, MatchMode.MATCHES) }

    // ============ ID ============
    fun id(id: String) = apply { idFilter = IdFilter(id, MatchMode.EQUALS) }
    fun idContains(id: String) = apply { idFilter = IdFilter(id, MatchMode.CONTAINS) }
    fun idStartsWith(id: String) = apply { idFilter = IdFilter(id, MatchMode.STARTS_WITH) }
    fun idEndsWith(id: String) = apply { idFilter = IdFilter(id, MatchMode.ENDS_WITH) }
    fun idMatches(regex: String) = apply { idFilter = IdFilter(regex, MatchMode.MATCHES) }

    // ============ 类名 ============
    fun className(name: String) = apply { classNameFilter = ClassNameFilter(name, MatchMode.EQUALS) }
    fun classNameContains(name: String) = apply { classNameFilter = ClassNameFilter(name, MatchMode.CONTAINS) }
    fun classNameStartsWith(name: String) = apply { classNameFilter = ClassNameFilter(name, MatchMode.STARTS_WITH) }
    fun classNameEndsWith(name: String) = apply { classNameFilter = ClassNameFilter(name, MatchMode.ENDS_WITH) }
    fun classNameMatches(regex: String) = apply { classNameFilter = ClassNameFilter(regex, MatchMode.MATCHES) }

    // ============ 包名 ============
    fun packageName(name: String) = apply { packageNameFilter = PackageNameFilter(name, MatchMode.EQUALS) }
    fun packageNameContains(name: String) = apply { packageNameFilter = PackageNameFilter(name, MatchMode.CONTAINS) }

    // ============ 布尔属性 ============
    fun clickable(v: Boolean = true) = apply { clickableFilter = v }
    fun enabled(v: Boolean = true) = apply { enabledFilter = v }
    fun scrollable(v: Boolean = true) = apply { scrollableFilter = v }
    fun checkable(v: Boolean = true) = apply { checkableFilter = v }
    fun checked(v: Boolean = true) = apply { checkedFilter = v }
    fun focusable(v: Boolean = true) = apply { focusableFilter = v }
    fun focused(v: Boolean = true) = apply { focusedFilter = v }
    fun longClickable(v: Boolean = true) = apply { longClickableFilter = v }

    // ============ 深度 ============
    fun depth(min: Int) = apply { depthMin = min }
    fun depth(min: Int, max: Int) = apply { depthMin = min; depthMax = max }

    // ============ 核心查找 ============

    /** 查找第一个匹配节点 */
    fun findOne(root: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        return findOneRecursive(root, 0)
    }

    /** 查找所有匹配节点 */
    fun findAll(root: AccessibilityNodeInfo): List<AccessibilityNodeInfo> {
        val result = mutableListOf<AccessibilityNodeInfo>()
        findAllRecursive(root, 0, result)
        return result
    }

    /** 检查是否存在匹配节点 */
    fun exists(root: AccessibilityNodeInfo): Boolean {
        val node = findOne(root)
        if (node != null) {
            try { node.recycle() } catch (_: Exception) {}
            return true
        }
        return false
    }

    /** 查找并点击第一个匹配节点 */
    fun findAndClick(root: AccessibilityNodeInfo): Boolean {
        val node = findOne(root) ?: return false
        val result = node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        try { node.recycle() } catch (_: Exception) {}
        return result
    }

    // ============ 内部实现 ============

    private fun findOneRecursive(node: AccessibilityNodeInfo, depth: Int): AccessibilityNodeInfo? {
        if (!matchesDepth(depth)) return null
        if (matches(node, depth)) return node

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findOneRecursive(child, depth + 1)
            if (result !== child) {
                try { child.recycle() } catch (_: Exception) {}
            }
            if (result != null) return result
        }
        return null
    }

    private fun findAllRecursive(node: AccessibilityNodeInfo, depth: Int, result: MutableList<AccessibilityNodeInfo>) {
        if (!matchesDepth(depth)) return
        if (matches(node, depth)) {
            result.add(node)
            return // 命中后不深入子节点
        }
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val sizeBefore = result.size
            findAllRecursive(child, depth + 1, result)
            if (result.size == sizeBefore) {
                try { child.recycle() } catch (_: Exception) {}
            }
        }
    }

    private fun matches(node: AccessibilityNodeInfo, depth: Int): Boolean {
        // 文本
        textFilter?.let { f ->
            val t = node.text?.toString() ?: ""
            if (!matchString(t, f.text, f.mode)) return false
        }
        // 描述
        descFilter?.let { f ->
            val d = node.contentDescription?.toString() ?: ""
            if (!matchString(d, f.desc, f.mode)) return false
        }
        // ID
        idFilter?.let { f ->
            val id = node.viewIdResourceName ?: ""
            if (!matchString(id, f.id, f.mode)) return false
        }
        // 类名
        classNameFilter?.let { f ->
            val name = node.className?.toString() ?: ""
            if (!matchString(name, f.name, f.mode)) return false
        }
        // 包名
        packageNameFilter?.let { f ->
            val pkg = node.packageName?.toString() ?: ""
            if (!matchString(pkg, f.name, f.mode)) return false
        }
        // 布尔属性
        if (clickableFilter != null && node.isClickable != clickableFilter) return false
        if (enabledFilter != null && node.isEnabled != enabledFilter) return false
        if (scrollableFilter != null && node.isScrollable != scrollableFilter) return false
        if (checkableFilter != null && node.isCheckable != checkableFilter) return false
        if (checkedFilter != null && node.isChecked != checkedFilter) return false
        if (focusableFilter != null && node.isFocusable != focusableFilter) return false
        if (focusedFilter != null && node.isFocused != focusedFilter) return false
        if (longClickableFilter != null && node.isLongClickable != longClickableFilter) return false
        return true
    }

    private fun matchesDepth(depth: Int): Boolean {
        depthMin?.let { if (depth < it) return false }
        depthMax?.let { if (depth > it) return false }
        return true
    }

    private fun matchString(value: String, expected: String, mode: MatchMode): Boolean {
        return when (mode) {
            MatchMode.EQUALS -> value == expected
            MatchMode.CONTAINS -> value.contains(expected)
            MatchMode.STARTS_WITH -> value.startsWith(expected)
            MatchMode.ENDS_WITH -> value.endsWith(expected)
            MatchMode.MATCHES -> try { value.matches(Regex(expected)) } catch (_: Exception) { false }
        }
    }
}
