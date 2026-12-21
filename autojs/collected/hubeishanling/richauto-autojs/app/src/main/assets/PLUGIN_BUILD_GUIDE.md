# AutoJs6 插件打包指南

## 概述

AutoJs6 支持将 JavaScript 脚本打包成独立的插件 APK，可以安装后通过 `plugins.load()` 方法加载使用。

## 使用步骤

### 1. 准备脚本

创建您的 JavaScript 脚本，例如 `my_plugin.js`:

```javascript
// my_plugin.js
module.exports = {
    version: "1.0.0",
    
    sayHello: function(name) {
        console.log("Hello, " + name + "!");
        return "Greeting sent to " + name;
    },
    
    calculate: function(a, b) {
        return a + b;
    },
    
    // 更多功能...
};
```

或者创建一个插件项目目录：

```
my_plugin/
├── index.js        # 主入口文件
├── utils.js        # 工具模块
├── config.json     # 配置文件
└── README.md       # 说明文档
```

### 2. 打包插件

1. 在 AutoJs6 编辑器中打开您的脚本文件
2. 点击菜单 → "构建插件"
3. 填写插件信息：
   - **插件名称**: 例如 "MyAwesomePlugin"
   - **包名**: 例如 "com.example.myplugin" (必须是有效的 Java 包名)
   - **版本**: 例如 "1.0.0"
   - **作者**: 您的名字
   - **描述**: 插件功能说明
4. 选择源文件路径和输出路径
5. 点击"构建插件"按钮

### 3. 使用插件

打包完成后，您将得到一个 APK 文件，例如 `MyAwesomePlugin_1.0.0_20250127_123456.apk`

**安装插件**：
```bash
adb install MyAwesomePlugin_1.0.0_20250127_123456.apk
```

**在 AutoJs6 脚本中使用**：
```javascript
// 加载插件
let myPlugin = plugins.load('com.example.myplugin');

// 使用插件功能
myPlugin.sayHello("World");
let result = myPlugin.calculate(5, 3);
console.log("Result: " + result);
```

## 插件项目结构

### 单文件插件

最简单的形式，直接打包一个 `.js` 文件。

### 多文件插件

推荐的项目结构：

```
my_plugin/
├── index.js          # 主入口，必须导出 module.exports
├── lib/
│   ├── utils.js      # 工具函数
│   └── helpers.js    # 辅助函数
├── config.json       # 配置文件
├── plugin.json       # 插件配置（可选）
└── README.md         # 说明文档
```

**index.js 示例**：
```javascript
// 导入其他模块
let utils = require('./lib/utils.js');
let config = require('./config.json');

// 导出插件接口
module.exports = {
    version: config.version,
    
    init: function() {
        console.log("Plugin initialized");
    },
    
    doSomething: function(param) {
        return utils.process(param);
    }
};
```

## 插件配置文件 (plugin.json)

可选的配置文件，用于自动填充打包信息：

```json
{
    "name": "MyAwesomePlugin",
    "packageName": "com.example.myplugin",
    "version": "1.0.0",
    "versionCode": 1,
    "author": "Your Name",
    "description": "A powerful plugin for AutoJs6",
    "mainScript": "index.js"
}
```

## 注意事项

1. **包名唯一性**: 每个插件的包名必须唯一，建议使用您的域名倒序
2. **版本管理**: 每次更新插件时应增加版本号
3. **依赖关系**: 插件可以访问 AutoJs6 的所有 API
4. **安全性**: 插件使用 AutoJs6 默认签名，仅用于开发测试
5. **文件大小**: 插件应保持轻量，避免包含过大的资源文件

## 高级功能

### 使用 Java/Kotlin 扩展

如需使用原生代码扩展插件功能，需要：

1. 创建 Android 项目
2. 实现 `PluginRegistry` 类
3. 在 AndroidManifest.xml 中注册
4. 编译为 APK

详细步骤请参考 AutoJs6 插件开发文档。

### 插件权限

插件会继承 AutoJs6 的权限，无需额外声明。如需特殊权限，需要使用完整的 Android 项目开发。

## 常见问题

### Q: 打包失败怎么办？
A: 检查日志输出，常见原因：
- 包名格式不正确
- 源文件路径不存在
- 输出目录无写入权限

### Q: 插件无法加载？
A: 确保：
- 插件已正确安装
- 包名与 `plugins.load()` 中的一致
- 插件签名有效

### Q: 如何更新插件？
A: 重新打包后，卸载旧版本，安装新版本即可。

## 示例插件

查看 AutoJs6 示例目录中的插件示例项目。

## 相关链接

- AutoJs6 文档: https://docs.autojs6.com
- 插件 API 参考: https://docs.autojs6.com/plugins.html
- GitHub 项目: https://github.com/SuperMonster003/AutoJs6


