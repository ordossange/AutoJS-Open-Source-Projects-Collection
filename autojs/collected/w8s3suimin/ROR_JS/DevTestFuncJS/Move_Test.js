// =====================================================================
// 🎮 Move_Test.js - 方案三：單觸控手勢連續畫圓測試腳本 (專注極致流暢度)
// =====================================================================
// 💡 100% 獨立運行，不引用外部資源。
// 💡 專注於「方案三 (Scheme 3)」：單次多點連續手勢 (gesture)，在 Android 系統中只觸發一次按下與抬起。
// 💡 物理學核心發現（使用者實機測試結論）：
//    - 「手勢半徑大小」不影響實際跑步的半徑（因為搖桿拉過特定閾值即判定為滿速）。
//    - 「停留時間（滑動時間/速度）」會決定走的半徑！時間長（轉速慢）走小圓圈，時間短（轉速快）跑大圓圈。

console.clear();
log("=================================================================");
log("✨ [Move_Test] 啟動方案三專屬：絲滑連續畫圓測試 ✨");
log("=================================================================");

// 1. 設備座標與搖桿參數配置
var DESIGN_WIDTH = 900;
var DESIGN_HEIGHT = 1600;
var JOYSTICK_CENTER_X = 450; // 🎯 搖桿中心點設計 X 座標 (900x1600 基準)
var JOYSTICK_CENTER_Y = 800; // 🎯 搖桿中心點設計 Y 座標 (900x1600 基準)

// 2. 設備座標轉換 (帶安全兜底)
function getRealPoint(x, y) {
    var dw = device.width;
    var dh = device.height;
    if (!dw || isNaN(dw)) dw = 900;
    if (!dh || isNaN(dh)) dh = 1600;

    var realX, realY;
    if (dw > dh) {
        realX = Math.round(x / DESIGN_WIDTH * dh);
        realY = Math.round(y / DESIGN_HEIGHT * dw);
    } else {
        realX = Math.round(x / DESIGN_WIDTH * dw);
        realY = Math.round(y / DESIGN_HEIGHT * dh);
    }
    return { x: realX, y: realY };
}

// 3. 核心：單觸控手勢連續畫圓函數
function runCircleTest(radius, laps, duration, testName) {
    log("-----------------------------------------------------------------");
    log("🧪 測試項目: " + testName);
    log("👉 半徑 (Radius): " + radius + " 像素 | 圈數 (Laps): " + laps + " 圈 | 持續時間: " + duration + " ms");
    log("👉 請將角色置於開闊無障礙的地圖，5秒後手勢將自動啟動...");
    
    for (var wait = 5; wait > 0; wait--) {
        log("⏳ 倒數計時 " + wait + "...");
        sleep(1000);
    }

    var start = getRealPoint(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y);
    
    // 動態產生圓周路徑點
    var points = [];
    points.push([start.x, start.y]); // 起點：搖桿中心
    
    var segmentsPerLap = 24; // 每圈 24 等分，軌跡極致圓滑
    var totalSegments = segmentsPerLap * laps;
    
    for (var i = 0; i <= totalSegments; i++) {
        // angle 從 0 到 2*PI * laps
        var angle = (i / segmentsPerLap) * 2 * Math.PI;
        
        // 設計空間下的圓周點
        var cx = JOYSTICK_CENTER_X + Math.cos(angle) * radius;
        var cy = JOYSTICK_CENTER_Y + Math.sin(angle) * radius;
        
        var pt = getRealPoint(cx, cy);
        points.push([pt.x, pt.y]);
    }
    
    points.push([start.x, start.y]); // 終點：拉回中心點以優雅停止
    
    log("🏃 注入手勢中：共生成 " + points.length + " 個無縫軌跡點...");
    var t0 = Date.now();
    
    // 💡 採用 Auto.js 標準 gesture.apply 將軌跡陣列平攤傳入
    gesture.apply(null, [duration].concat(points));
    
    var elapsed = Date.now() - t0;
    log("⏱️ 手勢指令發送完畢，實際發送耗時: " + elapsed + " ms");
    log("🏁 測試結束。");
}

// 4. 執行測試流程
try {
    // ⚡ 測試一：快速旋轉（持續 3000 ms，走 2 圈，每圈 1.5 秒）
    // 👉 預期：因為旋轉速度快，角色轉向半徑受限，在遊戲中會跑出一個「大圓圈」
    runCircleTest(150, 2, 3000, "【方案三 - 2圈快速旋轉（跑大圓圈）】");
    
    log("☕ 等待 3 秒讓角色穩定後，進行下一個對比測試...");
    sleep(3000);
    
    // 🌸 測試二：慢速旋轉（持續 6000 ms，走 2 圈，每圈 3 秒，秒數大圓翻倍！）
    // 👉 預期：因為旋轉速度慢，角色轉向充裕，在遊戲中會走出一個緊湊的「小圓圈」
    runCircleTest(150, 2, 6000, "【方案三 - 2圈慢速旋轉（走小圓圈，秒數翻倍！）】");

    log("=========================================================");
    log("🏆 方案三 (Scheme 3) 流暢度測試完全結束！");
    log("💡 流暢度優化結論：");
    log("  1. 手指全程絕不離開螢幕，無任何中間點擊(tap)或抬指(up)。");
    log("  2. 在低解析度或特定設備上，完全不會出現方案四『點擊四下』的多點干擾。");
    log("  3. 秒數增加（旋轉速度變慢）會顯著收窄遊戲內圓周軌跡，實現完美的慢速小圓！");
    log("=========================================================");
} catch (e) {
    log("❌ 測試發生異常: " + e.message);
}
