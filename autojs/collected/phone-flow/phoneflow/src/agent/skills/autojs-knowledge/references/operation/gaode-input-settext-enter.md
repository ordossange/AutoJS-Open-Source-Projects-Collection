# 高德终点框输入与自绘控件点击（2026-08-17 手动调试实测）

> 触发条件：高德类自绘/地图层 App 的输入框输入、搜索结果点击失效时。用户单变量实验定位，明确 setText 与 input 哪个生效。

## 输入：setText + 回车 有效，input() 无效

单变量实验（不能 setText 和 input 一起跑，否则无法判断谁生效）：

| 方案 | 操作 | 结果 |
|------|------|:---:|
| A | 坐标点击聚焦 → `setText("北京天安门")` → 点搜索按钮 | ✅ 弹出"北京天安门"搜索联想（标准版曾用 press(66)，本设备 press 不适配已弃） |
| B | 坐标点击聚焦 → `input("北京天安门")` → 点搜索按钮 | ❌ 终点框仍"输入终点"，无联想 |

结论：
- **`setText` + 点搜索/确认按钮 = 高德终点框输入触发**（~~press(66) 回车~~ 删除：本设备运行时 press 不适配，禁止使用）
- `input()` 对高德终点框无效（模拟环境 input 事件不被高德接收）
- **触发响应的关键 = 回车（press 66）**（补上了 input-operations.md 曾记录的"第3步触发响应尚无标准方案"缺口）

## 聚焦：坐标点击 而非 element.click()

- `element.click()`（AccessibilityNodeInfo.performAction）对高德自绘/地图层控件**不聚焦**（focused 仍 false，输入法不弹）
- 必须用 **bounds 中心坐标点击**：`click(bounds.centerX(), bounds.centerY())`（AutoJS 标准版标准写法）
- 终点框聚焦（focused=true）后，下方会弹出"终点选择页"（地点候选列表）

## 搜索结果点击：坐标点击 而非 element.click()

- 高德搜索结果项 `clickable=false`，`element.click()` 和 `p.click()`（可点击父容器）都无效
- `click(bounds.centerX(), bounds.centerY())` 模拟真实点击 → **成功选中搜索项，进入"看方案"页**
- 这推翻了此前 issue 记录的"看方案/开始导航不可达"结论——**不是不可达，是点击方式不对**（element.click() 失效，坐标点击可达）

## 有效脚本范式

```javascript
// 高德终点框输入（有效）
var tb = text("输入终点").findOne(3000);
var b = tb.bounds();
click((b.left+b.right)/2, (b.top+b.bottom)/2);  // 1. 坐标点击聚焦（element.click() 不聚焦）
sleep(1000);
var ed = className("android.widget.EditText").findOne(3000);
if (ed) {
  ed.setText("{{destination}}");   // 2. setText 填入（关键）
  sleep(800);
  // 3. 点搜索按钮触发(替代press, press本设备不适配)
  var _sb = text("搜索").findOne(2000); if (_sb) click(_sb.bounds().centerX(), _sb.bounds().centerY());
  sleep(2500);
}

// 点击搜索结果（有效）
var t = text("天安门广场").findOne(3000);
click(t.bounds().centerX(), t.bounds().centerY());  // 坐标点击中心，非 element.click()
```

## 单变量实验方法（用户强调的工作方式）

- 多个候选操作**禁止同时执行**（如 setText 与 input 一起跑，无法归因）——必须单变量隔离
- 流程：测方案A → 感知结果 → 重置页面到初始态 → 测方案B → 感知对比
- 明确哪个生效后才沉淀经验、指导后续脚本生成
- 调试协作模式：**用户说操作 → 生成 AutoJS 脚本（不执行）→ 用户确认 → 执行**；用户说"执行"前不擅自跑脚本

## 相关陷阱

- **probe-plane 可能返回缓存 XML**（同一 localPath 反复出现）——感知后须对比文件时间戳/内容，确认真的抓了新快照，否则会误判"页面没变"
- 终点选择页有**两个重叠 EditText**（显示占位符的 enabled=false + 可输入的 focused=true），`text("输入终点")` 命中占位节点；可输入框需用 `className("EditText")` + `enabled()` 过滤定位
