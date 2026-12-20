var config = null;
try {
    config = require("../config.js");
} catch (e) {
    config = require(files.join(files.cwd(), "config.js"));
}
var vision = require("./vision.js");
var inputHandler = require("./input.js");
var storage = storages.create("auto_roco_config");

function AutoRocoBot(mode) {
    this.mode = mode;            // "1" 聚能 | "2" 逃跑 | "3" 智能 | "4" 攻击 | "5" 花种 | "6" 刷花
    this.escapeYesTpl = null;    // escape_yes 模板
    this.inBattleState = false;
    this.hitStreak = 0;
    this.missStreak = 0;
    this.we = 0;
       this.lastTriggerTime = 0;
    this.isPaused = false;       // 浮窗状态同步控制
    
    // 状态机记录，攻击模式使用
    this.effectiveBattleState = null;
    this.battleActionCount = 0;
    
    // 花种模式状态机
    this.flowerPhase = "prepare"; // "prepare" | "battle" | "catch" | "end"
    this.challengeClickCount = 0;  // 挑战按钮点击次数

    // 刷花模式状态机
    this.brushFlowerPhase = "adjust"; // "adjust" | "throw"
    this.brushFlowerAdjustStep = 0;    // 0:触碰 1:消磨时间 2:到早上 3:休息并离开
}

AutoRocoBot.prototype.init = function () {
    console.log("正在初始化 Bot...");

    if (!requestScreenCapture(true)) {
        toastLog("请求截图失败，停止运行");
        exit();
    }

    // 只加载 escape_yes 模板（用于确认弹窗）
    this.escapeYesTpl = vision.loadEscapeYesTemplate();
    console.log("初始化完成！当前运行模式:", this.mode);
    sleep(1000);
};

AutoRocoBot.prototype.run = function () {
    // 花种模式使用独立的运行逻辑
    if (this.mode === "5") {
        this.runFlowerMode();
        return;
    }

    if (this.mode === "6") {
        this.runBrushFlowerMode();
        return;
    }
    
    console.log("-> 启动监控循环...");

    while (true) {
        if (this.isPaused) {
            sleep(1000);
            continue;
        }

        let screenImg = captureScreen();
        if (!screenImg) {
            let pollInterval = storage.get("POLL_INTERVAL_MS", config.POLL_INTERVAL_MS || 3000);
            sleep(pollInterval);
            continue;
        }

        // ---- OCR 识别战斗状态 ----
        let ocrResults = vision.detectOcrText(screenImg);
        let combatKeywords = ["更换", "逃跑", "技能", "捕捉", "背包", "聚能"];
        let matchedKeywords = 0;
        let matchedNames = [];
        let ocrMap = {};

        if (ocrResults && ocrResults.length > 0) {
            ocrResults.forEach(res => {
                combatKeywords.forEach(kw => {
                    if (res.text && res.text.indexOf(kw) !== -1 && !ocrMap[kw]) {
                        matchedKeywords++;
                        matchedNames.push(kw);
                        ocrMap[kw] = res.bounds;
                    }
                });
                
                // 识别“带带你”或接受组队等非战斗关键字
                if (res.text && (res.text.indexOf("带带你") !== -1 || res.text.indexOf("带带") !== -1) && !ocrMap["带带你"]) {
                    ocrMap["带带你"] = res.bounds;
                }
            });
        }

        // ---- 状态机 ----
        let ocrThreshold = config.OCR_COMBAT_THRESHOLD || 1;
        let detected = (matchedKeywords >= ocrThreshold);

        if (detected) {
            this.hitStreak++;
            this.missStreak = 0;
        } else {
            this.hitStreak = 0;
            this.missStreak++;
        }

        let requiredHits = config.REQUIRED_HITS || 1;
        let releaseMisses = config.RELEASE_MISSES || 2;

        if (!this.inBattleState) {
            if (this.hitStreak >= requiredHits) {
                this.inBattleState = true;
                this.battleActionCount = 0;

                // 新的 OCR 方案下通过紫底比例判断初始有效性
                let ratio = vision.detectPurpleRatio(screenImg);
                let threshold = config.SMART_MODE_PURPLE_RATIO_THRESHOLD || 0.05;
                this.effectiveBattleState = (ratio >= threshold) ? "有效战斗" : "无效战斗";
            } else {
                // 不在战斗中且没有确认进入战斗时，检查是否有“带带你”请求
                let autoAcceptTeam = storage.get("AUTO_ACCEPT_TEAM", true);
                if (autoAcceptTeam && ocrMap["带带你"]) {
                    console.log("[检测] 识别到 '带带你' 组队请求，自动点击...");
                    let loc = vision.calculateIconClick(screenImg, ocrMap["带带你"]);
                    if (loc) {
                        inputHandler.clickTextButton(loc);
                        sleep(1000); // 延时等待弹窗或响应
                    }
                }
            }
        } else {
            if (this.missStreak >= releaseMisses) {
                this.inBattleState = false;
                this.effectiveBattleState = null;
                this.battleActionCount = 0;
            }
        }

        // ---- 执行动作 ----
        let now = new Date().getTime();
        let cooldown = config.TRIGGER_COOLDOWN_MS || 1000;
        if (this.inBattleState && (now - this.lastTriggerTime >= cooldown)) {
            this.decideAndAct(screenImg, ocrMap);
            this.lastTriggerTime = now;
        }

        screenImg.recycle();

        let pollInterval = storage.get("POLL_INTERVAL_MS", config.POLL_INTERVAL_MS || 3000);
        sleep(pollInterval);
    }
};

AutoRocoBot.prototype.decideAndAct = function (screenImg, ocrMap) {
    let currentAction = this.mode;

    let ratio = vision.detectPurpleRatio(screenImg);
    let threshold = config.SMART_MODE_PURPLE_RATIO_THRESHOLD || 0.05;
    let detectedState = (ratio >= threshold) ? "有效战斗" : "无效战斗";

    if (this.mode === "3") {
        if (detectedState === "有效战斗") {
            currentAction = "1";
        } else {
            currentAction = "2";
        }
    } else if (this.mode === "4") {
        if (this.effectiveBattleState === "有效战斗"||this.effectiveBattleState === "无效战斗") {
            let stopWhenCatchable = storage.get("CUSTOM_STOP_WHEN_CATCHABLE", true);
            if (stopWhenCatchable ) {
                currentAction = "1"; // 转可捕捉(丢失)，执行聚能
            } else {
                currentAction = "custom"; // 仍有效，继续攻击
            }
        } else {
            currentAction = "2"; // 无效则逃跑
        }
    }

    if (currentAction === "1") {
        inputHandler.clickSkillX();
    } else if (currentAction === "custom") {
        let cx = storage.get("CUSTOM_ATTACK_X", 0);
        let cy = storage.get("CUSTOM_ATTACK_Y", 0);

        if (this.battleActionCount === 0) {
            console.log("-> 攻击模式(第1回合)，执行 [自定义点击]");
            inputHandler.clickCustom(cx, cy);
            this.battleActionCount++;
        } else {
            let subAction = storage.get("CUSTOM_SUBSEQUENT_ACTION", 0);
            if (subAction === 0) {
                console.log(`-> 攻击模式(第${this.battleActionCount+1}回合，后续:聚能)，执行 [技能点击]`);
                inputHandler.clickSkillX();
            } else {
                console.log(`-> 攻击模式(第${this.battleActionCount+1}回合，后续:重复)，执行 [自定义点击]`);
                inputHandler.clickCustom(cx, cy);
            }
            this.battleActionCount++;
        }
    } else if (currentAction === "2") {
        let bounds = ocrMap["逃跑"];
        if (bounds) {
            let loc = vision.calculateIconClick(screenImg, bounds);
            if (loc) {
                inputHandler.clickEscape(loc);
                sleep(1000);

                let confirmScreen = captureScreen();
                if (confirmScreen) {
                    let yesLoc = vision.matchEscapeYes(confirmScreen, this.escapeYesTpl);
                    if (yesLoc) {
                        inputHandler.clickConfirmYes(yesLoc);
                        console.log("[逃跑] 成功，重置战斗状态");
                        this.inBattleState = false;
                        this.hitStreak = 0;
                        this.missStreak = 0;
                        this.effectiveBattleState = null;
                        this.battleActionCount = 0;
                    } else {
                        console.warn("[逃跑] 未找到确认'是'按钮");
                    }
                    confirmScreen.recycle();
                }
                sleep(3000);
            }
        } else {
            console.warn("[逃跑] OCR 未找到 '逃跑' 文字，跳过本轮");
        }
    }
};

AutoRocoBot.prototype.runBrushFlowerMode = function () {
    console.log("-> 启动刷花模式循环...");

    while (true) {
        if (this.isPaused) {
            sleep(1000);
            continue;
        }

        // 检查是否需要在23-4点暂停
        if (this.shouldPauseForNight()) {
            console.log("[刷花模式] 当前时间在23-4点范围内，暂停运行");
            sleep(60000); // 每分钟检查一次
            continue;
        }

        let workerType = storage.get("FLOWER_WORKER_TYPE", 1);
        let handledWait = false;

        if (workerType === 2) {
            handledWait = this.runBrushFlowerWorker2Once();
        } else {
            let roundFinished = this.runBrushFlowerWorker1Once();

            let intervalMinutes = storage.get("FLOWER_WORKER1_INTERVAL_MINUTES", 0);
            let waitMs = Math.max(0, intervalMinutes) * 60 * 1000;

            if (roundFinished && waitMs > 0) {
                console.log("[刷花-工具人1] 本轮完成，等待 " + intervalMinutes + " 分钟后继续");
                this.sleepWithPause(waitMs);
                continue;
            }
        }

        if (handledWait) {
            continue;
        }

        let pollInterval = storage.get("POLL_INTERVAL_MS", config.POLL_INTERVAL_MS || 3000);
        this.sleepWithPause(pollInterval);
    }
};

AutoRocoBot.prototype.sleepWithPause = function (durationMs) {
    let elapsed = 0;
    let step = 500;

    while (elapsed < durationMs) {
        if (this.isPaused) {
            sleep(1000);
            continue;
        }

        let remaining = durationMs - elapsed;
        let chunk = Math.min(step, remaining);
        sleep(chunk);
        elapsed += chunk;
    }
};

AutoRocoBot.prototype.shouldPauseForNight = function () {
    let nightPauseEnabled = storage.get("BRUSH_FLOWER_NIGHT_PAUSE", false);
    if (!nightPauseEnabled) {
        return false;
    }

    let now = new Date();
    let hour = now.getHours();

    // 23点到次日4点之间暂停（23, 0, 1, 2, 3）
    return (hour >= 23 || hour < 4);
};

AutoRocoBot.prototype.runBrushFlowerWorker1Once = function () {
    if (this.brushFlowerPhase === "adjust") {
        this.runBrushFlowerWorker1AdjustPhase();
        return false;
    }

    this.runBrushFlowerWorker1ThrowPhase();
    return true;
};

AutoRocoBot.prototype.runBrushFlowerWorker1AdjustPhase = function () {
    let screenImg = captureScreen();
    if (!screenImg) {
        sleep(1000);
        return;
    }

    let ocrResults = vision.detectOcrText(screenImg);
    let stepConfig = [
        { key: "触碰", wait: 3000 },
        { key: "消磨时间", wait: 1000 },
        { key: "到早上", wait: 5000 },
        { key: "休息离开", wait: 0 }
    ];

    let currentStep = stepConfig[this.brushFlowerAdjustStep];
    if (!currentStep) {
        this.brushFlowerAdjustStep = 0;
        this.brushFlowerPhase = "throw";
        screenImg.recycle();
        return;
    }

    let matchedBounds = null;
    if (ocrResults && ocrResults.length > 0) {
        ocrResults.forEach(res => {
            let text = res.text || "";
            if (currentStep.key === "触碰" && text.indexOf("触碰") !== -1 && !matchedBounds) {
                matchedBounds = res.bounds;
            } else if (currentStep.key === "消磨时间" && text.indexOf("消磨时间") !== -1 && !matchedBounds) {
                matchedBounds = res.bounds;
            } else if (currentStep.key === "到早上" && text.indexOf("到早上") !== -1 && !matchedBounds) {
                matchedBounds = res.bounds;
            } else if (currentStep.key === "休息离开" && (text.indexOf("休息") !== -1 || text.indexOf("离开") !== -1) && !matchedBounds) {
                matchedBounds = res.bounds;
            }
        });
    }

    if (!matchedBounds) {
        console.warn("[刷花-工具人1-调整阶段] 未识别到 '" + currentStep.key + "'，等待重试");
        screenImg.recycle();
        sleep(1000);
        return;
    }

    let loc = vision.calculateIconClick(screenImg, matchedBounds);
    if (loc) {
        console.log("[刷花-工具人1-调整阶段] 点击 '" + currentStep.key + "'，步骤 " + (this.brushFlowerAdjustStep + 1) + "/4");
        inputHandler.clickTextButton(loc);
        if (currentStep.wait > 0) {
            sleep(currentStep.wait);
        }
        this.brushFlowerAdjustStep++;
        if (this.brushFlowerAdjustStep >= stepConfig.length) {
            this.brushFlowerAdjustStep = 0;
            this.brushFlowerPhase = "throw";
            sleep(2000);
        }
    }

    screenImg.recycle();
};

AutoRocoBot.prototype.runBrushFlowerWorker1ThrowPhase = function () {
    let c1X = storage.get("FLOWER_WORKER1_C1_X", 0);
    let c1Y = storage.get("FLOWER_WORKER1_C1_Y", 0);
    let yGap = storage.get("FLOWER_WORKER1_Y_GAP", 0);
    let attackX = storage.get("FLOWER_WORKER1_BALL_X", 0);
    let attackY = storage.get("FLOWER_WORKER1_BALL_Y", 0);

    if (c1X > 0 && c1Y > 0) {
        let clickPoints = [];
        for (let i = 0; i < 6; i++) {
            clickPoints.push({
                name: "C" + (i + 1),
                x: c1X,
                y: c1Y + (yGap * i)
            });
        }

        console.log("[刷花-工具人1-扔球阶段] 按间隔点击 C1-C6，Y轴间隔: " + yGap);
        clickPoints.forEach(point => {
            if (point.x > 0 && point.y > 0) {
                console.log("[刷花-工具人1-扔球阶段] 点击 " + point.name + ": (" + point.x + ", " + point.y + ")");
                inputHandler.clickCustom(point.x, point.y);
                sleep(800);

                if (attackX > 0 && attackY > 0) {
                    console.log("[刷花-工具人1-扔球阶段] 点击攻击: (" + attackX + ", " + attackY + ")");
                    inputHandler.clickCustom(attackX, attackY);
                    sleep(200);
                } else {
                    console.warn("[刷花-工具人1-扔球阶段] 攻击坐标未配置，跳过攻击点击");
                }
            }
        });
    } else {
        console.warn("[刷花-工具人1-扔球阶段] C1 坐标未配置，跳过");
    }

    this.brushFlowerPhase = "adjust";
};

AutoRocoBot.prototype.runBrushFlowerWorker2Once = function () {
    let happyX = storage.get("FLOWER_WORKER2_HAPPY_X", 0);
    let happyY = storage.get("FLOWER_WORKER2_HAPPY_Y", 0);

    if (happyX > 0 && happyY > 0) {
        console.log("[刷花-工具人2] 点击开心: (" + happyX + ", " + happyY + ")");
        inputHandler.clickCustom(happyX, happyY);
        let delayMs = 8000 + Math.floor(Math.random() * 2001);
        console.log("[刷花-工具人2] 等待 " + delayMs + "ms 后继续");
        this.sleepWithPause(delayMs);
        return true;
    } else {
        console.warn("[刷花-工具人2] 开心坐标未配置，跳过");
    }

    return false;
};

AutoRocoBot.prototype.runFlowerMode = function () {
    console.log("-> 启动花种模式循环...");
    
    while (true) {
        if (this.isPaused) {
            sleep(1000);
            continue;
        }
        
        let screenImg = captureScreen();
        if (!screenImg) {
            sleep(1000);
            continue;
        }
        
        // OCR识别关键字
        let ocrResults = vision.detectOcrText(screenImg);
        let ocrMap = {};
        
        if (ocrResults && ocrResults.length > 0) {
            ocrResults.forEach(res => {
                let text = res.text || "";
                if (text.indexOf("挑战") !== -1 && !ocrMap["挑战"]) {
                    ocrMap["挑战"] = res.bounds;
                }
                if (text.indexOf("开始") !== -1 && !ocrMap["开始"]) {
                    ocrMap["开始"] = res.bounds;
                }
                // 扩大"本次捕捉消耗"的识别范围，模糊匹配
                if ((text.indexOf("本次") !== -1 || text.indexOf("捕捉") !== -1 || text.indexOf("消耗") !== -1) && !ocrMap["本次捕捉消耗"]) {
                    ocrMap["本次捕捉消耗"] = res.bounds;
                }
            });
        }
        
        // 状态机处理
        if (this.flowerPhase === "prepare") {
            this.handlePreparePhase(screenImg, ocrMap);
        } else if (this.flowerPhase === "battle") {
            this.handleBattlePhase(screenImg, ocrMap);
        } else if (this.flowerPhase === "catch") {
            this.handleCatchPhase(screenImg, ocrMap);
        } else if (this.flowerPhase === "end") {
            this.handleEndPhase(screenImg);
        }
        
        screenImg.recycle();
        sleep(1000);
    }
};

// 准备阶段：识别并点击挑战按钮（两次）和开始按钮
AutoRocoBot.prototype.handlePreparePhase = function (screenImg, ocrMap) {
    console.log("[花种-准备阶段] 当前挑战点击次数:", this.challengeClickCount);
    
    if (this.challengeClickCount < 2) {
        // 需要点击挑战按钮
        if (ocrMap["挑战"]) {
            let loc = vision.calculateIconClick(screenImg, ocrMap["挑战"]);
            if (loc) {
                console.log("[花种-准备阶段] 点击挑战按钮 (第" + (this.challengeClickCount + 1) + "次)");
                inputHandler.clickTextButton(loc);
                this.challengeClickCount++;
                sleep(1500);
            }
        } else {
            console.log("[花种-准备阶段] 未识别到挑战按钮，等待中...");
        }
    } else {
        // 已点击两次挑战，寻找开始按钮
        if (ocrMap["开始"]) {
            let loc = vision.calculateIconClick(screenImg, ocrMap["开始"]);
            if (loc) {
                console.log("[花种-准备阶段] 点击开始按钮，进入战斗阶段");
                inputHandler.clickTextButton(loc);
                this.flowerPhase = "battle";
                this.challengeClickCount = 0;
                sleep(2000);
            }
        } else {
            console.log("[花种-准备阶段] 未识别到开始按钮，等待中...");
        }
    }
};

// 战斗阶段：持续点击自定义攻击按钮
AutoRocoBot.prototype.handleBattlePhase = function (screenImg, ocrMap) {
    // 检测是否进入捕捉阶段
    if (ocrMap["本次捕捉消耗"]) {
        console.log("[花种-战斗阶段] 检测到'本次捕捉消耗'，进入捕捉阶段");
        this.flowerPhase = "catch";
        return;
    }
    
    // 持续攻击
    let cx = storage.get("CUSTOM_ATTACK_X", 0);
    let cy = storage.get("CUSTOM_ATTACK_Y", 0);
    
    if (cx > 0 && cy > 0) {
        console.log("[花种-战斗阶段] 执行自定义攻击");
        inputHandler.clickCustom(cx, cy);
        sleep(2000);
    } else {
        console.warn("[花种-战斗阶段] 自定义攻击坐标未配置，跳过");
    }
};

// 捕捉阶段：根据配置依次点击
AutoRocoBot.prototype.handleCatchPhase = function (screenImg, ocrMap) {
    console.log("[花种-捕捉阶段] 开始捕捉流程");
    
    let usePurpleStamina = storage.get("USE_PURPLE_STAMINA", false);
    
    // 第一步：如果勾选了使用紫体力，先点击紫体力
    if (usePurpleStamina) {
        let px = storage.get("PURPLE_STAMINA_X", 0);
        let py = storage.get("PURPLE_STAMINA_Y", 0);
        
        if (px > 0 && py > 0) {
            console.log("[花种-捕捉阶段] 点击紫体力");
            inputHandler.clickCustom(px, py);
            sleep(1000);
        } else {
            console.warn("[花种-捕捉阶段] 紫体力坐标未配置");
        }
    }
    
    // 第二步：点击自定义攻击坐标
    let cx = storage.get("CUSTOM_ATTACK_X", 0);
    let cy = storage.get("CUSTOM_ATTACK_Y", 0);
    
    if (cx > 0 && cy > 0) {
        console.log("[花种-捕捉阶段] 点击自定义攻击");
        inputHandler.clickCustom(cx, cy);
        sleep(1000);
    }
    
    // 第三步：点击捕捉按钮（使用固定坐标）
    let catchX = storage.get("CATCH_BUTTON_X", 0);
    let catchY = storage.get("CATCH_BUTTON_Y", 0);
    
    if (catchX > 0 && catchY > 0) {
        console.log("[花种-捕捉阶段] 点击捕捉按钮: (" + catchX + ", " + catchY + ")");
        inputHandler.clickCustom(catchX, catchY);
        sleep(10000); // 等待3秒
    } else {
        console.warn("[花种-捕捉阶段] 捕捉按钮坐标未配置，跳过点击");
    }
    this.flowerPhase = "end";
};
         
        
    


// 结束阶段：固定坐标点击两次后回到准备阶段
AutoRocoBot.prototype.handleEndPhase = function (screenImg) {
    console.log("[花种-结束阶段] 固定坐标点击屏幕");
    
    // 第一次固定点击
    let x1 = 1700;
    let y1 = 500;
    console.log("[花种-结束阶段] 第1次固定点击: (" + x1 + ", " + y1 + ")");
    inputHandler.clickCustom(x1, y1);
    sleep(1000);
    
    // 第二次固定点击
    let x2 = 1700;
    let y2 = 500;
    console.log("[花种-结束阶段] 第2次固定点击: (" + x2 + ", " + y2 + ")");
    inputHandler.clickCustom(x2, y2);
    sleep(1000);
    
    // 重置回准备阶段
    console.log("[花种-结束阶段] 完成，回到准备阶段");
    this.flowerPhase = "prepare";
    this.challengeClickCount = 0;
};

module.exports = AutoRocoBot;