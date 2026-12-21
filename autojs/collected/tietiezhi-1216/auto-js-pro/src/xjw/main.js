/* 阻塞等待获取无障碍权限：访问后台进程和模拟点击 */
auto.waitFor();

/* 清空后台应用 */
const clearRecentApps = () => {
  recents();
  sleep(1000);
  const clearBtn = id("clearAnimView").findOne(5000);
  if (clearBtn) {
    clearBtn.click();
    sleep(1000);
    toastLog("已清空后台应用");
  }
};

/* 打开今日头条极速版 */
app.launch("com.ss.android.article.lite");
sleep(1000);

if (text("允许").exists()) {
  text("允许").click();
}

// /* 判断是否登录进行微信登录 */
// if (id("kp").text("未登录").exists()) {
//   id("kp").text("未登录").findOne().parent().click();
//   sleep(1000);
//   id("bww").text("立即登录").findOne().click();
//   sleep(1000);

//   /* 判断是否有手机号登录按钮 */
//   if (id("ahe").exists()) {
//     id("ahe").findOne().click();
//     sleep(1000);
//   }

//   /* 输入手机号 */
//   id("ahg").findOne().setText("19859662263");
//   sleep(1000);

//   id("e0q").findOne().click();

//   id("a2k").findOne().click();
// }

