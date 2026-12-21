package org.shanling.richauto.auth

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.logging.HttpLoggingInterceptor
import org.shanling.richauto.auth.CryptoUtils.decryptBase64
import org.shanling.richauto.auth.CryptoUtils.decryptWithAes
import org.shanling.richauto.auth.CryptoUtils.decryptWithRsa
import org.shanling.richauto.auth.CryptoUtils.encryptBase64
import org.shanling.richauto.auth.CryptoUtils.encryptWithAes
import org.shanling.richauto.auth.CryptoUtils.encryptWithRsa
import org.shanling.richauto.auth.CryptoUtils.generateAesKeyFromString
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import org.shanling.richauto.BuildConfig

/**
 * 用户认证服务
 * 负责处理登录、注册、用户信息存储等
 */
class AuthService private constructor(private val context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    // API 基础配置
    private var baseUrl: String = AuthConfig.BASE_URL
    private var clientId: String = AuthConfig.CLIENT_ID
    private var rsaPublicKey: String = AuthConfig.RSA_PUBLIC_KEY
    private var rsaPrivateKey: String = AuthConfig.RSA_PRIVATE_KEY

    init {
        // 从配置中初始化
        baseUrl = AuthConfig.BASE_URL
        clientId = AuthConfig.CLIENT_ID
        rsaPublicKey = AuthConfig.RSA_PUBLIC_KEY
        rsaPrivateKey = AuthConfig.RSA_PRIVATE_KEY
    }

    private val api: AuthApi by lazy {
        createApi()
    }

    companion object {
        private const val PREFS_NAME = "auth_prefs"
        private const val KEY_TOKEN = "token"
        private const val KEY_USERNAME = "username"
        private const val KEY_TENANT_ID = "tenant_id"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_NICKNAME = "nickname"
        private const val KEY_AVATAR = "avatar"
        private const val KEY_PHONE = "phone"
        private const val KEY_REMEMBER_ME = "remember_me"

        @Volatile
        private var instance: AuthService? = null

        @JvmStatic
        fun getInstance(context: Context): AuthService {
            return instance ?: synchronized(this) {
                instance ?: AuthService(context.applicationContext).also { instance = it }
            }
        }
    }

    suspend fun checkAppVersion(): Result<VersionCheckData> {
        return try {
            // 构造请求负载并加密
            val payload = mapOf("versionCode" to BuildConfig.VERSION_CODE, "appId" to BuildConfig.APP_ID)
            val requestJson = gson.toJson(payload)
            val aesKey = generateAesKeyFromString()
            val aesKeyBase64 = encryptBase64(aesKey)
            val encryptedAesKey = encryptWithRsa(aesKeyBase64, rsaPublicKey)
            val encryptedData = encryptWithAes(requestJson, aesKey)

            val encryptedRequestBody = encryptedData.toRequestBody(
                "application/json; charset=utf-8".toMediaType()
            )

            // 发送请求并解密响应
            val responseBody = sendEncryptedRequest(
                "open-api/script/version/check",
                encryptedRequestBody,
                encryptedAesKey,
                aesKey
            )
            val versionResponse = gson.fromJson(responseBody, VersionCheckResponse::class.java)

            if (versionResponse.code == 200 && versionResponse.data != null) {
                Result.success(versionResponse.data)
            } else {
                Result.failure(Exception(versionResponse.msg ?: "版本检查失败"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 解密响应体
     */
    private fun decryptResponseBody(
        response: okhttp3.Response,
        responseBody: String,
        requestAesKey: ByteArray
    ): String {
        val responseEncryptKey = response.header("encrypt-key")
        if (responseEncryptKey != null && responseEncryptKey.isNotEmpty()) {
            return try {
                if (rsaPrivateKey.isNotEmpty()) {
                    val aesKeyBase64 = decryptWithRsa(responseEncryptKey, rsaPrivateKey)
                    val responseAesKey = decryptBase64(aesKeyBase64)
                    decryptWithAes(responseBody, responseAesKey)
                } else {
                    try {
                        decryptWithAes(responseBody, requestAesKey)
                    } catch (e: Exception) {
                        android.util.Log.w("AuthService", "使用请求 AES 密钥解密响应失败，返回原始响应", e)
                        responseBody
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("AuthService", "解密响应失败", e)
                responseBody
            }
        }
        return responseBody
    }

    /**
     * 设置 API 基础 URL
     */
    fun setBaseUrl(url: String) {
        this.baseUrl = url
    }

    /**
     * 设置客户端 ID
     */
    fun setClientId(clientId: String) {
        this.clientId = clientId
    }

    /**
     * 设置 RSA 公钥
     */
    fun setRsaPublicKey(publicKey: String) {
        this.rsaPublicKey = publicKey
    }

    /**
     * 设置 RSA 私钥
     */
    fun setRsaPrivateKey(privateKey: String) {
        this.rsaPrivateKey = privateKey
    }

    /**
     * 创建 Retrofit API 实例
     */
    private fun createApi(): AuthApi {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val authInterceptor = Interceptor { chain ->
            val originalRequest = chain.request()
            val requestBuilder = originalRequest.newBuilder()

            // 添加通用请求头
            requestBuilder.header("Content-Type", "application/json;charset=utf-8")
            requestBuilder.header("clientid", clientId)

            // 添加 Token
            val token = getToken()
            if (token != null && originalRequest.header("isToken") != "false") {
                requestBuilder.header("Authorization", "Bearer $token")
            }

            chain.proceed(requestBuilder.build())
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

        return retrofit.create(AuthApi::class.java)
    }


    /**
     * 登录
     */
    suspend fun login(
        tenantId: String?,
        username: String?,
        password: String,
        code: String? = null,
        uuid: String? = null
    ): Result<LoginData> {
        return try {
            val request = LoginRequest(
                tenantId = tenantId,
                username = username,
                password = password,
                code = code,
                uuid = uuid,
                clientId = clientId,
                grantType = "password"
            )

            // 加密请求数据
            val requestJson = gson.toJson(request)
            val aesKey = generateAesKeyFromString()
            val aesKeyBase64 = encryptBase64(aesKey)
            val encryptedAesKey = encryptWithRsa(aesKeyBase64, rsaPublicKey)
            val encryptedData = encryptWithAes(requestJson, aesKey)

            // 创建加密后的请求体
            val encryptedRequestBody = encryptedData.toRequestBody(
                "application/json; charset=utf-8".toMediaType()
            )

            // 使用 OkHttp 直接发送请求并解密响应
            val responseBody = sendEncryptedRequest("auth/login", encryptedRequestBody, encryptedAesKey, aesKey)
            val loginResponse = gson.fromJson(responseBody, LoginResponse::class.java)
            
            if (loginResponse.code == 200 && loginResponse.data != null) {
                saveToken(loginResponse.data.access_token)
                // 获取用户信息（异步，不阻塞登录流程）
                try {
                    getUserInfoFromServer()
                } catch (e: Exception) {
                    // 获取用户信息失败不影响登录
                    android.util.Log.w("AuthService", "获取用户信息失败", e)
                }
                Result.success(loginResponse.data)
            } else {
                val errorMsg = loginResponse.msg ?: "登录失败"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 发送加密请求并解密响应
     */
    private suspend fun sendEncryptedRequest(
        url: String,
        requestBody: okhttp3.RequestBody,
        encryptedAesKey: String,
        aesKey: ByteArray
    ): String = withContext(Dispatchers.IO) {
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        val request = okhttp3.Request.Builder()
            .url("$baseUrl$url")
            .post(requestBody)
            .header("Content-Type", "application/json;charset=utf-8")
            .header("clientid", clientId)
            .header("isToken", "false")
            .header("encrypt-key", encryptedAesKey)
            .build()

        val response = client.newCall(request).execute()
        if (!response.isSuccessful) {
            throw Exception("请求失败: ${response.code} ${response.message}")
        }

        val responseBody = response.body?.string() ?: throw Exception("响应体为空")
        decryptResponseBody(response, responseBody, aesKey)
    }

    /**
     * 注册
     */
    suspend fun register(
        tenantId: String,
        account: String,
        password: String,
        confirmPassword: String? = null,
        code: String? = null,
        uuid: String? = null
    ): Result<Unit> {
        return try {
            val request = RegisterRequest(
                tenantId = tenantId,
                account = account,
                password = password,
                confirmPassword = confirmPassword,
                code = code,
                uuid = uuid,
                clientId = clientId,
                grantType = "password"
            )

            // 加密请求数据
            val requestJson = gson.toJson(request)
            val aesKey = generateAesKeyFromString()
            val aesKeyBase64 = encryptBase64(aesKey)
            val encryptedAesKey = encryptWithRsa(aesKeyBase64, rsaPublicKey)
            val encryptedData = encryptWithAes(requestJson, aesKey)

            // 创建加密后的请求体
            val encryptedRequestBody = encryptedData.toRequestBody(
                "application/json; charset=utf-8".toMediaType()
            )

            // 使用 OkHttp 直接发送请求并解密响应
            val responseBody = sendEncryptedRequest("system/user/open/register", encryptedRequestBody, encryptedAesKey, aesKey)
            val registerResponse = gson.fromJson(responseBody, RegisterResponse::class.java)
            
            if (registerResponse.code == 200) {
                Result.success(Unit)
            } else {
                val errorMsg = registerResponse.msg ?: "注册失败"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 获取验证码
     */
    suspend fun getCode(): Result<CodeData> {
        return try {
            val response = api.getCode()
            if (response.isSuccessful && response.body()?.code == 200) {
                val codeData = response.body()?.data
                if (codeData != null) {
                    Result.success(codeData)
                } else {
                    Result.failure(Exception("验证码响应数据为空"))
                }
            } else {
                val errorMsg = response.body()?.msg ?: "获取验证码失败"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 根据手机号查询租户
     */
    suspend fun queryTenantsByPhone(phone: String): Result<List<TenantVO>> {
        return try {
            val response = api.queryTenantsByPhone(phone)
            if (response.isSuccessful) {
                val tenants = response.body() ?: emptyList()
                Result.success(tenants)
            } else {
                Result.failure(Exception("查询租户失败"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 检查用户权限
     */
    suspend fun checkUser(): Result<Unit> = withContext(Dispatchers.IO) {
        val token = getToken()
        if (token.isNullOrEmpty()) {
            return@withContext Result.failure(Exception("未登录"))
        }

        try {
            val aesKey = generateAesKeyFromString()
            val aesKeyBase64 = encryptBase64(aesKey)
            val encryptedAesKey = encryptWithRsa(aesKeyBase64, rsaPublicKey)

            val client = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            val request = okhttp3.Request.Builder()
                .url("${baseUrl}open-api/script/checkUser")
                .get()
                .header("Content-Type", "application/json;charset=utf-8")
                .header("clientid", clientId)
                .header("Authorization", "Bearer $token")
                .header("encrypt-key", encryptedAesKey)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext Result.failure(Exception("用户权限校验失败: ${response.code} ${response.message}"))
                }

                val responseBody = response.body?.string() ?: return@withContext Result.failure(Exception("响应体为空"))
                val decryptedBody = decryptResponseBody(response, responseBody, aesKey)
                val checkResponse = gson.fromJson(decryptedBody, CheckCardResponse::class.java)
                if (checkResponse.code == 200) {
                    Result.success(Unit)
                } else {
                    Result.failure(Exception(checkResponse.msg ?: "用户权限校验失败"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    /**
     * 从服务器获取用户信息
     * @param clearOnAuthFailure 如果认证失败（401/403），是否清除登录状态，默认为false
     */
    suspend fun getUserInfoFromServer(clearOnAuthFailure: Boolean = false): Result<UserInfoData> {
        return try {
            val response = api.getUserInfo()
            // 检查HTTP状态码，401/403表示未授权或禁止访问
            if (response.code() == 401 || response.code() == 403) {
                if (clearOnAuthFailure) {
                    android.util.Log.w("AuthService", "获取用户信息失败: HTTP ${response.code()}, 清除登录状态")
                    clearUserInfo()
                }
                return Result.failure(Exception("未授权，请重新登录"))
            }
            
            if (response.isSuccessful && response.body()?.code == 200) {
                val userInfo = response.body()?.data
                if (userInfo != null) {
                    // 保存用户信息
                    userInfo.user?.let { user ->
                        saveUserInfo(user)
                    }
                    Result.success(userInfo)
                } else {
                    Result.failure(Exception("用户信息为空"))
                }
            } else {
                val errorMsg = response.body()?.msg ?: "获取用户信息失败"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 验证用户登录状态
     * 如果用户已登录（有token），则从服务器获取用户信息验证token是否有效
     * 如果获取失败（如token过期或无效），则自动清除登录状态
     * @return true 表示用户已登录且token有效，false 表示未登录或token无效
     */
    suspend fun verifyUserLoginStatus(): Boolean {
        // 如果没有token，直接返回false
        if (getToken() == null) {
            return false
        }

        return try {
            // 传入 clearOnAuthFailure=true，当认证失败时自动清除登录状态
            val result = getUserInfoFromServer(clearOnAuthFailure = true)
            result.fold(
                onSuccess = {
                    // 获取用户信息成功，说明token有效
                    android.util.Log.d("AuthService", "用户登录状态验证成功")
                    true
                },
                onFailure = { error ->
                    // 获取用户信息失败，清除登录状态
                    // 如果是401/403，getUserInfoFromServer已经清除了登录状态
                    // 如果是业务错误（code != 200），也清除登录状态
                    android.util.Log.w("AuthService", "验证用户登录状态失败: ${error.message}，清除登录状态")
                    // 如果还没有清除（可能是业务错误），也清除登录状态
                    if (isLoggedIn()) {
                        clearUserInfo()
                    }
                    false
                }
            )
        } catch (e: java.net.UnknownHostException) {
            // 网络连接异常（如DNS解析失败）
            android.util.Log.w("AuthService", "网络连接异常，清除登录状态: ${e.message}")
            // 按照用户要求，获取失败时自动退出登录
            if (isLoggedIn()) {
                clearUserInfo()
            }
            false
        } catch (e: java.net.SocketTimeoutException) {
            // 网络超时
            android.util.Log.w("AuthService", "网络请求超时，清除登录状态: ${e.message}")
            // 按照用户要求，获取失败时自动退出登录
            if (isLoggedIn()) {
                clearUserInfo()
            }
            false
        } catch (e: java.io.IOException) {
            // 其他IO异常（可能是网络问题）
            android.util.Log.w("AuthService", "网络IO异常，清除登录状态: ${e.message}")
            // 按照用户要求，获取失败时自动退出登录
            if (isLoggedIn()) {
                clearUserInfo()
            }
            false
        } catch (e: Exception) {
            // 其他未知异常，清除登录状态
            android.util.Log.e("AuthService", "验证用户登录状态时发生未知异常，清除登录状态: ${e.message}", e)
            if (isLoggedIn()) {
                clearUserInfo()
            }
            false
        }
    }

    /**
     * 注销
     */
    suspend fun logout(): Result<Unit> {
        return try {
            val response = api.logout()
            clearUserInfo()
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("注销失败"))
            }
        } catch (e: Exception) {
            // 即使请求失败，也清除本地用户信息
            clearUserInfo()
            Result.failure(e)
        }
    }

    /**
     * 保存 Token
     */
    fun saveToken(token: String) {
        prefs.edit().putString(KEY_TOKEN, token).apply()
    }

    /**
     * 获取 Token
     */
    fun getToken(): String? {
        return prefs.getString(KEY_TOKEN, null)
    }

    /**
     * 检查是否已登录
     */
    fun isLoggedIn(): Boolean {
        return getToken() != null
    }

    /**
     * 保存用户信息
     */
    private fun saveUserInfo(user: User) {
        prefs.edit().apply {
            user.userId?.let { putString(KEY_USER_ID, it) }
            user.userName?.let { putString(KEY_USERNAME, it) }
            user.nickName?.let { putString(KEY_NICKNAME, it) }
            user.avatar?.let { putString(KEY_AVATAR, it) }
            user.tenantId?.let { putString(KEY_TENANT_ID, it) }
        }.apply()
    }

    /**
     * 获取用户信息
     */
    fun getUserInfo(): User? {
        val userId = prefs.getString(KEY_USER_ID, null) ?: return null
        return User(
            userId = userId,
            userName = prefs.getString(KEY_USERNAME, null) ?: "",
            nickName = prefs.getString(KEY_NICKNAME, null),
            avatar = prefs.getString(KEY_AVATAR, null),
            tenantId = prefs.getString(KEY_TENANT_ID, null)
        )
    }

    /**
     * 保存手机号
     */
    fun savePhone(phone: String) {
        prefs.edit().putString(KEY_PHONE, phone).apply()
    }

    /**
     * 获取手机号
     */
    fun getPhone(): String? {
        return prefs.getString(KEY_PHONE, null)
    }

    /**
     * 保存记住我状态
     */
    fun saveRememberMe(rememberMe: Boolean) {
        prefs.edit().putBoolean(KEY_REMEMBER_ME, rememberMe).apply()
    }

    /**
     * 获取记住我状态
     */
    fun getRememberMe(): Boolean {
        return prefs.getBoolean(KEY_REMEMBER_ME, false)
    }

    /**
     * 清除用户信息
     */
    fun clearUserInfo() {
        prefs.edit().clear().apply()
    }
}
