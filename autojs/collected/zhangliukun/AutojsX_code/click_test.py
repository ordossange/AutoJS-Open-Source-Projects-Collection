import time
import pyautogui

import ctypes

def mock_click():
    # 模拟点击的区域坐标，这里使用一个示例值，请根据实际情况设置
    x, y = 197, 394

    # 模拟鼠标移动到指定位置
    # pyautogui.moveTo(x, y, duration=1)
    # pyautogui.moveTo(x, y)

    # 添加一些延迟，以确保鼠标移动完成
    # time.sleep(1)

    start_time = time.time()

    # 获取当前鼠标位置
    # x, y = ctypes.windll.user32.GetCursorPos()

    # 模拟点击
    # pyautogui.click(x=x,y=y, duration=0, interval=0)
    ctypes.windll.user32.mouse_event(2, x, y, 0, 0)  # 鼠标左键按下
    ctypes.windll.user32.mouse_event(4, x, y, 0, 0)  # 鼠标左键释放

    # 移动鼠标一段距离
    # ctypes.windll.user32.mouse_event(1, 50, 50, 0, 0)  # 鼠标移动

    delay = time.time() - start_time

    print(f"点击延迟时间: {delay} 秒")

if __name__ == "__main__":
    mock_click()