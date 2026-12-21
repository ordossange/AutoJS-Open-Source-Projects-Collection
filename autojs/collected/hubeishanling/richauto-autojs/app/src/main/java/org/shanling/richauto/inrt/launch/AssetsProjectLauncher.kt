package org.shanling.richauto.inrt.launch

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.util.Log
import org.shanling.richauto.execution.ExecutionConfig
import org.shanling.richauto.execution.ScriptExecution
import org.shanling.richauto.inrt.LogActivity
import org.shanling.richauto.inrt.Pref
import org.shanling.richauto.inrt.autojs.AutoJs
import org.shanling.richauto.pio.PFiles
import org.shanling.richauto.pio.UncheckedIOException
import org.shanling.richauto.project.ProjectConfig
import org.shanling.richauto.script.JavaScriptFileSource
import org.shanling.richauto.script.JavaScriptSource
import java.io.File
import java.io.IOException

/**
 * Created by Stardust on Jan 24, 2018.
 */
open class AssetsProjectLauncher(private val mAssetsProjectDir: String, private val mActivity: Context) {
    // @Modified by SuperMonster003 on Nov 3, 2025.
    //  ! 改用外部存储目录以便用户访问，并节省内部存储空间
    //  ! Use external storage directory for user access and save internal storage space
    private val mProjectDir: String = run {
        val externalFilesDir = mActivity.getExternalFilesDir(null)
        Log.d(TAG, "External files dir: $externalFilesDir")
        
        if (externalFilesDir == null) {
            Log.e(TAG, "External storage not available! Falling back to internal storage.")
            // 回退到内部存储
            File(mActivity.filesDir, "project/").path
        } else {
            val projectDir = File(externalFilesDir, "project/")
            // 确保目录存在
            if (!projectDir.exists()) {
                val created = projectDir.mkdirs()
                Log.d(TAG, "Project dir created: $created, path: ${projectDir.absolutePath}")
            } else {
                Log.d(TAG, "Project dir already exists: ${projectDir.absolutePath}")
            }
            projectDir.path
        }
    }
    private val mProjectConfig: ProjectConfig = ProjectConfig.fromAssets(mActivity, ProjectConfig.configFileOfDir(mAssetsProjectDir))
    private val mMainScriptFile: File = File(mProjectDir, mProjectConfig.mainScriptFileName)
    private val mHandler: Handler = Handler(Looper.getMainLooper())
    private var mScriptExecution: ScriptExecution? = null

    init {
        prepare()
    }

    fun launch(activity: Activity) {
        // 如果需要隐藏日志界面, 则直接运行脚本
        if (!mProjectConfig.launchConfig.isLogsVisible || Pref.shouldHideLogs()) {
            runScript(activity)
        } else {
            // 如果不隐藏日志界面
            // 如果当前已经是日志界面则直接运行脚本
            if (activity is LogActivity) {
                runScript(null)
            } else {
                // 否则显示日志界面并在日志界面中运行脚本
                mHandler.post {
                    activity.startActivity(
                        Intent(mActivity, LogActivity::class.java)
                            .putExtra(LogActivity.EXTRA_LAUNCH_SCRIPT, true)
                    )
                    activity.finish()
                }
            }
        }
    }

    private fun runScript(activity: Activity?) {
        if (mScriptExecution != null && mScriptExecution!!.engine != null &&
            !mScriptExecution!!.engine.isDestroyed
        ) {
            return
        }
        try {
            val source = JavaScriptFileSource("main", mMainScriptFile)
            val config = ExecutionConfig(workingDirectory = mProjectDir)
            if (source.executionMode and JavaScriptSource.EXECUTION_MODE_UI != 0) {
                config.intentFlags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_TASK_ON_HOME
            } else {
                activity?.finish()
            }
            mScriptExecution = AutoJs.instance.scriptEngineService.execute(source, config)
        } catch (e: Exception) {
            AutoJs.instance.globalConsole.error(e)
        }
    }

    private fun prepare() {
        val projectConfigPath = PFiles.join(mProjectDir, ProjectConfig.CONFIG_FILE_NAME)
        val projectConfig = ProjectConfig.fromFile(projectConfigPath)
        if (projectConfig != null &&
            TextUtils.equals(projectConfig.buildInfo.buildId, mProjectConfig.buildInfo.buildId)
        ) {
            Log.d(TAG, "Project already prepared with same buildId, skipping copy")
            return
        }
        Log.d(TAG, "Preparing project: copying assets to $mProjectDir")
        PFiles.deleteRecursively(File(mProjectDir))
        try {
            PFiles.copyAssetDir(mActivity.assets, mAssetsProjectDir, mProjectDir, null)
            Log.d(TAG, "Assets copied successfully")
            
            // 检查插件目录
            val pluginsDir = File(mProjectDir, "plugins")
            if (pluginsDir.exists()) {
                Log.d(TAG, "Plugins directory exists: ${pluginsDir.absolutePath}")
                pluginsDir.listFiles()?.forEach { file ->
                    Log.d(TAG, "  Plugin file: ${file.name} (${file.length()} bytes)")
                }
            } else {
                Log.w(TAG, "Plugins directory does not exist!")
            }
        } catch (e: IOException) {
            Log.e(TAG, "Failed to copy project assets", e)
            throw UncheckedIOException(e)
        }
    }

    companion object {
        private val TAG = AssetsProjectLauncher::class.java.simpleName
    }

}
