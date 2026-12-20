<div align="center">

# ⚡ JsStrike

**Burp Suite 敏感信息实时提取插件**

在 Burp 中监听所有 HTTP/HTTPS 流量,实时提取 **云 AK/SK、JWT、数据库连接串、企业 Secret、硬编码密码** 等敏感信息。86 条规则、72 种敏感类型,去重实时展示,一键导出报告。

[![Burp](https://img.shields.io/badge/Burp%20Suite-Pro-ff6600?logo=burpsuite&logoColor=white)](https://portswigger.net)
[![Montoya](https://img.shields.io/badge/API-Montoya-6a29a4)](https://portswigger.github.io/burp-extensions-montoya-api/)
[![Java](https://img.shields.io/badge/Java-11+-007396?logo=java&logoColor=white)](https://www.java.com)
[![Version](https://img.shields.io/badge/Version-1.0.1-blue.svg)](https://github.com)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**JsStrike By NANA** · [GitHub](https://github.com/C4nXu3)

</div>

---

## 🎯 痛点解决

| 痛点 | 传统方案 | **JsStrike** |
|---|---|---|
| **FindSomething / 雪瞳 只能在 Chrome 用** | 必须开浏览器,页面要能加载才能扫 | ✅ **基于 Burp**,任何流量都能扫,与浏览器解耦 |
| **小程序 / 伪小程序 / App 微信 debug 逆向太麻烦** | 需要开 DevTools、翻 WebView、折腾抓包工具 | ✅ 微信内置浏览器 / 小程序 WebView / App 流量进入 Burp 即可扫,无需逆向 |
| **HAE 等插件对"隐藏 JS 静态文件"的用户不友好** | 只扫 JS 文件,静态文件一隐藏就漏 | ✅ 不只扫 JS —— **所有响应体、请求头、URL 路由、query 参数**全扫,不依赖静态文件可见 |

---

## ✨ 功能亮点

| | 能力 |
|---|---|
| 🛰️ **全流量监听** | Burp 中所有 HTTP/HTTPS 请求与响应自动过检,含 Proxy / Repeater / Scanner / Intruder |
| 🧠 **86 条规则 · 72 种类型** | 云 AK/SK、JWT、数据库串、企业 Secret、硬编码密码、内网资产、隐私数据、敏感路由等 13 大类 |
| ⚡ **异步扫描** | 转发与扫描解耦:流量只入队,后台线程慢慢扫,不影响 Burp 响应速度 |
| 🎯 **智能去重** | 按 `类型+键+值` 去重,海量流量不刷屏 |
| 🔍 **全方位扫描** | 不只看 JS —— 请求头 / 响应头 / body / URL 路由 / query 参数全覆盖 |
| 🔒 **HTTPS 零配置** | 复用 Burp 的解密能力,无需自装证书 |
| 🎨 **等级着色** | 严重=深红 / 高危=红 / 中危=黄 / 低危=无色,一眼分清 |
| 📋 **便捷交互** | 值右键复制、来源点击跳转、类型过滤、关键词搜索 |
| 📄 **报告导出** | 一键导出 **Markdown / CSV**,按等级统计,直接归档 |

---

## 📸 界面预览

![JsStrike 界面预览](docs/screenshot.png)

| 区域 | 说明 |
|---|---|
| **顶部** | Author: NANA + GitHub 链接(可点击) |
| **工具栏** | 类型过滤 / 关键词搜索 / 过滤 / 重置 / 清空 / 导出 |
| **结果表** | 敏感类型 · 严重等级 · 键 · 值 · 来源 · 范围 · 时间 |
| **交互** | 值列**右键复制** · 来源列**单击跳转** |

---

## 🚀 快速开始

### 1. 构建插件

```bat
cd E:\ATT\Burpsuite\extensions\BurpSensitiveExtractor
build.bat
```

产物:`E:\ATT\Burpsuite\extensions\JsStrike.jar`

### 2. 加载到 Burp

1. 打开 Burp Suite Pro
2. **Extender → Extensions → Add**
3. Extension Type: **Java**,选 `JsStrike.jar`
4. Next → Output 面板显示:
   ```
   JsStrike By NANA https://github.com/C4nXu3 插件加载成功!
   ```
5. Burp 顶部出现 **「JsStrike」** Tab

### 3. 开始使用

- 浏览器 / 小程序 / App 代理指向 Burp(8080),正常访问
- 切到「JsStrike」Tab,实时查看提取结果
- 需要归档时点「导出报告」(Markdown / CSV)

---

## 🧠 规则库(86 条 / 72 种类型)

| 分类 | 覆盖 |
|---|---|
| ☁️ **云 AK/SK** | 阿里云(AK/LTAI)、腾讯云(SecretId/AKID)、AWS(AKIA)、AccessKeySecret、云元数据端点 |
| 🔑 **Token / 会话** | JWT、Bearer、OAuth Access/Refresh Token、SessionID、JWT 签名密钥 |
| 🗄️ **数据库** | JDBC、Redis、MongoDB 连接串、数据库口令 |
| 💬 **企业 Secret** | 微信 AppSecret、企业微信 CorpSecret、钉钉、飞书、OAuth ClientSecret |
| 🗺️ **地图 / API** | 高德 / 百度 / 天地图 Key、通用 API Key、OpenAI `sk-`、Sentry DSN |
| 🔐 **硬编码密码** | password/pwd/passwd 字段、JS 密码模式、邮件服务密码 |
| 🔏 **私钥 / 密钥** | RSA/EC/OpenSSH/PGP 私钥、前端 AES/DES 密钥、MasterKey、密钥文件路径 |
| 🕸️ **内网资产** | 内网 IPv4、内网域名、Natapp 穿透、WebSocket 端点 |
| 👤 **隐私数据** | 身份证号(**年龄 1-120 校验**)、手机号、邮箱、哈希 |
| 📝 **JS 注释** | TODO/FIXME/HACK、测试账号、默认密码、内网地址等 |
| 🧭 **敏感路由** | /actuator、/swagger、/api-docs、/druid、/.env、/.git、/WEB-INF 等 |
| ⚡ **场景标记** | 返回包泄露凭据、明文密码泄露、前端脱敏绕过、匿名保护失效 |
| 🔗 **敏感参数** | URL query 中的 token/password/sign/secret 等 |

---

## 🏗️ 架构

```mermaid
flowchart TD
    B[Burp 捕获所有 HTTP 请求/响应] --> H[SensitiveHttpHandler<br>只入队 不阻塞]
    H --> Q[ScanQueue<br>异步扫描队列]
    Q --> W[后台扫描线程<br>86 条规则匹配]
    W --> D[FindingDedup<br>签名去重]
    D --> E[EDT 批量刷新<br>JsStrike Tab]
```

- **异步**:扫描在后台线程,转发/响应零等待
- **去重**:`ConcurrentHashMap` 签名去重,重复流量不重复报
- **安全**:只读分析,不修改任何请求/响应,`continueWith` 原样放行

---

## 📂 目录结构

```
BurpSensitiveExtractor/
├── src/
│   ├── com/burp/sensitive/          插件核心(新写)
│   │   ├── BurpExtender.java        Montoya 入口
│   │   ├── handler/                 扫描编排 + HTTP 回调
│   │   ├── ui/                      结果面板 + 表格模型
│   │   └── util/                    Burp 对象适配
│   └── com/autojs/strike/           规则引擎(复用)
│       ├── engine/                  规则库 + 扫描器
│       ├── model/                   发现条目
│       ├── report/                  报告导出
│       └── util/                    工具类
├── build.bat                        构建脚本
└── README.md
```

---

## 🛠️ 构建与依赖

- **JDK 11+**
- **Burp Suite Pro**(支持 Montoya API)
- 编译 classpath:`burpsuite_pro.jar`(含 Montoya API)
- 无 Maven / Gradle,`build.bat` 一条命令构建

```bat
build.bat
```

---

## 📅 版本记录

### v1.0.1(当前)
- ✅ 全流量 HTTP/HTTPS 敏感信息提取
- ✅ 86 条规则 / 72 种敏感类型
- ✅ 异步扫描,不阻塞 Burp
- ✅ 严重等级着色(critical/high/medium/low)
- ✅ 值列右键复制、来源列点击跳转
- ✅ 身份证号年龄 1-120 岁校验
- ✅ 报告导出(Markdown / CSV)

### 规划中 🔜
- 🧪API路由提取
- 🎯 一键未授权/越权测试

---

## ⚠️ 免责声明

> 🚨 本插件仅供**授权**的安全测试、渗透测试与学习研究使用。使用者须确保已获得目标系统**明确授权**并遵守当地法律法规。开发者不对任何**未授权使用**或由此产生的后果负责。

---

## 📄 许可证

[MIT License](LICENSE) © 2026 **NANA**（NANA是谁？是我所有温柔的归宿）

---

**JsStrike By NANA** · [https://github.com/C4nXu3](https://github.com/C4nXu3)
