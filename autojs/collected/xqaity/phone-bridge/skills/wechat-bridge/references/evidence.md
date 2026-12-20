# 证据摘录

以下为关键结论所依据的原始观测记录，已对昵称、时间与文件路径做脱敏处理。
采集环境：Android 16 / 1080×2400 / 微信 8.x / AutoJs6 6.x。

---

## 1. 整串匹配导致控件"不可见"

现象：屏幕存在「+」按钮，按描述检索返回空。

```
[scene] -- 找不到「+」按钮，当前界面 --
[scene] android.widget.ImageButton | t= | d=更多功能按钮，已折叠 | [956,2220][1074,2338]
[scene] android.widget.EditText    | t=可按住 转文字 | d= | ed=true | [130,2220][842,2338]
```

检索表达式为 `descMatches(/更多功能/)`。节点描述完整值为「更多功能按钮，已折叠」，
全串匹配失败。改为 `/.*更多功能.*/` 后命中。

同一批次中，`classNameMatches(/EditText/)` 亦未命中 `android.widget.EditText`，成因相同。

---

## 2. 相册网格的编号与时间

```
[scene] android.widget.ImageView | d=图片1, 2026-11-27 17:25 | [1,251][267,517]
[scene] android.widget.ImageView | d=图片2, 2026-11-27 17:25 | [272,251][538,517]
[scene] android.widget.ImageView | d=视频3, 2026-11-03 16:03 | [543,251][810,518]
[scene] android.widget.TextView  | t=0:01 | d= | [565,463][810,507]
```

可读出的三项事实：

1. `图片N` 中的 N 为排序位次，与时间倒序一致；
2. 视频以 `视频N` 编号，可与图片区分；
3. 时间字段可用于校验"当前第一张是否为本次写入的图片"。

网格几何：4 列，单元尺寸 266×266，首格中心 `(134, 384)`。

---

## 3. 点击语义的差异

对第 1 格执行坐标注入 `click(135, 391)` 后，界面进入全屏预览：

```
[scene] android.widget.TextView   | t=1/3583
[scene] android.view.ViewGroup    | d=实况，2026-11-26 16:38
[scene] android.widget.TextView   | t=原图
[scene] android.widget.TextView   | t=编辑
[scene] android.widget.Button     | t=发送 | [875,2220][1037,2338]
```

对同一格执行节点点击 `node.click()` 后，底部计数由「发送」变为「发送(1)」，即完成勾选。

结论：坐标注入触发预览，节点点击触发勾选。二者后续路径不同，不可混用。

---

## 4. 多张发送的完整执行记录

```
[17:25:50][image] staged 1: /sdcard/PhoneBridge/images/_stage_1795685150057.jpg
[17:25:51][image] tap +
[17:25:52][image] tap 相册 (node)
[17:25:53][image] tap 相册 (node)            ← 首次点击未生效，补点一次
[17:25:54][image] select #1 -> 发送(1)
[17:25:56][image] select #1 -> 发送(1)        ← 第一格时间校验通过，差值 1 分钟
[17:25:57][image] tap 发送(1)
[17:25:59][result] OK send_image:a.jpg | 已发送 | 17:25:59
```

端到端耗时 9.4 秒。首次点击「相册」未引起界面变化，补点后成功，说明该步骤存在偶发失效。

---

## 5. 会话标题不可作为判定依据

意图校验"当前会话是否为「张三」"，检索 `text("张三")` 返回空。同期节点清单如下：

```
[scene] android.widget.TextView   | t=下午2:37 | d= | [476,1326][603,1480]
[scene] android.widget.TextView   | t=都有什么品种 | d= | [570,1703][924,1820]
[scene] android.widget.ImageView  | d=张三头像 | ed=false | [16,1833][156,1973]
[scene] android.widget.TextView   | t=都有什么品种 | d= | [156,1846][510,1963]
```

标题栏区域未出现目标昵称的文本节点，而消息头像的描述为「张三头像」。
据此将校验依据由标题文本改为头像描述，并辅以左侧昵称去重数量判断群聊。

---

## 6. 点击「发送」后未产生状态变化

```
[scene] -- 点第一格之后没选中 --
[scene] android.widget.Button | t=发送 | [875,2220][1037,2338]
```

该记录表明：仅凭"按钮存在"不能判定发送成功。判定条件应为按钮消失或页面切换，
并在超时后转储现场。
