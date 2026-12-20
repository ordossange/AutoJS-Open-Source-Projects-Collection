# HANDOVER · 跨平台课程助手

> 这份文档是给「接手维护的新会话」看的唯一入口。读完这一份就应该能改代码、跑测试、上真机，
> 不需要再翻历史对话。凡是需要行号的地方行都会漂移，所以同时给了函数名——**用函数名 grep，别记行号**。
>
> **只想继续干活、不打算改代码 → 直接跳 §11「开局 SOP」**，11 步命令照抄即可。
> 想改代码 → 先读 §4 答题链路，再读 §8 历史 bug（那里每条都配着「守着它的测试」）。

---

## 0. 一句话定位

油猴单文件脚本 `study-auto.user.js`，干两件事：

1. **视频**：接管 `<video>`，自动播放 / 倍速 / 静音 / 播完自动下一节；
2. **作业**：扫出本页题目 → 调大模型 → 解析答案 → 自动勾选或填入 → 由人（或开关）决定提交。

支持智慧树、中国大学 MOOC、雨课堂、学堂在线、学习通、U 校园，以及任意 `*.edu.cn` 自建域名。

---

## 1. 现状快照

| 项 | 值 |
|---|---|
| 版本 | **3.12**（2026-12-12，深色模式 + 面板流畅度） |
| 体积 | 单文件，约 **8360 行**，无构建、无依赖、无打包 |
| 测试 | **19 个正式回归**，`test/*.js`，全绿（新增 `theme.js` 16 项） |
| 真机战绩 | 学习通「思想道德与法治」第四章单元测验 21 题 → **97.6 / 100**，作业列表 5/5 已完成 |
| 已知缺口 | 见 §10 待办 |

---

## 2. 目录

```
study-auto.user.js      ← 唯一交付物，改这个
README.md               ← 面向使用者的说明 + 逐版变更（含踩坑复盘）
HANDOVER.md             ← 本文件
test/                   ← 回归测试，每个 .js 配一个同名 .html fixture
  goal.js/.html         ← v3.10 新增：及格优先 / 多选把握 / 全卷校验
  xcheck.js/.html       ← v3.11 新增：全卷校验按题干定位（题序≠题号时不能改错题）
  theme.js/.html        ← v3.12 新增：深色模式判定 + 拖动流畅度 + 日志滚动
  perf.js/.html         ← 性能：扫描合并、定时器降频（另有 heavy.html 无题页）
  font.js/.html         ← 字体反爬端到端（obf.ttf 缺失时自动调 tools/mkfont.py 重建到 .tmp/）
  .tmp/                 ← 测试运行时产物（截图 / 打包 zip / 16MB 的 obf.ttf），可随时清空，不进交付
  ...（其余见 §6）
tools/
  cx-login.js           ← 学习通扫码登录 + 常驻浏览器（后台任务方式跑）
  cx-rpc.js             ← 向那个浏览器发命令（eval / evalIn / goto / inject）
  probe.js              ← 各模型通道免 Key 可用性实测
  mkfont.py             ← 造字体反爬样本
.workbuddy/memory/      ← 逐日决策日志，按日期追加，改完代码记得写
.cxprofile/             ← 学习通真机用的 chromium 持久化 profile（登录态在这里）
```

**目录纪律**：新脚本一律进 `tools/` 或 `test/`，不要留 `_临时.js` 在仓库根；
截图/日志/状态文件写 `test/.tmp/` 或 `tools/.cx-*`，不要堆在 `test/` 根。

---

## 3. 脚本结构（章节 → 定位）

| # | 章节 | 起始 | 里面有什么 |
|---|---|---|---|
| 1 | 存储 / 配置 | 50 | `DEFAULT_CFG`、`store`（GM_* 优先，回落 localStorage `cwb_auto_v2:*`）、`PRESETS`（22 个模型通道） |
| 2 | 平台适配器 | 287 | 域名 → 选择器映射 |
| 3 | DOM 工具 | 389 | `allDocs`（穿透同源 iframe）、`qsa`、`text`、`visible`、`collectQuestions`（带 `QMEMO` 400ms 共享缓存） |
| 4 | 视频引擎 | 573 | 倍速、锁速、结束进下一节 |
| 5 | 答题引擎 | 942 | **改动的 90% 在这一章** |
| 6 | 章节树 / 调度 | 3646 | 章节识别、任务规划、`autopilot` |
| 7 | UI 面板 | 4877 | 七个页签、徽标、日志 |
| 8 | 启动 | 7911 | 单例闸 `__cwbBooted`、`every()` 定时器注册 |

---

## 4. 答题链路（改代码先读这条）

```
quizTick(2.5s 轮询)
  └─ collectQuestions()           扫出题盒（QMEMO 缓存 400ms/1200ms 负缓存）
      └─ runQuiz → solveOne(box)  逐题、串行、带节奏
          └─ answerFor(box)       三级取答案
              ├─ 1. answerCache   本次会话缓存（key = hash(题干+选项)）
              ├─ 2. bankLookup    本地题库（题干+选项都对上才用，跨会话持久化）
              └─ 3. askEngine()   调模型
                   ├─ voteBudget()            决定票数（v3.10 按题型分配）
                   ├─ askVote() ×N            每次打乱选项顺序，映射回原下标
                   ├─ tallyMultiWithConf()    多选：分项把握阈值（v3.10）
                   │  tallyVotes()            单选：取票最多
                   ├─ buildRepairPrompt()     解析不出时的「格式修复」（temp=0）
                   └─ buildJudgePrompt()      把握不足时的复核
          └─ applyAnswer()       勾选项 / 填文本
     └─ 全部答完 → crossCheckPage()   全卷一致性校验（v3.10，一次请求）
```

关键函数（**用名字 grep**）：

| 函数 | 作用 |
|---|---|
| `collectQuestions` | 扫题盒，带 `QMEMO` 缓存；空结果也缓存 1200ms |
| `garbleInfo` / `decodeWithFont` | 字体反爬识别与字形还原（含 v3.9.2 的改动率闸） |
| `answerFor` | 单题取答案的三级闸 |
| `askEngine` | 采样主循环 |
| `voteBudget` | 票数预算（v3.10 核心） |
| `tallyMultiWithConf` | 多选分项把握计票（v3.10） |
| `crossCheckPage` | 全卷校验（v3.10；v3.11 起按题干定位） |
| `matchXCheckRow` | 把模型回传的 `q` 认回题目（v3.11），短题干/共享长串都有保护 |
| `applyAnswer` | 把答案写进 DOM（点选项 / 填 UEditor 等） |
| `selectOption` | 选项点击策略链（input → label → 指针序列 → jQuery → 赋值） |
| `quizTick` | 2.5 秒轮询入口，含死循环守卫 |

---

## 5. v3.12 深色模式 + 面板流畅度

### 5.1 深色模式（原来 CSS 写了一半，没人挂 `dark` 类）

- 判定优先级：`CFG.theme`（auto/light/dark）→ 系统 `prefers-color-scheme` → 页面 `body` 背景亮度 < 0.42；
- `applyTheme()` 挂/去 `.dark`，并设 `color-scheme`，让滚动条/下拉箭头/checkbox 等原生控件一起变深；
- 监听 `matchMedia('(prefers-color-scheme: dark)')` 的 change，改系统主题即时生效；
- 设置页加「界面主题」下拉，`onchange` 立刻生效并落盘。

CSS 补全了原来缺的控件：按钮、下拉、输入框、选项卡、题目卡、徽章、滚动条、进度条。

### 5.2 流畅度

- **拖动面板**原来每个 `mousemove` 都写 `left/top`（强制重排），改为 rAF 合并 + `translate3d` 走合成层，
  松手再把位移结算成 `left/top` 并清 `transform`（否则会叠加位移）；
- **题目列表**重建 `innerHTML` 后恢复 `scrollTop`，答到第 15 题不再跳回顶部；
- **日志区**：内容没变不碰 DOM；用户上翻看历史时不再强行拽回底部；
- CSS 加 `contain: content` 隔离滚动容器、面板切换 160ms 淡入、按钮/选项卡颜色过渡；
- 尊重 `prefers-reduced-motion`，系统要求减少动效时全关。

守着它的测试：`test/theme.js` 16 项（深色三态、控件配色、拖动 transform 与落盘、日志不拽底）。

---

## 5b. v3.11.1 字体改动率闸只量题干段（修 §8 #12）

`decodeWithFont` 的改动率闸原来拿 `qText`（整题盒文本：题干 + 选项 + 题型标注）算替换率。
选项是正常字体、不可能被替换，于是真反爬的命中率被稀释——实测 28 个假字 / 61 个汉字 = **46%**，
低于 85% 阈值直接误判「换皮字体」，真反爬反而不解码。

修法：算比率前先切出题干段——按选项文本的最早出现位置截断，再扣掉 `（单选题）` 标注和题号。
断言见 `font.js` 新增的「没被误判成『换皮字体』（选项不计入改动率）」。

## 5. v3.11 全卷校验按题干定位（修 §10 #3）

`crossCheckPage()` 原来把 `collectQuestions()` 的下标当题号：清单第 N 行 = 「第 N 题」。
真机题盒 DOM 顺序可能和题干里印的题号不一致，模型回 `{"n":5}` 时改判会落到错误的题。

v3.11 让模型回传题干开头 `q`，定位**先按题干、再按 n 兜底**：

```json
{"fix":[{"q":"社会主义核心价值观的底色","n":5,"answer":["B"]}],"why":"与第 6 题矛盾"}
```

- `xcheckStemScore` = 题干二元组覆盖率 × 0.45 + 开头相似度 × 0.55，
  能区分「社会主义核心价值观的底色」和「社会主义是社会主义核心价值观的底色」这类共享长串；
- q 归一化后 < 4 字拒绝匹配 → 跳过该条改判并写日志，不瞎猜；
- 两条题干高度相似（分差 < 0.08）时用 n 二次确认，对不上就不动；
- 旧模型只回 n 仍然兼容（无 q 时走 n 兜底），`goal.js` 29 项不受影响。

守着它的测试：`test/xcheck.js` 15 项（q 指第 1 题、n 故意指第 3 题，断言只改第 1 题）。

---

## 5b. v3.10 改了什么（动机都来自真机数据）

真机 21 题 63 次请求拿 97.6 分。失分只有 1 题，而且**单选 9 题、判断 6 题全对**——
说明「每题投 3 票」对它们纯属重复扣费。于是：

### 5.1 及格优先：预算按题型分配

```js
// voteBudget(multi, hasOpts)
pass 模式：单选/判断 1 票 · 多选 multiVote(默认2) 票 · 填空/简答 1 票
full 模式：回到 answerMode 档位（1/3/5），每题打满
```

真机同一份卷子：**63 票 → 约 27 票**（21 题 9 单选 + 12 多选 + 6 判断 = 9+12+6 = 27）。

配套：`goalMode: 'pass'`、`goalScore: 70`（决定允许多少题失手）、
复核（`judgeOnTie`）在 pass 模式下只对多选生效——单选再复核一次纯属浪费。

### 5.2 多选分项把握（修「漏选」）

真机唯一失分：第 14 题多选漏了「始终站在人民大众立场」，得 2.4/4.8。
学习通多选判分是 **全对满分 / 漏选给一半 / 错选 0**，所以「某一项要不要勾」不是靠票数，
而是靠这一项自己的把握：盈亏平衡点恰好在 p=0.5，阈值取 `multiConfMin = 0.55`。

prompt 现在要求模型输出 `conf`：

```json
{"answer":["A","C"],"conf":{"A":0.9,"C":0.55},"reason":"≤15字"}
```

`tallyMultiWithConf` 优先用 conf；模型没给 conf 时回落原来的「过半票」。

### 5.3 全卷一致性校验（修「跨题矛盾」）

真机：第 5 题「底色是」答「中华文明」，而同一张卷第 17 题判断题「『社会主义』是底色」判「对」。
**两题自相矛盾**，模型答每题时只看得到自己那道题，逐题投票永远发现不了。

`crossCheckPage()`：整页答完后，把「题号+题干(70字)+选项(26字)+我的答案」压成清单，
**一次请求**让模型横向比对，返回 `{"fix":[{"n":5,"answer":["B"]}]}`，只改被点名的题。

- 每页只跑一次（`XCHECK.done` 落位），失败不重试；
- 答案基本来自题库/缓存时跳过（`modelSourced < 2`），不为省下的请求再付费；
- 成本约 1500 token，远低于逐题重投（45 秒 × N）。

### 5.4 prompt 瘦身

`promptTpl` 从 200+ 字压到 **124 字**，砍的全是模型本来就懂的常识；
题干截断 1500 → **600**（真机最长 120 字），选项单项截断 100 字；
删掉 `buildPromptOrdered` 末尾重复的「只输出一行 JSON」。

---

## 6. 测试

```bash
cd <项目根>
node test/goal.js     # v3.10 新增 29 项：预算 / conf / 阈值 / 全卷校验 / 请求数对比
node test/xcheck.js   # v3.11 新增 15 项：全卷校验按题干定位（题序≠题号）
node test/theme.js    # v3.12 新增 16 项：深色模式 / 拖动 transform / 日志不拽底
node test/font.js     # 字体反爬端到端
node test/perf.js     # 扫描合并、负缓存、iframe 换文档、定时器降频
node test/opt.js      # 四种选项形态（纯 div / 隐藏 input / 受控 / 多选）
node test/v27.js      # 21 题整页
node test/plain.js fill.js auto.js acc.js diag.js risk.js
node test/hunt.js ui35.js ui37.js panels.js loop.js pace.js
```

单测都自带 fixture 和 mock 通道（`window.fetch` 拦截 `fake.local`）。
**mock 必须按「选项文本」作答，不能写死字母**——脚本每次采样都会打乱选项顺序。

批量跑（长测试放后台，单条命令别超 120 秒）：

```bash
for t in goal xcheck font theme perf opt v27 plain fill auto acc diag risk ui35 ui37 panels loop pace; do
  printf "%-8s " "$t"; timeout 240 node test/$t.js 2>&1 | tail -1; echo
done
```

**测试产物**：截图、`v27-pack.zip`、16MB 的 `obf.ttf` 现在都写到 `test/.tmp/`（可直接清空，
`font.js` 发现字体缺失会用 `tools/mkfont.py` 自动重建）。
`test/` 根目录只允许出现 `.js` / `.html` / `.tmp/`——新增用例请遵守，不要再往根部写 png 或 ttf。

`test/` 里另有 v2.x 时代的老用例（`run*.js` / `ui*.js` / `cache.js` / `live.js` / `nokey-*.js` / `rate.js`），
需要外网 mock 通道，平时不必跑，改动不涉及老功能时可以跳过。

---

## 7. 学习通真机手册

### 7.1 登录（扫码，不用要密码）

```bash
# 常驻登录 + 页面 RPC（状态 tools/.cx-state.json，二维码 tools/.cx-qrcode.png，日志 tools/.cx.log）
node tools/cx-login.js         # 必须用后台任务方式跑，不要用 shell &，否则 shell 退出会带走浏览器
node tools/cx-rpc.js '{"cmd":"eval","code":"document.title"}'   # 发一条命令给那个浏览器
```

RPC 命令：`goto` / `frames` / `eval` / `evalIn`（按 URL 子串找 frame）/ `inject` / `shot` / `text` / `click` / `wait` / `quit`。

> 踩坑：用 `&` 起后台，shell 一退浏览器就被杀，内存里的登录 Cookie 不落盘
> （表现为 profile 里 Cookie 时间戳停在二维码生成之前）。务必用工具的后台任务机制。

### 7.2 课程页 / 作业入口

```
课程页  https://mooc2-ans.chaoxing.com/mooc2-ans/mycourse/stu?courseid=&clazzid=&cpi=&enc=
作业帧  iframe#frame_content-zy → mooc1.chaoxing.com/mooc2/work/list?courseId=&classId=&cpi=&ut=s&enc=
```

作业行是 `li[onclick="goTask(this)"]`，任务 URL 在它的 `data` 属性里；
`goTask` 走 `window.open`，**直接在主 frame 导航到那个 URL 更稳**，会落到 `dowork` 页。

### 7.3 提交链路（顺序别搞错）

```
a.completeBtn  →  submitValidate()
   → GET /mooc-ans/work/validate   （status 1=账号异常 / 2=要验证码 / 3=可提交）
   → ready2Submit()
   → workPop("确认提交？", ...)      ← 站内自定义弹窗，不是原生 confirm
   → 点 #popok                      ← 提交        #popno = 取消
   → 跳 /work/prompt，显示分数
```

弹窗文案对照：`确认提交？` = 无未答题；`您还有未做完的…` = 有未答。

### 7.4 真机注意事项

- 正常题干的字体**就是** `CXChineseQuote`，所以「有非系统字体」不等于字体反爬（见 §8 第 1 条）；
- 免 Key 通道（Pollinations）匿名限速 **45 秒/题**，超额返回 HTTP 402 `FREE_LIMIT`，脚本会读 Retry-After 自动等；
- 作业页选项顺序由平台打乱，`data` 属性是原始字母，勾选按 `data` 或文本匹配，**不要按显示位置**。

---

## 8. 历史 bug 与根因（改代码前必读，防止重犯）

| # | 现象 | 根因 | 修法 | 守着它的测试 |
|---|---|---|---|---|
| 1 | 题干被改成「(早选题)…既矛牟着…」 | `garbleInfo` 只看「有没有非系统字体」，而学习通正常题干就用 `CXChineseQuote`；字形比对把正常字误判成替换字（改动率 40%） | 加改动率闸：命中率 < 85% 判定「换皮字体」，不改题干并拉黑该字体 | `font.js` |
| 2 | 每 2.5 秒重扫全页，页面发涩 | `collectQuestions` 被 4 个周期任务各调一次，每次 `innerText`+`getComputedStyle` 强制布局 | `QMEMO` 400ms 共享窗口；**空结果也缓存 1200ms**（挂机 90% 时间在无题页面，这条最初漏了，用户反馈「优化无效」） | `perf.js` |
| 3 | 切章节后不答题 | `allDocs` 缓存只校验 iframe 元素 `isConnected`，没校验内部 document 被换 | 按 `{frame, doc}` 成对缓存，校验 `frame.contentDocument === doc` | `perf.js` |
| 4 | 21 题 7.7 秒全报「模型没给出可用答案」 | 选项识别为 0 → 走自由文本 → `parseAnswer` 拿不到 A-H → 抛异常 | `structOptions` 第 5 层兜底 + 空答案降级为「待人工」而不是报错 | `v27.js` |
| 5 | 全局跳出多个面板 | 脚本被拼接两份（两个 UserScript 头）；每层 iframe 都自己出面板 | 截断为单份 + `window.__cwbBooted` 单例闸 + `soloPanel` | `panels.js` |
| 6 | 填空填完又重答一遍 | 填完文本后 `questionKey`（题干文本）变了，`done` 对不上 | `stemText()` 扣掉 `ANSWER_ZONE_SEL`；`answeredBox` WeakSet | `fill.js` |
| 7 | 多选题只勾一个 | `tallyVotes` 单选逻辑套到多选 | `isMultiBox` 判定 + 逐项计票 | `opt.js` |
| 8 | 后台降频把挂机拖慢 4 倍 | 一刀切在 `document.hidden` 时降频，连 `autoStep` 翻页引擎也降 | 只降纯渲染（`renderQuizList`），干活路径全速 | `perf.js` |
| 9 | `auto.js` 在 Playwright 里莫名超时 | headless 下 `document.hidden` 恒为 true | `navigator.webdriver` 为 true 时不降频 | `perf.js` |
| 10 | 单选点了多个选项 | `selectOption` 的 parent 策略点到整组容器，`optEl` 变孤儿 | parent 策略移到链尾 + 父元素文本/input 数约束 | `opt.js` |
| 11 | 全卷校验把答案改到别的题上 | fix 只回 `n`，而 `n` 是 `collectQuestions` 下标；题盒 DOM 顺序 ≠ 平台题号 | fix 加回 `q`；`matchXCheckRow` 先按题干定位，n 只做兜底/相似时分歧 | `xcheck.js` |
| 12 | 真字体反爬被误判成「换皮字体」，不解码 | 改动率闸用 `qText`（整题盒文本）算比率，混进正常字体的选项和「单选题」标注，真反爬的命中率被稀释到 46%（< 85% 阈值） | 只量题干段：按选项文本切掉选项、扣掉题型标注/题号再算比率 | `font.js`（「没被误判成换皮字体」） |

---

## 9. 配置速查（`DEFAULT_CFG`，持久化在 `cwb_auto_v2:cfg`）

| 字段 | 默认 | 说明 |
|---|---|---|
| `pool` | `[]` | `[{id,name,base,key,model,enabled}]`，按顺序自动切换 |
| `goalMode` | `'pass'` | `pass` 够分停手 / `full` 每题打满票 |
| `goalScore` | `70` | pass 模式的目标分 |
| `multiVote` | `2` | 多选题票数 |
| `multiConfMin` | `0.55` | 多选分项入选阈值（漏选一半 / 错选 0，平衡点 0.5） |
| `crossCheck` | `true` | 全卷一致性校验 |
| `answerMode` | `'balanced'` | full 模式下的票数档位（1/3/5） |
| `voteShuffle` | `true` | 每次采样打乱选项顺序（只改 prompt，**不动 DOM**） |
| `quizAuto` / `quizAutoSubmit` | `true` / `false` | 自动作答 / 自动提交 |
| `riskPace` / `riskPaceMin/Max` | `true` / 5-16 秒 | 作答节奏，压「秒答」特征 |
| `garbleGuard` / `garbleDecode` | `true` / `true` | 字体反爬提示 / 自动解码 |
| `riskOn` | `true` | 风控总开关（预算、强制休息、凌晨不跑） |

---

## 10. 待办

1. **`goalScore` 目前是装饰品**——预算按题型分配，没有真正按「已得分数」做动态取舍。
   要做真·及格优先，需要在 `dowork` 页读到每题分值（详情页有「4.7 分」，作答页没有），
   或按「题数 × 满分」估算，然后维护一个 `earned` 账本，够线后把剩余题降为单票。
2. **全卷校验只看选择/判断题**，填空简答的自由文本无法比对。
3. ~~`crossCheckPage` 的题号是 `collectQuestions` 顺序，若页面题序和平台题号不一致会改错题~~ —— **v3.11 已修**：fix 回传 `q`，`matchXCheckRow` 先按题干定位、n 兜底；守着它的测试 `xcheck.js`。
4. 字体反爬的改动率闸是经验阈值（85%），只在学习通和自造 fixture 上验证过。
5. 一套更完整的真机回归：视频页倍速、章节自动跳转还没在真环境跑过。
6. **待测真机任务：学习通「教育劳动」作业**（用户 12-11 提出，v3.10 尚未在它上面跑过）。
   预期用 `tools/cx-login.js` 复用 `.cxprofile` 里的登录态 → 进课程 → 作业列表 → 按 §7.2/§7.3 流程走。
   这一份是新题型样本，跑完把「题数 / 用了几次请求 / 得分 / 错题类型」回填到 §1 与记忆日志。

---

## 11. 开局 SOP（新会话照抄即可跑，不必问人）

目标：把「教育劳动」那份作业答完（默认只答不提交）。全程 11 步，每步都有一句「看什么」。

```bash
cd /home/zpoz/WorkBuddy/2026-12-06-00-11-58

# ① 起常驻登录（后台任务方式，别用 shell &）
node tools/cx-login.js
#   看 tools/.cx.log；二维码在 tools/.cx-qrcode.png → 用 present_files 给人扫
#   码 115 秒自动换；state 见 tools/.cx-state.json（"step":"logged" 即成功）

# ② 登录成功后确认落脚点
node tools/cx-rpc.js '{"cmd":"eval","code":"location.href"}'

# ③ 找作业列表（作业清单在 iframe 里，别在主 frame 找）
node tools/cx-rpc.js '{"cmd":"evalIn","frame":"mooc2/work","code":"(()=>[...document.querySelectorAll(\"li\")].filter(e=>/待做|未交|作业|测验/.test(e.innerText)).map(e=>({txt:e.innerText.replace(/\\s+/g,\" \").slice(0,60),data:[...e.attributes].filter(a=>/^data/.test(a.name)).map(a=>a.value)})))()"}'

# ④ 作业行是 li[onclick="goTask(this)"]，URL 在 data 属性里；取出来后主 frame 直接 goto
node tools/cx-rpc.js '{"cmd":"goto","url":"<上一步取到的作业 URL>","waitMs":70000}'
#   落到 .../mooc2/work/dowork?... 就是作答页

# ⑤ 确认题量与题型
node tools/cx-rpc.js '{"cmd":"eval","code":"(()=>({q:document.querySelectorAll(\".TiMu\").length,body:document.body.innerText.replace(/\\s+/g,\" \").slice(0,300)}))()"}'

# ⑥ 写配置 + 自动重载（tools/cx-cfg.json 是真机实测过的那份：pass 模式 + Pollinations 免 Key）
node tools/cx-rpc.js --cfg tools/cx-cfg.json
#   这一条会写 localStorage['cwb_auto_v2:cfg'] 并在 400ms 后 reload；
#   换 Key 时只改 cx-cfg.json 的 pool，别在页面里手写 setItem（三层引号极易抄错）

# ⑦ 注入脚本并确认面板
node tools/cx-rpc.js '{"cmd":"inject","all":false,"waitMs":30000}'
node tools/cx-rpc.js '{"cmd":"eval","code":"(()=>({panel:!!document.getElementById(\"cwb-auto-panel\"),ver:window.__cwbDebug&&window.__cwbDebug.version,errs:(window.__cwbDebug.errs||[]).slice(-3)}))()"}'

# ⑧ 等它跑（Pollinations 45 秒/题，21 题约 16 分钟）。每 3-5 分钟看一次：
node tools/cx-rpc.js '{"cmd":"eval","code":"(()=>{const D=window.__cwbDebug;const q=D.collectQuestions();return{filled:q.filter(b=>/check_answer|aria-checked=\"true\"/.test(b.innerHTML)).length,total:q.length,done:Object.keys(D.quiz.done||{}).length,failed:D.quiz.failed||0,log:(document.getElementById(\"cwb-auto-panel\").innerText||\"\").replace(/\\s+/g,\" \").slice(-120)}})()"}'

# ⑨ 提交前自检（见 §12），⑩ 提交（人确认后再做），⑪ 回填 §1 与记忆日志
```

**失败对照**

| 现象 | 原因 / 处理 |
|---|---|
| 起 ① 后 `.cx.log` 无输出 | profile 被锁：删 `.cxprofile/SingletonLock` 再起 |
| 二维码扫了没反应 | 看 `.cx-state.json`；fid 要匹配学校（真机用 `fid=2080`） |
| 面板不出 | `inject` 的 `all:false` 只注主 frame；`__cwbDebug` 为空就是注入失败，看 `pageerror` |
| 题干出现错字（「单选题」→「早选题」） | 字体解码误判；v3.9.2 已修（改动率闸 <85% 就不解），仍出现就把 `garbleDecode` 置 `false` 重载 |
| 一直不动、日志停在某题 | `__cwbDebug.errs` 有环形缓冲；也可能是 `FREE_LIMIT` 限速，正常会等 39-43 秒 |

**想快**：填一个免费 Key 换掉 `pool` 即可（智谱 `GLM-4-Flash`、硅基流动 `Qwen3-8B`、魔搭每日 2000 次都是 0 成本），
`base` 用各自的 OpenAI 兼容端点，`model` 填对应型号；有 Key 后 21 题从 16 分钟降到 2-3 分钟。

---

## 12. 答案验收与人工修正（真机踩过的坑）

作答页的选中态**不在选项文字上**，提取要用这套：

```js
[...box.querySelectorAll('[aria-checked=true]')].map(o => {
  const n = o.querySelector('.num_option');
  return (n ? n.getAttribute('data') : '') + ' ' + (o.getAttribute('aria-label') || '');
})
```

- `num_option[data]` 是**原始字母**；平台会把选项顺序打乱，所以只认 `data`，不要按显示位置；
- 单选/判断：每题必须**恰好 1 项**；多选：允许 2+ 项，但低于 `multiConfMin` 的项不勾；
- 有空题就是没答上，别提交（弹窗会写「您还有未做完的」）。

**同卷矛盾**：v3.10 的 `crossCheckPage` 会自动发现并改判（真机案例：第 5 题答「中华文明」、
第 17 题判「社会主义是底色」为「对」，两题互斥）。判完仍建议人过一眼，因为它是**一次模型请求**，不是形式化证明。

**提交前三条硬断言**（真机就是这么核的）：

```js
const qs = __cwbDebug.collectQuestions();
({ 空题: qs.filter(b => !b.querySelector('[aria-checked=true]') && !b.querySelector('textarea,input')).length,
   单选多项: qs.filter(b => /单选/.test(b.innerText) && b.querySelectorAll('[aria-checked=true]').length > 1).length,
   总题数: qs.length })
```

三条都干净才点 `a.completeBtn`（链路见 §7.3，确认按钮是 `#popok`，不是原生 confirm）。
