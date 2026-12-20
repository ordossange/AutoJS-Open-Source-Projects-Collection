#include "vision/TextFinder.h"
#include "vision/ImageFinder.h"
#include "input/Mouse.h"
#include "core/Config.h"
#include "core/Logger.h"
#include <Windows.h>
#include <shellapi.h>
#include <tlhelp32.h>
#include <opencv2/opencv.hpp>
#include <chrono>
#include <thread>
#include <vector>
#include <algorithm>
#include <cctype>
#include <cfloat>
#include <regex>
#include <optional>
#include <utility>
#include <mutex>

#include <winrt/base.h>
#include <winrt/Windows.Foundation.h>
#include <winrt/Windows.Foundation.Collections.h>
#include <winrt/Windows.Globalization.h>
#include <winrt/Windows.Graphics.Imaging.h>
#include <winrt/Windows.Media.Ocr.h>
#include <winrt/Windows.Storage.Streams.h>
#include <winrt/Windows.Security.Cryptography.h>
#include <winrt/Windows.Data.Json.h>
#include <winrt/Windows.Web.Http.h>
#include <winrt/Windows.Web.Http.Headers.h>

using namespace winrt;
using namespace winrt::Windows::Foundation;
using namespace winrt::Windows::Globalization;
using namespace winrt::Windows::Graphics::Imaging;
using namespace winrt::Windows::Media::Ocr;
using namespace winrt::Windows::Storage::Streams;
using namespace winrt::Windows::Security::Cryptography;
using namespace winrt::Windows::Data::Json;
using namespace winrt::Windows::Web::Http;
using namespace winrt::Windows::Web::Http::Headers;

namespace ax {

// ---------------- 小工具 ----------------

// 归一化：忽略大小写与空白（OCR 结果常带空格/大小写差异）
static std::string normalize(const std::string& s) {
    std::string out;
    out.reserve(s.size());
    for (unsigned char c : s) {
        if (std::isspace(c)) continue;
        out += (char)std::tolower(c);
    }
    return out;
}

// 编辑距离（相似度用）
static int levenshtein(const std::string& a, const std::string& b) {
    size_t n = a.size(), m = b.size();
    std::vector<int> prev(m + 1), cur(m + 1);
    for (size_t j = 0; j <= m; ++j) prev[j] = (int)j;
    for (size_t i = 1; i <= n; ++i) {
        cur[0] = (int)i;
        for (size_t j = 1; j <= m; ++j) {
            int cost = (a[i - 1] == b[j - 1]) ? 0 : 1;
            cur[j] = (std::min)({ prev[j] + 1, cur[j - 1] + 1, prev[j - 1] + cost });
        }
        prev.swap(cur);
    }
    return prev[m];
}

// ---------------- 公共辅助（多引擎共用） ----------------

static void initWinrtApartment() {
    // 审计修复：COM/WinRT 公寓是 per-thread 状态，原进程级 std::call_once 会让 UI 第二次运行时
    // 的新线程未初始化（WinRT 调用抛 CO_E_NOTINITIALIZED）；改为 thread_local 一次性初始化
    static thread_local bool s_inited = false;
    if (s_inited) return;
    s_inited = true; // 先置位：即使因已按其它模型初始化而抛异常，也避免每次调用重复抛
    try {
        init_apartment(apartment_type::multi_threaded);
    } catch (...) {
        // RPC_E_CHANGED_MODE 等：线程已有公寓，继续尝试 WinRT 调用（多数 API 仍可用）
        g_log.warn("文本识别: 当前线程 COM 公寓初始化异常，继续尝试 WinRT 调用");
    }
}

// 审计修复：UWP 的 Windows.Web.Http.HttpClient 没有 Timeout 属性（不同于 .NET），
// 用轮询异步状态实现超时等待，同时响应停止热键，避免 Umi 服务卡死时脚本与停止键一起卡住
template <typename TAsync>
static bool waitAsyncTimeout(TAsync op, std::chrono::milliseconds timeout) {
    auto deadline = std::chrono::steady_clock::now() + timeout;
    while (op.Status() == AsyncStatus::Started) {
        if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
            g_cfg.stop = true;
            try { op.Cancel(); } catch (...) {}
            return false;
        }
        if (std::chrono::steady_clock::now() >= deadline) {
            try { op.Cancel(); } catch (...) {}
            return false;
        }
        std::this_thread::sleep_for(std::chrono::milliseconds(20));
    }
    return true;
}

// 本文件私有类型：必须放匿名命名空间，避免与其他 TU 的同名类型发生 ODR 冲突
// （历史教训：曾与 ImageFinder.cpp 的 Match 撞名导致 vector 模板被链接器折叠、崩溃）
namespace {
struct Hit { std::string text; float x, y, w, h; bool isWord; };

struct Match { Point center; ScreenRect rect; std::string text; double score; bool isWord; int queryIdx = 0; };

// 审计修复：查询预处理结果（归一化文本 + 预编译正则），在轮询循环外构造一次复用
struct PreparedQuery {
    std::string norm;              // 归一化查询（Equals/Contains 模式）
    std::optional<std::regex> re;  // 预编译正则（Regex 模式；无效时为空）
};
} // namespace

// 多目标拆分：| 分隔（如 目标A|目标B|目标C）；空段跳过，首尾空白去掉
static std::vector<std::string> splitQueries(const std::string& q) {
    std::vector<std::string> out;
    std::string cur;
    auto flush = [&]() {
        size_t a = cur.find_first_not_of(" \t");
        if (a != std::string::npos) {
            size_t b = cur.find_last_not_of(" \t");
            out.push_back(cur.substr(a, b - a + 1));
        }
        cur.clear();
    };
    for (char c : q) {
        if (c == '|') flush();
        else cur += c;
    }
    flush();
    return out;
}

// 识别命中后的执行方案动作（与图片识别共用一套）
static void applyRecogAction(RecogAction a, const Point& pos) {
    switch (a) {
    case RecogAction::LeftClick:  Mouse::click(MouseButton::Left,  &pos); break;
    case RecogAction::RightClick: Mouse::click(MouseButton::Right, &pos); break;
    case RecogAction::LeftDouble: Mouse::doubleClick(MouseButton::Left, &pos); break;
    case RecogAction::LeftDown:   Mouse::moveTo(pos); Mouse::down(MouseButton::Left);  break;
    case RecogAction::RightDown:  Mouse::moveTo(pos); Mouse::down(MouseButton::Right); break;
    case RecogAction::MoveOnly:   Mouse::moveTo(pos); break;
    case RecogAction::Nothing:    break;
    }
}

// 从已打分命中里选目标：词级优先 -> 按方向排序 -> 取第 N 个；命中返回选中的序号（1 起）
static bool pickMatch(const std::vector<Match>& in, const TextFinder::Options& opt,
                      TextFeed& feed, int& pickedIndex, bool& pickedWord) {
    std::vector<Match> matches = in;
    bool anyWord = std::any_of(matches.begin(), matches.end(),
                               [](const Match& m) { return m.isWord; });
    if (anyWord) {
        // 存在词级命中时丢弃行级命中，避免同一目标重复计数
        matches.erase(std::remove_if(matches.begin(), matches.end(),
                                     [](const Match& m) { return !m.isWord; }),
                      matches.end());
    }
    std::sort(matches.begin(), matches.end(), [&](const Match& a, const Match& b) {
        switch (opt.direction) {
        case ScanDirection::Down:  return a.center.y > b.center.y;
        case ScanDirection::Left:  return a.center.x < b.center.x;
        case ScanDirection::Right: return a.center.x > b.center.x;
        default:                   return a.center.y < b.center.y; // Up
        }
    });
    int idx = opt.pickIndex - 1;
    if (idx >= (int)matches.size()) idx = (int)matches.size() - 1;
    if (idx < 0) idx = 0;

    const Match& m = matches[idx];
    feed.found = true;
    feed.pos   = m.center;
    feed.rect  = m.rect;
    feed.text  = m.text;
    feed.score = m.score;
    feed.count = (int)matches.size();
    feed.hit_index = m.queryIdx; // 命中的是第几个目标（0 起）
    pickedIndex = idx + 1;
    pickedWord  = m.isWord;
    return true;
}

// 审计修复：查询预处理（normalize / 正则编译）只做一次，原实现每轮每个查询都重新做
static std::vector<PreparedQuery> prepareQueries(const std::vector<std::string>& queries,
                                                 TextQueryMode mode) {
    std::vector<PreparedQuery> out;
    out.reserve(queries.size());
    for (const auto& q : queries) {
        PreparedQuery p;
        if (mode == TextQueryMode::Equals || mode == TextQueryMode::Contains) {
            p.norm = normalize(q);
        } else { // Regex（未知枚举值也按正则处理，与原 matchScore 的 else 分支一致）
            try {
                p.re.emplace(q);
            } catch (...) {
                g_log.warn("文本识别: 正则表达式无效 \"" + q + "\"，该目标不会命中");
            }
        }
        out.push_back(std::move(p));
    }
    return out;
}

// 对一段文本按查询集打分（0~1），返回最高分与命中的查询序号；
// 审计修复：文本只 normalize 一次（原实现每个查询都重新 normalize）
static void scoreText(const std::vector<PreparedQuery>& queries, TextQueryMode mode,
                      const std::string& text, double& best, int& bestIdx) {
    best = 0.0;
    bestIdx = 0;
    if (queries.empty()) return;
    if (mode == TextQueryMode::Equals || mode == TextQueryMode::Contains) {
        std::string t = normalize(text);
        for (size_t i = 0; i < queries.size(); ++i) {
            const std::string& q = queries[i].norm;
            double s = 0.0;
            if (mode == TextQueryMode::Contains) {
                s = (t.find(q) != std::string::npos) ? 1.0 : 0.0;
            } else if (q == t) { // Equals：归一化后完全相同
                s = 1.0;
            } else if (!q.empty() && !t.empty()) {
                double d = (double)levenshtein(q, t);
                s = 1.0 - d / (double)(std::max)(q.size(), t.size());
            }
            if (s > best) { best = s; bestIdx = (int)i; }
        }
        return;
    }
    // Regex（未知枚举值也按正则处理，与原 matchScore 的 else 分支一致）
    for (size_t i = 0; i < queries.size(); ++i) {
        if (!queries[i].re) continue;
        if (std::regex_search(text, *queries[i].re)) {
            best = 1.0;
            bestIdx = (int)i;
            return;
        }
    }
}

// 对一批 Hit 打分（阈值过滤），坐标已是屏幕坐标；多目标时取最高分并记录命中的目标序号
static void scoreHits(const std::vector<PreparedQuery>& queries, TextQueryMode mode,
                      double threshold, const std::vector<Hit>& hits,
                      std::vector<Match>& out) {
    for (const auto& h : hits) {
        double best;
        int bestIdx;
        scoreText(queries, mode, h.text, best, bestIdx);
        if (best + 1e-9 < threshold) continue;
        out.push_back({
            { (int)(h.x + h.w / 2), (int)(h.y + h.h / 2) },
            { (int)h.x, (int)h.y, (int)h.w, (int)h.h },
            h.text, best, h.isWord, bestIdx });
    }
}

// cv::Mat(BGR) -> SoftwareBitmap(Bgra8)（PNG 内存编码再解码）
static SoftwareBitmap matToSoftwareBitmap(const cv::Mat& bgr) {
    // 审计修复：StoreAsync 等 WinRT 调用原来在 try 之外，异常会冒泡到无捕获的执行线程
    try {
        std::vector<uchar> buf;
        if (!cv::imencode(".png", bgr, buf)) return nullptr;
        InMemoryRandomAccessStream stream;
        DataWriter writer(stream);
        writer.WriteBytes(array_view<const uint8_t>(buf.data(), buf.data() + buf.size()));
        writer.StoreAsync().get();
        stream.Seek(0);
        BitmapDecoder decoder = BitmapDecoder::CreateAsync(stream).get();
        return decoder.GetSoftwareBitmapAsync(BitmapPixelFormat::Bgra8,
                                              BitmapAlphaMode::Premultiplied).get();
    } catch (...) {
        g_log.error("文本识别: 截图转换为 WinRT 位图异常");
        return nullptr;
    }
}

// 按语言创建 OCR 引擎；失败回退系统默认语言
static OcrEngine createEngine(const std::string& lang) {
    std::string code = lang;
    if (code == "0") code = "zh-Hans";
    else if (code == "1") code = "zh-Hant";
    else if (code == "2") code = "en-US";

    // 审计修复：引擎创建全部纳入 try/catch，失败返回 nullptr 而不是抛异常
    try {
        if (code.empty())
            return OcrEngine::TryCreateFromUserProfileLanguages();
        if (OcrEngine e = OcrEngine::TryCreateFromLanguage(Language(to_hstring(code))))
            return e;
    } catch (...) {
        // 语言代码无效等：落到下面的系统默认语言
    }
    g_log.warn("文本识别: 系统未安装 OCR 语言 \"" + code + "\"，回退系统默认语言");
    try {
        return OcrEngine::TryCreateFromUserProfileLanguages();
    } catch (...) {
        g_log.error("文本识别: 创建 OCR 引擎异常（系统默认语言也失败）");
        return nullptr;
    }
}

// ---------------- 图像模型分发 ----------------

// 主入口：按全局配置 text_model 分发到本地引擎
// 思维导图枚举「文本图像模型（默认 0 Umi-OCR 本地）」：0=Umi-OCR 1=Win-OCR（也兼容名称字符串）
TextFeed TextFinder::find(const std::string& query, const Options& opt) {
    std::string model = g_cfg.text_model;
    std::transform(model.begin(), model.end(), model.begin(),
                   [](unsigned char c) { return (char)std::tolower(c); });
    if (model == "1" || model == "ocr" || model == "ocr引擎"
        || model == "win-ocr" || model == "windowsocr")
        return findViaOcr(query, opt);
    // 默认（空/0/未知）一律走 Umi-OCR（思维导图默认 0 = Umi-OCR 本地）
    if (!model.empty() && model != "0" && model != "umi-ocr" && model != "umiocr"
        && model != "umi" && model != "uin-ocr" && model != "paddle" && model != "paddleocr")
        g_log.warn("文本识别: 未知图像模型 \"" + g_cfg.text_model + "\"，按默认 Umi-OCR 处理");
    return findViaUmiOcr(query, opt);
}

// ---------------- Umi-OCR（本地 HTTP 服务，PaddleOCR 引擎） ----------------
// 官方文档: https://github.com/hiroi-sora/Umi-OCR（v2.1.5）
// 端点 POST http://127.0.0.1:1224/api/ocr，body: {"base64":"无前缀", "options":{...}}
// 响应: {"code":100 成功/101 无文本/其余失败, "data":[{"text","score","box":[[左上],[右上],[右下],[左下]],"end"}]}

// 在 exe 目录及其上级目录（最多 3 层）查找 Umi-OCR_Paddle\Umi-OCR.exe
static std::wstring locateUmiExe() {
    std::wstring dir = utf8ToWstring(exeDir());
    for (int i = 0; i <= 3; ++i) {
        std::wstring p = dir + L"\\Umi-OCR_Paddle\\Umi-OCR.exe";
        if (GetFileAttributesW(p.c_str()) != INVALID_FILE_ATTRIBUTES)
            return p;
        auto pos = dir.find_last_of(L"\\/");
        if (pos == std::wstring::npos) break;
        dir = dir.substr(0, pos);
    }
    return L"";
}

// 本次运行最多自动启动一次 Umi-OCR（避免反复拉起）
static bool s_triedUmiStart = false;
// 由本程序启动的 Umi-OCR 进程 PID（0 = 未由本程序启动）
static DWORD s_umiPid = 0;

static bool startUmiService(); // 定义在下方

// 当前配置是否为 Umi-OCR 引擎（思维导图枚举 0 = Umi-OCR 本地）
bool TextFinder::isUmiEngine() {
    std::string model = g_cfg.text_model;
    std::transform(model.begin(), model.end(), model.begin(),
                   [](unsigned char c) { return (char)std::tolower(c); });
    return model.empty() || model == "0" || model == "umi-ocr" || model == "umiocr"
        || model == "umi" || model == "uin-ocr" || model == "paddle" || model == "paddleocr";
}

// 若配置为 Umi-OCR：确保引擎已启动（静默后台，不弹桌面）
void TextFinder::ensureUmiEngine() {
    if (!isUmiEngine()) return;
    if (s_umiPid != 0) return; // 已由本程序启动
    // 已在运行（用户手动开的）则无需再启动
    HANDLE snap = CreateToolhelp32Snapshot(TH32CS_SNAPPROCESS, 0);
    if (snap != INVALID_HANDLE_VALUE) {
        PROCESSENTRY32W pe{ sizeof(pe) };
        if (Process32FirstW(snap, &pe)) {
            do {
                if (_wcsicmp(pe.szExeFile, L"Umi-OCR.exe") == 0) {
                    CloseHandle(snap);
                    return;
                }
            } while (Process32NextW(snap, &pe));
        }
        CloseHandle(snap);
    }
    startUmiService();
}

// 自动启动 Umi-OCR 并等待 HTTP 服务就绪；成功返回 true
static bool startUmiService() {
    // 审计修复：本函数会调用 WinRT HTTP；ensureUmiEngine 路径不经过 find，需在此确保公寓已初始化
    initWinrtApartment();
    if (s_triedUmiStart) return false;
    s_triedUmiStart = true;
    std::wstring exe = locateUmiExe();
    if (exe.empty()) {
        g_log.warn("文本识别: 未找到 Umi-OCR（需 Umi-OCR_Paddle 目录位于 exe 同级或上级），本次回退 Win-OCR");
        return false;
    }
    g_log.info("文本识别: 自动启动 Umi-OCR（" + wstringToUtf8(exe) + "）...");
    // 启动时请求隐藏窗口（部分应用遵循）；即使不遵循，下面也会最小化一次
    STARTUPINFOW si{ sizeof(si) };
    si.dwFlags = STARTF_USESHOWWINDOW;
    si.wShowWindow = SW_HIDE;
    PROCESS_INFORMATION pi{};
    // 审计修复：lpCurrentDirectory 指定为 Umi exe 所在目录，避免其按相对路径找不到 models/ 配置
    std::wstring workDir;
    {
        auto pos = exe.find_last_of(L"\\/");
        if (pos != std::wstring::npos) workDir = exe.substr(0, pos);
    }
    if (!CreateProcessW(exe.c_str(), nullptr, nullptr, nullptr, FALSE,
                        0, nullptr, workDir.empty() ? nullptr : workDir.c_str(), &si, &pi)) {
        g_log.warn("文本识别: 启动 Umi-OCR 失败（" + winErrText(GetLastError()) + "），本次回退 Win-OCR");
        return false;
    }
    CloseHandle(pi.hThread);
    CloseHandle(pi.hProcess);
    s_umiPid = pi.dwProcessId;

    bool minimized = false;
    // P2-3：绝对截止 20 秒（原实现 20 轮 ×（约 1 秒等待 + 最多 2 秒探测），慢探测接近 60 秒）
    const auto deadline = std::chrono::steady_clock::now() + std::chrono::seconds(20);
    while (std::chrono::steady_clock::now() < deadline) {
        // 审计修复：1 秒等待拆成 50ms 分片，期间响应停止热键（原实现最多要等 20 秒）
        for (int k = 0; k < 20; ++k) {
            if (std::chrono::steady_clock::now() >= deadline) break;
            if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
                g_cfg.stop = true;
                g_log.warn("文本识别: 等待 Umi-OCR 启动期间检测到停止热键");
                return false;
            }
            std::this_thread::sleep_for(std::chrono::milliseconds(50));
        }
        if (std::chrono::steady_clock::now() >= deadline) break;
        // 窗口出现后最小化一次（收进任务栏，不弹桌面；用户手动还原后不再干预）
        if (!minimized) {
            struct Ctx { DWORD pid; HWND hwnd; } ctx{ s_umiPid, nullptr };
            EnumWindows([](HWND h, LPARAM lp) -> BOOL {
                auto* c = (Ctx*)lp;
                DWORD pid = 0;
                GetWindowThreadProcessId(h, &pid);
                if (pid == c->pid && IsWindowVisible(h)) { c->hwnd = h; return FALSE; }
                return TRUE;
            }, (LPARAM)&ctx);
            if (ctx.hwnd) {
                ShowWindow(ctx.hwnd, SW_MINIMIZE);
                minimized = true;
            }
        }
        try {
            HttpRequestMessage g;
            g.Method(HttpMethod::Get());
            g.RequestUri(Uri(L"http://127.0.0.1:1224/api/ocr/get_options"));
            HttpClient c;
            // 审计修复：就绪探测超时取「2 秒」与「本行剩余预算」的较小值，保证总等待不超过 20 秒
            auto remain = std::chrono::duration_cast<std::chrono::milliseconds>(
                              deadline - std::chrono::steady_clock::now()).count();
            if (remain <= 0) break;
            if (std::chrono::steady_clock::now() >= deadline) break;
            const int probeMs = (int)(remain < 2000 ? remain : 2000);
            auto probe = c.SendRequestAsync(g);
            if (waitAsyncTimeout(probe, std::chrono::milliseconds(probeMs))
                && std::chrono::steady_clock::now() < deadline // P2-3：超时后不接受迟到结果
                && probe.Status() == AsyncStatus::Completed
                && probe.GetResults().StatusCode() == HttpStatusCode::Ok) {
                g_log.info("文本识别: Umi-OCR 服务已就绪");
                return true;
            }
        } catch (...) {}
    }
    g_log.warn("文本识别: Umi-OCR 启动后服务未就绪（20 秒），本次回退 Win-OCR");
    return false;
}

// 程序退出时调用（思维导图流程：若配置是 Umi-OCR 引擎，先退出引擎）
void TextFinder::shutdownUmiIfNeeded() {
    if (!g_cfg.text_closeOCR) return;   // 配置「运行结束自动关闭Umi」= FALSE 则保留
    if (!isUmiEngine()) return;         // 配置不是 Umi 引擎时不碰用户可能自用的 Umi

    // 审计修复：只关闭本程序启动的 Umi（s_umiPid）；用户手动开的实例不再按进程名强杀
    DWORD pid = s_umiPid;
    if (pid == 0) return;

    // 先发 WM_CLOSE（优雅退出，含隐藏窗口），最多等 5 秒，仍存活则强制结束
    struct Ctx { DWORD pid; HWND hwnd; } ctx{ pid, nullptr };
    EnumWindows([](HWND h, LPARAM lp) -> BOOL {
        auto* c = (Ctx*)lp;
        DWORD wpid = 0;
        GetWindowThreadProcessId(h, &wpid);
        if (wpid == c->pid) { c->hwnd = h; return FALSE; }
        return TRUE;
    }, (LPARAM)&ctx);
    if (ctx.hwnd) PostMessageW(ctx.hwnd, WM_CLOSE, 0, 0);

    for (int i = 0; i < 50; ++i) {
        std::this_thread::sleep_for(std::chrono::milliseconds(100));
        HANDLE ph = OpenProcess(PROCESS_QUERY_LIMITED_INFORMATION, FALSE, pid);
        if (!ph) {
            // 审计修复：权限不足（如 Umi 以管理员运行）不能当作"已退出"；只有明确的
            // "进程不存在"才结束等待，否则继续等到超时后强制结束
            DWORD err = GetLastError();
            if (err == ERROR_INVALID_PARAMETER || err == ERROR_NOT_FOUND) {
                g_log.info("文本识别: 已退出 Umi-OCR 引擎");
                s_umiPid = 0;
                s_triedUmiStart = false;
                return;
            }
            continue;
        }
        CloseHandle(ph);
    }
    HANDLE ph = OpenProcess(PROCESS_TERMINATE, FALSE, pid);
    if (ph) {
        TerminateProcess(ph, 0);
        CloseHandle(ph);
        g_log.warn("文本识别: Umi-OCR 未响应关闭，已强制结束");
    } else {
        g_log.warn("文本识别: 关闭 Umi-OCR 失败（" + winErrText(GetLastError()) + "）");
    }
    s_umiPid = 0;
    // 复位启动标记：同进程下一次运行可再次自动启动 Umi（防止二次运行静默回退 Win-OCR）
    s_triedUmiStart = false;
}

TextFeed TextFinder::findViaUmiOcr(const std::string& query, const Options& opt) {
    initWinrtApartment();

    TextFeed feed;
    double threshold = opt.threshold >= 0.0 ? opt.threshold : g_cfg.text_defaultconfidence;
    double timeout   = opt.timeout   >= 0.0 ? opt.timeout   : g_cfg.text_timeout;
    double poll      = opt.pollInterval >= 0.0 ? opt.pollInterval : g_cfg.text_pollinginterval;
    // 审计修复：逐行参数来自表格，0/负值会忙循环或立即超时；统一 clamp 并 warn
    if (timeout < 0.1) {
        g_log.warn("文本识别: 查找超时 " + std::to_string(timeout) + " 秒过小，按 0.1 秒处理");
        timeout = 0.1;
    }
    if (poll < 0.05) {
        g_log.warn("文本识别: 轮询间隔 " + std::to_string(poll) + " 秒过小，按 0.05 秒处理");
        poll = 0.05;
    }
    // 审计修复：截图区域可能回退全屏，偏移量取实际截图区域，避免识别坐标错位
    ScreenRect capRect = ImageFinder::resolveCaptureRect(opt.region);
    int offsetX = capRect.x, offsetY = capRect.y;

    // 语言映射到 Umi-OCR PaddleOCR 模型配置（zh-Hans 默认 / cht / en）
    std::string lang = opt.language;
    std::transform(lang.begin(), lang.end(), lang.begin(),
                   [](unsigned char c) { return (char)std::tolower(c); });
    std::string modelCfg = "models/config_chinese.txt";
    if (lang == "1" || lang == "zh-hant" || lang == "zh-tw")
        modelCfg = "models/config_chinese_cht.txt";
    else if (lang == "2" || lang == "en" || lang == "en-us")
        modelCfg = "models/config_en.txt";

    // 文本处理方案枚举 -> Umi tbpu.parser
    int scheme = opt.processScheme >= 0 ? opt.processScheme : g_cfg.text_process_scheme;
    static const char* kParsers[] = { "multi_para", "multi_line", "multi_none", "single_para",
                                      "single_line", "single_none", "single_code", "none" };
    if (scheme < 0 || scheme > 7) scheme = 0;
    const char* parser = kParsers[scheme];
    feed.process_scheme = scheme;

    // 多目标：| 分隔多个查询词，任一命中即成功
    // 审计修复：查询预处理（normalize/正则编译）提到轮询循环外
    std::vector<PreparedQuery> queries = prepareQueries(splitQueries(query), opt.queryMode);

    auto deadline = std::chrono::steady_clock::now() + std::chrono::duration<double>(timeout);

    while (true) {
        // 轮询期间响应停止热键（ESC 等）：立即中断识别，不点击、不再等待
        if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
            g_cfg.stop = true;
            g_log.warn("文本识别: 检测到停止热键，中断查找 \"" + query + "\"");
            break;
        }
        cv::Mat screen;
        if (!ImageFinder::captureScreen(opt.region, screen)) {
            g_log.error("文本识别: 屏幕截图失败");
            break;
        }
        // PNG 无损（本地 HTTP，体积不是问题；PaddleOCR 精度更好）
        std::vector<uchar> png;
        if (!cv::imencode(".png", screen, png)) {
            g_log.error("文本识别: 截图编码失败");
            break;
        }
        // 审计修复：Base64 编码等 WinRT 调用纳入 try/catch，失败不冒泡到执行线程
        std::string b64;
        try {
            b64 = winrt::to_string(
                CryptographicBuffer::EncodeToBase64String(
                    CryptographicBuffer::CreateFromByteArray(
                        winrt::array_view<const uint8_t>(png.data(), png.data() + png.size()))));
        } catch (...) {
            g_log.error("文本识别: 截图 Base64 编码异常");
            break;
        }

        std::string body = "{\"base64\":\"" + b64
                         + "\",\"options\":{\"data.format\":\"dict\","
                           "\"ocr.language\":\"" + modelCfg + "\","
                           "\"ocr.limit_side_len\":4320,"
                           "\"tbpu.parser\":\"" + parser + "\"}}";

        hstring respText;
        try {
            HttpStringContent content(utf8ToWstring(body), UnicodeEncoding::Utf8, L"application/json");
            HttpRequestMessage req;
            req.Method(HttpMethod::Post());
            req.RequestUri(Uri(L"http://127.0.0.1:1224/api/ocr"));
            req.Content(content);
            HttpClient client;
            // 审计修复：HTTP 请求超时 5 秒（UWP HttpClient 无 Timeout 属性，改用异步状态轮询），
            // 避免 Umi 服务卡死时同步等待默认 ~100 秒、停止热键失效
            auto httpOp = client.SendRequestAsync(req);
            if (!waitAsyncTimeout(httpOp, std::chrono::seconds(5))
                || httpOp.Status() != AsyncStatus::Completed) {
                // 保持原行为：服务未运行/请求失败时尝试自动启动 Umi-OCR 后重试本轮
                // （修复前连接失败是异常，会走这段自动启动逻辑）
                if (!g_cfg.stop && startUmiService()) continue;
                g_log.warn("文本识别: Umi-OCR 请求失败或超时，本次回退 Win-OCR");
                return findViaOcr(query, opt);
            }
            HttpResponseMessage resp = httpOp.GetResults();
            if (resp.StatusCode() != HttpStatusCode::Ok) {
                g_log.warn("文本识别: Umi-OCR HTTP 状态码 "
                           + std::to_string((int)resp.StatusCode()) + "，本次回退 Win-OCR");
                return findViaOcr(query, opt);
            }
            respText = resp.Content().ReadAsStringAsync().get();
        } catch (...) {
            // 服务未运行：尝试自动启动 Umi-OCR 后重试本轮
            if (startUmiService()) continue;
            g_log.warn("文本识别: 连接 Umi-OCR 失败（127.0.0.1:1224 服务未运行），本次回退 Win-OCR");
            return findViaOcr(query, opt);
        }

        // 解析响应：code=100 成功 / 101 无文本 / 其余失败
        std::vector<Match> matches;
        std::string allText;
        try {
            JsonObject root = JsonObject::Parse(respText);
            int code = (int)root.GetNamedNumber(L"code");
            if (code == 101) {
                g_log.debug("文本识别: Umi-OCR 本轮未识别到文字（code 101）");
            } else if (code == 100) {
                JsonArray data = root.GetNamedArray(L"data");
                for (uint32_t i = 0; i < data.Size(); ++i) {
                    JsonObject item = data.GetObjectAt(i);
                    std::string t = winrt::to_string(item.GetNamedString(L"text"));
                    std::string e = item.HasKey(L"end") ? winrt::to_string(item.GetNamedString(L"end")) : "";
                    allText += t + e;
                    // box: [[x1,y1],[x2,y2],[x3,y3],[x4,y4]]（左上、右上、右下、左下）
                    // 审计修复：box 缺失/无效时跳过该条，不再合成 (0,0) 坐标（否则会点屏幕左上角）
                    if (!item.HasKey(L"box")) {
                        g_log.debug("文本识别: Umi-OCR 条目缺少 box，跳过 \"" + t + "\"");
                        continue;
                    }
                    JsonArray box = item.GetNamedArray(L"box");
                    if (box.Size() < 3) {
                        g_log.debug("文本识别: Umi-OCR 条目 box 点数不足，跳过 \"" + t + "\"");
                        continue;
                    }
                    JsonArray tl = box.GetArrayAt(0);
                    JsonArray br = box.GetArrayAt(2);
                    double x0 = tl.GetNumberAt(0), y0 = tl.GetNumberAt(1);
                    double x1 = br.GetNumberAt(0), y1 = br.GetNumberAt(1);
                    if (x1 <= x0 || y1 <= y0) {
                        g_log.debug("文本识别: Umi-OCR 条目 box 宽高无效，跳过 \"" + t + "\"");
                        continue;
                    }
                    ScreenRect r{ (int)x0 + offsetX, (int)y0 + offsetY,
                                  (int)(x1 - x0), (int)(y1 - y0) };
                    // 审计修复：只用查询相似度 sc 过阈值，不再混用 OCR 条目置信度 s
                    double sc = 0.0;
                    int qi = 0;
                    scoreText(queries, opt.queryMode, t, sc, qi);
                    if (sc + 1e-9 < threshold) continue;
                    matches.push_back({
                        { (int)(x0 + (x1 - x0) / 2.0) + offsetX,
                          (int)(y0 + (y1 - y0) / 2.0) + offsetY },
                        r, t, sc, true, qi });
                }
            } else {
                std::string msg = root.HasKey(L"data") ? winrt::to_string(root.GetNamedString(L"data")) : "";
                g_log.warn("文本识别: Umi-OCR 返回错误 code " + std::to_string(code)
                           + (msg.empty() ? "" : "：" + msg) + "，本次回退 Win-OCR");
                return findViaOcr(query, opt);
            }
        } catch (...) {
            g_log.warn("文本识别: Umi-OCR 响应解析失败，本次回退 Win-OCR");
            return findViaOcr(query, opt);
        }

        if (!matches.empty()) {
            try {
                int pickedIndex = 1;
                bool pickedWord = true;
                pickMatch(matches, opt, feed, pickedIndex, pickedWord);
                feed.all_text = allText;
                g_log.info("文本识别: 找到 \"" + query + "\" 共 " + std::to_string(feed.count)
                           + " 个，取第 " + std::to_string(pickedIndex) + " 个 @ X"
                           + std::to_string(feed.pos.x) + "Y" + std::to_string(feed.pos.y)
                           + " 相似度 " + std::to_string(feed.score)
                           + "（Umi-OCR，命中 \"" + feed.text + "\"）");
                // 点击前再查一次停止标志
                if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
                    g_cfg.stop = true;
                    g_log.warn("文本识别: 检测到停止热键，已找到但跳过执行方案");
                    break;
                }
                applyRecogAction(opt.action, feed.pos);
                break;
            } catch (...) {
                g_log.warn("文本识别: 命中处理异常，本次回退 Win-OCR");
                return findViaOcr(query, opt);
            }
        }

        if (std::chrono::steady_clock::now() >= deadline) {
            g_log.warn("文本识别: 超时 " + std::to_string(timeout)
                       + " 秒未找到 \"" + query + "\"");
            break;
        }
        // 睡眠拆成小片，随时响应停止热键/超时
        double rest = poll;
        while (rest > 0.0 && !g_cfg.stop && std::chrono::steady_clock::now() < deadline) {
            double step = (std::min)(rest, 0.05);
            std::this_thread::sleep_for(std::chrono::duration<double>(step));
            rest -= step;
            if (GetAsyncKeyState(g_cfg.stop_hotkey) & 1) { g_cfg.stop = true; break; }
        }
    }

    g_cfg.text_feedback = feed;
    return feed;
}


// ---------------- WindowsOCR 实现 ----------------

TextFeed TextFinder::findViaOcr(const std::string& query, const Options& opt) {
    initWinrtApartment();

    TextFeed feed;
    double threshold = opt.threshold >= 0.0 ? opt.threshold : g_cfg.text_defaultconfidence;
    double timeout   = opt.timeout   >= 0.0 ? opt.timeout   : g_cfg.text_timeout;
    double poll      = opt.pollInterval >= 0.0 ? opt.pollInterval : g_cfg.text_pollinginterval;
    // 审计修复：逐行参数来自表格，0/负值会忙循环或立即超时；统一 clamp 并 warn
    if (timeout < 0.1) {
        g_log.warn("文本识别: 查找超时 " + std::to_string(timeout) + " 秒过小，按 0.1 秒处理");
        timeout = 0.1;
    }
    if (poll < 0.05) {
        g_log.warn("文本识别: 轮询间隔 " + std::to_string(poll) + " 秒过小，按 0.05 秒处理");
        poll = 0.05;
    }
    // 审计修复：截图区域可能回退全屏，偏移量取实际截图区域，避免识别坐标错位
    ScreenRect capRect = ImageFinder::resolveCaptureRect(opt.region);
    int offsetX = capRect.x, offsetY = capRect.y;

    OcrEngine engine = createEngine(opt.language);
    if (!engine) {
        g_log.error("文本识别: 系统没有可用的 OCR 引擎（请确认已安装对应语言包）");
        g_cfg.text_feedback = feed;
        return feed;
    }

    // 审计修复：查询预处理（normalize/正则编译）提到轮询循环外，热路径只做文本归一化
    std::vector<PreparedQuery> queries = prepareQueries(splitQueries(query), opt.queryMode);

    auto deadline = std::chrono::steady_clock::now() + std::chrono::duration<double>(timeout);
    std::vector<std::string> lastPollLines; // 诊断用：保留最后一轮识别到的全部行

    while (true) {
        // 轮询期间响应停止热键（ESC 等）：立即中断识别，不点击、不再等待
        if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
            g_cfg.stop = true;
            g_log.warn("文本识别: 检测到停止热键，中断查找 \"" + query + "\"");
            break;
        }
        cv::Mat screen;
        if (!ImageFinder::captureScreen(opt.region, screen)) {
            g_log.error("文本识别: 屏幕截图失败");
            break;
        }
        SoftwareBitmap bmp = matToSoftwareBitmap(screen);
        if (!bmp) {
            g_log.error("文本识别: 截图转换失败");
            break;
        }

        // 审计修复：RecognizeAsync / Lines / Words 都可能抛 WinRT 异常，全部纳入 try/catch，
        // 失败记 error 并返回空 feed（原实现 Lines() 在 try 之外，异常会冒泡到执行线程）
        OcrResult result{ nullptr };
        std::vector<Hit> hits;
        try {
            result = engine.RecognizeAsync(bmp).get();
            if (!result) {
                g_log.error("文本识别: OCR 识别返回空结果");
                break;
            }
            uint32_t n = result.Lines().Size();
            g_log.debug("文本识别: 本轮识别到 " + std::to_string(n) + " 行文字");
            lastPollLines.clear();
            for (const auto& line : result.Lines())
                lastPollLines.push_back(to_string(line.Text()));
            if (!lastPollLines.empty())
                g_log.debug("文本识别: 首行示例 [" + lastPollLines.front() + "]");

            // 收集命中：词级优先（词框更精确），词级无命中时用行级
            for (const auto& line : result.Lines()) {
                // OcrLine 没有 BoundingRect：行矩形 = 词的包围盒合并
                float lx = FLT_MAX, ly = FLT_MAX, rx = -FLT_MAX, by = -FLT_MAX;
                for (const auto& word : line.Words()) {
                    Rect wb = word.BoundingRect();
                    hits.push_back({ to_string(word.Text()), wb.X + offsetX, wb.Y + offsetY,
                                     wb.Width, wb.Height, true });
                    lx = (std::min)(lx, wb.X);
                    ly = (std::min)(ly, wb.Y);
                    rx = (std::max)(rx, wb.X + wb.Width);
                    by = (std::max)(by, wb.Y + wb.Height);
                }
                if (lx < rx && ly < by)
                    hits.push_back({ to_string(line.Text()), lx + offsetX, ly + offsetY,
                                     rx - lx, by - ly, false });
            }
        } catch (...) {
            g_log.error("文本识别: OCR 识别或结果读取异常，返回空结果");
            g_cfg.text_feedback = feed;
            return feed; // 空 feed
        }

        std::vector<Match> matches;
        scoreHits(queries, opt.queryMode, threshold, hits, matches);

        if (!matches.empty()) {
            int pickedIndex = 1;
            bool pickedWord = false;
            pickMatch(matches, opt, feed, pickedIndex, pickedWord);
            g_log.info("文本识别: 找到 \"" + query + "\" 共 " + std::to_string(feed.count)
                + " 个，取第 " + std::to_string(pickedIndex) + " 个 @ X"
                + std::to_string(feed.pos.x) + "Y" + std::to_string(feed.pos.y)
                + " 相似度 " + std::to_string(feed.score)
                + " 命中" + (pickedWord ? "词" : "行")
                + " \"" + feed.text + "\"");
            // 识别到的所有文本 = 本轮 OCR 全部行
            feed.all_text.clear();
            for (size_t i = 0; i < lastPollLines.size(); ++i) {
                if (i) feed.all_text += "\n";
                feed.all_text += lastPollLines[i];
            }
            feed.process_scheme = opt.processScheme >= 0 ? opt.processScheme : g_cfg.text_process_scheme;

            // 找到后按执行方案行动（点击前再查一次停止标志；与图片识别共用一套）
            if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
                g_cfg.stop = true;
                g_log.warn("文本识别: 检测到停止热键，已找到但跳过执行方案");
                break;
            }
            applyRecogAction(opt.action, feed.pos);
            break;
        }

        if (std::chrono::steady_clock::now() >= deadline) {
            g_log.warn("文本识别: 超时 " + std::to_string(timeout)
                       + " 秒未找到 \"" + query + "\"");
            // 诊断：把最后一轮 OCR 识别到的全部行打到日志，便于排查目标文字是否在屏幕上
            g_log.debug("文本识别: 诊断——最后一轮 OCR 共识别到 " + std::to_string(lastPollLines.size()) + " 行：");
            for (size_t i = 0; i < lastPollLines.size(); ++i)
                g_log.debug("  行" + std::to_string(i + 1) + ": [" + lastPollLines[i] + "]");
            break;
        }
        // 睡眠拆成小片，随时响应停止热键/超时
        double rest = poll;
        while (rest > 0.0 && !g_cfg.stop && std::chrono::steady_clock::now() < deadline) {
            double step = (std::min)(rest, 0.05);
            std::this_thread::sleep_for(std::chrono::duration<double>(step));
            rest -= step;
            if (GetAsyncKeyState(g_cfg.stop_hotkey) & 1) { g_cfg.stop = true; break; }
        }
    }

    g_cfg.text_feedback = feed; // 全局唯一变量，每次使用都会被覆盖
    return feed;
}

} // namespace ax
