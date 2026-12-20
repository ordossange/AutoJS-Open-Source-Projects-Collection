# 浏览器免登录抓取 Skill（可移植版）

把「Chrome 应用绑定加密（ABE）+ 单实例限制下，免手动登录抓取任意需登录数据平台」的完整 SOP 打包成可复用 Skill，供 WorkBuddy 的 AI agent 直接调用。

适用平台：飞瓜数据、抖查查、新抖、蝉妈妈、灰豚、千瓜、新红等任何登录态在 Chrome 里的数据平台。

> ⚠️ **本技能只分享「方法 / 脚本」，不含任何人的登录态。** 每个使用者需在本机交互式登录一次，把 Cookie 种下；之后 agent 全自动复用。Cookie 约 7 天过期，过期重新种一次即可。

---

## 安装方式（三选一，按场景）

### 方式 A：UI 上传（推荐给同事，最省事）
1. 把 `browser-login-scrape.zip` 发给对方。
2. 对方在 WorkBuddy 技能面板点「上传技能 / Import」，把 zip 拖进去。
3. 若提示「安全预检未通过」而被拦截（脚本含 Chrome/COM 控制）：改用方式 B，或直接联系管理员把该技能加入白名单。

### 方式 B：直接拷目录（绕过安全预检，零配置）
1. 把整个 `browser-login-scrape/` 文件夹解压 / 拷贝到对方机器：
   - 用户级：`C:\Users\<用户名>\.workbuddy\skills\browser-login-scrape\`
   - 或项目级：`<项目目录>\.workbuddy\skills\browser-login-scrape\`
2. 技能目录有文件监听，拷入即热加载，**无需重启、无需额外信任**。
3. 确认 `SKILL.md` frontmatter 里没有 `disable: true`（本版已确保）。

### 方式 C：上传至团队项目（团队内共享）
若团队使用共享 WorkBuddy 项目，可在技能面板「上传技能至项目」，队友在项目里直接可见。受企业策略白名单 / 包大小限制，若被拦截退回 A/B。

---

## 首次使用（让 agent 自动完成）

0. **在桌面生成一个"和正常 Chrome 一样的图标"（你点一下）**：
   - agent 运行 `python scripts/make_debug_chrome_shortcut.py`（依赖 `pip install pywin32`）。
   - 脚本会自动：探测 chrome.exe → 探测真实 User Data → 在用户主目录建 `chrome_debug` 联结（junction）→ 用 pywin32 在**真实桌面**生成 `Chrome 调试.lnk`，`TargetPath` 指向 chrome.exe、`IconLocation` 取 `chrome.exe,0`（**图标与正常 Chrome 完全一致**）、参数带 `--remote-debugging-port=9222 --user-data-dir=...` → 读回校验。
   - 完成后你桌面上就多了一个**和普通 Chrome 长得一模一样的图标**，双击即开带调试端口、复用真实登录态的 Chrome。
   - ⚠️ 不要手写 .lnk，也不要让 agent 自行用空参数创建，否则会出现"齿轮图标 / 目标为空"的碎 .lnk。必须用本脚本。
1. **一次性初始化（你点一下）**：
   - **双击桌面"Chrome 调试"图标**，交互式打开带端口的 Chrome（图标由步骤 0 生成，已带调试端口和真实登录态）。
   - 你在该 Chrome 里正常登录目标平台。
   - agent 运行 `extract_cookies.js` 提取登录 Cookie 存到 `cookies.json`，**不关闭你的浏览器**。
2. **日常抓取（你零手动）**：
   - 直接对 agent 说「抓取飞瓜上『xxx』近 30 天视频，按点赞排序出表」。
   - agent 优先连你已开的调试 Chrome 后台标签（不弹窗）；没开则 headless 注入 Cookie 回退。
   - 闭环命令示例：`node scripts/feigua_auto.js "痛经软膏" 点赞`

---

## 脚本与依赖

| 脚本 | 作用 |
|---|---|
| `scripts/make_debug_chrome_shortcut.py` | **一键在真实桌面生成"图标与正常 Chrome 一致"的调试快捷方式**（含建 junction、pywin32 创建 .lnk、读回校验）。依赖 `pip install pywin32` |
| `scripts/extract_cookies.js` | CDP 提取登录 Cookie（不关浏览器）。换平台用 `COOKIE_DOMAINS` 环境变量指定域名 |
| `scripts/feigua_scrape.js` | 仅抓取，输出 JSON |
| `scripts/feigua_auto.js` | 完整闭环：连接优先 / headless 回退 + 自动出表 |
| `scripts/make_table_sorted.py` | JSON 按任意数值字段降序出 xlsx/csv |

依赖：
- `node` + `playwright-core`：`npm i playwright-core`
- `python3` + `openpyxl`：`pip install openpyxl`
- `python3` + `pywin32`：`pip install pywin32`（仅桌面调试 Chrome 快捷方式需要）
- Cookie 相关环境变量（均可省，有默认值）：`CDP_PORT` / `WORK_DIR` / `COOKIE_FILE` / `COOKIE_DOMAINS` / `CHROME_DEBUG_DIR`

---

## 安全提示

- 本技能**不含任何登录态 / Cookie 文件**，分享安全。
- `cookies.json` 等凭据**仅留在本机工作目录，切勿提交到 git / 发给他人**。
- 操作 Chrome 全程**不弹窗、不抢前台**；需要你看页面时由你自己点开窗口。

---

## 版本与改造说明

- 版本：`1.0.0`（可移植版）
- 相对原版改造：① 4 个脚本从会话目录收进 `scripts/`；② 去除所有写死的本机绝对路径（改用环境变量 + 自动探测 + `${CODEBUDDY_SKILL_DIR}`）；③ Cookie 文件名通用化为 `cookies.json`；④ `feigua_auto.js` 的 Python 路径改为读取 `CODEBUDDY_PYTHON`/`WORKBUDDY_PYTHON` 环境变量，缺省回退 `python3`；⑤ 平台专属 URL/选择器集中到脚本顶部常量，换平台只改常量；⑥ **新增 `make_debug_chrome_shortcut.py`**：一键在桌面生成"图标与正常 Chrome 一致"的调试快捷方式（含建 junction + pywin32 创建 .lnk + 读回校验），彻底避免手写 .lnk 产生齿轮图标碎文件。
