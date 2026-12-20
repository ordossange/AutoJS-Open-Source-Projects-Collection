# 元梦之星 Auto.js 自动化脚本项目记录

**项目完成时间**: 2026-02-28
**项目类型**: 游戏自动化脚本 + Android APK打包

---

## 一、项目概述

### 项目目标
创建一个在手机端通过 Auto.js 4.x 运行的自动化脚本，用于腾讯游戏"元梦之星"的日常任务和资源收集，并打包成独立APK。

### 最终成果
- **脚本项目**: `yuanmeng_autojs/` (17个JS文件)
- **Android项目**: `yuanmeng_autojs/android-project/`
- **APK文件**: `yuanmeng-auto-v1.0.0-signed.apk` (4.8 MB)

---

## 二、项目结构

```
yuanmeng_autojs/
├── main.js                    # 主入口脚本
├── build.js                   # 打包准备脚本
├── verify.js                  # 安装验证脚本
├── user_config.example.json   # 用户配置示例
├── config/
│   ├── config.js              # 全局配置
│   └── game_config.js         # 游戏特定配置
├── lib/
│   ├── utils.js               # 工具函数
│   ├── logger.js              # 日志系统
│   ├── image_recognition.js   # 图像识别
│   └── gesture.js             # 手势操作
├── modules/
│   ├── game_launcher.js       # 启动游戏
│   ├── daily_sign.js          # 每日签到
│   ├── mail_collector.js      # 邮件领取
│   ├── task_center.js         # 任务中心
│   ├── activity.js            # 活动奖励
│   ├── resource_collector.js  # 资源收集
│   └── popup_handler.js       # 弹窗处理
├── assets/images/             # 截图模板目录
├── docs/                      # 文档
└── android-project/           # Android打包项目
    ├── app/
    │   ├── src/main/
    │   │   ├── java/com/yuanmeng/auto/
    │   │   │   ├── MainActivity.java
    │   │   │   └── AutoJsAccessibilityService.java
    │   │   ├── res/
    │   │   ├── assets/script/  # 脚本文件
    │   │   └── AndroidManifest.xml
    │   └── build.gradle
    ├── build.gradle
    ├── settings.gradle
    ├── build-apk-lowmem.ps1   # 低内存构建脚本
    ├── sign-apk.ps1           # 签名脚本
    └── sdk/                   # Android SDK
```

---

## 三、遇到的问题及解决方案

### 问题1: 代码测试和优化

| 问题 | 严重度 | 解决方案 |
|------|--------|----------|
| 截图缓存内存泄漏 | 严重 | 添加 `_recycleImage()` 方法释放旧图片 |
| 模板缓存不释放 | 严重 | 添加 `clearTemplateCache()` 和 `destroy()` |
| 坐标越界 | 中等 | 添加边界检查，限制在屏幕范围内 |
| 时间范围不支持跨午夜 | 中等 | 修改 `isInTimeRange()` 支持跨天判断 |
| 路径拼接产生双斜杠 | 轻微 | 添加 `_joinPath()` 统一处理 |
| Java版本不兼容 | 中等 | 将 `const` 改为 `var` 兼容Rhino引擎 |

**总计修复**: 23个问题

### 问题2: PC端APK打包环境配置

| 问题 | 解决方案 |
|------|----------|
| Java 8不兼容最新SDK | 下载安装JDK 17 (Microsoft Build) |
| SDK下载404 | 使用最新版本号 `13114758` |
| SDK下载速度慢 | 后台下载，同时准备其他配置 |
| cmdline-tools目录结构错误 | 创建 `cmdline-tools/latest/` 并移动文件 |
| sdkmanager内存不足 | 使用 `--no-daemon` 模式 |
| Gradle下载极慢 | **使用腾讯云镜像加速** |
| 缺少drawable资源 | 创建简单的ic_launcher图标 |
| APK未签名 | 创建debug keystore并使用apksigner签名 |

### 关键解决方案：Gradle镜像加速

修改 `gradle-wrapper.properties`:
```properties
distributionUrl=https\://mirrors.cloud.tencent.com/gradle/gradle-7.6.3-bin.zip
```

---

## 四、关键技术方案

### 4.1 图像识别优化
- **截图缓存**: 500ms内复用，避免重复截图
- **模板预加载**: 启动时加载所有模板到内存
- **批量查找**: `findImages()` 一次截图查找多个目标

### 4.2 手势操作优化
- **快速模式**: `fastMode` 开关，延迟减少3倍
- **边界保护**: 坐标自动限制在屏幕范围内
- **智能延迟**: 根据操作类型自动调整延迟

### 4.3 防检测策略
- 随机延迟: 200-500ms
- 随机偏移: ±3px
- 执行时间限制: 8:00-22:00

### 4.4 Android打包
- **构建工具**: Gradle 7.6.3 + Android SDK 33
- **最低SDK**: 21 (Android 5.0)
- **目标SDK**: 33 (Android 13)
- **JS引擎**: Rhino 1.7.14

---

## 五、构建脚本

### 低内存构建脚本 (build-apk-lowmem.ps1)
```powershell
# 关键配置
$env:JAVA_HOME = "项目路径\jdk17\PFiles64\Microsoft\jdk-17.0.13.11-hotspot"
$env:ANDROID_HOME = "项目路径\sdk"
$env:GRADLE_OPTS = "-Xmx512m -XX:MaxMetaspaceSize=256m"

# 使用no-daemon模式避免内存问题
.\gradlew.bat assembleRelease --no-daemon --offline
```

### 签名脚本 (sign-apk.ps1)
```powershell
# 创建debug keystore
keytool -genkey -v -keystore debug.keystore -alias debug -keyalg RSA -keysize 2048 -validity 10000 -storepass android -keypass android

# 签名APK
apksigner sign --ks debug.keystore --ks-pass pass:android --key-pass pass:android --out app-signed.apk app-unsigned.apk
```

---

## 六、后续使用

### 重新构建APK
```powershell
cd F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project
powershell -ExecutionPolicy Bypass -File .\build-apk-lowmem.ps1
powershell -ExecutionPolicy Bypass -File .\sign-apk.ps1
```

### 安装APK
```bash
adb install yuanmeng-auto-v1.0.0-signed.apk
```

### 准备截图模板
1. 在游戏中截取按钮/图标
2. 裁剪为最小范围
3. 放入 `assets/images/` 对应目录

---

## 七、项目文件位置

| 类型 | 路径 |
|------|------|
| 脚本项目 | `F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\` |
| Android项目 | `F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\` |
| APK输出 | `android-project\app\build\outputs\apk\release\` |
| 测试报告 | `docs\TEST_REPORT.md` |
| 打包指南 | `docs\PACKAGE_GUIDE.md` |

---

## 八、经验总结

### 成功因素
1. **团队并行测试**: 6个测试任务并行执行，快速发现和修复问题
2. **Leader统筹**: 遇到阻塞时引入Leader决策，切换方案
3. **镜像加速**: 使用国内镜像大幅提升下载速度
4. **低内存构建**: `--no-daemon` 模式解决内存不足问题

### 教训
1. PC端打包环境配置复杂，需提前准备JDK 17和Android SDK
2. 网络下载是主要瓶颈，应优先考虑镜像源
3. 手机端打包更简单，适合快速验证

---

## 九、APK运行修复 (2026-02-28)

### 问题
APK在手机上安装后执行脚本无反应，原因是独立APK缺少Auto.js运行时API。

### 解决方案
在 `MainActivity.java` 中实现完整的Auto.js API适配层：

| API模块 | 实现内容 |
|---------|----------|
| `auto` | 无障碍服务封装，提供`waitFor()`方法 |
| `device` | 设备信息：width/height/brand/model/sdkInt |
| `engines` | 脚本引擎，cwd()返回`/assets/script` |
| `console` | 日志输出系统 |
| `toast/exit` | 提示和退出功能 |
| `events` | 事件监听系统（简化实现） |
| `images` | 图像处理API（findColor/findImage/captureScreen等） |
| `files` | 文件操作（read/write/exists/listDir等） |
| `require` | 模块加载器（从assets目录加载JS模块） |

### 关键实现
```java
// Rhino API注入示例
ScriptableObject.defineClass(scope, AutoObject.class);
ScriptableObject.defineClass(scope, DeviceObject.class);
// ... 其他API

// 模块加载器
private Object requireModule(String moduleId) {
    String path = "/assets/script/" + moduleId.replace(".", "/") + ".js";
    // 从assets读取并执行
}
```

### 签名APK位置
```
android-project/app/build/outputs/apk/release/yuanmeng-auto-v1.0.0-signed.apk
```

---

## 十、后续计划

### 短期优化
| 优先级 | 任务 | 状态 |
|--------|------|------|
| P0 | 收集游戏截图模板 | 待用户 |
| P0 | 真机测试APK功能 | 待验证 |
| P1 | 完善images API（当前为简化实现） | 待开发 |
| P1 | 添加脚本更新机制 | 待开发 |

### 中期目标
- [ ] 增加更多游戏功能模块（自动对战、自动副本等）
- [ ] 优化图像识别精度
- [ ] 添加脚本配置UI界面
- [ ] 实现脚本日志查看功能

### 长期方向
- [ ] 接入云端配置同步
- [ ] 多账号支持
- [ ] 脚本热更新机制
- [ ] 兼容更多Android版本

### 已知限制
1. 图像识别API为简化实现，复杂场景可能需要增强
2. 无障碍服务需用户手动授权
3. 截图权限需首次运行时授予
4. 部分设备可能需要适配分辨率

---

**记录人**: Claude Code
**日期**: 2026-02-28
**最后更新**: 2026-02-28 (APK修复 + 后续计划)
