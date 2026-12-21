package com.autotreajs.cxx.api

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.PixelFormat
import android.graphics.Rect
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.util.DisplayMetrics
import android.util.Log
import android.view.Display
import android.view.WindowManager
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.autotreajs.cxx.core.TreaJsApp
import com.autotreajs.cxx.util.LogCollector
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * ScreenCaptureHelper - 基于 MediaProjection 的截屏辅助
 *
 * 与 shell screencap 不同，MediaProjection 在普通用户权限下即可工作，
 * 但需要先获取一次用户的「截屏授权」。本类维护一个单例 MediaProjection，
 * 第一次使用时通过 [requestPermission] 弹系统授权；授权后缓存 projection
 * 供后续 captureScreen() 直接复用，避免每次都重新申请。
 */
object ScreenCaptureHelper {

    private const val TAG = "ScreenCaptureHelper"

    @Volatile
    private var projection: MediaProjection? = null
    @Volatile
    private var virtualDisplay: VirtualDisplay? = null
    @Volatile
    private var imageReader: ImageReader? = null
    @Volatile
    private var displayWidth: Int = 0
    @Volatile
    private var displayHeight: Int = 0
    @Volatile
    private var displayDensity: Int = 1

    private val threadLock = Any()
    private var workerThread: HandlerThread? = null
    private var workerHandler: Handler? = null

    /**
     * 检查是否已授权
     */
    fun isReady(): Boolean = projection != null

    /**
     * 主动请求截屏权限。
     * 注意：调用方需提供 Activity 作为 [ActivityResultCallback] 的宿主。
     * 推荐做法：在 Activity 内启动 [intentSenderForResult] 并在 onActivityResult
     * 中调用 [onActivityResult] 喂回结果。
     */
    fun buildPermissionIntent(context: Context): Intent {
        val mpm = context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        return mpm.createScreenCaptureIntent()
    }

    /**
     * 用户授权回调
     */
    fun onActivityResult(context: Context, resultCode: Int, data: Intent?) {
        if (data == null) {
            LogCollector.warn("ScreenCaptureHelper: 用户取消授权")
            return
        }
        val mpm = context.getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        try {
            // 旧设备上需要 foregroundService 配合；这里采用简单方案
            val mp = mpm.getMediaProjection(resultCode, data)
            if (mp == null) {
                LogCollector.error("ScreenCaptureHelper: getMediaProjection 返回 null")
                return
            }
            initProjection(context, mp)
        } catch (e: Exception) {
            LogCollector.error("ScreenCaptureHelper init 失败: ${e.message}")
        }
    }

    private fun initProjection(context: Context, mp: MediaProjection) {
        // 清理旧的
        destroy()

        val metrics = DisplayMetrics()
        @Suppress("DEPRECATION")
        (context.getSystemService(Context.WINDOW_SERVICE) as WindowManager)
            .defaultDisplay.getRealMetrics(metrics)
        displayWidth = metrics.widthPixels
        displayHeight = metrics.heightPixels
        displayDensity = metrics.densityDpi

        ensureWorkerThread()

        try {
            imageReader = ImageReader.newInstance(
                displayWidth, displayHeight, PixelFormat.RGBA_8888, 2
            )
            virtualDisplay = mp.createVirtualDisplay(
                "TreaJsScreenCapture",
                displayWidth, displayHeight, displayDensity,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                imageReader!!.surface, null, workerHandler
            )
            projection = mp
            Log.i(TAG, "MediaProjection 初始化完成 ${displayWidth}x$displayHeight")
        } catch (e: Exception) {
            LogCollector.error("MediaProjection 初始化失败: ${e.message}")
            destroy()
        }
    }

    /**
     * 截屏到文件。失败回退到 false。
     */
    fun captureTo(file: File): Boolean {
        val proj = projection
        val ir = imageReader
        if (proj == null || ir == null) return false
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) return false

        val latch = CountDownLatch(1)
        var success = false
        try {
            proj.registerCallback(object : MediaProjection.Callback() {
                override fun onStop() {
                    super.onStop()
                    destroy()
                }
            }, workerHandler)

            val image = try {
                ir.acquireLatestImage()
            } catch (e: Exception) {
                null
            }
            if (image == null) {
                latch.countDown()
                return false
            }
            try {
                val planes = image.planes
                val buffer = planes[0].buffer
                val pixelStride = planes[0].pixelStride
                val rowStride = planes[0].rowStride
                val rowPadding = rowStride - pixelStride * displayWidth
                val bmp = Bitmap.createBitmap(
                    displayWidth + rowPadding / pixelStride, displayHeight, Bitmap.Config.ARGB_8888
                )
                bmp.copyPixelsFromBuffer(buffer)
                val target = if (rowPadding > 0) {
                    Bitmap.createBitmap(bmp, 0, 0, displayWidth, displayHeight)
                } else bmp
                try {
                    FileOutputStream(file).use { out ->
                        target.compress(Bitmap.CompressFormat.PNG, 100, out)
                    }
                    success = true
                } catch (e: Exception) {
                    LogCollector.error("截屏写文件失败: ${e.message}")
                } finally {
                    if (target !== bmp) target.recycle()
                    bmp.recycle()
                }
            } finally {
                try { image.close() } catch (_: Exception) {}
                latch.countDown()
            }
        } catch (e: Exception) {
            LogCollector.error("MediaProjection captureTo 错误: ${e.message}")
        }
        latch.await(5, TimeUnit.SECONDS)
        return success
    }

    fun destroy() {
        synchronized(threadLock) {
            try { virtualDisplay?.release() } catch (_: Exception) {}
            try { imageReader?.close() } catch (_: Exception) {}
            try { projection?.stop() } catch (_: Exception) {}
            virtualDisplay = null
            imageReader = null
            projection = null
        }
    }

    private fun ensureWorkerThread() {
        if (workerThread == null) {
            synchronized(threadLock) {
                if (workerThread == null) {
                    val t = HandlerThread("TreaJs-ScreenCapture").apply { start() }
                    workerThread = t
                    workerHandler = Handler(t.looper)
                }
            }
        }
    }
}
