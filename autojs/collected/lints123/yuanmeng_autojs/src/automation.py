"""
游戏自动化脚本核心模块
"""
import pyautogui
import cv2
import numpy as np
from PIL import Image
import win32gui
import win32con
import time
from pathlib import Path

pyautogui.FAILSAFE = True  # 移动鼠标到左上角可紧急停止


class GameAutomation:
    def __init__(self, window_title: str = None):
        self.window_title = window_title
        self.hwnd = None
        self.running = False

    def find_window(self) -> bool:
        """查找游戏窗口"""
        if not self.window_title:
            return False
        self.hwnd = win32gui.FindWindow(None, self.window_title)
        return self.hwnd != 0

    def bring_to_front(self):
        """将窗口置于前台"""
        if self.hwnd:
            win32gui.ShowWindow(self.hwnd, win32con.SW_RESTORE)
            win32gui.SetForegroundWindow(self.hwnd)

    def get_window_rect(self) -> tuple:
        """获取窗口位置和大小"""
        if self.hwnd:
            return win32gui.GetWindowRect(self.hwnd)
        return None

    def capture_window(self) -> np.ndarray:
        """截取游戏窗口"""
        rect = self.get_window_rect()
        if rect:
            left, top, right, bottom = rect
            screenshot = pyautogui.screenshot(region=(left, top, right - left, bottom - top))
            return cv2.cvtColor(np.array(screenshot), cv2.COLOR_RGB2BGR)
        return None

    def find_image(self, template_path: str, confidence: float = 0.8) -> tuple:
        """在窗口中查找图片"""
        screen = self.capture_window()
        if screen is None:
            return None

        template = cv2.imread(template_path)
        if template is None:
            return None

        result = cv2.matchTemplate(screen, template, cv2.TM_CCOEFF_NORMED)
        min_val, max_val, min_loc, max_loc = cv2.minMaxLoc(result)

        if max_val >= confidence:
            h, w = template.shape[:2]
            center = (max_loc[0] + w // 2, max_loc[1] + h // 2)
            return center
        return None

    def click_at(self, x: int, y: int, relative: bool = True):
        """点击指定位置"""
        if relative and self.hwnd:
            rect = self.get_window_rect()
            x += rect[0]
            y += rect[1]
        pyautogui.click(x, y)

    def click_image(self, template_path: str, confidence: float = 0.8) -> bool:
        """点击找到的图片"""
        pos = self.find_image(template_path, confidence)
        if pos:
            self.click_at(pos[0], pos[1])
            return True
        return False

    def wait_for_image(self, template_path: str, timeout: float = 10.0, interval: float = 0.5) -> bool:
        """等待图片出现"""
        start = time.time()
        while time.time() - start < timeout:
            if self.find_image(template_path):
                return True
            time.sleep(interval)
        return False

    def start(self):
        """开始自动化"""
        self.running = True
        print("自动化脚本已启动，移动鼠标到左上角可紧急停止")

    def stop(self):
        """停止自动化"""
        self.running = False
        print("自动化脚本已停止")

    def run_loop(self, action_func, interval: float = 1.0):
        """运行自动化循环"""
        self.start()
        try:
            while self.running:
                action_func()
                time.sleep(interval)
        except KeyboardInterrupt:
            self.stop()
