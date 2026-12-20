#pragma once
// ============================================================
// UiRender.h - 编辑器渲染（顶栏 / 动作库 / 步骤列表 / 参数检查器 / 状态栏）
// ============================================================
#include "ui/UiApp.h"
#include "imgui.h" // ImVec4（uiClearColor）

namespace axui {

void drawAll(UiApp& app);

// 审计修复2：结构变动通知（录制等外部模块插入步骤后调用）。
// 统一做 renumber（含 goto 目标同步、清「删整个文件夹」确认）、断点平移、表单缓存失效，
// 避免外部模块自写重编号绕过 renumber 导致 goto 目标指向错行。
void uiNotifyStructureChanged(UiApp& app, int insertedPos, int insertedCount);

// 主题：当前主题的窗口底色（main.cpp 清屏色跟随主题）
ImVec4 uiClearColor();

// 顶栏 / 状态栏高度（布局、窗口尺寸、Win32 分栏命中统一使用）
float uiTopBarHeight();
float uiStatusBarHeight();

// 重新应用当前主题（设置界面改「彩色主题深色变体」后立即刷新）
void uiReapplyTheme();

// 多工作表：扫描工作簿页签填充「执行方案」下拉（所有表，只排除「块列表」「配置表」「动作列表」）
void uiRefreshSheetList(UiApp& app);

// 多工作表：切换当前方案（存旧表断点 → excelLoad → 清表级状态 → 恢复新表断点）。
// 成功返回 true；失败返回 false 并写 err（保留当前方案不动）。
bool uiTrySwitchSheet(UiApp& app, const std::string& target, std::string& err);

// 自定义主题色 RGB（0-255；设置 → 本机偏好 → 外观编辑，顶栏选「自定义」主题生效）
void uiCustomThemeRGB(int& r, int& g, int& b);
void uiSetCustomThemeRGB(int r, int g, int b); // 钳制 0-255、持久化、当前为自定义主题时即时刷新

// 主题感知的语义文字色：深色主题给亮色，浅色主题给深色版本（原多处硬编码亮色，浅底上看不清）。
// 主界面、运行窗口、设置窗口、图片库统一使用，保证切换主题后文字可读。
bool uiThemeIsLight(); // 当前主题是否浅底（亮底深字）
ImVec4 uiColSuccess(); // 绿：配平正常 / 参数合法 / 正在执行 / 试算结果
ImVec4 uiColWarn();    // 黄橙：警告 / 暂停 / 状态提示
ImVec4 uiColError();   // 红：错误 / 配平异常 / 必填缺失 / 录制
ImVec4 uiColInfo();    // 蓝：标题 / 信息提示
ImVec4 uiColGold();    // 金：调用宏块 / 块名
ImVec4 uiColIf();      // 蓝：if 块
ImVec4 uiColLoop();    // 紫：loop 块 / break
ImVec4 uiColCtrl();    // 青蓝：else / end / loopend 控制行

// 运行前：未确认的「删除整个文件夹」步骤（设置「删除文件前二次确认」开启时）。
// 返回 true 表示存在未确认步骤，detail 给出首例（步骤ID + 路径）。
// 整表/宏块运行与 F5 单行试运行共用同一套确认规则；确认与路径绑定，改路径后自动失效。
bool uiHasUnackedFolderDelete(const UiApp& app, std::string& detail);
bool uiStepFolderDeleteUnacked(const UiStep& s, std::string& detail);

} // namespace axui
