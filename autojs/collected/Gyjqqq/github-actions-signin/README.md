# GitHub Actions 每日自动签到

零服务器、零维护、公开仓库完全免费的定时签到方案。

本仓库含三套独立方案，按需取用：

| 方案 | 脚本 / 工作流 | 适用对象 | 凭证 |
| --- | --- | --- | --- |
| **WorkBuddy 官方桌面端签到（推荐）** | `scripts/workbuddy_checkin.py` · `workbuddy-checkin.yml` | WorkBuddy / CodeBuddy 桌面端积分 | 本机令牌文件 或 Secret |
| 通用网站签到 | `scripts/signin.mjs` · `signin.yml` | 任意「带 Cookie 的网站」业务接口 | Cookie Secret |
| 成长中心连登兑换 | `scripts/growth-redeem.mjs` · `growth-redeem.yml` | codebuddy.cn / workbuddy.cn 成长中心兑换 | Cookie Secret |

> 你大概率是来看**第一个**的：它走官方积分接口、幂等、token 约 60 天有效，比 web 那套稳。下面重点讲它。

## 目录结构

```
.github/workflows/
  workbuddy-checkin.yml   官方桌面端签到（推荐，北京时间 11:45）
  signin.yml              通用网站签到
  growth-redeem.yml       成长中心连登兑换
scripts/
  workbuddy_checkin.py    官方桌面端签到执行器（纯标准库，无第三方依赖）
  signin.mjs              通用执行器
  growth-redeem.mjs       连登兑换执行器
  curl-to-task.mjs        cURL 转任务配置
  notify.mjs              通知推送（Bark / Telegram / Server酱）
config/tasks.json         通用签到任务配置
```

---

## 方案一：WorkBuddy 官方桌面端签到（推荐）

登录态来自 WorkBuddy 桌面客户端本地文件，**本机跑零配置**；上云跑只需两个 Secret。

### 它做什么

- 接口：`POST https://copilot.tencent.com/v2/billing/meter/daily-checkin`
- 请求头：`Authorization: Bearer <accessToken>` + `X-User-Id: <uid>`
- 签到前 / 后自动查积分；接口幂等（重复跑不重复发，返回「今日已签到」算成功）
- 支持多账号（每行一个）

### 凭证从哪来（自动识别，优先级从高到低）

1. 环境变量 `WORKBUDDY`：多账号，每行 `ACCESS_TOKEN#UID#备注`
2. 环境变量 `WORKBUDDY_ACCESS_TOKEN` + `WORKBUDDY_UID`：单账号
3. **本机文件**（仅本机跑时）：`%LOCALAPPDATA%\CodeBuddyExtension\Data\Public\auth\workbuddy-desktop.info` 的 `auth.accessToken` 与 `account.uid`

> `accessToken` 是 JWT，约 **60 天有效**；过期后对应账号报 401，重新填最新值即可。

### 上云配置（GitHub Actions）

1. 把这仓库推到 GitHub（公开仓库免费；代码里不含任何明文凭证）
2. 仓库 → Settings → Secrets and variables → Actions → New repository secret：

   | Secret | 值 |
   | --- | --- |
   | `WORKBUDDY_ACCESS_TOKEN` | 本机文件里 `auth.accessToken` 的完整字符串（以 `eyJ` 开头） |
   | `WORKBUDDY_UID` | 本机文件里 `account.uid`（形如 `85d0e2e8-...`） |

3. Actions 页 → 「WorkBuddy 每日签到」→ Run workflow，先手动跑一次验证

> **本机跑不需要任何 Secret**——脚本自动读本机文件。只有在云端 Runner 上才需要上面两个 Secret。

### 本地试跑

```bash
python scripts/workbuddy_checkin.py --dry-run          # 只加载登录态，不签到
python scripts/workbuddy_checkin.py                     # 真实签到
python scripts/workbuddy_checkin.py --no-notify        # 真实签到且不推送
```

### 退出码

- 成功 / 今日已签到（幂等命中）→ 0
- 令牌失效（401）或网络异常 → 1（GitHub 自动发邮件告警）

---

## 方案二：通用网站签到

适用于「能抓到业务接口 + 用 Cookie 鉴权」的任意网站。

### 三步

1. 浏览器登录 → F12 → Network → 勾选 Fetch/XHR → 手动签到 → 找那条业务接口（含 `sign`/`checkin`/`clock` 之类）→ Copy as cURL
2. 用转换脚本生成配置：`node scripts/curl-to-task.mjs curl.txt --name "站点名"`，把 Cookie 自动抽成 `{{COOKIE_1}}` 占位符
3. 把生成的 JSON 粘进 `config/tasks.json`，敏感值走 Secret

> 常见坑：Keycloak / OAuth 的登录跳转（`login-actions`、`authorize`、`callback`、`post-broker-login`）不是签到接口，`KC_RESTART` 票据一次性作废。要抓**登录之后**发出的业务请求。

### 配 Secrets

`COOKIE_站点名` 等，值 = 浏览器 Cookie 字符串。Secrets 加密存储、日志打码，公开仓库也安全。

---

## 方案三：成长中心连登兑换

适用于 codebuddy.cn / workbuddy.cn 成长中心（两域名同一套系统）。**该站点没有「签到」按钮**，打卡由服务端按登录自动记录；真正发积分的是「连登兑换」。

只需要 Secret `COOKIE_WORKBUDDY`（浏览器整条 Cookie）。档位 `7d` / `14d` / `28d` 每月限兑 1 次，连登天数每月清零。详情见脚本注释。

---

## 通知（可选）

Secrets 里加任意一个，运行完推到手机：

| 变量 | 渠道 |
| --- | --- |
| `BARK_KEY` | Bark（iOS） |
| `TELEGRAM_TOKEN` + `TELEGRAM_CHAT_ID` | Telegram |
| `SERVERCHAN_KEY` | Server酱（微信） |
| `WXPUSHER_APP_TOKEN` + `WXPUSHER_UID` | WxPusher（仅 workbuddy_checkin.py 用） |

都不配：失败时流程变红，GitHub 自动发邮件。

## 时间

cron 是 UTC，北京时间减 8：

| 北京时间 | cron |
| --- | --- |
| 09:00 | `0 1 * * *` |
| 11:45 | `45 3 * * *` |
| 20:00 | `0 12 * * *` |

## 四个坑（必看）

1. **会延迟**：Runner 可能晚 5–30 分钟，签到无所谓，抢购别用。
2. **60 天停用**：仓库 60 天无活动定时任务被禁用，偶尔手动 Run 一次保活。
3. **凭证会过期**：accessToken 约 60 天、web Cookie 更短；失效收通知后更新 Secret。
4. **风控**：境外 IP + 无浏览器指纹，京东 / 淘宝强风控易异常；网站签到 OK，淘宝淘金币用手机 AutoJS。
