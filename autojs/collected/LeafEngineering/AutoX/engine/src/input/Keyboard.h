#pragma once
// ============================================================
// Keyboard - 键盘模拟（SendInput 实现）
//   按下/松开: 按键名称(必填) + 修饰符(非必填 ctrl/shift/alt/win)
//   单击:      上述 + 按下松开间隔(默认0.05秒)
//   文本输入:  绕过输入法直接注入(UNICODE)，默认间隔30毫秒
//   快捷键:    按键名称数组，先按顺序全部按下，再逆序全部松开
//   附录: 与按键名冲突的字符请用 "VK+键码数字"，如 VK13
// ============================================================
#include <string>
#include <vector>

namespace ax {

class Keyboard {
public:
    // 按键名称 -> VK 键码；返回 false 表示无法识别
    static bool vkFromName(const std::string& name, unsigned short& vk);

    // 按下 / 松开（单键动作；组合键请用 hotkey）
    static void keyDown(const std::string& key);
    static void keyUp  (const std::string& key);

    // 单击：按下-松开，间隔默认 0.05 秒
    static void press(const std::string& key, double interval = -1.0);

    // 审计修复：停止/异常时补发所有已按下按键的松开（无参），避免修饰键保持按住
    // P0-3：返回是否全部释放成功（失败项保留在跟踪集合中）
    static bool releaseAll();

    // P0-3：输入注入失败标记（SendInput 返回不足时置位；由 Executor 在动作后取走并记录失败）
    static bool takeInputFailed();

    // 文本输入：绕过输入法直接注入（支持中文、字母、数字与部分字符）
    static void typeText(const std::string& utf8Text, int intervalMs = 30);

    // 按键组合：如 {"ctrl","shift","esc"}，顺序按下 → 等待松开间隔 → 逆序松开（gap<0 = 配置表默认键盘间隔；0 = 立即松开）
    static void hotkey(const std::vector<std::string>& keys, double gap = 0.0);

    // 复制（Ctrl+C，获取当前选中文本到系统粘贴板）
    static void copy();
    // 粘贴（Ctrl+V，读取系统的粘贴板）
    static void paste();
    // 获取当前粘贴板文本；成功返回 true 并填充 out（UTF-8）
    static bool getClipboardText(std::string& out);
    // 写入系统粘贴板（纯文本）：encoding = "utf16"（默认，CF_UNICODETEXT）/ "ansi"（CF_TEXT，系统本地代码页）/ "utf8"（CF_TEXT 写 UTF-8 字节，实验性）；失败返回 false
    static bool setClipboardText(const std::string& utf8Text, const std::string& encoding = "");

private:
    static bool sendKey(unsigned short vk, bool keyUp);
};

} // namespace ax
