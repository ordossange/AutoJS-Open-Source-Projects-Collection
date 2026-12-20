package com.autojs.strike.engine;

import java.util.ArrayList;
import java.util.List;

/**
 * 规则库(硬编码)。规则源自红队知识库 skill/信息泄露.md、前端加密密钥提取.md 等。
 * 设计原则:优先"字段名+值" key/value 正则;裸宽泛正则不用,valueOnly 规则靠强前缀锚定。
 */
public final class RuleRegistry {

    /** CONTENT 规则:对文本(headers/body/JS/WS)运行 */
    public static final List<Rule> CONTENT = new ArrayList<>();

    /** PATH 规则:对 URL path 匹配 */
    public static final List<Rule> PATH = new ArrayList<>();

    /** QUERY_PARAM 规则:对 query 参数名匹配 */
    public static final List<Rule> QUERY_PARAM = new ArrayList<>();

    /** JS 注释/上下文关键词:命中即标记该 JS 含敏感注释 */
    public static final List<String> JS_COMMENT_KEYWORDS = new ArrayList<>();

    static {
        registerContent();
        registerPath();
        registerQueryParam();
        registerJsCommentKeywords();
    }

    private static void registerContent() {
        // ---------- 云 AK/SK ----------
        CONTENT.add(Rule.contentValue("阿里云AccessKey", "high", "LTAI[0-9A-Za-z]{12,20}", "accessKey"));
        CONTENT.add(Rule.contentValue("腾讯云SecretId", "high", "AKID[0-9A-Za-z]{13,}", "secretId"));
        CONTENT.add(Rule.contentValue("AWS AccessKey", "high", "\\bAKIA[0-9A-Z]{16}\\b", "awsAccessKey"));
        CONTENT.add(Rule.contentKV("云AccessKeySecret", "high",
                "(?i)(accessKeySecret|access_key_secret|secretKey|secret_key|AKSecret|sk)\\s*[:=]\\s*[\"']?([A-Za-z0-9+/]{20,})", 1, 2));
        CONTENT.add(Rule.contentValue("云元数据端点", "high",
                "(100\\.100\\.100\\.200|169\\.254\\.169\\.254|metadata\\.tencentyun\\.com|metadata\\.google\\.internal)", "cloudMetaEndpoint"));

        // ---------- JWT / Token / 会话 ----------
        CONTENT.add(Rule.contentValue("JWT Token", "high", "eyJ[A-Za-z0-9_-]{10,}\\.[A-Za-z0-9_-]{10,}\\.[A-Za-z0-9_-]{5,}", "jwt"));
        CONTENT.add(Rule.contentKV("Bearer Token", "high", "(?i)\\bbearer\\s+([A-Za-z0-9_\\-\\.=]{20,})", 0, 1));
        CONTENT.add(Rule.contentKV("OAuth AccessToken", "high", "\"(access_token|refresh_token)\"\\s*[:=]\\s*\"([^\"]{20,})\"", 1, 2));
        CONTENT.add(Rule.contentKV("SessionID", "medium", "(?i)(JSESSIONID|PHPSESSID|session_id|sid)=([A-Za-z0-9_-]{16,})", 1, 2));
        CONTENT.add(Rule.contentKV("JWT签名密钥", "high",
                "(?i)(JwtSecret|jwt_secret|jwtSecret|signKey|sign_key)\\s*[:=]\\s*[\"']([^\"']{6,})", 1, 2));

        // ---------- 数据库 ----------
        CONTENT.add(Rule.contentValue("JDBC连接串", "high",
                "jdbc:(mysql|postgresql|sqlserver|oracle|mariadb|h2|derby|sqlite)://[^\\s\"'<>]+", "jdbcUrl"));
        CONTENT.add(Rule.contentValue("Redis连接串", "high", "\\brediss?://[^\\s\"'<>]+", "redisUrl"));
        CONTENT.add(Rule.contentValue("MongoDB连接串", "high", "\\bmongodb(\\+srv)?://[^\\s\"'<>]+", "mongoUrl"));
        CONTENT.add(Rule.contentKV("数据库口令", "high",
                "(?i)(DB_PWD|DB_PASSWORD|DatabasePassword|RedisPassword|spring\\.datasource\\.password|db_pass)\\s*[:=]\\s*[\"']?([^\"'\\s]{6,})", 1, 2));

        // ---------- 企业 Secret(AppSecret/钉钉/飞书/微信) ----------
        CONTENT.add(Rule.contentKV("企业Secret", "high",
                "(?i)\\b(AppSecret|app_secret|CorpSecret|corp_secret|DingTalkSecret|DingSecret|FeishuSecret|LarkSecret|WechatSecret|WechatSecret|ClientSecret|client_secret|ApiSecret)\\b\\s*[:=]\\s*[\"']([A-Za-z0-9+/=_]{6,})", 1, 2));
        CONTENT.add(Rule.contentKV("应用AppID", "medium",
                "(?i)\\b(WechatAppID|wx_app_id|app_id|AppID|CorpId|corp_id|ClientID|client_id)\\b\\s*[:=]\\s*[\"']([A-Za-z0-9_-]{5,})", 1, 2));
        CONTENT.add(Rule.contentKV("微信小程序Secret参数", "high",
                "(?i)appid\\s*[=:]\\s*[^\\s&\"']+.*?secret\\s*[=:]\\s*([A-Za-z0-9+/=_]{10,})", 0, 1));

        // ---------- 地图 / 第三方 API Key ----------
        CONTENT.add(Rule.contentKV("高德/百度/天地图Key", "medium",
                "(?i)\\b(amap[_-]?key|gaode[_-]?key|baidu[_-]?ak|tianditu[_-]?key)\\b\\s*[:=]\\s*[\"']([A-Za-z0-9_-]{16,64})", 1, 2));
        CONTENT.add(Rule.contentKV("通用API Key", "medium",
                "(?i)\"?(api[_-]?key|apikey|app[_-]?key|appkey|x-api-key)\"?\\s*[:=]\\s*[\"']?([A-Za-z0-9._~+/=-]{8,})", 1, 2));
        CONTENT.add(Rule.contentValue("OpenAI风格API Key", "high", "sk-[A-Za-z0-9]{20,}", "apiKey"));
        CONTENT.add(Rule.contentKV("Sentry DSN", "medium", "https://([a-f0-9]+)@sentry\\.io/\\d+", 0, 0));

        // ---------- 硬编码密码 ----------
        CONTENT.add(Rule.contentKV("硬编码密码", "high", "(?i)\"?(password|passwd|pwd|pass)\"?\\s*[:=]\\s*[\"']([^\"']{4,30})", 1, 2));
        CONTENT.add(Rule.contentValue("JS密码模式", "medium", "[\"'][A-Z][a-z]{2,6}[@#$!%^&*][0-9]{2,4}[\"']", "passwordPattern"));
        CONTENT.add(Rule.contentKV("邮件服务密码", "high",
                "(?i)(MAIL_PASSWORD|EMAIL_PASSWORD|smtp_pass|mail_pass|smtp_pwd)\\s*[:=]\\s*[\"']?([^\"'\\s]{4,})", 1, 2));

        // ---------- 私钥 / 加密密钥 ----------
        CONTENT.add(Rule.contentValue("RSA私钥", "critical", "-----BEGIN RSA PRIVATE KEY-----", "privateKey"));
        CONTENT.add(Rule.contentValue("EC私钥", "critical", "-----BEGIN EC PRIVATE KEY-----", "privateKey"));
        CONTENT.add(Rule.contentValue("OpenSSH私钥", "critical", "-----BEGIN OPENSSH PRIVATE KEY-----", "privateKey"));
        CONTENT.add(Rule.contentValue("通用私钥", "critical", "-----BEGIN PRIVATE KEY-----", "privateKey"));
        CONTENT.add(Rule.contentValue("PGP私钥", "critical", "-----BEGIN PGP PRIVATE KEY BLOCK-----", "privateKey"));
        CONTENT.add(Rule.contentValue("加密私钥", "critical", "-----BEGIN ENCRYPTED PRIVATE KEY-----", "privateKey"));
        CONTENT.add(Rule.contentValue("证书文件", "medium", "-----BEGIN CERTIFICATE-----", "certificate"));
        CONTENT.add(Rule.contentKV("前端AES/DES硬编码密钥", "high",
                "(CryptoJS\\.(AES|DES|TripleDES)\\.(encrypt|decrypt))\\s*\\([^,]*,\\s*[\"']([^\"']{8,32})[\"']", 4, 4));
        CONTENT.add(Rule.contentKV("MasterKey/EncryptionKey", "critical",
                "(?i)\\b(MasterKey|master_key|EncryptionKey|AES_KEY|SM4_KEY|encryption_key)\\b\\s*[:=]\\s*[\"']([A-Za-z0-9+/=_]{8,})", 1, 2));
        CONTENT.add(Rule.contentValue("密钥文件路径", "high", "\\.(pem|key|p12|pfx|jks|keystore|der|cer|crt)\\b", "keyFilePath"));

        // ---------- 内网 / 敏感地址 ----------
        CONTENT.add(Rule.contentValue("内网IPv4", "medium",
                "\\b(?:10\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}|192\\.168\\.\\d{1,3}\\.\\d{1,3}|172\\.(?:1[6-9]|2\\d|3[01])\\.\\d{1,3}\\.\\d{1,3})\\b", "internalIp"));
        CONTENT.add(Rule.contentValue("内网域名", "medium", "(?i)\\b([\\w-]+\\.)+(internal|intranet|corp|local|lan|lcl|office)\\b", "internalDomain"));
        CONTENT.add(Rule.contentValue("Natapp内网穿透", "medium", "(?i)\\b[\\w-]+\\.(mynatapp\\.cc|natapp)", "natappTunnel"));
        CONTENT.add(Rule.contentValue("WebSocket端点", "medium", "wss?://[^\\s\"'<>]+", "wsEndpoint"));

        // ---------- 个人隐私数据 ----------
        CONTENT.add(Rule.contentValue("身份证号", "high", "\\b\\d{17}[\\dXx]\\b", "idCard", RuleRegistry::isValidIdCard));
        CONTENT.add(Rule.contentValue("手机号", "medium", "\\b1[3-9]\\d{9}\\b", "phone"));
        CONTENT.add(Rule.contentValue("邮箱地址", "low", "\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b", "email"));
        CONTENT.add(Rule.contentValue("MD5哈希", "medium", "\\b[a-f0-9]{32}\\b", "md5Hash"));
        CONTENT.add(Rule.contentValue("SHA256哈希", "low", "\\b[a-f0-9]{64}\\b", "sha256Hash"));
        CONTENT.add(Rule.contentValue("bcrypt哈希", "high", "\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}", "bcryptHash"));
    }

    private static void registerPath() {
        // Actuator
        PATH.add(Rule.path("Actuator端点", "high", "/actuator"));
        // Swagger / API 文档
        PATH.add(Rule.path("Swagger文档", "high", "/swagger"));
        PATH.add(Rule.path("API文档", "high", "/api-docs"));
        PATH.add(Rule.path("API文档", "high", "/doc.html"));
        PATH.add(Rule.path("API文档", "high", "/openapi"));
        PATH.add(Rule.path("API文档", "high", "/swagger-resources"));
        // Druid
        PATH.add(Rule.path("Druid监控", "high", "/druid"));
        // 源码/配置泄露
        PATH.add(Rule.path(".env配置泄露", "critical", "/.env"));
        PATH.add(Rule.path("Git源码泄露", "critical", "/.git"));
        PATH.add(Rule.path("SVN泄露", "high", "/.svn"));
        PATH.add(Rule.path("WEB-INF泄露", "high", "/web-inf"));
        PATH.add(Rule.path("Maven配置泄露", "medium", "/meta-inf/maven"));
        PATH.add(Rule.path("DS_Store泄露", "medium", "/.ds_store"));
        // 备份文件
        PATH.add(Rule.path("备份文件", "high", "/backup"));
        PATH.add(Rule.path("备份压缩包", "high", ".sql"));
        PATH.add(Rule.path("备份压缩包", "high", ".zip"));
        PATH.add(Rule.path("备份压缩包", "high", ".tar"));
        PATH.add(Rule.path("备份压缩包", "high", ".bak"));
        PATH.add(Rule.path("备份压缩包", "high", "/www."));
        // 管理后台
        PATH.add(Rule.path("管理后台", "medium", "/admin"));
        PATH.add(Rule.path("管理后台", "medium", "/manage"));
        PATH.add(Rule.path("管理后台", "medium", "/console"));
        PATH.add(Rule.path("管理后台", "medium", "/dashboard"));
        PATH.add(Rule.path("管理后台", "medium", "/panel"));
        // 调试/测试
        PATH.add(Rule.path("调试接口", "medium", "/debug"));
        PATH.add(Rule.path("测试接口", "medium", "/test"));
        PATH.add(Rule.path("phpinfo泄露", "high", "/phpinfo"));
        PATH.add(Rule.path("phpinfo泄露", "high", "/info.php"));
        PATH.add(Rule.path("健康检查", "low", "/health"));
        PATH.add(Rule.path("监控指标", "medium", "/metrics"));
        // kkFileView
        PATH.add(Rule.path("kkFileView预览", "medium", "/fpv/onlinePreview"));
        PATH.add(Rule.path("kkFileView预览", "medium", "/onlinePreview"));
        // 配置查询接口
        PATH.add(Rule.path("配置查询接口", "high", "/common/config/"));
        // 用户模拟接口
        PATH.add(Rule.path("用户模拟接口", "high", "/iambuttjoint"));
        // 密码找回/验证码
        PATH.add(Rule.path("密码找回", "medium", "/forgot-password"));
        PATH.add(Rule.path("密码重置", "medium", "/reset-password"));
        PATH.add(Rule.path("验证码接口", "low", "/send-sms"));
        PATH.add(Rule.path("验证码接口", "low", "/sendCode"));
        PATH.add(Rule.path("注册接口", "low", "/register"));
    }

    private static void registerQueryParam() {
        QUERY_PARAM.add(Rule.queryParam("敏感查询参数", "high", "(?i)(api[_-]?key|apikey|access[_-]?key|client[_-]?secret)"));
        QUERY_PARAM.add(Rule.queryParam("Token参数", "high", "(?i)(token|access[_-]?token|refresh[_-]?token|sid|session_id|ssotoken)"));
        QUERY_PARAM.add(Rule.queryParam("密码参数", "high", "(?i)(password|passwd|pwd|secret|sign|sig|auth)"));
    }

    private static void registerJsCommentKeywords() {
        // 待办/遗留
        JS_COMMENT_KEYWORDS.add("TODO");
        JS_COMMENT_KEYWORDS.add("FIXME");
        JS_COMMENT_KEYWORDS.add("HACK");
        JS_COMMENT_KEYWORDS.add("HOTFIX");
        JS_COMMENT_KEYWORDS.add("NEVER COMMIT");
        JS_COMMENT_KEYWORDS.add("DON'T COMMIT");
        // 测试/调试(最高价值)
        JS_COMMENT_KEYWORDS.add("测试账号");
        JS_COMMENT_KEYWORDS.add("默认密码");
        JS_COMMENT_KEYWORDS.add("初始密码");
        JS_COMMENT_KEYWORDS.add("测试环境");
        JS_COMMENT_KEYWORDS.add("内网地址");
        JS_COMMENT_KEYWORDS.add("开发服务器");
        JS_COMMENT_KEYWORDS.add("演示账号");
        JS_COMMENT_KEYWORDS.add("上线前删除");
        JS_COMMENT_KEYWORDS.add("不要提交到线上");
        JS_COMMENT_KEYWORDS.add("生产配置");
        JS_COMMENT_KEYWORDS.add("签名密钥");
        JS_COMMENT_KEYWORDS.add("加密密钥");
    }

    /**
     * 身份证号校验:18 位,第 7-14 位为出生日期 YYYYMMDD,
     * 要求日期合法(非未来)且年龄在 1-120 岁之间。
     * 用于过滤任意 18 位数字的误报。
     */
    static boolean isValidIdCard(String id) {
        if (id == null || id.length() != 18) return false;
        String datePart = id.substring(6, 14);
        java.time.LocalDate birth;
        try {
            int year = Integer.parseInt(datePart.substring(0, 4));
            int month = Integer.parseInt(datePart.substring(4, 6));
            int day = Integer.parseInt(datePart.substring(6, 8));
            birth = java.time.LocalDate.of(year, month, day);
        } catch (Exception e) {
            return false; // 非法日期
        }
        java.time.LocalDate today = java.time.LocalDate.now();
        if (birth.isAfter(today)) return false; // 出生日期在未来,排除
        long age = java.time.temporal.ChronoUnit.YEARS.between(birth, today);
        return age >= 1 && age <= 120;
    }
}
