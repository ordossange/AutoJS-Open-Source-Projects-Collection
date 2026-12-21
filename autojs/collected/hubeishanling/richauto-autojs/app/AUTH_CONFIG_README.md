# 用户认证配置说明

## 概述
本应用实现了用户登录和注册功能，未登录的用户无法使用打包和构建插件功能。

## 配置步骤

### 1. 配置 API 地址和客户端 ID
在应用启动时（例如在 `Application` 类的 `onCreate` 方法中），需要初始化认证配置：

```kotlin
import org.autojs.autojs.auth.AuthConfig

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // 初始化认证配置
        AuthConfig.init(
            baseUrl = "https://your-api-server.com",  // 替换为实际的 API 地址
            clientId = "your-client-id",              // 替换为实际的客户端 ID
            rsaPublicKey = """
                -----BEGIN PUBLIC KEY-----
                MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC...
                -----END PUBLIC KEY-----
            """.trimIndent()  // 替换为实际的 RSA 公钥
        )
    }
}
```

### 2. 获取配置信息
- **API 地址**：从后端开发人员或项目配置中获取
- **客户端 ID**：从后端开发人员或项目配置中获取
- **RSA 公钥**：从后端开发人员或项目配置中获取（PEM 格式）

### 3. 加密方式
登录和注册请求使用 AES + RSA 混合加密：
- 生成随机 AES 密钥（32 字节）
- 使用 RSA 公钥加密 AES 密钥
- 使用 AES 密钥加密请求数据
- 加密后的 AES 密钥放在请求头 `encrypt-key` 中
- 加密后的请求数据放在请求体中

这与前端（plus-ui）的加密方式完全一致。

## 功能说明

### 登录功能
1. 用户输入手机号
2. 查询手机号关联的租户
3. 选择租户（如果多个）
4. 输入用户名和密码
5. 输入验证码（如果需要）
6. 点击登录

### 注册功能
注册功能已在代码中实现，但 UI 界面待完善。

### 登录状态检查
在以下场景中会检查登录状态：
- 打包 APK（BuildActivity）
- 构建插件（PluginBuildActivity）

如果用户未登录，会提示用户登录。

## 注意事项

1. **RSA 公钥格式**：必须是 PEM 格式，包含 `-----BEGIN PUBLIC KEY-----` 和 `-----END PUBLIC KEY-----` 标记
2. **API 地址**：确保 API 地址正确，并且应用可以访问
3. **网络权限**：确保应用有网络访问权限
4. **HTTPS**：建议使用 HTTPS 协议保证数据安全

## 相关文件

- `AuthService.kt`：认证服务，处理登录、注册等操作
- `AuthApi.kt`：API 接口定义
- `CryptoUtils.kt`：加密工具类
- `LoginActivity.kt`：登录界面
- `AuthConfig.kt`：认证配置





