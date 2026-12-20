#pragma once
// ============================================================
// RunWin.h - 运行模式（试做模块，可整体移除）
//   保存当前步骤 → 后台线程跑引擎 runApp → 行钩子高亮 → 日志尾随
// ============================================================
#include "ui/UiApp.h"

namespace axui {

void runStart(UiApp& app);   // 保存并后台运行；失败写入 app.status
void runStop();              // 置停止标志（引擎逐行检查）
void runStep();              // 调试：单步（执行下一行后再次暂停）
void runContinue();          // 调试：继续到下一个断点/结束
void runPoll(UiApp& app);    // 每帧：同步行高亮/结束状态
void drawRunWindow(UiApp& app); // 运行中窗口（日志尾 + 停止按钮）
void shutdownThreads();      // 程序退出前：停止并 join 所有后台线程（运行/保存/试运行）

// ---- 异步保存（后台线程写 xlsx，UI 不冻结）----
void saveAsync(UiApp& app, bool thenRun); // 快照当前编辑 → 后台保存；thenRun=保存成功后自动运行
void savePoll(UiApp& app);                // 每帧：收尾保存线程、写状态、thenRun 时启动运行
bool saveBusy();                          // 是否正在保存

// ---- 单行试运行（F5）：后台线程执行选中行一次，结果写 app.status ----
void runSingleRow(UiApp& app);  // 启动（运行中/试运行未结束时拒绝）
void runSinglePoll(UiApp& app); // 每帧：收尾线程并写入结果
bool runSingleActive();         // 是否有单行试运行线程在跑

} // namespace axui
