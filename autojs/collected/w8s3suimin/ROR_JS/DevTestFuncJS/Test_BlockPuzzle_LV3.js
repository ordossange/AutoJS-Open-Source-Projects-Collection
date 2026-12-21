/**
 * 積木大作戰 (Block Puzzle) - 全難度通用自動解題測試腳本 (LV.1 ~ LV.3 整合版)
 * 
 * 核心特性:
 * 1. 支援 LV.1 (5*4)、LV.2 (5*6)、LV.3 (5*8) 底板，隨選即測
 * 2. 幾何逆推模型：生成中心精確錨定在 (1152, 486)，旋轉/鏡像中心恆定，以方塊半徑逆推抓取起始點
 * 3. 擬人平滑拖曳 (SwipeEx)：採用 gesture.apply 平攤軌跡，首尾均加入停頓點，避免丟失選取或位移偏差
 * 4. 雙向滑動抽屜模板找圖：自動翻頁與點選零件
 * 
 * 執行前準備:
 * 1. 於遊戲內切換至對應等級之底板
 * 2. 勾選左下角「自動選擇上次提交的底板類型和倍率」
 * 3. 修改下方 CURRENT_LEVEL (1, 2, 或 3)，啟動腳本即可自動連續測試
 */

// ==========================================
// ⚙️ 測試等級與輪數設定 (直接修改此處即可)
// ==========================================
var CURRENT_LEVEL = 2;  // 選擇測試難度: 1 (5*4), 2 (5*6), 3 (5*8)
var ROUNDS_TO_RUN = 10;  // 每級欲連續測試的組數 (資料庫預載 10 組，可填 1 ~ 10)

// ==========================================
// 1. 初始化與環境設定
// ==========================================
console.log("=== 積木大作戰 全等級整合測試啟動 (當前等級: LV." + CURRENT_LEVEL + ") ===");

// 依規範使用 true 要求橫屏截圖授權
if (!requestScreenCapture(true)) {
    console.error("請在螢幕上點擊『立即開始』以允許截圖");
    exit();
}

// 取得當前設備解析度 (橫屏)
var actualW = Math.max(device.width, device.height);
var actualH = Math.min(device.width, device.height);
console.log("設備實際解析度: " + actualW + " x " + actualH);

// 座標換算常數 (設計基準 1600 x 900)
var BASE_W = 1600;
var BASE_H = 900;
var scaleX = actualW / BASE_W;
var scaleY = actualH / BASE_H;

function toDevX(x) { return Math.round(x * scaleX); }
function toDevY(y) { return Math.round(y * scaleY); }
function devClick(x, y) { click(toDevX(x), toDevY(y)); }

// 仿真擬人貝塞爾平滑滑動 (SwipeEx)
// 結合 Ease-in-out S 型緩動與密集路徑點，精確模擬真人手指觸控軌跡
function swipeEx(x1, y1, x2, y2, duration) {
    duration = duration || 850;
    var p1x = toDevX(x1), p1y = toDevY(y1);
    var p2x = toDevX(x2), p2y = toDevY(y2);

    var dx = p2x - p1x;
    var dy = p2y - p1y;

    // 控制點微調 (模擬手腕微弧度位移)
    var cx1 = p1x + dx * 0.2;
    var cy1 = p1y + dy * 0.2;
    var cx2 = p1x + dx * 0.8;
    var cy2 = p1y + dy * 0.8;

    var points = [];
    var steps = 25;

    // 前段起始按壓停留 (確保遊戲 EventSystem 確實捕捉到選取積木)
    points.push([p1x, p1y]);
    points.push([p1x, p1y]);

    for (var i = 0; i <= steps; i++) {
        var t = i / steps;
        // Ease-in-out S 型曲線：前段慢(抓牢)、中段穩(平滑位移)、後段慢(吸附格位)
        var easeT = t < 0.5 ? 2 * t * t : -1 + (4 - 2 * t) * t;
        var u = 1 - easeT;
        var x = u * u * u * p1x + 3 * u * u * easeT * cx1 + 3 * u * easeT * easeT * cx2 + easeT * easeT * easeT * p2x;
        var y = u * u * u * p1y + 3 * u * u * easeT * cy1 + 3 * u * easeT * easeT * cy2 + easeT * easeT * easeT * p2y;
        points.push([Math.round(x), Math.round(y)]);
    }

    // 後段到達目標格位停留 (確保積木正確吸附至底板網格)
    points.push([p2x, p2y]);
    points.push([p2x, p2y]);

    gesture.apply(null, [duration].concat(points));
}

function devDrag(x1, y1, x2, y2) {
    swipeEx(x1, y1, x2, y2, 850);
}

function devSwipe(x1, y1, x2, y2, dur) {
    dur = dur || 450;
    swipe(toDevX(x1), toDevY(y1), toDevX(x2), toDevY(y2), dur);
}

// ==========================================
// 2. UI 按鈕與幾何網格常數 (1600 x 900)
// ==========================================
var BTN_CCW = { x: 945, y: 805 };      // ↩️ 向左旋轉
var BTN_CW = { x: 1125, y: 805 };     // ↪️ 向右旋轉
var BTN_FLIP = { x: 1300, y: 805 };   // ⇄ 鏡像
var BTN_LOCK = { x: 1500, y: 805 };   // ✔️ 放入/鎖定
var BTN_SUBMIT = { x: 1325, y: 800 }; // 提交按鈕
var BTN_RESET = { x: 915, y: 800 };   // 重置按鈕
var BTN_POPUP_CLOSE = { x: 1590, y: 890 }; // 結算彈窗右下角安全點擊
var BTN_SUBMIT_CONFIRM = { x: 1081, y: 680 }; // 重複方案提示「確定」按鈕

// 底板切換座標 (1600 x 900 空間)
var BTN_BOARD_SWITCH = { x: 1467, y: 140 };
var BOARD_LV_BUTTONS = {
    1: { x: 422, y: 365 },
    2: { x: 776, y: 372 },
    3: { x: 1147, y: 367 }
};
var BOARD_MINUS_BUTTONS = {
    1: { x: 321, y: 526 },
    2: { x: 671, y: 526 },
    3: { x: 1053, y: 526 }
};
var BTN_BOARD_CONFIRM = { x: 995, y: 720 };

// 抽屜精確翻頁手勢
var DRAWER_PAGE1_TO_2 = { x1: 626, y1: 731, x2: 626, y2: 620 };
var DRAWER_PAGE2_TO_1 = { x1: 626, y1: 620, x2: 626, y2: 731 };

// 零件生成中心永遠精確錨定在 (1152, 486)
var SPAWN_CENTER_X = 1152;
var SPAWN_CENTER_Y = 486;

// 各等級底板設定 (單元格 75px，網格基準對齊)
var LEVEL_CONFIGS = {
    1: {
        name: "LV.1 (5*4)",
        rows: 5,
        cols: 4,
        pieceCount: 4,
        gridCol0: 1009,
        gridRow0: 294,
        step: 75
    },
    2: {
        name: "LV.2 (5*6)",
        rows: 5,
        cols: 6,
        pieceCount: 6,
        gridCol0: 934,
        gridRow0: 294,
        step: 75
    },
    3: {
        name: "LV.3 (5*8)",
        rows: 5,
        cols: 8,
        pieceCount: 8,
        gridCol0: 859,
        gridRow0: 294,
        step: 75
    }
};

// 幾何逆推模型：計算選定實心方塊與目標網格的絕對螢幕座標
function getTaskCoords(task, cfg) {
    var grabX = Math.round(SPAWN_CENTER_X + (task.bestCol + 0.5 - task.w / 2.0) * cfg.step);
    var grabY = Math.round(SPAWN_CENTER_Y + (task.bestRow + 0.5 - task.h / 2.0) * cfg.step);

    var targetX = Math.round(cfg.gridCol0 + (task.targetCol + task.bestCol) * cfg.step);
    var targetY = Math.round(cfg.gridRow0 + (task.targetRow + task.bestRow) * cfg.step);

    return {
        grabX: grabX,
        grabY: grabY,
        targetX: targetX,
        targetY: targetY
    };
}

// ==========================================
// 3. LV.1 ~ LV.3 解答資料庫 (每級各預載 10 組)
// ==========================================
var PUZZLE_DATABASE = {
    "1": [
        {
            "index": 1,
            "solution": "IPPPIFPPIFFFIUFUIUUU",
            "tasks": [
                {
                    "name": "I",
                    "cw": 1,
                    "flip": false,
                    "w": 1,
                    "h": 5,
                    "bestRow": 2,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 2,
            "solution": "IPPPIPPFIFFFIUFUIUUU",
            "tasks": [
                {
                    "name": "I",
                    "cw": 1,
                    "flip": false,
                    "w": 1,
                    "h": 5,
                    "bestRow": 2,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 3,
            "solution": "FFUULFFULFUULPPPLLPP",
            "tasks": [
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 4,
            "solution": "FFLLYFFLYFTLYYTLYTTT",
            "tasks": [
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "Y",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 5,
            "solution": "FFUUVFFUVFUUVVVLLLLL",
            "tasks": [
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 0,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 6,
            "solution": "FVVVFFFVUFUVUUULLLLL",
            "tasks": [
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 0,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 7,
            "solution": "LLLLLFUUFFFUFYUUYYYY",
            "tasks": [
                {
                    "name": "L",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "Y",
                    "cw": 2,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 8,
            "solution": "LLLLLFFYFFYYUFUYUUUY",
            "tasks": [
                {
                    "name": "L",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "Y",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 9,
            "solution": "LUUULUFULFFFLLYFYYYY",
            "tasks": [
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 1,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "Y",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 10,
            "solution": "FFUUYFFUYFUUYYPPYPPP",
            "tasks": [
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "Y",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 1
                }
            ]
        }
    ],
    "2": [
        {
            "index": 1,
            "solution": "FIIIIIFFFPPLTFPPPLTTTNNLTNNNLL",
            "tasks": [
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 4
                },
                {
                    "name": "T",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 0,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 3,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 2,
            "solution": "IIIIITLNFTTTLNFFFTLNNFPPLLNPPP",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 3
                },
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 3,
            "solution": "IIIIITLNNTTTLFNNNTLFFFPPLLFPPP",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 3
                },
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 0,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 1
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 4,
            "solution": "FNNNLLFFFNNLTFPPPLTTTPPLTIIIII",
            "tasks": [
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 1
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "T",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 2
                },
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 4,
                    "targetCol": 1
                }
            ]
        },
        {
            "index": 5,
            "solution": "IIIIILFFPPPLVFFPPLVFNNLLVVVNNN",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 0,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 2
                }
            ]
        },
        {
            "index": 6,
            "solution": "IIIIILFFLLLLVFFNNNVFNNPPVVVPPP",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 0,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 2
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 7,
            "solution": "IIIIILFFLLLLVFFPPPVFNNPPVVVNNN",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "L",
                    "cw": 0,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 2
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "N",
                    "cw": 0,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 2
                }
            ]
        },
        {
            "index": 8,
            "solution": "IIIIINLPPPNNLFPPNVLFFFNVLLFVVV",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 1,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": true,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 1
                },
                {
                    "name": "V",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 2,
                    "targetRow": 2,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 9,
            "solution": "IIIIINLPPPNNLPPFNVLFFFNVLLFVVV",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 1,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "L",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "F",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 1
                },
                {
                    "name": "V",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 2,
                    "targetRow": 2,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 10,
            "solution": "IIIIINLLLLNNPPFLNVPPFFNVPFFVVV",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 1,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "L",
                    "cw": 2,
                    "flip": false,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 2,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 1
                },
                {
                    "name": "V",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 2,
                    "targetRow": 2,
                    "targetCol": 3
                }
            ]
        }
    ],
    "3": [
        {
            "index": 1,
            "solution": "IIIIINNNVVVPNNLLVTPPFUULVTPPFFULTTTFFUUL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "V",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 2,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 5
                }
            ]
        },
        {
            "index": 2,
            "solution": "IIIIINNNVVVFNNLLVTFFFUULVTFPPPULTTTPPUUL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "V",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 5
                },
                {
                    "name": "P",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 3,
            "solution": "IIIIINNNVVVTNNLLVTTTFUULVPPTFFULPPPFFUUL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "V",
                    "cw": 1,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "F",
                    "cw": 2,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 5
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 4,
            "solution": "IIIIINNNFFUUNNLLVFFUTPPLVFUUTPPLVVVTTTPL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 5
                }
            ]
        },
        {
            "index": 5,
            "solution": "IIIIINNNFFUUNNPLVFFUTPPLVFUUTPPLVVVTTTLL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 5
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 6,
            "solution": "IIIIINNNFFUUNNTLVFFUTTTLVFUUPPTLVVVPPPLL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "T",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 4
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 7,
            "solution": "IIIIINNNFVVVNNLLFFFVTPPLUFUVTPPLUUUTTTPL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 5
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 8,
            "solution": "IIIIINNNFVVVNNPLFFFVTPPLUFUVTPPLUUUTTTLL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 5
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "T",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                }
            ]
        },
        {
            "index": 9,
            "solution": "IIIIINNNFVVVNNTLFFFVTTTLUFUVPPTLUUUPPPLL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "F",
                    "cw": 3,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "V",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 1
                },
                {
                    "name": "T",
                    "cw": 3,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 4
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "U",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 3,
                    "targetCol": 3
                }
            ]
        },
        {
            "index": 10,
            "solution": "IIIIINNNTTTPNNLLVTPPFUULVTPPFFULVVVFFUUL",
            "tasks": [
                {
                    "name": "I",
                    "cw": 0,
                    "flip": false,
                    "w": 5,
                    "h": 1,
                    "bestRow": 0,
                    "bestCol": 2,
                    "targetRow": 0,
                    "targetCol": 0
                },
                {
                    "name": "N",
                    "cw": 2,
                    "flip": true,
                    "w": 4,
                    "h": 2,
                    "bestRow": 0,
                    "bestCol": 1,
                    "targetRow": 0,
                    "targetCol": 4
                },
                {
                    "name": "T",
                    "cw": 2,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 0
                },
                {
                    "name": "P",
                    "cw": 1,
                    "flip": true,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 1,
                    "targetCol": 2
                },
                {
                    "name": "L",
                    "cw": 3,
                    "flip": true,
                    "w": 2,
                    "h": 4,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 1,
                    "targetCol": 6
                },
                {
                    "name": "V",
                    "cw": 0,
                    "flip": false,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 0,
                    "targetRow": 2,
                    "targetCol": 0
                },
                {
                    "name": "F",
                    "cw": 2,
                    "flip": true,
                    "w": 3,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 3
                },
                {
                    "name": "U",
                    "cw": 3,
                    "flip": false,
                    "w": 2,
                    "h": 3,
                    "bestRow": 1,
                    "bestCol": 1,
                    "targetRow": 2,
                    "targetCol": 5
                }
            ]
        }
    ]
};

// ==========================================
// 4. 零件模板找圖函數 (雙向翻頁搜尋)
// ==========================================
function findAndClickPieceInDrawer(pieceName) {
    console.log("尋找抽屜零件: " + pieceName);
    var tplPath = files.path("./App/Images/puzzle_" + pieceName + ".png");
    if (!files.exists(tplPath)) {
        console.error("找不到模板檔案: " + tplPath);
        return false;
    }
    
    var tpl = images.read(tplPath);
    if (!tpl) {
        console.error("無法讀取模板: " + tplPath);
        return false;
    }

    var found = false;

    // 搜尋順序：當前頁 -> 翻到第 1 頁 -> 翻到第 2 頁
    for (var attempt = 0; attempt < 3; attempt++) {
        var screen = captureScreen();
        var screen960 = images.resize(screen, [960, 540]);
        screen.recycle();

        var p = images.findImage(screen960, tpl, {
            threshold: 0.80
        });

        screen960.recycle();

        if (p) {
            console.log("找到零件 " + pieceName + " (960x540: " + p.x + ", " + p.y + ")");
            var cX = (p.x + tpl.getWidth() / 2) / 0.6;
            var cY = (p.y + tpl.getHeight() / 2) / 0.6;
            devClick(cX, cY);
            found = true;
            break;
        } else {
            if (attempt === 0) {
                console.log("當前畫面未找到，翻回第 1 頁...");
                devSwipe(DRAWER_PAGE2_TO_1.x1, DRAWER_PAGE2_TO_1.y1, DRAWER_PAGE2_TO_1.x2, DRAWER_PAGE2_TO_1.y2, 250);
                sleep(250);
            } else if (attempt === 1) {
                console.log("第 1 頁未找到，翻到第 2 頁...");
                devSwipe(DRAWER_PAGE1_TO_2.x1, DRAWER_PAGE1_TO_2.y1, DRAWER_PAGE1_TO_2.x2, DRAWER_PAGE1_TO_2.y2, 250);
                sleep(250);
            }
        }
    }

    tpl.recycle();
    return found;
}

// ==========================================
// 5. 單局解答執行流程
// ==========================================
function solveOneRound(roundData, cfg, totalRounds) {
    console.log("\n==========================================");
    console.log(">>> 開始解 " + cfg.name + " 第 " + roundData.index + " / " + totalRounds + " 組解答 <<<");
    console.log("解答盤面: " + roundData.solution);
    console.log("==========================================");

    // 每輪開始前，確保抽屜先拉回第 1 頁
    devSwipe(DRAWER_PAGE2_TO_1.x1, DRAWER_PAGE2_TO_1.y1, DRAWER_PAGE2_TO_1.x2, DRAWER_PAGE2_TO_1.y2, 250);
    sleep(250);

    var tasks = roundData.tasks;
    for (var i = 0; i < tasks.length; i++) {
        var task = tasks[i];
        console.log("\n[零件 " + (i + 1) + "/" + tasks.length + "] 放置零件: " + task.name);

        // 1. 從抽屜選取零件
        var ok = findAndClickPieceInDrawer(task.name);
        if (!ok) {
            console.error("無法在抽屜中找到零件 " + task.name + "，終止！");
            return false;
        }
        sleep(800);

        // 2. 姿態調整：鏡像翻轉
        if (task.flip) {
            console.log("執行鏡像翻轉...");
            devClick(BTN_FLIP.x, BTN_FLIP.y);
            sleep(400);
        }

        // 3. 姿態調整：向右旋轉
        if (task.cw > 0) {
            console.log("執行向右旋轉 " + task.cw + " 次...");
            for (var r = 0; r < task.cw; r++) {
                devClick(BTN_CW.x, BTN_CW.y);
                sleep(350);
            }
        }
        sleep(350);

        // 4. 精確抓取實心方塊並拖曳至目標格位
        var coords = getTaskCoords(task, cfg);
        var dist = Math.sqrt(Math.pow(coords.targetX - coords.grabX, 2) + Math.pow(coords.targetY - coords.grabY, 2));

        if (dist > 15) {
            console.log("抓取方塊 (" + task.bestRow + "," + task.bestCol + ") [" + coords.grabX + "," + coords.grabY + "] -> 拖曳至 [" + coords.targetX + "," + coords.targetY + "] (位移: " + Math.round(dist) + "px)");
            devDrag(coords.grabX, coords.grabY, coords.targetX, coords.targetY);
            sleep(550);
        } else {
            console.log("零件已在目標位置，不需位移");
            sleep(200);
        }

        // 5. 鎖定零件 (放入目前位置)
        console.log("鎖定零件放入目前位置...");
        devClick(BTN_LOCK.x, BTN_LOCK.y);
        sleep(650);
    }

    console.log("\n🎉 第 " + roundData.index + " 組所有 " + tasks.length + " 塊零件放置完成！");
    sleep(800);

    // 6. 點擊提交按鈕
    console.log("點擊提交 (1325, 800)...");
    devClick(BTN_SUBMIT.x, BTN_SUBMIT.y);
    sleep(600);

    // 檢查是否跳出「本次所使用的方案已有記錄，是否仍要提交？」異常提示視窗
    checkAndConfirmDuplicateDialog();

    // 7. 等待結算與關閉彈窗
    console.log("等待 5 秒結算動畫...");
    sleep(5000);

    console.log("點擊右下角安全點關閉結算彈窗...");
    devClick(BTN_POPUP_CLOSE.x, BTN_POPUP_CLOSE.y);
    sleep(1500); // 留出時間讓遊戲重回空白新盤面

    return true;
}

// ==========================================
// 提交後異常視窗檢測 (已有記錄提示視窗)
// ==========================================
function checkAndConfirmDuplicateDialog() {
    var region = [524, 372, 30, 70];
    var firstColor = "#5FAFFF";
    var points = [
        [-35, 0, "#57B3F9"],
        [157, 2, "#59B0F8"],
        [85, -36, "#F4F6F7"]
    ];

    for (var attempt = 0; attempt < 3; attempt++) {
        var screen = captureScreen();
        if (!screen) {
            sleep(300);
            continue;
        }

        var rawW = screen.getWidth();
        var rawH = screen.getHeight();
        var landscapeScreen = screen;
        var needRecycleRotated = false;
        if (rawW < rawH) {
            landscapeScreen = images.rotate(screen, 270);
            needRecycleRotated = true;
        }

        var screen960 = images.resize(landscapeScreen, [960, 540]);
        if (needRecycleRotated) landscapeScreen.recycle();
        screen.recycle();

        var match = images.findMultiColors(screen960, firstColor, points, {
            region: region,
            threshold: 25
        });
        screen960.recycle();

        if (match) {
            console.warn("⚠️ 偵測到「重複方案已記錄」提示視窗，點擊確定 (1081, 680) 提交...");
            devClick(BTN_SUBMIT_CONFIRM.x, BTN_SUBMIT_CONFIRM.y);
            sleep(800);
            return true;
        }
        sleep(300);
    }
    return false;
}

// ==========================================
// 起始畫面檢測與功能選項自動配置
// 1. 自動選擇上次提交底板類型和倍率: 截圖座標 (461, 505) -> 基準點擊 (768, 842)
//    #64B0FE: 已勾選
//    #4D4D4D: 未勾選 -> 點擊確定勾選
// 2. 自動生成上次提交的積木樣式和位置: 截圖座標 (703, 505) -> 基準點擊 (1172, 842)
//    #64B0FE: 已勾選 -> 點擊取消勾選
//    #4D4D4D: 未勾選
// 若任一座標非上述顏色，表示起始畫面錯誤，中斷任務。
// ==========================================
function getCheckboxStateAt(screenImg, x, y) {
    var colorInt = images.pixel(screenImg, x, y);
    var r = (colorInt >> 16) & 0xFF;
    var g = (colorInt >> 8) & 0xFF;
    var b = colorInt & 0xFF;

    // 藍色勾選: #64B0FE / #63B0FD (R: ~100, G: ~176, B: ~254)
    if (Math.abs(r - 100) <= 25 && Math.abs(g - 176) <= 25 && Math.abs(b - 254) <= 25) {
        return "CHECKED";
    }
    // 深灰色未勾選: #4D4D4D (R: ~77, G: ~77, B: ~77)
    if (Math.abs(r - 77) <= 25 && Math.abs(g - 77) <= 25 && Math.abs(b - 77) <= 25) {
        return "UNCHECKED";
    }
    return "INVALID";
}

function verifyAndSetupCheckboxes() {
    console.log("🔍 正在檢測起始畫面與底板功能選項狀態...");
    // 等待任何啟動過場動畫或置底 Toast 提示完全淡出消散 (避免白底浮窗遮擋座標)
    sleep(1800);

    var state1 = "INVALID";
    var state2 = "INVALID";
    var hex1 = "";
    var hex2 = "";

    for (var attempt = 0; attempt < 5; attempt++) {
        var screen = captureScreen();
        if (!screen) {
            sleep(500);
            continue;
        }

        var rawW = screen.getWidth();
        var rawH = screen.getHeight();
        var landscapeScreen = screen;
        var needRecycleRotated = false;
        if (rawW < rawH) {
            landscapeScreen = images.rotate(screen, 270);
            needRecycleRotated = true;
        }

        var screen960 = images.resize(landscapeScreen, [960, 540]);
        if (needRecycleRotated) landscapeScreen.recycle();
        screen.recycle();

        var c1 = images.pixel(screen960, 461, 505);
        var c2 = images.pixel(screen960, 703, 505);

        var r1 = (c1 >> 16) & 0xFF, g1 = (c1 >> 8) & 0xFF, b1 = c1 & 0xFF;
        var r2 = (c2 >> 16) & 0xFF, g2 = (c2 >> 8) & 0xFF, b2 = c2 & 0xFF;
        hex1 = "#" + ((1 << 24) + (r1 << 16) + (g1 << 8) + b1).toString(16).slice(1).toUpperCase();
        hex2 = "#" + ((1 << 24) + (r2 << 16) + (g2 << 8) + b2).toString(16).slice(1).toUpperCase();

        state1 = getCheckboxStateAt(screen960, 461, 505);
        state2 = getCheckboxStateAt(screen960, 703, 505);

        screen960.recycle();

        if (state1 !== "INVALID" && state2 !== "INVALID") {
            break;
        }
        console.log("⏳ 等待提示彈窗消散中 (" + (attempt + 1) + "/5)...");
        sleep(1000);
    }

    console.log("📊 [功能按鈕檢測] 自動選擇底板(461,505): " + state1 + " (" + hex1 + ") | 自動生成積木(703,505): " + state2 + " (" + hex2 + ")");

    if (state1 === "INVALID" || state2 === "INVALID") {
        console.error("❌ 起始畫面錯誤：未在底板功能區偵測到預期選項按鈕！");
        console.error("💡 請先開啟遊戲中的「積木大作戰」任務底板畫面後再次執行。");
        toast("起始畫面錯誤：請開啟積木大作戰底板畫面後再執行");
        return false;
    }

    // 1. 自動選擇上次提交底板類型和倍率 (461, 505) -> 基準點擊 (768, 842)
    if (state1 === "UNCHECKED") {
        console.log("⚙️ 「自動選擇上次提交底板類型和倍率」未勾選，點擊勾選...");
        devClick(768, 842);
        sleep(500);
    } else {
        console.log("✔️ 「自動選擇上次提交底板類型和倍率」已勾選");
    }

    // 2. 自動生成上次提交的積木樣式和位置 (703, 505) -> 基準點擊 (1172, 842)
    if (state2 === "CHECKED") {
        console.log("⚙️ 「自動生成上次提交的積木樣式和位置」已勾選，點擊取消勾選...");
        devClick(1172, 842);
        sleep(500);
    } else {
        console.log("✔️ 「自動生成上次提交的積木樣式和位置」已取消勾選");
    }

    return true;
}

// 取得橫屏轉正並等比縮放至 960x540 之截圖
function captureScreen960() {
    var screen = captureScreen();
    if (!screen) return null;
    var rawW = screen.getWidth();
    var rawH = screen.getHeight();
    var landscapeScreen = screen;
    var needRecycleRotated = false;
    if (rawW < rawH) {
        landscapeScreen = images.rotate(screen, 270);
        needRecycleRotated = true;
    }
    var screen960 = images.resize(landscapeScreen, [960, 540]);
    if (needRecycleRotated) landscapeScreen.recycle();
    screen.recycle();
    return screen960;
}

// 檢測底板確認按鈕是否仍存在 (選擇底板視窗尚未關閉)
function isBoardConfirmBtnVisible() {
    var screen960 = captureScreen960();
    if (!screen960) return false;
    var region = [549, 415, 35, 31];
    var firstColor = "#63B0FF";
    var points = [
        [-52, -1, "#57AFF7"],
        [111, 1, "#5DACF7"],
        [10, -30, "#FCF9F7"]
    ];
    var match = images.findMultiColors(screen960, firstColor, points, {
        region: region,
        threshold: 25
    });
    screen960.recycle();
    return !!match;
}

// 切換底板並將消耗歸零
function switchToBoard(level) {
    console.log("🔄 切換至底板 LV." + level + "...");
    if (!isBoardConfirmBtnVisible()) {
        devClick(BTN_BOARD_SWITCH.x, BTN_BOARD_SWITCH.y);
        sleep(750);
    }
    var pos = BOARD_LV_BUTTONS[level];
    if (pos) {
        devClick(pos.x, pos.y);
        sleep(450);
        var minusPos = BOARD_MINUS_BUTTONS[level];
        if (minusPos) {
            console.log("⚙️ 強制將 LV." + level + " 消耗次數調整為 0...");
            var clicks = (level === 3) ? 6 : (level === 2 ? 4 : 3);
            for (var k = 0; k < clicks; k++) {
                devClick(minusPos.x, minusPos.y);
                sleep(200);
            }
        }
        devClick(BTN_BOARD_CONFIRM.x, BTN_BOARD_CONFIRM.y);
        sleep(800);

        // 驗證確認按鈕是否消失 (若未消失表示材料不足未能提交成功)
        for (var attempt = 0; attempt < 2; attempt++) {
            if (!isBoardConfirmBtnVisible()) {
                break;
            }
            console.log("⚠️ 偵測到底板確定按鈕未消失 (材料不足)，智慧將消耗次數歸零並重試...");
            if (minusPos) {
                var retryClicks = (level === 3) ? 6 : (level === 2 ? 4 : 3);
                for (var rc = 0; rc < retryClicks; rc++) {
                    devClick(minusPos.x, minusPos.y);
                    sleep(200);
                }
            }
            devClick(BTN_BOARD_CONFIRM.x, BTN_BOARD_CONFIRM.y);
            sleep(800);
        }
    }
}

// ==========================================
// 6. 全等級整合測試主迴圈
// ==========================================
function runUnifiedBatch() {
    // 0. 開始前驗證底板功能核取框與起始畫面正確性
    var initOk = verifyAndSetupCheckboxes();
    if (!initOk) {
        return;
    }

    // 切換至指定底板並將消耗次數歸零
    switchToBoard(CURRENT_LEVEL);

    var cfg = LEVEL_CONFIGS[CURRENT_LEVEL];
    if (!cfg) {
        console.error("無效的等級設定: " + CURRENT_LEVEL + "，請設定為 1, 2, 或 3！");
        toast("無效等級設定: " + CURRENT_LEVEL);
        return;
    }

    var lvlSolutions = PUZZLE_DATABASE[CURRENT_LEVEL];
    if (!lvlSolutions || lvlSolutions.length === 0) {
        console.error("等級 " + CURRENT_LEVEL + " 尚無解答資料！");
        return;
    }

    var count = Math.min(ROUNDS_TO_RUN, lvlSolutions.length);
    console.log("\n==========================================");
    console.log("開始執行 " + cfg.name + "，預計連續測試 " + count + " 組...");
    console.log("==========================================");
    toast("開始 " + cfg.name + " 自動解題 (共 " + count + " 組)");

    var successCount = 0;
    for (var r = 0; r < count; r++) {
        var ok = solveOneRound(lvlSolutions[r], cfg, count);
        if (!ok) {
            console.error(cfg.name + " 第 " + (r + 1) + " 組執行失敗，中斷連續任務！");
            toast(cfg.name + " 第 " + (r + 1) + " 組失敗中斷");
            break;
        }
        successCount++;
        toast("完成 " + cfg.name + " 第 " + successCount + " / " + count + " 組！");
    }

    console.log("\n==========================================");
    console.log(cfg.name + " 測試總結：成功完成 " + successCount + " / " + count + " 組解答！");
    console.log("==========================================");
    if (successCount === count) {
        toast("🎉 " + cfg.name + "：連續 " + count + " 組測試全數完成！");
    }
}

// 啟動主流程
runUnifiedBatch();
