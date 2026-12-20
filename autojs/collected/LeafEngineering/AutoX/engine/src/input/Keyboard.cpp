#include "input/Keyboard.h"
#include "core/Config.h"
#include "core/Logger.h"
#ifndef NOMINMAX
#define NOMINMAX
#endif
#include <Windows.h>
#include <WinUser.h>
#include <unordered_map>
#include <set>
#include <algorithm>
#include <cctype>
#include <cstring>
#include <atomic>
#include <thread>
#include <chrono>

namespace ax {

// P0-3：SendInput 失败标记（Executor 在动作后取走并记录「已派发但未生效」）
static std::atomic<bool> g_inputFailed{ false };

// 审计修复：记录本程序按下的 VK，供停止/异常时 releaseAll 补发松开（仅脚本线程访问）
static std::set<unsigned short>& pressedKeys() {
    static std::set<unsigned short> s_pressed;
    return s_pressed;
}

static void sleepSec(double sec) {
    if (sec <= 0.0) return;
    sec /= (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
    std::this_thread::sleep_for(std::chrono::duration<double>(sec));
}

// 按键名称表（小写） -> VK 键码
static const std::unordered_map<std::string, unsigned short>& keyTable() {
    static const std::unordered_map<std::string, unsigned short> tbl = {
        {"backspace", VK_BACK},   {"tab", VK_TAB},       {"enter", VK_RETURN},
        {"return", VK_RETURN},    {"shift", VK_SHIFT},   {"ctrl", VK_CONTROL},
        {"control", VK_CONTROL},  {"alt", VK_MENU},      {"win", VK_LWIN},
        {"esc", VK_ESCAPE},       {"escape", VK_ESCAPE}, {"space", VK_SPACE},
        {"pageup", VK_PRIOR},     {"pagedown", VK_NEXT}, {"end", VK_END},
        {"home", VK_HOME},        {"left", VK_LEFT},     {"up", VK_UP},
        {"right", VK_RIGHT},      {"down", VK_DOWN},     {"insert", VK_INSERT},
        {"delete", VK_DELETE},    {"del", VK_DELETE},
        {"f1", VK_F1}, {"f2", VK_F2}, {"f3", VK_F3}, {"f4", VK_F4},
        {"f5", VK_F5}, {"f6", VK_F6}, {"f7", VK_F7}, {"f8", VK_F8},
        {"f9", VK_F9}, {"f10", VK_F10}, {"f11", VK_F11}, {"f12", VK_F12},
        {"capslock", VK_CAPITAL}, {"numlock", VK_NUMLOCK}, {"scrolllock", VK_SCROLL},
        {"printscreen", VK_SNAPSHOT},
        {"lshift", VK_LSHIFT}, {"rshift", VK_RSHIFT},
        {"lctrl", VK_LCONTROL}, {"rctrl", VK_RCONTROL},
        {"lalt", VK_LMENU},     {"ralt", VK_RMENU},
        {"lwin", VK_LWIN},      {"rwin", VK_RWIN},
    };
    return tbl;
}

bool Keyboard::vkFromName(const std::string& name, unsigned short& vk) {
    if (name.empty()) return false;

    // 审计修复：非 ASCII 键名（中文/全角）直接判无效并提示，避免 ::tolower(char) 的未定义行为
    if (std::any_of(name.begin(), name.end(), [](unsigned char c) { return c >= 0x80; })) {
        g_log.warn("键盘: 按键名 \"" + name + "\" 含非 ASCII 字符，仅支持英文/数字/VK+键码，跳过");
        return false;
    }

    std::string s = name;
    // 审计修复：tolower 的实参必须是 unsigned char（char 为负值时是未定义行为）
    std::transform(s.begin(), s.end(), s.begin(),
                   [](unsigned char c) { return (char)std::tolower(c); });

    // 附录规则：冲突字符使用 "VK+键码数字"，如 VK13
    if (s.size() > 2 && s[0] == 'v' && s[1] == 'k') {
        // P2-2：VK 后必须全部是十进制数字（VK13abc 不再被当成 13 生效），范围 1~255
        const std::string digits = s.substr(2);
        int code = 0;
        for (char ch : digits) {
            if (ch < '0' || ch > '9') return false;
            code = code * 10 + (ch - '0');
            if (code >= 256) return false;
        }
        if (code <= 0) return false;
        vk = (unsigned short)code;
        return true;
    }

    // 单字符：字母与数字直接映射
    if (s.size() == 1) {
        char c = s[0];
        if (c >= 'a' && c <= 'z') { vk = (unsigned short)('A' + (c - 'a')); return true; }
        if (c >= '0' && c <= '9') { vk = (unsigned short)c; return true; }
        return false; // 其他单字符请用 VK 键码
    }

    auto it = keyTable().find(s);
    if (it == keyTable().end()) return false;
    vk = it->second;
    return true;
}

// 审计修复：判断是否为扩展键（E0 前缀），SendInput 需要 KEYEVENTF_EXTENDEDKEY，
// 否则方向/编辑/小键盘/右 Ctrl 等会被目标程序当成主键盘区对应键
static bool isExtendedKey(unsigned short vk) {
    switch (vk) {
    case VK_LEFT: case VK_RIGHT: case VK_UP: case VK_DOWN:
    case VK_PRIOR: case VK_NEXT: case VK_HOME: case VK_END:
    case VK_INSERT: case VK_DELETE:
    case VK_SNAPSHOT: case VK_NUMLOCK: case VK_DIVIDE:
    case VK_RCONTROL: case VK_RMENU:
    case VK_LWIN: case VK_RWIN: case VK_APPS:
        return true;
    default:
        return false;
    }
}

bool Keyboard::sendKey(unsigned short vk, bool up) {
    INPUT in{};
    in.type = INPUT_KEYBOARD;
    in.ki.wVk = vk;
    // 审计修复：补 wScan 与扩展键标志，并检查 SendInput 返回值（UIPI 拦截/桌面切换时会失败）
    in.ki.wScan = (WORD)MapVirtualKeyW(vk, MAPVK_VK_TO_VSC);
    in.ki.dwFlags = (up ? KEYEVENTF_KEYUP : 0)
                  | (isExtendedKey(vk) ? KEYEVENTF_EXTENDEDKEY : 0);
    const bool ok = SendInput(1, &in, sizeof(INPUT)) >= 1;
    if (!ok) {
        g_inputFailed = true;
        g_log.warn("键盘: SendInput 失败（VK=" + std::to_string(vk) + "，"
                   + winErrText(GetLastError()) + "）");
    }
    // 只在注入成功时更新按下集合：按下失败不记录；松开失败保留记录供 releaseAll 补偿
    if (ok) {
        if (up) pressedKeys().erase(vk);
        else    pressedKeys().insert(vk);
    }
    return ok;
}

bool Keyboard::releaseAll() {
    // 审计修复：停止/异常时补发所有已按下按键的松开，避免 Ctrl/Shift 等保持按住
    std::vector<unsigned short> keys(pressedKeys().begin(), pressedKeys().end());
    if (keys.empty()) return true;
    bool allOk = true;
    for (unsigned short vk : keys)
        if (!sendKey(vk, true)) allOk = false;
    g_log.warn("键盘: 已补发松开残留按键 " + std::to_string(keys.size()) + " 个（停止/异常释放）");
    return allOk;
}

bool Keyboard::takeInputFailed() {
    return g_inputFailed.exchange(false);
}

void Keyboard::keyDown(const std::string& key) {
    unsigned short vk;
    if (!vkFromName(key, vk)) {
        g_log.warn("键盘按下: 无法识别的按键名 \"" + key + "\"，跳过（冲突字符请用 VK+键码）");
        return;
    }
    sendKey(vk, false);
    g_log.debug("键盘按下 " + key);
}

void Keyboard::keyUp(const std::string& key) {
    unsigned short vk;
    if (!vkFromName(key, vk)) {
        g_log.warn("键盘松开: 无法识别的按键名 \"" + key + "\"，跳过（冲突字符请用 VK+键码）");
        return;
    }
    sendKey(vk, true);
    g_log.debug("键盘松开 " + key);
}

void Keyboard::press(const std::string& key, double interval) {
    if (interval < 0.0) interval = g_cfg.default_key_interval;
    keyDown(key);
    sleepSec(interval);
    keyUp(key);
}

void Keyboard::typeText(const std::string& utf8Text, int intervalMs) {
    std::wstring w = utf8ToWstring(utf8Text);
    bool crlfPending = false; // \r\n 只发一次回车，避免多出空行
    for (wchar_t ch : w) {
        // 完善：每个字符注入前都检查停止标志/停止热键，长文本输入可被 ESC/■停止立即中断
        if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
            g_cfg.stop = true;
            g_log.warn("文本输入: 检测到停止，中断剩余字符");
            return;
        }
        // 审计修复：换行/制表改用虚拟键发送（UNICODE 直接注入在多数程序中不产生换行/制表）
        if (ch == L'\r') {
            sendKey(VK_RETURN, false);
            sendKey(VK_RETURN, true);
            crlfPending = true;
        } else if (ch == L'\n') {
            if (!crlfPending) {
                sendKey(VK_RETURN, false);
                sendKey(VK_RETURN, true);
            }
            crlfPending = false;
        } else if (ch == L'\t') {
            sendKey(VK_TAB, false);
            sendKey(VK_TAB, true);
            crlfPending = false;
        } else {
            crlfPending = false;
            INPUT in[2]{};
            in[0].type = INPUT_KEYBOARD;
            in[0].ki.wScan = ch;
            in[0].ki.dwFlags = KEYEVENTF_UNICODE;          // 绕过输入法直接注入
            in[1] = in[0];
            in[1].ki.dwFlags = KEYEVENTF_UNICODE | KEYEVENTF_KEYUP;
            // 审计修复：SendInput 失败不再吞掉；P0-3：返回不足 2 = 按下/松开未完整注入
            if (SendInput(2, in, sizeof(INPUT)) < 2) {
                g_inputFailed = true;
                g_log.warn("文本输入: SendInput 未完整注入（" + winErrText(GetLastError()) + "）");
            }
        }
        if (intervalMs > 0) {
            double ms = intervalMs / (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
            std::this_thread::sleep_for(std::chrono::duration<double, std::milli>(ms));
        }
    }
    g_log.debug("文本输入: " + utf8Text);
}

void Keyboard::hotkey(const std::vector<std::string>& keys, double gap) {
    std::vector<unsigned short> vks;
    for (const auto& k : keys) {
        unsigned short vk;
        if (!vkFromName(k, vk)) {
            g_log.warn("按键组合: 无法识别的按键名 \"" + k + "\"，整组跳过");
            return;
        }
        vks.push_back(vk);
    }
    for (unsigned short vk : vks) sendKey(vk, false);        // 按顺序全部按下
    // 松开间隔：<0 = 配置表默认「键盘按键间隔」；0 = 立即松开（复制/粘贴内部调用保持原行为）
    const double wait = gap < 0.0 ? g_cfg.default_key_interval : gap;
    if (wait > 0.0) sleepSec(wait);
    for (auto it = vks.rbegin(); it != vks.rend(); ++it)     // 再逆序全部松开
        sendKey(*it, true);
    g_log.debug("按键组合执行，共 " + std::to_string(vks.size()) + " 键（松开间隔 "
                + std::to_string(wait) + " 秒）");
}

void Keyboard::copy()  { hotkey({ "ctrl", "c" }); }
void Keyboard::paste() { hotkey({ "ctrl", "v" }); }

bool Keyboard::getClipboardText(std::string& out) {
    if (!OpenClipboard(nullptr)) {
        g_log.warn("无法打开系统粘贴板");
        return false;
    }
    bool ok = false;
    HANDLE h = GetClipboardData(CF_UNICODETEXT);
    if (h) {
        if (const wchar_t* p = (const wchar_t*)GlobalLock(h)) {
            out = wstringToUtf8(p);
            ok = true;
            GlobalUnlock(h);
        }
    }
    CloseClipboard();
    return ok;
}

// 剪贴板所有者窗口：OpenClipboard(nullptr)+EmptyClipboard 会把所有者设为 NULL，
// 之后 SetClipboardData 按 API 契约会失败并清空旧内容。用本进程隐藏窗口作所有者；
// 窗口随创建线程退出而销毁，失效时重建（单脚本线程场景足够）。
static HWND clipboardOwnerWindow() {
    static HWND h = nullptr;
    if (!h || !IsWindow(h)) {
        h = CreateWindowExW(0, L"STATIC", L"AutoXClipboardOwner", WS_POPUP,
                            0, 0, 0, 0, nullptr, nullptr, GetModuleHandleW(nullptr), nullptr);
        if (!h) g_log.warn("写入粘贴板: 创建剪贴板所有者窗口失败");
    }
    return h;
}

bool Keyboard::setClipboardText(const std::string& utf8Text, const std::string& encoding) {
    // 编码格式：utf16（默认，标准 Unicode 剪贴板）/ ansi（本地代码页 CF_TEXT）/ utf8（CF_TEXT 写 UTF-8 字节，实验性）
    std::string enc = encoding;
    std::transform(enc.begin(), enc.end(), enc.begin(),
                   [](unsigned char c) { return (char)std::tolower(c); });
    if (enc.empty()) enc = "utf16";
    if (enc != "utf16" && enc != "ansi" && enc != "utf8") {
        g_log.warn("写入粘贴板: 未知编码格式 \"" + encoding + "\"，按 utf16 写入");
        enc = "utf16";
    }
    // 1) 先在内存里准备好数据：失败时不动剪贴板，旧内容不会丢
    HGLOBAL h = nullptr;
    UINT fmt = CF_UNICODETEXT;
    if (enc == "utf16") {
        const std::wstring w = utf8ToWstring(utf8Text);
        const size_t bytes = (w.size() + 1) * sizeof(wchar_t);
        h = GlobalAlloc(GMEM_MOVEABLE, bytes);
        if (!h) { g_log.error("写入粘贴板: 分配剪贴板内存失败"); return false; }
        void* p = GlobalLock(h);
        if (!p) { GlobalFree(h); g_log.error("写入粘贴板: 锁定剪贴板内存失败"); return false; }
        std::memcpy(p, w.c_str(), bytes);
        GlobalUnlock(h);
    } else {
        // ansi：UTF-16 → 系统本地代码页；utf8：直接写 UTF-8 字节（部分程序可识别）
        std::string bytesStr;
        if (enc == "ansi") {
            const std::wstring w = utf8ToWstring(utf8Text);
            const int n = WideCharToMultiByte(CP_ACP, 0, w.c_str(), (int)w.size(), nullptr, 0, nullptr, nullptr);
            if (n > 0) {
                bytesStr.resize((size_t)n);
                WideCharToMultiByte(CP_ACP, 0, w.c_str(), (int)w.size(), &bytesStr[0], n, nullptr, nullptr);
            }
        } else {
            bytesStr = utf8Text;
        }
        const size_t bytes = bytesStr.size() + 1;
        h = GlobalAlloc(GMEM_MOVEABLE, bytes);
        if (!h) { g_log.error("写入粘贴板: 分配剪贴板内存失败"); return false; }
        void* p = GlobalLock(h);
        if (!p) { GlobalFree(h); g_log.error("写入粘贴板: 锁定剪贴板内存失败"); return false; }
        if (!bytesStr.empty()) std::memcpy(p, bytesStr.data(), bytesStr.size());
        static_cast<char*>(p)[bytesStr.size()] = '\0';
        GlobalUnlock(h);
        fmt = CF_TEXT;
    }
    // 2) 打开剪贴板（常被其他程序短暂占用：最多重试 5 次，每次 50ms）
    // P0-3：拿不到有效所有者就放弃（OpenClipboard(NULL)+EmptyClipboard 会清空旧内容且写不进去）
    HWND owner = clipboardOwnerWindow();
    if (!owner) {
        GlobalFree(h);
        g_log.error("写入粘贴板: 无法创建剪贴板所有者窗口，为免清空旧内容已取消写入");
        return false;
    }
    bool opened = false;
    for (int i = 0; i < 5 && !opened; ++i) {
        opened = OpenClipboard(owner) != FALSE;
        if (!opened) std::this_thread::sleep_for(std::chrono::milliseconds(50));
    }
    if (!opened) {
        GlobalFree(h);
        g_log.error("写入粘贴板: 无法打开系统粘贴板（可能被其他程序占用）");
        return false;
    }
    struct Closer { ~Closer() { CloseClipboard(); } } closer; // 任意返回路径都关闭剪贴板
    if (!EmptyClipboard()) { GlobalFree(h); g_log.error("写入粘贴板: 清空系统粘贴板失败"); return false; }
    if (!SetClipboardData(fmt, h)) {
        GlobalFree(h);
        g_log.error("写入粘贴板: 设置剪贴板数据失败");
        return false;
    }
    // 成功后 h 归系统所有，不能再 GlobalFree
    g_log.debug("写入粘贴板成功（" + enc + "，" + std::to_string(utf8Text.size()) + " 字节）");
    return true;
}

} // namespace ax
