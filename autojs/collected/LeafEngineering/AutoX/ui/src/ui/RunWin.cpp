#include "ui/RunWin.h"
#include "ui/ExcelSync.h"
#include "ui/Schema.h"
#include "ui/SettingsWin.h" // settingsOnFileSaved
#include "ui/Recorder.h"   // recStop（退出收尾）
#include "ui/UiRender.h"   // 主题感知语义色（浅色主题下状态文字用深色版本）
#include "core/App.h"
#include "core/Config.h"
#include "core/Logger.h"
#include "script/Executor.h"
#include "script/XlsxWriter.h" // 运行临时表格（run_save=True + 禁用行）
#include "imgui.h"
#include <Windows.h>
#include <atomic>
#include <fstream>
#include <memory>
#include <set>
#include <thread>

namespace axui {

// run_save=True 且存在禁用行时：运行用临时表格路径（运行结束后删除；空 = 不用临时表）
static std::string g_runTempXlsx;
// run_save=False 时生成的运行 CSV（带 PID；运行结束后删除，避免 Temp 每次会话累积）
static std::string g_runTempCsv;

static std::atomic<int>  g_curRow{ -1 };
static std::thread       g_thread;
static std::atomic<bool> g_done{ true };
static bool              g_joined = true;
static bool              g_showWin = false; // 运行结束后保留窗口展示结果（用户手动关）
static std::string       g_runStatus;
static std::string       g_logTail;
static double            g_lastLogRead = 0;
static std::set<int>     s_bps; // 本轮断点行（运行开始时从编辑器复制）

// 审计修复：日志尾改为增量读取——记录上次文件路径/偏移 + 尾部行缓冲，
// 每 0.4s 只读新增字节（原先整文件读入再 split，几十 MB 日志会周期性卡主线程）
static std::string              g_logPath;
static std::streamoff           g_logOff = 0;
static std::string              g_logPartial; // 尚未读到换行的尾部片段
static std::vector<std::string> g_logLines;   // 最近的行（只保留尾部 200 行）

static void resetLogTailCache() {
    g_logPath.clear();
    g_logOff = 0;
    g_logPartial.clear();
    g_logLines.clear();
}

// 审计修复：runActive() 没有任何调用点（死代码），删除

static void engineRunThread(std::string pathUtf8, std::string sheetUtf8) {
    std::wstring pathW = ax::utf8ToWstring(pathUtf8);
    std::wstring sheetW = ax::utf8ToWstring(sheetUtf8);
    // 多工作表：显式表名交给引擎（--sheet）；空 = 引擎默认规则（第一张）
    wchar_t* argv[4] = { const_cast<wchar_t*>(L"AutoX.exe"), pathW.data(),
                         const_cast<wchar_t*>(L"--sheet"), sheetW.data() };
    const int argc = sheetUtf8.empty() ? 2 : 4;
    int rc = ax::runApp(argc, argv);
    g_runStatus = (rc == 0) ? "运行完成" : "运行结束（退出码 " + std::to_string(rc) + "）";
    g_done = true;
}

// 把编辑器当前内容写成引擎可读的 CSV（中文表头；主流程步骤 + 块以夹层形式追加末尾；
// run_save=False 时使用，引擎 extractBlocks 直接解析）
// 表名 hash：同一工作簿切表后临时文件不互相覆盖/命中旧缓存
static std::string sheetHash(const std::string& sheet) {
    unsigned h = 2166136261u;
    for (unsigned char c : sheet) { h ^= c; h *= 16777619u; }
    char b[16];
    std::snprintf(b, sizeof(b), "%08x", h);
    return b;
}

static std::string writeRunCsv(const UiApp& app, const std::string& sheetName) {
    std::string tmpDir = ax::exeDir() + "\\Temp";
    CreateDirectoryW(ax::utf8ToWstring(tmpDir).c_str(), nullptr);
    // 文件名带进程 ID + 表名 hash：双开/切表都不再共用同一份运行 CSV
    std::string path = tmpDir + "\\ui_run_" + std::to_string(GetCurrentProcessId())
                     + "_" + sheetHash(sheetName) + ".CSV";
    std::ofstream f(ax::utf8ToWstring(path), std::ios::binary | std::ios::trunc);
    f << "\xEF\xBB\xBF";
    f << "步骤ID,流程控制,动作类型,执行前延迟,参数,执行后延迟,循环次数,用法备注\r\n";
    auto esc = [](const std::string& s) {
        if (s.find_first_of(",\"\r\n") == std::string::npos) return s;
        std::string o = "\"";
        for (char c : s) { if (c == '"') o += "\"\""; else o += c; }
        o += "\"";
        return o;
    };
    // 浮点字段规范化：".1" → "0.1"（与 excelSave 的 nf 一致，避免临时 CSV 里出现 ".1"）
    auto nf = [](std::string v) {
        if (!v.empty() && v[0] == '.') v.insert(0, "0");
        else if (v.size() >= 2 && v[0] == '-' && v[1] == '.') v.insert(1, "0");
        return v;
    };
    auto line = [&](const UiStep& s) {
        f << esc(s.id) << ',' << esc(s.ctrl) << ',' << esc(s.disabled ? "无执行" : s.action) << ','
          << esc(nf(s.pre)) << ',' << esc(s.param) << ',' << esc(nf(s.post)) << ','
          << esc(s.loop) << ',' << esc(s.remark) << "\r\n";
    };
    for (const auto& s : app.steps) line(s);
    for (const auto& b : app.blocks) {
        f << esc(b.first + "_Start") << ",,,,,,,\r\n";
        for (const auto& s : b.second) line(s);
        f << esc(b.first + "_End") << ",,,,,,,\r\n";
    }
    f.flush();
    if (!f.good()) return {}; // 写失败（Temp 不可写/磁盘满）：调用方取消运行
    g_runTempCsv = path;
    return path;
}

// 是否存在会话内禁用行
static bool hasDisabledRows(const UiApp& app) {
    for (const auto& s : app.steps) if (s.disabled) return true;
    for (const auto& b : app.blocks)
        for (const auto& s : b.second) if (s.disabled) return true;
    return false;
}

// run_save=True 且存在禁用行：生成"运行用临时表格"（原表保存原动作不破坏数据；
// 临时表里禁用行写「无执行」→ 引擎跳过），使禁用语义与 run_save=False 的 CSV 路径一致。
// 审计修复：生成失败必须返回错误由调用方取消运行（原先静默退回原表运行 → 禁用行会被真实执行）；
//           写入的 sheet 用与加载相同的任务表判定，不再假定第一张表。
static std::string prepareRunXlsx(const UiApp& app, std::string& err, const std::string& sheetName) {
    err.clear();
    if (app.scriptPath.empty()) { err = "当前没有打开表格"; return ""; }
    std::string taskSheet, sheetErr;
    if (!resolveTaskSheet(app.scriptPath, taskSheet, sheetErr, sheetName)) {
        err = "无法确定任务工作表：" + sheetErr;
        return "";
    }
    std::string tmp = ax::exeDir() + "\\Temp\\ui_run_" + std::to_string(GetCurrentProcessId())
                    + "_" + sheetHash(sheetName) + ".xlsx";
    DeleteFileW(ax::utf8ToWstring(tmp).c_str());
    if (!CopyFileW(ax::utf8ToWstring(app.scriptPath).c_str(),
                   ax::utf8ToWstring(tmp).c_str(), FALSE)) {
        DWORD ce = GetLastError();
        err = "复制原表格失败（错误码 " + std::to_string((int)ce) + "）";
        return "";
    }
    auto actOf = [](const UiStep& s) {
        // 运行临时表：禁用行（含控制行）在 C 列写「无执行」标记 → 引擎跳过/按禁用语义处理；
        // 这只是临时文件，跑完删除，不影响原表格（原表保存时控制行 C 列恒空）。
        return s.disabled ? std::string("无执行") : s.action;
    };
    auto nf = [](std::string v) {
        if (!v.empty() && v[0] == '.') v.insert(0, "0");
        else if (v.size() >= 2 && v[0] == '-' && v[1] == '.') v.insert(1, "0");
        return v;
    };
    std::vector<std::vector<std::string>> rows;
    rows.push_back({ "步骤ID", "流程控制", "动作类型", "执行前延迟", "参数", "执行后延迟", "循环次数", "用法备注" });
    for (const auto& s : app.steps)
        rows.push_back({ s.id, s.ctrl, actOf(s), nf(s.pre), s.param, nf(s.post), s.loop, s.remark });
    std::vector<std::pair<std::string, std::vector<std::vector<std::string>>>> sheets;
    sheets.push_back({ taskSheet, rows });
    if (!app.blocks.empty() || app.hasBlockSheet) {
        std::vector<std::vector<std::string>> brows;
        brows.push_back({ "步骤ID", "流程控制", "动作类型", "执行前延迟", "参数", "执行后延迟", "循环次数", "用法备注" });
        for (const auto& b : app.blocks) {
            brows.push_back({ b.first + "_Start", "", "", "", "", "", "", "" });
            for (const auto& s : b.second)
                brows.push_back({ s.id, s.ctrl, actOf(s), nf(s.pre), s.param, nf(s.post), s.loop, s.remark });
            brows.push_back({ b.first + "_End", "", "", "", "", "", "", "" });
        }
        sheets.push_back({ "块列表", brows });
    }
    // 多工作表：按名称写临时表，不再把任务表移到首位（引擎用 --sheet 读）
    std::string werr = ax::xlsxWriteSheets(tmp, sheets);
    if (!werr.empty()) {
        DeleteFileW(ax::utf8ToWstring(tmp).c_str());
        err = "写入运行临时表格失败：" + werr;
        return "";
    }
    return tmp;
}

// ================= 异步保存（后台线程，UI 不冻结） =================

static std::thread       g_saveThread;
static std::atomic<bool> g_saveDone{ true };
static bool              g_saveJoined = true;
static std::string       g_saveErr;
static bool              g_saveThenRun = false;
// 审计修复：记录本次保存实际写入的路径与内容快照，收尾/保存后运行都用快照，
// 不再用主线程"当前"的 app.scriptPath / app.steps（保存期间用户可能切换路径或继续编辑）
static std::string            g_savePath;
static std::shared_ptr<UiApp> g_saveSnap;

bool saveBusy() { return !g_saveDone || !g_saveJoined; }

void saveAsync(UiApp& app, bool thenRun) {
    if (saveBusy()) { app.status = "正在保存中，稍候"; return; }
    std::string p = app.scriptPath;
    if (p.empty()) { app.status = "请先用「另存为」选择表格保存位置"; return; }
    // 已有工作簿但不知道要写哪张表：拒绝（否则 excelSave 按默认规则写第一张，可能覆盖别的方案）
    if (app.currentSheet.empty()) {
        app.status = "当前方案表名未知（未从「执行方案」选中表），已取消保存";
        return;
    }
    // 保存前参数合法性检查（只提示不阻止，行标红!/黄~同步可见）
    std::string saveNote;
    {
        std::string ve = validateAll(app);
        if (!ve.empty()) saveNote = ve;
    }
    // 外部修改提示（不阻止：保存会覆盖磁盘上的外部改动）
    std::string extNote;
    if (app.loadedMtime != 0 && fileMtime(p) != app.loadedMtime)
        extNote = "文件已被外部修改，本次保存会覆盖外部改动；";
    // 审计修复：去掉 app.scriptPath = p 的自赋值（p 刚从 app.scriptPath 取出，无任何效果）
    auto snap = std::make_shared<UiApp>(app); // 深拷贝快照：保存线程只读快照，主线程继续编辑互不影响
    g_savePath = p;
    g_saveSnap = snap;
    g_saveThenRun = thenRun;
    g_saveDone = false;
    g_saveJoined = false;
    g_saveErr.clear();
    app.saving = true;
    app.status = extNote + (saveNote.empty() ? "保存中…" : "保存中…（注意：" + saveNote + "）");
    g_saveThread = std::thread([snap, p]() {
        std::string err = excelSave(*snap, p, snap->currentSheet); // 显式表名：只写当前方案，保留页签顺序
        g_saveErr = err;
        g_saveDone = true;
    });
}

static void runStartCore(UiApp& app, const std::string& runPath, const std::string& note,
                         const std::string& sheetName) {
    ax::g_cfg.stop = false;
    ax::g_dbgPause = false;
    ax::g_dbgStep = false;
    s_bps = app.breakpoints; // 断点存主流程行索引，与引擎钩子行号一致
    if (app.debugging) ax::g_dbgPause = true; // 调试模式：在第一行执行前暂停
    g_curRow = -1;
    g_done = false;
    g_joined = false;
    g_showWin = true;
    g_logTail.clear();
    g_lastLogRead = 0;
    resetLogTailCache();
    ax::g_rowHook = [](int r) {
        g_curRow = r;
        if (s_bps.count(r)) ax::g_dbgPause = true; // 断点命中：暂停在该行执行前
    };
    g_thread = std::thread(engineRunThread, runPath, sheetName);
    app.running = true;
    app.status = (app.debugging ? "调试运行中（已暂停，单步/继续）" : "运行中…") + note;
}

void savePoll(UiApp& app) {
    if (!g_saveDone || g_saveJoined) return;
    if (g_saveThread.joinable()) g_saveThread.join();
    g_saveJoined = true;
    app.saving = false;
    // 审计修复：状态/mtime/后续运行都用本次保存的实际路径（保存期间可能切换 scriptPath）
    const std::string savedPath = g_savePath;
    // 审计修复2：excelSave 用固定 "WARN:" 前缀表示「成功但有警告」（如块表损坏已跳过块表写入）；
    // 不能当保存失败处理，否则任务表已保存却显示 ✗、saveState=-1 无法清除、设置窗口基准不更新
    const bool warnOnly = g_saveErr.rfind("WARN:", 0) == 0;
    const bool ok = g_saveErr.empty() || warnOnly;
    const std::string saveWarn = warnOnly ? g_saveErr.substr(5) : std::string();
    const bool thenRun = g_saveThenRun;
    g_saveThenRun = false;
    if (!ok) {
        app.saveState = -1;
        app.status = "保存失败: " + g_saveErr;
        app.switchAfterSave.clear(); // 保存失败：取消「保存并切换」的待切换目标
        g_saveSnap.reset();
        return;
    }
    app.saveState = 1;
    app.loadedMtime = fileMtime(savedPath); // 保存成功即刷新外部修改基准，避免下次误提示
    // 快照按值取出「表名/版本」：后面会 reset 快照，不能再用 snap 引用（释放后访问会崩/传错表名）
    const UiApp& snapRef = g_saveSnap ? *g_saveSnap : app;
    const std::string savedSheet = snapRef.currentSheet;
    const unsigned long long snapVersion = snapRef.editVersion;
    const unsigned long long snapBlocksVersion = snapRef.blocksVersion;
    const bool noNewEdits = (app.editVersion == snapVersion); // 保存期间没有新的持久化改动
    if (noNewEdits) app.dirty = false; // 有新改动则保留脏标记（这期间编辑的草稿不算已保存）
    if (app.blocksVersion == snapBlocksVersion)
        app.blocksDirty = false; // 保存期间没再改块才清「需要重写块表」标记
    app.status = saveWarn.empty() ? ("已保存 " + savedPath)
                                  : ("已保存 " + savedPath + "（警告：" + saveWarn + "）");
    settingsOnFileSaved(savedPath); // 同步设置窗口的"外部修改"基准时间（用实际保存路径）
    // 多工作表：另存为/首次保存后刷新方案下拉；currentSheet 为空时按默认规则补上实际表名
    if (app.scriptPath != savedPath) app.scriptPath = savedPath;
    if (app.currentSheet.empty()) {
        std::string se, sn;
        if (resolveTaskSheet(savedPath, sn, se)) {
            if (sn.empty()) {
                auto names = excelSheetNames(savedPath, se);
                if (!names.empty()) sn = names[0];
            }
            app.currentSheet = sn;
        }
    }
    uiRefreshSheetList(app);
    // 「保存并切换」：保存期间有新改动就不自动切换（否则这期间的编辑被丢掉）
    if (!app.switchAfterSave.empty()) {
        const std::string target = app.switchAfterSave;
        app.switchAfterSave.clear();
        if (!noNewEdits) {
            app.status = "已保存，但保存期间有新的修改：已保留草稿，未自动切换（请先保存再切换）";
        } else {
            std::string serr;
            if (!uiTrySwitchSheet(app, target, serr))
                app.status = "已保存，但切换失败：" + serr;
        }
        // 切换后不再自动运行：thenRun 的快照属于切换前的表，继续跑会跑错方案
        g_saveSnap.reset();
        return;
    }
    if (!thenRun) { g_saveSnap.reset(); return; }
    // 运行锁定「本次保存的内容」：总是用保存时的快照生成临时副本再跑，
    // 避免保存后、引擎读表前原工作簿被 Excel 改动（引擎读副本，内容与界面保存的一致）
    const bool hadDisabled = hasDisabledRows(snapRef);
    std::string rerr;
    std::string tmpX = prepareRunXlsx(snapRef, rerr, savedSheet);
    if (tmpX.empty()) {
        // 临时表生成失败必须取消运行并提示（不能退回原表跑：内容版本不受控）
        app.status = "已保存，但运行已取消：生成运行临时表格失败（" + rerr + "）";
        g_saveSnap.reset();
        return;
    }
    if (!g_runTempXlsx.empty()) DeleteFileW(ax::utf8ToWstring(g_runTempXlsx).c_str());
    g_runTempXlsx = tmpX;
    g_saveSnap.reset();
    runStartCore(app, tmpX,
                 hadDisabled ? "（已保存；禁用行已跳过，运行用临时表格）"
                             : "（已保存；运行用临时副本，内容锁定为本次保存版本）",
                 savedSheet);
}

void runStart(UiApp& app) {
    if (!g_done || !g_joined) return; // 已在运行
    if (runSingleActive()) { app.status = "单行试运行还没结束，先等它跑完"; return; }
    if (saveBusy() || app.saving || !app.switchAfterSave.empty()) {
        app.status = "正在保存中（或保存后切换中），稍候再运行";
        return;
    }
    // 运行前参数合法性检查（只提示不阻止；非法行引擎会报错跳过）
    {
        std::string ve = validateAll(app);
        if (!ve.empty()) app.status = "注意：" + ve;
    }
    // 删除整目录确认：设置承诺的"再次确认"必须在执行路径生效（原来只影响编辑器黄标/勾选）
    {
        std::string unacked;
        if (uiHasUnackedFolderDelete(app, unacked)) {
            app.status = "未确认「删除整个文件夹」：" + unacked
                       + "（请在参数检查器勾选「我已知晓」后再运行）";
            ax::g_log.warn("运行已取消：未确认的整目录删除 " + unacked);
            return;
        }
    }
    // 块表残缺/重名时保存会跳过块表写入；run_save=True 的运行读的是磁盘旧块表（UI 里看不到），
    // 无法确认块内是否有危险步骤 → 拒绝运行，要求先修复块列表并重新打开表格
    if (blockSheetBroken()) {
        app.status = "「块列表」表内容不完整（残缺/重名），无法确认宏块内容安全；"
                     "请修复或删除「块列表」后重新打开表格再运行";
        ax::g_log.warn("运行已取消：块列表无法完整还原，避免执行 UI 中不可见的块");
        return;
    }
    if (ax::g_cfg.run_save) {
        // True=运行前保存所有文件（后台保存，完成后自动运行；引擎读 xlsx）
        if (app.scriptPath.empty()) { app.status = "请先打开表格再运行（run_save=True 需要保存到表格）"; return; }
        // 多工作表：块表缺失但编辑器有宏块 → 本次保存会自动新建「块列表」，提示一下（不阻止）
        if (!app.hasBlockSheet && !app.blocks.empty())
            ax::g_log.warn("工作簿缺少「块列表」表：运行前保存会自动新建（模板取自任务表）");
        saveAsync(app, true); // 保存成功后 savePoll 自动启动运行
    } else {
        // False=跳过保存：编辑器当前内容直接生成 CSV 运行（不写回 xlsx）
        std::string runPath = writeRunCsv(app, app.currentSheet);
        if (runPath.empty()) {
            app.status = "生成运行 CSV 失败（Temp 目录不可写/磁盘满），已取消运行";
            return;
        }
        runStartCore(app, runPath,
                     "（未保存：编辑器内容直接生成 CSV 运行，run_save=False）", app.currentSheet);
    }
}

void runStop() {
    ax::g_cfg.stop = true; // 引擎逐行检查
}

void runStep() {
    ax::g_dbgStep = true;  // 引擎执行下一行后再次暂停
    ax::g_dbgPause = false;
}

void runContinue() {
    ax::g_dbgPause = false; // 继续到下一个断点/结束
}

// ================= 单行试运行（F5） =================

static std::thread       g_singleThread;
static std::atomic<bool> g_singleDone{ true };
static bool              g_singleJoined = true;
static std::string       g_singleResult;

bool runSingleActive() { return !g_singleDone || !g_singleJoined; }

static void singleRowThread(ax::Row r) {
    ax::Executor ex;
    g_singleResult = ex.runSingle(r);
    g_singleDone = true;
}

void runSingleRow(UiApp& app) {
    if (app.running) { app.status = "脚本运行中，不能试运行单行"; return; }
    if (!g_singleDone || !g_singleJoined) { app.status = "上一次试运行还没结束"; return; }
    if (app.recording) { app.status = "录制中不能试运行单行"; return; }
    // 审计修复：后台保存（Excel COM/重打包）期间不要并发执行动作
    if (saveBusy() || app.saving) { app.status = "正在保存表格，稍后再试运行单行"; return; }
    // 审计修复：用 find 检查块仍存在，避免 operator[] 隐式插入空块（会被保存成 空块_Start/End）
    std::vector<UiStep>* stepsPtr = &app.steps;
    if (app.editingBlock) {
        auto it = app.blocks.find(app.curBlock);
        if (it == app.blocks.end()) {
            app.editingBlock = false;
            app.curBlock.clear();
            app.status = "当前编辑的块已不存在，已退出块编辑";
            return;
        }
        stepsPtr = &it->second;
    }
    std::vector<UiStep>& steps = *stepsPtr;
    int sel = app.editingBlock ? app.blockSel : app.sel;
    if (sel < 0 || sel >= (int)steps.size()) { app.status = "先在步骤列表选中一行再试运行（F5）"; return; }
    UiStep& s = steps[sel];
    // 06：F5 单行也复用参数校验（含公共字段），避免 2abc 这类前缀数字静默执行
    {
        const std::string ve = validateRow(s);
        if (!ve.empty()) { app.status = "参数不合法，不能试运行：" + ve; return; }
    }
    // F5 单行同样遵守整目录删除确认（与整表/宏块运行同一规则）
    {
        std::string unacked;
        if (uiStepFolderDeleteUnacked(s, unacked)) {
            app.status = "未确认「删除整个文件夹」：" + unacked
                       + "（请先在参数检查器勾选「我已知晓」）";
            return;
        }
    }
    ax::Row r;
    r.stepID = s.id;
    r.ctrl = s.ctrl;
    r.action = s.disabled ? "" : s.action; // 禁用行=无动作
    r.param = s.param;
    r.remark = s.remark;
    g_singleDone = false;
    g_singleJoined = false;
    g_singleResult = "正在执行…";
    g_singleThread = std::thread(singleRowThread, std::move(r));
    app.status = "单行试运行 " + s.id + "…";
}

void runSinglePoll(UiApp& app) {
    if (g_singleDone && !g_singleJoined) {
        if (g_singleThread.joinable()) g_singleThread.join();
        g_singleJoined = true;
        app.status = "单行结果：" + g_singleResult;
    }
}

// 读日志尾（最后 ~40 行；审计修复：只读上次偏移之后的新增字节，并限制单次读取量）
static std::string readLogTail() {
    std::string file = ax::g_log.currentFile();
    if (file.empty()) return "（日志尚未建立）";
    std::ifstream f(ax::utf8ToWstring(file), std::ios::binary);
    if (!f.is_open()) return "（无法读取日志）";
    f.seekg(0, std::ios::end);
    std::streamoff end = f.tellg();
    if (end < 0) end = 0;
    // 换了日志文件或文件被重建/截断 → 从头读
    if (file != g_logPath || end < g_logOff) {
        g_logPath = file;
        g_logOff = 0;
        g_logPartial.clear();
        g_logLines.clear();
    }
    if (end > g_logOff) {
        const std::streamoff kMaxChunk = 1 << 20; // 单次最多 1MB：避免慢盘/大日志一次读入造成卡顿
        const bool atStart = (g_logOff == 0);
        bool skipFirstLine = false;
        if (atStart && end > kMaxChunk) {
            // 首次遇到的日志已经很大：直接从尾部 1MB 开始读（否则要读很多轮才追上最新内容）
            g_logOff = end - kMaxChunk;
            skipFirstLine = true; // 起点可能落在半行中间，丢弃第一个不完整行
        }
        std::streamoff remain = end - g_logOff;
        std::streamoff want = remain < kMaxChunk ? remain : kMaxChunk;
        f.clear();
        f.seekg(g_logOff);
        std::string chunk((size_t)want, '\0');
        f.read(&chunk[0], (std::streamsize)want);
        chunk.resize((size_t)f.gcount());
        g_logOff += (std::streamoff)chunk.size();
        if (skipFirstLine) {
            auto nl = chunk.find('\n');
            chunk.erase(0, nl == std::string::npos ? chunk.size() : nl + 1);
        }
        if (atStart && !skipFirstLine && chunk.size() >= 3 && (unsigned char)chunk[0] == 0xEF
            && (unsigned char)chunk[1] == 0xBB && (unsigned char)chunk[2] == 0xBF)
            chunk.erase(0, 3); // UTF-8 BOM
        std::string buf = g_logPartial + chunk;
        g_logPartial.clear();
        size_t start = 0;
        for (;;) {
            auto nl = buf.find('\n', start);
            if (nl == std::string::npos) { g_logPartial = buf.substr(start); break; }
            std::string line = buf.substr(start, nl - start);
            if (!line.empty() && line.back() == '\r') line.pop_back();
            g_logLines.push_back(line);
            start = nl + 1;
        }
        const size_t kKeep = 200;
        if (g_logLines.size() > kKeep) {
            const size_t drop = g_logLines.size() - kKeep;
            g_logLines.erase(g_logLines.begin(),
                             g_logLines.begin() + (std::vector<std::string>::difference_type)drop);
        }
    }
    // 取最后 40 行
    std::string out;
    size_t start = g_logLines.size() > 40 ? g_logLines.size() - 40 : 0;
    for (size_t i = start; i < g_logLines.size(); ++i) out += g_logLines[i] + "\n";
    if (out.empty()) out = "（暂无日志）";
    return out;
}

void runPoll(UiApp& app) {
    if (g_done && !g_joined) {
        if (g_thread.joinable()) g_thread.join();
        g_joined = true;
        app.running = false;
        app.execRow = -1;
        app.status = g_runStatus;
        g_logTail = readLogTail(); // 结束后再抓一次日志尾
        ax::g_rowHook = nullptr;
        // 运行用临时表格（run_save=True + 禁用行）与运行 CSV 用完即删
        if (!g_runTempXlsx.empty()) {
            DeleteFileW(ax::utf8ToWstring(g_runTempXlsx).c_str());
            g_runTempXlsx.clear();
        }
        if (!g_runTempCsv.empty()) {
            DeleteFileW(ax::utf8ToWstring(g_runTempCsv).c_str());
            g_runTempCsv.clear();
        }
        return;
    }
    if (g_done) return;
    app.execRow = g_curRow;
    double now = ImGui::GetTime();
    if (now - g_lastLogRead > 0.4) {
        g_lastLogRead = now;
        g_logTail = readLogTail();
    }
}

void drawRunWindow(UiApp& app) {
    if (!app.running && !g_showWin) return;
    ImGui::SetNextWindowSize(ImVec2(680, 440), ImGuiCond_FirstUseEver);
    ImGui::Begin(app.running ? "运行中（执行行在步骤列表高亮）"
                             : "运行结束（查看日志）", nullptr, ImGuiWindowFlags_NoCollapse);
    if (app.running) {
        if (ax::g_dbgPause) {
            // 调试暂停态：单步 / 继续 / 停止
            // 行号用固定宽度 %-5d 显示，避免文本宽度随行号位数变化 → 按钮左右移动导致点不中
            ImGui::TextColored(uiColWarn(), "已暂停（第 %-5d 行前）", g_curRow.load());
            ImGui::SameLine();
            if (ImGui::Button("⏭ 单步")) runStep();
            ImGui::SameLine();
            if (ImGui::Button("▶ 继续")) runContinue();
        } else {
            ImGui::TextColored(uiColSuccess(), "正在执行第 %-5d 行…", g_curRow.load());
        }
        ImGui::SameLine();
        if (ImGui::Button("■ 停止运行")) runStop();
        ImGui::SameLine();
        ImGui::TextDisabled("停止 = 置停止标志，与 ESC 热键等效");
    } else {
        ImGui::TextColored(uiColSuccess(), "%s", g_runStatus.c_str());
        ImGui::SameLine();
        ImGui::TextDisabled("日志: %s", ax::g_log.currentFile().c_str());
        ImGui::SameLine();
        if (ImGui::Button("关闭")) g_showWin = false;
    }
    ImGui::Separator();
    ImGui::BeginChild("##log", ImVec2(0, 0), false);
    ImGui::TextUnformatted(g_logTail.c_str());
    if (ImGui::GetScrollY() >= ImGui::GetScrollMaxY())
        ImGui::SetScrollHereY(1.0f); // 自动滚到底
    ImGui::EndChild();
    ImGui::End();
}

// 程序退出前：停止并 join 所有后台线程（防止 joinable std::thread 析构 std::terminate）
void shutdownThreads() {
    recStop();                      // 录制线程（卸载钩子并 join）
    ax::g_cfg.stop = true;          // 引擎线程尽快退出（长 sleep 会等其完成）
    ax::g_dbgPause = false;
    ax::g_dbgStep = false;
    if (g_thread.joinable()) g_thread.join();
    if (g_saveThread.joinable()) g_saveThread.join();
    if (g_singleThread.joinable()) g_singleThread.join();
    // 审计修复：退出路径也删除运行临时表格/CSV（含用户数据副本），不再只依赖 runPoll 的结束分支
    if (!g_runTempXlsx.empty()) {
        DeleteFileW(ax::utf8ToWstring(g_runTempXlsx).c_str());
        g_runTempXlsx.clear();
    }
    if (!g_runTempCsv.empty()) {
        DeleteFileW(ax::utf8ToWstring(g_runTempCsv).c_str());
        g_runTempCsv.clear();
    }
    g_saveSnap.reset();
}

} // namespace axui
