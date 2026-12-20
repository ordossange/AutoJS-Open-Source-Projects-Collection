#include "core/Config.h"
#include "core/Logger.h"
#include <Windows.h>

namespace ax {

Config g_cfg;

void Config::initSystemInfo() {
    // 审计修复：分辨率改用虚拟桌面范围（含副屏与负坐标区域），不再只取主屏
    base_resolution.x = GetSystemMetrics(SM_XVIRTUALSCREEN);
    base_resolution.y = GetSystemMetrics(SM_YVIRTUALSCREEN);
    base_resolution.w = GetSystemMetrics(SM_CXVIRTUALSCREEN);
    base_resolution.h = GetSystemMetrics(SM_CYVIRTUALSCREEN);
    // 审计修复2：记录虚拟桌面原点（副屏在主屏左侧/上方时可为负），
    // ParamParser 归一化坐标要加回原点；单屏原点为 0，行为不变
    base_origin_x = base_resolution.x;
    base_origin_y = base_resolution.y;
    // 无交互桌面等极端情况下虚拟桌面指标可能为 0：回退主屏，避免分辨率无效
    if (base_resolution.w <= 0 || base_resolution.h <= 0) {
        base_resolution = ScreenRect{ 0, 0, GetSystemMetrics(SM_CXSCREEN),
                                      GetSystemMetrics(SM_CYSCREEN) };
        base_origin_x = 0;
        base_origin_y = 0;
    }

    // 默认输出位置：exe 目录下（配置表「变量类型」列约定，可被配置表覆盖）
    // 日志目录:  exe目录\Log\AutoN_Log.TXT
    // 临时 CSV:  exe目录\Temp\ExcelTemp_<PID>.CSV（带进程 ID，双开不互相覆盖）
    if (log_path.empty())
        log_path = exeDir() + "\\Log";
    if (Excel_CSVpath.empty())
        Excel_CSVpath = exeDir() + "\\Temp\\ExcelTemp_" + std::to_string(GetCurrentProcessId()) + ".CSV";
}

} // namespace ax
