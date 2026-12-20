#pragma once
// ============================================================
// exec.h - 启动 AutoX 引擎子进程（stdin=NUL，输出重定向到文件，支持超时强杀）
// ============================================================
#include <functional>
#include <string>
#include <vector>

namespace ab {

struct ExecResult {
    bool started = false;   // 是否成功启动
    bool timedOut = false;  // 是否超时被强杀
    unsigned long pid = 0;  // 子进程 PID（stop 用）
    unsigned long exitCode = (unsigned long)-1;
    std::string output;     // stdout+stderr 合并（截断）
    std::string error;      // 启动失败原因
};

// enginePath 与 args 逐项转义后拼接命令行；workDir 为工作目录；
// stdin 指向 NUL 设备（引擎出错时不会等待按键）；stdout/stderr 重定向到 capturePath。
// timeoutMs<=0 表示不限时；超时则 TerminateProcess 并置 timedOut。
// onStart 在进程创建成功后立即回调（传出 PID，供取消使用）。
ExecResult runProcess(const std::string& enginePath, const std::vector<std::string>& args,
                      const std::string& workDir, int timeoutMs, const std::string& capturePath,
                      const std::function<void(unsigned long)>& onStart = {});

} // namespace ab
