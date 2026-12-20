#pragma once
// ============================================================
// Mouse - 鼠标模拟（SendInput 实现）
// 参数约定（思维导图）：
//   移动/偏移: XY(必须) + 是否模拟移动(默认0) + 移动耗时(默认0.1秒)
//   按下/松开/点击: 按键枚举(非必须) + XY(非必须) + 模拟移动 + 耗时
//   双击: 上述 + 两次单击间隔(默认全局点击间隔)
//   拖拽: 按键枚举(必须) + XY(必须) + 模拟移动 + 耗时
// ============================================================
#include <Windows.h>
#include "core/Types.h"

namespace ax {

class Mouse {
public:
    // 当前鼠标位置
    static Point getPos();

    // 鼠标移动（瞬时 or 模拟耗时移动）
    static void moveTo(const Point& p, bool simulate = false, double duration = -1.0);

    // 鼠标偏移
    static void moveBy(const Point& offset, bool simulate = false, double duration = -1.0);

    // 按下 / 松开（可选先移动到目标点）
    // pause：动作完成后等待（秒，0=不等待；用于"按住/松开后停顿"）
    static void down(MouseButton btn = MouseButton::Left, double pause = 0.0);
    static void up  (MouseButton btn = MouseButton::Left, double pause = 0.0);

    // 审计修复：停止/异常时补发已按下鼠标键的松开（无参），避免左/中键保持按住
    // P0-3：返回是否全部释放成功（失败项保留在跟踪集合中）
    static bool releaseAll();

    // P0-3：输入注入失败标记（SendInput 返回不足时置位；由 Executor 在动作后取走并记录失败）
    static bool takeInputFailed();

    // 单击：按下-松开，间隔默认 0.1 秒；可选先移动
    // interval：按下-松开间隔秒（<0 = 配置表「鼠标点击间隔」）
    static void click(MouseButton btn = MouseButton::Left,
                      const Point* target = nullptr,
                      bool simulate = false, double duration = -1.0,
                      double interval = -1.0);

    // 双击：两个单击，中间间隔 clickGap（默认取全局点击间隔）
    // pressInterval：每个单次单击内部的按下-松开间隔（<0 = 全局点击间隔）
    static void doubleClick(MouseButton btn = MouseButton::Left,
                            const Point* target = nullptr,
                            bool simulate = false, double duration = -1.0,
                            double clickGap = -1.0, double pressInterval = -1.0);

    // 滚轮滑动：正数往上，负数往下（单位:格，每格 mouse_wheel_delta）
    // duration：滚动全过程耗时（秒，<0 = 一次性发送原行为；>=0 分步滚动）
    static void wheel(double notches, double duration = -1.0);

    // 滚轮按下 / 松开 / 点击（中键的别名封装，保持与文档语义一致）
    // pause：动作后停顿秒；interval：按下-松开间隔秒（<0 = 全局点击间隔）
    static void wheelDown(const Point* target = nullptr, bool simulate = false,
                          double duration = -1.0, double pause = 0.0);
    static void wheelUp  (const Point* target = nullptr, bool simulate = false,
                          double duration = -1.0, double pause = 0.0);
    static void wheelClick(const Point* target = nullptr, bool simulate = false,
                           double duration = -1.0, double interval = -1.0);

    // 拖拽：按住-移动-松开
    static void drag(MouseButton btn, const Point& target,
                     bool simulate = false, double duration = -1.0);

private:
    static bool sendEvent(DWORD flags, DWORD data = 0);
    // 模拟移动：线性插值分步走（轨迹模拟/贝塞尔为暂不制作项，后续替换此函数即可）
    static void simulateMove(const Point& target, double duration);
};

} // namespace ax
