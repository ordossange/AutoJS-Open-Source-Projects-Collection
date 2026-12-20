#pragma once
// ============================================================
// ParamParser - 参数串编码规则
//   坐标格式:  X960Y1650（支持负数 X-5Y500）
//   区域格式:  X0Y0W1920H1080
//   多段分隔:  下划线 _ 段内顺序固定，空段取默认值（分隔符可在 Config 替换）
//   特殊段:    "FEED" 表示使用全局图片反馈的位置
// ============================================================
#include <string>
#include <vector>
#include "core/Types.h"

namespace ax {

class ParamParser {
public:
    // 按分隔符拆段（保留空段）
    static std::vector<std::string> split(const std::string& param);

    // 取第 i 段（越界返回空串 = 取默认）
    static std::string seg(const std::vector<std::string>& segs, size_t i);

    // 解析坐标段 "X960Y1650" / "FEED"；成功返回 true
    static bool parsePoint(const std::string& s, Point& out);

    // 解析相对位移段 "X100Y-50"：归一化模式下按分辨率缩放，但不加虚拟桌面原点
    static bool parsePointRelative(const std::string& s, Point& out);

    // 解析区域段 "X0Y0W1920H1080"；成功返回 true
    static bool parseRect(const std::string& s, ScreenRect& out);

    // 数值解析：段为空返回默认值
    static int    toInt   (const std::string& s, int def);
    static double toDouble(const std::string& s, double def);
    static bool   toBool  (const std::string& s, bool def);

    // 严格布尔解析（破坏性参数用：覆盖/递归/保留结构）：
    // 只接受明确真/假白名单（1/0/true/false/是/否/开/关/on/off…，允许首尾空格）；
    // 空串 = 用 def 并返回 true；无法识别返回 false（调用方应报错跳过该行）。
    static bool parseBoolStrict(const std::string& s, bool def, bool& out);
};

} // namespace ax
