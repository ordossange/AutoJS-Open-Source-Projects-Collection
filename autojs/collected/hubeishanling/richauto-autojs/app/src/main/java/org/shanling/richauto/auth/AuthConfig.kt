package org.shanling.richauto.auth

/**
 * 认证配置
 * 需要在应用启动时初始化这些配置
 */
object AuthConfig {
    /**
     * API 基础 URL
     * 需要配置实际的 API 地址，例如：https://api.example.com
     */
    var BASE_URL: String = "http://www.sanguoyr.top/prod-api/"
    // var BASE_URL: String = "http://192.168.1.58:8080/"
        private set

    /**
     * 客户端 ID
     * 需要配置实际的客户端 ID
     */
    var CLIENT_ID: String = "428a8310cd442757ae699df5d894f051"
        private set

    /**
     * RSA 公钥
     * 需要配置实际的 RSA 公钥
     */
    var RSA_PUBLIC_KEY: String = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKoR8mX0rGKLqzcWmOzbfj64K8ZIgOdHnzkXSOVOZbFu/TJhZ7rFAN+eaGkl3C4buccQd/EjEsj9ir7ijT7h96MCAwEAAQ=="
        private set

    /**
     * RSA 私钥（可选，用于解密服务器返回的加密响应）
     * 注意：通常 Android 端不建议存储私钥，但如果服务器需要加密响应，则需要配置
     */
    var RSA_PRIVATE_KEY: String = "MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAmc3CuPiGL/LcIIm7zryCEIbl1SPzBkr75E2VMtxegyZ1lYRD+7TZGAPkvIsBcaMs6Nsy0L78n2qh+lIZMpLH8wIDAQABAkEAk82Mhz0tlv6IVCyIcw/s3f0E+WLmtPFyR9/WtV3Y5aaejUkU60JpX4m5xNR2VaqOLTZAYjW8Wy0aXr3zYIhhQQIhAMfqR9oFdYw1J9SsNc+CrhugAvKTi0+BF6VoL6psWhvbAiEAxPPNTmrkmrXwdm/pQQu3UOQmc2vCZ5tiKpW10CgJi8kCIFGkL6utxw93Ncj4exE/gPLvKcT+1Emnoox+O9kRXss5AiAMtYLJDaLEzPrAWcZeeSgSIzbL+ecokmFKSDDcRske6QIgSMkHedwND1olF8vlKsJUGK3BcdtM8w4Xq7BpSBwsloE="
        private set

    /**
     * 租户 ID
     * 需要配置实际的租户 ID
     */
    var TENANT_ID: String = "000000"
        private set

    /**
     * 初始化配置
     */
    fun init(baseUrl: String, clientId: String, rsaPublicKey: String, tenantId: String = "", rsaPrivateKey: String = "") {
        BASE_URL = baseUrl
        CLIENT_ID = clientId
        RSA_PUBLIC_KEY = rsaPublicKey
        RSA_PRIVATE_KEY = rsaPrivateKey
        TENANT_ID = tenantId
    }
}



