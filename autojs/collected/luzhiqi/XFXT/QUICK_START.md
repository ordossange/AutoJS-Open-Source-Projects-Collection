# 快速开始指南 (Quick Start)

## 两分钟快速入门

### 步骤 1: 准备工作

```bash
# 最终项目位置:
c:\Users\Administrator\Desktop\香氛\香薰js\

# 包含文件:
- main.js              (应用主程序)
- project.json         (项目配置)
- res/                 (所有资源文件 - 14个PNG/JPG)
- README.md            (完整文档)
```

### 步骤 2: 选择生成 APK 的方法

#### 方法 A: 使用 Auto.js Pro (最简单)

1. 下载安装 Auto.js Pro
   - 官网: https://pro.autojs.org
   - 费用: ¥68 或 $9.99

2. 导入项目
   ```
   Auto.js Pro → 项目 → 导入
   选择: c:\Users\Administrator\Desktop\香氛\香薰js\
   ```

3. 打包 APK
   ```
   菜单 → 打包为 APK
   应用名称: 花影轻蝉智能车载香氛
   包名: com.maiqian.fragrance
   版本: 2.0.0
   点击 "生成 APK"
   ```

4. 获得 APK
   ```
   APK 文件自动保存到:
   /storage/emulated/0/AutoJs/apks/
   ```

#### 方法 B: 使用免费的 Auto.js (限制条件)

1. 安装免费版 Auto.js
2. 将 main.js 复制为项目
3. 可以直接运行，但无法直接打包成 APK
4. 需要付费 Pro 版才能生成独立 APK

#### 方法 C: 使用第三方编译工具 (高级)

```bash
# 需要 Node.js (版本 12+)

# 1. 全局安装编译工具
npm install -g autojs-scripts-compiler

# 2. 进入项目目录
cd c:\Users\Administrator\Desktop\香氛\香薰js\

# 3. 生成 APK
autojs-compile \
  --input . \
  --output ../carfragrance.apk \
  --name "花影轻蝉智能车载香氛" \
  --package "com.maiqian.fragrance" \
  --version "2.0.0" \
  --versionCode "2"

# 4. 输出文件
# APK 位置: c:\Users\Administrator\Desktop\香氛\carfragrance.apk
```

---

## 常见问题解答

### Q1: 我已经生成了 APK，现在如何安装？

**在 Android 手机上:**

方法 1 - 直接安装 (需要允许安装未知来源)
```
1. 将 APK 复制到手机
2. 打开文件管理器 → 找到 APK
3. 点击 → 选择"安装"
```

方法 2 - 使用 ADB 命令行
```bash
# 前提: 已安装 Android SDK Platform-Tools

adb connect 192.168.1.100  # 手机 IP (如果是网络连接)
adb install -r carfragrance.apk
```

方法 3 - 使用 Auto.js Pro 直接安装
```
Auto.js Pro → 项目 → 安装到设备
```

### Q2: 应用启动后找不到蓝牙设备怎么办？

**检查清单:**
- [ ] 蓝牙设备电源开启
- [ ] 手机蓝牙已打开 (设置 → 蓝牙)
- [ ] 设备名称包含: HXH, HF-, FRAGRANCE, MaiQian
- [ ] 距离设备 < 5 米
- [ ] 已授予位置和蓝牙权限

**调试步骤:**
```
1. 打开应用 → 查看日志区域
2. 查看是否出现设备名称
3. 如果日志显示 "Scan failed"
   → 手动点击 BLE 图标重试
   → 应用会最多重试 3 次
```

### Q3: APK 生成失败怎么办？

**可能原因:**
- Auto.js Pro 版本过旧 (需要更新)
- 项目结构不符合规范 (检查 project.json)
- res 文件夹权限问题

**解决方案:**
1. 更新 Auto.js Pro 到最新版本
2. 确保 project.json 格式正确 (JSON 格式检验)
3. 检查 res 文件夹是否包含所有资源

### Q4: 生成的 APK 可以分享给朋友吗？

**可以，但要注意:**
- ✅ APK 文件可以自由分享
- ✅ 朋友可以在任何 Android 手机上安装
- ✅ 应用完全离线运行，不需要网络
- ⚠️ 不同 Android 版本可能兼容性不同 (建议 6.0+)

### Q5: 如何修改应用名称、图标、版本号？

**编辑 project.json:**

```json
{
  "name": "你的应用名称",
  "versionName": "2.0.0",
  "versionCode": 2,
  "packageName": "com.example.myapp"
}
```

**添加应用图标 (可选):**
- 在 res/ 文件夹中放入 icon.png (512x512)
- 重新生成 APK 时会自动使用

---

## 工作流总结

```
┌─────────────────────────────┐
│  本地文件准备完成            │
│  (main.js + res/)            │
└──────────────┬──────────────┘
               │
       ┌───────┴────────┐
       ▼                ▼
  安装 Auto.js Pro   使用第三方工具
     (¥68)          (免费)
       │                │
       └────────┬───────┘
                ▼
         □ 导入项目
         □ 配置参数
         □ 生成 APK
                │
                ▼
         apk_filename.apk
                │
       ┌────────┴──────────┐
       ▼                   ▼
    复制到手机         传给朋友
       │                   │
       └────────┬──────────┘
                ▼
           安装 → 运行
```

---

## 技术细节 (Advanced)

### 项目配置说明

```json
{
  "name": "应用显示名称",
  "versionName": "用户可见版本 (如 2.0.0)",
  "versionCode": 2,  // 内部版本号 (必须是整数，每次递增)
  "packageName": "com.maiqian.fragrance",  // Java 包名 (唯一标识)
  "main": "main.js",  // 入口文件
  "permissions": [
    "android.permission.BLUETOOTH",
    "android.permission.BLUETOOTH_ADMIN",
    // Android 6 (API 23) 开始需要这两个权限
    "android.permission.ACCESS_FINE_LOCATION",
    "android.permission.ACCESS_COARSE_LOCATION"
  ]
}
```

### 文件大小预估

| 组件 | 大小 |
|-----|------|
| main.js | ~20 KB |
| res 文件夹 | ~230 KB |
| 运行时依赖 | ~5-10 MB |
| **生成的 APK** | **约 6-15 MB** |

### 生成的 APK 包含什么

```
APK 内部结构:
├── classes.dex              (编译后的代码)
├── resources.arsc           (资源表)
├── AndroidManifest.xml      (权限列表)
├── assets/
│   ├── main.js              (你的脚本)
│   └── res/                 (图片资源)
└── lib/                      (本地库)
```

---

## 下一步

1. **如果还没有 APK**: 按照上面的方法 A/B/C 选择一种生成
2. **如果已有 APK**: 安装到 Android 手机
3. **测试应用**: 打开应用 → 授予权限 → 连接蓝牙设备
4. **遇到问题**: 查看 README.md 中的故障排查部分

---

## 支持软件版本

- **Android**: 6.0 (API 23) 及以上
- **Auto.js**: Pro 版本 (打包用), 免费版支持直接运行
- **Node.js**: 12.0 及以上 (仅编译工具需要)

## 许可教程

本指南免费提供，仅供学习使用。
商业发布请联系原开发者获得许可。

---

**创建日期**: 2026-05-28  
**最后更新**: 2026-05-28
