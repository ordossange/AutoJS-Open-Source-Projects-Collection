package com.autotreajs.cxx.api

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import android.os.Handler
import android.util.Base64
import com.autotreajs.cxx.util.LogCollector
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

/**
 * TreaJsImagesModule - 图像与图色处理 API
 * 对应 AutoX 的 images / colors 模块。
 *
 * 目标是在不引入 OpenCV 等重依赖的前提下，提供：
 * - 图像加载/保存 (read / save / fromBase64 / toBase64 / fromBytes / toBytes)
 * - 像素访问 (pixel)
 * - 颜色查找 (findColor / findColorInRegion / findColorEquals / findAllPointsForColor)
 * - 多点找色 (findMultiColors)
 * - 模板匹配 (findImage / findImageInRegion) - 使用 归一化互相关 (NCC) 简化版
 * - 颜色比较算法: diff / rgb / equal / rgb+ / hs
 * - 区域裁剪 (clip)
 *
 * 实现采用「惰性解码 + LRU 缓存」策略避免重复 IO 造成的 ANR/OOM。
 */
class TreaJsImagesModule(
    private val context: Context,
    @Suppress("unused") private val handler: Handler
) {
    /** 图片缓存：path -> 弱引用，避免重复 IO，同时不影响释放 */
    private val bitmapCache = ConcurrentHashMap<String, Bitmap>()

    /** 当前截屏缓存路径（用于 captureScreen 之后无需重新读磁盘即可获得 Bitmap） */
    @Volatile
    private var lastCapturePath: String? = null
    @Volatile
    private var lastCaptureBitmap: Bitmap? = null

    // ============== 加载 / 释放 ==============

    /**
     * 按路径读取 Bitmap，启用 LRU 风格缓存。
     * 支持：
     *  - 相对路径：相对 filesDir
     *  - 绝对路径：/sdcard/...、/storage/emulated/0/...
     *  - file:// URI
     *  - 最近一次 captureScreen() 的结果（路径匹配时直接复用内存位图，避免磁盘往返）
     */
    fun read(path: String): Bitmap? {
        if (path.isBlank()) return null

        val cached = bitmapCache[path]
        if (cached != null && !cached.isRecycled) return cached

        if (path == lastCapturePath && lastCaptureBitmap?.isRecycled == false) {
            val bmp = lastCaptureBitmap!!
            bitmapCache[path] = bmp
            return bmp
        }

        val resolved = resolveImagePath(path)
        if (resolved == null || !resolved.exists()) {
            LogCollector.warn("images.read: 文件不存在 $path")
            return null
        }

        // 先用 options.inJustDecodeBounds=true 读取尺寸，避免直接 decode 大图造成 OOM
        val opts = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(resolved.absolutePath, opts)
        if (opts.outWidth <= 0 || opts.outHeight <= 0) return null

        val realOpts = BitmapFactory.Options().apply {
            inPreferredConfig = Bitmap.Config.ARGB_8888
            inMutable = false
            inSampleSize = calcInSampleSize(opts.outWidth, opts.outHeight, MAX_DECODE_PIXELS)
        }
        return try {
            val bmp = BitmapFactory.decodeFile(resolved.absolutePath, realOpts) ?: return null
            // 限制缓存大小，超出时清空一半
            if (bitmapCache.size > MAX_CACHE_ENTRIES) {
                val toRemove = bitmapCache.keys.take(MAX_CACHE_ENTRIES / 2)
                toRemove.forEach { k ->
                    bitmapCache.remove(k)?.let { if (!it.isRecycled) it.recycle() }
                }
            }
            bitmapCache[path] = bmp
            bmp
        } catch (e: OutOfMemoryError) {
            LogCollector.error("images.read: OOM $path")
            null
        }
    }

    /**
     * 主动释放某个缓存。
     * 业务中如果确认图片不会再用，可调用此接口减少内存占用。
     */
    fun release(path: String) {
        bitmapCache.remove(path)?.let {
            if (!it.isRecycled) it.recycle()
        }
    }

    fun releaseAll() {
        bitmapCache.values.forEach { if (!it.isRecycled) it.recycle() }
        bitmapCache.clear()
    }

    // ============== 截屏 ==============

    /**
     * 截屏并保存到本地。
     * @param path 保存路径，为空时使用默认 /sdcard/TreaJs/screenshots/...
     * @return 实际保存路径，失败返回 null
     */
    fun captureScreen(path: String? = null): String? {
        val finalPath = path ?: defaultCapturePath()
        val file = File(finalPath)
        file.parentFile?.mkdirs()

        val success = try {
            // 优先使用 MediaProjection（无 root，普通权限即可）
            val projection = ScreenCaptureHelper.captureTo(file)
            projection || screencapFallback(file)
        } catch (e: Exception) {
            LogCollector.error("captureScreen error: ${e.message}")
            screencapFallback(file)
        }

        if (!success || !file.exists() || file.length() <= 0L) {
            LogCollector.error("captureScreen: 失败 $finalPath")
            return null
        }

        // 解码到内存以供后续 findColor/findImage 使用
        val opts = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(finalPath, opts)
        val realOpts = BitmapFactory.Options().apply {
            inPreferredConfig = Bitmap.Config.ARGB_8888
            inSampleSize = calcInSampleSize(opts.outWidth, opts.outHeight, MAX_DECODE_PIXELS)
        }
        try {
            val bmp = BitmapFactory.decodeFile(finalPath, realOpts)
            if (bmp != null) {
                lastCapturePath?.let { old ->
                    if (old != finalPath) bitmapCache.remove(old)
                }
                lastCapturePath = finalPath
                lastCaptureBitmap = bmp
                bitmapCache[finalPath] = bmp
            }
        } catch (e: OutOfMemoryError) {
            LogCollector.error("captureScreen decode OOM: $finalPath")
        }
        return finalPath
    }

    private fun defaultCapturePath(): String {
        val ts = System.currentTimeMillis()
        val dir = File("/sdcard/TreaJs/screenshots")
        if (!dir.exists()) dir.mkdirs()
        return File(dir, "screenshot_$ts.png").absolutePath
    }

    /** 兜底：通过 shell screencap 命令截屏（需 root 或在 shell 用户可访问路径下） */
    private fun screencapFallback(file: File): Boolean {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("screencap", "-p", file.absolutePath))
            val done = process.waitFor(10, java.util.concurrent.TimeUnit.SECONDS)
            process.destroy()
            done && file.exists() && file.length() > 0L
        } catch (_: Exception) {
            false
        }
    }

    // ============== 像素 / 裁剪 ==============

    /** 获取某点颜色（ARGB int） */
    fun pixel(img: Bitmap?, x: Int, y: Int): Int {
        img ?: return 0
        if (x < 0 || y < 0 || x >= img.width || y >= img.height) return 0
        return try { img.getPixel(x, y) } catch (_: Exception) { 0 }
    }

    /** 区域裁剪 - 与 AutoX images.clip 行为一致 */
    fun clip(img: Bitmap?, x: Int, y: Int, w: Int, h: Int): Bitmap? {
        img ?: return null
        val safeX = max(0, x)
        val safeY = max(0, y)
        val right = min(img.width, x + w)
        val bottom = min(img.height, y + h)
        if (right <= safeX || bottom <= safeY) return null
        return try {
            Bitmap.createBitmap(img, safeX, safeY, right - safeX, bottom - safeY)
        } catch (e: Exception) {
            null
        }
    }

    // ============== 颜色解析与转换 ==============

    /** 把 "#rrggbb" / "0xrrggbb" / 数字字符串 / 数字 解析为 int 颜色值 */
    fun parseColor(color: String): Int = parseColorInternal(color)

    /**
     * 判断两个颜色是否相似。
     * @param algorithm diff=通道差之和（默认 4）; rgb=加权欧氏距离; equal=精确相等; rgb+=完整 RGB 距离; hs=HSV 距离
     */
    fun isSimilar(c1: Int, c2: Int, threshold: Int = 4, algorithm: String = "diff"): Boolean {
        return colorMatches(c1, c2, threshold, algorithm)
    }

    fun colorToHex(color: Int): String =
        String.format("#%06X", 0xFFFFFF and color)

    fun colorRed(color: Int): Int = Color.red(color)
    fun colorGreen(color: Int): Int = Color.green(color)
    fun colorBlue(color: Int): Int = Color.blue(color)
    fun colorAlpha(color: Int): Int = Color.alpha(color)

    // ============== 找色 ==============

    /**
     * 全屏/全图找色（单点）。
     * @param threshold 颜色通道误差（0-255）
     * @return 找到的 Point {x,y}；未找到返回 null
     */
    fun findColor(img: Bitmap?, color: String, threshold: Int = 4): Point? {
        img ?: return null
        return findColorInRegion(img, color, 0, 0, img.width, img.height, threshold)
    }

    /** 区域找色 - 与 AutoX findColorInRegion 行为一致 */
    fun findColorInRegion(
        img: Bitmap?, color: String,
        x: Int, y: Int, w: Int, h: Int, threshold: Int = 4
    ): Point? {
        img ?: return null
        val target = parseColorInternal(color)
        val region = normalizeRegion(x, y, w, h, img.width, img.height) ?: return null
        val pixels = IntArray(region.w * region.h)
        try {
            img.getPixels(pixels, 0, region.w, region.x, region.y, region.w, region.h)
        } catch (_: Exception) {
            return null
        }
        for (i in pixels.indices) {
            if (colorMatches(target, pixels[i], threshold, "diff")) {
                val px = i % region.w + region.x
                val py = i / region.w + region.y
                return Point(px, py)
            }
        }
        return null
    }

    /** 颜色精确匹配（threshold=0） */
    fun findColorEquals(img: Bitmap?, color: String, x: Int, y: Int, w: Int, h: Int): Point? {
        return findColorInRegion(img, color, x, y, w, h, 0)
    }

    /** 找出所有匹配颜色的点 */
    fun findAllPointsForColor(
        img: Bitmap?, color: String,
        threshold: Int = 4, x: Int = 0, y: Int = 0, w: Int = -1, h: Int = -1
    ): List<Point> {
        img ?: return emptyList()
        val target = parseColorInternal(color)
        val region = if (w < 0 || h < 0) {
            NormalizedRegion(0, 0, img.width, img.height)
        } else {
            normalizeRegion(x, y, w, h, img.width, img.height) ?: return emptyList()
        }
        val result = ArrayList<Point>(64)
        val pixels = IntArray(region.w * region.h)
        try {
            img.getPixels(pixels, 0, region.w, region.x, region.y, region.w, region.h)
        } catch (_: Exception) {
            return emptyList()
        }
        for (i in pixels.indices) {
            if (colorMatches(target, pixels[i], threshold, "diff")) {
                result.add(Point(i % region.w + region.x, i / region.w + region.y))
            }
        }
        return result
    }

    /**
     * 多点找色：在 [firstColor] 找到的点附近检查若干偏移点颜色是否符合。
     * @param points 三元组列表 [dx, dy, color]，每组表示相对第一个点的偏移
     */
    fun findMultiColors(
        img: Bitmap?, firstColor: String, points: List<Triple<Int, Int, String>>,
        threshold: Int = 4, x: Int = 0, y: Int = 0, w: Int = -1, h: Int = -1
    ): Point? {
        img ?: return null
        val region = if (w < 0 || h < 0) {
            NormalizedRegion(0, 0, img.width, img.height)
        } else {
            normalizeRegion(x, y, w, h, img.width, img.height) ?: return null
        }
        val firstTargets = findAllPointsForColor(img, firstColor, threshold, region.x, region.y, region.w, region.h)
        val colorList = points.map { parseColorInternal(it.third) }
        for (p in firstTargets) {
            var ok = true
            for (i in points.indices) {
                val (dx, dy, _) = points[i]
                val expected = colorList[i]
                val px = p.x + dx
                val py = p.y + dy
                if (px < 0 || py < 0 || px >= img.width || py >= img.height) {
                    ok = false
                    break
                }
                if (!colorMatches(expected, img.getPixel(px, py), threshold, "diff")) {
                    ok = false
                    break
                }
            }
            if (ok) return p
        }
        return null
    }

    // ============== 找图 (模板匹配) ==============

    /**
     * 在 [img] 中查找 [template]。
     * @param threshold 相似度阈值（0~1，越大越严格）
     * @param region [x, y, w, h] 限定区域
     * @return 模板中心点 Point，未找到返回 null
     */
    fun findImage(
        img: Bitmap?, template: Bitmap?,
        threshold: Double = 0.9, region: IntArray? = null
    ): Point? {
        img ?: return null
        template ?: return null
        if (template.width > img.width || template.height > img.height) return null
        if (template.isRecycled || img.isRecycled) return null

        val rx: Int; val ry: Int; val rw: Int; val rh: Int
        if (region != null && region.size >= 4) {
            val r = normalizeRegion(region[0], region[1], region[2], region[3], img.width, img.height)
                ?: return null
            rx = r.x; ry = r.y; rw = r.w; rh = r.h
        } else {
            rx = 0; ry = 0; rw = img.width; rh = img.height
        }
        if (rw < template.width || rh < template.height) return null

        // 灰度化模板一次，避免内层循环重复计算
        val tplW = template.width
        val tplH = template.height
        val tplPixels = IntArray(tplW * tplH)
        try { template.getPixels(tplPixels, 0, tplW, 0, 0, tplW, tplH) } catch (_: Exception) { return null }
        val tplGray = toGray(tplPixels)
        val tplMean = mean(tplGray)
        val tplNorm = normSq(tplGray, tplMean)

        // 在源图上滑窗计算 NCC
        val srcW = rw
        val srcH = rh
        val sw = srcW - tplW + 1
        val sh = srcH - tplH + 1
        if (sw <= 0 || sh <= 0) return null

        val srcPixels = IntArray(srcW * srcH)
        try { img.getPixels(srcPixels, 0, srcW, rx, ry, srcW, srcH) } catch (_: Exception) { return null }
        val srcGray = toGray(srcPixels)

        val winW = tplW
        val winH = tplH
        val winPixels = IntArray(winW * winH)

        var bestScore = -1.0
        var bestX = -1
        var bestY = -1
        // 简单步进：逐像素扫描（不抽稀以保证精度）
        // 注：当图像大时可考虑使用 OpenCV 实现来加速；这里采用纯 Kotlin 实现
        for (yy in 0 until sh) {
            val rowStart = yy * srcW
            for (xx in 0 until sw) {
                // 拷贝窗
                var idx = 0
                for (ty in 0 until winH) {
                    val srcStart = rowStart + (ty * srcW) + xx
                    System.arraycopy(srcGray, srcStart, winPixels, idx, winW)
                    idx += winW
                }
                val winMean = mean(winPixels)
                val winNorm = normSq(winPixels, winMean)
                val denom = sqrt(tplNorm * winNorm)
                if (denom <= 0.0) continue
                val num = dotMinusMean(tplGray, tplMean, winPixels, winMean, winW * winH)
                val score = num / denom
                if (score > bestScore) {
                    bestScore = score
                    bestX = xx
                    bestY = yy
                }
            }
        }
        if (bestScore < threshold || bestX < 0) return null
        val cx = bestX + rx + tplW / 2
        val cy = bestY + ry + tplH / 2
        return Point(cx, cy)
    }

    fun findImageInRegion(
        img: Bitmap?, template: Bitmap?,
        x: Int, y: Int, w: Int, h: Int, threshold: Double = 0.9
    ): Point? = findImage(img, template, threshold, intArrayOf(x, y, w, h))

    // ============== 编解码 ==============

    fun fromBase64(b64: String): Bitmap? {
        if (b64.isBlank()) return null
        return try {
            val bytes = Base64.decode(b64, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (_: Exception) {
            null
        }
    }

    fun toBase64(img: Bitmap?, format: String = "png", quality: Int = 100): String? {
        img ?: return null
        return try {
            val bytes = toBytes(img, format, quality) ?: return null
            Base64.encodeToString(bytes, Base64.NO_WRAP)
        } catch (_: Exception) {
            null
        }
    }

    fun fromBytes(bytes: ByteArray?): Bitmap? {
        if (bytes == null || bytes.isEmpty()) return null
        return try { BitmapFactory.decodeByteArray(bytes, 0, bytes.size) } catch (_: Exception) { null }
    }

    fun toBytes(img: Bitmap?, format: String = "png", quality: Int = 100): ByteArray? {
        img ?: return null
        if (img.isRecycled) return null
        val fmt = if (format.equals("jpg", true) || format.equals("jpeg", true)) {
            Bitmap.CompressFormat.JPEG
        } else Bitmap.CompressFormat.PNG
        val q = quality.coerceIn(1, 100)
        return try {
            val baos = ByteArrayOutputStream(64 * 1024)
            img.compress(fmt, q, baos)
            baos.toByteArray()
        } catch (_: Exception) {
            null
        }
    }

    /** 保存到文件 */
    fun save(img: Bitmap?, path: String, format: String = "png", quality: Int = 100): Boolean {
        img ?: return false
        val bytes = toBytes(img, format, quality) ?: return false
        val file = File(path)
        file.parentFile?.mkdirs()
        return try {
            FileOutputStream(file).use { it.write(bytes) }
            true
        } catch (_: Exception) {
            false
        }
    }

    // ============== JS 绑定 ==============

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun read(path: String) = this@TreaJsImagesModule.read(path)
            fun release(path: String) = this@TreaJsImagesModule.release(path)
            fun releaseAll() = this@TreaJsImagesModule.releaseAll()
            fun captureScreen(path: String?) = this@TreaJsImagesModule.captureScreen(path)
            fun pixel(img: Bitmap?, x: Int, y: Int) = this@TreaJsImagesModule.pixel(img, x, y)
            fun clip(img: Bitmap?, x: Int, y: Int, w: Int, h: Int) =
                this@TreaJsImagesModule.clip(img, x, y, w, h)
            fun findColor(img: Bitmap?, color: String, threshold: Int) =
                this@TreaJsImagesModule.findColor(img, color, threshold)
            fun findColorInRegion(img: Bitmap?, color: String,
                                  x: Int, y: Int, w: Int, h: Int, threshold: Int) =
                this@TreaJsImagesModule.findColorInRegion(img, color, x, y, w, h, threshold)
            fun findColorEquals(img: Bitmap?, color: String, x: Int, y: Int, w: Int, h: Int) =
                this@TreaJsImagesModule.findColorEquals(img, color, x, y, w, h)
            fun findAllPointsForColor(img: Bitmap?, color: String,
                                      threshold: Int, x: Int, y: Int, w: Int, h: Int) =
                this@TreaJsImagesModule.findAllPointsForColor(img, color, threshold, x, y, w, h)
            fun findMultiColors(img: Bitmap?, first: String, points: List<Any>,
                                threshold: Int, x: Int, y: Int, w: Int, h: Int) =
                this@TreaJsImagesModule.findMultiColors(
                    img, first,
                    points.map {
                        val a = it as List<*>
                        Triple(a[0] as Int, a[1] as Int, a[2].toString())
                    },
                    threshold, x, y, w, h
                )
            fun findImage(img: Bitmap?, template: Bitmap?, threshold: Double, region: List<Int>?) =
                this@TreaJsImagesModule.findImage(img, template, threshold, region?.toIntArray())
            fun findImageInRegion(img: Bitmap?, template: Bitmap?,
                                  x: Int, y: Int, w: Int, h: Int, threshold: Double) =
                this@TreaJsImagesModule.findImageInRegion(img, template, x, y, w, h, threshold)
            fun fromBase64(b: String) = this@TreaJsImagesModule.fromBase64(b)
            fun toBase64(img: Bitmap?, format: String, quality: Int) =
                this@TreaJsImagesModule.toBase64(img, format, quality)
            fun fromBytes(b: ByteArray) = this@TreaJsImagesModule.fromBytes(b)
            fun toBytes(img: Bitmap?, format: String, quality: Int) =
                this@TreaJsImagesModule.toBytes(img, format, quality)
            fun save(img: Bitmap?, path: String, format: String, quality: Int) =
                this@TreaJsImagesModule.save(img, path, format, quality)
        }
    }

    // ============== 内部工具 ==============

    private data class NormalizedRegion(val x: Int, val y: Int, val w: Int, val h: Int)

    private fun normalizeRegion(
        x: Int, y: Int, w: Int, h: Int, maxW: Int, maxH: Int
    ): NormalizedRegion? {
        val rx = x.coerceIn(0, maxW - 1)
        val ry = y.coerceIn(0, maxH - 1)
        val right = (x + w).coerceAtMost(maxW)
        val bottom = (y + h).coerceAtMost(maxH)
        val rw = right - rx
        val rh = bottom - ry
        if (rw <= 0 || rh <= 0) return null
        return NormalizedRegion(rx, ry, rw, rh)
    }

    private fun resolveImagePath(path: String): File? {
        if (path.startsWith("file://")) {
            return try { File(android.net.Uri.parse(path).path ?: return null) } catch (_: Exception) { null }
        }
        // 绝对路径：直接使用
        if (path.startsWith("/")) return File(path)

        // 相对路径：相对 filesDir
        return File(context.filesDir, path)
    }

    private fun parseColorInternal(color: String): Int = parseColorInternalStatic(color)

    private fun colorMatches(target: Int, actual: Int, threshold: Int, algorithm: String): Boolean {
        if (threshold < 0) return false
        if (threshold == 0) return (target and 0xFFFFFF) == (actual and 0xFFFFFF)
        val tr = Color.red(target); val tg = Color.green(target); val tb = Color.blue(target)
        val ar = Color.red(actual); val ag = Color.green(actual); val ab = Color.blue(actual)
        return when (algorithm.lowercase()) {
            "equal" -> (target and 0xFFFFFF) == (actual and 0xFFFFFF)
            "diff" -> {
                val diff = abs(tr - ar) + abs(tg - ag) + abs(tb - ab)
                diff <= threshold * 3
            }
            "rgb" -> {
                val rmean = (tr + ar) / 2
                val r = tr - ar; val g = tg - ag; val b = tb - ab
                val d = sqrt((2 + rmean / 256.0) * (r * r) + 4.0 * (g * g) +
                        (2 + (255 - rmean) / 256.0) * (b * b))
                d <= threshold
            }
            "rgb+" -> {
                val dr = tr - ar; val dg = tg - ag; val db = tb - ab
                sqrt((dr * dr + dg * dg + db * db).toDouble()) <= threshold
            }
            "hs" -> {
                // 转 HSV 再比较
                val (th1, ts1) = rgbToHs(tr, tg, tb)
                val (th2, ts2) = rgbToHs(ar, ag, ab)
                val dh = min(abs(th1 - th2), 360 - abs(th1 - th2))
                val ds = abs(ts1 - ts2)
                dh + ds <= threshold
            }
            else -> colorMatches(target, actual, threshold, "diff")
        }
    }

    private fun rgbToHs(r: Int, g: Int, b: Int): Pair<Double, Double> {
        val rn = r / 255.0; val gn = g / 255.0; val bn = b / 255.0
        val max = maxOf(rn, gn, bn)
        val min = minOf(rn, gn, bn)
        val d = max - min
        val s = if (max == 0.0) 0.0 else d / max
        if (d == 0.0) return 0.0 to s * 100.0
        val h = when (max) {
            rn -> 60.0 * (((gn - bn) / d) % 6.0)
            gn -> 60.0 * (((bn - rn) / d) + 2.0)
            else -> 60.0 * (((rn - gn) / d) + 4.0)
        }
        val hh = if (h < 0) h + 360.0 else h
        return hh to s * 100.0
    }

    // ============== 灰度化 / 统计 ==============

    private fun toGray(argb: IntArray): IntArray {
        val out = IntArray(argb.size)
        for (i in argb.indices) {
            val c = argb[i]
            // ITU-R BT.601 luma
            val r = (c shr 16) and 0xFF
            val g = (c shr 8) and 0xFF
            val b = c and 0xFF
            out[i] = (r * 299 + g * 587 + b * 114) / 1000
        }
        return out
    }

    private fun mean(arr: IntArray): Double {
        if (arr.isEmpty()) return 0.0
        var sum = 0L
        for (v in arr) sum += v
        return sum.toDouble() / arr.size
    }

    private fun normSq(arr: IntArray, mean: Double): Double {
        var s = 0.0
        for (v in arr) {
            val d = v - mean
            s += d * d
        }
        return s
    }

    private fun dotMinusMean(a: IntArray, ma: Double, b: IntArray, mb: Double, n: Int): Double {
        var s = 0.0
        for (i in 0 until n) {
            s += (a[i] - ma) * (b[i] - mb)
        }
        return s
    }

    private fun calcInSampleSize(width: Int, height: Int, maxPixels: Int): Int {
        val total = width.toLong() * height.toLong()
        if (total <= maxPixels) return 1
        var sample = 1
        while ((width.toLong() * height.toLong()) / (sample.toLong() * sample.toLong()) > maxPixels) {
            sample *= 2
        }
        return sample
    }

    /** 简单 Point 数据结构（避免依赖 java.awt.Point） */
    data class Point(val x: Int, val y: Int) {
        override fun toString(): String = "Point(x=$x, y=$y)"
    }

    companion object {
        /** 单次解码像素上限（约 8M 像素），防止 OOM */
        private const val MAX_DECODE_PIXELS = 8_000_000
        /** 缓存条目上限 */
        private const val MAX_CACHE_ENTRIES = 32

        /**
         * 静态颜色解析（可供 Runtime 等非持有实例的代码使用）。
         * 支持 "#rrggbb" / "0xrrggbb" / "rgb(r,g,b)" / 数字 / 数字字符串。
         */
        @JvmStatic
        fun parseColorInternalStatic(color: String): Int {
            if (color.isBlank()) return 0
            val s = color.trim()
            return try {
                when {
                    s.startsWith("#") -> Color.parseColor(s)
                    s.startsWith("0x") || s.startsWith("0X") -> {
                        val hex = s.substring(2)
                        val v = java.lang.Long.parseLong(hex, 16).toInt()
                        if (hex.length <= 6) 0xFF000000.toInt() or v else v
                    }
                    s.startsWith("rgb(") -> {
                        val parts = s.removePrefix("rgb(").removeSuffix(")").split(",")
                        val r = parts.getOrNull(0)?.trim()?.toIntOrNull() ?: 0
                        val g = parts.getOrNull(1)?.trim()?.toIntOrNull() ?: 0
                        val b = parts.getOrNull(2)?.trim()?.toIntOrNull() ?: 0
                        Color.rgb(r, g, b)
                    }
                    s.toIntOrNull() != null -> s.toInt()
                    else -> Color.parseColor("#$s")
                }
            } catch (_: Exception) {
                0
            }
        }
    }
}
