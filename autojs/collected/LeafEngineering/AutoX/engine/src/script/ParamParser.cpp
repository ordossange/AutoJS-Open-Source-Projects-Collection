#include "script/ParamParser.h"
#include "core/Config.h"
#include <cctype>
#include <cmath>
#include <limits>

namespace ax {

std::vector<std::string> ParamParser::split(const std::string& param) {
    // 按 g_cfg.division 分段；支持双引号包裹的字段（内部可含分隔符，如 "D:\AI_Work\m.txt"）
    std::vector<std::string> out;
    std::string cur;
    bool inQuote = false;
    for (char c : param) {
        if (c == '"') {
            inQuote = !inQuote; // 引号本身不进入字段
        } else if (c == g_cfg.division && !inQuote) {
            out.push_back(cur); cur.clear();
        } else {
            cur += c;
        }
    }
    out.push_back(cur);
    return out;
}

std::string ParamParser::seg(const std::vector<std::string>& segs, size_t i) {
    return i < segs.size() ? segs[i] : std::string{};
}

// 通用：按标记字母解析 "X960Y1650" / "X0Y0W1920H1080"（支持负数）
static bool parseMarked(const std::string& s, const char* marks, int* out, int count) {
    size_t i = 0, n = s.size();
    for (int m = 0; m < count; ++m) {
        if (i >= n || std::toupper((unsigned char)s[i]) != std::toupper((unsigned char)marks[m]))
            return false;
        ++i;
        bool neg = false;
        if (i < n && s[i] == '-') { neg = true; ++i; }
        if (i >= n || !std::isdigit((unsigned char)s[i])) return false;
        // 审计修复：用 long long 累加并逐步检查范围，超 int 直接判格式错误（不再溢出/静默截断）
        long long v = 0;
        while (i < n && std::isdigit((unsigned char)s[i])) {
            int d = s[i++] - '0';
            if (v > (std::numeric_limits<int>::max() - d) / 10)
                return false; // 超出合理坐标范围
            v = v * 10 + d;
        }
        out[m] = (int)(neg ? -v : v);
    }
    return i == n; // 多余字符视为格式错误
}

bool ParamParser::parsePoint(const std::string& s, Point& out) {
    if (s.empty()) return false;
    // 特殊段：使用图片反馈位置（思维导图「图片反馈位置 ImageFeedXY」的代入方式）
    // 支持别名：FEED / 图片反馈位置 / ImageFeedXY
    if (s == "FEED" || s == "feed" || s == "图片反馈位置" || s == "ImageFeedXY") {
        out = g_cfg.image_feedback.pos;
        return true;
    }
    // 文本反馈位置 TextFeedXY 的代入方式
    if (s == "TextFeedXY" || s == "文本反馈位置" || s == "TEXTFEED") {
        out = g_cfg.text_feedback.pos;
        return true;
    }
    int v[2];
    if (!parseMarked(s, "XY", v, 2)) return false;
    if (g_cfg.image_Normalized) {
        // 归一化模式：0~10000 比例坐标 -> 当前屏幕像素（适配不同分辨率）
        // 审计修复2：加虚拟桌面原点（多屏/负坐标时坐标不偏；单屏 origin=0 行为不变）
        out.x = g_cfg.base_origin_x + (int)std::lround((double)v[0] * g_cfg.base_resolution.w / 10000.0);
        out.y = g_cfg.base_origin_y + (int)std::lround((double)v[1] * g_cfg.base_resolution.h / 10000.0);
    } else {
        out.x = v[0];
        out.y = v[1];
    }
    return true;
}

bool ParamParser::parsePointRelative(const std::string& s, Point& out) {
    int v[2];
    if (!parseMarked(s, "XY", v, 2)) return false;
    if (g_cfg.image_Normalized) {
        // 相对位移只按分辨率缩放，不加虚拟桌面原点（否则副屏/负坐标下零偏移也会整屏跳）
        out.x = (int)std::lround((double)v[0] * g_cfg.base_resolution.w / 10000.0);
        out.y = (int)std::lround((double)v[1] * g_cfg.base_resolution.h / 10000.0);
    } else {
        out.x = v[0];
        out.y = v[1];
    }
    return true;
}

bool ParamParser::parseRect(const std::string& s, ScreenRect& out) {
    int v[4];
    if (!parseMarked(s, "XYWH", v, 4)) return false;
    if (g_cfg.image_Normalized) {
        // 归一化模式：区域同样按比例换算（审计修复2：位置加虚拟桌面原点，宽高不加）
        out.x = g_cfg.base_origin_x + (int)std::lround((double)v[0] * g_cfg.base_resolution.w / 10000.0);
        out.y = g_cfg.base_origin_y + (int)std::lround((double)v[1] * g_cfg.base_resolution.h / 10000.0);
        out.w = (int)std::lround((double)v[2] * g_cfg.base_resolution.w / 10000.0);
        out.h = (int)std::lround((double)v[3] * g_cfg.base_resolution.h / 10000.0);
    } else {
        out.x = v[0];
        out.y = v[1];
        out.w = v[2];
        out.h = v[3];
    }
    return true;
}

int ParamParser::toInt(const std::string& s, int def) {
    if (s.empty()) return def;
    try { return std::stoi(s); } catch (...) { return def; }
}

double ParamParser::toDouble(const std::string& s, double def) {
    if (s.empty()) return def;
    try { return std::stod(s); } catch (...) { return def; }
}

bool ParamParser::toBool(const std::string& s, bool def) {
    if (s.empty()) return def;
    // 布尔单元格在 CSV 里是 TRUE/FALSE 文本，这里做完整布尔解析
    std::string v;
    for (char c : s) v += (char)std::tolower((unsigned char)c);
    if (v == "0" || v == "false" || v == "no" || v == "否" || v == "假") return false;
    return true;
}

bool ParamParser::parseBoolStrict(const std::string& s, bool def, bool& out) {
    std::string t = s;
    while (!t.empty() && (t.front() == ' ' || t.front() == '\t')) t.erase(t.begin());
    while (!t.empty() && (t.back() == ' ' || t.back() == '\t')) t.pop_back();
    if (t.empty()) { out = def; return true; }
    std::string v;
    for (char c : t) v += (char)std::tolower((unsigned char)c);
    // 白名单与 UI 复选框/校验一致（0/1/true/false），避免"UI 显示未勾选、引擎按真执行"的不一致
    if (v == "1" || v == "true") { out = true; return true; }
    if (v == "0" || v == "false") { out = false; return true; }
    return false; // 例如 flase/是/off：一律报错跳过，不静默按 true 处理
}

} // namespace ax
