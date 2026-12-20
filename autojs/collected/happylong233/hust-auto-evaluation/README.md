# HUST Auto Evaluation

[![Python](https://img.shields.io/badge/Python-3.10%2B-blue)](https://www.python.org/)
[![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20Android-lightgrey)](#支持平台)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)

华中科技大学课程平台评教辅助工具。  
用一次手动操作生成可复用流程，让企业微信里的重复点击、滚动、刷新、翻页交给脚本完成。

> 本项目只做重复操作辅助，不绕过登录、验证码、权限控制或安全机制。请根据真实教学体验完成评价。

## 支持平台

| 平台 | 文件 | 方式 |
| --- | --- | --- |
| Windows | `mouse_macro_recorder.py` | 录制鼠标点击/滚轮，并在企业微信列表页自动寻找“评价”入口 |
| Android | `android_autox_eval_helper.js` | 通过 AutoX.js / Auto.js 无障碍服务查找文字控件并点击 |

## 功能特性

- 鼠标点击与滚轮滚动录制
- 基于窗口相对坐标回放，降低窗口移动造成的偏移
- 自动识别企业微信列表页中的“评价”入口
- 支持当前页批量处理
- 支持处理完一页后自动点击下一页页码
- 支持评价完成后自动刷新列表
- 支持 `F8` 停止录制，`F9` 中止运行
- 安卓端提供 AutoX.js 版本，无需 root

## 快速开始：Windows

### 1. 安装依赖

```powershell
pip install -r requirements.txt
```

或者手动安装：

```powershell
pip install pynput pywinauto
```

### 2. 启动工具

```powershell
python mouse_macro_recorder.py
```

### 3. 录制一次表单操作

建议只录制“进入评价表单之后”的动作，不要录制从列表点击“评价”的动作。

1. 打开企业微信，进入评教列表页。
2. 手动点击任意一条“评价”，进入评价表单。
3. 点击工具窗口里的 `Start recording`。
4. 倒计时 3 秒内切回企业微信表单。
5. 完成一次真实评价流程。
6. 如果流程需要提交、返回列表，也一起录进去。
7. 按 `F8` 停止录制。
8. 工具会生成 `mouse_macro.json`。

### 4. 测试回放

回到同一个表单状态，点击 `Replay`。

确认点击、滚动、提交或返回流程都正常后，再使用自动模式。

### 5. 自动处理列表页

回到“评价详情-我评价的”列表页，设置参数：

| 参数 | 含义 | 示例 |
| --- | --- | --- |
| `Repeat` | 每页最多处理多少条 | `11` |
| `Pages` | 最多处理多少页 | `7` |
| `Speed` | 回放速度，`1.0` 为原速 | `1.0` |
| `Refresh x/y` | 刷新按钮相对企业微信窗口左上角的坐标 | `322 63` |

点击 `Auto page` 后，工具会按下面的流程运行：

```text
寻找当前页第一个“评价”
进入评价表单
播放录制好的 mouse_macro.json
回到列表后点击刷新
继续寻找下一条“评价”
当前页完成后点击下一页页码
```

## 快速开始：Android

安卓端使用 AutoX.js / Auto.js 运行：

```text
android_autox_eval_helper.js
```

### 准备步骤

1. 在安卓手机安装 AutoX.js 或 Auto.js。
2. 为 AutoX.js / Auto.js 开启无障碍权限。
3. 将 `android_autox_eval_helper.js` 导入应用。
4. 打开企业微信，进入评教列表页。
5. 运行脚本。

### 配置项

脚本顶部可以修改：

```javascript
var DRY_RUN = true;
var ITEMS_PER_PAGE = 11;
var MAX_PAGES = 1;
var CHOICE_TEXTS = ["很好", "强烈推荐", "最满意课堂"];
var FINISH_BUTTON_TEXT = "提交";
```

| 配置 | 说明 |
| --- | --- |
| `DRY_RUN` | 安全开关。`true` 时不会点击最终提交 |
| `ITEMS_PER_PAGE` | 每页最多处理多少条 |
| `MAX_PAGES` | 最多处理多少页 |
| `CHOICE_TEXTS` | 表单中要点击的选项文字 |
| `FINISH_BUTTON_TEXT` | 表单最后点击的按钮，如 `提交` 或 `暂时保存` |

第一次运行请保持：

```javascript
var DRY_RUN = true;
```

确认流程无误后，再改为：

```javascript
var DRY_RUN = false;
```

## 工作原理

### Windows 版本

Windows 版本分为两层：

1. `pynput` 录制鼠标事件，只记录点击和滚轮，不记录鼠标移动轨迹。
2. `pywinauto` 读取企业微信窗口控件，寻找标题为“评价”的链接。

录制第一条鼠标事件时，工具会锁定当前目标窗口，并将后续坐标保存为相对窗口坐标。这样企业微信窗口位置轻微变化时，回放仍有较高概率保持准确。

### Android 版本

安卓版本不录制坐标，而是通过无障碍服务查找屏幕文字：

```text
评价
很好
强烈推荐
最满意课堂
提交
```

这种方式比坐标宏更适合手机，但依赖页面文字。如果页面按钮名称不同，需要修改脚本顶部配置。

## 常见问题

### 点击位置偏了

常见原因：

- 企业微信窗口大小和录制时不同
- Windows 缩放比例发生变化
- 页面滚动位置不同
- 录制时把“从列表进入评价”的动作也录进去了

建议重新录制，并只录评价表单内部流程。

### 找不到“评价”

请确认：

- “评价”文字在当前屏幕可见
- 操作列没有被横向滚动条遮住
- 页面已经刷新完成
- 当前页确实还有未评价记录

### Refresh x/y 是什么

它是刷新按钮坐标，相对于企业微信窗口左上角。

例如：

```text
322 63
```

表示点击窗口左上角向右 322 像素、向下 63 像素的位置。

### mouse_macro.json 要上传吗

不建议上传。

`mouse_macro.json` 是个人录制结果，和你的窗口大小、屏幕分辨率、页面状态有关。项目已在 `.gitignore` 中忽略它。

## 项目文件

```text
.
├── android_autox_eval_helper.js
├── mouse_macro_recorder.py
├── requirements.txt
├── README.md
├── LICENSE
└── .gitignore
```

## 使用边界

- 不绕过登录或验证码
- 不绕过权限控制
- 不读取账号密码
- 不修改平台安全设置
- 不保证适配所有页面版本

请先小范围测试，确认流程正确后再扩大使用范围。

## License

[MIT](LICENSE)
