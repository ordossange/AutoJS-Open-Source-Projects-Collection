package org.autojs.autojs.ui.launcher

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import org.autojs.autojs.AutoJs
import org.autojs.autojs.permission.DisplayOverOtherAppsPermission
import org.autojs.autojs.permission.ManageAllFilesPermission
import org.autojs.autojs.permission.PostNotificationsPermission
import org.autojs.autojs.ui.floating.FloatyWindowManger
import org.autojs.autojs.ui.main.MainActivity
import org.autojs.autojs6.R

/**
 * 启动Activity - 显示开始按钮，申请权限，启动悬浮窗
 * Created for AutoJs6 custom launcher
 */
class LauncherActivity : AppCompatActivity() {

    private lateinit var startButton: Button
    private var isScriptRunning = false
    private var floatyWindow: CustomFloatyWindow? = null

    // 需要申请的权限列表
    private val requiredPermissions = arrayOf(
        Manifest.permission.READ_EXTERNAL_STORAGE,
        Manifest.permission.WRITE_EXTERNAL_STORAGE,
        Manifest.permission.CAMERA,
        Manifest.permission.RECORD_AUDIO,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.READ_PHONE_STATE,
        Manifest.permission.CALL_PHONE,
        Manifest.permission.SEND_SMS,
        Manifest.permission.READ_SMS,
        Manifest.permission.RECEIVE_SMS,
        Manifest.permission.READ_CONTACTS,
        Manifest.permission.WRITE_CONTACTS
    ).let { permissions ->
        // 根据Android版本过滤权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions + arrayOf(
                Manifest.permission.POST_NOTIFICATIONS,
                Manifest.permission.READ_MEDIA_IMAGES,
                Manifest.permission.READ_MEDIA_VIDEO,
                Manifest.permission.READ_MEDIA_AUDIO
            )
        } else {
            permissions
        }
    }

    // 权限请求启动器
    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val deniedPermissions = permissions.filterValues { !it }.keys
        if (deniedPermissions.isEmpty()) {
            Toast.makeText(this, "基础权限已授予", Toast.LENGTH_SHORT).show()
            checkSpecialPermissions()
        } else {
            Toast.makeText(this, "部分权限被拒绝: ${deniedPermissions.joinToString()}", Toast.LENGTH_LONG).show()
            // 即使部分权限被拒绝，也继续检查特殊权限
            checkSpecialPermissions()
        }
    }

    // 截屏权限申请启动器
    private val screenCapturePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            // 截屏权限已授予，保存状态
            getSharedPreferences("yomoki_autojs_permissions", MODE_PRIVATE)
                .edit()
                .putBoolean("screen_capture_granted", true)
                .apply()
            Toast.makeText(this, "截屏权限已授予", Toast.LENGTH_SHORT).show()

            // 继续检查其他权限
            checkSpecialPermissions()
        } else {
            Toast.makeText(this, "截屏权限被拒绝，某些功能可能无法使用", Toast.LENGTH_LONG).show()
            // 即使截屏权限被拒绝，也继续其他权限申请
            checkSpecialPermissions()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launcher)

        // 设置ActionBar
        supportActionBar?.apply {
            title = "yomoki-autojs 启动器"
            setDisplayHomeAsUpEnabled(false)
        }

        initViews()
        setupClickListeners()
    }

    override fun onResume() {
        super.onResume()
        // 当从权限设置页面返回时，重置按钮状态
        if (!startButton.isEnabled) {
            // 检查是否所有权限都已授予
            if (areAllPermissionsGranted()) {
                // 权限已授予，继续启动流程
                startMainFunction()
            } else {
                // 权限未完全授予，重置按钮让用户重新尝试
                resetStartButton()
                Toast.makeText(this, "请点击开始按钮重新申请权限", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initViews() {
        startButton = findViewById(R.id.btn_start)
    }

    /**
     * 重置开始按钮状态
     */
    private fun resetStartButton() {
        startButton.isEnabled = true
        startButton.text = "开始"
    }

    /**
     * 检查无障碍服务是否已启用
     */
    private fun isAccessibilityServiceEnabled(): Boolean {
        return try {
            val enabledServices = android.provider.Settings.Secure.getString(
                contentResolver,
                android.provider.Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            )
            val packageName = packageName
            enabledServices?.contains(packageName) == true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * 请求无障碍服务权限
     */
    private fun requestAccessibilityService() {
        try {
            val intent = android.content.Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS)
            intent.flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            Toast.makeText(this, "请在设置中启用 yomoki-autojs 的无障碍服务", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(this, "无法打开无障碍设置: ${e.message}", Toast.LENGTH_LONG).show()
            resetStartButton()
        }
    }

    /**
     * 检查截屏权限是否已授予
     */
    private fun isScreenCapturePermissionGranted(): Boolean {
        return try {
            // 这里我们使用一个标志来记录截屏权限状态
            // 因为Android没有直接的API来检查截屏权限状态
            getSharedPreferences("yomoki_autojs_permissions", MODE_PRIVATE)
                .getBoolean("screen_capture_granted", false)
        } catch (e: Exception) {
            false
        }
    }

    /**
     * 请求截屏权限
     */
    private fun requestScreenCapturePermission() {
        try {
            // 使用AutoJs6的截屏权限申请
            val autoJs = org.autojs.autojs.AutoJs.instance
            if (autoJs != null) {
                // 请求截屏权限
                val mediaProjectionManager = getSystemService(android.content.Context.MEDIA_PROJECTION_SERVICE) as android.media.projection.MediaProjectionManager
                val intent = mediaProjectionManager.createScreenCaptureIntent()
                screenCapturePermissionLauncher.launch(intent)
                Toast.makeText(this, "请允许截屏权限", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "yomoki-autojs服务未初始化", Toast.LENGTH_SHORT).show()
                // 跳过截屏权限，继续其他权限申请
                checkSpecialPermissions()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "申请截屏权限失败: ${e.message}", Toast.LENGTH_LONG).show()
            // 跳过截屏权限，继续其他权限申请
            checkSpecialPermissions()
        }
    }

    /**
     * 判断是否应该运行a.js脚本
     * 检查外部存储是否存在run_a_script.txt文件
     */
    private fun shouldRunAScript(): Boolean {
        return try {
            val flagFile = java.io.File("/sdcard/yomoki-autojs/run_a_script.txt")
            val shouldRun = flagFile.exists()
            if (shouldRun) {
                Toast.makeText(this, "🎯 检测到运行a.js标志文件", Toast.LENGTH_SHORT).show()
            }
            shouldRun
        } catch (e: Exception) {
            false
        }
    }

    /**
     * 从外部存储加载脚本文件
     * 脚本路径：/sdcard/yomoki-autojs/custom_script.js
     */
    private fun loadScriptFromExternalStorage(): String? {
        return try {
            val scriptPath = "/sdcard/yomoki-autojs/custom_script.js"
            val file = java.io.File(scriptPath)
            if (file.exists()) {
                val content = file.readText()
                if (content.isNotEmpty()) {
                    Toast.makeText(this, "✅ 从外部存储加载脚本", Toast.LENGTH_SHORT).show()
                    content
                } else {
                    Toast.makeText(this, "❌ 外部脚本文件为空", Toast.LENGTH_SHORT).show()
                    null
                }
            } else {
                Toast.makeText(this, "⚠️ 外部脚本文件不存在", Toast.LENGTH_SHORT).show()
                null
            }
        } catch (e: Exception) {
            Toast.makeText(this, "❌ 读取外部脚本失败: ${e.message}", Toast.LENGTH_SHORT).show()
            null
        }
    }

    /**
     * 从assets目录加载脚本文件
     */
    private fun loadScriptFromAssets(fileName: String): String {
        return try {
            val content = assets.open(fileName).bufferedReader().use { it.readText() }
            if (content.isNotEmpty()) {
                Toast.makeText(this, "✅ 从应用内置加载脚本", Toast.LENGTH_SHORT).show()
                content
            } else {
                Toast.makeText(this, "❌ 内置脚本文件为空", Toast.LENGTH_SHORT).show()
                throw Exception("内置脚本文件为空")
            }
        } catch (e: Exception) {
            Toast.makeText(this, "❌ 加载内置脚本失败: ${e.message}", Toast.LENGTH_LONG).show()
            throw Exception("无法加载脚本文件: ${e.message}")
        }
    }

    /**
     * 检查所有权限是否已授予
     */
    private fun areAllPermissionsGranted(): Boolean {
        // 检查基础权限
        val basicPermissionsGranted = requiredPermissions.all { permission ->
            ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED
        }

        // 检查无障碍服务
        val accessibilityServiceEnabled = isAccessibilityServiceEnabled()

        // 检查截屏权限
        val screenCapturePermissionGranted = isScreenCapturePermissionGranted()

        // 检查特殊权限
        val displayOverOtherAppsPermission = DisplayOverOtherAppsPermission(this)
        val manageAllFilesPermission = ManageAllFilesPermission(this)
        val postNotificationsPermission = PostNotificationsPermission(this)

        return basicPermissionsGranted &&
               accessibilityServiceEnabled &&
               screenCapturePermissionGranted &&
               displayOverOtherAppsPermission.has() &&
               manageAllFilesPermission.has() &&
               postNotificationsPermission.has()
    }

    private fun setupClickListeners() {
        startButton.setOnClickListener {
            // 禁用按钮防止重复点击
            startButton.isEnabled = false
            startButton.text = "正在申请权限..."

            requestAllPermissions()
        }
    }

    /**
     * 请求所有必要权限
     */
    private fun requestAllPermissions() {
        Toast.makeText(this, "开始申请必要权限...", Toast.LENGTH_SHORT).show()

        val permissionsToRequest = requiredPermissions.filter { permission ->
            ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED
        }

        if (permissionsToRequest.isEmpty()) {
            // 所有权限已授予，检查特殊权限
            Toast.makeText(this, "基础权限已授予，检查特殊权限...", Toast.LENGTH_SHORT).show()
            checkSpecialPermissions()
        } else {
            // 请求权限
            Toast.makeText(this, "需要申请 ${permissionsToRequest.size} 个权限", Toast.LENGTH_SHORT).show()
            permissionLauncher.launch(permissionsToRequest.toTypedArray())
        }
    }

    /**
     * 检查特殊权限（无障碍服务、截屏、悬浮窗、文件管理、通知）
     */
    private fun checkSpecialPermissions() {
        // 检查无障碍服务权限
        if (!isAccessibilityServiceEnabled()) {
            Toast.makeText(this, "需要启用无障碍服务", Toast.LENGTH_SHORT).show()
            requestAccessibilityService()
            return
        }

        // 检查截屏权限
        if (!isScreenCapturePermissionGranted()) {
            Toast.makeText(this, "需要申请截屏权限", Toast.LENGTH_SHORT).show()
            requestScreenCapturePermission()
            return
        }

        val displayOverOtherAppsPermission = DisplayOverOtherAppsPermission(this)
        val manageAllFilesPermission = ManageAllFilesPermission(this)
        val postNotificationsPermission = PostNotificationsPermission(this)

        // 检查悬浮窗权限
        if (!displayOverOtherAppsPermission.has()) {
            Toast.makeText(this, "需要申请悬浮窗权限", Toast.LENGTH_SHORT).show()
            displayOverOtherAppsPermission.request()
            return
        }

        // 检查文件管理权限
        if (!manageAllFilesPermission.has()) {
            Toast.makeText(this, "需要申请文件管理权限", Toast.LENGTH_SHORT).show()
            manageAllFilesPermission.request()
            return
        }

        // 检查通知权限
        if (!postNotificationsPermission.has()) {
            Toast.makeText(this, "需要申请通知权限", Toast.LENGTH_SHORT).show()
            postNotificationsPermission.request()
            return
        }

        // 所有权限都已授予，启动功能
        Toast.makeText(this, "所有权限已授予！", Toast.LENGTH_SHORT).show()
        startMainFunction()
    }

    /**
     * 启动主要功能
     */
    private fun startMainFunction() {
        Toast.makeText(this, "权限申请完成，启动悬浮窗", Toast.LENGTH_SHORT).show()
        
        // 退到后台
        moveTaskToBack(true)
        
        // 显示悬浮窗
        showFloatyWindow()
    }

    /**
     * 显示悬浮窗
     */
    private fun showFloatyWindow() {
        if (floatyWindow == null) {
            floatyWindow = CustomFloatyWindow(this) { action ->
                when (action) {
                    CustomFloatyWindow.Action.START_STOP_SCRIPT -> {
                        toggleScript()
                    }
                    CustomFloatyWindow.Action.CLOSE_FLOATY -> {
                        closeFloatyWindow()
                    }
                }
            }
        }
        
        FloatyWindowManger.addWindow(this, floatyWindow!!)
    }

    /**
     * 切换脚本运行状态
     */
    private fun toggleScript() {
        if (isScriptRunning) {
            stopScript()
        } else {
            startScript()
        }
    }

    /**
     * 启动脚本
     */
    private fun startScript() {
        try {
            // 检查是否要运行a.js
            val scriptContent = if (shouldRunAScript()) {
                loadScriptFromAssets("a.js")
            } else {
                // 优先从外部存储加载脚本，如果不存在则从assets加载
                loadScriptFromExternalStorage() ?: loadScriptFromAssets("custom_script.js")
            }

            if (scriptContent.isEmpty()) {
                throw Exception("脚本内容为空")
            }

            // 执行脚本
            AutoJs.instance.scriptEngineService.execute(
                org.autojs.autojs.script.StringScriptSource("固定脚本", scriptContent),
                org.autojs.autojs.execution.ExecutionConfig()
            )
            
            isScriptRunning = true
            floatyWindow?.updateScriptStatus(true)
            Toast.makeText(this, "脚本已启动", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            // 脚本启动失败，重置按钮状态
            resetStartButton()
            isScriptRunning = false
            floatyWindow?.updateScriptStatus(false)

            Toast.makeText(this, "❌ 脚本启动失败: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    /**
     * 停止脚本
     */
    private fun stopScript() {
        try {
            AutoJs.instance.scriptEngineService.stopAll()
            isScriptRunning = false
            floatyWindow?.updateScriptStatus(false)
            Toast.makeText(this, "脚本已停止", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, "脚本停止失败: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    /**
     * 关闭悬浮窗
     */
    private fun closeFloatyWindow() {
        floatyWindow?.let {
            it.close()
            floatyWindow = null
        }
        // 可选：完全退出应用
        finish()
    }



    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_launcher, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_open_main -> {
                openMainActivity()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * 打开原来的MainActivity
     */
    private fun openMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    override fun onDestroy() {
        super.onDestroy()
        floatyWindow?.close()
    }
}
