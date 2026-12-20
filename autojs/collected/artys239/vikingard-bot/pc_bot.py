"""
============================================================================
Прямой ПК-бот для Vikingard (Чистое русло реки без паразитного UI)
Версия: 3.2 (Исключены аватары героев, точный радар 0.32..0.78)
============================================================================
"""

import subprocess
import time
import os
import sys
import ctypes
from ctypes import wintypes
import cv2
import numpy as np
import mss

SCRCPY_DIR = r"d:\!!Ai\Antigravity\scrcpy-win64-v3.1"
SCRCPY_EXE = os.path.join(SCRCPY_DIR, "scrcpy.exe")
WINDOW_TITLE = "Vikingard_Live_Bot"

print("=" * 65)
print("  VIKINGARD BOT v3.2 (Clean River Corridor)")
print("=" * 65)

# 1. Запуск Scrcpy
print("[1/4] Запуск трансляции Scrcpy (60 FPS)...")
scrcpy_proc = subprocess.Popen([
    SCRCPY_EXE,
    "--window-title", WINDOW_TITLE,
    "-m", "1280",
    "--no-audio",
    "--always-on-top"
])

print("[2/4] Ожидание окна...")
FindWindowW = ctypes.windll.user32.FindWindowW
SetForegroundWindow = ctypes.windll.user32.SetForegroundWindow
GetClientRect = ctypes.windll.user32.GetClientRect
ClientToScreen = ctypes.windll.user32.ClientToScreen
SetCursorPos = ctypes.windll.user32.SetCursorPos
mouse_event = ctypes.windll.user32.mouse_event

MOUSEEVENTF_LEFTDOWN = 0x0002
MOUSEEVENTF_LEFTUP = 0x0004

hwnd = 0
for _ in range(30):
    time.sleep(0.5)
    hwnd = FindWindowW(None, WINDOW_TITLE)
    if hwnd != 0:
        break

if hwnd == 0:
    print("[ОШИБКА] Окно не обнаружено!")
    scrcpy_proc.terminate()
    sys.exit(1)

print(f"[OK] Окно захвачено (HWND: {hwnd})!")
time.sleep(1.2)
SetForegroundWindow(hwnd)

def get_client_rect():
    rect = wintypes.RECT()
    GetClientRect(hwnd, ctypes.byref(rect))
    pt = wintypes.POINT(0, 0)
    ClientToScreen(hwnd, ctypes.byref(pt))
    return pt.x, pt.y, (rect.right - rect.left), (rect.bottom - rect.top)

def hardware_click(rel_x, rel_y, hold_sec=0.10):
    win_x, win_y, win_w, win_h = get_client_rect()
    target_x = int(win_x + win_w * rel_x)
    target_y = int(win_y + win_h * rel_y)
    
    SetCursorPos(target_x, target_y)
    mouse_event(MOUSEEVENTF_LEFTDOWN, 0, 0, 0, 0)
    if hold_sec > 0:
        time.sleep(hold_sec)
    mouse_event(MOUSEEVENTF_LEFTUP, 0, 0, 0, 0)

# 2. АВТОСТАРТ (Клик по якорю «Начать»)
print("[3/4] АВТОСТАРТ: Нажимаю кнопку «Начать»...")
time.sleep(0.5)
hardware_click(0.50, 0.89, hold_sec=0.10)
print("[OK] Заплыв начат!")

time.sleep(0.6)

# 3. ОСНОВНОЙ ЦИКЛ
print("[4/4] Радар чистого русла активен!")
print("-" * 65)

def is_speed_boosted(frame, win_w, win_h):
    y1 = int(win_h * 0.842)
    y2 = int(win_h * 0.858)
    x1 = int(win_w * 0.44)
    x2 = int(win_w * 0.49)
    roi = frame[y1:y2, x1:x2]
    if roi.size == 0:
        return False
    gray = cv2.cvtColor(roi, cv2.COLOR_BGR2GRAY)
    return np.sum(gray > 200) > 40

with mss.MSS() as sct:
    is_maneuvering = False
    
    while True:
        if scrcpy_proc.poll() is not None:
            print("Окно Scrcpy закрыто.")
            break
            
        win_x, win_y, win_w, win_h = get_client_rect()
        if win_w < 100 or win_h < 100:
            time.sleep(0.05)
            continue
            
        bbox = {"left": win_x, "top": win_y, "width": win_w, "height": win_h}
        frame_raw = np.array(sct.grab(bbox))
        frame = cv2.cvtColor(frame_raw, cv2.COLOR_BGRA2BGR)
        
        boosted = is_speed_boosted(frame, win_w, win_h)
        
        # Настройки под текущую скорость
        if boosted:
            radar_lines_y = [
                int(win_h * 0.380),
                int(win_h * 0.420),
                int(win_h * 0.460)
            ]
            dodge_hold = 0.080
            cross_pause = 0.025
            dive_hold = 0.095
            collect_wait = 0.35
        else:
            radar_lines_y = [
                int(win_h * 0.445),
                int(win_h * 0.472),
                int(win_h * 0.500)
            ]
            dodge_hold = 0.115
            cross_pause = 0.045
            dive_hold = 0.140
            collect_wait = 0.55
            
        # СТРОГОЕ РУСЛО РЕКИ (Исключает аватары слева и кнопки справа)
        start_x = int(win_w * 0.32)
        end_x = int(win_w * 0.78)
        lane_left_border = int(win_w * 0.45)
        lane_right_border = int(win_w * 0.59)
        
        left_obs = 0
        center_obs = 0
        right_obs = 0
        
        for ry in radar_lines_y:
            for rx in range(start_x, end_x, max(1, int(win_w / 35))):
                b, g, r = frame[ry, rx]
                if int(r) >= int(b) - 4 and (r > 70 or (int(r)+int(g)+int(b) > 520)):
                    if rx < lane_left_border:
                        left_obs += 1
                    elif rx <= lane_right_border:
                        center_obs += 1
                    else:
                        right_obs += 1
                        
        # МАНЕВР
        if not is_maneuvering:
            if center_obs >= 2:
                print("[!] ВРАГ ПО ЦЕНТРУ -> НЫРОК ВПРАВО")
                is_maneuvering = True
                hardware_click(0.733, 0.862, hold_sec=dodge_hold)
                time.sleep(cross_pause)
                hardware_click(0.266, 0.862, hold_sec=dive_hold)
                time.sleep(collect_wait)
                is_maneuvering = False
                continue
                
            elif left_obs >= 2:
                print("[!] ВРАГ СЛЕВА -> СРЕЗКА ВПРАВО")
                is_maneuvering = True
                hardware_click(0.733, 0.862, hold_sec=dodge_hold)
                time.sleep(cross_pause)
                hardware_click(0.266, 0.862, hold_sec=dive_hold)
                time.sleep(collect_wait)
                is_maneuvering = False
                continue
                
            elif right_obs >= 2:
                print("[!] ВРАГ СПРАВА -> СРЕЗКА ВЛЕВО")
                is_maneuvering = True
                hardware_click(0.266, 0.862, hold_sec=dodge_hold)
                time.sleep(cross_pause)
                hardware_click(0.733, 0.862, hold_sec=dive_hold)
                time.sleep(collect_wait)
                is_maneuvering = False
                continue
                
        time.sleep(0.010)
