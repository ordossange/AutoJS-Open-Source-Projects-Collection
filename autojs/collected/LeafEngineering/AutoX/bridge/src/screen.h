#pragma once
// ============================================================
// screen.h - 截图与窗口枚举（坐标 = 屏幕物理像素）
// ============================================================
#include <string>
#include <vector>

namespace ab {

struct Rect {
    int x = 0, y = 0, w = 0, h = 0;
};

struct WindowInfo {
    unsigned long long hwnd = 0;
    std::string title;
    std::string cls;
    std::string proc;
    unsigned long pid = 0;
    Rect rect;
    bool active = false;
};

// 截取 region（w/h<=0 = 整个虚拟桌面）；maxSide>0 时把长边缩到该值；返回 JPG 字节，失败写 err。
std::vector<unsigned char> captureJpg(const Rect& region, int maxSide, int jpgQuality,
                                      std::string& err);
// 可见顶层窗口（有标题）列表，含前台标记
std::vector<WindowInfo> listWindows();
bool activeWindow(WindowInfo& out);
bool windowRectOf(unsigned long long hwnd, Rect& out);

} // namespace ab
