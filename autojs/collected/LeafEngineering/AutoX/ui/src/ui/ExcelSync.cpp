#include "ui/ExcelSync.h"
#include "ui/UiPrefs.h"           // 保存前自动备份开关/份数
#include "core/Logger.h"          // exeDir/utf8ToWstring/winErrText
#include "script/XlsxToCsv.h"
#include "script/CsvLoader.h"
#include "script/XlsxWriter.h"
#include "ui/Schema.h"            // validateAll
#include <Windows.h>
#include <atomic>
#include <cstdio>
#include <fstream>
#include <functional>
#include <map>
#include <sstream>
#include <cstdlib>   // strtoul（XML 数字实体解码）

namespace axui {

using ax::exeDir;
using ax::utf8ToWstring;

// 任务表判定 resolveTaskSheet 的声明在 ExcelSync.h（带默认参数），这里不再重复声明

// ================= 小工具 =================

// 去首尾空白（任务表/配置项名比较用；表格里表名常带尾空格）
static std::string trimStr(const std::string& s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    if (a == std::string::npos) return {};
    size_t b = s.find_last_not_of(" \t\r\n");
    return s.substr(a, b - a + 1);
}

// 审计修复：临时 CSV 名带源表路径 hash（与 ConfigLoader.cpp 的写法一致），
// 并在转换前清掉旧同名文件——引擎 XlsxToCsv 按「CSV 比 xlsx 新」复用缓存，
// 固定名会让不同表/回滚后的旧内容互相串档。
static std::string uiTempCsv(const std::string& xlsxPath, const char* tag) {
    std::string dir = exeDir() + "\\Temp";
    CreateDirectoryW(utf8ToWstring(dir).c_str(), nullptr);
    std::wstring wPath(xlsxPath.begin(), xlsxPath.end()); // 与 ConfigLoader.cpp 同写法，hash 值同源
    size_t h = std::hash<std::wstring>{}(wPath);
    // 双开保护：文件名再带进程 ID，两个实例不再共用同一份临时 CSV（hash 区分表格、PID 区分实例）
    return dir + "\\" + tag + "_" + std::to_string(GetCurrentProcessId()) + "_" + std::to_string(h) + ".CSV";
}

static std::string readFileAscii(const std::wstring& path) {
    std::ifstream f(path, std::ios::binary);
    if (!f.is_open()) return {};
    std::ostringstream ss;
    ss << f.rdbuf();
    std::string s = ss.str();
    if (s.size() >= 3 && (unsigned char)s[0] == 0xEF) s.erase(0, 3); // BOM
    return s;
}

// CSV 字段转义
static std::string csvField(const std::string& f) {
    if (f.find_first_of(",\"\r\n") == std::string::npos) return f;
    std::string out = "\"";
    for (char c : f) { if (c == '"') out += "\"\""; else out += c; }
    out += "\"";
    return out;
}

// 引号感知的 CSV 行切分已移除：配置表读写统一改用 ax::parseCsvRecords（整段状态机，
// 支持单元格内换行/逗号），与任务表解析规则一致。

// 执行 PowerShell 脚本（脚本写临时 .ps1，UTF-8 BOM；结果读回）
// 审计修复：① 路径改为命令行参数传递（不再 SetEnvironmentVariable 污染进程/子进程环境）；
//           ② 临时脚本/输出名带 PID+序号（双开进程不再互相覆盖并读到对方的 OK）；
//           ③ 超时 TerminateProcess 并等待，明确报超时（避免隐藏 Excel 继续占用表格）；
//           ④ 结束时删除三个临时文件。
static std::string runPsScript(const std::string& script, const std::wstring& xlsx,
                               const std::wstring& csv, const std::wstring& moveSheet = L"",
                               const std::wstring& taskSheet = L"") {
    wchar_t tmp[MAX_PATH]{};
    GetTempPathW(MAX_PATH, tmp);
    static std::atomic<unsigned> seq{ 0 };
    std::wstring uniq = std::to_wstring(GetCurrentProcessId()) + L"_" + std::to_wstring(seq.fetch_add(1));
    std::wstring psPath = std::wstring(tmp) + L"AutoX_save_" + uniq + L".ps1";
    std::wstring outPath = std::wstring(tmp) + L"AutoX_save_" + uniq + L".out";
    std::wstring errPath = std::wstring(tmp) + L"AutoX_save_" + uniq + L".err";
    auto cleanup = [&]() {
        DeleteFileW(psPath.c_str());
        DeleteFileW(outPath.c_str());
        DeleteFileW(errPath.c_str());
    };
    {
        std::ofstream f(psPath, std::ios::binary | std::ios::trunc);
        f << "\xEF\xBB\xBF"; // PowerShell 5.1 要求 BOM 才能正确读中文
        f << script;
        if (!f.good()) { cleanup(); return "无法写入临时 PowerShell 脚本（Temp 目录不可写？）"; }
    }

    std::wstring ps = L"C:\\Windows\\System32\\WindowsPowerShell\\v1.0\\powershell.exe";
    // 审计修复：参数经 -File 传给脚本 param()，不再走全局环境变量
    std::wstring cmdline = L"\"" + ps + L"\" -NoProfile -ExecutionPolicy Bypass -File \"" + psPath
        + L"\" -Csv \"" + csv + L"\" -Xlsx \"" + xlsx + L"\" -Out \"" + outPath
        + L"\" -MoveSheet \"" + moveSheet + L"\" -TaskSheet \"" + taskSheet + L"\"";
    // 捕获 PowerShell 的 stderr/stdout 到文件，失败时给出具体原因
    SECURITY_ATTRIBUTES sa{};
    sa.nLength = sizeof(sa);
    sa.bInheritHandle = TRUE;
    HANDLE hErr = CreateFileW(errPath.c_str(), GENERIC_WRITE, FILE_SHARE_READ | FILE_SHARE_WRITE,
                              &sa, CREATE_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (hErr == INVALID_HANDLE_VALUE) {
        cleanup();
        return "无法创建 PowerShell 输出文件（Temp 目录不可写？）";
    }
    STARTUPINFOW si{};
    si.cb = sizeof(si);
    si.dwFlags = STARTF_USESHOWWINDOW | STARTF_USESTDHANDLES;
    si.wShowWindow = SW_HIDE;
    si.hStdOutput = hErr;
    si.hStdError = hErr;
    PROCESS_INFORMATION pi{};
    if (!CreateProcessW(ps.c_str(), cmdline.data(), nullptr, nullptr, TRUE /*继承句柄*/,
                        CREATE_NO_WINDOW, nullptr, nullptr, &si, &pi)) {
        DWORD cpErr = GetLastError();
        if (hErr != INVALID_HANDLE_VALUE) CloseHandle(hErr);
        cleanup();
        return "无法启动 PowerShell（" + std::to_string((int)cpErr) + "）";
    }
    DWORD waitRc = WaitForSingleObject(pi.hProcess, 60000);
    // 审计修复：超时不再继续当成功读结果——先终止进程并等待退出，避免残留隐藏 Excel 占用表格
    bool timedOut = (waitRc == WAIT_TIMEOUT);
    if (timedOut) {
        TerminateProcess(pi.hProcess, 1);
        WaitForSingleObject(pi.hProcess, 5000);
    }
    DWORD code = 0;
    GetExitCodeProcess(pi.hProcess, &code);
    CloseHandle(pi.hThread);
    CloseHandle(pi.hProcess);
    if (hErr != INVALID_HANDLE_VALUE) CloseHandle(hErr);

    std::string out = readFileAscii(outPath);
    // Set-Content 写文件会带尾换行，先 trim
    while (!out.empty() && (out.back() == '\r' || out.back() == '\n' || out.back() == ' '
                            || out.back() == '\t'))
        out.pop_back();
    if (out == "OK") { cleanup(); return ""; }
    if (out == "LOCKED") { cleanup(); return "文件正被 Excel 占用，请先关闭 Excel 中的该文件再保存"; }
    if (out.rfind("ERR:", 0) == 0) {
        std::string e = out.substr(4);
        cleanup();
        return e;
    }
    if (timedOut) {
        cleanup();
        return "保存超时（PowerShell 60 秒未结束，已强制终止）；请检查表格是否被 Excel 占用后重试";
    }
    // 取 PowerShell 的具体报错输出
    std::string errOut = readFileAscii(errPath);
    while (!errOut.empty() && (errOut.back() == '\r' || errOut.back() == '\n' || errOut.back() == ' '))
        errOut.pop_back();
    cleanup();
    if (!errOut.empty())
        return "保存失败：" + errOut;
    return "保存失败（PowerShell 退出码 " + std::to_string((int)code) + "，无详细输出）";
}

// 审计修复：原 cleanExcelTempFiles 会删除 xlsx 同目录里所有「8 位十六进制 + 10 分钟内修改」的文件，
// 无法区分 Excel 临时文件与用户自己的哈希命名文件（日志/缓存/资源）→ 误删用户数据且不进回收站。
// 本程序无法识别 Excel 内部临时文件名，按审计建议改为不删除任何来源不明的文件（残留由 Excel 自行清理）。

// ================= 任务表 =================

// 审计修复：记录「块列表」表存在但解析失败（表头被改/旧格式）——此时 blocks 会是空的，
// 保存若照写就会用空块表覆盖用户原有块数据，必须禁止写块表并提示。
static bool        g_blockSheetBroken = false;
static std::string g_blockSheetBrokenPath;

// 校验 CSV 首行是否标准 8 列：1=标准，0=非标准，-1=读不到
static int checkHeaderCsv(const std::string& csvPath) {
    std::string head;
    {
        std::ifstream hf(utf8ToWstring(csvPath), std::ios::binary);
        if (!std::getline(hf, head)) return -1;
    }
    if (head.size() >= 3 && (unsigned char)head[0] == 0xEF) head.erase(0, 3); // BOM
    std::vector<std::string> cols;
    std::string cur;
    for (char c : head + ",") {
        if (c == ',') { cols.push_back(cur); cur.clear(); }
        else if (c != '\r') cur += c;
    }
    // 每列去首尾空白 + 成对引号（Excel 给表头加引号/空格时不应误判为「非标准」）
    auto cleanCol = [](std::string s) {
        while (!s.empty() && (s.front() == ' ' || s.front() == '\t')) s.erase(s.begin());
        while (!s.empty() && (s.back() == ' ' || s.back() == '\t')) s.pop_back();
        if (s.size() >= 2 && s.front() == '"' && s.back() == '"') s = s.substr(1, s.size() - 2);
        return s;
    };
    static const char* kStd[8] = { "步骤ID", "流程控制", "动作类型", "执行前延迟",
                                   "参数", "执行后延迟", "循环次数", "用法备注" };
    if (cols.size() < 8) return 0;
    for (int i = 0; i < 8; ++i)
        if (cleanCol(cols[(size_t)i]) != kStd[i]) return 0;
    return 1;
}

// 校验工作簿里目标表「当前」的列顺序（每次保存前现读，改名/外部改列都能拦住）：
// 1=标准，0=非标准，-1=读不到（文件被独占等，交给 COM 按名写，不因此拒绝）
static int checkSheetColumnOrder(const std::string& xlsxPath, const std::string& sheet) {
    std::string tmp = uiTempCsv(xlsxPath, "ui_colcheck");
    DeleteFileW(utf8ToWstring(tmp).c_str());
    ax::XlsxToCsv conv;
    if (!conv.convert(xlsxPath, tmp, sheet, true)) {
        DeleteFileW(utf8ToWstring(tmp).c_str());
        return -1;
    }
    const int r = checkHeaderCsv(tmp);
    DeleteFileW(utf8ToWstring(tmp).c_str());
    return r;
}

bool blockSheetBroken() { return g_blockSheetBroken; }

std::string excelLoad(UiApp& app, const std::string& xlsxPath, const std::string& sheetName) {
    // 审计修复：任务表判定统一（优先精确「任务列表」，否则第一个工作表），与保存/COM 回退一致
    // 多工作表：sheetName 非空 = 显式选中的页签（Excel 原名），空 = 默认规则
    std::string taskSheet, sheetErr;
    if (!resolveTaskSheet(xlsxPath, taskSheet, sheetErr, sheetName))
        return "无法确定任务工作表：" + sheetErr;
    // 默认规则返回空 = 第一张：这里取实际表名记录下来（下拉/标题显示"正在编辑哪张表"）
    if (taskSheet.empty()) {
        std::string nerr2;
        auto names = excelSheetNames(xlsxPath, nerr2);
        if (!names.empty()) taskSheet = names[0];
    }
    // 审计修复：临时 CSV 名带源表路径 hash，并在转换前删掉旧文件（防 mtime 缓存读到别的表/旧内容）
    std::string tmp = uiTempCsv(xlsxPath, "ui_steps");
    DeleteFileW(utf8ToWstring(tmp).c_str());
    ax::XlsxToCsv conv;
    if (!conv.convert(xlsxPath, tmp, taskSheet, true))
        return "无法解析表格（不是 xlsx 或已损坏）";
    ax::CsvLoader loader;
    // 审计修复：加载后校验内容确实是任务表（表头可识别），避免把别的表当任务表编辑
    if (!loader.load(tmp))
        return "无法识别任务表表头（" + (taskSheet.empty() ? std::string("第一个工作表") : taskSheet)
             + "），请检查表格结构";
    // 加载/校验都成功后才提交 currentSheet：失败时不能把界面指向目标表，
    // 否则后续保存（携带 currentSheet）会把当前步骤写进切换失败的那张表
    app.currentSheet = taskSheet;
    app.loadedMtime = fileMtime(xlsxPath); // 外部修改提示的基准时间
    app.dirty = false;                     // 刚加载 = 无未保存改动（切换/退出询问只认它）
    app.editVersion = 0;                   // 编辑版本归零：后面保存按版本判断「保存期间是否又改过」
    app.blocksDirty = false;               // 刚加载的块表内容与磁盘一致，保存时不需要重写块表
    app.blocksVersion = 0;                 // 块编辑版本归零
    // 列顺序检测（用户定稿「可读 ≠ 可原位保存」）：数据读入按表头映射（列位置任意），
    // 保存是固定 A–H 顺序写回。这里记录结果（columnOrderOk），保存时若文件没被外部改过就复用。
    {
        const int colR = checkHeaderCsv(tmp);
        app.columnOrderOk = (colR != 0); // -1（读不到）不拦保存
        if (colR == 0)
            app.status = "注意：该表列顺序非标准，保存会被拒绝（请复制成标准 8 列模板后再编辑）";
    }
    // 剥离主表遗留的夹层块（旧数据），主表 = 纯主流程步骤。
    // 结构残缺（未配对标记）时仍加载（供用户在 UI 里看到并修复），但明确提示：运行会被引擎拒绝
    const bool mainBlocksOk = loader.extractBlocks();
    app.steps.clear();
    app.selSet.clear();
    app.sel = -1;
    app.loadedSel = -2;
    app.form.clear();
    for (const auto& r : loader.rows()) {
        UiStep s;
        s.id = r.stepID;
        s.ctrl = r.ctrl;
        // 控制行：C 列不参与（忽略历史上被污染的「无执行」）；普通行：无执行 = 禁用行
        if (!r.ctrl.empty()) { s.disabled = false; s.action.clear(); }
        else if (r.action == "无执行") { s.disabled = true; s.action.clear(); }
        else { s.disabled = false; s.action = r.action; }
        s.pre = r.preDelay;
        s.param = r.param;
        s.post = r.postDelay;
        s.loop = r.loopCount;
        s.remark = r.remark;
        app.steps.push_back(s);
    }
    // 块：来自「块列表」sheet（夹层格式：块名_Start … 块名_End；块内 ID 保留表格原值）
    // 主表遗留夹层块作为兜底（旧数据）
    app.blocks.clear();
    app.editingBlock = false;
    app.curBlock.clear();
    app.blockSel = -1;
    app.blockSelSet.clear();
    app.blockLoadedSel = -2;
    {
        std::map<std::string, std::vector<ax::Row>> mainBlk = loader.blocks(); // 主表遗留
        // 审计修复：块表 CSV 同样带源表 hash 并先删旧文件（防 mtime 缓存读到旧块表内容）
        std::string blockCsv = uiTempCsv(xlsxPath, "ui_blocks");
        DeleteFileW(utf8ToWstring(blockCsv).c_str());
        ax::CsvLoader bl;
        bool hasBlockSheet = conv.convert(xlsxPath, blockCsv, "块列表", true);
        app.hasBlockSheet = hasBlockSheet;   // 记住表格里有没有块列表表（保存时决定是否写/清空）
        // 审计修复：区分「表不存在」与「表存在但解析失败」；解析失败时保存禁止写块表（见 excelSave）
        bool blockLoadOk = hasBlockSheet && bl.load(blockCsv);
        bool blockParsed = blockLoadOk;   // 能否解析（可加载给 UI 显示/运行）
        bool blockWritable = blockLoadOk; // 能否安全重写块表（残缺/重名时为 false，只禁写不阻止加载）
        std::string blockDetail;
        if (blockParsed) {
            bl.extractBlocks();
            // 审计修复2：表头可识别但提取不到任何块、且 extractBlocks 后仍有残留行（旧格式/夹层行残缺等
            // 无法识别的内容）→ 视为块表解析失败；否则保存会用空块表清空用户原有块数据
            if (bl.blocks().empty() && !bl.rows().empty()) {
                blockParsed = false;
                blockWritable = false;
            } else if (!bl.unpairedMarks().empty() || !bl.duplicateBlocks().empty()) {
                // 修复：存在残缺块（未配对标记）或重名块时仍加载可识别的块（供显示/运行），
                // 但本次保存禁止重写块表——否则残缺块会被整段清除
                blockWritable = false;
                for (const auto& n : bl.unpairedMarks())
                    blockDetail += (blockDetail.empty() ? "" : "、") + n + "(未配对)";
                for (const auto& n : bl.duplicateBlocks())
                    blockDetail += (blockDetail.empty() ? "" : "、") + n + "(重名)";
                ax::g_log.warn("块列表无法完整还原，已禁止本次块表写入（原块数据保留）: " + blockDetail);
            }
        }
        g_blockSheetBroken = hasBlockSheet && !blockWritable;
        g_blockSheetBrokenPath = g_blockSheetBroken ? xlsxPath : std::string();
        if (blockParsed) {
            if (!bl.blocks().empty()) {
                for (const auto& b : bl.blocks()) {
                    std::vector<UiStep> vs;
                    for (const auto& r : b.second) {
                        UiStep s;
                        s.id = r.stepID;
                        s.ctrl = r.ctrl;
                        if (!r.ctrl.empty()) { s.disabled = false; s.action.clear(); }
                        else if (r.action == "无执行") { s.disabled = true; s.action.clear(); }
                        else { s.disabled = false; s.action = r.action; }
                        s.pre = r.preDelay;
                        s.param = r.param;
                        s.post = r.postDelay;
                        s.loop = r.loopCount;
                        s.remark = r.remark;
                        vs.push_back(s);
                    }
                    app.blocks[b.first] = vs;
                }
            }
        }
        // 兜底：主表遗留夹层块（若块列表 sheet 没有）
        if (app.blocks.empty() && !mainBlk.empty()) {
            for (const auto& b : mainBlk) {
                std::vector<UiStep> vs;
                for (const auto& r : b.second) {
                    UiStep s;
                    s.id = r.stepID;
                    s.ctrl = r.ctrl;
                    if (!r.ctrl.empty()) { s.disabled = false; s.action.clear(); }
                    else if (r.action == "无执行") { s.disabled = true; s.action.clear(); }
                    else { s.disabled = false; s.action = r.action; }
                    s.pre = r.preDelay;
                    s.param = r.param;
                    s.post = r.postDelay;
                    s.loop = r.loopCount;
                    s.remark = r.remark;
                    vs.push_back(s);
                }
                app.blocks[b.first] = vs;
            }
            app.status = "主表里有旧夹层块数据，已并入块列表（保存后会写回「块列表」表）";
        }
        // 无块列表表：显示为空；新建块后保存会自动创建该表（复制任务列表结构）
        if (!hasBlockSheet && app.blocks.empty())
            app.status = "此表格没有「块列表」表，块列表显示为空（新建块保存后会自动创建）";
    }
    // 加载后参数合法性检查：有问题写状态栏（行标同时有红!/黄~提示）
    {
        std::string ve = validateAll(app);
        if (!ve.empty()) app.status = "注意：" + ve;
    }
    // 审计修复：块表解析失败/不可写必须提示（保存时会跳过块表，防止空块表覆盖原块）
    if (g_blockSheetBroken) {
        if (!app.blocks.empty())
            app.status = "警告：「块列表」表有无法识别的块（未配对/重名），已加载可识别的 "
                       + std::to_string(app.blocks.size()) + " 个块；保存时将跳过块表（原块数据不动）"
                       + "；修复后需重新打开表格才生效";
        else
            app.status = "警告：「块列表」表内容无法识别（旧格式？），块列表显示为空；"
                         "保存时将跳过块表（原块数据不动）；修复后需重新打开表格才生效";
    }
    // 主表夹层块结构残缺：可继续编辑，但运行会被引擎拒绝（避免块体行被当主流程执行）
    if (!mainBlocksOk)
        app.status = "警告：主表存在未配对的宏块标记（_Start/_End），运行时会被拒绝；请修复主表后再运行";
    return "";
}

static const char* kSaveStepsPs = R"pwsh(param([string]$Csv = '', [string]$Xlsx = '', [string]$Out = '', [string]$MoveSheet = '', [string]$TaskSheet = '')
$ErrorActionPreference = 'Stop'
$excel = $null; $wb = $null; $created = $false; $found = $false; $oldAlerts = $true
try {
  # 优先附着已打开的 Excel（文件被 Excel 打开也能保存），否则新建隐藏实例
  try { $excel = [System.Runtime.InteropServices.Marshal]::GetActiveObject('Excel.Application') }
  catch { $excel = New-Object -ComObject Excel.Application; $created = $true }
  if ($created) { $excel.Visible = $false }
  $oldAlerts = $excel.DisplayAlerts
  $excel.DisplayAlerts = $false
  foreach ($b in $excel.Workbooks) { if ($b.FullName.Trim() -eq $Xlsx.Trim()) { $wb = $b; $found = $true; break } }
  if (-not $wb) { $wb = $excel.Workbooks.Open($Xlsx, 0, $false) }
  if ($wb.ReadOnly) {
    Set-Content -Path $Out -Value 'LOCKED' -Encoding UTF8
  } else {
    # 审计修复：任务表按名称定位，找不到就报错（不写别的表）
    $ws = $null
    if ($TaskSheet -eq '*') {
      # 预读失败：按默认规则取第一张（与 UI 默认规则一致；不再优先任务列表）
      $ws = $wb.Worksheets.Item(1)
    } elseif ($TaskSheet.Trim() -ne '') {
      foreach ($sh in $wb.Worksheets) { if ($sh.Name.Trim() -eq $TaskSheet.Trim()) { $ws = $sh; break } }
      if (-not $ws) { throw ('找不到任务工作表「' + $TaskSheet + '」') }
    } else {
      $ws = $wb.Worksheets.Item(1)
    }
    $rows = @(Import-Csv -Path $Csv -Encoding UTF8)
    # 审计修复：清写到原表实际末行（不再固定 2000 行，2001 行以后的旧数据也会被清掉）
    $lastA = $ws.Cells.Item($ws.Rows.Count, 1).End(-4162).Row
    $lastH = $ws.Cells.Item($ws.Rows.Count, 8).End(-4162).Row
    $last = [Math]::Max([Math]::Max($lastA, $lastH), ($rows.Count + 1))
    # 审计修复2：表无数据行时 $last=1 会让 Range('A2:H1') 被 Excel 规范化为 A1:H2 清掉表头，
    # 下限夹到 2（A2:H2 合法）并上限夹到末行，防御异常 CSV
    if ($last -lt 2) { $last = 2 }
    if ($last -gt $ws.Rows.Count) { $last = $ws.Rows.Count }
    $ws.Range(('A2:H' + $last)).ClearContents() | Out-Null
    $r = 2
    foreach ($row in $rows) {
      $ws.Cells.Item($r,1).Value2 = [string]$row.ID
      $ws.Cells.Item($r,2).Value2 = [string]$row.CTRL
      $ws.Cells.Item($r,3).Value2 = [string]$row.ACTION
      $ws.Cells.Item($r,4).Value2 = [string]$row.PRE
      $ws.Cells.Item($r,5).Value2 = [string]$row.PARAM
      $ws.Cells.Item($r,6).Value2 = [string]$row.POST
      $ws.Cells.Item($r,7).Value2 = [string]$row.LOOP
      $ws.Cells.Item($r,8).Value2 = [string]$row.REMARK
      $r++
    }
    # 06 审计修复：把任务表移到首位——引擎读 xlsx 时默认取第一张，不重排会执行另一张表
    # 多工作表：不再移动页签（保存必须保留原页签顺序；引擎已支持按表名读）
    $wb.Save()
    Set-Content -Path $Out -Value 'OK' -Encoding UTF8
  }
} catch {
  Set-Content -Path $Out -Value ('ERR:' + $_.Exception.Message) -Encoding UTF8
} finally {
  # 审计修复：异常/只读等所有路径统一关工作簿、Quit、释放 COM，避免残留隐藏 EXCEL.EXE 锁住表格
  if ($excel -ne $null) {
    try { $excel.DisplayAlerts = $oldAlerts } catch {}
    if ($wb -ne $null -and ($created -or (-not $found))) { try { $wb.Close($false) } catch {} }
    if ($created) { try { $excel.Quit() } catch {} }
    try { if ($wb -ne $null) { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($wb) } } catch {}
    try { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($excel) } catch {}
  }
}
)pwsh";

// .bak 备份路径（exe目录\Save\<xlsx 文件名>.<源路径 hash>）
// 08：备份名带源路径 hash——不同目录的同名工作簿不再共用同一个 .bak（只保留 1 份时互相覆盖）
static std::string backupBasePath(const std::string& xlsxPath) {
    std::string name = xlsxPath;
    auto pos = name.find_last_of("\\/");
    if (pos != std::string::npos) name = name.substr(pos + 1);
    std::wstring wPath(xlsxPath.begin(), xlsxPath.end());
    const size_t h = std::hash<std::wstring>{}(wPath);
    char hex[24];
    std::snprintf(hex, sizeof(hex), "%016llx", (unsigned long long)h); // 16 位 hex，控制文件名长度
    return exeDir() + "\\Save\\" + name + "." + hex;
}

// .bak 备份：存到 exe目录\Save\<文件名>.bak（.bak 最新，.bakN 更早，按偏好轮转保留 count 份）
// 审计修复：任何一步失败都返回 false 由调用方中止保存；先复制到 .bak.tmp 成功后再轮转，
// 避免 count=1 时"先删唯一旧备份、再复制失败"导致备份彻底丢失。
static bool backupFileRotate(const std::string& xlsxPath, int count, std::string& err) {
    if (count < 1) count = 1;
    std::string dir = exeDir() + "\\Save";
    if (!CreateDirectoryW(utf8ToWstring(dir).c_str(), nullptr)
        && GetLastError() != ERROR_ALREADY_EXISTS) {
        err = "无法创建备份目录 " + dir + "（" + ax::winErrText(GetLastError()) + "），已中止保存以保护原表";
        return false;
    }
    std::string base = backupBasePath(xlsxPath);
    auto bakName = [&](int k) { return base + ".bak" + (k == 1 ? "" : std::to_string(k)); };
    std::wstring tmpBak = utf8ToWstring(base + ".bak.tmp");
    DeleteFileW(tmpBak.c_str());
    if (!CopyFileW(utf8ToWstring(xlsxPath).c_str(), tmpBak.c_str(), FALSE)) {
        err = "无法创建备份 " + base + ".bak.tmp（" + ax::winErrText(GetLastError())
            + "），已中止保存以保护原表";
        return false;
    }
    if (count >= 2) {
        if (!DeleteFileW(utf8ToWstring(bakName(count)).c_str())
            && GetLastError() != ERROR_FILE_NOT_FOUND) {
            err = "备份轮转失败（无法删除最旧备份 " + bakName(count) + "："
                + ax::winErrText(GetLastError()) + "），已中止保存";
            DeleteFileW(tmpBak.c_str());
            return false;
        }
        for (int k = count - 1; k >= 1; --k) {
            if (!MoveFileExW(utf8ToWstring(bakName(k)).c_str(), utf8ToWstring(bakName(k + 1)).c_str(),
                             MOVEFILE_REPLACE_EXISTING | MOVEFILE_COPY_ALLOWED)
                && GetLastError() != ERROR_FILE_NOT_FOUND) {
                err = "备份轮转失败（" + bakName(k) + " → " + bakName(k + 1) + "），已中止保存";
                DeleteFileW(tmpBak.c_str());
                return false;
            }
        }
    }
    if (!MoveFileExW(tmpBak.c_str(), utf8ToWstring(bakName(1)).c_str(),
                     MOVEFILE_REPLACE_EXISTING | MOVEFILE_COPY_ALLOWED)) {
        err = "备份写入失败（" + bakName(1) + "：" + ax::winErrText(GetLastError()) + "），已中止保存";
        DeleteFileW(tmpBak.c_str());
        return false;
    }
    return true;
}

// 保存前备份（按界面偏好：可关、可设保留份数）
// 审计修复：偏好由调用方传入快照（保存线程不再直接读全局单例，避开主线程设置窗口的并发写）
static bool backupFile(const std::string& xlsxPath, const UiPrefs& prefs, std::string& err) {
    if (!prefs.autoBackup) return true;
    return backupFileRotate(xlsxPath, prefs.backupCount, err);
}

// 写宏块（块列表 sheet；不存在则新建）
static const char* kSaveBlocksPs = R"pwsh(param([string]$Csv = '', [string]$Xlsx = '', [string]$Out = '', [string]$MoveSheet = '', [string]$TaskSheet = '')
$ErrorActionPreference = 'Stop'
$excel = $null; $wb = $null; $created = $false; $found = $false; $oldAlerts = $true
try {
  try { $excel = [System.Runtime.InteropServices.Marshal]::GetActiveObject('Excel.Application') }
  catch { $excel = New-Object -ComObject Excel.Application; $created = $true }
  if ($created) { $excel.Visible = $false }
  $oldAlerts = $excel.DisplayAlerts
  $excel.DisplayAlerts = $false
  foreach ($b in $excel.Workbooks) { if ($b.FullName.Trim() -eq $Xlsx.Trim()) { $wb = $b; $found = $true; break } }
  if (-not $wb) { $wb = $excel.Workbooks.Open($Xlsx, 0, $false) }
  if ($wb.ReadOnly) {
    Set-Content -Path $Out -Value 'LOCKED' -Encoding UTF8
  } else {
    $ws = $null
    foreach ($sh in $wb.Worksheets) { if ($sh.Name.Trim() -eq '块列表') { $ws = $sh; break } }
    if (-not $ws) {
      # 审计修复：新建「块列表」表必须先写表头行，并移到末尾（Add 默认插到活动表之前，会变成第一张）
      $ws = $wb.Worksheets.Add()
      if ($ws.Index -ne $wb.Worksheets.Count) {
        try {
          $ws.Move([System.Reflection.Missing]::Value, $wb.Worksheets.Item($wb.Worksheets.Count)) | Out-Null
        } catch {
          # 移动失败时删掉刚建的空表，避免在用户表里留下无名空表
          try { $ws.Delete() } catch {}
          throw
        }
      }
      $ws.Name = '块列表'
      $hdr = @('步骤ID','流程控制','动作类型','执行前延迟','参数','执行后延迟','循环次数','用法备注')
      for ($c = 1; $c -le 8; $c++) { $ws.Cells.Item(1,$c).Value2 = [string]$hdr[($c - 1)] }
    }
    $rows = @(Import-Csv -Path $Csv -Encoding UTF8)
    # 审计修复：清写到原表实际末行（不再固定 2000 行）
    $lastA = $ws.Cells.Item($ws.Rows.Count, 1).End(-4162).Row
    $lastH = $ws.Cells.Item($ws.Rows.Count, 8).End(-4162).Row
    $last = [Math]::Max([Math]::Max($lastA, $lastH), ($rows.Count + 1))
    # 审计修复2：表无数据行时 $last=1 会让 Range('A2:H1') 被 Excel 规范化为 A1:H2 清掉表头，
    # 下限夹到 2（A2:H2 合法）并上限夹到末行，防御异常 CSV
    if ($last -lt 2) { $last = 2 }
    if ($last -gt $ws.Rows.Count) { $last = $ws.Rows.Count }
    $ws.Range(('A2:H' + $last)).ClearContents() | Out-Null
    $r = 2
    foreach ($row in $rows) {
      $ws.Cells.Item($r,1).Value2 = [string]$row.ID
      $ws.Cells.Item($r,2).Value2 = [string]$row.CTRL
      $ws.Cells.Item($r,3).Value2 = [string]$row.ACTION
      $ws.Cells.Item($r,4).Value2 = [string]$row.PRE
      $ws.Cells.Item($r,5).Value2 = [string]$row.PARAM
      $ws.Cells.Item($r,6).Value2 = [string]$row.POST
      $ws.Cells.Item($r,7).Value2 = [string]$row.LOOP
      $ws.Cells.Item($r,8).Value2 = [string]$row.REMARK
      $r++
    }
    $wb.Save()
    Set-Content -Path $Out -Value 'OK' -Encoding UTF8
  }
} catch {
  Set-Content -Path $Out -Value ('ERR:' + $_.Exception.Message) -Encoding UTF8
} finally {
  # 审计修复：异常路径也统一关工作簿、Quit、释放 COM，避免残留隐藏 EXCEL.EXE
  if ($excel -ne $null) {
    try { $excel.DisplayAlerts = $oldAlerts } catch {}
    if ($wb -ne $null -and ($created -or (-not $found))) { try { $wb.Close($false) } catch {} }
    if ($created) { try { $excel.Quit() } catch {} }
    try { if ($wb -ne $null) { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($wb) } } catch {}
    try { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($excel) } catch {}
  }
}
)pwsh";

std::string excelSave(const UiApp& app, const std::string& xlsxPath, const std::string& sheetName) {
    // 审计修复：保存线程入口拷贝偏好快照（主线程设置窗口可能同时改偏好，不能逐字段读全局单例）
    const UiPrefs prefs = uiPrefs();
    // 审计修复：任务表判定统一（优先精确「任务列表」，否则第一个工作表），快路径/COM 回退/加载共用；
    // 无法预读工作簿（文件被独占锁等）时不直接判死：交给 COM 在打开后的工作簿上按同一规则定位
    //（快路径同样读不到文件，会自动回退），避免丢掉"文件被 Excel 打开仍能保存"的能力
    std::string taskSheet, sheetErr;
    bool preReadOk = true; // 预读成功才允许快路径：预读失败时快写会把步骤写进错误/新建的表
    if (!resolveTaskSheet(xlsxPath, taskSheet, sheetErr, sheetName)) {
        preReadOk = false;
        if (!sheetName.empty()) {
            // 显式表名但预读失败（文件被 Excel 独占等）：不中止也不回退，交给 COM 在
            // 打开的工作簿上按显式名定位（找不到由脚本 throw「找不到任务工作表」，不回退第一张）
            ax::g_log.warn("无法预读工作簿（" + sheetErr + "），改由 Excel 按显式表名「" + sheetName + "」定位");
            taskSheet = sheetName;
        } else {
            ax::g_log.warn("无法预读工作簿（" + sheetErr + "），改由 Excel 打开后按默认规则（第一张）定位");
            taskSheet = "*"; // 特殊标记：COM 脚本取第一张（与 UI 默认规则一致）
        }
    }
    // 列顺序非标准的任务表：保存按固定 A–H 写回会串列 → 拒绝。
    // 文件没被外部改过就复用加载时的检测结果（省一次整表转换）；被改过（改名/Excel 调列）→ 现读目标表。
    // 读不到（文件被独占等）时不拒绝，交给 COM 按名写（那条路径的表名匹配已校验）。
    if (preReadOk) {
        const bool fileTouched = (app.loadedMtime != 0 && fileMtime(xlsxPath) != app.loadedMtime);
        int colR;
        if (!fileTouched && app.loadedMtime != 0)
            colR = app.columnOrderOk ? 1 : 0;
        else
            colR = checkSheetColumnOrder(xlsxPath, taskSheet);
        if (colR == 0) {
            const std::string shown = taskSheet.empty() ? std::string("第一张") : taskSheet;
            return "任务表「" + shown + "」列顺序非标准：保存会串列，已中止（请复制成标准 8 列模板后再保存）";
        }
    }
    // 审计修复：备份失败必须中止保存（原先备份失败被吞掉，仍继续覆盖原表，用户数据不可恢复）
    {
        std::string bkErr;
        if (!backupFile(xlsxPath, prefs, bkErr)) return bkErr;
    }
    // 审计修复：块表存在但解析失败时禁止写块表（否则空块表会覆盖用户原有块数据）
    const bool blockBroken = g_blockSheetBroken && g_blockSheetBrokenPath == xlsxPath;
    // 块表只在「本次会话改过块」或「表格本来没有块表、需要新建」时写；
    // 否则不碰已有「块列表」表（避免无条件重写覆盖用户在 Excel 里手改的公共块）。
    const bool writeBlocks = !blockBroken && (app.blocksDirty || (!app.hasBlockSheet && !app.blocks.empty()));
    // 审计修复2：固定 "WARN:" 前缀区分「成功但有警告」与失败——RunWin::savePoll 据此仍置
    // saveState=1 并同步设置窗口的修改基准，避免任务表已保存却显示 ✗ 且无法清除
    const std::string blockBrokenNote =
        "WARN:任务表已保存；「块列表」表内容无法识别（旧格式？），已跳过块表写入（原块数据未改动）";
    // 禁用行保存语义（用户拍板）：禁用状态不持久化——保存时动作列写回禁用前的原动作
    // （origAction 非空 = 会话内禁用的行，Excel 原数据不破坏；空 = 表格里本来就是「无执行」，保持不变）。
    // 控制行（if/else/end/loop/loopend）：C 列恒为空，不参与禁用语义（防把「无执行」写进控制行）。
    auto actOf = [](const UiStep& s) {
        if (!s.ctrl.empty()) return s.action;
        return s.disabled ? (s.origAction.empty() ? std::string("无执行") : s.origAction)
                          : s.action;
    };
    // 浮点字段规范化：".1" → "0.1"（参数检查器输入框激活中直接保存时也兜底）
    auto nf = [](std::string v) {
        if (!v.empty() && v[0] == '.') v.insert(0, "0");
        else if (v.size() >= 2 && v[0] == '-' && v[1] == '.') v.insert(1, "0");
        return v;
    };
    // 1) 快路径：C++ 直接重写 sheet（stored zip，毫秒级）；失败（表格被 Excel 打开锁定等）回退 COM
    // 预读失败时不能走快路径：会把步骤写进名为 "*" 的新表或猜错表——此时只能交给 COM
    if (preReadOk && taskSheet != "*") {
        std::vector<std::vector<std::string>> rows;
        rows.push_back({ "步骤ID", "流程控制", "动作类型", "执行前延迟", "参数", "执行后延迟", "循环次数", "用法备注" });
        for (const auto& s : app.steps)
            rows.push_back({ s.id, s.ctrl, actOf(s),
                             nf(s.pre), s.param, nf(s.post), s.loop, s.remark });
        std::vector<std::vector<std::string>> brows;
        brows.push_back({ "步骤ID", "流程控制", "动作类型", "执行前延迟", "参数", "执行后延迟", "循环次数", "用法备注" });
        for (const auto& b : app.blocks) {
            brows.push_back({ b.first + "_Start", "", "", "", "", "", "", "" });
            for (const auto& s : b.second)
                brows.push_back({ s.id, s.ctrl, actOf(s),
                                  nf(s.pre), s.param, nf(s.post), s.loop, s.remark });
            brows.push_back({ b.first + "_End", "", "", "", "", "", "", "" });
        }
        std::vector<std::pair<std::string, std::vector<std::vector<std::string>>>> sheets;
        sheets.push_back({ taskSheet, rows }); // 审计修复：按解析出的任务表名写（空 = 第一个工作表）
        // 块列表：有块时写（无表自动按任务列表模板新建）；
        // 无块但表格本来有块列表表 → 写表头清空旧块数据（防删光块后旧块复活）；
        // 无块且表格本无块列表表 → 不写（不主动建空表，符合"新建块时才建表"）
        if (writeBlocks)
            sheets.push_back({ "块列表", brows });
        // 多工作表：按名称写回，不传 moveFirst（保留原页签顺序；旧「移到第一张」会让保存后方案跳页）
        std::string fastErr = ax::xlsxWriteSheets(xlsxPath, sheets);
        if (fastErr.empty())
            return blockBroken ? blockBrokenNote : "";
        ax::g_log.info("快写表格失败（" + fastErr + "），回退 PowerShell/Excel COM 保存");
    }
    // 2) 回退：PowerShell + Excel COM（能附着被 Excel 打开的文件写）
    // 审计修复：临时 CSV 名带源表路径 hash（固定名在双开/换表时会互相覆盖）
    std::string csv = uiTempCsv(xlsxPath, "ui_save");
    {
        std::ofstream f(utf8ToWstring(csv), std::ios::binary | std::ios::trunc);
        f << "\xEF\xBB\xBF";
        f << "ID,CTRL,ACTION,PRE,PARAM,POST,LOOP,REMARK\r\n";
        for (const auto& s : app.steps) {
            f << csvField(s.id) << ',' << csvField(s.ctrl)
              << ',' << csvField(s.disabled ? (s.origAction.empty() ? "无执行" : s.origAction) : s.action) << ','
              << csvField(nf(s.pre)) << ',' << csvField(s.param) << ',' << csvField(nf(s.post)) << ','
              << csvField(s.loop) << ',' << csvField(s.remark) << "\r\n";
        }
        f.flush();
        // 审计修复2：临时 CSV 写入失败必须中止（半截 CSV 会被 COM 回退清写后写进表格）
        if (!f.good())
            return "写入临时 CSV 失败（Temp 目录不可写/磁盘满），已中止保存（原表未改动）";
    }
    // 审计修复：把任务表名传给 COM 脚本（脚本按精确名定位，与快路径/加载一致）
    std::string e1 = runPsScript(kSaveStepsPs, utf8ToWstring(xlsxPath), utf8ToWstring(csv), L"",
                                 utf8ToWstring(taskSheet));
    if (!e1.empty()) return e1;
    if (writeBlocks) {
        // 审计修复：COM 回退是两次独立写，块表写入前留一份"任务表已保存"快照；
        // 块表失败时明确提示并保留快照，用户可手动恢复，不再静默半写
        std::string taskSnap = backupBasePath(xlsxPath) + ".bak.tasks";
        if (!CopyFileW(utf8ToWstring(xlsxPath).c_str(), utf8ToWstring(taskSnap).c_str(), FALSE))
            return "任务表已保存，但块表写入前的状态快照失败（" + ax::winErrText(GetLastError())
                 + "）；已中止块表写入，原块数据未改动";
        // 块：写「块列表」sheet（夹层格式：块名_Start … 块名_End，块内步骤 ID 保持块内编号）
        std::string bcsv = uiTempCsv(xlsxPath, "ui_blocks_save");
        {
            std::ofstream f(utf8ToWstring(bcsv), std::ios::binary | std::ios::trunc);
            f << "\xEF\xBB\xBF";
            f << "ID,CTRL,ACTION,PRE,PARAM,POST,LOOP,REMARK\r\n";
            for (const auto& b : app.blocks) {
                f << csvField(b.first + "_Start") << ",,,,,,,\r\n";
                for (const auto& s : b.second) {
                    f << csvField(s.id) << ',' << csvField(s.ctrl)
                      << ',' << csvField(s.disabled ? (s.origAction.empty() ? "无执行" : s.origAction) : s.action) << ','
                      << csvField(nf(s.pre)) << ',' << csvField(s.param) << ',' << csvField(nf(s.post)) << ','
                      << csvField(s.loop) << ',' << csvField(s.remark) << "\r\n";
                }
                f << csvField(b.first + "_End") << ",,,,,,,\r\n";
            }
            f.flush();
            // 审计修复2：块表临时 CSV 写入失败必须中止（任务表此时已保存，块表原数据未改动）
            if (!f.good())
                return "任务表已保存；写入块表临时 CSV 失败（Temp 目录不可写/磁盘满），"
                       "已中止块表写入（原块数据未改动）";
        }
        std::string e2 = runPsScript(kSaveBlocksPs, utf8ToWstring(xlsxPath), utf8ToWstring(bcsv), L"");
        if (!e2.empty())
            return "任务表已保存；块列表表写入失败：" + e2 + "（已保留快照 " + taskSnap
                 + "，可手动恢复任务表）";
    }
    return blockBroken ? blockBrokenNote : "";
}

// ================= 配置表 =================

std::vector<CfgGroup> excelReadConfig(const std::string& xlsxPath, std::string& err) {
    // 审计修复：临时 CSV 名带源表路径 hash 并先删旧文件（防 mtime 缓存读到别的表/旧内容）
    std::string tmp = uiTempCsv(xlsxPath, "ui_cfg");
    DeleteFileW(utf8ToWstring(tmp).c_str());
    ax::XlsxToCsv conv;
    if (!conv.convert(xlsxPath, tmp, "配置表", true)) { err = "未找到「配置表」工作表"; return {}; }
    std::string content = readFileAscii(utf8ToWstring(tmp));
    std::vector<CfgGroup> groups;
    // 按 CSV 记录解析（与任务表同一状态机）：单元格内换行/逗号不会把一条配置拆成两条
    const auto records = ax::parseCsvRecords(content);
    int rowNo = 1;
    for (size_t ri = 0; ri < records.size(); ++ri) {
        const int curRow = rowNo++; // 行号从 1 起算（Excel 实际行号）
        const auto& cells = records[ri];
        std::string a = cells.size() > 0 ? cells[0] : "";
        std::string b = cells.size() > 1 ? cells[1] : "";
        std::string c = cells.size() > 2 ? cells[2] : "";
        if (a.empty() || a == "配置项") continue; // 表头/空行
        if (b.empty() && c.empty()) {             // 分组行
            groups.push_back({ a, {} });
            continue;
        }
        if (groups.empty()) groups.push_back({ "其他", {} });
        groups.back().items.push_back({ curRow, a, b, c });
    }
    err.clear();
    return groups;
}

static const char* kSaveCfgPs = R"pwsh(param([string]$Csv = '', [string]$Xlsx = '', [string]$Out = '', [string]$MoveSheet = '', [string]$TaskSheet = '')
$ErrorActionPreference = 'Stop'
$excel = $null; $wb = $null; $created = $false; $found = $false; $oldAlerts = $true
try {
  try { $excel = [System.Runtime.InteropServices.Marshal]::GetActiveObject('Excel.Application') }
  catch { $excel = New-Object -ComObject Excel.Application; $created = $true }
  if ($created) { $excel.Visible = $false }
  $oldAlerts = $excel.DisplayAlerts
  $excel.DisplayAlerts = $false
  foreach ($b in $excel.Workbooks) { if ($b.FullName.Trim() -eq $Xlsx.Trim()) { $wb = $b; $found = $true; break } }
  if (-not $wb) { $wb = $excel.Workbooks.Open($Xlsx, 0, $false) }
  if ($wb.ReadOnly) {
    Set-Content -Path $Out -Value 'LOCKED' -Encoding UTF8
  } else {
    $ws = $null
    foreach ($sh in $wb.Worksheets) { if ($sh.Name.Trim() -eq '配置表') { $ws = $sh; break } }
    if (-not $ws) { throw '找不到「配置表」工作表' }
    $rows = @(Import-Csv -Path $Csv -Encoding UTF8)
    # 审计修复：按 A 列实际末行建 name→行号映射（不再固定扫 2000 行）
    $last = $ws.Cells.Item($ws.Rows.Count, 1).End(-4162).Row
    if ($last -lt 1) { $last = 1 }
    $map = @{}
    for ($r = 1; $r -le $last; $r++) {
      $a = $ws.Cells.Item($r, 1).Value2
      if ($a -ne $null) {
        $k = ([string]$a).Trim()
        if ($k -ne '' -and -not $map.ContainsKey($k)) { $map[$k] = $r }
      }
    }
    # 审计修复：未匹配的改动项必须报错（原先静默丢弃）；全部能匹配才写，避免半写
    $missing = @()
    foreach ($row in $rows) {
      $k = ([string]$row.NAME).Trim()
      if (-not $map.ContainsKey($k)) { $missing += $k }
    }
    if ($missing.Count -gt 0) { throw ('配置表中找不到配置项：' + ($missing -join '、')) }
    foreach ($row in $rows) {
      $k = ([string]$row.NAME).Trim()
      $ws.Cells.Item($map[$k], 2).Value2 = [string]$row.VAL
    }
    # 多工作表：不再把任务表移到第一位（旧 moveSheet 重排链路已废弃，保存只重写「配置表」）
    $wb.Save()
    Set-Content -Path $Out -Value 'OK' -Encoding UTF8
  }
} catch {
  Set-Content -Path $Out -Value ('ERR:' + $_.Exception.Message) -Encoding UTF8
} finally {
  # 审计修复：异常/只读路径也统一关闭并退出隐藏 Excel
  if ($excel -ne $null) {
    try { $excel.DisplayAlerts = $oldAlerts } catch {}
    if ($wb -ne $null -and ($created -or (-not $found))) { try { $wb.Close($false) } catch {} }
    if ($created) { try { $excel.Quit() } catch {} }
    try { if ($wb -ne $null) { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($wb) } } catch {}
    try { [void][System.Runtime.InteropServices.Marshal]::ReleaseComObject($excel) } catch {}
  }
}
)pwsh";

std::string excelSaveConfig(const std::string& xlsxPath,
                            const std::vector<std::pair<std::string, std::string>>& changes,
                            const std::string& runSheet) {
    if (changes.empty() && runSheet.empty()) return "";
    // 审计修复：保存线程入口拷贝偏好快照；备份失败中止保存
    const UiPrefs prefs = uiPrefs();
    {
        std::string bkErr;
        if (!backupFile(xlsxPath, prefs, bkErr)) return bkErr;
    }
    // 1) 快路径：读现有配置表 → 应用改动 → C++ 直接重写 sheet（毫秒级）
    {
        // 审计修复：临时 CSV 名带源表 hash 并先清旧文件（防 mtime 缓存串表）
        std::string tmp = uiTempCsv(xlsxPath, "ui_cfg");
        DeleteFileW(utf8ToWstring(tmp).c_str());
        ax::XlsxToCsv conv;
        // 读不到配置表（表不存在/文件被独占锁）时仍回退 COM：由 Excel 给出 LOCKED 或
        // "找不到「配置表」"的准确原因，不丢"文件被 Excel 打开仍能保存"的能力
        if (!conv.convert(xlsxPath, tmp, "配置表", true)) {
            ax::g_log.info("读取配置表失败，回退 PowerShell/Excel COM 保存");
        } else {
            std::string content = readFileAscii(utf8ToWstring(tmp));
            std::vector<std::vector<std::string>> rows;
            rows.push_back({ "配置项", "值", "说明" });
            std::vector<bool> matched(changes.size(), false);
            // 按 CSV 记录解析：配置值/说明里的换行不会把一条记录拆成两行写回
            const auto records = ax::parseCsvRecords(content);
            // 审计修复2：出现 A 列为空的行（说明/分组占位行，或空行在 CSV 中留下的空记录）时，
            // 无法确认 CSV 记录号与 Excel 行号连续，快路径按记录序写会写错行 → 改走 COM 回退
            bool rowNoUncertain = false;
            for (size_t ri = 0; ri < records.size(); ++ri) {
                const auto& cells = records[ri];
                std::string a = cells.size() > 0 ? cells[0] : "";
                std::string b = cells.size() > 1 ? cells[1] : "";
                std::string c = cells.size() > 2 ? cells[2] : "";
                // 第 1 条记录恒为表头位（固定用标准表头写回，保持现有输出格式）；
                // 其余记录原样占位写回；A 列为空说明可能存在被跳过的空行 → 标记后走 COM
                if (trimStr(a).empty()) rowNoUncertain = true;
                if (ri == 0) continue;
                for (size_t i = 0; i < changes.size(); ++i) {
                    if (!a.empty() && trimStr(a) == trimStr(changes[i].first)) {
                        b = changes[i].second; // 按名改 B 列值
                        matched[i] = true;
                    }
                }
                rows.push_back({ a, b, c });
            }
            // 审计修复：未匹配的改动项必须报错（原先静默丢弃，界面仍显示"保存成功"）
            std::string missing;
            for (size_t i = 0; i < changes.size(); ++i) {
                if (matched[i]) continue;
                if (!missing.empty()) missing += "、";
                missing += changes[i].first;
            }
            if (!missing.empty())
                return "配置表中找不到配置项：" + missing + "（已中止保存，原表未改动）";
            if (rowNoUncertain) {
                // 审计修复2：kSaveCfgPs 按 A 列配置项名映射实际行号写 B 列，不依赖 CSV 行号
                ax::g_log.info("配置表 CSV 含 A 列为空的行（行号可能压缩），改走 PowerShell/Excel COM 保存");
            } else {
                std::vector<std::pair<std::string, std::vector<std::vector<std::string>>>> sheets;
                sheets.push_back({ "配置表", rows });
                // 多工作表：不再传 runSheet 把任务表挪到第一位（旧 moveFirst 重排链路已废弃），
                // 配置保存只重写「配置表」，页签顺序保持不变。
                (void)runSheet;
                std::string fastErr = ax::xlsxWriteSheets(xlsxPath, sheets);
                if (fastErr.empty()) return "";
                ax::g_log.info("快写配置表失败（" + fastErr + "），回退 PowerShell/Excel COM 保存");
            }
        }
    }
    // 2) 回退：PowerShell + Excel COM
    // 审计修复：临时 CSV 名带源表 hash（固定名双开时会互相覆盖）
    std::string csv = uiTempCsv(xlsxPath, "ui_cfg_save");
    {
        std::ofstream f(utf8ToWstring(csv), std::ios::binary | std::ios::trunc);
        f << "\xEF\xBB\xBF";
        f << "NAME,VAL\r\n";
        for (auto& ch : changes)
            f << csvField(ch.first) << ',' << csvField(ch.second) << "\r\n";
        f.flush();
        // 审计修复2：临时 CSV 写入失败必须中止（半截 CSV 会被 COM 回退按名写错配置项）
        if (!f.good())
            return "写入临时 CSV 失败（Temp 目录不可写/磁盘满），已中止保存（原表未改动）";
    }
    // runSheet 不再用于重排（旧 moveSheet 链路已废弃），传空 = 只重写配置表、不动页签顺序
    std::string e = runPsScript(kSaveCfgPs, utf8ToWstring(xlsxPath), utf8ToWstring(csv), L"");
    if (!e.empty()) return e;
    return "";
}

// ================= 工作表清单 =================

// 执行外部程序并等待结束（返回退出码；启动失败返回 -1）
static int runAndWaitExe(const std::wstring& app, const std::wstring& args) {
    STARTUPINFOW si{};
    si.cb = sizeof(si);
    si.dwFlags = STARTF_USESHOWWINDOW;
    si.wShowWindow = SW_HIDE;
    PROCESS_INFORMATION pi{};
    std::wstring cmdline = L"\"" + app + L"\" " + args;
    if (!CreateProcessW(app.c_str(), cmdline.data(), nullptr, nullptr, FALSE,
                        CREATE_NO_WINDOW, nullptr, nullptr, &si, &pi))
        return -1;
    WaitForSingleObject(pi.hProcess, 30000);
    DWORD code = 0;
    GetExitCodeProcess(pi.hProcess, &code);
    CloseHandle(pi.hThread);
    CloseHandle(pi.hProcess);
    return (int)code;
}

// 删除临时目录树（失败可忽略：只是清理 Temp 残留）
static void removeDirTree(const std::wstring& dir) {
    runAndWaitExe(L"C:\\Windows\\System32\\cmd.exe", L"/c rmdir /s /q \"" + dir + L"\"");
}

// workbook.xml 属性值的 XML 实体解码（&amp; &lt; &gt; &quot; &apos; 与 &#十进制; / &#x十六进制;）。
// Excel 把含 & < > " ' 的页签名存成实体，读出来必须还原成显示名；否则按名匹配/保存都会失败。
static std::string xmlDecodeAttr(const std::string& in) {
    static auto appendUtf8 = [](std::string& out, unsigned long code) {
        if (code < 0x80) {
            out += (char)code;
        } else if (code < 0x800) {
            out += (char)(0xC0 | (code >> 6));
            out += (char)(0x80 | (code & 0x3F));
        } else if (code < 0x10000) {
            out += (char)(0xE0 | (code >> 12));
            out += (char)(0x80 | ((code >> 6) & 0x3F));
            out += (char)(0x80 | (code & 0x3F));
        } else {
            out += (char)(0xF0 | (code >> 18));
            out += (char)(0x80 | ((code >> 12) & 0x3F));
            out += (char)(0x80 | ((code >> 6) & 0x3F));
            out += (char)(0x80 | (code & 0x3F));
        }
    };
    std::string out;
    out.reserve(in.size());
    for (size_t i = 0; i < in.size(); ++i) {
        if (in[i] != '&') { out += in[i]; continue; }
        const size_t semi = in.find(';', i + 1);
        if (semi == std::string::npos || semi - i > 10) { out += in[i]; continue; }
        const std::string ent = in.substr(i + 1, semi - i - 1);
        bool handled = false;
        if (ent == "amp") { out += '&'; handled = true; }
        else if (ent == "lt") { out += '<'; handled = true; }
        else if (ent == "gt") { out += '>'; handled = true; }
        else if (ent == "quot") { out += '"'; handled = true; }
        else if (ent == "apos") { out += '\''; handled = true; }
        else if (!ent.empty() && ent[0] == '#') {
            unsigned long code = 0;
            if (ent.size() > 2 && (ent[1] == 'x' || ent[1] == 'X'))
                code = std::strtoul(ent.c_str() + 2, nullptr, 16);
            else if (ent.size() > 1)
                code = std::strtoul(ent.c_str() + 1, nullptr, 10);
            if (code > 0 && code <= 0x10FFFF) { appendUtf8(out, code); handled = true; }
        }
        if (handled) i = semi;
        else out += in[i];
    }
    return out;
}

std::vector<std::string> excelSheetNames(const std::string& xlsxPath, std::string& err) {
    wchar_t buf[MAX_PATH]{};
    GetTempPathW(MAX_PATH, buf);
    // 审计修复：每次用唯一临时目录（不再复用上次残留），tar 失败直接返回错误、不读旧 workbook.xml
    static std::atomic<unsigned> seq{ 0 };
    std::wstring dir = std::wstring(buf) + L"AutoX_names_" + std::to_wstring(GetCurrentProcessId())
                     + L"_" + std::to_wstring(seq.fetch_add(1));
    CreateDirectoryW(dir.c_str(), nullptr); // tar -C 需要目录已存在
    int rc = runAndWaitExe(L"C:\\Windows\\System32\\tar.exe",
                           L"-xf \"" + utf8ToWstring(xlsxPath) + L"\" -C \"" + dir + L"\"");
    if (rc != 0) {
        removeDirTree(dir);
        err = "解包工作簿失败（tar 返回 " + std::to_string(rc) + "，文件可能不是 xlsx 或已损坏）";
        return {};
    }
    std::string wb = readFileAscii(dir + L"\\xl\\workbook.xml");
    std::vector<std::string> names;
    if (wb.empty()) {
        removeDirTree(dir);
        err = "解析工作簿失败（缺少 xl/workbook.xml）";
        return names;
    }
    size_t p = 0;
    while ((p = wb.find("<sheet", p)) != std::string::npos) {
        auto e = wb.find('>', p);
        if (e == std::string::npos) break;
        std::string tag = wb.substr(p, e - p + 1);
        std::string key = "name=\"";
        auto np = tag.find(key);
            if (np != std::string::npos) {
                np += key.size();
                auto ne = tag.find('"', np);
                if (ne != std::string::npos)
                    names.push_back(xmlDecodeAttr(tag.substr(np, ne - np))); // 还原 &amp; 等为显示名
            }
        p = e + 1;
    }
    removeDirTree(dir);
    err.clear();
    return names;
}

// 审计修复：统一任务表判定——优先精确「任务列表」（忽略表名首尾空格），
// 否则回落到第一个工作表（sheetName 空串 = 第一个，与 xlsxWriteSheets / XlsxToCsv 约定一致）。
// excelLoad / excelSave 快路径 / COM 回退 / RunWin 运行临时表全部走这里，不再各用一套判定。
bool resolveTaskSheet(const std::string& xlsxPath, std::string& sheetName, std::string& err,
                      const std::string& preferred) {
    sheetName.clear();
    std::string nerr;
    auto names = excelSheetNames(xlsxPath, nerr);
    if (!nerr.empty()) { err = nerr; return false; }
    if (names.empty()) { err = "工作簿里没有任何工作表"; return false; }
    // 显式表名（下拉/命令行）：精确匹配，找不到就失败，不回退第一张
    if (!preferred.empty()) {
        const std::string want = trimStr(preferred);
        for (const auto& n : names)
            if (trimStr(n) == want) { sheetName = n; return true; }
        err = "找不到工作表「" + preferred + "」";
        return false;
    }
    // 默认规则（用户定稿）：未设置默认方案时取第一张工作表。
    // 旧「任务列表优先 / 唯一任务_」规则已按用户要求移除；默认方案改在设置窗口配置
    // （UiPrefs.defaultSheet，启动时由 main.cpp 读出来当显式表名传入）。
    sheetName.clear(); // 空串 = 第一张工作表（xlsxWriteSheets / XlsxToCsv 约定）
    return true;
}

// ================= 修改时间 =================

long long fileMtime(const std::string& path) {
    WIN32_FILE_ATTRIBUTE_DATA d{};
    if (!GetFileAttributesExW(utf8ToWstring(path).c_str(), GetFileExInfoStandard, &d)) return 0;
    ULARGE_INTEGER u;
    u.LowPart = d.ftLastWriteTime.dwLowDateTime;
    u.HighPart = d.ftLastWriteTime.dwHighDateTime;
    return (long long)u.QuadPart;
}

} // namespace axui
