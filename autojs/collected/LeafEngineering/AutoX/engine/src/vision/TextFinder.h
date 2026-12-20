#pragma once
// ============================================================
// TextFinder - 文本识别（本地双引擎：Win-OCR / Umi-OCR(本地HTTP)）
//   参数（思维导图）：
//     文本(必填)_识别执行方案_文本查询方案(0包含1等于2正则)_阈值(默认1)
//     _方向_区域(默认全屏)_第N个_轮询间隔_超时_文本处理方案(0-7)_语言(默认zh-Hans)
//   返回值：文本反馈结构体（同时覆盖全局 g_cfg.text_feedback）
// ============================================================
#include <string>
#include "core/Types.h"

namespace ax {

class TextFinder {
public:
    struct Options {
        RecogAction   action       = RecogAction::LeftClick; // 找到后执行操作
        TextQueryMode queryMode    = TextQueryMode::Contains; // 默认 0 = 包含
        double        threshold    = -1.0;   // 匹配值阈值（<0 用全局默认 1.0）
        ScanDirection direction    = ScanDirection::Up;      // 查询方向
        ScreenRect    region       = {};     // 查询区域，w/h 为 0 表示全屏
        int           pickIndex    = 1;      // 点击第N个（1 = 按查询方向的第一个）
        double        pollInterval = -1.0;   // 轮询间隔（<0 用全局静态数据）
        double        timeout      = -1.0;   // 查找超时（<0 用全局默认超时）
        int           processScheme = -1;    // 文本处理方案枚举 0-7（<0 用全局配置）
        std::string   language;              // 语言：空/0=zh-Hans，1=zh-Hant，2=en-US，或直接填语言代码
    };

    // 主入口：按全局配置 text_model 分发到本地引擎（0=Umi-OCR 默认 / 1=Win-OCR）
    static TextFeed find(const std::string& query, const Options& opt);

    // 当前配置是否为 Umi-OCR 引擎（思维导图流程：配平成功后先运行引擎）
    static bool isUmiEngine();
    // 若配置为 Umi-OCR：确保引擎已启动（静默后台），程序退出时配合 shutdownUmiIfNeeded 关闭
    static void ensureUmiEngine();
    // 程序退出时调用：按配置「运行结束自动关闭Umi」退出 Umi 引擎
    static void shutdownUmiIfNeeded();

    // ---- 图像模型接口 ----
    // Win-OCR 引擎（本地，已实现）
    static TextFeed findViaOcr(const std::string& query, const Options& opt);
    // Umi-OCR（本地 HTTP 服务 127.0.0.1:1224，PaddleOCR 引擎）
    static TextFeed findViaUmiOcr(const std::string& query, const Options& opt);
};

} // namespace ax
