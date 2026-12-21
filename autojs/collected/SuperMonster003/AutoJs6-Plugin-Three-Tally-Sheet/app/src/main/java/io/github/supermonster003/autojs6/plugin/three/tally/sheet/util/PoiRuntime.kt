package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.content.Context
import com.fasterxml.aalto.stax.EventFactoryImpl
import com.fasterxml.aalto.stax.InputFactoryImpl
import com.fasterxml.aalto.stax.OutputFactoryImpl
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.TextMeasurers
import org.apache.poi.openxml4j.util.ZipSecureFile
import org.apache.poi.util.DefaultTempFileCreationStrategy
import org.apache.poi.util.TempFile
import java.io.File

/**
 * Process wide Apache POI configuration (roadmap D26, D27, P0.1).
 *
 * - log4j: the API jar has no logging backend on Android, so [AndroidLog4j] forwards warnings and errors to logcat
 *   and drops the rest.
 * - StAX: the relocated factory lookup reads a system property first, so the aalto-xml factories are named directly
 *   instead of scanning `META-INF/services` on every lookup.
 * - Temporary files (SXSSF windows, encryption and decryption buffers) go to `cache/poifiles` of the plugin, which the
 *   system may clear.
 * - Zip bomb thresholds stay at the POI defaults ([zipSecureDefaults]); they are process wide statics, so a per call
 *   escape hatch must not change them while another operation runs (roadmap P2.1).
 *
 * zh-CN: 进程级 Apache POI 配置 (路线图 D26, D27, P0.1).
 * - log4j: API jar 在 Android 上没有日志后端, 由 [AndroidLog4j] 把警告与错误转发到 logcat, 其余丢弃.
 * - StAX: 重定位后的工厂查找先读系统属性, 因此直接指定 aalto-xml 工厂, 不必每次查找都扫描 `META-INF/services`.
 * - 临时文件 (SXSSF 窗口, 加解密缓冲) 写到插件的 `cache/poifiles`, 系统可清理.
 * - Zip 炸弹阈值保持 POI 默认值 ([zipSecureDefaults]); 它们是进程级静态量, 按次放宽的逃生选项不能在其他操作运行时修改它们
 *   (路线图 P2.1).
 */
internal object PoiRuntime {

    /** Directory of the POI temporary files under the cache directory. zh-CN: 缓存目录下 POI 临时文件的目录名. */
    const val TEMP_DIRECTORY = "poifiles"

    /**
     * Factory lookup keys of the StAX API after relocation (roadmap D27); the literals must stay unrelocated strings in
     * the app code.
     * zh-CN: 重定位后 StAX API 的工厂查找键 (路线图 D27); 在 app 代码中必须保持为未经重定位的字面量.
     */
    private const val STAX_PACKAGE = "io.github.supermonster003.shaded.javax.xml.stream"

    @Volatile
    private var installed = false

    fun install(context: Context) {
        if (installed) return
        synchronized(this) {
            if (installed) return
            AndroidLog4j.install()
            mapOf(
                "$STAX_PACKAGE.XMLInputFactory" to InputFactoryImpl::class.java.name,
                "$STAX_PACKAGE.XMLOutputFactory" to OutputFactoryImpl::class.java.name,
                "$STAX_PACKAGE.XMLEventFactory" to EventFactoryImpl::class.java.name,
            ).forEach { (key, value) ->
                if (System.getProperty(key) == null) System.setProperty(key, value)
            }
            TempFile.setTempFileCreationStrategy(DefaultTempFileCreationStrategy(tempDirectory(context)))
            // Roadmap D28 / D36: Android measures text and converts images; the engine never reaches AWT.
            // zh-CN: 路线图 D28 / D36: 由 Android 测量文字与转换图片; 引擎从不触达 AWT.
            TextMeasurers.installed = PaintTextMeasurer
            Images.transcoder = BitmapImageTranscoder
            installed = true
        }
    }

    fun tempDirectory(context: Context): File = File(context.applicationContext.cacheDir, TEMP_DIRECTORY)

    /**
     * The zip bomb thresholds in effect, for the capability report and the spike record.
     * zh-CN: 当前生效的 Zip 炸弹阈值, 供能力报告与 spike 记录使用.
     */
    fun zipSecureDefaults(): Map<String, Any> = linkedMapOf(
        "minInflateRatio" to ZipSecureFile.getMinInflateRatio(),
        "maxEntrySize" to ZipSecureFile.getMaxEntrySize(),
        "maxTextSize" to ZipSecureFile.getMaxTextSize(),
        "maxFileCount" to ZipSecureFile.getMaxFileCount(),
    )

}
