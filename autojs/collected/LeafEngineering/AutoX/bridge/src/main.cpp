// ============================================================
// AutoXBridge.exe - MCP server（stdio JSON-RPC 2.0）
//   AI（大脑）通过本程序驱动 AutoX（双手）：
//   - 整表：autox_run_workflow / autox_run_sheet（AutoX.exe --sheet ... --result-file ...）
//   - 原子动作：autox_click / autox_type_text / autox_press_key / autox_wait（--exec-action ...）
//   - 原始感知：autox_screenshot / autox_windows / autox_active_window（Bridge 自己截图）
//   - 管理：autox_get_status / autox_stop / autox_cancel / autox_list_workflows / autox_get_version
//
// 关键约束（验收报告修复）：
//   * 整表任务走单一 dispatcher 队列串行执行，整表与原子动作共用桌面锁；
//   * request_id 去重键 = 工具 + 方案 + 规范化工作簿 + 页签，内容不同返回 REQUEST_CONFLICT；
//   * autox_cancel 只取消排队任务；运行中请用 autox_stop（终止并确认退出后记 cancelled）；
//   * 运行记录/去重索引持久化到 runs/<run_id>/run.json，启动时恢复，running/queued 标 unknown；
//   * 必填参数缺失/类型错一律 INVALID_INPUT（启动引擎前拒绝）；
//   * 超时/结果未知的任务返回 unknown 且不可自动重试。
// stdout 只写协议消息；诊断写 stderr；审计落盘 audit/，运行记录落盘 runs/。
// ============================================================
#include <Windows.h>

#include <algorithm>
#include <set>
#include <cmath>
#include <atomic>
#include <cctype>
#include <chrono>
#include <condition_variable>
#include <cstdio>
#include <cstdlib>
#include <deque>
#include <fstream>
#include <iostream>
#include <map>
#include <memory>
#include <mutex>
#include <string>
#include <thread>
#include <vector>

#include "exec.h"
#include "json.h"
#include "screen.h"
#include "util.h"

using jx::Json;

namespace {

// ================= 配置 =================
struct Workflow {
    std::string id, name, description, workbook, sheet;
    bool enabled = true;
};

struct Config {
    std::string baseDir, configPath, enginePath, stateDir, runsDir, auditDir;
    std::vector<std::string> allowedDirs;
    std::vector<Workflow> workflows;
    int actionTimeoutMs = 30000;
    int runTimeoutMs = 30 * 60 * 1000;
    int shotMaxSide = 1280;
    int shotQuality = 75;
};

// ================= 运行状态 =================
struct RunState {
    std::string runId;
    std::string tool;        // autox_run_workflow / autox_run_sheet
    std::string workflowId;
    std::string workbook;
    std::string workbookKey; // 规范化路径（小写绝对路径，去重/授权比较用）
    std::string sheet;
    std::string requestId;
    std::string caller = "local";
    std::string status = "queued"; // queued/running/succeeded/failed/cancelled/unknown
    std::string errorCode, errorMessage;
    unsigned long exitCode = (unsigned long)-1;
    std::string submittedAt, startedAt, finishedAt;
    Json result = Json::null();
    std::string logRef;
    std::string outputTail;
    std::atomic<unsigned long> pid{0};
    std::atomic<bool> stopRequested{false};
    std::atomic<bool> stopTerminated{false}; // P0-5：已确认由本桥接终止（区别于自然退出）
};

Config g_cfg;
// 非空 = bridge.json 读取/解析失败：登记/运行类工具会返回 CONFIG_INVALID（不再静默回退 0 方案）
std::string g_configError;
std::mutex g_mu;
std::map<std::string, std::shared_ptr<RunState>> g_runs;
std::map<std::string, std::string> g_reqIndex; // local|request_id -> runId
std::deque<std::shared_ptr<RunState>> g_queue;
std::condition_variable g_qcv;
std::thread g_dispatcher;
bool g_dispatcherStop = false;
bool g_dispatcherDone = false; // P1-7：调度线程已退出（受 g_mu 保护，用于有界等待关闭）
const char* kBridgeVersion = "0.2.2";

// ================= 工具返回 =================
struct ToolResult {
    bool isError = false;
    Json structured = Json::object();
    std::vector<Json> content;
};

Json textContent(const std::string& text) {
    Json c = Json::object();
    c.set("type", Json::string("text"));
    c.set("text", Json::string(text));
    return c;
}
Json imageContent(const std::string& base64Jpg) {
    Json c = Json::object();
    c.set("type", Json::string("image"));
    c.set("data", Json::string(base64Jpg));
    c.set("mimeType", Json::string("image/jpeg"));
    return c;
}
ToolResult okResult(const Json& structured, const std::string& text) {
    ToolResult r;
    r.structured = structured;
    r.content.push_back(textContent(text));
    return r;
}
ToolResult failResult(const std::string& code, const std::string& message) {
    ToolResult r;
    r.isError = true;
    r.structured = Json::object();
    r.structured.set("code", Json::string(code));
    r.structured.set("message", Json::string(message));
    r.structured.set("retryable", Json::boolean(false));
    r.content.push_back(textContent(code + ": " + message));
    return r;
}

// ================= 小工具 =================
std::string trim(const std::string& s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    if (a == std::string::npos) return {};
    size_t b = s.find_last_not_of(" \t\r\n");
    return s.substr(a, b - a + 1);
}

bool underDirs(const std::string& path, const std::vector<std::string>& dirs) {
    if (path.empty()) return false;
    const std::string low = ab::normalizePath(path);
    for (const auto& d : dirs) {
        if (d.empty()) continue;
        std::string dl = ab::normalizePath(d);
        if (!dl.empty() && dl.back() != '\\') dl += '\\';
        if (!dl.empty() && ab::startsWith(low, dl)) return true;
    }
    return false;
}

void logLine(const std::string& s) {
    std::fprintf(stderr, "%s\n", s.c_str());
}

void auditEvent(const std::string& event, const Json& data) {
    SYSTEMTIME st{};
    GetLocalTime(&st);
    char day[16];
    std::snprintf(day, sizeof(day), "%04d%02d%02d", st.wYear, st.wMonth, st.wDay);
    const std::string path = g_cfg.auditDir + "\\audit-" + day + ".jsonl";
    std::ofstream f(std::wstring(ab::widen(path)), std::ios::app | std::ios::binary);
    if (f) {
        Json rec = Json::object();
        rec.set("ts", Json::string(ab::nowIso()));
        rec.set("event", Json::string(event));
        rec.set("data", data);
        f << rec.dump() << "\n";
    } else {
        logLine("警告：审计写入失败（" + path + "），本次调用未记录审计");
    }
}

// ================= 配置加载 =================
std::string findDefaultEngine() {
    // 按优先级找引擎：Bridge 同目录 → 发布包 MCP\engine → 开发树 build\Release
    const std::string candidates[] = {
        g_cfg.baseDir + "\\AutoX.exe",
        g_cfg.baseDir + "\\engine\\AutoX.exe",
        g_cfg.baseDir + "\\..\\engine\\build\\Release\\AutoX.exe",
        g_cfg.baseDir + "\\..\\..\\engine\\build\\Release\\AutoX.exe",
        // 开发树：bridge\build\Release → 上三级 = 仓库根\engine\build\Release
        g_cfg.baseDir + "\\..\\..\\..\\engine\\build\\Release\\AutoX.exe"
    };
    for (const auto& c : candidates)
        if (ab::fileExists(c)) return c;
    return g_cfg.baseDir + "\\engine\\AutoX.exe"; // 不存在时也给出可读路径，便于报错定位
}

void loadConfig() {
    g_cfg.baseDir = ab::exeDir();
    g_cfg.configPath = g_cfg.baseDir + "\\bridge.json";
    g_cfg.stateDir = g_cfg.baseDir; // 默认状态目录 = exe 目录（runs/audit 均在其下）
    g_cfg.enginePath = findDefaultEngine();

    const bool hasCfg = ab::fileExists(g_cfg.configPath);
    Json cfg = Json::null();
    if (hasCfg) {
        std::string perr;
        cfg = Json::parse(ab::readFileText(g_cfg.configPath), &perr);
        if (!perr.empty() || cfg.type != Json::Object) {
            g_configError = "bridge.json 解析失败（" + g_cfg.configPath + "）：" +
                            (perr.empty() ? "顶层不是 JSON 对象" : perr);
            logLine(g_configError);
        }
    } else {
        logLine("配置不存在，使用默认: " + g_cfg.configPath);
    }

    // 状态目录（运行记录/审计）：默认 exe 目录；沙箱/只读部署可用 state_dir 指到可写目录
    if (cfg.type == Json::Object) {
        std::string sd = cfg.getStr("state_dir");
        if (!sd.empty()) {
            const bool absolute = (sd.size() > 1 && sd[1] == ':') ||
                                  (sd.size() > 1 && (sd[0] == '\\' || sd[0] == '/') && (sd[1] == '\\' || sd[1] == '/'));
            if (!absolute) sd = g_cfg.baseDir + "\\" + sd;
            g_cfg.stateDir = sd;
        }
    }
    g_cfg.runsDir = g_cfg.stateDir + "\\runs";
    g_cfg.auditDir = g_cfg.stateDir + "\\audit";
    ab::ensureDir(g_cfg.stateDir); // 先建根目录：state_dir 自定义时父目录可能还不存在
    if (!ab::ensureDir(g_cfg.runsDir))
        logLine("警告：无法创建运行记录目录 " + g_cfg.runsDir +
                "（提交会返回 STATE_WRITE_FAILED；可在 bridge.json 用 state_dir 指向可写目录）");
    ab::ensureDir(g_cfg.auditDir);

    if (cfg.type != Json::Object) return; // 无配置/解析失败：不读后续字段

    std::string ep = cfg.getStr("engine_path");
    if (!ep.empty()) {
        // 支持相对路径：相对 Bridge.exe 所在目录解析（发布包写 "engine\\AutoX.exe" 即可，
        // 避免把作者机器的绝对路径带进发布包）
        const bool absolute = (ep.size() > 1 && ep[1] == ':') ||
                              (ep.size() > 1 && (ep[0] == '\\' || ep[0] == '/') && (ep[1] == '\\' || ep[1] == '/'));
        if (!absolute) ep = g_cfg.baseDir + "\\" + ep;
        g_cfg.enginePath = ep;
    }
    if (const Json* dirs = cfg.get("allowed_dirs"); dirs && dirs->type == Json::Array) {
        for (auto& d : dirs->arr)
            if (d.isString()) g_cfg.allowedDirs.push_back(d.str);
    }
    if (const Json* lim = cfg.get("limits"); lim && lim->type == Json::Object) {
        // P2-17：limits 数值做范围校验（原来错类型/超范围会静默变成奇怪超时）
        const double at = lim->getNum("action_timeout_ms", g_cfg.actionTimeoutMs);
        const double rt = lim->getNum("run_timeout_ms", g_cfg.runTimeoutMs);
        const double sm = lim->getNum("shot_max_side", g_cfg.shotMaxSide);
        const double sq = lim->getNum("shot_quality", g_cfg.shotQuality);
        auto rangeErr = [](const char* name, double v, double lo, double hi) -> std::string {
            if (!std::isfinite(v) || v < lo || v > hi)
                return std::string(name) + " 超出范围 " + std::to_string((long long)lo) + "~"
                     + std::to_string((long long)hi) + "（当前 " + std::to_string(v) + "）";
            return "";
        };
        std::string errs;
        for (const std::string& e : { rangeErr("action_timeout_ms", at, 1, 3600000),
                                      rangeErr("run_timeout_ms", rt, 1, 86400000),
                                      rangeErr("shot_max_side", sm, 64, 4096),
                                      rangeErr("shot_quality", sq, 1, 100) }) {
            if (!e.empty()) errs += (errs.empty() ? "" : "；") + e;
        }
        if (!errs.empty()) {
            if (!g_configError.empty()) g_configError += "；";
            g_configError += "limits 配置无效：" + errs;
            logLine("配置警告：" + errs);
            // C3：非法 limits 不写入运行时（避免负超时被 exec 当成无限等待）
        } else {
            g_cfg.actionTimeoutMs = (int)at;
            g_cfg.runTimeoutMs = (int)rt;
            g_cfg.shotMaxSide = (int)sm;
            g_cfg.shotQuality = (int)sq;
        }
    }
    if (const Json* wfs = cfg.get("workflows"); wfs && wfs->type == Json::Array) {
        std::set<std::string> ids;
        for (auto& w : wfs->arr) {
            if (w.type != Json::Object) continue;
            Workflow f;
            f.id = w.getStr("workflow_id");
            f.name = w.getStr("name");
            f.description = w.getStr("description");
            f.workbook = w.getStr("workbook");
            f.sheet = w.getStr("sheet");
            f.enabled = w.getBool("enabled", true);
            if (f.id.empty()) {
                if (!g_configError.empty()) g_configError += "；";
                g_configError += "workflows 存在缺少 workflow_id 的条目";
                continue;
            }
            if (!ids.insert(f.id).second) {
                if (!g_configError.empty()) g_configError += "；";
                g_configError += "workflows 重复 workflow_id: " + f.id;
                continue;
            }
            if (f.enabled && (f.workbook.empty() || f.sheet.empty())) {
                if (!g_configError.empty()) g_configError += "；";
                g_configError += "workflow「" + f.id + "」缺少 workbook 或 sheet";
                continue; // C3：非法方案不进入运行时
            }
            g_cfg.workflows.push_back(std::move(f));
        }
    }
    logLine("配置已加载: engine=" + g_cfg.enginePath + " workflows=" +
            std::to_string(g_cfg.workflows.size()));
    if (!g_configError.empty()) {
        // C3：配置错误必须启动时可见（原来只在工具调用时返回）
        std::fprintf(stderr, "CONFIG_INVALID: %s\n", g_configError.c_str());
        logLine("CONFIG_INVALID: " + g_configError);
    }
}

const Workflow* findWorkflow(const std::string& id) {
    for (auto& w : g_cfg.workflows)
        if (w.id == id) return &w;
    return nullptr;
}

// ================= 持久化 =================
std::string runDirOf(const std::string& runId) {
    return g_cfg.runsDir + "\\" + runId;
}

bool saveRunJson(const std::shared_ptr<RunState>& st) {
    const std::string dir = runDirOf(st->runId);
    if (!ab::ensureDir(dir)) return false;
    Json j = Json::object();
    j.set("run_id", Json::string(st->runId));
    j.set("tool", Json::string(st->tool));
    j.set("workflow_id", Json::string(st->workflowId));
    j.set("workbook", Json::string(st->workbook));
    j.set("workbook_key", Json::string(st->workbookKey));
    j.set("sheet", Json::string(st->sheet));
    j.set("request_id", Json::string(st->requestId));
    j.set("status", Json::string(st->status));
    j.set("error_code", Json::string(st->errorCode));
    j.set("error_message", Json::string(st->errorMessage));
    j.set("exit_code", st->exitCode == (unsigned long)-1 ? Json::null()
                                                        : Json::number((double)st->exitCode));
    j.set("submitted_at", Json::string(st->submittedAt));
    j.set("started_at", st->startedAt.empty() ? Json::null() : Json::string(st->startedAt));
    j.set("finished_at", st->finishedAt.empty() ? Json::null() : Json::string(st->finishedAt));
    j.set("log_ref", st->logRef.empty() ? Json::null() : Json::string(st->logRef));
    j.set("output_tail", st->outputTail.empty() ? Json::null() : Json::string(st->outputTail));
    j.set("result", st->result);
    return ab::writeFileText(dir + "\\run.json", j.dump());
}

void loadRunsOnStart() {
    const std::wstring pattern = ab::widen(g_cfg.runsDir + "\\*");
    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW(pattern.c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) return;
    do {
        if (!(fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY)) continue;
        const std::string name = ab::narrow(fd.cFileName);
        if (name == "." || name == "..") continue;
        const std::string p = g_cfg.runsDir + "\\" + name + "\\run.json";
        if (!ab::fileExists(p)) continue;
        std::string perr;
        const Json j = Json::parse(ab::readFileText(p), &perr);
        if (!perr.empty() || j.type != Json::Object) continue;
        auto st = std::make_shared<RunState>();
        st->runId = j.getStr("run_id", name);
        st->tool = j.getStr("tool");
        st->workflowId = j.getStr("workflow_id");
        st->workbook = j.getStr("workbook");
        st->workbookKey = j.getStr("workbook_key");
        st->sheet = j.getStr("sheet");
        st->requestId = j.getStr("request_id");
        st->status = j.getStr("status", "unknown");
        st->errorCode = j.getStr("error_code");
        st->errorMessage = j.getStr("error_message");
        if (const Json* ec = j.get("exit_code"); ec && ec->type == Json::Number)
            st->exitCode = (unsigned long)ec->num;
        st->submittedAt = j.getStr("submitted_at");
        st->startedAt = j.getStr("started_at");
        st->finishedAt = j.getStr("finished_at");
        st->logRef = j.getStr("log_ref");
        st->outputTail = j.getStr("output_tail");
        if (const Json* r = j.get("result")) st->result = *r;
        // 重启时 queued/running：若引擎已写出 result.json 则按结果恢复，否则标 unknown 待回读
        if (st->status == "queued" || st->status == "running") {
            const std::string rp = g_cfg.runsDir + "\\" + name + "\\result.json";
            Json rr = Json::null();
            if (ab::fileExists(rp)) {
                std::string rperr;
                rr = Json::parse(ab::readFileText(rp), &rperr);
                if (!rperr.empty()) rr = Json::null();
            }
            if (rr.type == Json::Object && rr.has("ok")) {
                if (rr.getBool("ok")) {
                    st->status = "succeeded";
                    st->errorCode.clear();
                    st->errorMessage.clear();
                } else if (rr.getStr("reason") == "stopped") {
                    st->status = "cancelled";
                    st->errorCode = "CANCELLED";
                    st->errorMessage = "引擎报告已停止";
                } else {
                    st->status = "failed";
                    st->errorCode = "ENGINE_EXIT_NONZERO";
                    st->errorMessage = "引擎报告运行失败";
                }
                st->result = rr;
            } else {
                // 没有 result.json：区分「引擎根本没启动」和「跑到一半结果不明」
                const std::string capPath = g_cfg.runsDir + "\\" + name + "\\output.log";
                if (!ab::fileExists(capPath)) {
                    // 桥接在启动引擎前就被终止（连输出重定向文件都没创建）：没有任何桌面操作，标 failed
                    st->status = "failed";
                    st->errorCode = "ENGINE_NOT_STARTED";
                    st->errorMessage = "Bridge 退出时引擎尚未启动，未执行任何桌面操作";
                } else {
                    st->status = "unknown";
                    st->errorCode = "UNKNOWN_OUTCOME";
                    st->errorMessage = "Bridge 重启时任务状态未知，请回读确认";
                }
            }
            st->finishedAt = ab::nowIso();
            saveRunJson(st);
        }
        {
            std::lock_guard<std::mutex> lk(g_mu);
            g_runs[st->runId] = st;
            // P2-16：ENGINE_NOT_STARTED（确认未启动）不进入去重索引，允许同 request_id 重投
            if (!st->requestId.empty() && st->errorCode != "ENGINE_NOT_STARTED")
                g_reqIndex["local|" + st->requestId] = st->runId;
        }
    } while (FindNextFileW(h, &fd));
    FindClose(h);
    logLine("已恢复运行记录: " + std::to_string(g_runs.size()) + " 条");
}

// ================= 引擎执行 =================
Json readResultJson(const std::string& path) {
    const std::string txt = trim(ab::readFileText(path));
    if (txt.empty()) return Json::null();
    std::string perr;
    Json j = Json::parse(txt, &perr);
    return perr.empty() ? j : Json::null();
}

// 同步执行单个动作（--exec-action）；桌面执行锁由引擎进程持有（覆盖引擎整个生命周期）
ToolResult execAction(const std::string& action, const std::string& param) {
    if (g_cfg.enginePath.empty() || !ab::fileExists(g_cfg.enginePath))
        return failResult("ENGINE_NOT_FOUND", "引擎不存在: " + g_cfg.enginePath);

    const std::string runDir = runDirOf(ab::newRunId());
    ab::ensureDir(runDir);
    const std::string resultPath = runDir + "\\action_result.json";
    const std::string capPath = runDir + "\\action_output.log";
    std::vector<std::string> args = { "--exec-action", action, "--param", param,
                                      "--result-file", resultPath };
    const ab::ExecResult er = ab::runProcess(g_cfg.enginePath, args, g_cfg.baseDir,
                                             g_cfg.actionTimeoutMs, capPath);

    const Json res = readResultJson(resultPath);
    const bool ok = er.started && !er.timedOut && res.has("ok") && res.getBool("ok");
    Json st = Json::object();
    st.set("ok", Json::boolean(ok));
    st.set("action", Json::string(action));
    st.set("param", Json::string(param));
    st.set("exit_code", Json::number((double)er.exitCode));
    st.set("timed_out", Json::boolean(er.timedOut));
    if (res.type == Json::Object) {
        st.set("elapsed_ms", Json::number(res.getNum("elapsed_ms", 0)));
        st.set("message", Json::string(res.getStr("message")));
    }
    if (!ok) {
        // 引擎返回 3 = DESKTOP_BUSY（桌面执行锁被另一个引擎持有）
        const std::string code = er.timedOut ? "ACTION_TIMEOUT"
                                  : (!er.started ? "ENGINE_START_FAILED"
                                                 : (er.exitCode == 3 ? "DESKTOP_BUSY" : "ACTION_FAILED"));
        ToolResult r = failResult(code, res.getStr("error", er.error.empty() ? "动作执行失败" : er.error));
        r.structured = st;
        return r;
    }
    return okResult(st, "动作已执行: " + action);
}

// 整表执行（dispatcher 调用；串行；桌面执行锁由引擎进程持有）
void runOne(const std::shared_ptr<RunState> st) {
    if (st->stopRequested) {
        std::lock_guard<std::mutex> lk(g_mu);
        st->status = "cancelled";
        st->errorCode = "CANCELLED";
        st->errorMessage = "任务开始前已被取消";
        st->finishedAt = ab::nowIso();
        saveRunJson(st);
        return;
    }

    // P1-7：启动门控——关闭后不再创建新引擎进程（dispatcher 已出队；这里再确认一次，
    // 把「出队检查」到「CreateProcess」之间的窗口缩到最小）
    {
        std::lock_guard<std::mutex> lk(g_mu);
        if (g_dispatcherStop) {
            st->status = "cancelled";
            st->errorCode = "CANCELLED";
            st->errorMessage = "Bridge 关闭，任务未启动";
            st->finishedAt = ab::nowIso();
            saveRunJson(st);
            return;
        }
    }

    const std::string runDir = runDirOf(st->runId);
    ab::ensureDir(runDir);
    const std::string resultPath = runDir + "\\result.json";
    const std::string capPath = runDir + "\\output.log";

    std::vector<std::string> args;
    if (!st->sheet.empty()) {
        args.push_back("--sheet");
        args.push_back(st->sheet);
    }
    if (!st->workbook.empty()) args.push_back(st->workbook);
    args.push_back("--result-file");
    args.push_back(resultPath);

    const ab::ExecResult er = ab::runProcess(
        g_cfg.enginePath, args, g_cfg.baseDir, g_cfg.runTimeoutMs, capPath,
        [st](unsigned long pid) {
            st->pid = pid;
            if (st->stopRequested) {
                HANDLE h = OpenProcess(PROCESS_TERMINATE, FALSE, pid);
                if (h) {
                    TerminateProcess(h, 1);
                    CloseHandle(h);
                }
            }
        });

    // P0-5：收到停止请求时稍等「终止确认」置位（toolStop 在 TerminateProcess 成功后置位），
    // 避免 runOne 先读到 false 把「主动终止」判成自然失败（顺序竞争）。
    if (st->stopRequested && er.exitCode != 0 && !st->stopTerminated) {
        for (int i = 0; i < 20 && !st->stopTerminated; ++i)
            std::this_thread::sleep_for(std::chrono::milliseconds(10));
    }

    const Json res = readResultJson(resultPath);
    std::string status, code, msg;
    // P0-5：先按实际结果判定；stopRequested 只影响「被终止/无正常结果」的分支，
    // 不再无条件覆盖正常完成（原实现会优先写 cancelled，把已完成任务记成取消）。
    if (er.timedOut) {
        // 超时可能已写入目标系统：不能自动重试，标 unknown 待回读确认
        status = "unknown";
        code = "ENGINE_TIMEOUT";
        msg = "运行超时，结果可能已部分写入，需回读确认";
    } else if (!er.started) {
        status = "failed";
        code = "ENGINE_START_FAILED";
        msg = er.error;
    } else if (er.exitCode == 3) {
        // 引擎返回 3 = DESKTOP_BUSY：另一个引擎仍持有桌面执行锁
        status = "failed";
        code = "DESKTOP_BUSY";
        msg = "桌面执行锁被占用（另一个引擎仍在运行）";
    } else if (er.exitCode != 0) {
        if (st->stopTerminated) {
            status = "cancelled";
            code = "CANCELLED";
            msg = "已按请求停止（进程已确认终止）";
        } else {
            status = "failed";
            code = "ENGINE_EXIT_NONZERO";
            msg = "引擎退出码 " + std::to_string(er.exitCode);
        }
    } else if (res.type == Json::Object && res.has("ok")) {
        if (res.getBool("ok")) {
            status = "succeeded";
        } else if (res.getStr("reason") == "stopped") {
            status = "cancelled";
            code = "CANCELLED";
            msg = "引擎报告已停止";
        } else {
            status = "failed";
            code = "ENGINE_EXIT_NONZERO";
            msg = "引擎报告运行失败";
        }
    } else {
        status = "unknown";
        code = "UNKNOWN_OUTCOME";
        msg = "引擎已退出但缺少结果证据，需回读确认";
    }

    {
        std::lock_guard<std::mutex> lk(g_mu);
        st->status = status;
        st->errorCode = code;
        st->errorMessage = msg;
        st->exitCode = er.exitCode;
        st->result = res;
        st->logRef = capPath;
        st->finishedAt = ab::nowIso();
        st->outputTail = er.output.size() > 2048 ? er.output.substr(er.output.size() - 2048) : er.output;
        if (!saveRunJson(st)) logLine("警告：运行终态落盘失败（" + st->runId + "），重启后可能丢失该结果");
    }
    Json a = Json::object();
    a.set("run_id", Json::string(st->runId));
    a.set("status", Json::string(status));
    a.set("exit_code", Json::number((double)er.exitCode));
    auditEvent("run_finished", a);
}

void dispatcherMain() {
    for (;;) {
        std::shared_ptr<RunState> st;
        {
            std::unique_lock<std::mutex> lk(g_mu);
            g_qcv.wait(lk, [] { return g_dispatcherStop || !g_queue.empty(); });
            // P1-7：关闭时不再领取/启动任何排队任务。先在锁内摘除队列，锁外落盘（慢盘不放大等待）。
            if (g_dispatcherStop) {
                std::vector<std::shared_ptr<RunState>> pending(g_queue.begin(), g_queue.end());
                g_queue.clear();
                lk.unlock();
                for (auto& q : pending) {
                    if (q->status != "queued") continue;
                    q->status = "cancelled";
                    q->errorCode = "CANCELLED";
                    q->errorMessage = "Bridge 关闭，任务未启动";
                    q->finishedAt = ab::nowIso();
                    if (!saveRunJson(q)) logLine("警告：关闭时取消任务落盘失败: " + q->runId);
                }
                {
                    std::lock_guard<std::mutex> lk2(g_mu);
                    g_dispatcherDone = true;
                }
                g_qcv.notify_all();
                return;
            }
            st = g_queue.front();
            g_queue.pop_front();
            if (st->status == "cancelled") continue; // 排队取消：绝不启动
            st->status = "running";
            st->startedAt = ab::nowIso();
            saveRunJson(st);
        }
        // P1-7：出队到真正创建进程之间若已要求关闭，不创建新进程（标记取消落盘）
        {
            std::lock_guard<std::mutex> lk(g_mu);
            if (g_dispatcherStop) {
                st->status = "cancelled";
                st->errorCode = "CANCELLED";
                st->errorMessage = "Bridge 关闭，任务未启动";
                st->finishedAt = ab::nowIso();
                saveRunJson(st);
                continue;
            }
        }
        runOne(st);
    }
}

// ================= 提交 =================
std::string normalizeWorkbookKey(const std::string& p) {
    return ab::normalizePath(p);
}

ToolResult startRun(const std::string& tool, const std::string& workflowId,
                    const std::string& workbook, const std::string& sheet,
                    const std::string& requestId) {
    if (g_cfg.enginePath.empty() || !ab::fileExists(g_cfg.enginePath))
        return failResult("ENGINE_NOT_FOUND", "引擎不存在: " + g_cfg.enginePath);
    if (workbook.empty() || sheet.empty())
        return failResult("INVALID_INPUT", "workbook/sheet 不能为空");
    if (!ab::fileExists(workbook))
        return failResult("WORKBOOK_NOT_FOUND", "工作簿不存在: " + workbook);

    const std::string wbKey = normalizeWorkbookKey(workbook);
    if (tool == "autox_run_sheet") {
        // 直接选表：必须落在允许目录（规范化路径），不再因命中所登记工作簿而放行
        if (!underDirs(workbook, g_cfg.allowedDirs))
            return failResult("BLOCKED", "工作簿不在允许目录（allowed_dirs）内");
    } else {
        // 登记方案：workflow 必须存在且启用，工作簿/页签使用登记值
        const Workflow* w = findWorkflow(workflowId);
        if (!w || !w->enabled)
            return failResult("WORKFLOW_NOT_FOUND", "方案不存在或未启用: " + workflowId);
    }

    const std::string reqKey = "local|" + requestId;
    if (!requestId.empty()) {
        std::lock_guard<std::mutex> lk(g_mu);
        auto it = g_reqIndex.find(reqKey);
        if (it != g_reqIndex.end()) {
            auto rit = g_runs.find(it->second);
            if (rit != g_runs.end()) {
                auto& old = *rit->second;
                const bool same = (old.tool == tool) && (old.workflowId == workflowId) &&
                                  (old.workbookKey == wbKey) && (old.sheet == sheet);
                if (!same)
                    return failResult("REQUEST_CONFLICT",
                                      "同一 request_id 提交了不同方案/工作簿/页签");
                Json r = Json::object();
                r.set("run_id", Json::string(old.runId));
                r.set("workflow_id", Json::string(old.workflowId));
                r.set("status", Json::string(old.status));
                r.set("deduplicated", Json::boolean(true));
                return okResult(r, "重复请求，返回原运行");
            }
        }
    }

    auto st = std::make_shared<RunState>();
    st->runId = ab::newRunId();
    st->tool = tool;
    st->workflowId = workflowId;
    st->workbook = workbook;
    st->workbookKey = wbKey;
    st->sheet = sheet;
    st->requestId = requestId;
    st->submittedAt = ab::nowIso();
    {
        std::lock_guard<std::mutex> lk(g_mu);
        // 受理前必须先成功落盘（否则重启后查不到，不能返回 queued）
        if (!saveRunJson(st))
            return failResult("STATE_WRITE_FAILED", "运行记录落盘失败（runs 目录不可写），未受理");
        g_runs[st->runId] = st;
        if (!requestId.empty()) g_reqIndex[reqKey] = st->runId;
        g_queue.push_back(st);
    }
    g_qcv.notify_one();

    Json a = Json::object();
    a.set("run_id", Json::string(st->runId));
    a.set("tool", Json::string(tool));
    a.set("workflow_id", Json::string(workflowId));
    a.set("workbook", Json::string(workbook));
    a.set("sheet", Json::string(sheet));
    auditEvent("run_submitted", a);

    Json r = Json::object();
    r.set("run_id", Json::string(st->runId));
    r.set("workflow_id", Json::string(workflowId));
    r.set("status", Json::string("queued"));
    r.set("deduplicated", Json::boolean(false));
    return okResult(r, "已受理: " + st->runId);
}

// ================= 参数校验 =================
bool requireString(const Json& args, const char* key, std::string& out, std::string& err) {
    const Json* v = args.get(key);
    if (!v || !v->isString() || v->str.empty()) {
        err = std::string("缺少字符串参数: ") + key;
        return false;
    }
    out = v->str;
    return true;
}
bool requireNumber(const Json& args, const char* key, double minV, double maxV,
                   double& out, std::string& err) {
    const Json* v = args.get(key);
    if (!v || v->type != Json::Number) {
        err = std::string("缺少数字参数: ") + key;
        return false;
    }
    if (v->num < minV || v->num > maxV) {
        err = std::string("参数超出范围: ") + key;
        return false;
    }
    out = v->num;
    return true;
}

// ================= 工具实现 =================
Json workflowJson(const Workflow& w) {
    Json o = Json::object();
    o.set("workflow_id", Json::string(w.id));
    o.set("name", Json::string(w.name));
    o.set("description", Json::string(w.description));
    o.set("enabled", Json::boolean(w.enabled));
    Json modes = Json::array();
    modes.push(Json::string("run"));
    o.set("supported_modes", modes);
    return o;
}

ToolResult toolVersion(const Json&) {
    Json st = Json::object();
    st.set("bridge", Json::string(kBridgeVersion));
    st.set("engine_path", Json::string(g_cfg.enginePath));
    st.set("engine_exists", Json::boolean(ab::fileExists(g_cfg.enginePath)));
    st.set("state_dir", Json::string(g_cfg.stateDir));
    st.set("config_error", g_configError.empty() ? Json::null() : Json::string(g_configError));
    st.set("workflows", Json::number((double)g_cfg.workflows.size()));
    return okResult(st, "AutoXBridge " + std::string(kBridgeVersion));
}

ToolResult toolListWorkflows(const Json&) {
    Json arr = Json::array();
    for (const auto& w : g_cfg.workflows)
        if (w.enabled) arr.push(workflowJson(w));
    Json st = Json::object();
    st.set("schema_version", Json::number(1));
    st.set("workflows", arr);
    return okResult(st, "共 " + std::to_string(arr.arr.size()) + " 个可用方案");
}

ToolResult toolRunWorkflow(const Json& args) {
    std::string wid, err;
    if (!requireString(args, "workflow_id", wid, err)) return failResult("INVALID_INPUT", err);
    const Workflow* w = findWorkflow(wid);
    if (!w || !w->enabled)
        return failResult("WORKFLOW_NOT_FOUND", "方案不存在或未启用: " + wid);
    const std::string req = args.getStr("request_id");
    const std::string requestId = req.empty() ? ("auto-" + ab::newRunId()) : req;
    return startRun("autox_run_workflow", w->id, w->workbook, w->sheet, requestId);
}

ToolResult toolRunSheet(const Json& args) {
    std::string workbook, sheet, err;
    if (!requireString(args, "workbook", workbook, err)) return failResult("INVALID_INPUT", err);
    if (!requireString(args, "sheet", sheet, err)) return failResult("INVALID_INPUT", err);
    const std::string req = args.getStr("request_id");
    const std::string requestId = req.empty() ? ("auto-" + ab::newRunId()) : req;
    return startRun("autox_run_sheet", "", workbook, sheet, requestId);
}

Json runStatusJson(const std::shared_ptr<RunState>& st) {
    Json o = Json::object();
    o.set("run_id", Json::string(st->runId));
    o.set("tool", Json::string(st->tool));
    o.set("workflow_id", Json::string(st->workflowId));
    o.set("status", Json::string(st->status));
    o.set("submitted_at", Json::string(st->submittedAt));
    o.set("started_at", st->startedAt.empty() ? Json::null() : Json::string(st->startedAt));
    o.set("finished_at", st->finishedAt.empty() ? Json::null() : Json::string(st->finishedAt));
    o.set("exit_code", st->exitCode == (unsigned long)-1 ? Json::null()
                                                        : Json::number((double)st->exitCode));
    o.set("result", st->result);
    if (st->errorCode.empty()) {
        o.set("error", Json::null());
    } else {
        Json e = Json::object();
        e.set("code", Json::string(st->errorCode));
        e.set("message", Json::string(st->errorMessage));
        e.set("retryable", Json::boolean(false));
        o.set("error", e);
    }
    o.set("log_ref", st->logRef.empty() ? Json::null() : Json::string(st->logRef));
    if (!st->outputTail.empty()) o.set("output_tail", Json::string(st->outputTail));
    return o;
}

ToolResult toolGetStatus(const Json& args) {
    std::string runId, err;
    if (!requireString(args, "run_id", runId, err)) return failResult("INVALID_INPUT", err);
    std::lock_guard<std::mutex> lk(g_mu);
    auto it = g_runs.find(runId);
    if (it == g_runs.end()) return failResult("RUN_NOT_FOUND", "找不到运行: " + runId);
    return okResult(runStatusJson(it->second), "status=" + it->second->status);
}

ToolResult toolCancel(const Json& args) {
    std::string runId, err;
    if (!requireString(args, "run_id", runId, err)) return failResult("INVALID_INPUT", err);
    std::lock_guard<std::mutex> lk(g_mu);
    auto it = g_runs.find(runId);
    if (it == g_runs.end()) return failResult("RUN_NOT_FOUND", "找不到运行: " + runId);
    auto st = it->second;
    if (st->status == "queued") {
        st->status = "cancelled";
        st->errorCode = "CANCELLED";
        st->errorMessage = "排队任务已取消";
        st->finishedAt = ab::nowIso();
        saveRunJson(st);
    } else if (st->status == "running") {
        // 运行中不能"取消"，请用 autox_stop（报告要求：cancel 不得杀进程）
        Json e = Json::object();
        e.set("code", Json::string("RUN_ALREADY_STARTED"));
        e.set("message", Json::string("任务已开始执行，请使用 autox_stop 停止"));
        e.set("retryable", Json::boolean(false));
        e.set("status", Json::string(st->status));
        ToolResult r;
        r.isError = true;
        r.structured = e;
        r.content.push_back(textContent("RUN_ALREADY_STARTED: 任务已开始执行，请使用 autox_stop"));
        return r;
    }
    Json r = Json::object();
    r.set("run_id", Json::string(st->runId));
    r.set("status", Json::string(st->status));
    return okResult(r, "当前状态: " + st->status);
}

ToolResult toolStop(const Json& args) {
    std::string runId, err;
    if (!requireString(args, "run_id", runId, err)) return failResult("INVALID_INPUT", err);
    unsigned long pid = 0;
    {
        std::lock_guard<std::mutex> lk(g_mu);
        auto it = g_runs.find(runId);
        if (it == g_runs.end()) return failResult("RUN_NOT_FOUND", "找不到运行: " + runId);
        auto st = it->second;
        if (st->status == "queued") {
            st->status = "cancelled";
            st->errorCode = "CANCELLED";
            st->errorMessage = "排队任务已取消";
            st->finishedAt = ab::nowIso();
            saveRunJson(st);
        } else if (st->status == "running") {
            st->stopRequested = true;
            pid = st->pid.load();
        }
        if (st->status != "running") {
            Json r = Json::object();
            r.set("run_id", Json::string(st->runId));
            r.set("status", Json::string(st->status));
            return okResult(r, "当前状态: " + st->status);
        }
    }
    // 运行中：终止进程并确认退出（P0-5）。终态由 runOne 唯一提交，这里只等待其结果，
    // 避免 toolStop 先写 cancelled、随后 runOne 又覆盖成 succeeded/failed。
    bool stopConfirmed = false;
    std::string stopErr;
    if (pid) {
        HANDLE h = OpenProcess(PROCESS_TERMINATE | SYNCHRONIZE, FALSE, pid);
        if (!h) {
            // 进程可能已退出（任务已完成，状态由 runOne 更新为终态）；也可能无权限
            stopErr = "打开进程失败（可能已退出，或无权限）";
        } else {
            const BOOL term = TerminateProcess(h, 1);
            if (!term) stopErr = "TerminateProcess 失败（错误码 " + std::to_string(GetLastError()) + "）";
            const DWORD wr = WaitForSingleObject(h, 5000);
            if (wr == WAIT_OBJECT_0) stopConfirmed = true;
            else if (stopErr.empty()) stopErr = "等待进程退出超时（5 秒）";
            CloseHandle(h);
        }
    } else {
        // PID 尚未登记：停止请求已保留，引擎启动回调会立即终止；这里等待收尾
        stopErr = "进程尚未启动（PID 未登记）";
    }
    if (stopConfirmed) {
        std::lock_guard<std::mutex> lk(g_mu);
        auto it = g_runs.find(runId);
        if (it != g_runs.end()) it->second->stopTerminated = true;
    }
    // 等待 runOne 提交终态（最多 5 秒）：终态只能由 runOne 写，避免双写竞争
    for (int i = 0; i < 50; ++i) {
        {
            std::lock_guard<std::mutex> lk(g_mu);
            auto it = g_runs.find(runId);
            if (it == g_runs.end()) return failResult("RUN_NOT_FOUND", "找不到运行: " + runId);
            auto st = it->second;
            if (st->status != "running") {
                Json r = Json::object();
                r.set("run_id", Json::string(st->runId));
                r.set("status", Json::string(st->status));
                r.set("stop_confirmed", Json::boolean(stopConfirmed));
                return okResult(r, "当前状态: " + st->status);
            }
        }
        std::this_thread::sleep_for(std::chrono::milliseconds(100));
    }
    if (!stopConfirmed)
        return failResult("STOP_FAILED",
                          "停止未确认：" + stopErr + "；任务可能仍在运行，请重试 autox_stop 或等待结束");
    // 已确认终止但 runOne 尚未收尾：返回 running + stop_confirmed，调用方稍后用 get_status 查询
    {
        std::lock_guard<std::mutex> lk(g_mu);
        auto it = g_runs.find(runId);
        if (it != g_runs.end()) {
            Json r = Json::object();
            r.set("run_id", Json::string(runId));
            r.set("status", Json::string("running"));
            r.set("stop_confirmed", Json::boolean(true));
            return okResult(r, "停止已确认，任务收尾中（可稍后用 autox_get_status 查询）");
        }
    }
    return failResult("RUN_NOT_FOUND", "找不到运行: " + runId);
}

ToolResult toolScreenshot(const Json& args) {
    ab::Rect rect{};
    bool hasRegion = false;
    if (const Json* rg = args.get("region")) {
        if (rg->type != Json::Object)
            return failResult("INVALID_INPUT", "region 必须是 {x,y,w,h} 对象");
        double x = 0, y = 0, w = 0, h = 0;
        std::string err;
        if (!requireNumber(*rg, "x", -20000, 20000, x, err) ||
            !requireNumber(*rg, "y", -20000, 20000, y, err) ||
            !requireNumber(*rg, "w", 1, 20000, w, err) ||
            !requireNumber(*rg, "h", 1, 20000, h, err))
            return failResult("INVALID_INPUT", err);
        rect = { (int)x, (int)y, (int)w, (int)h };
        hasRegion = true;
    }
    if (!hasRegion) {
        if (const Json* win = args.get("window")) {
            unsigned long long hwnd = 0;
            if (win->type == Json::String) hwnd = std::strtoull(win->str.c_str(), nullptr, 10);
            else if (win->type == Json::Number) hwnd = (unsigned long long)win->num;
            else return failResult("INVALID_INPUT", "window 必须是 hwnd 字符串或数字");
            if (!hwnd || !ab::windowRectOf(hwnd, rect))
                return failResult("WINDOW_NOT_FOUND", "窗口不存在或不可见");
            hasRegion = true;
        }
    }
    double maxSide = g_cfg.shotMaxSide, quality = g_cfg.shotQuality;
    std::string err;
    if (args.has("max_side") && !requireNumber(args, "max_side", 0, 4096, maxSide, err))
        return failResult("INVALID_INPUT", err);
    if (args.has("quality") && !requireNumber(args, "quality", 10, 100, quality, err))
        return failResult("INVALID_INPUT", err);

    const auto jpg = ab::captureJpg(rect, (int)maxSide, (int)quality, err);
    if (jpg.empty()) return failResult("SCREENSHOT_FAILED", err);
    if (rect.w <= 0 || rect.h <= 0) {
        rect.x = GetSystemMetrics(SM_XVIRTUALSCREEN);
        rect.y = GetSystemMetrics(SM_YVIRTUALSCREEN);
        rect.w = GetSystemMetrics(SM_CXVIRTUALSCREEN);
        rect.h = GetSystemMetrics(SM_CYVIRTUALSCREEN);
    }
    Json st = Json::object();
    st.set("snapshot_id", Json::string(ab::newRunId()));
    st.set("ts", Json::string(ab::nowIso()));
    st.set("format", Json::string("image/jpeg"));
    Json region = Json::object();
    region.set("x", Json::number(rect.x));
    region.set("y", Json::number(rect.y));
    region.set("w", Json::number(rect.w));
    region.set("h", Json::number(rect.h));
    st.set("region", region);
    double scale = 1.0;
    if (maxSide > 0) {
        const int mx = std::max(rect.w, rect.h);
        if (mx > (int)maxSide) scale = maxSide / (double)mx;
    }
    st.set("scale", Json::number(scale));
    ToolResult r;
    r.structured = st;
    r.content.push_back(imageContent(ab::base64Encode(jpg)));
    r.content.push_back(textContent("截图 " + std::to_string(rect.w) + "x" + std::to_string(rect.h)));
    return r;
}

Json windowJson(const ab::WindowInfo& w) {
    Json o = Json::object();
    o.set("hwnd", Json::string(std::to_string(w.hwnd)));
    o.set("title", Json::string(w.title));
    o.set("class", Json::string(w.cls));
    o.set("process", Json::string(w.proc));
    o.set("pid", Json::number((double)w.pid));
    Json r = Json::object();
    r.set("x", Json::number(w.rect.x));
    r.set("y", Json::number(w.rect.y));
    r.set("w", Json::number(w.rect.w));
    r.set("h", Json::number(w.rect.h));
    o.set("rect", r);
    o.set("active", Json::boolean(w.active));
    return o;
}

ToolResult toolWindows(const Json&) {
    Json arr = Json::array();
    for (const auto& w : ab::listWindows()) arr.push(windowJson(w));
    Json st = Json::object();
    st.set("windows", arr);
    return okResult(st, "共 " + std::to_string(arr.arr.size()) + " 个窗口");
}

ToolResult toolActiveWindow(const Json&) {
    ab::WindowInfo w;
    if (!ab::activeWindow(w)) return failResult("NO_ACTIVE_WINDOW", "无法取得前台窗口");
    return okResult(windowJson(w), "前台窗口: " + w.title);
}

ToolResult toolClick(const Json& args) {
    double x = 0, y = 0;
    std::string err;
    if (!requireNumber(args, "x", -100000, 100000, x, err)) return failResult("INVALID_INPUT", err);
    if (!requireNumber(args, "y", -100000, 100000, y, err)) return failResult("INVALID_INPUT", err);
    int px = (int)x, py = (int)y;
    if (const Json* win = args.get("window")) {
        unsigned long long hwnd = 0;
        if (win->type == Json::String) hwnd = std::strtoull(win->str.c_str(), nullptr, 10);
        else if (win->type == Json::Number) hwnd = (unsigned long long)win->num;
        else return failResult("INVALID_INPUT", "window 必须是 hwnd 字符串或数字");
        ab::Rect rect{};
        if (!hwnd || !ab::windowRectOf(hwnd, rect))
            return failResult("WINDOW_NOT_FOUND", "窗口不存在或不可见");
        px += rect.x;
        py += rect.y;
    }
    const std::string button = ab::toLower(args.getStr("button", "left"));
    int btn = 0;
    if (button == "right") btn = 1;
    else if (button == "middle") btn = 2;
    else if (button != "left") return failResult("INVALID_INPUT", "button 只支持 left/right/middle");
    double count = 1;
    if (args.has("count") && !requireNumber(args, "count", 1, 2, count, err))
        return failResult("INVALID_INPUT", err);
    const std::string action = (count >= 2) ? "鼠标双击" : "鼠标点击";
    const std::string param = std::to_string(btn) + "_X" + std::to_string(px) + "Y" + std::to_string(py);
    return execAction(action, param);
}

ToolResult toolTypeText(const Json& args) {
    std::string text, err;
    if (!requireString(args, "text", text, err)) return failResult("INVALID_INPUT", err);
    if (text.find('"') != std::string::npos)
        return failResult("UNSUPPORTED_TEXT", "文本包含双引号，当前引擎参数串无法安全表达");
    std::string param = text;
    if (text.find('_') != std::string::npos || text.find(' ') != std::string::npos ||
        text.find('\t') != std::string::npos)
        param = "\"" + text + "\"";
    return execAction("文本输入", param);
}

ToolResult toolPressKey(const Json& args) {
    std::vector<std::string> keys;
    if (const Json* ks = args.get("keys"); ks && ks->type == Json::Array) {
        for (auto& k : ks->arr)
            if (k.isString()) keys.push_back(k.str);
    } else if (const Json* ks = args.get("keys"); ks && ks->isString()) {
        std::string s = ks->str;
        size_t p = 0;
        while (p <= s.size()) {
            size_t q = s.find_first_of("+,", p);
            if (q == std::string::npos) q = s.size();
            const std::string part = trim(s.substr(p, q - p));
            if (!part.empty()) keys.push_back(part);
            p = q + 1;
        }
    }
    if (keys.empty()) return failResult("INVALID_INPUT", "keys 不能为空");
    static const char* kAllowed[] = {
        "ctrl", "shift", "alt", "win", "esc", "tab", "enter", "space", "backspace", "delete",
        "insert", "home", "end", "pageup", "pagedown", "up", "down", "left", "right",
        "f1", "f2", "f3", "f4", "f5", "f6", "f7", "f8", "f9", "f10", "f11", "f12"
    };
    std::string param;
    for (size_t i = 0; i < keys.size(); ++i) {
        const std::string k = ab::toLower(keys[i]);
        bool ok = k.size() == 1 && std::isalnum((unsigned char)k[0]);
        if (!ok) {
            for (const char* a : kAllowed)
                if (k == a) { ok = true; break; }
        }
        if (!ok) return failResult("INVALID_INPUT", "不支持的按键名: " + keys[i]);
        if (i) param += "_";
        param += k;
    }
    return execAction("按键组合", param);
}

ToolResult toolWait(const Json& args) {
    double ms = 0;
    std::string err;
    if (!requireNumber(args, "ms", 0, 60000, ms, err)) return failResult("INVALID_INPUT", err);
    if (ms > 0) std::this_thread::sleep_for(std::chrono::milliseconds((int)ms));
    Json st = Json::object();
    st.set("waited_ms", Json::number(ms));
    return okResult(st, "等待 " + std::to_string((int)ms) + "ms");
}

// ================= MCP =================
Json toolSchema(const std::string& name, const std::string& desc, Json inputSchema) {
    Json t = Json::object();
    t.set("name", Json::string(name));
    t.set("description", Json::string(desc));
    t.set("inputSchema", inputSchema);
    return t;
}

Json objSchema(std::vector<std::pair<std::string, Json>> props, std::vector<std::string> required) {
    Json s = Json::object();
    s.set("type", Json::string("object"));
    Json p = Json::object();
    for (auto& kv : props) p.set(kv.first, kv.second);
    s.set("properties", p);
    Json r = Json::array();
    for (auto& k : required) r.push(Json::string(k));
    s.set("required", r);
    return s;
}

Json prop(const char* type, const char* desc) {
    Json o = Json::object();
    o.set("type", Json::string(type));
    o.set("description", Json::string(desc));
    return o;
}

Json toolsListJson() {
    Json tools = Json::array();
    tools.push(toolSchema("autox_get_version", "返回 Bridge/引擎版本与引擎路径", objSchema({}, {})));
    tools.push(toolSchema("autox_list_workflows", "列出已启用方案", objSchema({}, {})));
    tools.push(toolSchema(
        "autox_run_workflow",
        "提交整表运行（预登记方案，异步执行；用 autox_get_status 查结果）",
        objSchema({ { "workflow_id", prop("string", "方案编号") },
                    { "request_id", prop("string", "调用方请求号（重试用同一个）") } },
                  { "workflow_id" })));
    tools.push(toolSchema(
        "autox_run_sheet",
        "直接指定工作簿+工作表运行（需在允许目录内；异步）",
        objSchema({ { "workbook", prop("string", "工作簿绝对路径") },
                    { "sheet", prop("string", "工作表名") },
                    { "request_id", prop("string", "调用方请求号") } },
                  { "workbook", "sheet" })));
    tools.push(toolSchema("autox_get_status", "查询运行状态/结果",
                          objSchema({ { "run_id", prop("string", "运行编号") } }, { "run_id" })));
    tools.push(toolSchema("autox_stop", "停止运行中的任务（确认进程退出后记 cancelled）",
                          objSchema({ { "run_id", prop("string", "运行编号") } }, { "run_id" })));
    tools.push(toolSchema("autox_cancel", "取消排队任务（运行中请用 autox_stop）",
                          objSchema({ { "run_id", prop("string", "运行编号") } }, { "run_id" })));
    tools.push(toolSchema(
        "autox_screenshot",
        "截屏（返回 JPG 图片 + 坐标元数据；坐标用屏幕物理像素）",
        objSchema({ { "region", prop("object", "可选 {x,y,w,h}（物理像素）") },
                    { "window", prop("string", "可选窗口 hwnd（十进制字符串）") },
                    { "max_side", prop("number", "长边上限（默认配置 1280）") },
                    { "quality", prop("number", "JPG 质量 10-100") } },
                  {})));
    tools.push(toolSchema("autox_windows", "列出可见窗口（标题/进程/矩形/前台）", objSchema({}, {})));
    tools.push(toolSchema("autox_active_window", "当前前台窗口", objSchema({}, {})));
    tools.push(toolSchema(
        "autox_click",
        "点击（物理像素坐标；可给 window+相对坐标）",
        objSchema({ { "x", prop("number", "X（物理像素）") },
                    { "y", prop("number", "Y（物理像素）") },
                    { "window", prop("string", "可选窗口 hwnd，坐标相对窗口左上角") },
                    { "button", prop("string", "left/right/middle（默认 left）") },
                    { "count", prop("number", "1=单击 2=双击") } },
                  { "x", "y" })));
    tools.push(toolSchema("autox_type_text", "输入文本（Unicode）",
                          objSchema({ { "text", prop("string", "要输入的文本") } }, { "text" })));
    tools.push(toolSchema(
        "autox_press_key",
        "按键/组合键（如 [\"ctrl\",\"s\"] 或 \"ctrl+s\"）",
        objSchema({ { "keys", prop("array", "按键名数组或 + 分隔字符串") } }, { "keys" })));
    tools.push(toolSchema("autox_wait", "等待毫秒（≤60000）",
                          objSchema({ { "ms", prop("number", "毫秒") } }, { "ms" })));
    Json r = Json::object();
    r.set("tools", tools);
    return r;
}

ToolResult dispatchTool(const std::string& name, const Json& args) {
    // bridge.json 无效时，登记/运行类工具直接报 CONFIG_INVALID（避免空方案列表误导）
    if (!g_configError.empty() &&
        (name == "autox_list_workflows" || name == "autox_run_workflow" || name == "autox_run_sheet"))
        return failResult("CONFIG_INVALID", g_configError);
    if (name == "autox_get_version") return toolVersion(args);
    if (name == "autox_list_workflows") return toolListWorkflows(args);
    if (name == "autox_run_workflow") return toolRunWorkflow(args);
    if (name == "autox_run_sheet") return toolRunSheet(args);
    if (name == "autox_get_status") return toolGetStatus(args);
    if (name == "autox_stop") return toolStop(args);
    if (name == "autox_cancel") return toolCancel(args);
    if (name == "autox_screenshot") return toolScreenshot(args);
    if (name == "autox_windows") return toolWindows(args);
    if (name == "autox_active_window") return toolActiveWindow(args);
    if (name == "autox_click") return toolClick(args);
    if (name == "autox_type_text") return toolTypeText(args);
    if (name == "autox_press_key") return toolPressKey(args);
    if (name == "autox_wait") return toolWait(args);
    return failResult("UNKNOWN_TOOL", "未知工具: " + name);
}

Json toolResultToJson(const ToolResult& r) {
    Json out = Json::object();
    Json content = Json::array();
    for (const auto& c : r.content) {
        // MCP 客户端脚本经常直接解析 content.text：统一给结构化 JSON（与 structuredContent 相同），
        // 避免出现「已受理: run_xxx」这种纯文本、脚本按 JSON 解析失败
        if (c.getStr("type") == "text" && r.structured.type == Json::Object && !r.structured.obj.empty()) {
            Json t = Json::object();
            t.set("type", Json::string("text"));
            t.set("text", Json::string(r.structured.dump()));
            content.push(t);
        } else {
            content.push(c);
        }
    }
    out.set("content", content);
    out.set("structuredContent", r.structured);
    out.set("isError", Json::boolean(r.isError));
    return out;
}

Json handleMessage(const Json& msg) {
    const std::string method = msg.getStr("method");
    const Json* idPtr = msg.get("id");
    const bool hasId = idPtr != nullptr;
    const Json id = hasId ? *idPtr : Json::null();

    if (method == "initialize") {
        Json result = Json::object();
        result.set("protocolVersion", Json::string("2024-11-05"));
        Json caps = Json::object();
        caps.set("tools", Json::object());
        result.set("capabilities", caps);
        Json info = Json::object();
        info.set("name", Json::string("AutoXBridge"));
        info.set("version", Json::string(kBridgeVersion));
        result.set("serverInfo", info);
        Json out = Json::object();
        out.set("jsonrpc", Json::string("2.0"));
        out.set("id", id);
        out.set("result", result);
        return out;
    }
    if (method == "notifications/initialized") return Json::null();
    if (!hasId) return Json::null(); // 其它 notification 不回复
    if (method == "ping") {
        Json out = Json::object();
        out.set("jsonrpc", Json::string("2.0"));
        out.set("id", id);
        out.set("result", Json::object());
        return out;
    }
    if (method == "tools/list") {
        Json out = Json::object();
        out.set("jsonrpc", Json::string("2.0"));
        out.set("id", id);
        out.set("result", toolsListJson());
        return out;
    }
    if (method == "tools/call") {
        const Json* params = msg.get("params");
        const std::string name = params ? params->getStr("name") : std::string();
        Json args = Json::object();
        if (params) {
            if (const Json* a = params->get("arguments"); a && a->type == Json::Object) args = *a;
        }
        const auto t0 = std::chrono::steady_clock::now();
        ToolResult r = name.empty() ? failResult("INVALID_ARGUMENT", "缺少工具名")
                                    : dispatchTool(name, args);
        const long long ms = (long long)std::chrono::duration_cast<std::chrono::milliseconds>(
                                 std::chrono::steady_clock::now() - t0).count();
        Json auditData = Json::object();
        auditData.set("tool", Json::string(name));
        auditData.set("ok", Json::boolean(!r.isError));
        auditData.set("elapsed_ms", Json::number((double)ms));
        auditEvent("tool_call", auditData);
        Json out = Json::object();
        out.set("jsonrpc", Json::string("2.0"));
        out.set("id", id);
        out.set("result", toolResultToJson(r));
        return out;
    }
    Json out = Json::object();
    out.set("jsonrpc", Json::string("2.0"));
    out.set("id", id);
    Json err = Json::object();
    err.set("code", Json::number(-32601));
    err.set("message", Json::string("Method not found: " + method));
    out.set("error", err);
    return out;
}

void sendJson(const Json& msg) {
    std::string line = msg.dump();
    std::cout << line << "\n" << std::flush;
}

} // namespace

int main() {
    SetProcessDpiAwarenessContext(DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2);
    SetConsoleOutputCP(CP_UTF8);
    SetConsoleCP(CP_UTF8);

    HANDLE instance = CreateMutexW(nullptr, TRUE, L"Global\\AutoXBridgeSingleton");
    if (instance && GetLastError() == ERROR_ALREADY_EXISTS) {
        std::fprintf(stderr, "AutoXBridge 已在运行（单实例）\n");
        return 1;
    }
    loadConfig();
    loadRunsOnStart();
    g_dispatcher = std::thread(dispatcherMain);
    logLine("AutoXBridge " + std::string(kBridgeVersion) + " 已启动（stdio MCP）");

    std::string line;
    while (std::getline(std::cin, line)) {
        if (line.empty()) continue;
        std::string perr;
        Json msg = Json::parse(line, &perr);
        if (!perr.empty()) {
            Json out = Json::object();
            out.set("jsonrpc", Json::string("2.0"));
            out.set("id", Json::null());
            Json err = Json::object();
            err.set("code", Json::number(-32700));
            err.set("message", Json::string("Parse error: " + perr));
            out.set("error", err);
            sendJson(out);
            continue;
        }
        const Json reply = handleMessage(msg);
        if (reply.type != Json::Null) sendJson(reply);
    }
    logLine("stdin 关闭，AutoXBridge 退出");
    {
        std::lock_guard<std::mutex> lk(g_mu);
        g_dispatcherStop = true;
    }
    g_qcv.notify_all();
    // P1-7：有界等待调度线程退出（10 秒）；仍在收尾则 detach，避免关闭无限阻塞
    //（引擎进程继续持锁到自身结束，不会因 Bridge 退出而提前释放）。
    if (g_dispatcher.joinable()) {
        bool done = false;
        {
            std::unique_lock<std::mutex> lk(g_mu);
            done = g_qcv.wait_for(lk, std::chrono::seconds(10), [] { return g_dispatcherDone; });
        }
        if (done) {
            g_dispatcher.join();
        } else {
            // C2：超时后不能 detach（后台线程仍会访问全局对象，进程退出时与析构并发）。
            // 改为终止运行中的引擎进程，让 runOne 尽快收尾，然后同步 join（有界）。
            logLine("警告：关闭等待超时（任务仍在收尾），终止运行中的引擎进程后等待收尾");
            std::vector<unsigned long> pids;
            {
                std::lock_guard<std::mutex> lk(g_mu);
                for (auto& kv : g_runs) {
                    if (kv.second->status == "running") {
                        const unsigned long p = kv.second->pid.load();
                        if (p) pids.push_back(p);
                    }
                }
            }
            for (unsigned long p : pids) {
                HANDLE h = OpenProcess(PROCESS_TERMINATE, FALSE, p);
                if (h) { TerminateProcess(h, 1); CloseHandle(h); }
            }
            if (g_dispatcher.joinable()) g_dispatcher.join();
        }
    }
    if (instance) CloseHandle(instance);
    return 0;
}
