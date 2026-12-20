// ============================================================
// AutoX - 自动化软件（基础功能框架）
//   入口保持极简：解析宽字符命令行后交给 core/App.cpp 主流程。
//   主要流程、动作表、配置表详见「使用文档.md」。
//
// 用法: AutoX.exe [--sheet <工作表名>] [表格.xlsx]
//        不带表格参数时读取 exe目录\script.xlsx
//        AutoX.exe -check [--sheet <工作表名>] [表格.xlsx]
//          只检查不执行（转换+载入+配平+打印配置）
//        --sheet 指定任务表所在工作表，位置任意；未知 -xxx/--xxx 参数会打印用法并非 0 退出
// ============================================================
#include <Windows.h>
#include <shellapi.h>
#include <cstdio>
#include <iostream>
#include "core/App.h"

// 使用默认 mainCRTStartup 入口（/ENTRY 覆盖在 VS 内置 CMake 的 Ninja 链路下
// 会因参数引号问题导致 CRT 库解析失败）。宽字符命令行通过 GetCommandLineW 获取，
// 同样支持中文路径参数。
int main() {
    // 审计修复：引擎（控制台版）声明 Per-Monitor DPI 感知，与 UI 版保持一致；
    // 非 DPI 感知进程在高分屏下截图会被系统缩放，导致模板/OCR 尺寸不匹配
    if (!SetProcessDpiAwarenessContext(DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2))
        SetProcessDPIAware(); // 旧系统降级

    // 控制台按 UTF-8 输出，避免中文乱码（日志文件本来就是 UTF-8）
    SetConsoleOutputCP(CP_UTF8);
    SetConsoleCP(CP_UTF8);

    int argc = 0;
    wchar_t** argv = CommandLineToArgvW(GetCommandLineW(), &argc);
    int rc = ax::runApp(argc, argv);
    LocalFree(argv);

    // 出错时（如配平失败、找不到表格）不让窗口一闪而过：等按任意键再退出
    // （输入被重定向时 std::cin.get() 会立即返回，不影响自动化调用）
    // --exec-action 模式（MCP 桥接调用）：stdin 可能是管道/NUL，绝不能等待按键，否则调用方挂死
    const bool execActionMode = std::wstring(GetCommandLineW()).find(L"--exec-action") != std::wstring::npos;
    if (rc != 0 && !execActionMode) {
        char buf[32];
        std::snprintf(buf, sizeof(buf), "%d", rc);
        std::fputs("\n程序异常退出（退出码 ", stdout);
        std::fputs(buf, stdout);
        std::fputs("）。请查看日志排查问题，按任意键关闭窗口...\n", stdout);
        std::cin.get();
    }
    return rc;
}
