// ============================================================
// AutoX UI - Dear ImGui (DX11) 前端入口
//   引擎源码引用 D:/C++/Auto/src（单一真源，本仓库只放 UI）
//   本文件负责：窗口 / ImGui 初始化 / 中文字体 / IME 输入法 / 中文环境自检面板
// ============================================================
#include <algorithm>
#include <Windows.h>
#include <shellapi.h>  // Shell_NotifyIconW / NOTIFYICONDATAW（系统托盘图标）
#include <d3d11.h>
#include <imm.h>
#include <cstdio>
#include <string>
#include <fstream>

#include "imgui.h"
#include "imgui_impl_win32.h"
#include "imgui_impl_dx11.h"
#include "ui/UiApp.h"
#include "ui/UiRender.h"
#include "ui/RunWin.h"   // shutdownThreads（退出收尾）
#include "ui/Schema.h"
#include "ui/Overlay.h"
#include "ui/ExcelSync.h"
#include "ui/ImageLib.h"
#include "ui/UiPrefs.h" // UI 偏好（撤回次数/字号/自动备份；Temp\ui_prefs.txt）
#include "core/App.h"
#include "core/Config.h"
#include "core/Logger.h"
#include "script/ConfigLoader.h"
#include "script/Executor.h" // evalExprPublic（--test-expr 自检）
#include "script/XlsxToCsv.h" // --test-excel 读回验证
#include "script/XlsxWriter.h" // --test-excel 多工作表自检（写测试表）
#include "script/CsvLoader.h" // --test-excel 读回验证

// imgui_impl_win32.h 将该声明放在 #if 0 内，按官方指引在此前置声明
extern IMGUI_IMPL_API LRESULT ImGui_ImplWin32_WndProcHandler(HWND hWnd, UINT msg, WPARAM wParam, LPARAM lParam);

#pragma comment(lib, "imm32.lib")

// ---------------- DX11 全局 ----------------
static ID3D11Device*           g_d3d     = nullptr;
static ID3D11DeviceContext*    g_ctx     = nullptr;
static IDXGISwapChain*         g_swap    = nullptr;
static ID3D11RenderTargetView* g_rtv     = nullptr;
static UINT                    g_resizeW = 0, g_resizeH = 0;

// ---------------- IME：ImGui 请求摆放输入法窗口时回调 ----------------
// 输入框激活时 ImGui 会调用它；把系统输入法的组合窗/候选窗移到光标处
static void imeSetData(ImGuiContext*, ImGuiViewport* vp, ImGuiPlatformImeData* data) {
    if (!vp || !data || !data->WantVisible) return;
    HWND hwnd = (HWND)vp->PlatformHandle;
    if (!hwnd) return;
    HIMC himc = ImmGetContext(hwnd);
    if (!himc) return;
    COMPOSITIONFORM cf{};
    cf.dwStyle      = CFS_POINT;
    cf.ptCurrentPos = { (LONG)data->InputPos.x, (LONG)data->InputPos.y };
    ImmSetCompositionWindow(himc, &cf);
    CANDIDATEFORM cdf{};
    cdf.dwStyle      = CFS_CANDIDATEPOS;
    cdf.ptCurrentPos = { (LONG)data->InputPos.x, (LONG)data->InputPos.y + 24 };
    ImmSetCandidateWindow(himc, &cdf);
    ImmReleaseContext(hwnd, himc);
}

// ---------------- 系统菜单中文化（标题栏右键菜单） ----------------
static void chineseSystemMenu(HWND hwnd) {
    HMENU m = GetSystemMenu(hwnd, FALSE);
    if (!m) return;
    ModifyMenuW(m, SC_RESTORE,  MF_BYCOMMAND | MF_STRING, SC_RESTORE,  L"还原(&R)");
    ModifyMenuW(m, SC_MOVE,     MF_BYCOMMAND | MF_STRING, SC_MOVE,     L"移动(&M)");
    ModifyMenuW(m, SC_SIZE,     MF_BYCOMMAND | MF_STRING, SC_SIZE,     L"大小(&S)");
    ModifyMenuW(m, SC_MINIMIZE, MF_BYCOMMAND | MF_STRING, SC_MINIMIZE, L"最小化(&N)");
    ModifyMenuW(m, SC_MAXIMIZE, MF_BYCOMMAND | MF_STRING, SC_MAXIMIZE, L"最大化(&X)");
    ModifyMenuW(m, SC_CLOSE,    MF_BYCOMMAND | MF_STRING, SC_CLOSE,    L"关闭(&C)\tAlt+F4");
}

// ---------------- 分栏拖拽（Win32 消息层处理，绕过 ImGui 窗口命中问题） ----------------
static axui::UiApp* g_app = nullptr;
static bool  g_ctxReady = false;   // ImGui 上下文就绪后才处理（避免 GetIO 空指针）
static int   g_dragDiv = 0;        // 0=无 1=左分栏 2=右分栏
static float g_dragOff = 0.0f;     // 按下点相对分栏线的偏移
static const float kDividerGrabW = 6.0f; // 拖拽热区宽度：只取分栏线右侧（下一窗口左内边距空白）

// 分栏热区判定：只认「分栏线右侧 6px」（中栏/右栏窗口的左内边距空白区）。
// 旧实现是 ±5px 双向热区，会盖住左栏滚动条（分栏线左侧紧贴滚动条）和中栏右边缘控件，
// 导致拖拽的命中优先级高于这些控件（点击/滚动被抢）。改为单向热区后互不干扰。
static int dividerHit(float x, float y) {
    if (!g_app || !g_ctxReady) return 0;
    float topH = axui::uiTopBarHeight(), statusH = axui::uiStatusBarHeight();
    float h = ImGui::GetIO().DisplaySize.y - topH - statusH;
    if (y < topH || y > topH + h) return 0;
    float lx = g_app->leftW;
    float rx = ImGui::GetIO().DisplaySize.x - g_app->rightW;
    // 左分栏线：右侧 6px 落在中栏窗口左内边距（无控件）
    if (x >= lx && x <= lx + kDividerGrabW) return 1;
    // 右分栏线：右侧 6px 落在右栏窗口左内边距（无控件）
    if (x >= rx && x <= rx + kDividerGrabW) return 2;
    return 0;
}

// ---------------- 窗口图标 / 系统托盘 ----------------
// 图标资源由 Lead 的 RC 文件嵌入 exe：101 ICON "assets/AutoX.ico"。
// 资源缺失时 LoadImage 返回 nullptr，窗口/托盘退回系统默认图标，不崩溃（保持原有启动行为）。
static const UINT kAppIconId   = 101;        // RC 图标资源 ID
static const UINT kTrayIconMsg = WM_APP + 1; // 托盘回调消息（点击/右键事件）
static const UINT kTrayIconId  = 1;          // 托盘图标 uID（同一窗口内唯一）
static const UINT kMenuShow    = 1001;       // 托盘右键菜单：显示主窗口
static const UINT kMenuExit    = 1002;       // 托盘右键菜单：退出程序
static HICON g_iconBig   = nullptr;          // 标题栏/任务栏大图标（资源 101）
static HICON g_iconSmall = nullptr;          // 标题栏小图标/托盘图标（资源 101 的小尺寸版本）
static bool  g_trayAdded = false;            // NIM_ADD 成功才在退出时 NIM_DELETE，避免误删/重复删

// 添加托盘图标：失败只写日志并继续运行（托盘不是主流程必需；窗口关闭仍然退出程序）
static void addTrayIcon(HWND hwnd) {
    NOTIFYICONDATAW nid{};
    nid.cbSize           = sizeof(nid);
    nid.hWnd             = hwnd;
    nid.uID              = kTrayIconId;
    nid.uFlags           = NIF_ICON | NIF_MESSAGE | NIF_TIP;
    nid.uCallbackMessage = kTrayIconMsg; // 托盘事件（双击/右键）发回 WM_APP+1
    nid.hIcon            = g_iconSmall ? g_iconSmall : g_iconBig; // 优先小图标，缺失时退回大图标
    lstrcpynW(nid.szTip, L"AutoX 自动化工具", ARRAYSIZE(nid.szTip));
    g_trayAdded = (Shell_NotifyIconW(NIM_ADD, &nid) != FALSE);
    if (!g_trayAdded)
        std::fprintf(stderr, "[托盘] 托盘图标创建失败（程序继续运行）\n");
}

// 退出时删除托盘图标：不删会在任务栏残留“幽灵”图标（直到鼠标划过任务栏才消失）
static void removeTrayIcon(HWND hwnd) {
    if (!g_trayAdded) return;
    NOTIFYICONDATAW nid{};
    nid.cbSize = sizeof(nid);
    nid.hWnd   = hwnd;
    nid.uID    = kTrayIconId;
    (void)Shell_NotifyIconW(NIM_DELETE, &nid);
    g_trayAdded = false;
}

// ---------------- 窗口过程 ----------------
static LRESULT WINAPI WndProc(HWND hwnd, UINT msg, WPARAM wp, LPARAM lp) {
    // ---- 托盘图标回调：自定义消息优先于 ImGui/默认窗口过程处理 ----
    if (msg == kTrayIconMsg) {
        switch (LOWORD(lp)) {
        case WM_LBUTTONDBLCLK: // 双击托盘：还原并激活主窗口
            ShowWindow(hwnd, SW_RESTORE);
            SetForegroundWindow(hwnd);
            return 0;
        case WM_RBUTTONUP: { // 右键托盘：弹出「显示主窗口 / 退出程序」菜单
            HMENU menu = CreatePopupMenu();
            if (!menu) return 0;
            AppendMenuW(menu, MF_STRING, kMenuShow, L"显示主窗口");
            AppendMenuW(menu, MF_STRING, kMenuExit, L"退出程序");
            POINT pt;
            GetCursorPos(&pt);
            // 先把窗口置前再弹菜单：否则点击菜单外部时菜单可能不消失、命令也不回传（Win32 托盘菜单常见坑）
            SetForegroundWindow(hwnd);
            // 不带 TPM_RETURNCMD：TrackPopupMenu 会把选中项以 WM_COMMAND 发回本窗口，由 WM_COMMAND 分支统一处理
            (void)TrackPopupMenu(menu, TPM_RIGHTBUTTON, pt.x, pt.y, 0, hwnd, nullptr);
            DestroyMenu(menu);
            (void)PostMessageW(hwnd, WM_NULL, 0, 0); // 文档建议：清掉菜单残留消息，避免下次右键异常
            return 0;
        }
        default:
            return 0; // 其它托盘事件（单击/移动）不处理，避免继续传给默认窗口过程
        }
    }
    // ---- 分栏拖拽：在 ImGui 之前拦截 ----
    switch (msg) {
    case WM_LBUTTONDOWN: {
        // P2-6：只在 AutoX 为前台窗口时拦截分栏热区（设置窗口/其他程序盖住分栏时不应抢鼠标）
        if (GetForegroundWindow() != hwnd) break;
        float mx = (float)(short)LOWORD(lp), my = (float)(short)HIWORD(lp);
        int dv = dividerHit(mx, my);
        if (dv) {
            g_dragDiv = dv;
            g_dragOff = mx - (dv == 1 ? g_app->leftW : (ImGui::GetIO().DisplaySize.x - g_app->rightW));
            SetCapture(hwnd);
            return 0;
        }
        break;
    }
    case WM_MOUSEMOVE:
        if (g_dragDiv) {
            float mx = (float)(short)LOWORD(lp);
            if (g_dragDiv == 1) {
                float nw = mx - g_dragOff;
                g_app->leftW = nw < 200.0f ? 200.0f : (nw > 620.0f ? 620.0f : nw);
            } else {
                float nw = ImGui::GetIO().DisplaySize.x - (mx - g_dragOff);
                g_app->rightW = nw < 300.0f ? 300.0f : (nw > 700.0f ? 700.0f : nw);
            }
            return 0;
        }
        break;
    case WM_LBUTTONUP:
        if (g_dragDiv) {
            // 完善：分栏拖拽结束落盘宽度（按释放点重算最终拖拽值，避免快速拖拽时上一帧还没同步到偏好内存）
            if (g_app) {
                float mx = (float)(short)LOWORD(lp);
                if (g_dragDiv == 1) {
                    float nw = mx - g_dragOff;
                    axui::uiPrefsMutable().leftW = (int)std::lround(nw < 200.0f ? 200.0f : (nw > 620.0f ? 620.0f : nw));
                } else {
                    float nw = ImGui::GetIO().DisplaySize.x - (mx - g_dragOff);
                    axui::uiPrefsMutable().rightW = (int)std::lround(nw < 300.0f ? 300.0f : (nw > 700.0f ? 700.0f : nw));
                }
            }
            axui::saveUiPrefs();
            ReleaseCapture(); g_dragDiv = 0; return 0;
        }
        break;
    case WM_CAPTURECHANGED:
    case WM_CANCELMODE:
        // P2-6：捕获被系统打断时复位拖拽状态，避免后续 mousemove 继续拖分栏
        g_dragDiv = 0;
        break;
    case WM_SETCURSOR:
        if (LOWORD(lp) == HTCLIENT) {
            POINT cp; GetCursorPos(&cp); ScreenToClient(hwnd, &cp);
            if (dividerHit((float)cp.x, (float)cp.y)) {
                SetCursor(LoadCursor(nullptr, IDC_SIZEWE));
                return TRUE;
            }
        }
        break;
    }
    // ImGui 后端已原生处理 WM_IME_COMPOSITION / WM_IME_CHAR（Unicode 窗口走 WM_CHAR 提交中文）；
    // WM_IME_SETCONTEXT 走默认 DefWindowProc，允许输入法绘制自己的组合窗/候选窗
    if (ImGui_ImplWin32_WndProcHandler(hwnd, msg, wp, lp))
        return true;
    switch (msg) {
    case WM_COMMAND:
        // 托盘右键菜单命令（TrackPopupMenu 回传）：菜单 ID 见 kMenuShow / kMenuExit
        if (LOWORD(wp) == kMenuShow) {
            ShowWindow(hwnd, SW_RESTORE);
            SetForegroundWindow(hwnd);
            return 0;
        }
        if (LOWORD(wp) == kMenuExit) {
            // 走正常关闭流程：WM_CLOSE → WM_DESTROY（删托盘图标）→ 主循环退出
            (void)PostMessageW(hwnd, WM_CLOSE, 0, 0);
            return 0;
        }
        break;
    case WM_INITMENU:
        // 系统菜单每次弹出时 Windows 会重置文本，重新套中文
        if ((HMENU)wp == GetSystemMenu(hwnd, FALSE)) chineseSystemMenu(hwnd);
        break;
    case WM_SIZE:
        if (wp != SIZE_MINIMIZED) { g_resizeW = LOWORD(lp); g_resizeH = HIWORD(lp); }
        return 0;
    case WM_SYSCOMMAND:
        if ((wp & 0xfff0) == SC_KEYMENU) return 0; // 屏蔽 Alt 弹出系统菜单
        break;
    case WM_DESTROY:
        // 退出前删除托盘图标，避免任务栏残留“幽灵”图标
        removeTrayIcon(hwnd);
        PostQuitMessage(0);
        return 0;
    }
    return DefWindowProcW(hwnd, msg, wp, lp);
}

// ---------------- DX11 设备 ----------------
static bool createDevice(HWND hwnd) {
    DXGI_SWAP_CHAIN_DESC sd{};
    sd.BufferCount                        = 2;
    sd.BufferDesc.Width                   = 0;
    sd.BufferDesc.Height                  = 0;
    sd.BufferDesc.Format                  = DXGI_FORMAT_R8G8B8A8_UNORM;
    sd.BufferDesc.RefreshRate.Numerator   = 60;
    sd.BufferDesc.RefreshRate.Denominator = 1;
    sd.Flags                              = DXGI_SWAP_CHAIN_FLAG_ALLOW_MODE_SWITCH;
    sd.BufferUsage                        = DXGI_USAGE_RENDER_TARGET_OUTPUT;
    sd.OutputWindow                       = hwnd;
    sd.SampleDesc.Count                   = 1;
    sd.SampleDesc.Quality                 = 0;
    sd.Windowed                           = TRUE;
    sd.SwapEffect                         = DXGI_SWAP_EFFECT_DISCARD;
    UINT flags = 0;
#ifdef _DEBUG
    flags |= D3D11_CREATE_DEVICE_DEBUG;
#endif
    D3D_FEATURE_LEVEL level;
    const D3D_FEATURE_LEVEL levels[] = { D3D_FEATURE_LEVEL_11_0, D3D_FEATURE_LEVEL_10_0 };
    return D3D11CreateDeviceAndSwapChain(nullptr, D3D_DRIVER_TYPE_HARDWARE, nullptr, flags,
                                         levels, 2, D3D11_SDK_VERSION, &sd,
                                         &g_swap, &g_d3d, &level, &g_ctx) == S_OK;
}

// 审计修复：原实现忽略 GetBuffer / CreateRenderTargetView 的 HRESULT，失败时 g_rtv 为空，
// 随后 ClearRenderTargetView / OMSetRenderTargets 空指针崩溃。改为返回是否成功，失败时跳过渲染。
static bool createRTV() {
    if (g_rtv) { g_rtv->Release(); g_rtv = nullptr; }
    if (!g_swap || !g_d3d) return false;
    ID3D11Texture2D* back = nullptr;
    HRESULT hr = g_swap->GetBuffer(0, IID_ID3D11Texture2D, (void**)&back);
    if (FAILED(hr) || !back) return false;
    hr = g_d3d->CreateRenderTargetView(back, nullptr, &g_rtv);
    back->Release();
    if (FAILED(hr) || !g_rtv) { g_rtv = nullptr; return false; }
    return true;
}

static void cleanupDevice() {
    if (g_rtv)  { g_rtv->Release();  g_rtv  = nullptr; }
    if (g_swap) { g_swap->Release(); g_swap = nullptr; }
    if (g_ctx)  { g_ctx->Release();  g_ctx  = nullptr; }
    if (g_d3d)  { g_d3d->Release();  g_d3d  = nullptr; }
}

// ---------------- 入口 ----------------
// 为 GUI 子系统程序接上控制台并把标准流接过去（自检打印 / 用户调试用）
static void attachConsole() {
    // 从命令行启动时挂到父控制台（自检输出回到终端）；双击启动时新建控制台窗口
    if (!AttachConsole(ATTACH_PARENT_PROCESS))
        AllocConsole();
    FILE* f = nullptr;
    freopen_s(&f, "CONOUT$", "w", stdout);
    freopen_s(&f, "CONOUT$", "w", stderr);
    freopen_s(&f, "CONIN$", "r", stdin);
    SetConsoleOutputCP(CP_UTF8);
    SetConsoleCP(CP_UTF8);
}

int WINAPI wWinMain(HINSTANCE, HINSTANCE, LPWSTR, int) {
    // UI 偏好（Temp\ui_prefs.txt）：撤回次数/字号/自动备份（在字体加载前读入字号）
    axui::loadUiPrefs();
    // 审计修复：命令行指定的表格也作为编辑器加载/保存目标（原先只用于读配置，
    // 界面固定加载 exe\script.xlsx，出现"配置来自 A、保存到 B"的不一致）
    std::string startupXlsx;
    // 审计修复2：记录表格路径是否真正来自命令行参数（默认路径不存在时不再误报「命令行指定」）
    bool cmdlineXlsx = false;
    // 高 DPI 感知（2560x1440 等高分屏）
    SetProcessDpiAwarenessContext(DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2);

    // 命令行参数处理 + 无窗口模式（配置表「打开UI窗口」= False 时直接运行任务）
    {
        int argc = 0;
        wchar_t** argv = CommandLineToArgvW(GetCommandLineW(), &argc);
        bool testSchema = false, testExcel = false, testExpr = false, testPrefs = false;
        for (int i = 1; i < argc; ++i) {
            if (wcscmp(argv[i], L"--test-schema") == 0) testSchema = true;
            if (wcscmp(argv[i], L"--test-excel") == 0) testExcel = true;
            if (wcscmp(argv[i], L"--test-expr") == 0) testExpr = true;
            if (wcscmp(argv[i], L"--test-prefs") == 0) testPrefs = true;
        }
        // 自检模式：不碰控制台——stdout 继承自父进程（终端/重定向管道），printf 直接输出
        if (testExpr) {
            // 表达式试算器引擎侧自检（与 UI 试算器同一入口 evalExprPublic）
            std::printf("evalExprPublic 自检:\n");
            std::printf("  1+2*3          = [%s]\n", ax::evalExprPublic("1+2*3").c_str());
            std::printf("  {1:10/2+1}     = [%s]\n", ax::evalExprPublic("{1:10/2+1}").c_str());
            std::printf("  {1:5>3}        = [%s]\n", ax::evalExprPublic("{1:5>3}").c_str());
            std::printf("  {1:(1+2)*4}    = [%s]\n", ax::evalExprPublic("{1:(1+2)*4}").c_str());
            std::printf("  {2:剩_个}      = [%s]\n", ax::evalExprPublic("{2:剩_个}").c_str());
            LocalFree(argv);
            return 0;
        }
        if (testPrefs) {
            // UiPrefs 读写自检：默认值 / 持久化 / 旧文件缺键兼容
            // 全程用独立临时文件 Temp\ui_prefs_test.txt，不触碰用户真实偏好 Temp\ui_prefs.txt
            std::string tdir = ax::exeDir() + "\\Temp";
            CreateDirectoryW(ax::utf8ToWstring(tdir).c_str(), nullptr);
            std::string tf = tdir + "\\ui_prefs_test.txt";
            std::wstring wtf = ax::utf8ToWstring(tf);
            int fails = 0;
            auto check = [&](bool ok, const char* what) {
                std::printf("  %s: [%s]\n", what, ok ? "OK" : "FAIL");
                if (!ok) ++fails;
            };
            std::printf("UiPrefs（独立临时文件 ui_prefs_test.txt）自检:\n");
            DeleteFileW(wtf.c_str());
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().hideOnPick, "无文件时 hideOnPick 默认 true");
            // 完善：无文件时分栏宽度用默认值（leftW=220 / rightW=470）
            check(axui::uiPrefs().leftW == 220 && axui::uiPrefs().rightW == 470,
                  "无文件时 leftW=220 / rightW=470");
            // 浅色变体颜色倾向系数 lightTint：默认 0.45（设置 → 本机偏好 → 外观可调）
            check(axui::uiPrefs().lightTint > 0.449f && axui::uiPrefs().lightTint < 0.451f,
                  "无文件时 lightTint 默认 0.45");
            // 删除文件前二次确认的存储字段：默认 false = 需要确认（界面显示为「删除文件前二次确认」勾选）
            check(!axui::uiPrefs().deleteSkipConfirm, "无文件时 deleteSkipConfirm 默认 false");
            axui::uiPrefsMutable().deleteSkipConfirm = true;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().deleteSkipConfirm, "保存 deleteSkipConfirm true 后读回 true");
            axui::uiPrefsMutable().deleteSkipConfirm = false;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            axui::uiPrefsMutable().hideOnPick = false;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            check(!axui::uiPrefs().hideOnPick, "保存 false 后读回 false");
            axui::uiPrefsMutable().hideOnPick = true;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().hideOnPick, "保存 true 后读回 true");
            // 浅色变体颜色倾向 lightTint：保存读回一致；越界值读入时 clamp 到 0~0.75
            axui::uiPrefsMutable().lightTint = 0.42f;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().lightTint > 0.419f && axui::uiPrefs().lightTint < 0.421f,
                  "保存 lightTint 0.42 后读回一致");
            {
                std::ofstream f(wtf, std::ios::binary | std::ios::trunc);
                f << "lightTint=0.99\n"; // 越界值：读入时必须 clamp 回 0~0.75
            }
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().lightTint > 0.749f && axui::uiPrefs().lightTint < 0.751f,
                  "lightTint 越界时 clamp 到 0.75");
            // 完善：分栏宽度保存后读回一致；越界值读入时 clamp 到 200~620 / 300~700
            axui::uiPrefsMutable().leftW = 520;
            axui::uiPrefsMutable().rightW = 640;
            axui::saveUiPrefs(tf);
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().leftW == 520 && axui::uiPrefs().rightW == 640,
                  "保存分栏宽度 520/640 后读回一致");
            {
                std::ofstream f(wtf, std::ios::binary | std::ios::trunc);
                f << "leftW=9999\nrightW=1\n"; // 越界值：读入时必须 clamp 回合法范围
            }
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().leftW == 620 && axui::uiPrefs().rightW == 300,
                  "分栏宽度越界时 clamp 到 200~620 / 300~700");
            {
                std::ofstream f(wtf, std::ios::binary | std::ios::trunc);
                f << "undoLimit=30\n"; // 模拟旧版偏好文件：没有 hideOnPick 键
            }
            axui::uiPrefsMutable().hideOnPick = false; // 先污染内存值，确保断言的是"load 回默认"而非旧值残留
            axui::loadUiPrefs(tf);
            check(axui::uiPrefs().hideOnPick, "旧文件缺键时回退默认 true");
            DeleteFileW(wtf.c_str());
            axui::loadUiPrefs(); // 恢复真实偏好（正式文件路径）
            std::printf("==== UiPrefs 自检%s ====\n", fails ? "失败" : "全部通过");
            LocalFree(argv);
            return fails ? 1 : 0;
        }
        if (testSchema) {
            // P2-20：按 [FAIL] 标记返回退出码（原来固定 0，打包/验收脚本无法判断自检失败）
            const std::string sr = axui::schemaSelfTest();
            std::fputs(sr.c_str(), stdout);
            LocalFree(argv);
            return sr.find("[FAIL]") != std::string::npos ? 1 : 0;
        }
        if (testExcel) {
            int fails = 0; // 任一断言失败 → 退出码 1（自检结果可被脚本/CI 判断）
            std::string p = ax::exeDir() + "\\script.xlsx";
            std::string err;
            auto names = axui::excelSheetNames(p, err);
            std::printf("工作表清单（%s）:\n", err.empty() ? "OK" : err.c_str());
            for (auto& n : names) std::printf("  - %s\n", n.c_str());
            auto groups = axui::excelReadConfig(p, err);
            std::printf("配置表分组 %d 个（%s）:\n", (int)groups.size(), err.c_str());
            for (auto& g : groups)
                std::printf("  [%s] %d 项\n", g.name.c_str(), (int)g.items.size());
            axui::UiApp ta;
            err = axui::excelLoad(ta, p);
            std::printf("任务步骤 %d 行（%s）\n", (int)ta.steps.size(), err.c_str());
            // 自检：强制塞一个测试块（覆盖"表格无块列表表→保存时自动新建"路径）
            {
                axui::UiStep bs;
                bs.id = "S001"; bs.ctrl = ""; bs.action = "鼠标点击"; bs.param = "X100Y100";
                ta.blocks["测试块"] = { bs };
            }
            std::printf("测试块已塞入（blocks=%d）\n", (int)ta.blocks.size());
            // 自检：禁用行保存语义——禁用状态不持久化，动作列写回禁用前的原动作
            // 用不存在的步骤 ID（S999），避免与真实表格行（S001~S105）重名干扰读回断言
            {
                axui::UiStep ds;
                ds.id = "S999"; ds.action = "鼠标双击"; ds.param = "X200Y200";
                ds.disabled = true; ds.origAction = "鼠标双击";
                ta.steps.push_back(ds);
            }
            // 自检：多行文本参数保存链路（真实换行 → 参数串单行，避免 CSV/xlsx 行结构被撑坏）
            {
                axui::UiStep ms;
                ms.id = "S998"; ms.action = "文本写入";
                const axui::ActionDef* wa = axui::findAction("文本写入");
                std::map<std::string, std::string> f;
                f["path"] = "D:\\t.txt"; f["content"] = "A\nB"; // 真实换行（多行框输入）
                if (wa) ms.param = axui::compileParam(*wa, f);
                ta.steps.push_back(ms);
            }
            // 保存管道自检：复制到临时文件写回（不动真实表格）
            std::string tmpX = ax::exeDir() + "\\Temp\\save_test.xlsx";
            CopyFileW(ax::utf8ToWstring(p).c_str(), ax::utf8ToWstring(tmpX).c_str(), FALSE);
            std::printf("保存测试 → %s\n", tmpX.c_str());
            // 用工作簿里的实际页签名，不依赖「任务列表」这个名字（用户可能改名/删除）
            std::string firstSheet, anySheet;
            {
                std::string ne;
                auto ns = axui::excelSheetNames(tmpX, ne);
                if (!ns.empty()) firstSheet = ns[0];
                if (ns.size() > 1) anySheet = ns[1];
            }
            std::printf("excelSave 结果: [%s]\n（目标表：%s）\n",
                        axui::excelSave(ta, tmpX, firstSheet).c_str(), firstSheet.c_str());
            // ---- 多工作表自检：解析规则 + 显式不存在 + 保存不挪页签/不改其它表 ----
            {
                auto check = [&](bool ok, const char* what) {
                    std::printf("  %s: [%s]\n", what, ok ? "OK" : "FAIL");
                    if (!ok) ++fails;
                };
                check(!ta.dirty, "加载后 dirty=false（未修改不弹询问的前提）");
                std::string serr, sn, rerr2;
                bool r1 = axui::resolveTaskSheet(tmpX, sn, rerr2);
                // 默认规则：返回空串 = 第一张（excelLoad 会把空串补成实际第一张名）
                check(r1 && sn.empty(), "多表：默认解析=第一张（空串）");
                // 方案列表：只排除「块列表」「配置表」（用户定稿）
                {
                    axui::UiApp tl;
                    tl.scriptPath = tmpX;
                    axui::uiRefreshSheetList(tl);
                    const bool noBlock = std::find(tl.sheetList.begin(), tl.sheetList.end(), "块列表") == tl.sheetList.end();
                    const bool noCfg = std::find(tl.sheetList.begin(), tl.sheetList.end(), "配置表") == tl.sheetList.end();
                    const bool noAction = std::find(tl.sheetList.begin(), tl.sheetList.end(), "动作列表") == tl.sheetList.end();
                    check(!tl.sheetList.empty() && noBlock && noCfg && noAction,
                          "多表：方案列表排除 块列表/配置表/动作列表");
                }
                // 显式解析用工作簿里实际存在的另一张表（动态，不硬编码名称）
                bool r2 = !anySheet.empty() && axui::resolveTaskSheet(tmpX, sn, rerr2, anySheet) && sn == anySheet;
                check(r2, "多表：显式解析存在的表");
                bool r3 = axui::resolveTaskSheet(tmpX, sn, rerr2, "任务_不存在");
                check(!r3, "多表：显式不存在的表必须报错");
                // 保存当前表前后：页签顺序不变 + 配置分组数不变（只写目标表，不碰其它表）
                auto readSheet = [&](const std::string& sheet, std::vector<std::string>& out) {
                    out.clear();
                    ax::XlsxToCsv c;
                    std::string csv = ax::exeDir() + "\\Temp\\save_test_ro.CSV";
                    DeleteFileW(ax::utf8ToWstring(csv).c_str());
                    if (!c.convert(tmpX, csv, sheet, true)) return false;
                    ax::CsvLoader l;
                    if (!l.load(csv)) return false;
                    for (auto& r : l.rows()) out.push_back(r.stepID + "|" + r.param);
                    return true;
                };
                std::vector<std::string> aBefore, aAfter;
                const bool aReadOk = readSheet(firstSheet, aBefore);
                auto before = axui::excelSheetNames(tmpX, serr);
                auto cfgBefore = axui::excelReadConfig(tmpX, serr);
                std::string svErr = axui::excelSave(ta, tmpX, firstSheet);
                auto after = axui::excelSheetNames(tmpX, serr);
                auto cfgAfter = axui::excelReadConfig(tmpX, serr);
                check(svErr.empty() && before == after, "多表：保存后页签顺序不变");
                check(cfgBefore.size() == cfgAfter.size(), "多表：保存只写目标表（配置分组不变）");
                // 保存「另一张表」后，A（当前表）内容不能变（防按默认规则写到第一张）
                if (!anySheet.empty()) {
                    std::string sv2 = axui::excelSave(ta, tmpX, anySheet);
                    const bool aRead2 = readSheet(firstSheet, aAfter);
                    check(sv2.empty() && aReadOk && aRead2 && aBefore == aAfter,
                          "多表：保存 B 表后 A 表内容不变");
                }
                const std::string saveMissing = axui::excelSave(ta, tmpX, "任务_不存在");
                check(!saveMissing.empty(), "多表：显式保存不存在的表必须失败");
                std::printf("多表自检：目标表=[%s] 显式=[%s] 保存=[%s] 保存不存在=[%s]\n",
                            firstSheet.c_str(), r2 ? anySheet.c_str() : "FAIL", svErr.c_str(), saveMissing.c_str());
                std::printf("多表自检：失败项 %d 个\n", fails);
            }
            // 读回验证禁用行动作列 = 原动作（不是「无执行」）；并验证多行参数行结构完整、控制行 C 列为空
            {
                ax::XlsxToCsv conv;
                std::string csvT = ax::exeDir() + "\\Temp\\save_test.CSV";
                ax::CsvLoader ld;
                bool disOk = false, multiOk = false, ctrlOk = true;
                if (conv.convert(tmpX, csvT, "", true) && ld.load(csvT)) {
                    for (auto& r : ld.rows()) {
                        if (r.stepID == "S999") disOk = (r.action == "鼠标双击");
                        if (r.stepID == "S998") {
                            // 读回后参数串必须是单行，且换行以字面 \n 保存
                            multiOk = (r.param.find('\n') == std::string::npos
                                       && r.param.find("\\n") != std::string::npos);
                        }
                        // 控制行（if/else/end/loop/loopend）C 列必须为空
                        if (!r.ctrl.empty() && !r.action.empty()) ctrlOk = false;
                    }
                }
                std::printf("禁用行保存语义: [%s]\n", disOk ? "OK（动作列写回原动作）" : "FAIL（被写成了无执行）");
                std::printf("多行参数保存链路: [%s]\n", multiOk ? "OK（参数串单行）" : "FAIL（参数被多行撑坏）");
                std::printf("控制行 C 列保持为空: [%s]\n", ctrlOk ? "OK" : "FAIL（控制行被写入动作类型）");
                if (!disOk) ++fails;
                if (!multiOk) ++fails;
                if (!ctrlOk) ++fails;
            }
            // 测试收尾：excelSave 内部的自动备份会留下 Temp 测试表的 .bak，删除避免污染用户备份目录
            // （08 起备份名带源路径 hash：save_test.xlsx.<hex>.bak，这里按通配清理）
            {
                const std::wstring saveDir = ax::utf8ToWstring(ax::exeDir()) + L"\\Save\\";
                WIN32_FIND_DATAW fd{};
                HANDLE h = FindFirstFileW((saveDir + L"save_test.xlsx.*.bak").c_str(), &fd);
                if (h == INVALID_HANDLE_VALUE)
                    h = FindFirstFileW((saveDir + L"save_test.xlsx.bak").c_str(), &fd);
                if (h != INVALID_HANDLE_VALUE) {
                    do {
                        DeleteFileW((saveDir + fd.cFileName).c_str());
                    } while (FindNextFileW(h, &fd));
                    FindClose(h);
                }
            }
            std::vector<std::pair<std::string, std::string>> chg = { { "鼠标移动耗时", "7" } };
            // 多工作表：不再传 runSheet（配置保存也不应把任务表挪到第一位）
            std::printf("excelSaveConfig 结果: [%s]\n",
                        axui::excelSaveConfig(tmpX, chg).c_str());
            std::printf("==== 自检失败项 %d 个 ====\n", fails);
            LocalFree(argv);
            return fails ? 1 : 0; // 任一断言失败返回非零（自检结果可被脚本/CI 判断）
        }
        // 表格路径：命令行参数（非 - 开头）优先，否则 exe 目录 script.xlsx
        std::string xlsx = ax::exeDir() + "\\script.xlsx";
        for (int i = 1; i < argc; ++i) {
            if (argv[i][0] != L'-') {
                xlsx = ax::wstringToUtf8(argv[i]);
                cmdlineXlsx = true;
                break;
            }
        }
        startupXlsx = xlsx; // 审计修复：同一路径用于编辑器加载/保存（见下方启动加载）
        std::vector<std::string> warns;
        ax::ConfigLoader::load(xlsx, warns);
        // UI 入口也要初始化分辨率/默认路径：归一化坐标（录制编码、XY 反算）依赖 base_resolution，
        // 只加载配置表不会填充它（原来只有引擎 runApp 才 initSystemInfo）
        ax::g_cfg.initSystemInfo();
        // CMD 命令框显示规则：
        // · 不启用 Imgui（直接运行任务）→ 始终显示 CMD（「引擎是否替代cmd」不影响直接运行模式）
        // · 启用 Imgui → 按「引擎是否替代cmd」判断：True=不显示 cmd，False=额外显示 cmd 调试窗口
        if (!ax::g_cfg.ui_open || !ax::g_cfg.ui_concealCmd)
            attachConsole();
        // 审计修复：warns 原先填充后从未读取（死变量）→ 控制台就绪后输出，便于排查配置问题
        for (const auto& w : warns) std::fprintf(stderr, "[配置] %s\n", w.c_str());
        if (!ax::g_cfg.ui_open) {
            // 无窗口模式：直接按引擎流程运行任务（控制台行为）
            int rc = ax::runApp(argc, argv);
            LocalFree(argv);
            return rc;
        }
        LocalFree(argv);
    }

    WNDCLASSEXW wc{};
    wc.cbSize        = sizeof(wc);
    wc.style         = CS_CLASSDC;
    wc.lpfnWndProc   = WndProc;
    wc.hInstance     = GetModuleHandleW(nullptr);
    // 窗口图标：RC 资源 101 的大图标（标题栏/任务栏）与小图标（标题栏左上角）；
    // LoadImage 失败返回 nullptr，窗口类退回系统默认图标（不崩溃，保持原有启动行为）
    g_iconBig   = (HICON)LoadImageW(wc.hInstance, MAKEINTRESOURCEW(kAppIconId), IMAGE_ICON,
                                    GetSystemMetrics(SM_CXICON), GetSystemMetrics(SM_CYICON), LR_SHARED);
    g_iconSmall = (HICON)LoadImageW(wc.hInstance, MAKEINTRESOURCEW(kAppIconId), IMAGE_ICON,
                                    GetSystemMetrics(SM_CXSMICON), GetSystemMetrics(SM_CYSMICON), LR_SHARED);
    wc.hIcon         = g_iconBig;
    wc.hIconSm       = g_iconSmall;
    wc.hCursor       = LoadCursor(nullptr, IDC_ARROW);
    wc.lpszClassName = L"AutoX_UI_Window";
    RegisterClassExW(&wc);
    HWND hwnd = CreateWindowExW(0, wc.lpszClassName,
                                L"AutoX · 自动化软件",
                                WS_OVERLAPPEDWINDOW,
                                CW_USEDEFAULT, CW_USEDEFAULT, 1600, 900,
                                nullptr, nullptr, wc.hInstance, nullptr);
    if (!hwnd) { std::fprintf(stderr, "创建窗口失败\n"); return 1; }
    // 创建后显式设置标题栏/任务栏图标：部分主题下窗口类图标不会自动刷新，WM_SETICON 更可靠；
    // 资源缺失（LoadImage 返回 null）时保持系统默认图标，不影响窗口创建
    if (g_iconBig)   (void)SendMessageW(hwnd, WM_SETICON, ICON_BIG,   (LPARAM)g_iconBig);
    if (g_iconSmall) (void)SendMessageW(hwnd, WM_SETICON, ICON_SMALL, (LPARAM)g_iconSmall);
    if (g_iconBig || g_iconSmall)
        std::fprintf(stderr, "[图标] 窗口图标已设置（资源 ID %u）\n", kAppIconId);
    else
        std::fprintf(stderr, "[图标] 未找到图标资源 ID %u，使用系统默认图标\n", kAppIconId);
    chineseSystemMenu(hwnd); // 系统菜单中文（首次创建即套用）
    axui::overlayInit(hwnd); // 屏幕悬停预览浮层（试做模块）

    if (!createDevice(hwnd)) {
        // 审计修复：失败路径统一释放已创建的窗口/浮层/部分 D3D 对象（原先直接 return 1 残留资源）
        std::fprintf(stderr, "创建 DX11 设备失败\n");
        axui::overlayShutdown();
        cleanupDevice();
        DestroyWindow(hwnd);
        UnregisterClassW(wc.lpszClassName, wc.hInstance);
        return 1;
    }
    if (!createRTV()) std::fprintf(stderr, "创建渲染目标失败（本帧跳过渲染）\n");

    IMGUI_CHECKVERSION();
    ImGui::CreateContext();
    g_ctxReady = true; // 此后 WndProc 才能使用 ImGui::GetIO()
    // imgui.ini（界面布局记忆）放到 Temp 目录，不污染 exe 目录
    {
        std::string iniDir = ax::exeDir() + "\\Temp";
        CreateDirectoryW(ax::utf8ToWstring(iniDir).c_str(), nullptr);
        static std::string iniPath = iniDir + "\\imgui.ini";
        ImGui::GetIO().IniFilename = iniPath.c_str();
    }
    ImGuiIO& io = ImGui::GetIO();
    io.ConfigFlags |= ImGuiConfigFlags_NavEnableKeyboard;
    // IME 定位回调：输入框激活时让输入法候选窗跟随光标
    ImGui::GetPlatformIO().Platform_SetImeDataFn = imeSetData;

    ImGui_ImplWin32_Init(hwnd);
    ImGui_ImplDX11_Init(g_d3d, g_ctx);
    axui::imageLibSetDevice(g_d3d, g_ctx); // 图片库缩略图（试做模块）

    // ---- 中文字体 + DPI 缩放 ----
    // 自定义字形范围：常用汉字 + 中文标点 + UI 特殊符号（⊕拾取 ⊞框选 ▶执行指示 │色条 –—…引号等）
    static const ImWchar g_fontRanges[] = {
        0x0020, 0x00FF, // 基本拉丁 + 拉丁补充
        0x2000, 0x206F, // 通用标点
        0x2100, 0x27BF, // 箭头 / 数学运算符(⊕⊞) / 几何图形(▶) / 制表框线(│)
        0x3000, 0x30FF, // CJK 符号与标点
        0x31F0, 0x31FF,
        0xFF00, 0xFFEF, // 全角形式
        0x4E00, 0x9FAF, // 常用汉字
        0,
    };
    float dpi = ImGui_ImplWin32_GetDpiScaleForHwnd(hwnd);
    ImFont* font = io.Fonts->AddFontFromFileTTF("C:\\Windows\\Fonts\\msyh.ttc",
                                                (float)axui::uiPrefs().fontSize * dpi, nullptr, g_fontRanges); // UI 字号（偏好 Temp\ui_prefs.txt，重启生效）
    if (font) std::fprintf(stderr, "[中文环境] 字体加载 OK：%s（DPI 缩放 %.2f）\n", font->GetDebugName(), dpi);
    else      std::fprintf(stderr, "[中文环境] 警告：加载中文字体 msyh.ttc 失败\n");
    ImGui::GetStyle().ScaleAllSizes(dpi);
    // 苹果风圆润化：加大圆角、细化边框、适度留白（原 WindowRounding 6 / FrameRounding 4 偏方正）。
    // 注意：这组值在 ScaleAllSizes 之后设为逻辑像素，与原有 6/4 的写法一致。
    ImGuiStyle& style = ImGui::GetStyle();
    style.WindowRounding    = 10.0f;
    style.ChildRounding     = 10.0f;
    style.FrameRounding     = 8.0f;
    style.PopupRounding     = 12.0f;
    style.ScrollbarRounding = 8.0f;
    style.GrabRounding      = 8.0f;
    style.TabRounding       = 8.0f;
    style.WindowBorderSize  = 1.0f;
    style.ChildBorderSize   = 1.0f;
    style.FrameBorderSize   = 1.0f;  // 输入框/按钮细描边，圆润不割裂
    style.WindowPadding     = ImVec2(10.0f, 8.0f);
    style.FramePadding      = ImVec2(10.0f, 6.0f);
    style.ItemSpacing       = ImVec2(8.0f, 6.0f);
    style.CellPadding       = ImVec2(8.0f, 5.0f);
    style.ScrollbarSize     = 12.0f;
    bool glyphChecked = false;
    axui::UiApp app;
    // 完善：分栏宽度从偏好恢复（重启后保持用户上次拖拽值；范围由 clampPanelWidths/拖拽再夹紧）
    app.leftW  = (float)axui::uiPrefs().leftW;
    app.rightW = (float)axui::uiPrefs().rightW;
    g_app = &app; // 分栏拖拽使用
    // 启动自动加载：命令行指定的表格（若有）或 exe 目录 script.xlsx
    // 审计修复：命令行表格也作为编辑器加载/保存目标，配置来源与编辑目标保持一致
    {
        std::string p = startupXlsx.empty() ? (ax::exeDir() + "\\script.xlsx") : startupXlsx;
        if (GetFileAttributesW(ax::utf8ToWstring(p).c_str()) != INVALID_FILE_ATTRIBUTES) {
            // 审计修复2：先清掉默认「就绪」，excelLoad 只会在有警告时写 app.status
            app.status.clear();
            // 启动默认方案：设置里配置的 defaultSheet；未配置/不存在 → 第一张（用户定稿）
            std::string defaultSheet = axui::uiPrefs().defaultSheet;
            std::string defNote;
            if (!defaultSheet.empty()) {
                std::string se;
                auto names = axui::excelSheetNames(p, se);
                if (std::find(names.begin(), names.end(), defaultSheet) == names.end()) {
                    defNote = "默认方案「" + defaultSheet + "」不存在，已改用第一张表；";
                    defaultSheet.clear();
                }
            }
            std::string err = axui::excelLoad(app, p, defaultSheet);
            // 启动容错：没配默认方案时，第一张可能不是任务表（如「说明表」）——自动找列表里
            // 第一个表头能识别的任务表，避免"打开就识别失败/没有步骤可编辑"
            if (!err.empty() && defaultSheet.empty()) {
                app.scriptPath = p; // 临时给页签扫描用（失败时下面恢复）
                axui::uiRefreshSheetList(app);
                for (const auto& s : app.sheetList) {
                    std::string e2 = axui::excelLoad(app, p, s);
                    if (e2.empty()) {
                        defNote += "第一张不是任务表，已自动选择「" + s + "」；";
                        err.clear();
                        break;
                    }
                }
                if (!err.empty()) app.scriptPath.clear();
            }
            if (err.empty()) {
                // 审计修复2：先保存 excelLoad 写入的警告（块表损坏/旧夹层块/参数提示），再拼接加载路径
                const std::string loadNote = app.status;
                app.scriptPath = p;
                app.status = defNote + "已加载 " + p + (loadNote.empty() ? "" : "；" + loadNote);
                axui::uiRefreshSheetList(app); // 多工作表：填充「执行方案」下拉
            }
            else app.status = "加载失败: " + err + "（" + p + "）";
        } else if (cmdlineXlsx) {
            // 命令行指定的表格不存在：明确提示实际路径，不再静默回退到 exe\script.xlsx
            app.status = "命令行指定的表格不存在: " + p;
        } else {
            // B2：与「保存」实际行为一致——本版没有「无工作簿草稿/另存为」流程，
            // 提示用户放默认表格或命令行指定（原来「请另存为」与实际能力矛盾）。
            app.status = "未找到默认表格；请把工作簿放到 exe 同目录（script.xlsx）或用命令行指定表格路径：" + p;
        }
    }

    ShowWindow(hwnd, SW_SHOWDEFAULT);
    UpdateWindow(hwnd);

    // 系统托盘图标：窗口创建完成后再添加（失败只写日志并继续运行；关闭窗口仍退出程序，不做最小化到托盘）
    addTrayIcon(hwnd);

    bool running = true;
    while (running) {
        MSG msg;
        while (PeekMessageW(&msg, nullptr, 0, 0, PM_REMOVE)) {
            if (msg.message == WM_QUIT) { running = false; }
            TranslateMessage(&msg);
            DispatchMessageW(&msg);
        }
        if (!running) break;

        if (g_resizeW > 0 && g_resizeH > 0) {
            g_ctx->OMSetRenderTargets(0, nullptr, nullptr);
            if (g_rtv) { g_rtv->Release(); g_rtv = nullptr; }
            // 审计修复：检查 ResizeBuffers / 重建 RTV 的返回值（原先全程不检查，失败后渲染崩溃）
            HRESULT hr = g_swap->ResizeBuffers(0, g_resizeW, g_resizeH, DXGI_FORMAT_UNKNOWN, 0);
            if (FAILED(hr)) std::fprintf(stderr, "ResizeBuffers 失败 (0x%08X)\n", (unsigned)hr);
            else if (!createRTV()) std::fprintf(stderr, "重建渲染目标失败，本帧跳过渲染\n");
            g_resizeW = g_resizeH = 0;
        }

        ImGui_ImplDX11_NewFrame();
        ImGui_ImplWin32_NewFrame();
        ImGui::NewFrame();

        // 首帧后自检：常用中文字形是否都在图集里（图集在第一帧构建完成）
        if (!glyphChecked) {
            glyphChecked = true;
            const ImWchar test[] = { 0x81EA, 0x52A8, 0x5316, 0x8F6F, 0x4EF6, 0x6587, 0x4EF6 }; // 自动化软件文件
            bool ok = true;
            for (ImWchar c : test) {
                if (!io.Fonts->Fonts[0]->IsGlyphInFont(c)) { ok = false; break; }
            }
            std::fprintf(stderr, ok ? "[中文环境] 中文字形自检 OK（自动化软件文件）\n"
                                    : "[中文环境] 中文字形自检失败：有字符缺失\n");
        }

        // ---- 编辑器 ----
        axui::drawAll(app);

        ImGui::Render();
        // 审计修复：g_rtv 为空（设备丢失/创建失败）时跳过渲染，不再 ClearRenderTargetView(nullptr) 崩溃
        if (g_rtv) {
            g_ctx->OMSetRenderTargets(1, &g_rtv, nullptr);
            const ImVec4 clear = axui::uiClearColor(); // 清屏色跟随当前主题
            g_ctx->ClearRenderTargetView(g_rtv, (float*)&clear);
            ImGui_ImplDX11_RenderDrawData(ImGui::GetDrawData());
        }
        // 审计修复：Present 返回值检查（设备丢失时不再无声空转，只提示一次避免刷屏）
        HRESULT pr = g_swap->Present(1, 0);
        if (FAILED(pr)) {
            static bool presentWarned = false;
            if (!presentWarned) {
                presentWarned = true;
                std::fprintf(stderr, "Present 失败 (0x%08X)，渲染可能已失效\n", (unsigned)pr);
            }
        }
    }

    // 收尾：先停运行/保存/试运行/录制等后台线程并 join（防 joinable std::thread 析构 terminate）
    axui::shutdownThreads();
    ImGui_ImplDX11_Shutdown();
    ImGui_ImplWin32_Shutdown();
    ImGui::DestroyContext();
    axui::overlayShutdown();
    cleanupDevice();
    DestroyWindow(hwnd);
    UnregisterClassW(wc.lpszClassName, wc.hInstance);
    return 0;
}
