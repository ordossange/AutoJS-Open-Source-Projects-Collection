package com.autotreajs.cxx.api

import android.content.Context
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.provider.Settings
import android.util.DisplayMetrics
import android.view.WindowManager
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * TreaJsDeviceModule - 设备信息/操作API
 * 对应AutoX的 device 对象
 */
class TreaJsDeviceModule(
    private val context: Context,
    @Suppress("unused") private val handler: Handler
) {
    data class DeviceInfo(
        val brand: String = Build.BRAND,
        val model: String = Build.MODEL,
        val product: String = Build.PRODUCT,
        val device: String = Build.DEVICE,
        val board: String = Build.BOARD,
        val manufacturer: String = Build.MANUFACTURER,
        val sdkInt: Int = Build.VERSION.SDK_INT,
        val release: String = Build.VERSION.RELEASE,
        val screenWidth: Int = 0,
        val screenHeight: Int = 0,
        val density: Float = 0f,
        val androidId: String = "",
        val serial: String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) Build.getSerial() else Build.SERIAL,
        val fingerprint: String = Build.FINGERPRINT,
        val isRooted: Boolean = false,
        val cpuAbi: String = Build.SUPPORTED_ABIS.joinToString(",")
    )

    /** 缓存 root 检测结果 - 只检测一次 */
    @Volatile
    private var cachedRootResult: Boolean? = null

    fun getDeviceInfo(): DeviceInfo {
        val metrics = getDisplayMetrics()

        val androidId = Settings.Secure.getString(
            context.contentResolver, Settings.Secure.ANDROID_ID
        )

        val root = cachedRootResult ?: run {
            val result = try {
                val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "id"))
                val exitCode = process.waitFor()
                process.destroy()
                exitCode == 0
            } catch (e: Exception) {
                File("/system/app/Superuser.apk").exists() ||
                File("/system/bin/su").exists() ||
                File("/system/xbin/su").exists()
            }
            cachedRootResult = result
            result
        }

        return DeviceInfo(
            screenWidth = metrics.widthPixels,
            screenHeight = metrics.heightPixels,
            density = metrics.density,
            androidId = androidId ?: "",
            isRooted = root
        )
    }

    /** 共享的 DisplayMetrics 对象，避免每次获取尺寸时都重新创建 */
    private val cachedMetrics = DisplayMetrics()

    private fun getDisplayMetrics(): DisplayMetrics {
        @Suppress("DEPRECATION")
        (context.getSystemService(Context.WINDOW_SERVICE) as WindowManager)
            .defaultDisplay.getRealMetrics(cachedMetrics)
        return cachedMetrics
    }

    fun getScreenWidth(): Int = getDisplayMetrics().widthPixels

    fun getScreenHeight(): Int = getDisplayMetrics().heightPixels

    fun captureScreen(): String? {
        return try {
            val path = File(Environment.getExternalStorageDirectory(), "TreaJs/screenshots")
            path.mkdirs()
            val file = File(path, "screenshot_${System.currentTimeMillis()}.png")

            // 1) 优先使用 MediaProjection（无 root 即可）
            val proj = ScreenCaptureHelper.captureTo(file)
            if (proj && file.exists() && file.length() > 0) {
                return file.absolutePath
            }

            // 2) 回退到 shell screencap（需要 root）
            val process = Runtime.getRuntime().exec(
                arrayOf("screencap", "-p", file.absolutePath)
            )
            val done = process.waitFor(SCREENSHOT_TIMEOUT_SEC, TimeUnit.SECONDS)
            if (!done) {
                process.destroyForcibly()
                return null
            }
            process.destroy()

            if (file.exists() && file.length() > 0) {
                file.absolutePath
            } else {
                val fallback = File("/sdcard/screenshot_${System.currentTimeMillis()}.png")
                val p2 = Runtime.getRuntime().exec(
                    arrayOf("screencap", "-p", fallback.absolutePath)
                )
                val done2 = p2.waitFor(SCREENSHOT_TIMEOUT_SEC, TimeUnit.SECONDS)
                if (!done2) {
                    p2.destroyForcibly()
                    return null
                }
                p2.destroy()
                if (fallback.exists() && fallback.length() > 0) {
                    fallback.absolutePath
                } else null
            }
        } catch (e: Exception) {
            null
        }
    }

    fun isScreenOn(): Boolean {
        return try {
            val pm = context.getSystemService(Context.POWER_SERVICE) as android.os.PowerManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT_WATCH) {
                pm.isInteractive
            } else {
                @Suppress("DEPRECATION")
                pm.isScreenOn
            }
        } catch (e: Exception) {
            true
        }
    }

    fun wakeUp() {
        try {
            // 使用数组形式以避免 Runtime.exec(String) 的字符串分割歧义
            Runtime.getRuntime().exec(arrayOf("input", "keyevent", "26"))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun vibrate(milliseconds: Long) {
        try {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as android.os.Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(
                    android.os.VibrationEffect.createOneShot(
                        milliseconds,
                        android.os.VibrationEffect.DEFAULT_AMPLITUDE
                    )
                )
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(milliseconds)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /** 获取电量百分比 (0-100) */
    fun getBatteryLevel(): Int {
        return try {
            val bm = context.getSystemService(Context.BATTERY_SERVICE) as android.os.BatteryManager
            bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY)
        } catch (e: Exception) {
            -1
        }
    }

    /** 是否在充电 */
    fun isCharging(): Boolean {
        return try {
            val intent = context.registerReceiver(
                null,
                android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED)
            )
            val status = intent?.getIntExtra(android.os.BatteryManager.EXTRA_STATUS, -1) ?: -1
            status == android.os.BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == android.os.BatteryManager.BATTERY_STATUS_FULL
        } catch (e: Exception) {
            false
        }
    }

    /** 网络是否可用 */
    fun isNetworkAvailable(): Boolean {
        return try {
            val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                cm.activeNetwork != null && cm.getNetworkCapabilities(cm.activeNetwork) != null
            } else {
                @Suppress("DEPRECATION")
                cm.activeNetworkInfo?.isConnected == true
            }
        } catch (e: Exception) {
            false
        }
    }

    /** 网络类型: wifi / mobile / none */
    fun getNetworkType(): String {
        return try {
            val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                val caps = cm.getNetworkCapabilities(cm.activeNetwork)
                when {
                    caps == null -> "none"
                    caps.hasTransport(android.net.NetworkCapabilities.TRANSPORT_WIFI) -> "wifi"
                    caps.hasTransport(android.net.NetworkCapabilities.TRANSPORT_CELLULAR) -> "mobile"
                    caps.hasTransport(android.net.NetworkCapabilities.TRANSPORT_ETHERNET) -> "ethernet"
                    else -> "other"
                }
            } else {
                @Suppress("DEPRECATION")
                when (cm.activeNetworkInfo?.type) {
                    android.net.ConnectivityManager.TYPE_WIFI -> "wifi"
                    android.net.ConnectivityManager.TYPE_MOBILE -> "mobile"
                    android.net.ConnectivityManager.TYPE_ETHERNET -> "ethernet"
                    else -> "other"
                }
            }
        } catch (e: Exception) {
            "none"
        }
    }

    /** 设备总内存 (MB) */
    fun getTotalMemory(): Long {
        return try {
            java.io.File("/proc/meminfo").useLines { lines ->
                lines.firstOrNull { it.startsWith("MemTotal") }
                    ?.replace(Regex("[^0-9]"), "")
                    ?.toLongOrNull()
                    ?.div(1024) ?: 0L
            }
        } catch (e: Exception) {
            0L
        }
    }

    /** 设备可用内存 (MB) */
    fun getAvailableMemory(): Long {
        val rt = Runtime.getRuntime()
        return (rt.freeMemory() + (rt.maxMemory() - rt.totalMemory())) / (1024 * 1024)
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun info() = this@TreaJsDeviceModule.getDeviceInfo()
            fun width() = this@TreaJsDeviceModule.getScreenWidth()
            fun height() = this@TreaJsDeviceModule.getScreenHeight()
            fun capture() = this@TreaJsDeviceModule.captureScreen()
            fun isScreenOn() = this@TreaJsDeviceModule.isScreenOn()
            fun wakeUp() = this@TreaJsDeviceModule.wakeUp()
            fun vibrate(ms: Long) = this@TreaJsDeviceModule.vibrate(ms)
            fun battery() = this@TreaJsDeviceModule.getBatteryLevel()
            fun isCharging() = this@TreaJsDeviceModule.isCharging()
            fun isNetworkAvailable() = this@TreaJsDeviceModule.isNetworkAvailable()
            fun networkType() = this@TreaJsDeviceModule.getNetworkType()
            fun totalMemory() = this@TreaJsDeviceModule.getTotalMemory()
            fun availableMemory() = this@TreaJsDeviceModule.getAvailableMemory()
        }
    }

    companion object {
        /** 截图最长等待 10 秒 */
        private const val SCREENSHOT_TIMEOUT_SEC = 10L
    }
}
