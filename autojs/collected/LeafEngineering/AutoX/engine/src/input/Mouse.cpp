#include "input/Mouse.h"
#include "core/Config.h"
#include "core/Logger.h"
#include <Windows.h>
#include <thread>
#include <chrono>
#include <cmath>
#include <atomic>

namespace ax {

static void sleepSec(double sec) {
    if (sec <= 0.0) return;
    // 全局速度倍率：倍率越大耗时越短
    sec /= (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
    std::this_thread::sleep_for(std::chrono::duration<double>(sec));
}

// 分片睡眠（50ms 一片）：滚轮分步滚动这类较长动画期间也能响应停止热键
static void sleepChunked(double sec) {
    if (sec <= 0.0) return;
    sec /= (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
    while (sec > 0.0 && !g_cfg.stop) {
        double chunk = (std::min)(sec, 0.05);
        std::this_thread::sleep_for(std::chrono::duration<double>(chunk));
        sec -= chunk;
    }
}

// 滚轮（中键）是否处于本程序按下的状态（「滚轮按下」置位，「滚轮松开」/自动松开复位）
static bool g_wheelHeld = false;

// 审计修复：记录本程序按下的左/右/中键，供停止/异常时 releaseAll 补发松开（仅脚本线程访问）
static bool g_btnHeld[3] = { false, false, false };

// P0-3：SendInput 失败标记（Executor 在动作后取走并记录「已派发但未生效」）
static std::atomic<bool> g_inputFailed{ false };

Point Mouse::getPos() {
    POINT pt{};
    GetCursorPos(&pt);
    return { pt.x, pt.y };
}

bool Mouse::sendEvent(DWORD flags, DWORD data) {
    INPUT in{};
    in.type = INPUT_MOUSE;
    in.mi.dwFlags = flags;
    in.mi.mouseData = data;
    const bool ok = SendInput(1, &in, sizeof(INPUT)) >= 1;
    if (!ok) {
        g_inputFailed = true;
        g_log.warn("鼠标: SendInput 失败（flags=" + std::to_string(flags) + "，错误码 "
                   + std::to_string((long long)GetLastError()) + "）");
    }
    return ok;
}

bool Mouse::takeInputFailed() {
    return g_inputFailed.exchange(false);
}

void Mouse::simulateMove(const Point& target, double duration) {
    if (duration < 0.0) duration = g_cfg.default_move_duration;
    duration /= (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);

    Point start = getPos();
    const int steps = (std::max)(1, (int)(duration / 0.01)); // 约每 10ms 一步
    for (int i = 1; i <= steps; ++i) {
        double t = (double)i / steps;
        int x = start.x + (int)std::lround((target.x - start.x) * t);
        int y = start.y + (int)std::lround((target.y - start.y) * t);
        SetCursorPos(x, y);
        if (i < steps)
            std::this_thread::sleep_for(std::chrono::duration<double>(duration / steps));
    }
}

void Mouse::moveTo(const Point& p, bool simulate, double duration) {
    if (simulate) simulateMove(p, duration);
    else          SetCursorPos(p.x, p.y);
    g_log.debug("鼠标移动到 X" + std::to_string(p.x) + "Y" + std::to_string(p.y));
}

void Mouse::moveBy(const Point& offset, bool simulate, double duration) {
    Point cur = getPos();
    moveTo({ cur.x + offset.x, cur.y + offset.y }, simulate, duration);
}

static void buttonFlags(MouseButton btn, DWORD& downFlag, DWORD& upFlag) {
    switch (btn) {
    case MouseButton::Right:  downFlag = MOUSEEVENTF_RIGHTDOWN; upFlag = MOUSEEVENTF_RIGHTUP; break;
    case MouseButton::Middle: downFlag = MOUSEEVENTF_MIDDLEDOWN; upFlag = MOUSEEVENTF_MIDDLEUP; break;
    default:                  downFlag = MOUSEEVENTF_LEFTDOWN;  upFlag = MOUSEEVENTF_LEFTUP;  break;
    }
}

void Mouse::down(MouseButton btn, double pause) {
    DWORD d, u; buttonFlags(btn, d, u);
    const bool ok = sendEvent(d);
    int bi = (int)btn;
    if (bi < 0 || bi > 2) bi = 0; // 与 buttonFlags 的 default（左键）保持一致，防数组越界
    if (ok) {
        g_btnHeld[bi] = true; // 审计修复：只在注入成功时记录按下状态，供 releaseAll 使用
        if (btn == MouseButton::Middle) g_wheelHeld = true; // 中键按下（含通用「鼠标按下」）→ 记录滚轮按住状态
    } else {
        g_log.warn("鼠标按下: 输入注入失败，未记录按下状态");
    }
    g_log.debug("鼠标按下 键=" + std::to_string((int)btn));
    if (pause > 0.0) sleepSec(pause); // 按下后停顿（参数第 5 段）
}

void Mouse::up(MouseButton btn, double pause) {
    DWORD d, u; buttonFlags(btn, d, u);
    const bool ok = sendEvent(u);
    int bi = (int)btn;
    if (bi < 0 || bi > 2) bi = 0;
    if (ok) {
        g_btnHeld[bi] = false; // 审计修复：复位按下状态
        if (btn == MouseButton::Middle) g_wheelHeld = false; // 中键松开（含通用「鼠标松开」）→ 复位
    } else {
        // P0-3：松开注入失败时保留按下状态，供 releaseAll 再次补偿，而不是静默丢失
        g_log.warn("鼠标松开: 输入注入失败，保留按下状态以便补偿释放");
    }
    g_log.debug("鼠标松开 键=" + std::to_string((int)btn));
    if (pause > 0.0) sleepSec(pause); // 松开后停顿（参数第 5 段）
}

bool Mouse::releaseAll() {
    // 审计修复：停止/异常时补发已按下鼠标键的松开，防止左键/中键一直按住
    bool allOk = true;
    bool released = false;
    for (int i = 0; i < 3; ++i) {
        if (!g_btnHeld[i]) continue;
        up((MouseButton)i);
        released = true;
        if (g_btnHeld[i]) allOk = false; // 仍保持按下 = 本次释放失败
    }
    if (released) g_log.warn("鼠标: 已补发松开残留按键（停止/异常释放）");
    return allOk;
}

void Mouse::click(MouseButton btn, const Point* target, bool simulate, double duration, double interval) {
    if (target) moveTo(*target, simulate, duration);
    down(btn);
    sleepSec(interval < 0.0 ? g_cfg.default_click_interval : interval);
    up(btn);
    g_log.debug("鼠标点击 键=" + std::to_string((int)btn));
}

void Mouse::doubleClick(MouseButton btn, const Point* target, bool simulate,
                        double duration, double clickGap, double pressInterval) {
    if (clickGap < 0.0) {
        // 审计修复：参考系统双击时间，系统双击速度调快时避免两次单击间隔过长被拆成两次单击
        clickGap = g_cfg.default_click_interval;
        double sysGap = GetDoubleClickTime() / 1000.0 * 0.8;
        if (sysGap > 0.0 && sysGap < clickGap) clickGap = sysGap;
    }
    double gap = (pressInterval < 0.0) ? g_cfg.default_click_interval : pressInterval;
    if (target) moveTo(*target, simulate, duration);
    down(btn); sleepSec(gap); up(btn);
    sleepSec(clickGap);                       // 两个单击中间的间隔
    down(btn); sleepSec(gap); up(btn);
    g_log.debug("鼠标双击 键=" + std::to_string((int)btn));
}

void Mouse::wheel(double notches, double duration) {
    // notches 单位是"格"，每格 mouse_wheel_delta（默认 120）
    long total = (long)std::lround(notches * g_cfg.mouse_wheel_delta);
    // 「滚轮按下」后若没手动「滚轮松开」，滚动时自动松开中键，防止滚轮一直卡在按下状态
    if (g_wheelHeld) {
        up(MouseButton::Middle);
        g_wheelHeld = false;
        g_log.info("滚轮滑动: 已自动松开滚轮（中键）");
    }
    if (total == 0) return;
    if (duration < 0.0) {
        // 空/负 = 一次性发送（原行为）
        sendEvent(MOUSEEVENTF_WHEEL, (DWORD)total);
    } else {
        // 分步滚动：步数 = 滚动格数（上限 60），每步量均分，步间隔 = 总耗时 / 步数；
        // 步间用 50ms 分片睡眠，期间按 ESC 可立即中断。
        int steps = (int)std::ceil(std::fabs(notches));
        if (steps < 1) steps = 1;
        if (steps > 60) steps = 60;
        double gap = (duration > 0.0 ? duration / steps : 0.0);
        long sent = 0;
        for (int i = 0; i < steps && !g_cfg.stop; ++i) {
            long cur = (i + 1 == steps) ? (total - sent) : (total / steps);
            if (cur != 0) {
                sendEvent(MOUSEEVENTF_WHEEL, (DWORD)cur);
                sent += cur;
            }
            if (i + 1 < steps) sleepChunked(gap);
        }
    }
    g_log.debug("滚轮滑动 量=" + std::to_string(notches)
                + (duration >= 0.0 ? (" 耗时=" + std::to_string(duration) + "s") : ""));
}

void Mouse::wheelDown(const Point* target, bool simulate, double duration, double pause) {
    if (target) moveTo(*target, simulate, duration);
    down(MouseButton::Middle); // down 内部已置 g_wheelHeld
    if (pause > 0.0) sleepSec(pause);
}

void Mouse::wheelUp(const Point* target, bool simulate, double duration, double pause) {
    if (target) moveTo(*target, simulate, duration);
    up(MouseButton::Middle); // up 内部已复位 g_wheelHeld
    if (pause > 0.0) sleepSec(pause);
}

void Mouse::wheelClick(const Point* target, bool simulate, double duration, double interval) {
    if (target) moveTo(*target, simulate, duration);
    down(MouseButton::Middle);
    sleepSec(interval < 0.0 ? g_cfg.default_click_interval : interval);
    up(MouseButton::Middle);
}

void Mouse::drag(MouseButton btn, const Point& target, bool simulate, double duration) {
    down(btn);
    // sim=1 平滑移动（多数程序需要带过程才识别为拖动）；sim=0 瞬移（duration 忽略）
    if (simulate)
        simulateMove(target, duration < 0.0 ? g_cfg.default_move_duration : duration);
    else
        moveTo(target);
    up(btn);
    g_log.debug("鼠标拖拽 键=" + std::to_string((int)btn)
                + " 到 X" + std::to_string(target.x) + "Y" + std::to_string(target.y));
}

} // namespace ax
