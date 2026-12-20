# 感知能力模型（Perception）

## 类声明
[#Perception]

## 键与聚合
- 键: 无（无状态基础能力，方法即用即调）
- 角色: 基础能力模型——**感知**（抓取设备/屏幕原始信息）
- 承载: [!probe_plane] 抓全量 XML / [!screenshot] 截图 / [!ocr] 文字识别 / [!sense_all] 一次全感知

> 定位：设备感知的原始采集，不判断（判断归 Recognition/Judgment）。归位自 Device 对象（原 phoneflow-model 支撑对象）。

## 方法

### [!probe_plane] 抓全量 UI XML
```
[#Perception].[!probe_plane {device} > {xmlPath, localPath}]
```
- 作用：抓设备当前屏幕完整 UIXML（唯一真正通用的感知，不依赖任何 app 认知）
- 实现：`cmd_meta.py probe-plane {device}`

### [!screenshot] 截图
```
[#Perception].[!screenshot {device} > {shot_path}]
```
- 作用：抓屏幕图片（vision 用），落盘 data/vision/{uuid}.jpg

### [!ocr] 屏幕文字识别
```
[#Perception].[!ocr {device} > {text}]
```
- 作用：屏幕文字识别

### [!sense_all] 一次全感知
```
[#Perception].[!sense_all {device} > {xml, screenshot, ocr}]
```
- 作用：一次感知全部（XML + 截图 + OCR）
