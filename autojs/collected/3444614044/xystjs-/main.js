'use strict';

// ==================== dp转px工具函数 ====================
function dp2px(dp) {
    return Math.round(dp * context.getResources().getDisplayMetrics().density);
}

auto.waitFor();

// ==================== 自动获取当前设备分辨率 ====================
const W = device.width;
const H = device.height;

// 原始适配基准（内部使用，不需要你改）
const REF_W = 1080;
const REF_H = 2508;

// 按比例换算：把原始基准上的坐标映射到当前屏幕
function rx(refX) { return Math.round(refX * W / REF_W); }
function ry(refY) { return Math.round(refY * H / REF_H); }

log(`当前分辨率: ${W} x ${H}，自动适配中...`);

const CFG = {
    NUMBER_Y_MIN: H * (560 / 2508),
    NUMBER_Y_MAX: H * (760 / 2508),
    GESTURE_DUR: 80,
    GESTURE_X_RATIO: 0.028,
    GESTURE_Y1_RATIO: 0.016,
    GESTURE_Y2_RATIO: 0.044,
    CLICK_Y_OFFSET: ry(100),
    POLL_INTERVAL: 30,
    POST_GESTURE_WAIT: 120,
    BTN_CLICK_WAIT: 150,
    RESTART_WAIT: 900,
    REWARD_WAIT: 700,
    NO_NEW_QUESTION_TIMEOUT: 1000,
    CONTINUE_FAIL_THRESHOLD: 1,
    // 随机偏移范围（基于屏幕比例）
    RANDOM_OFFSET_X: rx(4),
    RANDOM_OFFSET_Y: ry(4),
    RANDOM_OFFSET_JITTER: rx(3),
    // 拖动判定阈值
    DRAG_THRESHOLD_X: rx(8),
    DRAG_THRESHOLD_Y: ry(8),
};

// ==================== 全局状态 ====================
let running = false;
let worker = null;
let floatWin = null;
let statusText = null;
let btnText = null;

// ==================== 悬浮窗 ====================
function createFloaty() {
    try {
        let btnSize = dp2px(52);
        let statW = dp2px(56);
        let statH = dp2px(18);
        let radius = dp2px(26);
        let statRadius = dp2px(4);
        let marginT = dp2px(2);
        let pad = dp2px(4);

        let window = floaty.window(
            <frame gravity="center" padding={pad + "px"}>
                <vertical>
                    <text id="btn" text="▶" textSize="22sp" textColor="#FFFFFF"
                          bg="#AA333333" w={btnSize + "px"} h={btnSize + "px"}
                          gravity="center" cornerRadius={radius + "px"} />
                    <text id="status" text="就绪" textSize="10sp" textColor="#FFFFFF"
                          bg="#AA000000" w={statW + "px"} h={statH + "px"}
                          gravity="center" marginTop={marginT + "px"} cornerRadius={statRadius + "px"} />
                </vertical>
            </frame>
        );

        window.setPosition(W - dp2px(60), Math.round(H / 2 - dp2px(60)));

        let btn = window.btn;
        let stat = window.status;
        btnText = btn;
        statusText = stat;

        let dragging = false;
        let offsetX = 0, offsetY = 0;

        btn.setOnTouchListener(function(view, event) {
            switch (event.getAction()) {
                case event.ACTION_DOWN:
                    dragging = false;
                    offsetX = event.getRawX() - window.getX();
                    offsetY = event.getRawY() - window.getY();
                    return true;
                case event.ACTION_MOVE:
                    let dx = Math.abs(event.getRawX() - offsetX - window.getX());
                    let dy = Math.abs(event.getRawY() - offsetY - window.getY());
                    if (dx > CFG.DRAG_THRESHOLD_X || dy > CFG.DRAG_THRESHOLD_Y) dragging = true;
                    if (dragging) {
                        window.setPosition(
                            Math.round(event.getRawX() - btnSize / 2),
                            Math.round(event.getRawY() - btnSize / 2)
                        );
                    }
                    return true;
                case event.ACTION_UP:
                    if (!dragging) {
                        if (!running) startScript();
                        else stopScript();
                    }
                    return true;
            }
            return false;
        });

        return window;
    } catch (e) {
        log("悬浮窗创建失败: " + e);
        toast("悬浮窗创建失败，请检查悬浮窗权限");
        return null;
    }
}

function updateStatus(text) {
    if (statusText) statusText.setText(text);
}

function updateBtn(text) {
    if (btnText) btnText.setText(text);
}

// ==================== 工具函数 ====================
function scanScreen() {
    let views = className("android.widget.TextView").find();
    let candidates = [];
    let button = null;
    const BTN_PRIORITY = ["开心收下", "继续", "继续PK", "再练一次"];
    const norm = (s) => s.replace(/[\s\u00A0\u3000]/g, "");

    for (let i = 0; i < views.length; i++) {
        let t = views[i].text();
        if (!t) continue;
        t = t.trim();
        if (!t) continue;
        let b = views[i].bounds();
        let cy = b.centerY();

        if (/^\d+$/.test(t) && cy >= CFG.NUMBER_Y_MIN && cy <= CFG.NUMBER_Y_MAX) {
            candidates.push({ text: t, cx: b.centerX(), cy: cy });
            continue;
        }

        if (!button) {
            let nt = norm(t);
            for (let p of BTN_PRIORITY) {
                if (nt === norm(p)) {
                    button = { text: p, cx: b.centerX(), cy: b.centerY(), bounds: b };
                    break;
                }
            }
        }
    }

    let numbers = null;
    if (candidates.length >= 2) {
        candidates.sort((a, b) => a.cx - b.cx);
        numbers = {
            a: parseInt(candidates[0].text),
            b: parseInt(candidates[1].text),
            leftCx: candidates[0].cx,
            leftCy: candidates[0].cy,
            sig: candidates[0].text + "?" + candidates[1].text
        };
    }

    return { numbers, button };
}

function clickUiObject(ui, tag) {
    try {
        if (ui.clickable()) {
            ui.click();
            log(`[${tag}] UiObject.click() 成功(自身)`);
            return true;
        }
        let p = ui.parent();
        while (p) {
            if (p.clickable()) {
                p.click();
                log(`[${tag}] UiObject.click() 成功(祖先)`);
                return true;
            }
            p = p.parent();
        }
    } catch (e) {
        log(`[${tag}] UiObject.click() 异常：${e}`);
    }
    let b = ui.bounds();
    click(b.centerX(), b.centerY());
    return true;
}

function tapOutsidePopup() {
    let x = Math.round(W / 2);
    let y = Math.round(H * 0.06);
    click(x, y);
    log(`[兜底] 点击外部区域(${x},${y})`);
}

function tryClickButton(btn) {
    if (!btn) return false;
    let isReward = (btn.text === "开心收下");

    if (isReward) {
        updateStatus("领奖中…");
        let ui = text("开心收下").findOne(300);
        if (!ui) {
            let views = className("android.widget.TextView").find();
            let norm = (s) => (s || "").replace(/[\s\u00A0\u3000]/g, "");
            for (let i = 0; i < views.length; i++) {
                let t = views[i].text();
                if (t && norm(t) === norm("开心收下")) { ui = views[i]; break; }
            }
        }
        if (ui) {
            clickUiObject(ui, "领奖");
        } else {
            // 按比例自适应兜底坐标（原始 760, 1267 @ 1080x2508）
            click(rx(760), ry(1267));
            log("[领奖] 未找到UiObject，使用坐标兜底(自适应)");
        }
        sleep(CFG.REWARD_WAIT);
        return true;
    }

    updateStatus("点击：" + btn.text);
    let rxOff = Math.round(random(-CFG.RANDOM_OFFSET_X, CFG.RANDOM_OFFSET_X));
    let ryOff = Math.round(random(-CFG.RANDOM_OFFSET_Y, CFG.RANDOM_OFFSET_Y));
    click(btn.cx + rxOff, btn.cy + ryOff);
    log(`点击了【${btn.text}】`);
    if (btn.text === "继续PK" || btn.text === "再练一次") {
        sleep(CFG.RESTART_WAIT);
    } else {
        sleep(CFG.BTN_CLICK_WAIT);
    }
    return true;
}

function drawGreater(cx, cy) {
    let dx = Math.round(W * CFG.GESTURE_X_RATIO);
    let dy1 = Math.round(H * CFG.GESTURE_Y1_RATIO);
    let dy2 = Math.round(H * CFG.GESTURE_Y2_RATIO);
    let j = () => Math.round(random(-CFG.RANDOM_OFFSET_JITTER, CFG.RANDOM_OFFSET_JITTER));
    gesture(CFG.GESTURE_DUR,
        [cx + j(), cy + j()],
        [cx + dx, cy + dy1],
        [cx + j(), cy + dy2]
    );
}

function drawLess(cx, cy) {
    let dx = Math.round(W * CFG.GESTURE_X_RATIO);
    let dy1 = Math.round(H * CFG.GESTURE_Y1_RATIO);
    let dy2 = Math.round(H * CFG.GESTURE_Y2_RATIO);
    let j = () => Math.round(random(-CFG.RANDOM_OFFSET_JITTER, CFG.RANDOM_OFFSET_JITTER));
    gesture(CFG.GESTURE_DUR,
        [cx + j(), cy + j()],
        [cx - dx, cy + dy1],
        [cx + j(), cy + dy2]
    );
}

// ==================== 主逻辑（工作线程） ====================
function startScript() {
    if (running) return;
    running = true;
    updateBtn("■");
    updateStatus("运行中…");

    worker = threads.start(function () {
        let lastSignature = "";
        let lastQuestion = null;
        let lastChangeTime = Date.now();
        let continueFailCount = 0;

        log("脚本启动...");

        while (running) {
            try {
                let { numbers, button } = scanScreen();

                if (button) {
                    if (button.text === "继续") {
                        continueFailCount++;
                        log(`[继续] 连续第${continueFailCount}次`);

                        if (continueFailCount >= CFG.CONTINUE_FAIL_THRESHOLD) {
                            updateStatus("兜底处理…");
                            log("[兜底] 强制关闭遮挡");
                            try { back(); } catch (e) {}
                            sleep(300);
                            tapOutsidePopup();
                            sleep(400);
                            let { button: btn2 } = scanScreen();
                            if (btn2 && btn2.text === "继续") {
                                log("[兜底] 精准点击继续");
                                let ui = text("继续").findOne(300);
                                if (ui) clickUiObject(ui, "继续·兜底");
                                else click(btn2.cx, btn2.cy);
                                sleep(CFG.BTN_CLICK_WAIT);
                            }
                            continueFailCount = 0;
                            lastSignature = "";
                            lastQuestion = null;
                            lastChangeTime = Date.now();
                            continue;
                        }
                    } else {
                        continueFailCount = 0;
                    }

                    tryClickButton(button);
                    continueFailCount = 0;
                    lastSignature = "";
                    lastQuestion = null;
                    lastChangeTime = Date.now();
                    continue;
                }

                continueFailCount = 0;

                if (!numbers) {
                    updateStatus("等待题目…");
                    sleep(CFG.POLL_INTERVAL);
                    continue;
                }

                if (numbers.sig !== lastSignature) {
                    lastSignature = numbers.sig;
                    lastQuestion = numbers;
                    lastChangeTime = Date.now();

                    let targetX = numbers.leftCx;
                    let targetY = numbers.leftCy + CFG.CLICK_Y_OFFSET;
                    let result = numbers.a > numbers.b ? '大于' : '小于';
                    updateStatus(`${numbers.a} ${result} ${numbers.b}`);
                    log(`答题：${numbers.a} ? ${numbers.b} → ${result}`);

                    if (numbers.a > numbers.b) drawGreater(targetX, targetY);
                    else drawLess(targetX, targetY);
                    sleep(CFG.POST_GESTURE_WAIT);
                    continue;
                }

                let idle = Date.now() - lastChangeTime;
                if (idle >= CFG.NO_NEW_QUESTION_TIMEOUT && lastQuestion) {
                    updateStatus("重答…");
                    log(`超时重答：${lastQuestion.a} ? ${lastQuestion.b}`);
                    let targetX = lastQuestion.leftCx;
                    let targetY = lastQuestion.leftCy + CFG.CLICK_Y_OFFSET;
                    if (lastQuestion.a > lastQuestion.b) drawGreater(targetX, targetY);
                    else drawLess(targetX, targetY);
                    lastChangeTime = Date.now();
                    sleep(CFG.POST_GESTURE_WAIT);
                    continue;
                }

                sleep(CFG.POLL_INTERVAL);

            } catch (e) {
                log("循环异常: " + e);
                sleep(200);
            }
        }

        updateStatus("已停止");
        updateBtn("▶");
        log("脚本已停止");
    });
}

function stopScript() {
    if (!running) return;
    running = false;
    updateStatus("正在停止…");
    if (worker) {
        worker.interrupt();
        worker = null;
    }
    updateBtn("▶");
    updateStatus("已暂停");
    log("脚本已暂停");
}

// ==================== 音量键退出 ====================
events.setKeyInterceptionEnabled("volume_up", true);
events.observeKey();
events.onKeyDown("volume_up", () => {
    log("音量上键 → 退出");
    running = false;
    if (worker) worker.interrupt();
    if (floatWin) floatWin.close();
    exit();
});

// ==================== 入口 ====================
log("正在创建悬浮窗...");
floatWin = createFloaty();

if (!floatWin) {
    toast("无法创建悬浮窗，脚本退出");
    exit();
}

log("悬浮窗已创建，点击 ▶ 开始");
updateStatus("点击开始");
