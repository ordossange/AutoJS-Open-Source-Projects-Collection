import pyautogui
from PIL import Image
import matplotlib.pyplot as plt
import glob

import cv2
import numpy as np
import pyautogui
import time

import ctypes

# 定义Windows API中的一些常量
MOUSEEVENTF_LEFTDOWN = 0x0002
MOUSEEVENTF_LEFTUP = 0x0004

# 调用mouse_event函数进行模拟点击
def click():
    x, y = 197, 394
    ctypes.windll.user32.mouse_event(MOUSEEVENTF_LEFTDOWN, x, y, 0, 0)
    ctypes.windll.user32.mouse_event(MOUSEEVENTF_LEFTUP, x, y, 0, 0)

def mock_click():
    # 模拟点击的区域坐标，这里使用一个示例值，请根据实际情况设置
    x, y = 197, 394

    # 模拟鼠标移动到指定位置
    # pyautogui.moveTo(x, y, duration=1)
    # pyautogui.moveTo(x, y)

    # 添加一些延迟，以确保鼠标移动完成
    # time.sleep(1)

    start_time = time.time()

    # 模拟点击
    pyautogui.click(x=x,y=y, duration=0)

    delay = time.time() - start_time

    print(f"点击延迟时间: {delay} 秒")


def template_match_ball_roi(roi_dict, template_path, match_confidence_thresh=0.5):
    # 捕获屏幕上的区域
    x       = roi_dict["x"]
    y       = roi_dict["y"]
    width   = roi_dict["width"]
    height  = roi_dict["height"]
    
    screenshot = np.array(pyautogui.screenshot(region=(x, y, width, height)))

    match_success = False

    # plt.imshow(screenshot)
    # plt.show()

    # 读取模板图像
    template = cv2.imread(template_path)
    template = cv2.cvtColor(template, cv2.COLOR_BGR2RGB)
    # 获得模板图像的宽度和高度
    template_height, template_width = template.shape[:2]

    # 使用模板匹配方法
    result = cv2.matchTemplate(screenshot, template, cv2.TM_CCOEFF_NORMED)

    # 获取匹配结果的位置
    min_val, max_val, min_loc, max_loc = cv2.minMaxLoc(result)

    # 如果使用的是 TM_SQDIFF 或 TM_SQDIFF_NORMED 方法，选择 min_loc
    # 否则，选择 max_loc
    top_left = max_loc

    if max_val >= match_confidence_thresh:
        # 标记匹配区域
        bottom_right = (top_left[0] + template_width, top_left[1] + template_height)
        cv2.rectangle(screenshot, top_left, bottom_right, (0, 255, 0), 2)
        match_success = True

    # 显示结果图像
    # screenshot = cv2.cvtColor(screenshot, cv2.COLOR_RGB2BGR)
    # template = cv2.cvtColor(template, cv2.COLOR_RGB2BGR)
    # cv2.imshow('Matched Image', screenshot)
    # cv2.imshow("template Image", template)
    # cv2.waitKey(0)

    # template = cv2.resize(template, (template.shape[1],screenshot.shape[0]))
    # up_hor_stack = np.hstack((screenshot,template))
    # cv2.imshow("up_hor_stack Image", up_hor_stack)
    # cv2.waitKey(0)

    return screenshot, template, match_success, top_left

if __name__ == "__main__":



    up_roi_dict = {"x":0, "y":150, "width":413, "height":150}
    down_roi_dict = {"x":0, "y":530, "width":413, "height":120}

    template_path_list = glob.glob("data\\template_cap\\*.png")
    # template_path_list = ["data\\template_cap\\t7.png"]
    print(template_path_list)

    while(True):
        i_break = False
        for i in range(len(template_path_list)):
            template_down_path = template_path_list[i]
            screenshot_donw, template_down, match_success_down, down_top_left = template_match_ball_roi(down_roi_dict, template_down_path)
            
            if match_success_down:
                for j in range(len(template_path_list)):
                    template_up_path = template_path_list[j]
                    screenshot_up, template_up, match_success_up, up_top_left = template_match_ball_roi(up_roi_dict, template_up_path)

                    j_break = False
                    if match_success_up:
                        
                        while(True):
                            screenshot_up, template_up, match_success_up, up_top_left = template_match_ball_roi(up_roi_dict, template_up_path)
                            if match_success_up:
                                if abs(up_top_left[0] - down_top_left[0]) < 5:
                                    # print(up_top_left)
                                    # print(down_top_left)
                                    # mock_click()
                                    click()
                                    time.sleep(1)
                                    
                                    j_break = True
                                    break
                            else:
                                print("while true match_up_failed! template:{}".format(j))
                                break

                        # 可视化调节
                        template_up = cv2.resize(template_up, (template_down.shape[1],screenshot_up.shape[0]))
                        up_hor_stack = np.hstack((screenshot_up,template_up))
                        template_down = cv2.resize(template_down, (template_down.shape[1],screenshot_donw.shape[0]))
                        down_hor_stack = np.hstack((screenshot_donw,template_down))
                        up_down_vec_stack = np.vstack((up_hor_stack, down_hor_stack))
                        up_down_vec_stack = cv2.cvtColor(up_down_vec_stack, cv2.COLOR_RGB2BGR)
                        cv2.namedWindow('tshow Image', cv2.WINDOW_NORMAL)
                        # 设置窗口位置（x, y）
                        cv2.moveWindow('tshow Image', 414, 100)
                        cv2.imshow("tshow Image", up_down_vec_stack)
                        cv2.waitKey(200)
                    else:
                        print("match_up_failed! template:{}".format(j))

                    if j_break:
                        i_break = True
                        break
            else:
                print("match_down_failed! template:{}".format(i))

    
