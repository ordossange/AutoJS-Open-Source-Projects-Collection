#pragma once
// ============================================================
// ImageFinder - 图片识别（OpenCV matchTemplate）
//   参数（思维导图）：图片名称(必填) / 执行方案枚举 / 匹配阈值 /
//                    查询方向 / 查询区域(默认全屏) / 点击第N个 /
//                    轮询间隔(默认0.5秒) / 查找超时(默认60秒)
//   素材路径：exe 目录 与 exe目录/image 下寻找
//   返回值：图片反馈结构体（同时覆盖全局 g_cfg.image_feedback）
// ============================================================
#include <string>
#include <opencv2/core.hpp>
#include "core/Types.h"

namespace ax {

class ImageFinder {
public:
    struct Options {
        RecogAction   action    = RecogAction::LeftClick; // 找到后执行操作
        double        threshold = -1.0;   // 匹配值阈值（<0 用全局默认 0.8）
        ScanDirection direction = ScanDirection::Up;      // 查询方向
        ScreenRect    region    = {};     // 查询区域，w/h 为 0 表示全屏
        int           pickIndex = 1;      // 点击第N个（1 = 按查询方向的第一个）
        double        pollInterval = 0.5; // 轮询间隔，默认 0.5 秒
        double        timeout      = -1.0;// 查找超时（<0 用全局默认 60 秒）
    };

    // 查找并按执行方案行动；结果写入返回值与 g_cfg.image_feedback
    static ImageFeed find(const std::string& imageName, const Options& opt);

    // 审计修复：把请求的截图区域规范化为实际截图区域（虚拟桌面；越界/零尺寸回退全屏）
    static ScreenRect resolveCaptureRect(const ScreenRect& region);

    // 屏幕截图（区域，w/h 为 0 表示全屏）。返回是否成功。
    static bool captureScreen(const ScreenRect& region, cv::Mat& outBgr);

    // 在 exe 目录与 exe目录/image 下解析图片完整路径
    static std::string resolveImagePath(const std::string& imageName);
};

} // namespace ax
