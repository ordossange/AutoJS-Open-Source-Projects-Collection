#include "core/App.h"
#include "core/Config.h"
#include "core/Logger.h"
#include "script/XlsxToCsv.h"
#include "script/CsvLoader.h"
#include "script/ConfigLoader.h"
#include "script/ParamParser.h"
#include "script/Executor.h"
#include "vision/TextFinder.h"
#include <Windows.h>
#include <shellapi.h>
#include <string>
#include <vector>
#include <thread>
#include <chrono>
#include <algorithm>
#include <cstdio>
#include <cctype>
#include <cwctype>

namespace ax {

namespace {

// 本轮运行是否由引擎创建了临时 CSV（只有这种文件才允许在结束时清理）
bool g_csvOwnedByRun = false;
std::string g_blockCsvThisRun; // 本轮块列表 CSV（清理时连同 .meta 一起删）

// 按配置在运行结束后清理临时 CSV（主表 + 块表 + 各自 .meta；都带 PID，属于本进程独有文件）
void cleanupCsvIfNeeded() {
    // 审计修复：只清理「本轮由引擎创建」的临时 CSV，绝不删除用户已有文件（含源表）
    if (!g_csvOwnedByRun) return;
    g_csvOwnedByRun = false;
    if (!g_cfg.clean_csv_after_run) { g_blockCsvThisRun.clear(); return; }
    auto removeCsv = [](const std::string& p) {
        if (p.empty()) return;
        const std::wstring wp = utf8ToWstring(p);
        DeleteFileW(wp.c_str());
        DeleteFileW((wp + L".meta").c_str());
    };
    const std::string mainCsv = g_cfg.Excel_CSVpath;
    removeCsv(mainCsv);
    removeCsv(g_blockCsvThisRun);
    g_blockCsvThisRun.clear();
    if (mainCsv.empty()) return;
    if (GetFileAttributesW(utf8ToWstring(mainCsv).c_str()) == INVALID_FILE_ATTRIBUTES)
        g_log.info("已按配置清理临时 CSV: " + mainCsv);
    else
        g_log.warn("清理临时 CSV 失败（文件可能不存在）: " + mainCsv);
}

// ================= 结果文件（MCP 桥接用）=================
// 写 JSON 结果文件：先写 <path>.tmp 再原子替换，避免桥接读到半截 JSON。
static std::string jsonEscape(const std::string& s) {
    std::string out;
    out.reserve(s.size() + 8);
    for (unsigned char c : s) {
        switch (c) {
        case '"': out += "\\\""; break;
        case '\\': out += "\\\\"; break;
        case '\n': out += "\\n"; break;
        case '\r': out += "\\r"; break;
        case '\t': out += "\\t"; break;
        default:
            if (c < 0x20) {
                char b[8];
                std::snprintf(b, sizeof(b), "\\u%04x", c);
                out += b;
            } else {
                out += (char)c;
            }
        }
    }
    return out;
}

static void writeResultFile(const std::string& path, const std::string& body) {
    if (path.empty()) return;
    const std::wstring wp = utf8ToWstring(path);
    const std::wstring tmp = wp + L".tmp";
    HANDLE h = CreateFileW(tmp.c_str(), GENERIC_WRITE, 0, nullptr, CREATE_ALWAYS,
                           FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return;
    DWORD written = 0;
    WriteFile(h, body.data(), (DWORD)body.size(), &written, nullptr);
    CloseHandle(h);
    MoveFileExW(tmp.c_str(), wp.c_str(), MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH);
}

// 单动作（--exec-action）结果
static void writeExecResult(const std::string& path, bool ok, const std::string& action,
                            const std::string& param, long long ms, const std::string& msg,
                            bool releasedInput = true) {
    std::string body = "{\"ok\":";
    body += ok ? "true" : "false";
    body += ",\"action\":\"" + jsonEscape(action) + "\"";
    body += ",\"param\":\"" + jsonEscape(param) + "\"";
    body += ",\"elapsed_ms\":" + std::to_string(ms);
    body += ",\"released_input\":";
    body += releasedInput ? "true" : "false";
    body += ",\"message\":\"" + jsonEscape(msg) + "\"";
    body += ",\"error\":";
    body += ok ? "null" : ("\"" + jsonEscape(msg) + "\"");
    body += "}";
    writeResultFile(path, body);
}

// 整表运行（--result-file）结果
static void writeRunResult(const std::string& path, bool ok, int exitCode,
                           const std::string& sheet, bool stopped) {
    std::string body = "{\"ok\":";
    body += ok ? "true" : "false";
    body += ",\"exit_code\":" + std::to_string(exitCode);
    body += ",\"sheet\":\"" + jsonEscape(sheet) + "\"";
    body += ",\"last_step_id\":\"\"";
    body += ",\"reason\":\"";
    body += stopped ? "stopped" : (ok ? "completed" : "failed");
    body += "\"}";
    writeResultFile(path, body);
}

// 桌面执行锁（MCP 场景）：每轮执行实际获取，运行结束释放；句柄保留复用，进程退出系统清理。
// 修复：原实现持句柄后直接返回成功——UI 每轮新建工作线程，首轮线程退出后锁被遗弃、
// 外部进程可取得，UI 下一轮却跳过等待，两个任务可能同时向前台注入输入。现在每轮都实际 Wait。
static HANDLE g_desktopLock = nullptr;
static bool acquireDesktopLockForRun(std::string& err) {
    if (!g_desktopLock) {
        g_desktopLock = CreateMutexW(nullptr, FALSE, L"Global\\AutoX_DesktopInput");
        if (!g_desktopLock) {
            err = "创建桌面执行锁失败";
            return false;
        }
    }
    const DWORD wr = WaitForSingleObject(g_desktopLock, 0);
    if (wr != WAIT_OBJECT_0 && wr != WAIT_ABANDONED) {
        err = "DESKTOP_BUSY: 有另一个 AutoX 任务正在执行桌面操作";
        return false;
    }
    return true;
}
// 运行结束释放（本线程持有；未持有时 ReleaseMutex 返回 FALSE，忽略）
static void releaseDesktopLockForRun() {
    if (g_desktopLock) ReleaseMutex(g_desktopLock);
}
// P0-1：异常安全守卫——获取成功后离开作用域即释放（任意 return / 异常都不漏）
struct DesktopLockGuard {
    ~DesktopLockGuard() { releaseDesktopLockForRun(); }
};

// 审计修复：配置表可覆盖的配置项恢复为 Config.h 的默认值（运行态字段与路径随后由 initSystemInfo 重填）
void resetConfigToDefaults() {
    Config def; // 默认构造 = Config.h 中的成员初始值
    g_cfg.speed_scale              = def.speed_scale;
    g_cfg.clipboard_encoding       = def.clipboard_encoding;
    g_cfg.default_move_duration    = def.default_move_duration;
    g_cfg.default_click_interval   = def.default_click_interval;
    g_cfg.mouse_wheel_delta        = def.mouse_wheel_delta;
    g_cfg.default_key_interval     = def.default_key_interval;
    g_cfg.text_interval_ms         = def.text_interval_ms;
    g_cfg.image_defaultconfidence  = def.image_defaultconfidence;
    g_cfg.image_pollinginterval    = def.image_pollinginterval;
    g_cfg.image_timeout            = def.image_timeout;
    g_cfg.text_defaultconfidence   = def.text_defaultconfidence;
    g_cfg.text_pollinginterval     = def.text_pollinginterval;
    g_cfg.text_timeout             = def.text_timeout;
    g_cfg.log_path                 = def.log_path;
    g_cfg.log_encoding             = def.log_encoding;
    g_cfg.log_level                = def.log_level;
    g_cfg.image_dir                = def.image_dir;
    g_cfg.image_Normalized         = def.image_Normalized;
    g_cfg.image_optimization       = def.image_optimization;
    g_cfg.text_model               = def.text_model;
    g_cfg.text_process_scheme      = def.text_process_scheme;
    g_cfg.text_closeOCR            = def.text_closeOCR;
    g_cfg.Excel_CSVpath            = def.Excel_CSVpath;
    g_cfg.division                 = def.division;
    g_cfg.startup_delay            = def.startup_delay;
    g_cfg.startup_InitialID        = def.startup_InitialID;
    g_cfg.run_rounds               = def.run_rounds;
    g_cfg.clean_csv_after_run      = def.clean_csv_after_run;
    g_cfg.log_auto_open            = def.log_auto_open;
    g_cfg.notify_sound             = def.notify_sound;
    g_cfg.ui_open                  = def.ui_open;
    g_cfg.ui_concealCmd            = def.ui_concealCmd;
    g_cfg.run_save                 = def.run_save;
    g_cfg.stop_hotkey              = def.stop_hotkey;
}

// 审计修复：路径规范化（绝对路径 + 统一小写 + 去尾部分隔符），用于「临时 CSV 是否等于源表」比较
std::wstring canonicalPathLower(const std::wstring& p) {
    std::vector<wchar_t> buf(32768, L'\0');
    DWORD n = GetFullPathNameW(p.c_str(), (DWORD)buf.size(), buf.data(), nullptr);
    std::wstring s = (n > 0 && n < (DWORD)buf.size()) ? std::wstring(buf.data()) : p;
    while (!s.empty() && (s.back() == L'\\' || s.back() == L'/')) s.pop_back();
    std::transform(s.begin(), s.end(), s.begin(),
                   [](wchar_t c) { return (wchar_t)std::towlower(c); });
    return s;
}

bool isExistingDirectory(const std::wstring& p) {
    DWORD attr = GetFileAttributesW(p.c_str());
    return attr != INVALID_FILE_ATTRIBUTES && (attr & FILE_ATTRIBUTE_DIRECTORY) != 0;
}

// 确保文件所在目录存在；成功返回 true
bool ensureParentDirectory(const std::string& fileUtf8) {
    std::string dir = fileUtf8;
    auto pos = dir.find_last_of("\\/");
    if (pos == std::string::npos) return true;            // 无目录部分：当前目录
    dir.resize(pos);
    if (dir.empty()) return true;                         // 根目录（如 "D:\x.csv" 的 "D:"）
    if (dir.size() == 2 && dir[1] == ':') return true;     // 盘符根
    std::wstring wdir = utf8ToWstring(dir);
    if (!CreateDirectoryW(wdir.c_str(), nullptr) && GetLastError() != ERROR_ALREADY_EXISTS)
        return false;
    return isExistingDirectory(wdir);
}

// 审计修复：默认临时 CSV 名带进程 ID——双开时两个实例不再共用同一份 ExcelTemp.CSV
std::string defaultTempCsvPath() {
    return exeDir() + "\\Temp\\ExcelTemp_" + std::to_string(GetCurrentProcessId()) + ".CSV";
}

// 审计修复：校验「临时CSV存放位置」——空/目录/等于源 xlsx/非 .csv/目录不可创建 → 报错并回退默认 Temp；
// 返回空串表示默认路径也不可用（调用方报错退出）。绝不把源 xlsx 当 CSV 覆盖。
std::string resolveTempCsvPath(const std::string& xlsx) {
    auto usable = [&xlsx](const std::string& p, bool report) -> bool {
        if (p.empty()) return false;
        std::wstring wp = utf8ToWstring(p);
        if (isExistingDirectory(wp)) {
            if (report) g_log.error("临时CSV存放位置不能是目录: " + p);
            return false;
        }
        if (!xlsx.empty() && canonicalPathLower(wp) == canonicalPathLower(utf8ToWstring(xlsx))) {
            if (report) g_log.error("临时CSV存放位置与源表格相同（会覆盖用户表），拒绝使用: " + p);
            return false;
        }
        size_t dot = p.find_last_of('.');
        std::string ext = (dot == std::string::npos) ? std::string() : p.substr(dot);
        std::transform(ext.begin(), ext.end(), ext.begin(),
                       [](unsigned char c) { return (char)std::tolower(c); });
        if (ext != ".csv") {
            if (report) g_log.error("临时CSV存放位置必须是 .csv 文件: " + p);
            return false;
        }
        if (!ensureParentDirectory(p)) {
            if (report) g_log.error("临时CSV所在目录不存在且无法创建: " + p);
            return false;
        }
        return true;
    };

    if (usable(g_cfg.Excel_CSVpath, true)) return g_cfg.Excel_CSVpath;

    std::string def = defaultTempCsvPath();
    g_log.error("临时CSV存放位置无效（配置值: \"" + g_cfg.Excel_CSVpath
                + "\"），回退默认路径: " + def);
    if (usable(def, true)) return def;
    return {};
}

// 按全局速度倍率折算秒数
double scaled(double sec) {
    double s = g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0;
    return sec / s;
}

// 配置「自动打开日志」：结束后用默认程序打开本次日志文件
void openLogIfNeeded() {
    if (!g_cfg.log_auto_open) return;
    std::string path = g_log.currentFile();
    if (path.empty()) return;
    g_log.info("已自动打开日志: " + path);
    ShellExecuteW(nullptr, L"open", utf8ToWstring(path).c_str(),
                  nullptr, nullptr, SW_SHOWNORMAL);
}

// 完善：预检日志统一带行号与步骤ID，块内行另加块名前缀
std::string rowLoc(const Row& r) {
    return "第 " + std::to_string(r.excelRow) + " 行（步骤ID "
         + (r.stepID.empty() ? std::string("<空>") : r.stepID) + "）";
}

// 完善：加载期预检——break 必须位于未闭合的 loop 内（loop/loopend 配对栈预扫，与运行期规则一致）
int precheckBreak(const std::vector<Row>& rows, const std::string& tableLabel) {
    int warns = 0;
    std::vector<int> loopStack;
    for (const Row& r : rows) {
        if (r.ctrl == "loop") {
            loopStack.push_back(r.excelRow);
        } else if (r.ctrl == "loopend") {
            if (!loopStack.empty()) loopStack.pop_back();
        } else if (r.ctrl.empty() && r.action == "break" && loopStack.empty()) {
            g_log.warn(tableLabel + rowLoc(r)
                       + "：break 不在任何 loop 循环内，运行期会报错并跳过该行");
            ++warns;
        }
    }
    return warns;
}

// 完善：加载期预检——主表/块内「调用宏块/调用块」的块名必须存在；块内调用属于不允许的嵌套
int precheckCallBlocks(const std::vector<Row>& rows,
                       const std::map<std::string, std::vector<Row>>& blocks,
                       const std::string& tableLabel, bool insideBlock) {
    int warns = 0;
    for (const Row& r : rows) {
        if (!r.ctrl.empty()) continue; // 流程控制行不执行动作列，运行期不会进入调用分支
        if (r.action != "调用宏块" && r.action != "调用块") continue;
        std::string name = ParamParser::seg(ParamParser::split(r.param), 0);
        if (insideBlock) {
            g_log.warn(tableLabel + rowLoc(r)
                       + "：块内调用宏块 \"" + (name.empty() ? std::string("<空>") : name)
                       + "\" 不允许块嵌套，运行期会报错并跳过该行");
            ++warns;
            continue;
        }
        if (name.empty()) {
            g_log.warn(tableLabel + rowLoc(r)
                       + "：调用宏块缺少必填参数 块名，运行期会报错并跳过该行");
            ++warns;
            continue;
        }
        if (name.find('{') != std::string::npos) continue; // 内联表达式运行期才求值，静态预检无法判断
        if (blocks.find(name) == blocks.end()) {
            g_log.warn(tableLabel + rowLoc(r)
                       + "：调用的宏块 \"" + name + "\" 不存在（已加载 "
                       + std::to_string(blocks.size()) + " 个块），运行期会报错并跳过该行");
            ++warns;
        }
    }
    return warns;
}

// 完善：加载期预检——运行起始ID 非空但不在主表任何步骤ID中（运行期会回退 S001 从头执行）
int precheckStartId(const std::vector<Row>& rows) {
    const std::string id = g_cfg.startup_InitialID;
    if (id.empty()) return 0;
    for (const Row& r : rows)
        if (r.stepID == id) return 0;
    g_log.warn("运行起始ID \"" + id + "\" 不在主表任何步骤ID中，运行期将回退 S001 从头执行");
    return 1;
}

// P2-3/P0-2 衔接：运行起始ID 硬校验（与 Executor::run 同规则）——块内/控制行拒绝，找不到仅警告。
// 返回 true = 不可运行；err 写原因。让 -check 与正式运行共用同一判定。
bool checkStartIdHard(const std::vector<Row>& rows, std::string& err) {
    const std::string id = g_cfg.startup_InitialID.empty() ? "S001" : g_cfg.startup_InitialID;
    int found = -1;
    for (int i = 0; i < (int)rows.size(); ++i)
        if (rows[i].stepID == id) { found = i; break; }
    if (found < 0) return false; // 找不到：运行期回退 S001（仅警告）
    const std::string& c = rows[found].ctrl;
    if (c == "else" || c == "end" || c == "loopend") {
        err = "运行起始ID " + id + " 是流程控制行（" + c + "），会绕过控制结构，拒绝运行";
        return true;
    }
    int depth = 0;
    for (int i = 0; i < found; ++i) {
        const std::string& ci = rows[i].ctrl;
        if (ci == "if" || ci == "loop") ++depth;
        else if ((ci == "end" || ci == "loopend") && depth > 0) --depth;
    }
    if (depth > 0) {
        err = "运行起始ID " + id + " 位于 if/loop 块内，会绕过条件保护，拒绝运行";
        return true;
    }
    return false;
}

// 完善：加载期全量预检（主表 + 每个块），只告警不改变容错语义；返回警告数
int precheckLoadedTable(const std::vector<Row>& rows,
                        const std::map<std::string, std::vector<Row>>& blocks) {
    int warns = 0;
    warns += precheckBreak(rows, "主表 ");
    warns += precheckCallBlocks(rows, blocks, "主表 ", false);
    for (const auto& b : blocks) {
        const std::string label = "块 \"" + b.first + "\" ";
        warns += precheckBreak(b.second, label);
        warns += precheckCallBlocks(b.second, blocks, label, true);
    }
    warns += precheckStartId(rows);
    if (warns > 0)
        g_log.warn("加载期预检: 共发现 " + std::to_string(warns)
                   + " 项问题（警告项不阻止运行，运行期会按日志提示跳过/回退）");
    return warns;
}

// 命令行用法：参数错误时打印（与 main.cpp 头注释保持一致）
void printUsage(std::FILE* out) {
    std::fputs(
        "用法: AutoX.exe [--sheet <工作表名>] [表格.xlsx]\n"
        "      AutoX.exe -check [--sheet <工作表名>] [表格.xlsx]\n"
        "      AutoX.exe --exec-action <动作名> [--param <参数串>] [--result-file <json>]\n"
        "  --sheet <工作表名>  指定任务表所在工作表（未指定 = 第一张；UI 默认方案在 AutoX 设置里配置）\n"
        "  -check / /check     只检查不执行（转换+载入+配平+打印配置），位置任意\n"
        "  --exec-action       只执行一个动作一次（MCP 桥接用；不读工作簿、不读 stdin、不弹日志窗口）\n"
        "  --param             配合 --exec-action 的动作参数串\n"
        "  --result-file       把运行/动作结果写成 JSON（临时文件 + 原子替换）\n"
        "  表格.xlsx           省略时读取 exe 目录\\script.xlsx；.csv 后缀 = CSV 直接运行模式\n",
        out);
}

} // namespace

int runApp(int argc, wchar_t** argv) {
    // 1) 初始化系统信息（同时填充默认配置：日志目录 exe目录\Log、临时 CSV exe目录\Temp）
    g_cfg.initSystemInfo();
    // 停止标志复位：同进程多次运行（UI 复用进程）时防止上一轮 stop 残留导致空跑
    g_cfg.stop = false;

    // ---- 参数解析：-check / /check 与 --sheet 可出现在任意位置（简单的顺序遍历），
    //      第一个非选项参数 = 表格路径；未知选项（-xxx/--xxx）不再静默忽略 ----
    bool checkMode = false;   // -check 只检查不执行
    std::string sheetArg;     // --sheet 指定的工作表原名（UTF-8；空 = 未指定，按默认规则）
    std::string sheetLabel;   // 本次实际读取的工作表名（读表成功后确定，用于日志/-check 输出）
    std::string execAction;   // --exec-action 单动作执行（MCP 桥接用；不需要工作簿）
    std::string execParam;    // --param 单动作参数串
    std::string resultPath;   // --result-file 结果 JSON 路径（单动作或整表）
    std::wstring tableW;      // 命令行给出的表格路径（空 = exe目录\script.xlsx）
    std::string argErr;       // 参数错误（非空 = 打印用法并返回非 0）
    int positional = 0;       // 已出现的非选项参数个数（第二个起报错，不再静默忽略）
    for (int i = 1; i < argc; ++i) {
        const std::wstring a = (argv && argv[i]) ? std::wstring(argv[i]) : std::wstring();
        if (a == L"-check" || a == L"/check") { checkMode = true; continue; }
        if (a == L"--sheet") {
            if (i + 1 >= argc || !argv[i + 1] || !argv[i + 1][0]) {
                argErr = "--sheet 后缺少工作表名";
                break;
            }
            sheetArg = wstringToUtf8(argv[++i]);
            continue;
        }
        if (a == L"--exec-action") {
            if (i + 1 >= argc || !argv[i + 1] || !argv[i + 1][0]) {
                argErr = "--exec-action 后缺少动作名";
                break;
            }
            execAction = wstringToUtf8(argv[++i]);
            continue;
        }
        if (a == L"--param") {
            if (i + 1 >= argc || !argv[i + 1]) {
                argErr = "--param 后缺少参数串";
                break;
            }
            execParam = wstringToUtf8(argv[++i]);
            continue;
        }
        if (a == L"--result-file") {
            if (i + 1 >= argc || !argv[i + 1] || !argv[i + 1][0]) {
                argErr = "--result-file 后缺少路径";
                break;
            }
            resultPath = wstringToUtf8(argv[++i]);
            continue;
        }
        // 未知选项：拼错后不能被静默忽略（否则会按默认表/默认路径误跑）
        if (a.size() >= 2 && a[0] == L'-') {
            argErr = "未知参数: " + wstringToUtf8(a);
            break;
        }
        if (positional == 0) {
            tableW = a;
        } else {
            argErr = "多余的参数: " + wstringToUtf8(a);
            break;
        }
        ++positional;
    }
    if (!execAction.empty() && !sheetArg.empty())
        argErr = "--exec-action 与 --sheet 不能同时使用";
    if (!execParam.empty() && execAction.empty())
        argErr = "--param 只能与 --exec-action 一起使用";
    if (checkMode && !execAction.empty())
        argErr = "--exec-action 不能与 -check 同时使用";
    if (!argErr.empty()) {
        std::fprintf(stderr, "参数错误: %s\n", argErr.c_str());
        printUsage(stderr);
        g_log.open(g_cfg.log_path); // 参数阶段的退出也留日志（日志打不开不阻断用法提示）
        g_log.error("参数错误: " + argErr + "（已打印用法，程序退出）");
        g_log.info("用法: AutoX.exe [--sheet <工作表名>] [表格.xlsx]"
                   "（-check 可放任意位置；不带表格参数时读取 exe目录\\script.xlsx）");
        return 2;
    }

    // ---- 单动作执行（MCP 桥接用）：--exec-action <动作名> --param <参数串> [--result-file <json>] ----
    // 不读工作簿/配置表（g_cfg 已由 initSystemInfo 初始化），不等待启动延迟，不弹日志窗口。
    if (!execAction.empty()) {
        // --exec-action 的允许动作（与 AutoXBridge 首版工具映射保持一致；新增动作时两侧同步扩充）。
        // dispatch 对未知动作只记日志、不报错，直接放行会让 MCP 误判成功，所以这里先拦截。
        static const char* kExecAllowed[] = {
            "鼠标移动", "鼠标点击", "鼠标双击", "鼠标按下", "鼠标松开", "鼠标拖拽",
            "滚轮滑动", "滚轮点击", "滚轮按下", "滚轮松开",
            "文本输入", "按键组合", "快捷键", "复制", "粘贴", "写入粘贴板",
            "等待", "等待毫秒", "添加日志"
        };
        bool execAllowed = false;
        for (const char* n : kExecAllowed) {
            if (execAction == n) { execAllowed = true; break; }
        }
        if (!execAllowed) {
            const std::string msg = "动作不在 --exec-action 允许列表: " + execAction;
            if (!resultPath.empty()) writeExecResult(resultPath, false, execAction, execParam, 0, msg);
            std::fprintf(stderr, "EXEC_ACTION_ERROR: %s\n", msg.c_str());
            g_log.open(g_cfg.log_path);
            g_log.error(msg);
            return 1;
        }
        // 引擎自己持有桌面执行锁：Bridge 退出后锁仍覆盖本进程生命周期（防新旧引擎重叠）
        {
            std::string lockErr;
            if (!acquireDesktopLockForRun(lockErr)) {
                if (!resultPath.empty()) writeExecResult(resultPath, false, execAction, execParam, 0, lockErr);
                std::fprintf(stderr, "EXEC_ACTION_ERROR: %s\n", lockErr.c_str());
                g_log.open(g_cfg.log_path);
                g_log.error(lockErr);
                return 3;
            }
        }
        DesktopLockGuard deskLockGuard; // P0-1：任意 return/异常路径自动释放
        g_log.open(g_cfg.log_path);
        Row r;
        r.stepID = "MCP";
        r.action = execAction;
        r.param = execParam;
        const auto t0 = std::chrono::steady_clock::now();
        std::string msg;
        bool ok = false;
        bool releaseOk = true; // P0-3：收尾释放输入是否全部成功（写入 released_input）
        try {
            Executor ex;
            msg = ex.runSingle(r);
            ok = (msg.rfind("已执行", 0) == 0); // runSingle 成功时以「已执行…」开头
            releaseOk = ex.releaseOk();
        } catch (const std::exception& e) {
            msg = std::string("执行异常: ") + e.what();
            releaseOk = false; // 异常时未确认收尾释放，不能声称 released_input=true
        } catch (...) {
            msg = "执行异常（未知）";
            releaseOk = false;
        }
        const long long ms = (long long)std::chrono::duration_cast<std::chrono::milliseconds>(
                                 std::chrono::steady_clock::now() - t0).count();
        if (!resultPath.empty()) writeExecResult(resultPath, ok, execAction, execParam, ms, msg, releaseOk);
        if (!ok) {
            std::fprintf(stderr, "EXEC_ACTION_ERROR: %s\n", msg.c_str());
            g_log.error("单动作执行失败: " + msg);
            return 1;
        }
        g_log.info("单动作执行完成: " + execAction + "（" + std::to_string(ms) + "ms）");
        return 0;
    }

    // 2) 解析表格路径（不带参数 = exe目录\script.xlsx）
    std::string xlsx = tableW.empty() ? (exeDir() + "\\script.xlsx") : wstringToUtf8(tableW);
    // CSV 直接运行模式（UI「运行前保存文件」=False 时）：编辑器内容生成 CSV 传入，
    // 跳过 xlsx 转换与配置表读取（g_cfg 已由 UI 入口加载）
    bool csvMode = xlsx.size() >= 4
        && (xlsx.compare(xlsx.size() - 4, 4, ".csv") == 0
            || xlsx.compare(xlsx.size() - 4, 4, ".CSV") == 0);
    g_cfg.Excel_Path = xlsx;
    {
        auto pos = xlsx.find_last_of("\\/");
        g_cfg.Excel_Name = (pos == std::string::npos) ? xlsx : xlsx.substr(pos + 1);
    }

    // 审计修复：非 CSV 模式先把 g_cfg 恢复为 Config.h 默认值，再读取本表「配置表」，
    //          避免同一进程里上一张表的配置残留到本次运行（CSV 模式配置由 UI 入口加载，不重置）
    if (!csvMode) {
        resetConfigToDefaults();
        g_cfg.initSystemInfo(); // 重新填充日志目录/临时 CSV 默认路径与分辨率
    }

    // 3) 先按默认位置打开日志——保证后面任何一步失败都有日志可查；
    //    读配置表后若「日志存放目录」被覆盖，再重开到新目录
    if (!g_log.open(g_cfg.log_path)) {
        // 日志打不开也继续跑，只少了文件记录
    }
    std::string defaultLogPath = g_cfg.log_path;

    // 4) 读取表格内「配置表」工作表，覆盖默认配置
    //    （找不到表格或配置表都继续跑，配置覆盖失败只记提示；CSV 模式跳过——配置已在 UI 入口加载）
    std::vector<std::string> cfgNotes, cfgWarns;
    if (!csvMode && GetFileAttributesW(utf8ToWstring(xlsx).c_str()) != INVALID_FILE_ATTRIBUTES)
        cfgNotes = ConfigLoader::load(xlsx, cfgWarns);
    if (!csvMode)
        g_log.debug("配置已重置为 Config.h 默认值，并按本表「配置表」重新应用"); // 审计修复：留痕

    // 配置覆盖了日志目录？重开日志到新位置（旧文件保留启动阶段的记录）
    if (g_cfg.log_path != defaultLogPath && !g_cfg.log_path.empty()) {
        g_log.open(g_cfg.log_path);
        g_log.info("日志目录已按配置切换到: " + g_cfg.log_path);
    }
    // --sheet 在参数解析阶段已知：先按参数记录表名；未指定时读表成功后再补「实际表名」
    sheetLabel = sheetArg;
    g_log.setTableName(g_cfg.Excel_Name
                       + (sheetArg.empty() ? std::string() : " / " + sheetArg));
    // 配置读取明细为 DEBUG 级，警告（未知项/值无效）为 WARN 级
    for (const auto& n : cfgNotes) g_log.debug(n);
    for (const auto& w : cfgWarns) g_log.warn(w);
    g_log.info("AutoX 启动，分辨率 "
        + std::to_string(g_cfg.base_resolution.w) + "x"
        + std::to_string(g_cfg.base_resolution.h));

    // 5) 表格必须存在
    if (GetFileAttributesW(utf8ToWstring(xlsx).c_str()) == INVALID_FILE_ATTRIBUTES) {
        g_log.error(std::string("找不到目标") + (csvMode ? " CSV" : " Excel 表格") + ": " + xlsx);
        g_log.info("用法: AutoX.exe [--sheet <工作表名>] [表格.xlsx]"
                   "（不带表格参数时读取 exe目录\\script.xlsx）");
        return 1;
    }

    // 6) 任务列表 -> CSV（输出位置可被配置表覆盖；默认 exe目录\Temp\ExcelTemp_<PID>.CSV）
    //    CSV 直接运行模式跳过转换
    std::string csvPath = xlsx;
    if (!csvMode) {
        // 审计修复：校验临时 CSV 路径（目录/与源表同路径/无法创建 → 报错并回退默认 Temp），
        //          绝不把源 xlsx 当 CSV 覆盖；同时确保所在目录存在
        std::string chosen = resolveTempCsvPath(xlsx);
        if (chosen.empty()) {
            g_log.error("临时 CSV 路径不可用（配置与默认目录均无法创建），程序退出");
            return 1;
        }
        g_cfg.Excel_CSVpath = chosen;
        // 记录转换前是否已存在：只有本轮新创建的文件才在结束时清理
        bool csvExisted = GetFileAttributesW(utf8ToWstring(chosen).c_str()) != INVALID_FILE_ATTRIBUTES;
        if (!sheetArg.empty()) {
            // --sheet 显式表名：按名精确读取，失败直接退出，绝不回退第一张（避免读错表跑错脚本）
            std::string convErr;
            if (!XlsxToCsv::convert(xlsx, g_cfg.Excel_CSVpath, sheetArg, false, &convErr)) {
                g_log.error("找不到工作表「" + sheetArg + "」"
                            + (convErr.empty() ? std::string() : "：" + convErr)
                            + "，不回退第一张，程序退出");
                return 1;
            }
            sheetLabel = sheetArg;
        } else {
            // 未指定表名：默认取第一张工作表（与 UI 默认规则一致：未配置默认方案 = 第一张）。
            // 默认方案可在 AutoX 设置里配置（启动时 UI 会用它显式传 --sheet）；命令行建议显式 --sheet。
            std::string firstErr;
            bool convOk = XlsxToCsv::convert(xlsx, g_cfg.Excel_CSVpath, "", false, &firstErr);
            if (!convOk) {
                g_log.error("Excel 转换 CSV 失败"
                            + (firstErr.empty() ? std::string() : "：" + firstErr) + "，程序退出");
                return 1;
            }
            sheetLabel = "第一张";
        }
        g_csvOwnedByRun = !csvExisted;
        csvPath = g_cfg.Excel_CSVpath;
        // 日志/-check 输出统一带上「本次实际读取的表名」（显式表名在上面已写过一次，避免重复）
        if (sheetArg.empty()) g_log.setTableName(g_cfg.Excel_Name + " / " + sheetLabel);
        g_log.info("任务表: " + sheetLabel
                   + (sheetArg.empty() ? "（未指定表名，按默认规则读表）" : "（--sheet 指定）"));
    } else if (!sheetArg.empty()) {
        // CSV 直接运行模式没有工作表概念：--sheet 只记录，便于与表格模式日志对照
        sheetLabel = sheetArg;
        g_log.info("CSV 模式：表名 " + sheetArg + "（仅记录，不读取工作表）");
    }

    // 7) 初始化记录列位置 + 载入数据行
    CsvLoader loader;
    if (!loader.load(csvPath)) {
        g_log.error("CSV 载入失败，程序退出");
        return 1;
    }

    // 7.5) 块：优先「块列表」sheet（夹层格式：块名_Start … 块名_End，块内 ID 保留原值）；
    //     CSV 模式（运行前保存文件=False）块以夹层形式追加在主表末尾，extractBlocks 直接得到；
    //     主表夹层兜底（旧数据遗留）
    std::map<std::string, std::vector<Row>> blocks;
    bool structureError = false;
    {
        // 05：主表夹层块缺结束标记 = 结构错误。继续执行会把块体行当主流程直接跑，
        // 这里直接中止并提示；-check 模式继续走完检查（便于一次看完所有问题），最后返回 1
        if (!loader.extractBlocks()) {
            g_log.error("任务表宏块标记不完整（未配对的 _Start/_End），结构错误；"
                        "请修复「块列表」/主表后再运行");
            structureError = true;
            if (!checkMode) { cleanupCsvIfNeeded(); return 1; }
        }
        blocks = loader.blocks();
        if (!csvMode) {
            std::string blockCsv = g_cfg.Excel_CSVpath;
            auto pos = blockCsv.find_last_of("\\/");
            const std::string pid = "_" + std::to_string(GetCurrentProcessId());
            blockCsv = (pos == std::string::npos ? std::string("Blocks" + pid + ".CSV")
                                                 : blockCsv.substr(0, pos + 1) + "Blocks" + pid + ".CSV");
            g_blockCsvThisRun = blockCsv; // 清理时连同 .meta 一起删
            CsvLoader bl;
            // 审计修复：转换/载入失败不再被 quiet 静默吞掉——必须留日志，运行期「找不到块」才能追溯
            // （「块列表」是可选工作表，缺失属正常情况，故用 WARN 而非 ERROR，避免每张普通表刷错误日志）
            if (!XlsxToCsv::convert(xlsx, blockCsv, "块列表", true)) {
                // 块表是可选工作表：缺失不中止（无块表的旧表仍要能跑），只提示运行期后果
                g_log.warn("块表缺失/无法解析，调用宏块的行会在运行期报错；"
                           "已无块表继续运行（若有宏块请确认「块列表」工作表存在且可读）: " + blockCsv);
            } else if (!bl.load(blockCsv)) {
                g_log.error("块列表 CSV 载入失败，本次不使用块列表: " + blockCsv);
            } else {
                // 块表结构残缺：不使用块表（避免把不可见/残缺的块当可用），主表已单独校验
                if (!bl.extractBlocks()) {
                    g_log.warn("块列表结构不完整（存在未配对标记），本次不使用块列表: " + blockCsv);
                } else if (!bl.blocks().empty()) {
                    blocks = bl.blocks(); // 块列表表优先
                    g_log.info("块列表载入: " + std::to_string(blocks.size()) + " 个块（块列表表，夹层格式）");
                }
            }
        } else if (!blocks.empty()) {
            g_log.info("块列表载入: " + std::to_string(blocks.size()) + " 个块（CSV 夹层格式）");
        }
    }

    // 8) -check：只做配平检查 + 加载期全量预检 + 打印配置，不执行任何动作
    // 完善：-check 也逐块报告配平错误并执行全量预检，便于一次看完所有问题（容错语义不变）
    if (checkMode) {
        Executor exec;
        std::string err;
        bool bal = !structureError; // 结构错误也计入失败，但仍继续检查便于一次看完所有问题
        if (!exec.checkBalance(loader.rows(), err)) {
            g_log.error("主表配平检查失败: " + err);
            bal = false;
        }
        // 完善：每块独立配平并逐个报告（不再首块失败就停止，便于一次性看完所有块的问题）
        for (auto& b : blocks) {
            std::string blockErr;
            if (!exec.checkBalance(b.second, blockErr)) {
                g_log.error("块 \"" + b.first + "\" 配平检查失败: " + blockErr);
                bal = false;
            }
        }
        // 完善：加载期全量预检（break 位置/调用宏块块名/运行起始ID），警告项不阻止检查
        int preWarn = precheckLoadedTable(loader.rows(), blocks);
        if (preWarn == 0)
            g_log.info("加载期预检通过：break 位置/调用宏块块名/运行起始ID 未发现问题");
        // P2-3/P0-2：起始ID/整体循环与正式运行同规则（-check 不再放过会被运行拒绝的配置）
        std::string startErr;
        if (checkStartIdHard(loader.rows(), startErr)) {
            g_log.error(startErr);
            bal = false;
        }
        if (g_cfg.run_rounds == 0) {
            g_log.error("配置「整体循环次数」= 0 无效（-1 = 无限循环，1 以上 = 正常循环 N 次），拒绝运行");
            bal = false;
        }
        if (bal) {
            g_log.info("配平检查通过: 共 " + std::to_string(loader.rows().size())
                       + " 个数据行，配平正常（未执行任何动作）");
        } else {
            g_log.error("配平检查失败（详见上方错误），拒绝运行");
        }
        g_log.info("当前配置: 速度倍率=" + std::to_string(g_cfg.speed_scale)
            + " 图片超时秒=" + std::to_string(g_cfg.image_timeout)
            + " 文本超时秒=" + std::to_string(g_cfg.text_timeout)
            + " 匹配阈值=" + std::to_string(g_cfg.image_defaultconfidence)
            + " 文本间隔毫秒=" + std::to_string(g_cfg.text_interval_ms)
            + " 图片轮询间隔=" + std::to_string(g_cfg.image_pollinginterval)
            + " 文本轮询间隔=" + std::to_string(g_cfg.text_pollinginterval)
            + " 图像模型=" + g_cfg.text_model
            + " 启动延迟秒=" + std::to_string(g_cfg.startup_delay)
            + " 运行起始ID=" + g_cfg.startup_InitialID
            + " 整体循环次数=" + std::to_string(g_cfg.run_rounds)
            + " 停止热键VK=" + std::to_string(g_cfg.stop_hotkey)
            + " 清理临时CSV=" + (g_cfg.clean_csv_after_run ? "是" : "否")
            + " 日志目录=" + g_cfg.log_path
            + " 任务表=" + (sheetLabel.empty() ? std::string("-") : sheetLabel)
            + " 临时CSV=" + g_cfg.Excel_CSVpath);
        cleanupCsvIfNeeded();
        openLogIfNeeded();
        g_log.info("===== AutoX 结束 =====");
        return bal ? 0 : 1;
    }

    // 9) 配平检查 + 按思维导图流程：若配置为 Umi-OCR 引擎，先启动引擎（失败自动回退 Win-OCR 逻辑在引擎内）
    {
        Executor exec;
        std::string err;
        if (!exec.checkBalance(loader.rows(), err)) {
            g_log.error("配平检查失败: " + err + "，拒绝运行");
            return 1;
        }
        for (auto& b : blocks) {
            if (!exec.checkBalance(b.second, err)) {
                g_log.error("块 \"" + b.first + "\" 配平检查失败: " + err + "，拒绝运行");
                return 1;
            }
        }
        // 完善：加载期全量预检（主表 + 每个块；警告项照常运行，配平错误已在上方拒绝）
        precheckLoadedTable(loader.rows(), blocks);
        // P2-3/P0-2：起始ID/整体循环硬校验（与 -check、Executor::run 同规则），在启动 OCR/取锁之前拒绝
        {
            std::string startErr;
            if (checkStartIdHard(loader.rows(), startErr)) {
                g_log.error(startErr);
                return 1;
            }
            if (g_cfg.run_rounds == 0) {
                g_log.error("配置「整体循环次数」= 0 无效（-1 = 无限循环，1 以上 = 正常循环 N 次），拒绝运行");
                return 1;
            }
        }
        // 按需启动：任务列表与块列表里没有任何"文本识别"动作时，不启动 Umi-OCR 引擎
        bool needText = false;
        for (auto& r : loader.rows())
            if (r.action == "文本识别") { needText = true; break; }
        if (!needText) {
            for (auto& b : blocks) {
                for (auto& r : b.second)
                    if (r.action == "文本识别") { needText = true; break; }
                if (needText) break;
            }
        }
        if (needText)
            TextFinder::ensureUmiEngine(); // 配置是 Umi-OCR 时先运行引擎（静默后台）
        else
            g_log.info("本表（任务列表/块列表）无文本识别动作，跳过 Umi-OCR 引擎启动");
    }

    // 10) 启动延迟（留时间切到目标窗口；受速度倍率影响；完善：延迟期间响应停止热键，可立即中断）
    if (g_cfg.startup_delay > 0.0) {
        double sec = scaled(g_cfg.startup_delay);
        g_log.info("启动延迟 " + std::to_string(sec) + " 秒后开始执行");
        // 完善：整段 sleep 改为 ≤50ms 分片，每片检查停止热键/停止标志，按 ESC/■停止可立即结束延迟
        auto deadline = std::chrono::steady_clock::now() + std::chrono::duration<double>(sec);
        while (!g_cfg.stop) {
            if (GetAsyncKeyState(g_cfg.stop_hotkey) & 1) {
                g_cfg.stop = true;
                g_log.warn("启动延迟: 检测到停止热键(VK " + std::to_string(g_cfg.stop_hotkey)
                           + ")，中断启动延迟");
                break;
            }
            auto remain = deadline - std::chrono::steady_clock::now();
            if (remain <= std::chrono::duration<double>::zero()) break;
            std::this_thread::sleep_for(remain > std::chrono::duration<double>(0.05)
                                            ? std::chrono::duration<double>(0.05) : remain);
        }
        if (g_cfg.stop)
            g_log.info("启动延迟: 检测到停止，已提前结束（不再等待）");
    }

    // 11) 执行：整体循环次数 run_rounds（-1 = 无限循环；0 = 无效报错；>0 = 循环 N 次）
    // 桌面执行锁：实际执行前获取，由本引擎进程持有到退出；Bridge 退出/崩溃不会提前释放，
    // 避免旧引擎未结束时新 Bridge 又启动第二个任务、两个任务同时向前台输入。
    {
        std::string lockErr;
        if (!acquireDesktopLockForRun(lockErr)) {
            g_log.error(lockErr);
            return 3;
        }
    }
    // 注意：守卫必须紧跟 acquire 之后构造（后续日志/分配可能抛异常，不能绕过释放）
    DesktopLockGuard deskLockGuard;
    g_log.info("已获取桌面执行锁（Global\\AutoX_DesktopInput）");
    bool allOk = true;
    bool inputFailed = false; // P0-3：任一轮出现输入注入失败 → 整表结果按失败处理
    if (g_cfg.run_rounds == 0) {
        g_log.error("配置「整体循环次数」= 0 无效（-1 = 无限循环，1 以上 = 正常循环 N 次），取消运行");
        allOk = false;
    } else {
        bool infinite = (g_cfg.run_rounds == -1);
        for (int round = 1; infinite || round <= g_cfg.run_rounds; ++round) {
            g_log.info("===== 第 " + std::to_string(round) + " 轮开始 =====");
            Executor exec;
            // 审计修复：Executor::run 没有失败返回路径……现 run() 在「起始ID非法」时返回 false
            if (!exec.run(loader.rows(), blocks)) { allOk = false; break; }
            if (exec.hadInputFailure()) inputFailed = true;
            if (g_cfg.stop) {
                g_log.info("检测到停止，不再继续下一轮");
                break;
            }
            if (!infinite && round >= g_cfg.run_rounds)
                break;
        }
    }

    // 执行结束：桌面锁由 DesktopLockGuard 在离开作用域时释放（任意返回/异常路径都不漏）

    // 12) 结束流程（思维导图）：先退出 Umi 引擎 -> 清理 CSV -> 打开日志 -> 提示音
    TextFinder::shutdownUmiIfNeeded(); // 按配置「运行结束自动关闭Umi」退出引擎
    cleanupCsvIfNeeded();
    openLogIfNeeded();
    if (g_cfg.notify_sound) {
        MessageBeep(MB_ICONASTERISK); // 电脑默认提示音：运行结束提醒
        g_log.info("运行结束（已播放提示音）");
    }
    // MCP 桥接用：整表运行结果文件（运行结束原因 + 退出码 + 实际工作表）
    if (inputFailed)
        g_log.warn("本次运行存在输入注入失败（SendInput 失败），结果按失败处理");
    if (!resultPath.empty()) {
        const bool ok = allOk && !inputFailed && !g_cfg.stop;
        writeRunResult(resultPath, ok, (allOk && !inputFailed) ? 0 : 2, sheetLabel, g_cfg.stop.load());
    }
    g_log.info("===== AutoX 结束 =====");
    return (allOk && !inputFailed) ? 0 : 2;
}

} // namespace ax
