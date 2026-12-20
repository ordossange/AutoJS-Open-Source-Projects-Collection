#include "ui/LogWin.h"
#include "core/Logger.h" // g_log / exeDir / utf8ToWstring
#include "imgui.h"
#include <Windows.h>
#include <shellapi.h>
#include <fstream>
#include <string>

namespace axui {

// 审计修复：日志增量读取——记录已消费偏移，只读新增字节，并只保留尾部 kKeepLines 行
// （原来每 0.5s 把整个文件读入再全量切分，日志变长后会周期性卡主线程）
static const size_t kKeepLines = 2000;
static const unsigned long long kFullReloadBytes = 512 * 1024; // 首次/换文件时最多回读的尾部字节数
static std::string s_logFile;                                 // 当前跟踪的日志文件
static unsigned long long s_readPos = 0;                      // 已消费到的字节偏移（完整行边界之后）
static std::string s_partial;                                 // 未成行的尾巴（文件正在写入时）
static std::string s_text;                                    // 已显示内容（尾部 ≤ kKeepLines 行）
static bool s_scrollBottom = true;                            // 刷新后有新内容 → 本帧滚到底

static void resetLogCache() {
    s_readPos = 0;
    s_partial.clear();
    s_text.clear();
}

// 只保留尾部 keep 行，避免内存无限增长
static void trimTailLines(std::string& s, size_t keep) {
    size_t seen = 0;
    for (size_t i = s.size(); i > 0; --i) {
        if (s[i - 1] != '\n') continue;
        if (++seen > keep) { s.erase(0, i); return; }
    }
}

static void appendLogBytes(const std::string& bytes) {
    std::string data = s_partial;
    data += bytes;
    s_partial.clear();
    size_t start = 0;
    for (size_t i = 0; i < data.size(); ++i) {
        if (data[i] != '\n') continue;
        size_t len = i - start;
        if (len > 0 && data[start + len - 1] == '\r') --len; // CRLF
        s_text.append(data, start, len);
        s_text.push_back('\n');
        start = i + 1;
    }
    if (start < data.size()) s_partial = data.substr(start);
    trimTailLines(s_text, kKeepLines);
}

static void refreshLog() {
    std::string file = ax::g_log.currentFile();
    if (file.empty()) return; // 尚未建立：界面显示提示
    if (file != s_logFile) {  // 换文件（每次运行新日志）→ 从头重读
        s_logFile = file;
        resetLogCache();
    }
    std::ifstream f(ax::utf8ToWstring(file), std::ios::binary);
    if (!f.is_open()) return;
    f.seekg(0, std::ios::end);
    std::streamoff endPos = f.tellg();
    if (endPos < 0) return;
    unsigned long long total = (unsigned long long)endPos;
    if (total < s_readPos) resetLogCache(); // 文件被截断/轮换

    if (s_readPos == 0 && total > kFullReloadBytes) {
        // 首次只回读尾部一段，并跳过可能被截断的首个半行
        f.seekg((std::streamoff)(total - kFullReloadBytes), std::ios::beg);
        std::string skip;
        std::getline(f, skip);
        s_readPos = total - kFullReloadBytes + skip.size() + 1;
        if (s_readPos > total) s_readPos = total;
        s_partial.clear();
        s_text.clear();
    }
    if (total <= s_readPos) return; // 无新内容
    f.clear();
    f.seekg((std::streamoff)s_readPos, std::ios::beg);
    std::string bytes;
    bytes.resize((size_t)(total - s_readPos));
    f.read(&bytes[0], (std::streamsize)bytes.size());
    bytes.resize((size_t)f.gcount());
    if (bytes.empty()) return;
    if (s_readPos == 0 && bytes.size() >= 3 && (unsigned char)bytes[0] == 0xEF
        && (unsigned char)bytes[1] == 0xBB && (unsigned char)bytes[2] == 0xBF) {
        bytes.erase(0, 3); // 跳过 UTF-8 BOM（偏移同步跳过 3 字节）
        s_readPos = 3;
    }
    if (bytes.empty()) return;
    appendLogBytes(bytes);
    s_readPos += bytes.size();
    s_scrollBottom = true;
}

void drawLogWin(UiApp& app) {
    if (!app.showLog) return;
    static double s_last = 0;
    static bool s_follow = true;
    ImGui::SetNextWindowSize(ImVec2(820, 500), ImGuiCond_FirstUseEver);
    ImGui::Begin("日志面板", &app.showLog, ImGuiWindowFlags_NoCollapse);
    std::string file = ax::g_log.currentFile();
    ImGui::TextDisabled("日志文件：%s", file.empty() ? "（尚未建立，跑一次脚本后生成）" : file.c_str());
    ImGui::SameLine();
    if (ImGui::SmallButton("打开日志目录")) {
        std::string dir = ax::exeDir() + "\\Log";
        CreateDirectoryW(ax::utf8ToWstring(dir).c_str(), nullptr);
        ShellExecuteW(nullptr, L"open", ax::utf8ToWstring(dir).c_str(), nullptr, nullptr, SW_SHOWNORMAL);
    }
    ImGui::SameLine();
    ImGui::Checkbox("跟随最新", &s_follow);
    ImGui::SameLine();
    // 审计修复：手动「刷新」强制重读日志尾部（增量读取可能错过原地改写），自动刷新仍走增量
    if (ImGui::SmallButton("刷新")) { s_logFile.clear(); resetLogCache(); s_last = 0; }
    ImGui::SameLine();
    ImGui::TextDisabled("（显示最后 2000 行，0.5s 自动刷新）");
    ImGui::Separator();
    double now = ImGui::GetTime();
    if (now - s_last > 0.5) {
        s_last = now;
        refreshLog();
    }
    const char* view = !s_text.empty()
        ? s_text.c_str()
        : (file.empty() ? "（日志尚未建立：跑一次脚本后生成）" : "（暂无日志内容）");
    ImGui::BeginChild("##logtext", ImVec2(0, 0), false, ImGuiWindowFlags_HorizontalScrollbar);
    ImGui::TextUnformatted(view);
    // 审计修复：刷新后有新内容时直接滚到底；原来用上一帧的 ScrollMaxY 判断，首次内容超一屏时永远不跟随
    if (s_follow && s_scrollBottom) {
        ImGui::SetScrollHereY(1.0f);
        s_scrollBottom = false;
    }
    ImGui::EndChild();
    ImGui::End();
}

} // namespace axui
