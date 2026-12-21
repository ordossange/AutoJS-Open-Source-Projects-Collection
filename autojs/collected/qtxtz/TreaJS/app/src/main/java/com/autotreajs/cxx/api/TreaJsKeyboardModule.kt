package com.autotreajs.cxx.api

import android.content.Context
import android.inputmethodservice.InputMethodService
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.KeyCharacterMap
import android.view.KeyEvent
import android.view.inputmethod.BaseInputConnection
import android.view.inputmethod.InputMethodManager
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * TreaJsKeyboardModule - 键盘输入模拟API
 * 对应AutoX的 Keyboard + ScriptIME 模块
 *
 * 策略：
 * 1. 优先使用无障碍服务的 ACTION_SET_TEXT 精准输入
 * 2. 回退到 shell input text（需 adb/root 权限）
 * 3. KeyEvent 通过无障碍 dispatchGesture 或 InputManager 注入
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsKeyboardModule(
    private val context: Context
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val inputTextQueue = mutableListOf<String>()

    /** 通过无障碍服务输入文本 - 需要无障碍服务持有焦点节点 */
    fun inputText(text: String): Boolean {
        if (text.isEmpty()) return false

        // 方式1：无障碍服务 ACTION_SET_TEXT
        val svc = com.autotreajs.cxx.service.TreaJsAccessibilityService.getInstance()
        if (svc != null) {
            val focused = svc.findFocus(
                android.view.accessibility.AccessibilityNodeInfo.FOCUS_INPUT
            )
            if (focused != null) {
                return try {
                    val args = android.os.Bundle()
                    args.putCharSequence(
                        android.view.accessibility.AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,
                        text
                    )
                    val result = focused.performAction(
                        android.view.accessibility.AccessibilityNodeInfo.ACTION_SET_TEXT, args
                    )
                    focused.recycle()
                    result
                } catch (_: Exception) {
                    false
                }
            }
        }

        // 方式2：Shell input text（需 adb 权限或 root）
        return try {
            val escaped = text.replace("'", "'\\''")
            val process = Runtime.getRuntime().exec(arrayOf("sh", "-c", "input text '$escaped'"))
            process.waitFor()
            process.exitValue() == 0
        } catch (_: Exception) {
            false
        }
    }

    /** 队列式输入文本 - 避免输入过快截断 */
    fun addInputQueue(text: String) {
        inputTextQueue.add(text)
    }

    /** 清空输入队列 */
    fun clearInputQueue() {
        inputTextQueue.clear()
    }

    /** 发送输入队列中的所有文本 */
    fun sendInputQueue(): Boolean {
        val combined = TextUtils.join("", inputTextQueue)
        clearInputQueue()
        return inputText(combined)
    }

    // ---- KeyEvent ----

    /** 发送按键按下事件 */
    fun downKeyCode(keyCode: Int): Boolean {
        return inputKeyEvent(KeyEvent.ACTION_DOWN, keyCode)
    }

    /** 发送按键抬起事件 */
    fun upKeyCode(keyCode: Int): Boolean {
        return inputKeyEvent(KeyEvent.ACTION_UP, keyCode)
    }

    /** 发送完整按键事件（按下+抬起） */
    fun pressKeyCode(keyCode: Int): Boolean {
        return downKeyCode(keyCode) && upKeyCode(keyCode)
    }

    /** 发送按键事件 */
    fun keyEvent(keyCode: Int): Boolean {
        return pressKeyCode(keyCode)
    }

    /** long press */
    fun longPress(keyCode: Int): Boolean {
        val down = inputKeyEvent(KeyEvent.ACTION_DOWN, keyCode)
        try { Thread.sleep(400) } catch (_: InterruptedException) {}
        val up = inputKeyEvent(KeyEvent.ACTION_UP, keyCode)
        return down && up
    }

    // ---- 方向键 ----

    fun up(): Boolean = pressKeyCode(KeyEvent.KEYCODE_DPAD_UP)
    fun down(): Boolean = pressKeyCode(KeyEvent.KEYCODE_DPAD_DOWN)
    fun left(): Boolean = pressKeyCode(KeyEvent.KEYCODE_DPAD_LEFT)
    fun right(): Boolean = pressKeyCode(KeyEvent.KEYCODE_DPAD_RIGHT)
    fun enter(): Boolean = pressKeyCode(KeyEvent.KEYCODE_ENTER)
    fun back(): Boolean = pressKeyCode(KeyEvent.KEYCODE_BACK)
    fun home(): Boolean = pressKeyCode(KeyEvent.KEYCODE_HOME)
    fun delete(): Boolean = pressKeyCode(KeyEvent.KEYCODE_DEL)
    fun tab(): Boolean = pressKeyCode(KeyEvent.KEYCODE_TAB)
    fun escape(): Boolean = pressKeyCode(KeyEvent.KEYCODE_ESCAPE)
    fun volumeUp(): Boolean = pressKeyCode(KeyEvent.KEYCODE_VOLUME_UP)
    fun volumeDown(): Boolean = pressKeyCode(KeyEvent.KEYCODE_VOLUME_DOWN)

    /** 粘贴剪贴板内容 - Ctrl+V */
    fun paste(): Boolean {
        val downCtrl = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_CTRL_LEFT)
        val downV = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_V)
        val upV = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_V)
        val upCtrl = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_CTRL_LEFT)
        return downCtrl && downV && upV && upCtrl
    }

    /** 全选 - Ctrl+A */
    fun selectAll(): Boolean {
        val downCtrl = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_CTRL_LEFT)
        val downA = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_A)
        val upA = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_A)
        val upCtrl = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_CTRL_LEFT)
        return downCtrl && downA && upA && upCtrl
    }

    /** 复制 - Ctrl+C */
    fun copy(): Boolean {
        val downCtrl = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_CTRL_LEFT)
        val downC = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_C)
        val upC = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_C)
        val upCtrl = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_CTRL_LEFT)
        return downCtrl && downC && upC && upCtrl
    }

    /** 剪切 - Ctrl+X */
    fun cut(): Boolean {
        val downCtrl = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_CTRL_LEFT)
        val downX = inputKeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_X)
        val upX = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_X)
        val upCtrl = inputKeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_CTRL_LEFT)
        return downCtrl && downX && upX && upCtrl
    }

    // ---- IME 相关 ----

    /** 切换到指定输入法 */
    fun switchInputMethod(imeId: String) {
        val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
            ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10+ 需要权限
            imm.setInputMethod(null, imeId)
        }
    }

    /** 显示输入法选择器 */
    fun showInputMethodPicker() {
        val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
        imm?.showInputMethodPicker()
    }

    /** 获取当前输入法是否激活 */
    fun isInputMethodActive(): Boolean {
        return com.autotreajs.cxx.service.TreaJsAccessibilityService.getInstance() != null
    }

    /** 获取已安装输入法列表 */
    fun getInputMethodList(): List<Map<String, String>> {
        val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
            ?: return emptyList()
        return imm.enabledInputMethodList.map { info ->
            mapOf(
                "id" to (info.id ?: ""),
                "packageName" to info.component.packageName,
                "className" to info.component.className
            )
        }
    }

    // ---- 内部实现 ----

    /**
     * 通过 Instrumentation 发送按键事件
     * 兼容 API 24-35: 使用 InputManager.injectInputEvent 的方式在非系统App不可用，
     * 改用 shell input keyevent 作为可靠回退
     */
    private fun inputKeyEvent(action: Int, keyCode: Int): Boolean {
        // 方式1：无障碍 dispatchGesture 不可用于按键 -> 通过 shell
        return try {
            val process = Runtime.getRuntime().exec(
                arrayOf("sh", "-c", "input keyevent $keyCode")
            )
            process.waitFor()
            process.exitValue() == 0
        } catch (_: Exception) {
            false
        }
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun input(text: String) = module.inputText(text)
            fun addQueue(text: String) = module.addInputQueue(text)
            fun sendQueue() = module.sendInputQueue()
            fun clearQueue() = module.clearInputQueue()
            fun down(keyCode: Int) = module.downKeyCode(keyCode)
            fun up(keyCode: Int) = module.upKeyCode(keyCode)
            fun press(keyCode: Int) = module.pressKeyCode(keyCode)
            fun longPress(keyCode: Int) = module.longPress(keyCode)
            fun paste() = module.paste()
            fun copy() = module.copy()
            fun cut() = module.cut()
            fun selectAll() = module.selectAll()
            fun up() = module.up()
            fun down() = module.down()
            fun left() = module.left()
            fun right() = module.right()
            fun enter() = module.enter()
            fun back() = module.back()
            fun home() = module.home()
            fun delete() = module.delete()
            fun tab() = module.tab()
        }
    }
}
