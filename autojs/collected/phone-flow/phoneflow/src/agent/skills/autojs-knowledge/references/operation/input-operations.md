# 输入类操作（setText / input）— 2026-08-14 高德实测

> 触发条件：生成/执行输入类 fun（输文本/搜索/填表单）前先读本节。

## setText vs input 的本质区别

| API | 机制 | 触发页面监听？ | 前提 |
|-----|------|:---:|------|
| `setText("深圳北站")` | 无障碍服务**直接写控件文本值**，绕过输入法 | ❌ 不触发 TextWatcher / onTextChanged / IME 回调 | 无 |
| `input("深圳北站")` | **模拟真实键盘按键**（经 IME） | ✅ 触发搜索联想/下一步 | **EditText 必须先获得焦点** |

**高德 route 页实测（fun72 设置路线终点 + 2026-08-17 单变量实验）**：
- `setText` 能填字，单独不触发响应
- **✅ setText + 点搜索/确认按钮 = 触发搜索联想生效**（2026-08-17 方案A单变量验证：坐标点击聚焦→setText→点搜索/确认按钮→搜索联想弹出）
- **❌ input = 无效**（方案B单变量验证：input 不填字、无联想）——input 对高德终点框无效，不用 input
- **聚焦方式**：`ed.click()` 不聚焦（focused=false），**坐标点击 `click(bounds中心)` 才聚焦**（focused=true）
- 结论：**高德终点框正确输入 = 坐标点击聚焦 → setText → 点搜索/确认按钮回车**；input 不需要

## ⚠️ 聚焦成功的判定方法（2026-08-16 单步调试实测）

**`ed.click()` 执行成功（返回 ok:true）≠ 控件获得焦点**。高德终点框实测：submit 返回 `clicked:true`，但感知页面 XML 该控件 `focused="false"`、输入法未弹出、页面无变化——**点击被控件接收但没触发聚焦**（自绘/地图层控件常见）。

**判定聚焦是否成功**：submit 点击后感知 `probe-plane`，grep XML 里目标控件的 `focused=` 属性（不是看返回 ok、不是看页面有无变化）：
```
focused="true"  → 聚焦成功，可继续 input()
focused="false" → 聚焦失败 → 尝试 ed.focus()/requestFocus/坐标点击/点相邻可聚焦控件；仍失败 → 环境限制记 issue
```
输入类 fun 的验证列同理：探针应验证"聚焦+填字+响应"真实发生（如页面出现搜索候选/目标列表），**不能把"文字填上了"宣告为业务闭环达成**。

## 输入类 fun 的规范形态（三段式）

输入类操作 fun 应规范为**聚焦 → 填字 → 触发响应**三段，不是只有"填字"：

1. **聚焦**：让 EditText 获得焦点（click 无效时尝试 `ed.focus()` / requestFocus / 点相邻可聚焦控件）
2. **填字**：`setText`（当前唯一可行）
3. **触发响应**：填完后模拟"确认输入"（点搜索/确认按钮/搜索键、IME action、点键盘搜索按钮）——**✅ 第 3 步触发**：setText 后**点搜索/确认按钮**（替代原 press 回车，本设备 press 不适配），高德实测 点搜索/确认按钮 无效；若聚焦不可达 → 按环境限制记 issue，**不能把"文字填上了"宣告为业务闭环达成**

## 高德终点框输入突破（2026-08-17 实测，填补"触发响应"缺口）

> **背景**：探索/执行模式导航"到北京天安门"时，`setText("北京天安门")` 能填字但不触发搜索联想；`input()` 单独用无效；`press(66)` 单独用无效（本设备运行时 press 不适配）。逐项排查（ed.click() 点击不聚焦、坐标 click 才聚焦、shell() 因无 su 不可用）后，**组合方案打通**。

### 关键结构认知：占位节点 vs 可输入节点（重叠）

高德终点选择页同一位置 `[148,120][466,179]` 有**两个重叠的 EditText**：

```
depth 21: ViewGroup  clickable=true  enabled=true      ← 可点击父容器
depth 22: ViewGroup  clickable=true  enabled=true
depth 23: EditText   clickable=true  enabled=false editable=true  ← text("输入终点")命中这个（占位，禁用）
depth 23: EditText   clickable=true  enabled=true  focused=true  ← 真正可输入的（无 text 属性）
```

**陷阱**：`text("输入终点").findOne()` 命中的是 **enabled=false 的占位节点**，对它 input/setText 全部无效（禁用）。可输入节点无 text 属性，只能靠 `className("android.widget.EditText")` + `enabled()` + `isFocused()` 筛选，或 bounds 位置（top>100 区分终点框 vs 起点框"我的位置" top=61）。

### 打通方案（完整组合，缺一不可）

```
text("输入终点").findOne()          → 找占位节点
  → node.parent().click()           → 向上找可点击父节点(ViewGroup)点击【关键：让输入态激活】
  → className("EditText").find() 筛 enabled() && bounds().top>100 → 可输入终点框
  → setText("北京天安门")            → 填字
  → sleep(500)
  → ed.input("北京天安门")           → input 触发输入事件
  → sleep(1000)
  → 点搜索/确认按钮                       → 回车【关键：触发搜索/联想】
```

**效果**：终点框显示"北京天安门"，**弹出天安门搜索联想列表**（天安门广场/天安门(南门)/天安门-城楼…），可点击第一个结果选中终点。比单用 setText/input/press 任一个都有效。

### probe-plane 缓存陷阱（调试时必查）

连续 `probe-plane test0` 可能**返回同一 localPath（旧 XML 缓存）**——脚本明明执行成功，感知却显示页面"没变化"，极易误判"输入无效"。**排查法**：记录感知前后 `data/probe/*.xml` 的 getmtime，出现新文件 = 页面真变了；localPath 不变 = 缓存。强制重新感知后，真实页面往往已变化（本次：缓存显示"输入终点"占位，新 XML 显示终点框已是"北京天安门"+搜索联想）。

### 定位控件优先顺序（本次纠偏）

1. 优先 `id()`（稳定）；id 缺失时用 `text()` 但**注意占位节点可能是 enabled=false**
2. `text()` 命中后**检查 enabled/clickable**，占位/禁用则向上找可交互父节点
3. 避免用 bounds 硬编码判断（脆弱），但可用 `bounds().top` 区分同 class 多个控件的相对位置（起点框 vs 终点框）

## 参数化输入 fun（fun72/73 范式，已验证）

```json
// l2_params
[{"name": "destination", "desc": "终点名称", "example": "深圳北站", "required": true}]
```
```javascript
// l2_action（用 {{param}} 占位符）
var ed = id("com.autonavi.minimap:id/route_edit_end_text").findOne(3000);
if (ed) { ed.setText("{{destination}}"); }
sleep(1000);
```
- 定位优先 `id()`；无 id 用 `className("android.widget.EditText")` + `enabled()` 过滤找可输入框（fun73 做法）
- l2_probe 验证"输入真正生效"（元素文本 ≠ 默认占位符，如 `ed.text() != "输入终点"`），非仅元素存在
- 执行：`cap_fun_execute.py {device} {fun_id} {owner} '{"destination":"深圳北站"}'` → `_resolve_params` 替换占位符（缺必填参数报错）

## 规范化维度（用户拍板，2026-08-14）

- 输入操作规范化的正确维度 = **fun 编写 autojs 的操作能力范围**（本 skill 的 script-generation-constraints.md 维护），**不是** cmd_action 设备命令抽象（cmd_action 不新增 click/input 命令）
- 探索时禁止"setText 填字后页面无响应"就反复穷举试错（实测 7 次 submit 同一个 route_edit_end_text）；≤3 次排查仍失败 → 记 issue + 复盘文档，不无限重试

## ⭐ 坐标点击聚焦（2026-08-17 高德 debug 实测，修正上方"click 不聚焦"结论）

> 上方旧结论"`.click()` 在该页控件上不聚焦"**不完整**——那是 `ed.click()`（控件级无障碍点击）不聚焦；**坐标点击 `click(cx,cy)` 有效**！

### 实测链路（高德路线规划终点框）

```
ed.click()                          → focused=false（不聚焦，页面无响应）
click(bounds中心x, bounds中心y)      → focused=true（聚焦成功！页面弹出终点选择列表）
```

**⚠️ 单变量实验最终结论（2026-08-17 方案A/B）**：聚焦成功后，`input()` **仍无效**（方案B: input+点搜索/确认按钮 → 终点框仍占位、无搜索联想）。**有效组合 = setText + 点搜索/确认按钮**（方案A 生效，弹出搜索联想）。旧中间结论"input 实际是缺聚焦"已被否定——**input 对高德终点框无效，不需要用，用 setText+点搜索/确认按钮 即可**。

- **定位后取 bounds 中心坐标点击**（模拟真实触摸）比 `ed.click()`（无障碍点击）更容易让自绘/地图层控件聚焦
- 聚焦成功的判据：`probe-plane` 后查 XML `focused="true"` 节点 + 页面是否弹出候选列表

### 终点选择页的 EditText 无 id（关键坑）

- **路线规划页**终点框 id = `com.autonavi.minimap:id/route_edit_end_text`
- **点击后进入的终点选择页**，终点框 EditText **没有 id**（focused=true 但 id 空）→ `id("route_edit_end_text").findOne()` 会返回 null 报"未找到"
- 定位法：`className("android.widget.EditText").find()` 遍历，按 **bounds 位置匹配**（如 top≈120/left≈148）选中终点框；该页顶部还有"我的位置"起点框（top≈61）别选错
- 调试工作流：`submit` 临时脚本 → `probe-plane` 验证 focused + 页面变化 → 再下一步；**每步先感知再操作**，不要连写多步

### AutoJS shell() 输入不可用（2026-08-17 实测）

- **`shell("input text ...")` / adb shell 输入在无 root 设备不可用**：AutoJS 的 `shell()` 内部调 `su`，报 `Shell$NotFoundException: Error opening shell: 'su'`。标准版（非 Pro）在无 root 设备上 `shell()` 全部不可用（不只输入，`pm list packages` 等也报同样错）。
- 输入类操作不要依赖 shell 输入；优先坐标点击聚焦 + setText/input。
- **控件级 `ed.click()` vs 坐标 `click(cx,cy)`**：`ed.click()`（无障碍点击）可能返回 ok 但控件 `focused="false"`（自绘/地图层控件常见）；**坐标点击 `click(bounds中心)` 模拟真实触摸更易触发聚焦**——定位后取 bounds 中心坐标点击。

