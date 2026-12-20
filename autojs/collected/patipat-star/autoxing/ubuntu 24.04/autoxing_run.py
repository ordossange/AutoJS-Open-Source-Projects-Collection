import base64
import json
import math
import os
import threading
import time
import webbrowser
import cv2
import numpy as np
import requests
import torch
import websocket
import subprocess
from flask import Flask, Response
from ultralytics import YOLO

# ---------------------------------------------------------------------------
# Config & Setup (Ubuntu 24.04 Edition)
# ---------------------------------------------------------------------------
ROBOT_IP = "192.168.100.55"
API_PORT = 8090
ADB_PORT = 38047
SECRET = "XXXXXXXX"  # ใส่ Secret key (ถ้าไม่มีให้ใส่ "")
FLASK_PORT = 5000

CAMERA_TOPIC = "/rgb_cameras/front/compressed"
TWIST_TOPIC = "/twist"
LIDAR_TOPIC = "/scan"

# ความเร็วในการเคลื่อนที่
SEARCH_LINEAR_SPEED = 0.08   # วิ่งสแกนหาช้าๆ อย่างมั่นคง (0.08 m/s)
SEARCH_ANGULAR_SPEED = 0.00
APPROACH_MAX_SPEED = 0.16    # ความเร็วเมื่อมั่นใจว่าเป็นขวดจริงและพุ่งเข้าหา (0.16 m/s)
MAX_ANGULAR_SPEED = 0.22     # ความเร็วการหมุนเลี้ยว
KP_ANGULAR = 0.80            # Gain การปรับทิศทางตรงเข้าหาเป้าหมาย

# เงื่อนไขการยืนยันขวดและความปลอดภัย
STOP_DISTANCE_LIDAR = 0.40   # หยุดห่างจากขวด 0.40 เมตร (40 ซม.)
CONFIRM_FRAMES_REQUIRED = 4  # ต้องเจอขวดเป๊ะๆ ติดต่อกัน 4 เฟรมถึงจะพุ่งเข้าหา (ป้องกันภาพหลอน)
SURE_CONF_THRESHOLD = 0.35   # ค่าความมั่นใจขั้นต่ำสำหรับขวดที่สมบูรณ์แบบ
TARGET_LOST_TIMEOUT = 1.0

# -------------------------------------------------------------
# Linux (Ubuntu 24.04) specific
# -------------------------------------------------------------
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
YOLO_MODEL_PATH = os.path.join(BASE_DIR, "yolov8m.pt")
DEVICE = "cuda:0" if torch.cuda.is_available() else "cpu"
ADB_BINARY = "adb"  # ติดตั้งผ่าน: sudo apt install android-tools-adb
HEADLESS = os.environ.get("AUTOXING_HEADLESS", "0") == "1"
if not HEADLESS and not os.environ.get("DISPLAY") and not os.environ.get("WAYLAND_DISPLAY"):
    print("[WARN] ไม่พบ DISPLAY/WAYLAND_DISPLAY — ถ้ารันบนเครื่องไม่มีจอ ให้ตั้ง AUTOXING_HEADLESS=1")

print(f"[Vision] Loading YOLOv8m on device='{DEVICE}'...")
model = YOLO(YOLO_MODEL_PATH)
TARGET_CLASSES = [39, 41]    # 39: Bottle, 41: Cup

ws_global = None
send_lock = threading.Lock()

latest_jpeg = None
current_state = "SEARCHING (SLOW & SURE)"
last_target_seen_time = 0
bottle_confirm_counter = 0   # ตัวนับยืนยันความชัวร์ของขวด

front_lidar_dist = 999.0

last_logged_state = ""
last_log_print_time = 0

target_linear = 0.0
target_angular = 0.0
auto_mode = True

JOY_RADIUS = 60
KNOB_RADIUS = 20
joystick_center = (150, 130)
joystick_active = False
knob_offset = [0.0, 0.0]
btn_mode_toggle = (20, 210, 80, 40)

app = Flask(__name__)


# ---------------------------------------------------------------------------
# Transparent Bottle Image Enhancement Filters
# ---------------------------------------------------------------------------
def enhance_transparent_frame(frame):
    lab = cv2.cvtColor(frame, cv2.COLOR_BGR2LAB)
    l_channel, a, b = cv2.split(lab)

    clahe = cv2.createCLAHE(clipLimit=3.5, tileGridSize=(8, 8))
    cl = clahe.apply(l_channel)

    enhanced_lab = cv2.merge((cl, a, b))
    enhanced_bgr = cv2.cvtColor(enhanced_lab, cv2.COLOR_LAB2BGR)

    gaussian = cv2.GaussianBlur(enhanced_bgr, (0, 0), 2.0)
    sharpened = cv2.addWeighted(enhanced_bgr, 1.5, gaussian, -0.5, 0)
    return sharpened


def detect_transparent_contours(frame):
    hsv = cv2.cvtColor(frame, cv2.COLOR_BGR2HSV)
    mask = cv2.inRange(hsv, np.array([0, 0, 130]), np.array([180, 90, 255]))

    gray = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
    edges = cv2.Canny(gray, 40, 120)
    combined = cv2.bitwise_and(edges, mask)

    kernel = cv2.getStructuringElement(cv2.MORPH_RECT, (5, 5))
    dilated = cv2.dilate(combined, kernel, iterations=2)

    contours, _ = cv2.findContours(dilated, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
    candidates = []
    img_h, img_w = frame.shape[:2]

    for cnt in contours:
        x, y, w, h = cv2.boundingRect(cnt)
        area = w * h
        aspect_ratio = float(h) / w if w > 0 else 0
        if area > 2500 and 1.3 <= aspect_ratio <= 4.5 and h < img_h * 0.85:
            cx = x + w / 2.0
            candidates.append((cx, area, (x, y, x + w, y + h), 0.40, "CLEAR_BOTTLE", 0.40))

    return candidates


# ---------------------------------------------------------------------------
# Hardware & Velocity Control Loop
# ---------------------------------------------------------------------------
def log_terminal_status(state_str, details=""):
    global last_logged_state, last_log_print_time
    now = time.time()
    if state_str != last_logged_state or (now - last_log_print_time > 0.8):
        timestamp = time.strftime("%H:%M:%S")
        mode_str = "AUTO" if auto_mode else "MANUAL"
        lidar_str = f"{front_lidar_dist:.2f}m" if front_lidar_dist < 99.0 else "N/A"
        print(f"[{timestamp}] [{mode_str}] State: {state_str:26s} | LiDAR: {lidar_str} | {details}")
        last_logged_state = state_str
        last_log_print_time = now


def velocity_publisher_loop():
    global ws_global, target_linear, target_angular
    http_vel_url = f"http://{ROBOT_IP}:{API_PORT}/services/wheel_control/set_velocity"
    headers = {"Content-Type": "application/json"}
    if SECRET:
        headers["Secret"] = SECRET

    while True:
        lin = float(target_linear)
        ang = float(target_angular)

        if ws_global and ws_global.sock and ws_global.sock.connected:
            payload = {
                "topic": TWIST_TOPIC,
                "msg": {
                    "linear": {"x": lin, "y": 0.0, "z": 0.0},
                    "angular": {"x": 0.0, "y": 0.0, "z": ang}
                },
                "linear_velocity": lin,
                "angular_velocity": ang
            }
            try:
                with send_lock:
                    ws_global.send(json.dumps(payload))
            except Exception:
                pass

        try:
            requests.post(http_vel_url, headers=headers, json={"linear_velocity": lin, "angular_velocity": ang}, timeout=0.08)
        except Exception:
            pass

        time.sleep(0.05)


def set_robot_target_vel(linear, angular):
    global target_linear, target_angular
    target_linear = linear
    target_angular = angular


def init_adb_connection():
    try:
        connect_str = f"{ROBOT_IP}:{ADB_PORT}"
        subprocess.run([ADB_BINARY, "connect", connect_str], capture_output=True, text=True, timeout=3)
    except FileNotFoundError:
        print("[ADB] ไม่พบคำสั่ง 'adb' — ติดตั้งด้วย: sudo apt install android-tools-adb")
    except Exception:
        pass


def set_remote_control_mode():
    headers = {"Content-Type": "application/json"}
    if SECRET:
        headers["Secret"] = SECRET
    url_control = f"http://{ROBOT_IP}:{API_PORT}/services/wheel_control/set_control_mode"
    try:
        requests.post(url_control, headers=headers, json={"control_mode": "remote"}, timeout=2)
    except Exception:
        pass


def remote_mode_heartbeat():
    while True:
        set_remote_control_mode()
        time.sleep(1.5)


# ---------------------------------------------------------------------------
# High-Certainty Bottle Ranking & Approach Logic
# ---------------------------------------------------------------------------
def process_frame_and_control(frame):
    global current_state, last_target_seen_time, auto_mode, front_lidar_dist, bottle_confirm_counter

    h, w, _ = frame.shape
    img_center_x = w / 2.0
    now = time.time()

    enhanced_frame = enhance_transparent_frame(frame)
    results = model(enhanced_frame, verbose=False, conf=0.20, device=DEVICE)[0]
    candidates = []

    # 1. รวบรวมขวดจาก YOLO พร้อมคำนวณคะแนนความเหมือนขวด
    for box in results.boxes:
        cls_id = int(box.cls[0])
        conf = float(box.conf[0])
        if cls_id in TARGET_CLASSES:
            x1, y1, x2, y2 = map(int, box.xyxy[0])
            box_w = x2 - x1
            box_h = y2 - y1
            if box_w > 0 and box_h > 0:
                cx = (x1 + x2) / 2.0
                area = box_w * box_h
                aspect_ratio = float(box_h) / box_w

                shape_score = 1.0 if (1.4 <= aspect_ratio <= 3.8) else 0.7
                final_score = conf * shape_score

                candidates.append((cx, area, (x1, y1, x2, y2), conf, "YOLO_BOTTLE", final_score))

    # 2. ถ้า YOLO ไม่พบ ให้ใช้ระบบ Contour Filter เสริม
    if len(candidates) == 0:
        candidates = detect_transparent_contours(frame)

    if auto_mode:
        if len(candidates) > 0:
            candidates.sort(key=lambda c: c[5], reverse=True)
            target_cx, target_area, (bx1, by1, bx2, by2), bconf, btype, best_score = candidates[0]

            if best_score >= SURE_CONF_THRESHOLD:
                bottle_confirm_counter = min(bottle_confirm_counter + 1, CONFIRM_FRAMES_REQUIRED + 2)
            else:
                bottle_confirm_counter = max(0, bottle_confirm_counter - 1)

            box_color = (0, 255, 0) if bottle_confirm_counter >= CONFIRM_FRAMES_REQUIRED else (0, 255, 255)
            cv2.rectangle(frame, (bx1, by1), (bx2, by2), box_color, 2)
            cv2.putText(frame, f"BOTTLE MATCH: {best_score*100:.0f}%", (bx1, max(20, by1 - 10)),
                        cv2.FONT_HERSHEY_SIMPLEX, 0.5, box_color, 2)

            error_x = (target_cx - img_center_x) / img_center_x

            if front_lidar_dist <= STOP_DISTANCE_LIDAR:
                current_state = "ARRIVED (LIDAR 40cm STOP)"
                set_robot_target_vel(0.0, 0.0)
                log_terminal_status(current_state, f"Dist: {front_lidar_dist:.2f}m <= 0.40m | Mission Complete")

            elif bottle_confirm_counter >= CONFIRM_FRAMES_REQUIRED:
                last_target_seen_time = now
                current_state = "DECISIVE APPROACH"
                angular_vel = np.clip(-error_x * KP_ANGULAR, -MAX_ANGULAR_SPEED, MAX_ANGULAR_SPEED)
                linear_vel = APPROACH_MAX_SPEED * max(0.40, (1.0 - abs(error_x)))
                set_robot_target_vel(linear_vel, angular_vel)
                log_terminal_status(current_state,
                                    f"Lin: {linear_vel:.2f} m/s | Ang: {angular_vel:+.2f} rad/s | Match: {best_score*100:.0f}%")

            else:
                current_state = "VERIFYING BOTTLE..."
                set_robot_target_vel(SEARCH_LINEAR_SPEED, 0.0)
                log_terminal_status(current_state, f"Confirming... ({bottle_confirm_counter}/{CONFIRM_FRAMES_REQUIRED})")

        else:
            bottle_confirm_counter = max(0, bottle_confirm_counter - 1)
            if now - last_target_seen_time < TARGET_LOST_TIMEOUT:
                current_state = "COASTING (BUFFER)"
                set_robot_target_vel(0.05, 0.0)
                log_terminal_status(current_state, "Lin: 0.05 m/s")
            else:
                current_state = "SEARCHING (SLOW & SURE)"
                set_robot_target_vel(SEARCH_LINEAR_SPEED, SEARCH_ANGULAR_SPEED)
                log_terminal_status(current_state, f"Lin: {SEARCH_LINEAR_SPEED:.2f} m/s | Capturing Images...")

    cv2.putText(frame, f"MODE: {'AUTO' if auto_mode else 'MANUAL'} | STATE: {current_state}", (20, 35),
                cv2.FONT_HERSHEY_SIMPLEX, 0.55, (0, 255, 0) if auto_mode else (0, 165, 255), 2)
    cv2.putText(frame, f"Front Distance: {front_lidar_dist:.2f} m", (20, 65),
                cv2.FONT_HERSHEY_SIMPLEX, 0.55, (255, 255, 0), 2)

    return frame


# ---------------------------------------------------------------------------
# Streaming, WebSocket & UI
# ---------------------------------------------------------------------------
def generate_frames():
    global latest_jpeg
    while True:
        if latest_jpeg is not None:
            yield (b'--frame\r\nContent-Type: image/jpeg\r\n\r\n' + latest_jpeg + b'\r\n')
        time.sleep(0.03)


@app.route('/')
def video_feed():
    return Response(generate_frames(), mimetype='multipart/x-mixed-replace; boundary=frame')


def on_open(ws):
    global ws_global
    ws_global = ws
    print("[WS] Connected. Subscribing Camera & LiDAR Topics...")
    ws.send(json.dumps({"enable_topic": CAMERA_TOPIC}))
    ws.send(json.dumps({"enable_topic": LIDAR_TOPIC}))


def on_message(ws, message):
    global latest_jpeg, front_lidar_dist
    try:
        msg = json.loads(message)
        topic = msg.get("topic")

        if topic == CAMERA_TOPIC:
            jpeg_bytes = base64.b64decode(msg["data"])
            frame = cv2.imdecode(np.frombuffer(jpeg_bytes, dtype=np.uint8), cv2.IMREAD_COLOR)
            if frame is not None:
                processed_frame = process_frame_and_control(frame)
                _, buffer = cv2.imencode('.jpg', processed_frame)
                latest_jpeg = buffer.tobytes()

        elif topic == LIDAR_TOPIC:
            scan_data = msg.get("msg", msg)
            ranges = scan_data.get("ranges", [])
            if ranges:
                n = len(ranges)
                center_idx = n // 2
                window = int(n * 0.10)
                front_cone = ranges[max(0, center_idx - window): min(n, center_idx + window)]
                valid_dist = [r for r in front_cone if 0.05 < r < 10.0 and not math.isnan(r) and not math.isinf(r)]
                if valid_dist:
                    front_lidar_dist = min(valid_dist)

    except Exception:
        pass


def start_websocket():
    ws_url = f"ws://{ROBOT_IP}:{API_PORT}/ws/v2/topics"
    headers = [f"Secret: {SECRET}"] if SECRET else None
    ws_app = websocket.WebSocketApp(ws_url, header=headers, on_open=on_open, on_message=on_message)
    ws_app.run_forever()


def mouse_callback(event, x, y, flags, param):
    global joystick_active, knob_offset, auto_mode

    if event == cv2.EVENT_LBUTTONDOWN:
        bx, by, bw, bh = btn_mode_toggle
        if bx <= x <= bx + bw and by <= y <= by + bh:
            auto_mode = not auto_mode
            set_robot_target_vel(0.0, 0.0)
            print(f"\n[SYSTEM] Switched Mode to: {'AUTO' if auto_mode else 'MANUAL'}\n")
            return

        if not auto_mode and math.hypot(x - joystick_center[0], y - joystick_center[1]) <= JOY_RADIUS + KNOB_RADIUS:
            joystick_active = True

    elif event == cv2.EVENT_MOUSEMOVE and joystick_active and not auto_mode:
        cx, cy = joystick_center
        dx, dy = x - cx, y - cy
        dist = math.hypot(dx, dy)
        if dist > JOY_RADIUS:
            dx, dy = dx * JOY_RADIUS / dist, dy * JOY_RADIUS / dist
        knob_offset[0], knob_offset[1] = dx, dy
        lin = -(dy / JOY_RADIUS) * APPROACH_MAX_SPEED
        ang = -(dx / JOY_RADIUS) * MAX_ANGULAR_SPEED
        set_robot_target_vel(lin, ang)
        log_terminal_status("MANUAL JOYSTICK", f"Lin: {lin:.2f} m/s | Ang: {ang:+.2f} rad/s")

    elif event == cv2.EVENT_LBUTTONUP:
        if joystick_active:
            joystick_active = False
            knob_offset = [0.0, 0.0]
            set_robot_target_vel(0.0, 0.0)


def draw_gui():
    frame = np.zeros((300, 240, 3), dtype=np.uint8)
    cx, cy = joystick_center
    joy_color = (80, 80, 80) if auto_mode else (150, 150, 150)
    cv2.circle(frame, (cx, cy), JOY_RADIUS, joy_color, 2)
    knob_color = (0, 255, 0) if joystick_active else (200, 200, 200)
    cv2.circle(frame, (int(cx + knob_offset[0]), int(cy + knob_offset[1])), KNOB_RADIUS, knob_color, -1)

    mode_bg = (0, 128, 0) if auto_mode else (0, 100, 200)
    cv2.rectangle(frame, (btn_mode_toggle[0], btn_mode_toggle[1]),
                  (btn_mode_toggle[0]+btn_mode_toggle[2], btn_mode_toggle[1]+btn_mode_toggle[3]), mode_bg, -1)
    cv2.putText(frame, "AUTO" if auto_mode else "MANUAL", (btn_mode_toggle[0] + 12, btn_mode_toggle[1] + 25),
                cv2.FONT_HERSHEY_SIMPLEX, 0.45, (255, 255, 255), 1)

    cv2.putText(frame, f"STATE: {current_state}", (10, 280), cv2.FONT_HERSHEY_SIMPLEX, 0.35, (255, 255, 255), 1)
    return frame


def gui_loop():
    if HEADLESS:
        print("[GUI] Headless mode: ข้ามหน้าต่างจอยสติ๊ก ใช้ AUTO mode ตลอด กด Ctrl+C เพื่อหยุด")
        try:
            while True:
                time.sleep(1)
        except KeyboardInterrupt:
            set_robot_target_vel(0.0, 0.0)
        return

    cv2.namedWindow("AutoXing Controller")
    cv2.setMouseCallback("AutoXing Controller", mouse_callback)
    while True:
        cv2.imshow("AutoXing Controller", draw_gui())
        if cv2.waitKey(30) & 0xFF == ord('q'):
            set_robot_target_vel(0.0, 0.0)
            break
    cv2.destroyAllWindows()
    os._exit(0)


if __name__ == "__main__":
    print("==========================================================")
    print("  AutoXing Controller (Decisive Bottle Approach Engine)   ")
    print("  (Ubuntu 24.04 Edition)                                  ")
    print("==========================================================")
    init_adb_connection()
    set_remote_control_mode()

    threading.Thread(target=remote_mode_heartbeat, daemon=True).start()
    threading.Thread(target=velocity_publisher_loop, daemon=True).start()
    threading.Thread(target=start_websocket, daemon=True).start()
    threading.Thread(target=lambda: app.run(host='0.0.0.0', port=FLASK_PORT, debug=False, use_reloader=False), daemon=True).start()

    time.sleep(1.0)
    if HEADLESS:
        print(f"[Main] Headless mode: เปิดเว็บเบราว์เซอร์เองที่ http://<ip-เครื่องนี้>:{FLASK_PORT}")
    else:
        try:
            webbrowser.open(f"http://localhost:{FLASK_PORT}")
        except Exception:
            print(f"[Main] เปิดเบราว์เซอร์อัตโนมัติไม่ได้ ให้เปิดเองที่ http://localhost:{FLASK_PORT}")

    gui_loop()
