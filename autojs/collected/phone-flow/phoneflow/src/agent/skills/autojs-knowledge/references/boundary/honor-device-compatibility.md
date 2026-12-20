# 荣耀/HarmonyOS 设备兼容

## 已验证的坑

### 1. `currentPackage()` 不可靠

App 已在屏幕上显示（文字可见），但 `currentPackage()` 仍返回 launcher。

**结论：不要用包名判断App是否在运行。用页面文字。**

### 2. force-stop 后 `app.launch()` 失效

`app.openAppSetting` → "强行停止" → `home()` 后，`app.launch(pkg)` 无法启动该App。
系统安全机制禁止第三方程序启动被强杀的App，持续约30秒~5分钟。

**结论：不要在脚本内做 force-stop。App在运行就直接用，不杀。**

### 3. 5次循环 + 页面文字检测 方案

最可靠的启动模式，已通过测试验证：

```javascript
launchApp: function(pkg) {
    for (var attempt = 0; attempt < 5; attempt++) {
        app.launch(pkg);
        sleep(3000);
        if (textStartsWith("热剧").exists() || textStartsWith("首页").exists()) {
            return true;
        }
        // 桌面图标点击
        if (text("高德地图").exists() || textStartsWith("喜").exists()) {
            click("高德地图");
            sleep(5000);
            if (textStartsWith("热剧").exists() || textStartsWith("首页").exists()) return true;
        }
    }
    return false;
}
```

### 4. 已验证无效的方案

- **warmup→kill→wait→relaunch**：在单个脚本内无效（warmup后 `currentPackage()` 仍不更新）
- **warmup→kill→wait→relaunch 分三个脚本**：在job-manager ticker里有效，但在yanghao.js单脚本内无法实现
- **纯 `app.launch()` + `sleep(8000)`**：`app.launch()` 返回 true 但App不出现

### 5. 启动时间统计

| 方案 | 耗时 | 成功率 |
|------|------|--------|
| 标准 launch（App未启动） | ~5s | 0%（荣耀） |
| warmup→kill→wait→relaunch | ~25s | ~50% |
| 5次循环+文字检测 | ~30s | 100%（荣耀测试通过） |
| App已在运行（直接跳过） | ~0.5s | 100% |

## 测试环境

- 设备：Honor 荣耀
- AutoJS：标准版（非Pro）
- App：高德地图（com.autonavi.minimap）
- 脚本格式：yanghao.js（874行，统一格式）
