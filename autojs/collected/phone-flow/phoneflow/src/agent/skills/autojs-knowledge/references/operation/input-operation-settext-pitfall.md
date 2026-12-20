# 输入类操作：setText 填字 ≠ 输入完成

> 来源：2026-08-14 高德地图探索复盘（fun72 设置路线终点 / fun73 搜索地点）
> 关联 issue：`src/skills/business_explorer_mode/references/issues/高德地图_路线页点击无效.md`

## 现象

fun72/73 用 `setText("{{param}}")` 填字，DB 里探针验证通过（`ed.text() != "输入终点"`），
但实际页面上**文字变了、页面无响应**——不弹目标选择列表、不出导航确认页。
用户指出：真实操作是"输入文字 → 弹出目标选择 → 选择目标 → 弹出导航确认页"，
而 setText 填完后链路就断了。

## 根因：两条输入路线机制不同

| API | 机制 | 触发页面监听？ | 高德 route 页实测 |
|-----|------|:---:|------|
| `setText("xx")` | 无障碍服务**直接写控件文本值**，绕过输入法 | ❌ 只改 `TextView.text`，不触发 `TextWatcher` / `onTextChanged` / IME 回调 | ✅ 文字能填上，但页面不弹目标选择/导航确认 |
| `input("xx")` | **模拟真实键盘按键**（经 IME），走焦点 + 输入事件 | ✅ 会触发搜索联想/下一步 | ❌ 无效——前提是 EditText 已获得焦点，而高德 `.click()` 根本不聚焦 |

`setText` 和 `input` 不是"哪个更好"，而是**各缺一半**：
- setText 能填字，但填字动作本身不唤醒页面（高德靠 focus/IME 触发搜索联想，不是纯 TextWatcher）
- input 能触发页面，但高德控件点不聚焦 → 输入对象都不存在，无效

## 输入类 fun 三段式（规范化）

1. **聚焦** — 让 EditText 获得焦点（click 不生效时试 `el.focus()` / `requestFocus()` / 点相邻可聚焦控件）
2. **填字** — `setText("{{param}}")`（当前环境唯一可行）
3. **触发响应** — 填完模拟"确认输入"：`点搜索/确认按钮`（回车/搜索键）、`KeyCode.KEYCODE_ENTER`、
   IME action（`editorInfo.imeOptions` 的 `actionSearch`）、点键盘"搜索/完成"按钮

> ⚠️ 高德复盘曾记录 `点搜索/确认按钮` 无效——但那是**未先聚焦**时的结果，聚焦后是否有效待验证。

## 配套硬约束（输入类 fun）

- 必须有 **l2_params**（name/desc/example/required），执行层 `_resolve_params` 替换 `{{xxx}}`
- setText 前判断 `enabled()`；找可输入框用 `className("android.widget.EditText")` + enabled 过滤（fun73 做法）
- 定位优先 id（如 `com.autonavi.minimap:id/route_edit_end_text`），无 id 才 className 兜底
- **验证探针必须验证"页面进入下一状态"（弹目标选择/出结果），不能只验证"文本框有字"**
  ——否则 fun 报 verified 但业务闭环没走通（fun72/73 现状）

## 待验证（下次有设备时）

1. 聚焦（focus/requestFocus）后 `input()` 是否有效
2. 聚焦 + setText 后 `点搜索/确认按钮` 是否触发搜索联想
3. IME action（actionSearch）能否替代键盘按键
