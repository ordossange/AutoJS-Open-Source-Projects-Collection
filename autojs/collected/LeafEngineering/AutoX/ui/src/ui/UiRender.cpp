#include "ui/UiRender.h"
#include "ui/Schema.h"
#include "ui/UiPrefs.h"    // 撤回上限（界面偏好）
#include "ui/Recorder.h"
#include "ui/Overlay.h"
#include "ui/ExcelSync.h"
#include "ui/SettingsWin.h"
#include "ui/RunWin.h"
#include "ui/ImageLib.h"
#include "ui/LogWin.h"
#include "core/Logger.h"
#include "core/Config.h"      // g_cfg（图片目录黄标 / 试算器反馈还原）
#include "script/Executor.h"  // evalExprPublic（表达式试算器）
#include "script/ParamParser.h"
#include "script/XlsxWriter.h" // 方案管理：复制/重命名工作表
#include "imgui.h"
#include "imgui_stdlib.h"
#include "imgui_internal.h" // GetActiveID：像素格子的编辑态判断（隐去原生文本、自绘居中文本）
#include <Windows.h>
#include <commdlg.h>
#include <shellapi.h>
#include <algorithm>
#include <cctype>   // std::toupper：快捷键面板字母按钮
#include <cerrno>
#include <cstdlib>
#include <cmath>
#include <cstdio>
#include <deque>
#include <functional>
#include <fstream>

namespace axui {

// ================= 工具 =================

// 反馈提取点击后显示的说明文本
static std::string s_fbInfo;
// 动作库点击反馈提取项的注意文案（点击只查看说明、不插入步骤；反馈是全局唯一变量）
static const char* kFbNote =
    "\n\n注意：本动作不是执行动作（引擎只写日志）；参数/表达式里直接写关键字即可，不需要插入本步骤；"
    "反馈是全局唯一变量，每次识别/查询都会覆盖上一次的值。";
// 文件删除"删整个文件夹"确认：记录在步骤自身（路径绑定；随行移动/撤销；主流程与块内同 ID 不再串号）
static bool ackDeleteValid(const UiStep& st, const std::string& path) {
    return !st.ackFolderDelPath.empty() && st.ackFolderDelPath == path;
}
// 复制粘贴剪贴板（步骤行，Ctrl+C/V）
static std::vector<UiStep> s_clipboard;

// 审计修复2：结构变动（插入/删除/移动/撤销）时取消未完成的屏幕拾取，避免结果写到串行的行（L2）。
// 定义在右栏「屏幕拾取」区（g_pickKey 声明处），renumber/popUndoSteps 先经此声明调用。
static void cancelPendingPick(UiApp& app, const char* why);

// 当前编辑的步骤容器（主流程列表 或 块独立编辑界面）
static std::vector<UiStep>& curSteps(UiApp& app) {
    // 审计修复：改用 find 取块，块不存在时回退主流程（原 operator[] 会隐式插入空块）
    if (app.editingBlock) {
        auto it = app.blocks.find(app.curBlock);
        if (it != app.blocks.end()) return it->second;
    }
    return app.steps;
}
static int& curSel(UiApp& app) { return app.editingBlock ? app.blockSel : app.sel; }
static std::set<int>& curSelSet(UiApp& app) { return app.editingBlock ? app.blockSelSet : app.selSet; }
static int& curLoadedSel(UiApp& app) { return app.editingBlock ? app.blockLoadedSel : app.loadedSel; }

// ---- 步骤列表撤销（20 步，覆盖插入/删除/移动/拖拽/粘贴/排序等结构操作）----
struct Snap {
    bool wasBlock = false;
    std::string blockName;
    std::vector<UiStep> steps;
    int sel = -1;
    std::set<int> selSet;
    std::set<int> breakpoints; // 断点快照：撤销删除/移动后断点回到原动作，而不是留在错行
    // 审计修复：块级操作（新建/删除块）快照包含块表，Ctrl+Z 可整体回退块变更（原快照不含 blocks）
    bool hasBlocks = false;
    std::map<std::string, std::vector<UiStep>> blocks;
};
static std::deque<Snap> s_undoSteps;

// 标记「有未保存改动」：dirty 给询问用；editVersion 给「保存期间是否又改过」判断用
static void markDirty(UiApp& app) {
    app.dirty = true;
    ++app.editVersion;
    if (app.editingBlock) { // 块编辑界面里的改动保存时要写回「块列表」
        app.blocksDirty = true;
        ++app.blocksVersion;
    }
}

static void pushUndoSteps(UiApp& app, bool withBlocks = false, bool setDirty = true) {
    Snap s;
    s.wasBlock = app.editingBlock;
    s.blockName = app.curBlock;
    s.steps = curSteps(app);
    s.sel = curSel(app);
    s.selSet = curSelSet(app);
    s.breakpoints = app.breakpoints;
    if (withBlocks) {
        s.hasBlocks = true;
        s.blocks = app.blocks;
        app.blocksDirty = true; // 块级操作（新建/删除/改名）要写回块表
        ++app.blocksVersion;
    }
    s_undoSteps.push_front(std::move(s));
    while (s_undoSteps.size() > (size_t)uiPrefs().undoLimit) s_undoSteps.pop_back(); // 撤回上限（界面偏好）
    if (setDirty) markDirty(app); // 禁用行不持久化，调用处传 setDirty=false
}

static void popUndoSteps(UiApp& app) {
    if (s_undoSteps.empty()) return;
    // 审计修复2：撤销也是结构变动，先取消未完成的屏幕拾取（否则结果可能写到恢复后的另一行）
    cancelPendingPick(app, "拾取已取消（已撤销步骤改动）");
    Snap s = std::move(s_undoSteps.front());
    s_undoSteps.pop_front();
    // 审计修复：先恢复块表快照（后面按块名恢复内容/进入块编辑依赖它；其余快照不携带块表，保持原行为）
    if (s.hasBlocks) app.blocks = std::move(s.blocks);
    app.editingBlock = s.wasBlock;
    app.curBlock = s.blockName;
    if (s.wasBlock && app.blocks.count(s.blockName)) app.blocks[s.blockName] = std::move(s.steps);
    else if (!s.wasBlock) app.steps = std::move(s.steps);
    // 断点只属于主流程行：块编辑界面的快照不覆盖主流程断点
    if (!s.wasBlock) app.breakpoints = std::move(s.breakpoints);
    curSel(app) = s.sel;
    curSelSet(app) = std::move(s.selSet);
    curLoadedSel(app) = -2;
    // 撤销是真实的持久化改动（可能与磁盘不同）：必须置脏，否则"保存后撤销再切表"会静默丢改动
    markDirty(app);
    if (s.hasBlocks) app.blocksDirty = true;
}

// 长提示 tooltip：自动换行，避免超出屏幕
static void longTooltip(const std::string& s) {
    if (ImGui::BeginTooltip()) {
        ImGui::PushTextWrapPos(ImGui::GetFontSize() * 24.0f);
        ImGui::TextUnformatted(s.c_str());
        ImGui::PopTextWrapPos();
        ImGui::EndTooltip();
    }
}

// goto 参数的目标段：与引擎 ParamParser::split 同一引号语义（含分隔符的引号字段不会被拆错）。
// 注意：本函数返回去引号后的内容；若 param 本身以引号开头，调用方不要做前缀替换（会破坏引号）。
static std::string gotoTargetOf(const std::string& param) {
    auto segs = ax::ParamParser::split(param);
    return segs.empty() ? std::string() : segs[0];
}

// 重新编号：主流程行 S001 起连续；块编辑界面内块内 S001 起；
// 同时把 goto 参数的目标 ID 按旧→新映射同步
static void renumber(UiApp& app) {
    std::map<std::string, std::string> mapOld; // 旧ID -> 新ID
    std::vector<UiStep>& st = curSteps(app);
    std::vector<std::string> newIds(st.size());
    int n = 1;
    for (size_t i = 0; i < st.size(); ++i) {
        char buf[16];
        std::snprintf(buf, sizeof(buf), "S%03d", n++);
        newIds[i] = buf;
        // 重复旧 ID（粘贴副本/手工重复行）只保留先出现者的映射，避免副本抢走原行的 goto 目标
        if (!mapOld.count(st[i].id)) mapOld[st[i].id] = buf;
    }
    for (size_t i = 0; i < st.size(); ++i) st[i].id = newIds[i];
    // 同步 goto 参数（跳转/goto 动作，参数第一段 = 目标步骤ID）
    for (auto& s : st) {
        if (!s.ctrl.empty() || (s.action != "跳转" && s.action != "goto")) continue;
        if (s.param.empty() || s.param[0] == '"') continue; // 引号包裹的目标段不在此处重写（避免破坏引号语义）
        const std::string target = gotoTargetOf(s.param);
        if (target.empty()) continue;
        auto it = mapOld.find(target);
        if (it != mapOld.end()) s.param = it->second + s.param.substr(target.size());
    }
    // 注：删除确认状态存在步骤自身（随行移动/撤销），不再按 ID 清理
    // 审计修复2：行 ID/顺序变化后直接取消未完成的屏幕拾取（内容快照在"删目标行+下一行整行相同"时仍会串行，L2）
    cancelPendingPick(app, "拾取已取消（步骤结构已变化）");
}

// 断点平移：结构变动后把断点从旧行号映射到新行号（f 返回 -1 = 丢弃）
static void remapBreakpoints(UiApp& app, const std::function<int(int)>& f) {
    if (app.editingBlock) return; // 断点只对主流程行有效，块内操作不平移主流程断点
    std::set<int> nb;
    for (int b : app.breakpoints) {
        int v = f(b);
        if (v >= 0) nb.insert(v);
    }
    app.breakpoints = std::move(nb);
}

// 审计修复2：结构变动通知（UiRender.h 导出）——外部模块（录制）插入步骤后统一维护结构状态：
// renumber（含 goto 目标同步/清删文件夹确认/取消拾取）+ 断点平移 + 表单缓存失效。
// 原 Recorder 自写一份 ID 重排，绕过 renumber：已有 goto 会指向插入后的新行（执行跳错行）。
void uiNotifyStructureChanged(UiApp& app, int insertedPos, int insertedCount) {
    renumber(app);
    if (insertedCount > 0 && insertedPos >= 0) {
        remapBreakpoints(app, [insertedPos, insertedCount](int r) {
            return r >= insertedPos ? r + insertedCount : r;
        });
    }
    curLoadedSel(app) = -2; // 行内容归属变化：右栏表单强制重载
    markDirty(app);         // 结构变动 = 有改动
}

// 是否「调用宏块」动作（兼容旧名「调用块」；块不能嵌套，块编辑界面禁止插入）
static bool isCallBlockAction(const ActionDef& a) {
    return !a.isCtrl && (a.name == "调用宏块" || a.name == "调用块");
}

static void insertStep(UiApp& app, const ActionDef& a) {
    if (a.feedbackOnly) return; // 反馈提取类仅供表达式引用，不是动作
    // 审计修复：块编辑界面禁止插入「调用宏块」（块嵌套无校验 → 误操作生成嵌套块调用）
    if (app.editingBlock && isCallBlockAction(a)) {
        app.status = "块不能嵌套：块编辑界面内不能插入「调用宏块」";
        return;
    }
    pushUndoSteps(app);
    UiStep s;
    if (a.isCtrl) s.ctrl = a.name;
    else          s.action = a.name;
    int pos = (curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size()) ? curSel(app) + 1 : (int)curSteps(app).size();
    curSteps(app).insert(curSteps(app).begin() + pos, s);
    curSel(app) = pos;
    curSelSet(app).clear();
    curSelSet(app).insert(pos);
    curLoadedSel(app) = -2; // 新行表单从空开始（防止旧表单串行）
    renumber(app);
    remapBreakpoints(app, [pos](int r) { return r >= pos ? r + 1 : r; });
}

// 拖拽动作入库：把动作插入到 at 行之前
static void insertActionAt(UiApp& app, const std::string& name, int at) {
    const ActionDef* a = findAction(name);
    if (!a || a->feedbackOnly) return;
    // 审计修复：块编辑界面禁止拖入「调用宏块」（块不能嵌套）
    if (app.editingBlock && isCallBlockAction(*a)) {
        app.status = "块不能嵌套：块编辑界面内不能插入「调用宏块」";
        return;
    }
    pushUndoSteps(app);
    UiStep s;
    if (a->isCtrl) s.ctrl = a->name;
    else           s.action = a->name;
    at = std::max(0, std::min(at, (int)curSteps(app).size()));
    curSteps(app).insert(curSteps(app).begin() + at, s);
    curSel(app) = at;
    curSelSet(app).clear();
    curSelSet(app).insert(at);
    curLoadedSel(app) = -2; // 新行表单从空开始
    renumber(app);
    remapBreakpoints(app, [at](int r) { return r >= at ? r + 1 : r; });
}

// 图片库拖入 → 插入图片识别行（image 参数已填好）
static void insertImageRow(UiApp& app, const std::string& imgName, int at) {
    const ActionDef* a = findAction("图片识别");
    if (!a) return;
    pushUndoSteps(app);
    UiStep s;
    s.action = "图片识别";
    std::map<std::string, std::string> f;
    f["image"] = imgName;
    s.param = compileParam(*a, f);
    at = std::max(0, std::min(at, (int)curSteps(app).size()));
    curSteps(app).insert(curSteps(app).begin() + at, s);
    curSel(app) = at;
    curSelSet(app).clear();
    curSelSet(app).insert(at);
    curLoadedSel(app) = -2; // 新行表单从空开始
    renumber(app);
    remapBreakpoints(app, [at](int r) { return r >= at ? r + 1 : r; });
}

// 删除选中集合（至少含 sel）；返回新的 sel
static void deleteSelection(UiApp& app) {
    if (curSelSet(app).empty()) return;
    std::vector<int> idx;
    for (int i : curSelSet(app))
        if (i >= 0 && i < (int)curSteps(app).size())
            idx.push_back(i);
    if (idx.empty()) { app.status = "没有可删除的行"; return; }
    pushUndoSteps(app);
    // 删除被 goto 引用的目标行：断开引用。原实现重编号后该 ID 会被后续行接管，
    // 跳转就会"悄悄"指到另一个动作（无任何提示）。
    {
        std::set<std::string> removedIds;
        for (int i : idx)
            if (i >= 0 && i < (int)curSteps(app).size()) removedIds.insert(curSteps(app)[i].id);
        int broken = 0;
        for (size_t si = 0; si < curSteps(app).size(); ++si) {
            UiStep& s = curSteps(app)[si];
            if (!s.ctrl.empty() || (s.action != "跳转" && s.action != "goto")) continue;
            if (std::find(idx.begin(), idx.end(), (int)si) != idx.end()) continue; // 被删行自身不计数
            if (s.param.empty() || s.param[0] == '"') continue; // 引号目标段不在此处解析
            const std::string target = gotoTargetOf(s.param);
            if (!target.empty() && removedIds.count(target)) { s.param.clear(); ++broken; }
        }
        if (broken > 0)
            app.status = "已删除跳转目标，相关跳转已清空（" + std::to_string(broken) + " 处，可 Ctrl+Z 撤销）";
    }
    for (auto it = idx.rbegin(); it != idx.rend(); ++it)
        curSteps(app).erase(curSteps(app).begin() + *it);
    int anchor = idx.front();
    if (anchor >= (int)curSteps(app).size()) anchor = (int)curSteps(app).size() - 1;
    curSel(app) = anchor;
    curSelSet(app).clear();
    if (anchor >= 0) curSelSet(app).insert(anchor);
    curLoadedSel(app) = -2; // 行内容归属变化：强制表单重载（防止旧表单把上一行的参数写进本行）
    renumber(app);
    remapBreakpoints(app, [&idx](int r) {
        if (std::binary_search(idx.begin(), idx.end(), r)) return -1; // 被删行
        int k = 0;
        for (int i : idx) if (i < r) ++k;
        return r - k;
    });
}

// 拖拽：把 payload 快照的行集合（升序）移动到 to 行之前
static void moveSelectionByIdx(UiApp& app, std::vector<int> idx, int to) {
    std::sort(idx.begin(), idx.end());
    idx.erase(std::unique(idx.begin(), idx.end()), idx.end());
    idx.erase(std::remove_if(idx.begin(), idx.end(), [&](int i) {
        return i < 0 || i >= (int)curSteps(app).size();
    }), idx.end());
    if (idx.empty()) return;
    to = std::max(0, std::min(to, (int)curSteps(app).size()));
    pushUndoSteps(app);
    std::vector<UiStep> moved;
    moved.reserve(idx.size());
    for (int i : idx) moved.push_back(curSteps(app)[i]);
    for (auto it = idx.rbegin(); it != idx.rend(); ++it)
        curSteps(app).erase(curSteps(app).begin() + *it);
    // 计算插入位置（to 中位于已删除行之前的数量要扣掉）
    int pos = to;
    for (int i : idx) if (i < to) --pos;
    pos = std::max(0, std::min(pos, (int)curSteps(app).size()));
    curSteps(app).insert(curSteps(app).begin() + pos, moved.begin(), moved.end());
    curSel(app) = pos;
    curSelSet(app).clear();
    for (int k = 0; k < (int)moved.size(); ++k) curSelSet(app).insert(pos + k);
    curLoadedSel(app) = -2; // 表单缓存失效，切换选中行时重新加载
    renumber(app);
    remapBreakpoints(app, [&idx, pos, n = (int)idx.size()](int r) {
        auto it = std::find(idx.begin(), idx.end(), r);
        if (it != idx.end()) return pos + (int)(it - idx.begin()); // 被移动的行 → 新位置
        int k = 0;
        for (int i : idx) if (i < r) ++k;
        int r2 = r - k;
        return r2 >= pos ? r2 + n : r2;
    });
}

// 配平检查（轻量版；块已独立存储在 app.blocks，主流程只按单栈配平）
static std::string balanceError(UiApp& app) {
    struct Open { std::string kind; int idx; };
    std::vector<Open> st;
    auto checkRow = [&](int i, std::vector<Open>& stack) -> std::string {
        const std::string& c = curSteps(app)[i].ctrl;
        if (c.empty()) return "";
        if (c == "if" || c == "loop") { stack.push_back({ c, i }); return ""; }
        if (c == "else") {
            if (stack.empty() || stack.back().kind != "if")
                return curSteps(app)[i].id + " 行：else 没有配对的 if";
            return "";
        }
        const char* need = (c == "end") ? "if" : "loop";
        const char* word = (c == "end") ? "end" : "loopend";
        if (stack.empty() || stack.back().kind != need)
            return curSteps(app)[i].id + " 行：" + word + " 没有配对的 " + need;
        stack.pop_back();
        return "";
    };
    // 审计修复：删除 blockMark 夹层标记死代码分支（该字段全项目无赋值），主流程单栈配平
    for (int i = 0; i < (int)curSteps(app).size(); ++i) {
        std::string e = checkRow(i, st);
        if (!e.empty()) return e;
    }
    if (!st.empty()) return curSteps(app)[st.back().idx].id + " 行：" + st.back().kind + " 没有对应的结束标记";
    return "";
}

// 表单加载：选中行变化时反编译参数串
static void ensureFormLoaded(UiApp& app) {
    if (curSel(app) == curLoadedSel(app)) return;
    curLoadedSel(app) = curSel(app);
    app.form.clear();
    if (curSel(app) < 0 || curSel(app) >= (int)curSteps(app).size()) return;
    const UiStep& st = curSteps(app)[curSel(app)];
    if (!st.ctrl.empty()) return;
    const ActionDef* a = findAction(st.action);
    if (a && !a->noParam) app.form = decompileParam(*a, st.param);
}

// ================= 主题 =================
// 13 个主题：深色/浅色（DeepSeek 桌面端）、默认（ImGui 自带）、UE（UE5 编辑器）四个固定变体，
// + 红黄蓝绿青橙紫粉（受「深色变体」偏好影响）+ 七彩（8 个彩色主题每 5 秒轮播切换）+ 自定义；
// 选择持久化到 Temp\theme.txt（v3 格式；旧 v2 / 旧格式索引自动映射）
enum class Theme : int {
    Dark = 0, Light, Default, UE,
    Red, Yellow, Blue, Green, Cyan, Orange, Purple, Pink,
    Rainbow, Custom
};
static Theme s_theme = Theme::Dark;

// 当前主题是否浅底（亮底深字）：浅色固定主题=浅；默认/UE/深色=深；彩色/七彩/自定义按「深色变体」偏好。
// 语义色（控制行文字/配平/状态提示等）据此切换深色版本，避免亮色文字在浅底上看不清。
bool uiThemeIsLight() {
    switch (s_theme) {
    case Theme::Light: return true;
    case Theme::Dark: case Theme::Default: case Theme::UE: return false;
    default: return !uiPrefs().colorDark;
    }
}
static ImVec4 themedText(const ImVec4& darkVer, const ImVec4& lightVer) {
    return uiThemeIsLight() ? lightVer : darkVer;
}
ImVec4 uiColSuccess() { return themedText(ImVec4(0.45f, 1.00f, 0.55f, 1), ImVec4(0.04f, 0.42f, 0.13f, 1)); }
ImVec4 uiColWarn()    { return themedText(ImVec4(1.00f, 0.80f, 0.30f, 1), ImVec4(0.58f, 0.35f, 0.00f, 1)); }
ImVec4 uiColError()   { return themedText(ImVec4(1.00f, 0.35f, 0.35f, 1), ImVec4(0.70f, 0.09f, 0.09f, 1)); }
ImVec4 uiColInfo()    { return themedText(ImVec4(0.50f, 0.80f, 1.00f, 1), ImVec4(0.06f, 0.30f, 0.60f, 1)); }
ImVec4 uiColGold()    { return themedText(ImVec4(1.00f, 0.80f, 0.35f, 1), ImVec4(0.52f, 0.32f, 0.02f, 1)); }
ImVec4 uiColIf()      { return themedText(ImVec4(0.45f, 0.65f, 1.00f, 1), ImVec4(0.08f, 0.26f, 0.70f, 1)); }
ImVec4 uiColLoop()    { return themedText(ImVec4(0.70f, 0.55f, 1.00f, 1), ImVec4(0.38f, 0.14f, 0.70f, 1)); }
ImVec4 uiColCtrl()    { return themedText(ImVec4(0.65f, 0.75f, 1.00f, 1), ImVec4(0.08f, 0.30f, 0.58f, 1)); }

static const ImGuiCol kThemeCols[25] = {
    ImGuiCol_WindowBg, ImGuiCol_ChildBg, ImGuiCol_PopupBg,
    ImGuiCol_Text, ImGuiCol_TextDisabled,
    ImGuiCol_Border, ImGuiCol_Separator,
    ImGuiCol_FrameBg, ImGuiCol_FrameBgHovered, ImGuiCol_FrameBgActive,
    ImGuiCol_Button, ImGuiCol_ButtonHovered, ImGuiCol_ButtonActive,
    ImGuiCol_Header, ImGuiCol_HeaderHovered, ImGuiCol_HeaderActive,
    ImGuiCol_TableHeaderBg, ImGuiCol_TableRowBg, ImGuiCol_TableRowBgAlt,
    ImGuiCol_CheckMark, ImGuiCol_SliderGrab, ImGuiCol_SliderGrabActive,
    ImGuiCol_TitleBg, ImGuiCol_TitleBgActive, ImGuiCol_TitleBgCollapsed,
};
// 手工调色：深色/浅色（DeepSeek 桌面端配色：#0f1115 深底 / #4d6bfe 品牌蓝）、UE（参考 UE5 编辑器深色界面）
static const ImVec4 kThemePal[2][25] = {
    { // 深色（DeepSeek 桌面端：底 #0f1115 / 面板 #151517·#202124·#2c2c2e / 文字 #e6e7eb / 蓝 #4d6bfe）
        {0.059f,0.067f,0.082f,1},{0.082f,0.082f,0.090f,1},{0.125f,0.129f,0.141f,1},
        {0.902f,0.906f,0.922f,1},{0.506f,0.522f,0.549f,1},
        {0.263f,0.271f,0.290f,1},{0.173f,0.173f,0.180f,1},
        {0.125f,0.129f,0.141f,1},{0.173f,0.173f,0.180f,1},{0.208f,0.212f,0.220f,1},
        {0.173f,0.173f,0.180f,1},{0.208f,0.212f,0.220f,1},{0.263f,0.271f,0.290f,1},
        {0.125f,0.129f,0.141f,1},{0.173f,0.173f,0.180f,1},{0.208f,0.212f,0.220f,1},
        {0.082f,0.082f,0.090f,1},{0.0f,0.0f,0.0f,0.0f},{1,1,1,0.03f},
        {0.302f,0.420f,0.996f,1},{0.302f,0.420f,0.996f,1},{0.600f,0.784f,1.000f,1},
        {0.125f,0.129f,0.141f,1},{0.208f,0.212f,0.220f,1},{0.125f,0.129f,0.141f,1},
    },
    { // UE（UE5 编辑器：近黑灰底 #1e1e1f / 面板 #252526·#2d2d2f / 文字 #d9d9db / 强调 #4da6ff）
        {0.118f,0.118f,0.122f,1},{0.145f,0.145f,0.150f,1},{0.176f,0.176f,0.184f,1},
        {0.851f,0.851f,0.859f,1},{0.522f,0.522f,0.541f,1},
        {0.251f,0.251f,0.271f,1},{0.200f,0.200f,0.216f,1},
        {0.169f,0.169f,0.184f,1},{0.220f,0.220f,0.235f,1},{0.271f,0.271f,0.290f,1},
        {0.200f,0.200f,0.216f,1},{0.259f,0.259f,0.275f,1},{0.322f,0.322f,0.341f,1},
        {0.220f,0.220f,0.235f,1},{0.259f,0.259f,0.275f,1},{0.306f,0.306f,0.325f,1},
        {0.161f,0.161f,0.173f,1},{0.0f,0.0f,0.0f,0.0f},{1,1,1,0.03f},
        {0.302f,0.651f,1.000f,1},{0.302f,0.651f,1.000f,1},{0.40f,0.72f,1.00f,1},
        {0.145f,0.145f,0.150f,1},{0.176f,0.176f,0.184f,1},{0.145f,0.145f,0.150f,1},
    },
};
static const char* kThemeNames[] = {
    "深色", "浅色", "默认", "UE",
    "红", "黄", "蓝", "绿", "青", "橙", "紫", "粉",
    "七彩", "自定义"
};
static const int kThemeCount = (int)IM_ARRAYSIZE(kThemeNames);

// ---- 彩色主题参考主色（用户色表 v6；按 红黄蓝绿青橙紫粉 顺序，棕色已移除）----
static const float kRefRGB[8][3] = {
    {191 / 255.0f, 36 / 255.0f, 42 / 255.0f},   // 红 #BF242A
    {230 / 255.0f, 180 / 255.0f, 34 / 255.0f},  // 黄 #E6B422
    {132 / 255.0f, 162 / 255.0f, 255 / 255.0f}, // 蓝 #84A2FF
    {75 / 255.0f, 180 / 255.0f, 24 / 255.0f},   // 绿 #4BB418
    {126 / 255.0f, 190 / 255.0f, 171 / 255.0f}, // 青 #7EBEAB
    {234 / 255.0f, 85 / 255.0f, 6 / 255.0f},    // 橙 #EA5506
    {103 / 255.0f, 69 / 255.0f, 152 / 255.0f},  // 紫 #674598
    {230 / 255.0f, 150 / 255.0f, 180 / 255.0f}, // 粉 #E696B4
};

// 自定义主题 RGB（默认 #4d6bfe DeepSeek 蓝；设置 → 本机偏好 → 外观可改，存 theme.txt）
static int s_customR = 0x4d, s_customG = 0x6b, s_customB = 0xfe;

static ImVec4 thsv(float h, float s, float v) {
    ImVec4 c;
    ImGui::ColorConvertHSVtoRGB(h < 0 ? h + 1.0f : h, s, v, c.x, c.y, c.z);
    c.w = 1.0f;
    return c;
}
// 生成 25 槽位调色板（阶段 29 重写）：
// 设计原则：
//  ① 色相统一用参考主题色 H（各槽位不再偏移 h+0.02/0.04）——深/浅变体切换时只有明暗翻转、色相不变，
//     避免"切变体颜色大变动"；
//  ② 背景/面板/按钮 = 低饱和主题色相（深色约 s*0.3~0.4、浅色约 s*0.10~0.16），既看得出主题色又不刺眼；
//  ③ 文字/边框与背景保持高对比（深色文字 0.93 vs 背景 0.13；浅色文字 0.15 vs 背景 0.96）；
//  ④ CheckMark/SliderGrab 由 applyTheme 覆盖为参考色原值（用户色表"看到什么就是什么"）。
static void genPal(float h, float s, bool dark, ImVec4 out[25]) {
    if (dark) {
        // 背景饱和度基底：低饱和参考色（青 98D0B9 / 粉 D2A6C7 等）也保证背景带色；
        // 用户反馈"颜色偏浅" → 背景明度压暗、饱和提高，整体加深。
        const float sBg = (std::max)(s, 0.45f);
        const float bgS = sBg * 0.70f;
        out[0]  = thsv(h, bgS * 0.85f, 0.115f);   // WindowBg
        out[1]  = thsv(h, bgS * 0.85f, 0.135f);   // ChildBg
        out[2]  = thsv(h, bgS * 0.90f, 0.160f);   // PopupBg
        out[3]  = thsv(h, s * 0.06f,  0.940f);    // Text
        out[4]  = thsv(h, s * 0.10f,  0.560f);    // TextDisabled
        out[5]  = thsv(h, bgS * 1.10f, 0.360f);   // Border
        out[6]  = thsv(h, bgS * 0.90f, 0.260f);   // Separator
        out[7]  = thsv(h, bgS * 0.90f, 0.185f);   // FrameBg
        out[8]  = thsv(h, bgS * 1.00f, 0.245f);   // FrameBgHovered
        out[9]  = thsv(h, bgS * 1.10f, 0.305f);   // FrameBgActive
        out[10] = thsv(h, bgS * 1.00f, 0.200f);   // Button
        out[11] = thsv(h, bgS * 1.15f, 0.270f);   // ButtonHovered
        out[12] = thsv(h, bgS * 1.30f, 0.340f);   // ButtonActive
        out[13] = thsv(h, bgS * 1.00f, 0.215f);   // Header
        out[14] = thsv(h, bgS * 1.10f, 0.275f);   // HeaderHovered
        out[15] = thsv(h, bgS * 1.20f, 0.335f);   // HeaderActive
        out[16] = thsv(h, bgS * 0.85f, 0.145f);   // TableHeaderBg
        out[17] = ImVec4(0, 0, 0, 0);             // TableRowBg
        out[18] = ImVec4(1, 1, 1, 0.03f);         // TableRowBgAlt
        out[19] = thsv(h, s, 0.86f);              // CheckMark（applyTheme 覆盖为参考色）
        out[20] = thsv(h, s, 0.72f);              // SliderGrab
        out[21] = thsv(h, s, 0.88f);              // SliderGrabActive
        out[22] = thsv(h, bgS * 0.90f, 0.160f);   // TitleBg（与弹窗一致）
        out[23] = thsv(h, bgS * 1.20f, 0.270f);   // TitleBgActive（亮一档）
        out[24] = out[22];                        // TitleBgCollapsed
    } else {
        // 浅色变体：明度 0.93 左右；颜色倾向强度由设置项「浅色变体颜色倾向」控制（ui_prefs 的 lightTint，默认 0.30）
        const float sBg = (std::max)(s, 0.45f);
        const float bgS = sBg * uiPrefs().lightTint;
        out[0]  = thsv(h, bgS * 0.85f, 0.930f);   // WindowBg
        out[1]  = thsv(h, bgS * 0.75f, 0.945f);   // ChildBg
        out[2]  = thsv(h, bgS * 0.75f, 0.955f);   // PopupBg
        out[3]  = thsv(h, s * 0.45f,  0.130f);    // Text
        out[4]  = thsv(h, s * 0.20f,  0.380f);    // TextDisabled
        out[5]  = thsv(h, s * 0.30f,  0.680f);    // Border
        out[6]  = thsv(h, s * 0.22f,  0.780f);    // Separator
        out[7]  = thsv(h, bgS * 1.05f, 0.900f);   // FrameBg
        out[8]  = thsv(h, bgS * 1.15f, 0.860f);   // FrameBgHovered
        out[9]  = thsv(h, bgS * 1.25f, 0.820f);   // FrameBgActive
        out[10] = thsv(h, bgS * 1.15f, 0.875f);   // Button
        out[11] = thsv(h, bgS * 1.35f, 0.830f);   // ButtonHovered
        out[12] = thsv(h, bgS * 1.55f, 0.780f);   // ButtonActive
        out[13] = thsv(h, bgS * 1.15f, 0.880f);   // Header
        out[14] = thsv(h, bgS * 1.35f, 0.835f);   // HeaderHovered
        out[15] = thsv(h, bgS * 1.55f, 0.785f);   // HeaderActive
        out[16] = thsv(h, bgS * 0.95f, 0.905f);   // TableHeaderBg
        out[17] = ImVec4(0, 0, 0, 0);             // TableRowBg
        out[18] = ImVec4(0, 0, 0, 0.04f);         // TableRowBgAlt
        out[19] = thsv(h, s, 0.52f);              // CheckMark（applyTheme 覆盖为参考色）
        out[20] = thsv(h, s, 0.50f);              // SliderGrab
        out[21] = thsv(h, s, 0.62f);              // SliderGrabActive
        out[22] = thsv(h, bgS * 0.75f, 0.945f);   // TitleBg（与 ChildBg 一致）
        out[23] = thsv(h, bgS * 1.55f, 0.785f);   // TitleBgActive（深一档）
        out[24] = out[22];                        // TitleBgCollapsed
    }
}

// 七彩主题：每格的 (色相偏移, 饱和度, 明度)，色相 = 时间色相 + 偏移（深色变体=暗底亮字）
static const float kRainbow[25][3] = {
    {0.00f, 0.55f, 0.12f}, {0.02f, 0.55f, 0.15f}, {0.04f, 0.55f, 0.18f},
    {0.10f, 0.18f, 0.94f}, {0.10f, 0.12f, 0.60f},
    {0.05f, 0.45f, 0.35f}, {0.05f, 0.40f, 0.28f},
    {0.02f, 0.35f, 0.24f}, {0.02f, 0.40f, 0.31f}, {0.02f, 0.45f, 0.38f},
    {0.06f, 0.50f, 0.30f}, {0.06f, 0.60f, 0.40f}, {0.06f, 0.70f, 0.48f},
    {0.08f, 0.50f, 0.32f}, {0.08f, 0.60f, 0.40f}, {0.08f, 0.70f, 0.48f},
    {0.03f, 0.45f, 0.22f}, {0.00f, 0.00f, 0.00f},   {0.00f, 0.00f, 1.00f},
    {0.10f, 0.85f, 0.95f}, {0.05f, 0.80f, 0.75f},   {0.05f, 0.95f, 0.90f},
    {0.04f, 0.55f, 0.18f}, {0.08f, 0.70f, 0.48f},   {0.04f, 0.55f, 0.18f},
};
// 七彩浅色变体（亮底深字；随「深色变体」偏好切换）
static const float kRainbowLight[25][3] = {
    {0.00f, 0.30f, 0.90f}, {0.02f, 0.28f, 0.93f}, {0.04f, 0.26f, 0.95f},
    {0.10f, 0.60f, 0.14f}, {0.10f, 0.30f, 0.45f},
    {0.05f, 0.35f, 0.65f}, {0.05f, 0.25f, 0.76f},
    {0.02f, 0.20f, 0.95f}, {0.02f, 0.22f, 0.88f}, {0.02f, 0.28f, 0.82f},
    {0.06f, 0.30f, 0.86f}, {0.06f, 0.35f, 0.80f}, {0.06f, 0.40f, 0.74f},
    {0.08f, 0.30f, 0.87f}, {0.08f, 0.35f, 0.81f}, {0.08f, 0.40f, 0.75f},
    {0.03f, 0.25f, 0.92f}, {0.00f, 0.00f, 0.00f},   {0.00f, 0.00f, 0.00f},
    {0.10f, 0.85f, 0.55f}, {0.05f, 0.80f, 0.45f},   {0.05f, 0.95f, 0.55f},
    {0.04f, 0.26f, 0.95f}, {0.08f, 0.40f, 0.75f},   {0.04f, 0.26f, 0.95f},
};

// 滚动条 / 表格分隔线等不在 25 槽位内的颜色：从当前主题 25 色派生，
// 让它们随主题一起变化（原来切主题时这些元素保持初始色，与主题不协调）。
static void applyDerivedThemeColors() {
    ImGuiStyle& st = ImGui::GetStyle();
    const ImVec4 wb  = st.Colors[ImGuiCol_WindowBg];
    const ImVec4 td  = st.Colors[ImGuiCol_TextDisabled];
    const ImVec4 bd  = st.Colors[ImGuiCol_Border];
    const ImVec4 sep = st.Colors[ImGuiCol_Separator];
    const ImVec4 ck  = st.Colors[ImGuiCol_CheckMark];
    // 滚动条：槽 = 窗口底色略深一档；滑块 = 次要文字色（深浅主题都可见）；按下 = 主题强调色
    st.Colors[ImGuiCol_ScrollbarBg]          = ImVec4(wb.x * 0.92f, wb.y * 0.92f, wb.z * 0.92f, 0.90f);
    st.Colors[ImGuiCol_ScrollbarGrab]        = ImVec4(td.x, td.y, td.z, 0.55f);
    st.Colors[ImGuiCol_ScrollbarGrabHovered] = ImVec4(td.x, td.y, td.z, 0.75f);
    st.Colors[ImGuiCol_ScrollbarGrabActive]  = ImVec4(ck.x, ck.y, ck.z, 0.85f);
    // 表格分隔线：细线 = 分隔色，强线 = 边框色
    st.Colors[ImGuiCol_TableBorderLight]     = ImVec4(sep.x, sep.y, sep.z, 0.80f);
    st.Colors[ImGuiCol_TableBorderStrong]    = ImVec4(bd.x, bd.y, bd.z, 1.00f);
    // 输入光标 / 选中文字背景 / 文本链接 / 导航光标也不在 25 槽位内：不跟随主题会把初始化时的
    // 深色默认值（白色光标）留在浅色主题里，点击输入框后光标完全看不见 → 从主题文字/强调色派生。
    const ImVec4 tx = st.Colors[ImGuiCol_Text];
    st.Colors[ImGuiCol_InputTextCursor] = tx;                                // 光标 = 正文文字色
    st.Colors[ImGuiCol_TextSelectedBg]  = ImVec4(ck.x, ck.y, ck.z, 0.35f);   // 选中背景 = 主题强调色
    st.Colors[ImGuiCol_TextLink]        = ImVec4(ck.x, ck.y, ck.z, 1.00f);   // 链接 = 主题强调色
    st.Colors[ImGuiCol_NavCursor]       = ImVec4(ck.x, ck.y, ck.z, 0.70f);   // 键盘导航光标
}

// 应用一个彩色主题（参考 RGB）的 25 槽位调色板：深/浅变体按「深色变体」偏好。
// 彩色主题与「七彩」轮播共用此函数（七彩每 5 秒换一个参考色，整屏配色直接切换）。
static void applyColorPaletteRGB(float r, float g, float b) {
    ImGuiStyle& st = ImGui::GetStyle();
    float h, s, v;
    ImGui::ColorConvertRGBtoHSV(r, g, b, h, s, v);
    ImVec4 pal[25];
    const bool darkVar = uiPrefs().colorDark;
    genPal(h, s, darkVar, pal);
    // 强调元素（勾选/滑块）用参考色，但只按明度做可见性修正、不改色相：
    // 深色变体把偏暗参考色（黄/绿/青等 V<0.72）提亮；浅色变体把过亮参考色压暗一档。
    // 深浅切换时色相不变 → 不会出现"开关深色变体颜色大跳变"。
    float vAcc = v;
    if (darkVar) vAcc = std::max(vAcc, 0.72f);
    else          vAcc = std::min(vAcc, 0.62f);
    pal[19] = thsv(h, s, vAcc);                                     // CheckMark
    pal[20] = thsv(h, s, vAcc);                                     // SliderGrab
    pal[21] = thsv(h, s, (vAcc < 0.85f ? vAcc + 0.12f : 1.0f));     // SliderGrabActive（再亮一档）
    // 标题栏保持与当前画面同系（genPal 已生成面板色/亮一档近似色），不做覆盖
    for (int i = 0; i < 25; ++i) st.Colors[kThemeCols[i]] = pal[i];
    applyDerivedThemeColors(); // 滚动条/表格线跟随主题
}

// 七彩主题逐帧刷新（约 50 秒转一圈色环）；按「深色变体」偏好选深浅表。
// 用户要求保持"渐变"效果（曾尝试 8 主题轮播，已改回）。
static void updateRainbowColors() {
    if (s_theme != Theme::Rainbow) return;
    ImGuiStyle& st = ImGui::GetStyle();
    bool dark = uiPrefs().colorDark;
    const float(*tab)[3] = dark ? kRainbow : kRainbowLight;
    float h0 = (float)std::fmod(ImGui::GetTime() * 0.02, 1.0);
    for (int i = 0; i < 25; ++i) {
        if (i == 17) { st.Colors[kThemeCols[i]] = ImVec4(0, 0, 0, 0); continue; }       // RowBg 透明
        if (i == 18) { // RowBgAlt：深色=白 3%，浅色=黑 4%
            st.Colors[kThemeCols[i]] = dark ? ImVec4(1, 1, 1, 0.03f) : ImVec4(0, 0, 0, 0.04f);
            continue;
        }
        float h = (float)std::fmod(h0 + tab[i][0], 1.0);
        ImVec4 c;
        ImGui::ColorConvertHSVtoRGB(h, tab[i][1], tab[i][2], c.x, c.y, c.z);
        c.w = 1.0f;
        st.Colors[kThemeCols[i]] = c;
    }
    applyDerivedThemeColors(); // 滚动条/表格线跟随七彩逐帧变色
}

static void applyTheme(Theme t) {
    s_theme = t;
    if (t == Theme::Default) {
        ImGui::StyleColorsDark(); // ImGui 自带默认配色
        // 标题栏不再纯黑：面板灰 + 活动窗口亮一档，与深色画面一致
        ImGui::GetStyle().Colors[ImGuiCol_TitleBg]         = ImVec4(0.16f, 0.16f, 0.16f, 1.0f);
        ImGui::GetStyle().Colors[ImGuiCol_TitleBgActive]   = ImVec4(0.27f, 0.27f, 0.30f, 1.0f);
        ImGui::GetStyle().Colors[ImGuiCol_TitleBgCollapsed]= ImVec4(0.16f, 0.16f, 0.16f, 1.0f);
        applyDerivedThemeColors(); // 滚动条/表格线跟随主题
        return;
    }
    if (t == Theme::Rainbow) { updateRainbowColors(); return; }
    ImGuiStyle& st = ImGui::GetStyle();
    if ((int)t <= (int)Theme::UE) {
        if (t == Theme::Light) {
            // 浅色固定变体 = 「自定义 RGB(205,218,236) + 未勾选深色变体」同一套生成（用户校准色，与自定义浅色变体画面一致）
            static const float lr = 205 / 255.0f, lg = 218 / 255.0f, lb = 236 / 255.0f;
            float h, s, v;
            ImGui::ColorConvertRGBtoHSV(lr, lg, lb, h, s, v);
            ImVec4 pal[25];
            genPal(h, s, false, pal);
            // 勾选/滑块：参考色在浅底上过亮会看不清 → 同色相压暗一档（只用明度变化，色相不变）
            const float vAcc = std::min(v, 0.58f);
            pal[19] = thsv(h, s, vAcc);                                        // CheckMark
            pal[20] = thsv(h, s, vAcc);                                        // SliderGrab
            pal[21] = thsv(h, s, std::min(vAcc + 0.12f, 0.85f));               // SliderGrabActive（亮化一档）
            for (int i = 0; i < 25; ++i) st.Colors[kThemeCols[i]] = pal[i];
            applyDerivedThemeColors(); // 滚动条/表格线跟随主题
            return;
        }
        // 固定变体：深色（DeepSeek 手工调色）/ UE（UE5 手工调色）；kThemePal 只有 [深色,UE] 两组
        int idx = (t == Theme::UE) ? 1 : 0;
        for (int i = 0; i < 25; ++i) st.Colors[kThemeCols[i]] = kThemePal[idx][i];
        applyDerivedThemeColors(); // 滚动条/表格线跟随主题
        return;
    }
    // 彩色（红黄蓝绿青橙紫粉）与自定义：参考 RGB → 统一调色板生成（与七彩轮播共用）
    float r, g, b;
    if (t == Theme::Custom) { r = s_customR / 255.0f; g = s_customG / 255.0f; b = s_customB / 255.0f; }
    else { const float* c = kRefRGB[(int)t - (int)Theme::Red]; r = c[0]; g = c[1]; b = c[2]; }
    applyColorPaletteRGB(r, g, b);
}

// 重新应用当前主题（设置界面改「深色变体」后立即刷新）
void uiReapplyTheme() { applyTheme(s_theme); }

// 旧版主题索引（0-18）映射到新版（0-13）：旧 11=棕(已移除)→深色；旧 12=七彩→12；旧 13=自定义→13
static int mapOldTheme(int t) {
    static const int m[19] = { 0, 1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 0, 12, 13, 2, 10, 10, 11, 12 };
    return (t >= 0 && t <= 18) ? m[t] : 0;
}
// 旧 v2 文件（14 主题时代：0-14，含已移除的棕色）索引 → 新索引（0-13）
static int mapThemeV2(int t) {
    if (t < 0 || t > 14) return 0;
    if (t <= 11) return t;        // 深色/浅色/默认/UE/红..粉 不变
    if (t == 12) return 0;        // 旧「棕」已移除 → 回退深色
    if (t == 13) return 12;       // 旧「七彩」
    return 13;                    // 旧「自定义」
}

static std::string themeFilePath() {
    std::string d = ax::exeDir() + "\\Temp";
    CreateDirectoryW(ax::utf8ToWstring(d).c_str(), nullptr);
    return d + "\\theme.txt";
}
static void loadTheme() {
    std::ifstream f(ax::utf8ToWstring(themeFilePath()));
    std::string head;
    if (!(f >> head)) { applyTheme(Theme::Dark); return; }
    if (head == "v2" || head == "v3") {
        // v3 = 当前格式（索引 0-13）；v2 = 旧格式（14 主题时代索引 0-14，需映射：棕色已移除）
        int t = -1;
        f >> t;
        int r = -1, g = -1, b = -1;
        f >> r >> g >> b;
        if (r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255) {
            s_customR = r; s_customG = g; s_customB = b;
        }
        const int idx = (head == "v3") ? t : mapThemeV2(t);
        if (idx >= 0 && idx < kThemeCount) applyTheme((Theme)idx);
        else applyTheme(Theme::Dark);
    } else {
        // 旧格式：第一行是旧版索引（0-18），按映射表转换
        try { applyTheme((Theme)mapOldTheme(std::stoi(head))); }
        catch (...) { applyTheme(Theme::Dark); }
    }
}
static void saveTheme() {
    std::ofstream f(ax::utf8ToWstring(themeFilePath()), std::ios::trunc);
    f << "v3\n" << (int)s_theme << "\n";
    f << s_customR << " " << s_customG << " " << s_customB << "\n";
}

// 自定义主题 RGB（设置 → 本机偏好 → 外观用）
void uiCustomThemeRGB(int& r, int& g, int& b) { r = s_customR; g = s_customG; b = s_customB; }
void uiSetCustomThemeRGB(int r, int g, int b) {
    s_customR = r < 0 ? 0 : (r > 255 ? 255 : r);
    s_customG = g < 0 ? 0 : (g > 255 ? 255 : g);
    s_customB = b < 0 ? 0 : (b > 255 ? 255 : b);
    saveTheme();
    if (s_theme == Theme::Custom) applyTheme(Theme::Custom); // 即时刷新
}
ImVec4 uiClearColor() { return ImGui::GetStyle().Colors[ImGuiCol_WindowBg]; } // 跟随当前主题（含七彩逐帧色）

// 顶栏 / 状态栏高度：集中常量（原 30/26 内容会被裁/偏下）。布局、窗口尺寸、main.cpp 分栏命中共用。
float uiTopBarHeight()    { return 36.0f; }
float uiStatusBarHeight() { return 30.0f; }

// ================= 顶栏 =================

// 文件选择对话框（打开/保存 xlsx）
static std::string fileDialog(bool save, const std::string& initPath) {
    wchar_t buf[4096] = {};
    if (!initPath.empty()) wcsncpy_s(buf, 4096, ax::utf8ToWstring(initPath).c_str(), 4095);
    OPENFILENAMEW ofn{};
    ofn.lStructSize = sizeof(ofn);
    ofn.hwndOwner = (HWND)ImGui::GetMainViewport()->PlatformHandleRaw;
    ofn.lpstrFilter = L"Excel 表格 (*.xlsx)\0*.xlsx\0所有文件 (*.*)\0*.*\0";
    ofn.lpstrFile = buf;
    ofn.nMaxFile = 4096;
    ofn.Flags = OFN_NOCHANGEDIR | (save ? OFN_OVERWRITEPROMPT : OFN_FILEMUSTEXIST);
    BOOL ok = save ? GetSaveFileNameW(&ofn) : GetOpenFileNameW(&ofn);
    return ok ? ax::wstringToUtf8(buf) : std::string();
}

// 审计修复：未打开表格时保存改为「另存为」且不预填路径（原默认指向 exe目录\script.xlsx，一回车即覆盖生产数据）
static bool resolveSavePath(UiApp& app, std::string& out) {
    std::string p = app.scriptPath;
    if (p.empty()) {
        app.status = "尚未打开表格：请选择保存位置";
        p = fileDialog(true, std::string());
        if (p.empty()) { app.status = "已取消保存（尚未打开表格）"; return false; }
    }
    // 审计修复2：保存链路要求目标表已存在（备份/写表都以现有工作簿为前提，不支持新建）。
    // 原流程会让用户给一个新文件名，然后以"无法创建备份…保护原表"的误导文案失败。
    if (GetFileAttributesW(ax::utf8ToWstring(p).c_str()) == INVALID_FILE_ATTRIBUTES) {
        app.status = "目标表格不存在：请先新建/复制一份表格（可复制 exe 目录 script.xlsx 作为模板）";
        return false;
    }
    out = p;
    return true;
}

// ================= 多工作表方案（切换任务表） =================

// 显示名：去掉「任务_」前缀（UTF-8 下 任务_ = 2 汉字×3 + '_' = 7 字节；读写仍用完整页签名）
static std::string sheetDisplayName(const std::string& sheet) {
    return (sheet.rfind("任务_", 0) == 0) ? sheet.substr(7) : sheet;
}

// 切换方案/管理方案的统一忙碌判断：运行、保存（后台/同步）、录制、F5 单行试运行
static bool sheetBusyNow(const UiApp& app) {
    return app.running || app.saving || app.recording || saveBusy() || runSingleActive();
}

// 切换方案时清理只属于「当前表」的编辑状态（选中/多选/表单缓存/撤销/拾取）。
// 断点按方案保存/恢复（见 saveSheetBreakpoints/loadSheetBreakpoints），不在这里清。
static void clearSheetScopedState(UiApp& app) {
    app.sel = -1;
    app.selSet.clear();
    app.loadedSel = -2;
    app.blockSel = -1;
    app.blockSelSet.clear();
    app.blockLoadedSel = -2;
    app.editingBlock = false;
    app.curBlock.clear();
    app.form.clear();
    s_undoSteps.clear();       // 首版：撤销栈不跨表（避免 Ctrl+Z 撤掉另一张表的步骤）
    cancelPendingPick(app, "切换执行方案：已取消屏幕拾取");
}

// 断点按「工作簿路径|表名」分方案保存（切换回来时恢复，不再一律清空）
static std::string sheetBpKey(const UiApp& app, const std::string& sheet) {
    return app.scriptPath + "|" + sheet;
}
static void saveSheetBreakpoints(UiApp& app) {
    if (app.currentSheet.empty()) return;
    app.sheetBreakpoints[sheetBpKey(app, app.currentSheet)] = app.breakpoints;
}
static void loadSheetBreakpoints(UiApp& app) {
    auto it = app.sheetBreakpoints.find(sheetBpKey(app, app.currentSheet));
    app.breakpoints = (it != app.sheetBreakpoints.end()) ? it->second : std::set<int>();
}

// 切换当前方案（切换确认条/保存后自动切换共用）：失败时保留当前方案与状态
bool uiTrySwitchSheet(UiApp& app, const std::string& target, std::string& err) {
    err.clear();
    if (target.empty() || target == app.currentSheet) { err = "目标方案为空或与当前相同"; return false; }
    saveSheetBreakpoints(app); // 旧表断点存档
    err = excelLoad(app, app.scriptPath, target);
    if (!err.empty()) return false; // 失败：currentSheet 未被 excelLoad 改动，断点/步骤保持原样
    app.currentSheet = target;
    clearSheetScopedState(app);
    loadSheetBreakpoints(app); // 新表断点恢复
    app.pendingSheet.clear();
    app.showSheetSwitch = false;
    app.status = "已切换到方案：" + sheetDisplayName(target);
    return true;
}

// 扫描工作簿页签，填充「执行方案」下拉：
// 用户定稿（2026-12-04）：列出工作簿里所有可切换的表，只排除「块列表」「配置表」「动作列表」；
// 默认方案在设置窗口配置（UiPrefs.defaultSheet），未配置时启动取第一张。
void uiRefreshSheetList(UiApp& app) {
    app.sheetList.clear();
    if (app.scriptPath.empty()) return;
    std::string err;
    auto names = excelSheetNames(app.scriptPath, err);
    if (!err.empty()) { app.status = "读取工作表清单失败：" + err; return; }
    for (const auto& n : names) {
        // 「动作列表」是工作簿里的动作说明/模板表（代码不读不写），不属于可执行方案 → 不加入列表
        if (n == "块列表" || n == "配置表" || n == "动作列表") continue;
        app.sheetList.push_back(n);
    }
    if (app.sheetList.empty())
        app.status = "工作簿里没有可切换的方案表（只有「块列表」「配置表」「动作列表」）";
}

static void drawTopBar(UiApp& app) {
    ImGui::SetNextWindowPos(ImVec2(0, 0));
    const float barH   = uiTopBarHeight();
    const float frameH = ImGui::GetFrameHeight();
    // 顶栏内容垂直居中：用上下 WindowPadding 留白实现（不再依赖逐项 SetCursorPosY：
    // 后者会叠加行高/重复 SameLine 把按钮行顶回品牌行的行顶，导致整体偏下）。
    const float padY = std::max(0.0f, (barH - frameH) * 0.5f);
    ImGui::SetNextWindowSize(ImVec2(ImGui::GetIO().DisplaySize.x, barH));
    ImGui::PushStyleVar(ImGuiStyleVar_WindowPadding, ImVec2(8.0f, padY));
    ImGui::Begin("##topbar", nullptr,
                 ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_NoResize | ImGuiWindowFlags_NoMove
                 | ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoScrollbar
                 | ImGuiWindowFlags_NoBringToFrontOnFocus); // 固定面板：点击聚焦时不抢顶层，可位移窗口永远盖在它上面
    // 品牌「AutoX」：直接画到窗口绘制列表 + Dummy 占位。
    // 不用 TextColored/SetCursorPosY 的原因：文本 item 会把行顶记成品牌行顶，导致其后的按钮
    // 行被顶到品牌行顶（首按钮与后续按钮差 3~5px）；DrawList 绘制不产生布局 item，按钮行统一从
    // 内容起点（= WindowPadding.y = padY）开始，整行按钮垂直居中。
    {
        const ImVec2 brandPos = ImGui::GetCursorScreenPos(); // 内容起点（屏幕坐标，含 WindowPadding）
        const float brandPad = (frameH - ImGui::GetTextLineHeight()) * 0.5f;
        ImGui::GetWindowDrawList()->AddText(
            ImVec2(brandPos.x, brandPos.y + brandPad),
            ImGui::GetColorU32(uiColInfo()), "AutoX");
        ImGui::Dummy(ImVec2(ImGui::CalcTextSize("AutoX").x, frameH)); // 占位（宽=品牌宽，高=按钮行高）
    }
    ImGui::SameLine();
    // 第一组：文件与设置
    if (ImGui::Button("打开表格")) {
        // 直接用 Excel 打开程序对应的 excel 表格（不是载入编辑器）
        std::string p = app.scriptPath.empty() ? (ax::exeDir() + "\\script.xlsx") : app.scriptPath;
        if (GetFileAttributesW(ax::utf8ToWstring(p).c_str()) == INVALID_FILE_ATTRIBUTES) {
            app.status = "找不到表格: " + p;
        } else {
            HINSTANCE h = ShellExecuteW(nullptr, L"open", ax::utf8ToWstring(p).c_str(),
                                        nullptr, nullptr, SW_SHOWNORMAL);
            app.status = ((INT_PTR)h > 32) ? "已用 Excel 打开 " + p : "打开失败（错误码 " + std::to_string((int)(INT_PTR)h) + "）";
        }
    }
    if (ImGui::IsItemHovered()) {
        std::string tip = "用 Excel 打开当前对应的表格（"
                        + (app.scriptPath.empty() ? std::string("exe目录\\script.xlsx") : app.scriptPath) + "）";
        ImGui::SetTooltip("%s", tip.c_str());
    }
    ImGui::SameLine();
    // 保存状态按钮：成功 √ / 失败 ✗ / 未保存过 无前缀；保存中禁用
    {
        // 帧内常量：进入时记录是否保存中。点击后 saveAsync 会把 app.saving 置 true，
        // 若再用变化的 app.saving 配对 Begin/EndDisabled，同一帧会出现「没 Begin 却 End」的 ImGui 栈不配对。
        const bool wasSaving = app.saving;
        const char* saveLabel = wasSaving ? "保存中…"
                              : (app.saveState == 0 ? "保存表格"
                                 : (app.saveState > 0 ? "√ 保存表格" : "✗ 保存表格"));
        if (app.saveState < 0)
            ImGui::PushStyleColor(ImGuiCol_Text, uiColError());
        if (wasSaving) ImGui::BeginDisabled();
        if (ImGui::Button(saveLabel)) {
            // B3：无当前方案表名时 saveAsync 会拒绝（不会启动保存），不要先改写 scriptPath，
            // 否则下次点击不再弹「另存为」，用户会以为已保存。
            if (app.currentSheet.empty()) {
                app.status = "当前未打开工作簿/未选择工作表，已取消保存（请先打开已有工作簿）";
            } else {
                std::string p;
                if (resolveSavePath(app, p)) {
                    // 普通保存：路径不变，当前表名必须保留（清空会让保存按默认规则写第一张）；
                    // 另存为：路径变了但表名仍是"要写哪张表"，保留它——目标文件没这张表时
                    // excelSave 会显式失败并提示，而不是悄悄写第一张。
                    app.scriptPath = p;
                    saveAsync(app, false); // 后台保存，UI 不冻结
                }
            }
        }
        if (wasSaving) ImGui::EndDisabled();
        if (app.saveState < 0)
            ImGui::PopStyleColor();
        if (ImGui::IsItemHovered() && app.saveState < 0)
            ImGui::SetTooltip("上次保存失败。状态栏有详细原因");
    }
    ImGui::SameLine();
    // 执行方案下拉（多工作表）：切换后步骤表/参数检查器重新加载
    // 运行/保存/录制中禁用切换：切换会清空步骤/断点，而后台线程仍按旧行号在跑
    {
        const bool sheetBusy = sheetBusyNow(app);
        if (sheetBusy) ImGui::BeginDisabled();
        // 显示名重名时（任务_A 与 A 同时存在）用完整页签名区分
        std::map<std::string, int> dispCount;
        for (const auto& s : app.sheetList) ++dispCount[sheetDisplayName(s)];
        const std::string curShort = sheetDisplayName(app.currentSheet);
        const std::string curDisp = app.currentSheet.empty()
            ? "执行方案"
            : (dispCount[curShort] > 1 ? app.currentSheet : curShort);
        ImGui::SetNextItemWidth(150.0f);
        if (ImGui::BeginCombo("##plan", curDisp.c_str())) {
            if (app.sheetList.empty())
                ImGui::TextDisabled("（没有可选方案，点「刷新方案」）");
            for (const auto& s : app.sheetList) {
                const std::string d = (dispCount[sheetDisplayName(s)] > 1) ? s : sheetDisplayName(s);
                const bool sel = (s == app.currentSheet);
                if (ImGui::Selectable(d.c_str(), sel) && !sel) {
                    if (sheetBusyNow(app)) {
                        app.status = "运行/保存/录制/F5 试运行中不能切换方案，请先停止";
                    } else {
                        app.pendingSheet = s;
                        if (!app.dirty && !app.editingBlock) {
                            // 无未保存改动：直接切换（与确认条共用同一套切换逻辑，失败保留当前方案）
                            std::string err;
                            if (!uiTrySwitchSheet(app, s, err))
                                app.status = "切换失败：" + err
                                           + "（该表可能不是任务表：需要「步骤ID/流程控制/动作类型/参数」等 8 列表头；"
                                             "请在 Excel 里复制一张任务表后再刷新方案）";
                        } else {
                            app.showSheetSwitch = true; // 有未保存改动：弹三选一
                        }
                    }
                }
                if (sel) ImGui::SetItemDefaultFocus();
            }
            ImGui::Separator();
            if (ImGui::Selectable("刷新方案")) {
                uiRefreshSheetList(app);
                app.status = "已刷新方案列表（" + std::to_string(app.sheetList.size()) + " 个）";
            }
            if (ImGui::Selectable("更多设置…")) {
                app.showSheetManager = true; // 手写方案管理：添加/重命名方案表
            }
            ImGui::EndCombo();
        }
        if (sheetBusy) ImGui::EndDisabled();
        if (ImGui::IsItemHovered(ImGuiHoveredFlags_AllowWhenDisabled))
            ImGui::SetTooltip("%s", sheetBusy
                ? "运行/保存/录制中不能切换方案"
                : ("当前执行方案： " + (app.currentSheet.empty() ? std::string("（默认规则）") : app.currentSheet)
                   + "\n切换后步骤表与参数检查器会重新加载；保存/运行都只作用当前方案").c_str());
    }
    ImGui::SameLine();
    if (ImGui::Button("块列表")) app.showBlocks = !app.showBlocks;
    ImGui::SameLine();
    if (ImGui::Button(app.showImages ? "图片库 ▾" : "图片库")) app.showImages = !app.showImages;
    ImGui::SameLine();
    if (ImGui::Button(app.showLog ? "日志 ▾" : "日志")) app.showLog = !app.showLog;
    // 隔开一点 → 第二组：录制与运行
    ImGui::SameLine(0.0f, 26.0f);
    if (!app.recording) {
        if (ImGui::Button("● 录制")) {
            if (recStart()) app.recording = true;
        }
    } else {
        ImGui::TextColored(uiColError(), "● 录制中");
        ImGui::SameLine();
        if (ImGui::Button("■ 停止")) { recStop(); app.recording = false; }
        ImGui::SameLine();
        ImGui::TextDisabled("(ESC 也可停止)");
    }
    ImGui::SameLine();
    if (!app.running) {
        if (ImGui::Button("▶ 运行")) runStart(app);
    } else {
        if (ImGui::Button("■ 停止")) runStop();
    }
    // 调试模式开关：运行在第一行前暂停，配合断点（F9）/单步/继续
    ImGui::SameLine();
    ImGui::Checkbox("调试", &app.debugging);
    if (ImGui::IsItemHovered())
        ImGui::SetTooltip("调试：运行即停在第一行前；断点(F9)命中暂停；可单步/继续");
    // 块独立编辑界面提示
    if (app.editingBlock) {
        ImGui::SameLine();
        ImGui::TextColored(uiColGold(), "块「%s」", app.curBlock.c_str());
        ImGui::SameLine();
        if (ImGui::SmallButton("← 返回主列表")) { app.editingBlock = false; app.curBlock.clear(); app.loadedSel = -2; app.blockLoadedSel = -2; }
    }
    // 右上角：主题下拉 + 试算器 + 设置（试算器在设置左边）
    // 审计修复：右对齐偏移按可用宽度 clamp，窄窗口时至少不与左侧按钮重叠
    ImGui::SameLine(std::max(ImGui::GetCursorPosX() + 8.0f, ImGui::GetWindowWidth() - 330.0f));
    ImGui::TextDisabled("主题");
    ImGui::SameLine();
    ImGui::SetNextItemWidth(110);
    if (ImGui::BeginCombo("##theme", kThemeNames[(int)s_theme])) {
        for (int i = 0; i < kThemeCount; ++i)
            if (ImGui::Selectable(kThemeNames[i], (int)s_theme == i)) {
                applyTheme((Theme)i);
                saveTheme();
            }
        ImGui::Separator();
        // 「深色变体」：彩色/七彩主题的深底亮字 / 亮底深字开关（原设置在本机偏好页，已迁移到主题下拉）
        const bool darkVar = uiPrefs().colorDark;
        if (ImGui::Selectable(darkVar ? "深色变体 ✓" : "深色变体", darkVar)) {
            uiPrefsMutable().colorDark = !darkVar;
            saveUiPrefs();
            uiReapplyTheme(); // 当前为彩色/七彩主题时立即刷新
        }
        if (ImGui::IsItemHovered())
            ImGui::SetTooltip("彩色/七彩主题：勾选=深底亮字，取消=亮底深字；深色/浅色/默认/UE 为固定变体不受影响");
        ImGui::EndCombo();
    }
    ImGui::SameLine();
    if (ImGui::Button(app.showCalc ? "试算器 ▾" : "试算器")) app.showCalc = !app.showCalc;
    ImGui::SameLine();
    if (ImGui::Button(app.showSettings ? "设置 ▾" : "设置")) app.showSettings = !app.showSettings;
    ImGui::End();
    ImGui::PopStyleVar(); // drawTopBar 的 WindowPadding
}

// ================= 切换执行方案确认条 =================
// 必须放在 drawTopBar 的 Begin/End 之外（嵌套 Begin 会导致按钮点不动），
// 且用固定位置 + NoSavedSettings：窗口位置不随记忆漂移，按钮坐标可预期
static void drawSheetSwitchWindow(UiApp& app) {
    if (!app.showSheetSwitch) return;
    const ImGuiViewport* vp = ImGui::GetMainViewport();
    ImGui::SetNextWindowPos(
        ImVec2(vp->WorkPos.x + vp->WorkSize.x * 0.5f, vp->WorkPos.y + uiTopBarHeight() + 10.0f),
        ImGuiCond_Appearing, ImVec2(0.5f, 0.0f));
    ImGui::SetNextWindowSize(ImVec2(660, 0), ImGuiCond_Appearing);
    if (ImGui::Begin("##sheetswitchbar", nullptr,
                     ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_AlwaysAutoResize
                     | ImGuiWindowFlags_NoSavedSettings | ImGuiWindowFlags_NoCollapse)) {
        const std::string target = app.pendingSheet;
        const std::string d = sheetDisplayName(target);
        ImGui::PushTextWrapPos(ImGui::GetCursorPosX() + 620.0f);
        ImGui::Text("当前方案有未保存的步骤，切换到「%s」前要保存吗？", d.c_str());
        ImGui::PopTextWrapPos();
        ImGui::TextDisabled("保存只写当前方案「%s」，不会改动其它工作表。", app.currentSheet.c_str());
        ImGui::Separator();
        auto doSwitch = [&]() {
            // 运行/保存/录制/F5 中不能换表：引擎线程按行号跑，界面换表会清空步骤/断点
            if (sheetBusyNow(app)) {
                app.status = "运行/保存/录制/F5 试运行中不能切换方案，请先停止";
                return;
            }
            std::string err;
            if (!uiTrySwitchSheet(app, target, err))
                app.status = "切换失败：" + err + "（该表可能不是任务表：需要 8 列表头；请在 Excel 复制任务表后刷新方案）";
        };
        if (ImGui::Button("保存并切换", ImVec2(140, 0))) {
            // 异步：后台保存（saveAsync），成功后由 savePoll 调 uiTrySwitchSheet 完成切换，
            // 避免 Excel COM 回退时同步阻塞界面数秒
            if (sheetBusyNow(app)) {
                app.status = "保存/运行/录制/F5 试运行中，稍后再切换";
            } else {
                app.switchAfterSave = target;
                app.showSheetSwitch = false;
                saveAsync(app, false);
            }
        }
        ImGui::SameLine();
        if (ImGui::Button("放弃并切换", ImVec2(140, 0))) doSwitch();
        ImGui::SameLine();
        if (ImGui::Button("取消", ImVec2(110, 0))) {
            app.pendingSheet.clear();
            app.showSheetSwitch = false;
        }
    }
    ImGui::End();
}

// 方案名规范化：自动加「任务_」前缀（已带则不重复）；空输入 = 自动生成「任务_方案N」；重名追加数字
static std::string normalizePlanName(const UiApp& app, const std::string& input) {
    std::string nm = input;
    while (!nm.empty() && (nm.front() == ' ' || nm.front() == '\t')) nm.erase(nm.begin());
    while (!nm.empty() && (nm.back() == ' ' || nm.back() == '\t')) nm.pop_back();
    auto has = [&](const std::string& n) {
        for (const auto& s : app.sheetList) if (s == n) return true;
        return false;
    };
    if (nm.empty()) {
        for (int i = 1; i < 1000; ++i) {
            const std::string t = "任务_方案" + std::to_string(i);
            if (!has(t)) return t;
        }
        return "任务_方案";
    }
    if (nm.rfind("任务_", 0) != 0) nm = "任务_" + nm;
    if (has(nm)) {
        for (int i = 2; i < 1000; ++i) {
            const std::string t = nm + std::to_string(i);
            if (!has(t)) return t;
        }
    }
    return nm;
}

// ================= 执行方案管理（下拉「更多设置…」） =================
// 作用：在 AutoX 内添加方案（复制当前任务表结构）、行内重命名、删除方案，不用回 Excel 手工操作
static void drawSheetManagerWin(UiApp& app) {
    if (!app.showSheetManager) return;
    // 编辑态/删除确认态：同一时刻只占一行；窗口出现时清空，避免跨工作簿残留
    static std::string editFrom, editBuf;
    static std::string delTarget;
    // 待执行的列表操作（1=添加 2=重命名 3=删除）：列表画完再执行，避免遍历时重建 sheetList
    static int s_op = 0;
    static std::string s_opA, s_opB;
    bool open = true;
    ImGui::SetNextWindowSize(ImVec2(600, 500), ImGuiCond_Appearing);
    if (ImGui::Begin("执行方案管理", &open, ImGuiWindowFlags_NoCollapse)) {
        if (ImGui::IsWindowAppearing()) {
            uiRefreshSheetList(app);
            editFrom.clear();
            editBuf.clear();
            delTarget.clear();
            s_op = 0;
            s_opA.clear();
            s_opB.clear();
        }
        if (app.scriptPath.empty()) {
            ImGui::TextDisabled("请先打开一个表格（方案 = 工作簿里的任务表）");
        } else {
            // 说明用弱色，一行说完；下面用分隔线分成「列表 / 新建」两块
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("方案 = 工作簿里的一张任务表（8 列表头）。添加=复制当前方案结构；重命名/删除只改工作簿页签。");
            ImGui::PopStyleColor();
            ImGui::Separator();
            ImGui::TextDisabled("方案列表");
            ImGui::BeginChild("##plans", ImVec2(0, -84), ImGuiChildFlags_Borders);
            // 三种行态（常态/重命名/删除确认）的按钮组统一从同一列开始：切换行态时按钮不漂移，也不会超出卡片
            const ImGuiStyle& stl = ImGui::GetStyle();
            // 常态行按钮：切换 + 重命名 + 删除（「切换」在「重命名」左侧，点击直接切到该方案对应的工作表）
            const float threeBtnW = ImGui::CalcTextSize("切换").x + ImGui::CalcTextSize("重命名").x
                                  + ImGui::CalcTextSize("删除").x
                                  + stl.FramePadding.x * 6 + stl.ItemSpacing.x * 3;
            const float confirmW = ImGui::CalcTextSize("确认删除").x + ImGui::CalcTextSize("取消").x
                                 + stl.FramePadding.x * 4 + stl.ItemSpacing.x * 2;
            const float btnW = std::max(threeBtnW, confirmW);
            for (const auto& s : app.sheetList) {
                ImGui::PushID(s.c_str());
                const std::string d = sheetDisplayName(s);
                const float rowX0 = ImGui::GetCursorPosX();    // 本行起点（内容坐标）
                const float rowAvail = ImGui::GetContentRegionAvail().x;
                const float btnsX = rowX0 + rowAvail - btnW;   // 按钮组统一起点（卡片内右对齐）
                if (editFrom == s) {
                    // 行内重命名：名称处直接编辑，「确定/取消」原位替掉「重命名/删除」
                    ImGui::SetNextItemWidth(std::max(80.0f, rowAvail - btnW - stl.ItemSpacing.x));
                    const bool enter = ImGui::InputText("##editname", &editBuf, ImGuiInputTextFlags_EnterReturnsTrue);
                    ImGui::SameLine(btnsX);
                    if (ImGui::SmallButton("确定") || enter) {
                        const std::string nn = normalizePlanName(app, editBuf);
                        if (nn != editFrom) { // 名字有变：记下，列表画完再执行（避免遍历中刷新列表）
                            s_op = 2;
                            s_opA = editFrom;
                            s_opB = nn;
                        }
                        editFrom.clear();
                        editBuf.clear();
                    }
                    ImGui::SameLine();
                    if (ImGui::SmallButton("取消")) { editFrom.clear(); editBuf.clear(); }
                } else if (delTarget == s) {
                    // 删除确认（不可恢复，必须二次确认；当前方案有未保存改动时文案里点明）
                    ImGui::AlignTextToFramePadding();
                    if (delTarget == app.currentSheet && app.dirty) {
                        ImGui::TextColored(uiColError(), "删除该方案？有未保存改动，不可恢复");
                    } else {
                        ImGui::TextColored(uiColError(), "删除该方案？不可恢复");
                    }
                    ImGui::SameLine(btnsX);
                    if (ImGui::SmallButton("确认删除")) {
                        s_op = 3;      // 按值记下要删的表名，列表画完再执行
                        s_opA = s;
                        delTarget.clear();
                    }
                    ImGui::SameLine();
                    if (ImGui::SmallButton("取消")) delTarget.clear();
                } else {
                    ImGui::AlignTextToFramePadding();
                    ImGui::TextUnformatted(d.c_str());
                    if (s == app.currentSheet) {
                        ImGui::SameLine();
                        ImGui::TextColored(uiColSuccess(), "（当前）");
                    }
                    ImGui::SameLine(btnsX); // 与其它行同一按钮列（卡片内右对齐）
                    // 新增：直接切到该方案对应的工作表（与顶栏「执行方案」下拉共用切换规则：
                    // 运行/保存/录制中拒绝；有未保存改动走三选一确认条；失败保留当前方案）
                    if (ImGui::SmallButton("切换")) {
                        if (sheetBusyNow(app)) {
                            app.status = "运行/保存/录制/F5 试运行中不能切换方案，请先停止";
                        } else if (s == app.currentSheet) {
                            app.status = "当前已是方案：" + sheetDisplayName(s);
                        } else {
                            app.pendingSheet = s;
                            if (!app.dirty && !app.editingBlock) {
                                std::string serr;
                                if (!uiTrySwitchSheet(app, s, serr))
                                    app.status = "切换失败：" + serr
                                               + "（该表可能不是任务表：需要「步骤ID/流程控制/动作类型/参数」等 8 列表头）";
                            } else {
                                app.showSheetSwitch = true; // 有未保存改动：弹三选一（与下拉一致）
                            }
                        }
                    }
                    ImGui::SameLine();
                    if (ImGui::SmallButton("重命名")) { editFrom = s; editBuf = d; delTarget.clear(); }
                    ImGui::SameLine();
                    if (ImGui::SmallButton("删除")) { delTarget = s; editFrom.clear(); }
                }
                ImGui::PopID();
            }
            ImGui::EndChild();
            ImGui::Separator();
            // 新建方案：名称不用写「任务_」（系统自动加）；留空 = 自动命名「任务_方案N」
            ImGui::TextDisabled("新建方案");
            static char newName[64] = "";
            ImGui::SetNextItemWidth(-108.0f);
            ImGui::InputTextWithHint("##newname", "方案名称（自动加「任务_」前缀；留空自动命名）",
                                     newName, sizeof(newName));
            ImGui::SameLine();
            if (ImGui::Button("添加方案", ImVec2(100, 0))) {
                if (app.currentSheet.empty()) {
                    app.status = "请先在「执行方案」下拉里选中一个方案，再添加";
                } else {
                    s_op = 1; // 记下，列表画完再执行
                    s_opA = normalizePlanName(app, newName);
                    newName[0] = 0;
                }
            }
            // ---- 列表绘制结束后统一执行操作 ----
            // 改名/删除/添加都会重建 app.sheetList（uiRefreshSheetList），不能在遍历列表时做；
            // 运行/保存/录制/F5 试运行期间一律拒绝（避免边跑边改工作簿）。
            if (s_op != 0) {
                const bool busy = sheetBusyNow(app);
                if (busy) {
                    s_op = 0;
                    s_opA.clear();
                    s_opB.clear();
                    app.status = "运行/保存/录制/F5 试运行中不能修改方案列表，请先停止";
                } else {
                    const int op = s_op;
                    const std::string a = s_opA, b = s_opB;
                    s_op = 0;
                    s_opA.clear();
                    s_opB.clear();
                    if (op == 1) { // 添加
                        std::string terr = ax::xlsxAddSheetFromTemplate(app.scriptPath, app.currentSheet, a);
                        if (terr.empty()) {
                            app.loadedMtime = fileMtime(app.scriptPath);
                            uiRefreshSheetList(app);
                            app.status = "已添加方案：" + sheetDisplayName(a) + "（可在下拉里切换）";
                        } else {
                            app.status = "添加方案失败：" + terr;
                        }
                    } else if (op == 2) { // 重命名
                        std::string terr = ax::xlsxRenameSheet(app.scriptPath, a, b);
                        if (terr.empty()) {
                            // 断点键跟着改名，否则该方案断点丢失
                            const std::string oldKey = sheetBpKey(app, a);
                            const std::string newKey = sheetBpKey(app, b);
                            auto it = app.sheetBreakpoints.find(oldKey);
                            if (it != app.sheetBreakpoints.end()) {
                                app.sheetBreakpoints[newKey] = it->second;
                                app.sheetBreakpoints.erase(it);
                            }
                            if (app.currentSheet == a) app.currentSheet = b;
                            if (uiPrefs().defaultSheet == a) {
                                uiPrefsMutable().defaultSheet = b;
                                saveUiPrefs();
                            }
                            app.loadedMtime = fileMtime(app.scriptPath);
                            uiRefreshSheetList(app);
                            app.status = "已重命名为：" + sheetDisplayName(b);
                        } else {
                            app.status = "重命名失败：" + terr;
                        }
                    } else if (op == 3) { // 删除
                        std::string terr = ax::xlsxDeleteSheet(app.scriptPath, a);
                        if (terr.empty()) {
                            app.sheetBreakpoints.erase(sheetBpKey(app, a));
                            if (uiPrefs().defaultSheet == a) {
                                uiPrefsMutable().defaultSheet.clear();
                                saveUiPrefs();
                            }
                            const bool wasCurrent = (app.currentSheet == a);
                            app.loadedMtime = fileMtime(app.scriptPath);
                            uiRefreshSheetList(app);
                            if (wasCurrent) {
                                // 先切到剩余方案：切换成功才丢弃当前内容；失败保留步骤/脏标记（可另存为）
                                app.currentSheet.clear();
                                if (!app.sheetList.empty()) {
                                    std::string serr;
                                    if (uiTrySwitchSheet(app, app.sheetList[0], serr)) {
                                        app.dirty = false; // 新表已加载 = 干净
                                        app.status = "已删除当前方案，已切换到：" + sheetDisplayName(app.sheetList[0]);
                                    } else {
                                        app.currentSheet = a; // 表已删：保存会报找不到表，但内容不丢
                                        app.status = "已删除方案，但切换到其它方案失败：" + serr + "（当前内容仍在，可另存为）";
                                    }
                                } else {
                                    app.sheetList.clear();
                                    app.steps.clear();
                                    app.sel = -1;
                                    app.selSet.clear();
                                    app.loadedSel = -2;
                                    app.form.clear();
                                    app.dirty = false;
                                    app.status = "已删除方案（工作簿里没有其它方案）";
                                }
                            } else {
                                app.status = "已删除方案：" + sheetDisplayName(a);
                            }
                        } else {
                            app.status = "删除失败：" + terr;
                        }
                    }
                }
            }
        }
    }
    ImGui::End();
    if (!open) app.showSheetManager = false;
}



// 审计修复：分栏宽度联合约束——左右栏之和不得超过窗口宽度-最小中栏宽（原中栏可能为负宽）
static constexpr float kMinCenterW = 240.0f;
// 审计修复2：分栏宽度分「用户期望宽度」与「本帧实际宽度」两套状态：
//  - s_wantLeftW/s_wantRightW 只在用户拖拽时更新（main.cpp 直接改 app.leftW/rightW）；
//  - app.leftW/rightW 写回本帧实际值，main.cpp 的分栏命中/拖拽按它定位（两者必须一致）。
// 窗口缩窄只压缩本帧宽度、不丢偏好，窗口放大后恢复用户拖拽的宽度（原每帧写回会把右栏永久改小）；
// 右栏下限 300：与 main.cpp 拖拽下限一致（原 clamp 可压到 0，既与拖拽下限矛盾造成回跳，
// 且 SetNextWindowSize 宽 0 在 ImGui 表示 auto-fit，右栏会跑到屏幕右缘外不可用）。
static float s_wantLeftW = -1.0f, s_wantRightW = -1.0f;
static float s_appliedLeftW = -1.0f, s_appliedRightW = -1.0f;
static void clampPanelWidths(UiApp& app) {
    // app 值偏离上一帧写回值 → main.cpp 拖拽刚改了宽度，记为新的用户偏好
    if (s_wantLeftW < 0.0f || app.leftW != s_appliedLeftW) s_wantLeftW = app.leftW;
    if (s_wantRightW < 0.0f || app.rightW != s_appliedRightW) s_wantRightW = app.rightW;
    // 完善：用户期望宽度同步到偏好内存（每帧只写内存不写盘；main.cpp 拖拽松手时落盘）
    // 注意同步的是 s_want（用户期望值）而非本帧实际宽度：窗口缩窄只压缩显示，不丢用户偏好
    uiPrefsMutable().leftW  = (int)std::lround(s_wantLeftW);
    uiPrefsMutable().rightW = (int)std::lround(s_wantRightW);
    float l = std::max(200.0f, s_wantLeftW); // 与 main.cpp 分栏拖拽下限一致
    float r = std::max(300.0f, s_wantRightW);
    const float dispW = ImGui::GetIO().DisplaySize.x;
    const float maxSide = std::max(0.0f, dispW - kMinCenterW);
    if (l + r > maxSide) {
        // 先压缩右栏，再压缩左栏，保证中栏 >= kMinCenterW（只影响本帧宽度，偏好值保留以便窗口放大恢复）
        r = std::max(300.0f, std::min(r, maxSide - l));
        if (l + r > maxSide)
            l = std::max(200.0f, maxSide - r);
    }
    app.leftW = l;
    app.rightW = r;
    s_appliedLeftW = l;
    s_appliedRightW = r;
}

static void drawLeft(UiApp& app) {
    float topH = uiTopBarHeight(), statusH = uiStatusBarHeight();
    ImGui::SetNextWindowPos(ImVec2(0, topH));
    ImGui::SetNextWindowSize(ImVec2(app.leftW, ImGui::GetIO().DisplaySize.y - topH - statusH));
    ImGui::Begin("##left", nullptr,
                 ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_NoResize | ImGuiWindowFlags_NoMove
                 | ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoBringToFrontOnFocus);
    ImGui::TextUnformatted("动作库");
    ImGui::SetNextItemWidth(-1);
    ImGui::InputTextWithHint("##search", "搜索动作（中文名）", &app.search);
    // 动作库文字跟随主题：普通动作=主题文字色；控制行与 break 同样用主题文字色（旧版用 CheckMark 强调色，
    // 在红/黄/绿等彩色主题或深色主题下会显示成彩色，与界面不协调）；反馈提取=主题灰
    ImVec4 ctrlCol  = ImGui::GetStyleColorVec4(ImGuiCol_Text);
    ImVec4 mutedCol = ImGui::GetStyle().Colors[ImGuiCol_TextDisabled];

    ImGui::BeginChild("##tree", ImVec2(0, 0), false, ImGuiWindowFlags_HorizontalScrollbar);
    // 动作库条目文字居中（Selectable 默认左对齐；只作用于本 child 内的动作行）
    ImGui::PushStyleVar(ImGuiStyleVar_SelectableTextAlign, ImVec2(0.5f, 0.5f));
    // 审计修复：过滤结果按搜索词缓存，搜索词未变时复用（原实现每帧遍历全部动作重建 filtered）
    static std::vector<const ActionDef*> filtered;
    static std::string filteredSearch;
    static bool filteredBuilt = false;
    if (!filteredBuilt || filteredSearch != app.search) {
        filtered.clear();
        for (const ActionDef& a : allActions())
            if (actionMatchesSearch(a, app.search)) // 08：匹配正式名 + 别名 + 分类（快捷键/调用块/OCR/识图…）
                filtered.push_back(&a);
        filteredSearch = app.search;
        filteredBuilt = true;
    }
    if (!app.search.empty()) {
        // 搜索：平铺结果
        if (filtered.empty())
            ImGui::TextDisabled("没有匹配的动作（可试别名：快捷键 / 调用块 / OCR / 识图，或分类名）");
        for (const ActionDef* a : filtered) {
            bool fb = a->feedbackOnly; // 仅供表达式引用，点击查看信息而非插入
            bool isCtrlLike = a->isCtrl || a->name == "break"; // break 是动作行，颜色与 loop 等控制行一致
            if (fb || isCtrlLike)
                ImGui::PushStyleColor(ImGuiCol_Text, fb ? mutedCol : ctrlCol);
            if (ImGui::Selectable(a->name.c_str(), false)) {
                if (fb) {
                    s_fbInfo = std::string("【") + a->name + "】\n" + a->doc + kFbNote;
                    ImGui::OpenPopup("反馈提取说明");
                } else {
                    insertStep(app, *a);
                }
            }
            if (fb || isCtrlLike) ImGui::PopStyleColor();
            if (fb) {
                if (ImGui::IsItemHovered()) longTooltip(a->doc);
            } else {
                if (!a->doc.empty() && ImGui::IsItemHovered()) longTooltip(a->doc);
                // 动作可拖拽到步骤列表创建
                if (ImGui::BeginDragDropSource()) {
                    ImGui::SetDragDropPayload("ACTION", a->name.c_str(), a->name.size() + 1);
                    ImGui::Text("插入：%s", a->name.c_str());
                    ImGui::EndDragDropSource();
                }
            }
        }
    } else {
        // 分类树：CollapsingHeader 自管展开状态；同名分类合并（注册表里分类可能被别的分类隔开）
        // 审计修复：分类列表按全量动作只构建一次（动作注册表静态不变），不再每帧 O(n²) 重建
        struct Cat { std::string name; std::vector<const ActionDef*> items; };
        static std::vector<Cat> cats;
        static bool catsBuilt = false;
        if (!catsBuilt) {
            for (const ActionDef* pa : filtered) {
                Cat* c = nullptr;
                for (auto& x : cats) if (x.name == pa->category) { c = &x; break; }
                if (!c) { cats.push_back({ pa->category, {} }); c = &cats.back(); }
                c->items.push_back(pa);
            }
            catsBuilt = true;
        }
        for (const Cat& c : cats) {
            // 「执行反馈」分类（30 个反馈提取项，点击只弹说明不插入）默认收起，避免左栏被长列表占满；
            // 其他分类保持默认展开；用户点击仍可展开/收起（首次状态由 ImGui 的 DefaultOpen 决定）。
            const ImGuiTreeNodeFlags catFlags = (c.name == "执行反馈")
                ? ImGuiTreeNodeFlags_None : ImGuiTreeNodeFlags_DefaultOpen;
            if (ImGui::CollapsingHeader(c.name.c_str(), catFlags)) {
                for (const ActionDef* a : c.items) {
                    bool fb = a->feedbackOnly; // 反馈提取类：灰显、点击弹说明、不可插入
                    bool isCtrlLike = a->isCtrl || a->name == "break"; // break 是动作行，颜色与 loop 等控制行一致
                    if (fb || isCtrlLike)
                        ImGui::PushStyleColor(ImGuiCol_Text, fb ? mutedCol : ctrlCol);
                    if (ImGui::Selectable(a->name.c_str(), false)) {
                        if (fb) {
                            s_fbInfo = std::string("【") + a->name + "】\n" + a->doc + kFbNote;
                            ImGui::OpenPopup("反馈提取说明");
                        } else {
                            insertStep(app, *a);
                        }
                    }
                    if (fb || isCtrlLike) ImGui::PopStyleColor();
                    if (fb) {
                        if (ImGui::IsItemHovered()) longTooltip(a->doc);
                    } else {
                        if (!a->doc.empty() && ImGui::IsItemHovered()) longTooltip(a->doc);
                        if (ImGui::BeginDragDropSource()) {
                            ImGui::SetDragDropPayload("ACTION", a->name.c_str(), a->name.size() + 1);
                            ImGui::Text("插入：%s", a->name.c_str());
                            ImGui::EndDragDropSource();
                        }
                    }
                }
            }
        }
    }
    ImGui::PopStyleVar(); // ImGuiStyleVar_SelectableTextAlign
    ImGui::EndChild();
    // 反馈提取说明弹窗（只读信息）
    if (ImGui::BeginPopupModal("反馈提取说明", nullptr, ImGuiWindowFlags_AlwaysAutoResize)) {
        ImGui::TextWrapped("%s", s_fbInfo.c_str());
        ImGui::Separator();
        if (ImGui::Button("关闭", ImVec2(120, 0))) ImGui::CloseCurrentPopup();
        ImGui::EndPopup();
    }
    ImGui::End();
}

// ================= 中栏：步骤列表 =================

// 作用域预计算：每行的 缩进深度 / 所在块栈 / 配对行号
// 【可回退】三件套各自独立：①缩进 ②色条 ③配对标注+联动高亮，删哪个都不影响其余
struct RowBlock {
    int depth = 0;
    std::vector<std::string> stack; // 当前所在块类型栈（"if"/"loop"，由外到内）
    int matchStart = -1;            // else/end/loopend → 块头行；块头 → 自身
    int matchEnd   = -1;            // if/loop → 对应 end/loopend 行
};
static std::vector<RowBlock> computeBlocks(UiApp& app) {
    std::vector<RowBlock> rb(curSteps(app).size());
    std::vector<std::pair<std::string, int>> st; // {类型, 行号}
    for (int i = 0; i < (int)curSteps(app).size(); ++i) {
        const std::string& c = curSteps(app)[i].ctrl;
        rb[i].depth = (int)st.size();
        for (auto& p : st) rb[i].stack.push_back(p.first);
        if (c == "if" || c == "loop") { st.push_back({ c, i }); }
        else if (c == "else") {
            if (!st.empty() && st.back().first == "if") rb[i].matchStart = st.back().second;
        } else if (c == "end") {
            // 审计修复：弹栈前校验栈顶类型（end 只能配对 if，原实现会让 end 误弹 loop，配对标注与 balanceError 矛盾）
            if (!st.empty() && st.back().first == "if") {
                rb[i].matchStart = st.back().second;
                rb[st.back().second].matchEnd = i;
                st.pop_back();
            }
        } else if (c == "loopend") {
            // 审计修复：loopend 只能配对 loop，类型不符按未闭合处理（状态栏 balanceError 会给出提示）
            if (!st.empty() && st.back().first == "loop") {
                rb[i].matchStart = st.back().second;
                rb[st.back().second].matchEnd = i;
                st.pop_back();
            }
        }
    }
    return rb;
}

// 审计修复：上移/下移是交换相邻两行，同步交换 selSet 中的索引（原实现只改 curSel，多选高亮/删除错位）
static void swapSelSetIndex(std::set<int>& s, int a, int b) {
    bool inA = s.count(a) != 0, inB = s.count(b) != 0;
    if (inA == inB) return; // 都在/都不在：交换后集合不变
    s.erase(a);
    s.erase(b);
    if (inA) s.insert(b);
    if (inB) s.insert(a);
}

// 审计修复2：块预览展开状态提升为文件级，删除块时同步清理（原为 drawCenter 内 static，删块后残留会让同名新块自动展开）
static std::set<std::string> s_expandedBlocks;

// 粘贴剪贴板步骤（Ctrl+V）：粘贴到选中行下方；空列表时从第 0 行开始。
// 原实现只放在「步骤列表非空」的快捷键块里，而空列表分支会提前 return → 空列表粘贴无效；
// 抽成函数后由非空/空两条路径共用。
static void pasteClipboard(UiApp& app) {
    if (s_clipboard.empty()) return;
    // 审计修复：块编辑界面拒绝粘贴含「调用宏块」的行（块不能嵌套）
    bool hasCallBlock = false;
    for (const UiStep& cs : s_clipboard) {
        if (!cs.ctrl.empty()) continue;
        const ActionDef* ca = findAction(cs.action);
        if (ca && isCallBlockAction(*ca)) { hasCallBlock = true; break; }
    }
    if (app.editingBlock && hasCallBlock) {
        app.status = "块不能嵌套：粘贴内容含「调用宏块」，已拒绝";
        return;
    }
    pushUndoSteps(app);
    int pos = curSel(app) + 1;
    if (!curSelSet(app).empty()) pos = *curSelSet(app).rbegin() + 1;
    if (pos < 0) pos = 0;
    if (pos > (int)curSteps(app).size()) pos = (int)curSteps(app).size();
    curSteps(app).insert(curSteps(app).begin() + pos, s_clipboard.begin(), s_clipboard.end());
    curSelSet(app).clear();
    for (int k = 0; k < (int)s_clipboard.size(); ++k) curSelSet(app).insert(pos + k);
    curSel(app) = pos;
    curLoadedSel(app) = -2; // 粘贴行内容全新：强制表单重载
    renumber(app);
    remapBreakpoints(app, [pos, n = (int)s_clipboard.size()](int r) { return r >= pos ? r + n : r; });
}

static void drawCenter(UiApp& app) {
    float topH = uiTopBarHeight(), statusH = uiStatusBarHeight();
    // 审计修复：中栏宽度保底 kMinCenterW（分栏联合约束由 clampPanelWidths 负责，这里兜底防负宽）
    float centerW = std::max(kMinCenterW, ImGui::GetIO().DisplaySize.x - app.leftW - app.rightW);
    ImGui::SetNextWindowPos(ImVec2(app.leftW, topH));
    ImGui::SetNextWindowSize(ImVec2(centerW,
                                    ImGui::GetIO().DisplaySize.y - topH - statusH));
    ImGui::Begin("##center", nullptr,
                 ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_NoResize | ImGuiWindowFlags_NoMove
                 | ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoBringToFrontOnFocus);
    // 分栏分隔不再绘制常驻灰条（旧版 5px 固定深灰条会盖住左右栏边缘内容且不跟主题）；
    // 拖拽仍可用：鼠标在分栏线右侧 6px（下一栏窗口左内边距空白区）时光标变左右箭头，
    // Win32 层处理；不取左侧热区，避免抢占左栏滚动条/中栏右边缘控件的点击。
    if (app.editingBlock)
        ImGui::TextColored(uiColGold(), "块「%s」· 独立编辑", app.curBlock.c_str());
    else
        ImGui::TextUnformatted("步骤列表");
    ImGui::SameLine();
    // 工具栏按钮：左对齐流式排列（不做固定右偏移——窗口窄时负偏移会把按钮推出窗口、被右栏遮挡）
    // 审计修复：上移/下移同步交换 selSet 索引；删除 blockMark 死代码判断
    if (ImGui::Button("上移") && curSel(app) > 0 && curSel(app) < (int)curSteps(app).size()) {
        pushUndoSteps(app);
        int r = curSel(app);
        std::swap(curSteps(app)[r], curSteps(app)[r - 1]);
        swapSelSetIndex(curSelSet(app), r, r - 1);
        remapBreakpoints(app, [r](int b) { return b == r ? r - 1 : (b == r - 1 ? r : b); });
        --curSel(app);
        curLoadedSel(app) = -2;
        renumber(app);
    }
    ImGui::SameLine();
    if (ImGui::Button("下移") && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size() - 1) {
        pushUndoSteps(app);
        int r = curSel(app);
        std::swap(curSteps(app)[r], curSteps(app)[r + 1]);
        swapSelSetIndex(curSelSet(app), r, r + 1);
        remapBreakpoints(app, [r](int b) { return b == r ? r + 1 : (b == r + 1 ? r : b); });
        ++curSel(app);
        curLoadedSel(app) = -2;
        renumber(app);
    }
    ImGui::SameLine();
    if (ImGui::Button("删除")) deleteSelection(app);
    ImGui::SameLine();
    {
        // 禁用/启用选中行（一键化；禁用仅供当前会话跳过执行，保存不覆盖 Excel）
        // 控制行（if/else/end/loop/loopend）也可禁用：if=分支体跳过、else=else体跳过、loop=整段跳过、
        // end/loopend 按结构正常弹帧；控制行 C 列不参与保存（Excel 保持原样）
        auto disEligible = [&](int i) {
            // 审计修复：删除 blockMark 死代码判断
            return i >= 0 && i < (int)curSteps(app).size();
        };
        bool anyDis = false, anyEn = false;
        for (int i : curSelSet(app))
            if (disEligible(i)) (curSteps(app)[i].disabled ? anyDis : anyEn) = true;
        if ((anyDis || anyEn) && ImGui::Button(anyDis ? "启用选中行" : "禁用选中行")) {
            pushUndoSteps(app, false, false); // 禁用不持久化，不算「未保存改动」
            bool target = !(anyDis && !anyEn);
            for (int i : curSelSet(app))
                if (disEligible(i)) {
                    UiStep& s = curSteps(app)[i];
                    if (target && !s.disabled) {
                        if (s.ctrl.empty()) s.origAction = s.action; // 普通行备份原动作；控制行 C 列恒空无需备份
                        s.disabled = true;
                    }
                    else if (!target && s.disabled) {
                        if (s.ctrl.empty()) {
                            if (s.origAction.empty()) {
                                // 表格里本来就是「无执行」的行：没有可恢复的原动作，保持禁用（改动作请在 Excel 里做）
                                app.status = "「" + s.id + "」来自表格的「无执行」，不能直接启用（请在 Excel 里改动作）";
                                continue;
                            }
                            s.action = s.origAction;
                        } else {
                            s.action.clear(); // 控制行 C 列恒空
                        }
                        s.origAction.clear();
                        s.disabled = false;
                    }
                }
            curLoadedSel(app) = -2; // 禁用/启用会恢复动作列，表单重载
        }
    }
    ImGui::SameLine();
    {
        // 断点只对主流程列表有效（块独立编辑界面内不支持）
        bool selOk = !app.editingBlock && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size();
        if (ImGui::Button("断点") && selOk) {
            if (app.breakpoints.count(curSel(app))) app.breakpoints.erase(curSel(app));
            else app.breakpoints.insert(curSel(app));
        }
        ImGui::SameLine();
    }
    // 单行试运行：后台线程只跑选中行一次（无延迟无循环）
    if (ImGui::Button("试运行") && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size())
        runSingleRow(app);
    if (ImGui::IsItemHovered())
        ImGui::SetTooltip("单行试运行（F5）：只执行选中行一次，跳过前/后延迟与循环；if 行评估条件、loop 行显示次数");
    ImGui::SameLine();
    ImGui::TextDisabled("Ctrl/Shift 多选 · C/V 粘贴 · Del 删除 · F9 断点 · F5 试运行");
    ImGui::Separator();

    if (curSteps(app).empty()) {
        ImGui::TextDisabled("还没有步骤：从左侧动作库点击或拖拽插入");
        // 空列表也要能用 Ctrl+V 粘贴已复制的步骤：本分支提前 return，走不到表格后的快捷键处理，
        // 所以在这里补一份（列表非空时由 drawCenter 末尾统一处理）
        if (ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
            && ImGui::GetIO().KeyCtrl && !ImGui::GetIO().WantTextInput
            && ImGui::IsKeyPressed(ImGuiKey_V, false))
            pasteClipboard(app);
        // 空列表也可接受动作拖入：整个内容区域（含空白处）都可放，插入到列表末尾（空列表即第 0 行）。
        // 原实现只给「还没有步骤」文字挂了 target，拖到文字以外区域会收不到 payload（表现为生成失败）。
        {
            const ImVec2 winPos = ImGui::GetWindowPos();
            const ImVec2 crMin = ImGui::GetWindowContentRegionMin();
            const ImVec2 crMax = ImGui::GetWindowContentRegionMax();
            const ImRect emptyDropRect(ImVec2(winPos.x + crMin.x, winPos.y + crMin.y),
                                       ImVec2(winPos.x + crMax.x, winPos.y + crMax.y));
            if (emptyDropRect.GetWidth() > 1.0f && emptyDropRect.GetHeight() > 1.0f
                && ImGui::BeginDragDropTargetCustom(emptyDropRect, ImGui::GetID("##empty_steps_drop"))) {
                if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("ACTION"))
                    insertActionAt(app, (const char*)pl->Data, (int)curSteps(app).size());
                if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("IMAGE"))
                    insertImageRow(app, (const char*)pl->Data, (int)curSteps(app).size());
                ImGui::EndDragDropTarget();
            }
        }
        ImGui::End();
        return;
    }

    std::vector<RowBlock> rb = computeBlocks(app);
    int maxDepth = 0;
    for (auto& b : rb) maxDepth = std::max(maxDepth, b.depth);

    // ③ 配对联动：选中块头/块尾 → 整块区间高亮
    int hlStart = -1, hlEnd = -1;
    if (curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size()) {
        const UiStep& s = curSteps(app)[curSel(app)];
        if (s.ctrl == "if" || s.ctrl == "loop") { hlStart = curSel(app); hlEnd = rb[curSel(app)].matchEnd; }
        else if (s.ctrl == "else" || s.ctrl == "end" || s.ctrl == "loopend") { hlStart = rb[curSel(app)].matchStart; hlEnd = curSel(app); }
    }

    // 块预览展开状态（调用宏块行右键单击切换；右键双击=进入独立编辑界面）；状态在文件级，删块时清理
    // 审计修复2：表格加横向滚动 + 冻结表头（中栏最窄 240 时固定列总宽约 686，原列被裁且无法滚动）
    if (ImGui::BeginTable("##steps_v3", 9,
                          ImGuiTableFlags_RowBg | ImGuiTableFlags_ScrollY | ImGuiTableFlags_ScrollX
                          | ImGuiTableFlags_Resizable | ImGuiTableFlags_SizingStretchProp)) {
        ImGui::TableSetupScrollFreeze(0, 1);
        // ② 色条列（宽度随最大嵌套深度）
        ImGui::TableSetupColumn("┃", ImGuiTableColumnFlags_WidthFixed,
                                maxDepth > 0 ? (float)(maxDepth * 9) : 6.0f);
        ImGui::TableSetupColumn("状态", ImGuiTableColumnFlags_WidthFixed, 40.0f);
        ImGui::TableSetupColumn("ID", ImGuiTableColumnFlags_WidthFixed, 90.0f);
        ImGui::TableSetupColumn("流程", ImGuiTableColumnFlags_WidthFixed, 120.0f);
        ImGui::TableSetupColumn("动作", ImGuiTableColumnFlags_WidthFixed, 130.0f);
        ImGui::TableSetupColumn("延迟", ImGuiTableColumnFlags_WidthFixed, 110.0f);
        ImGui::TableSetupColumn("循环", ImGuiTableColumnFlags_WidthFixed, 50.0f);
        ImGui::TableSetupColumn("备注", ImGuiTableColumnFlags_WidthFixed, 140.0f);
        ImGui::TableSetupColumn("参数摘要", ImGuiTableColumnFlags_WidthStretch);
        ImGui::TableHeadersRow();

        // 控制行配色：浅色主题自动换成深色版本（原亮蓝/亮紫在浅底上看不清）
        const ImVec4 ifCol   = uiColIf();
        const ImVec4 loopCol = uiColLoop();
        const ImVec4 ctrlCol = uiColCtrl();
        // 拖拽落点：循环内不动数据，出表后统一应用（避免迭代中改 vector）
        int pendTo = -1;
        std::vector<int> pendMoveIdx;
        std::string pendAction;
        int pendActionAt = -1;
        std::string pendImage; // 图片库拖入
        int pendImageAt = -1;
        // 最后一行底部的屏幕 Y（行循环结束后记录，EndTable 后用于空白区域 drop target）
        float stepsBlankTopY = 0.0f;
        // 右键双击进入块编辑：不能在表格循环中立即切换（curSteps 从主表变块内会让循环/rb 越界），
        // 记录块名，EndTable 后再应用
        std::string pendBlockEdit;

        for (int i = 0; i < (int)curSteps(app).size(); ++i) {
            UiStep& st = curSteps(app)[i];
            // 调用宏块动作 + 参数填了已存在的块名 → 金色块行（右键单击展开预览，右键双击进入编辑）
            std::string blkName;
            {
                const ActionDef* callA = findAction(st.action);
                // 兼容旧名「调用块」：老表格里动作列可能仍是旧名
                if (st.ctrl.empty() && callA
                    && (callA->name == "调用宏块" || callA->name == "调用块")) {
                    auto f = decompileParam(*callA, st.param);
                    auto it = f.find("block");
                    std::string cand = (it != f.end()) ? it->second : st.param;
                    if (!cand.empty() && app.blocks.count(cand)) blkName = cand;
                }
            }
            bool isBlockRef = !blkName.empty();
            bool blockExpanded = isBlockRef && s_expandedBlocks.count(blkName);

            ImGui::TableNextRow();
            // 行顶屏幕 Y：行末用它构造「整行」drop target 矩形（含行上下 padding）
            const float rowTopY = ImGui::GetCursorScreenPos().y;
            // 调用宏块金色行
            if (isBlockRef)
                ImGui::PushStyleColor(ImGuiCol_Text, uiColGold());
            // 禁用行整行灰显
            bool isDis = st.disabled;
            if (!isBlockRef && isDis)
                ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            // 运行模式：执行行高亮（类 UE 蓝图节点发光）
            if (app.execRow == i)
                ImGui::TableSetBgColor(ImGuiTableBgTarget_RowBg0, IM_COL32(80, 140, 220, 150));
            // 调用宏块金色底色
            else if (isBlockRef)
                ImGui::TableSetBgColor(ImGuiTableBgTarget_RowBg0, IM_COL32(90, 72, 30, 110));
            // 多选高亮
            else if (curSelSet(app).count(i))
                ImGui::TableSetBgColor(ImGuiTableBgTarget_RowBg0, IM_COL32(70, 110, 180, 60));
            // ③ 配对联动高亮
            else if (i >= hlStart && i <= hlEnd && hlStart >= 0)
                ImGui::TableSetBgColor(ImGuiTableBgTarget_RowBg0, IM_COL32(90, 130, 200, 55));

            // ② 色条：每层一块彩色竖线（if=蓝 loop=紫，越内层越深）
            ImGui::TableSetColumnIndex(0);
            for (size_t k = 0; k < rb[i].stack.size(); ++k) {
                ImVec4 c = rb[i].stack[k] == "if" ? ifCol : loopCol;
                float dark = 1.0f - 0.18f * (float)k;
                ImGui::TextColored(ImVec4(c.x * dark, c.y * dark, c.z * dark, 1.0f), "│");
                ImGui::SameLine(0.0f, 1.0f);
            }

            // 行级校验图标（必填缺失 / 格式非法 / 表达式非法 / 滚轮滑动 0 / 文件删除整文件夹未确认 / 图片素材缺失黄标）
            bool warn = false, err = false;
            std::string rowErr;
            const ActionDef* a = findAction(st.action);
            if (!st.disabled) {
                // 与右栏实时校验、加载后/保存前/运行前校验同一规则（validateRow）；
                // 每帧实时计算 → 编辑参数后行标立即变红；控制行同样参与（只查内联表达式）
                rowErr = validateRow(st);
                err = !rowErr.empty();
                if (a && !a->noParam && !a->isCtrl) {
                    auto f = decompileParam(*a, st.param);
                    for (auto& p : a->params) {
                        auto it = f.find(p.key);
                        bool empty = (it == f.end() || it->second.empty());
                        if (p.key == "wheel" && !empty && it->second == "0") warn = true;
                    }
                // 文件删除：名称/类型为空 = 删整个文件夹，需勾选确认（设置「删除文件前二次确认」关闭时免确认）
                if (a->name == "文件删除" && f["spec"].empty()
                    && !uiPrefs().deleteSkipConfirm && !ackDeleteValid(st, f["path"]))
                    warn = true;
                // 图片素材缺失黄标（按引擎查找顺序：配置图片目录 / exe目录 / exe目录\image）
                if (a->name == "图片识别" && !f["image"].empty()) {
                    std::string cur;
                    for (char ch : f["image"] + "|") {
                        if (ch == '|') {
                            if (!cur.empty() && imageResolvePath(cur).empty()) { warn = true; break; }
                            cur.clear();
                        } else cur += ch;
                    }
                }
                }
            }
            ImGui::TableSetColumnIndex(1);
            {
                bool isBp = !app.editingBlock && app.breakpoints.count(i);
                ImVec4 col(0.6f, 0.6f, 0.6f, 1);
                const char* mark = " ";
                if (isBlockRef) { mark = "▌"; col = uiColGold(); }
                else if (err) { mark = "!"; col = uiColError(); }
                else if (warn) { mark = "~"; col = uiColWarn(); }
                else if (app.execRow == i) { mark = "▶"; col = uiColSuccess(); }
                else if (isBp) { mark = "●"; col = uiColError(); }
                else if (isDis) { mark = "×"; }
                ImGui::TextColored(col, "%s", mark);
                if (isBlockRef && ImGui::IsItemHovered())
                    ImGui::SetTooltip("调用宏块「%s」：右键单击展开/收起内容预览；右键双击进入块独立编辑", blkName.c_str());
                if (err && ImGui::IsItemHovered())
                    ImGui::SetTooltip("%s", rowErr.c_str());
                if (isBp && ImGui::IsItemHovered())
                    ImGui::SetTooltip("断点：调试运行在此行执行前暂停（F9 或工具栏「断点」切换）");
                if (warn && ImGui::IsItemHovered()) {
                    if (a && a->name == "图片识别") ImGui::SetTooltip("图片素材缺失：已查 配置图片目录 / exe目录 / exe目录\\image，运行时会报错跳过");
                    else ImGui::SetTooltip("该行有需注意的配置（滚轮滑动 0 / 文件删除整文件夹未确认等）");
                }
            }
            // ① 缩进：ID 前按深度加空格（if/loop 子行缩进，else 对齐 if）
            ImGui::TableSetColumnIndex(2);
            {
                std::string pad((size_t)(rb[i].depth * 2), ' ');
                std::string label = pad + st.id;
                if (ImGui::Selectable(label.c_str(), curSel(app) == i, ImGuiSelectableFlags_SpanAllColumns)) {
                    // Ctrl 追加/取消，Shift 范围，单击重置
                    bool ctrl = ImGui::GetIO().KeyCtrl;
                    bool shift = ImGui::GetIO().KeyShift;
                    if (shift && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size()) {
                        int a2 = std::min(curSel(app), i), b2 = std::max(curSel(app), i);
                        curSelSet(app).clear();
                        for (int k = a2; k <= b2; ++k) curSelSet(app).insert(k);
                    } else if (ctrl) {
                        if (curSelSet(app).count(i)) curSelSet(app).erase(i);
                        else curSelSet(app).insert(i);
                    } else {
                        curSelSet(app).clear();
                        curSelSet(app).insert(i);
                    }
                    curSel(app) = i;
                }
                // 调用宏块行：右键双击=进入块独立编辑；右键单击=展开/收起内容预览
                // ① IsMouseDoubleClicked 是全局鼠标状态（不绑定具体行），必须再判 IsItemHovered：
                //    否则任意位置右键双击都会让本帧所有宏块行同时进入块编辑，curSteps 反复切换 → 越界崩溃
                // ② 进入块编辑会切换 curSteps（主表→块内），不能在本帧循环/表格渲染中发生 → 记录后延迟应用
                if (isBlockRef && !app.editingBlock
                    && ImGui::IsItemHovered() && ImGui::IsMouseDoubleClicked(ImGuiMouseButton_Right)) {
                    pendBlockEdit = blkName;
                } else if (isBlockRef && ImGui::IsItemClicked(ImGuiMouseButton_Right)) {
                    if (blockExpanded) s_expandedBlocks.erase(blkName);
                    else s_expandedBlocks.insert(blkName);
                }
                // 拖拽排序：整行可拖；payload 携带"按下时的移动集合快照"（拖拽期间
                // selSet 会被单击重置，快照保证移动集合固定、不会错位丢数据）
                if (ImGui::BeginDragDropSource(ImGuiDragDropFlags_None)) {
                    std::vector<int> moveIdx;
                    if (curSelSet(app).count(i) && curSelSet(app).size() > 1)
                        moveIdx.assign(curSelSet(app).begin(), curSelSet(app).end());
                    else
                        moveIdx.push_back(i);
                    ImGui::SetDragDropPayload("STEPMOVE", moveIdx.data(),
                                              (int)(sizeof(int) * moveIdx.size()));
                    ImGui::Text("移动 %s（共 %d 行）", st.id.c_str(), (int)moveIdx.size());
                    ImGui::EndDragDropSource();
                }
                // 行内 Selectable 的 drop target：覆盖 ID 列文字区（SpanAllColumns 已把命中宽度扩到整行）；
                // 行内空白/行上下 padding 由本行末尾的 custom target 兜底。
                if (ImGui::BeginDragDropTarget()) {
                    if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("ACTION")) {
                        pendAction = (const char*)pl->Data;
                        pendActionAt = i;
                    }
                    if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("IMAGE")) {
                        pendImage = (const char*)pl->Data;
                        pendImageAt = i;
                    }
                    if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("STEPMOVE")) {
                        int n = pl->DataSize / (int)sizeof(int);
                        if (n > 0) {
                            pendMoveIdx.assign((const int*)pl->Data, (const int*)pl->Data + n);
                            pendTo = i;
                        }
                    }
                    ImGui::EndDragDropTarget();
                }
            }
            // ③ 配对标注：end/loopend 显示配对块头；break 虽是动作行，但流程列显示、颜色与 loop 一致
            ImGui::TableSetColumnIndex(3);
            if (!st.ctrl.empty() || st.action == "break") {
                if (st.action == "break")
                    ImGui::TextColored(loopCol, "%s", st.action.c_str());
                else if (st.ctrl == "end" && rb[i].matchStart >= 0)
                    ImGui::TextColored(ctrlCol, "end ← if %s", curSteps(app)[rb[i].matchStart].id.c_str());
                else if (st.ctrl == "loopend" && rb[i].matchStart >= 0)
                    ImGui::TextColored(ctrlCol, "loopend ← %s", curSteps(app)[rb[i].matchStart].id.c_str());
                else
                    ImGui::TextColored(ctrlCol, "%s", st.ctrl.c_str());
            }
            ImGui::TableSetColumnIndex(4);
            // break 行已在流程列显示（与 loop 同色），动作列不重复显示
            ImGui::TextUnformatted((st.ctrl.empty() && st.action != "break") ? st.action.c_str() : "");
            // 延迟列：紧挨动作，格式 前1s·后2s
            ImGui::TableSetColumnIndex(5);
            {
                std::string d;
                if (!st.pre.empty() || !st.post.empty())
                    d = (!st.pre.empty() ? ("前" + st.pre + "s") : "") + "·"
                      + (!st.post.empty() ? ("后" + st.post + "s") : "");
                if (d.empty()) ImGui::TextDisabled("—");
                else ImGui::TextUnformatted(d.c_str());
            }
            // 循环列：本行内联循环次数（>1 才显示）
            ImGui::TableSetColumnIndex(6);
            {
                int n = ax::ParamParser::toInt(st.loop, 0);
                if (n > 1) ImGui::Text("×%d", n);
            }
            // 备注列
            ImGui::TableSetColumnIndex(7);
            if (!st.remark.empty()) ImGui::TextUnformatted(st.remark.c_str());
            // 参数摘要（stretch，永远最后一列：空余空间都在这，其他列不会被打散）
            ImGui::TableSetColumnIndex(8);
            if (a && !a->noParam && !a->isCtrl) {
                std::string sum = renderSummary(*a, decompileParam(*a, st.param));
                if (sum.empty()) ImGui::TextDisabled("（默认参数）");
                else ImGui::TextUnformatted(sum.c_str());
            } else if (!st.ctrl.empty()) {
                ImGui::TextDisabled("%s", st.param.empty() ? "" : st.param.c_str());
            }
            if (isBlockRef || isDis) ImGui::PopStyleColor(); // 调用宏块金/禁用灰显结束
            // 调用宏块行展开：只读预览块内容（金色淡底、缩进；编辑用右键双击进独立界面）
            if (blockExpanded && app.blocks.count(blkName)) {
                const auto& blk = app.blocks.at(blkName);
                ImGui::PushStyleColor(ImGuiCol_Text, uiColGold());
                for (const auto& bs : blk) {
                    ImGui::TableNextRow();
                    ImGui::TableSetBgColor(ImGuiTableBgTarget_RowBg0, IM_COL32(70, 58, 26, 70));
                    ImGui::TableSetColumnIndex(0);
                    ImGui::TextUnformatted("│");
                    ImGui::TableSetColumnIndex(1);
                    ImGui::TextUnformatted(" ");
                    ImGui::TableSetColumnIndex(2);
                    ImGui::TextUnformatted(("    " + bs.id).c_str());
                    ImGui::TableSetColumnIndex(3);
                    if (!bs.ctrl.empty()) ImGui::TextUnformatted(bs.ctrl.c_str());
                    ImGui::TableSetColumnIndex(4);
                    ImGui::TextUnformatted(bs.ctrl.empty() ? bs.action.c_str() : "");
                    ImGui::TableSetColumnIndex(5);
                    if (!bs.pre.empty() || !bs.post.empty())
                        ImGui::TextUnformatted(("前" + bs.pre + "s·后" + bs.post + "s").c_str());
                    ImGui::TableSetColumnIndex(6);
                    if (!bs.loop.empty() && bs.loop != "1") ImGui::TextUnformatted(bs.loop.c_str());
                    ImGui::TableSetColumnIndex(7);
                    if (!bs.remark.empty()) ImGui::TextUnformatted(bs.remark.c_str());
                    ImGui::TableSetColumnIndex(8);
                    {
                        const ActionDef* ba = findAction(bs.action);
                        if (ba && !ba->noParam && !ba->isCtrl) {
                            std::string sum = renderSummary(*ba, decompileParam(*ba, bs.param));
                            if (!sum.empty()) ImGui::TextUnformatted(sum.c_str());
                        }
                    }
                }
                ImGui::PopStyleColor();
            }
            // 行末整行 drop target：覆盖本行所有列与行内空白（含行上下 padding）。
            // 在表格内注册 custom target 会被当前列（参数摘要）的 ClipRect 裁剪，
            // 所以先临时把 ClipRect 放宽到表格可见区，注册后再恢复。
            {
                ImGuiTable* rowTbl = ImGui::GetCurrentTable();
                if (rowTbl) {
                    const float rowBottomY = ImGui::GetCursorScreenPos().y + ImGui::GetStyle().CellPadding.y;
                    const ImVec2 tblPos = ImGui::GetWindowPos(); // 当前窗口 = 表格 InnerWindow（局部 rect 需加其屏幕位置）
                    const ImRect rowRect(ImVec2(tblPos.x + rowTbl->OuterRect.Min.x, rowTopY),
                                         ImVec2(tblPos.x + rowTbl->OuterRect.Max.x, rowBottomY));
                ImGui::PushClipRect(
                    ImVec2(tblPos.x + rowTbl->InnerClipRect.Min.x, tblPos.y + rowTbl->InnerClipRect.Min.y),
                    ImVec2(tblPos.x + rowTbl->InnerClipRect.Max.x, tblPos.y + rowTbl->InnerClipRect.Max.y), false);
                    ImGui::PushID(i);
                    if (ImGui::BeginDragDropTargetCustom(rowRect, ImGui::GetID("##row_drop"))) {
                        if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("ACTION")) {
                            pendAction = (const char*)pl->Data;
                            pendActionAt = i;
                        }
                        if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("IMAGE")) {
                            pendImage = (const char*)pl->Data;
                            pendImageAt = i;
                        }
                        if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("STEPMOVE")) {
                            int n = pl->DataSize / (int)sizeof(int);
                            if (n > 0) {
                                pendMoveIdx.assign((const int*)pl->Data, (const int*)pl->Data + n);
                                pendTo = i;
                            }
                        }
                        ImGui::EndDragDropTarget();
                    }
                    ImGui::PopID();
                    ImGui::PopClipRect();
                }
            }
        }
        // 记录最后一行底部的屏幕 Y（空白区域 target 统一在 EndTable 之后注册）。
        // 不能在表格内注册空白 custom target：表格内有 ScrollY 时当前窗口是 InnerWindow，
        // 其 ClipRect 停在最后一列（参数摘要）→ hover 判定被列裁剪，只有参数摘要列下方空白能命中。
        stepsBlankTopY = ImGui::GetCursorScreenPos().y;
        ImGui::EndTable();
        // 最后一行下方整片空白（表格内剩余空白 + 表格外窗口空白）统一接受拖放：插入到列表末尾。
        // 在 EndTable 之后（当前窗口 = 父窗口 ##center）注册 custom target：父窗口 ClipRect 覆盖整栏，
        // 不会像表格内 InnerWindow 那样被“当前列”的 ClipRect 裁掉，所有列下方空白都能命中。
        {
            const ImVec2 winPos = ImGui::GetWindowPos();
            const ImVec2 crMin = ImGui::GetWindowContentRegionMin();
            const ImVec2 crMax = ImGui::GetWindowContentRegionMax();
            const float top = std::max(stepsBlankTopY, winPos.y + crMin.y);
            const ImRect blankRect(ImVec2(winPos.x + crMin.x, top),
                                   ImVec2(winPos.x + crMax.x, winPos.y + crMax.y));
            if (blankRect.GetWidth() > 1.0f && blankRect.GetHeight() > 1.0f
                && ImGui::BeginDragDropTargetCustom(blankRect, ImGui::GetID("##steps_blank_drop"))) {
                if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("ACTION")) {
                    pendAction = (const char*)pl->Data;
                    pendActionAt = (int)curSteps(app).size();
                }
                if (const ImGuiPayload* pl = ImGui::AcceptDragDropPayload("IMAGE")) {
                    pendImage = (const char*)pl->Data;
                    pendImageAt = (int)curSteps(app).size();
                }
                ImGui::EndDragDropTarget();
            }
        }
        if (!pendMoveIdx.empty()) moveSelectionByIdx(app, pendMoveIdx, pendTo);
        else if (!pendAction.empty()) insertActionAt(app, pendAction, pendActionAt);
        else if (!pendImage.empty()) insertImageRow(app, pendImage, pendImageAt);
        // 右键双击进入块编辑：主表循环/表格渲染已结束，此时切换 curSteps 才安全
        if (!pendBlockEdit.empty()) {
            app.editingBlock = true;
            app.curBlock = pendBlockEdit;
            app.blockSel = app.blocks[pendBlockEdit].empty() ? -1 : 0; // 块内索引从 0 起（勿沿用主表行号）
            app.blockSelSet.clear();
            if (app.blockSel >= 0) app.blockSelSet.insert(app.blockSel);
            app.loadedSel = -2;      // 两个表单缓存都失效：防止块表单串行覆盖主表行参数
            app.blockLoadedSel = -2;
        }
    }
    // 键盘操作（步骤列表聚焦时；输入框聚焦由 WantTextInput 拦截）
    if (ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && ImGui::GetIO().KeyCtrl && !ImGui::GetIO().WantTextInput) {
        // Ctrl+C 复制选中行（无多选则当前行）
        if (ImGui::IsKeyPressed(ImGuiKey_C, false)) {
            s_clipboard.clear();
            std::vector<int> idx(curSelSet(app).begin(), curSelSet(app).end());
            if (idx.empty() && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size())
                idx.push_back(curSel(app));
            for (int i : idx)
                if (i >= 0 && i < (int)curSteps(app).size())
                    s_clipboard.push_back(curSteps(app)[i]);
        }
        // Ctrl+V 粘贴到选中行下方（块结构原样带入，ID 自动重编）
        if (ImGui::IsKeyPressed(ImGuiKey_V, false) && !s_clipboard.empty()) {
            // 审计修复：块编辑界面拒绝粘贴含「调用宏块」的行（块不能嵌套）
            bool hasCallBlock = false;
            for (const UiStep& cs : s_clipboard) {
                if (!cs.ctrl.empty()) continue;
                const ActionDef* ca = findAction(cs.action);
                if (ca && isCallBlockAction(*ca)) { hasCallBlock = true; break; }
            }
            if (app.editingBlock && hasCallBlock) {
                app.status = "块不能嵌套：粘贴内容含「调用宏块」，已拒绝";
            } else {
                // 粘贴前消除 ID 冲突：副本沿用原 ID 会让 renumber 的旧ID映射被后出现者覆盖，
                // 使原行/副本的 goto 目标悄悄改指。用剪贴板副本处理（不改静态剪贴板内容），
                // 冲突副本给临时唯一 ID（避开参数分隔符），并同步改写副本内部互相引用的 goto。
                std::vector<UiStep> toPaste = s_clipboard;
                for (auto& cs : toPaste) cs.ackFolderDelPath.clear(); // 危险操作确认不随复制/粘贴继承
                std::map<std::string, std::string> idMap;
                {
                    std::set<std::string> used;
                    for (auto& s : curSteps(app)) used.insert(s.id);
                    const char div = ax::g_cfg.division ? ax::g_cfg.division : '_';
                    auto makeTmp = [div](int n) {
                        // 依次尝试前缀字母，保证临时 ID 不含参数分隔符（否则 goto 目标段会被拆开）
                        for (char c : std::string("ZXQWVYT")) {
                            if (c == div) continue;
                            std::string t = std::string(1, c) + std::to_string(n);
                            bool bad = false;
                            for (char ch : t) if (ch == div) { bad = true; break; }
                            if (!bad) return t;
                        }
                        return std::string("TMP") + std::to_string(n);
                    };
                    int k = 1;
                    for (auto& cs : toPaste) {
                        if (cs.id.empty() || !used.count(cs.id)) { used.insert(cs.id); continue; }
                        std::string tmp;
                        do { tmp = makeTmp(k++); } while (used.count(tmp));
                        idMap[cs.id] = tmp;
                        cs.id = tmp;
                        used.insert(tmp);
                    }
                }
                if (!idMap.empty()) {
                    for (auto& cs : toPaste) {
                        if (!cs.ctrl.empty() || (cs.action != "跳转" && cs.action != "goto")) continue;
                        if (cs.param.empty() || cs.param[0] == '"') continue;
                        const std::string t = gotoTargetOf(cs.param);
                        auto it = idMap.find(t);
                        if (it != idMap.end()) cs.param = it->second + cs.param.substr(t.size());
                    }
                }
                pushUndoSteps(app);
                int pos = curSel(app) + 1;
                if (!curSelSet(app).empty()) pos = *curSelSet(app).rbegin() + 1;
                if (pos < 0 || pos > (int)curSteps(app).size()) pos = (int)curSteps(app).size();
                curSteps(app).insert(curSteps(app).begin() + pos, toPaste.begin(), toPaste.end());
                curSelSet(app).clear();
                for (int k = 0; k < (int)toPaste.size(); ++k) curSelSet(app).insert(pos + k);
                curSel(app) = pos;
                curLoadedSel(app) = -2; // 粘贴行内容全新：强制表单重载
                renumber(app);
                remapBreakpoints(app, [pos, n = (int)toPaste.size()](int r) { return r >= pos ? r + n : r; });
            }
        }
    }
    // Delete 键删除选中集合
    if (curSel(app) >= 0 && ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && ImGui::IsKeyPressed(ImGuiKey_Delete, false))
        deleteSelection(app);
    // F9 断点切换（调试；仅主流程列表）
    if (!app.editingBlock && curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size()
        && ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && !ImGui::GetIO().WantTextInput
        && ImGui::IsKeyPressed(ImGuiKey_F9, false)) {
        if (app.breakpoints.count(curSel(app))) app.breakpoints.erase(curSel(app));
        else app.breakpoints.insert(curSel(app));
    }
    // F5 单行试运行
    if (curSel(app) >= 0 && curSel(app) < (int)curSteps(app).size()
        && ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && !ImGui::GetIO().WantTextInput
        && ImGui::IsKeyPressed(ImGuiKey_F5, false)) {
        runSingleRow(app);
    }
    // Ctrl+Z 撤销（20 步，结构操作）
    if (ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && ImGui::GetIO().KeyCtrl && !ImGui::GetIO().WantTextInput
        && ImGui::IsKeyPressed(ImGuiKey_Z, false))
        popUndoSteps(app);
    ImGui::End();
}

// ================= 右栏：参数检查器 =================

// 枚举下拉（返回值无人使用，改为 void）
static void enumCombo(const EnumDef& e, const std::string& label, std::string& v) {
    std::string preview = v.empty() ? "（留空=默认）" : v;
    for (auto& o : e.options)
        if (o.value == v) { preview = o.label + (o.isDefault ? "（默认）" : ""); break; }
    if (ImGui::BeginCombo(label.c_str(), preview.c_str())) {
        if (ImGui::Selectable("（留空=默认）", v.empty())) v.clear();
        for (auto& o : e.options) {
            std::string lbl = o.label + (o.isDefault ? "（默认）" : "");
            if (ImGui::Selectable(lbl.c_str(), o.value == v)) v = o.value;
        }
        ImGui::EndCombo();
    }
}

// 悬停预览状态：本帧 XY/Rect 框被悬停时置位，drawAll 末尾刷给屏幕浮层
static OverlayHint g_ovHint;
// 屏幕拾取：点 ⊕ 后等待 pickPoll 结果写入的字段键
static std::string g_pickKey;

// 审计修复2：结构变动（插入/删除/移动/撤销/录制插入）时直接取消未完成的屏幕拾取，
// 不再只依赖内容快照——"删除目标行且原下一行整行相同"时快照会误判为同一行（L2）。
static void cancelPendingPick(UiApp& app, const char* why) {
    if (g_pickKey.empty()) return;
    g_pickKey.clear();
    if (why && *why) app.status = why;
}
// 审计修复：拾取开始时记录目标行归属（容器/块名/行号/整行内容快照），结果应用前校验仍是同一行（报告 S 级 #2）
static bool g_pickWasBlock = false;
static std::string g_pickBlockName;
static int g_pickRow = -1;
static UiStep g_pickStep;
// 审计修复2：参数串按段做「浮点等价」比较——beginPick 快照可能记录 ".5"，完成帧已被
// normalizeFloatText 规范成 "0.5"，严格字符串比较会把正常拾取误判为"目标行已变化"而丢弃（L1）。
static bool sameParamContent(const std::string& a, const std::string& b) {
    if (a == b) return true;
    auto segsA = ax::ParamParser::split(a);
    auto segsB = ax::ParamParser::split(b);
    if (segsA.size() != segsB.size()) return false;
    for (size_t i = 0; i < segsA.size(); ++i) {
        if (segsA[i] == segsB[i]) continue;
        // 浮点文本规范化等价：".5" ≡ "0.5"、"-." ≡ "-0."（与 normalizeFloatText 同一规则）
        auto norm = [](std::string s) {
            if (!s.empty() && s[0] == '.') s.insert(0, "0");
            else if (s.size() >= 2 && s[0] == '-' && s[1] == '.') s.insert(1, "0");
            return s;
        };
        if (norm(segsA[i]) == norm(segsB[i])) continue;
        // 数值等价（"1" ≡ "1.0"）：两段都必须整段是数字，普通文本不做等价
        size_t pa = 0, pb = 0;
        try {
            double va = std::stod(segsA[i], &pa);
            double vb = std::stod(segsB[i], &pb);
            if (pa == segsA[i].size() && pb == segsB[i].size() && va == vb) continue;
        } catch (...) {
        }
        return false;
    }
    return true;
}
// 两步骤内容是否一致（拾取归属校验用；覆盖所有会被 renumber/编辑改动的字段）
static bool sameStepContent(const UiStep& a, const UiStep& b) {
    return a.id == b.id && a.ctrl == b.ctrl && a.action == b.action
        && a.pre == b.pre && a.post == b.post && a.loop == b.loop
        && a.remark == b.remark && sameParamContent(a.param, b.param)
        && a.disabled == b.disabled && a.origAction == b.origAction;
}
// 当前右栏选中行上下文：drawRight 每帧写入，⊕ 拾取开始时取快照
static struct PickCtx {
    bool valid = false;
    bool wasBlock = false;
    std::string blockName;
    int row = -1;
    UiStep step;
} g_pickCtx;

// 开始屏幕拾取：记录目标行归属后再进入拾取模式
static void beginPick(const std::string& key, PickMode mode) {
    g_pickKey = key;
    g_pickWasBlock = g_pickCtx.wasBlock;
    g_pickBlockName = g_pickCtx.blockName;
    g_pickRow = g_pickCtx.row;
    g_pickStep = g_pickCtx.step;
    pickStart(mode);
}

// ---- 表达式补全（试做模块，可整体砍）：输入 '{' 弹出补全列表 ----
static const struct { const char* ins; const char* label; } kCompOps[] = {
    { "1:", "1: 算术求值（四则/比较）" },
    { "2:", "2: 字符串拼接（反馈代入）" },
    { "0:", "0: 正则提取（从反馈文本匹配）" },
};
static const struct { const char* ins; const char* label; } kCompFeed[] = {
    { "{1:文本反馈布尔}", "文本反馈布尔（找到=1）" },
    { "{1:文本反馈数量}", "文本反馈数量" },
    { "{2:文本反馈文本}", "文本反馈文本" },
    { "{2:文本反馈位置}", "文本反馈位置（X960Y1650）" },
    { "{1:文件反馈布尔}", "文件反馈布尔" },
    { "{1:文件反馈数量}", "文件反馈数量" },
    { "{2:文件反馈路径}", "文件反馈路径" },
    { "{1:图片反馈数量}", "图片反馈数量" },
};

// 在 InputText/InputTextMultiline 之后立刻调用：
// 输入框仍激活且内容以 '{' 结尾 → 弹补全；点击条目插入（关键词条目直接补完整表达式）
// 注意：
// ① OpenPopup 前查 IsPopupOpen，防止 OpenPopupStack 累积重复项（同帧多次渲染弹窗 → ID 冲突）
// ② 关闭条件用「文本不再以 '{' 结尾」，不能用 IsItemActive——点击弹窗条目会抢走输入框激活态，
//    若按激活态关闭，点击条目那帧弹窗先关、条目根本不渲染 → 点了没反应
// ③ 点击弹窗外部由 ImGui 自动关弹窗，无需处理
static void exprCompletionFor(std::string& v) {
    bool endsBrace = !v.empty() && v.back() == '{';
    bool want = ImGui::IsItemActive() && endsBrace;
    if (want && !ImGui::IsPopupOpen("##exprcomplete"))
        ImGui::OpenPopup("##exprcomplete");
    if (ImGui::BeginPopup("##exprcomplete")) {
        if (!endsBrace) {
            ImGui::CloseCurrentPopup(); // 文本不再以 '{' 结尾 → 立即关闭
        } else {
            ImGui::TextDisabled("表达式补全（点击插入）");
            bool apply = false;
            std::string ins;
            // 全部条目标号 PushID：即使与窗口内其他同名控件（如试算器的反馈引用按钮）同标签也绝不冲突
            for (int i = 0; i < (int)IM_ARRAYSIZE(kCompOps); ++i) {
                ImGui::PushID(2000 + i);
                if (ImGui::Selectable(kCompOps[i].label)) { ins = kCompOps[i].ins; apply = true; }
                ImGui::PopID();
            }
            ImGui::Separator();
            for (int i = 0; i < (int)IM_ARRAYSIZE(kCompFeed); ++i) {
                ImGui::PushID(3000 + i);
                if (ImGui::Selectable(kCompFeed[i].label)) { ins = kCompFeed[i].ins; apply = true; }
                ImGui::PopID();
            }
            if (apply) {
                if (ins[0] == '{') v.pop_back(); // 替换掉刚输入的 '{'
                v += ins;
                ImGui::CloseCurrentPopup();
            }
        }
        ImGui::EndPopup();
    }
}

// 浮点文本规范化：".1" → "0.1"、"-." → "-0"；空串/非浮点开头不动。
// 只在输入框失焦后调用（激活中改 string 会与 ImGui 编辑状态打架，补全被回滚）。
static void normalizeFloatText(std::string& v) {
    if (v.empty()) return;
    if (v[0] == '.') v.insert(0, "0");
    else if (v.size() >= 2 && v[0] == '-' && v[1] == '.') v.insert(1, "0");
}

// ================= 参数检查器：两列表单排版 =================
// 左标签列固定 120px（灰字左对齐、必填前置红 *、hover 显示提示），右控件从该列右边缘开始占满剩余。
// 左对齐（阶段 35 调整）：窄栏下右对齐会让标签紧贴控件列、与输入框占位文字视觉重叠 → 标签统一从行首缩进起画。
// 超长标签按像素宽度 UTF-8 安全截断（完整文字在 tooltip），窄栏（右栏最小 300）不横向溢出。
static constexpr float kFormLabelW   = 120.0f; // 左标签列宽
static constexpr float kFormLabelGap = 14.0f;  // 标签右边缘与控件起点的间距（比旧版 8px 留更多空隙）
static constexpr float kFormLabelIndent = 4.0f; // 标签左对齐缩进
static constexpr float kFormRowGap   = 2.0f;   // 参数行尾额外空隙（统一行距）

// UTF-8 安全按像素宽度截断（超宽时保留前缀 + …）
static std::string fitTextWidth(const std::string& s, float maxW) {
    if (maxW <= 0.0f) return std::string();
    if (ImGui::CalcTextSize(s.c_str()).x <= maxW) return s;
    const std::string ell = "…";
    std::string best;
    size_t i = 0;
    while (i < s.size()) {
        const unsigned char c = (unsigned char)s[i];
        size_t len = (c < 0x80) ? 1 : ((c >> 5) == 0x6) ? 2 : ((c >> 4) == 0xE) ? 3 : ((c >> 3) == 0x1E) ? 4 : 1;
        if (i + len > s.size()) len = 1;
        const std::string cand = s.substr(0, i + len);
        if (ImGui::CalcTextSize((cand + ell).c_str()).x > maxW) break;
        best = cand;
        i += len;
    }
    return best.empty() ? ell : best + ell;
}

// 左标签列：灰字左对齐（固定星号列保证必填/可选/公共字段同轴）；必填前置红色 *；hover 显示「参数名（必填/可选）+ 提示文本」
static void formLabel(const std::string& label, bool required, const std::string& hint) {
    ImGui::AlignTextToFramePadding(); // 标签与右侧输入框/下拉垂直居中（否则文字贴行顶、视觉上比控件偏高）
    const float starW = ImGui::CalcTextSize("*").x + 4.0f; // 固定星号列宽（可选参数也预留 → 标签左端统一）
    const float labelX = kFormLabelIndent + starW;
    const float maxLabelW = std::max(24.0f, kFormLabelW - kFormLabelGap - starW);
    const std::string shown = fitTextWidth(label, maxLabelW);
    bool hov = false;
    if (required) {
        ImGui::SetCursorPosX(kFormLabelIndent);
        ImGui::TextColored(uiColError(), "*");
        hov = ImGui::IsItemHovered();
        ImGui::SameLine(0.0f, 0.0f); // 星号与标签同一行
    }
    ImGui::SetCursorPosX(labelX);
    ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
    ImGui::TextUnformatted(shown.c_str());
    ImGui::PopStyleColor();
    hov = hov || ImGui::IsItemHovered();
    if (hov && ImGui::BeginTooltip()) {
        ImGui::Text("%s（%s）", label.c_str(), required ? "必填" : "可选");
        if (!hint.empty()) {
            ImGui::Separator();
            ImGui::PushTextWrapPos(ImGui::GetFontSize() * 22.0f);
            ImGui::TextUnformatted(hint.c_str());
            ImGui::PopTextWrapPos();
        }
        ImGui::EndTooltip();
    }
}

// 切到右控件列：与标签同一行，从 x=120 开始（宽度用 -1 占满剩余）
static void formValueBegin() {
    ImGui::SameLine();
    ImGui::SetCursorPosX(kFormLabelW);
}

// 必填未填的行尾短标记（红字；长句由顶部校验横幅统一承担）
static const char* kFormRequiredText = "必填";
// 预留宽度 = 标记宽 + 4px 间距 + 4px 安全余量（保证窄栏控件仍 ≥100px）
static float formRequiredMarkW() { return ImGui::CalcTextSize(kFormRequiredText).x + 8.0f; }
static void formRequiredMark() {
    ImGui::SameLine(0.0f, 4.0f);
    ImGui::TextColored(uiColError(), "%s", kFormRequiredText);
}

// 行公共字段（无 ParamDef）标签：同上两列风格（左对齐、固定星号列），无 tooltip
static void formFieldLabel(const std::string& label) {
    ImGui::AlignTextToFramePadding(); // 与右侧控件垂直居中，与参数行标签同高
    const float starW = ImGui::CalcTextSize("*").x + 4.0f;
    const float labelX = kFormLabelIndent + starW;
    const std::string shown = fitTextWidth(label, kFormLabelW - kFormLabelGap - starW);
    // 行公共字段在父窗口绘制，参数表单在 ##form 子窗口（内容起点比父窗口多一个 WindowPadding.x）
    // → 补上该偏移，两处标签列才同轴对齐（否则整块参数表单右移 10px）
    const float baseX = labelX + ImGui::GetStyle().WindowPadding.x;
    ImGui::SetCursorPosX(std::max(0.0f, baseX));
    ImGui::TextDisabled("%s", shown.c_str());
}

// 行距统一：参数行结束留 2px 额外空隙
static void formRowGap() {
    ImGui::Dummy(ImVec2(0.0f, kFormRowGap));
}

// 动作说明只显示第一句（截到第一个「；」或「。」前），完整 doc 放 tooltip
static std::string docFirstSentence(const std::string& doc) {
    const size_t a = doc.find("；");
    const size_t b = doc.find("。");
    const size_t cut = std::min(a == std::string::npos ? doc.size() : a,
                                b == std::string::npos ? doc.size() : b);
    if (cut == 0 || cut >= doc.size()) return doc;
    return doc.substr(0, cut) + "…";
}

// X/Y/Rect 格子行尾「悬停预览」提示：放得下就接在行尾，否则换到下一行右列（窄栏不溢出）
static void formHoverPreviewTip() {
    const ImVec2 lastMax = ImGui::GetItemRectMax();
    const ImVec2 nextLine = ImGui::GetCursorScreenPos();
    const float rightEdge = nextLine.x + ImGui::GetContentRegionAvail().x;
    const float tipW = ImGui::CalcTextSize("悬停预览").x;
    if (rightEdge - lastMax.x >= tipW + 12.0f) ImGui::SameLine(0.0f, 8.0f);
    else ImGui::SetCursorPosX(kFormLabelW);
    ImGui::TextDisabled("悬停预览");
}

// 同行续排：上一项右侧放得下 needW 才 SameLine，否则换行（窄栏不把控件挤出窗口）
static void formSameLineIfFits(float needW) {
    const ImVec2 lastMax = ImGui::GetItemRectMax();
    const ImVec2 nextLine = ImGui::GetCursorScreenPos();
    const float rightEdge = nextLine.x + ImGui::GetContentRegionAvail().x;
    if (rightEdge - lastMax.x >= needW + 8.0f) ImGui::SameLine();
}

// 像素格子：固定宽度的整数输入框，格内数值水平居中；去掉 InputInt 的 +/- 步进按钮
// （按钮占掉约 22px，原 100px 框里数字区只剩 ~60px 且左对齐）。
// 标签（X/Y/W/H）由行布局统一绘制，本函数只画输入框；用变量地址作 ID 保证同帧唯一。
// 编辑中保持 ImGui 原生编辑（光标/选择/输入正常），非编辑时隐去原生左对齐文本、自绘居中文本。
static bool g_formActivated = false; // 13：本帧是否有参数控件开始编辑（由 renderParam 内逐控件置位）

static bool pixelBoxValue(int& v, float width) {
    ImGui::PushID(&v);
    const bool editing = (ImGui::GetActiveID() == ImGui::GetID("##v"));
    ImGui::SetNextItemWidth(width);
    if (!editing) ImGui::PushStyleColor(ImGuiCol_Text, ImVec4(0.0f, 0.0f, 0.0f, 0.0f));
    const bool changed = ImGui::InputInt("##v", &v, 0, 0); // step=0：不显示 +/- 按钮
    if (ImGui::IsItemActivated()) g_formActivated = true;
    if (!editing) {
        ImGui::PopStyleColor();
        const ImVec2 mn = ImGui::GetItemRectMin();
        const ImVec2 mx = ImGui::GetItemRectMax();
        char buf[24];
        std::snprintf(buf, sizeof(buf), "%d", v);
        const ImVec2 ts = ImGui::CalcTextSize(buf);
        // 数字比格子宽时（如 X-10000）裁到格子内，避免压到相邻格
        ImDrawList* dl = ImGui::GetWindowDrawList();
        dl->PushClipRect(mn, mx, true);
        dl->AddText(
            ImVec2(mn.x + (mx.x - mn.x - ts.x) * 0.5f, mn.y + (mx.y - mn.y - ts.y) * 0.5f),
            ImGui::GetColorU32(ImGuiCol_Text), buf);
        dl->PopClipRect();
    }
    ImGui::PopID();
    return changed;
}

// 格子行自适应度量：宽栏两格一行（格子 ≤120），窄栏（<56）退化为每行一格，保证不横向溢出
static void formCellMetrics(float& boxW, bool& stacked) {
    const float labW = ImGui::CalcTextSize("W").x + 4.0f; // X/Y/W/H 中最宽标签
    const float gap = 12.0f;
    const float availW = ImGui::GetContentRegionAvail().x;
    boxW = (availW - 2.0f * labW - gap - 4.0f) * 0.5f; // 4px 安全余量：避免恰好贴合产生横向滚动条
    stacked = false;
    if (boxW < 56.0f) {
        stacked = true;
        boxW = std::max(56.0f, availW - labW - 4.0f);
    }
    if (boxW > 120.0f) boxW = 120.0f;
}

// ================= 按键可视化组合器（按键组合 / 键盘单键共用） =================
// 键位按钮面板：singleKey=false（按键组合）= 点击按当前分隔符追加/删除键名段；
// singleKey=true（键盘按下/松开/单击的「按键名称」）= 点击直接替换为单个键名（单键优化）。
// 只修改表单值 v（本帧末尾 compileParam 统一写回参数串）；
// 面板占满控件列（从 kFormLabelW 起）并按可用宽度自动换行（右栏 300 不横向溢出）。
// 删除末段/清空前 pushUndoSteps（Ctrl+Z 可撤回；app 为空时退化为只改表单）。
static void keySeqPicker(std::string& v, UiApp* app, bool singleKey) {
    const char div = ax::g_cfg.division ? ax::g_cfg.division : '_';
    const ImGuiStyle& style = ImGui::GetStyle();

    auto hasSeg = [&](const std::string& key) {
        size_t start = 0;
        while (start <= v.size()) {
            const size_t pos = v.find(div, start);
            const std::string seg = v.substr(start, pos == std::string::npos ? std::string::npos : pos - start);
            if (seg == key) return true;
            if (pos == std::string::npos) break;
            start = pos + 1;
        }
        return false;
    };
    auto appendSeg = [&](const std::string& key, bool dedup) {
        if (dedup && hasSeg(key)) return; // 修饰键重复点击去重
        if (!v.empty()) v += div;
        v += key;
    };
    auto removeLast = [&]() {
        if (v.empty()) return;
        if (app) pushUndoSteps(*app);
        const size_t pos = v.rfind(div);
        if (pos == std::string::npos) v.clear();
        else v.erase(pos);
    };
    auto clearAll = [&]() {
        if (v.empty()) return;
        if (app) pushUndoSteps(*app);
        v.clear();
    };

    // 面板从控件列（x=120）开始；每组开头强制换行，按钮放不下时自动换行到控件列起点
    ImGui::SetCursorPosX(kFormLabelW);
    bool rowStart = true;
    auto placeBtn = [&](float btnW) {
        if (rowStart) {
            ImGui::SetCursorPosX(kFormLabelW);
        } else {
            const ImVec2 lastMax = ImGui::GetItemRectMax();
            const ImVec2 nextLine = ImGui::GetCursorScreenPos();
            const float rightEdge = nextLine.x + ImGui::GetContentRegionAvail().x;
            if (rightEdge - lastMax.x >= btnW + style.ItemSpacing.x) ImGui::SameLine();
            else ImGui::SetCursorPosX(kFormLabelW); // 放不下：换到控件列起点
        }
        rowStart = false;
    };
    auto keyButton = [&](const char* label, const std::string& key, bool dedup) {
        placeBtn(ImGui::CalcTextSize(label).x + style.FramePadding.x * 2.0f + 4.0f);
        ImGui::PushID(key.c_str());
        if (ImGui::SmallButton(label)) {
            if (singleKey) {
                if (v != key) { if (app) pushUndoSteps(*app); v = key; } // 单键：替换当前输入
            } else {
                appendSeg(key, dedup);
            }
        }
        if (ImGui::IsItemHovered()) {
            if (singleKey) {
                ImGui::SetTooltip("设为 %s（替换当前输入）", key.c_str());
            } else if (dedup && hasSeg(key)) {
                ImGui::SetTooltip("已包含 %s（重复点击不重复添加）", key.c_str());
            } else {
                const std::string next = v.empty() ? key : (v + div + key);
                ImGui::SetTooltip("添加 %s", next.c_str());
            }
        }
        ImGui::PopID();
    };

    // 修饰键（仅按键组合：追加小写、重复点击去重）+ 删除末段 / 清空
    if (!singleKey) {
        keyButton("Ctrl", "ctrl", true);
        keyButton("Shift", "shift", true);
        keyButton("Alt", "alt", true);
        keyButton("Win", "win", true);
        {
            placeBtn(ImGui::CalcTextSize("删除").x + style.FramePadding.x * 2.0f + 4.0f);
            ImGui::PushID("kseq_back");
            if (ImGui::SmallButton("删除")) removeLast(); // 用中文「删除」：⌫(U+232B) 在当前字体下可能缺字显示为 ?
            if (ImGui::IsItemHovered()) ImGui::SetTooltip("删除最后一段（Ctrl+Z 可撤销）");
            ImGui::PopID();
        }
    }
    {
        placeBtn(ImGui::CalcTextSize("清空").x + style.FramePadding.x * 2.0f + 4.0f);
        ImGui::PushID("kseq_clear");
        if (ImGui::SmallButton("清空")) clearAll();
        if (ImGui::IsItemHovered())
            ImGui::SetTooltip(singleKey ? "清空按键名（Ctrl+Z 可撤销）" : "清空全部键名（Ctrl+Z 可撤销）");
        ImGui::PopID();
    }

    // 字母 A-Z
    rowStart = true;
    for (char c = 'a'; c <= 'z'; ++c) {
        const char up[2] = { (char)std::toupper((unsigned char)c), 0 };
        keyButton(up, std::string(1, c), false);
    }
    // 数字 0-9
    rowStart = true;
    for (char c = '0'; c <= '9'; ++c) {
        const std::string lbl(1, c);
        keyButton(lbl.c_str(), lbl, false);
    }
    // 特殊键
    rowStart = true;
    static const struct { const char* label; const char* key; } kSpecial[] = {
        { "Enter", "enter" }, { "Tab", "tab" }, { "Space", "space" },
        { "Backspace", "backspace" }, { "Esc", "esc" }, { "Del", "delete" },
        { "Home", "home" }, { "End", "end" }, { "PgUp", "pageup" },
        { "PgDn", "pagedown" }, { "←", "left" }, { "↑", "up" },
        { "→", "right" }, { "↓", "down" },
    };
    for (const auto& s : kSpecial) keyButton(s.label, s.key, false);
    // F1-F12
    rowStart = true;
    for (int i = 1; i <= 12; ++i) {
        char lbl[8];
        std::snprintf(lbl, sizeof(lbl), "F%d", i);
        char key[8];
        std::snprintf(key, sizeof(key), "f%d", i);
        keyButton(lbl, key, false);
    }
    // 标点（引擎键名 = VK+键码；US 键盘 OEM 键码）
    rowStart = true;
    static const struct { const char* label; const char* key; } kPunct[] = {
        { "-", "VK189" }, { "=", "VK187" }, { "[", "VK219" }, { "]", "VK221" },
        { ";", "VK186" }, { "'", "VK222" }, { ",", "VK188" }, { ".", "VK190" },
        { "/", "VK191" }, { "\\", "VK220" },
    };
    for (const auto& s : kPunct) keyButton(s.label, s.key, false);

    // 灰字说明（占满控件列宽度，自动换行）
    rowStart = true;
    ImGui::SetCursorPosX(kFormLabelW);
    ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
    ImGui::TextWrapped(singleKey ? "点击按钮选择按键（单键，替换当前输入）；也可直接手输"
                                 : "点击按钮追加键名（修饰键在前、主键在后）；也可直接手输");
    ImGui::PopStyleColor();
}

// 参数控件渲染：两列布局（左标签列 120 / 右控件占满剩余）；返回控件是否处于编辑状态（图片预览防抖用）。
// 提示不再铺在参数下方：短提示进 placeholder，详细 hint 与「必填/可选」进标签 hover tooltip。
// app 可选：键位面板的删除/清空需要 pushUndo（调用方传 &app；为空则只改表单不记撤销）。
// ---- 窗口操作辅助：枚举当前可见有标题的窗口（标题 + 进程名；排除本程序窗口） ----
struct UiWinEntry { std::string title; std::string proc; };
static std::string wideToUtf8Str(const std::wstring& w) {
    if (w.empty()) return {};
    const int n = WideCharToMultiByte(CP_UTF8, 0, w.c_str(), (int)w.size(), nullptr, 0, nullptr, nullptr);
    std::string s(n > 0 ? (size_t)n : 0, '\0');
    if (n > 0) WideCharToMultiByte(CP_UTF8, 0, w.c_str(), (int)w.size(), s.data(), n, nullptr, nullptr);
    return s;
}
static std::vector<UiWinEntry> enumVisibleWindows() {
    std::vector<UiWinEntry> out;
    EnumWindows([](HWND h, LPARAM lp) -> BOOL {
        auto* v = reinterpret_cast<std::vector<UiWinEntry>*>(lp);
        if (!IsWindowVisible(h)) return TRUE;
        const int len = GetWindowTextLengthW(h);
        if (len <= 0) return TRUE;
        std::wstring w((size_t)len + 1, L'\0');
        const int got = GetWindowTextW(h, w.data(), len + 1);
        if (got <= 0) return TRUE;
        w.resize((size_t)got);
        std::string title = wideToUtf8Str(w);
        if (title.empty()) return TRUE;
        DWORD pid = 0;
        GetWindowThreadProcessId(h, &pid);
        std::string proc;
        if (pid) {
            HANDLE hp = OpenProcess(PROCESS_QUERY_LIMITED_INFORMATION, FALSE, pid);
            if (hp) {
                wchar_t buf[MAX_PATH] = { 0 };
                DWORD sz = MAX_PATH;
                if (QueryFullProcessImageNameW(hp, 0, buf, &sz)) {
                    std::wstring full(buf, sz);
                    const size_t pos = full.find_last_of(L"\\/");
                    proc = wideToUtf8Str(pos == std::wstring::npos ? full : full.substr(pos + 1));
                }
                CloseHandle(hp);
            }
        }
        if (proc == "AutoX.exe" || proc == "autox.exe" || proc == "AUTOX.EXE") return TRUE; // 排除本程序窗口
        v->push_back({ title, proc });
        return TRUE;
    }, reinterpret_cast<LPARAM>(&out));
    std::sort(out.begin(), out.end(), [](const UiWinEntry& a, const UiWinEntry& b) {
        if (a.title != b.title) return a.title < b.title;
        return a.proc < b.proc;
    });
    out.erase(std::unique(out.begin(), out.end(), [](const UiWinEntry& a, const UiWinEntry& b) {
        return a.title == b.title && a.proc == b.proc;
    }), out.end());
    return out;
}
static std::vector<UiWinEntry> s_winList; // 窗口列表缓存（点按钮时刷新）
static bool s_winListOpen = false;        // 下拉列表展开标志

static bool renderParam(const ParamDef& p, std::string& v, bool missing, UiApp* app = nullptr,
                        const ActionDef* act = nullptr) {
    using T = ParamType;
    bool active = false;
    const std::string hid = "##" + p.key; // 隐藏 label（仅作 ID；显示标签由 formLabel 统一画）
    // 右列控件宽度：-1 = 占满剩余；必填参数始终预留「必填」短标记宽度（避免输入首个字符后控件突然变宽）
    const float markReserve = formRequiredMarkW() + 4.0f;
    const float wValue = p.required ? -markReserve : -1.0f;

    // 窗口操作「窗口名称」：「获取窗口列表」按钮 + 输入框，点击后下拉列出所有窗口标题，
    // 点选自动填入（纯 UI 辅助，手填不受影响）。
    if (act && act->name == "窗口操作" && p.key == "title") {
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        if (ImGui::Button("获取窗口列表")) {
            s_winList = enumVisibleWindows();
            s_winListOpen = true;
        }
        ImGui::SameLine();
        ImGui::SetNextItemWidth(wValue);
        ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v);
        active = ImGui::IsItemActive();
        exprCompletionFor(v);
        if (missing) formRequiredMark();
        if (s_winListOpen) {
            ImGui::BeginChild("##winlist", ImVec2(0, 150), true);
            if (s_winList.empty())
                ImGui::TextDisabled("（没有获取到窗口，点「获取窗口列表」重试）");
            for (int i = 0; i < (int)s_winList.size(); ++i) {
                const auto& w = s_winList[(size_t)i];
                const std::string label = w.proc.empty() ? w.title : (w.title + "  (" + w.proc + ")");
                ImGui::PushID(i); // 标题可能重复（同标题多窗口），用索引保证 ID 唯一
                if (ImGui::Selectable(label.c_str())) {
                    v = w.title;
                    s_winListOpen = false;
                }
                ImGui::PopID();
            }
            ImGui::EndChild();
        }
        formRowGap();
        return active;
    }

    switch (p.type) {
    case T::Enum: {
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        const EnumDef* e = findEnum(p.enumName);
        ImGui::SetNextItemWidth(wValue);
        if (e) {
            enumCombo(*e, hid, v);
            active = ImGui::IsItemActive();
        } else {
            ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v);
            active = ImGui::IsItemActive();
            exprCompletionFor(v);
        }
        if (ImGui::IsItemActivated()) g_formActivated = true;
        if (missing) formRequiredMark();
        break;
    }
    case T::Bool: {
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        // 复选框显示：参数串为空时按 ParamDef.def 显示默认值（如拖拽「模拟移动」def=1 → 默认勾选）；
        // 用户不操作时参数串仍留空（引擎按默认值执行），操作后写显式 1/0。
        const bool defOn = (p.def == "1" || p.def == "true" || p.def == "TRUE");
        bool b = v.empty() ? defOn : (v == "1" || v == "true" || v == "TRUE");
        if (ImGui::Checkbox(hid.c_str(), &b)) v = b ? "1" : "0";
        if (ImGui::IsItemActivated()) g_formActivated = true;
        active = ImGui::IsItemActive();
        if (missing) formRequiredMark();
        break;
    }
    case T::XY: {
        int x = 0, y = 0;
        // 引擎支持的特殊段（图片/文本反馈位置别名）不算格式非法
        const bool feedAlias = (v == "FEED" || v == "feed" || v == "图片反馈位置" || v == "ImageFeedXY"
                             || v == "TextFeedXY" || v == "文本反馈位置" || v == "TEXTFEED");
        const bool parseOk = parseXY(v, x, y) || feedAlias;
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        if (ImGui::SmallButton("⊕ 点选")) beginPick(p.key, PickMode::Point);
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("点一下屏幕取坐标（右键取消）");
        if (!v.empty()) { // 05：明确的清空入口 = 回到「当前位置」
            ImGui::SameLine();
            if (ImGui::SmallButton("清空(当前位置)")) { v.clear(); return true; }
        }
        if (missing) formRequiredMark();
        ImGui::SetCursorPosX(kFormLabelW);
        float boxW = 0.0f;
        bool stacked = false;
        formCellMetrics(boxW, stacked);
        const float cellW = ImGui::CalcTextSize("W").x + 4.0f + boxW;
        auto drawCell = [&](const char* tag, int& val) {
            ImGui::TextDisabled("%s", tag);
            ImGui::SameLine(0.0f, 4.0f);
            return pixelBoxValue(val, boxW);
        };
        auto hoverPoint = [&]() {
            if (ImGui::IsItemHovered()) { g_ovHint.active = true; g_ovHint.isRect = false; g_ovHint.x = x; g_ovHint.y = y; }
        };
        auto writeXY = [&]() { char b[64]; std::snprintf(b, 64, "X%dY%d", x, y); v = b; };
        if (drawCell("X", x)) writeXY();
        hoverPoint();
        if (!stacked) {
            ImGui::SameLine();
            ImGui::SetCursorPosX(kFormLabelW + cellW + 12.0f);
        } else {
            ImGui::SetCursorPosX(kFormLabelW);
        }
        if (drawCell("Y", y)) writeXY();
        hoverPoint();
        formHoverPreviewTip();
        // 05：空/动态/非法三种状态显式提示（不再都显示成 0）
        ImGui::SetCursorPosX(kFormLabelW);
        if (v.empty()) {
            ImGui::TextDisabled("未指定：运行时按当前位置");
        } else if (v.find('{') != std::string::npos) {
            ImGui::TextColored(uiColWarn(), "动态坐标：%s（运行时按表达式求值）", v.c_str());
        } else if (!parseOk) {
            ImGui::TextColored(uiColError(), "坐标格式非法：%s（应如 X100Y200）", v.c_str());
        }
        break;
    }
    case T::Rect: {
        int x = 0, y = 0, w = 0, h = 0;
        parseRect(v, x, y, w, h);
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        if (ImGui::SmallButton("⊕ 框选")) beginPick(p.key, PickMode::Rect);
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("屏幕上拖拽框选区域（右键取消）");
        if (!v.empty()) { // 05：明确的清空入口 = 回到「全屏」
            ImGui::SameLine();
            if (ImGui::SmallButton("清空(全屏)")) { v.clear(); return true; }
        }
        if (missing) formRequiredMark();
        ImGui::SetCursorPosX(kFormLabelW);
        float boxW = 0.0f;
        bool stacked = false;
        formCellMetrics(boxW, stacked);
        const float cellW = ImGui::CalcTextSize("W").x + 4.0f + boxW;
        auto drawCell = [&](const char* tag, int& val) {
            ImGui::TextDisabled("%s", tag);
            ImGui::SameLine(0.0f, 4.0f);
            return pixelBoxValue(val, boxW);
        };
        auto hoverRect = [&]() {
            if (ImGui::IsItemHovered()) { g_ovHint.active = true; g_ovHint.isRect = true; g_ovHint.x = x; g_ovHint.y = y; g_ovHint.w = w; g_ovHint.h = h; }
        };
        auto writeRect = [&]() { char b[96]; std::snprintf(b, 96, "X%dY%dW%dH%d", x, y, w, h); v = b; };
        // X/Y 一行（窄栏每格一行）
        if (drawCell("X", x)) writeRect();
        hoverRect();
        if (!stacked) {
            ImGui::SameLine();
            ImGui::SetCursorPosX(kFormLabelW + cellW + 12.0f);
            if (drawCell("Y", y)) writeRect();
            hoverRect();
        } else {
            ImGui::SetCursorPosX(kFormLabelW);
            if (drawCell("Y", y)) writeRect();
            hoverRect();
        }
        formHoverPreviewTip();
        // W/H 一行
        ImGui::SetCursorPosX(kFormLabelW);
        if (drawCell("W", w)) writeRect();
        hoverRect();
        if (!stacked) {
            ImGui::SameLine();
            ImGui::SetCursorPosX(kFormLabelW + cellW + 12.0f);
            if (drawCell("H", h)) writeRect();
            hoverRect();
        } else {
            ImGui::SetCursorPosX(kFormLabelW);
            if (drawCell("H", h)) writeRect();
            hoverRect();
        }
        // 05：空/动态/非法三种状态显式提示（不再都显示成 0）
        ImGui::SetCursorPosX(kFormLabelW);
        if (v.empty()) {
            ImGui::TextDisabled("未指定：运行时按全屏");
        } else if (v.find('{') != std::string::npos) {
            ImGui::TextColored(uiColWarn(), "动态区域：%s（运行时按表达式求值）", v.c_str());
        } else if (!parseRect(v, x, y, w, h)) {
            ImGui::TextColored(uiColError(), "区域格式非法：%s（应如 X0Y0W100H100）", v.c_str());
        }
        break;
    }
    case T::Int:
    case T::Float: {
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        ImGui::SetNextItemWidth(wValue);
        ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v,
                                 (p.type == T::Int) ? ImGuiInputTextFlags_CharsDecimal : 0);
        if (ImGui::IsItemActivated()) g_formActivated = true;
        // 浮点失焦自动补全：".1" → "0.1"（"-." 同理）
        if (p.type == T::Float && !ImGui::IsItemActive()) normalizeFloatText(v);
        active = ImGui::IsItemActive();
        if (missing) formRequiredMark();
        break;
    }
    case T::Text: {
        formLabel(p.label, p.required, p.hint); // 标签单独一行
        if (missing) formRequiredMark();
        ImGui::SetNextItemWidth(-1.0f);
        ImGui::InputTextMultiline(hid.c_str(), &v, ImVec2(-1.0f, 60.0f));
        if (ImGui::IsItemActivated()) g_formActivated = true;
        active = ImGui::IsItemActive();
        exprCompletionFor(v); // '{' 表达式补全
        // 04：当前参数格式无法无损保存英文双引号，显式提示（否则输入框还显示原文，容易误以为会原样输入）
        if (!v.empty() && v.find('"') != std::string::npos) {
            ImGui::PushTextWrapPos(0.0f);
            ImGui::TextColored(uiColWarn(),
                "⚠ 当前参数格式不保存英文双引号：保存时会去掉 \"（可改用中文引号）");
            ImGui::PopTextWrapPos();
        }
        break;
    }
    case T::KeySeq: {
        // 快捷键：第一行保持两列输入框；下方常显键位按钮面板（可视化组合器）
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        ImGui::SetNextItemWidth(wValue);
        ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v);
        if (ImGui::IsItemActivated()) g_formActivated = true;
        active = ImGui::IsItemActive();
        if (missing) formRequiredMark();
        keySeqPicker(v, app, false); // 多键面板：只改表单值；本帧末尾 compileParam 自动写回参数串
        break;
    }
    case T::Key: {
        // 单键：两列输入框 + 键位按钮面板（点击=替换当前输入，不拼接；无修饰键按钮）
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        ImGui::SetNextItemWidth(wValue);
        ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v);
        if (ImGui::IsItemActivated()) g_formActivated = true;
        active = ImGui::IsItemActive();
        if (missing) formRequiredMark();
        keySeqPicker(v, app, true);
        break;
    }
    case T::String:
    case T::Modifier:
    case T::Path:
    case T::File:
    case T::Image:
    case T::Expr:
    default: {
        formLabel(p.label, p.required, p.hint);
        formValueBegin();
        ImGui::SetNextItemWidth(wValue);
        ImGui::InputTextWithHint(hid.c_str(), p.hint.c_str(), &v);
        if (ImGui::IsItemActivated()) g_formActivated = true;
        active = ImGui::IsItemActive();
        exprCompletionFor(v); // '{' 表达式补全
        if (missing) formRequiredMark();
        break;
    }
    }
    formRowGap();
    return active;
}

// 红底错误横幅（校验提示用；高度按文本换行计算，只占自身高度、不挤掉下方表单）
static void drawErrBanner(const std::string& text) {
    float availW = ImGui::GetContentRegionAvail().x;
    ImVec2 ts = ImGui::CalcTextSize(text.c_str(), nullptr, false, availW);
    float h = ts.y + ImGui::GetStyle().WindowPadding.y * 2.0f;
    ImGui::PushStyleColor(ImGuiCol_ChildBg, IM_COL32(150, 36, 36, 255));
    ImGui::PushStyleColor(ImGuiCol_Text, ImVec4(1.0f, 0.85f, 0.85f, 1.0f));
    ImGui::BeginChild("##errbanner", ImVec2(availW, h), ImGuiChildFlags_AlwaysUseWindowPadding);
    ImGui::TextWrapped("%s", text.c_str());
    ImGui::EndChild();
    ImGui::PopStyleColor(2);
}

// 完善：UTF-8 安全截断（中文文件名按字节截会切坏多字节字符；按字符数保留 maxChars）
static std::string utf8Ellipsis(const std::string& s, size_t maxChars) {
    size_t chars = 0, i = 0;
    while (i < s.size() && chars < maxChars) {
        const unsigned char c = (unsigned char)s[i];
        size_t len = (c < 0x80) ? 1 : ((c >> 5) == 0x6) ? 2 : ((c >> 4) == 0xE) ? 3 : ((c >> 3) == 0x1E) ? 4 : 1;
        if (i + len > s.size()) len = 1;
        i += len;
        ++chars;
    }
    return i < s.size() ? s.substr(0, i) + "…" : s;
}

// 完善：图片识别参数表单下方的素材缩略图预览。
// 刷新策略：切行立即刷新；同一行内 image 值变化后，等该输入框失焦且防抖 300ms 再重建，
// 避免输入过程中逐字符重建列表导致闪烁；值没变时沿用上次列表。
static std::string s_prevPreviewStep;               // 上次刷新时的步骤ID
static std::string s_prevPreviewKey;                // 上次刷新时的 image 参数值
static std::vector<std::string> s_prevPreviewNames; // 上次刷新解析出的图片名
static bool   s_previewPending = false;             // image 值已变化但还没刷新
static double s_previewChangedAt = 0.0;             // image 值最后一次变化的时间（防抖用）

static void drawImagePreviewStrip(const UiStep& st, const std::string& raw, bool imgParamActive) {
    ImGui::Separator();
    ImGui::TextDisabled("图片预览（参数中的素材）");
    // 解析 A|B|C：逐段 trim、跳过空段（与图片识别行的黄条同规则）
    std::vector<std::string> names;
    {
        std::string cur;
        for (char ch : raw + "|") {
            if (ch == '|') {
                const size_t b = cur.find_first_not_of(" \t\r\n");
                const size_t e = cur.find_last_not_of(" \t\r\n");
                if (b != std::string::npos) names.push_back(cur.substr(b, e - b + 1));
                cur.clear();
            } else {
                cur += ch;
            }
        }
    }
    const double now = ImGui::GetTime();
    const bool rowChanged = (st.id != s_prevPreviewStep);
    if (raw != s_prevPreviewKey && !s_previewPending) {
        s_previewPending = true;
        s_previewChangedAt = now;
    }
    if (rowChanged || (s_previewPending && !imgParamActive && now - s_previewChangedAt >= 0.3)) {
        s_prevPreviewStep = st.id;
        s_prevPreviewKey = raw;
        s_prevPreviewNames = names;
        s_previewPending = false;
    }
    if (s_prevPreviewNames.empty()) {
        // pending = 用户刚改完 image、还没等到失焦防抖；否则是参数本身没有图片名
        if (s_previewPending) ImGui::TextDisabled("（预览待刷新…）");
        else ImGui::TextDisabled(raw.empty() ? "（未填写图片名）" : "（参数中没有图片名）");
        return;
    }
    // 布局：按可用宽度自适应每行数量（rightW 最小 300 时约 2 个/行，窗口放大后 3~4 个）
    const float kThumb = 96.0f, kGap = 12.0f;
    const float avail = ImGui::GetContentRegionAvail().x;
    int perRow = (int)((avail + kGap) / (kThumb + kGap));
    if (perRow < 1) perRow = 1;
    const int kMaxShow = 8;
    const int total = (int)s_prevPreviewNames.size();
    const int show = total > kMaxShow ? kMaxShow : total;
    for (int i = 0; i < show; ++i) {
        if (i % perRow != 0) ImGui::SameLine(0.0f, kGap);
        ImGui::PushID(i);
        ImGui::BeginGroup();
        imageLibDrawPreviewThumb(s_prevPreviewNames[i], kThumb);
        // 文件名截断（>12 字符省略）；限制在缩略图宽度内换行，避免窄右栏溢出到下一列
        ImGui::PushTextWrapPos(ImGui::GetCursorPosX() + kThumb);
        ImGui::TextDisabled("%s", utf8Ellipsis(s_prevPreviewNames[i], 12).c_str());
        ImGui::PopTextWrapPos();
        ImGui::EndGroup();
        ImGui::PopID();
    }
    if (total > kMaxShow) {
        ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
        ImGui::TextWrapped("+%d（共 %d 张，仅显示前 %d 张）", total - kMaxShow, total, kMaxShow);
        ImGui::PopStyleColor();
    }
}

// 06：公共字段完整格式校验（与 Schema::validateRow 的扩展同规则，用于输入框旁即时红字提示）
static bool parseFullDouble(const std::string& s, double& out) {
    if (s.empty()) return true; // 空=默认语义
    char* end = nullptr;
    errno = 0;
    const double v = std::strtod(s.c_str(), &end);
    if (end == s.c_str() || *end != '\0' || errno == ERANGE || !std::isfinite(v)) return false;
    out = v;
    return true;
}
static bool parseFullInt(const std::string& s, long long& out) {
    if (s.empty()) return true;
    char* end = nullptr;
    errno = 0;
    const long long v = std::strtoll(s.c_str(), &end, 10);
    if (end == s.c_str() || *end != '\0' || errno == ERANGE) return false;
    out = v;
    return true;
}

// 01：屏幕像素 → 参数串坐标。归一化开启时引擎把 X/Y 当万分比（ParamParser::parseXY），
// 拾取必须用同一换算写回，否则点选屏幕中心执行时会落到约 1/10 处（点哪跑哪都错）。
static std::string pickPointToParam(int x, int y) {
    char b[80];
    if (ax::g_cfg.image_Normalized) {
        const int W = ax::g_cfg.base_resolution.w > 0 ? ax::g_cfg.base_resolution.w : 1;
        const int H = ax::g_cfg.base_resolution.h > 0 ? ax::g_cfg.base_resolution.h : 1;
        const int nx = (int)std::lround((double)(x - ax::g_cfg.base_origin_x) * 10000.0 / W);
        const int ny = (int)std::lround((double)(y - ax::g_cfg.base_origin_y) * 10000.0 / H);
        std::snprintf(b, sizeof(b), "X%dY%d", nx, ny);
    } else {
        std::snprintf(b, sizeof(b), "X%dY%d", x, y);
    }
    return b;
}
static std::string pickRectToParam(int x, int y, int w, int h) {
    char b[128];
    if (ax::g_cfg.image_Normalized) {
        const int W = ax::g_cfg.base_resolution.w > 0 ? ax::g_cfg.base_resolution.w : 1;
        const int H = ax::g_cfg.base_resolution.h > 0 ? ax::g_cfg.base_resolution.h : 1;
        // 位置减虚拟桌面原点；宽高只按分辨率缩放（与 ParamParser::parseRect 一致）
        const int nx = (int)std::lround((double)(x - ax::g_cfg.base_origin_x) * 10000.0 / W);
        const int ny = (int)std::lround((double)(y - ax::g_cfg.base_origin_y) * 10000.0 / H);
        const int nw = (int)std::lround((double)w * 10000.0 / W);
        const int nh = (int)std::lround((double)h * 10000.0 / H);
        std::snprintf(b, sizeof(b), "X%dY%dW%dH%d", nx, ny, nw, nh);
    } else {
        std::snprintf(b, sizeof(b), "X%dY%dW%dH%d", x, y, w, h);
    }
    return b;
}

// 03：编译时保留旧表里「表单不认识」的尾段。浏览/点选旧行不该把多余段丢掉；
// 用户只编辑已知字段时，其余段原样接回（键序列段数不定，无法安全区分，跳过保留）。
static std::string compileKeepExtras(const ActionDef& a, const std::map<std::string, std::string>& form,
                                     const std::string& raw) {
    std::string out = compileParam(a, form);
    if (a.params.empty()) return out;
    for (const ParamDef& p : a.params)
        if (p.type == ParamType::KeySeq) return out;
    const char div = ax::g_cfg.division ? ax::g_cfg.division : '_';
    auto segs = ax::ParamParser::split(raw);
    const size_t known = a.params.size();
    if (segs.size() <= known) return out;
    // compileParam 会省略尾部空段：先按实际段数把 out 补齐到 known，否则尾段会顶进被清空的参数位
    size_t outSegs = ax::ParamParser::split(out).size();
    while (outSegs < known) { out += div; ++outSegs; }
    for (size_t i = known; i < segs.size(); ++i) {
        std::string extra = ax::ParamParser::seg(segs, i);
        // 与 compileParam 同规则：值内引号剥离；含分隔符/空格时用引号包裹（否则接回后会被拆段）
        if (extra.find('"') != std::string::npos) {
            std::string clean;
            clean.reserve(extra.size());
            for (char c : extra) if (c != '"') clean += c;
            extra.swap(clean);
        }
        if (!extra.empty() && (extra.find(div) != std::string::npos || extra.find(' ') != std::string::npos))
            extra = "\"" + extra + "\"";
        out += div;
        out += extra;
    }
    return out;
}

static void drawRight(UiApp& app) {
    // 底部公共字段区（前/后延迟、循环、备注、编译预览）固定预留高度：
    // 用户要求恢复「固定在下面」的布局，不跟随参数滚动区
    static float s_bottomFieldsH = 260.0f; // 首帧保守值，画完一帧后收敛到实测值
    float topH = uiTopBarHeight(), statusH = uiStatusBarHeight();
    ImGui::SetNextWindowPos(ImVec2(ImGui::GetIO().DisplaySize.x - app.rightW, topH));
    ImGui::SetNextWindowSize(ImVec2(app.rightW, ImGui::GetIO().DisplaySize.y - topH - statusH));
    ImGui::Begin("##right", nullptr,
                 ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_NoResize | ImGuiWindowFlags_NoMove
                 | ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoBringToFrontOnFocus);
    // 审计修复：悬停预览在右栏入口统一重置（原只在普通参数表单内重置，控制行/noParam 等提前返回会残留）
    g_ovHint = OverlayHint{};
    ImGui::TextUnformatted("参数检查器");
    ImGui::Separator();

    if (curSel(app) < 0 || curSel(app) >= (int)curSteps(app).size()) {
        // 审计修复：无选中行时消费并丢弃拾取状态，避免旧坐标之后串行进后来选中的行
        if (!g_pickKey.empty()) { pickPoll(); g_pickKey.clear(); }
        ImGui::TextDisabled("在中间选中一个步骤");
        ImGui::End();
        return;
    }
    ensureFormLoaded(app);
    UiStep& st = curSteps(app)[curSel(app)];
    // 记录当前右栏行上下文（⊕ 拾取开始时据此记录目标行归属）
    g_pickCtx.valid = true;
    g_pickCtx.wasBlock = app.editingBlock;
    g_pickCtx.blockName = app.curBlock;
    g_pickCtx.row = curSel(app);
    g_pickCtx.step = st;

    // 屏幕拾取结果应用（⊕ 点选 / ⊞ 框选；右键=取消不覆盖）
    if (!g_pickKey.empty()) {
        PickResult pr = pickPoll();
        // 审计修复：校验目标行仍是拾取开始时那一行（容器/块名/行号/整行内容），否则丢弃结果
        bool sameTarget = g_pickCtx.valid
            && g_pickCtx.wasBlock == g_pickWasBlock
            && g_pickCtx.blockName == g_pickBlockName
            && g_pickCtx.row == g_pickRow
            && sameStepContent(g_pickCtx.step, g_pickStep);
        if (pr.done || pr.canceled) {
            if (pr.done && sameTarget) {
                auto it = app.form.find(g_pickKey);
                if (it != app.form.end()) {
                    pushUndoSteps(app); // 13：拾取写入前记录撤销点（Ctrl+Z 可回到拾取前）
                    if (pr.w == 0 && pr.h == 0) it->second = pickPointToParam(pr.x, pr.y);
                    else it->second = pickRectToParam(pr.x, pr.y, pr.w, pr.h);
                    app.status = ax::g_cfg.image_Normalized
                        ? "已拾取坐标（归一化已开启：按万分比写入）"
                        : "已拾取坐标（像素）";
                }
            } else if (pr.done) {
                app.status = "拾取坐标已丢弃：目标行在拾取期间发生变化";
            }
            g_pickKey.clear();
        } else if (!sameTarget) {
            // 拾取尚未完成但选中行已变化：立即丢弃，避免之后写入错误行
            g_pickKey.clear();
        }
    }

    // ---- 控制行 ----
    if (!st.ctrl.empty()) {
        ImGui::Text("步骤 %s · 流程控制「%s」", st.id.c_str(), st.ctrl.c_str());
        // 禁用开关：标题右侧放得下才同行（窄栏换行，不挤出窗口）
        formSameLineIfFits(ImGui::CalcTextSize("禁用本行").x + ImGui::GetFrameHeight()
                           + ImGui::GetStyle().ItemInnerSpacing.x);
        {
            // 控制行禁用开关（仅会话内：if=分支体跳过 / else=else体跳过 / loop=整段跳过；保存不写 Excel）
            bool dis = st.disabled;
            if (ImGui::Checkbox("禁用本行", &dis)) {
                pushUndoSteps(app, false, false); // 禁用不持久化，不算「未保存改动」
                st.disabled = dis;
                curLoadedSel(app) = -2;
            }
        }
        if (st.disabled) {
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("已禁用（仅当前会话）：if=分支体跳过 / loop=整段跳过 / else=else体跳过；保存不写入 Excel");
            ImGui::PopStyleColor();
        }
        ImGui::Separator();
        if (st.ctrl == "if") {
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("条件参数（直接布尔 / 表达式 / 反馈布尔引用）：");
            ImGui::PopStyleColor();
            ImGui::SetNextItemWidth(-1);
            ImGui::InputText("##ifparam", &st.param);
            // 控制行参数直接改 st.param（不走 renderParam 的 g_formActivated）：单独记改动
            if (ImGui::IsItemActivated()) pushUndoSteps(app, false, false);
            else if (ImGui::IsItemDeactivatedAfterEdit()) markDirty(app);
            exprCompletionFor(st.param); // '{' 表达式补全
            // 内联表达式语法实时检查（控制行只查表达式，与 validateRow 同规则）
            if (st.param.find('{') != std::string::npos) {
                std::string ee = ax::checkInlineExprPublic(st.param);
                if (!ee.empty()) drawErrBanner("✗ 表达式错误：" + ee);
            }
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("支持：1/0、{1:文本反馈数量<2:3}、文件反馈布尔 等");
            ImGui::PopStyleColor();
            ImGui::Separator();
            formFieldLabel("前延迟(秒)");
            formValueBegin();
            ImGui::SetNextItemWidth(-1.0f);
            ImGui::InputText("##ifpre", &st.pre);
            if (ImGui::IsItemActivated()) pushUndoSteps(app, false, false);
            else if (ImGui::IsItemDeactivatedAfterEdit()) markDirty(app);
            if (!ImGui::IsItemActive()) normalizeFloatText(st.pre);
            formRowGap();
            formFieldLabel("后延迟(秒)");
            formValueBegin();
            ImGui::SetNextItemWidth(-1.0f);
            ImGui::InputText("##ifpost", &st.post);
            if (ImGui::IsItemActivated()) pushUndoSteps(app, false, false);
            else if (ImGui::IsItemDeactivatedAfterEdit()) markDirty(app);
            if (!ImGui::IsItemActive()) normalizeFloatText(st.post);
            formRowGap();
        } else if (st.ctrl == "loop") {
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("循环次数（整数 / 表达式 / 反馈数量）：");
            ImGui::PopStyleColor();
            ImGui::SetNextItemWidth(-1);
            ImGui::InputText("##loopparam", &st.param);
            if (ImGui::IsItemActivated()) pushUndoSteps(app, false, false);
            else if (ImGui::IsItemDeactivatedAfterEdit()) markDirty(app);
            exprCompletionFor(st.param); // '{' 表达式补全
            // 内联表达式语法实时检查（控制行只查表达式，与 validateRow 同规则）
            if (st.param.find('{') != std::string::npos) {
                std::string ee = ax::checkInlineExprPublic(st.param);
                if (!ee.empty()) drawErrBanner("✗ 表达式错误：" + ee);
            }
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("整数=N 次（≤0 按 1 次）；TRUE=无限循环；{1:文件反馈数量} 等；空=1 次");
            ImGui::PopStyleColor();
        } else if (st.ctrl == "else") {
            ImGui::TextDisabled("else 行：不执行常规任务，与配对 if 对齐");
        } else if (st.ctrl == "end") {
            ImGui::TextDisabled("end 行：弹出 if 语句");
        } else if (st.ctrl == "loopend") {
            ImGui::TextDisabled("loopend 行：结束一次循环");
        }
        ImGui::End();
        return;
    }

    // ---- 普通动作行 ----
    const ActionDef* a = findAction(st.action);
    ImGui::Text("步骤 %s · %s", st.id.c_str(), st.action.c_str());
    // 禁用本行一键开关（与工具栏「禁用/启用选中行」等价）；窄栏放不下时换行
    formSameLineIfFits(ImGui::CalcTextSize("禁用本行").x + ImGui::GetFrameHeight()
                       + ImGui::GetStyle().ItemInnerSpacing.x);
    {
        bool dis = st.disabled;
        if (ImGui::Checkbox("禁用本行", &dis)) {
            pushUndoSteps(app, false, false); // 禁用不持久化，不算「未保存改动」
            if (dis && !st.disabled) st.origAction = st.action; // 备份原动作（保存时写回，不破坏 Excel）
            if (!dis && st.disabled) {
                if (st.origAction.empty()) {
                    // 表格里本来就是「无执行」的行：没有可恢复的原动作，保持禁用
                    app.status = "该行来自表格的「无执行」，不能直接启用（请在 Excel 里改动作）";
                    dis = true;
                } else {
                    st.action = st.origAction;
                    st.origAction.clear();
                }
            }
            st.disabled = dis;
            curLoadedSel(app) = -2;
        }
    }
    if (st.disabled) {
        ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
        ImGui::TextWrapped("已禁用：仅供当前会话跳过执行；保存后 Excel 保持原动作，不写入「无执行」");
        ImGui::PopStyleColor();
    }
    // ---- 参数合法性实时判断（编辑后立即显示；位置在右栏顶部，错误用红底横幅醒目提示）----
    if (!st.disabled) {
        std::string ve = validateRow(st);
        if (ve.empty())
            ImGui::TextColored(uiColSuccess(), "✓ 参数合法");
        else
            drawErrBanner("✗ 参数不合法：" + ve);
    }
    if (a && a->feedbackOnly) {
        ImGui::PushStyleColor(ImGuiCol_Text, uiColWarn());
        ImGui::TextWrapped("注意：反馈提取仅供参数/表达式引用，不是执行动作（引擎只写日志）。");
        ImGui::PopStyleColor();
    }
    if (a && !a->doc.empty()) {
        // 只显示第一句（截到第一个「；」或「。」），完整说明 hover 查看，避免长文铺满顶部
        ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
        ImGui::TextWrapped("%s", docFirstSentence(a->doc).c_str());
        if (ImGui::IsItemHovered()) longTooltip(a->doc);
        ImGui::PopStyleColor();
    }
    ImGui::Separator();
    if (!a) {
        ImGui::PushStyleColor(ImGuiCol_Text, uiColError());
        ImGui::TextWrapped("该动作类型不在 Schema 中（导入的老脚本请对照修正）");
        ImGui::PopStyleColor();
        formFieldLabel("原始参数串");
        formValueBegin();
        ImGui::SetNextItemWidth(-1.0f);
        ImGui::InputText("##rawparam", &st.param);
        ImGui::End();
        return;
    }

    if (a->noParam) {
        // 07：无专用参数的动作仍要能设置公共字段（前/后延迟、循环、备注），不能提前 return；
        // 参数循环对空 params 自然跳过，继续渲染下面的公共字段区。
        ImGui::TextWrapped("%s", a->returns.empty() ? "无参数动作" : a->returns.c_str());
        ImGui::Separator();
    }

    // 图片素材缺失黄条（图片识别行；按引擎查找顺序逐个检查）
    if (a->name == "图片识别" && !app.form["image"].empty()) {
        std::string missing, cur;
        for (char ch : app.form["image"] + "|") {
            if (ch == '|') {
                if (!cur.empty() && imageResolvePath(cur).empty())
                    missing += (missing.empty() ? "" : "、") + cur;
                cur.clear();
            } else cur += ch;
        }
        if (!missing.empty()) {
            ImGui::PushTextWrapPos(ImGui::GetContentRegionAvail().x); // 素材名多时自动换行
            ImGui::TextColored(uiColWarn(),
                "⚠ 素材缺失：%s（已查 配置图片目录/exe目录/exe目录\\image，运行时报错跳过）",
                missing.c_str());
            ImGui::PopTextWrapPos();
        }
    }

    // 底部公共字段区高度动态预留：参数表单占剩余高度（内容溢出时表单内部滚动），
    // 下方延迟/循环/备注/编译预览始终完整可见；内容未占满时右栏不会出现滚动条。
    const float bottomH = std::max(120.0f, s_bottomFieldsH);
    ImGui::BeginChild("##form", ImVec2(0, -bottomH), false, ImGuiWindowFlags_HorizontalScrollbar);
    std::string lastGroup;
    bool firstGroup = true;
    bool imgParamActive = false; // 完善：图片识别 image 输入框本帧是否仍在编辑（预览刷新用）
    for (const ParamDef& p : a->params) {
        if (p.group != lastGroup) {
            lastGroup = p.group;
            if (!lastGroup.empty()) {
                // 分组标题：正文色（与灰标签形成层次）+ 下方分隔线；格式「组名 · 说明」
                const char* desc = "";
                if (lastGroup == "基础") desc = "主要参数";
                else if (lastGroup == "时间") desc = "耗时与间隔";
                else if (lastGroup == "匹配") desc = "查找条件";
                else if (lastGroup == "轮询") desc = "时间与区域";
                else if (lastGroup == "引擎") desc = "OCR 引擎与语言";
                if (!firstGroup) ImGui::Spacing();
                const std::string title = desc[0] ? (lastGroup + " · " + desc) : lastGroup;
                ImGui::TextColored(ImGui::GetStyleColorVec4(ImGuiCol_Text), "%s", title.c_str());
                ImGui::Separator();
                firstGroup = false;
            }
        }
        // 窗口操作：切换步骤后收起窗口列表（避免残留上一步骤的缓存列表）
        if (a->name == "窗口操作" && p.key == "title") {
            static std::string s_winStep;
            if (s_winStep != st.id) {
                s_winStep = st.id;
                s_winListOpen = false;
            }
        }
        std::string& v = app.form[p.key];
        const bool missing = p.required && v.empty();
        // 右列控件宽度：-1 = 占满剩余；必填参数始终预留「必填」短标记宽度（宽度恒定，不随填写状态跳变）
        const float wValue = p.required ? -(formRequiredMarkW() + 4.0f) : -1.0f;
        // goto/跳转 的目标步骤下拉（当前容器内；标注 if/loop 块内目标）
        if (p.key == "target") {
            formLabel(p.label, p.required, p.hint);
            formValueBegin();
            ImGui::SetNextItemWidth(wValue);
            const std::string preview = v.empty() ? "选择步骤ID…" : v;
            if (ImGui::BeginCombo("##target", preview.c_str())) {
                std::vector<RowBlock> rbT = computeBlocks(app);
                for (int i = 0; i < (int)curSteps(app).size(); ++i) {
                    if (curSteps(app)[i].id.empty()) continue;
                    std::string lbl = curSteps(app)[i].id;
                    if (rbT[i].depth > 0) lbl += "  ⚠ 位于块内";
                    if (ImGui::Selectable(lbl.c_str(), v == curSteps(app)[i].id))
                        v = curSteps(app)[i].id;
                }
                ImGui::EndCombo();
            }
            if (missing) formRequiredMark();
            formRowGap();
            continue;
        }
        // 宏块：调用宏块的块名下拉（自动识别已有块，也可手动输入）
        if (p.key == "block") {
            formLabel(p.label, p.required, p.hint);
            formValueBegin();
            ImGui::SetNextItemWidth(wValue);
            const std::string preview = v.empty() ? "选择块名…" : v;
            if (ImGui::BeginCombo("##block", preview.c_str())) {
                for (auto& b : app.blocks)
                    if (ImGui::Selectable(b.first.c_str(), v == b.first)) v = b.first;
                if (app.blocks.empty())
                    ImGui::TextDisabled("块列表还没有块（顶栏「块列表」新建）");
                ImGui::EndCombo();
            }
            if (missing) formRequiredMark();
            // 手动输入：右列另起一行（窄栏不再把 Combo+输入框挤在同一行）
            ImGui::SetCursorPosX(kFormLabelW);
            ImGui::SetNextItemWidth(-1.0f);
            ImGui::InputTextWithHint("##blockmanual", "或手动输入", &v);
            if (!v.empty() && !app.blocks.count(v)) {
                ImGui::PushTextWrapPos(ImGui::GetContentRegionAvail().x);
                ImGui::TextColored(uiColWarn(),
                                   "⚠ 块「%s」不存在（运行时将报错跳过；记得先保存块）", v.c_str());
                ImGui::PopTextWrapPos();
            }
            formRowGap();
            continue;
        }
        // 12：移动耗时只在「模拟移动」勾选时生效。仅当动作本身有 sim 参数才联动
        //（滚轮滑动等只有 dur 没有 sim 的动作不能被误禁用）；大小写与 Bool 控件一致
        bool durDisabled = false;
        if (p.key == "dur") {
            const bool hasSim = std::any_of(a->params.begin(), a->params.end(),
                                            [](const ParamDef& q) { return q.key == "sim"; });
            if (hasSim) {
                auto itSim = app.form.find("sim");
                std::string sim = (itSim != app.form.end()) ? itSim->second : std::string();
                for (auto& c : sim) c = (char)tolower((unsigned char)c);
                durDisabled = sim.empty() || sim == "0" || sim == "false" || sim == "no" || sim == "off";
            }
        }
        if (durDisabled) ImGui::BeginDisabled();
        const bool act = renderParam(p, v, missing, &app, a);
        if (durDisabled) {
            ImGui::EndDisabled();
            if (ImGui::IsItemHovered(ImGuiHoveredFlags_AllowWhenDisabled))
                ImGui::SetTooltip("模拟移动未勾选：移动耗时不会生效（勾选后自动恢复）");
        }
        // 13：参数控件开始编辑时记录一次撤销（由 renderParam 内部的控件逐项置位，避免组合控件漏记）
        if (g_formActivated) {
            g_formActivated = false;
            pushUndoSteps(app);
        }
        if (p.key == "image") imgParamActive = act; // 完善：紧跟图片输入框取编辑状态
    }
    // 完善：图片识别行在参数表单下方显示参数中的素材缩略图（其它动作的参数表单不受影响）
    if (a->name == "图片识别")
        drawImagePreviewStrip(st, app.form["image"], imgParamActive);
    // 文件删除"名称空=删整个文件夹"→ 红色横幅 + 勾选确认（设置里可跳过二次确认）
    if (a->name == "文件删除" && app.form["spec"].empty()) {
        ImGui::Separator();
        ImGui::PushStyleColor(ImGuiCol_Text, uiColError());
        ImGui::TextWrapped("⚠ 名称/类型为空 = 删除整个文件夹（进回收站）！");
        ImGui::PopStyleColor();
        if (uiPrefs().deleteSkipConfirm) {
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::TextWrapped("已按设置「删除文件前二次确认」关闭时跳过确认（设置 → 本机偏好 → 备份与文件操作 可开启）");
            ImGui::PopStyleColor();
        } else {
            bool ack = ackDeleteValid(st, app.form["path"]);
            if (ImGui::Checkbox("我已知晓（删除文件为危险操作）", &ack)) {
                st.ackFolderDelPath = ack ? app.form["path"] : std::string();
            }
            ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
            ImGui::SameLine();
            ImGui::TextDisabled("（每次打开 AutoX 都需要重新勾选）");
            ImGui::PopStyleColor();
        }
    }
    // 返回值说明条（长文本自动换行，不出现横向溢出）
    if (!a->returns.empty() && !a->noParam) { // 07：noParam 的 returns 已在上方作说明显示，避免重复
        ImGui::Separator();
        ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
        ImGui::TextWrapped("返回：%s", a->returns.c_str());
        if (ImGui::IsItemHovered()) longTooltip(a->returns);
        ImGui::PopStyleColor();
    }
    // 示例（灰字；按行显示每条一行，放在返回值说明下方）
    if (!a->example.empty()) {
        if (a->returns.empty()) ImGui::Separator();
        ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
        const std::string& ex = a->example;
        size_t start = 0;
        while (start <= ex.size()) {
            const size_t pos = ex.find('\n', start);
            const std::string line = ex.substr(start, pos == std::string::npos ? std::string::npos : pos - start);
            if (!line.empty()) ImGui::TextWrapped("%s", line.c_str());
            if (pos == std::string::npos) break;
            start = pos + 1;
        }
        ImGui::PopStyleColor();
    }
    ImGui::EndChild();
    // 记录底部公共字段区起点（EndChild 后光标，窗口内容坐标）；画完本帧后用其高度更新预留值
    const float bottomY0 = ImGui::GetCursorPosY();

    // ---- 行公共字段（固定在右栏底部，不随参数表单滚动）----
    ImGui::Separator();
    formFieldLabel("前延迟(秒)");
    formValueBegin();
    ImGui::SetNextItemWidth(-1.0f);
    ImGui::InputText("##pre", &st.pre);
    if (ImGui::IsItemActivated()) pushUndoSteps(app); // 13：字段编辑进入统一撤销
    if (!ImGui::IsItemActive()) normalizeFloatText(st.pre);
    {
        double dv = 0.0;
        if (!parseFullDouble(st.pre, dv) || dv < 0.0 || dv > 3600.0) {
            ImGui::PushTextWrapPos(0.0f);
            ImGui::TextColored(uiColError(), "前延迟必须是 0~3600 的数字（空=不等待）");
            ImGui::PopTextWrapPos();
        }
    }
    formRowGap();

    formFieldLabel("后延迟(秒)");
    formValueBegin();
    ImGui::SetNextItemWidth(-1.0f);
    ImGui::InputText("##post", &st.post);
    if (ImGui::IsItemActivated()) pushUndoSteps(app); // 13
    if (!ImGui::IsItemActive()) normalizeFloatText(st.post);
    {
        double dv = 0.0;
        if (!parseFullDouble(st.post, dv) || dv < 0.0 || dv > 3600.0) {
            ImGui::PushTextWrapPos(0.0f);
            ImGui::TextColored(uiColError(), "后延迟必须是 0~3600 的数字（空=不等待）");
            ImGui::PopTextWrapPos();
        }
    }
    formRowGap();

    // 循环次数：跳转/停止类动作的 G 列不生效 → 输入框置灰
    formFieldLabel("循环本行次数");
    formValueBegin();
    {
        const float tipW = ImGui::CalcTextSize("空=1 次").x + 8.0f;
        ImGui::SetNextItemWidth(-(tipW + 4.0f));
        const bool loopOk = !(st.action == "goto" || st.action == "跳转"
                           || st.action == "stop" || st.action == "强行停止");
        if (!loopOk) ImGui::BeginDisabled();
        ImGui::InputText("##loop", &st.loop);
        if (!loopOk) {
            ImGui::EndDisabled();
            if (ImGui::IsItemHovered(ImGuiHoveredFlags_AllowWhenDisabled))
                ImGui::SetTooltip("该动作的循环次数(G 列)不生效");
        }
        if (ImGui::IsItemActivated()) pushUndoSteps(app); // 13
        ImGui::SameLine();
        ImGui::TextDisabled("空=1 次");
    }
    {
        long long lv = 0;
        if (!parseFullInt(st.loop, lv) || lv < -1 || lv > 100000) {
            ImGui::PushTextWrapPos(0.0f);
            ImGui::TextColored(uiColError(), "循环次数必须是 -1~100000 的整数（空=1 次，-1=无限）");
            ImGui::PopTextWrapPos();
        }
    }
    formRowGap();

    formFieldLabel("用法备注");
    formValueBegin();
    ImGui::SetNextItemWidth(-1.0f);
    ImGui::InputText("##remark", &st.remark);
    if (ImGui::IsItemActivated()) pushUndoSteps(app); // 13

    // ---- 编译预览（表单 ⇄ 参数串 实时同步）----
    // 编译前把表单里浮点段规范化：输入框仍激活时直接保存，也不会把 ".1" 存进 Excel。
    // 注意：仅当没有输入框处于编辑状态时才改（激活中改 string 会与 ImGui 编辑状态打架，
    // 导致字符被吞/回滚——.1 补全失效的根因）；失焦后的下一帧再补。
    bool normChanged = false; // 只是 ".1"→"0.1" 这类规范化：不算编辑，不置脏/不产生撤销点
    if (!ImGui::IsAnyItemActive()) {
        for (const ParamDef& p : a->params) {
            if (p.type != ParamType::Float) continue;
            const std::string before = app.form[p.key];
            normalizeFloatText(app.form[p.key]);
            if (app.form[p.key] != before) normChanged = true;
        }
    }
    // 03：只有表单真的变了才回写 st.param（浏览/点选旧行不再改写原参数，多余尾段保留）。
    // 切换行时只刷新快照、不编译：原串原样保留，直到用户实际编辑某个字段。
    static std::map<std::string, std::string> s_formSnapshot;
    static int s_formSnapRow = -2;
    static bool s_formSnapBlock = false;
    static std::string s_formSnapBlockName; // 块名也参与快照键：块 A/B 同名行切换时不能误判为「表单已变」
    const int formRowNow = curSel(app);
    if (s_formSnapRow != formRowNow || s_formSnapBlock != app.editingBlock
        || s_formSnapBlockName != app.curBlock) {
        s_formSnapshot = app.form;
        s_formSnapRow = formRowNow;
        s_formSnapBlock = app.editingBlock;
        s_formSnapBlockName = app.curBlock;
    } else if (s_formSnapshot != app.form) {
        if (normChanged) {
            // 纯浮点规范化：同步快照即可，不当作编辑（否则点开一行浏览就变脏、切表就弹询问）
            s_formSnapshot = app.form;
        } else {
            // 真实编辑（下拉/手动输入/表达式补全/数字框）：先记撤销快照，再回写参数串
            pushUndoSteps(app); // 内含 markDirty
            st.param = compileKeepExtras(*a, app.form, st.param);
            s_formSnapshot = app.form;
        }
    }
    ImGui::Separator();
    ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
    ImGui::TextWrapped("编译预览（与 Excel E 列同格式）");
    ImGui::PopStyleColor();
    ImGui::SetNextItemWidth(-1);
    ImGui::InputText("##preview", &st.param, ImGuiInputTextFlags_ReadOnly);
    s_bottomFieldsH = std::max(120.0f, ImGui::GetCursorPosY() - bottomY0 + 2.0f);
    ImGui::End();
}

// ================= 状态栏 =================

static void drawStatusBar(UiApp& app) {
    const float statusH = uiStatusBarHeight();
    ImGui::SetNextWindowPos(ImVec2(0, ImGui::GetIO().DisplaySize.y - statusH));
    ImGui::SetNextWindowSize(ImVec2(ImGui::GetIO().DisplaySize.x, statusH));
    // 状态栏内容垂直居中（同顶栏：对称上下 padding 留白）
    const float padY = std::max(0.0f, (statusH - ImGui::GetTextLineHeight()) * 0.5f);
    ImGui::PushStyleVar(ImGuiStyleVar_WindowPadding, ImVec2(8.0f, padY));
    ImGui::Begin("##status", nullptr,
                 ImGuiWindowFlags_NoTitleBar | ImGuiWindowFlags_NoResize | ImGuiWindowFlags_NoMove
                 | ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoScrollbar
                 | ImGuiWindowFlags_NoBringToFrontOnFocus);
    std::string err = balanceError(app);
    int ifN = 0, loopN = 0;
    for (auto& s : curSteps(app)) { if (s.ctrl == "if") ++ifN; else if (s.ctrl == "loop") ++loopN; }
    ImGui::Text("共 %d 步 · if×%d · loop×%d", (int)curSteps(app).size(), ifN, loopN);
    ImGui::SameLine();
    if (err.empty()) ImGui::TextColored(uiColSuccess(), "配平正常");
    else ImGui::TextColored(uiColError(), "配平异常：%s", err.c_str());
    // 状态消息（打开/保存/运行结果等）与图片目录警告都可能把状态栏内容拉长：统一记录最后一项的真实右边界
    float statusEndX = 0.0f;
    // 图片素材目录黄标（配置表指定了目录但目录不存在）
    if (!ax::g_cfg.image_dir.empty()
        && GetFileAttributesW(ax::utf8ToWstring(ax::g_cfg.image_dir).c_str()) == INVALID_FILE_ATTRIBUTES) {
        ImGui::SameLine();
        ImGui::TextColored(uiColWarn(),
            "⚠ 图片目录不存在：%s（设置窗口改「图片存放位置」）", ax::g_cfg.image_dir.c_str());
        statusEndX = ImGui::GetItemRectMax().x;
    }
    if (!app.status.empty()) {
        ImGui::SameLine();
        ImGui::TextColored(uiColWarn(), "%s", app.status.c_str());
        statusEndX = ImGui::GetItemRectMax().x; // 状态文本真实右边界（不能用光标位置判断，会恒为行首）
    }
    // 右侧固定提示：只在剩余空间足够时显示；status 很长时直接省略，避免两段文字重叠
    {
        const float tipW = ImGui::CalcTextSize("停止热键 ESC · 表单⇄参数串实时同步").x;
        const float tipX = ImGui::GetWindowWidth() - tipW - 10.0f;
        if (tipX > statusEndX + 8.0f) {
            ImGui::SameLine(tipX);
            ImGui::TextDisabled("停止热键 ESC · 表单⇄参数串实时同步");
        }
    }
    ImGui::End();
    ImGui::PopStyleVar(); // drawStatusBar 的 WindowPadding
}

// ================= 表达式试算器（调试工具） =================

// 试算器状态：模拟反馈值（空 = 不覆盖，试算用真实反馈；可填数字/反馈变量关键字/表达式）
static struct {
    std::string expr;      // 表达式输入
    std::string result;    // 求值结果
    std::string err;       // 语法预检错误（红字）
    std::string testText;  // {0:正则} 测试文本（也作为「文本反馈文本」的模拟值）
    bool useSim = false;   // 启用模拟值
    std::string simTextCount, simTextBool, simImgCount, simImgBool,
                simFileCount, simFileBool, simFilePath, simExprNum,
                simTextPosX, simTextPosY, simImgPosX, simImgPosY;
} g_calc;

static void drawCalcWin(UiApp& app) {
    if (!app.showCalc) return;
    ImGui::SetNextWindowSize(ImVec2(700, 660), ImGuiCond_FirstUseEver);
    ImGui::Begin("试算器", &app.showCalc, ImGuiWindowFlags_NoCollapse);

    // P1-5：运行/保存/录制期间不读/写共享反馈。BeginDisabled 只禁用交互，仍会读取运行线程
    // 正在写入的 g_cfg 反馈（数据竞争）；忙碌时只显示提示并直接返回，不进任何反馈读取/求值路径。
    if (sheetBusyNow(app)) {
        ImGui::TextColored(uiColWarn(), "运行/保存/录制中，试算器暂停（避免与引擎共享反馈并发；结束后可用）");
        ImGui::End();
        return;
    }

    // ---- 表达式输入 + 试算 ----
    ImGui::TextUnformatted("表达式（与参数串内联表达式同一套规则，回车试算）：");
    ImGui::SetNextItemWidth(-170); // 留出右侧 试算/清空 按钮
    bool go = ImGui::InputTextWithHint("##calc", "如 1+2*3 或 {1:文本反馈数量+1} 或 {2:文件反馈路径}",
                                       &g_calc.expr, ImGuiInputTextFlags_EnterReturnsTrue);
    exprCompletionFor(g_calc.expr); // '{' 表达式补全
    ImGui::SameLine();
    if (ImGui::Button("试算") && !g_calc.expr.empty()) go = true;
    ImGui::SameLine();
    if (ImGui::Button("清空")) { g_calc.expr.clear(); g_calc.result.clear(); g_calc.err.clear(); }

    if (go && !g_calc.expr.empty()) {
        // ① 语法预检（裸算术自动包 {1:}；与参数校验同一套 checkInlineExprPublic，非法直接红字不静默）
        std::string chk = g_calc.expr.find('{') == std::string::npos
                          ? ("{1:" + g_calc.expr + "}") : g_calc.expr;
        g_calc.err = ax::checkInlineExprPublic(chk);
        if (g_calc.err.empty()) {
            // ② 保存反馈 → 应用模拟值/正则测试文本 → 求值 → 还原（防污染运行中脚本）
            auto& fb  = ax::g_cfg.text_feedback;
            auto& ifb = ax::g_cfg.image_feedback;
            auto& ffb = ax::g_cfg.File_Findback;
            std::string svText = fb.text, svExprText = fb.expr_text, svPath = ffb.path;
            double svExprNum = fb.expr_number;
            int svTc = fb.count, svIc = ifb.count, svFc = ffb.count;
            bool svTb = fb.found, svIb = ifb.found, svFb = ffb.found;
            auto svTp = fb.pos, svIp = ifb.pos;
            // 模拟值代入管线：含 { } → 表达式求值（结果去掉 resolveInline 的包裹引号）；
            // 裸文本 → 反馈关键字代入（{2:拼接} 语义）。支持数字 / 变量关键字 / 表达式。
            auto simResolve = [&](const std::string& raw) -> std::string {
                if (raw.empty()) return raw;
                std::string t;
                if (raw.find('{') != std::string::npos) {
                    t = ax::evalExprPublic(raw);
                    if (t.size() >= 2 && t.front() == '"' && t.back() == '"')
                        t = t.substr(1, t.size() - 2);
                } else {
                    t = ax::substituteRefsPublic(raw);
                }
                return t;
            };
            auto simSetInt = [&](const std::string& raw, int& dst) {
                std::string t = simResolve(raw);
                if (!t.empty()) { try { dst = std::stoi(t); } catch (...) {} }
            };
            auto simSetDbl = [&](const std::string& raw, double& dst) {
                std::string t = simResolve(raw);
                if (!t.empty()) { try { dst = std::stod(t); } catch (...) {} }
            };
            auto simSetBool = [&](const std::string& raw, bool& dst) {
                std::string t = simResolve(raw);
                if (!t.empty()) dst = ax::ParamParser::toBool(t, false);
            };
            if (g_calc.useSim) {
                if (!g_calc.testText.empty()) fb.text = g_calc.testText;
                simSetInt(g_calc.simTextCount, fb.count);
                simSetBool(g_calc.simTextBool, fb.found);
                simSetInt(g_calc.simTextPosX, fb.pos.x);
                simSetInt(g_calc.simTextPosY, fb.pos.y);
                simSetInt(g_calc.simImgCount, ifb.count);
                simSetBool(g_calc.simImgBool, ifb.found);
                simSetInt(g_calc.simImgPosX, ifb.pos.x);
                simSetInt(g_calc.simImgPosY, ifb.pos.y);
                simSetInt(g_calc.simFileCount, ffb.count);
                simSetBool(g_calc.simFileBool, ffb.found);
                std::string tPath = simResolve(g_calc.simFilePath);
                if (!tPath.empty()) ffb.path = tPath;
                simSetDbl(g_calc.simExprNum, fb.expr_number);
            }
            g_calc.result = ax::evalExprPublic(g_calc.expr);
            fb.text = svText; fb.expr_text = svExprText; fb.expr_number = svExprNum;
            fb.count = svTc; fb.found = svTb;
            ifb.count = svIc; ifb.found = svIb;
            ffb.count = svFc; ffb.found = svFb; ffb.path = svPath;
            fb.pos = svTp; ifb.pos = svIp;
        }
    }
    if (!g_calc.err.empty())
        ImGui::TextColored(uiColError(), "✗ 语法错误：%s", g_calc.err.c_str());
    else if (!g_calc.result.empty())
        ImGui::TextColored(uiColSuccess(), "结果：%s", g_calc.result.c_str());
    else
        ImGui::TextDisabled("（输入表达式后回车试算）");

    ImGui::Separator();
    // ---- {0:正则} 测试文本 ----
    ImGui::TextUnformatted("正则测试文本（{0:正则} 匹配此文本；同时作为「文本反馈文本」的模拟值，空=用真实反馈；与下方表格「文本反馈文本」模拟值栏互通）：");
    ImGui::SetNextItemWidth(-1);
    ImGui::InputTextMultiline("##regextest", &g_calc.testText, ImVec2(0, 44));

    // ---- 模拟开关 + 反馈变量面板（真实值每帧刷新，运行中可实时观察）----
    ImGui::Checkbox("启用模拟值（勾选后试算按右侧模拟值代入，不污染真实反馈）", &g_calc.useSim);
    const ax::TextFeed& fb = ax::g_cfg.text_feedback;
    const ax::ImageFeed& ifb = ax::g_cfg.image_feedback;
    const ax::FileFindFeed& ffb = ax::g_cfg.File_Findback;
    if (ImGui::BeginTable("##feedtable", 3, ImGuiTableFlags_RowBg)) {
        ImGui::TableSetupColumn("反馈变量", ImGuiTableColumnFlags_WidthFixed, 130.0f);
        ImGui::TableSetupColumn("当前真实值", ImGuiTableColumnFlags_WidthStretch);
        ImGui::TableSetupColumn("模拟值", ImGuiTableColumnFlags_WidthFixed, 150.0f);
        ImGui::TableHeadersRow();
        auto cut = [](const std::string& s, size_t n) {
            return s.size() > n ? s.substr(0, n) + "…" : s;
        };
        auto rowName = [](const char* name) {
            ImGui::TableNextRow();
            ImGui::TableSetColumnIndex(0); ImGui::TextUnformatted(name);
            ImGui::TableSetColumnIndex(1);
        };
        auto rowReal = [](const std::string& real) {
            ImGui::TextDisabled("%s", real.c_str());
        };
        auto simInput = [](const char* id, std::string& v) {
            ImGui::TableSetColumnIndex(2);
            ImGui::SetNextItemWidth(-1);
            ImGui::PushID(id);
            ImGui::InputTextWithHint("##sim", "可自定义变量", &v);
            ImGui::PopID();
        };
        auto simInputXY = [](const char* id, std::string& vx, std::string& vy) {
            ImGui::TableSetColumnIndex(2);
            ImGui::PushID(id);
            ImGui::SetNextItemWidth(64);
            ImGui::InputTextWithHint("##x", "X", &vx);
            ImGui::SameLine();
            ImGui::SetNextItemWidth(64);
            ImGui::InputTextWithHint("##y", "Y", &vy);
            ImGui::PopID();
        };
        // 文本反馈
        rowName("文本反馈数量"); rowReal(std::to_string(fb.count));
        simInput("tc", g_calc.simTextCount);
        rowName("文本反馈布尔"); rowReal(fb.found ? "真(1)" : "假(0)");
        simInput("tb", g_calc.simTextBool);
        rowName("文本反馈位置"); rowReal("X" + std::to_string(fb.pos.x) + "Y" + std::to_string(fb.pos.y));
        simInputXY("tp", g_calc.simTextPosX, g_calc.simTextPosY);
        rowName("文本反馈文本"); rowReal(fb.text.empty() ? "（空）" : cut(fb.text, 30));
        simInput("tt", g_calc.testText);
        // 图片反馈
        rowName("图片反馈数量"); rowReal(std::to_string(ifb.count));
        simInput("ic", g_calc.simImgCount);
        rowName("图片反馈布尔"); rowReal(ifb.found ? "真(1)" : "假(0)");
        simInput("ib", g_calc.simImgBool);
        rowName("图片反馈位置"); rowReal("X" + std::to_string(ifb.pos.x) + "Y" + std::to_string(ifb.pos.y));
        simInputXY("ip", g_calc.simImgPosX, g_calc.simImgPosY);
        // 文件反馈
        rowName("文件反馈数量"); rowReal(std::to_string(ffb.count));
        simInput("fc", g_calc.simFileCount);
        rowName("文件反馈布尔"); rowReal(ffb.found ? "真(1)" : "假(0)");
        simInput("fbf", g_calc.simFileBool);
        rowName("文件反馈路径"); rowReal(ffb.path.empty() ? "（空）" : cut(ffb.path, 30));
        simInput("fp", g_calc.simFilePath);
        // 表达式结果（「表达式结果」关键字引用）
        rowName("表达式结果"); rowReal(std::to_string(fb.expr_number));
        simInput("en", g_calc.simExprNum);
        ImGui::EndTable();
    }

    ImGui::Separator();
    ImGui::TextUnformatted("反馈引用（按钮按来源分组，显示当前值，点击插入）：");
    auto cutv = [](const std::string& s, size_t n) {
        return s.size() > n ? s.substr(0, n) + "…" : s;
    };
    auto refBtn = [&](const char* id, const std::string& name, const std::string& val, const char* ins) {
        std::string lbl = name + "=" + (val.empty() ? "（空）" : val);
        ImGui::SameLine(0.0f, 6.0f);
        ImGui::PushID(id);
        if (ImGui::SmallButton(lbl.c_str())) g_calc.expr += ins;
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("点击插入 %s", ins);
        ImGui::PopID();
    };
    ImGui::TextUnformatted("文本：");
    refBtn("tb", "布尔", fb.found ? "1" : "0", "{1:文本反馈布尔}");
    refBtn("tn", "数量", std::to_string(fb.count), "{1:文本反馈数量}");
    refBtn("tt", "文本", cutv(fb.text, 8), "{2:文本反馈文本}");
    refBtn("tp", "位置", "X" + std::to_string(fb.pos.x) + "Y" + std::to_string(fb.pos.y), "{2:文本反馈位置}");
    ImGui::TextUnformatted("图片：");
    refBtn("ib", "布尔", ifb.found ? "1" : "0", "{1:图片反馈布尔}");
    refBtn("in", "数量", std::to_string(ifb.count), "{1:图片反馈数量}");
    refBtn("ip", "位置", "X" + std::to_string(ifb.pos.x) + "Y" + std::to_string(ifb.pos.y), "{2:图片反馈位置}");
    ImGui::TextUnformatted("文件：");
    refBtn("fb2", "布尔", ffb.found ? "1" : "0", "{1:文件反馈布尔}");
    refBtn("fn", "数量", std::to_string(ffb.count), "{1:文件反馈数量}");
    refBtn("fp", "路径", cutv(ffb.path, 12), "{2:文件反馈路径}");
    ImGui::Separator();
    ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_TextDisabled));
    ImGui::TextWrapped("操作号：0=正则提取（从最近一次反馈文本里匹配）· 1=算术/比较（四则、括号、< <= > >= == !=）· 2=文本拼接（反馈代入）");
    ImGui::TextWrapped("试算不会污染正在运行脚本的反馈（试算前后自动还原）；模拟值可填数字、反馈变量关键字（如 图片反馈数量）或表达式（如 {1:文本反馈数量+1}），位置栏位分别填 X/Y");
    ImGui::PopStyleColor();
    ImGui::End();
}

// ================= 块列表窗口（宏块，夹层格式） =================

static void drawBlocksWin(UiApp& app) {
    if (!app.showBlocks) return;
    static std::set<std::string> s_ackBlockDel; // 删除块二次确认
    ImGui::SetNextWindowSize(ImVec2(560, 420), ImGuiCond_FirstUseEver);
    ImGui::Begin("块列表（存储于「块列表」表）", &app.showBlocks, ImGuiWindowFlags_NoCollapse);
    static char newName[128] = "";
    ImGui::SetNextItemWidth(180);
    // 回车直接创建（中文输入法组合提交时 newName 才有值）
    bool enterNew = ImGui::InputTextWithHint("##newname", "新块名（如 领取任务）", newName,
                                             sizeof(newName), ImGuiInputTextFlags_EnterReturnsTrue);
    ImGui::SameLine();
    bool clickNew = ImGui::Button("新建块");
    if ((enterNew || clickNew) && newName[0]) {
        std::string nm = newName;
        while (!nm.empty() && (nm.back() == ' ')) nm.pop_back();
        if (!nm.empty() && !app.blocks.count(nm)) {
            // 审计修复：块级操作快照包含 blocks，Ctrl+Z 可撤销新建块（原快照不含块表，会回退主流程参数编辑）
            pushUndoSteps(app, true);
            app.blocks[nm] = {}; // 块存 blocks（保存时写「块列表」表）
            app.status = "已新建块「" + nm + "」（点「编辑」进入块编辑界面）";
        } else if (app.blocks.count(nm)) {
            app.status = "块「" + nm + "」已存在";
        }
        newName[0] = 0;
    }
    ImGui::Separator();
    // 审计修复：删除块改为先收集、循环结束后统一 erase（原实现在 range-for 内 erase 后继续用 b.first，悬空引用 UB）
    std::string pendingDelBlock;
    for (auto& b : app.blocks) {
        char lbl[300];
        std::snprintf(lbl, sizeof(lbl), "%s（%d 步）", b.first.c_str(), (int)b.second.size());
        ImGui::PushID(b.first.c_str());
        // 块名用普通文本显示（Selectable 热区会占满整行、把后面的按钮挤出窗口点不到）
        ImGui::TextUnformatted(lbl);
        ImGui::SameLine();
        if (ImGui::SmallButton("编辑")) {
            // 进入块独立编辑界面（主列表临时切换为该块内容）
            app.editingBlock = true;
            app.curBlock = b.first;
            app.blockSel = b.second.empty() ? -1 : 0;
            app.blockSelSet.clear();
            if (app.blockSel >= 0) app.blockSelSet.insert(app.blockSel);
            app.loadedSel = -2;      // 两个表单缓存都失效：防止块表单串行覆盖主表行参数
            app.blockLoadedSel = -2;
            app.showBlocks = false;
        }
        ImGui::SameLine();
        if (s_ackBlockDel.count(b.first)) {
            if (ImGui::SmallButton("确认删除")) pendingDelBlock = b.first; // 循环结束后统一删除
            ImGui::SameLine();
            if (ImGui::SmallButton("取消")) s_ackBlockDel.erase(b.first);
        } else {
            if (ImGui::SmallButton("删除")) s_ackBlockDel.insert(b.first);
        }
        ImGui::PopID();
    }
    if (!pendingDelBlock.empty()) {
        // 审计修复：块级操作快照包含 blocks（Ctrl+Z 可撤销删除；删除后退出对应块编辑状态）
        pushUndoSteps(app, true);
        app.blocks.erase(pendingDelBlock);
        if (app.editingBlock && app.curBlock == pendingDelBlock) { app.editingBlock = false; app.curBlock.clear(); app.loadedSel = -2; app.blockLoadedSel = -2; }
        s_ackBlockDel.erase(pendingDelBlock);
        // 审计修复2：清展开状态，重建同名块不再自动展开（L7）
        s_expandedBlocks.erase(pendingDelBlock);
        app.status = "已删除块「" + pendingDelBlock + "」";
    }
    ImGui::Separator();
    ImGui::TextDisabled("块存储在「块列表」表（夹层格式：块名_Start … 块名_End），主表用「调用宏块」动作引用；");
    ImGui::TextDisabled("主列表里「调用宏块」参数填对块名 → 金色块行：右键单击展开内容预览，右键双击进入编辑；");
    ImGui::TextDisabled("块不能嵌套（块内不允许调用宏块）。");
    ImGui::End();
}

// ================= 入口 =================

void drawAll(UiApp& app) {
    // 主题：首帧从 Temp\theme.txt 载入（顶部下拉改主题立即持久化）；七彩主题逐帧渐变
    static bool s_themeLoaded = false;
    if (!s_themeLoaded) { loadTheme(); s_themeLoaded = true; }
    updateRainbowColors();
    // 审计修复：curBlock 失效（块被删除/撤销到不存在）时退出块编辑，避免 curSteps 隐式插入空块
    if (app.editingBlock && !app.blocks.count(app.curBlock)) {
        app.editingBlock = false;
        app.curBlock.clear();
        app.loadedSel = -2;
        app.blockLoadedSel = -2;
        app.status = "当前编辑的块已不存在，已返回主流程列表";
    }
    // 审计修复：每帧按窗口宽度联合夹紧左右栏，保证中栏最窄 240（拖拽/窗口缩放都生效）
    clampPanelWidths(app);
    // 录制（试做模块）：主线程消费钩子事件生成步骤
    if (app.recording) {
        recPoll(app);
        if (!recActive()) app.recording = false;
    }
    // 运行状态轮询（行高亮/结束/日志）
    runPoll(app);
    // 单行试运行线程收尾（结果写 status）
    runSinglePoll(app);
    // Ctrl+, 打开/关闭设置窗口
    if (ImGui::IsKeyPressed(ImGuiKey_Comma, false) && ImGui::GetIO().KeyCtrl)
        app.showSettings = !app.showSettings;
    // Ctrl+S / Shift+S 保存文档（任务表 + 块；配置表只在设置窗口「保存到配置表」单独保存）
    if (!ImGui::GetIO().WantTextInput
        && !ImGui::IsPopupOpen("", ImGuiPopupFlags_AnyPopupId) // P2-6：弹窗打开时快捷键不生效
        && !ImGui::IsDragDropActive() // P2-6：拖拽中不保存（避免保存落点提交前的顺序）
        && ((ImGui::GetIO().KeyCtrl && ImGui::IsKeyPressed(ImGuiKey_S, false))
            || (ImGui::GetIO().KeyShift && ImGui::IsKeyPressed(ImGuiKey_S, false)))) {
        // B1：与「保存表格」按钮同一前置检查——无当前工作表时 saveAsync 会拒绝，
        // 不能先改写 scriptPath（否则下次不再弹另存为，用户会以为已保存）。
        if (app.currentSheet.empty()) {
            app.status = "当前未打开工作簿/未选择工作表，已取消保存（请先打开已有工作簿）";
        } else {
            std::string p;
            if (resolveSavePath(app, p)) {
                app.scriptPath = p;
                // 表名保留（同「保存表格」按钮）：清空会让保存按默认规则写第一张
                saveAsync(app, false); // 后台保存，UI 不冻结
            }
        }
    }
    // 后台保存线程收尾（状态/保存后自动运行）
    savePoll(app);
    drawTopBar(app);
    drawSheetSwitchWindow(app); // 切换确认条：必须在 drawTopBar 作用域之外
    drawSheetManagerWin(app);   // 执行方案管理（下拉「更多设置…」）
    drawLeft(app);
    drawCenter(app);
    drawRight(app);
    drawStatusBar(app);
    // 设置窗口（额外窗口，按「配置设置界面设计文档」）
    if (app.showSettings) drawSettings(app);
    // 块列表窗口（宏块，试做模块）
    drawBlocksWin(app);
    // 表达式试算器 / 图片库 / 日志面板（试做模块）
    drawCalcWin(app);
    drawImageLib(app);
    drawLogWin(app);
    // 运行中窗口（日志尾 + 停止）
    drawRunWindow(app);
    overlaySet(g_ovHint); // 屏幕悬停预览（十字点/矩形+坐标）
}

// ================= 运行前：整目录删除确认 =================

// 步骤是否为「文件删除 + 名称/类型为空」；path 输出目标路径
static bool folderDeletePath(const UiStep& s, std::string& path) {
    if (!s.ctrl.empty() || s.action != "文件删除") return false;
    const ActionDef* a = findAction(s.action);
    if (!a) return false;
    auto f = decompileParam(*a, s.param);
    auto it = f.find("spec");
    if (it == f.end() || !it->second.empty()) return false; // 有筛选条件 = 删文件，不是整目录
    auto pit = f.find("path");
    path = (pit == f.end()) ? std::string() : pit->second;
    // 路径为空不算"整目录删除"：交给 validateRow 的必填校验；否则会出现"运行被拦但无法勾选确认"的死角
    if (path.empty()) return false;
    return true;
}

bool uiStepFolderDeleteUnacked(const UiStep& s, std::string& detail) {
    if (uiPrefs().deleteSkipConfirm) return false;
    if (s.disabled) return false; // 禁用行运行时不执行，不拦截
    std::string path;
    if (!folderDeletePath(s, path)) return false;
    if (ackDeleteValid(s, path)) return false;
    detail = s.id + "（" + (path.empty() ? std::string("路径为空") : path) + "）";
    return true;
}

bool uiHasUnackedFolderDelete(const UiApp& app, std::string& detail) {
    if (uiPrefs().deleteSkipConfirm) return false;
    detail.clear();
    for (const auto& s : app.steps)
        if (uiStepFolderDeleteUnacked(s, detail)) return true;
    for (const auto& b : app.blocks)
        for (const auto& s : b.second)
            if (uiStepFolderDeleteUnacked(s, detail)) return true;
    return false;
}

} // namespace axui
