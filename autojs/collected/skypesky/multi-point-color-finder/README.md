# 七七多点找色助手

安卓自动化辅助工具，帮助脚本作者快速生成找色/比色代码。

**截图 → 点击标记 → 生成代码**

![Platform](https://img.shields.io/badge/platform-macOS%20%7C%20Windows-blue)
![License](https://img.shields.io/badge/license-MIT-green)

![功能预览](docs/images/color-points-marked.png)

## 功能

- **截图获取**: 通过 ADB 连接 Android 设备，或导入本地图片
- **多点找色**: 支持锚点找色、AJ找色、大漠找色等多种模式
- **颜色比对**: 支持锚点比色、AJ比色等颜色比对功能
- **代码生成**: 自动生成可立即使用的脚本代码（AutoJs、大漠格式等）
- **实时放大镜**: 15x15 像素网格放大镜，实时显示鼠标位置颜色
- **矩形框选**: 支持在图像上框选搜索区域
- **浅色/深色主题**: 自动适应系统主题

## 适用场景

- 脚本自动化
- 游戏辅助开发
- 自动化测试

## 支持平台

- macOS 10.15+ (Apple Silicon)
- Windows 10 1903+ (x86_64)

## 下载

从 [GitHub Releases](https://github.com/skypesky/multi-point-color-finder/releases) 下载最新版本。

## 使用说明

### 连接设备

1. 确保 Android 设备已开启 USB 调试或通过 WiFi 连接
2. 输入设备 IP 地址和端口，点击"连接"
3. 点击"截图"获取屏幕图像

### 标记颜色

1. 鼠标移到图像上，放大镜显示当前位置的颜色
2. 点击图像添加颜色点
3. 使用 A/S/D 快捷键指定锚点位置（左侧/中间/右侧）

### 生成代码

1. 设置相似度（默认 100%）
2. 选择代码生成格式
3. 点击"测试"验证颜色匹配
4. 点击"生成代码"，代码自动复制到剪贴板

## 文档

完整文档：https://skypesky.github.io/multi-point-color-finder/

## License

MIT License
