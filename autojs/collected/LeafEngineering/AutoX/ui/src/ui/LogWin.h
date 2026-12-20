#pragma once
// ============================================================
// LogWin.h - 日志面板（工具窗口，可整体移除）
//   内嵌查看引擎日志（尾 2000 行）：0.5s 自动刷新 / 跟随最新 / 打开日志目录
// ============================================================
#include "ui/UiApp.h"

namespace axui {

void drawLogWin(UiApp& app); // app.showLog 为真时每帧调用

} // namespace axui
