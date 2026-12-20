/**
 * ============================================================
 *  多闪自动续火花脚本 — AutoJs6
 *  适配机型: iQOO 11S (屏幕分辨率 1440×3200)
 *  功能: 打开多闪→滑到底部→点击好友→自动发消息→返回→循环→锁屏
 * ============================================================
 *
 * 使用说明:
 *   1. 将此脚本导入 AutoJs6
 *   2. 首次使用请校准【坐标配置区】的点击坐标
 *   3. 修改【配置区】的好友数量
 *   4. 选择运行模式：正常模式 / 调试模式
 *   5. AutoJs6 需开启「无障碍服务」权限
 *
 * ============================================================
 */

auto();
device.keepScreenDim();

// ============================================================
//  ╔═══════════════════════════════════════════════════════╗
//  ║            ★ 配置区 — 请根据实际情况修改 ★            ║
//  ╚═══════════════════════════════════════════════════════╝
// ============================================================

// ---------- ★ 运行模式 ★ ----------
//  false = 正常模式：自动点击发送，结束后锁屏
//  true  = 调试模式：只点击好友不发送，等30秒让你观察
const DEBUG_MODE = false;                  // ★ true=调试  false=正常 ★

// ---------- 多闪APP包名 ----------
const APP_PACKAGE = "my.maya.android";

// ---------- ★ 好友数量 ★ ----------
const FRIEND_COUNT = 11;               // ★ 要发给几个人就写几 ★

// ---------- ★ 延时配置（单位: 毫秒） ★ ----------
const DELAY_LAUNCH_APP   = 3000;    // 启动APP后等待
const DELAY_PAGE_SWITCH  = 2000;    // 页面切换后等待
const DELAY_AFTER_CLICK  = 2000;    // 点击好友后等待聊天窗口加载
const DELAY_AFTER_SEND   = 2000;    // 发送完成后等待
const DELAY_DEBUG_WAIT   = 30000;   // ★ 调试模式等待时间(ms) ★

// ============================================================
//  ╔═══════════════════════════════════════════════════════╗
//  ║       ★ 坐标配置区 — iQOO 11S (1440×3200) ★         ║
//  ║       【首次使用必须校准，用指针位置获取 x,y】         ║
//  ╚═══════════════════════════════════════════════════════╝
// ============================================================

// --- ★ 好友列表点击位置（最后一个好友的行中心）★ ---
const MSG_CLICK_X = 555;     // ★ 点击 x
const MSG_CLICK_Y = 2080;    // ★ 点击 y

// --- ★ 聊天窗口"续火花"按钮位置（点击后自动发消息）★ ---
const SPARK_BTN_X = 690;     // ★ 续火花按钮 x
const SPARK_BTN_Y = 2100;    // ★ 续火花按钮 y

// --- 首次进好友列表：往下滑到底部 ---
const FIRST_SCROLL_X      = 555;
const FIRST_SCROLL_Y_FROM = 1800;   // ★ 起点 y
const FIRST_SCROLL_Y_TO   = 1635;    // ★ 终点 y
const FIRST_SCROLL_DUR    = 500;    // ★ 滑动时长

// --- ★ 返回后微滑（补偿返回时列表上移的偏差）★ ---
//  返回好友列表后，往下微滑一段，让下一个好友对准点击位置
const RETURN_SCROLL_X         = 555;
const RETURN_SCROLL_DISTANCE  = -115;    // ★ 微滑距离(像素)，校准后修改 ★
const RETURN_SCROLL_DUR       = 300;

// --- 返回按钮（左上角 ←）---
const BACK_BTN_X = 60;
const BACK_BTN_Y = 170;


// ============================================================
//  ║                   工具函数                           ║
//  ╚═══════════════════════════════════════════════════════╝
// ============================================================

function log(msg, showToast) {
    let time = new Date().toLocaleTimeString("zh-CN", { hour12: false });
    console.log("[" + time + "] " + msg);
    if (showToast) toast(msg);
}

function safeClick(x, y) {
    click(x + random(-3, 3), y + random(-3, 3));
}


// ============================================================
//  ║                    主流程                             ║
//  ╚═══════════════════════════════════════════════════════╝
// ============================================================

function main() {
    log("多闪自动续火花 启动 (" + (DEBUG_MODE ? "调试" : "正常") + ")", true);

    // ---- 1. 启动多闪 ----
    log("[1/3] 启动多闪...");
    app.launchPackage(APP_PACKAGE);
    sleep(DELAY_LAUNCH_APP);

    // ---- 2. 首次滑动到底部 ----
    log("[2/3] 滑动到底部...");
    swipe(FIRST_SCROLL_X, FIRST_SCROLL_Y_FROM,
          FIRST_SCROLL_X, FIRST_SCROLL_Y_TO,
          FIRST_SCROLL_DUR);
    sleep(1500);

    // ---- 3. 循环: 点击好友 → 发消息 → 返回 → 微滑 ----
    log("开始循环 " + FRIEND_COUNT + " 个好友", true);

    for (let i = 0; i < FRIEND_COUNT; i++) {
        log("[" + (i + 1) + "/" + FRIEND_COUNT + "]", true);

        // 第2个起：返回 → 微滑到底部
        if (i > 0) {
            log("  返回...");
            safeClick(BACK_BTN_X, BACK_BTN_Y);
            sleep(DELAY_PAGE_SWITCH);

            log("  微滑到底部...");
            swipe(RETURN_SCROLL_X,
                  MSG_CLICK_Y,
                  RETURN_SCROLL_X,
                  MSG_CLICK_Y - RETURN_SCROLL_DISTANCE,
                  RETURN_SCROLL_DUR);
            sleep(1000);
        }

        // 点击好友
        log("  点击好友...");
        safeClick(MSG_CLICK_X, MSG_CLICK_Y);
        sleep(DELAY_AFTER_CLICK);

        // 点击续火花按钮
        if (!DEBUG_MODE) {
            log("  点击续火花...");
            safeClick(SPARK_BTN_X, SPARK_BTN_Y);
            sleep(DELAY_AFTER_SEND);
            log("  已发送", true);
        } else {
            log("  ★ 调试: 已点击好友，未发续火花。等" + (DELAY_DEBUG_WAIT / 1000) + "秒", true);
            sleep(DELAY_DEBUG_WAIT);
        }
    }

    // ---- 结束 ----
    log("全部完成", true);
    safeClick(BACK_BTN_X, BACK_BTN_Y);
    sleep(DELAY_PAGE_SWITCH);

    if (!DEBUG_MODE) {
        log("  锁屏...");
        device.lockScreen();
    }

    log("脚本执行完毕", true);
}

main();
