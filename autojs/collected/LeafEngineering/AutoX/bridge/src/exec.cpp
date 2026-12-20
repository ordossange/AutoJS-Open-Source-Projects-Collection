// ============================================================
// exec.cpp - 子进程执行（CreateProcessW + NUL stdin + 输出文件 + 超时）
// ============================================================
#include "exec.h"

#include <Windows.h>
#include <fstream>
#include <iterator>
#include <thread>

#include "util.h"

namespace ab {

namespace {

// Windows 命令行参数转义（UTF-8 → UTF-16 后引号包裹；内部反斜杠+引号按 CRT 规则处理）
std::wstring quoteArg(const std::string& arg) {
    const std::wstring w = widen(arg); // 必须先转 UTF-16，逐字节强转会把中文参数传成乱码
    std::wstring out = L"\"";
    for (size_t i = 0; i < w.size(); ++i) {
        const wchar_t c = w[i];
        if (c == L'\\') {
            size_t n = 1;
            while (i + n < w.size() && w[i + n] == L'\\') ++n;
            if (i + n < w.size() && w[i + n] == L'"') {
                out.append(n * 2, L'\\');
                out += L'\\';
            } else {
                out.append(n, L'\\');
            }
            i += n - 1;
        } else if (c == L'"') {
            out += L'\\';
            out += L'"';
        } else {
            out += c;
        }
    }
    out += L'"';
    return out;
}

} // namespace

ExecResult runProcess(const std::string& enginePath, const std::vector<std::string>& args,
                      const std::string& workDir, int timeoutMs, const std::string& capturePath,
                      const std::function<void(unsigned long)>& onStart) {
    ExecResult r;
    if (!fileExists(enginePath)) {
        r.error = "引擎不存在: " + enginePath;
        return r;
    }
    std::wstring cmd = quoteArg(enginePath);
    for (auto& a : args) {
        cmd += L' ';
        cmd += quoteArg(a);
    }

    // stdin = NUL，stdout/stderr = 捕获文件（覆盖）
    SECURITY_ATTRIBUTES sa{};
    sa.nLength = sizeof(sa);
    sa.bInheritHandle = TRUE;
    HANDLE hNul = CreateFileW(L"NUL", GENERIC_READ, FILE_SHARE_READ | FILE_SHARE_WRITE, &sa,
                              OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    std::wstring capW = widen(capturePath);
    HANDLE hCap = CreateFileW(capW.c_str(), GENERIC_WRITE, FILE_SHARE_READ | FILE_SHARE_WRITE, &sa,
                              CREATE_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (hNul == INVALID_HANDLE_VALUE || hCap == INVALID_HANDLE_VALUE) {
        if (hNul != INVALID_HANDLE_VALUE) CloseHandle(hNul);
        if (hCap != INVALID_HANDLE_VALUE) CloseHandle(hCap);
        r.error = "创建子进程输出文件失败";
        return r;
    }

    STARTUPINFOW si{};
    si.cb = sizeof(si);
    si.dwFlags = STARTF_USESTDHANDLES | STARTF_USESHOWWINDOW;
    si.wShowWindow = SW_HIDE;
    si.hStdInput = hNul;
    si.hStdOutput = hCap;
    si.hStdError = hCap;
    PROCESS_INFORMATION pi{};
    const std::wstring wd = widen(workDir);
    std::vector<wchar_t> cmdBuf(cmd.begin(), cmd.end());
    cmdBuf.push_back(L'\0');
    const BOOL ok = CreateProcessW(nullptr, cmdBuf.data(), nullptr, nullptr, TRUE,
                                   CREATE_NO_WINDOW, nullptr,
                                   wd.empty() ? nullptr : wd.c_str(), &si, &pi);
    CloseHandle(hNul);
    CloseHandle(hCap);
    if (!ok) {
        r.error = "创建进程失败（错误码 " + std::to_string(GetLastError()) + "）";
        return r;
    }
    r.started = true;
    r.pid = pi.dwProcessId;
    if (onStart) onStart(pi.dwProcessId);
    CloseHandle(pi.hThread);

    const DWORD waitMs = (timeoutMs > 0) ? (DWORD)timeoutMs : INFINITE;
    const DWORD wr = WaitForSingleObject(pi.hProcess, waitMs);
    if (wr == WAIT_TIMEOUT) {
        r.timedOut = true;
        TerminateProcess(pi.hProcess, 1);
        WaitForSingleObject(pi.hProcess, 2000);
    }
    DWORD code = (DWORD)-1;
    GetExitCodeProcess(pi.hProcess, &code);
    r.exitCode = code;
    CloseHandle(pi.hProcess);

    // 只读取捕获文件末尾（最多 256KB）：日志很大时避免整文件读入
    std::ifstream f(capW, std::ios::binary);
    if (f) {
        f.seekg(0, std::ios::end);
        std::streamoff size = static_cast<std::streamoff>(f.tellg());
        if (size < 0) size = 0;
        const std::streamoff keep = 262144;
        const std::streamoff start = size > keep ? size - keep : 0;
        f.clear();
        f.seekg(start, std::ios::beg);
        std::string all((std::istreambuf_iterator<char>(f)), std::istreambuf_iterator<char>());
        r.output = std::move(all);
    }
    return r;
}

} // namespace ab
