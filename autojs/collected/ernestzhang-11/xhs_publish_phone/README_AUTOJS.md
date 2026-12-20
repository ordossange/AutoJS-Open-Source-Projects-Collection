# 小红书自动发布系统 - Auto.js版本

## 📋 系统概述

这是一个专为Auto.js环境优化的小红书自动发布系统，支持从飞书多维表格获取任务并自动发布到小红书。

## 🚀 快速开始

### 方法1：使用Auto.js专用版本（推荐）

1. **测试模块系统**：先运行 `src/test_modules.js` 确保模块加载正常
2. **运行主程序**：在Auto.js中运行 `src/main_auto.js`
3. **系统会自动**：
   - 加载所有必要的模块
   - 如果标准require失败，自动使用自定义加载器
   - 提供详细的加载日志

### 方法2：使用标准版本

1. 在Auto.js中运行 `src/main.js`
2. 使用内置配置，避免路径问题

### 方法3：手动调试

如果遇到模块加载问题，可以：
1. 先运行 `src/test_modules.js` 查看详细的模块加载状态
2. 检查控制台输出中的 ✓ 和 ✗ 标记
3. 根据错误信息调整文件路径或权限

## 📁 项目结构

```
src/
├── main_auto.js              # Auto.js专用入口（推荐）
├── main.js                   # 标准入口
├── test_modules.js           # 模块系统测试脚本
├── core/
│   └── AutoPublisher.js      # 核心发布器
├── services/
│   ├── feishu_service_minimal.js    # 飞书API服务
│   └── file_service_simple.js      # 文件服务
└── utils/
    ├── auto_loader.js        # 自定义模块加载器
    ├── logger.js             # 日志工具
    └── utils.js              # 工具函数
```

## ⚙️ 配置

系统使用内置配置，如需修改配置，请编辑 `src/core/AutoPublisher.js` 中的 `defaultConfig` 对象：

```javascript
var defaultConfig = {
    account: {
        name: '测试',           // 账号名称
        deviceName: '手机A'     // 设备名称
    },
    polling: {
        interval: 30000,        // 正常轮询间隔（毫秒）
        errorInterval: 60000    // 错误时轮询间隔（毫秒）
    }
};
```

## 🔧 Auto.js特性

### 模块加载兼容性
- ✅ 支持标准require语法
- ✅ 自定义加载器作为后备
- ✅ 完全兼容Auto.js环境

### 错误处理
- ✅ 完善的错误捕获和日志记录
- ✅ 模块加载失败的自动恢复
- ✅ 系统异常时的优雅退出

### 权限要求
- 无障碍服务权限（用于UI自动化）
- 存储权限（用于文件操作）
- 网络权限（用于飞书API调用）

## 📝 使用流程

1. **启动系统**：运行main_auto.js
2. **权限检查**：系统会自动检查必要权限
3. **连接飞书**：自动连接飞书API获取任务
4. **自动发布**：轮询任务并自动发布到小红书

## 🐛 常见问题

### Q: 提示"module is not defined"
A: 请使用 `main_auto.js` 文件，它包含了Auto.js专用的模块加载器

### Q: 配置文件加载失败
A: 系统已配置为使用内置配置，避免路径问题

### Q: 飞书API连接失败
A: 检查网络连接和飞书API配置是否正确

## 🔄 版本更新

- v1.0 - 基础ES5兼容版本
- v1.1 - 修复模块导出问题
- v1.2 - 添加Auto.js专用加载器
- v1.3 - 完全兼容Auto.js环境

## 📞 技术支持

如有问题，请检查：
1. Auto.js版本是否为最新
2. 设备权限是否已授予
3. 网络连接是否正常
4. 飞书API配置是否正确