// =====================================================================
// 🎮 MoveDistanceTest.js - 小地圖 1秒 位移距離與比例校準測試腳本
// =====================================================================
// 💡 100% 獨立運行，不引用外部元件。
// 💡 用於測量角色在不同地圖上，以虛擬搖桿全速移動 1 秒（1000ms）後，在小地圖上滑動的實際像素量。
// 💡 這可以精確回答您的疑問：不同地圖的小地圖縮放比例是否不同，並換算出專屬的 ms/px 物理係數！

console.clear();
log("===============================================================");
log("✨ [MoveDistanceTest] 啟動獨立版小地圖 1秒 移距與比例校準測試 ✨");
log("===============================================================");

// 1. 請求截圖權限
if (!requestScreenCapture(false)) {
    log("🚨 獲取螢幕截圖權限失敗！請手動重試或授予權限。");
    exit();
}

// 2. 獨立自適應解析度與縮放輔助模組 (100% 對齊生產環境基準 506.25x900 與 900x1600)
var DESIGN_WIDTH = 900;
var DESIGN_HEIGHT = 1600;
var SEARCH_WIDTH = 506;  // 找圖空間寬度 (對齊 506.25，Auto.js 取整)
var SEARCH_HEIGHT = 900; // 找圖空間高度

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

function getResizedScreen() {
    var raw = captureScreen();
    if (!raw) return null;
    // 將截圖縮放至對齊生產找圖的 506x900 解析度
    var resized = images.resize(raw, [SEARCH_WIDTH, SEARCH_HEIGHT]);
    raw.recycle(); // 及時釋放原圖，避免內存溢出
    return resized;
}

// 3. 虛擬搖桿與手勢配置 (100% 對齊生產參數)
var JOYSTICK_CENTER_X = 450;      // 搖桿中心點設計 X
var JOYSTICK_CENTER_Y = 800;      // 搖桿中心點設計 Y
var JOYSTICK_RADIUS = 150;        // 搖桿拖曳滑動半徑

// 方案三 (Scheme 3) 搖桿觸控手勢 (100ms快速滑動並長按鎖定)
function moveJoystick(targetX, targetY, duration) {
    var start = getRealPoint(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y);
    var end = getRealPoint(targetX, targetY);
    
    if (isNaN(start.x) || isNaN(start.y) || isNaN(end.x) || isNaN(end.y)) {
        log("🚨 [防崩潰] 座標包含 NaN，略過搖桿移動。");
        return;
    }
    
    var points = [];
    points.push([start.x, start.y]); // 起點：搖桿中心
    
    var swipeTime = 100; // 🎯 人類操作極速滑動到邊緣時間為 100ms
    if (duration <= swipeTime) {
        // 如果總時長小於等於快速滑動時間，直接滑到終點即可
        points.push([end.x, end.y]);
        gesture.apply(null, [duration].concat(points));
    } else {
        var dx = end.x - start.x;
        var dy = end.y - start.y;
        var D = Math.sqrt(dx * dx + dy * dy);
        if (D < 1.0) {
            // 距離極小，直接在終點長按
            points.push([end.x, end.y]);
            gesture.apply(null, [duration].concat(points));
            return;
        }
        
        // 💡 物理原理：Android 的 accessibility 手勢是以恆定速度走完 Path 總長度 L。
        // 為了讓手指在起初的 swipeTime (100ms) 內精確移過距離 D 抵達搖桿邊緣，
        // 我們需要滿足速度 v = D / swipeTime。
        // 故整個 duration 的總路徑長度必須為 L = v * duration = D * (duration / swipeTime)。
        // 這代表我們必須在終點額外耗費長度 L_hold = L - D = D * (duration / swipeTime - 1)。
        // 為了避免搖桿偏擺，我們沿著搖桿前進的徑向向量 (ux, uy) 朝外進行來回微幅擺動 (wiggle) 來消耗 L_hold。
        var L_hold = D * (duration / swipeTime - 1);
        var ux = dx / D;
        var uy = dy / D;
        
        points.push([end.x, end.y]); // 第二點：滑動終點 (恰好耗時 100ms 抵達)
        
        var wiggleSize = 2.0; // 預設微幅擺動大小為 2.0 像素
        var steps = Math.floor(L_hold / wiggleSize);
        var remainder = L_hold - steps * wiggleSize;
        
        // 限制最大步數，防止點數過多導致無障礙引擎延遲
        var maxSteps = 200;
        if (steps > maxSteps) {
            wiggleSize = L_hold / maxSteps;
            steps = maxSteps;
            remainder = 0;
        }
        
        // 沿著前進方向外側來回微幅擺動，確保方向鎖定且搖桿 100% 壓滿
        for (var i = 0; i < steps; i++) {
            var factor = (i % 2 === 0) ? wiggleSize : 0;
            points.push([end.x + factor * ux, end.y + factor * uy]);
        }
        
        if (remainder > 0) {
            var factor = (steps % 2 === 0) ? remainder : 0;
            points.push([end.x + factor * ux, end.y + factor * uy]);
        }
        
        // 💡 採用 Auto.js 標準 gesture.apply 發送 Scheme 3 連續單筆手勢 (阻塞執行緒直到結束)
        gesture.apply(null, [duration].concat(points));
    }
}

// 4. 準備測試
log("👉 請先手動將角色停留在「開闊、無怪物、無死角、地形特徵豐富」的地圖區域中...");
log("👉 5秒後手勢將自動啟動，角色將向【正東方 (右側)】全速奔跑 1 秒 (1000ms)...");

for (var wait = 5; wait > 0; wait--) {
    log("⏳ 倒數計時 " + wait + "...");
    sleep(1000);
}

try {
    // 📸 A. 擷取移動前的基準畫面
    var screen1 = getResizedScreen();
    if (!screen1) {
        throw new Error("無法獲取初始截圖！");
    }

    // ✂️ 在 506x900 找圖空間中小地圖的中心 (62, 57) 剪裁一塊 40x40 的地形特徵模板
    // 🎯 採用使用者發現的更明顯特徵位置 (初始位置 72, 26，尺寸 18*18)
    var tmplX = 72;
    var tmplY = 26;
    var tmplW = 18;
    var tmplH = 8;
    
    log("📸 擷取小地圖特徵模板中 (位置: " + tmplX + ", " + tmplY + " | 尺寸: " + tmplW + "x" + tmplH + ")...");
    var template = images.clip(screen1, tmplX, tmplY, tmplW, tmplH);
    
    // 保存特徵照片與初始畫面供確認
    var debugDir = "/mnt/windows/BstSharedFolder/SharedFolder/Debug_Distance/";
    files.ensureDir(debugDir);
    images.save(template, debugDir + "distance_template.png");
    images.save(screen1, debugDir + "screen1.png");
    log("💾 特徵照片已保存至: " + debugDir + "distance_template.png");
    log("💾 初始截圖已保存至: " + debugDir + "screen1.png");

    // 🏃 B. 全速向右 (東) 移動 1000ms
    var runAngle = 0; // 0弧度為正東 (右側)
    var rx = JOYSTICK_CENTER_X + Math.cos(runAngle) * JOYSTICK_RADIUS;
    var ry = JOYSTICK_CENTER_Y + Math.sin(runAngle) * JOYSTICK_RADIUS;
    
    log("🏃 啟動 Scheme 3 虛擬搖桿，向正東方全速奔跑 1000 ms...");
    var t0 = Date.now();
    moveJoystick(rx, ry, 1000);
    var tElapsed = Date.now() - t0;
    log("⏱️ 手勢發送完成，實際注入耗時: " + tElapsed + " ms");
    
    // ⏱️ 等待 600ms 以讓畫面與小地圖特徵完全靜止，消除運動模糊
    log("⏳ 等待 600ms 讓畫面與地圖更新穩定...");
    sleep(600);

    // 📸 C. 擷取移動後的比對畫面
    var screen2 = getResizedScreen();
    if (!screen2) {
        throw new Error("無法獲取移動後的截圖！");
    }
    
    // 保存移動後的截圖供確認
    images.save(screen2, debugDir + "screen2.png");
    log("💾 移動後截圖已保存至: " + debugDir + "screen2.png");

    // 🔍 D. 在小地圖完整範圍內 (X: 5~110, Y: 5~95) 進行漸進式門檻特徵比對
    log("🔍 比對地圖滾動特徵中 (搜尋區域: 5, 5, 105, 90)...");
    var match = null;
    var matchThresh = 0.75;
    for (var th = 0.90; th >= 0.40; th -= 0.05) {
        var tempMatch = images.findImage(screen2, template, {
            region: [5, 5, 105, 90], // 擴大搜尋區域，完整覆蓋小地圖 Y: 5~95，避免位移邊緣特徵漏接
            threshold: th
        });
        if (tempMatch) {
            match = tempMatch;
            matchThresh = th;
            log("✨ 【匹配成功】於門檻 " + th.toFixed(2) + " 找到特徵位置: (" + match.x + ", " + match.y + ")");
            break;
        } else {
            log("🔍 嘗試匹配門檻 " + th.toFixed(2) + " 失敗");
        }
    }

    if (match) {
        // 計算位移差值
        var dx = match.x - tmplX;
        var dy = match.y - tmplY;
        var dist = Math.sqrt(dx * dx + dy * dy);

        log("\n=======================================================");
        log("🎉 【物理校準成功】測試數據統計如下：");
        log("=======================================================");
        log("👉 移動方向: 正東方 (Right)");
        log("👉 匹配門檻: " + matchThresh.toFixed(2));
        log("👉 地圖特徵起始坐標: (" + tmplX + ", " + tmplY + ")");
        log("👉 地圖特徵新匹配坐標: (" + match.x + ", " + match.y + ")");
        log("👉 橫向滾動像素量 (dx): " + dx.toFixed(1) + " px");
        log("👉 縱向滾動像素量 (dy): " + dy.toFixed(1) + " px");
        log("👉 實際位移總量 (Minimap Distance): " + dist.toFixed(2) + " px");
        log("-------------------------------------------------------");
        log("🚀 在此張地圖中：");
        log("   1. 角色 1秒 (1000ms) 奔跑距離: " + dist.toFixed(2) + " 像素 (小地圖)");
        
        if (dist > 0) {
            var msPerPx = 1000 / dist;
            log("   2. 黃金物理比例換算率: " + msPerPx.toFixed(2) + " ms/px");
            log("   💡 說明: 代表人物在小地圖上位移 1像素，需要手勢壓住 " + msPerPx.toFixed(2) + " 毫秒。");
        } else {
            log("   ⚠️ 位移量為 0，可能是角色撞牆、阻擋或被卡住。");
        }
        log("=======================================================");
        log("💡 開發者提示：您可以前往不同地圖（如斐揚、吉芬、普隆德拉郊外）多次執行本測試，");
        log("   比對輸出之黃金物理比例，即可 100% 驗證該遊戲在不同場景下小地圖是否有不同縮放比例！");
        log("=======================================================");
    } else {
        log("❌ 【匹配失敗】找不到特徵！");
        log("🚨 原因可能為：");
        log("   1. 移動路線上有岩石、牆壁等阻擋，導致小地圖背景未正常滾動。");
        log("   2. 當前地圖小地圖區域有浮動元素（如隊友圖標、特效）覆蓋。");
        log("   3. 小地圖周圍特徵過於單一（全白或全黑）。");
        log("🛠️ 建議解決方案：請手動移動到「地圖特徵豐富的開闊大草原」重試本腳本。");
    }

    // ♻️ 資源回收，防止內存溢出 (OOM)
    if (screen1) screen1.recycle();
    if (screen2) screen2.recycle();
    if (template) template.recycle();

} catch (err) {
    log("❌ 測試發生異常錯誤: " + err.message);
}