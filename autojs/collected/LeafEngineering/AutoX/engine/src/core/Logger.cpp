#include "core/Logger.h"
#include "core/Config.h"
#include <Windows.h>
#include <ShlObj.h>
#include <chrono>
#include <ctime>
#include <cstdio>

namespace ax {

Logger g_log;

// xlsx 读写全局互斥（定义）
std::mutex g_xlsxIoMutex;

// ---------------- 工具函数 ----------------

std::string nowTimeStr() {
    auto now = std::chrono::system_clock::now();
    std::time_t t = std::chrono::system_clock::to_time_t(now);
    std::tm tm{};
    localtime_s(&tm, &t);
    char buf[32];
    std::snprintf(buf, sizeof(buf), "%04d-%02d-%02d %02d:%02d:%02d",
                  tm.tm_year + 1900, tm.tm_mon + 1, tm.tm_mday,
                  tm.tm_hour, tm.tm_min, tm.tm_sec);
    return buf;
}

std::string exeDir() {
    wchar_t path[MAX_PATH]{};
    GetModuleFileNameW(nullptr, path, MAX_PATH);
    std::wstring ws(path);
    auto pos = ws.find_last_of(L"\\/");
    if (pos != std::wstring::npos) ws.resize(pos);
    return wstringToUtf8(ws);
}

std::string wstringToUtf8(const std::wstring& w) {
    if (w.empty()) return {};
    int len = WideCharToMultiByte(CP_UTF8, 0, w.data(), (int)w.size(), nullptr, 0, nullptr, nullptr);
    std::string out(len, '\0');
    WideCharToMultiByte(CP_UTF8, 0, w.data(), (int)w.size(), out.data(), len, nullptr, nullptr);
    return out;
}

std::string winErrText(unsigned long code) {
    wchar_t* buf = nullptr;
    DWORD n = FormatMessageW(FORMAT_MESSAGE_ALLOCATE_BUFFER | FORMAT_MESSAGE_FROM_SYSTEM
                             | FORMAT_MESSAGE_IGNORE_INSERTS,
                             nullptr, code, MAKELANGID(LANG_NEUTRAL, SUBLANG_DEFAULT),
                             (LPWSTR)&buf, 0, nullptr);
    if (n == 0 || !buf) return "错误码 " + std::to_string(code);
    std::wstring w(buf, n);
    // 去掉结尾换行符
    while (!w.empty() && (w.back() == L'\r' || w.back() == L'\n' || w.back() == L' ')) w.pop_back();
    LocalFree(buf);
    return wstringToUtf8(w);
}

std::wstring utf8ToWstring(const std::string& s) {
    if (s.empty()) return {};
    int len = MultiByteToWideChar(CP_UTF8, 0, s.data(), (int)s.size(), nullptr, 0);
    std::wstring out(len, L'\0');
    MultiByteToWideChar(CP_UTF8, 0, s.data(), (int)s.size(), out.data(), len);
    return out;
}

static const char* levelTag(LogLevel lv) {
    switch (lv) {
    case LogLevel::Info:  return "info ";
    case LogLevel::Warn:  return "WARN ";
    case LogLevel::Error: return "ERROR";
    case LogLevel::Debug: return "DEBUG";
    // 审计修复：删除 switch 之后不可达的 return "info "，改为 default 兜底非法枚举值
    default:              return "info ";
    }
}

// 审计修复：逐级创建目录（原实现只建一级，父目录不存在时日志目录建不出来）
static bool ensureDirectory(const std::wstring& path) {
    if (path.empty()) return false;
    std::wstring cur;
    size_t i = 0;
    // UNC 路径：保留 \\server\share 前缀
    if (path.size() >= 2 && path[0] == L'\\' && path[1] == L'\\') {
        size_t first = path.find(L'\\', 2);
        if (first == std::wstring::npos) return false; // 非法 UNC
        size_t second = path.find(L'\\', first + 1);
        if (second == std::wstring::npos) { // \\server\share 本身：共享根不可创建，仅校验
            cur = path;
            i = path.size();
        } else {
            cur = path.substr(0, second);
            i = second;
        }
    }
    for (; i < path.size(); ++i) {
        wchar_t c = path[i];
        if (c == L'\\' || c == L'/') {
            if (cur.size() == 2 && cur[1] == L':') { cur += c; continue; } // 盘符根（如 D: 加反斜杠）
            if (cur.empty()) continue;
            if (GetFileAttributesW(cur.c_str()) == INVALID_FILE_ATTRIBUTES) {
                if (!CreateDirectoryW(cur.c_str(), nullptr) && GetLastError() != ERROR_ALREADY_EXISTS)
                    return false;
            }
        }
        cur += c;
    }
    if (!cur.empty() && GetFileAttributesW(cur.c_str()) == INVALID_FILE_ATTRIBUTES) {
        if (!CreateDirectoryW(cur.c_str(), nullptr) && GetLastError() != ERROR_ALREADY_EXISTS)
            return false;
    }
    DWORD attr = GetFileAttributesW(path.c_str());
    return attr != INVALID_FILE_ATTRIBUTES && (attr & FILE_ATTRIBUTE_DIRECTORY) != 0;
}

// ---------------- Logger ----------------

bool Logger::open(const std::string& dir, const std::string& tableName) {
    std::lock_guard<std::mutex> lk(m_mutex);

    // 审计修复：开头清流状态；上次打开失败留下的 failbit 不会被新的 open 成功清除
    m_file.clear();
    // 支持重复调用（如配置表覆盖日志目录后重开）：先关旧文件
    if (m_file.is_open()) m_file.close();
    m_filePath.clear();

    std::string d = dir.empty() ? (exeDir() + "\\log") : dir;
    // 审计修复：逐级创建目录；创建失败不再静默，输出调试信息并返回错误
    std::wstring wd = utf8ToWstring(d);
    if (!ensureDirectory(wd)) {
        std::wstring msg = L"AutoX 日志: 无法创建日志目录 " + wd + L"\n";
        OutputDebugStringW(msg.c_str());
        return false;
    }

    // 文件名 AutoX_Log.TXT，X 自动递增避开已有文件
    std::string file;
    bool found = false;
    for (int i = 1; i < 1000; ++i) {
        file = d + "\\Auto" + std::to_string(i) + "_Log.TXT";
        if (GetFileAttributesW(utf8ToWstring(file).c_str()) == INVALID_FILE_ATTRIBUTES) {
            found = true;
            break;
        }
    }
    if (!found) {
        // 审计修复：1..999 都存在时用时间戳后缀新建文件，避免追加到已有 Auto999 中间写 BOM
        SYSTEMTIME st{};
        GetLocalTime(&st);
        char stamp[32];
        std::snprintf(stamp, sizeof(stamp), "%04d%02d%02d_%02d%02d%02d",
                      st.wYear, st.wMonth, st.wDay, st.wHour, st.wMinute, st.wSecond);
        for (int n = 0; n < 1000; ++n) {
            std::string suffix = (n == 0) ? std::string() : ("_" + std::to_string(n));
            file = d + "\\Auto999_" + std::string(stamp) + suffix + "_Log.TXT";
            if (GetFileAttributesW(utf8ToWstring(file).c_str()) == INVALID_FILE_ATTRIBUTES)
                break;
        }
    }

    // 用宽字符路径打开：中文路径（如“桌面\AutoX发布版”）下窄字符会乱码导致建不出文件
    std::wstring wpath = utf8ToWstring(file);
    m_file.open(wpath.c_str(), std::ios::out | std::ios::app | std::ios::binary);
    if (!m_file.is_open()) {
        // 审计修复：打开失败不再被吞掉（UI 是 GUI 子系统，用 OutputDebugStringW 提示）
        std::wstring msg = L"AutoX 日志: 打开失败 " + wpath + L"\n";
        OutputDebugStringW(msg.c_str());
        return false;
    }
    m_filePath = file; // 记录当前日志文件路径（供「自动打开日志」等使用）

    // 审计修复：UTF-8 BOM 只在文件为空（新建）时写入，追加已有文件时不再写到文件中间
    WIN32_FILE_ATTRIBUTE_DATA fad{};
    bool emptyFile = false;
    if (GetFileAttributesExW(wpath.c_str(), GetFileExInfoStandard, &fad))
        emptyFile = (fad.nFileSizeHigh == 0 && fad.nFileSizeLow == 0);
    if (emptyFile) m_file << "\xEF\xBB\xBF";

    // 分隔表头：时间 + 表格名
    m_file << "\n========== " << nowTimeStr()
           << "  " << (tableName.empty() ? "(未指定表格)" : tableName)
           << " ==========\n";
    m_file.flush();
    return true;
}

void Logger::setTableName(const std::string& tableName) {
    if (tableName.empty()) return;
    log(LogLevel::Info, "目标表格: " + tableName);
}

void Logger::log(LogLevel level, const std::string& msg) {
    if ((int)level < (int)g_cfg.log_level) return;
    std::lock_guard<std::mutex> lk(m_mutex);
    std::string line = "[" + nowTimeStr() + "] [" + levelTag(level) + "] " + msg + "\n";
    if (m_file.is_open()) {
        m_file << line;
        m_file.flush();
    }
    // 控制台同步输出（控制台编码问题不影响日志文件内容）
    // 审计修复：UI 版是 GUI 子系统，stdout 句柄无效；仅在确实有有效输出句柄时才写
    static const bool s_stdoutValid = [] {
        HANDLE h = GetStdHandle(STD_OUTPUT_HANDLE);
        if (h == nullptr || h == INVALID_HANDLE_VALUE) return false;
        return GetFileType(h) != FILE_TYPE_UNKNOWN;
    }();
    if (s_stdoutValid) std::fputs(line.c_str(), stdout);
}

} // namespace ax
