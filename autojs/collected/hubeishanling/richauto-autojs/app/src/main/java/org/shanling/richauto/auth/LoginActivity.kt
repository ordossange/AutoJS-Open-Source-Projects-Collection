package org.shanling.richauto.auth

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.shanling.richauto.ui.BaseActivity
import org.shanling.richauto.databinding.ActivityLoginBinding

/**
 * 登录 Activity
 */
class LoginActivity : BaseActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authService by lazy { AuthService.getInstance(this) }
    
    // 验证码相关
    private var codeUuid: String? = null
    private var captchaEnabled: Boolean = false

    companion object {
        const val EXTRA_REDIRECT_ACTIVITY = "redirect_activity"
        const val EXTRA_REDIRECT_EXTRAS = "redirect_extras"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 如果已登录，直接返回
        if (authService.isLoggedIn()) {
            finishWithSuccess()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setToolbarAsBack("登录")

        initViews()
        loadSavedLoginInfo()
        
        // 自动获取验证码
        getCode()
    }

    private val registerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            // 注册成功，可以在这里做额外处理，比如自动填充账号等
            // 如果需要，可以从 Intent 中获取注册的账号信息
            val registeredAccount = result.data?.getStringExtra("account")
            registeredAccount?.let {
                // 确保 binding 已经初始化
                if (::binding.isInitialized) {
                    binding.usernameInput.setText(it)
                }
            }
        }
    }

    private fun initViews() {
        binding.apply {
            // 登录按钮
            loginButton.setOnClickListener {
                handleLogin()
            }
            
            // 密码输入框回车键登录
            passwordInput.setOnEditorActionListener { _, _, _ ->
                handleLogin()
                true
            }
            
            // 验证码输入框回车键登录
            codeInput.setOnEditorActionListener { _, _, _ ->
                handleLogin()
                true
            }
            
            // 验证码图片点击刷新
            captchaImage.setOnClickListener {
                getCode()
            }
            
            // 注册跳转链接
            registerLink.setOnClickListener {
                val intent = Intent(this@LoginActivity, RegisterActivity::class.java)
                registerLauncher.launch(intent)
            }
        }
    }

    private fun loadSavedLoginInfo() {
        // 如果有保存的用户名，自动填充
        authService.getUserInfo()?.userName?.let { username ->
            binding.usernameInput.setText(username)
        }
    }

    /**
     * 获取验证码
     */
    private fun getCode() {
        lifecycleScope.launch {
            val result = authService.getCode()
            result.onSuccess { codeData ->
                captchaEnabled = codeData.captchaEnabled
                codeUuid = codeData.uuid
                
                // 显示验证码UI
                if (captchaEnabled) {
                    binding.captchaLayout.visibility = View.VISIBLE
                    
                    // 显示验证码图片
                    codeData.img?.let { imgBase64 ->
                        try {
                            // 移除可能的 data:image 前缀
                            val base64Data = if (imgBase64.contains(",")) {
                                imgBase64.substring(imgBase64.indexOf(",") + 1)
                            } else {
                                imgBase64
                            }
                            
                            // 将 base64 字符串转换为 Bitmap
                            val imageBytes = Base64.decode(base64Data, Base64.NO_WRAP)
                            val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
                            binding.captchaImage.setImageBitmap(bitmap)
                        } catch (e: Exception) {
                            android.util.Log.e("LoginActivity", "解析验证码图片失败", e)
                            Toast.makeText(this@LoginActivity, "验证码加载失败，请重试", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    binding.captchaLayout.visibility = View.GONE
                }
            }.onFailure { error ->
                // 获取验证码失败，记录日志
                android.util.Log.w("LoginActivity", "获取验证码失败: ${error.message}")
                Toast.makeText(this@LoginActivity, "获取验证码失败: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * 处理登录
     */
    private fun handleLogin() {
        val username = binding.usernameInput.text.toString().trim()
        val password = binding.passwordInput.text.toString().trim()
        val code = binding.codeInput.text.toString().trim()
        
        // 从配置中获取租户ID
        val tenantId = AuthConfig.TENANT_ID
        
        if (username.isEmpty()) {
            Toast.makeText(this, "请输入账号", Toast.LENGTH_SHORT).show()
            return
        }
        if (password.isEmpty()) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show()
            return
        }
        if (tenantId.isEmpty()) {
            Toast.makeText(this, "租户ID未配置", Toast.LENGTH_SHORT).show()
            return
        }
        if (captchaEnabled && code.isEmpty()) {
            Toast.makeText(this, "请输入验证码", Toast.LENGTH_SHORT).show()
            return
        }
        if (captchaEnabled && codeUuid.isNullOrEmpty()) {
            Toast.makeText(this, "验证码未加载，请刷新验证码", Toast.LENGTH_SHORT).show()
            getCode()
            return
        }

        binding.loginButton.isEnabled = false
        binding.loginProgress.visibility = View.VISIBLE

        lifecycleScope.launch {
            // 如果验证码启用但uuid为空，先获取验证码
            var currentUuid = codeUuid
            if (captchaEnabled && currentUuid == null) {
                // 等待获取验证码（getCode是suspend函数，会等待完成）
                authService.getCode().fold(
                    onSuccess = { codeData ->
                        currentUuid = codeData.uuid
                        codeUuid = currentUuid // 更新全局uuid
                        // 重新显示验证码图片
                        codeData.img?.let { imgBase64 ->
                            try {
                                val base64Data = if (imgBase64.contains(",")) {
                                    imgBase64.substring(imgBase64.indexOf(",") + 1)
                                } else {
                                    imgBase64
                                }
                                val imageBytes = Base64.decode(base64Data, Base64.NO_WRAP)
                                val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
                                binding.captchaImage.setImageBitmap(bitmap)
                            } catch (e: Exception) {
                                android.util.Log.e("LoginActivity", "解析验证码图片失败", e)
                            }
                        }
                    },
                    onFailure = { error ->
                        // 获取验证码失败，记录日志但继续登录（后端可能会返回错误）
                        android.util.Log.w("LoginActivity", "获取验证码失败，继续登录: ${error.message}")
                    }
                )
            }
            
            val result = authService.login(
                tenantId = tenantId,
                username = username,
                password = password,
                code = if (captchaEnabled) code else null, // 传递用户输入的验证码
                uuid = if (captchaEnabled) currentUuid else null // 如果启用验证码，传递uuid
            )

            result.onSuccess {
                Toast.makeText(this@LoginActivity, "登录成功", Toast.LENGTH_SHORT).show()
                finishWithSuccess()
            }.onFailure { error ->
                binding.loginButton.isEnabled = true
                binding.loginProgress.visibility = View.GONE
                val errorMessage = error.message ?: "登录失败"
                Log.e("登录错误:", error.stackTraceToString())
                Toast.makeText(this@LoginActivity, "登录失败: $errorMessage", Toast.LENGTH_SHORT).show()
                
                // 清空验证码输入框
                binding.codeInput.text?.clear()
                
                // 重新获取验证码
                if (captchaEnabled) {
                    getCode()
                }
            }
        }
    }

    private fun finishWithSuccess() {
        setResult(RESULT_OK)
        finish()
    }
}
