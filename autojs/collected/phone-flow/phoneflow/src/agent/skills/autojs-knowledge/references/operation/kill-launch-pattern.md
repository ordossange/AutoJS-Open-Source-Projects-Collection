# 杀进程 + 启动模式（荣耀/HarmonyOS）

## 核心原则（2026-06-26更新）

### 原则1：不要 force stop

荣耀设备上 `app.openAppSetting` + "强行停止" 后，`app.launch()` 无法重启。
**不要在 OpenApp 或任何任务里杀进程。** 如果App已经在运行，直接导航回首页即可。

### 原则2：`currentPackage()` 不可靠

荣耀设备上App已在屏幕显示，但包名可能仍返回 launcher。
**判断App是否启动应该用页面文字**：`textStartsWith("热剧").exists()`

### 原则3：5次循环 + 页面文字验证

最可靠的启动模式：

```javascript
launchApp: function(pkg) {
    for (var attempt = 0; attempt < 5; attempt++) {
        app.launch(pkg);
        sleep(3000);
        if (textStartsWith("热剧").exists() || textStartsWith("首页").exists()) return true;
        // 如果回桌面，点图标
        if (text("高德地图").exists()) {
            click("高德地图"); sleep(5000);
            if (textStartsWith("热剧").exists()) return true;
        }
    }
    return false;
}
```

### 不要依赖

- `currentPackage()` 检测启动状态
- `app.launch()` 的返回值
- warmup→kill→wait→relaunch 单次尝试

## 旧模式（废弃）

以下模式已证明在荣耀设备不稳定，不再使用：

**模式A**（kill → 等 → launch）：被原则1取代（不要kill）
**模式B**（warmup → kill → 等 → relaunch）：被原则3取代（5次循环+页面文字）
