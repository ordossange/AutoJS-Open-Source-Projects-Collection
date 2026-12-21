package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.util.Log
import org.apache.logging.log4j.Level
import org.apache.logging.log4j.Marker
import org.apache.logging.log4j.message.Message
import org.apache.logging.log4j.message.MessageFactory
import org.apache.logging.log4j.message.ParameterizedMessageFactory
import org.apache.logging.log4j.spi.AbstractLogger
import org.apache.logging.log4j.spi.ExtendedLogger
import org.apache.logging.log4j.spi.LoggerContext
import org.apache.logging.log4j.spi.LoggerContextFactory
import org.apache.logging.log4j.spi.Provider
import java.net.URI
import java.util.concurrent.ConcurrentHashMap

/**
 * The log4j provider of the plugin (roadmap D26, P0.1): POI logs through log4j-api 2.24, which has no backend on
 * Android. Warnings and errors go to logcat under [TAG]; everything below WARN is disabled, so POI skips building those
 * messages. The provider is listed in `META-INF/services/org.apache.logging.log4j.spi.Provider` and named by the
 * `log4j.provider` system property, so the API finds it without scanning other jars and never prints the "could not
 * find a logging provider" status error.
 * zh-CN: 插件的 log4j provider (路线图 D26, P0.1): POI 经 log4j-api 2.24 记录日志, 后者在 Android 上没有后端. 警告与错误以 [TAG]
 * 写入 logcat; WARN 以下全部禁用, POI 因而不构造这些消息. provider 登记在 `META-INF/services/org.apache.logging.log4j.spi.Provider`,
 * 并由系统属性 `log4j.provider` 指定, API 无需扫描其他 jar 即可找到它, 也不会打印 "could not find a logging provider" 状态错误.
 */
internal object AndroidLog4j {

    const val TAG = "TallySheetPOI"

    /** Minimum level forwarded to logcat. zh-CN: 转发到 logcat 的最低级别. */
    val THRESHOLD: Level = Level.WARN

    fun install() {
        if (System.getProperty(PROVIDER_PROPERTY) == null) {
            System.setProperty(PROVIDER_PROPERTY, AndroidLog4jProvider::class.java.name)
        }
    }

    private const val PROVIDER_PROPERTY = "log4j.provider"

    fun enabled(level: Level): Boolean = level.isMoreSpecificThan(THRESHOLD)

}

/**
 * Registered through the service file; needs a public no argument constructor (kept by the R8 rules).
 * zh-CN: 经服务文件登记; 需要公开的无参构造函数 (由 R8 规则保留).
 */
class AndroidLog4jProvider : Provider(PRIORITY, API_VERSIONS, AndroidLog4jContextFactory::class.java) {

    override fun getLoggerContextFactory(): LoggerContextFactory = FACTORY

    private companion object {
        // Above the priority 10 of log4j-core, should it ever be on the class path. zh-CN: 高于 log4j-core 的优先级 10.
        const val PRIORITY = 100
        // The provider API version log4j-api 2.24 accepts. zh-CN: log4j-api 2.24 接受的 provider API 版本.
        const val API_VERSIONS = "2.6.0"
        val FACTORY = AndroidLog4jContextFactory()
    }

}

/** zh-CN: 只有一个上下文的工厂. */
class AndroidLog4jContextFactory : LoggerContextFactory {

    override fun getContext(fqcn: String?, loader: ClassLoader?, externalContext: Any?, currentContext: Boolean): LoggerContext =
        AndroidLog4jContext

    override fun getContext(
        fqcn: String?,
        loader: ClassLoader?,
        externalContext: Any?,
        currentContext: Boolean,
        configLocation: URI?,
        name: String?,
    ): LoggerContext = AndroidLog4jContext

    override fun removeContext(context: LoggerContext?) = Unit

    override fun isClassLoaderDependent(): Boolean = false

}

internal object AndroidLog4jContext : LoggerContext {

    private val loggers = ConcurrentHashMap<String, ExtendedLogger>()

    override fun getExternalContext(): Any? = null

    override fun getLogger(name: String): ExtendedLogger = loggers.getOrPut(name) { AndroidLog4jLogger(name) }

    override fun getLogger(name: String, messageFactory: MessageFactory?): ExtendedLogger = getLogger(name)

    override fun hasLogger(name: String): Boolean = loggers.containsKey(name)

    override fun hasLogger(name: String, messageFactory: MessageFactory?): Boolean = hasLogger(name)

    override fun hasLogger(name: String, messageFactoryClass: Class<out MessageFactory>?): Boolean = hasLogger(name)

}

/**
 * zh-CN: 把 WARN 及以上转发到 android.util.Log 的记录器.
 */
internal class AndroidLog4jLogger(name: String) : AbstractLogger(name, ParameterizedMessageFactory.INSTANCE) {

    override fun getLevel(): Level = AndroidLog4j.THRESHOLD

    override fun logMessage(fqcn: String?, level: Level, marker: Marker?, message: Message?, t: Throwable?) {
        val text = "$name: ${message?.formattedMessage.orEmpty()}"
        try {
            if (level.isMoreSpecificThan(Level.ERROR)) Log.e(AndroidLog4j.TAG, text, t) else Log.w(AndroidLog4j.TAG, text, t)
        } catch (_: RuntimeException) {
            // The android.jar stub of the JVM unit tests throws "not mocked"; POI then logs to stderr instead.
            // zh-CN: JVM 单元测试的 android.jar 桩会抛出 "not mocked"; 此时 POI 的日志改写到 stderr.
            System.err.println("${AndroidLog4j.TAG} $level $text")
            t?.printStackTrace()
        }
    }

    private fun on(level: Level) = AndroidLog4j.enabled(level)

    override fun isEnabled(level: Level, marker: Marker?, message: Message?, t: Throwable?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: CharSequence?, t: Throwable?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: Any?, t: Throwable?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, t: Throwable?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, vararg params: Any?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, p0: Any?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?) = on(level)
    override fun isEnabled(level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?,
    ) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?, p5: Any?,
    ) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?, p5: Any?,
        p6: Any?,
    ) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?, p5: Any?,
        p6: Any?, p7: Any?,
    ) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?, p5: Any?,
        p6: Any?, p7: Any?, p8: Any?,
    ) = on(level)
    override fun isEnabled(
        level: Level, marker: Marker?, message: String?, p0: Any?, p1: Any?, p2: Any?, p3: Any?, p4: Any?, p5: Any?,
        p6: Any?, p7: Any?, p8: Any?, p9: Any?,
    ) = on(level)

}
