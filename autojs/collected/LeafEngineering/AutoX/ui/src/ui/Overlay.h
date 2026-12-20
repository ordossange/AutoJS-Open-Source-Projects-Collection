#pragma once
// ============================================================
// Overlay.h - 屏幕浮层（试做模块，可整体移除）
//   ① 悬停预览：鼠标悬停 XY/Rect 输入框 → 屏幕画十字点/矩形+坐标
//   ② 屏幕拾取：点 ⊕ 点选取坐标（点击）/ ⊕ 框选区域（拖拽矩形）；右键取消
//      拾取期间按设置「自定义点或范围时隐藏引擎」把主窗设为全透明（不遮挡目标，取完/取消后恢复）
//   全屏置顶窗口，GDI 绘制；预览模式点击穿透，拾取模式捕获鼠标
// ============================================================
#include <Windows.h>

namespace axui {

struct OverlayHint {
    bool active = false;   // 是否显示
    bool isRect = false;   // false=十字点，true=矩形
    int x = 0, y = 0, w = 0, h = 0;
};

enum class PickMode { None, Point, Rect };

struct PickResult {
    bool done = false;     // 完成（点选/框选成功）
    bool canceled = false; // 右键取消
    int x = 0, y = 0, w = 0, h = 0;
};

void overlayInit(HWND mainWnd);       // 创建浮层窗口
void overlaySet(const OverlayHint& h); // 每帧调用更新悬停预览
void pickStart(PickMode m);           // 进入拾取模式（屏幕变灰+十字；偏好开启时隐藏主窗避免遮挡）
PickResult pickPoll();                // 每帧轮询拾取结果（完成后自动退出拾取模式）
void overlayShutdown();

// ---- 截图流程（图片库「截图导入」用）----
// captureStart：最小化主窗 → 进入框选拾取；完成后（无论成功/取消）必须调用 captureDone
bool captureStart();
void captureDone(); // 恢复主窗到前台

} // namespace axui
