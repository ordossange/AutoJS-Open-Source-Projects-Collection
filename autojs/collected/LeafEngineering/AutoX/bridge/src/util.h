#pragma once
// ============================================================
// util.h - AutoXBridge 小工具（UTF-8/宽字符、base64、时间、路径、文件）
// ============================================================
#include <Windows.h>
#include <bcrypt.h>
#include <chrono>
#include <cstdio>
#include <fstream>
#include <string>
#include <vector>

namespace ab {

inline std::wstring widen(const std::string& s) {
    if (s.empty()) return {};
    int n = MultiByteToWideChar(CP_UTF8, 0, s.c_str(), (int)s.size(), nullptr, 0);
    std::wstring w((size_t)n, L'\0');
    MultiByteToWideChar(CP_UTF8, 0, s.c_str(), (int)s.size(), w.data(), n);
    return w;
}

inline std::string narrow(const std::wstring& w) {
    if (w.empty()) return {};
    int n = WideCharToMultiByte(CP_UTF8, 0, w.c_str(), (int)w.size(), nullptr, 0, nullptr, nullptr);
    std::string s((size_t)n, '\0');
    WideCharToMultiByte(CP_UTF8, 0, w.c_str(), (int)w.size(), s.data(), n, nullptr, nullptr);
    return s;
}

// 本地时间 ISO 8601（带 +08:00；本项目面向中国区使用）
inline std::string nowIso() {
    SYSTEMTIME st{};
    GetLocalTime(&st);
    char buf[40];
    std::snprintf(buf, sizeof(buf), "%04d-%02d-%02dT%02d:%02d:%02d+08:00",
                  st.wYear, st.wMonth, st.wDay, st.wHour, st.wMinute, st.wSecond);
    return buf;
}

inline std::string exeDir() {
    wchar_t buf[MAX_PATH * 2]{};
    GetModuleFileNameW(nullptr, buf, MAX_PATH * 2);
    std::wstring w(buf);
    const size_t pos = w.find_last_of(L"\\/");
    return narrow(pos == std::wstring::npos ? std::wstring() : w.substr(0, pos));
}

inline bool fileExists(const std::string& p) {
    return !p.empty() && GetFileAttributesW(widen(p).c_str()) != INVALID_FILE_ATTRIBUTES;
}

inline bool ensureDir(const std::string& p) {
    if (p.empty()) return false;
    const std::wstring w = widen(p);
    if (CreateDirectoryW(w.c_str(), nullptr)) return true;
    return GetLastError() == ERROR_ALREADY_EXISTS;
}

inline std::string readFileText(const std::string& p) {
    std::ifstream f(widen(p), std::ios::binary);
    if (!f) return {};
    std::string s((std::istreambuf_iterator<char>(f)), std::istreambuf_iterator<char>());
    // 去掉 UTF-8 BOM
    if (s.size() >= 3 && (unsigned char)s[0] == 0xEF && (unsigned char)s[1] == 0xBB &&
        (unsigned char)s[2] == 0xBF)
        s.erase(0, 3);
    return s;
}

inline bool writeFileText(const std::string& p, const std::string& text) {
    const std::wstring wp = widen(p);
    const std::wstring tmp = wp + L".tmp";
    HANDLE h = CreateFileW(tmp.c_str(), GENERIC_WRITE, 0, nullptr, CREATE_ALWAYS,
                           FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return false;
    DWORD written = 0;
    const bool ok = WriteFile(h, text.data(), (DWORD)text.size(), &written, nullptr) &&
                    written == text.size();
    CloseHandle(h);
    if (!ok) {
        DeleteFileW(tmp.c_str());
        return false;
    }
    return MoveFileExW(tmp.c_str(), wp.c_str(), MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH) != FALSE;
}

// 生成 run_id：时间戳（毫秒）+ 随机 4 位十六进制
inline std::string newRunId() {
    const auto ms = std::chrono::duration_cast<std::chrono::milliseconds>(
                        std::chrono::system_clock::now().time_since_epoch())
                        .count();
    unsigned r = 0;
    BCryptGenRandom(nullptr, (PUCHAR)&r, sizeof(r), BCRYPT_USE_SYSTEM_PREFERRED_RNG);
    char buf[48];
    std::snprintf(buf, sizeof(buf), "run_%lld_%04x", (long long)ms, r & 0xFFFF);
    return buf;
}

inline std::string base64Encode(const std::vector<unsigned char>& data) {
    static const char* kTable =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    std::string out;
    out.reserve((data.size() + 2) / 3 * 4);
    size_t i = 0;
    for (; i + 2 < data.size(); i += 3) {
        const unsigned v = (unsigned)data[i] << 16 | (unsigned)data[i + 1] << 8 | data[i + 2];
        out += kTable[(v >> 18) & 63];
        out += kTable[(v >> 12) & 63];
        out += kTable[(v >> 6) & 63];
        out += kTable[v & 63];
    }
    if (i < data.size()) {
        unsigned v = (unsigned)data[i] << 16;
        const bool two = (i + 1 < data.size());
        if (two) v |= (unsigned)data[i + 1] << 8;
        out += kTable[(v >> 18) & 63];
        out += kTable[(v >> 12) & 63];
        out += two ? kTable[(v >> 6) & 63] : '=';
        out += '=';
    }
    return out;
}

inline std::string toLower(std::string s) {
    for (char& c : s) c = (char)std::tolower((unsigned char)c);
    return s;
}

inline bool startsWith(const std::string& s, const std::string& p) {
    return s.size() >= p.size() && s.compare(0, p.size(), p) == 0;
}

// 规范化路径：GetFullPathName（消 ..、补全绝对路径）+ 小写，供白名单/去重比较
inline std::string normalizePath(const std::string& p) {
    if (p.empty()) return {};
    wchar_t buf[MAX_PATH * 4]{};
    const DWORD n = GetFullPathNameW(widen(p).c_str(), MAX_PATH * 4, buf, nullptr);
    if (n == 0 || n >= MAX_PATH * 4) return toLower(p);
    return toLower(narrow(std::wstring(buf, n)));
}

// 进程名（不含路径，小写）
inline std::string processNameOf(DWORD pid) {
    HANDLE h = OpenProcess(PROCESS_QUERY_LIMITED_INFORMATION, FALSE, pid);
    if (!h) return {};
    wchar_t buf[MAX_PATH * 2]{};
    DWORD n = MAX_PATH * 2;
    std::string name;
    if (QueryFullProcessImageNameW(h, 0, buf, &n)) {
        const std::wstring w(buf, n);
        const size_t pos = w.find_last_of(L"\\/");
        name = narrow(pos == std::wstring::npos ? w : w.substr(pos + 1));
        name = toLower(name);
    }
    CloseHandle(h);
    return name;
}

} // namespace ab
