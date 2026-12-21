package com.autotreajs.cxx.api

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.os.Handler
import android.os.Looper
import android.text.InputType
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * TreaJsDialogsModule - 快捷对话框API
 * 对应AutoX的 dialogs 模块
 *
 * 使用 android.app.AlertDialog（非 androidx），兼容 API 24-35
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsDialogsModule(
    private val context: Context,
    private val mainHandler: Handler = Handler(Looper.getMainLooper())
) {
    private val defaultTimeoutMs = 60_000L

    private fun getActivity(): Activity? {
        return com.autotreajs.cxx.core.TreaJsApp.getInstance().runtime.appApi.currentActivity
            ?: (context as? Activity)
    }

    // ---- 简单提示 ----

    fun alert(title: String = "提示", message: String, positiveText: String = "确定") {
        mainHandler.post {
            val activity = getActivity() ?: return@post
            AlertDialog.Builder(activity)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(positiveText, null)
                .setCancelable(true)
                .show()
        }
    }

    /** 同步确认对话框 */
    fun confirm(
        title: String = "确认",
        message: String,
        positiveText: String = "确定",
        negativeText: String = "取消",
        timeoutMs: Long = defaultTimeoutMs
    ): Boolean {
        val latch = CountDownLatch(1)
        val result = AtomicReference(false)
        mainHandler.post {
            val activity = getActivity()
            if (activity == null) {
                latch.countDown()
                return@post
            }
            val dialog = AlertDialog.Builder(activity)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(positiveText) { _, _ ->
                    result.set(true)
                    latch.countDown()
                }
                .setNegativeButton(negativeText) { _, _ ->
                    result.set(false)
                    latch.countDown()
                }
                .setCancelable(true)
                .show()
            dialog.setOnCancelListener {
                result.set(false)
                latch.countDown()
            }
        }
        return try {
            latch.await(timeoutMs, TimeUnit.MILLISECONDS) && result.get()
        } catch (_: InterruptedException) {
            false
        }
    }

    // ---- 输入框 ----

    fun rawInput(
        title: String = "输入",
        hint: String = "",
        prefill: String = "",
        timeoutMs: Long = defaultTimeoutMs
    ): String? {
        val latch = CountDownLatch(1)
        val result = AtomicReference<String?>(null)
        mainHandler.post {
            val activity = getActivity()
            if (activity == null) {
                latch.countDown()
                return@post
            }
            val density = activity.resources.displayMetrics.density
            val input = EditText(activity).apply {
                setHint(hint)
                setText(prefill)
                inputType = InputType.TYPE_CLASS_TEXT
                isSingleLine = true
                setSelectAllOnFocus(true)
            }
            val container = LinearLayout(activity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding((16 * density).toInt(), (8 * density).toInt(), (16 * density).toInt(), 0)
                addView(input, LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ))
            }
            val dialog = AlertDialog.Builder(activity)
                .setTitle(title)
                .setView(container)
                .setPositiveButton("确定") { _, _ ->
                    result.set(input.text.toString())
                    latch.countDown()
                }
                .setNegativeButton("取消") { _, _ ->
                    result.set(null)
                    latch.countDown()
                }
                .setCancelable(true)
                .show()
            dialog.setOnCancelListener {
                result.set(null)
                latch.countDown()
            }
            input.requestFocus()
        }
        return try {
            latch.await(timeoutMs, TimeUnit.MILLISECONDS)
            result.get()
        } catch (_: InterruptedException) {
            null
        }
    }

    // ---- 选择框 ----

    fun select(
        title: String = "请选择",
        items: List<String>,
        selectedIndex: Int = -1,
        timeoutMs: Long = defaultTimeoutMs
    ): Int {
        if (items.isEmpty()) return -1
        val latch = CountDownLatch(1)
        val result = AtomicReference(-1)
        val checked = AtomicReference(selectedIndex.coerceAtLeast(-1))
        mainHandler.post {
            val activity = getActivity()
            if (activity == null) {
                latch.countDown()
                return@post
            }
            val dialog = AlertDialog.Builder(activity)
                .setTitle(title)
                .setSingleChoiceItems(
                    items.toTypedArray(),
                    selectedIndex.coerceAtLeast(0)
                ) { _, which -> checked.set(which) }
                .setPositiveButton("确定") { _, _ ->
                    result.set(checked.get())
                    latch.countDown()
                }
                .setNegativeButton("取消") { _, _ ->
                    result.set(-1)
                    latch.countDown()
                }
                .setCancelable(true)
                .show()
            dialog.setOnCancelListener {
                result.set(-1)
                latch.countDown()
            }
        }
        return try {
            latch.await(timeoutMs, TimeUnit.MILLISECONDS)
            result.get()
        } catch (_: InterruptedException) {
            -1
        }
    }

    fun multiSelect(
        title: String = "多选",
        items: List<String>,
        selectedIndices: IntArray = intArrayOf(),
        timeoutMs: Long = defaultTimeoutMs
    ): BooleanArray? {
        if (items.isEmpty()) return BooleanArray(0)
        val latch = CountDownLatch(1)
        val result = AtomicReference<BooleanArray?>(null)
        mainHandler.post {
            val activity = getActivity()
            if (activity == null) {
                latch.countDown()
                return@post
            }
            val checked = BooleanArray(items.size)
            for (i in selectedIndices) {
                if (i in checked.indices) checked[i] = true
            }
            val dialog = AlertDialog.Builder(activity)
                .setTitle(title)
                .setMultiChoiceItems(
                    items.toTypedArray(),
                    checked
                ) { _, which, isChecked -> checked[which] = isChecked }
                .setPositiveButton("确定") { _, _ ->
                    result.set(checked)
                    latch.countDown()
                }
                .setNegativeButton("取消") { _, _ ->
                    result.set(null)
                    latch.countDown()
                }
                .setCancelable(true)
                .show()
            dialog.setOnCancelListener {
                result.set(null)
                latch.countDown()
            }
        }
        return try {
            latch.await(timeoutMs, TimeUnit.MILLISECONDS)
            result.get()
        } catch (_: InterruptedException) {
            null
        }
    }

    fun menu(
        title: String = "菜单",
        items: List<String>,
        timeoutMs: Long = defaultTimeoutMs
    ): Int = select(title, items, timeoutMs = timeoutMs)
}
