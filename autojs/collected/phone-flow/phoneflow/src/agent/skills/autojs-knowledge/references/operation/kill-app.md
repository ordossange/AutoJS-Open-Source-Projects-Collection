# 强制停止App（kill_app）

从 `kill_app.js` 提取，已验证于荣耀/HarmonyOS设备。

## ⚠️ 为什么只能用 openAppSetting（2026-08-10 实测确认）

AutoJS 标准版上其他关闭方式**全部不可用**，别浪费时间尝试：
- `app.forceStop("pkg")` → 抛异常（AppUtils 无此函数）
- `app.killAll()` → 抛异常（AppUtils 找不到函数 killAll）
- `Runtime.getRuntime().exec(["am","force-stop",pkg])` → ReferenceError: Runtime 未定义（JS 环境受限）
- `java.lang.Runtime.getRuntime().exec([...])` → 能执行（am:true）但**杀不干净**（probe-plane 根包名仍是原 app）

唯一可靠方式 = `app.openAppSetting(pkg)` + 点"强行停止"（见下方标准做法）。成功判据：probe-plane 根包名回到 `com.hihonor.android.launcher`（桌面），不要只看 submit 返回 completed。

## 标准做法

```javascript
// 只在当前包名匹配时才kill
var pkg = "com.autonavi.minimap";
if (currentPackage().indexOf(pkg) >= 0) {
    app.openAppSetting(pkg);
    sleep(1500);
    var fs = text("强行停止").findOne(3000);
    if (fs) {
        fs.click();
        sleep(1000);
        var cf = text("强行停止").findOne(2000);
        if (cf) { cf.click(); sleep(1000); }
    }
    home();
    sleep(1500);
}
console.log("KILL_DONE");
```

## 可靠启动（kill + launch 分两次提交）

kill和launch必须分两次提交，中间服务器端等5秒：

```
提交脚本A（kill）→ 服务器sleep(5) → 提交脚本B（launch+verify）
```

## 坑：荣耀/HarmonyOS 强杀后无法自动启动

**现象：** `app.openAppSetting()` + 强行停止后，`app.launch()` 返回 true 但 App 不出现。系统阻止第三方程序重新启动被强杀的 App。

**解决：** 让用户手动点桌面图标启动一次，之后恢复正常。或者先无脑发一次 `app.launch()`，等3秒，再杀，再等5秒，再启动（warmup唤醒系统）。

```javascript
// 脚本A: 无脑warmup
app.launch("com.autonavi.minimap");
// 脚本B: kill（如果包名匹配）
// 脚本C: launch + verify
```

## kill_app.js 完整逻辑

kill_app.js 处理多种场景：
- App已关闭 → 直接返回success
- App在前台 → openAppSetting → 强行停止 → home
- 找不到强行停止按钮 → 返回failed
