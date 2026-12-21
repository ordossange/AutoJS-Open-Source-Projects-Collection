package org.shanling.richauto.auth

import retrofit2.Response
import retrofit2.http.*

/**
 * 用户认证 API 接口
 */
interface AuthApi {

    /**
     * 登录
     * 注意：实际加密需要在 Retrofit Converter 或 OkHttp Interceptor 中处理
     */
    @POST("auth/login")
    @Headers("isToken: false", "isEncrypt: true", "repeatSubmit: false")
    suspend fun login(@Body request: Any): Response<LoginResponse>

    /**
     * 注册
     * 注意：实际加密需要在 Retrofit Converter 或 OkHttp Interceptor 中处理
     */
    @POST("system/user/open/register")
    @Headers("isToken: false", "isEncrypt: true", "repeatSubmit: false")
    suspend fun register(@Body request: Any): Response<RegisterResponse>

    /**
     * 获取验证码
     */
    @GET("auth/code")
    @Headers("isToken: false")
    suspend fun getCode(): Response<CodeResponse>

    /**
     * 根据手机号查询租户
     */
    @GET("system/source-code-purchase/query-tenants")
    @Headers("isToken: false")
    suspend fun queryTenantsByPhone(@Query("phone") phone: String): Response<List<TenantVO>>

    /**
     * 获取用户信息
     */
    @GET("system/user/getInfo")
    suspend fun getUserInfo(): Response<UserInfoResponse>

    /**
     * 注销
     */
    @POST("auth/logout")
    suspend fun logout(): Response<ApiResponse>

    /**
     * 检查用户权限
     */
    @GET("open-api/script/checkUser")
    suspend fun checkUser(): Response<CheckCardResponse>
    @POST("open-api/script/version/check")
    @Headers("isToken: false")
    suspend fun checkVersion(@Body body: Map<String, Int>): Response<VersionCheckResponse>
}

/**
 * 登录请求
 */
data class LoginRequest(
    val tenantId: String? = null,
    val username: String? = null,
    val password: String? = null,
    val code: String? = null,
    val uuid: String? = null,
    val clientId: String,
    val grantType: String = "password"
)

/**
 * 注册请求
 */
data class RegisterRequest(
    val tenantId: String,
    val account: String,
    val password: String,
    val confirmPassword: String? = null,
    val code: String? = null,
    val uuid: String? = null,
    val userType: String? = null,
    val clientId: String,
    val grantType: String = "password"
)

/**
 * 登录响应
 */
data class LoginResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: LoginData? = null
)

/**
 * 登录数据
 */
data class LoginData(
    val access_token: String
)

/**
 * 注册响应
 */
data class RegisterResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: Any? = null
)

/**
 * 验证码响应
 */
data class CodeResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: CodeData? = null
)

/**
 * 验证码数据
 */
data class CodeData(
    val captchaEnabled: Boolean = true,
    val uuid: String? = null,
    val img: String? = null
)

/**
 * 租户信息
 */
data class TenantVO(
    val companyName: String,
    val domain: Any? = null,
    val tenantId: String
)

/**
 * 用户信息响应
 */
data class UserInfoResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: UserInfoData? = null
)

/**
 * 用户信息数据
 */
data class UserInfoData(
    val user: User? = null,
    val roles: List<String>? = null,
    val permissions: List<String>? = null
)

/**
 * 用户信息
 */
data class User(
    val userId: String,
    val userName: String,
    val nickName: String? = null,
    val avatar: String? = null,
    val tenantId: String? = null
)

/**
 * 通用 API 响应
 */
data class ApiResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: Any? = null
)

/**
 * 插件构建卡密校验响应
 */
data class CheckCardResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: Any? = null
)

data class VersionCheckResponse(
    val code: Int = 200,
    val msg: String? = null,
    val data: VersionCheckData? = null
)

data class VersionCheckData(
    val needUpdate: Boolean,
    val forceUpdate: Boolean,
    val versionCode: Int? = null,
    val versionName: String? = null,
    val downloadUrl: String? = null,
    val updateTitle: String? = null,
    val updateContent: String? = null,
    val message: String? = null
)
