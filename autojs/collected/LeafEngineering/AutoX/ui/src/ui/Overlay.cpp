#include "ui/Overlay.h"
#include "ui/UiPrefs.h" // 「自定义点或范围时隐藏引擎」偏好（拾取期间隐藏主窗）
#include <Windows.h>
#include <algorithm>
#include <cstdio>
#include <cstdlib>

namespace axui {

static HWND g_ov = nullptr;
static HWND g_mainWnd = nullptr; // 截图/取点流程的主窗句柄（截图最小化 / 取点全透明隐藏）
static bool g_captureActive = false;
static bool g_hideMainForPick = false; // 本次拾取是否隐藏了主窗（结束时负责恢复）
static bool g_mainWndWasLayered = false; // 隐藏前主窗是否本来就带 WS_EX_LAYERED（正常为 false）
static OverlayHint g_hint;
static PickMode g_pick = PickMode::None;
static bool g_anchorSet = false;
static POINT g_anchor{}, g_cur{};
static PickResult g_result;
static int g_ovx = 0, g_ovy = 0; // 浮层覆盖虚拟桌面时，客户区坐标 → 屏幕坐标的偏移（单屏恒为 0）
static const COLORREF KEY_COLOR = RGB(1, 2, 3); // 色键透明背景（预览模式）

// 拾取期间隐藏引擎窗口（设置「自定义点或范围时隐藏引擎」，默认开启）。
// 不能用最小化：主窗是当前前台窗口，最小化后前台落到别的程序，系统会释放浮层的
// 鼠标捕获（浮层收到 WM_CAPTURECHANGED），拾取立即被当成取消——用户看到 AutoX
// 缩小一下、灰黄十字/选框随即消失。改为分层窗口全透明：视觉上"隐身"、不遮挡目标，
// 但窗口仍是前台窗口，浮层捕获保持有效。截图流程自己管理主窗，不重复处理。
static void hideMainForPick() {
    if (g_hideMainForPick || g_captureActive || !g_mainWnd) return;
    if (!uiPrefs().hideOnPick) return;
    // 约束：主窗交换链是 DXGI_SWAP_EFFECT_DISCARD（blt 模式），可与分层窗口共存；
    // 若以后改成 FLIP_DISCARD，分层透明会失效，需改用其它隐藏方式。
    LONG_PTR ex = GetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE);
    g_mainWndWasLayered = (ex & WS_EX_LAYERED) != 0;
    if (!g_mainWndWasLayered)
        SetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE, ex | WS_EX_LAYERED);
    // 设透明失败（极罕见）：撤掉刚加的分层，回退为“不隐藏”——宁可遮挡也不要窗口停在不可见状态
    if (!SetLayeredWindowAttributes(g_mainWnd, 0, 0, LWA_ALPHA)) {
        if (!g_mainWndWasLayered)
            SetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE,
                              GetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE) & ~WS_EX_LAYERED);
        g_mainWndWasLayered = false;
        return;
    }
    g_hideMainForPick = true;
}

// 拾取结束（完成/右键取消/捕获丢失）后恢复主窗。
// activate=true：完成/取消->回到前台，用户继续在参数检查器操作；
// activate=false：捕获被系统抢走（用户可能已切去别的程序）->只恢复显示，不抢前台打断用户。
static void restoreMainAfterPick(bool activate) {
    if (!g_hideMainForPick) return;
    g_hideMainForPick = false;
    if (!g_mainWnd) return;
    // 先恢复不透明度再移除分层：即使移除 GWL_EXSTYLE 失败，窗口也不会停在 alpha=0（看不见）
    SetLayeredWindowAttributes(g_mainWnd, 0, 255, LWA_ALPHA);
    if (!g_mainWndWasLayered)
        SetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE,
                          GetWindowLongPtrW(g_mainWnd, GWL_EXSTYLE) & ~WS_EX_LAYERED);
    g_mainWndWasLayered = false;
    if (activate) SetForegroundWindow(g_mainWnd);
}

// 切换窗口行为：预览=透明穿透；拾取=变灰捕获鼠标
static void applyStyle(bool picking) {
    if (!g_ov) return;
    LONG ex = GetWindowLongW(g_ov, GWL_EXSTYLE);
    if (picking) ex &= ~WS_EX_TRANSPARENT;
    else         ex |= WS_EX_TRANSPARENT;
    SetWindowLongW(g_ov, GWL_EXSTYLE, ex);
    if (picking)
        SetLayeredWindowAttributes(g_ov, 0, 110, LWA_ALPHA);   // 半透明灰
    else
        SetLayeredWindowAttributes(g_ov, KEY_COLOR, 0, LWA_COLORKEY);
    InvalidateRect(g_ov, nullptr, TRUE);
    UpdateWindow(g_ov);
}

static void repaint() {
    if (g_ov) { InvalidateRect(g_ov, nullptr, TRUE); UpdateWindow(g_ov); }
}

static LRESULT CALLBACK ovProc(HWND hwnd, UINT msg, WPARAM wp, LPARAM lp) {
    switch (msg) {
    case WM_SETCURSOR:
        if (g_pick != PickMode::None) {
            SetCursor(LoadCursor(nullptr, IDC_CROSS));
            return TRUE;
        }
        break;
    case WM_MOUSEMOVE:
        if (g_pick != PickMode::None) {
            g_cur.x = (short)LOWORD(lp) + g_ovx; // 客户区 → 屏幕坐标（虚拟桌面原点偏移）
            g_cur.y = (short)HIWORD(lp) + g_ovy;
            repaint();
        }
        break;
    case WM_LBUTTONDOWN:
        if (g_pick == PickMode::Point) {
            g_result = {};
            g_result.done = true;
            g_result.x = (short)LOWORD(lp) + g_ovx;
            g_result.y = (short)HIWORD(lp) + g_ovy;
            g_pick = PickMode::None;
            ReleaseCapture();
            applyStyle(false);
            restoreMainAfterPick(true);
        } else if (g_pick == PickMode::Rect) {
            g_anchorSet = true;
            g_anchor.x = g_cur.x = (short)LOWORD(lp) + g_ovx; // 屏幕坐标（含虚拟桌面原点）
            g_anchor.y = g_cur.y = (short)HIWORD(lp) + g_ovy;
            repaint();
        }
        break;
    case WM_LBUTTONUP:
        if (g_pick == PickMode::Rect && g_anchorSet) {
            int x = std::min(g_anchor.x, g_cur.x), y = std::min(g_anchor.y, g_cur.y);
            int w = std::abs(g_cur.x - g_anchor.x), h = std::abs(g_cur.y - g_anchor.y);
            g_result = {};
            if (w > 0 && h > 0) { g_result.done = true; g_result.x = x; g_result.y = y; g_result.w = w; g_result.h = h; }
            else                g_result.canceled = true; // 零尺寸视为取消
            g_pick = PickMode::None;
            g_anchorSet = false;
            ReleaseCapture();
            applyStyle(false);
            restoreMainAfterPick(true);
        }
        break;
    case WM_RBUTTONDOWN:
        if (g_pick != PickMode::None) {
            g_result = {};
            g_result.canceled = true;
            g_pick = PickMode::None;
            g_anchorSet = false;
            ReleaseCapture();
            applyStyle(false);
            restoreMainAfterPick(true);
        }
        break;
    case WM_CAPTURECHANGED:
        // 捕获被系统/其他窗口抢走（Alt+Tab、系统弹窗等）：按取消处理，避免拾取卡死且主窗一直隐藏；
        // 此时用户可能已切去别的程序，只恢复显示、不抢前台（restore=false）
        if (g_pick != PickMode::None) {
            g_result = {};
            g_result.canceled = true;
            g_pick = PickMode::None;
            g_anchorSet = false;
            applyStyle(false);
            restoreMainAfterPick(false);
        }
        break;
    case WM_PAINT: {
        PAINTSTRUCT ps;
        HDC dc = BeginPaint(hwnd, &ps);
        RECT rc;
        GetClientRect(hwnd, &rc);
        bool picking = (g_pick != PickMode::None);
        HBRUSH bg = CreateSolidBrush(picking ? RGB(0, 0, 0) : KEY_COLOR);
        FillRect(dc, &rc, bg);
        DeleteObject(bg);
        if (picking) {
            // 拾取模式：十字 + （框选时）拖拽矩形 + 坐标标签
            HPEN pen = CreatePen(PS_SOLID, 2, RGB(255, 200, 0));
            HGDIOBJ old = SelectObject(dc, pen);
            // 08：内部坐标是屏幕坐标，绘制时减去虚拟桌面原点换回客户区（单屏原点 0，行为不变）
            const int cx = g_cur.x - g_ovx, cy = g_cur.y - g_ovy;
            const int ax = g_anchor.x - g_ovx, ay = g_anchor.y - g_ovy;
            MoveToEx(dc, cx, 0, nullptr);
            LineTo(dc, cx, rc.bottom);
            MoveToEx(dc, 0, cy, nullptr);
            LineTo(dc, rc.right, cy);
            if (g_pick == PickMode::Rect && g_anchorSet) {
                HGDIOBJ oldB = SelectObject(dc, GetStockObject(NULL_BRUSH));
                Rectangle(dc, ax, ay, cx, cy);
                SelectObject(dc, oldB);
            }
            SelectObject(dc, old);
            DeleteObject(pen);
            wchar_t buf[96];
            if (g_pick == PickMode::Rect && g_anchorSet)
                swprintf_s(buf, L"X%d Y%d W%d H%d（右键取消）",
                           std::min(g_anchor.x, g_cur.x), std::min(g_anchor.y, g_cur.y),
                           std::abs(g_cur.x - g_anchor.x), std::abs(g_cur.y - g_anchor.y));
            else
                swprintf_s(buf, L"X%d Y%d（右键取消）", g_cur.x, g_cur.y);
            SetBkColor(dc, RGB(40, 40, 40));
            SetBkMode(dc, OPAQUE);
            SetTextColor(dc, RGB(255, 220, 120));
            TextOutW(dc, cx + 14, cy + 12, buf, (int)wcslen(buf));
        } else if (g_hint.active) {
            // 悬停预览模式
            HPEN pen = CreatePen(PS_SOLID, 2, RGB(255, 200, 0));
            HGDIOBJ old = SelectObject(dc, pen);
            const int hx = g_hint.x - g_ovx, hy = g_hint.y - g_ovy;
            if (g_hint.isRect) {
                HGDIOBJ oldB = SelectObject(dc, GetStockObject(NULL_BRUSH));
                Rectangle(dc, hx, hy, hx + g_hint.w, hy + g_hint.h);
                SelectObject(dc, oldB);
            } else {
                MoveToEx(dc, hx, 0, nullptr);
                LineTo(dc, hx, rc.bottom);
                MoveToEx(dc, 0, hy, nullptr);
                LineTo(dc, rc.right, hy);
            }
            SelectObject(dc, old);
            DeleteObject(pen);
            wchar_t buf[96];
            if (g_hint.isRect)
                swprintf_s(buf, L"X%d Y%d W%d H%d", g_hint.x, g_hint.y, g_hint.w, g_hint.h);
            else
                swprintf_s(buf, L"X%d Y%d", g_hint.x, g_hint.y);
            int tx = hx + 14, ty = hy + 12;
            SetBkColor(dc, RGB(40, 40, 40));
            SetBkMode(dc, OPAQUE);
            SetTextColor(dc, RGB(255, 220, 120));
            TextOutW(dc, tx, ty, buf, (int)wcslen(buf));
        }
        EndPaint(hwnd, &ps);
        return 0;
    }
    case WM_ERASEBKGND:
        return 1;
    }
    return DefWindowProcW(hwnd, msg, wp, lp);
}

void overlayInit(HWND mainWnd) {
    g_mainWnd = mainWnd;
    if (g_ov) return;
    WNDCLASSEXW wc{};
    wc.cbSize        = sizeof(wc);
    wc.lpfnWndProc   = ovProc;
    wc.hInstance     = GetModuleHandleW(nullptr);
    wc.lpszClassName = L"AutoX_Overlay";
    RegisterClassExW(&wc);
    // 08：浮层覆盖整个虚拟桌面（多屏/副屏负坐标也能看到框选反馈），
    // 单屏时虚拟桌面 = 主屏，原点 (0,0)，行为与原来完全一致
    int vx = GetSystemMetrics(SM_XVIRTUALSCREEN);
    int vy = GetSystemMetrics(SM_YVIRTUALSCREEN);
    int vw = GetSystemMetrics(SM_CXVIRTUALSCREEN);
    int vh = GetSystemMetrics(SM_CYVIRTUALSCREEN);
    if (vw <= 0 || vh <= 0) {
        vx = 0;
        vy = 0;
        vw = GetSystemMetrics(SM_CXSCREEN);
        vh = GetSystemMetrics(SM_CYSCREEN);
    }
    g_ovx = vx;
    g_ovy = vy;
    g_ov = CreateWindowExW(WS_EX_TOPMOST | WS_EX_TRANSPARENT | WS_EX_NOACTIVATE
                           | WS_EX_TOOLWINDOW | WS_EX_LAYERED,
                           wc.lpszClassName, L"", WS_POPUP,
                           vx, vy, vw, vh, nullptr, nullptr, wc.hInstance, nullptr);
    SetLayeredWindowAttributes(g_ov, KEY_COLOR, 0, LWA_COLORKEY);
    ShowWindow(g_ov, SW_SHOWNOACTIVATE);
}

void overlaySet(const OverlayHint& h) {
    if (g_pick != PickMode::None) return; // 拾取中不显示悬停预览
    // 审计修复：仅当 hint 内容变化时才重绘（原每帧无条件 Invalidate+UpdateWindow 全屏重绘）
    if (g_hint.active == h.active && g_hint.isRect == h.isRect
        && g_hint.x == h.x && g_hint.y == h.y && g_hint.w == h.w && g_hint.h == h.h)
        return;
    g_hint = h;
    repaint();
}

void pickStart(PickMode m) {
    if (!g_ov || m == PickMode::None) return;
    g_hint = OverlayHint{};
    g_result = {};
    g_anchorSet = false;
    POINT p;
    GetCursorPos(&p);
    g_cur = p;
    g_pick = m;
    SetCapture(g_ov);
    applyStyle(true);
    hideMainForPick(); // 先让浮层就位/捕获鼠标，再隐藏主窗，避免拾取前丢一帧点击
}

PickResult pickPoll() {
    return g_result; // 调用方读后自己用；下次 pickStart 时清空
}

// ---- 截图流程（图片库「截图导入」用）----
bool captureStart() {
    if (!g_ov || g_captureActive) return false;
    g_captureActive = true;
    if (g_mainWnd) ShowWindow(g_mainWnd, SW_MINIMIZE); // 让出屏幕供框选
    pickStart(PickMode::Rect);
    return true;
}

void captureDone() {
    g_captureActive = false;
    if (g_mainWnd) {
        ShowWindow(g_mainWnd, SW_RESTORE);
        SetForegroundWindow(g_mainWnd); // 回到前台，用户继续在图片库操作
    }
}

void overlayShutdown() {
    // 退出时若拾取仍在进行：先清状态再销毁浮层，避免 DestroyWindow 触发的
    // WM_CAPTURECHANGED 走恢复路径让主窗在退出瞬间闪现/抢前台
    g_pick = PickMode::None;
    g_anchorSet = false;
    g_hideMainForPick = false;
    if (g_ov) { DestroyWindow(g_ov); g_ov = nullptr; }
}

} // namespace axui
