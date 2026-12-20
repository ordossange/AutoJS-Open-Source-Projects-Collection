const PKG = "com.xingin.xhs"; // 小红书包名（示例）

// 1️⃣ 打开应用设置页
app.openAppSetting(PKG);
sleep(1500);

// 2️⃣ 点击「结束运行 / 强行停止」
let btn = textMatches(/(结束运行|强行停止)/).findOne(3000);
if (btn) {
  btn.click();
  sleep(1000);
}

// 3️⃣ 返回桌面
back();
sleep(500);

// 4️⃣ 重新启动应用
app.launchPackage(PKG);
