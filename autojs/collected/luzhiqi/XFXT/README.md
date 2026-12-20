# 花影轻蝉智能车载香氛 - Auto.js 应用

## 项目概述

本项目是从微信小程序 "香薰系统" 改写的 Auto.js 应用，专用于控制蓝牙香氛设备（花影轻蝉品牌）。

## 功能特性

- ✅ 蓝牙设备自动扫描和连接
- ✅ 三通道香氛独立控制（A、B、C）
- ✅ 实时调节香氛浓度（0-10 级）
- ✅ 香水容量显示
- ✅ 电源开关控制
- ✅ 设备状态实时刷新
- ✅ 完整的操作日志记录
- ✅ 断线自动重连机制

## 文件结构

```
香薰js/
├── main.js              # 应用主程序（完整的 UI 和 BLE 逻辑）
├── project.json         # 项目配置文件
├── .github/
│   └── copilot-instructions.md  # AI Copilot 指南
└── res/                 # 资源文件
    ├── ble_icon_on.png      # 蓝牙已连接图标
    ├── ble_icon_un.png      # 蓝牙未连接图标
    ├── ble_content_icon.png # 内容容量图标
    ├── bt_nongdu_on.png     # 香氛启用图标
    ├── bt_nongdu_un.png     # 香氛关闭图标
    ├── bg_header.jpg        # 背景图
    └── ... (其他 icon)
```

## 系统要求

- **Android 版本**: 6.0 (API 23) 及以上
- **蓝牙**: 需要设备支持 BLE（低功耗蓝牙）
- **权限**: 蓝牙、位置信息

## 安装方式

### 方法 1: 使用 Auto.js Pro 生成 APK（推荐）

1. **安装 Auto.js Pro**  
   - 下载并安装 Auto.js Pro 应用（需付费）
   - 链接: https://pro.autojs.org

2. **导入项目**  
   ```
   打开 Auto.js Pro → 项目 → 导入项目
   选择此目录: c:\Users\Administrator\Desktop\香氛\香薰js\
   ```

3. **生成 APK**  
   ```
   在 Auto.js Pro 中打开项目
   → 菜单 → 打包为 APK
   → 选择项目配置
   → 设置应用名称、版本等信息
   → 点击"生成 APK"
   ```

4. **安装应用**  
   - APK 位置通常在: `/storage/emulated/0/AutoJs/apks/`
   - 将 APK 复制到 Windows（或直接在 Android 上安装）
   - 双击运行或使用 `adb install` 命令

### 方法 2: 使用开源工具 noideadev/autojs-scripts-compiler

```bash
# 需要 Node.js 环境
npm install -g autojs-scripts-compiler

# 生成 APK
autojs-compile \
  --input ./香薰js \
  --output ./out.apk \
  --name "花影轻蝉智能车载香氛" \
  --version "2.0.0" \
  --packageName "com.maiqian.fragrance"
```

### 方法 3: 直接在 Auto.js 免费版运行

1. 安装免费版 Auto.js
2. 将 `main.js` 和 `res/` 目录放到 Auto.js 项目目录
3. 直接在应用内运行脚本

## 蓝牙设备配对

### 前置条件

- 设备必须是花影轻蝉品牌香氛设备或兼容的 BLE 设备
- 设备名称应包含: `HXH`, `HF-`, `FRAGRANCE`, `MaiQian`, 或 `香氛`

### 首次使用步骤

1. **打开应用**  
   启动 APK 应用

2. **授予权限**  
   允许以下权限:
   - 蓝牙
   - 位置信息

3. **自动连接**  
   - 应用会自动扫描周围蓝牙设备
   - 找到目标设备后自动连接
   - 连接成功后 BLE 图标变为蓝色

## 使用说明

### 主界面功能

| 功能区域 | 说明 |
|---------|------|
| **BLE 状态** | 左上角显示蓝牙连接状态，点击重新连接 |
| **容量显示** | 实时显示香水剩余量百分比 |
| **通道控制** | 点击 A/B/C 按钮启用/禁用相应通道 |
| **浓度调节** | 使用 +/- 按钮调节香氛浓度 (0-10) |
| **电源控制** | 一键打开/关闭所有香氛 |
| **刷新** | 手动刷新设备状态 |
| **重置** | 重置设备到初始状态 |

### BLE 协议

设备通信使用蓝牙规范:

| 配置项 | 值 |
|-------|-----|
| **Service UUID** | `0000AE30-0000-1000-8000-00805F9B34FB` |
| **Characteristic (Write)** | `0000AE01-0000-1000-8000-00805F9B34FB` |
| **Characteristic (Notify)** | `0000AE05-0000-1000-8000-00805F9B34FB` |

### 命令示例

```javascript
// 获取设备状态
sendData("81a502050700");

// 打开香氛
sendData("81a50305010100");

// 关闭香氛
sendData("81a50305010000");

// 启用通道 A
sendData("81a50305080100");

// 设置浓度为 7
sendData("81a5030307" + "07");
```

## 故障排查

### 问题 1: 无法找到设备

**原因:**
- 设备未打开电源
- 设备名字不符合识别规则
- 蓝牙距离过远

**解决:**
1. 确认设备电源已打开
2. 靠近设备（距离 < 5 米）
3. 长按蓝牙状态区域手动重连

### 问题 2: 连接成功但无响应

**原因:**
- 特征值 UUID 不匹配
- 设备权限设置问题

**解决:**
1. 查看日志信息（向下滑动刷新按钮）
2. 检查 BLE 特征值是否正确
3. 重启设备和应用

### 问题 3: 权限被拒绝

**原因:**
- 未授予蓝牙或位置权限

**解决:**
```
设置 → 应用 → 花影轻蝉智能车载香氛 → 权限
启用: 蓝牙、精确位置、粗略位置
```

## 代码修改指南

如需自定义设备协议或 UI，编辑 `main.js`:

### 修改设备 UUID

```javascript
const TARGET_SERVICE = "YOUR_SERVICE_UUID";
const TARGET_WRITE   = "YOUR_WRITE_UUID";
const TARGET_NOTIFY  = "YOUR_NOTIFY_UUID";
```

### 修改设备名识别规则

```javascript
// startScan 函数中
if (name && (name.includes("YOUR_DEVICE_NAME"))) {
    target = dev;
    break;
}
```

### 自定义 BLE 命令

```javascript
function parseResponse(hex) {
    // 在这里解析设备返回的数据
    // hex 是十六进制字符串
}
```

## 开发工具

- **Android Studio** (可选): 用于高级调试
- **Logcat**: 查看实时日志
- **WireShark**: 抓包分析 BLE 通信

## 许可证

本项目基于原微信小程序改写，供个人学习使用。

## 作者

改写自花影轻蝉香薰小程序，使用 Auto.js Framework。

## 更新日志

### v2.0.0 (2026-05-28)

- ✅ 完全重写为 Auto.js 应用
- ✅ 改进 UI/UX 设计
- ✅ 添加详细日志系统
- ✅ 增强错误处理和自动重连
- ✅ 导入所有小程序资源文件

### v1.0.0 (初始版本)

- 基础 BLE 连接功能
- 三通道控制
- 容量显示

## 支持

如有问题，请检查:
1. 蓝牙设备是否正常工作
2. 应用权限是否完整
3. Android 版本是否满足要求
4. 查看应用日志获取错误信息
