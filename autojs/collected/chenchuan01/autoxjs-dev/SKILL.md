---
name: "autoxjs-dev"
description: "AutoX.js 开发助手，提供完整的 API 文档查询、代码生成和最佳实践建议。支持 v6 版本的所有核心模块（ES5 语法）。"
---

# AutoX.js 开发助手 v1.0.0

为 AutoX.js 开发提供智能支持，包括 API 查询、代码生成、调试建议等功能。

## 版本说明

- **AutoX.js 版本**: v6
- **JavaScript 语法**: ES5
- **引擎**: Rhino

## 语法限制

AutoX.js v6 使用 ES5 语法，**不支持** ES6+ 特性：
- ❌ 不支持箭头函数 `() => {}`
- ❌ 不支持 `let` 和 `const`，只能使用 `var`
- ❌ 不支持模板字符串 `` `${variable}` ``
- ❌ 不支持解构赋值 `const {a, b} = obj`
- ❌ 不支持 class 类
- ❌ 不支持 async/await
- ❌ 不支持 Promise（部分模块除外）
- ❌ 不支持扩展运算符 `...`
- ✅ 使用 `var` 声明变量
- ✅ 使用 `function` 关键字定义函数
- ✅ 使用传统的字符串拼接 `'hello ' + name`

## 功能特性

- 📚 完整的 API 文档查询（13 个核心模块，177+ API）
- 💡 智能代码生成和补全
- 🔍 函数参数和返回值说明
- ⚡ 最佳实践建议
- 🐛 常见问题解答

## 支持的模块

### 基础模块（13 个）

1. **app** - 应用管理（11 APIs）
   - 启动应用、获取包名、打开设置等

2. **console** - 控制台（16 APIs）
   - 日志输出、调试信息、断言等

3. **device** - 设备信息（39 APIs）
   - 屏幕尺寸、亮度、音量、电量、内存等

4. **dialogs** - 对话框（9 APIs）
   - alert、confirm、input、select 等

5. **files** - 文件系统（24 APIs）
   - 文件读写、复制、移动、删除等

6. **globals** - 全局函数（17 APIs）
   - sleep、toast、剪贴板、随机数等

7. **http** - 网络请求（5 APIs）
   - GET、POST、JSON 请求等

8. **coordinatesBasedAutomation** - 坐标操作（6 APIs）
   - 点击、长按、滑动、手势等

9. **widgetsBasedAutomation** - 控件操作（28 APIs）
   - UiSelector、控件查找、点击、输入等

10. **keys** - 按键模拟（7 APIs）
    - 返回键、Home 键、音量键等

11. **timers** - 定时器（6 APIs）
    - setTimeout、setInterval 等

12. **storages** - 本地存储（2 APIs）
    - 数据持久化存储

13. **ui** - 用户界面（7 APIs）
    - XML 布局、控件、事件处理等

## 使用方法

### 1. 查询 API

```javascript
// 询问：如何启动微信？
// 回答：使用 app.launchApp()
app.launchApp('微信');
// 或使用包名
app.launch('com.tencent.mm');
```

### 2. 生成代码

```javascript
// 询问：写一个自动点击屏幕中心的脚本
click(device.width / 2, device.height / 2);
toast('已点击屏幕中心');
```

### 3. 调试建议

```javascript
// 询问：为什么控件找不到？
// 建议：
// 1. 确保已开启无障碍服务
// 2. 使用 auto.waitFor() 等待服务启动
// 3. 检查控件选择器是否正确
auto.waitFor();
var btn = text('确定').findOne(5000);
if (btn) {
    btn.click();
} else {
    console.error('未找到按钮');
}
```

## API 快速参考

### 应用管理 (app)

```javascript
app.launchApp('微信')              // 启动应用
app.launch('com.tencent.mm')      // 通过包名启动
app.getPackageName('微信')        // 获取包名
app.getAppName('com.tencent.mm')  // 获取应用名
app.openAppSetting(packageName)   // 打开应用设置
```

### 控件操作 (widgets)

```javascript
// 查找控件
text('确定').findOne()            // 查找文本
id('button').findOne()            // 查找 ID
className('Button').find()        // 查找类名
desc('描述').findOne()            // 查找描述

// 操作控件
widget.click()                    // 点击
widget.longClick()                // 长按
widget.setText('文本')            // 设置文本
widget.scrollForward()            // 向前滚动
```

### 坐标操作 (coordinates)

```javascript
click(x, y)                       // 点击坐标
longClick(x, y)                   // 长按坐标
swipe(x1, y1, x2, y2, duration)  // 滑动
press(x, y, duration)             // 按压
gesture(duration, [x1,y1], [x2,y2]) // 手势
```

### 设备信息 (device)

```javascript
device.width                      // 屏幕宽度
device.height                     // 屏幕高度
device.buildId                    // 系统版本
device.release                    // Android 版本
device.sdkInt                     // SDK 版本
device.getBattery()               // 电量百分比
device.isCharging()               // 是否充电中
```

### 文件操作 (files)

```javascript
files.read(path)                  // 读取文件
files.write(path, text)           // 写入文件
files.exists(path)                // 文件是否存在
files.copy(src, dest)             // 复制文件
files.remove(path)                // 删除文件
files.listDir(path)               // 列出目录
```

### 网络请求 (http)

```javascript
http.get(url)                     // GET 请求
http.post(url, data)              // POST 请求
http.postJson(url, json)          // POST JSON
http.postMultipart(url, files)    // 上传文件
```

### 对话框 (dialogs)

```javascript
dialogs.alert('标题', '内容')     // 提示框
dialogs.confirm('标题', '内容')   // 确认框
dialogs.input('标题', '默认值')   // 输入框
dialogs.select('标题', ['选项1']) // 选择框
```

### 全局函数 (globals)

```javascript
sleep(ms)                         // 暂停
toast('提示')                     // 显示提示
currentPackage()                  // 当前包名
currentActivity()                 // 当前活动
setClip('文本')                   // 设置剪贴板
getClip()                         // 获取剪贴板
random(min, max)                  // 随机数
```

## 最佳实践

### 1. 等待无障碍服务

```javascript
"auto";
auto.waitFor();  // 等待无障碍服务启动
```

### 2. 错误处理

```javascript
try {
    var widget = text('按钮').findOne(5000);
    if (widget) {
        widget.click();
    } else {
        console.error('未找到控件');
    }
} catch (e) {
    console.error('发生错误:', e);
}
```

### 3. 使用超时

```javascript
// 设置查找超时，避免无限等待
var widget = text('确定').findOne(5000);  // 5 秒超时
```

### 4. 释放资源

```javascript
// 使用完图片后释放
var img = captureScreen();
// ... 使用图片
img.recycle();
```

### 5. 避免频繁操作

```javascript
// 操作之间添加延迟
click(100, 200);
sleep(500);  // 等待 500ms
click(300, 400);
```

## 常见问题

### Q: 为什么脚本无法点击控件？
A: 确保已开启无障碍服务，使用 `auto.waitFor()` 等待服务启动。

### Q: 如何调试脚本？
A: 使用 `console.log()` 输出调试信息，或使用 `console.show()` 显示控制台。

### Q: 如何获取控件信息？
A: 使用布局分析工具查看控件的 text、id、className 等属性。

### Q: 脚本运行需要 root 吗？
A: 大部分功能不需要 root，但部分功能（如音量键模拟）需要 root 权限。

### Q: 如何提高脚本稳定性？
A:
1. 添加适当的延迟
2. 使用超时机制
3. 添加错误处理
4. 验证控件是否存在

## 文档数据源

本 Skill 基于 AutoX.js v6 官方文档（https://autoxjs.dayudada.com/v7/docs/rhino），包含完整的 API 定义、参数说明和示例代码。

## 版本信息

- Skill 版本: 1.0.0
- AutoX.js 版本: v6 (Rhino API, ES5 语法)
- 文档更新日期: 2026-03-17
- 总 API 数量: 177+
- 支持模块: 13 个核心模块

## 使用示例

### 示例 1: 自动打开微信并发送消息

```javascript
"auto";
auto.waitFor();

// 启动微信
app.launchApp('微信');
sleep(2000);

// 查找搜索按钮
var search = id('search').findOne(5000);
if (search) {
    search.click();
    sleep(1000);

    // 输入联系人名称
    setText('张三');
    sleep(1000);

    // 点击联系人
    text('张三').findOne().click();
    sleep(1000);

    // 输入消息
    setText('你好');
    sleep(500);

    // 发送
    text('发送').findOne().click();
}
```

### 示例 2: 屏幕截图并保存

```javascript
// 请求截图权限
if (!requestScreenCapture()) {
    toast('请求截图权限失败');
    exit();
}

// 截图
var img = captureScreen();

// 保存到文件
var path = '/sdcard/screenshot.png';
img.saveTo(path);
toast('截图已保存到: ' + path);

// 释放资源
img.recycle();
```

### 示例 3: 定时任务

```javascript
// 每隔 5 秒执行一次
setInterval(function() {
    var time = new Date().toLocaleTimeString();
    console.log('当前时间:', time);
    toast(time);
}, 5000);
```

## 注意事项

1. 部分功能需要无障碍服务权限
2. 截图功能需要截图权限
3. 部分功能需要 Android 7.0+ 或 root 权限
4. 使用前请阅读官方文档了解详细信息
5. 建议在测试环境中先验证脚本功能

## 相关资源

- 官方文档: https://autoxjs.dayudada.com/v7/docs/rhino
- GitHub: https://github.com/kkevsekk1/AutoX
- Neovim LSP 插件: /usr/software/repository/autoxjs/nvim-autoxjs-lsp
