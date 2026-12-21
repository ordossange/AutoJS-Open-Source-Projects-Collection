package org.shanling.richauto.ui.project

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.afollestad.materialdialogs.MaterialDialog
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import org.shanling.richauto.model.script.ScriptFile
import org.shanling.richauto.pluginbuilder.PluginBuilder
import org.shanling.richauto.pluginbuilder.PluginConfig
import org.shanling.richauto.auth.AuthService
import org.shanling.richauto.auth.LoginActivity
import org.shanling.richauto.ui.BaseActivity
import org.shanling.richauto.ui.filechooser.FileChooserDialogBuilder
import org.shanling.richauto.ui.widget.SimpleTextWatcher
import org.shanling.richauto.util.EnvironmentUtils
import org.shanling.richauto.util.ViewUtils
import org.shanling.richauto.util.WorkingDirectoryUtils
import kotlinx.coroutines.launch
import org.shanling.richauto.R
import org.shanling.richauto.databinding.ActivityPluginBuildBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.regex.Pattern

/**
 * 插件包构建Activity（仅UI界面）
 */
class PluginBuildActivity : BaseActivity() {

    companion object {
        private const val LOG_TAG = "PluginBuildActivity"
        const val EXTRA_SOURCE = "$LOG_TAG.extra_source_file"
        private const val REQUEST_CODE_LOGIN = 1001
        
        // 包名验证规则（与 ProjectConfigActivity 保持一致）
        private val REGEX_PACKAGE_NAME = Pattern.compile("^([A-Za-z][A-Za-z\\d_]*\\.)+([A-Za-z][A-Za-z\\d_]*)$")

        @JvmStatic
        fun launch(context: Context, extraSource: String) {
            val intent = Intent(context, PluginBuildActivity::class.java)
                .putExtra(EXTRA_SOURCE, extraSource)
            context.startActivity(intent)
        }
    }

    private lateinit var binding: ActivityPluginBuildBinding
    private var mSource: String = ""

    private lateinit var mSourcePathView: EditText
    private lateinit var mOutputPathView: EditText
    private lateinit var mPluginNameView: EditText
    private lateinit var mPackageNameView: EditText
    private lateinit var mVersionView: EditText
    private lateinit var mAuthorView: EditText
    private lateinit var mDescriptionView: EditText

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPluginBuildBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 初始化视图
        initViews()

        // 设置标题
        setToolbarAsBack(R.string.text_build_plugin)

        // 获取源文件路径
        mSource = intent.getStringExtra(EXTRA_SOURCE) ?: ""
        if (mSource.isNotEmpty()) {
            setupWithSourceFile(ScriptFile(mSource))
        }
    }

    private fun initViews() {
        binding.apply {
            mSourcePathView = sourcePath
            mOutputPathView = outputPath
            mPluginNameView = pluginName
            mPackageNameView = packageName
            mVersionView = version
            mAuthorView = author
            mDescriptionView = description

            // 设置包名输入框监听，自动替换 - 为 _
            mPackageNameView.addTextChangedListener(SimpleTextWatcher { s ->
                val text = s.toString()
                if (text.contains('-')) {
                    val cursorPosition = mPackageNameView.selectionStart
                    val newText = text.replace('-', '_')
                    mPackageNameView.setText(newText)
                    // 恢复光标位置
                    mPackageNameView.setSelection(cursorPosition.coerceAtMost(newText.length))
                }
            })

            // 设置按钮监听
            selectSource.setOnClickListener { selectSourceFilePath() }
            selectOutput.setOnClickListener { selectOutputDirPath() }
            fab.setOnClickListener { buildPlugin() }

            // 排除底部导航栏
            ViewUtils.excludePaddingClippableViewFromBottomNavigationBar(binding.scrollView)
        }
    }

    private fun setupWithSourceFile(file: ScriptFile) {
        val dir = file.parent?.let { parent ->
            if (parent.startsWith(filesDir.path)) {
                WorkingDirectoryUtils.path
            } else {
                parent
            }
        } ?: WorkingDirectoryUtils.path
        mOutputPathView.setText(dir)
        mPluginNameView.setText(file.simplifiedName)
        // 将文件名转为小写并替换 - 为 _
        val sanitizedName = file.simplifiedName.lowercase().replace('-', '_')
        mPackageNameView.setText("com.example.$sanitizedName")
        mVersionView.setText("1.0.0")

        setSource(file)
    }

    private fun setSource(file: ScriptFile) {
        mSource = file.path
        mSourcePathView.setText(mSource)
    }

    private fun selectSourceFilePath() {
        val initialDir = File(mSourcePathView.text.toString()).let {
            if (it.exists()) {
                if (it.isDirectory) it.path else it.parent
            } else {
                WorkingDirectoryUtils.path
            }
        }
        FileChooserDialogBuilder(this)
            .title(R.string.text_source_file_path)
            .dir(
                EnvironmentUtils.externalStoragePath,
                initialDir ?: WorkingDirectoryUtils.path
            )
            .justScriptFile()
            .singleChoice { file ->
                setSource(ScriptFile(file.path))
            }
            .show()
    }

    private fun selectOutputDirPath() {
        val initialDir = File(mOutputPathView.text.toString()).let {
            if (it.exists()) it.path else WorkingDirectoryUtils.path
        }
        FileChooserDialogBuilder(this)
            .title(R.string.text_output_plugin_path)
            .dir(initialDir)
            .chooseDir()
            .singleChoice { dir ->
                mOutputPathView.setText(dir.path)
            }
            .show()
    }

    private fun buildPlugin() {
        // 检查登录状态
        if (!checkLoginStatus()) {
            return
        }

        // 直接进入构建流程，后续会在确认前校验用户权限
        proceedWithBuild()
    }

    /**
     * 继续构建流程
     */
    private fun proceedWithBuild() {
        // 验证输入
        val sourcePath = mSourcePathView.text.toString().trim()
        val outputPath = mOutputPathView.text.toString().trim()
        val pluginName = mPluginNameView.text.toString().trim()
        
        // 为隐藏的字段提供默认值
        val sanitizedName = pluginName.lowercase().replace('-', '_').replace(' ', '_')
        val packageName = "com.plugin.$sanitizedName"
        val version = "1.0.0"
        val author = "Plugin Author"
        val description = "RichAuto Plugin"
        
        // 验证必填字段
        when {
            sourcePath.isEmpty() -> {
                Toast.makeText(this, R.string.error_source_path_empty, Toast.LENGTH_SHORT).show()
                return
            }
            !File(sourcePath).exists() -> {
                Toast.makeText(this, R.string.error_source_path_not_exist, Toast.LENGTH_SHORT).show()
                return
            }
            outputPath.isEmpty() -> {
                Toast.makeText(this, R.string.error_output_path_empty, Toast.LENGTH_SHORT).show()
                return
            }
            pluginName.isEmpty() -> {
                Toast.makeText(this, R.string.error_plugin_name_empty, Toast.LENGTH_SHORT).show()
                return
            }
        }
        
        // 读取 mainScript 配置
        val mainScript = readMainScriptFromConfig(sourcePath)
        
        // 创建配置
        val config = PluginConfig(
            pluginName = pluginName,
            packageName = packageName,
            version = version,
            versionCode = parseVersionCode(version),
            author = author,
            description = description,
            sourcePath = sourcePath,
            mainScript = mainScript
        )
        
        // 打印调试信息
        android.util.Log.d("PluginBuildActivity", "插件配置信息:")
        android.util.Log.d("PluginBuildActivity", "  插件名称: '$pluginName'")
        android.util.Log.d("PluginBuildActivity", "  包名: '$packageName'")
        android.util.Log.d("PluginBuildActivity", "  版本: '$version'")
        android.util.Log.d("PluginBuildActivity", "  版本代码: ${config.versionCode}")
        android.util.Log.d("PluginBuildActivity", "  作者: '$author'")
        android.util.Log.d("PluginBuildActivity", "  描述: '$description'")
        android.util.Log.d("PluginBuildActivity", "  源路径: '$sourcePath'")
        android.util.Log.d("PluginBuildActivity", "  主脚本: '${config.mainScript}'")
        
        // 验证配置
        if (!config.validate()) {
            Toast.makeText(this, R.string.error_invalid_plugin_config, Toast.LENGTH_SHORT).show()
            return
        }
        
        // 生成输出APK文件名
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val outputApkFile = File(outputPath, "${pluginName}_${version}_${timestamp}.apk")
        
        // 构建目录
        val buildDir = File(cacheDir, "plugin-build-${System.currentTimeMillis()}")

        requestBuildPermissionAndConfirm(config, outputApkFile, buildDir.absolutePath)
    }

    private fun requestBuildPermissionAndConfirm(
        config: PluginConfig,
        outputApkFile: File,
        buildDirPath: String
    ) {
        lifecycleScope.launch {
            val checkingDialog = ProgressDialog.show(
                this@PluginBuildActivity,
                getString(R.string.text_build_plugin),
                getString(R.string.text_please_wait),
                true,
                false
            )

            val authService = AuthService.getInstance(this@PluginBuildActivity)
            val result = try {
                authService.checkUser()
            } finally {
                checkingDialog.dismiss()
            }

            result.fold(
                onSuccess = {
                    showBuildConfirmDialog(config, outputApkFile, buildDirPath)
                },
                onFailure = { error ->
                    MaterialDialog.Builder(this@PluginBuildActivity)
                        .title(R.string.text_build_failed)
                        .content(error.message ?: getString(R.string.text_unknown_error))
                        .positiveText(android.R.string.ok)
                        .positiveColorRes(R.color.dialog_button_failure)
                        .show()

                    if (!authService.isLoggedIn()) {
                        checkLoginStatus()
                    }
                }
            )
        }
    }

    private fun showBuildConfirmDialog(
        config: PluginConfig,
        outputApkFile: File,
        buildDirPath: String
    ) {
        MaterialDialog.Builder(this)
            .title(R.string.text_build_plugin)
            .content(getString(R.string.text_plugin_build_confirm, outputApkFile.absolutePath))
            .positiveText(R.string.text_build)
            .positiveColorRes(R.color.dialog_button_attraction)
            .negativeText(android.R.string.cancel)
            .negativeColorRes(R.color.dialog_button_default)
            .onPositive { _, _ ->
                startBuildProcess(config, outputApkFile, buildDirPath)
            }
            .show()
    }
    
    /**
     * 从 project.json 读取 mainScript
     */
    private fun readMainScriptFromConfig(sourcePath: String): String {
        val sourceFile = File(sourcePath)
        
        // 确定项目目录
        val projectDir = if (sourceFile.isDirectory) {
            sourceFile.path
        } else {
            sourceFile.parentFile?.path
        }
        
        // 使用 ProjectConfig 读取配置
        if (projectDir != null) {
            val projectConfig = org.shanling.richauto.project.ProjectConfig.fromProjectDir(projectDir)
            if (projectConfig != null) {
                val mainScript = projectConfig.mainScriptFileName
                android.util.Log.d("PluginBuildActivity", "从 ProjectConfig 读取 mainScriptFileName: $mainScript")
                return mainScript
            }
        }
        
        // 如果源路径是单个文件，使用文件名
        if (sourceFile.isFile) {
            android.util.Log.d("PluginBuildActivity", "使用源文件名作为 mainScript: ${sourceFile.name}")
            return sourceFile.name
        }
        
        // 默认值
        android.util.Log.d("PluginBuildActivity", "使用默认 mainScript: index.js")
        return "index.js"
    }
    
    /**
     * 从版本号解析版本代码
     */
    private fun parseVersionCode(version: String): Int {
        return try {
            // 将版本号转换为整数，例如 "1.2.3" -> 10203
            val parts = version.split(".")
            var code = 0
            for (i in parts.indices.take(3)) {
                code = code * 100 + (parts[i].toIntOrNull() ?: 0)
            }
            code
        } catch (e: Exception) {
            1
        }
    }
    
    /**
     * 开始打包流程
     */
    private fun startBuildProcess(config: PluginConfig, outputApkFile: File, buildPath: String) {
        val progressDialog = ProgressDialog.show(
            this,
            getString(R.string.text_building),
            getString(R.string.text_please_wait),
            true,
            false
        )
        
        Observable.fromCallable {
            val builder = PluginBuilder(config, outputApkFile, buildPath)
            
            builder.setProgressCallback(object : PluginBuilder.ProgressCallback {
                override fun onPrepare(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_preparing))
                }
                
                override fun onAddScripts(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_adding_scripts))
                }
                
                override fun onCreateRegistry(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_creating_registry))
                }
                
                override fun onBuild(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_building_apk))
                }
                
                override fun onSign(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_signing))
                }
                
                override fun onClean(builder: PluginBuilder) {
                    updateProgress(progressDialog, getString(R.string.text_cleaning))
                }
            })
            
            // 执行打包流程
            builder
                .prepare()
                .addScripts()
                .createPluginRegistry()
                .build()
                .sign()
                .cleanWorkspace()
            
            outputApkFile
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { apkFile ->
                    progressDialog.dismiss()
                    onBuildSuccess(apkFile)
                },
                { error ->
                    progressDialog.dismiss()
                    onBuildError(error)
                }
            )
    }
    
    /**
     * 更新进度对话框
     */
    private fun updateProgress(dialog: ProgressDialog, message: String) {
        runOnUiThread {
            dialog.setMessage(message)
        }
    }
    
    /**
     * 打包成功
     */
    private fun onBuildSuccess(apkFile: File) {
        MaterialDialog.Builder(this)
            .title(R.string.text_build_success)
            .content(getString(R.string.text_plugin_build_success, apkFile.absolutePath))
            .positiveText(android.R.string.ok)
            .positiveColorRes(R.color.dialog_button_attraction)
            .show()
    }
    
    /**
     * 打包失败
     */
    private fun onBuildError(error: Throwable) {
        error.printStackTrace()
        MaterialDialog.Builder(this)
            .title(R.string.text_build_failed)
            .content(error.message ?: getString(R.string.text_unknown_error))
            .positiveText(android.R.string.ok)
            .positiveColorRes(R.color.dialog_button_failure)
            .show()
    }

    /**
     * 检查登录状态
     */
    private fun checkLoginStatus(): Boolean {
        val authService = AuthService.getInstance(this)
        if (!authService.isLoggedIn()) {
            MaterialDialog.Builder(this)
                .title("需要登录")
                .content("打包和构建插件功能需要登录后使用，请先登录")
                .positiveText("去登录")
                .negativeText("取消")
                .onPositive { _, _ ->
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivityForResult(intent, REQUEST_CODE_LOGIN)
                }
                .show()
            return false
        }
        return true
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE_LOGIN && resultCode == RESULT_OK) {
            // 登录成功，可以继续操作
            Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show()
        }
    }
}
