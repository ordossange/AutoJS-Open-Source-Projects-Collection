package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.lang.reflect.InvocationTargetException
import java.net.URL
import java.net.URLClassLoader
import java.util.concurrent.TimeUnit
import kotlin.system.exitProcess

/**
 * Android has no AWT, so the engine must never reach it (roadmap D28, D36): [AwtFreeScenario] runs in a class loader
 * that loads this module and its libraries itself and refuses `java.awt`, `javax.imageio`, `sun.awt`, `sun.java2d` and
 * `sun.font`. A `NoClassDefFoundError` there names the class the engine reached.
 *
 * The scenario runs in a JVM of its own, started without the verification of application classes: ART resolves a class
 * only when the code using it runs, while the HotSpot verifier loads the classes a method refers to before it runs (POI's
 * `Units` names `java.awt.geom.Rectangle2D` in a method the engine never calls), which would refuse code that is fine on
 * Android.
 *
 * One refusal is expected and only reported (`HANDLED`): POI catches it itself, see [AwtBlockingLoader.TOLERATED].
 *
 * zh-CN: Android 没有 AWT, 引擎绝不能触达它 (路线图 D28, D36): [AwtFreeScenario] 运行在一个自行加载本模块及其库, 并拒绝 `java.awt`,
 * `javax.imageio`, `sun.awt`, `sun.java2d` 与 `sun.font` 的类加载器中. 在其中出现的 `NoClassDefFoundError` 指出引擎触达的类.
 * 该流程在一个单独的 JVM 中运行, 启动时关闭应用类的校验: ART 只在用到某个类的代码执行时才解析它, 而 HotSpot 的校验器会在方法执行前加载其引用的类
 * (POI 的 `Units` 在一个引擎从不调用的方法中引用了 `java.awt.geom.Rectangle2D`), 会拒绝在 Android 上没有问题的代码.
 * 有一处拒绝是预期的, 只作报告 (`HANDLED`): POI 自行捕获它, 见 [AwtBlockingLoader.TOLERATED].
 */
class AwtFreeTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun theWriteEngineNeverReachesAwt() {
        val classPath = System.getProperty("java.class.path").split(File.pathSeparator).filter { it.isNotBlank() }
        assertTrue("the test class path is visible", classPath.size > 1)
        val home = File(System.getProperty("java.home"), "bin")
        val java = File(home, "java.exe").takeIf { it.isFile } ?: File(home, "java")
        // An argument file keeps the long class path off the command line (Windows limits it to 32 K characters).
        // zh-CN: 用参数文件传递很长的类路径, 不放在命令行上 (Windows 将其限制为 32 K 字符).
        val arguments = temp.newFile("awt-free.args")
        arguments.writeText("-cp \"" + classPath.joinToString(File.pathSeparator).replace('\\', '/') + "\"\n")
        val process = ProcessBuilder(
            java.path, "-XX:+UnlockDiagnosticVMOptions", "-XX:-BytecodeVerificationRemote", "@" + arguments.path, AwtFreeMain::class.java.name, temp.newFolder().path,
        ).redirectErrorStream(true).start()
        val output = StringBuilder()
        val reader = Thread { process.inputStream.bufferedReader().useLines { lines -> lines.forEach { synchronized(output) { output.appendLine(it) } } } }
        reader.start()
        val finished = process.waitFor(5, TimeUnit.MINUTES)
        if (!finished) process.destroyForcibly()
        reader.join(10_000)
        val text = synchronized(output) { output.toString() }
        assertTrue("the scenario finished in time:\n$text", finished)
        val lines = text.lines()
        assertEquals("refused classes:\n$text", "REFUSED ", lines.firstOrNull { it.startsWith("REFUSED ") })
        assertEquals("exit code:\n$text", 0, process.exitValue())
        assertEquals("steps:\n$text", "STEPS 15", lines.firstOrNull { it.startsWith("STEPS ") })
    }

}

/**
 * Runs [AwtFreeScenario] in an [AwtBlockingLoader] built from the class path of this JVM; prints `REFUSED <classes>` and
 * `STEPS <count>` and exits with 0 when the scenario finished.
 * zh-CN: 在由本 JVM 类路径构建的 [AwtBlockingLoader] 中运行 [AwtFreeScenario]; 输出 `REFUSED <类>` 与 `STEPS <数量>`, 流程完成时以 0 退出.
 */
internal object AwtFreeMain {

    @JvmStatic
    fun main(args: Array<String>) {
        val urls = System.getProperty("java.class.path").split(File.pathSeparator).filter { it.isNotBlank() }.map { File(it).toURI().toURL() }
        val loader = AwtBlockingLoader(urls.toTypedArray())
        var code = 1
        try {
            val scenario = Class.forName(AwtFreeScenario::class.java.name, true, loader)
            check(scenario.classLoader === loader) { "the scenario is not loaded apart" }
            val steps = scenario.getMethod("run", File::class.java).invoke(null, File(args[0])) as List<*>
            println("STEPS ${steps.size}")
            code = 0
        } catch (e: Throwable) {
            ((e as? InvocationTargetException)?.targetException ?: e).printStackTrace(System.out)
        } finally {
            println("HANDLED " + synchronized(loader.refused) { loader.handled.joinToString(",") })
            println("REFUSED " + synchronized(loader.refused) { loader.refused.joinToString(",") })
            System.out.flush()
        }
        exitProcess(code)
    }

}

/** Loads classes of [urls] child first and refuses AWT. zh-CN: 子优先加载 [urls] 中的类并拒绝 AWT. */
internal class AwtBlockingLoader(urls: Array<URL>) : URLClassLoader(urls, platformLoader()) {

    val refused = LinkedHashSet<String>()

    /** Refusals that POI catches itself ([TOLERATED]). zh-CN: POI 自行捕获的拒绝 ([TOLERATED]). */
    val handled = LinkedHashSet<String>()

    override fun loadClass(name: String, resolve: Boolean): Class<*> {
        if (BLOCKED.any { name.startsWith(it) }) {
            val tolerated = Throwable().stackTrace.any { frame -> TOLERATED.any { (type, method) -> frame.className == type && frame.methodName == method } }
            synchronized(refused) { if (tolerated) handled += name else refused += name }
            throw ClassNotFoundException("AWT is not available on Android: $name")
        }
        synchronized(this) {
            val loaded = findLoadedClass(name) ?: try {
                findClass(name)
            } catch (e: ClassNotFoundException) {
                return super.loadClass(name, resolve)
            }
            if (resolve) resolveClass(loaded)
            return loaded
        }
    }

    companion object {

        val BLOCKED = listOf("java.awt.", "javax.imageio.", "sun.awt.", "sun.java2d.", "sun.font.")

        /**
         * Callers whose AWT failure POI catches. The constructor of every `SXSSFSheet` (the streaming writer, roadmap D79)
         * builds an `AutoSizeColumnTracker`, which asks `SheetUtil.getDefaultCharWidthAsFloat` for the default character
         * width; without a font system POI catches the `NoClassDefFoundError` and answers 5 (`ignoreMissingFontSystem`,
         * true by default), on Android as well (the instrumented writer tests on the API 24 and API 33 AVDs). The width
         * only serves POI's own auto sizing, which the engine never uses (`ColumnAutoWidth` measures with `Paint`, D28).
         * zh-CN: POI 自行捕获其 AWT 失败的调用者. 每个 `SXSSFSheet` (流式写入器, 路线图 D79) 的构造函数都会建 `AutoSizeColumnTracker`, 后者向
         * `SheetUtil.getDefaultCharWidthAsFloat` 取默认字符宽度; 没有字体系统时 POI 捕获 `NoClassDefFoundError` 并返回 5
         * (`ignoreMissingFontSystem`, 默认 true), 在 Android 上同样如此 (API 24 与 API 33 AVD 上的写入器仪器测试). 该宽度只用于 POI 自己的
         * 自动列宽, 引擎从不使用 (`ColumnAutoWidth` 用 `Paint` 测量, D28).
         */
        val TOLERATED = listOf("org.apache.poi.xssf.streaming.AutoSizeColumnTracker" to "<init>")

        /**
         * The JDK platform loader, reached by reflection: unit tests compile against `android.jar`, which lacks it.
         * zh-CN: JDK 的平台类加载器, 经反射取得: 单元测试按 `android.jar` 编译, 其中没有该方法.
         */
        fun platformLoader(): ClassLoader = ClassLoader::class.java.getMethod("getPlatformClassLoader").invoke(null) as ClassLoader

    }

}
