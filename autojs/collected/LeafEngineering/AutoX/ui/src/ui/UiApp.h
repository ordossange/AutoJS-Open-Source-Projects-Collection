#pragma once
// ============================================================
// UiApp.h - 编辑器状态（步骤列表 / 选中行 / 表单缓存）
//   与引擎 Excel 八列一一对应，支持导入导出
// ============================================================
#include <string>
#include <vector>
#include <map>
#include <set>

namespace axui {

// 一步骤（对应 Excel 一行八列）
struct UiStep {
    std::string id;     // 步骤ID（S001...，物理顺序；夹层标记行=「块名_Start/块名_End」）
    std::string ctrl;   // 流程控制：空 / if / else / end / loop / loopend
    std::string action; // 动作类型（普通行）
    std::string pre;    // 执行前延迟（秒，空=0）
    std::string post;   // 执行后延迟（秒，空=0）
    std::string loop;   // 循环次数（空=1）
    std::string remark; // 用法备注
    std::string param;  // 参数串（与 Excel E 列同格式）
    bool disabled = false; // 禁用行：仅供 ImGui 会话内跳过执行；保存时写回 origAction（不覆盖 Excel 原数据）
    std::string origAction; // 禁用瞬间备份的原动作：空 = 从表格加载时本来就是「无执行」
    // 「删除整个文件夹」危险操作的确认：记录确认时的目标路径（会话内有效，不保存）。
    // 路径变化后自动失效；随步骤移动/撤销一起走，不再按行 ID 记录。
    std::string ackFolderDelPath;
};

// 编辑器全局状态
struct UiApp {
    std::vector<UiStep> steps;     // 主流程步骤（不含块；块在「块列表」表，用「调用宏块」引用）
    int sel = -1;                 // 当前选中行（-1 = 无；Shift 范围选择的锚点）
    std::set<int> selSet;         // 多选集合（Ctrl 追加 / Shift 范围；单击重置）
    int loadedSel = -2;           // 表单当前加载的行（用于切换时重载）
    std::map<std::string, std::string> form; // 选中行动作的表单值缓存
    std::string search;           // 左栏动作库搜索词
    std::string status = "就绪";
    int execRow = -1;             // 当前执行行（运行模式：引擎回调写入，行高亮发光；编辑器预留）
    bool recording = false;       // 录制中（试做模块）
    float leftW = 220.0f;         // 动作库宽度（分栏拖拽，Win32 层处理；默认缩小）
    float rightW = 470.0f;        // 右栏宽度
    std::string scriptPath;       // 当前打开的 xlsx（双向同步）
    long long loadedMtime = 0;    // 加载/保存时的文件修改时间（外部修改提示用；0=未知）
    // ---- 多工作表方案（任务表下拉）----
    std::string currentSheet;     // 当前编辑的任务表（Excel 页签原名；空 = 旧默认规则）
    bool dirty = false;           // 当前方案有未保存的步骤改动（切换/询问只认它，不是「有步骤」）
    unsigned long long editVersion = 0; // 编辑版本号（每次持久化改动 +1；保存按版本判断期间是否有新改动）
    bool columnOrderOk = true;    // 加载时读到的目标表列顺序是否标准（保存前若文件没被外部改过就复用，省一次整表转换）
    std::vector<std::string> sheetList; // 可选任务表（页签原名，已过滤 配置表/块列表）
    std::string pendingSheet;     // 等待用户确认切换的目标表名
    bool showSheetSwitch = false; // 切换确认弹窗开关（有未保存改动时）
    std::map<std::string, std::set<int>> sheetBreakpoints; // 断点按「路径|表名」分别保存
    bool showSheetManager = false; // 「执行方案管理」窗口（更多设置：添加/重命名方案表）
    std::string switchAfterSave;   // 后台保存完成后要切换到的方案（「保存并切换」异步版）
    bool showSettings = false;    // 设置窗口开关
    // ---- 宏块（存储于「块列表」表，夹层格式：块名_Start … 块名_End；UI 中只显示块内容）----
    std::map<std::string, std::vector<UiStep>> blocks; // 块名 → 步骤（供调用宏块下拉/块列表窗口/独立编辑）
    bool editingBlock = false;    // 块独立编辑界面：主列表临时切换为编辑某块
    std::string curBlock;         // 当前编辑的块名
    int blockSel = -1;            // 块内选中行
    std::set<int> blockSelSet;
    int blockLoadedSel = -2;
    bool hasBlockSheet = false;   // 加载时表格里是否有「块列表」表（保存时决定写/清空/新建）
    bool blocksDirty = false;     // 本次会话改过块（只有改过才重写已有块表，避免无条件覆盖公共块）
    unsigned long long blocksVersion = 0; // 块编辑版本（保存期间是否又改过块，决定 blocksDirty 何时清）
    // ---- 运行模式 ----
    bool running = false;         // 正在后台运行脚本
    bool showBlocks = false;      // 块列表窗口开关
    bool saving = false;          // 正在后台保存表格（保存按钮禁用/显示保存中）
    int  saveState = 0;           // 保存状态：0=未保存过 1=成功 -1=失败（顶栏按钮 √/✗ 前缀）
    // ---- 调试 / 工具 ----
    bool debugging = false;       // 调试模式：运行在行首暂停，可用单步/断点
    std::set<int> breakpoints;    // 断点（主流程行索引）
    bool showCalc = false;        // 表达式试算器窗口
    bool showImages = false;      // 图片库窗口（试做模块）
    bool showLog = false;         // 日志面板窗口
};

} // namespace axui
