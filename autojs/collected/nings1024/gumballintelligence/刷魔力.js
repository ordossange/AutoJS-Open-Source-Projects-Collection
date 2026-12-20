// 申请悬浮窗权限
auto.waitFor();
requestScreenCapture(false);

var window = floaty.rawWindow(
    <frame gravity="center" bg="#CC000000">
        <vertical padding="8">
            <text id="timeText" textSize="16sp" text='〇' textColor="#FFFFFF" gravity="center"/>
        </vertical>
    </frame>
);

// 设置悬浮窗位置和大小
window.setPosition(device.width / 2 - 60, 100);
// window.setSize(120, 80);

// 变量初始化
var lastX, lastY;
var isMoving = false;
var interval = null;
// 触摸监听事件
window.timeText.setOnTouchListener(function(view, event) {
    switch(event.getAction()) {
        case event.ACTION_DOWN:
            lastX = event.getRawX();
            lastY = event.getRawY();
            isMoving = false;
            break;
        case event.ACTION_MOVE:
            var dx = event.getRawX() - lastX;
            var dy = event.getRawY() - lastY;
            
            // 只有移动一定距离才认为是拖动
            if (Math.abs(dx) > 5 || Math.abs(dy) > 5) {
                isMoving = true;
                window.setPosition(window.getX() + dx, window.getY() + dy);
                lastX = event.getRawX();
                lastY = event.getRawY();
            }
            break;
        case event.ACTION_UP:
            if (!isMoving) {
                // 如果不是移动，执行点击操作
              toast(window.getX() + "," + window.getY());
            }
            break;
    }
    return true;
});



// 设置退出按钮
setInterval(() => {}, 1000);

// 脚本结束时清理资源
events.on("exit", function() {
    if (interval) clearInterval(interval);
    window.close();
});








var control = floaty.rawWindow(
    <frame gravity="center">
        <vertical padding="8">
            <button  id="start" text="元素球"/>
        </vertical>
    </frame>
);



// 保持脚本运行
while(true) {
    sleep(1000);
}






