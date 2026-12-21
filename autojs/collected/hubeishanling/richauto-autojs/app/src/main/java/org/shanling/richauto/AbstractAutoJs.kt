package org.shanling.richauto

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.view.WindowManager
import com.benjaminwan.ocrlibrary.OcrEngine
import org.shanling.richauto.app.SimpleActivityLifecycleCallbacks
import org.shanling.richauto.core.accessibility.AccessibilityBridgeImpl
import org.shanling.richauto.core.accessibility.AccessibilityNotificationObserver
import org.shanling.richauto.core.accessibility.AccessibilityService
import org.shanling.richauto.core.accessibility.LayoutInspector
import org.shanling.richauto.core.activity.ActivityInfoProvider
import org.shanling.richauto.core.console.GlobalConsole
import org.shanling.richauto.core.pref.Pref.registerOnSharedPreferenceChangeListener
import org.shanling.richauto.core.record.accessibility.AccessibilityActionRecorder
import org.shanling.richauto.engine.LoopBasedJavaScriptEngine
import org.shanling.richauto.engine.RootAutomatorEngine
import org.shanling.richauto.engine.ScriptEngineManager
import org.shanling.richauto.engine.ScriptEngineService
import org.shanling.richauto.engine.ScriptEngineServiceBuilder
import org.shanling.richauto.inrt.autojs.LoopBasedJavaScriptEngineWithDecryption
import org.shanling.richauto.rhino.InterruptibleAndroidContextFactory
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.AppUtils
import org.shanling.richauto.runtime.api.ScreenMetrics
import org.shanling.richauto.runtime.api.Shell
import org.shanling.richauto.runtime.api.WrappedShizuku
import org.shanling.richauto.script.AutoFileSource
import org.shanling.richauto.script.JavaScriptSource
import org.shanling.richauto.theme.ThemeColorManager
import org.shanling.richauto.tool.UiHandler
import org.shanling.richauto.util.StringUtils
import org.shanling.richauto.util.ViewUtils
import org.shanling.richauto.BuildConfig
import org.shanling.richauto.R
import org.mozilla.javascript.ContextFactory
import java.io.File

/**
 * Created by Stardust on Nov 29, 2017.
 * Modified by SuperMonster003 as of Jun 10, 2022.
 * Transformed by SuperMonster003 on Oct 10, 2022.
 * Modified by LZX284 (https://github.com/LZX284) as of Sep 30, 2023.
 */
abstract class AbstractAutoJs protected constructor(val application: Application) {

    val applicationContext: Context = application.applicationContext
    val appUtils by lazy { createAppUtils(applicationContext) }
    val globalConsole by lazy { createGlobalConsole() }

    val rapidOcrEngine by lazy { OcrEngine(applicationContext) }

    val layoutInspector = LayoutInspector(applicationContext)
    val uiHandler = UiHandler(applicationContext)
    val infoProvider = ActivityInfoProvider(applicationContext)
    val scriptEngineService: ScriptEngineService = run {
        val scriptEngineManager = ScriptEngineManager(applicationContext)
        scriptEngineManager.registerEngine(JavaScriptSource.ENGINE) {
            val rt = createRuntime()
            when (isInrt) {
                true -> LoopBasedJavaScriptEngineWithDecryption(rt, applicationContext)
                else -> LoopBasedJavaScriptEngine(rt, applicationContext)
            }.also { it.runtime = rt }
        }
        initContextFactory()
        scriptEngineManager.registerEngine(AutoFileSource.ENGINE) { RootAutomatorEngine(applicationContext) }
        ScriptEngineServiceBuilder()
            .uiHandler(uiHandler)
            .globalConsole(globalConsole)
            .engineManger(scriptEngineManager)
            .build()
            .also { ScriptEngineService.setInstance(it) }
    }

    val notificationObserver = AccessibilityNotificationObserver(applicationContext)

    private val accessibilityActionRecorder = AccessibilityActionRecorder()

    init {
        addAccessibilityServiceDelegates()
        registerActivityLifecycleCallbacks()
        WrappedShizuku.onCreate()
        ThemeColorManager.init()
    }

    private fun initContextFactory() {
        ContextFactory.initGlobal(InterruptibleAndroidContextFactory(File(applicationContext.cacheDir, "classes")))
    }

    protected open fun createRuntime(): ScriptRuntime = ScriptRuntime.Builder()
        .setConsole(globalConsole)
        .setUiHandler(uiHandler)
        .setAccessibilityBridge(createAccessibilityBridge())
        .setAppUtils(appUtils)
        .setShellSupplier { Shell(applicationContext, true) }
        .build()

    fun createAccessibilityBridge() = AccessibilityBridgeImpl(this)

    private fun addAccessibilityServiceDelegates() {
        AccessibilityService.addDelegate(100, infoProvider)
        AccessibilityService.addDelegate(200, notificationObserver)
        AccessibilityService.addDelegate(300, accessibilityActionRecorder)
    }

    private fun registerActivityLifecycleCallbacks() {
        application.registerActivityLifecycleCallbacks(object : SimpleActivityLifecycleCallbacks() {

            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                ScreenMetrics.init(activity)
                appUtils.setCurrentActivity(activity)
                registerOnSharedPreferenceChangeListener { _, key ->
                    if (key == StringUtils.key(R.string.key_keep_screen_on_when_in_foreground)) {
                        configKeepScreenOnWhenInForeground(activity)
                    }
                }
            }

            override fun onActivityPaused(activity: Activity) = appUtils.setCurrentActivity(null)

            override fun onActivityResumed(activity: Activity) {
                configKeepScreenOnWhenInForeground(activity)
                appUtils.setCurrentActivity(activity)
            }

            private fun configKeepScreenOnWhenInForeground(activity: Activity) {
                if (ViewUtils.isKeepScreenOnWhenInForegroundAllPages) {
                    activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                } else {
                    activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                }
            }
        })
    }

    open fun createAppUtils(context: Context) = AppUtils(context)

    open fun createGlobalConsole() = GlobalConsole(uiHandler)

    companion object {

        @JvmStatic
        @Suppress("KotlinConstantConditions")
        val isInrt get() = BuildConfig.isInrt

    }

}