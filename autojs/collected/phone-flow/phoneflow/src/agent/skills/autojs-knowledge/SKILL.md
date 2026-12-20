---
name: autojs-knowledge
description: "AutoJS 设备操作能力知识库（自足）— 手机 AutoJS 原子操作能力(查找/点击/输入/滑动/导航/感知/等待/结果) + 操作规范 + 操作示例 + 能力边界。为 algo_gen_autojs 生成脚本服务。references 仅作深入参考。"
tags: [autojs, script, automation, android, action-generation]
---

# AutoJS 设备操作能力（autojs-knowledge）

> **定位**：**手机 AutoJS 设备操作能力知识库（自足）**。本 skill 是 algo_gen_autojs 生成脚本时的**权威知识源**，主体承载三块：能力概览（做什么）→ 规范边界（怎么写对）→ 场景 recipe（按类型怎么生成，含示例）。
> **⚡ 触发**：algo_gen_autojs 生成 action/探针/job 脚本时，**读本 SKILL.md 主体即可覆盖绝大多数生成**；只有罕见能力细节才深读 references。
> **服务对象**：algo_gen_autojs（统一 AutoJS 脚本生成入口）。
> **职责边界**：
> - 本 skill = 设备操作能力知识（怎么用 AutoJS 操作手机）
> - algo_gen_autojs = 生成流程（加载本 skill 知识生成脚本，每步引用下方对应块）
> - algo_gen_fun = fun 业务设计；algo_gen_autojs = 探针决策（各自调 algo_gen_autojs）
> - job 管理归 job-manager；业务经验归 DB 经验库

---

## 一、能力概览（algo_gen_autojs：P1 选能力用）

> 生成脚本先看此表了解 AutoJS 能做什么，据此选操作模板。详细 API 见 `references/capability.md`。

| 分类 | 操作 | 作用/用法（简要）|
|------|------|------------------|
| **查找/定位** | `id("id")` | 按 id 定位（优先，稳定）|
| | `className("c")` | 按类名定位 |
| | `text("t")` / `textContains` / `textMatches` | 按文本定位 |
| | `desc("d")` | 按描述定位 |
| | `.findOne(t)` / `.findOnce()` / `.find()` | 查找单个/立即/全部 |
| | `.parent()` / `.children()` | 层级导航（找可点击父容器）|
| | `.bounds()` / `.centerX()/centerY()/top` | 取坐标/位置 |
| **点击** | `click(x,y)` | 坐标点击（通用首选）|
| | `click(bounds.center)` | 控件中心点击（推荐，自绘有效）|
| | `element.click()` | 无障碍点击（备选：原生控件可试，自绘不响应则换其他）|
| | `longClick(x,y)` | 长按 |
| | 找可点击祖先 | `while(p&&!p.clickable()) p=p.parent()` |
| **输入** | `setText("t")` | 写值（不触发，配回车）|
| | 点搜索/确认按钮 | 触发搜索（setText 后点按钮触发；press 不适配本设备，不用）|
| | `input("t")` | 模拟键盘（高德无效）|
| | 坐标点击聚焦 | `click(bounds中心)`（ed.click() 不聚焦）|
| **滑动/滚动** | `swipe(x1,y1,x2,y2,ms)` | 滑动 |
| | `scrollDown()/scrollUp()` | 滚动 |
| | `fling(...)` / `gesture(...)` | 快速滑动/手势 |
| **导航/按键** | `back()` / `home()` | 返回 / 回桌面 |
| | `press(keyCode)` | 按键（66回车 4返回 3Home）|
| | `app.launch(pkg)` | 启动 app |
| | `app.openAppSetting(pkg)` | 打开 app 设置 |
| **感知** | `dumpUiHierarchy()` | 导出 UI XML（业务层封装 probe-plane）|
| | `requestScreenCapture()` / `captureScreen(path)` | 截图 |
| | `uploadFile(path)` | 上传文件（截图上传网关文件服务）|
| **等待/条件** | `sleep(ms)` / `.findOne(t)` / `.waitFor()` | 等待/阻塞等元素/条件 |
| **结果/状态** | `$p.__result__` | 结果协议（status/summary/error/data）|
| | `.exists()` / `.isFocused()` / `.clickable()` / `.enabled()` | 控件状态判断 |

**定位顺序**：`id()` → `className()+enabled()` → `text()+父节点` → 坐标兜底（详见下节规范）

---

## 二、规范与边界（algo_gen_autojs：P5 校验用）

> 生成脚本**必须**遵守的核心规范 + 能力边界 + 一场景多候选。教训经验统一收敛于此（单一事实源），场景 recipe 只引用不重复。

### 核心规范（怎么写对）

1. **坐标点击优先，禁硬编码像素**：点击首选 `click(el.bounds().centerX(), el.bounds().centerY())`（基于控件自适应坐标）；**禁止直接写固定像素 `click(300,150)`**——硬编码坐标随设备/分辨率/布局变化即失效（fun24 教训）。坐标点击 ≠ 硬编码：`click(el.bounds().centerX(),...)` 是基于控件的自适应点击（首选），`click(300,150)` 才是硬编码（禁用）。
2. **输入 setText+回车**：坐标点击聚焦 → `setText("目标")` → **点搜索/确认按钮触发**（`input()` 对高德无效；setText 单独不触发响应；~~press(66)~~ **删除：本设备运行时 press 不适配，禁止使用**）。
3. **聚焦必须验证**：点击后**先验证聚焦**再 setText（`ed.isFocused()` 或感知 XML `focused="true"`）。点击可能被上层 View 覆盖拦截 → focused 仍 false、输入法不弹、setText 无效（高德搜索页实测）。聚焦失败先排查"点击是否命中真输入框"（感知 XML 看哪层响应、找可聚焦父容器/搜索栏容器），不盲目重复 setText+回车。
4. **多步操作分步 + findOne 自适应**：多步操作（点框→输入→搜索→选候选）**必须分步且每步 `控件定位 + findOne(超时)` 等元素出现**，每步判成功（失败返回 failed+error），**禁止固定 sleep 盲等 + 硬编码坐标**（加载时间不固定）。
5. **探针稳定 id 禁可变文本**：优先稳定 id，禁可变文本/占位符（TOP4 等动态数字会变）；`text()` 可能命中 enabled=false 占位节点，需检查 enabled/clickable 找可交互父节点。
6. **业务值参数化 `{{param}}`**：匹配文本是业务值 → 用 l2_params，不硬编码具体值。
7. **结果返回 `$p.__result__`**：脚本末尾设 status（success/failed + summary/error），否则系统无法判结果。**$p 由 cmd_action 总是自动初始化**（2026-08-20：无参数也注入 `if(typeof $p==="undefined"){$p={};}`，消除无参数时 `$p` 未定义→包装器检查 `$p.__result__` 抛错→Result 丢失）。脚本内直接 `$p.__result__=...`，**禁 `var p={}` 替代**（不同执行路径 $p 处理不一致导致 Result 从未输出）。
8. **缓存唯一性**：uixml/图片缓存每次 uuid/内容 hash 唯一路径，禁复用固定文件名（防旧缓存误判）。
9. **🚫 知识库/示例审计（2026-08-20 用户指导）**：知识库/算法/示例**本身可能是错误示范源**——生成会照抄示例，示例错则生成错。真实案例：`press(66)` 被写成"高德终点框输入的唯一有效方式"（基于标准版 AutoJS），但本设备"AutoJS 工具"运行时 press API 签名不同，press(66)/press(66,0)/KeyCode 全失败 → 探索花大量时间试 press；另有示例把硬编码像素 `click(504,1570)` 当"坐标点击示例"。**写规范/示例时**：禁"唯一/必须"过强结论（未跨运行时/环境验证前），标注环境/运行时适用性（如 press 仅标准版）；示例禁硬编码像素坐标。**维护/生成异常复盘时**：挨个校对知识库对应规范与示例的合理性（是否硬编码/过强/API 不适配），不只修算法流程。

### 能力边界（哪些受限/不可靠）

1. **无 root**：`shell()` 报 'su' not found，不可用
2. **自绘/Canvas 控件**：`element.click()` 不响应，需坐标点击；UI XML 可能看不到（Vision 增强补盲）
3. **currentPackage() 不可靠**：标准版实测返回 launcher，前台 app 判定勿依赖。**替代（2026-08-20 区分两类探针）**：页面探针→用**页面独有互斥因子**（见 B2，不用 currentPackage）；app 探针→用 **packageName() 全局包名方案**（见 B1，替代 currentPackage）。验证/fun 判前台也勿依赖 currentPackage，用页面特征。
4. **input() 对高德无效**：需焦点，高德 .click() 不聚焦，用 setText+回车
5. **首次截图需授权**：requestScreenCapture 弹录屏授权框，需一次性点"允许"
6. **启动竞态**：app 强停后首启慢，探针加 findOne 等待
7. **🚫 无障碍服务冻结**（高德探索实测）：AccessibilityService 可能长跑/内存/异常冻结——**特征：所有 `find()`/`text()`/`className()` 返回 null（连可见文本都找不到，桌面也 null 全局冻结），但 `dumpUiHierarchy()`/部分 API 仍可用**。排查顺序：① 确认是否全局（回桌面测试）→ ② `auto(true)` 强制重连 → ③ 打开无障碍设置页 → ④ 停用→重开服务（可能有"确定"确认框），工具 app 重启后通常恢复。**注意**：`dumpUiHierarchy()` 脚本异常（无 Result 输出）也是冻结征兆；识别为服务冻结后直接走恢复流程，不要当"页面异常/探针失败"反复排查。
8. **关闭 app 两步确认**：关闭 app 唯一可靠方式 = `app.openAppSetting(pkg)` → 点应用信息页"强行停止" → 弹系统确认框"是否强行停止该应用?" → **必须再点一次"强行停止"才真正停止**（只点第一次停在 settings，不等于失败，可能确认框待点）→ back 回桌面。成功判据=回桌面。`app.forceStop`/`app.killAll`/`Runtime.exec(am force-stop)` 不可用（抛异常/无 root）。
   - **🚫 经验优先，强停兜底（2026-08-20）**：需要退出/清理导航态时，**先按经验退出**（如"退出导航两步连贯"：点退出→findOne 阻塞等确认框→立即点击）——**经验命中则不强制停止**；经验不生效/无经验 → 才用两步强停兜底（openAppSetting→强行停止→确认框）。强制停止是**兜底不是首选**，禁一上来就强停。
9. **🚫 危险操作黑名单（探索/执行禁用，2026-08-19 recents 失联实测）**：下列操作会**干扰设备自动化服务 / 导致不可控**，探索/执行中**禁止生成/执行**：
   - `recents()` / 打开系统最近任务 → 切离工具 App 前台 → 自动化服务中断，ws 心跳/脚本执行全失联，需人工恢复设备（高德探索实测：recents 后 test0 失联）
   - force-stop **工具 App 自身**（com.example.autojs）→ 直接杀自动化服务
   - 打开系统任务 / 桌面管理界面
   - 系统设置页漫游乱操作（不可控，卡系统界面）
   **替代**：需退出/关闭类操作 → 用**两步连贯脚本**（findOne 阻塞等确认框 → 立即点击），不用 recents 强切；仅 `openAppSetting(目标App)` 用于强停目标 App。

### 一场景多候选（一个目标多条实现路径，可重试）

> 一个操作场景往往有多条实现路径（候选），**有优先级**；生成算法为同一目标产候选序列，可重试——一种方式失败/不可靠 → 重试下一个候选，不立即判"不可达/环境限制"。

**点击类候选序列（生成 action 时点一个目标，按此优先级，禁止硬编码坐标）**：
1. **控件定位 + 点中心点**：`var el=id("x")/text("x")/className("x").findOne(t); if(el) click(el.bounds().centerX(), el.bounds().centerY());` —— **首选**
2. **`element.click()`**：原生控件可尝试（无障碍点击），自绘/Canvas 不响应则换坐标点击
3. **找可点击祖先**：`while(p&&!p.clickable()) p=p.parent(); click(p.bounds().centerX(),p.bounds().centerY());`
4. **结构定位兜底**：RecyclerView 列表项/相对位置（bounds 相对某区域）
5. **真硬编码坐标**：仅当目标无任何控件特征时最后兜底，**必须注释说明坐标来源**

---

## 三、场景 recipe（algo_gen_autojs：Step2 选策略 + P3 套骨架用）

> 按 fun_type / 探针类型分场景。每个场景 = 怎么生成 + 前置/结果验证 + 参考 + 核心示例 + 注意/降级。**完整示例库见 `references/examples/examples.md`**，此处内嵌核心示例。
> **⚠️ 结构铁律：fun(action) 脚本必须带「前置验证(可选) + 结果验证」四段式结构（algo_gen_autojs 骨架定义）；probe 探针是纯状态返回，不套此结构**。

### A. Action 场景（生成操作脚本，按 fun_type，四段式：前置验证→核心操作→结果验证→返回）

#### A1. operation（写操作·普通操作/输入）
- **怎么生成**：明确目标 → 选操作类型（点击/输入）→ **稳定控件定位**（id/class/text，禁硬编码像素坐标）→ **findOne 自适应等元素** → 写码 → 组装 `$p.__result__`
- **前置验证**：操作入口存在（目标元素 findOne 到，已在操作中体现）；无额外前置条件则跳过
- **结果验证**：操作后状态变化（点击后到达目标页 / 输入后值正确 / 触发搜索后出现预期结果）；判据写 ③ 段
- **参考**：能力概览（点击/输入/查找）+ 二章规范（坐标点击/setText+回车/聚焦验证/多步可靠性）+ 一场景多候选
- **核心示例（坐标点击自绘控件）**：
```javascript
var t = text("天安门广场").findOne(3000);
if (t) {
  click(t.bounds().centerX(), t.bounds().centerY());  // 坐标点击中心（自适应）
  sleep(2000);
  $p.__result__ = { ok: true, summary: "点击天安门广场", data: {} };
} else {
  $p.__result__ = { ok: false, error: "未找到天安门广场" };
}
```
- **核心示例（输入触发搜索，setText+回车）**：
```javascript
var tb = text("输入终点").findOne(3000);
if (tb) {
  click(tb.bounds().centerX(), tb.bounds().centerY());  // 坐标点击聚焦
  sleep(1000);
  var ed = className("android.widget.EditText").findOne(3000);  // enabled 检查
  if (ed && ed.enabled()) {
    ed.setText("{{param}}");  // 业务值参数化
    sleep(500);
    // 点搜索按钮触发(替代press, press本设备不适配)
    var _sb=text("搜索").findOne(2000); if(_sb) click(_sb.bounds().centerX(), _sb.bounds().centerY());
    sleep(2000);
    $p.__result__ = { ok: true, summary: "输入", data: { value: ed.text() } };
  }
}
```
- **注意**：先验证聚焦再 setText（见二章规范3）；点搜索结果项用"找可点击父容器"（见一场景多候选候选3）
- **降级**：一场景多候选

#### A2. navigation（写操作·导航/跳转）
- **怎么生成**：明确跳转目标 → 选导航方式（点入口 / back / app.launch）→ 写码 → 组装返回
- **前置验证**：入口存在 / app 在运行（关闭 app 需 app 在运行，不在则无需关闭）；无前置条件则跳过
- **结果验证**：到达目标页 / 离开 app（关闭 app = app 稳定特征不存在）；判据写 ③ 段
- **参考**：能力概览（导航/按键）+ 一场景多候选 + 二章规范8（关闭 app）
- **核心示例（打开 app）**：
```javascript
app.launch("{{package}}");
sleep(3000);
$p.__result__ = { ok: true, summary: "打开app", data: { package: "{{package}}" } };
```
- **核心示例（关闭 app 强停，四段式含前后验证）**：
```javascript
(function () {
  var pkg = "{{package}}";
  // ① 前置验证: app 在运行(app 稳定特征存在); 不在则无需关闭
  var inApp = <app稳定特征定位器>.findOne(3000);
  if (!inApp) {
    $p.__result__ = { ok: true, summary: "app未运行，无需关闭", data: { package: pkg } };
    return;
  }
  // ② 核心操作: 两步强停
  app.openAppSetting(pkg);                        // 应用信息页
  sleep(2000);
  var stop = text("强行停止").findOne(5000);       // 第一次: 应用信息页"强行停止"
  if (stop) {
    click(stop.bounds().centerX(), stop.bounds().centerY());
    sleep(1000);
    var confirm = text("强行停止").findOne(3000);  // 第二次: 系统确认框(必须再点才真正停止)
    if (confirm) {
      click(confirm.bounds().centerX(), confirm.bounds().centerY());
      sleep(1500);
    }
  }
  back(); sleep(1500);                            // 退出设置回桌面
  // ③ 结果验证: 已离开 app(特征不存在)
  var stillIn = <app稳定特征定位器>.findOne(2000);
  if (stillIn) {
    $p.__result__ = { ok: false, error: "关闭失败，仍在app内", data: { package: pkg } };
  } else {
    $p.__result__ = { ok: true, summary: "关闭app", data: { package: pkg } };
  }
})();
```
- **注意**：back 可能退过头（注意页面层级）；二次确认需脚本内 findOne 连贯
- **⚠️ 导航退出两步确认（2026-08-19 实测）**：导航页退出 = 点"退出"按钮 → 弹确认框**"退出导航"** → 脚本内 findOne 连贯点确认框。实测成功经验：`text("退出导航")` 精确匹配确认框后点击（08-17 on_plan=true 退出成功）。**禁 `text("退出")` 前缀模糊匹配**（会命中其他元素致点击无效，08-19 曾因此连试 10+ 方式失败——成功经验要复用，失败别重走盲试路径）
- **降级**：back() / 坐标 / 其他入口（多方式候选）

#### A3. data（读操作·返回候选列表）
- **怎么生成**：明确读什么 → 执行动作触发数据 → `$p.__result__.data` 返回候选列表（id+content）
- **前置验证**：数据源可读（搜索框/入口存在）；无前置条件则跳过
- **结果验证**：data 非空且符合 return_schema（候选列表长度>0）；判据写 ③ 段
- **参考**：能力概览（查找/感知）+ data 返回模式（l2_return_schema 定义结构）+ `references/spec/interface-contract-and-data-extraction.md`（data 型 return_data 为 null 的完整排查路径）
- **核心示例（读候选列表）**：
```javascript
var ed = className("android.widget.EditText").findOne(3000);
if (ed) { ed.setText("{{keyword}}"); sleep(500); var _sb=text("搜索").findOne(2000); if(_sb) click(_sb.bounds().centerX(), _sb.bounds().centerY()); sleep(2000); }
var list = [];
textMatches(".+").find().each(function(x){
  if (x.visibleToUser() && x.clickable()) list.push({id: x.text(), content: x.text()});
});
$p.__result__ = { ok: true, summary: "读候选列表", data: { candidates: list } };
```
- **注意**：data 型 action **必须让 `$p.__result__` 被导出**（显式 `console.log("Result:"+JSON.stringify($p.__result__))` 或靠 cap_fun_execute 自动补导出）；能力层接口返回字段须与消费方读取字段一致（get-funs 同时返回标准字段+短字段）
- **降级**：重试 / 换读取方式

#### A4. decision（LLM 决策，不生成设备脚本）
- **本质**：非设备操作，l2_action 存 LLM 决策逻辑；cap_fun_execute 拒绝执行
- **怎么生成**：定义决策逻辑（输入候选+意图 → 输出选中 target），**不生成 Autojs**

### B. Probe 场景（生成探针，按探针类型）

#### B1. app 探针（判断是否在 app 内）
- **怎么生成**：选 **app 级全局稳定特征**（所有已知页共有，优先 resource-id）→ 写 IIFE
- **参考**：能力概览（查找）+ `references/probe/resource-id-probe.md`（resource-id 探针）
- **注意**：
  - 🚫 **优先取全局性特征，而非枚举各页 OR 组合（2026-08-19 用户拍板 + 高德实测）**：app 探针曾用 root_view/map_container，但**导航页两者均不存在** → app 探针 false（probe-line app_hit=false）。枚举各页 OR 组合易漏页、随新增页漂移，应取"所有已知页共有"的全局特征。
  - **✅ 首选方案：`packageName()` 选择器（2026-08-19 实测验证）**：`packageName("{pkg}").findOne(2000) != null` 直接按包名属性匹配整个 UI 树节点——任何页面(首页/搜索/路线/导航/城市详情)根节点都是该包名, 天然全局、不随新增页漂移、不受 currentPackage 限制。高德实测: 首页 YES(true) / home()后桌面 NO(false) 三态通过。**比枚举各页 OR 组合/找单一全局 id 都稳**（高德无单一全局 id: root_view/map_container 在导航页不存在; `idMatches(/com\.autonavi\.minimap/)` 正则兼容差实测返回 false）。
  - **备选**：resource-id 前缀 `{pkg}:id/` 编译唯一；实在无全局特征才考虑组合，且**每新增页须复核 app 探针覆盖**（新增页发现 app 探针 false → 重建因子）。
  - 禁 currentPackage 单因子（标准版不可靠，见二章边界3）
- **核心示例（IIFE，全局包名判据）**：
```javascript
(function(){
  // 全局判据: 包名选择器(所有页共有, 不依赖具体页面元素)
  return packageName("com.autonavi.minimap").findOne(2000) != null;
})()
```
- **降级**：多因子 AND / 重建因子

#### B2. page 探针（判断在哪个页）
- **怎么生成**：选互斥因子（本页 YES 其他页 NO）→ 写 IIFE
- **参考**：能力概览（查找）+ 二章规范5（禁可变文本）+ `references/spec/guidelines.md`「探针生成/修改规范（含强制约束 R1-R6）」+ `references/probe/`（探针设计）
- **⚠️ 强制约束（2026-08-28 治理，防 / 复发）**：①探针**只用结构特征，零坐标零 bounds** ②因子必须**该页独有**（公共文本禁作因子）③**排除 ViewPager 缓存残留**（text() 命中缓存→需 selected/反向排除）④content-desc 不作因子 ⑤**生成后立即当前页 probe-line 快检 hits==1**（multi→重选因子）⑥禁 set-probe 覆盖
- **注意**：互斥性（本页YES其他页NO）；禁可变文本/动态内容（TOP4 等数字会变）；底部Tab/动态列表黑名单；**因子优先级** P0 选中态 resource-id → P1 页面独有 id → P2 独有文本 → P3 多共享文本 AND；主排他因子须内容区（非Tab区）
- **核心示例（IIFE）**：
```javascript
(function(){
  var el = id("route_edit_end_text").findOne(3000);
  return el != null && el.text() == "{{expected}}";
})()
```
- **降级**：因子重建 / 多因子 AND

#### B3. popup 探针（弹窗检测）
- **怎么生成**：检测弹窗出现/关闭 → 写 IIFE
- **参考**：能力概览 + `references/operation/popup-timing-pattern.md`（弹窗时机）
- **注意**：弹窗时机（延迟出现）
- **降级**：多因子 / 定时重试

---

## 四、references 深读索引（可选，罕见/专项才查）

> 本 skill 主体已自足，读 SKILL.md 可覆盖绝大多数生成。以下仅在**罕见能力细节/专项**时深读。

| 文件/目录 | 作用 | 何时查 |
|-----------|------|--------|
| `references/capability.md` | 能力 API 全量细节（8类 API 详细参数/用法）| 罕见 API 需细节时 |
| `references/spec/script-generation-constraints.md` | 脚本生成约束（操作能力范围/定位优先级/脚本模板）| 生成约束细节 |
| `references/spec/operation-alternatives.md` | 操作备选方式（一场景多候选）详细 | 备选候选不够时 |
| `references/spec/interface-contract-and-data-extraction.md` | 接口契约与 data 提取链路 | data 型 return_data 异常时 |
| `references/spec/script-framework.md` | **统一执行接口协议**（$p 总是初始化 / 统一返回契约 {ok,executed,status,data,error} / 超时查 device_log 设 executed / 探针统一封装）| 执行层协议、结果判定异常/超时误判时 |
| `references/operation/` | 操作专项（input-operations/kill-app/tab-navigation/perceive-click/...）| 特定操作难点 |
| `references/probe/` | 探针设计/生成（resource-id/probe-design-*/...）| 探针专项 |
| `references/examples/examples.md` | 完整示例库 | 需更多完整示例 |
| `references/boundary/` | 能力边界详情（currentpackage-unreliable/visibleToUser/...）| 边界专项 |
| `references/vision/` | Vision 增强验证 | 关键判断点需视觉补盲 |
| `references/bottom-tab/` | 底部Tab专项 | 底部Tab相关 |
| `references/flows/` `references/fun-design/` `references/testing/` | 领域流程/fun类型/测试方法 | 对应专项 |

> **🚫 Vision 增强必须强制接入（2026-08-17 实测教训）**：VISION_ENHANCE 即使默认开启，若执行流程关键判断点（页面识别/fun生效/自绘控件/异常排查）没有强制调用 algo_vision_verify，AI 不会自动用 Vision——增强形同虚设。增强逻辑要在执行流程判断点强制接入（不是"AI 可选调用"）。详见 `references/vision/vision-enhancement.md`。

> 全量分类索引见 `references/INDEX.md`。
