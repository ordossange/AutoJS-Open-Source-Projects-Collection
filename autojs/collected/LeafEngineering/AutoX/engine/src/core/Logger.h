#pragma once
// ============================================================
// Logger - 运行日志
//   存储介质: TXT 纯文本 / UTF-8 / 追加模式
//   文件名格式: AutoX_Log.TXT（X 是数字，自动递增）
//   每次启动写一行分隔表头（时间 + 表格名）
// ============================================================
#include <string>
#include <fstream>
#include <mutex>
#include "core/Types.h"

namespace ax {

class Logger {
public:
    // 打开日志文件。dir 为空则用 exe目录/log。
    // tableName 用于分隔表头（可为空，打开时还没加载表格）。
    bool open(const std::string& dir, const std::string& tableName = "");
    void setTableName(const std::string& tableName); // 补写一次表头

    void log(LogLevel level, const std::string& msg);

    void info (const std::string& msg) { log(LogLevel::Info,  msg); }
    void warn (const std::string& msg) { log(LogLevel::Warn,  msg); }
    void error(const std::string& msg) { log(LogLevel::Error, msg); }
    void debug(const std::string& msg) { log(LogLevel::Debug, msg); }

    // 当前日志文件完整路径（未打开时为空串）
    // 审计修复：改为按值返回（内部加锁拷贝），避免调用方持有内部引用时与 open() 重开竞争
    std::string currentFile() const {
        std::lock_guard<std::mutex> lk(m_mutex);
        return m_filePath;
    }

private:
    std::ofstream m_file;
    std::string   m_filePath;
    mutable std::mutex m_mutex; // 审计修复：currentFile() const 需要加锁
};

// 全局唯一实例
extern Logger g_log;

// 工具：当前时间字符串 "YYYY-MM-DD HH:MM:SS"
std::string nowTimeStr();
// 工具：exe 所在目录
std::string exeDir();
// 工具：宽 UTF-16 -> UTF-8
std::string wstringToUtf8(const std::wstring& w);
// 工具：UTF-8 -> 宽 UTF-16
std::wstring utf8ToWstring(const std::string& s);
// 工具：Win32 错误码 -> 系统中文描述（FormatMessage 结果；失败返回原码字符串）
std::string winErrText(unsigned long code);

// xlsx 读写全局互斥：保存（tar 解包/重打包覆盖）与运行/加载（tar 解包转换）
// 串行化，防止并发访问把表格搞坏
extern std::mutex g_xlsxIoMutex;

} // namespace ax
