#pragma once
// ============================================================
// UiPrefs - UI 专属偏好（本地文件 Temp\ui_prefs.txt）
//   与配置表（脚本运行配置）/思维导图语义完全分离：
//   撤回次数 / UI 字号 / 保存前自动备份（开关 + 保留份数）
//   / 自定义点或范围时隐藏引擎（拾取期间让出屏幕）
// ============================================================
#include <string>

namespace axui {

struct UiPrefs {
    int  undoLimit   = 20;   // 撤回次数（主列表与设置窗口共用；10~100，立即生效）
    int  fontSize    = 18;   // UI 字号 px（14/16/18/20/22；重启程序后生效）
    bool autoBackup  = true; // 保存前自动备份到 exe目录\Save
    int  backupCount = 1;    // 备份保留份数（1~10；.bak 最新，.bakN 更早）
    bool colorDark   = true; // 彩色主题深色变体：True=深底亮字；False=亮底深字
    float lightTint  = 0.45f; // 浅色变体（未勾选深色变体时）背景颜色倾向强度：0~0.75，默认 0.45
    bool hideOnPick  = true; // 自定义点/范围时隐藏引擎：⊕ 点选/⊕ 框选期间把主窗设为全透明
                             // （不改变前台窗口/鼠标捕获），取完/取消后恢复
    // 删除文件前二次确认：界面为正向开关（设置里「删除文件前二次确认」勾选 = 需要确认 = !deleteSkipConfirm）。
    // 字段保持旧语义（true = 跳过确认）与旧键名，避免已保存的 ui_prefs.txt 失效。
    bool deleteSkipConfirm = false;
    // 启动时默认打开的执行方案（工作簿页签原名；空 = 自动取第一张表）
    std::string defaultSheet;
    // 完善：分栏宽度像素（拖拽结束保存；重启恢复上次拖拽值）
    int  leftW       = 220;  // 动作库宽度（范围 200~620；默认缩小，初始打开占比更小）
    bool leftWMigrated = false; // 旧默认 300→220 迁移标记（避免用户主动拖到 300 后被反复改掉）
    int  rightW      = 470;  // 右栏宽度（范围 300~700）
};

const UiPrefs& uiPrefs();   // 当前偏好（只读）
UiPrefs& uiPrefsMutable();  // 设置界面编辑用
// path 留空 = 正式偏好文件 Temp\ui_prefs.txt；仅 --test-prefs 自检传独立临时文件，
// 避免自检触碰/覆盖用户真实偏好。
void loadUiPrefs(const std::string& path = ""); // 启动时读（不存在/旧文件缺键 = 用默认）
void saveUiPrefs(const std::string& path = ""); // 写回

} // namespace axui
