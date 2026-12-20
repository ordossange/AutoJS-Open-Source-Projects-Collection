"ui";

//点击
// ===== 日志系统增强版 =====

// 日志等级定义
var LOG_LEVEL = {
    DEBUG: 1,
    INFO: 2,
    WARN: 3,
    ERROR: 4
};

// 当前日志等级阈值（调试用：LOG_LEVEL.DEBUG，正式可设为 LOG_LEVEL.INFO）
var CURRENT_LOG_LEVEL = LOG_LEVEL.DEBUG;

// 控制台打印日志（按等级）
function logWithLevel(level, tag, msg) {
    var prefix = "[" + tag + "] ";
    var logMsg = prefix + msg;

    if (level >= CURRENT_LOG_LEVEL) {
        console.log(logMsg);
    }
    if (level >= LOG_LEVEL.INFO) {
        toast(msg); // 提示信息等级以上的内容
    }
}

// 模拟清空控制台：每 N 秒打印空行代替真正清空（Auto.js 无清屏函数）
function startConsoleClear(intervalMs) {
    threads.start(function () {
        while (true) {
            sleep(intervalMs);
            console.log("\n\n\n\n\n\n\n\n\n\n【控制台已清空】\n\n\n\n\n\n\n\n\n\n");
        }
    });
}

// ===== 全局延迟配置（统一管理所有 sleep、查找、点击节奏） =====
var DelayConfig = {
    clickDelayMin: 100,           // 点击后最短延迟（模拟手动点完后停顿）
    clickDelayMax: 150,           // 点击后最长延迟
    findTimeout: 150,            // findOne 查找控件最大等待时间
    findFast: 100,              // 快速查找超时
    findSlow: 300,              // 较慢查找超时
    loopSleep: 150,               // 循环中每轮的等待时间（如立即购买刷新循环）
    stepSleep: 50,               // 各阶段之间默认停顿时间
    consoleClearInterval: 8000,   // 控制台“清空”时间（毫秒）
    retryMax: 100,                 // 每轮最大状态检测次数（即主流程循环次数）
    payStepRetry: 15,             // 支付阶段内子步骤最大尝试次数
    betweenRoundSleep: 0,       // 每轮之间的大延迟（完成或异常后等待时间）
    busyRefreshSleep: 80         // 忙点刷新间隔（for 立即购买循环，默认 80ms，与设置界面一致）
};
// ===== 全局运行控制开关 =====
var isRunning = false;  // 点击“开始/暂停”按钮后切换，用于控制主循环
// ===== 后台线程生命周期控制 =====
var keepRunning = true;   // 点击关闭时设为 false，主线程即刻结束
var mainLoopThread = null; // 保存后台线程对象，便于中断
// ===== 购买方式设置 =====
// "送到家" 或 "到店取"
// 默认购买方式改为到店取；实际值将从存储中载入，可在设置里修改
var purchaseMode = "到店取";
// 是否抢两端（加购数量为2）
var grabTwoItems = false;

// ===== 设置持久化（Auto.js Storage） =====
var settingsStore = storages.create("BuyScriptSettings");

// 载入持久化配置
function loadSettings() {
    DelayConfig.clickDelayMin = settingsStore.get("clickDelayMin", DelayConfig.clickDelayMin);
    DelayConfig.clickDelayMax = settingsStore.get("clickDelayMax", DelayConfig.clickDelayMax);
    DelayConfig.loopSleep    = settingsStore.get("loopSleep",    DelayConfig.loopSleep);
    DelayConfig.stepSleep    = settingsStore.get("stepSleep",    DelayConfig.stepSleep);
    DelayConfig.findFast     = settingsStore.get("findFast",     DelayConfig.findFast);
    DelayConfig.findSlow     = settingsStore.get("findSlow",     DelayConfig.findSlow);
    DelayConfig.busyRefreshSleep = settingsStore.get("busyRefreshSleep", DelayConfig.busyRefreshSleep);
    purchaseMode             = settingsStore.get("purchaseMode", purchaseMode);
    grabTwoItems             = settingsStore.get("grabTwoItems", grabTwoItems);
}

loadSettings();

// function clickAddButtonAfterNumber1() {
//     // 检查是否启用抢两端功能
//     if (!grabTwoItems) {
//         logWithLevel(LOG_LEVEL.DEBUG, "数量", "抢两端功能未启用，跳过数量调整");
//         return;
//     }

//     try {
//         // 先检查是否已经是数量2，如果是则无需点击
//         var numberTwoNodes = text("2").find().toArray();
//         if (numberTwoNodes.length > 0) {
//             logWithLevel(LOG_LEVEL.INFO, "数量", "数量已为2，无需点击加号");
//             return;
//         }

//         // 查找数量为1的节点
//         var numberNodes = text("1").find().toArray(); 
//         var numberNode = null;

//         for (var i = 0; i < numberNodes.length; i++) {
//             if (numberNodes[i].text() === "1") {
//                 numberNode = numberNodes[i];
//                 break;
//             }
//         }

//         if (!numberNode) {
//             logWithLevel(LOG_LEVEL.INFO, "数量", "未找到数量为1的控件，无需加号点击");
//             return;
//         }

//         var parent = numberNode.parent();
//         if (!parent) {
//             logWithLevel(LOG_LEVEL.WARN, "数量", "无法获取数量控件");
//             return;
//         }

//         var index = numberNode.indexInParent();
//         var addBtn = parent.child(index + 1);
//         if (!addBtn) {
//             logWithLevel(LOG_LEVEL.WARN, "数量", "未找到控件");
//             return;
//         }

//         var cls = addBtn.className();
//         if (cls === "android.widget.ImageView" || cls === "android.widget.Image") {
//             var bounds = addBtn.bounds();
//             click(bounds.centerX(), bounds.centerY());
//             logWithLevel(LOG_LEVEL.INFO, "数量", "成功点击加号控件，数量1→2 [" + cls + "]");
//             sleep(random(100, 150));
//         } else {
//             logWithLevel(LOG_LEVEL.WARN, "数量", "加号控件类型不匹配: " + cls);
//         }

//     } catch (e) {
//         logWithLevel(LOG_LEVEL.ERROR, "数量", "点击加号出错: " + e);
//     }
// }
function clickAddButtonToIncreaseByTwo() {
    try {
        // 查找数量为1的节点
        const numberNode = text("1").find().toArray().find(node => node.text() === "1");
        if (!numberNode) {
            logWithLevel(LOG_LEVEL.INFO, "数量", "未找到数量为1的控件");
            return;
        }

        // 查找加号按钮并点击两次
        const addBtn = numberNode.parent().child(numberNode.indexInParent() + 1);
        if (!addBtn) {
            logWithLevel(LOG_LEVEL.WARN, "数量", "未找到加号控件");
            return;
        }

        // 确保加号按钮为 ImageView 或 Image 类型
        if (["android.widget.ImageView", "android.widget.Image"].includes(addBtn.className())) {
            addBtn.click();  // 点击加号按钮（直接调用点击方法）
            // sleep(random(100, 150));  // 等待
            // addBtn.click();  // 再次点击加号按钮
            logWithLevel(LOG_LEVEL.INFO, "数量", "成功点击加号控件两次，数量1→2");
        } else {
            logWithLevel(LOG_LEVEL.WARN, "数量", "加号控件类型不匹配");
        }
    } catch (e) {
        logWithLevel(LOG_LEVEL.ERROR, "数量", "点击加号出错: " + e);
    }
}

// ===== 通用点击函数（带延迟与日志） =====
function safeClick(view, label) {
    measureTime(function () {
        if (!view) return;

        // 等待控件可点击 / 启用
        if (!view.enabled()) {
            view.waitForEnabled(1000);
        }

        // 先尝试 view.click()
        var ok = view.click();
        if (!ok) {
            // 若返回 false 则坐标点击兜底
            var b = view.bounds();
            click(b.centerX(), b.centerY());
        }

        var delay = random(DelayConfig.clickDelayMin, DelayConfig.clickDelayMax);
        logWithLevel(LOG_LEVEL.INFO, "🎯", "点击 " + label + " ✅️");
        // sleep(delay);  // 由调用方控制节奏
    }, "点击 " + label);
}

// ===== 强化点击（双击兜底） =====
function robustClick(view, label) {
    measureTime(function () {
        if (!view) return;
        if (!view.enabled()) view.waitForEnabled(1000);

        var b = view.bounds();
        view.click();
        sleep(50);
        click(b.centerX(), b.centerY());

        var delay = random(DelayConfig.clickDelayMin, DelayConfig.clickDelayMax);
        logWithLevel(LOG_LEVEL.INFO, "🎯", "兜底 " + label + " ✅️");
    }, "双击 " + label);
}

// ===== 性能统计函数（记录执行耗时） =====
function measureTime(fn, label) {
    label = label || "";
    var start = new Date().getTime();
    var result = fn();
    var end = new Date().getTime();
    var duration = end - start;
    logWithLevel(LOG_LEVEL.DEBUG, "TIME", label + " 用时: " + duration + "ms");
    return result;
}

// ===== 阶段识别函数（状态判断） =====
function currentPhase() {
    return measureTime(function () {
        if (text("确认信息并支付").exists()) return "确认支付";
        if (text("确认订单").exists()) return "确认订单";
        if (text("确定").exists()) return "弹窗已打开";
        if (text("购买方式").exists() && text("数量").exists()) return "购买弹窗";
        if (text("立即购买").exists()) return "商品界面";
        return "未知";
    }, "阶段识别");
}

// 根据 purchaseMode 选择购买方式
function chooseDeliveryMethod() {
    let targetText = purchaseMode;
    if (!targetText) return;
    let option = textContains(targetText).findOne(200);
    if (option) {
        safeClick(option, "购买方式-" + targetText);
        logWithLevel(LOG_LEVEL.INFO, "选项", "已选择购买方式: " + targetText);
    } else {
        logWithLevel(LOG_LEVEL.WARN, "选项", "未找到购买方式: " + targetText);
    }
}

// ===== 初始化控制台 =====
console.hide(); // 默认隐藏控制台
startConsoleClear(DelayConfig.consoleClearInterval);

// 记录控制台当前是否可见
var consoleVisible = false;
suspendedWindow();
// 将耗时的主循环放入子线程，防止阻塞 UI 线程
function startMainLoop() {
    mainLoopThread = threads.start(function () {
        while (keepRunning) {
            // 若未处于运行状态，则短暂休眠并继续监听
            if (!isRunning) {
                sleep(DelayConfig.stepSleep);
                continue;
            }
            logWithLevel(LOG_LEVEL.INFO, "🙆‍♂", "=== 开始新一轮购买流程 ===");

            var maxRetry = DelayConfig.retryMax;
            for (var i = 0; i < maxRetry; i++) {
                var phase = currentPhase();
                logWithLevel(LOG_LEVEL.INFO, "©︎", "当前阶段: " + phase);

                switch (phase) {
                    case "商品界面":
                        measureTime(function () {
                            var buyBtn = text("立即购买").findOne(DelayConfig.findTimeout);
                            if (buyBtn) {
                                robustClick(buyBtn, "✅️");
                            }
                        }, "✅️");
                        sleep(500);
                        break;

                    case "购买弹窗":
                        var boxOption = measureTime(function () {
                            return textContains("整盒").findOne(100);
                        }, "寻找 整盒");

                        if (boxOption) {
                            safeClick(boxOption, "整盒");
                            logWithLevel(LOG_LEVEL.INFO, "选项", "已选择整盒");
                        } else {
                            logWithLevel(LOG_LEVEL.WARN, "选项", "未找到整盒，继续执行购买流程");
                        }

                        // 选择购买方式
                        chooseDeliveryMethod();

                        // 处理数量调整（如果启用抢两端功能）
                        if (grabTwoItems) {
                            clickAddButtonToIncreaseByTwo();
                        }

                        // 循环点击立即购买，等待“确定”弹窗出现
                        while (true) {
                            if (!isRunning) break;  // 响应暂停
                            if (text("确定").exists()) {
                                measureTime(function () {
                                    var confirmBtn = text("确定").findOne(DelayConfig.findFast);
                                    robustClick(confirmBtn, "确定");
                                }, "点击 确定✅️");
                                break;
                            }

                            // var buyAgain = measureTime(function () {
                            //     return text("立即购买").findOne(DelayConfig.findSlow);
                            // }, "寻找 立即购买");

                            // if (buyAgain) {
                            //     safeClick(buyAgain, "立即购买刷新确定");
                            // }
                            if(text("立即购买").exists()){
                                // var buyNode = text("立即购买").findOne(DelayConfig.findFast);
                                // safeClick(buyNode, "立即购买刷新确定");
                                text("立即购买").click();
                                sleep(DelayConfig.busyRefreshSleep);
                                logWithLevel(LOG_LEVEL.INFO, "盲点刷新", "✅️");
                            }
                            
                        }
                        break;

                    case "弹窗已打开":
                        // 🚀 确定按钮已出现，快速完成必要操作后立即点击
                        logWithLevel(LOG_LEVEL.INFO, "🔥急速", "确定按钮已出现，执行急速操作流程");
                        
                        // 1️⃣ 快速选择整盒（如果存在）
                        var boxOption = measureTime(function () {
                            return textContains("整盒").findOne(50);  // 缩短查找时间
                        }, "急速寻找 整盒");
                        if (boxOption) {
                            safeClick(boxOption, "🔥急速整盒");
                            logWithLevel(LOG_LEVEL.INFO, "🔥急速", "已选择整盒");
                        }

                        // 2️⃣ 快速选择购买方式
                        chooseDeliveryMethod();

                        // 3️⃣ 快速数量调整（如果启用抢两端功能）
                        if (grabTwoItems) {
                            logWithLevel(LOG_LEVEL.INFO, "🔥急速", "执行数量调整 1→3");
                            clickAddButtonToIncreaseByTwo();
                        }

                        // 4️⃣ 最高优先级：立即点击确定按钮
                        measureTime(function () {
                            var confirmBtn = text("确定").findOne(DelayConfig.findFast);
                            if (confirmBtn) {
                                robustClick(confirmBtn, "🔥确定[最终执行]");
                                logWithLevel(LOG_LEVEL.INFO, "🔥最终", "所有操作完成，点击确定按钮");
                            } else {
                                logWithLevel(LOG_LEVEL.WARN, "🔥最终", "确定按钮消失，可能已被点击");
                            }
                        }, "点击 🔥确定[最终执行]✅️");
                        break;

                    case "确认订单":
                        logWithLevel(LOG_LEVEL.INFO, "阶段", "进入确认订单，等待下一阶段✅️");
                        break;

                    case "确认支付":
                        var maxStepRetry = DelayConfig.payStepRetry;
                        var stillInPay = true;

                        var attempt = 0;
                        while (attempt < maxStepRetry) {
                            if (!isRunning) break;  // 响应暂停
                            logWithLevel(LOG_LEVEL.DEBUG, "支付", "第 " + (attempt + 1) + " 次尝试确认支付");

                            if (text("确认信息并支付").exists()) {
                                var btnPay = text("确认信息并支付").findOne(DelayConfig.findTimeout);
                                if (btnPay) {
                                    safeClick(btnPay, "确认信息并支付✅️");
                                }
                            }

                            if (text("就是这家").exists()) {
                                var btnShop = text("就是这家").findOne(DelayConfig.findTimeout);
                                if (btnShop) {
                                    safeClick(btnShop, "就是这家✅️");
                                }
                            }

                            if (text("确认无误").exists()) {
                                var btnFinal = text("确认无误").findOne(DelayConfig.findTimeout);
                                if (btnFinal) {
                                    safeClick(btnFinal, "确认无误✅️");
                                    stillInPay = true;
                                }
                            }

                            // 全部按钮都不在，判断是否流程中断
                            if (
                                !text("确认信息并支付").exists() &&
                                !text("就是这家").exists() &&
                                !text("确认无误").exists()
                            ) {
                                logWithLevel(LOG_LEVEL.ERROR, "支付", "支付流程中断，退出当前流程✅️");
                                stillInPay = false;
                                break;
                            }

                            sleep(DelayConfig.loopSleep);
                            attempt++;
                        }

                        if (stillInPay) {
                            logWithLevel(LOG_LEVEL.INFO, "支付", "支付流程完成，准备下一轮✅️");
                        } else {
                            logWithLevel(LOG_LEVEL.WARN, "支付", "支付异常，结束本轮，重试下一轮✅️");
                        }

                        // sleep(DelayConfig.betweenRoundSleep);
                        i = DelayConfig.retryMax; // 跳出本轮
                        break;


                    case "未知":
                        logWithLevel(LOG_LEVEL.WARN, "阶段", "界面未知，稍后重试✅️");
                        break;
                }

                sleep(DelayConfig.stepSleep); // 每步之间的节奏控制
            }
        }
    }); // 线程结束
}

function suspendedWindow() {
    const btnSize = 40;
    const normalColor = "#AA444444"; // 灰
    const activeColor = "#AA00CC00"; // 绿

    let window = floaty.rawWindow(
        <vertical id="main_layout">
            <frame
                id="main_btn"
                w="40"
                h="40"
                margin="4"
            />
            <vertical id="menu_layout" visibility="gone">
                <frame id="btn_start_wrap" w="40" h="40" marginTop="6">
                    <text id="btn_start" text="开始" gravity="center" textColor="#FFFFFF" textSize="16sp"/>
                </frame>
                <frame id="btn_setting_wrap" w="40" h="40" marginTop="6">
                    <text id="btn_setting" text="设置" gravity="center" textColor="#FFFFFF" textSize="16sp"/>
                </frame>
                <frame id="btn_log_wrap" w="40" h="40" marginTop="6">
                    <text id="btn_log" text="日志" gravity="center" textColor="#FFFFFF" textSize="16sp"/>
                </frame>
                <frame id="btn_exit_wrap" w="40" h="40" marginTop="6">
                    <text id="btn_exit" text="关闭" gravity="center" textColor="#FFFFFF" textSize="16sp"/>
                </frame>
            </vertical>
        </vertical>
    );

    window.setPosition(300, device.height / 3);
    window.exitOnClose();
    setInterval(() => { }, 1000);

    // 设置主圆球样式
    function setBallColor(color) {
        let drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setColor(android.graphics.Color.parseColor(color));
        drawable.setCornerRadius(9999);
        window.main_btn.setBackgroundDrawable(drawable);
    }

    // 设置菜单按钮统一背景样式
    function setSquareBg(view) {
        let bg = new android.graphics.drawable.GradientDrawable();
        // 判断是否是退出按钮，设置红色，否则黑色
        let color = (view === window.btn_exit_wrap) ? "#AAFF0000" : "#AA000000";
        bg.setColor(android.graphics.Color.parseColor(color));
        bg.setCornerRadius(10);
        view.setBackgroundDrawable(bg);
    }
    // 设置圆球初始颜色
    setBallColor(normalColor);

    // 设置菜单按钮背景
    setSquareBg(window.btn_start_wrap);
    setSquareBg(window.btn_setting_wrap);
    setSquareBg(window.btn_log_wrap);
    setSquareBg(window.btn_exit_wrap);

    // ============== 设置悬浮窗 ==============
    let settingsWindow = null;

    function openSettingsWindow() {
        if (settingsWindow) return; // 已打开

        settingsWindow = floaty.rawWindow(
            <vertical bg="#DD000000">
                {/* 可拖拽的标题栏 */}
                <horizontal id="title_bar" bg="#FF333333" padding="8" gravity="center_vertical">
                    <text text="📱" textColor="#FFFFFF" textSize="16sp" marginRight="8"/>
                    <text text="速度参数设置" textColor="#FFFFFF" textSize="16sp" gravity="center" w="*"/>
                    <text text="✕" textColor="#FF6666" textSize="18sp" id="btn_title_close" padding="4"/>
                </horizontal>
                
                {/* 内容区域 */}
                <vertical padding="12">
                    <text text="通过下方滑块调节脚本点击、查找、循环等速度 (单位 ms)" textColor="#CCCCCC" textSize="12sp" gravity="center" marginTop="2"/>
                    <vertical marginTop="8">
                        <horizontal>
                            <text id="lbl_min" text="最小点击延迟: 100ms" textColor="#FFFFFF" textSize="14sp"/>
                            <text id="lbl_max" text="最大点击延迟: 150ms" textColor="#FFFFFF" textSize="14sp" marginLeft="10"/>
                        </horizontal>
                        <seekbar id="sb_min" max="1000" progress="100"/>
                        <seekbar id="sb_max" max="1000" progress="150"/>
                    </vertical>
                    <vertical marginTop="8">
                        <text id="lbl_loop" text="循环间隔: 150ms" textColor="#FFFFFF" textSize="14sp"/>
                        <seekbar id="sb_loop" max="2000" progress="150"/>
                    </vertical>
                    <vertical marginTop="4">
                        <text id="lbl_step" text="步骤间隔: 200ms" textColor="#FFFFFF" textSize="14sp"/>
                        <seekbar id="sb_step" max="2000" progress="200"/>
                    </vertical>
                    <vertical marginTop="4">
                        <text id="lbl_fast" text="快速查找超时: 100ms" textColor="#FFFFFF" textSize="14sp"/>
                        <seekbar id="sb_fast" max="1000" progress="100"/>
                    </vertical>
                    <vertical marginTop="4">
                        <text id="lbl_slow" text="慢速查找超时: 300ms" textColor="#FFFFFF" textSize="14sp"/>
                        <seekbar id="sb_slow" max="2000" progress="300"/>
                    </vertical>
                    <vertical marginTop="4">
                        <text id="lbl_busy" text="盲点刷新间隔: 80ms" textColor="#FFFFFF" textSize="14sp"/>
                        <seekbar id="sb_busy" max="2000" progress="80"/>
                    </vertical>

                    <text text="购买方式" textColor="#FFFFFF" textSize="14sp" marginTop="8"/>
                    <radiogroup id="rg_mode" orientation="horizontal">
                        <radio id="rb_home" text="送到家" checked="true" textColor="#FFFFFF"/>
                        <radio id="rb_store" text="到店取" textColor="#FFFFFF"/>
                    </radiogroup>
                    <checkbox id="cb_grab_two" text="抢两端 (加购数量为2)" textColor="#FFFFFF" checked="false"/>
                    <button id="btn_save" text="保存" marginTop="10"/>
                    <button id="btn_close" text="关闭" marginTop="4"/>
                    <button id="btn_debug" text="Debug" marginTop="4"/>
                </vertical>
            </vertical>
        );

        settingsWindow.setSize(-2, -2); // wrap_content
        settingsWindow.setTouchable(true); // 设置为可触摸
        
        // 获取保存的窗口位置，如果没有则使用默认位置
        let savedX = settingsStore.get("windowX", device.width / 4);
        let savedY = settingsStore.get("windowY", device.height / 4);
        settingsWindow.setPosition(savedX, savedY);
        
        // 拖拽功能变量
        let windowX = savedX, windowY = savedY;
        let downX = 0, downY = 0;
        let isDragging = false;
        
        // 标题栏拖拽事件
        settingsWindow.title_bar.setOnTouchListener(function(view, event) {
            switch (event.getAction()) {
                case event.ACTION_DOWN:
                    downX = event.getRawX();
                    downY = event.getRawY();
                    isDragging = false;
                    return true;
                    
                case event.ACTION_MOVE:
                    let moveX = event.getRawX() - downX;
                    let moveY = event.getRawY() - downY;
                    
                    // 如果移动距离超过10像素才认为是拖拽
                    if (Math.abs(moveX) > 10 || Math.abs(moveY) > 10) {
                        isDragging = true;
                        windowX += moveX;
                        windowY += moveY;
                        
                        // 限制窗口不能移出屏幕
                        windowX = Math.max(0, Math.min(windowX, device.width - 50));
                        windowY = Math.max(0, Math.min(windowY, device.height - 50));
                        
                        settingsWindow.setPosition(windowX, windowY);
                        downX = event.getRawX();
                        downY = event.getRawY();
                    }
                    return true;
                    
                case event.ACTION_UP:
                    if (!isDragging) {
                        // 如果不是拖拽，则可能是点击事件
                        return false;
                    }
                    // 保存窗口位置
                    settingsStore.put("windowX", windowX);
                    settingsStore.put("windowY", windowY);
                    return true;
            }
            return false;
        });
        
        // 标题栏关闭按钮
        settingsWindow.btn_title_close.on("click", () => {
            settingsWindow.close();
            settingsWindow = null;
        });

        // 保存按钮
        settingsWindow.btn_save.on("click", () => {
            try {
                const min = settingsWindow.sb_min.getProgress();
                const max = settingsWindow.sb_max.getProgress();
                const loop  = settingsWindow.sb_loop.getProgress();
                const step  = settingsWindow.sb_step.getProgress();
                const fast  = settingsWindow.sb_fast.getProgress();
                const slow  = settingsWindow.sb_slow.getProgress();
                const busy  = settingsWindow.sb_busy.getProgress();

                let valid = true;
                if (min > 0 && max >= min) {
                    DelayConfig.clickDelayMin = min;
                    DelayConfig.clickDelayMax = max;
                } else {
                    valid = false;
                }

                if (loop > 0) {
                    DelayConfig.loopSleep = loop;
                }

                if (step > 0) {
                    DelayConfig.stepSleep = step;
                }

                if (fast > 0) {
                    DelayConfig.findFast = fast;
                }
                if (slow > 0) {
                    DelayConfig.findSlow = slow;
                }

                if (busy > 0) {
                    DelayConfig.busyRefreshSleep = busy;
                }

                // 购买方式
                purchaseMode = settingsWindow.rg_mode.getCheckedRadioButtonId() === settingsWindow.rb_store.getId() ? "到店取" : "送到家";
                grabTwoItems = settingsWindow.cb_grab_two.isChecked();

                // === 持久化保存 ===
                settingsStore.put("clickDelayMin", DelayConfig.clickDelayMin);
                settingsStore.put("clickDelayMax", DelayConfig.clickDelayMax);
                settingsStore.put("loopSleep", DelayConfig.loopSleep);
                settingsStore.put("stepSleep", DelayConfig.stepSleep);
                settingsStore.put("findFast", DelayConfig.findFast);
                settingsStore.put("findSlow", DelayConfig.findSlow);
                settingsStore.put("busyRefreshSleep", DelayConfig.busyRefreshSleep);
                settingsStore.put("purchaseMode", purchaseMode);
                settingsStore.put("grabTwoItems", grabTwoItems);
                
                // 保存当前窗口位置
                settingsStore.put("windowX", windowX);
                settingsStore.put("windowY", windowY);

                if (valid) {
                    toast("设置已保存");
                } else {
                    toast("点击间隔输入无效");
                }
                // 更新标签显示（保存后同步当前值）
                settingsWindow.lbl_min.setText("最小点击延迟: " + DelayConfig.clickDelayMin + "ms");
                settingsWindow.lbl_max.setText("最大点击延迟: " + DelayConfig.clickDelayMax + "ms");
                // 保存后同步标签
                settingsWindow.lbl_loop.setText("循环间隔: " + DelayConfig.loopSleep + "ms");
                settingsWindow.lbl_step.setText("步骤间隔: " + DelayConfig.stepSleep + "ms");
                settingsWindow.lbl_fast.setText("快速查找超时: " + DelayConfig.findFast + "ms");
                settingsWindow.lbl_slow.setText("慢速查找超时: " + DelayConfig.findSlow + "ms");
                settingsWindow.lbl_busy.setText("忙点刷新间隔: " + DelayConfig.busyRefreshSleep + "ms");
            } catch (e) {
                toast("保存出错: " + e);
            }
        });

        // 调试按钮 (连续点击 5 次触发)
        let debugTap = 0;
        settingsWindow.btn_debug.on("click", () => {
            debugTap++;
            if(debugTap >= 5){
                debugTap = 0;
                // 隐藏/关闭设置面板再进入调试
                if(settingsWindow){
                    // 保存当前窗口位置
                    settingsStore.put("windowX", windowX);
                    settingsStore.put("windowY", windowY);
                    settingsWindow.close();
                    settingsWindow = null;
                }
                showDebugWindow();
            } else {
                toast("还差 " + (5 - debugTap) + " 次进入调试");
            }
        });

        // 底部关闭按钮
        settingsWindow.btn_close.on("click", () => {
            // 保存当前窗口位置
            settingsStore.put("windowX", windowX);
            settingsStore.put("windowY", windowY);
            settingsWindow.close();
            settingsWindow = null;
        });

        // 实时更新标签随滑块变化
        settingsWindow.sb_min.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser) {
                settingsWindow.lbl_min.setText("最小点击延迟: " + progress + "ms");
            },
            onStartTrackingTouch: function() {},
            onStopTrackingTouch: function() {}
        });
        settingsWindow.sb_max.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser) {
                settingsWindow.lbl_max.setText("最大点击延迟: " + progress + "ms");
            },
            onStartTrackingTouch: function() {},
            onStopTrackingTouch: function() {}
        });
        // 根据当前配置初始化滑块、标签和购买方式单选
        settingsWindow.sb_min.setProgress(DelayConfig.clickDelayMin);
        settingsWindow.lbl_min.setText("最小点击延迟: " + DelayConfig.clickDelayMin + "ms");
        settingsWindow.sb_max.setProgress(DelayConfig.clickDelayMax);
        settingsWindow.lbl_max.setText("最大点击延迟: " + DelayConfig.clickDelayMax + "ms");
        settingsWindow.sb_loop.setProgress(DelayConfig.loopSleep);
        settingsWindow.lbl_loop.setText("循环间隔: " + DelayConfig.loopSleep + "ms");
        settingsWindow.sb_step.setProgress(DelayConfig.stepSleep);
        settingsWindow.lbl_step.setText("步骤间隔: " + DelayConfig.stepSleep + "ms");
        settingsWindow.sb_fast.setProgress(DelayConfig.findFast);
        settingsWindow.lbl_fast.setText("快速查找超时: " + DelayConfig.findFast + "ms");
        settingsWindow.sb_slow.setProgress(DelayConfig.findSlow);
        settingsWindow.lbl_slow.setText("慢速查找超时: " + DelayConfig.findSlow + "ms");
        settingsWindow.sb_busy.setProgress(DelayConfig.busyRefreshSleep);
        settingsWindow.lbl_busy.setText("忙点刷新间隔: " + DelayConfig.busyRefreshSleep + "ms");

        if (purchaseMode === "到店取") {
            settingsWindow.rb_store.setChecked(true);
        } else {
            settingsWindow.rb_home.setChecked(true);
        }
        settingsWindow.cb_grab_two.setChecked(grabTwoItems);

        // loopSleep / stepSleep 滑块监听
        settingsWindow.sb_loop.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser) {
                settingsWindow.lbl_loop.setText("循环间隔: " + progress + "ms");
            },
            onStartTrackingTouch: function() {},
            onStopTrackingTouch: function() {}
        });
        settingsWindow.sb_step.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser) {
                settingsWindow.lbl_step.setText("步骤间隔: " + progress + "ms");
            },
            onStartTrackingTouch: function() {},
            onStopTrackingTouch: function() {}
        });
        settingsWindow.sb_fast.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser){
                settingsWindow.lbl_fast.setText("快速查找超时: " + progress + "ms");
            }, onStartTrackingTouch:function(){}, onStopTrackingTouch:function(){}
        });
        settingsWindow.sb_slow.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser){
                settingsWindow.lbl_slow.setText("慢速查找超时: " + progress + "ms");
            }, onStartTrackingTouch:function(){}, onStopTrackingTouch:function(){}
        });
        settingsWindow.sb_busy.setOnSeekBarChangeListener({
            onProgressChanged: function(seekBar, progress, fromUser){
                settingsWindow.lbl_busy.setText("忙点刷新间隔: " + progress + "ms");
            }, onStartTrackingTouch:function(){}, onStopTrackingTouch:function(){}
        });
    }

    // ===== 调试信息窗口 =====
    function showDebugWindow(){
        // 收集所有 TextView 文本
        let txtNodes = [];
        try{
            txtNodes = className("android.widget.TextView").find().toArray();
        }catch(e){}

        let texts = [];
        let emptyInfos = [];
        txtNodes.forEach(n=>{
            let t=n.text();
            if(t){
                texts.push(t);
            }else{
                emptyInfos.push(`${n.className()} bounds:${n.bounds().toString()}`);
            }
        });

        let hasBuy = texts.some(t=>t.includes("立即购买"));
        let count = txtNodes.length;

        let errMsg = "";
        if(count === 0){
            if(!auto.service){
                errMsg = "无法获取控件: 未开启无障碍服务";
            }else{
                errMsg = "未找到任何 TextView，可能界面无文本或被保护";
            }
        }

        let devInfo = [
            `分辨率: ${device.width} x ${device.height}`,
            `修订版本号(buildId): ${device.buildId}`,
            `主板(board): ${device.board}`,
            `品牌(brand): ${device.brand}`,
            `设备名称(device): ${device.device}`,
            `型号(model): ${device.model}`,
            `产品(product): ${device.product}`,
            `Bootloader版本: ${device.bootloader}`,
            `硬件名称(hardware): ${device.hardware}`,
            `唯一标识(fingerprint): ${device.fingerprint}`,
            `序列号(serial): ${device.serial}`,
            `系统API(sdkInt): ${device.sdkInt}`,
            `内部版本(incremental): ${device.incremental}`,
            `Android版本(release): ${device.release}`,
            `基准OS(baseOS): ${device.baseOS}`,
            `安全补丁(securityPatch): ${device.securityPatch}`,
            `开发代号(codename): ${device.codename}`,
        ].join("\n");

        let debugWin = floaty.rawWindow(
            <vertical padding="8" bg="#DD000000">
                <horizontal w="*" gravity="right">
                    <button id="btn_copy_dbg" text="复制"/>
                    <button id="btn_close_dbg" text="关闭" marginLeft="4"/>
                </horizontal>
                <scroll>
                    <vertical>
                        <text id="dev" textColor="#00FF00" textSize="14sp"/>
                        <text id="buy" textColor="#FFFF00" textSize="14sp" marginTop="4"/>
                        <text id="err" textColor="#FF4444" textSize="14sp" marginTop="4"/>
                        <text id="empty" textColor="#FFA500" textSize="12sp" marginTop="4"/>
                        <text id="layout" textColor="#00FFFF" textSize="12sp" marginTop="4"/>
                        <text id="content" textColor="#FFFFFF" textSize="12sp" marginTop="4"/>
                    </vertical>
                </scroll>
            </vertical>
        );

        debugWin.setSize(device.width*0.9, device.height*0.9);
        debugWin.setPosition(device.width*0.05, device.height*0.05);
        debugWin.dev.setText(devInfo);
        debugWin.buy.setText(`共检测到 ${count} 个 TextView, 是否存在 '立即购买': ` + (hasBuy ? "是" : "否"));
        debugWin.content.setText(texts.join("\n"));
        if(texts.length === 0){
            // 所有 TextView 为空，收集布局信息(例如 FrameLayout)
            let frames = className("android.widget.FrameLayout").find().toArray();
            let layoutLines = frames.map(n=>`${n.className()} bounds:${n.bounds().toString()}`);
            if(layoutLines.length>0){
                debugWin.layout.setText("FrameLayout 节点("+layoutLines.length+"):\n"+layoutLines.join("\n"));
            }else{
                debugWin.layout.setVisibility(8);
            }

            // 同时展示完整节点树信息（所有视图节点）
            let treeLines = txtNodes.map(n=>`${n.className()} desc:\"${n.desc()}\" bounds:${n.bounds().toString()}`);
            debugWin.empty.setText("节点树 (共"+treeLines.length+"个):\n"+treeLines.join("\n"));
        }else if(emptyInfos.length>0){
            debugWin.empty.setText("空文本节点("+emptyInfos.length+"):\n"+emptyInfos.join("\n"));
            debugWin.layout.setVisibility(8);
        }else{
            debugWin.empty.setVisibility(8);
            debugWin.layout.setVisibility(8);
        }
        debugWin.err.setText(errMsg);
        if(errMsg === ""){
            debugWin.err.setVisibility(8);
        }

        // 关闭按钮
        debugWin.btn_close_dbg.on("click", ()=>{
            debugWin.close();
        });

        // 复制按钮
        const copyTextArr = [devInfo, debugWin.buy.text(), errMsg, debugWin.empty.text(), debugWin.layout.text(), texts.join("\n")];
        const copyText = copyTextArr.filter(l=>l && l.length>0).join("\n-------------------\n");
        debugWin.btn_copy_dbg.on("click", ()=>{
            setClip(copyText);
            toast("调试信息已复制到剪贴板");
        });
    }

    // 拖动圆球逻辑
    let x, y, windowX, windowY, downTime;

    window.main_btn.setOnTouchListener((view, event) => {
        switch (event.getAction()) {
            case event.ACTION_DOWN:
                x = event.getRawX();
                y = event.getRawY();
                windowX = window.getX();
                windowY = window.getY();
                downTime = new Date().getTime();
                return true;
            case event.ACTION_MOVE:
                let dx = event.getRawX() - x;
                let dy = event.getRawY() - y;
                if (Math.abs(dx) > 3 || Math.abs(dy) > 3) {
                    window.setPosition(windowX + dx, windowY + dy);
                }
                return true;
            case event.ACTION_UP:
                let upTime = new Date().getTime();
                let dx2 = Math.abs(event.getRawX() - x);
                let dy2 = Math.abs(event.getRawY() - y);
                if (dx2 < 5 && dy2 < 5) {
                    if(upTime - downTime >= 600){
                        showDebugWindow();
                    }else{
                        toggleMenu();
                    }
                }
                return true;
        }
        return true;
    });

    function toggleMenu() {
        ui.run(() => {
            window.menu_layout.visibility = window.menu_layout.visibility === 0 ? 8 : 0;
        });
    }

    // 使用全局 isRunning 变量，不再在此处重新声明
    let taskEngine = null; // 保存完整版脚本对应的 Engine 对象

    // 点击事件绑定
    window.btn_start.setOnClickListener(() => {
        if (!isRunning) { // 当前暂停 → 准备开始
            isRunning = true;
            toast("开始运行");
            window.btn_start.setText("暂停");
            setBallColor(activeColor);

            // 如线程已不存在，重新创建
            if (!mainLoopThread) {
                keepRunning = true;
                startMainLoop();
            } else {
                // 线程仍在，但可能 keepRunning=false，被暂停
                keepRunning = true;
            }
        } else { // 当前运行 → 暂停
            isRunning = false;
            toast("已暂停");
            window.btn_start.setText("开始");
            setBallColor(normalColor);

            // 停止后台线程
            keepRunning = false;
            if (mainLoopThread) {
                mainLoopThread.interrupt();
                mainLoopThread = null;
            }
        }
        toggleMenu();
    });

    window.btn_setting.setOnClickListener(() => {
        if (settingsWindow) {
            // 如果面板已打开则直接关闭
            settingsWindow.close();
            settingsWindow = null;
        } else {
            openSettingsWindow();
        }
        toggleMenu();
    });

    window.btn_log.setOnClickListener(() => {
        consoleVisible = !consoleVisible;
        if (consoleVisible) {
            console.show();
            toast("日志已打开");
        } else {
            console.hide();
            toast("日志已隐藏");
        }
        toggleMenu();
    });

    window.btn_exit.setOnClickListener(() => {
        // 关闭前停止完整版脚本（若在运行）
        if (taskEngine) {
            taskEngine.forceStop();
            taskEngine = null;
        }
        // 终止后台循环
        keepRunning = false;
        isRunning = false;
        if (mainLoopThread) {
            mainLoopThread.interrupt();
            mainLoopThread = null;
        }
        toast("退出");
        window.close();
        exit();
    });
}
