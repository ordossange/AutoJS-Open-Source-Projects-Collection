// 如有进程在运行该脚本，将它们关闭
for (let eg of engines.all()) {
    if (eg.id !== engines.myEngine().id) eg.emit("closeFloaty");
}

(function () {
    // ========== 初始化车辆读写（依赖本机无线 adb） ==========
    const dexPath = files.path("./vehicle-infolib.dex");
    runtime.loadDex(dexPath);

    const initResult = Packages.me.guanming.vehicle.infolib.Vehicle.init(
        context,
        new Packages.me.guanming.vehicle.infolib.VehicleLogger((level, tag, msg, t) => log(`${level} ${tag} ${msg} ${t}`)),
        dexPath
    );
    if (!initResult.success) {
        log(initResult.message);
        return;
    }

    // ========== 设置仪表盘悬浮窗 ==========
    const {
        col1Source,
        row1Source,
        row2Source,
        row3Source,
        setupLoop
    } = require("./dataMonitor.js");

    const view = $ui.inflate(
        <horizontal>
                <vertical id="col1" w="auto" />
                <vertical margin="10 46 0 0">
                    <horizontal id="row1" />
                    <horizontal id="row2" />
                    <horizontal id="row3" marginTop="210" />
                </vertical>
            </horizontal>
    );

    function addCard(container, id, title) {
        container.addView($ui.inflate(`
            <card margin="1" cardCornerRadius="2dp" cardBackgroundColor="#30666666" cardElevation="0">
                <vertical margin="6 2">
                    <text text="${title}" color="darkgray" />
                    <text text="--" id="${id}" color="gray" />
                </vertical>
            </card>
        `, container));
    }

    for (let [id, title] of Object.entries(col1Source)) addCard(view.col1, id, title);
    for (let [id, title] of Object.entries(row1Source)) addCard(view.row1, id, title);
    for (let [id, title] of Object.entries(row2Source)) addCard(view.row2, id, title);
    for (let [id, title] of Object.entries(row3Source)) addCard(view.row3, id, title);

    const window = require("dashboardFloaty.js")(view, null, 10, 10);

    // ========== 设置主循环 ==========
    const loops = [];

    setupLoop(view, function(handler, intervalMs) {
        handler();
        loops.push(setInterval(handler, intervalMs));
    });

    // ========== 退出时关闭悬浮窗 ==========
    let closed = false;
    events.on("closeFloaty", function() {
        if (closed) return;
        closed = true;
        window.close();
        for (let i of loops) clearInterval(i);
    });
})();
