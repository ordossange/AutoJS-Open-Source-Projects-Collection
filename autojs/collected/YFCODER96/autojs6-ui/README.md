# AutoJS6 UI 控制台

<div align="center">

[![AutoJS6](https://img.shields.io/badge/AutoJS6-Compatible-brightgreen.svg)](https://github.com/SuperMonster003/AutoJs6)
[![License](https://img.shields.io/badge/License-ISC-blue.svg)](LICENSE)
[![Version](https://img.shields.io/badge/Version-1.0.0-orange.svg)](project.json)

一个功能强大的 AutoJS6 悬浮窗控制台项目，支持脚本启动、暂停、继续、停止等完整生命周期管理。

[特性](#特性) • [安装](#安装) • [使用](#使用) • [API文档](#api文档) • [贡献](#贡献)

</div>

---

## 📸 预览

悬浮窗控制台提供友好的可视化界面，支持拖拽移动、实时日志查看和完整的脚本控制功能。

## ✨ 特性

### 🎯 核心功能

- **悬浮窗控制台** - 可拖拽的悬浮窗界面，支持最小化和关闭
- **完整生命周期管理** - 启动、暂停、继续、停止脚本执行
- **线程通信机制** - 基于 Events 实现的优雅线程间通信
- **实时日志显示** - 自动滚动的日志面板，最多保留30条记录
- **状态可视化** - 按钮状态智能切换，清晰展示当前运行状态
- **权限管理** - 无障碍服务和悬浮窗权限一键申请

### 🔧 技术特点

- ✅ **事件驱动架构** - 使用 `events.emitter()` 实现线程间通信
- ✅ **非阻塞执行** - 脚本运行在独立线程，不影响 UI 响应
- ✅ **资源友好** - 暂停时自动休眠，降低 CPU 占用
- ✅ **优雅降级** - 完善的错误处理和状态管理
- ✅ **模块化设计** - 清晰的项目结构，易于扩展

## 📦 安装

### 前置要求

- [AutoJS6](https://github.com/SuperMonster003/AutoJs6) v6.0.0+
- Android 7.0+
- 无障碍服务权限
- 悬浮窗权限

### 导入项目

1. **克隆仓库**
```bash
git clone https://github.com/your-username/autojs6-ui.git
```

2. **导入到 AutoJS6**
   - 打开 AutoJS6 应用
   - 点击「+」新建项目
   - 选择「导入项目」
   - 浏览并选择克隆的项目文件夹

3. **安装依赖（可选）**
```bash
npm install
```

## 🚀 使用

### 快速开始

```javascript
"ui";

let { showMainUI } = require("./ui/ui");

// 显示主界面
showMainUI();
```

### 主界面功能

主界面提供以下功能：

1. **权限管理**
   - 无障碍服务开关
   - 悬浮窗权限开关
   
2. **配置操作**
   - 💾 保存配置
   - 🚀 开启悬浮窗控制台

### 悬浮窗控制台

点击「开启悬浮窗」后，会显示一个可拖拽的控制台窗口：

- **🚀 启动** - 开始执行脚本任务
- **⏸️ 暂停** - 暂停当前运行的脚本
- **▶️ 继续** - 恢复暂停的脚本
- **⏹️ 停止** - 完全停止脚本执行
- **🗑️ 清除** - 清空日志记录
- **⚙️ 配置** - 打开配置界面
- **➖ 最小化** - 最小化悬浮窗
- **❌ 关闭** - 关闭悬浮窗

## 📖 API文档

### Script 类

脚本核心类，负责任务执行和生命周期管理。

#### 构造函数

```javascript
const MainScript = require("./scripts/script.js");
const script = new MainScript();
```

#### 方法

##### `start(config, logCallback, statusCallback)`

启动脚本执行。

**参数：**
- `config` (Object) - 配置对象
- `logCallback` (Function) - 日志回调函数
- `statusCallback` (Function) - 状态回调函数

**示例：**
```javascript
script.start(
  { name: "TaskName" },
  (msg) => console.log(msg),
  (status) => console.log(status)
);
```

##### `pause()`

暂停脚本执行，通过线程通信发送暂停信号。

```javascript
script.pause();
```

##### `resume()`

继续执行已暂停的脚本。

```javascript
script.resume();
```

##### `stop()`

停止脚本执行并清理资源。

```javascript
script.stop();
```

### Floaty 模块

悬浮窗管理模块。

#### 导出函数

##### `showFloatyWindow()`

显示悬浮窗控制台。

```javascript
const { showFloatyWindow } = require("./ui/floaty.js");
showFloatyWindow();
```

##### `closeFloatyWindow()`

关闭悬浮窗控制台。

```javascript
const { closeFloatyWindow } = require("./ui/floaty.js");
closeFloatyWindow();
```

##### `addLog(message)`

向悬浮窗添加日志消息。

```javascript
const { addLog } = require("./ui/floaty.js");
addLog("🎯 任务执行中...");
```

##### `updateStatus(status)`

更新悬浮窗状态文本。

```javascript
const { updateStatus } = require("./ui/floaty.js");
updateStatus("运行中");
```

## 🏗️ 项目结构

```
autojs6-ui/
├── main.js              # 入口文件
├── package.json         # NPM 配置
├── project.json         # AutoJS6 项目配置
├── tsconfig.json        # TypeScript 配置
├── README.md            # 项目文档
├── scripts/
│   └── script.js        # 核心脚本类（线程通信实现）
└── ui/
    ├── ui.js            # 主界面 UI
    └── floaty.js        # 悬浮窗控制台
```

## 🔄 线程通信机制

本项目采用 AutoJS6 的 `events` 模块实现线程间通信：

```javascript
// 创建事件发射器
this._eventEmitter = events.emitter();

// 发送信号（主线程）
this._eventEmitter.emit("pause");

// 监听信号（工作线程）
emitter.on("pause", function() {
  // 处理暂停逻辑
});
```

### 支持的信号

- `pause` - 暂停脚本
- `resume` - 继续脚本
- `stop` - 停止脚本

## 🎨 自定义开发

### 修改脚本逻辑

编辑 [scripts/script.js](scripts/script.js) 中的 `start` 方法：

```javascript
Script.prototype.start = function (config, logCallback, statusCallback) {
  // 在此处添加你的任务逻辑
  while (this.isRunning) {
    if (this.isPaused) {
      sleep(100);
      continue;
    }
    
    // 你的任务代码
    logCallback("执行任务...");
    sleep(1000);
  }
};
```

### 修改 UI 样式

编辑 [ui/floaty.js](ui/floaty.js) 中的 XML 布局：

```javascript
floaty.rawWindow(
  <frame bg="#B0000000" w="150dp" h="200dp">
    {/* 修改颜色、大小等样式 */}
  </frame>
);
```

## 🐛 调试技巧

1. **查看控制台日志**
```javascript
console.log("调试信息");
```

2. **悬浮窗日志**
```javascript
addLog("📝 调试信息");
```

3. **检查线程状态**
```javascript
console.log("isRunning:", this.isRunning);
console.log("isPaused:", this.isPaused);
```

## 📝 常见问题

### Q: 停止按钮点击无反应？

**A:** 确保脚本在运行状态下，按钮的 `clickable` 和 `enabled` 属性已正确设置。项目已实现透明度视觉反馈，禁用时按钮会显示半透明。

### Q: 脚本暂停后如何继续？

**A:** 点击「▶️ 继续」按钮，或调用 `script.resume()` 方法。

### Q: 如何添加自定义日志？

**A:** 使用 `logCallback` 参数或调用 `addLog()` 函数：
```javascript
addLog("✅ 自定义日志信息");
```

### Q: 悬浮窗权限申请失败？

**A:** 前往系统设置 → 应用管理 → AutoJS6 → 权限管理，手动开启悬浮窗权限。

## 🤝 贡献

欢迎贡献代码！请遵循以下步骤：

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

### 贡献指南

- 保持代码风格一致
- 添加必要的注释
- 更新相关文档
- 确保功能正常运行

## 📄 许可证

本项目采用 [ISC](LICENSE) 许可证。

## 🙏 致谢

- [AutoJS6](https://github.com/SuperMonster003/AutoJs6) - 强大的 Android 自动化框架
- 所有贡献者和支持者

## 📮 联系方式

- 作者：yfcoder
- 项目地址：[https://github.com/your-username/autojs6-ui](https://github.com/your-username/autojs6-ui)
- 问题反馈：[Issues](https://github.com/your-username/autojs6-ui/issues)

---

<div align="center">

**如果这个项目对你有帮助，请给一个 ⭐️ Star！**

Made with ❤️ by yfcoder96

</div>
