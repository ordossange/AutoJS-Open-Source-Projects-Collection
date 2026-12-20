#include "ui/SettingsWin.h"
#include "ui/ExcelSync.h"
#include "ui/UiPrefs.h"   // 界面偏好标签页（撤回次数/字号/自动备份/取点隐藏引擎）
#include "ui/UiRender.h"  // uiReapplyTheme / uiCustomThemeRGB（主题即时刷新与自定义色）
#include "core/Logger.h"
#include "core/Config.h"         // 审计修复：恢复默认后重载前复位 g_cfg 字段
#include "script/ConfigLoader.h" // 保存配置表后立即刷新运行时 g_cfg
#include "imgui.h"
#include "imgui_stdlib.h"
#include <Windows.h>
#include <shlobj.h>
#include <algorithm>
#include <cctype>
#include <cerrno>
#include <cfloat>
#include <cmath>
#include <cstdlib>
#include <deque>

namespace axui {

// 应用版本号：设置界面右上角显示；发版时只改这里
static const char* kAppVersion = "v1.1";

// ================= 配置项注册表（34 项 = 配置表全量 + 打开UI窗口） =================

enum class CfgType { Float, Int, Bool, Enum, Text, Path };

struct CfgItem {
    std::string name, group;
    CfgType type;
    std::string def;                                  // 默认值（B 列空时显示"（默认）"依据）
    std::vector<std::pair<std::string, std::string>> enums; // value,label
    double minv = 0, maxv = 0;                         // 数值范围（0,0=不限）
    std::string unit;
    bool advanced = false;
};

static const std::vector<CfgItem>& registry() {
    static std::vector<CfgItem> r = [] {
        std::vector<CfgItem> v;
        auto add = [&](const char* n, const char* g, CfgType t, const char* d,
                       std::vector<std::pair<std::string, std::string>> e = {},
                       double mn = 0, double mx = 0, const char* u = "", bool adv = false) {
            v.push_back({ n, g, t, d, e, mn, mx, u, adv });
        };
        add("是否使用Imgui", "运行与调度", CfgType::Bool, "开启");
        add("引擎是否替代cmd", "运行与调度", CfgType::Bool, "开启");
        add("启动延迟秒", "运行与调度", CfgType::Float, "3", {}, 0, 3600, "s");
        add("运行起始ID", "运行与调度", CfgType::Text, "S001");
        add("整体循环次数", "运行与调度", CfgType::Int, "1");
        add("停止热键", "运行与调度", CfgType::Text, "ESC");
        add("完成后提示音", "运行与调度", CfgType::Bool, "开启");
        add("运行前保存文件(Imgui)", "运行与调度", CfgType::Bool, "关闭");
        add("全局速度倍率", "速度与节奏", CfgType::Float, "1.0", {}, 0.1, 5.0, "x");
        add("鼠标移动耗时", "速度与节奏", CfgType::Float, "0.1", {}, 0, 0, "s");
        add("鼠标点击间隔", "速度与节奏", CfgType::Float, "0.1", {}, 0, 0, "s");
        add("键盘按键间隔", "速度与节奏", CfgType::Float, "0.05", {}, 0, 0, "s");
        add("文本输入间隔", "速度与节奏", CfgType::Int, "30", {}, 0, 0, "ms");
        add("滚轮每格滚动量", "速度与节奏", CfgType::Int, "120");
        add("参数分隔符", "速度与节奏", CfgType::Enum, "_",
            { { "_", "_（默认）" }, { "|", "|" }, { "-", "-" }, { " ", "空格" } }, 0, 0, "", true);
        add("默认图片匹配阈值", "图片识别", CfgType::Float, "0.8", {}, 0, 1);
        add("默认图片轮询间隔", "图片识别", CfgType::Float, "1", {}, 0, 0, "s");
        add("默认图片轮询超时", "图片识别", CfgType::Float, "10", {}, 0, 0, "s");
        add("归一化坐标", "图片识别", CfgType::Bool, "关闭");
        add("识图性能优化", "图片识别", CfgType::Bool, "关闭");
        add("默认文本匹配度", "文本识别", CfgType::Float, "1", {}, 0, 1);
        add("默认文本轮询间隔", "文本识别", CfgType::Float, "3", {}, 0, 0, "s");
        add("默认文本轮询超时", "文本识别", CfgType::Float, "10", {}, 0, 0, "s");
        add("文本处理方案", "文本识别", CfgType::Enum, "0",
            { { "0", "0 多栏-按自然段换行" }, { "1", "1 多栏-总是换行" }, { "2", "2 多栏-无换行" },
              { "3", "3 单栏-按自然段换行" }, { "4", "4 单栏-总是换行" }, { "5", "5 单栏-无换行" },
              { "6", "6 单栏-保留缩进" }, { "7", "7 不做处理" } });
        add("文本识别模型", "文本识别", CfgType::Enum, "0",
            { { "0", "Umi-OCR 引擎（本地）" }, { "1", "Win-OCR 引擎（本地）" } });
        add("运行结束自动关闭Umi", "文本识别", CfgType::Bool, "开启");
        add("日志记录级别", "日志", CfgType::Enum, "info",
            { { "debug", "debug 全部记录" }, { "info", "info 成功执行" },
              { "warn", "warn 可恢复问题" }, { "error", "error 仅严重错误" } });
        add("自动打开日志", "日志", CfgType::Bool, "关闭");
        add("日志编码", "日志", CfgType::Enum, "UTF-8",
            { { "UTF-8", "UTF-8（默认）" }, { "GBK", "GBK" }, { "ANSI", "ANSI" } });
        add("临时CSV的存放位置", "存储", CfgType::Path, "");
        add("临时CSV运行完清理", "存储", CfgType::Bool, "开启");
        add("图片存放位置", "存储", CfgType::Path, "");
        add("日志存放目录", "存储", CfgType::Path, "");
        add("剪贴板编码", "其他", CfgType::Enum, "UTF-8",
            { { "UTF-8", "UTF-8（默认）" }, { "GBK", "GBK" } });
        return v;
    }();
    return r;
}

static const CfgItem* findItem(const std::string& name) {
    for (auto& it : registry()) if (it.name == name) return &it;
    return nullptr;
}

// ================= 窗口状态 =================

struct RowState {
    int row = -1;
    CfgType type = CfgType::Text;
    std::string name, desc;
    std::string orig, val;   // 原始值 / 当前编辑值
    bool changed = false;
    std::string group;
    std::vector<std::pair<std::string, std::string>> enums;
    std::string undoBase;    // 本次编辑会话开始前的值（失焦时入撤销栈一次）
    bool inEdit = false;     // 文本编辑会话进行中
};

// 右侧连续滚动页面的一段（配置表分组，或「本机偏好」的一个小节）。
// 用行区间而不是分组名定位配置项：配置表里出现同名分组时也不会重复渲染/串行。
struct Section {
    std::string title;        // 段标题
    int rowBegin = 0;         // 配置表行区间 [rowBegin, rowEnd)
    int rowEnd = 0;
    int prefsPart = -1;       // 0=外观 1=编辑与取点 2=备份与文件操作（-1=配置表分组）
    bool parent = false;      // 「本机偏好」父标题（只有标题与说明，无设置项）
    // 段标题的屏幕坐标（每帧渲染时记录）。不用 GetCursorPosY()+GetScrollY() 换算：
    // 两者坐标系容易重复叠加，滚动后跳转目标/高亮都会偏；屏幕坐标直接和视口顶部比较最稳。
    float screenY = -1e9f;
    // 卡片背景高度：上一帧渲染后记录，本帧在内容之前画圆角卡片（ImGui 布局无法"先知道高度"）
    float cardH = 0.0f;
};

struct SState {
    bool loaded = false;
    std::string loadedPath;                  // 已加载的 script.xlsx（路径变化时自动重载）
    std::string err;
    std::vector<RowState> rows;              // 按配置表顺序
    std::vector<std::string> groups;         // 配置表分组名（不含本机偏好）
    std::vector<Section> sections;           // 右栏滚动页的全部段（配置表分组 + 本机偏好）
    long long mtime = 0;                     // 打开时的文件时间（外部修改检测）
    std::deque<std::pair<int, std::string>> undo; // undo: (行号, 旧值)
    std::string msg;                         // 窗口内提示
    bool msgErr = false;
    int modal = 0;                           // 0无 1外部修改 2全部恢复默认确认
    bool restoreConflict = false;            // 「全部恢复默认」遇到外部修改（弹窗内三选一）
    // 左栏快捷跳转 + 右栏平滑滚动
    int navSel = 0;                          // 左栏当前高亮段
    int jumpReq = -1;                        // 左栏点击后待执行的跳转段
    float scrollTarget = -1.0f;              // 平滑滚动目标（<0 = 无动画）
    float animExpect = -1.0f;                // 上一帧设定的滚动位置（用来识别用户拖动滚动条接管）
    bool navLock = false;                    // 跳转动画期间锁住左栏高亮，避免中途闪烁
    // 设置页两列布局
    float rowX0 = 0.0f;                      // 段内行起点（child 内容坐标）
    float labelW = 170.0f;                   // 标签列宽（按字号与内容宽度每帧计算）
};
static SState g_s;

// ================= 主题派生色（每帧从 ImGuiStyle::Colors 计算） =================
// 七彩主题逐帧变色、自定义 RGB、彩色深浅变体切换都改这 25 个槽位，
// 因此这里不缓存 static，每次调用都取当前样式值，保证设置窗口跟随主题。
static ImVec4 mixCol(const ImVec4& a, const ImVec4& b, float t) {
    return ImVec4(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t, a.z + (b.z - a.z) * t, 1.0f);
}
// 说明文字：正文色往窗口底色混（深色混 35%、浅色混 30%），不用 TextDisabled（那是"禁用"语义）
static ImVec4 colSecondaryText() {
    return mixCol(ImGui::GetStyleColorVec4(ImGuiCol_Text),
                  ImGui::GetStyleColorVec4(ImGuiCol_WindowBg),
                  uiThemeIsLight() ? 0.30f : 0.35f);
}
// 弱文字：路径、计数等非关键信息（比说明再弱一档）
static ImVec4 colWeakText() {
    return mixCol(ImGui::GetStyleColorVec4(ImGuiCol_Text),
                  ImGui::GetStyleColorVec4(ImGuiCol_WindowBg),
                  uiThemeIsLight() ? 0.48f : 0.55f);
}
// 卡片底：内容底(ChildBg) 与面板色(FrameBg) 之间取中——深色更亮、浅色更暗，主题自动成立
static ImVec4 colCardBg() {
    return mixCol(ImGui::GetStyleColorVec4(ImGuiCol_ChildBg),
                  ImGui::GetStyleColorVec4(ImGuiCol_FrameBg), 0.50f);
}
static ImVec4 colCardBorder() {
    ImVec4 c = ImGui::GetStyleColorVec4(ImGuiCol_Border);
    c.w = uiThemeIsLight() ? 0.60f : 0.50f;
    return c;
}
// 强调色：主题的 CheckMark（固定深色=品牌蓝、彩色=参考色、浅色=压暗版）
static ImVec4 colAccent() { return ImGui::GetStyleColorVec4(ImGuiCol_CheckMark); }
static ImVec4 colAccentTint(float a) { ImVec4 c = colAccent(); c.w = a; return c; }
// 强调色上的文字：按强调色亮度自动选黑/白（黄、绿等亮强调色下白字会看不清）
static ImVec4 colOnAccent() {
    const ImVec4 a = colAccent();
    const float lum = 0.2126f * a.x + 0.7152f * a.y + 0.0722f * a.z;
    return lum > 0.55f ? ImVec4(0.05f, 0.05f, 0.06f, 1.0f) : ImVec4(1.0f, 1.0f, 1.0f, 1.0f);
}

static void loadState(UiApp& app) {
    g_s = SState{};
    g_s.loadedPath = app.scriptPath; // 审计修复：记录已加载路径，路径变化时自动重载（避免永久空状态）
    g_s.mtime = fileMtime(app.scriptPath);
    std::string err;
    g_s.rows.clear();
    for (auto& g : excelReadConfig(app.scriptPath, err)) {
        for (auto& e : g.items) {
            RowState r;
            r.row = e.row;
            r.name = e.name;
            r.desc = e.desc;
            r.orig = e.value;
            r.val = e.value;
            r.group = g.name;
            const CfgItem* def = findItem(e.name);
            if (def) {
                r.type = def->type;
                r.enums = def->enums;
            } else {
                r.type = CfgType::Text;
            }
            g_s.rows.push_back(r);
        }
        if (!g_s.groups.empty() || !g.items.empty())
            g_s.groups.push_back(g.name);
    }
    // 分组严格按配置表实际结构（不额外造"高级"分组；参数分隔符等高级项就显示在它所在分组里）
    // 右栏滚动页：每个配置表分组一段，末尾追加「本机偏好」（三个小节的虚拟段，存 Temp\ui_prefs.txt）
    g_s.sections.clear();
    size_t rowIdx = 0;
    for (const std::string& gname : g_s.groups) {
        Section s;
        s.title = gname;
        s.rowBegin = (int)rowIdx;
        while (rowIdx < g_s.rows.size() && g_s.rows[rowIdx].group == gname) ++rowIdx;
        s.rowEnd = (int)rowIdx;
        g_s.sections.push_back(s);
    }
    {
        Section p;
        p.title = "本机偏好";
        p.parent = true;
        g_s.sections.push_back(p);
    }
    static const char* kLocalParts[] = { "外观", "编辑与取点", "备份与文件操作" };
    for (int i = 0; i < 3; ++i) {
        Section s;
        s.title = kLocalParts[i];
        s.prefsPart = i;
        g_s.sections.push_back(s);
    }
    if (!err.empty()) g_s.err = err;
    g_s.loaded = true;
}

// 布尔三态解析：与引擎 ConfigLoader::parseBool 的接受范围保持一致，
// 避免 UI 把「开启/yes」显示成关闭、而引擎实际按开启执行
enum class BoolTri { On, Off, Unknown };
static BoolTri parseBoolVal(const std::string& s) {
    std::string v;
    for (char c : s) v += (char)std::tolower((unsigned char)c);
    if (v == "true" || v == "1" || v == "yes" || v == "是" || v == "真"
        || v == "开启" || v == "开" || v == "on" || v == "启用" || v == "y" || v == "t")
        return BoolTri::On;
    if (v == "false" || v == "0" || v == "no" || v == "否" || v == "假"
        || v == "关闭" || v == "关" || v == "off" || v == "禁用" || v == "n" || v == "f")
        return BoolTri::Off;
    return BoolTri::Unknown;
}

// ================= 撤销 =================

static void pushUndo(int row, const std::string& oldVal) {
    if (g_s.undo.size() >= (size_t)uiPrefs().undoLimit) g_s.undo.pop_front();
    g_s.undo.push_back({ row, oldVal });
}

static void doUndo() {
    if (g_s.undo.empty()) return;
    auto rec = g_s.undo.back();
    g_s.undo.pop_back();
    for (auto& r : g_s.rows) {
        if (r.row == rec.first) {
            r.val = rec.second;
            r.changed = (r.val != r.orig);
            break;
        }
    }
}

// 审计修复：ConfigLoader::load 对 B 列空值直接 continue、从不清 g_cfg，恢复默认后旧值会残留到重启；
// 重载前先把「配置表可覆盖」的字段复位为构造默认值（stop/Excel 运行态字段与反馈结构体保持不动）
static void resetRuntimeDefaultsBeforeReload() {
    const ax::Config def{};
    ax::Config& c = ax::g_cfg;
    c.speed_scale = def.speed_scale;                 c.clipboard_encoding = def.clipboard_encoding;
    c.default_move_duration = def.default_move_duration; c.default_click_interval = def.default_click_interval;
    c.mouse_wheel_delta = def.mouse_wheel_delta;     c.default_key_interval = def.default_key_interval;
    c.text_interval_ms = def.text_interval_ms;       c.image_defaultconfidence = def.image_defaultconfidence;
    c.image_pollinginterval = def.image_pollinginterval; c.image_timeout = def.image_timeout;
    c.text_defaultconfidence = def.text_defaultconfidence; c.text_pollinginterval = def.text_pollinginterval;
    c.text_timeout = def.text_timeout;               c.log_path = def.log_path;
    c.log_encoding = def.log_encoding;               c.log_level = def.log_level;
    c.log_auto_open = def.log_auto_open;             c.notify_sound = def.notify_sound;
    c.ui_open = def.ui_open;                         c.ui_concealCmd = def.ui_concealCmd;
    c.run_save = def.run_save;                       c.startup_delay = def.startup_delay;
    c.startup_InitialID = def.startup_InitialID;     c.run_rounds = def.run_rounds;
    c.clean_csv_after_run = def.clean_csv_after_run; c.text_model = def.text_model;
    c.text_process_scheme = def.text_process_scheme; c.text_closeOCR = def.text_closeOCR;
    c.division = def.division;                       c.image_dir = def.image_dir;
    c.image_Normalized = def.image_Normalized;       c.image_optimization = def.image_optimization;
    c.stop_hotkey = def.stop_hotkey;                 c.Excel_CSVpath = def.Excel_CSVpath;
    // 与引擎 App.cpp 的 resetConfigToDefaults 一致：复位后重填日志/临时 CSV 默认路径与分辨率
    c.initSystemInfo();
}

// 配置表保存成功后：重新加载运行时 g_cfg（图片目录/速度倍率/分隔符等立即生效）
static void reloadRuntimeConfig(UiApp& app) {
    resetRuntimeDefaultsBeforeReload();
    std::vector<std::string> warns;
    ax::ConfigLoader::load(app.scriptPath, warns);
    // 审计修复：引擎校验失败的原因原来被直接丢弃（界面仍提示"已即时生效"），现在写入日志
    for (const std::string& w : warns) ax::g_log.warn("配置表: " + w);
}

// 主界面自己保存过 xlsx 后：刷新"外部修改"基准时间（否则下次保存配置表会误弹三选一）
void settingsOnFileSaved(const std::string& xlsxPath) {
    if (!g_s.loaded) return;
    long long mt = fileMtime(xlsxPath);
    if (mt > 0) g_s.mtime = mt;
}

// ================= 两列设置行 =================

// 数值单位显示（注册表里 unit 是 s/x/ms，界面显示中文/符号；只做视觉后缀，不写入配置值）
static const char* unitLabel(const std::string& u) {
    if (u == "s") return "秒";
    if (u == "x") return "×";
    return u.c_str(); // ms 等原样显示
}

// UTF-8 安全按像素宽度截断（超宽保留前缀 + …）；用于标签列右对齐时的长名兜底
static std::string fitTextWidth(const std::string& s, float maxW) {
    if (maxW <= 0.0f) return std::string();
    if (ImGui::CalcTextSize(s.c_str()).x <= maxW) return s;
    const std::string ell = "…";
    std::string best;
    size_t i = 0;
    while (i < s.size()) {
        const unsigned char c = (unsigned char)s[i];
        size_t len = (c < 0x80) ? 1 : ((c >> 5) == 0x6) ? 2 : ((c >> 4) == 0xE) ? 3 : ((c >> 3) == 0x1E) ? 4 : 1;
        if (i + len > s.size()) len = 1;
        const std::string cand = s.substr(0, i + len);
        if (ImGui::CalcTextSize((cand + ell).c_str()).x > maxW) break;
        best = cand;
        i += len;
    }
    return best.empty() ? ell : best + ell;
}

// 说明文字：与控件列对齐（label–控件–说明成组），字号略小、颜色为独立的次要文字色
static void descLine(const char* desc) {
    if (!desc || !*desc) return;
    ImGui::SetCursorPosX(g_s.rowX0 + g_s.labelW);
    ImGui::PushFont(nullptr, ImGui::GetStyle().FontSizeBase * 0.95f);
    ImGui::PushStyleColor(ImGuiCol_Text, colSecondaryText());
    ImGui::PushTextWrapPos(0.0f); // 0 = 换行到窗口内容右边界
    ImGui::TextWrapped("%s", desc);
    ImGui::PopTextWrapPos();
    ImGui::PopStyleColor();
    ImGui::PopFont();
}

// 一行设置：标签在左列（右对齐到控件列）、控件在右列、两者垂直居中；说明在下一行（本机偏好用）
template <typename F>
static void settingRow(const char* label, const char* desc, F&& control) {
    ImGui::PushID(label); // 同 label 的多行控件 ID 不冲突
    ImGui::Dummy(ImVec2(0, 6));
    ImGui::AlignTextToFramePadding();
    // 标签右对齐到控件列（与控件列留 24px 间隙：参考线左右各 12px，不拥挤）
    {
        const float maxLabelW = (std::max)(24.0f, g_s.labelW - 24.0f);
        const std::string shown = fitTextWidth(label, maxLabelW);
        const float tw = ImGui::CalcTextSize(shown.c_str()).x;
        ImGui::SetCursorPosX(g_s.rowX0 + (std::max)(0.0f, g_s.labelW - 24.0f - tw));
        ImGui::TextUnformatted(shown.c_str());
        if (shown != label && ImGui::IsItemHovered()) ImGui::SetTooltip("%s", label);
    }
    ImGui::SameLine(g_s.rowX0 + g_s.labelW);
    control();
    ImGui::PopID();
    descLine(desc);
    ImGui::Dummy(ImVec2(0, 6));
}

// ================= 配置表行 =================

static void renderItem(RowState& r) {
    const CfgItem* d = findItem(r.name);
    std::string was = r.val;
    // 审计修复：撤销改为"一次编辑会话入栈一次"（文本失焦/回车才记录），不再按字符入栈
    bool textEditEnded = false; // 文本框本次编辑结束（回车/失焦）
    bool discreteEdit = false;  // 点击类离散修改（浏览…/恢复默认）
    const float ctlW = (std::max)(80.0f, ImGui::GetContentRegionAvail().x - g_s.labelW);
    ImGui::PushID(r.row); // 每行独立 ID，避免同 label 控件冲突（ImGui ID 系统要求）
    ImGui::Dummy(ImVec2(0, 6));
    // 标签与控件同一行、基线对齐；标签右对齐到控件列（长名省略 + 悬停看全名），
    // 「● 未保存」跟随标签右侧，不把标签顶偏
    ImGui::AlignTextToFramePadding();
    {
        const float dotW = r.changed ? (ImGui::CalcTextSize("●").x + 4.0f) : 0.0f;
        const float maxLabelW = (std::max)(24.0f, g_s.labelW - 24.0f - dotW);
        const std::string shown = fitTextWidth(r.name.c_str(), maxLabelW);
        const float tw = ImGui::CalcTextSize(shown.c_str()).x;
        ImGui::SetCursorPosX(g_s.rowX0 + (std::max)(0.0f, g_s.labelW - 24.0f - dotW - tw));
        ImGui::TextUnformatted(shown.c_str());
        if (shown != r.name && ImGui::IsItemHovered()) ImGui::SetTooltip("%s", r.name.c_str());
        if (r.changed) {
            ImGui::SameLine(0.0f, 4.0f);
            ImGui::TextColored(uiColWarn(), "●");
        }
    }
    ImGui::SameLine(g_s.rowX0 + g_s.labelW);
    switch (r.type) {
    case CfgType::Float:
    case CfgType::Int: {
        std::string hint = r.val.empty()
            ? (d ? ("默认 " + d->def) : std::string("未识别配置项（原样保留）"))
            : std::string();
        ImGui::SetNextItemWidth((std::min)(140.0f, ctlW));
        ImGui::InputTextWithHint("##v", hint.c_str(), &r.val,
                                 r.type == CfgType::Int ? ImGuiInputTextFlags_CharsDecimal : 0);
        textEditEnded = ImGui::IsItemDeactivatedAfterEdit();
        if (d && !d->unit.empty()) { // 单位后缀（秒/ms/×），次文字色，不改变保存值
            ImGui::SameLine(0.0f, 4.0f);
            ImGui::TextColored(colSecondaryText(), "%s", unitLabel(d->unit));
        }
        break;
    }
    case CfgType::Bool: {
        const bool defOn = d && d->def == "开启";
        const BoolTri bt = parseBoolVal(r.val);
        const bool unknown = !r.val.empty() && bt == BoolTri::Unknown;
        // 无法识别的值：按默认值显示实际生效结果，同时把原值显示出来（不再"假装是关闭"）
        const bool on = (bt == BoolTri::On) || (r.val.empty() && defOn) || (unknown && defOn);
        std::string preview;
        if (r.val.empty())
            preview = defOn ? "开启（默认）" : "关闭（默认）";
        else if (unknown)
            preview = "无法识别：" + r.val + "（按" + (defOn ? "开启" : "关闭") + "）";
        else
            preview = on ? "开启" : "关闭";
        ImGui::SetNextItemWidth((std::min)(240.0f, ctlW));
        if (ImGui::BeginCombo("##v", preview.c_str())) {
            if (ImGui::Selectable(defOn ? "开启（默认）" : "关闭（默认）", r.val.empty())) r.val = "";
            // 用解析后的布尔值判断选中态：表里写 true/1/是/开启 时也能正确打勾
            if (ImGui::Selectable("开启", !r.val.empty() && on)) r.val = "True";
            if (ImGui::Selectable("关闭", !r.val.empty() && !on)) r.val = "False";
            ImGui::EndCombo();
        }
        if (unknown) {
            ImGui::SameLine();
            ImGui::TextColored(uiColWarn(), "原值无法识别");
        }
        break;
    }
    case CfgType::Enum: {
        std::string preview;
        if (r.val.empty()) {
            preview = "（默认）";
            if (d) for (auto& e : r.enums)
                if (e.first == d->def) { preview = e.second + "（默认）"; break; }
        } else {
            preview = r.val;
            for (auto& e : r.enums) if (e.first == r.val) { preview = e.second; break; }
        }
        ImGui::SetNextItemWidth((std::min)(260.0f, ctlW));
        if (ImGui::BeginCombo("##v", preview.c_str())) {
            if (ImGui::Selectable("（默认）", r.val.empty())) r.val = "";
            for (auto& e : r.enums)
                if (ImGui::Selectable(e.second.c_str(), r.val == e.first)) r.val = e.first;
            ImGui::EndCombo();
        }
        break;
    }
    case CfgType::Path: {
        // 02：「临时CSV的存放位置」要的是 .csv 文件，不是目录——用文件选择框，并做行内格式提示
        const bool isCsv = (r.name == "临时CSV的存放位置");
        std::string hint = r.val.empty()
            ? (isCsv ? "留空 = 默认 Temp\\ExcelTemp_<pid>.CSV" : "留空 = 默认位置")
            : "";
        ImGui::SetNextItemWidth((std::min)(360.0f, (std::max)(160.0f, ctlW - 190.0f)));
        ImGui::InputTextWithHint("##v", hint.c_str(), &r.val);
        textEditEnded = ImGui::IsItemDeactivatedAfterEdit();
        ImGui::SameLine();
        if (ImGui::SmallButton("浏览…")) {
            if (isCsv) { // 文件对话框（默认 .csv），不再复用文件夹选择器
                wchar_t buf[MAX_PATH]{};
                if (!r.val.empty()) {
                    const std::wstring cur = ax::utf8ToWstring(r.val);
                    wcsncpy_s(buf, MAX_PATH, cur.c_str(), _TRUNCATE);
                }
                OPENFILENAMEW ofn{};
                ofn.lStructSize = sizeof(ofn);
                ofn.lpstrFilter = L"CSV 文件 (*.csv)\0*.csv\0所有文件 (*.*)\0*.*\0";
                ofn.lpstrFile = buf;
                ofn.nMaxFile = MAX_PATH;
                ofn.lpstrDefExt = L"csv";
                ofn.lpstrTitle = L"选择临时 CSV 文件";
                ofn.Flags = OFN_OVERWRITEPROMPT | OFN_PATHMUSTEXIST;
                if (GetOpenFileNameW(&ofn)) { r.val = ax::wstringToUtf8(buf); discreteEdit = true; }
            } else {
                BROWSEINFOW bi{};
                wchar_t buf[MAX_PATH]{};
                bi.lpszTitle = L"选择文件夹";
                bi.ulFlags = BIF_RETURNONLYFSDIRS | BIF_NEWDIALOGSTYLE;
                PIDLIST_ABSOLUTE pid = SHBrowseForFolderW(&bi);
                if (pid) {
                    if (SHGetPathFromIDListW(pid, buf)) { r.val = ax::wstringToUtf8(buf); discreteEdit = true; }
                    CoTaskMemFree(pid);
                }
            }
        }
        ImGui::SameLine();
        if (ImGui::SmallButton("恢复默认")) { r.val = ""; discreteEdit = true; }
        if (isCsv && !r.val.empty()) { // 保存前提示：填了目录或扩展名不对，引擎会静默回退默认位置
            const std::wstring wv = ax::utf8ToWstring(r.val);
            const DWORD attr = GetFileAttributesW(wv.c_str());
            const bool isDir = (attr != INVALID_FILE_ATTRIBUTES && (attr & FILE_ATTRIBUTE_DIRECTORY) != 0);
            std::string lower = r.val;
            std::transform(lower.begin(), lower.end(), lower.begin(), ::tolower);
            const bool extOk = lower.size() >= 4 && lower.compare(lower.size() - 4, 4, ".csv") == 0;
            ImGui::SetCursorPosX(g_s.rowX0 + g_s.labelW);
            if (isDir)
                ImGui::TextColored(uiColWarn(), "这是文件夹：临时 CSV 需要填 .csv 文件（运行时回退默认位置）");
            else if (!extOk)
                ImGui::TextColored(uiColWarn(), "文件名需以 .csv 结尾（运行时回退默认位置）");
        }
        break;
    }
    case CfgType::Text:
    default: {
        std::string hint = r.val.empty()
            ? (d ? ("默认 " + d->def) : std::string("未识别配置项（原样保留）"))
            : std::string();
        ImGui::SetNextItemWidth((std::min)(240.0f, ctlW));
        ImGui::InputTextWithHint("##v", hint.c_str(), &r.val);
        textEditEnded = ImGui::IsItemDeactivatedAfterEdit();
        break;
    }
    }
    if (d && d->advanced) {
        ImGui::SetCursorPosX(g_s.rowX0 + 14.0f);
        ImGui::PushStyleColor(ImGuiCol_Text, uiColWarn());
        ImGui::TextUnformatted("⚠ 影响所有参数串解析");
        ImGui::PopStyleColor();
    }
    descLine(r.desc.c_str());
    // 审计修复：撤销按"编辑会话"聚合——文本框失焦/回车时入栈一次；下拉/复选/浏览等点击类立即入栈
    if (r.val != was) r.changed = (r.val != r.orig);
    bool discrete = (r.type == CfgType::Bool || r.type == CfgType::Enum) || discreteEdit;
    if (discrete) {
        std::string base = r.inEdit ? r.undoBase : was; // 若正处在文本会话中，按会话起点入栈
        r.inEdit = false;
        if (r.val != base) pushUndo(r.row, base);
    } else {
        if (!r.inEdit && r.val != was) { r.undoBase = was; r.inEdit = true; }
        if (r.inEdit && (textEditEnded || ImGui::IsItemDeactivatedAfterEdit())) {
            if (r.undoBase != r.val) pushUndo(r.row, r.undoBase);
            r.inEdit = false;
        }
    }
    ImGui::Dummy(ImVec2(0, 6));
    ImGui::PopID();
}

// ================= 本机偏好：外观 / 编辑与取点 / 备份与文件操作 =================

static int clampInt(int v, int lo, int hi) { return v < lo ? lo : (v > hi ? hi : v); }

static void drawPrefsAppearance(bool& dirty) {
    UiPrefs& p = uiPrefsMutable();
    // UI 字号
    static const int kSizes[] = { 14, 16, 18, 20, 22 };
    static const char* kSizeNames[] = { "14", "16", "18（默认）", "20", "22" };
    int cur = 0;
    for (int i = 0; i < 5; ++i) if (kSizes[i] == p.fontSize) { cur = i; break; }
    settingRow("UI 字号", "整个界面文字大小（重启程序后生效）", [&] {
        ImGui::SetNextItemWidth(200);
        if (ImGui::BeginCombo("##fontsize", kSizeNames[cur])) {
            for (int i = 0; i < 5; ++i)
                if (ImGui::Selectable(kSizeNames[i], cur == i)) { p.fontSize = kSizes[i]; dirty = true; }
            ImGui::EndCombo();
        }
    });
    // 浅色变体颜色倾向
    settingRow("浅色变体颜色倾向",
               "未勾选「深色变体」时背景的主题色浓度（默认 0.45；0 = 无颜色倾向，越大越偏色）", [&] {
        float lt = p.lightTint;
        ImGui::SetNextItemWidth(220);
        if (ImGui::SliderFloat("##lighttint", &lt, 0.0f, 0.75f, "%.2f")) {
            p.lightTint = lt < 0.0f ? 0.0f : (lt > 0.75f ? 0.75f : lt);
            dirty = true;
            uiReapplyTheme(); // 当前若是浅色变体立即刷新
        }
    });
    // 自定义主题色（顶栏主题选「自定义」时生效）
    settingRow("自定义主题色 RGB", "顶栏「主题」选「自定义」时生效（0~255，改完立即预览）", [&] {
        int r = 0, g = 0, b = 0;
        uiCustomThemeRGB(r, g, b);
        bool ch = false;
        ImGui::AlignTextToFramePadding();
        ImGui::TextDisabled("R");
        ImGui::SameLine();
        ImGui::SetNextItemWidth(72);
        ch |= ImGui::InputInt("##ctr", &r, 0, 0);
        ImGui::SameLine();
        ImGui::TextDisabled("G");
        ImGui::SameLine();
        ImGui::SetNextItemWidth(72);
        ch |= ImGui::InputInt("##ctg", &g, 0, 0);
        ImGui::SameLine();
        ImGui::TextDisabled("B");
        ImGui::SameLine();
        ImGui::SetNextItemWidth(72);
        ch |= ImGui::InputInt("##ctb", &b, 0, 0);
        if (ch) uiSetCustomThemeRGB(r, g, b);
    });
    // 深色变体已迁移到顶栏主题下拉，这里只做指引
    ImGui::SetCursorPosX(g_s.rowX0 + 14.0f);
    ImGui::PushStyleColor(ImGuiCol_Text, colSecondaryText());
    ImGui::PushTextWrapPos(0.0f);
    ImGui::TextWrapped("彩色/七彩主题的深浅变体：请在顶栏「主题」下拉菜单底部勾选「深色变体」");
    ImGui::PopTextWrapPos();
    ImGui::PopStyleColor();
    // 启动默认执行方案（多工作表）：空 = 自动第一张；列表来自当前工作簿页签（排除 块列表/配置表/动作列表）
    settingRow("默认执行方案", "启动时默认打开的工作簿页签（未设置 = 自动第一张；重启程序后生效）", [&] {
        std::string cur = p.defaultSheet;
        std::vector<std::string> opts;
        opts.push_back(""); // 空 = 自动
        if (!g_s.loadedPath.empty()) {
            // 页签清单按「路径 + 文件修改时间」缓存：设置页每帧重绘，不能每帧解包工作簿；
            // 加表/改名/删除会改文件时间，缓存自动失效（无需手动刷新）。
            static std::string s_namesPath;
            static long long s_namesMtime = 0;
            static std::vector<std::string> s_names;
            WIN32_FILE_ATTRIBUTE_DATA fad{};
            long long mt = 0;
            if (GetFileAttributesExW(ax::utf8ToWstring(g_s.loadedPath).c_str(),
                                     GetFileExInfoStandard, &fad)) {
                mt = ((long long)fad.ftLastWriteTime.dwHighDateTime << 32)
                   | (long long)fad.ftLastWriteTime.dwLowDateTime;
            }
            if (s_namesPath != g_s.loadedPath || s_namesMtime != mt) {
                std::string se;
                s_names = excelSheetNames(g_s.loadedPath, se);
                s_namesPath = g_s.loadedPath;
                s_namesMtime = mt;
            }
            for (const auto& n : s_names)
                if (n != "块列表" && n != "配置表" && n != "动作列表") opts.push_back(n);
        }
        const std::string preview = cur.empty() ? std::string("自动（第一张）") : cur;
        ImGui::SetNextItemWidth(220);
        if (ImGui::BeginCombo("##defsheet", preview.c_str())) {
            for (const auto& o : opts) {
                const std::string disp = o.empty() ? std::string("自动（第一张）") : o;
                if (ImGui::Selectable(disp.c_str(), o == cur)) { p.defaultSheet = o; dirty = true; }
            }
            ImGui::EndCombo();
        }
    });
}

static void drawPrefsEditing(bool& dirty) {
    UiPrefs& p = uiPrefsMutable();
    settingRow("撤回次数", "Ctrl+Z 可撤销步数（主列表与设置窗口共用，10~100，立即生效）", [&] {
        int v = p.undoLimit;
        ImGui::SetNextItemWidth(140);
        if (ImGui::InputInt("##undolimit", &v)) { p.undoLimit = clampInt(v, 10, 100); dirty = true; }
    });
    settingRow("自定义点或范围时隐藏引擎",
               "点选/框选期间自动隐藏本窗口（全透明），不遮挡目标；取完或右键取消后自动恢复；默认开启，立即生效", [&] {
        bool hp = p.hideOnPick;
        if (ImGui::Checkbox("##hideonpick", &hp)) { p.hideOnPick = hp; dirty = true; }
    });
}

static void drawPrefsBackup(bool& dirty) {
    UiPrefs& p = uiPrefsMutable();
    settingRow("保存前自动备份", "保存表格前备份到 exe目录\\Save（文件名含源路径 hash，不同目录同名表互不覆盖；.bak 最新，.bakN 更早）", [&] {
        bool ab = p.autoBackup;
        if (ImGui::Checkbox("##autobackup", &ab)) { p.autoBackup = ab; dirty = true; }
    });
    settingRow("备份保留份数", "保留最近 N 份备份（1~10）", [&] {
        int bc = p.backupCount;
        ImGui::SetNextItemWidth(140);
        if (ImGui::InputInt("##backupcount", &bc)) { p.backupCount = clampInt(bc, 1, 10); dirty = true; }
    });
    // 字段仍是 deleteSkipConfirm（true = 跳过确认），界面按正向语义显示：勾选 = 删除前需要确认
    settingRow("删除文件前二次确认",
               "勾选后：删除整个文件夹前需要再次确认；取消勾选 = 视为已确认危险操作，直接删除（立即生效）", [&] {
        bool need = !p.deleteSkipConfirm;
        if (ImGui::Checkbox("##delconfirm", &need)) { p.deleteSkipConfirm = !need; dirty = true; }
    });
}

// ================= 校验 =================

// 审计修复：与引擎 ConfigLoader 的 >0 校验对齐（这些项 <=0 会被引擎静默改用默认值）
static bool mustBePositive(const std::string& name) {
    static const char* kNames[] = {
        "鼠标移动耗时", "鼠标点击间隔", "键盘按键间隔", "滚轮每格滚动量",
        "默认图片轮询间隔", "默认图片轮询超时", "默认文本轮询间隔", "默认文本轮询超时"
    };
    for (const char* n : kNames)
        if (name == n) return true;
    return false;
}

// 审计修复：引擎 ConfigLoader 对这两项要求 >= 0（负数同样会被静默改用默认值）
static bool mustBeNonNegative(const std::string& name) {
    return name == "启动延迟秒" || name == "文本输入间隔";
}

static std::string validateAll() {
    for (auto& r : g_s.rows) {
        const CfgItem* d = findItem(r.name);
        if (!d) continue;
        if (r.val.empty()) continue;
        if (d->type == CfgType::Float || d->type == CfgType::Int) {
            // 完整消费 + 有限值：原来用 std::stod 只取可解析前缀，'3abc' 这类输入会通过校验
            const char* s = r.val.c_str();
            char* end = nullptr;
            errno = 0;
            const double v = std::strtod(s, &end);
            if (end == s || *end != '\0' || errno == ERANGE || !std::isfinite(v))
                return "「" + r.name + "」不是有效数字";
            if (d->type == CfgType::Int && r.val.find('.') != std::string::npos)
                return "「" + r.name + "」需要整数";
            if (d->maxv > 0 && (v < d->minv || v > d->maxv))
                return "「" + r.name + "」超出范围 " +
                    std::to_string(d->minv) + "~" + std::to_string(d->maxv);
            // 审计修复：引擎 ConfigLoader 对这些项要求 > 0，UI 原来放行 0/负数（保存"成功"但运行时无效）
            if (mustBePositive(r.name) && v <= 0.0)
                return "「" + r.name + "」必须大于 0（引擎对 <=0 的值会改用默认值）";
            if (mustBeNonNegative(r.name) && v < 0.0)
                return "「" + r.name + "」不能为负数（引擎对负值会改用默认值）";
        }
        if (r.name == "整体循环次数") {
            // 同样要求完整消费：'5abc' 不再被当成 5
            const char* s = r.val.c_str();
            char* end = nullptr;
            errno = 0;
            const long n = std::strtol(s, &end, 10);
            if (end == s || *end != '\0' || errno == ERANGE)
                return "整体循环次数不是有效整数";
            if (n == 0) return "整体循环次数 = 0 为无效值，运行将报错退出（引擎规则）";
            if (n < -1) return "整体循环次数仅支持 -1（无限）或正数";
        }
        if (r.name == "参数分隔符" && r.val.size() != 1)
            return "参数分隔符必须恰好一个字符";
    }
    return "";
}

// 审计修复：「全部恢复默认」写表逻辑（正常确认与"覆盖外部修改"两条路径共用）；
// 保存失败时保留界面/undo/mtime 原状，允许重试（原来失败也清空，进一步掩盖失败）
static void applyRestoreAllDefaults(UiApp& app) {
    std::vector<std::pair<std::string, std::string>> changes;
    for (auto& r : g_s.rows) changes.push_back({ r.name, "" });
    std::string e = excelSaveConfig(app.scriptPath, changes);
    g_s.msg = e.empty() ? "已全部恢复默认" : "失败：" + e;
    g_s.msgErr = !e.empty();
    if (!e.empty()) return; // 失败：界面/undo/mtime 保持编辑状态
    reloadRuntimeConfig(app);
    for (auto& r : g_s.rows) { r.val = ""; r.orig = ""; r.changed = false; r.inEdit = false; }
    g_s.undo.clear();
    g_s.mtime = fileMtime(app.scriptPath);
}

// ================= 右栏：连续滚动页 =================

// 分区标题：主文字色（不再用蓝色，强调色留给选中/修改/保存）；
// withBar=true 时左侧画主题强调色竖条（「本机偏好」父级与卡片标题都带，层级由字号 1.22/1.15 区分）
static void sectionTitle(const char* title, float scale, bool withBar) {
    if (withBar) {
        const ImVec2 p = ImGui::GetCursorScreenPos();
        const float textH = ImGui::GetTextLineHeight();
        ImGui::GetWindowDrawList()->AddRectFilled(
            ImVec2(p.x - 11.0f, p.y + 3.0f),
            ImVec2(p.x - 8.0f, p.y + textH * 0.9f),
            ImGui::GetColorU32(colAccent()), 1.5f);
    }
    ImGui::PushFont(nullptr, ImGui::GetStyle().FontSizeBase * scale);
    ImGui::PushStyleColor(ImGuiCol_Text, ImGui::GetStyleColorVec4(ImGuiCol_Text));
    ImGui::TextUnformatted(title);
    ImGui::PopStyleColor();
    ImGui::PopFont();
}

static void renderSectionHeader(const Section& s) {
    if (s.parent) {
        sectionTitle(s.title.c_str(), 1.22f, true); // 「本机偏好」父标题 + 强调色竖条
        ImGui::PushStyleColor(ImGuiCol_Text, colSecondaryText());
        ImGui::PushTextWrapPos(0.0f);
        ImGui::TextWrapped("仅保存于本机，修改后自动生效");
        ImGui::PopTextWrapPos();
        ImGui::PopStyleColor();
        ImGui::Dummy(ImVec2(0, 4));
        return;
    }
    // 卡片标题 1.15x + 强调色竖条：与「本机偏好」父标题（1.22x + 竖条）同一视觉语言，层级低一档
    sectionTitle(s.title.c_str(), 1.15f, true);
    ImGui::Dummy(ImVec2(0, 2));
}

static void renderSectionBody(const Section& s) {
    if (s.parent) return;
    if (s.prefsPart >= 0) {
        bool dirty = false;
        if (s.prefsPart == 0) drawPrefsAppearance(dirty);
        else if (s.prefsPart == 1) drawPrefsEditing(dirty);
        else if (s.prefsPart == 2) drawPrefsBackup(dirty);
        if (dirty) saveUiPrefs(); // 本机偏好改动立即写入 Temp\ui_prefs.txt
        return;
    }
    bool any = false;
    for (int i = s.rowBegin; i < s.rowEnd && i < (int)g_s.rows.size(); ++i) {
        any = true;
        renderItem(g_s.rows[(size_t)i]);
    }
    if (!any) ImGui::TextColored(colSecondaryText(), "（配置表中没有这一组的配置项）");
}

// 卡片内边距（右栏每个配置分组一张圆角卡片；「本机偏好」父标题只作分组头）
static constexpr float kCardPadX = 16.0f;
static constexpr float kCardPadT = 14.0f;
static constexpr float kCardPadB = 12.0f;
// 卡片与 page child 左右边缘的留白（原来卡片左缘画到 child 外 16px，被 child 裁剪 → 左右不对称看着"歪"）
static constexpr float kPagePadX = 8.0f;

static void renderSection(int i) {
    Section& s = g_s.sections[(size_t)i];
    if (i > 0) ImGui::Dummy(ImVec2(0, 16)); // 卡片之间的间隔
    const ImVec2 secStart = ImGui::GetCursorScreenPos();
    const bool card = !s.parent; // 父标题不画卡片，只作分组头
    // 两帧法：用上一帧记录的高度画卡片背景（先画背景、后渲染内容；首帧无高度则不画）
    if (card && s.cardH > 0.0f) {
        const float availW = ImGui::GetContentRegionAvail().x;
        // 卡片左右各留 kPagePadX：全部落在 child 内容区内，左右对称、不被裁剪
        const ImVec2 p0(secStart.x + kPagePadX, secStart.y - 6.0f);
        const ImVec2 p1(secStart.x + availW - kPagePadX, secStart.y - 6.0f + s.cardH);
        ImDrawList* dl = ImGui::GetWindowDrawList();
        dl->AddRectFilled(p0, p1, ImGui::GetColorU32(colCardBg()), 8.0f);
        dl->AddRect(p0, p1, ImGui::GetColorU32(colCardBorder()), 8.0f);
        // 分列参考线：标签右对齐到控件列（标签距线 12px、线距控件列 12px，左右都不拥挤）。
        // 起点下移到卡片标题行之下：标题文字从内容左缘起排，长分组名会与竖线重叠（复查反馈）
        {
            ImVec4 lineCol = ImGui::GetStyleColorVec4(ImGuiCol_Separator);
            lineCol.w = uiThemeIsLight() ? 0.45f : 0.30f;
            const float lineX = secStart.x + kPagePadX + kCardPadX + g_s.labelW - 12.0f;
            const float lineTop = p0.y + kCardPadT + ImGui::GetStyle().FontSizeBase * 1.35f;
            dl->AddLine(ImVec2(lineX, lineTop), ImVec2(lineX, p1.y - 12.0f),
                        ImGui::GetColorU32(lineCol), 1.0f);
        }
    }
    ImGui::Indent(kPagePadX + kCardPadX);
    g_s.rowX0 = ImGui::GetCursorPosX(); // 行起点随缩进更新（renderItem/settingRow/descLine 使用）
    if (card) ImGui::Dummy(ImVec2(0, kCardPadT - 6.0f)); // 卡片内上留白（背景从 -6 开始）
    s.screenY = ImGui::GetCursorScreenPos().y; // 段标题屏幕 Y（跳转/高亮）
    renderSectionHeader(s);
    renderSectionBody(s);
    if (card) ImGui::Dummy(ImVec2(0, kCardPadB));
    ImGui::Unindent(kPagePadX + kCardPadX);
    if (card) s.cardH = ImGui::GetCursorScreenPos().y - (secStart.y - 6.0f);
}

// 视口顶部（page child 内容区起点）的屏幕 Y
// 非 bordered child 的 WindowPadding 会被 ImGui 置 0，所以用 child 窗口顶；
// 旧实现额外加 style.WindowPadding.y 会多算一段，跳转/高亮会偏
static float g_pageTopY = 0.0f;
static float pageViewTop() {
    return g_pageTopY > 0.0f ? g_pageTopY : ImGui::GetWindowPos().y;
}

// 左栏高亮跟随右栏滚动位置：取「视口顶部所在的那一节」
// （之前取"最后一个已滚过顶部的段"，滚到底部时会高亮已经看不见的上一节）
static void updateNavSelFromScroll() {
    // 高亮「覆盖视口顶部的那张卡片」：取标题已滚过视口顶部的最后一段；
    // 最后一段的标题已进入视口时收口到最后一节（滚到底不再高亮上一节）。
    // 旧实现取「第一个标题仍在顶部下方」的段，卡片标题刚滚出上边界时会提前亮到下一组。
    const float top = pageViewTop() - 10.0f;
    const float bottom = ImGui::GetWindowPos().y + ImGui::GetWindowHeight();
    int sel = 0;
    for (int i = 0; i < (int)g_s.sections.size(); ++i)
        if (g_s.sections[i].screenY > -1e8f && g_s.sections[i].screenY <= top) sel = i;
    if (!g_s.sections.empty() && g_s.sections.back().screenY > -1e8f
        && g_s.sections.back().screenY <= bottom)
        sel = (int)g_s.sections.size() - 1;
    g_s.navSel = sel;
}

// 跳转动画（点击左栏后平滑滚动；用户一动滚轮/滚动条/鼠标按下就立刻交还控制权）
static void updateScrollAnimation() {
    if (g_s.jumpReq >= 0) {
        const int j = g_s.jumpReq;
        if (j >= 0 && j < (int)g_s.sections.size() && g_s.sections[(size_t)j].screenY > -1e8f) {
            // 目标滚动量 = 当前滚动 + (段标题屏幕 Y - 视口顶部)，让该段标题贴到视口顶部
            const float delta = g_s.sections[(size_t)j].screenY - pageViewTop();
            g_s.scrollTarget = (std::max)(0.0f, ImGui::GetScrollY() + delta - 4.0f);
            g_s.jumpReq = -1;
            g_s.navLock = true;
            g_s.animExpect = -1.0f; // 新动画从当前位置重新校准，避免上一段动画的预期值误判
        }
    }
    if (g_s.scrollTarget < 0.0f) {
        g_s.animExpect = -1.0f;
        return;
    }
    // 用户接管：滚轮，或在内容区按住鼠标（点控件/拖滚动条）——立刻停动画，避免和用户抢导致来回抖
    const ImGuiIO& io = ImGui::GetIO();
    if (ImGui::IsWindowHovered() && (io.MouseWheel != 0.0f || ImGui::IsMouseDown(ImGuiMouseButton_Left))) {
        g_s.scrollTarget = -1.0f;
        g_s.navLock = false;
        g_s.animExpect = -1.0f;
        return;
    }
    const float cur = ImGui::GetScrollY();
    const float maxY = ImGui::GetScrollMaxY();
    // 实际滚动量与上一帧设定值不符 = 滚动条被拖动/被外部改写：放弃动画，停在用户的位置
    if (g_s.animExpect >= 0.0f && fabsf(cur - g_s.animExpect) > 3.0f) {
        g_s.scrollTarget = -1.0f;
        g_s.navLock = false;
        g_s.animExpect = -1.0f;
        return;
    }
    float goal = g_s.scrollTarget;
    if (maxY > 0.0f && goal > maxY) goal = maxY; // 目标超出最大滚动量（最后一段不足一屏）：贴到底部
    // 已到底且目标也在底部：直接结束，避免动画永远追不上一个到不了的目标
    if (maxY > 0.0f && cur >= maxY - 0.5f && goal >= maxY - 0.5f) {
        ImGui::SetScrollY(maxY);
        g_s.scrollTarget = -1.0f;
        g_s.navLock = false;
        g_s.animExpect = maxY;
        return;
    }
    if (fabsf(goal - cur) < 1.0f) {
        ImGui::SetScrollY(goal);
        g_s.scrollTarget = -1.0f;
        g_s.navLock = false;
        g_s.animExpect = goal;
        return;
    }
    const float next = cur + (goal - cur) * 0.42f;
    ImGui::SetScrollY(next);
    // 记录下一帧实际会落到的位置（SetScrollY 会在窗口 Begin 时按 ScrollMax 收口）
    g_s.animExpect = (maxY > 0.0f && next > maxY) ? maxY : next;
}

// ================= 左栏：分区快捷查找 =================

static void renderNav() {
    // 左栏宽度/行高随字号缩放（18px 字号下约 194px 宽、32px 高）
    const float navW = ImGui::GetFontSize() * 10.8f;
    ImGui::BeginChild("##nav", ImVec2(navW, 0), ImGuiChildFlags_None);
    ImGui::Dummy(ImVec2(0, 2));
    // 组别说明：与导航文字同一缩进（14px），避免说明文字贴左边缘、与下方项错位；
    // 没有工作簿时只有本机偏好，顶部标题随之切换
    ImGui::Indent(14.0f);
    if (g_s.rows.empty()) {
        ImGui::TextColored(colSecondaryText(), "本机偏好");
        ImGui::TextColored(colWeakText(), "修改后自动保存");
    } else {
        ImGui::TextColored(colSecondaryText(), "配置表");
        ImGui::TextColored(colWeakText(), "保存后生效");
    }
    ImGui::Unindent(14.0f);
    ImGui::Dummy(ImVec2(0, 6));
    const float itemH = ImGui::GetFontSize() * 1.8f;
    for (int i = 0; i < (int)g_s.sections.size(); ++i) {
        const Section& s = g_s.sections[(size_t)i];
        if (s.parent) { // 「本机偏好」分组前加分隔（本身也可点击跳转）
            ImGui::Dummy(ImVec2(0, 12));
            ImGui::Separator();
            ImGui::Dummy(ImVec2(0, 4));
        }
        if (s.prefsPart >= 0) ImGui::Indent(ImGui::GetFontSize() * 0.67f);
        const ImVec2 p = ImGui::GetCursorScreenPos();
        const bool sel = (g_s.navSel == i);
        const float rowW = ImGui::GetContentRegionAvail().x;
        const ImVec4 accent = colAccent();
        ImGui::PushID(i); // 分组名来自 xlsx，可能重名/与固定段同名 → 用序号做 ID
        ImGui::PushStyleVar(ImGuiStyleVar_SelectableRounding, 6.0f);
        ImGui::PushStyleColor(ImGuiCol_Header, ImVec4(accent.x, accent.y, accent.z,
                                                     uiThemeIsLight() ? 0.14f : 0.20f));
        ImGui::PushStyleColor(ImGuiCol_HeaderHovered, ImVec4(accent.x, accent.y, accent.z, 0.10f));
        ImGui::PushStyleColor(ImGuiCol_HeaderActive, ImVec4(accent.x, accent.y, accent.z, 0.26f));
        // Selectable 只作命中区与高亮背景（空 label）；文字单独画——ImGui 的 Selectable 文字
        // 不读 FramePadding，之前靠加内边距给导轨留空间并不生效，会与导轨叠在一起
        if (ImGui::Selectable("##row", sel, ImGuiSelectableFlags_None, ImVec2(rowW, itemH))) {
            g_s.jumpReq = i;
            g_s.navSel = i;
            g_s.navLock = true;
        }
        ImGui::PopStyleColor(3);
        ImGui::PopStyleVar();
        ImGui::PopID();
        // 文字：内缩 14px、垂直居中；「本机偏好」父项未选中时用次要色，选中/普通项用正文色
        const bool dim = s.parent && !sel;
        const ImU32 tc = ImGui::GetColorU32(dim ? colSecondaryText()
                                                : ImGui::GetStyleColorVec4(ImGuiCol_Text));
        ImDrawList* dl = ImGui::GetWindowDrawList();
        dl->AddText(ImVec2(p.x + 14.0f, p.y + (itemH - ImGui::GetTextLineHeight()) * 0.5f),
                    tc, s.title.c_str());
        if (sel) { // 导轨 1~3px（文字从 14px 起，留出净空）
            dl->AddRectFilled(ImVec2(p.x + 1.0f, p.y + 7.0f), ImVec2(p.x + 3.0f, p.y + itemH - 7.0f),
                              ImGui::GetColorU32(accent), 1.0f);
        }
        if (s.parent) { // 「自动保存」小字与父项文字同缩进（14px），与「保存后生效」对应
            ImGui::Indent(14.0f);
            ImGui::TextColored(colWeakText(), "自动保存");
            ImGui::Unindent(14.0f);
        }
        if (s.prefsPart >= 0) ImGui::Unindent(ImGui::GetFontSize() * 0.67f);
    }
    ImGui::EndChild();
}

// ================= 主窗口 =================

void drawSettings(UiApp& app) {
    if (!app.showSettings) return;
    const bool noFile = app.scriptPath.empty(); // 未打开表格：不读表，直接提示（避免空路径读盘）
    // 审计修复：scriptPath 变化（先开设置后加载表格/另存为）时自动重载，不再永久停留在空状态
    if (!noFile && (!g_s.loaded || g_s.loadedPath != app.scriptPath)) loadState(app);

    ImGui::SetNextWindowSize(ImVec2(980, 680), ImGuiCond_FirstUseEver);
    ImGui::SetNextWindowSizeConstraints(ImVec2(860, 540), ImVec2(FLT_MAX, FLT_MAX));
    // 局部圆角/内边距（只在设置窗口作用域内生效，不改全局样式、不影响主界面）
    ImGui::PushStyleVar(ImGuiStyleVar_WindowRounding, 8.0f);
    ImGui::PushStyleVar(ImGuiStyleVar_ChildRounding, 8.0f);
    ImGui::PushStyleVar(ImGuiStyleVar_FrameRounding, 6.0f);
    ImGui::PushStyleVar(ImGuiStyleVar_PopupRounding, 10.0f);
    ImGui::PushStyleVar(ImGuiStyleVar_WindowPadding, ImVec2(16, 12));
    ImGui::Begin("设置", &app.showSettings, ImGuiWindowFlags_NoCollapse | ImGuiWindowFlags_NoScrollbar);
    // Ctrl+Z 撤销（仅设置窗口聚焦时；避免与步骤列表的 Ctrl+Z 冲突）
    // 审计修复：文本框编辑中不接管 Ctrl+Z，交给 ImGui InputText 内建撤销（原来两套撤销同时触发）
    if (!ImGui::GetIO().WantTextInput && ImGui::IsWindowFocused(ImGuiFocusedFlags_RootAndChildWindows)
        && ImGui::GetIO().KeyCtrl && ImGui::IsKeyPressed(ImGuiKey_Z, false))
        doUndo();
    if (noFile) {
        // 06：没有工作簿时仍允许进入本机偏好（原来整窗提前 return，连本机设置都进不去）。
        // 页面只构造「本机偏好」三节，不读配置表；工作簿相关按钮禁用。
        if (g_s.loaded || g_s.sections.empty() || !g_s.sections.front().parent) {
            g_s.loaded = false;
            g_s.loadedPath.clear();
            g_s.err.clear();
            g_s.rows.clear();
            g_s.sections.clear();
            Section parent;
            parent.title = "本机偏好";
            parent.parent = true;
            g_s.sections.push_back(parent);
            const char* names[] = { "外观", "编辑与取点", "备份与文件操作" };
            for (int k = 0; k < 3; ++k) {
                Section s;
                s.title = names[k];
                s.prefsPart = k;
                g_s.sections.push_back(s);
            }
            g_s.navSel = 0;
            g_s.navLock = false;
            g_s.scrollTarget = -1.0f;
        }
    } else if (!g_s.err.empty()) {
        ImGui::TextColored(uiColError(), "%s", g_s.err.c_str());
    }

    // 顶栏：保存（强调色实心主按钮，无改动时禁用）/ 全部恢复默认（次按钮）；
    // 改动徽标与保存反馈共用按钮行右侧（去掉原来固定占两行的空反馈槽）
    const float btnW = ImGui::GetFontSize() * 7.8f; // 按钮宽度随字号缩放（18px 时约 140px）
    int changedN = 0;
    for (auto& r : g_s.rows) if (r.changed) ++changedN;
    const ImVec4 acc = colAccent();
    const ImVec4 onAcc = colOnAccent();
    ImGui::BeginDisabled(noFile || changedN == 0); // 无改动/无工作簿时禁用保存：避免点进验证/冲突/重载空流程
    ImGui::PushStyleColor(ImGuiCol_Button, acc);
    ImGui::PushStyleColor(ImGuiCol_ButtonHovered, mixCol(acc, onAcc, 0.14f)); // 亮/暗一档
    ImGui::PushStyleColor(ImGuiCol_ButtonActive, mixCol(acc, onAcc, 0.24f));
    ImGui::PushStyleColor(ImGuiCol_Text, onAcc); // 文字色按强调色亮度自动黑/白
    const bool saveClicked = ImGui::Button("保存到配置表", ImVec2(btnW, 0));
    ImGui::PopStyleColor(4);
    ImGui::EndDisabled();
    if (saveClicked) {
        std::string v = validateAll();
        if (!v.empty()) {
            g_s.msg = "无法保存：" + v;
            g_s.msgErr = true;
        } else if (fileMtime(app.scriptPath) != g_s.mtime) {
            g_s.modal = 1; // 外部修改 → 三选一
        } else {
            std::vector<std::pair<std::string, std::string>> changes;
            for (auto& r : g_s.rows) if (r.changed) changes.push_back({ r.name, r.val });
            std::string e = excelSaveConfig(app.scriptPath, changes);
            if (e.empty()) {
                // 启动方式/控制台这两项在程序启动时读取：单独标注"重启后生效"
                int restartN = 0;
                for (auto& c : changes)
                    if (c.first == "是否使用Imgui" || c.first == "引擎是否替代cmd") ++restartN;
                for (auto& r : g_s.rows) { r.orig = r.val; r.changed = false; r.inEdit = false; }
                g_s.undo.clear();
                g_s.mtime = fileMtime(app.scriptPath);
                g_s.msg = "已保存 " + std::to_string(changes.size()) + " 项"
                        + (restartN ? "（" + std::to_string(restartN) + " 项重启后生效）" : "")
                        + "；运行时配置已即时生效";
                g_s.msgErr = false;
                reloadRuntimeConfig(app); // 立即刷新 g_cfg：图片目录/速度倍率等马上生效
            } else {
                g_s.msg = "保存失败：" + e;
                g_s.msgErr = true;
            }
        }
    }
    ImGui::SameLine(0.0f, 12.0f);
    // 次按钮：面板底 + 正文色，不与主按钮竞争（危险操作的颜色只留在确认弹窗里）
    ImGui::PushStyleColor(ImGuiCol_Button, ImGui::GetStyleColorVec4(ImGuiCol_FrameBg));
    ImGui::PushStyleColor(ImGuiCol_ButtonHovered, ImGui::GetStyleColorVec4(ImGuiCol_FrameBgHovered));
    ImGui::PushStyleColor(ImGuiCol_ButtonActive, ImGui::GetStyleColorVec4(ImGuiCol_FrameBgActive));
    if (ImGui::Button("全部恢复默认", ImVec2(btnW, 0))) g_s.modal = 2;
    ImGui::PopStyleColor(3);
    ImGui::SameLine(0.0f, 16.0f);
    if (!g_s.msg.empty()) { // 单行反馈：过长时悬停看全文（不再固定占两行）
        ImGui::TextColored(g_s.msgErr ? uiColError() : uiColSuccess(), "%s", g_s.msg.c_str());
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("%s", g_s.msg.c_str());
    } else if (changedN > 0) {
        ImGui::TextColored(uiColWarn(), "● %d 项未保存", changedN);
    } else {
        ImGui::TextColored(colWeakText(), "无未保存改动");
    }
    // 右上角：版本号（弱色）。窗口过窄时跳过，避免和左侧反馈文字重叠
    {
        const float vw = ImGui::CalcTextSize(kAppVersion).x;
        const float targetX = ImGui::GetWindowWidth() - vw - ImGui::GetStyle().WindowPadding.x;
        if (targetX > ImGui::GetCursorPosX() + 12.0f) {
            ImGui::SameLine();
            ImGui::SetCursorPosX(targetX);
            ImGui::TextColored(colWeakText(), "%s", kAppVersion);
        }
    }
    ImGui::Separator();

    // 状态信息行（固定在顶栏下方，不参与内容滚动）：
    // 文件名 + 路径尾段（悬停看完整路径）；右侧「本机偏好自动保存 · Ctrl+Z 撤销」。
    // 注：原方案要求贴在窗口底部，但两列 child（nav/page）在 SameLine 布局下底部坐标不可靠
    //（多次尝试仍会被 child 光标状态干扰），按最小改动移到顶栏下方固定行。
    {
        std::string fn = app.scriptPath;
        std::string dir = app.scriptPath;
        auto pos = fn.find_last_of("\\/");
        if (pos != std::string::npos) { fn = fn.substr(pos + 1); dir = dir.substr(0, pos); }
        if (dir.size() > 28) dir = "…" + dir.substr(dir.size() - 28); // 目录只保留尾段
        const char* right = "本机偏好自动保存 · Ctrl+Z 撤销";
        const float rw = ImGui::CalcTextSize(right).x;
        const float maxLeft = ImGui::GetContentRegionAvail().x - rw - 16.0f;
        std::string left = noFile ? std::string("（未打开工作簿）") : fn + " · " + dir;
        if (!noFile) {
            if (ImGui::CalcTextSize(left.c_str()).x > maxLeft) left = fn + " · …"; // 放不下先裁目录
            if (ImGui::CalcTextSize(left.c_str()).x > maxLeft) left = "…";         // 再放不下只留省略
        }
        ImGui::TextColored(colWeakText(), "%s", left.c_str());
        if (!noFile && ImGui::IsItemHovered()) ImGui::SetTooltip("%s", app.scriptPath.c_str());
        // 右侧状态直接跟在路径后（左对齐）：SetCursorPosX 右对齐在不同 DPI/窗口宽度下会贴出窗口被裁
        ImGui::SameLine();
        ImGui::TextColored(colWeakText(), "·  %s", right);
    }

    // 左栏：分区快捷查找（点击后右栏滚动到对应分区，不再切换右侧内容）
    renderNav();
    ImGui::SameLine();

    // 右栏：全部设置连续滚动的一页
    ImGui::BeginChild("##page", ImVec2(0, 0), ImGuiChildFlags_None);
    g_pageTopY = ImGui::GetWindowPos().y; // child 内容区顶部（非 bordered child 无 padding）
    // 顶部留白：首张卡片背景从 -6 开始画，没有留白时上沿会被 child 裁剪（"卡片被切开"）
    ImGui::Dummy(ImVec2(0, 8.0f));
    // 每帧按当前字号/窗口宽度算标签列宽：标签最长项 + 余量，但不挤占控件列
    {
        const float fs = ImGui::GetFontSize();
        float labelW = fs * 8.3f; // 约 150（18px 字号），随字号缩放
        for (auto& r : g_s.rows)
            labelW = (std::max)(labelW, ImGui::CalcTextSize(r.name.c_str()).x);
        static const char* kLocalLabels[] = {
            "UI 字号", "浅色变体颜色倾向", "自定义主题色 RGB",
            "撤回次数", "自定义点或范围时隐藏引擎",
            "保存前自动备份", "备份保留份数", "删除文件前二次确认"
        };
        for (const char* l : kLocalLabels) labelW = (std::max)(labelW, ImGui::CalcTextSize(l).x);
        const float availW = ImGui::GetContentRegionAvail().x;
        const float innerW = (std::max)(220.0f, availW - 2.0f * (kPagePadX + kCardPadX));
        g_s.rowX0 = ImGui::GetCursorPosX();
        g_s.labelW = (std::min)(labelW + fs * 1.5f, innerW * 0.5f);
    }
    updateScrollAnimation();
    for (int i = 0; i < (int)g_s.sections.size(); ++i) renderSection(i);
    // 底部留白：末张卡片下沿不被 child 裁剪（滚到底也能看到完整圆角）
    ImGui::Dummy(ImVec2(0, 8.0f));
    if (!g_s.navLock && g_s.scrollTarget < 0.0f) updateNavSelFromScroll();
    ImGui::EndChild();

    // 弹窗：外部修改
    if (g_s.modal == 1) {
        ImGui::OpenPopup("文件已被外部修改");
        bool open = true; // 点 X / Esc 关闭时同步清 modal，否则下一帧又自动打开
        if (ImGui::BeginPopupModal("文件已被外部修改", &open, ImGuiWindowFlags_AlwaysAutoResize)) {
            ImGui::TextUnformatted("script.xlsx 在你打开设置后已被外部修改。");
            if (ImGui::Button("覆盖保存")) {
                std::vector<std::pair<std::string, std::string>> changes;
                for (auto& r : g_s.rows) if (r.changed) changes.push_back({ r.name, r.val });
                std::string e = excelSaveConfig(app.scriptPath, changes);
                g_s.msg = e.empty() ? "已保存（覆盖外部修改）" : "保存失败：" + e;
                g_s.msgErr = !e.empty();
                // 只在保存成功时刷新基准时间：失败后仍保留旧基准，避免把别人的改动误判成"自己的"
                if (e.empty()) {
                    // 与普通保存一致地提交脏标记：原来只重载配置，页面继续显示"未保存"
                    for (auto& r : g_s.rows) {
                        if (r.changed) { r.orig = r.val; r.changed = false; r.inEdit = false; }
                    }
                    g_s.undo.clear();
                    reloadRuntimeConfig(app);
                    g_s.mtime = fileMtime(app.scriptPath);
                }
                g_s.modal = 0;
                ImGui::CloseCurrentPopup();
            }
            ImGui::SameLine();
            if (ImGui::Button("重新加载")) {
                loadState(app);
                g_s.modal = 0;
                ImGui::CloseCurrentPopup();
            }
            ImGui::SameLine();
            if (ImGui::Button("取消")) { g_s.modal = 0; ImGui::CloseCurrentPopup(); }
            ImGui::EndPopup();
        }
        if (!open) g_s.modal = 0;
    }
    // 弹窗：全部恢复默认
    if (g_s.modal == 2) {
        ImGui::OpenPopup("全部恢复默认");
        bool open = true;
        if (ImGui::BeginPopupModal("全部恢复默认", &open, ImGuiWindowFlags_AlwaysAutoResize)) {
            if (!g_s.restoreConflict) {
                ImGui::TextUnformatted("把所有配置项恢复为默认（B 列全部清空）？");
                ImGui::TextColored(colSecondaryText(), "（仅配置表；「本机偏好」不受影响）");
                if (ImGui::Button("确认")) {
                    // 审计修复：恢复默认也走外部修改检测（与普通保存一致），冲突时弹三选一
                    if (fileMtime(app.scriptPath) != g_s.mtime) {
                        g_s.restoreConflict = true;
                    } else {
                        applyRestoreAllDefaults(app);
                        g_s.modal = 0;
                        ImGui::CloseCurrentPopup();
                    }
                }
                ImGui::SameLine();
                if (ImGui::Button("取消")) {
                    g_s.restoreConflict = false;
                    g_s.modal = 0;
                    ImGui::CloseCurrentPopup();
                }
            } else {
                ImGui::TextUnformatted("script.xlsx 在你打开设置后已被外部修改。");
                ImGui::TextUnformatted("继续恢复默认会把这些外部改动一并清空。");
                if (ImGui::Button("覆盖并恢复默认")) {
                    applyRestoreAllDefaults(app);
                    g_s.restoreConflict = false;
                    g_s.modal = 0;
                    ImGui::CloseCurrentPopup();
                }
                ImGui::SameLine();
                if (ImGui::Button("重新加载")) {
                    loadState(app);
                    g_s.restoreConflict = false; // 与另两个分支一致：复位冲突态，避免下次直接进三选一
                    g_s.modal = 0;
                    ImGui::CloseCurrentPopup();
                }
                ImGui::SameLine();
                if (ImGui::Button("取消")) {
                    g_s.restoreConflict = false;
                    g_s.modal = 0;
                    ImGui::CloseCurrentPopup();
                }
            }
            ImGui::EndPopup();
        }
        // P2-6：点标题栏 X 关闭时同时复位冲突态，避免下次打开直接进入三选一
        if (!open) { g_s.modal = 0; g_s.restoreConflict = false; }
    }

    ImGui::End();
    ImGui::PopStyleVar(5);
}

} // namespace axui
