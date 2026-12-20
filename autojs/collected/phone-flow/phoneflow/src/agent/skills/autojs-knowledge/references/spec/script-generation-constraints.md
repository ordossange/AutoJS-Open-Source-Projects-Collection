# AutoJS 脚本生成约束

> **触发条件**：任何需要写 AutoJS 脚本的场景（探索、执行、弹窗关闭、导航、意图生成fun等）
> **核心原则**：能不生成就不生成，生成了必须注册为 meta_fun
> **系统操作清单**维护在本文件的「一、操作复用优先级」P1（back/home/launchApp/closeApp 等通用系统操作）。

---

# AutoJS脚本生成约束算法

> **触发条件**：任何需要写 AutoJS 脚本的场景（探索、执行、弹窗关闭、导航等）
> **前置依赖**：必须先加载 `autojs-best-practices` skill
> **核心原则**：能不生成就不生成，生成了必须注册

## 一、操作复用优先级（硬约束）

遇到一个操作需求时，按以下优先级查找可复用的脚本/操作，**禁止跳级**：

| 等级 | 来源 | 查询方式 | 说明 |
|------|------|---------|------|
| **P0** | 已有 meta_fun | `cmd_meta.py get-funs {page_id}` | 当前页已有fun，直接复用 |
| **P1** | 通用系统操作 | back() / home() / launchApp() / closeApp() / swipe() / longClick() / scroll() | 系统级操作，包在脚本名前缀 |

> **系统操作清单（P1 权威源，本文件维护）**：
> - 返回：`back()`
> - 回主页：`home()`
> - 启动：`launchApp(pkg)` / `app.launch(pkg)`
> - **关闭 App（⚠️ AutoJS 标准版 2026-08-10 实测）：`app.forceStop()` / `app.killAll()` / `closeApp()` 全部不可用（抛异常），`Runtime`/`java.lang.Runtime` 也未定义。唯一可靠方式 = `app.openAppSetting(pkg)` + 点"强行停止"两次 + `home()`：**
>   ```javascript
>   app.openAppSetting("com.autonavi.minimap"); sleep(1000);
>   text("强行停止").findOne(2000).click(); sleep(800);
>   text("强行停止").findOne(2000).click(); home();
>   ```
>   （参考已注册关闭fun：高德地图 fun46 / 哔哩哔哩 fun117）
> - 滑动：`swipe(x1,y1,x2,y2,dura)`（如下拉刷新 `swipe(0, h*0.3, 0, h*0.7, 500)`）
> - 长按：`longClick(x,y)` 或元素 `.longClick()`
> - 滚动：`scrollDown()` / `scrollUp()` / 元素 `.scrollForward()`
> - 意图生成 fun（algo_fun_edit）遇到系统操作意图时，直接生成对应系统操作 fun
| **P2** | 已有脚本文件 | `data/scripts/{app}/*.js` | 如 yanghao_v2.js 内置导航方法 |
| **P3** | 已有导航fun | 其他页的 navigation 跳到本页的fun | 路径规划 |
| **P4** | **生成新脚本** | — | 以上都不满足时，按§三定位方式生成 |

**规则**：
- P0-P3 找到 → 直接调，不往下走
- P0-P3 都没找到 → 走 P4 生成新脚本
- **禁止**知道有现有fun/脚本却自己重写

## 二、操作能力范围（fun 允许的原子操作类型）

> **维度澄清（2026-08-14 用户纠正）**：\"规范化设备操作基础能力\"的正确维度是 **fun 的 l2_action 里 autojs 能写哪些操作类型 + 每类模板**，**不是**新增 cmd_action 原子命令层（click/input 命令抽象）。fun action 就是一段 AutoJS 脚本，规范化 = 明确\"这段脚本允许包含哪些动作\"，脚本生成由 LLM 完成。

fun 的 l2_action 允许的原子操作类型清单（按出现频率）：

| 操作类型 | AutoJS 动作 | 代表场景 | 规范化状态 |
|---------|------------|---------|:---:|
| 点击 click | `.click()` / `clickable=false` 时 bounds 穿透 | 按钮/Tab/导航 | ✅ 已有模板（§四） |
| **输入 setText** | `.setText(\"{{param}}\")` | 输终点/搜关键词（fun72/73 首次出现） | ⚠️ 新增，见下 |
| 长按 longClick | `.longClick()` | 删除/复制 | ✅ 系统清单（§一 P1） |
| 滑动 swipe | `swipe(x1,y1,x2,y2,dura)` | 下拉刷新/翻页 | ✅ 系统清单（§一 P1） |
| 滚动 scroll | `.scrollForward()` / `scrollDown()` | 列表滚动 | ✅ 系统清单（§一 P1） |
| 返回/主页/启动/关闭 | back/home/launchApp/forceStop | 导航 | ✅ 系统清单（§一 P1） |

### 输入类操作（setText / input）——2026-08-14 高德实测

**两条输入路线本质不同，各缺一半，勿混用：**

| API | 机制 | 触发页面监听？ | 高德 route 页实测 |
|-----|------|:---:|------|
| `setText(\"xx\")` | 无障碍**直接写控件文本值**，绕过输入法 | ❌ 只改 `TextView.text`，不触发 `TextWatcher`/IME 回调 | ✅ 文字能填上，但页面不弹目标选择/导航确认 |
| `input(\"xx\")` | **模拟真实键盘按键**（经 IME），走焦点+输入事件 | ✅ 会触发搜索联想/下一步 | ❌ 无效——前提是 EditText 已获得焦点，而高德 `.click()` 根本不聚焦 |

**关键教训：`setText` 填字 ≠ 输入完成。** 文字变了但页面不响应 = 只完成了\"填字\"，缺\"触发响应\"。输入类 fun 应规范为**三段式**：

1. **聚焦** — 让 EditText 获得焦点（click 不生效时试 `el.focus()` / `requestFocus()` / 点相邻可聚焦控件）
2. **填字** — `setText(\"{{param}}\")`（当前环境唯一可行）
3. **触发响应** — 填完模拟\"确认输入\"：`点搜索/确认按钮`（回车/搜索键）、`KeyCode.KEYCODE_ENTER`、IME action（`imeOptions` 的 `actionSearch`）、点键盘\"搜索/完成\"按钮

**输入类 fun 的配套硬约束：**
- 必须有 **l2_params** 定义参数（name/desc/example/required），执行层 `_resolve_params` 替换 `{{xxx}}` 占位符
- setText 前判断元素 `enabled()`；找可输入框用 `className(\"android.widget.EditText\")` + enabled 过滤（fun73 做法）
- 定位优先 id（如 `com.autonavi.minimap:id/route_edit_end_text`），无 id 才 className 兜底
- **验证探针必须验证\"页面进入下一状态\"（弹目标选择/出结果），不能只验证\"文本框有字\"**——否则 fun 报 verified 但业务闭环没走通（fun72/73 现状）
- 探针示例：`ed.text() != \"输入终点\"`（占位符变化）只证明填字，若页面依赖触发响应还要加响应断言

> 详细复盘见 `references/input-operation-settext-pitfall.md`（高德 route 页点击无效 issue）。

## 三、定位方式优先级（硬约束）

生成新 AutoJS 脚本时，元素定位按以下优先级选择，**禁止跳级**：

| 优先级 | 方式 | AutoJS 示例 | 通用性 | 说明 |
|--------|------|-------------|--------|------|
| **P0** | `text()` / `textContains()` / `textStartsWith()` | `text("立即签到").findOne(2000)` | ✅ 最高 | 文本匹配，跨分辨率不依赖id |
| **P1** | `id("resource-id")` | `id("com.autonavi.minimap:id/btn_sign").findOne(2000)` | ✅ 高 | 资源ID，打包固定 |
| **P2** | `className()` + `text()` 组合 | `className("TextView").text("推荐").findOne(2000)` | ✅ 中 | 限定类型后文本定位 |
| **P3** | `className()` + `bounds()` 相对位置 | 按屏幕高度比例计算相对位置 | ⚠️ 低 | 相对比例，非绝对坐标；**仅操作定位兜底，禁用于探针**（见下方边界标注） |
| **❌ 禁止** | **`click(x,y)` 绝对坐标** | `click(360, 1046)` | ❌ 无 | 换分辨率/stylus失效 |

> **⚠️ P3 bounds 边界标注（2026-08-28 治理）**：`bounds()` 相对比例**仅允许作为操作定位的最低兜底**（元素无 id/class/text 时）；**禁止用于探针因子**——探针必须纯结构化（R1 见 guidelines 探针强制约束），落库（meta_fun l2_action / meta_page l2_probe）一律**禁坐标/bounds 依赖**。坐标仅作受控验证（不落库）。

### 选择判断规则

```
1. 目标元素有唯一文本 → P0 (text匹配)
   文本在所有页面不重复 → text() 精确匹配
   文本在页面中唯一但其他页也有 → 组合 text() + id() 或 textStartsWith()
   
2. 目标元素无文本但有 resource-id → P1 (id匹配)
   注意：id("android:id/content") 是所有Activity共有的，不能用
   用 App 独有的 id 前缀：com.autonavi.minimap:id/xxx

3. 目标元素无文本无id → P2 (className + 索引或text)
   例：className("LinearLayout").find()[1] 
   索引必须在当前页稳定

4. 以上都不行 → P3 (bounds相对比例)
   例：click(device.width * 0.5, device.height * 0.65)
   bounds.top / device.height 计算比例

5. 绝对坐标 click(x, y) → ❌ 禁止
```

### 对比验证

| 方式 | 720×1600 | 1080×2400 | 结果 |
|------|----------|-----------|------|
| `text("立即签到")` | ✅ | ✅ | 通用 |
| `id("com.xx:id/btn")` | ✅ | ✅ | 通用 |
| `click(360, 1046)` | ✅ | ❌ (360,1569) | 失败 |

## 四、脚本生成规范

### 3.1 基本结构

```javascript
// 1. 定位元素（按§三选择方式）
var el = SELECTOR.findOne(3000);  // SELECTOR 由定位方式决定

// 2. 点击/操作
if (el) {
    if (el.clickable()) {
        el.click();
    } else {
        // clickable=false → 坐标穿透
        var b = el.bounds();
        click(b.centerX(), b.centerY());
    }
}

// 3. 等结果
sleep(WAIT_MS);

// 4. 验证+返回
var ok = VERIFY_EXPRESSION;
console.log("Result:" + JSON.stringify({ok: ok}));
```

### 3.2 各场景模板

**导航（点Tab）**：
```javascript
var tab = textStartsWith("TAB_NAME").findOne(3000);
if(tab) { click(tab.bounds().centerX(), tab.bounds().centerY()); }
sleep(3000);
var ok = PAGE_PROBE;
console.log("Result:" + JSON.stringify({ok: ok}));
```

**点击操作**：
```javascript
var btn = text("BTN_TEXT").findOne(3000);
if(btn) { click(btn.bounds().centerX(), btn.bounds().centerY()); }
sleep(2000);
var ok = textContains("EXPECTED").exists();
console.log("Result:" + JSON.stringify({ok: ok}));
```

**输入操作（填字类，setText/input）**：
```javascript
// 1. 定位可输入框（优先 id；无 id 用 className("android.widget.EditText") + enabled() 过滤）
var ed = id("com.xxx:id/edit_end_text").findOne(3000);
if(!ed){ var eds=className("android.widget.EditText").find(); for(var i=0;i<eds.length;i++){ if(eds[i].enabled()){ ed=eds[i]; break; } } }
// 2. 填字
if(ed){ ed.setText("{{param}}"); }
// 3. 触发响应（setText 只填字不触发页面监听，需额外触发）
var _sb = text("搜索").findOne(2000); if (_sb) click(_sb.bounds().centerX(), _sb.bounds().centerY());  // 点搜索/确认按钮触发(替代press)
sleep(WAIT_MS);
var ok = VERIFY_EXPRESSION;
console.log("Result:" + JSON.stringify({ok: ok}));
```

**弹窗关闭**（需先查弹窗规则）：
```javascript
// 先查 meta_app.l2_app_popups 获取关闭方式
// method=fun → 调对应 close_fun_id
// method=click → 执行 target 选择器
// method=back → back()
```

### 3.3 通用性检查清单

生成新脚本后，逐项检查：

- [ ] 没有硬编码 `click(x, y)` 绝对坐标
- [ ] 定位方式选了当前条件下最高优先级
- [ ] `clickable=false` 的元素用了 `bounds().centerX/Y()` 穿透
- [ ] 末尾有 `console.log("Result:" + JSON.stringify({...}))`
- [ ] 没有全局 `return`

### 3.4 输入类操作（setText 输入，2026-08-14 高德探索新增）

> **触发**：fun 需要向输入框填文字（输终点/搜索关键词/登录账号）。
> **操作能力范围（2026-08-14 用户对焦）**：规范 fun 的 autojs 编写范围 = 定义「操作能力类型清单」（click/input/setText/swipe/back/home/launch…）+ 每类统一模板；执行层（algo_explore_fun）在范围内写码，不自由发明写法。**setText 输入与点击平级，是新增操作能力**——规范化维度是"fun 编写 autojs 的范围"，不是设备命令抽象。

**模板**（定位输入框：优先 id，无 id 用 className + enabled 过滤）：
```javascript
var ed = id("com.xxx:id/input").findOne(3000);      // P1: 资源ID
// 或：var eds=className("android.widget.EditText").find(); var ed=null;
//     for(var i=0;i<eds.length;i++){ if(eds[i].enabled()){ed=eds[i];break;} }
if(ed){ ed.setText("{{param}}"); }
sleep(WAIT_MS);
var ok = <验证表达式>;
console.log("Result:"+JSON.stringify({ok:ok}));
```

**⚠️ setText vs input() 语义（2026-08-14 实测）**：
- `setText()`：无障碍**直接写控件文本值，绕过输入法** → 只改文字，**不触发 TextWatcher/IME 回调** → 页面可能不弹搜索联想/目标选择（"文字变了但页面没响应"）
- `input()`：**模拟真实键盘按键**（经 IME）→ 触发页面监听，但**前提是 EditText 已获得焦点**（高德 route 页 click 不聚焦 → input 无效）
- 二者不是"哪个更好"，是**各缺一半**：setText 能填字但唤不醒页面，input 能唤醒但需要焦点
- 输入类 fun 完整动作 = **聚焦 → 填字 → 触发响应**（点搜索/确认按钮/IME action/点搜索键），只做"填字"会留下半成品

**🚫 陷阱：勿对同一输入框盲目重试**（实测 setText 7 次 submit 穷举试错 ~4.5 分钟）：
- setText 后页面不响应 ≠ 脚本问题，是**触发机制问题**（聚焦/IME）
- 重试 ≤2 次定位/触发方式后仍无响应 → 记 issue（环境限制/点击受限）→ 跳过，不无限试错

## 四、注册要求（硬约束）

生成新脚本后，**必须注册为 meta_fun** 才能结束：

```
1. 调用: cmd_meta.py add-fun {page_id} '{"name":"{fun_name}","fun_type":"{type}","l2_action":"{script}","l2_probe":"{probe}","l2_priority":"P1"}'
2. 验证: cmd_meta.py get-funs {page_id} → 确认出现
3. 触发: regenerate_nav_map()（add-fun 自动触发）
```

未注册的脚本 = 下次探索/执行时不可复用 = 重复生成相同脚本。**禁止。**

## 六、操作验证与重试（通用机制）

任何操作（导航/点击/提交）执行后，**调用方**必须按以下流程验证：

```
执行action → 等待初始时间T1
  → 探针验证（probe-point / l2_probe）
  → ✅ 通过 → 继续后续
  → ❌ 不通过 → 等待T2秒
    → 再验证 → ✅ 通过 → 继续
    → ❌ 不通过 → 再等T2→再验证（最多重试N次）
      → 全部失败 → 上报失败
```

### 参数

| 参数 | 默认值 | 说明 |
|------|--------|------|
| **T1**（初始等待） | 导航类 8s / 点击类 5s / 提交类 3s | 操作后第一次验证前的等待时间 |
| **T2**（重试间隔） | 3s | 每次重试间等待时间 |
| **N**（最大重试） | 3次 | 最多验证次数（含首次） |

### 时序示例

```
执行导航action → 等待T1=8s
  → probe验证 ❌ 没到目标页 → 等待T2=3s
    → probe验证 ❌ 还没到 → 等待T2=3s
      → probe验证 ✅ 到了 → 继续

总耗时: 8 + 3 + 3 = 14s（含首次共3次验证，第3次通过）
```

### 与探针的关系

验证用的是 `l2_probe`（对于fun）或 `page probe`（对于页面），不是action自己报的`{ok:true}`。

```
action报 {ok:true}  ← 只代表脚本提交成功，不代表操作生效
probe报 {result:YES} ← 这才是操作生效的证据
```

### 判断树

```
action执行完成
  → 等T1
  → probe验证
  ├─ PASS → ✅ 继续
  └─ FAIL → retry=1
       → 等T2 → probe验证
       ├─ PASS → ✅ 继续
       └─ FAIL → retry=2
            → 等T2 → probe验证
            ├─ PASS → ✅ 继续
            └─ FAIL → retry=3
                 → 等T2 → probe验证
                 ├─ PASS → ✅ 继续
                 └─ FAIL → ⚠️ 上报失败（弹窗/卡死/未到达等）
```

### 应用场景

| 场景 | T1 | 说明 |
|------|----|------|
| 导航到底部Tab页 | 8s | Tab切换+页面渲染 |
| 导航到顶部Tab子页 | 5s | 顶部Tab切换较快 |
| 点击操作按钮 | 5s | 按钮响应+UI变化 |
| 提交长脚本 | 3s | 脚本结果等待 |

## 七、与现有算法协作

```
遇到操作需求
  │
  ├─ algo_page_recognition → 识别当前页
  │
  ├─ 查复用（§一 P0-P3）→ 有 → 直接调，结束
  │
  └─ 无 → algo_autojs_script_generation（§三-§五）
       │
       ├─ 选定位方式（§三）
       ├─ 生成脚本（§四）
       └─ 注册为fun（§五）
            │
            └─ algo_verify_probe → 验证探针
