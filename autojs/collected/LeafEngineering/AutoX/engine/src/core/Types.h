#pragma once
// ============================================================
// Types.h - 技术存储：枚举与结构体（以思维导图为准）
// ============================================================
#include <string>

namespace ax {

// ---------- 枚举 ----------

// 鼠标按键类型（默认：0 鼠标左键）
enum class MouseButton : int {
    Left   = 0,  // 鼠标左键
    Right  = 1,  // 鼠标右键
    Middle = 2,  // 鼠标中键
};

// 屏幕查询方向（默认：0 上方扫描）
enum class ScanDirection : int {
    Up    = 0,   // 上方扫描（优先取最靠上的匹配）
    Down  = 1,   // 下方扫描
    Left  = 2,   // 左方扫描
    Right = 3,   // 右方扫描
};

// 识别执行方案枚举（默认：0 左键点击）——图片识别与文本识别共用
enum class RecogAction : int {
    Nothing      = -1,  // 什么都不执行
    LeftClick    = 0,   // 左键点击目标中心
    RightClick   = 1,   // 右键点击目标中心
    LeftDouble   = 2,   // 左键双击目标中心
    LeftDown     = 3,   // 左键按下目标中心
    RightDown    = 4,   // 右键按下目标中心
    MoveOnly     = 5,   // 仅移动鼠标到中心
};

// 文本查询方案枚举（默认：0 包含）
enum class TextQueryMode : int {
    Contains = 0,  // 包含（默认，最不易漏）
    Equals   = 1,  // 等于（可带相似度阈值）
    Regex    = 2,  // 正则表达式
};

// 日志分级（默认：正常执行）
enum class LogLevel : int {
    Debug = 0,  // DEBUG 内部细节
    Info  = 1,  // info  成功执行
    Warn  = 2,  // WARN  可恢复的问题
    Error = 3,  // ERROR 严重错误问题
};

// ---------- 结构体 ----------

// XY位置（默认：0, 0）
struct Point {
    int x = 0;  // 存储X
    int y = 0;  // 存储Y
};

// 屏幕位置（默认：0, 0, 0, 0）——查询区域
struct ScreenRect {
    int x = 0;  // 存储X
    int y = 0;  // 存储Y
    int w = 0;  // 存储W
    int h = 0;  // 存储H
};

// 图片反馈（默认：false, X0Y0, 0）
struct ImageFeed {
    bool        found  = false;                    // 是否查找到图片
    Point       pos    = {};                       // 找到的目标地点（图片中心）
    int         count  = 0;                        // 屏幕中适配图片的数量
    int         hit_index = 0;                     // 命中的是第几个目标（0 起；多目标 | 查询用）
};

// 文本反馈（默认：false, X0Y0, X0Y0W0H0, "", 0, 0）
struct TextFeed {
    bool        found  = false;                    // 是否查找到文本
    Point       pos    = {};                       // 找到的目标地点（命中文本中心）
    ScreenRect  rect   = {};                       // 命中文本的矩形
    std::string text;                              // 命中的实际文本
    double      score  = 0.0;                      // 实际相似度（0~1）
    int         count  = 0;                        // 屏幕中适配文本的数量
    int         hit_index = 0;                     // 命中的是第几个目标（0 起；多目标 | 查询用）
    int         process_scheme = 0;                // 文本处理方案枚举（思维导图：0=多栏-按自然段换行 等）
    std::string all_text;                          // 识别到的所有文本（本轮识别的全部内容）
    std::string expr_text;                         // 正则表达式动作的文本结果
    double      expr_number = 0.0;                 // 正则表达式动作的数值结果
};

// 文件查询反馈（默认：false, 0, ""）
struct FileFindFeed {
    bool        found = false;  // 是否找到
    int         count = 0;      // 数量
    std::string path;           // 匹配的完整路径（第N个；未命中为空）
};

// 文件写入反馈（默认：false, 0, ""）——文本写入/文件插入 FileWrite
struct FileWriteFeed {
    bool        ok    = false;  // 是否成功
    int         bytes = 0;      // 写入字节数（UTF-8）
    std::string path;           // 写入的完整路径
};

// 文件读取反馈（默认：false, "", 0）——文本读取 FileRead
struct FileReadFeed {
    bool        ok      = false; // 是否成功
    std::string content;         // 读取内容（模式 2 统计行数时为空）
    int         lines   = 0;     // 文件行数
};

// 窗口状态反馈（默认："", false, false, false, false）——窗口状态 WindowStatus
struct WindowStatusFeed {
    std::string window;          // 查询的窗口名称
    bool        exists    = false; // 是否存在该窗口
    bool        visible   = false; // 是否可见
    bool        minimized = false; // 是否最小化
    bool        topmost   = false; // 是否置顶
};

} // namespace ax
