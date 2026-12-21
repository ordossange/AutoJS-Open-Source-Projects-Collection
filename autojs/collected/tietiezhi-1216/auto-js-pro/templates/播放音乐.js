"ui";

// 引用 Auto.js 文件操作
let musicPath = files.path(`${files.cwd()}/test.mp3`);
log(musicPath)

// 创建 UI 布局
ui.layout(
    <vertical padding="16">
        <text text="音乐保活脚本" textSize="20sp" textColor="#000000" />
        <button id="startBtn" text="开始播放音乐" />
        <button id="stopBtn" text="停止播放音乐" />
        <text id="status" text="状态：未开始" textColor="gray" marginTop="10" />
    </vertical>
);

// 运行在 UI 线程后执行绑定事件
ui.startBtn.click(() => {
    if (!files.exists(musicPath)) {
        toastLog("未找到 test.mp3");
        return;
    }
    try {
        $media.playMusic(musicPath, 1, true); // 循环播放
        ui.status.setText("状态：播放中");
        toastLog("已开始播放音乐，循环保活中");
    } catch (e) {
        toastLog("播放失败：" + e);
    }
});

ui.stopBtn.click(() => {
    try {
        $media.stopMusic();
        ui.status.setText("状态：已停止");
        toastLog("已停止音乐");
    } catch (e) {
        toastLog("停止失败：" + e);
    }
});


setInterval(() => {
    log((media.getMusicCurrentPosition() / media.getMusicDuration() * 100).toFixed(2) + '%')
}, 1000);