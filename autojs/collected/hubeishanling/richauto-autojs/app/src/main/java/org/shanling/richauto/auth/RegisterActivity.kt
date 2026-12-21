package org.shanling.richauto.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.shanling.richauto.ui.BaseActivity
import org.shanling.richauto.databinding.ActivityRegisterBinding

/**
 * 注册 Activity
 */
class RegisterActivity : BaseActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val authService by lazy { AuthService.getInstance(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setToolbarAsBack("注册")

        initViews()
    }

    private fun initViews() {
        binding.apply {
            // 注册按钮
            registerButton.setOnClickListener {
                handleRegister()
            }
            
            // 确认密码输入框回车键注册
            confirmPasswordInput.setOnEditorActionListener { _, _, _ ->
                handleRegister()
                true
            }
            
            // 返回登录链接
            loginLink.setOnClickListener {
                finish()
            }
        }
    }

    /**
     * 处理注册
     */
    private fun handleRegister() {
        val account = binding.accountInput.text.toString().trim()
        val password = binding.passwordInput.text.toString().trim()
        val confirmPassword = binding.confirmPasswordInput.text.toString().trim()
        
        // 从配置中获取租户ID
        val tenantId = AuthConfig.TENANT_ID
        
        // 验证输入
        if (account.isEmpty()) {
            Toast.makeText(this, "请输入账号", Toast.LENGTH_SHORT).show()
            return
        }
        if (account.length > 30) {
            Toast.makeText(this, "账号长度不能超过30个字符", Toast.LENGTH_SHORT).show()
            return
        }
        if (password.isEmpty()) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show()
            return
        }
        if (password.length < 6 || password.length > 50) {
            Toast.makeText(this, "密码长度需在6-50个字符之间", Toast.LENGTH_SHORT).show()
            return
        }
        if (confirmPassword.isEmpty()) {
            Toast.makeText(this, "请输入确认密码", Toast.LENGTH_SHORT).show()
            return
        }
        if (password != confirmPassword) {
            Toast.makeText(this, "两次输入的密码不一致", Toast.LENGTH_SHORT).show()
            return
        }
        if (tenantId.isEmpty()) {
            Toast.makeText(this, "租户ID未配置", Toast.LENGTH_SHORT).show()
            return
        }

        binding.registerButton.isEnabled = false
        binding.registerProgress.visibility = View.VISIBLE

        lifecycleScope.launch {
            val result = authService.register(
                tenantId = tenantId,
                account = account,
                password = password,
                confirmPassword = confirmPassword
            )

            result.onSuccess {
                Toast.makeText(this@RegisterActivity, "注册成功", Toast.LENGTH_SHORT).show()
                // 注册成功后，返回登录界面，并传递注册的账号信息
                val resultIntent = Intent().apply {
                    putExtra("account", account)
                }
                setResult(RESULT_OK, resultIntent)
                finish()
            }.onFailure { error ->
                binding.registerButton.isEnabled = true
                binding.registerProgress.visibility = View.GONE
                val errorMessage = error.message ?: "注册失败"
                android.util.Log.e("RegisterActivity", "注册错误: $errorMessage", error)
                Toast.makeText(this@RegisterActivity, "注册失败: $errorMessage", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

