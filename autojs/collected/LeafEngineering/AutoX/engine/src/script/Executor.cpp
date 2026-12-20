#include "script/Executor.h"
#include "script/ParamParser.h"
#include "script/FileOps.h"
#include "input/Mouse.h"
#include "input/Keyboard.h"
#include "vision/ImageFinder.h"
#include "vision/TextFinder.h"
#include "core/Config.h"
#include "core/Logger.h"
#include <Windows.h>
#include <shellapi.h>
#include <opencv2/opencv.hpp>
#include <thread>
#include <chrono>
#include <algorithm>
#include <cctype>
#include <regex>
#include <random>
#include <cstdlib>
#include <cmath>

namespace ax {

// 运行行钩子（UI 运行模式高亮用；默认无）
void (*g_rowHook)(int rowIndex) = nullptr;
// 调试控制（单步/断点暂停；UI 调试模式使用）
std::atomic<bool> g_dbgPause{ false };
std::atomic<bool> g_dbgStep{ false };

// ---------------- 基础 ----------------

// 截图后复制到系统剪贴板（CF_DIB：BITMAPINFOHEADER + 自顶向下 32 位 BGRA 像素；剪贴板被占用时重试）
static bool putImageToClipboard(const cv::Mat& bgr) {
    if (bgr.empty()) return false;
    cv::Mat bgra;
    if (bgr.channels() == 3) cv::cvtColor(bgr, bgra, cv::COLOR_BGR2BGRA);
    else if (bgr.channels() == 4) bgra = bgr.clone();
    else return false;
    const int w = bgra.cols, h = bgra.rows;
    const DWORD imgSize = (DWORD)((size_t)w * (size_t)h * 4);
    const DWORD total = (DWORD)(sizeof(BITMAPINFOHEADER) + imgSize);
    HGLOBAL hMem = GlobalAlloc(GMEM_MOVEABLE, total);
    if (!hMem) return false;
    BITMAPINFOHEADER* bih = (BITMAPINFOHEADER*)GlobalLock(hMem);
    if (!bih) { GlobalFree(hMem); return false; }
    ZeroMemory(bih, sizeof(BITMAPINFOHEADER));
    bih->biSize = sizeof(BITMAPINFOHEADER);
    bih->biWidth = w;
    bih->biHeight = -h; // 负高度 = 自顶向下，与 cv::Mat 行顺序一致
    bih->biPlanes = 1;
    bih->biBitCount = 32;
    bih->biCompression = BI_RGB;
    bih->biSizeImage = imgSize;
    CopyMemory((BYTE*)bih + sizeof(BITMAPINFOHEADER), bgra.data, imgSize);
    GlobalUnlock(hMem);
    bool opened = false;
    for (int i = 0; i < 5 && !opened; ++i) {
        opened = OpenClipboard(nullptr) != FALSE;
        if (!opened) Sleep(50);
    }
    if (!opened) { GlobalFree(hMem); return false; }
    EmptyClipboard();
    const bool ok = SetClipboardData(CF_DIB, hMem) != nullptr;
    if (!ok) GlobalFree(hMem);
    CloseClipboard();
    return ok;
}

// 正则表达式动作的反馈数据代入：把关键字替换为反馈结构体的实际值（字符串形式）
// 关键字支持：文本反馈文本/TextFeedText、文本反馈数量/TextFeedNumber、图片反馈数量/ImageFeedNumber、
//            文本反馈布尔/TextFeedbool、图片反馈布尔/ImageFeedbool、图片反馈位置/ImageFeedXY、文本反馈位置/TextFeedXY
//            文件反馈布尔/FileFindbool、文件反馈数量/FileFindNumber、文件反馈路径/FileFindPath
static std::string substituteFeedRefs(const std::string& s) {
    // 两阶段占位替换：①关键字 → 占位符（占位符不含任何关键字，不会死循环）；
    // ②占位符 → 值（代入值不再参与其它关键字替换，防止反馈文本内容互相污染）
    struct Pair { std::string key; std::string val; };
    std::vector<Pair> pairs = {
        { "图片反馈位置", "X" + std::to_string(g_cfg.image_feedback.pos.x) + "Y" + std::to_string(g_cfg.image_feedback.pos.y) },
        { "文本反馈位置", "X" + std::to_string(g_cfg.text_feedback.pos.x) + "Y" + std::to_string(g_cfg.text_feedback.pos.y) },
        { "文件反馈路径", g_cfg.File_Findback.path },
        { "文本反馈文本", g_cfg.text_feedback.text },
        { "TextFeedText", g_cfg.text_feedback.text },
        { "文本反馈数量", std::to_string(g_cfg.text_feedback.count) },
        { "图片反馈数量", std::to_string(g_cfg.image_feedback.count) },
        { "文件反馈数量", std::to_string(g_cfg.File_Findback.count) },
        { "TextFeedNumber", std::to_string(g_cfg.text_feedback.count) },
        { "ImageFeedNumber", std::to_string(g_cfg.image_feedback.count) },
        { "FileFindNumber", std::to_string(g_cfg.File_Findback.count) },
        { "文本反馈布尔", g_cfg.text_feedback.found ? "1" : "0" },
        { "图片反馈布尔", g_cfg.image_feedback.found ? "1" : "0" },
        { "文件反馈布尔", g_cfg.File_Findback.found ? "1" : "0" },
        { "TextFeedbool", g_cfg.text_feedback.found ? "1" : "0" },
        { "ImageFeedbool", g_cfg.image_feedback.found ? "1" : "0" },
        { "FileFindbool", g_cfg.File_Findback.found ? "1" : "0" },
        { "TextFeedXY", "X" + std::to_string(g_cfg.text_feedback.pos.x) + "Y" + std::to_string(g_cfg.text_feedback.pos.y) },
        { "ImageFeedXY", "X" + std::to_string(g_cfg.image_feedback.pos.x) + "Y" + std::to_string(g_cfg.image_feedback.pos.y) },
        { "FileFindPath", g_cfg.File_Findback.path },
        { "窗口状态反馈存在", g_cfg.Window_Statusback.exists ? "1" : "0" },
        { "窗口状态反馈可见", g_cfg.Window_Statusback.visible ? "1" : "0" },
        { "窗口状态反馈最小化", g_cfg.Window_Statusback.minimized ? "1" : "0" },
        { "窗口状态反馈置顶", g_cfg.Window_Statusback.topmost ? "1" : "0" },
        { "WindowStatusExists", g_cfg.Window_Statusback.exists ? "1" : "0" },
        { "WindowStatusVisible", g_cfg.Window_Statusback.visible ? "1" : "0" },
        { "WindowStatusMinimized", g_cfg.Window_Statusback.minimized ? "1" : "0" },
        { "WindowStatusTopmost", g_cfg.Window_Statusback.topmost ? "1" : "0" },
        { "窗口状态反馈窗口名", g_cfg.Window_Statusback.window },
        { "WindowStatusText", g_cfg.Window_Statusback.window },
        { "表达式结果", std::to_string(g_cfg.text_feedback.expr_number) },
        { "Expression", std::to_string(g_cfg.text_feedback.expr_number) },
        // ---- 阶段 60：补齐剩余反馈字段的关键字（供表达式/参数引用） ----
        { "图片反馈命中序号", std::to_string(g_cfg.image_feedback.hit_index) },
        { "ImageFeedIndex", std::to_string(g_cfg.image_feedback.hit_index) },
        { "文本反馈相似度", std::to_string(g_cfg.text_feedback.score) },
        { "TextFeedScore", std::to_string(g_cfg.text_feedback.score) },
        { "文本反馈命中序号", std::to_string(g_cfg.text_feedback.hit_index) },
        { "TextFeedIndex", std::to_string(g_cfg.text_feedback.hit_index) },
        { "文本反馈处理方案", std::to_string(g_cfg.text_feedback.process_scheme) },
        { "TextFeedProcess", std::to_string(g_cfg.text_feedback.process_scheme) },
        { "文本反馈全部文本", g_cfg.text_feedback.all_text },
        { "TextFeedAll", g_cfg.text_feedback.all_text },
        { "表达式文本", g_cfg.text_feedback.expr_text },
        { "ExprText", g_cfg.text_feedback.expr_text },
        { "表达式数值", std::to_string(g_cfg.text_feedback.expr_number) },
        { "ExprNumber", std::to_string(g_cfg.text_feedback.expr_number) },
        { "文件写入反馈布尔", g_cfg.File_Writeback.ok ? "1" : "0" },
        { "FileWritebool", g_cfg.File_Writeback.ok ? "1" : "0" },
        { "文件写入反馈字节数", std::to_string(g_cfg.File_Writeback.bytes) },
        { "FileWriteBytes", std::to_string(g_cfg.File_Writeback.bytes) },
        { "文件写入反馈路径", g_cfg.File_Writeback.path },
        { "FileWritePath", g_cfg.File_Writeback.path },
        { "文件读取反馈布尔", g_cfg.File_Readback.ok ? "1" : "0" },
        { "FileReadbool", g_cfg.File_Readback.ok ? "1" : "0" },
        { "文件读取反馈内容", g_cfg.File_Readback.content },
        { "FileReadContent", g_cfg.File_Readback.content },
        { "文件读取反馈行数", std::to_string(g_cfg.File_Readback.lines) },
        { "FileReadLines", std::to_string(g_cfg.File_Readback.lines) },
        { "窗口位置反馈", "X" + std::to_string(g_cfg.Window_DataPosition.x) + "Y" + std::to_string(g_cfg.Window_DataPosition.y)
                            + "W" + std::to_string(g_cfg.Window_DataPosition.w) + "H" + std::to_string(g_cfg.Window_DataPosition.h) },
        { "WindowPosition", "X" + std::to_string(g_cfg.Window_DataPosition.x) + "Y" + std::to_string(g_cfg.Window_DataPosition.y)
                            + "W" + std::to_string(g_cfg.Window_DataPosition.w) + "H" + std::to_string(g_cfg.Window_DataPosition.h) },
    };
    // 关键字按长度降序（防止"文本反馈文本"与"文本反馈数量"等共享前缀互相截断）
    std::sort(pairs.begin(), pairs.end(),
              [](const Pair& a, const Pair& b) { return a.key.size() > b.key.size(); });
    std::string out = s;
    for (size_t i = 0; i < pairs.size(); ++i) {
        std::string ph = std::string("\x01") + std::to_string(i) + "\x02";
        size_t p = 0;
        while ((p = out.find(pairs[i].key, p)) != std::string::npos) {
            out.replace(p, pairs[i].key.size(), ph);
            p += ph.size();
        }
    }
    for (size_t i = 0; i < pairs.size(); ++i) {
        std::string ph = std::string("\x01") + std::to_string(i) + "\x02";
        size_t p = 0;
        while ((p = out.find(ph, p)) != std::string::npos) {
            out.replace(p, ph.size(), pairs[i].val);
            p += pairs[i].val.size();
        }
    }
    return out;
}

// ---------- 文件读写辅助（文本写入 FileWrite / 文本读取 FileRead 共用） ----------

// 文本文件读写上限：防超大文件/异常设备导致 resize 崩溃或 32 位截断
static const long long kMaxTextFileBytes = 64LL * 1024 * 1024;

// 读整个文件（UTF-8 字节原样）；失败返回 false（不存在/被占用/权限/超限）
static bool readFileAll(const std::wstring& p, std::string& out) {
    HANDLE h = CreateFileW(p.c_str(), GENERIC_READ, FILE_SHARE_READ | FILE_SHARE_WRITE, nullptr,
                           OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return false;
    LARGE_INTEGER sz{};
    if (!GetFileSizeEx(h, &sz) || sz.QuadPart < 0 || sz.QuadPart > kMaxTextFileBytes) {
        CloseHandle(h);
        return false;
    }
    try { out.resize((size_t)sz.QuadPart); }
    catch (...) { CloseHandle(h); return false; }
    DWORD rd = 0;
    BOOL ok = (sz.QuadPart == 0) ? TRUE
                                 : ReadFile(h, &out[0], (DWORD)sz.QuadPart, &rd, nullptr);
    CloseHandle(h);
    return ok && rd == (DWORD)sz.QuadPart;
}

// 文本文件编码识别结果：仅识别带 BOM 的宽字符编码（GBK 等本地编码不做识别/转换，保持按字节处理）
enum class TextEncoding { Utf8OrAnsi, Utf16LE, Utf16BE, Utf32LE, Utf32BE };

// 审计修复：按 BOM 识别 UTF-16/32（这类文件按字节读写会破坏结构）；GBK 保持现状不做转换
static TextEncoding detectEncoding(const std::string& head) {
    auto u = [&head](size_t i) { return i < head.size() ? (unsigned char)head[i] : 0; };
    if (head.size() >= 4) {
        if (u(0) == 0xFF && u(1) == 0xFE && u(2) == 0x00 && u(3) == 0x00) return TextEncoding::Utf32LE;
        if (u(0) == 0x00 && u(1) == 0x00 && u(2) == 0xFE && u(3) == 0xFF) return TextEncoding::Utf32BE;
    }
    if (head.size() >= 2) {
        if (u(0) == 0xFF && u(1) == 0xFE) return TextEncoding::Utf16LE;
        if (u(0) == 0xFE && u(1) == 0xFF) return TextEncoding::Utf16BE;
    }
    return TextEncoding::Utf8OrAnsi;
}

static bool isWideEncoding(TextEncoding e) { return e != TextEncoding::Utf8OrAnsi; }

// 读取文件头（最多 4 字节，用于编码判断）；文件不存在/打不开返回 false
static bool readFileHead(const std::wstring& p, std::string& out) {
    HANDLE h = CreateFileW(p.c_str(), GENERIC_READ, FILE_SHARE_READ | FILE_SHARE_WRITE, nullptr,
                           OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return false;
    char buf[4]{};
    DWORD rd = 0;
    BOOL ok = ReadFile(h, buf, 4, &rd, nullptr);
    CloseHandle(h);
    if (!ok) return false;
    out.assign(buf, rd);
    return true;
}

// 覆盖写整个文件；成功返回写入字节数，失败返回 -1
static long long writeFileAll(const std::wstring& p, const std::string& data) {
    // 审计修复：先写同目录临时文件，成功后原子替换；写失败/中断时原文件保持不变
    std::wstring tmp = p + L".tmp" + std::to_wstring(GetCurrentProcessId());
    HANDLE h = CreateFileW(tmp.c_str(), GENERIC_WRITE, 0, nullptr,
                           CREATE_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return -1;
    DWORD wr = 0;
    BOOL ok = WriteFile(h, data.data(), (DWORD)data.size(), &wr, nullptr);
    DWORD err = ok ? ERROR_SUCCESS : GetLastError();
    CloseHandle(h);
    if (!ok || wr != (DWORD)data.size()) {
        DeleteFileW(tmp.c_str());
        SetLastError(err ? err : ERROR_WRITE_FAULT);
        return -1;
    }
    if (!MoveFileExW(tmp.c_str(), p.c_str(), MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH)) {
        DWORD e = GetLastError();
        DeleteFileW(tmp.c_str());
        SetLastError(e);
        return -1;
    }
    return (long long)data.size();
}

// 追加到文件末尾；成功返回写入字节数，失败返回 -1
static long long appendFileAll(const std::wstring& p, const std::string& data) {
    HANDLE h = CreateFileW(p.c_str(), GENERIC_WRITE, 0, nullptr,
                           OPEN_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return -1;
    // 审计修复：检查 SetFilePointer 返回值，失败时绝不从文件头开始写入覆盖原内容
    if (SetFilePointer(h, 0, nullptr, FILE_END) == INVALID_SET_FILE_POINTER
        && GetLastError() != NO_ERROR) {
        DWORD e = GetLastError();
        CloseHandle(h);
        SetLastError(e);
        return -1;
    }
    DWORD wr = 0;
    BOOL ok = WriteFile(h, data.data(), (DWORD)data.size(), &wr, nullptr);
    DWORD err = ok ? ERROR_SUCCESS : GetLastError();
    CloseHandle(h);
    if (!ok || wr != (DWORD)data.size()) {
        SetLastError(err ? err : ERROR_WRITE_FAULT);
        return -1;
    }
    return (long long)wr;
}

// 严格整数解析：空串返回 true（out 保持默认值）；非空必须完整消费（拒绝 "1abc" / 溢出）
static bool parseIntStrict(const std::string& s, int& out) {
    if (s.empty()) return true;
    size_t pos = 0;
    try { out = std::stoi(s, &pos); }
    catch (...) { return false; }
    return pos == s.size();
}

// 路径最后一段（文件名）是否含扩展名（目录名里的点不算）
static bool hasFileExtension(const std::string& p) {
    size_t sep = p.find_last_of("\\/");
    std::string leaf = (sep == std::string::npos) ? p : p.substr(sep + 1);
    return leaf.find('.') != std::string::npos;
}

// 按 \n 拆行（去掉 \r）；空内容 = 0 行
static std::vector<std::string> splitLines(const std::string& all) {
    std::vector<std::string> lines;
    if (all.empty()) return lines;
    size_t start = 0;
    while (start <= all.size()) {
        size_t e = all.find('\n', start);
        if (e == std::string::npos) {
            std::string s = all.substr(start);
            if (!s.empty() && s.back() == '\r') s.pop_back();
            lines.push_back(s);
            break;
        }
        std::string s = all.substr(start, e - start);
        if (!s.empty() && s.back() == '\r') s.pop_back();
        lines.push_back(s);
        start = e + 1;
        if (start == all.size()) break; // 末尾 \n 后不再多出一行
    }
    return lines;
}

// 四则运算求值（递归下降，支持 + - * / 括号 小数 一元负号；不含变量，变量由 substituteFeedRefs 先代入）
// 审计修复：增加递归深度与表达式长度上限，超限直接判失败（不再栈溢出崩溃）
namespace {
static const int kMaxEvalDepth = 256;
static const size_t kMaxExpressionBytes = 1024 * 1024; // 1MB

bool evalAddSub(const std::string& s, size_t& i, double& v, int depth);
bool evalMulDiv(const std::string& s, size_t& i, double& v, int depth);
bool evalAtom(const std::string& s, size_t& i, double& v, int depth);

bool evalAddSub(const std::string& s, size_t& i, double& v, int depth) {
    if (!evalMulDiv(s, i, v, depth)) return false;
    while (i < s.size()) {
        char op = s[i];
        if (op != '+' && op != '-') break;
        ++i;
        double r = 0.0;
        if (!evalMulDiv(s, i, r, depth)) return false;
        v = (op == '+') ? v + r : v - r;
    }
    return true;
}
bool evalMulDiv(const std::string& s, size_t& i, double& v, int depth) {
    if (!evalAtom(s, i, v, depth)) return false;
    while (i < s.size()) {
        char op = s[i];
        if (op != '*' && op != '/') break;
        ++i;
        double r = 0.0;
        if (!evalAtom(s, i, r, depth)) return false;
        if (op == '*') v *= r;
        else {
            if (r == 0.0) return false; // 除零
            v /= r;
        }
    }
    return true;
}
bool evalAtom(const std::string& s, size_t& i, double& v, int depth) {
    if (depth > kMaxEvalDepth) return false; // 嵌套过深：拒绝求值，避免栈溢出
    while (i < s.size() && std::isspace((unsigned char)s[i])) ++i;
    if (i >= s.size()) return false;
    if (s[i] == '(') {
        ++i;
        if (!evalAddSub(s, i, v, depth + 1)) return false;
        while (i < s.size() && std::isspace((unsigned char)s[i])) ++i;
        if (i >= s.size() || s[i] != ')') return false;
        ++i;
        return true;
    }
    if (s[i] == '+' || s[i] == '-') {
        bool neg = (s[i] == '-');
        ++i;
        if (!evalAtom(s, i, v, depth + 1)) return false;
        if (neg) v = -v;
        return true;
    }
    // 类型字面量：1:整数 / 2:浮点（如 2:3 = 浮点 3；仅数值上下文）
    if ((s[i] == '1' || s[i] == '2') && i + 1 < s.size() && s[i + 1] == ':') {
        i += 2;
        while (i < s.size() && std::isspace((unsigned char)s[i])) ++i;
        size_t start = i;
        bool dot = false;
        while (i < s.size() && (std::isdigit((unsigned char)s[i]) || (s[i] == '.' && !dot))) {
            if (s[i] == '.') dot = true;
            ++i;
        }
        if (i == start) return false;
        try { v = std::stod(s.substr(start, i - start)); } catch (...) { return false; }
        return true;
    }
    size_t start = i;
    bool dot = false;
    while (i < s.size() && (std::isdigit((unsigned char)s[i]) || (s[i] == '.' && !dot))) {
        if (s[i] == '.') dot = true;
        ++i;
    }
    if (i == start) return false;
    try { v = std::stod(s.substr(start, i - start)); } catch (...) { return false; }
    return true;
}
} // namespace

// 算术/比较表达式求值（含比较运算，结果数值；isCmp 返回是否为布尔比较结果）
static bool evalExpression(const std::string& s, double& v, bool& isCmp) {
    if (s.size() > kMaxExpressionBytes) return false; // 审计修复：表达式过长直接拒绝（防栈/耗时爆炸）
    size_t i = 0;
    if (!evalAddSub(s, i, v, 0)) return false;
    while (i < s.size() && std::isspace((unsigned char)s[i])) ++i;
    if (i >= s.size()) { isCmp = false; return true; }

    // 比较运算：< <= > >= == !=
    std::string cmp;
    char c1 = s[i];
    if (c1 == '<' || c1 == '>' || c1 == '=' || c1 == '!') {
        cmp += c1;
        ++i;
        if (i < s.size() && s[i] == '=') { cmp += s[i]; ++i; }
        double r = 0.0;
        if (!evalAddSub(s, i, r, 0)) return false;
        bool b = false;
        if (cmp == "<") b = v < r;
        else if (cmp == "<=") b = v <= r;
        else if (cmp == ">") b = v > r;
        else if (cmp == ">=") b = v >= r;
        else if (cmp == "==") b = v == r;
        else if (cmp == "!=") b = v != r;
        else return false;
        v = b ? 1.0 : 0.0;
        isCmp = true;
    }
    while (i < s.size() && std::isspace((unsigned char)s[i])) ++i;
    return i == s.size();
}

// 审计修复：判定 {...} 是否为内联表达式并做完整语法校验。
//   resolveInline 与 checkInlineExprPublic 共用，保证「执行」与「UI 校验」语义一致。
// 返回 0 = 不是表达式（按字面文本保留，如正则量词 \d{2,3}、字面花括号）；
//      1 = 合法表达式（可求值）；2 = 形似表达式但语法非法（err 给出原因）
static int analyzeInlineInner(const std::string& inner, int& op, std::string& expr, std::string& err) {
    size_t c = inner.find(':');
    if (c != std::string::npos) {
        std::string opStr = inner.substr(0, c);
        // 允许操作号两侧空白（兼容旧写法 { 1 : ...}）
        size_t a = opStr.find_first_not_of(" \t");
        size_t b = opStr.find_last_not_of(" \t");
        opStr = (a == std::string::npos) ? std::string() : opStr.substr(a, b - a + 1);
        // 只认单个数字操作号 0~3；{2,3}/{12:...} 等不是内联表达式，按字面文本保留
        if (opStr.size() != 1 || opStr[0] < '0' || opStr[0] > '3') return 0;
        op = opStr[0] - '0';
        expr = inner.substr(c + 1);
    } else {
        // 无操作号：仅当含算术/比较运算符或括号时按 {1:...} 处理（保持裸算术兼容）；
        // 纯数字/纯文本（如正则 {3}）一律按字面文本保留
        if (inner.find_first_of("+-*/()<>=!") == std::string::npos) return 0;
        op = 1;
        expr = inner;
    }
    if (expr.size() > kMaxExpressionBytes) { err = "内联表达式过长（上限 1MB）"; return 2; }
    if (op == 0) {
        try { std::regex re(expr); }
        catch (...) { err = "内联正则模式无效 \"" + expr + "\""; return 2; }
    } else if (op == 1) {
        std::string text = substituteFeedRefs(expr);
        double v = 0.0;
        bool isCmp = false;
        if (!evalExpression(text, v, isCmp)) { err = "内联算术表达式无效 \"" + expr + "\""; return 2; }
    } else if (op == 3) {
        std::string text = substituteFeedRefs(expr);
        size_t tilde = text.find('~');
        if (tilde == std::string::npos || text.find('~', tilde + 1) != std::string::npos) {
            err = "随机数表达式必须恰好一个 ~ 分隔（格式 {3:下限~上限}）\"" + expr + "\"";
            return 2;
        }
        auto parseFullNum = [](const std::string& t, double& v) -> bool {
            if (t.empty()) return false;
            char* end = nullptr;
            v = std::strtod(t.c_str(), &end);
            if (end == t.c_str() || *end != '\0') return false;
            if (std::isnan(v) || std::isinf(v)) return false;
            return true;
        };
        double lo = 0.0, hi = 0.0;
        if (!parseFullNum(text.substr(0, tilde), lo) || !parseFullNum(text.substr(tilde + 1), hi)) {
            err = "随机数上下限不是完整数字 \"" + expr + "\"";
            return 2;
        }
        if (lo > hi) { err = "随机数下限大于上限 \"" + expr + "\""; return 2; }
    }
    // op == 2（字符串拼接）：任意文本合法
    return 1;
}

// 审计修复：只在表达式的每个参数段开头剥离一次类型字面量 1:/2:（且后面必须是数字），
// 不扫描代入后的反馈文本（避免 "12:30"/反馈内容被误删），也不再对整串任意位置 erase
static std::string stripTypePrefix(const std::string& s) {
    char div = g_cfg.division ? g_cfg.division : '_';
    std::string out;
    size_t start = 0;
    while (true) {
        size_t e = s.find(div, start);
        std::string seg = s.substr(start, e == std::string::npos ? std::string::npos : e - start);
        if (seg.size() >= 3 && (seg[0] == '1' || seg[0] == '2') && seg[1] == ':'
            && std::isdigit((unsigned char)seg[2]))
            seg = seg.substr(2);
        out += seg;
        if (e == std::string::npos) break;
        out += div;
        start = e + 1;
    }
    return out;
}

// 内联表达式：{操作:表达式}，返回计算结果文本
//   操作 0=正则匹配提取（表达式=正则模式，被搜索文本=反馈回退链）
//        1=算术表达式求值（四则/括号/比较 < <= > >= == !=；操作数可为数字、类型字面量 1:x/2:x、反馈引用）
//        2=字符串拼接（反馈引用代入；类型字面量 1:x/2:x 去掉前缀）
//        3=随机数 {3:下限~上限}：两端整数→随机整数（闭区间含两端）；任一含小数点→随机浮点
static std::string evalInlineOne(const std::string& opStr, const std::string& expr) {
    int op = ParamParser::toInt(opStr, 1);
    if (op < 0 || op > 3) op = 1; // 非法操作号按 1（算术）处理（与手册一致）
    std::string result;
    if (op == 0) {
        std::string subject = !g_cfg.text_feedback.text.empty()
                              ? g_cfg.text_feedback.text
                              : (!g_cfg.text_feedback.all_text.empty()
                                 ? g_cfg.text_feedback.all_text
                                 : g_cfg.text_feedback.expr_text);
        try {
            std::regex re(expr);
            std::smatch m;
            if (std::regex_search(subject, m, re))
                result = m.size() > 1 ? m[1].str() : m[0].str();
        } catch (...) {
            g_log.warn("正则表达式: 内联正则模式无效 \"" + expr + "\"");
        }
    } else if (op == 1) {
        std::string text = substituteFeedRefs(expr);
        double v = 0.0;
        bool isCmp = false;
        if (evalExpression(text, v, isCmp)) {
            if (isCmp) result = (v != 0.0) ? "1" : "0";
            else if (v == (double)(long long)v) result = std::to_string((long long)v);
            else result = std::to_string(v);
        } else {
            g_log.warn("正则表达式: 内联表达式无效 \"" + expr + "\"");
            result = "0";
        }
    } else if (op == 3) {
        // 随机数：{3:下限~上限}（~ 在算术/坐标/路径中都不出现，零歧义）
        // 严格校验：恰好一个 ~、两端必须是完整数字（拒绝 "1abc" / 1~5~9 / nan / inf）。
        // 两端都不含小数点与指数 → 随机整数（闭区间含两端）；否则随机浮点。
        std::string text = substituteFeedRefs(expr);
        size_t tilde = text.find('~');
        auto parseFullNum = [](const std::string& t, double& v) -> bool {
            if (t.empty()) return false;
            char* end = nullptr;
            v = std::strtod(t.c_str(), &end);
            if (end == t.c_str() || *end != '\0') return false;
            if (std::isnan(v) || std::isinf(v)) return false;
            return true;
        };
        if (tilde == std::string::npos || text.find('~', tilde + 1) != std::string::npos) {
            g_log.warn("随机数表达式: 必须恰好一个 ~ 分隔 \"" + expr + "\"（格式 {3:下限~上限}）");
            result = "0";
        } else {
            std::string loS = text.substr(0, tilde), hiS = text.substr(tilde + 1);
            double lo = 0.0, hi = 0.0;
            if (!parseFullNum(loS, lo) || !parseFullNum(hiS, hi)) {
                g_log.warn("随机数表达式: 上下限不是完整数字 \"" + expr + "\"");
                result = "0";
            } else if (lo > hi) {
                g_log.warn("随机数表达式: 下限大于上限 \"" + expr + "\"");
                result = "0";
            } else {
                bool intBoth = loS.find('.') == std::string::npos && hiS.find('.') == std::string::npos
                            && loS.find('e') == std::string::npos && loS.find('E') == std::string::npos
                            && hiS.find('e') == std::string::npos && hiS.find('E') == std::string::npos;
                // 超出 long long 安全范围时按浮点随机（避免转换溢出 UB）
                if (intBoth && ((std::fabs(lo) > 9e15) || (std::fabs(hi) > 9e15))) intBoth = false;
                static thread_local std::mt19937_64 rng{ std::random_device{}() };
                if (intBoth) {
                    std::uniform_int_distribution<long long> d((long long)lo, (long long)hi);
                    result = std::to_string(d(rng));
                } else {
                    std::uniform_real_distribution<double> d(lo, hi);
                    result = std::to_string(d(rng));
                }
            }
        }
    } else {
        // 审计修复：类型字面量前缀只在表达式段首剥离一次（不处理代入后的反馈文本）
        result = substituteFeedRefs(stripTypePrefix(expr));
    }
    g_cfg.text_feedback.expr_text = result;
    try { g_cfg.text_feedback.expr_number = std::stod(result); }
    catch (...) { g_cfg.text_feedback.expr_number = 0.0; }
    return result;
}

// 解析参数串里的所有 {操作:表达式} 块并替换为计算结果（不允许嵌套；顺序替换，最多 16 个）
static std::string resolveInline(const std::string& s) {
    if (s.find('{') == std::string::npos) return s;
    std::string out = s;
    int guard = 0;
    size_t scan = 0;
    while ((scan = out.find('{', scan)) != std::string::npos) {
        size_t end = out.find('}', scan + 1);
        if (end == std::string::npos) {
            // 审计修复：只有「像内联表达式」的 {... 才报缺右括号；普通文本里的 { 保持原样
            int op = 1;
            std::string expr, err;
            if (analyzeInlineInner(out.substr(scan + 1), op, expr, err) != 0)
                g_log.warn("正则表达式: 内联表达式缺少右括号 }");
            break;
        }
        std::string inner = out.substr(scan + 1, end - scan - 1);
        int op = 1;
        std::string expr, err;
        int kind = analyzeInlineInner(inner, op, expr, err);
        if (kind == 0) {
            // 审计修复：不是内联表达式（如正则量词 \d{2,3}、字面花括号）→ 保留原文，绝不改写
            g_log.warn("正则表达式: {" + inner + "} 不是内联表达式，按字面文本保留");
            scan = end + 1;
            continue;
        }
        if (kind == 2) {
            // 审计修复：形似表达式但语法非法 → 保留原文并报错，不再用 "0" 顶替
            g_log.warn("正则表达式: 内联表达式 {" + inner + "} 无效（" + err + "），按字面文本保留");
            scan = end + 1;
            continue;
        }
        if (++guard > 16) {
            g_log.warn("正则表达式: 内联表达式超过 16 个，其余按字面文本保留");
            break;
        }
        std::string result = evalInlineOne(std::to_string(op), expr);
        g_log.info("正则表达式: 内联 {" + inner + "} = \"" + result + "\"");
        // 结果含参数分隔符且替换点不在引号内 → 用双引号包住，避免被拆段（如文件路径含下划线）
        if (result.find(g_cfg.division) != std::string::npos && result.find('"') == std::string::npos) {
            bool inQ = false;
            for (size_t k = 0; k < scan; ++k) if (out[k] == '"') inQ = !inQ;
            if (!inQ) result = "\"" + result + "\"";
        }
        out.replace(scan, end - scan + 1, result);
        scan += result.size();
    }
    return out;
}

// 完善：去掉源码中的里程碑编号，仅保留功能描述
// 表达式试算器：求值内联表达式文本（裸算术自动按 {1:...} 处理）
std::string evalExprPublic(const std::string& s) {
    std::string in = s;
    if (in.find('{') == std::string::npos) in = "{1:" + in + "}";
    return resolveInline(in);
}

// 内联表达式语法检查（UI 校验用）：与 resolveInline/evalInlineOne 同一套规则（共用 analyzeInlineInner），
// 只查语法、不做求值、不写反馈；返回错误描述，空 = 全部合法。
// 审计修复：非表达式花括号（正则量词/字面文本）视为合法，与运行期「保留原文」一致；孤立 } 也不再误报。
std::string checkInlineExprPublic(const std::string& s) {
    if (s.find('{') == std::string::npos) return "";
    size_t scan = 0;
    int n = 0;
    while ((scan = s.find('{', scan)) != std::string::npos) {
        size_t end = s.find('}', scan + 1);
        if (end == std::string::npos) {
            // 没找到右括号：只有像内联表达式的片段才报错，普通文本的 { 视为字面量
            int op = 1;
            std::string expr, err;
            if (analyzeInlineInner(s.substr(scan + 1), op, expr, err) != 0)
                return "内联表达式缺少右括号 }";
            break;
        }
        std::string inner = s.substr(scan + 1, end - scan - 1);
        int op = 1;
        std::string expr, err;
        int kind = analyzeInlineInner(inner, op, expr, err);
        if (kind == 0) { // 字面花括号（如正则 \d{2,3}）：不是表达式，跳过
            scan = end + 1;
            continue;
        }
        if (++n > 16) return "内联表达式超过 16 个（引擎最多处理 16 个）";
        if (s.find('{', scan + 1) < end) return "内联表达式不允许嵌套 {";
        if (kind == 2) return err;
        scan = end + 1;
    }
    return "";
}

// 反馈关键字代入（UI 试算器模拟值用）：与 {2:拼接} 同一规则，不包裹引号、不写反馈
std::string substituteRefsPublic(const std::string& s) {
    // 审计修复：类型字面量前缀只在输入串段首剥离一次（与 evalInlineOne op==2 一致）
    return substituteFeedRefs(stripTypePrefix(s));
}

int Executor::normalizeCount(const std::string& s) {
    int n = ParamParser::toInt(s, 0);
    return n > 0 ? n : 1; // 空或 <=0 按 1 次，没有无限循环
}

// 审计修复：统一的停止判定（全局 stop + 停止热键）；主循环/内联循环/延迟/调试暂停都调用，
// 保证 ESC 在任何阶段都能立即生效
static bool shouldStop() {
    if (!g_cfg.stop.load() && (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
        g_cfg.stop = true;
        g_log.warn("检测到停止热键(VK " + std::to_string(g_cfg.stop_hotkey) + ")，强行停止运行");
    }
    return g_cfg.stop.load();
}

// 审计修复：停止/结束时释放所有按下的鼠标键与键盘键，避免中途停止后按键卡住。
// P0-3：返回是否全部释放成功（失败项保留在跟踪集合中，供下次重试/标记失败）
static bool releaseAllInput() {
    const bool mouseOk = Mouse::releaseAll();
    const bool keyOk = Keyboard::releaseAll();
    return mouseOk && keyOk;
}

bool Executor::doDelay(const std::string& delayStr) {
    double sec = ParamParser::toDouble(delayStr, 0.0);
    if (sec <= 0.0) return true;
    sec /= (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
    // 审计修复：分段 sleep，期间响应停止热键/stop（原来一次 sleep 到点，ESC 无效）；
    // 返回 false = 被停止打断，调用方不得再派发该行动作
    auto deadline = std::chrono::steady_clock::now() + std::chrono::duration<double>(sec);
    while (true) {
        if (shouldStop()) return false;
        auto remain = deadline - std::chrono::steady_clock::now();
        if (remain <= std::chrono::duration<double>::zero()) return true;
        std::this_thread::sleep_for(remain > std::chrono::duration<double>(0.05)
                                        ? std::chrono::duration<double>(0.05) : remain);
    }
}

bool Executor::isActive() const {
    for (const Frame& f : m_stack) {
        if (const IfFrame* p = std::get_if<IfFrame>(&f)) {
            // if 分支激活 = 条件真；else 分支激活 = 条件假（else 被禁用时跳过 else 体）
            bool ok = p->inElse ? (!p->condition && !p->skipElse) : p->condition;
            if (!ok) return false; // 有一层不放行，整段跳过
        }
        if (const LoopFrame* l = std::get_if<LoopFrame>(&f)) {
            if (l->skipContents) return false; // loop 被禁用：整个循环段跳过
        }
    }
    return true;
}

// ---------------- 配平检查 ----------------

bool Executor::checkBalance(const std::vector<Row>& rows, std::string& err) {
    struct Open { std::string kind; int row; bool sawElse; };
    std::vector<Open> st;

    // 审计修复：建立 步骤ID→首个行号 索引并检测重复 ID（重复会让 goto / 运行起始ID 命中不确定）
    std::map<std::string, int> firstById;
    for (int i = 0; i < (int)rows.size(); ++i) {
        const std::string& id = rows[i].stepID;
        if (id.empty()) continue; // 空 ID 不参与查重
        auto ins = firstById.emplace(id, i);
        if (!ins.second) {
            err = "第 " + std::to_string(rows[i].excelRow) + " 行：步骤ID \"" + id
                  + "\" 与第 " + std::to_string(rows[ins.first->second].excelRow) + " 行重复";
            return false;
        }
    }

    // 记录每行的块深度（用于 goto 目标警告）
    std::vector<int> depth(rows.size(), 0);

    for (int i = 0; i < (int)rows.size(); ++i) {
        const std::string& c = rows[i].ctrl;
        depth[i] = (int)st.size();
        if (c.empty()) continue; // 普通动作行

        if (c == "if" || c == "loop") {
            st.push_back({ c, i, false });
        }
        else if (c == "else") {
            if (st.empty() || st.back().kind != "if") {
                err = "第 " + std::to_string(rows[i].excelRow) + " 行：else 没有配对的 if";
                return false;
            }
            if (st.back().sawElse) {
                err = "第 " + std::to_string(rows[i].excelRow) + " 行：同一个 if 出现第二个 else";
                return false;
            }
            st.back().sawElse = true;
        }
        else if (c == "end") {
            if (st.empty() || st.back().kind != "if") {
                err = "第 " + std::to_string(rows[i].excelRow) + " 行：end 没有配对的 if（或与 loop 交叉嵌套）";
                return false;
            }
            st.pop_back();
        }
        else if (c == "loopend") {
            if (st.empty() || st.back().kind != "loop") {
                err = "第 " + std::to_string(rows[i].excelRow) + " 行：loopend 没有配对的 loop（或与 if 交叉嵌套）";
                return false;
            }
            st.pop_back();
        }
        else {
            err = "第 " + std::to_string(rows[i].excelRow) + " 行：未知流程控制关键字 \"" + c + "\"";
            return false;
        }
    }

    if (!st.empty()) {
        err = "第 " + std::to_string(rows[st.back().row].excelRow) + " 行："
              + st.back().kind + " 没有对应的结束标记";
        return false;
    }

    // goto 目标检查：目标必须存在；且不要在 if/loop 块内（文档约定，给出 WARN）
    // 审计修复：复用 firstById 索引，不再对每个 goto 行全表扫描（原 O(n²)）
    for (const Row& r : rows) {
        if (r.action != "goto" && r.action != "跳转") continue;
        std::string target = r.param;
        if (target.find('{') != std::string::npos) continue; // 含内联表达式：运行期才能确定目标
        auto it = firstById.find(target);
        if (it == firstById.end()) {
            g_log.warn("第 " + std::to_string(r.excelRow) + " 行：goto 目标 \"" + target
                       + "\" 不存在（运行期会报错并继续顺序执行）");
            continue;
        }
        if (depth[it->second] > 0) {
            g_log.warn("第 " + std::to_string(r.excelRow) + " 行：goto 目标 "
                       + target + " 位于 if/loop 块内，文档约定不建议这样做");
        }
    }
    return true;
}

// ---------------- if 条件判定 ----------------

bool Executor::doJudge(const Row& row) {
    // 支持图片识别与文本识别与 if 互动
    if (row.action == "图片识别") {
        dispatch(row.action, row.param);
        return g_cfg.image_feedback.found;
    }
    if (row.action == "文本识别") {
        dispatch(row.action, row.param);
        return g_cfg.text_feedback.found;
    }
    // 参数直接给布尔：1/0，或 FEED（取图片反馈布尔 ImageFeedbool）
    // 支持别名：FEED / 图片反馈布尔 / ImageFeedbool
    if (row.param == "FEED" || row.param == "feed" ||
        row.param == "图片反馈布尔" || row.param == "ImageFeedbool")
        return g_cfg.image_feedback.found;
    // 文本反馈布尔 TextFeedbool 别名
    if (row.param == "TextFeedbool" || row.param == "文本反馈布尔" ||
        row.param == "TEXTFEED")
        return g_cfg.text_feedback.found;
    // 文件反馈布尔 FileFindbool 别名
    if (row.param == "FileFindbool" || row.param == "文件反馈布尔")
        return g_cfg.File_Findback.found;
    // 窗口状态反馈别名（窗口状态动作写入）：存在/可见/最小化/置顶
    if (row.param == "窗口状态反馈存在" || row.param == "WindowStatusExists")
        return g_cfg.Window_Statusback.exists;
    if (row.param == "窗口状态反馈可见" || row.param == "WindowStatusVisible")
        return g_cfg.Window_Statusback.visible;
    if (row.param == "窗口状态反馈最小化" || row.param == "WindowStatusMinimized")
        return g_cfg.Window_Statusback.minimized;
    if (row.param == "窗口状态反馈置顶" || row.param == "WindowStatusTopmost")
        return g_cfg.Window_Statusback.topmost;
    // 文件写入/读取反馈布尔（if 条件可直写）
    if (row.param == "文件写入反馈布尔" || row.param == "FileWritebool")
        return g_cfg.File_Writeback.ok;
    if (row.param == "文件读取反馈布尔" || row.param == "FileReadbool")
        return g_cfg.File_Readback.ok;
    return ParamParser::toBool(row.param, false);
}

// ---------------- 单行调度 ----------------

void Executor::processRow(const Row& row, int& pc) {
    bool active = isActive();

    // 占位行（动作空 / 无执行）：整行跳过——不先求值参数（不覆盖表达式结果）、不执行前/后延迟、不做内联循环
    if (active && row.ctrl.empty() && (row.action.empty() || row.action == "无执行")) {
        g_log.debug(row.stepID + " 占位行（无动作/禁用）：跳过，不执行前/后延迟");
        ++pc;
        return;
    }

    // 参数内联表达式：{操作:表达式} 先求值替换（每行执行时才解析，保证反馈数据是最新的）
    // 审计修复：只对激活行求值；被 if/loop 跳过的行不再求值（避免污染表达式反馈、日志膨胀）
    Row r = row;
    if (active) r.param = resolveInline(row.param);

    // 控制行禁用（UI 运行 CSV 在控制行 C 列写「无执行」标记）：
    //   if 禁用 = 条件视为假（分支体跳过）；else 禁用 = else 体跳过；
    //   loop 禁用 = 整个循环段跳过；end/loopend 禁用 = 按结构正常弹帧。
    const bool ctrlDisabled = !r.ctrl.empty() && r.action == "无执行";

    if (r.ctrl == "if") {
        // 外层不激活时：不截图不等待，直接压"假帧"（条件记 false）
        // 规范：if 行支持 执行前延迟/执行后延迟（G 列循环次数忽略）
        if (!active) {
            // 外层不激活：静默压"假帧"（不截图不等待，也不打日志）
            m_stack.push_back(IfFrame{ false, false });
        } else if (ctrlDisabled) {
            // if 行被禁用：条件视为假，不判断不延迟（分支体跳过；else 体按正常"条件假"语义执行）
            m_stack.push_back(IfFrame{ false, false });
            g_log.info(r.stepID + " if 已禁用：条件视为假，跳过分支体");
        } else {
            if (!doDelay(r.preDelay)) return; // 等待期间被停止：不再判题/执行后续
            bool cond = doJudge(r);
            g_log.info(r.stepID + " if 条件 = " + (cond ? "成立(1)" : "不成立(0)"));
            m_stack.push_back(IfFrame{ cond, false });
            doDelay(r.postDelay);
        }
    }
    else if (r.ctrl == "else") {
        // 防御：goto 跳入块内 / 结构异常时栈可能为空或类型不符，报错跳过而不是 UB 崩溃
        if (m_stack.empty() || !std::holds_alternative<IfFrame>(m_stack.back())) {
            g_log.error(r.stepID + " else 没有配对的 if（goto 跳入块内或表格结构异常），跳过");
        } else {
            IfFrame& f = std::get<IfFrame>(m_stack.back());
            f.inElse = true;
            if (ctrlDisabled) { f.skipElse = true; g_log.info(r.stepID + " else 已禁用：else 体跳过"); }
        }
    }
    else if (r.ctrl == "end") {
        if (m_stack.empty() || !std::holds_alternative<IfFrame>(m_stack.back())) {
            g_log.error(r.stepID + " end 没有配对的 if（goto 跳入块内或表格结构异常），跳过");
        } else {
            m_stack.pop_back(); // end 禁用也按结构正常弹帧
        }
    }
    else if (r.ctrl == "loop") {
        // 循环次数只来自参数列(E)：整数 = 循环次数（≤0 按 1 次，没有无限循环）
        //                         布尔：TRUE = 一直循环直到按停止热键；FALSE = 执行一次
        //                         反馈数量：图片反馈数量/文本反馈数量 = 用反馈结构体的找到数量
        //                         参数为空 = 1 次（G 列「循环次数」不再生效）
        int n = 1;
        bool infinite = false;
        if (ctrlDisabled) {
            // loop 行被禁用：整个循环段跳过（段内行不执行），不解析次数、不延迟。
            // 修复：只压一个 skipContents 帧。原实现随后又压一个普通帧，loopend 只弹一个，
            // 残留帧会继续屏蔽后续动作（禁用 loop 后的正常动作被静默跳过）。
            m_stack.push_back(LoopFrame{ pc + 1, 0, true });
            g_log.info(r.stepID + " loop 已禁用：整个循环段跳过");
        } else {
            if (active) {
                if (!r.param.empty()) {
                    std::string p = r.param;
                    std::string lp = p;
                    std::transform(lp.begin(), lp.end(), lp.begin(), ::tolower);
                    if (lp == "true" || lp == "false" || p == "真" || p == "假") {
                        // 布尔参数：TRUE = 一直循环（停止热键可随时结束）
                        infinite = (lp == "true" || p == "真");
                        g_log.info(std::string("loop(") + r.stepID + ") 布尔参数 " + p
                            + (infinite ? "：一直循环，直到按停止热键"
                                        : "：不循环，执行一次"));
                    } else if (p == "图片反馈数量" || lp == "imagefeednumber") {
                        n = g_cfg.image_feedback.count;
                        g_log.info("loop(" + r.stepID + ") 参数=图片反馈数量：" + std::to_string(n) + " 次");
                        if (n <= 0) n = 1;
                    } else if (p == "文本反馈数量" || lp == "textfeednumber") {
                        n = g_cfg.text_feedback.count;
                        g_log.info("loop(" + r.stepID + ") 参数=文本反馈数量：" + std::to_string(n) + " 次");
                        if (n <= 0) n = 1;
                    } else if (p == "表达式结果" || lp == "expression") {
                        n = (int)g_cfg.text_feedback.expr_number;
                        g_log.info("loop(" + r.stepID + ") 参数=表达式结果：" + std::to_string(n) + " 次");
                        if (n <= 0) n = 1;
                    } else {
                        try {
                            n = std::stoi(p);
                        } catch (...) {
                            g_log.warn("loop(" + r.stepID + ") 行参数 \"" + p
                                + "\" 既不是整数也不是 TRUE/FALSE 布尔值，本行按 1 次处理");
                        }
                        if (n <= 0) n = 1; // 整数没有无限循环
                    }
                } // 参数为空：n 保持 1（不再读 G 列「循环次数」）
            } // 外层不激活时 n=1：循环体每行都会被 isActive 跳过，空转最少
            m_stack.push_back(LoopFrame{ pc + 1, infinite ? -1 : n }); // -1 = 无限循环
        }
    }
    else if (r.ctrl == "loopend") {
        if (m_stack.empty() || !std::holds_alternative<LoopFrame>(m_stack.back())) {
            g_log.error(r.stepID + " loopend 没有配对的 loop（goto 跳入块内或表格结构异常），跳过");
        } else {
            LoopFrame& top = std::get<LoopFrame>(m_stack.back());
            if (top.remaining < 0 || --top.remaining > 0) {
                pc = top.startRow; // 跳回循环体第一行（remaining<0 = 无限循环）
                return;            // 不 ++pc，不弹栈
            }
            m_stack.pop_back();    // 次数用完，弹一层
        }
    }
    else if (active) {
        // 普通动作行 + 单行循环：不压栈、不经过控制栈，本行内联重复 n 轮
        // 调用宏块/goto/stop/break 类动作由主循环处理，不参与本行内联循环（否则重复设置目标/重复延迟）
        int n = normalizeCount(r.loopCount);
        if (r.action == "调用宏块" || r.action == "调用块"
            || r.action == "goto" || r.action == "跳转"
            || r.action == "stop" || r.action == "强行停止" || r.action == "break")
            n = 1;
        // 审计修复：每轮都检查停止热键（原来只看 g_cfg.stop，内联循环期间 ESC 无效）
        for (int i = 0; i < n && !shouldStop(); ++i) {
            if (!doDelay(r.preDelay)) break; // 延迟期间停止：不再派发本行动作
            runAction(r);
            if (!doDelay(r.postDelay)) break;
        }
    }
    // 不激活的普通行：什么都不做，自然跳过

    ++pc; // 下一物理行
}

// ---------------- 主循环 ----------------

bool Executor::run(const std::vector<Row>& rows,
                   const std::map<std::string, std::vector<Row>>& blocks) {
    // 审计修复：不再声称「配平检查通过」——配平由调用方（App/checkBalance）先检查
    g_log.info("开始运行（停止热键: VK " + std::to_string(g_cfg.stop_hotkey) + "，默认 ESC）");
    // P0-3：清掉上一轮可能残留的输入失败标记（本轮从零统计）
    Mouse::takeInputFailed();
    Keyboard::takeInputFailed();

    // break 支持：预扫描各表的 loop→loopend 配对（checkBalance 已保证配对正确）
    m_loopPairs.clear();
    auto scanPairs = [](const std::vector<Row>& t) {
        std::map<int, int> p;
        std::vector<int> st;
        for (int i = 0; i < (int)t.size(); ++i) {
            const std::string& c = t[i].ctrl;
            if (c == "loop") st.push_back(i);
            else if (c == "loopend" && !st.empty()) { p[st.back()] = i; st.pop_back(); }
        }
        return p;
    };
    m_loopPairs[&rows] = scanPairs(rows);
    for (auto& b : blocks) m_loopPairs[&b.second] = scanPairs(b.second);
    m_breakTo = -1;
    m_curTable = &rows;
    // 防御性复位（同一 Executor 实例复用时不留上一轮状态）
    m_stack.clear();
    m_gotoTarget.clear();
    m_callTarget.clear();
    // 审计修复：每次运行开始清空全局反馈，避免上一轮/上一张表的残留影响 if/loop 判断
    g_cfg.image_feedback = {};
    g_cfg.text_feedback = {};
    g_cfg.File_Findback = {};
    g_cfg.File_Writeback = {};
    g_cfg.File_Readback = {};
    g_cfg.Window_DataPosition = {};
    // 修复：窗口状态反馈原来漏了复位——上一轮查到窗口后，下一轮「先判断再查询」会读到残留真值
    g_cfg.Window_Statusback = {};

    // 调用栈：{返回行号, 返回表}；执行指针 pc 在当前表内移动
    struct Call { int ret; const std::vector<Row>* table; int remaining; std::vector<Frame> stack; };
    std::vector<Call> calls;
    const std::vector<Row>* cur = &rows;
    int pc = 0;

    // 运行起始ID：从指定步骤ID开始往下运行；找不到按默认 S001 从头执行
    {
        std::string startId = g_cfg.startup_InitialID.empty() ? "S001" : g_cfg.startup_InitialID;
        int found = -1;
        for (int i = 0; i < (int)cur->size(); ++i)
            if ((*cur)[i].stepID == startId) { found = i; break; }
        if (found >= 0) {
            // 校验：起始行不能是 else/end/loopend，也不能位于 if/loop 块内——从块内开始会绕过
            // 该块的条件/循环保护（与 goto 同一风险）；显式指定非法起始 ID 时拒绝运行。
            std::string why;
            const std::string& c = (*cur)[found].ctrl;
            if (c == "else" || c == "end" || c == "loopend") {
                why = "该行是流程控制行（" + c + "）";
            } else {
                int depth = 0;
                for (int i = 0; i < found; ++i) {
                    const std::string& ci = (*cur)[i].ctrl;
                    if (ci == "if" || ci == "loop") ++depth;
                    else if ((ci == "end" || ci == "loopend") && depth > 0) --depth;
                }
                if (depth > 0) why = "该行位于 if/loop 块内部";
            }
            if (!why.empty()) {
                g_log.error("运行起始ID " + startId + "：" + why + "，会绕过条件/循环保护，拒绝运行（请把起始 ID 指向块外的普通行）");
                return false;
            }
            pc = found;
            g_log.info("运行起始ID: 从步骤 " + startId + " 开始执行（数据行索引 " + std::to_string(pc) + "）");
        } else {
            g_log.warn("运行起始ID \"" + startId + "\" 在任务列表里未找到，按默认 S001 从头执行");
        }
    }

    while (true) {
        // 安全检查：全局热键停止（配置表可改 stop_hotkey，默认 ESC）；shouldStop 内部会打日志
        if (shouldStop()) break;

        if (pc >= (int)cur->size()) {
            // 当前表跑完 → 返回上一层（无调用栈 = 正常结束）
            // 调用宏块行的 G 列循环次数：块跑完后若还有次数 → 再进一次（本行内联循环）
            if (calls.empty()) break;
            Call& top = calls.back();
            if (top.remaining > 1) {
                --top.remaining;
                pc = 0;
                m_stack.clear(); // 块内重新开始，清残留栈（防御）
                g_log.info("调用宏块: 循环第 " + std::to_string(top.remaining) + " 次继续（G 列循环次数）");
                continue;
            }
            cur = top.table;
            pc = top.ret;
            m_stack = top.stack; // 恢复主表的 if/loop 栈（块内栈独立，互不干扰）
            calls.pop_back();
            g_log.info("调用宏块: 返回调用点");
            continue;
        }

        Row r = (*cur)[pc];
        // 被 if/loop 跳过的普通行：不高亮、不暂停、不打日志，直接跳过
        bool willRun = !(cur == &rows && r.ctrl.empty() && !isActive());
        if (willRun) {
            if (cur == &rows && g_rowHook) g_rowHook(pc); // 主表行回调（UI 运行高亮/断点）
            // 调试暂停（仅主表）：断点由 UI 在行钩子里置 g_dbgPause；单步=g_dbgStep 置位后执行一行再停
            // 审计修复：暂停等待期间也检查停止热键（原来按 ESC 无效）
            if (cur == &rows && (g_dbgPause || g_dbgStep)) {
                if (g_dbgStep) { g_dbgStep = false; g_dbgPause = true; }
                while (g_dbgPause && !shouldStop())
                    std::this_thread::sleep_for(std::chrono::milliseconds(20));
            }
            // 审计修复：删除「正在运行的行快照」写入——全仓无读取者，每行却有 5 次字符串拷贝
        }
        m_curTable = cur; // dispatch（break）查配对表用
        processRow(r, pc);
        // P0-3：统一收集本行输入失败（含识别型 if 等绕过 runAction 的点击）
        {
            const bool mFail = Mouse::takeInputFailed();
            const bool kFail = Keyboard::takeInputFailed();
            if (mFail || kFail) m_inputFailed = true;
        }
        // 停止后不再处理该行留下的 goto/调用宏块目标（避免误导日志与压栈）
        if (shouldStop()) break;

        // break 跳出循环：跳到配对的 loopend，由它自然弹栈（LoopFrame.remaining 已置 0）
        if (m_breakTo >= 0) {
            int t = m_breakTo;
            m_breakTo = -1;
            pc = t;
            continue;
        }

        // goto 跳转（在当前表内找目标）
        if (!m_gotoTarget.empty()) {
            std::string target = m_gotoTarget;
            m_gotoTarget.clear();
            int found = -1;
            for (int i = 0; i < (int)cur->size(); ++i)
                if ((*cur)[i].stepID == target) { found = i; break; }
            if (found < 0) {
                g_log.error("goto: 找不到步骤ID \"" + target + "\"（来自 " + r.stepID + "），继续顺序执行");
            } else {
                // 深度校验：禁止从块外/浅层跳入受 if/loop 保护的块体（原实现清空栈后直接进入，
                // 可绕过 if 条件保护）。目标深度按当前表已有的 if/loop 嵌套计算。
                int targetDepth = 0;
                if (cur == &rows) {
                    int d = 0;
                    for (int i = 0; i < found; ++i) {
                        const std::string& ci = (*cur)[i].ctrl;
                        if (ci == "if" || ci == "loop") ++d;
                        else if ((ci == "end" || ci == "loopend") && d > 0) --d;
                    }
                    targetDepth = d;
                }
                // 清栈跳转只允许到最外层（targetDepth==0）：目标在块内会绕过该块的条件/循环保护
                //（同深度跨 if 分支、跳回 loop 体同样危险）；宏块内 goto 会破坏块栈，一律拒绝。
                if (cur != &rows) {
                    g_log.error("goto: 宏块内不支持跳转（会破坏块栈），已忽略，继续顺序执行");
                } else if (targetDepth > 0) {
                    g_log.error("goto: 目标 \"" + target + "\" 位于 if/loop 块内（深度 "
                                + std::to_string(targetDepth) + "），清栈跳转会绕过条件保护，已拒绝，继续顺序执行");
                } else {
                    m_stack.clear(); // 退出所有栈（if 与 loop）
                    pc = found;
                    g_log.info("goto: 从 " + r.stepID + " 跳转到步骤ID " + target);
                }
            }
            continue;
        }

        // 调用宏块：压栈并切入块表
        if (!m_callTarget.empty()) {
            std::string name = m_callTarget;
            m_callTarget.clear();
            auto it = blocks.find(name);
            if (it == blocks.end()) {
                g_log.error("调用宏块: 找不到块 \"" + name + "\"（来自 " + r.stepID + "），跳过");
            } else if (!calls.empty()) {
                g_log.error("调用宏块: 块不能嵌套，块内不允许调用宏块 \"" + name + "\"（来自 " + r.stepID + "），跳过");
            } else if (it->second.empty()) {
                g_log.warn("调用宏块: 块 \"" + name + "\" 为空（来自 " + r.stepID + "），跳过");
            } else {
                // 审计修复：processRow 已把 pc 推进到调用行的下一行，返回地址直接取 pc；
                // 原来的 pc + 1 会多跳一行（每轮调用都静默跳过调用行后面那一行）
                calls.push_back({ pc, cur, normalizeCount(r.loopCount), m_stack });
                m_stack.clear(); // 块内 if/loop 栈独立（块内配平独立）
                cur = &it->second;
                pc = 0;
                g_log.info("调用宏块: 从 " + r.stepID + " 进入块 " + name);
            }
            continue;
        }

        // 注意：不再 ++pc —— processRow 内部已推进（普通行 ++pc；loopend 跳回；goto 设置目标行）
    }

    // 审计修复：运行结束（正常跑完或停止）统一释放鼠标/键盘按键，避免卡键。
    // P0-3：收尾释放失败同样计入本次运行失败，避免「最后一步松键失败仍报成功」。
    const bool relOk = releaseAllInput();
    const bool mFail = Mouse::takeInputFailed();
    const bool kFail = Keyboard::takeInputFailed();
    if (!relOk || mFail || kFail) m_inputFailed = true;
    if (g_cfg.stop)
        g_log.info("===== 程序被停止（stop）=====");
    else
        g_log.info("===== 所有行跑完，正常退出 =====");
    return true;
}

// ---------------- 单行试运行（UI 调试） ----------------

std::string Executor::runSingle(const Row& row) {
    // P0-3：清掉上一轮残留的输入失败标记（单行试运行从零统计）
    Mouse::takeInputFailed();
    Keyboard::takeInputFailed();
    Row r = row;
    r.param = resolveInline(row.param); // 与 processRow 一致：先求值内联表达式

    if (!r.ctrl.empty()) {
        if (r.ctrl == "if") {
            bool b = doJudge(r);
            // P0-3：识别型 if 可能派发点击（不走 runAction），这里同样收尾释放并收集失败
            m_releaseOk = releaseAllInput();
            const bool mFail = Mouse::takeInputFailed();
            const bool kFail = Keyboard::takeInputFailed();
            if (!m_releaseOk || mFail || kFail)
                return std::string("执行失败：if 行识别动作的输入注入或收尾释放未成功（详见日志）");
            return std::string("if 条件 = ") + (b ? "成立(1)：执行 if 分支体"
                                                 : "不成立(0)：跳过，进入 else（若有）");
        }
        if (r.ctrl == "loop") {
            std::string p = r.param;
            std::string lp = p;
            std::transform(lp.begin(), lp.end(), lp.begin(), ::tolower);
            if (lp == "true" || p == "真")
                return "loop：TRUE = 一直循环，直到按停止热键";
            if (lp == "false" || p == "假")
                return "loop：FALSE = 不循环，执行一次";
            if (p == "图片反馈数量" || lp == "imagefeednumber")
                return "loop 次数 = 图片反馈数量（当前 " + std::to_string(g_cfg.image_feedback.count) + " 次）";
            if (p == "文本反馈数量" || lp == "textfeednumber")
                return "loop 次数 = 文本反馈数量（当前 " + std::to_string(g_cfg.text_feedback.count) + " 次）";
            if (p == "表达式结果" || lp == "expression")
                return "loop 次数 = 表达式结果（当前 " + std::to_string((int)g_cfg.text_feedback.expr_number) + " 次）";
            int n = normalizeCount(p);
            return "loop 次数 = " + std::to_string(n) + (p.empty() ? "（参数为空按 1 次）" : "");
        }
        return "控制行「" + r.ctrl + "」没有可单独执行的动作";
    }
    if (r.action.empty() || r.action == "无执行")
        return "占位行（无动作/已禁用）：运行时跳过";
    if (r.action == "调用宏块" || r.action == "调用块")
        return "调用宏块行不单独试运行（块内容在块编辑界面里试运行，或直接运行任务）";
    if (r.action == "goto" || r.action == "跳转")
        return "goto 行不单独试运行（试运行会真实跳转，无意义）";
    if (r.action == "break")
        return "break 行不单独试运行（会真实弹出循环，无意义）";
    g_log.info(r.stepID + " 单行试运行: 执行「" + r.action + "」参数 [" + r.param + "]（无延迟，1 次）");
    runAction(r);
    // 审计修复：单行试运行收尾同样释放按键（该行可能按下而未松开鼠标/键盘）
    m_releaseOk = releaseAllInput();
    const bool mFail = Mouse::takeInputFailed();
    const bool kFail = Keyboard::takeInputFailed();
    if (!m_releaseOk || mFail || kFail) m_inputFailed = true;
    // P0-3：输入注入失败/收尾释放失败时不再报「已执行」成功（App/桥接按此文本判 ok）
    if (m_inputFailed) {
        m_inputFailed = false; // 单行试运行：本次结果已返回，清掉标记
        return "执行失败：「" + r.action + "」的输入注入或收尾释放未成功（详见日志）";
    }
    return "已执行「" + r.action + "」1 次（无延迟无循环），详情见日志";
}

// ---------------- 动作执行 ----------------

void Executor::runAction(const Row& row) {
    if (row.action.empty() || row.action == "无执行") {
        g_log.debug(row.stepID + " 第 " + std::to_string(row.excelRow) + " 行: 占位行跳过");
        return;
    }
    g_log.info(row.stepID + " 执行「" + row.action + "」参数 [" + row.param + "]");
    dispatch(row.action, row.param);
    // P0-3：输入注入失败（SendInput 返回不足）→ 记录，供试运行/整表结果区分「已派发但未生效」
    const bool mouseFailed = Mouse::takeInputFailed();
    const bool keyFailed = Keyboard::takeInputFailed();
    if (mouseFailed || keyFailed) {
        m_inputFailed = true;
        g_log.warn(row.stepID + " 动作「" + row.action + "」的输入注入未完全成功（SendInput 失败），本次结果按失败标记");
    }
}

// ---------------- 动作分发 ----------------

void Executor::dispatch(const std::string& action, const std::string& param) {
    using PP = ParamParser;
    auto segs = PP::split(param);

    // 需要 XY 的动作通用的解析：段i为坐标（可空 -> nullptr）
    auto pointAt = [&](size_t i, Point& out) -> bool {
        return PP::parsePoint(PP::seg(segs, i), out);
    };

    // ======== 鼠标 / 移动 ========
    if (action == "鼠标移动") {
        Point p;
        if (!pointAt(0, p)) { g_log.error("鼠标移动: 缺少必须参数 XY位置，跳过执行"); return; }
        Mouse::moveTo(p, PP::toBool(PP::seg(segs, 1), false), PP::toDouble(PP::seg(segs, 2), -1.0));
    }
    else if (action == "鼠标偏移") {
        Point p;
        // 相对位移单独解析：归一化模式只按分辨率缩放，不加虚拟桌面原点（否则多屏下零偏移会整屏跳）
        if (!PP::parsePointRelative(PP::seg(segs, 0), p)) { g_log.error("鼠标偏移: 缺少必须参数 XY位置，跳过执行"); return; }
        Mouse::moveBy(p, PP::toBool(PP::seg(segs, 1), false), PP::toDouble(PP::seg(segs, 2), -1.0));
    }
    // ======== 鼠标 / 单击 ========
    else if (action == "鼠标按下" || action == "鼠标松开" ||
             action == "鼠标点击" || action == "鼠标双击") {
        MouseButton btn = (MouseButton)PP::toInt(PP::seg(segs, 0), 0);
        Point p; bool hasP = pointAt(1, p);
        bool sim = PP::toBool(PP::seg(segs, 2), false);
        double dur = PP::toDouble(PP::seg(segs, 3), -1.0);
        if (action == "鼠标按下") {
            if (hasP) Mouse::moveTo(p, sim, dur);
            Mouse::down(btn, PP::toDouble(PP::seg(segs, 4), 0.0)); // 第 5 段：停顿秒（0=不等）
        } else if (action == "鼠标松开") {
            if (hasP) Mouse::moveTo(p, sim, dur);
            Mouse::up(btn, PP::toDouble(PP::seg(segs, 4), 0.0));   // 第 5 段：停顿秒（0=不等）
        } else if (action == "鼠标点击") {
            // 第 5 段：按松间隔（空=配置表「鼠标点击间隔」）
            Mouse::click(btn, hasP ? &p : nullptr, sim, dur, PP::toDouble(PP::seg(segs, 4), -1.0));
        } else {
            // 第 5 段：两次单击间隔；第 6 段：按下-松开间隔（空=配置默认）
            Mouse::doubleClick(btn, hasP ? &p : nullptr, sim, dur,
                               PP::toDouble(PP::seg(segs, 4), -1.0),
                               PP::toDouble(PP::seg(segs, 5), -1.0));
        }
    }
    // ======== 鼠标 / 滚轮 ========
    else if (action == "滚轮滑动") {
        double n = PP::toDouble(PP::seg(segs, 0), 0.0);
        if (param.empty() || n == 0.0) {
            g_log.error("滚轮滑动: 参数为空或为 0，跳过执行");
            return;
        }
        // 第 2 段：滚动全过程耗时（秒，空=一次性发送）
        Mouse::wheel(n, PP::toDouble(PP::seg(segs, 1), -1.0));
    }
    else if (action == "滚轮按下" || action == "滚轮松开" || action == "滚轮点击") {
        Point p; bool hasP = pointAt(0, p);
        bool sim = PP::toBool(PP::seg(segs, 1), false);
        double dur = PP::toDouble(PP::seg(segs, 2), -1.0);
        // 第 4 段：按下/松开=动作后停顿秒；点击=按松间隔秒（空=-1 = 配置默认）
        double extra = PP::toDouble(PP::seg(segs, 3), -1.0);
        if (action == "滚轮按下")      Mouse::wheelDown(hasP ? &p : nullptr, sim, dur, extra > 0.0 ? extra : 0.0);
        else if (action == "滚轮松开") Mouse::wheelUp(hasP ? &p : nullptr, sim, dur, extra > 0.0 ? extra : 0.0);
        else                           Mouse::wheelClick(hasP ? &p : nullptr, sim, dur, extra);
    }
    // ======== 鼠标 / 拖拽 ========
    else if (action == "鼠标拖拽") {
        if (PP::seg(segs, 0).empty()) { g_log.error("鼠标拖拽: 缺少必须参数 鼠标按键枚举，跳过执行"); return; }
        Point p;
        if (!pointAt(1, p)) { g_log.error("鼠标拖拽: 缺少必须参数 XY位置，跳过执行"); return; }
        Mouse::drag((MouseButton)PP::toInt(PP::seg(segs, 0), 0), p,
                    PP::toBool(PP::seg(segs, 2), true), PP::toDouble(PP::seg(segs, 3), -1.0));
    }
    // ======== 键盘 ========
    else if (action == "键盘按下" || action == "键盘松开" || action == "键盘单击") {
        std::string key = PP::seg(segs, 0);
        if (key.empty()) { g_log.error(action + ": 缺少必填参数 按键名称，跳过执行"); return; }
        // 单键动作：第 0 段 = 按键名；键盘单击第 1 段 = 按松间隔。多余段非空（旧格式带修饰符/误写多键）→ 报错提示重填
        const int maxSeg = (action == "键盘单击") ? 2 : 1;
        bool extraSeg = false;
        for (int i = maxSeg; i < (int)segs.size(); ++i)
            if (!PP::seg(segs, (size_t)i).empty()) extraSeg = true;
        if (extraSeg) {
            g_log.error(action + ": 只支持单个按键名（组合键请用「按键组合」动作；旧格式带修饰符的参数请重填），跳过执行");
            return;
        }
        if (action == "键盘按下")      Keyboard::keyDown(key);
        else if (action == "键盘松开") Keyboard::keyUp(key);
        else                           Keyboard::press(key, PP::toDouble(PP::seg(segs, 1), -1.0));
    }
    else if (action == "文本输入") {
        std::string text = PP::seg(segs, 0);
        if (text.empty()) { g_log.error("文本输入: 缺少必填参数 文本，跳过执行"); return; }
        Keyboard::typeText(text, PP::toInt(PP::seg(segs, 1), g_cfg.text_interval_ms));
    }
    else if (action == "复制") {
        Keyboard::copy();
    }
    else if (action == "粘贴") {
        Keyboard::paste();
    }
    // ======== 写入粘贴板（纯文本）========
    else if (action == "写入粘贴板") {
        std::string text = PP::seg(segs, 0);
        if (text.empty()) { g_log.error("写入粘贴板: 缺少必填参数 文本，跳过执行"); return; }
        if (!Keyboard::setClipboardText(text, PP::seg(segs, 1)))
            g_log.error("写入粘贴板: 写入系统粘贴板失败（可能被其他程序占用），跳过执行");
    }
    else if (action == "按键组合" || action == "快捷键") { // 旧名「快捷键」兼容（阶段 42 改名）
        if (param.empty()) { g_log.error("按键组合: 缺少必填参数 按键名称数组，跳过执行"); return; }
        // 参数串：按键序列（含分隔符，可多键）[_松开间隔秒]。
        // 序列与间隔同用一个分隔符，无法从段位区分 → 约定：最后一段是纯数字时视为松开间隔，
        // 其余段拼接为键名数组（旧表「快捷键」无间隔段 → 最后段是键名，gap 默认取配置）。
        std::vector<std::string> keys = segs;
        double gap = -1.0; // <0 = 配置表默认「键盘按键间隔」
        if (keys.size() >= 2) {
            const std::string& last = keys.back();
            const bool numeric = !last.empty()
                && last.find_first_not_of("0123456789.-") == std::string::npos;
            if (numeric) {
                gap = PP::toDouble(last, -1.0);
                keys.pop_back();
            }
        }
        if (keys.empty()) { g_log.error("按键组合: 缺少必填参数 按键名称数组，跳过执行"); return; }
        Keyboard::hotkey(keys, gap);
    }
    // ======== 图像识别 ========
    else if (action == "图片识别") {
        std::string name = PP::seg(segs, 0);
        if (name.empty()) {
            // 审计修复：参数错误时明确清空图片反馈，避免后续 if/loop 读到上一次识别的残留值
            g_cfg.image_feedback = {};
            g_log.error("图片识别: 缺少必填参数 图片名称，跳过执行");
            return;
        }
        ImageFinder::Options opt;
        // 参数顺序：图片名(必须)_执行方案_阈值_方向_第N个_轮询间隔_超时_区域(默认全屏)
        opt.action    = (RecogAction)PP::toInt(PP::seg(segs, 1), 0);
        opt.threshold = PP::toDouble(PP::seg(segs, 2), -1.0);
        opt.direction = (ScanDirection)PP::toInt(PP::seg(segs, 3), 0);
        opt.pickIndex = PP::toInt(PP::seg(segs, 4), 1);
        opt.pollInterval = PP::toDouble(PP::seg(segs, 5), g_cfg.image_pollinginterval);
        opt.timeout   = PP::toDouble(PP::seg(segs, 6), -1.0);
        ScreenRect region;
        if (PP::parseRect(PP::seg(segs, 7), region)) opt.region = region;
        ImageFinder::find(name, opt);
    }
    // ======== 文本识别 ========
    else if (action == "文本识别") {
        std::string query = PP::seg(segs, 0);
        if (query.empty()) {
            // 审计修复：参数错误时明确清空文本反馈，避免后续 if/loop 读到上一次识别的残留值
            g_cfg.text_feedback = {};
            g_log.error("文本识别: 缺少必填参数 文本，跳过执行");
            return;
        }
        TextFinder::Options opt;
        // 参数顺序（思维导图）：文本(必须)_识别执行方案_文本查询方案_阈值_方向_区域_第N个_轮询间隔_超时_文本处理方案_语言
        opt.action       = (RecogAction)PP::toInt(PP::seg(segs, 1), 0);
        int qm = PP::toInt(PP::seg(segs, 2), 0);           // 默认 0 = 包含
        if (qm < 0 || qm > 2) {
            g_log.warn("文本识别: 文本查询方案 " + PP::seg(segs, 2) + " 无效（0=包含 1=等于 2=正则），按 0=包含 处理");
            qm = 0;
        }
        opt.queryMode    = (TextQueryMode)qm;
        opt.threshold    = PP::toDouble(PP::seg(segs, 3), -1.0);            // 默认 1（100%）
        opt.direction    = (ScanDirection)PP::toInt(PP::seg(segs, 4), 0);
        ScreenRect region;
        if (PP::parseRect(PP::seg(segs, 5), region)) opt.region = region;   // 默认全屏
        opt.pickIndex    = PP::toInt(PP::seg(segs, 6), 1);
        opt.pollInterval = PP::toDouble(PP::seg(segs, 7), g_cfg.text_pollinginterval);
        opt.timeout      = PP::toDouble(PP::seg(segs, 8), -1.0);
        opt.processScheme = PP::toInt(PP::seg(segs, 9), -1);                // 文本处理方案（<0 用全局配置）
        opt.language     = PP::seg(segs, 10);                               // 默认 zh-Hans
        TextFinder::find(query, opt);
    }
    // ======== 流程控制辅助 ========
    else if (action == "等待") {
        (void)doDelay(PP::seg(segs, 0)); // 秒（浮点值）；停止时提前返回由主循环处理
    }
    else if (action == "等待毫秒") {
        int ms = PP::toInt(PP::seg(segs, 0), 0);
        if (ms > 0) {
            double scaled = ms / (g_cfg.speed_scale > 0.0 ? g_cfg.speed_scale : 1.0);
            // 完善：等待毫秒改为 ≤50ms 分片，每片检查停止标志，按 ESC/■停止可立即中断
            auto deadline = std::chrono::steady_clock::now()
                          + std::chrono::duration<double>(scaled / 1000.0);
            bool interrupted = false;
            for (;;) {
                if (shouldStop()) { interrupted = true; break; }
                auto remain = deadline - std::chrono::steady_clock::now();
                if (remain <= std::chrono::duration<double>::zero()) break;
                std::this_thread::sleep_for(remain > std::chrono::duration<double>(0.05)
                                                ? std::chrono::duration<double>(0.05) : remain);
            }
            if (interrupted)
                g_log.info("等待毫秒: 检测到停止，中断等待");
        }
    }
    else if (action == "图片反馈位置") { // ImageFeedXY
        g_log.info("图片反馈位置: X" + std::to_string(g_cfg.image_feedback.pos.x)
                   + "Y" + std::to_string(g_cfg.image_feedback.pos.y));
    }
    else if (action == "图片反馈布尔") { // ImageFeedbool
        g_log.info(std::string("图片反馈布尔: ") + (g_cfg.image_feedback.found ? "真" : "假"));
    }
    else if (action == "文本反馈位置") { // TextFeedXY
        g_log.info("文本反馈位置: X" + std::to_string(g_cfg.text_feedback.pos.x)
                   + "Y" + std::to_string(g_cfg.text_feedback.pos.y));
    }
    else if (action == "文本反馈布尔") { // TextFeedbool
        g_log.info(std::string("文本反馈布尔: ") + (g_cfg.text_feedback.found ? "真" : "假"));
    }
    else if (action == "文本反馈矩形") { // TextFeedRect
        g_log.info("文本反馈矩形: X" + std::to_string(g_cfg.text_feedback.rect.x)
                   + "Y" + std::to_string(g_cfg.text_feedback.rect.y)
                   + "W" + std::to_string(g_cfg.text_feedback.rect.w)
                   + "H" + std::to_string(g_cfg.text_feedback.rect.h));
    }
    else if (action == "文本反馈文本") { // TextFeedText
        g_log.info("文本反馈文本: " + g_cfg.text_feedback.text);
    }
    else if (action == "图片反馈数量") { // ImageFeedNumber
        g_log.info("图片反馈数量: " + std::to_string(g_cfg.image_feedback.count));
    }
    else if (action == "文本反馈数量") { // TextFeedNumber
        g_log.info("文本反馈数量: " + std::to_string(g_cfg.text_feedback.count));
    }
    // ======== 系统应用 / 文件查询反馈提取 ========
    else if (action == "查询文件反馈布尔" || action == "FileFindbool") {
        g_log.info(std::string("查询文件反馈布尔: ") + (g_cfg.File_Findback.found ? "真" : "假"));
    }
    else if (action == "查询文件反馈数量" || action == "FileFindNumber") {
        g_log.info("查询文件反馈数量: " + std::to_string(g_cfg.File_Findback.count));
    }
    else if (action == "查询文件反馈路径" || action == "FileFindPath") {
        g_log.info("查询文件反馈路径: " + g_cfg.File_Findback.path);
    }
    // ======== 阶段 60 补齐的反馈提取项（与旧提取项一致：引擎只写日志、不是执行动作）========
    else if (action == "图片反馈命中序号") { // ImageFeedIndex
        g_log.info("图片反馈命中序号: " + std::to_string(g_cfg.image_feedback.hit_index));
    }
    else if (action == "文本反馈相似度") { // TextFeedScore
        g_log.info("文本反馈相似度: " + std::to_string(g_cfg.text_feedback.score));
    }
    else if (action == "文本反馈命中序号") { // TextFeedIndex
        g_log.info("文本反馈命中序号: " + std::to_string(g_cfg.text_feedback.hit_index));
    }
    else if (action == "文本反馈处理方案") { // TextFeedProcess
        g_log.info("文本反馈处理方案: " + std::to_string(g_cfg.text_feedback.process_scheme));
    }
    else if (action == "文本反馈全部文本") { // TextFeedAll
        g_log.info("文本反馈全部文本: " + g_cfg.text_feedback.all_text);
    }
    else if (action == "表达式文本") { // ExprText
        g_log.info("表达式文本: " + g_cfg.text_feedback.expr_text);
    }
    else if (action == "表达式数值") { // ExprNumber
        g_log.info("表达式数值: " + std::to_string(g_cfg.text_feedback.expr_number));
    }
    else if (action == "文件写入反馈布尔") { // FileWritebool
        g_log.info(std::string("文件写入反馈布尔: ") + (g_cfg.File_Writeback.ok ? "真" : "假"));
    }
    else if (action == "文件写入反馈字节数") { // FileWriteBytes
        g_log.info("文件写入反馈字节数: " + std::to_string(g_cfg.File_Writeback.bytes));
    }
    else if (action == "文件写入反馈路径") { // FileWritePath
        g_log.info("文件写入反馈路径: " + g_cfg.File_Writeback.path);
    }
    else if (action == "文件读取反馈布尔") { // FileReadbool
        g_log.info(std::string("文件读取反馈布尔: ") + (g_cfg.File_Readback.ok ? "真" : "假"));
    }
    else if (action == "文件读取反馈内容") { // FileReadContent
        g_log.info("文件读取反馈内容: " + g_cfg.File_Readback.content);
    }
    else if (action == "文件读取反馈行数") { // FileReadLines
        g_log.info("文件读取反馈行数: " + std::to_string(g_cfg.File_Readback.lines));
    }
    else if (action == "窗口状态反馈窗口名") { // WindowStatusText
        g_log.info("窗口状态反馈窗口名: " + g_cfg.Window_Statusback.window);
    }
    else if (action == "窗口状态反馈是否存在") { // WindowStatusExists
        g_log.info(std::string("窗口状态反馈存在: ") + (g_cfg.Window_Statusback.exists ? "真" : "假"));
    }
    else if (action == "窗口状态反馈是否可见") { // WindowStatusVisible
        g_log.info(std::string("窗口状态反馈可见: ") + (g_cfg.Window_Statusback.visible ? "真" : "假"));
    }
    else if (action == "窗口状态反馈是否最小化") { // WindowStatusMinimized
        g_log.info(std::string("窗口状态反馈最小化: ") + (g_cfg.Window_Statusback.minimized ? "真" : "假"));
    }
    else if (action == "窗口状态反馈是否置顶") { // WindowStatusTopmost
        g_log.info(std::string("窗口状态反馈置顶: ") + (g_cfg.Window_Statusback.topmost ? "真" : "假"));
    }
    else if (action == "窗口位置反馈") { // WindowPosition
        g_log.info("窗口位置反馈: X" + std::to_string(g_cfg.Window_DataPosition.x)
                   + "Y" + std::to_string(g_cfg.Window_DataPosition.y)
                   + "W" + std::to_string(g_cfg.Window_DataPosition.w)
                   + "H" + std::to_string(g_cfg.Window_DataPosition.h));
    }
    // ======== 系统应用 / 程序运行 ========
    else if (action == "程序运行") { // ProgramRun：启动外部程序，启动即返回不等待
        std::string full = PP::seg(segs, 0);
        if (full.empty()) { g_log.error("程序运行: 缺少必须参数 程序完整路径（含程序名），跳过执行"); return; }
        // 相对路径（无盘符、非绝对）一律以 AutoX.exe 所在目录为基准解析：
        // 否则 ShellExecute 工作目录=NULL 时按"启动 AutoX 时的当前目录"找，
        // 双击启动/VS启动/快捷方式启动会解析到不同的 exe
        bool isAbs = (!full.empty() && (full[0] == '\\' || full[0] == '/'))
                  || (full.size() >= 2 && full[1] == ':');
        if (!isAbs && GetFileAttributesW(utf8ToWstring(full).c_str()) == INVALID_FILE_ATTRIBUTES) {
            std::string p = exeDir() + "\\" + full;
            if (GetFileAttributesW(utf8ToWstring(p).c_str()) != INVALID_FILE_ATTRIBUTES) {
                g_log.info("程序运行: 相对路径按 AutoX 目录解析 → " + p);
                full = p;
            }
        }
        // 工作目录 = 被启动程序自己所在的文件夹（与资源管理器双击一致）。
        // 很多工具（如格式转换器）按"当前目录"找输入文件/写输出，
        // 工作目录给成 AutoX 目录会导致它静默找不到输入、不产出结果。
        std::wstring dirW;
        {
            std::string f2 = full;
            std::replace(f2.begin(), f2.end(), '/', '\\');
            auto pos = f2.find_last_of('\\');
            dirW = utf8ToWstring(pos == std::string::npos ? exeDir() : f2.substr(0, pos));
        }
        HINSTANCE h = ShellExecuteW(nullptr, L"open", utf8ToWstring(full).c_str(),
                                    nullptr, dirW.c_str(), SW_SHOWNORMAL);
        if ((INT_PTR)h > 32) g_log.info("程序运行: 已启动 " + full);
        else {
            // ShellExecute 返回值即失败原因码（不是 Win32 错误码），映射为中文
            static const std::map<int, const char*> kSeErr = {
                { 0, "内存或资源不足" }, { 2, "找不到文件" }, { 3, "找不到路径" },
                { 5, "拒绝访问" }, { 8, "内存不足，无法启动" }, { 26, "共享冲突" },
                { 27, "文件名关联不完整或无效" }, { 28, "DDE 事务超时" }, { 29, "DDE 事务失败" },
                { 30, "DDE 事务忙" }, { 31, "没有与文件类型关联的程序" }, { 32, "找不到动态链接库" },
            };
            int code = (int)(INT_PTR)h;
            auto it = kSeErr.find(code);
            g_log.error("程序运行: 启动失败（" + std::string(it != kSeErr.end() ? it->second : "未知原因")
                        + "）: " + full);
        }
    }
    // ======== 系统应用 / 查找文件 ========
    else if (action == "查找文件" || action == "FileFind") {
        // 参数：文件夹路径_名称或类型_第N个(默认1)_递归(默认0)
        std::string folderS = PP::seg(segs, 0);
        std::string spec    = PP::seg(segs, 1);
        if (folderS.empty() || spec.empty()) {
            g_log.error("查找文件: 缺少必须参数 文件夹路径/名称或类型，跳过执行");
            g_cfg.File_Findback = {};
            return;
        }
        int n = PP::toInt(PP::seg(segs, 2), 1);
        bool recursive = PP::toBool(PP::seg(segs, 3), false);
        if (n < 1) {
            g_log.error("查找文件: 第N个 必须 >= 1，跳过执行");
            g_cfg.File_Findback = {};
            return;
        }
        std::wstring wf = utf8ToWstring(folderS);
        if (pathKind(wf) != PathKind::Dir) {
            g_log.error("查找文件: 文件夹不存在 \"" + folderS + "\"");
            g_cfg.File_Findback = {};
            return;
        }
        std::vector<std::wstring> files;
        collectMatches(wf, makePattern(spec), recursive, files, nullptr);
        // 完整路径升序（不区分大小写），保证第N个可复现
        std::sort(files.begin(), files.end(), [](const std::wstring& a, const std::wstring& b) {
            return _wcsicmp(a.c_str(), b.c_str()) < 0;
        });
        g_cfg.File_Findback = {};
        g_cfg.File_Findback.found = !files.empty();
        g_cfg.File_Findback.count = (int)files.size();
        if (n <= (int)files.size()) {
            g_cfg.File_Findback.path = wstringToUtf8(files[n - 1]);
            g_log.info("查找文件: 共 " + std::to_string(files.size()) + " 个匹配，取第 "
                       + std::to_string(n) + " 个: " + g_cfg.File_Findback.path);
        } else {
            g_log.warn("查找文件: 共 " + std::to_string(files.size()) + " 个匹配，第 "
                       + std::to_string(n) + " 个不存在，路径留空");
        }
    }
    // ======== 系统应用 / 文件移动 ========
    else if (action == "文件移动") { // FileMove：源_目标_模式(0复制1移动)_覆盖(默认0)；单文件/文件夹通用
        // 语义（用户确认）：文件→文件夹=放进文件夹；文件夹→文件夹=内容全部移入（重名且不覆盖自动加后缀）；
        //   文件夹→文件=报错；文件→文件(已存在)=覆盖0报错/覆盖1替换；目标不存在=创建为文件夹并放入
        std::string srcS = PP::seg(segs, 0);
        std::string dstS = PP::seg(segs, 1);
        if (srcS.empty() || dstS.empty()) {
            g_log.error("文件移动: 缺少必须参数 源路径/目标路径，跳过执行");
            return;
        }
        int mode = PP::toInt(PP::seg(segs, 2), 0);
        // 覆盖是破坏性参数：拼错（如 flase/on-off）必须报错跳过，不能静默按真处理
        bool overwrite = false;
        if (!PP::parseBoolStrict(PP::seg(segs, 3), false, overwrite)) {
            g_log.error("文件移动: 覆盖参数非法 \"" + PP::seg(segs, 3)
                        + "\"（应为 0/1/true/false），跳过执行");
            return;
        }
        if (mode != 0 && mode != 1) {
            g_log.error("文件移动: 模式无效（0复制 1移动），跳过执行");
            return;
        }
        // 03 护栏：拒绝盘符根/共享根作为源或目标——移动收尾会清扫源目录空目录，
        // 源为根时可能波及整个盘（旧实现还会删文件）
        {
            const std::wstring nsrc0 = normPath(utf8ToWstring(srcS));
            const std::wstring ndst0 = normPath(utf8ToWstring(dstS));
            if (nsrc0.empty() || ndst0.empty()) {
                g_log.error("文件移动: 路径无效，跳过执行");
                return;
            }
            if (isDriveRoot(nsrc0) || isDriveRoot(ndst0)) {
                g_log.error("文件移动: 拒绝以盘符根/共享根作为源或目标，跳过执行");
                return;
            }
        }
        std::wstring ws = utf8ToWstring(srcS), wd = utf8ToWstring(dstS);
        PathKind sk = pathKind(ws);
        if (sk == PathKind::Missing) {
            g_log.error("文件移动: 源不存在 \"" + srcS + "\"");
            return;
        }
        std::wstring ns = normPath(ws), nd = normPath(wd);
        if (!ns.empty() && ns == nd) {
            g_log.error("文件移动: 起始与目的相同，跳过执行");
            return;
        }
        // 目标形态判定（去尾斜杠）
        std::wstring wdTrim = wd;
        while (!wdTrim.empty() && (wdTrim.back() == L'\\' || wdTrim.back() == L'/')) wdTrim.pop_back();
        PathKind dk = wdTrim.empty() ? PathKind::Missing : pathKind(wdTrim);
        if (sk == PathKind::File) {
            if (dk == PathKind::File) {
                // 文件 → 已存在文件：覆盖0报错 / 覆盖1替换
                if (!overwrite) {
                    g_log.error("文件移动: 目标已存在文件且未开启覆盖，跳过执行: \"" + dstS + "\"");
                    return;
                }
                bool ok = (mode == 1) ? moveOneFile(ws, wdTrim, true) : copyOneFile(ws, wdTrim, true);
                if (ok) g_log.info(std::string("文件移动: ") + (mode == 1 ? "移动" : "复制")
                                   + " 文件（覆盖）" + srcS + " -> " + wstringToUtf8(wdTrim));
                else g_log.error("文件移动: 失败（" + winErrText(GetLastError())
                                 + "），源 [" + srcS + "] 目标 [" + dstS + "]");
                return;
            }
            // 文件 → 文件夹（目标已存在目录 / 以\结尾 / 不存在→创建为文件夹）
            ensureParentDirs(wdTrim);
            if (dk == PathKind::Missing) CreateDirectoryW(wdTrim.c_str(), nullptr);
            std::wstring final = wdTrim + L"\\" + pathLeaf(ws);
            if (pathKind(final) == PathKind::File && !overwrite) final = uniqueSuffix(final); // 重名加后缀
            bool ok = (mode == 1) ? moveOneFile(ws, final, overwrite)
                                  : copyOneFile(ws, final, overwrite);
            if (ok) g_log.info(std::string("文件移动: ") + (mode == 1 ? "移动" : "复制")
                               + " 文件 " + srcS + " -> " + wstringToUtf8(final));
            else g_log.error("文件移动: 失败（" + winErrText(GetLastError())
                             + "），源 [" + srcS + "] 目标 [" + dstS + "]");
            return;
        }
        // 文件夹源
        if (dk == PathKind::File) {
            g_log.error("文件移动: 目标是已存在的文件，不能作为文件夹使用，跳过执行: \"" + dstS + "\"");
            return;
        }
        // 目标不存在 → 创建为文件夹；已存在目录 → 内容移入
        ensureParentDirs(wdTrim);
        if (dk == PathKind::Missing) CreateDirectoryW(wdTrim.c_str(), nullptr);
        // 护栏：目标不能位于源文件夹内部（防止自我嵌套）
        if (!nd.empty() && !ns.empty() && nd.size() > ns.size()
            && nd.compare(0, ns.size(), ns) == 0 && nd[ns.size()] == L'\\') {
            g_log.error("文件移动: 目标不能位于源文件夹内部，跳过执行");
            return;
        }
        bool ok = moveDirContentsInto(ws, wdTrim, mode, overwrite);
        if (ok && mode == 1) {
            // 移动收尾只清「已空」目录：搬运期间其它程序新写入的内容不能被删（原 removeDirTree 会连文件一起永久删除）
            const int rmN = removeEmptyDirs(ws);
            if (rmN > 0)
                g_log.info("文件移动: 已清理 " + std::to_string(rmN) + " 个空目录（保留有内容的目录）");
            if (dirState(ws) != DirState::Empty)
                g_log.warn("文件移动: 源目录仍有内容（可能是搬运期间新写入），已保留: \"" + wstringToUtf8(ws) + "\"");
        }
        if (ok) g_log.info(std::string("文件移动: ") + (mode == 1 ? "移动" : "复制")
                           + " 文件夹内容 " + srcS + " -> " + wstringToUtf8(wdTrim));
        else g_log.error("文件移动: 部分失败，源 [" + srcS + "] 目标 [" + dstS + "]");
    }
    // ======== 系统应用 / 文件删除 ========
    else if (action == "文件删除" || action == "FileDelete") {
        // 参数：路径_名称或类型(非必须)_递归(默认0)_保留结构(默认0)
        //   段1 是文件 → 删除该文件（段2 无视）；是目录 → 段2 空=删除整个文件夹，否则按三规则删匹配文件
        //   递归=1 含所有子文件夹；保留结构=0 删完后把变空的子目录一并删除；全部进回收站
        std::string p0 = PP::seg(segs, 0);
        std::string spec = PP::seg(segs, 1);
        // 递归/保留结构是破坏性参数：拼错必须报错跳过，避免 "off"/"flase" 被当递归删除
        bool recursive = false, keepStruct = false;
        if (!PP::parseBoolStrict(PP::seg(segs, 2), false, recursive)) {
            g_log.error("文件删除: 递归参数非法 \"" + PP::seg(segs, 2)
                        + "\"（应为 0/1/true/false），跳过执行");
            return;
        }
        if (!PP::parseBoolStrict(PP::seg(segs, 3), false, keepStruct)) {
            g_log.error("文件删除: 保留结构参数非法 \"" + PP::seg(segs, 3)
                        + "\"（应为 0/1/true/false），跳过执行");
            return;
        }
        if (p0.empty()) {
            g_log.error("文件删除: 缺少必须参数 路径，跳过执行");
            return;
        }
        std::wstring wp = utf8ToWstring(p0);
        // ---- 安全护栏 ----
        std::wstring norm = normPath(wp);
        if (norm.empty()) { g_log.error("文件删除: 路径无效 \"" + p0 + "\""); return; }
        if (isDriveRoot(norm)) { g_log.error("文件删除: 拒绝删除盘符根目录 \"" + p0 + "\""); return; }
        std::wstring exeNorm = normPath(utf8ToWstring(exeDir()));
        if (norm == exeNorm) { g_log.error("文件删除: 拒绝删除 AutoX 所在目录 \"" + p0 + "\""); return; }
        PathKind k = pathKind(wp);
        if (k == PathKind::Missing) { g_log.error("文件删除: 路径不存在 \"" + p0 + "\""); return; }
        std::wstring autoExeNorm = normPath(utf8ToWstring(exeDir() + "\\AutoX.exe"));
        if (k == PathKind::File) {
            if (norm == autoExeNorm) { g_log.error("文件删除: 拒绝删除 AutoX.exe 自身 \"" + p0 + "\""); return; }
            if (recycleDelete(wp))
                g_log.info("文件删除: 已删除（回收站）\"" + p0 + "\"");
            else
                g_log.error("文件删除: 失败（无法放入回收站）: \"" + p0 + "\"");
            return;
        }
        // ---- 目录 ----
        if (spec.empty()) { // 删除整个文件夹
            if (recycleDelete(wp))
                g_log.info("文件删除: 已删除整个文件夹（回收站）\"" + p0 + "\"");
            else
                g_log.error("文件删除: 失败（无法放入回收站）: \"" + p0 + "\"");
            return;
        }
        std::vector<std::wstring> files;
        std::vector<std::wstring> dirs;
        collectMatches(wp, makePattern(spec), recursive, files, &dirs);
        int okN = 0, failN = 0;
        for (auto& f : files) {
            if (normPath(f) == autoExeNorm) {
                g_log.warn("文件删除: 跳过 AutoX.exe 自身 \"" + wstringToUtf8(f) + "\"");
                continue;
            }
            if (recycleDelete(f)) ++okN;
            else { ++failN; g_log.error("文件删除: 失败 \"" + wstringToUtf8(f) + "\""); }
        }
        g_log.info("文件删除: 共 " + std::to_string(files.size()) + " 个匹配，成功 "
                   + std::to_string(okN) + "，失败 " + std::to_string(failN));
        if (!keepStruct && recursive) {
            // 按深度降序，删掉已变空的子目录（含未匹配文件的目录保留）
            std::sort(dirs.begin(), dirs.end(), [](const std::wstring& a, const std::wstring& b) {
                return std::count(a.begin(), a.end(), L'\\') > std::count(b.begin(), b.end(), L'\\');
            });
            int rmN = 0;
            for (auto& d : dirs) {
                // 三态判断：Unknown（无法枚举，权限等）不能当空目录删——否则目录内容会随整目录进回收站
                const DirState st = dirState(d);
                if (st == DirState::Empty) {
                    if (recycleDelete(d)) ++rmN;
                } else if (st == DirState::Unknown) {
                    // 具体错误（权限等）已由 dirState 记 warn，这里只留 debug，避免同一原因两条 WARN
                    g_log.debug("文件删除: 无法判断目录是否为空，已保留: \"" + wstringToUtf8(d) + "\"");
                }
            }
            if (rmN > 0) g_log.info("文件删除: 已清理 " + std::to_string(rmN) + " 个空子目录");
        }
    }
    // ======== 系统应用 / 截图 ========
    else if (action == "截图") { // WindowsScreenshot：保存 PNG/JPEG/BMP，可选复制到剪贴板
        const std::string fmtRaw = PP::seg(segs, 3); // png/jpeg/bmp（空=按文件名扩展名推断，默认 png）
        const bool toClip = PP::toBool(PP::seg(segs, 4), false);
        if (PP::seg(segs, 0).empty() && PP::seg(segs, 1).empty() && PP::seg(segs, 2).empty()
            && fmtRaw.empty() && !toClip) {
            g_log.error("截图: 参数全空，跳过执行");
            return;
        }
        std::string name = PP::seg(segs, 0);   // 文件名（默认 ScreenshotN 防重名）
        std::string dir  = PP::seg(segs, 1);   // 保存路径（默认 exe目录\Screenshot）
        ScreenRect region;
        if (!PP::parseRect(PP::seg(segs, 2), region)) region = {}; // 默认全屏
        // 格式：参数优先，其次按文件名扩展名推断，默认 png
        std::string fmt = fmtRaw;
        std::transform(fmt.begin(), fmt.end(), fmt.begin(),
                       [](unsigned char c) { return (char)std::tolower(c); });
        if (fmt.empty() && name.find('.') != std::string::npos) {
            std::string ext = name.substr(name.find_last_of('.'));
            std::transform(ext.begin(), ext.end(), ext.begin(),
                           [](unsigned char c) { return (char)std::tolower(c); });
            if (ext == ".jpg" || ext == ".jpeg") fmt = "jpeg";
            else if (ext == ".bmp") fmt = "bmp";
            else fmt = "png";
        }
        if (fmt == "jpg") fmt = "jpeg";
        if (fmt != "png" && fmt != "jpeg" && fmt != "bmp") {
            if (!fmtRaw.empty()) g_log.warn("截图: 未知格式 \"" + fmtRaw + "\"，按 png 保存");
            fmt = "png";
        }
        const std::string ext = (fmt == "jpeg") ? ".jpg" : (fmt == "bmp" ? ".bmp" : ".png");
        if (dir.empty()) dir = exeDir() + "\\Screenshot";
        CreateDirectoryW(utf8ToWstring(dir).c_str(), nullptr);
        if (name.empty()) {
            for (int i = 1; i <= 9999; ++i) {
                std::string cand = dir + "\\Screenshot" + std::to_string(i) + ext;
                if (GetFileAttributesW(utf8ToWstring(cand).c_str()) == INVALID_FILE_ATTRIBUTES) {
                    name = "Screenshot" + std::to_string(i) + ext;
                    break;
                }
            }
            if (name.empty()) { g_log.error("截图: 无法生成防重名文件名，跳过执行"); return; }
        } else {
            // 扩展名统一为当前格式（避免 png 内容套 .jpg 名）：有扩展名则替换、无则补
            const size_t dot = name.find_last_of('.');
            const size_t slash = name.find_last_of("\\/");
            if (dot == std::string::npos || (slash != std::string::npos && dot < slash)) name += ext;
            else name = name.substr(0, dot) + ext;
            // %n 自动编号：从 1 开始找第一个未占用的文件名（每次新增图片、不覆盖）
            if (name.find("%n") != std::string::npos) {
                bool found = false;
                for (int i = 1; i <= 99999 && !found; ++i) {
                    std::string cand = name;
                    cand.replace(cand.find("%n"), 2, std::to_string(i));
                    if (GetFileAttributesW(utf8ToWstring(dir + "\\" + cand).c_str()) == INVALID_FILE_ATTRIBUTES) {
                        name = cand;
                        found = true;
                    }
                }
                if (!found) { g_log.error("截图: %n 自动编号超限，跳过执行"); return; }
            }
        }
        cv::Mat screen;
        if (!ImageFinder::captureScreen(region, screen)) { g_log.error("截图: 屏幕截图失败"); return; }
        std::string full = dir + "\\" + name;
        // cv::imwrite 不支持中文路径：先内存编码，再用宽字符写文件
        std::vector<uchar> buf;
        std::vector<int> encParams;
        if (fmt == "jpeg") encParams = { cv::IMWRITE_JPEG_QUALITY, 90 };
        if (cv::imencode(ext, screen, buf, encParams)) {
            std::wstring wf = utf8ToWstring(full);
            HANDLE hf = CreateFileW(wf.c_str(), GENERIC_WRITE, 0, nullptr,
                                    CREATE_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
            if (hf != INVALID_HANDLE_VALUE) {
                DWORD written = 0;
                WriteFile(hf, buf.data(), (DWORD)buf.size(), &written, nullptr);
                CloseHandle(hf);
                if (written == buf.size()) {
                    g_log.info("截图: 已保存 " + full + "（" + fmt + "）");
                    if (toClip) {
                        if (putImageToClipboard(screen)) g_log.info("截图: 已复制到粘贴板");
                        else g_log.warn("截图: 复制到粘贴板失败（可能被其他程序占用）");
                    }
                } else {
                    g_log.error("截图: 保存失败 " + full);
                }
            } else {
                g_log.error("截图: 无法创建文件 " + full);
            }
        } else {
            g_log.error("截图: " + fmt + " 编码失败");
        }
    }
    // ======== 系统应用 / 窗口操作 ========
    else if (action == "窗口操作") { // windowoperation：0激活 1置顶 2最小化 3最大化 4关闭窗口 5不额外操作 6强制关闭 7获取窗口位置 8可见 9隐藏
        std::string title = PP::seg(segs, 0);
        if (title.empty()) { g_log.error("窗口操作: 缺少必须参数 窗口名称，跳过执行"); return; }
        int op = PP::toInt(PP::seg(segs, 1), 5);
        HWND h = FindWindowW(nullptr, utf8ToWstring(title).c_str()); // 完全匹配、区分大小写
        if (!h) {
            g_log.error("窗口操作: 未找到窗口 \"" + title + "\"");
            g_cfg.Window_DataPosition = {};
            return;
        }
        switch (op) {
        case 0:
            ShowWindow(h, SW_RESTORE);
            SetForegroundWindow(h);
            g_log.info("窗口操作: 已激活 \"" + title + "\"");
            break;
        case 1:
            SetWindowPos(h, HWND_TOPMOST, 0, 0, 0, 0, SWP_NOMOVE | SWP_NOSIZE);
            g_log.info("窗口操作: 已置顶 \"" + title + "\"");
            break;
        case 2:
            ShowWindow(h, SW_MINIMIZE);
            g_log.info("窗口操作: 已最小化 \"" + title + "\"");
            break;
        case 3:
            ShowWindow(h, SW_MAXIMIZE);
            g_log.info("窗口操作: 已最大化 \"" + title + "\"");
            break;
        case 4:
            PostMessageW(h, WM_CLOSE, 0, 0);
            g_log.info("窗口操作: 已请求关闭窗口 \"" + title + "\"");
            break;
        case 6: { // 强制关闭（危险操作）：TerminateProcess 终止窗口所属进程
            DWORD pid = 0;
            GetWindowThreadProcessId(h, &pid);
            if (!pid) {
                g_log.error("窗口操作: 强制关闭失败（无法获取进程 PID）\"" + title + "\"");
                break;
            }
            if (pid == GetCurrentProcessId()) {
                g_log.error("窗口操作: 拒绝强制关闭 AutoX 自身进程");
                break;
            }
            HANDLE hp = OpenProcess(PROCESS_TERMINATE | PROCESS_QUERY_LIMITED_INFORMATION, FALSE, pid);
            if (!hp) {
                g_log.error("窗口操作: 强制关闭失败（无法打开进程，可能权限不足）\"" + title + "\"");
                break;
            }
            const BOOL killed = TerminateProcess(hp, 1);
            CloseHandle(hp);
            if (killed) g_log.warn("窗口操作: 已强制关闭进程（危险操作）\"" + title + "\" PID " + std::to_string(pid));
            else g_log.error("窗口操作: 强制关闭失败（TerminateProcess 返回失败）\"" + title + "\"");
            break;
        }
        case 7: { // 获取窗口位置：结果存 Window_DataPosition（XYWH）
            RECT r{};
            GetWindowRect(h, &r);
            g_cfg.Window_DataPosition = { r.left, r.top, r.right - r.left, r.bottom - r.top };
            g_log.info("窗口操作: 窗口位置 X" + std::to_string(r.left) + "Y" + std::to_string(r.top)
                       + "W" + std::to_string(r.right - r.left) + "H" + std::to_string(r.bottom - r.top));
            break;
        }
        case 8:
            ShowWindow(h, SW_SHOW);
            g_log.info("窗口操作: 已显示（可见）\"" + title + "\"");
            break;
        case 9:
            ShowWindow(h, SW_HIDE);
            g_log.info("窗口操作: 已隐藏 \"" + title + "\"");
            break;
        default:
            g_log.info("窗口操作: 找到窗口 \"" + title + "\"（不额外操作）");
            break;
        }
    }
    // ======== 系统窗口 / 窗口状态 ========
    else if (action == "窗口状态") {
        std::string title = PP::seg(segs, 0);
        if (title.empty()) { g_log.error("窗口状态: 缺少必须参数 窗口名称，跳过执行"); return; }
        g_cfg.Window_Statusback = {};
        g_cfg.Window_Statusback.window = title;
        HWND h = FindWindowW(nullptr, utf8ToWstring(title).c_str()); // 完全匹配、区分大小写
        if (!h) {
            g_log.error("窗口状态: 未找到窗口 \"" + title + "\"");
            return;
        }
        g_cfg.Window_Statusback.exists = true;
        g_cfg.Window_Statusback.visible = IsWindowVisible(h) != FALSE;
        g_cfg.Window_Statusback.minimized = IsIconic(h) != FALSE;
        g_cfg.Window_Statusback.topmost = (GetWindowLongPtrW(h, GWL_EXSTYLE) & WS_EX_TOPMOST) != 0;
        g_log.info("窗口状态: \"" + title + "\" 存在=1 可见="
                   + (g_cfg.Window_Statusback.visible ? "1" : "0") + " 最小化="
                   + (g_cfg.Window_Statusback.minimized ? "1" : "0") + " 置顶="
                   + (g_cfg.Window_Statusback.topmost ? "1" : "0"));
    }
    // ======== 其他 / 添加日志（仅供调试）========
    else if (action == "添加日志") {
        std::string text = PP::seg(segs, 0);
        if (text.empty()) { g_log.error("添加日志: 缺少必须参数 日志文本，跳过执行"); return; }
        std::string lv = PP::seg(segs, 1);
        if (lv == "WARN" || lv == "warn") g_log.warn(text);
        else if (lv == "ERROR" || lv == "error") g_log.error(text);
        else if (lv == "DEBUG" || lv == "debug") g_log.debug(text);
        else g_log.info(text);
    }
    else if (action == "goto" || action == "跳转") {
        std::string target = PP::seg(segs, 0);
        if (target.empty()) { g_log.error("goto: 缺少必须参数 步骤ID，跳过执行"); return; }
        m_gotoTarget = target; // 主循环处理：弹出所有栈并跳转
    }
    else if (action == "break") {
        // 跳出循环：弹出当前的 loop 循环（与 goto 区别：goto 弹出所有分支与循环）
        // 实现：找栈顶最近的 LoopFrame → remaining 置 0 + 弹掉其内部所有帧（保留 LoopFrame）→
        //       主循环跳到配对 loopend，由 loopend 正常弹栈。不在任何 loop 内 → 报错跳过该行。
        int idx = -1;
        for (int i = (int)m_stack.size() - 1; i >= 0; --i)
            if (std::holds_alternative<LoopFrame>(m_stack[i])) { idx = i; break; }
        if (idx < 0) {
            g_log.error("break: 不在任何 loop 块内，跳过执行");
            return;
        }
        int loopRow = std::get<LoopFrame>(m_stack[idx]).startRow - 1;
        auto pit = m_loopPairs.find(m_curTable);
        if (pit == m_loopPairs.end()) { g_log.error("break: 内部错误（无配对表），跳过执行"); return; }
        auto it = pit->second.find(loopRow);
        if (it == pit->second.end()) { g_log.error("break: 找不到配对的 loopend，跳过执行"); return; }
        std::get<LoopFrame>(m_stack[idx]).remaining = 0; // 让配对 loopend 弹栈后不再跳回
        m_stack.resize(idx + 1);                          // 弹掉该 loop 内部的所有 if/loop 帧
        m_breakTo = it->second;                           // 主循环跳转到配对 loopend
        g_log.info("break: 跳出当前 loop 循环，前往配对 loopend（数据行索引 " + std::to_string(it->second) + "）");
    }
    else if (action == "调用宏块" || action == "调用块") {
        std::string name = PP::seg(segs, 0);
        if (name.empty()) { g_log.error("调用宏块: 缺少必须参数 块名，跳过执行"); return; }
        m_callTarget = name; // 主循环处理：压栈切入块表
    }
    else if (action == "stop" || action == "强行停止") {
        g_cfg.stop = true;
        // 审计修复：立即释放鼠标/键盘按键，避免停止时仍有按键保持按下
        if (!releaseAllInput()) m_inputFailed = true;
        g_log.warn("执行 stop：直接结束该程序");
    }
    // ======== 系统应用 / 文本写入·文件插入 ========
    else if (action == "文本写入" || action == "FileWrite") {
        // 参数：文件完整路径(必须)_写入内容(必须)_写入模式(0覆盖1追加2插入第N行前)_行号(仅模式2，默认1)
        std::string path = PP::seg(segs, 0);
        std::string content = PP::seg(segs, 1);
        int mode = 0, line = 1;
        g_cfg.File_Writeback = {};
        if (path.empty()) { g_log.error("文本写入: 缺少必须参数 文件完整路径，跳过执行"); return; }
        if (content.empty()) { g_log.error("文本写入: 缺少必须参数 写入内容，跳过执行"); return; }
        // 严格解析模式/行号：段非空但不是完整整数时报错跳过（否则会被静默当成 0=覆盖整文件）
        if (!parseIntStrict(PP::seg(segs, 2), mode)) {
            g_log.error("文本写入: 写入模式 \"" + PP::seg(segs, 2) + "\" 不是整数（0覆盖 1追加 2插入第N行前），跳过执行");
            return;
        }
        if (!parseIntStrict(PP::seg(segs, 3), line)) {
            g_log.error("文本写入: 行号 \"" + PP::seg(segs, 3) + "\" 不是整数，跳过执行");
            return;
        }
        if (mode < 0 || mode > 2) { g_log.error("文本写入: 写入模式无效（0覆盖 1追加 2插入第N行前），跳过执行"); return; }
        if (line < 1) line = 1;
        // 无扩展名自动补 .txt（只看文件名部分，目录名里的点不算）
        if (!hasFileExtension(path)) path += ".txt";
        // 审计修复：反转义只作用于「写入内容」（段1）；路径段（段0）不做任何转义处理，
        // 避免把路径里的 \n / \t 当成换行/制表符改写
        // \n \t 转义为真实换行/制表
        for (size_t p = 0; p + 1 < content.size(); ++p) {
            if (content[p] == '\\' && content[p + 1] == 'n') content.replace(p, 2, "\n");
            else if (content[p] == '\\' && content[p + 1] == 't') content.replace(p, 2, "\t");
        }
        std::wstring wp = utf8ToWstring(path);
        // 审计修复：目标是 UTF-16/32（带 BOM）文件时拒绝写入——按字节写会直接破坏文件结构；
        // GBK 等本地编码不做识别/转换（保持现状，可能形成混合编码，属已知限制）
        {
            std::string head;
            if (readFileHead(wp, head)) {
                TextEncoding enc = detectEncoding(head);
                if (isWideEncoding(enc)) {
                    g_log.error("文本写入: 目标文件是 UTF-16/UTF-32 编码，按字节写入会破坏文件，已跳过（请先另存为 UTF-8）: " + path);
                    return;
                }
            }
        }
        long long written = -1;
        if (mode == 0) {
            written = writeFileAll(wp, content);
        } else if (mode == 1) {
            written = appendFileAll(wp, content);
        } else { // 模式 2：插入第N行前（原行下移，插入自带换行；超出末行=追加到末尾）
            std::string all;
            bool haveFile = readFileAll(wp, all);
            if (!haveFile && GetFileAttributesW(wp.c_str()) != INVALID_FILE_ATTRIBUTES) {
                // 文件存在但读取失败（被占用/权限/超过 64MB）→ 报错跳过，不能当空文件覆盖
                g_log.error("文本写入: 文件存在但读取失败（被占用/权限/过大），跳过执行: " + path);
                return;
            }
            // 保留原文件 BOM 与换行风格（CRLF/LF），避免整文件被改写风格
            std::string bom;
            if (all.size() >= 3 && (unsigned char)all[0] == 0xEF
                && (unsigned char)all[1] == 0xBB && (unsigned char)all[2] == 0xBF) {
                bom = all.substr(0, 3);
                all.erase(0, 3);
            }
            std::vector<std::string> lines = splitLines(all);
            bool tailNl = !all.empty() && all.back() == '\n';
            std::string nl = (all.find("\r\n") != std::string::npos) ? "\r\n" : "\n";
            std::string out;
            int n = (int)lines.size();
            if (n == 0) {
                out = content + nl;
            } else if (line > n) {
                out = all + (tailNl ? "" : nl) + content + nl;
            } else {
                for (int i = 0; i < n; ++i) {
                    if (i == line - 1) out += content + nl;
                    out += lines[i];
                    if (i + 1 < n) out += nl;
                }
                if (tailNl) out += nl;
            }
            out = bom + out;
            written = writeFileAll(wp, out);
        }
        g_cfg.File_Writeback.path = path;
        if (written >= 0) {
            g_cfg.File_Writeback.ok = true;
            g_cfg.File_Writeback.bytes = (int)written;
            g_log.info("文本写入: " + path + "（" + std::to_string(written) + " 字节，模式 "
                       + std::to_string(mode) + "）");
        } else {
            g_log.error("文本写入: 写入失败（" + winErrText(GetLastError()) + "）: " + path);
        }
    }
    // ======== 系统应用 / 文本读取 ========
    else if (action == "文本读取" || action == "FileRead") {
        // 参数：文件完整路径(必须)_读取模式(0全文1第N行2行数)_行号(仅模式1，默认1，-1=倒数第一行)
        std::string path = PP::seg(segs, 0);
        int mode = 0, line = 1;
        g_cfg.File_Readback = {};
        if (path.empty()) { g_log.error("文本读取: 缺少必须参数 文件完整路径，跳过执行"); return; }
        if (!parseIntStrict(PP::seg(segs, 1), mode)) {
            g_log.error("文本读取: 读取模式 \"" + PP::seg(segs, 1) + "\" 不是整数（0全文 1第N行 2行数），跳过执行");
            return;
        }
        if (!parseIntStrict(PP::seg(segs, 2), line)) {
            g_log.error("文本读取: 行号 \"" + PP::seg(segs, 2) + "\" 不是整数，跳过执行");
            return;
        }
        if (mode < 0 || mode > 2) { g_log.error("文本读取: 读取模式无效（0全文 1第N行 2行数），跳过执行"); return; }
        if (!hasFileExtension(path)) path += ".txt";
        std::string all;
        if (!readFileAll(utf8ToWstring(path), all)) {
            g_log.error("文本读取: 文件不存在或读取失败（被占用/权限/超过 64MB）\"" + path + "\"");
            return;
        }
        // 审计修复：UTF-16/32（带 BOM）文件按字节读取会乱码且行切分错误，直接拒绝；
        // GBK 不做转码（保持现状按字节返回），避免改变现有行为
        {
            TextEncoding enc = detectEncoding(all);
            if (isWideEncoding(enc)) {
                g_log.error("文本读取: 文件是 UTF-16/UTF-32 编码，暂不支持（请先另存为 UTF-8）: " + path);
                return;
            }
        }
        std::vector<std::string> lines = splitLines(all);
        int n = (int)lines.size();
        g_cfg.File_Readback.ok = true;
        g_cfg.File_Readback.lines = n;
        if (mode == 0) {
            g_cfg.File_Readback.content = all;
            g_log.info("文本读取: 全文 " + std::to_string(all.size()) + " 字节，共 " + std::to_string(n) + " 行");
        } else if (mode == 1) {
            int idx = (line == -1) ? n : line; // -1 = 倒数第一行
            if (idx < 1 || idx > n) {
                g_cfg.File_Readback.ok = false;
                g_log.error("文本读取: 行号 " + std::to_string(line) + " 超出范围（共 " + std::to_string(n) + " 行）");
                return;
            }
            g_cfg.File_Readback.content = lines[idx - 1];
            g_log.info("文本读取: 第 " + std::to_string(idx) + " 行 = \"" + lines[idx - 1] + "\"");
        } else {
            g_log.info("文本读取: 共 " + std::to_string(n) + " 行（只统计不读内容）");
        }
    }
    else {
        // 非法动作类型：跳过这行任务，然后进行报错日志
        g_log.error("非法动作类型 \"" + action + "\"，跳过这行任务");
    }
}

} // namespace ax
