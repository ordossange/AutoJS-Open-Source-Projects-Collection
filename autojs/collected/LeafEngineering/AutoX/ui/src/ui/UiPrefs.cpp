#include "ui/UiPrefs.h"
#include "core/Logger.h" // exeDir / utf8ToWstring
#include <Windows.h>
#include <fstream>
#include <string>

namespace axui {

static UiPrefs g_prefs;

const UiPrefs& uiPrefs() { return g_prefs; }
UiPrefs& uiPrefsMutable() { return g_prefs; }

static std::string prefsPath(const std::string& overridePath) {
    if (!overridePath.empty()) return overridePath; // 自检用独立临时文件，不碰用户偏好
    std::string dir = ax::exeDir() + "\\Temp";
    CreateDirectoryW(ax::utf8ToWstring(dir).c_str(), nullptr);
    return dir + "\\ui_prefs.txt";
}

static int clampInt(int v, int lo, int hi) { return v < lo ? lo : (v > hi ? hi : v); }
static float clampFloat(float v, float lo, float hi) { return v < lo ? lo : (v > hi ? hi : v); }

void loadUiPrefs(const std::string& path) {
    g_prefs = UiPrefs{}; // 先回默认：文件缺失/旧文件缺键时保证落回默认值（load 可重复调用）
    std::ifstream f(ax::utf8ToWstring(prefsPath(path)), std::ios::binary);
    if (!f.is_open()) return; // 无文件 = 全默认
    std::string line;
    while (std::getline(f, line)) {
        while (!line.empty() && (line.back() == '\r' || line.back() == '\n')) line.pop_back();
        // 兼容手改/记事本保存带 BOM 的文件：首行剥掉 UTF-8 BOM，否则第一项永远匹配不到
        if (line.size() >= 3 && (unsigned char)line[0] == 0xEF
            && (unsigned char)line[1] == 0xBB && (unsigned char)line[2] == 0xBF)
            line.erase(0, 3);
        auto p = line.find('=');
        if (p == std::string::npos) continue;
        std::string k = line.substr(0, p), v = line.substr(p + 1);
        try {
            if (k == "undoLimit")        g_prefs.undoLimit   = clampInt(std::stoi(v), 10, 100);
            else if (k == "fontSize")    g_prefs.fontSize    = clampInt(std::stoi(v), 12, 24);
            else if (k == "autoBackup")  g_prefs.autoBackup  = (v == "1" || v == "true" || v == "True");
            else if (k == "backupCount") g_prefs.backupCount = clampInt(std::stoi(v), 1, 10);
            else if (k == "colorDark")   g_prefs.colorDark   = (v == "1" || v == "true" || v == "True");
            else if (k == "lightTint")   g_prefs.lightTint   = clampFloat(std::stof(v), 0.0f, 0.75f);
            else if (k == "hideOnPick")  g_prefs.hideOnPick  = (v == "1" || v == "true" || v == "True");
            else if (k == "deleteSkipConfirm") g_prefs.deleteSkipConfirm = (v == "1" || v == "true" || v == "True");
            // 启动默认执行方案（工作簿页签原名；空 = 自动取第一张）
            else if (k == "defaultSheet") g_prefs.defaultSheet = v;
            // 完善：分栏宽度（拖拽结束保存；越界 clamp，旧文件缺键 = 用结构体默认）
            else if (k == "leftW")       g_prefs.leftW       = clampInt(std::stoi(v), 200, 620);
            else if (k == "leftWMigrated") g_prefs.leftWMigrated = (v == "1" || v == "true" || v == "True");
            else if (k == "rightW")      g_prefs.rightW      = clampInt(std::stoi(v), 300, 700);
        } catch (...) {}
    }
    // 旧默认 300 → 新默认 220：只迁移一次（标记落盘），避免用户主动拖到 300 后被反复改掉
    if (!g_prefs.leftWMigrated && g_prefs.leftW == 300) {
        g_prefs.leftW = 220;
        g_prefs.leftWMigrated = true;
    }
}

void saveUiPrefs(const std::string& path) {
    std::ofstream f(ax::utf8ToWstring(prefsPath(path)), std::ios::binary | std::ios::trunc);
    f << "undoLimit=" << g_prefs.undoLimit << "\n";
    f << "fontSize=" << g_prefs.fontSize << "\n";
    f << "autoBackup=" << (g_prefs.autoBackup ? "1" : "0") << "\n";
    f << "backupCount=" << g_prefs.backupCount << "\n";
    f << "colorDark=" << (g_prefs.colorDark ? "1" : "0") << "\n";
    f << "lightTint=" << g_prefs.lightTint << "\n";
    f << "hideOnPick=" << (g_prefs.hideOnPick ? "1" : "0") << "\n";
    f << "deleteSkipConfirm=" << (g_prefs.deleteSkipConfirm ? "1" : "0") << "\n";
    f << "defaultSheet=" << g_prefs.defaultSheet << "\n";
    // 完善：分栏宽度随其它偏好一起落盘（拖拽结束由 main.cpp 调用保存）
    f << "leftW=" << g_prefs.leftW << "\n";
    f << "leftWMigrated=" << (g_prefs.leftWMigrated ? "1" : "0") << "\n";
    f << "rightW=" << g_prefs.rightW << "\n";
}

} // namespace axui
