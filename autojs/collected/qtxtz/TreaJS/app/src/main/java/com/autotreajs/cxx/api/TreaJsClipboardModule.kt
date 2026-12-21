package com.autotreajs.cxx.api

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Handler
import android.os.Looper

/**
 * TreaJsClipboardModule - 剪贴板API
 * 对应AutoX的 setClip / getClip
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsClipboardModule(
    private val context: Context,
    private val mainHandler: Handler = Handler(Looper.getMainLooper())
) {
    private val clipboard: ClipboardManager =
        context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    fun setClip(text: String) {
        mainHandler.post {
            runCatching {
                val clip = ClipData.newPlainText("TreaJs", text)
                clipboard.setPrimaryClip(clip)
            }
        }
    }

    fun getClip(): String {
        val ref = java.util.concurrent.atomic.AtomicReference("")
        val latch = java.util.concurrent.CountDownLatch(1)
        mainHandler.post {
            ref.set(
                runCatching {
                    clipboard.primaryClip?.getItemAt(0)?.text?.toString() ?: ""
                }.getOrDefault("")
            )
            latch.countDown()
        }
        latch.await(3, java.util.concurrent.TimeUnit.SECONDS)
        return ref.get()
    }

    fun hasClip(): Boolean {
        return clipboard.hasPrimaryClip()
    }

    fun clearClip() {
        mainHandler.post {
            runCatching {
                clipboard.setPrimaryClip(ClipData.newPlainText("", ""))
            }
        }
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun set(text: String) = module.setClip(text)
            fun get() = module.getClip()
            fun has() = module.hasClip()
            fun clear() = module.clearClip()
        }
    }
}
