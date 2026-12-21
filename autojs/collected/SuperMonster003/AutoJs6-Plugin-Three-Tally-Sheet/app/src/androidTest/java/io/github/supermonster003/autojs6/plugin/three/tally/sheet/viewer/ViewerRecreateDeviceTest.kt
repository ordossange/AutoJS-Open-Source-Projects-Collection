package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.os.SystemClock
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.HostAppearance
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.HostAppearanceReader
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.Collections

/**
 * Roadmap D467 (Q277) on a device: the host appearance read last outlives the process, so a screen opened later starts
 * with it and is not recreated when the read on resume brings the same appearance; and a recreated viewer stays visible
 * to its script session throughout, while a viewer that really stops is hidden.
 * zh-CN: 在设备上验证路线图 D467 (Q277): 上次读到的宿主外观在进程结束后仍保留, 之后打开的界面以它启动, 恢复时读到相同外观不会重建;
 * 重建中的查看器对脚本会话始终可见, 真正停止的查看器才不可见.
 */
@RunWith(AndroidJUnit4::class)
class ViewerRecreateDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private var saved: Map<String, *> = emptyMap<String, Any?>()

    @Before
    fun keepSnapshot() {
        saved = prefs().all.toMap()
    }

    @After
    fun restoreSnapshot() {
        val editor = prefs().edit().clear()
        saved.forEach { (key, value) ->
            when (value) {
                is String -> editor.putString(key, value)
                is Boolean -> editor.putBoolean(key, value)
                is Int -> editor.putInt(key, value)
            }
        }
        editor.commit()
        forget()
    }

    @Test
    fun theHostAppearanceReadLastOutlivesTheProcess() {
        val host = HostAppearance("zh-Hans-CN", true, 0xFF3366CC.toInt(), 0xFFCC6633.toInt())
        HostAppearanceReader.accept(context, host)
        forget()
        assertEquals("a new process starts with the snapshot read last", host, HostAppearanceReader.cached(context))
        // The resolved appearance a screen starts with equals the one after the read, so nothing is recreated.
        // zh-CN: 界面启动时解析出的外观与读取之后的相同, 因此不会重建.
        val first = AppearancePreferences.resolve(context, HostAppearanceReader.cached(context))
        HostAppearanceReader.accept(context, host)
        assertEquals(first, AppearancePreferences.resolve(context, HostAppearanceReader.cached(context)))

        HostAppearanceReader.accept(context, null)
        forget()
        assertNull("a missing host is kept as missing", HostAppearanceReader.cached(context))
    }

    @Test
    fun aRecreatedViewerStaysVisibleToItsSession() {
        val file = File(context.cacheDir, "device-recreate.xlsx").apply { delete() }
        XSSFWorkbook().use { workbook ->
            workbook.createSheet("Data").createRow(0).createCell(0).setCellValue("a")
            FileOutputStream(file).use { out -> workbook.write(out) }
        }
        val afterStop = Collections.synchronizedList(mutableListOf<Pair<Boolean, Boolean>>())
        val watcher = object : Application.ActivityLifecycleCallbacks {
            override fun onActivityPostStopped(activity: Activity) {
                if (activity is ThreeTallySheetViewerActivity) afterStop += activity.isChangingConfigurations to model(activity).sessionVisible()
            }
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit
            override fun onActivityStarted(activity: Activity) = Unit
            override fun onActivityResumed(activity: Activity) = Unit
            override fun onActivityPaused(activity: Activity) = Unit
            override fun onActivityStopped(activity: Activity) = Unit
            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
            override fun onActivityDestroyed(activity: Activity) = Unit
        }
        val application = context.applicationContext as Application
        application.registerActivityLifecycleCallbacks(watcher)
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                val before = awaitVisible(scenario)
                scenario.recreate()
                val after = awaitVisible(scenario)
                assertSame("the recreated viewer keeps its model", before, after)
                // An appearance refresh may add a recreation of its own; every stop so far is one and leaves it visible.
                // zh-CN: 外观刷新可能再引起一次重建; 到此为止的每次停止都是重建, 且视图仍可见.
                val recreations = afterStop.toList()
                assertTrue("stops while recreating: $recreations", recreations.isNotEmpty() && recreations.all { it == (true to true) })

                scenario.moveToState(Lifecycle.State.CREATED)
                // The scenario returns once onStop ran; the post-stop callback follows on the main thread.
                // zh-CN: onStop 执行后场景即返回; 停止后的回调随后在主线程上执行.
                InstrumentationRegistry.getInstrumentation().waitForIdleSync()
                assertEquals("a viewer that really stops is hidden", false to false, afterStop.last())
                assertFalse(after.sessionVisible())
                scenario.moveToState(Lifecycle.State.RESUMED)
                assertTrue(awaitVisible(scenario).sessionVisible())
            }
        } finally {
            application.unregisterActivityLifecycleCallbacks(watcher)
            file.delete()
        }
    }

    private fun awaitVisible(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var model: ViewerViewModel? = null
            scenario.onActivity { model = model(it) }
            model?.takeIf { it.sessionVisible() && it.document.phase == ViewerDocument.Phase.Ready }?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer did not become visible")
            SystemClock.sleep(50)
        }
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun prefs() = context.getSharedPreferences(HostAppearanceReader.FILE, Context.MODE_PRIVATE)

    /** Drops the in-memory snapshot, as a new process would start. zh-CN: 丢弃内存中的快照, 相当于新进程启动. */
    private fun forget() {
        val type = HostAppearanceReader::class.java
        type.getDeclaredField("cache").apply { isAccessible = true }.set(null, null)
        type.getDeclaredField("restored").apply { isAccessible = true }.setBoolean(null, false)
    }

    private companion object {
        const val TIMEOUT_MS = 30_000L
    }
}
