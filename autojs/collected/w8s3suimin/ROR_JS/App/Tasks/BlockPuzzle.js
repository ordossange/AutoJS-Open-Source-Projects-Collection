// ==========================================
// 任務：限時活動模式 - 積木大作戰 (BlockPuzzle.js)
// ==========================================

module.exports = {
    run: function (context) {
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        function checkPause() {
            if (context && typeof context.checkPause === "function") {
                context.checkPause();
            }
        }

        appendLog("🚀 [限時活動] 積木大作戰 任務啟動...");

        // 引入解答資料庫
        var PuzzleSol;
        try {
            PuzzleSol = require("../Utils/BlockPuzzleData.js");
        } catch (e) {
            try {
                var root = context.rootDir || files.path("./");
                if (!root.endsWith("/")) root += "/";
                PuzzleSol = require(root + "Utils/BlockPuzzleData.js");
            } catch (e2) {
                console.error("載入 BlockPuzzleData.js 失敗: " + e2);
                appendLog("❌ 錯誤：無法載入解答庫 BlockPuzzleData.js");
                return false;
            }
        }

        // 確保截圖環境已正確宣告為橫屏 (true)
        try {
            var PermissionHandler;
            try {
                PermissionHandler = require((context.rootDir || files.path("./")) + "Utils/PermissionHandler.js");
            } catch (e) {
                try { PermissionHandler = require("./Utils/PermissionHandler.js"); } catch (e2) { }
            }
            if (PermissionHandler && typeof PermissionHandler.requestScreenCaptureAuto === "function") {
                PermissionHandler.requestScreenCaptureAuto(true);
            } else {
                requestScreenCapture(true);
            }
        } catch (e) { }

        // 橫屏座標換算 (設計基準 1600 x 900)
        var actualW = Math.max(device.width, device.height);
        var actualH = Math.min(device.width, device.height);
        var BASE_W = 1600;
        var BASE_H = 900;
        var scaleX = actualW / BASE_W;
        var scaleY = actualH / BASE_H;

        function toDevX(x) { return Math.round(x * scaleX); }
        function toDevY(y) { return Math.round(y * scaleY); }
        function devClick(x, y) { click(toDevX(x), toDevY(y)); }

        // 仿真擬人貝塞爾平滑滑動 (SwipeEx)
        function swipeEx(x1, y1, x2, y2, duration) {
            duration = duration || 850;
            var p1x = toDevX(x1), p1y = toDevY(y1);
            var p2x = toDevX(x2), p2y = toDevY(y2);

            var dx = p2x - p1x;
            var dy = p2y - p1y;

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
            dur = dur || 250;
            swipe(toDevX(x1), toDevY(y1), toDevX(x2), toDevY(y2), dur);
        }

        // ==========================================
        // UI 按鈕與常數定義 (1600 x 900)
        // ==========================================
        var BTN_CCW = { x: 945, y: 805 };      // ↩️ 向左旋轉
        var BTN_CW = { x: 1125, y: 805 };     // ↪️ 向右旋轉
        var BTN_FLIP = { x: 1300, y: 805 };   // ⇄ 鏡像
        var BTN_LOCK = { x: 1500, y: 805 };   // ✔️ 放入/鎖定
        var BTN_SUBMIT = { x: 1325, y: 800 }; // 提交按鈕
        var BTN_RESET = { x: 915, y: 800 };   // 重置按鈕
        var BTN_POPUP_CLOSE = { x: 1590, y: 890 }; // 結算彈窗右下角安全點擊 (使用者微調值)
        var BTN_SUBMIT_CONFIRM = { x: 1081, y: 680 }; // 重複方案提示「確定」按鈕

        // 底板切換座標 (使用者提供之實測值)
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

        // 抽屜翻頁手勢
        var DRAWER_PAGE1_TO_2 = { x1: 626, y1: 731, x2: 626, y2: 620 };
        var DRAWER_PAGE2_TO_1 = { x1: 626, y1: 620, x2: 626, y2: 731 };

        // 零件生成中心永遠精確錨定在 (1152, 486)
        var SPAWN_CENTER_X = 1152;
        var SPAWN_CENTER_Y = 486;

        // 各等級底板幾何設定
        var LEVEL_CONFIGS = {
            1: { name: "LV.1 (5*4)", rows: 5, cols: 4, gridCol0: 1009, gridRow0: 294, step: 75 },
            2: { name: "LV.2 (5*6)", rows: 5, cols: 6, gridCol0: 934, gridRow0: 294, step: 75 },
            3: { name: "LV.3 (5*8)", rows: 5, cols: 8, gridCol0: 859, gridRow0: 294, step: 75 }
        };

        // 幾何逆推座標運算
        function getTaskCoords(task, cfg) {
            var grabX = Math.round(SPAWN_CENTER_X + (task.bestCol + 0.5 - task.w / 2.0) * cfg.step);
            var grabY = Math.round(SPAWN_CENTER_Y + (task.bestRow + 0.5 - task.h / 2.0) * cfg.step);
            var targetX = Math.round(cfg.gridCol0 + (task.targetCol + task.bestCol) * cfg.step);
            var targetY = Math.round(cfg.gridRow0 + (task.targetRow + task.bestRow) * cfg.step);
            return { grabX: grabX, grabY: grabY, targetX: targetX, targetY: targetY };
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

        // 切換底板
        function switchToBoard(level) {
            appendLog("🔄 切換至底板 LV." + level + "...");
            checkPause();
            if (!isBoardConfirmBtnVisible()) {
                devClick(BTN_BOARD_SWITCH.x, BTN_BOARD_SWITCH.y);
                sleep(750);
                checkPause();
            }

            var pos = BOARD_LV_BUTTONS[level];
            if (pos) {
                devClick(pos.x, pos.y);
                sleep(450);
                checkPause();

                var minusPos = BOARD_MINUS_BUTTONS[level];

                // 若有勾選「強制將消耗次數歸零」，先直接調降為 0
                var zeroCost = storage.get("BlockPuzzle_Zero_Cost", true);
                if (zeroCost && minusPos) {
                    appendLog("⚙️ 強制將 LV." + level + " 消耗次數調整為 0...");
                    var clicks = (level === 3) ? 6 : (level === 2 ? 4 : 3);
                    for (var k = 0; k < clicks; k++) {
                        devClick(minusPos.x, minusPos.y);
                        sleep(200);
                        checkPause();
                    }
                }

                devClick(BTN_BOARD_CONFIRM.x, BTN_BOARD_CONFIRM.y);
                sleep(800);
                checkPause();

                // 驗證確認按鈕是否消失 (若未消失表示材料不足未能提交成功)
                for (var attempt = 0; attempt < 2; attempt++) {
                    if (!isBoardConfirmBtnVisible()) {
                        break;
                    }
                    appendLog("⚠️ 偵測到底板確定按鈕未消失 (材料不足)，智慧將消耗次數歸零並重試...");
                    if (minusPos) {
                        var retryClicks = (level === 3) ? 6 : (level === 2 ? 4 : 3);
                        for (var rc = 0; rc < retryClicks; rc++) {
                            devClick(minusPos.x, minusPos.y);
                            sleep(200);
                            checkPause();
                        }
                    }
                    devClick(BTN_BOARD_CONFIRM.x, BTN_BOARD_CONFIRM.y);
                    sleep(800);
                    checkPause();
                }
            }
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
        // 取得橫屏轉正並等比縮放至 960x540 之截圖 (使用完請調用 .recycle())
        // ==========================================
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
                checkPause();
                var screen960 = captureScreen960();
                if (!screen960) {
                    sleep(300);
                    continue;
                }

                var match = images.findMultiColors(screen960, firstColor, points, {
                    region: region,
                    threshold: 25
                });
                screen960.recycle();

                if (match) {
                    appendLog("⚠️ 偵測到「重複方案已記錄」提示視窗，點擊確定 (1081, 680) 提交...");
                    devClick(BTN_SUBMIT_CONFIRM.x, BTN_SUBMIT_CONFIRM.y);
                    sleep(800);
                    checkPause();
                    return true;
                }
                sleep(300);
            }
            return false;
        }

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
            appendLog("🔍 正在檢測起始畫面與底板功能選項狀態...");
            // 等待任何啟動過場動畫或置底 Toast 提示完全淡出消散 (避免白底浮窗遮擋座標)
            sleep(1800);

            var state1 = "INVALID";
            var state2 = "INVALID";
            var hex1 = "";
            var hex2 = "";

            for (var attempt = 0; attempt < 5; attempt++) {
                checkPause();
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
                appendLog("⏳ 等待提示彈窗消散中 (" + (attempt + 1) + "/5)...");
                sleep(1000);
            }

            appendLog("📊 [功能按鈕檢測] 自動選擇底板(461,505): " + state1 + " (" + hex1 + ") | 自動生成積木(703,505): " + state2 + " (" + hex2 + ")");

            // 若任一座標非勾選或未勾選顏色，表示起始畫面錯誤
            if (state1 === "INVALID" || state2 === "INVALID") {
                appendLog("❌ 起始畫面錯誤：未在底板功能區偵測到預期選項按鈕！");
                appendLog("💡 請先開啟遊戲中的「積木大作戰」任務底板畫面後再次執行。");
                toast("起始畫面錯誤：請開啟積木大作戰底板畫面後再執行");
                return false;
            }

            // 1. 自動選擇上次提交底板類型和倍率 (461, 505) -> 點擊 (768, 842)
            if (state1 === "UNCHECKED") {
                appendLog("⚙️ 「自動選擇上次提交底板類型和倍率」未勾選，點擊勾選...");
                devClick(768, 842);
                sleep(500);
                checkPause();
            } else {
                appendLog("✔️ 「自動選擇上次提交底板類型和倍率」已勾選");
            }

            // 2. 自動生成上次提交的積木樣式和位置 (703, 505) -> 點擊 (1172, 842)
            if (state2 === "CHECKED") {
                appendLog("⚙️ 「自動生成上次提交的積木樣式和位置」已勾選，點擊取消勾選...");
                devClick(1172, 842);
                sleep(500);
                checkPause();
            } else {
                appendLog("✔️ 「自動生成上次提交的積木樣式和位置」已取消勾選");
            }

            return true;
        }

        // 抽屜零件模板匹配
        function findAndClickPieceInDrawer(pieceName) {
            var imgDir = (context.rootDir || files.path("./")) + "Images/";
            var tplPath = imgDir + "puzzle_" + pieceName + ".png";
            if (!files.exists(tplPath)) {
                tplPath = files.path("./App/Images/puzzle_" + pieceName + ".png");
            }
            if (!files.exists(tplPath)) {
                appendLog("❌ 找不到模板檔案: " + tplPath);
                return false;
            }

            var tpl = images.read(tplPath);
            if (!tpl) {
                appendLog("❌ 無法讀取模板: " + tplPath);
                return false;
            }

            var found = false;
            for (var attempt = 0; attempt < 3; attempt++) {
                checkPause();
                var screen = captureScreen();
                if (!screen) {
                    appendLog("⚠️ 截圖未獲取到影像，重試中...");
                    sleep(300);
                    continue;
                }
                var rawW = screen.getWidth();
                var rawH = screen.getHeight();

                var landscapeScreen = screen;
                var needRecycleRotated = false;
                if (rawW < rawH) {
                    appendLog("⚠️ 偵測到直屏截圖 (" + rawW + "x" + rawH + ")，自動旋轉轉正為橫屏...");
                    landscapeScreen = images.rotate(screen, 270);
                    needRecycleRotated = true;
                }

                var screen960 = images.resize(landscapeScreen, [960, 540]);
                if (needRecycleRotated) landscapeScreen.recycle();
                screen.recycle();

                var p = images.findImage(screen960, tpl, { threshold: 0.80 });
                screen960.recycle();

                if (p) {
                    var cX = (p.x + tpl.getWidth() / 2) / 0.6;
                    var cY = (p.y + tpl.getHeight() / 2) / 0.6;
                    devClick(cX, cY);
                    found = true;
                    break;
                } else {
                    appendLog("🔍 抽屜未找到零件 [" + pieceName + "]，進行翻頁 (嘗試 " + (attempt + 1) + "/3)...");
                    if (attempt === 0) {
                        devSwipe(DRAWER_PAGE2_TO_1.x1, DRAWER_PAGE2_TO_1.y1, DRAWER_PAGE2_TO_1.x2, DRAWER_PAGE2_TO_1.y2, 250);
                        sleep(250);
                    } else if (attempt === 1) {
                        devSwipe(DRAWER_PAGE1_TO_2.x1, DRAWER_PAGE1_TO_2.y1, DRAWER_PAGE1_TO_2.x2, DRAWER_PAGE1_TO_2.y2, 250);
                        sleep(250);
                    }
                }
            }

            tpl.recycle();
            return found;
        }

        // 單局解題執行
        function solveOneRound(planObj, cfg, roundIndex, totalRounds) {
            appendLog("🧩 [" + cfg.name + " (" + roundIndex + "/" + totalRounds + ")] 求解: " + planObj.info.label);
            checkPause();

            // 確保抽屜拉回第 1 頁
            devSwipe(DRAWER_PAGE2_TO_1.x1, DRAWER_PAGE2_TO_1.y1, DRAWER_PAGE2_TO_1.x2, DRAWER_PAGE2_TO_1.y2, 250);
            sleep(250);
            checkPause();

            var tasks = planObj.tasks;
            for (var i = 0; i < tasks.length; i++) {
                checkPause();
                var task = tasks[i];

                // 1. 選取零件
                var ok = findAndClickPieceInDrawer(task.name);
                if (!ok) {
                    appendLog("❌ 無法在抽屜中找到零件: " + task.name);
                    return false;
                }
                sleep(800);
                checkPause();

                // 2. 鏡像翻轉
                if (task.flip) {
                    devClick(BTN_FLIP.x, BTN_FLIP.y);
                    sleep(400);
                    checkPause();
                }

                // 3. 向右旋轉
                if (task.cw > 0) {
                    for (var r = 0; r < task.cw; r++) {
                        checkPause();
                        devClick(BTN_CW.x, BTN_CW.y);
                        sleep(350);
                    }
                }
                sleep(350);
                checkPause();

                // 4. 抓取拖曳
                var coords = getTaskCoords(task, cfg);
                var dist = Math.sqrt(Math.pow(coords.targetX - coords.grabX, 2) + Math.pow(coords.targetY - coords.grabY, 2));
                if (dist > 15) {
                    devDrag(coords.grabX, coords.grabY, coords.targetX, coords.targetY);
                    sleep(550);
                } else {
                    sleep(200);
                }
                checkPause();

                // 5. 放入鎖定
                devClick(BTN_LOCK.x, BTN_LOCK.y);
                sleep(650);
                checkPause();
            }

            // 6. 提交按鈕
            devClick(BTN_SUBMIT.x, BTN_SUBMIT.y);
            sleep(600);
            checkPause();

            // 檢查是否跳出「本次所使用的方案已有記錄，是否仍要提交？」異常提示視窗
            checkAndConfirmDuplicateDialog();

            // 7. 等待結算與關閉
            for (var w = 0; w < 10; w++) {
                sleep(500);
                checkPause();
            }

            devClick(BTN_POPUP_CLOSE.x, BTN_POPUP_CLOSE.y);
            sleep(1500);
            checkPause();

            return true;
        }

        // ==========================================
        // 主執行流程：遍歷所有勾選之等級
        // ==========================================
        var isResume = storage.get("BlockPuzzle_Resume_Last", true);

        var enabledLevels = [];
        [1, 2, 3].forEach(function(lvl) {
            if (storage.get("BlockPuzzle_LV" + lvl + "_Enabled", lvl === 3)) {
                enabledLevels.push(lvl);
            }
        });

        if (enabledLevels.length === 0) {
            appendLog("⚠️ 未勾選任何欲求解之等級 (LV.1 ~ LV.3)，任務結束！");
            toast("未勾選任何積木等級");
            return true;
        }

        appendLog("📋 待執行等級清單: " + enabledLevels.map(function(l) { return "LV." + l; }).join(", "));

        // 0. 開始前驗證底板功能核取框與起始畫面正確性
        var initOk = verifyAndSetupCheckboxes();
        if (!initOk) {
            return false;
        }

        for (var lIdx = 0; lIdx < enabledLevels.length; lIdx++) {
            checkPause();
            var lvl = enabledLevels[lIdx];
            var cfg = LEVEL_CONFIGS[lvl];
            var targetCount = storage.get("BlockPuzzle_LV" + lvl + "_Count", 5);
            targetCount = parseInt(targetCount);
            if (isNaN(targetCount) || targetCount < 1) targetCount = 1;
            var maxTotal = PuzzleSol.getTotalCount(lvl);
            if (targetCount > maxTotal) targetCount = maxTotal;

            // 1. 切換至該等級底板
            switchToBoard(lvl);

            // 2. 決定起始解題編號
            var startSolIndex = 0;
            if (isResume) {
                var lastDone = storage.get("BlockPuzzle_Last_LV" + lvl, -1);
                startSolIndex = (lastDone >= 0) ? (lastDone + 1) % maxTotal : 0;
            } else {
                var userStart = storage.get("BlockPuzzle_LV" + lvl + "_StartSol", 1);
                userStart = parseInt(userStart);
                if (isNaN(userStart) || userStart < 1) userStart = 1;
                if (userStart > maxTotal) userStart = maxTotal;
                startSolIndex = userStart - 1;
            }

            appendLog("▶️ 開始執行 " + cfg.name + " (共 " + targetCount + " 組，起始解: #" + (startSolIndex + 1) + ")");

            var currentSolIndex = startSolIndex;
            var successThisLevel = 0;

            for (var c = 0; c < targetCount; c++) {
                checkPause();
                var planObj = PuzzleSol.getPlan(lvl, currentSolIndex);
                var info = PuzzleSol.getInfoByIndex(lvl, currentSolIndex);
                planObj.info = info;

                var ok = solveOneRound(planObj, cfg, c + 1, targetCount);
                if (!ok) {
                    appendLog("❌ " + cfg.name + " 第 " + (c + 1) + " 組解題失敗，中斷！");
                    toast(cfg.name + " 解題失敗中斷");
                    return false;
                }

                // 成功完成，即時更新存檔
                storage.put("BlockPuzzle_Last_LV" + lvl, currentSolIndex);
                successThisLevel++;

                appendLog("✅ 已完成: " + info.label + " | 當前進度 (" + successThisLevel + "/" + targetCount + ")");
                currentSolIndex = (currentSolIndex + 1) % maxTotal;
            }

            appendLog("🎉 " + cfg.name + " 指定組數全數完成！");
            toast(cfg.name + " 完成 " + successThisLevel + " 組！");
        }

        appendLog("🏁 積木大作戰所有排程等級解題完畢！");
        toastLog("🎉 積木大作戰全部完成！");
        return true;
    }
};
