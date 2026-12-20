# Auto.js 免费打包指南

## 一、准备工作

### 1. 下载必要软件

| 软件 | 版本 | 下载地址 |
|------|------|----------|
| Auto.js | 4.1.1 Alpha2 | GitHub Releases |
| 打包插件 | 配套版本 | 同上 |

### 2. 安装步骤

```
1. 安装 Auto.js 4.1.1 Alpha2 APK
2. 安装 Auto.js 打包插件 APK
3. 打开 Auto.js，授予必要权限
```

---

## 二、打包步骤

### 方法一：使用 build.js 脚本（推荐）

```
1. 将 yuanmeng_autojs 文件夹复制到手机存储
2. 打开 Auto.js
3. 找到并运行 build.js
4. 脚本会自动准备打包文件到 /sdcard/脚本/build/
5. 长按 main.js → 打包成应用
```

### 方法二：手动打包

```
1. 打开 Auto.js
2. 找到 yuanmeng_autojs/main.js
3. 长按文件 → 打包成应用
4. 填写应用信息：
   - 应用名称: 元梦之星助手
   - 包名: com.yuanmeng.auto
   - 版本: 1.0.0
5. 选择图标（可选）
6. 点击打包
7. 等待编译完成
8. 安装生成的 APK
```

---

## 三、打包配置

### 必需权限

```xml
<!-- 存储权限 - 读写配置和日志 -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"/>
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE"/>

<!-- 网络权限 - 检测网络状态 -->
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>

<!-- 悬浮窗权限 - 显示控制界面 -->
<uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW"/>
```

### 无障碍服务

打包后的应用需要开启无障碍服务才能正常运行：
- 设置 → 无障碍 → 元梦之星助手 → 开启

---

## 四、验证打包结果

### 1. 安装后运行 verify.js

```
1. 打开打包后的应用
2. 运行 verify.js 验证脚本
3. 检查所有项目是否通过
```

### 2. 验证清单

| 检查项 | 说明 |
|--------|------|
| 截图权限 | 运行时请求并授予 |
| 无障碍服务 | 手动开启 |
| 存储权限 | 自动请求 |
| 模块加载 | 所有 require 成功 |
| 图片资源 | assets/images 目录存在 |

---

## 五、常见问题

### Q1: 打包失败提示"找不到打包插件"
```
解决: 确保已安装配套版本的打包插件 APK
```

### Q2: 安装后闪退
```
解决:
1. 检查是否授予了所有权限
2. 运行 verify.js 查看具体错误
3. 查看 logcat 日志定位问题
```

### Q3: 截图权限无法获取
```
解决:
1. 手动到设置中授予截图权限
2. 部分 MIUI/ColorOS 需要额外授权
```

### Q4: 无障碍服务找不到应用
```
解决:
1. 先运行一次应用
2. 重启手机后再试
3. 检查应用是否被系统限制
```

---

## 六、打包优化建议

### 减小 APK 体积

```
1. 只包含必要的图片模板
2. 压缩 assets 目录中的图片
3. 移除未使用的模块
```

### 提高兼容性

```
1. 目标 SDK 设置为 28（Android 9）
2. 最低 SDK 设置为 21（Android 5.0）
3. 测试不同品牌手机
```

---

## 七、发布检查清单

- [ ] 所有模块测试通过
- [ ] verify.js 验证通过
- [ ] 至少测试 3 次完整流程
- [ ] 截图模板已准备完整
- [ ] 用户配置文件已创建
- [ ] 图标已设置
- [ ] 版本号已更新
