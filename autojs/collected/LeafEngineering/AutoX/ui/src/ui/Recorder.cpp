#include "ui/Recorder.h"
#include "ui/Schema.h"
#include "ui/UiRender.h" // 审计修复2：插入步骤后走统一结构变动通知（renumber/goto 同步/断点平移）
#include "core/Config.h" // 审计修复：参数分隔符跟随 g_cfg.division
#include "core/Logger.h" // 审计修复：钩子安装失败 / 无法识别的键写日志
#include <Windows.h>
#include <atomic>
#include <chrono>
#include <cmath>
#include <cstdio>
#include <cstdlib>
#include <deque>
#include <mutex>
#include <thread>

namespace axui {

// ================= 事件模型 =================

struct REvent {
    enum class Kind { KeyDown, KeyUp, MouseDown, MouseUp, Wheel } kind;
    DWORD vk = 0;        // 按键 VK
    int   btn = 0;       // 鼠标按键：1左 2右 4中
    int   wheel = 0;     // 滚轮（每格 ±120）
    POINT pos{};         // 鼠标位置
    long long t = 0;     // QPC 时间戳（毫秒）
};

static std::mutex              g_mtx;
static std::deque<REvent>      g_queue;
static HHOOK                   g_kHook = nullptr, g_mHook = nullptr;
static std::thread             g_thread;
static std::atomic<bool>       g_active{ false };
static std::atomic<bool>       g_stopReq{ false };
static std::atomic<int>        g_hookState{ 0 }; // 钩子安装结果：0=安装中 1=成功 -1=失败
static LARGE_INTEGER           g_freq{};
static long long               g_epochMs = 0;

// ================= 录制状态（只在主线程使用） =================

struct RecState {
    int mods = 0;              // 当前按住的修饰符（位：1 ctrl 2 shift 4 alt 8 win）
    POINT downPos{};
    int downBtn = 0;
    long long lastEmit = -1;   // 上一步的事件时间（用于填充执行前延迟）
    int wheelAcc = 0;          // 滚轮累计（原始 delta）
    long long wheelT = 0;      // 最近一次滚轮事件时间
    DWORD pendingVk = 0;       // 等待松开的键（VK 原始码；过滤自动重复/错配 KeyUp）
    std::string pendingKey;    // 等待松开的键（引擎键名）
    long long keyT = 0;        // 挂起键的按下时间
    int keyMods = 0;           // 挂起键按下时的修饰符快照
};
static RecState g_rs;

// 最近一次 recPoll 的编辑器：UI「■ 停止」路径没有 app 参数，
// 审计修复：recStop 靠它把停止前已入队的事件结算成步骤
static UiApp* s_lastApp = nullptr;

static void drainEvents(UiApp& app);
static void flushAllPending(UiApp& app);

static long long nowMs() {
    LARGE_INTEGER c;
    QueryPerformanceCounter(&c);
    return (long long)((c.QuadPart - g_epochMs) * 1000.0 / (double)g_freq.QuadPart);
}

// ================= 钩子回调 =================

static LRESULT CALLBACK keyProc(int code, WPARAM wp, LPARAM lp) {
    if (code == HC_ACTION) {
        KBDLLHOOKSTRUCT* k = (KBDLLHOOKSTRUCT*)lp;
        REvent e;
        e.kind = (wp == WM_KEYDOWN || wp == WM_SYSKEYDOWN) ? REvent::Kind::KeyDown : REvent::Kind::KeyUp;
        e.vk = k->vkCode;
        e.t = nowMs();
        if (e.kind == REvent::Kind::KeyDown && e.vk == VK_ESCAPE) g_stopReq = true; // ESC 停止录制
        std::lock_guard<std::mutex> lk(g_mtx);
        g_queue.push_back(e);
    }
    return CallNextHookEx(g_kHook, code, wp, lp);
}

static LRESULT CALLBACK mouseProc(int code, WPARAM wp, LPARAM lp) {
    if (code == HC_ACTION) {
        MSLLHOOKSTRUCT* m = (MSLLHOOKSTRUCT*)lp;
        REvent e;
        e.t = nowMs();
        e.pos = m->pt;
        switch (wp) {
        case WM_LBUTTONDOWN:  e.kind = REvent::Kind::MouseDown; e.btn = 1; break;
        case WM_LBUTTONUP:    e.kind = REvent::Kind::MouseUp;   e.btn = 1; break;
        case WM_RBUTTONDOWN:  e.kind = REvent::Kind::MouseDown; e.btn = 2; break;
        case WM_RBUTTONUP:    e.kind = REvent::Kind::MouseUp;   e.btn = 2; break;
        case WM_MBUTTONDOWN:  e.kind = REvent::Kind::MouseDown; e.btn = 4; break;
        case WM_MBUTTONUP:    e.kind = REvent::Kind::MouseUp;   e.btn = 4; break;
        case WM_MOUSEWHEEL:   e.kind = REvent::Kind::Wheel; e.wheel = (short)HIWORD(m->mouseData); break;
        default: return CallNextHookEx(g_mHook, code, wp, lp); // 移动事件不录
        }
        std::lock_guard<std::mutex> lk(g_mtx);
        g_queue.push_back(e);
    }
    return CallNextHookEx(g_mHook, code, wp, lp);
}

// ================= 启动 / 停止 =================

static void hookThread() {
    g_kHook = SetWindowsHookExW(WH_KEYBOARD_LL, keyProc, GetModuleHandleW(nullptr), 0);
    g_mHook = SetWindowsHookExW(WH_MOUSE_LL, mouseProc, GetModuleHandleW(nullptr), 0);
    // 审计修复：检查钩子安装结果，失败时卸载已装的一半并回滚，不再假装"录制中"
    if (!g_kHook || !g_mHook) {
        if (g_kHook) { UnhookWindowsHookEx(g_kHook); g_kHook = nullptr; }
        if (g_mHook) { UnhookWindowsHookEx(g_mHook); g_mHook = nullptr; }
        g_hookState = -1;
        return;
    }
    MSG msg;
    // 先建立线程消息队列，保证 recStop 的 PostThreadMessage 一定能唤醒本线程
    PeekMessageW(&msg, nullptr, WM_USER, WM_USER, PM_NOREMOVE);
    g_hookState = 1;
    while (g_active && GetMessageW(&msg, nullptr, 0, 0) > 0) {
        TranslateMessage(&msg);
        DispatchMessageW(&msg);
    }
    if (g_kHook) UnhookWindowsHookEx(g_kHook);
    if (g_mHook) UnhookWindowsHookEx(g_mHook);
    g_kHook = g_mHook = nullptr;
}

bool recStart() {
    if (g_active) return false;
    if (g_thread.joinable()) g_thread.join(); // 回收上一次启动失败残留的线程
    QueryPerformanceFrequency(&g_freq);
    LARGE_INTEGER c;
    QueryPerformanceCounter(&c);
    g_epochMs = c.QuadPart;
    g_stopReq = false;
    g_hookState = 0;
    {
        std::lock_guard<std::mutex> lk(g_mtx);
        g_queue.clear();
    }
    // 审计修复：每次开始录制重置全部录制状态（原来 g_rs 跨会话残留修饰位/旧时间戳/挂起键）
    g_rs = RecState{};
    g_active = true;
    g_thread = std::thread(hookThread);
    // 审计修复：等钩子线程回报安装结果（最多 500ms）；失败则回滚并返回 false
    for (int i = 0; i < 500 && g_hookState.load() == 0; ++i)
        std::this_thread::sleep_for(std::chrono::milliseconds(1));
    if (g_hookState.load() != 1) {
        g_active = false; // 超时情况让线程的 GetMessage 循环立即退出
        if (g_thread.joinable()) g_thread.join();
        g_hookState = 0;
        ax::g_log.error("录制: 全局键鼠钩子安装失败（可能被安全软件拦截或无权限），录制未启动");
        // 审计修复：recStart 没有 UiApp 参数，无法写状态栏，这里用系统提示告知失败（已回滚，未进入录制）
        MessageBoxW(nullptr, L"全局键鼠钩子安装失败，录制未启动。\n可能原因：被安全软件拦截，或需要管理员权限。",
                    L"AutoX 录制", MB_OK | MB_ICONWARNING);
        return false;
    }
    return true;
}

// 审计修复：停止时先结算停止前已入队的挂起事件（滚轮累计/未松开的键），避免最后一步丢失
void recStop() {
    if (!g_active) return;
    g_active = false;
    DWORD tid = GetThreadId(g_thread.native_handle());
    // 审计修复：检查 PostThreadMessage 结果并重试；仍失败则分离线程，避免 UI 卡在 join
    bool posted = false;
    for (int i = 0; i < 50 && !posted; ++i) {
        if (PostThreadMessageW(tid, WM_NULL, 0, 0)) posted = true;
        else std::this_thread::sleep_for(std::chrono::milliseconds(2));
    }
    if (g_thread.joinable()) {
        if (posted) {
            g_thread.join();
        } else {
            g_thread.detach(); // 线程收到任意消息后会自行退出并卸载钩子
            ax::g_log.warn("录制: 停止线程唤醒失败，已分离线程（钩子将在其收到下一条消息后卸载）");
        }
    }
    if (s_lastApp) {
        drainEvents(*s_lastApp);
        flushAllPending(*s_lastApp);
    }
    // 审计修复：停止后清理录制状态（挂起键/滚轮累计/修饰位归零）
    g_rs = RecState{};
}

bool recActive() { return g_active; }

// ================= VK → 键名（与引擎 Keyboard::vkFromName 对齐） =================

static std::string vkName(DWORD vk) {
    if (vk >= 'A' && vk <= 'Z') return std::string(1, (char)(vk - 'A' + 'a'));
    if (vk >= '0' && vk <= '9') return std::string(1, (char)vk);
    switch (vk) {
    case VK_BACK:    return "backspace";
    case VK_TAB:     return "tab";
    case VK_RETURN:  return "enter";
    case VK_SHIFT:   return "shift";
    case VK_CONTROL: return "ctrl";
    case VK_MENU:    return "alt";
    case VK_LWIN:    case VK_RWIN:    return "win";
    case VK_SPACE:   return "space";
    case VK_PRIOR:   return "pageup";
    case VK_NEXT:    return "pagedown";
    case VK_END:     return "end";
    case VK_HOME:    return "home";
    case VK_LEFT:    return "left";
    case VK_UP:      return "up";
    case VK_RIGHT:   return "right";
    case VK_DOWN:    return "down";
    case VK_INSERT:  return "insert";
    case VK_DELETE:  return "delete";
    case VK_ESCAPE:  return "esc";
    default: break;
    }
    if (vk >= VK_F1 && vk <= VK_F12) return "f" + std::to_string(vk - VK_F1 + 1);
    // 审计修复：引擎键名表只认字母/数字单字符、上表键名与 "VK+键码"（附录规则）；
    // 标点/小键盘等一律输出 VK+十进制键码，保证录出的步骤运行时不报"无法识别的按键名"
    if (vk > 0 && vk < 256) return "VK" + std::to_string(vk);
    return {}; // 不认识的键跳过
}

static bool isModifier(DWORD vk) {
    return vk == VK_LSHIFT || vk == VK_RSHIFT || vk == VK_LCONTROL || vk == VK_RCONTROL
        || vk == VK_LMENU || vk == VK_RMENU || vk == VK_LWIN || vk == VK_RWIN;
}

// ================= 事件 → 步骤 =================

static void modsOf(DWORD vk, int& m) {
    switch (vk) {
    case VK_LCONTROL: case VK_RCONTROL: m |= 1; break;
    case VK_LSHIFT:   case VK_RSHIFT:   m |= 2; break;
    case VK_LMENU:    case VK_RMENU:    m |= 4; break;
    case VK_LWIN:     case VK_RWIN:     m |= 8; break;
    }
}

static std::string modStr(int m) {
    std::string s;
    if (m & 1) s += "ctrl+";
    if (m & 2) s += "shift+";
    if (m & 4) s += "alt+";
    if (m & 8) s += "win+";
    if (!s.empty()) s.pop_back();
    return s;
}

// 审计修复：参数连接符跟随配置（引擎 ParamParser 按 g_cfg.division 切段，原来硬编码 '_'）
static char paramSep() { return ax::g_cfg.division ? ax::g_cfg.division : '_'; }

static void addStep(UiApp& app, const std::string& action, const std::string& param, long long t) {
    UiStep s;
    s.action = action;
    s.param = param;
    // 审计修复：执行前延迟按事件时间戳计算（原来用主线程轮询时间，同帧多事件间隔被抹平成 0）
    if (g_rs.lastEmit >= 0) {
        if (t < g_rs.lastEmit) t = g_rs.lastEmit; // 补发的挂起事件可能更早：保持时间单调
        double dt = (t - g_rs.lastEmit) / 1000.0;
        if (dt >= 0.3) {
            char b[32];
            std::snprintf(b, sizeof(b), "%.1f", dt);
            s.pre = b;
        }
    }
    g_rs.lastEmit = t;
    // 录制插入到当前编辑容器：块编辑界面内录制 → 插进该块（不是主流程）
    // 审计修复2：块用 find 取（与 UiRender::curSteps 一致），块不存在时回退主流程，不再 operator[] 隐式建空块
    std::vector<UiStep>* steps = nullptr;
    if (app.editingBlock) {
        auto it = app.blocks.find(app.curBlock);
        if (it != app.blocks.end()) steps = &it->second;
    }
    bool inBlock = (steps != nullptr);
    if (!steps) steps = &app.steps;
    int sel = inBlock ? app.blockSel : app.sel;
    int pos = (sel >= 0 && sel < (int)steps->size()) ? sel + 1 : (int)steps->size();
    steps->insert(steps->begin() + pos, s);
    // 审计修复：插入后同步维护多选集合（原来只改 sel，旧多选下标会指向别的行）
    if (inBlock) {
        app.blockSel = pos;
        app.blockSelSet.clear();
        app.blockSelSet.insert(pos);
    } else {
        app.sel = pos;
        app.selSet.clear();
        app.selSet.insert(pos);
    }
    // 审计修复2：重编号委托给编辑器的结构变动通知（renumber + goto 目标同步 + 断点平移 +
    // 清「删整个文件夹」确认 + 表单缓存失效）。原实现自写一份 ID 重排，绕过 renumber：
    // 已有 goto 会指向插入后的新行（执行跳错行），s_ackDelete 也不会清（M6）。
    uiNotifyStructureChanged(app, pos, 1);
}

static void flushWheel(UiApp& app) {
    if (g_rs.wheelAcc == 0) return;
    // 审计修复：四舍五入并保留不足一格的余量（原来整除截断，负向/高精度滚轮增量被吞）
    int ticks = (g_rs.wheelAcc > 0) ? (g_rs.wheelAcc + 60) / 120 : (g_rs.wheelAcc - 60) / 120;
    g_rs.wheelAcc -= ticks * 120;
    if (ticks != 0) addStep(app, "滚轮滑动", std::to_string(ticks), g_rs.wheelT);
}

static void flushPendingKey(UiApp& app, long long t) {
    if (g_rs.pendingKey.empty()) return;
    std::string p = g_rs.pendingKey;
    if (g_rs.keyMods) p += std::string(1, paramSep()) + modStr(g_rs.keyMods);
    addStep(app, "键盘单击", p, t);
    g_rs.pendingKey.clear();
    g_rs.pendingVk = 0;
    g_rs.keyMods = 0;
}

// 停止时结算：按事件时间先后补出最后一步（滚轮与挂起键可能同时存在）
static void flushAllPending(UiApp& app) {
    if (!g_rs.pendingKey.empty() && g_rs.wheelAcc != 0 && g_rs.keyT <= g_rs.wheelT) {
        flushPendingKey(app, g_rs.keyT);
        flushWheel(app);
        return;
    }
    flushWheel(app);
    if (!g_rs.pendingKey.empty()) flushPendingKey(app, g_rs.keyT);
}

static void drainEvents(UiApp& app) {
    std::deque<REvent> evs;
    {
        std::lock_guard<std::mutex> lk(g_mtx);
        evs.swap(g_queue);
    }
    for (const REvent& e : evs) {
        switch (e.kind) {
        case REvent::Kind::KeyDown: {
            if (isModifier(e.vk)) { modsOf(e.vk, g_rs.mods); break; }
            if (e.vk == VK_ESCAPE) break;
            // 审计修复：过滤系统自动重复（按住键会持续收到同键 KeyDown，KeyUp 未到前直接忽略）
            if (!g_rs.pendingKey.empty() && g_rs.pendingVk == e.vk) break;
            std::string key = vkName(e.vk);
            if (key.empty()) {
                ax::g_log.warn("录制: 无法识别的按键 (VK " + std::to_string(e.vk) + ")，已跳过");
                break;
            }
            // 普通键按下：滚轮先结算，然后等到松开生成 键盘单击
            flushWheel(app);
            if (!g_rs.pendingKey.empty()) {
                // 上一个键还没松开（组合键中途）：先补发上一个
                flushPendingKey(app, g_rs.keyT);
            }
            g_rs.pendingKey = key;
            g_rs.pendingVk = e.vk;
            g_rs.keyMods = g_rs.mods;
            g_rs.keyT = e.t;
            break;
        }
        case REvent::Kind::KeyUp:
            if (isModifier(e.vk)) { /* 修饰符位清除 */
                switch (e.vk) {
                case VK_LCONTROL: case VK_RCONTROL: g_rs.mods &= ~1; break;
                case VK_LSHIFT:   case VK_RSHIFT:   g_rs.mods &= ~2; break;
                case VK_LMENU:    case VK_RMENU:    g_rs.mods &= ~4; break;
                case VK_LWIN:     case VK_RWIN:     g_rs.mods &= ~8; break;
                }
                break;
            }
            // 审计修复：只结算被按住的那个键，过滤自动重复/重叠按键带来的错配 KeyUp
            if (!g_rs.pendingKey.empty() && g_rs.pendingVk == e.vk)
                flushPendingKey(app, e.t);
            break;
        case REvent::Kind::MouseDown:
            g_rs.downBtn = e.btn;
            g_rs.downPos = e.pos;
            break;
        case REvent::Kind::MouseUp:
            if (e.btn == g_rs.downBtn) {
                flushWheel(app);
                std::string btn = (e.btn == 1) ? "0" : (e.btn == 2) ? "1" : "2";
                std::string sep(1, paramSep());
                // 审计修复2：坐标段含当前分隔符时必须加英文双引号——分隔符配成 '-' 且坐标为负时，
                // "0-X-100Y-200" 会被引擎 ParamParser::split 切成多段，点击参数错位。
                // ParamParser 的引号语义：inQuote 时跳过分隔符、引号本身不进入字段。
                auto pointParam = [&sep](int x, int y) {
                    int ex = x, ey = y;
                    if (ax::g_cfg.image_Normalized
                        && ax::g_cfg.base_resolution.w > 0 && ax::g_cfg.base_resolution.h > 0) {
                        // 归一化模式：按当前基准分辨率编码成 0~10000 比例（与 ParamParser::parsePoint 互逆）。
                        // 先减虚拟桌面原点，否则多屏/负坐标下录制会整体偏移。
                        ex = (int)std::lround((double)(x - ax::g_cfg.base_origin_x) * 10000.0
                                              / ax::g_cfg.base_resolution.w);
                        ey = (int)std::lround((double)(y - ax::g_cfg.base_origin_y) * 10000.0
                                              / ax::g_cfg.base_resolution.h);
                    }
                    std::string p = "X" + std::to_string(ex) + "Y" + std::to_string(ey);
                    if (p.find(sep) != std::string::npos) p = "\"" + p + "\"";
                    return p;
                };
                // 按下与松开位置差 > 8px → 先加移动再点击
                if (std::abs(e.pos.x - g_rs.downPos.x) > 8 || std::abs(e.pos.y - g_rs.downPos.y) > 8)
                    addStep(app, "鼠标移动", pointParam(e.pos.x, e.pos.y), e.t);
                addStep(app, "鼠标点击", btn + sep + pointParam(e.pos.x, e.pos.y), e.t);
                g_rs.downBtn = 0;
            }
            break;
        case REvent::Kind::Wheel:
            g_rs.wheelAcc += e.wheel;
            g_rs.wheelT = e.t;
            break;
        }
    }
}

// 主线程每帧调用
void recPoll(UiApp& app) {
    s_lastApp = &app; // 审计修复：recStop 用它结算停止前已入队的事件
    if (g_stopReq) {
        g_stopReq = false;
        recStop(); // 停钩子线程 → 结算队列/挂起键/滚轮
        return;
    }
    drainEvents(app);
}

} // namespace axui
