#include "script/ConfigLoader.h"
#include "script/XlsxToCsv.h"
#include "script/CsvLoader.h" // parseCsvRecords：按 CSV 记录解析（配置单元格内换行不拆行）
#include "core/Config.h"
#include "core/Logger.h"
#include "input/Keyboard.h"
#include <Windows.h>
#include <fstream>
#include <sstream>
#include <algorithm>
#include <cctype>
#include <cerrno>
#include <cmath>
#include <climits>
#include <cstdlib>

namespace ax {

static std::string lower(std::string s) {
    std::transform(s.begin(), s.end(), s.begin(), ::tolower);
    return s;
}

static std::string trim(const std::string& s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    if (a == std::string::npos) return {};
    size_t b = s.find_last_not_of(" \t\r\n");
    return s.substr(a, b - a + 1);
}

// 解析浮点；失败返回 false。
// P2-2：必须完整消费整个字符串（3abc 不再按 3 生效），且拒绝 inf/nan/溢出。
static bool toDouble(const std::string& s, double& out) {
    if (s.empty()) return false;
    errno = 0;
    char* end = nullptr;
    const double v = std::strtod(s.c_str(), &end);
    if (end == s.c_str() || *end != '\0' || errno == ERANGE || !std::isfinite(v)) return false;
    out = v;
    return true;
}

// 解析整数；失败返回 false。P2-2：完整消费 + 范围检查（INT_MIN..INT_MAX）
static bool toInt(const std::string& s, int& out) {
    if (s.empty()) return false;
    errno = 0;
    char* end = nullptr;
    const long v = std::strtol(s.c_str(), &end, 10);
    if (end == s.c_str() || *end != '\0' || errno == ERANGE || v < INT_MIN || v > INT_MAX) return false;
    out = (int)v;
    return true;
}

// UTF-8 首字节对应的字符长度；非法首字节返回 0
static size_t utf8CharLen(unsigned char c) {
    if (c < 0x80) return 1;
    if ((c & 0xE0) == 0xC0) return 2;
    if ((c & 0xF0) == 0xE0) return 3;
    if ((c & 0xF8) == 0xF0) return 4;
    return 0;
}

// 解析布尔：三态返回；无法识别不再静默按 false
// 审计修复：接受 开/关/on/off/启用/禁用 等 Excel 习惯写法，非法值由调用方记 warn 并保留默认
enum class BoolValue { True, False, Invalid };
static BoolValue parseBool(const std::string& s) {
    std::string v = lower(trim(s));
    if (v == "1" || v == "true" || v == "yes" || v == "是" || v == "真"
        || v == "开" || v == "开启" || v == "on" || v == "启用" || v == "y" || v == "t")
        return BoolValue::True;
    if (v == "0" || v == "false" || v == "no" || v == "否" || v == "假"
        || v == "关" || v == "关闭" || v == "off" || v == "禁用" || v == "n" || v == "f")
        return BoolValue::False;
    return BoolValue::Invalid;
}

std::vector<std::string> ConfigLoader::load(const std::string& xlsxPath,
                                            std::vector<std::string>& warns) {
    std::vector<std::string> notes; // 读取明细（DEBUG 级）

    // 1) 把「配置表」转成临时 CSV
    //    临时文件名按源表路径区分：XlsxToCsv 用「CSV 比 xlsx 新则复用」做缓存，
    //    若不同表格共用同一临时 CSV，换表读配置会命中上一张表的陈旧缓存（配置串表）。
    wchar_t buf[MAX_PATH]{};
    GetTempPathW(MAX_PATH, buf);
    std::wstring wPath(xlsxPath.begin(), xlsxPath.end());
    size_t h = std::hash<std::wstring>{}(wPath);
    std::wstring tmpCsv = std::wstring(buf) + L"AutoX_config_" + std::to_wstring(h) + L".csv";
    std::string convErr;
    if (!XlsxToCsv::convert(xlsxPath, wstringToUtf8(tmpCsv), "配置表", true, &convErr)) { // quiet: 明细走 DEBUG 级
        // 审计修复：区分「没有配置表」与「表格解析/IO 失败」，不再一律提示未找到
        if (convErr.rfind("找不到工作表", 0) == 0)
            warns.push_back("未找到「配置表」工作表，全部使用默认配置");
        else
            warns.push_back("配置表读取失败（" + (convErr.empty() ? std::string("未知原因") : convErr)
                            + "），全部使用默认配置");
        return notes;
    }

    std::ifstream f(tmpCsv.c_str(), std::ios::binary); // 宽字符路径（支持中文用户名）
    if (!f.is_open()) {
        warns.push_back("配置表读取失败，使用默认配置");
        return notes;
    }
    std::ostringstream ss;
    ss << f.rdbuf();
    std::string content = ss.str();
    if (content.size() >= 3 && (unsigned char)content[0] == 0xEF) content.erase(0, 3);

    // 2) 逐记录解析并覆盖 g_cfg（与任务表同一套 CSV 状态机：单元格内换行不会拆成两条配置）
    int applied = 0;
    const auto records = parseCsvRecords(content);
    for (size_t ri = 0; ri < records.size(); ++ri) {
        const auto& rec = records[ri];
        std::string key = rec.empty() ? std::string() : trim(rec[0]);
        if (key.empty()) continue;
        if (key == "配置项") continue; // 表头
        std::string rawValue = rec.size() > 1 ? rec[1] : std::string();
        std::string value = trim(rawValue);
        // 审计修复2：参数分隔符允许空格（0x20）。该值不能先 trim，否则空格值变空被忽略；
        // 故在「留空=默认」之前单独处理：留空仍用默认 '_'，非法值 warn 并保留默认。
        if (key == "参数分隔符") {
            std::string v = trim(rawValue);
            if (v.empty() && !rawValue.empty()) {
                // 原值只含空格：按单个空格分隔符处理；含制表符等其他空白仍视为「留空用默认」
                bool onlySpaces = true;
                for (char ch : rawValue)
                    if (ch != ' ') { onlySpaces = false; break; }
                if (!onlySpaces) continue;
                v = " ";
            }
            if (!v.empty()) {
                bool okDiv = false;
                size_t len = utf8CharLen((unsigned char)v[0]);
                if (len == 1 && v.size() == 1) {
                    unsigned char ch = (unsigned char)v[0];
                    // 原规则只接受 0x21~0x7E，本次放开 0x20（空格）；引号/反斜杠仍不允许
                    if (ch >= 0x20 && ch <= 0x7E && v[0] != '"' && v[0] != '\\') {
                        g_cfg.division = v[0];
                        okDiv = true;
                    }
                }
                if (okDiv) {
                    ++applied;
                    notes.push_back("配置生效: " + key + " = " + v);
                } else {
                    // 多字节/多字符：char 只能存单字节，保留默认并警告
                    warns.push_back("配置表: \"" + key + "\" 的值无效 \"" + v + "\"，使用默认");
                }
            }
            continue;
        }
        if (value.empty()) continue;  // 留空 = 用默认值

        bool ok = true;
        // 审计修复：布尔项统一走三态解析，无法识别的值保留默认并走通用 warn（不静默按 false）
        auto applyBool = [&](bool& dst) {
            BoolValue b = parseBool(value);
            if (b == BoolValue::Invalid) { ok = false; return; }
            dst = (b == BoolValue::True);
        };
        if (key == "全局速度倍率") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.speed_scale = v; else ok = false;
        } else if (key == "默认图片轮询超时") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.image_timeout = v; else ok = false;
        } else if (key == "默认文本轮询超时") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.text_timeout = v; else ok = false;
        } else if (key == "图片匹配阈值" || key == "默认图片匹配阈值") {
            double v; if (toDouble(value, v) && v >= 0.0 && v <= 1.0) g_cfg.image_defaultconfidence = v; else ok = false;
        } else if (key == "默认文本匹配度") {
            double v; if (toDouble(value, v) && v >= 0.0 && v <= 1.0) g_cfg.text_defaultconfidence = v; else ok = false;
        } else if (key == "剪贴板编码") {
            g_cfg.clipboard_encoding = value;
        } else if (key == "图片存放位置") {
            g_cfg.image_dir = value;
        } else if (key == "归一化坐标" || key == "归一化屏幕坐标") {
            applyBool(g_cfg.image_Normalized);
        } else if (key == "识图性能优化") {
            applyBool(g_cfg.image_optimization);
        } else if (key == "鼠标移动耗时") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.default_move_duration = v; else ok = false;
        } else if (key == "鼠标点击间隔") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.default_click_interval = v; else ok = false;
        } else if (key == "键盘按键间隔") {
            double v; if (toDouble(value, v) && v > 0) g_cfg.default_key_interval = v; else ok = false;
        } else if (key == "滚轮每格滚动量") {
            int n; if (toInt(value, n) && n > 0) g_cfg.mouse_wheel_delta = n; else ok = false;
        } else if (key == "日志级别" || key == "日志记录级别") {
            std::string lv = lower(value);
            if (lv == "debug") g_cfg.log_level = LogLevel::Debug;
            else if (lv == "info")  g_cfg.log_level = LogLevel::Info;
            else if (lv == "warn")  g_cfg.log_level = LogLevel::Warn;
            else if (lv == "error") g_cfg.log_level = LogLevel::Error;
            else ok = false;
        } else if (key == "日志存放目录") {
            g_cfg.log_path = value;
        } else if (key == "日志编码") {
            g_cfg.log_encoding = value;
        } else if (key == "临时CSV存放位置" || key == "临时CSV的存放位置") {
            g_cfg.Excel_CSVpath = value;
        } else if (key == "临时CSV运行完清理") {
            applyBool(g_cfg.clean_csv_after_run);
        } else if (key == "自动打开日志") {
            applyBool(g_cfg.log_auto_open);
        } else if (key == "完成后提示音") {
            applyBool(g_cfg.notify_sound);
        } else if (key == "打开UI窗口" || key == "打开界面" || key == "是否使用Imgui") {
            // UI 版入口读取：True=打开 ImGui 界面从界面运行；False=直接运行任务（控制台版忽略此项）
            applyBool(g_cfg.ui_open);
        } else if (key == "引擎是否替代cmd") {
            // 开启引擎 Imgui 后，隐藏 AutoX 显示的 cmd 界面
            applyBool(g_cfg.ui_concealCmd);
        } else if (key == "运行前保存文件" || key == "运行前保存文件(Imgui)") {
            // Imgui 运行前保存开关：True=运行前保存所有文件；False=编辑器内容直接生成 CSV 运行
            applyBool(g_cfg.run_save);
        } else if (key == "启动延迟秒") {
            double v; if (toDouble(value, v) && v >= 0.0) g_cfg.startup_delay = v; else ok = false;
        } else if (key == "运行起始ID" || key == "startup_InitialID") {
            g_cfg.startup_InitialID = value;   // 字符串步骤ID（默认 S001）；找不到按 S001 从头执行
        } else if (key == "文本输入间隔毫秒" || key == "文本输入间隔") {
            int n; if (toInt(value, n) && n >= 0) g_cfg.text_interval_ms = n; else ok = false;
        } else if (key == "图片轮询间隔" || key == "默认图片轮询间隔") {
            double v; if (toDouble(value, v) && v > 0.0) g_cfg.image_pollinginterval = v; else ok = false;
        } else if (key == "文本识别轮询间隔" || key == "默认文本轮询间隔") {
            double v; if (toDouble(value, v) && v > 0.0) g_cfg.text_pollinginterval = v; else ok = false;
        } else if (key == "图像模型" || key == "文本识别模型") {
            g_cfg.text_model = value;
        } else if (key == "文本处理方案") {
            int n; if (toInt(value, n) && n >= 0 && n <= 7) g_cfg.text_process_scheme = n; else ok = false;
        } else if (key == "运行结束自动关闭Umi") {
            applyBool(g_cfg.text_closeOCR);
        } else if (key == "整体循环次数") {
            // -1 = 无限循环；0 = 无效（运行时报错）；>0 = 循环 N 次
            int n; if (toInt(value, n) && n >= -1) g_cfg.run_rounds = n; else ok = false;
        } else if (key == "停止热键") {
            unsigned short vk = 0;
            if (Keyboard::vkFromName(value, vk)) g_cfg.stop_hotkey = vk; else ok = false;
        } else {
            warns.push_back("配置表: 未知配置项 \"" + key + "\"，已忽略");
            continue;
        }

        if (ok) {
            ++applied;
            if (key.find("密钥") != std::string::npos)
                notes.push_back("配置生效: " + key + " = 已设置(隐藏)");
            else
                notes.push_back("配置生效: " + key + " = " + value);
        } else {
            warns.push_back("配置表: \"" + key + "\" 的值无效 \"" + value + "\"，使用默认");
        }
    }

    // 审计修复：配置表存在但没有任何可识别配置项时明确提示（区分「表不存在/解析失败/配置项缺失」）
    if (applied == 0)
        warns.push_back("「配置表」中没有可识别的配置项（仅表头或值全部为空），使用默认配置");
    notes.insert(notes.begin(), "配置表已读取: " + std::to_string(applied) + " 项生效");
    return notes;
}

} // namespace ax
