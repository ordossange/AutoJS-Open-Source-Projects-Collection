#pragma once
// ============================================================
// SettingsWin.h - 设置窗口（配置设置界面设计文档 v2.0 精简实现）
//   读写「配置表」B 列；Ctrl+Z 撤销（20 次）；外部修改检测
// ============================================================
#include <string>
#include "ui/UiApp.h"

namespace axui {

void drawSettings(UiApp& app); // app.showSettings 为真时每帧调用

// 主界面自己保存过 xlsx（保存表格/运行前保存）后调用：
// 刷新设置窗口的"外部修改"基准时间，避免把自己的保存误判成外部修改
void settingsOnFileSaved(const std::string& xlsxPath);

} // namespace axui
