log("等待无障碍权限");
auto.waitFor();
log("获取无障碍权限成功");
auto.setMode("fast");

// if (!floaty.checkPermission()) {
//     // 没有悬浮窗权限，提示用户并跳转请求
//     log("等待悬浮窗权限");
//     alert("未获取到悬浮窗权限，请授权后重新启动本程序");
//     floaty.requestPermission();
//     exit();
// } else {
//     log("已有悬浮窗权限");
// }

// ---

var w = floaty.window(
        <frame gravity="center" bg="#5500ff00">
            <text id="wid">点击运行</text>
        </frame>
    );

w.setPosition(750, 600);
w.setAdjustEnabled(true);
w.exitOnClose();
toastLog("弹出悬浮窗");

let status = false;

w.wid.click(function () {
    if (status) {
        log("Stop")
        ui.run(function () {
            wth.interrupt();
            status = false;
            w.wid.setText("点击运行"); //设置按钮文本
        });
    } else {
        log("Start")
        ui.run(function () {
            wth = threads.start(function () {
                while (true) {
                    swipe(50, 1920, 50, 1500, 200);
                    sleep(1000);
                }
            });
            status = true;
            w.wid.setText("点击停止");
        });
    }
});

setInterval(() => { }, 1000);