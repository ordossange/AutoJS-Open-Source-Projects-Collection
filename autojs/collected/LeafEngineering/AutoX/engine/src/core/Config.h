#pragma once
// ============================================================
// Config - 全局静态数据（思维导图「全局静态数据」一节）
// ============================================================
#include <atomic>
#include <string>
#include "core/Types.h"

namespace ax {

struct Config {
    // ---------- 基础层面 / 基础 ----------
    double      speed_scale        = 1.0;    // 全局速度倍率，默认 1.0
    std::string clipboard_encoding = "UTF-8";// 剪贴板编码，默认 UTF-8
    ScreenRect  base_resolution    = {};     // 当前分辨率（初始化时填充）
    // 审计修复2：虚拟桌面左上角原点（可为负）。归一化坐标 = 原点 + 比例*宽高；
    // 单屏时 origin 为 0，与旧版行为一致。
    int         base_origin_x      = 0;
    int         base_origin_y      = 0;

    // ---------- 基础层面 / 鼠标 ----------
    double default_move_duration   = 0.1;    // 默认鼠标移动耗时 0.1 秒
    double default_click_interval  = 0.1;    // 默认点击间隔 0.1 秒
    int    mouse_wheel_delta       = 120;    // 滚轮每格滚动量，默认 120

    // ---------- 基础层面 / 键盘 ----------
    double default_key_interval    = 0.05;   // 默认键盘按键间隔 0.05 秒
    int    text_interval_ms        = 30;     // 文本输入每字间隔（毫秒）

    // ---------- 基础层面 / 图片识别 ----------
    double image_defaultconfidence = 0.8;  // 默认图像匹配度 0.8（思维导图命名）
    double image_pollinginterval  = 1.0;   // 图片识别间隔（秒）（思维导图命名）
    double image_timeout          = 10.0;  // 默认图片轮询超时（秒）（思维导图命名 image_timeout）

    // ---------- 基础层面 / 文本识别 ----------
    double text_defaultconfidence = 1.0;  // 默认文本匹配度 1（100%）（思维导图命名）
    double text_pollinginterval  = 3.0;   // 文本识别间隔（秒）（思维导图命名）
    double text_timeout          = 10.0;  // 默认文本轮询超时（秒）（思维导图命名 text_timeout）

    // ---------- 基础层面 / 日志 ----------
    std::string log_path     = "";           // 日志存放目录（空 = exe目录\Log，初始化时填充）
    std::string log_encoding = "UTF-8";      // 日志编码
    LogLevel    log_level    = LogLevel::Info; // 日志级别

    // ---------- 运行层面 / 图片识别 ----------
    ImageFeed image_feedback; // 图片反馈：全局唯一变量，每次使用都会被覆盖
    std::string image_dir;   // 图片素材目录（空 = 默认 exe目录 与 exe目录\image）
    bool   image_Normalized = false; // 归一化坐标：表格 XY 按 0~10000 比例换算到当前屏幕（思维导图命名）
    bool   image_optimization = false; // 识图性能优化：命中一个即结束识别（忽略第N个与多实例检测）（思维导图命名）

    // ---------- 运行层面 / 文本识别 ----------
    std::string text_model = "Umi-OCR";    // 图像模型（默认 0 Umi-OCR 本地）：0=Umi-OCR / 1=Win-OCR（均为本地）
    int         text_process_scheme = 0; // 文本处理方案（默认 0 多栏-按自然段换行；即 Umi-OCR 的 tbpu.parser）
    bool        text_closeOCR = true;    // 自动关闭 Umi-OCR 模型（Text_closeOCR）：程序退出时关闭由本程序启动的 Umi-OCR
    TextFeed text_feedback;            // 文本反馈：全局唯一变量，每次使用都会被覆盖

    // ---------- 运行层面 / 文件操作 ----------
    FileFindFeed  File_Findback;          // 文件查询反馈：全局唯一变量，每次使用都会被覆盖（思维导图命名）
    FileWriteFeed File_Writeback;         // 文件写入反馈：全局唯一变量，每次使用都会被覆盖（思维导图命名）
    FileReadFeed  File_Readback;          // 文件读取反馈：全局唯一变量，每次使用都会被覆盖（思维导图命名）

    // ---------- 运行层面 / 窗口状态 ----------
    WindowStatusFeed Window_Statusback;   // 窗口状态反馈：全局唯一变量，每次使用都会被覆盖（思维导图命名）

    // ---------- 运行层面 / Excel表格 ----------
    std::string Excel_Path;                  // 目标Excel表格的地址
    std::string Excel_Name;                  // 目标Excel表格的名称
    std::string Excel_CSVpath;               // Excel转换CSV路径（空 = exe目录\Temp\ExcelTemp_<PID>.CSV，初始化时填充）
    int         Excel_ID = 0;                // 当前执行的物理ID（数据行从 0 开始）
    // 正在运行的行快照（思维导图「未公开数据 / Excel表格」，每处理一行时填充）
    std::string Excel_stepID;                // 正在运行的步骤ID
    std::string ProcessControl;              // 正在运行的流程控制
    std::string Action;                      // 正在运行的行为动作
    double      PreExecutionDelay = 0.0;     // 正在运行的执行前延迟
    std::string Parameter;                   // 正在运行的参数
    double      PostExecutionDelay = 0.0;    // 正在运行的执行后延迟
    int         NumberofIterations = 0;      // 正在运行的循环次数（本行内联）
    std::string Remark;                      // 正在运行的用法备注

    // ---------- 运行层面 / 参数分隔符 ----------
    char division = '_';                     // 参数列表默认 _ 分隔，可替换

    // ---------- 运行层面 / 调度 ----------
    double startup_delay     = 3.0;          // 启动延迟（秒）：开始执行前等待，留时间切窗口
    std::string startup_InitialID = "S001";  // 运行起始ID：从指定步骤ID开始往下运行（找不到按默认 S001 从头）
    int    run_rounds        = 1;            // 整体循环次数；-1 = 无限循环；0 = 无效（报错写日志）；>0 = 循环 N 次
    bool   clean_csv_after_run = true;       // 运行完是否清理临时 CSV
    bool   log_auto_open     = false;        // 运行结束后自动打开日志文件（方便调试）（思维导图命名）
    bool   notify_sound      = true;         // 运行结束后播放电脑默认提示音（提醒）
    bool   ui_open           = true;         // 是否使用 Imgui（配置表「是否使用Imgui」）：True=打开界面从界面运行；False=直接运行（默认 True）
    bool   ui_concealCmd     = true;         // 引擎是否替代cmd：True=直接不显示 cmd 界面（UI 版为 GUI 子系统）；False=启动时创建 cmd 窗口（调试）
    bool   run_save          = false;        // 运行前保存文件(Imgui)：True=运行前保存所有文件；False=编辑器内容直接生成 CSV 运行（思维导图命名）
    ScreenRect Window_DataPosition = {};     // 获取窗口位置：全局唯一变量，每次使用都会被覆盖（思维导图命名）

    // ---------- 其他 / 停止stop ----------
    std::atomic<bool> stop{ false };          // 默认假；按下停止热键后置 true 停止运行（跨线程，用 atomic）
    int  stop_hotkey = 0x1B;                 // 停止热键 VK 键码（默认 0x1B = ESC）

    // 初始化电脑相关数据（分辨率等）
    void initSystemInfo();
};

// 全局唯一实例
extern Config g_cfg;

} // namespace ax
