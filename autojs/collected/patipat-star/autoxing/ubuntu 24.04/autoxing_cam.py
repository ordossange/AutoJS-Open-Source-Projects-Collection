import base64
import json
import math
import os
import threading
import time
import cv2
import numpy as np
import requests
import torch
import websocket
from ultralytics import YOLO

# ---------------------------------------------------------------------------
# ตั้งค่าการเชื่อมต่อหุ่นยนต์ AutoXing & YOLO Track (Ubuntu 24.04 Edition)
# ---------------------------------------------------------------------------
ROBOT_IP = "192.168.100.55"
API_PORT = 8090
SECRET = "XXXXXXXX"  # ใส่ Secret key (ถ้ามี)

CAMERA_TOPIC = "/rgb_cameras/front/compressed"
TWIST_TOPIC = "/twist"
INFO_TOPICS = ["/battery_state", "/robot_pose", "/sys_status"]

# ค่าความเร็วและการควบคุม
MAX_SPEED = 0.8          # ความเร็วสูงสุดขณะพุ่งตามคน (ม./วินาที)
WANDER_SPEED = 0.25      # ความเร็ววิ่งอิสระช่วงหาคน (ม./วินาที)
ALIGN_ANGULAR = 0.35     # ความเร็วในการหมุนปรับทิศเข้าหาคน (เรเดียน/วินาที)
ALIGN_TOLERANCE = 0.12   # ขอบเขตตรงกลางภาพ (+/- 12% จากจุดศูนย์กลาง)

# ระยะปลอดภัย: สั่งหยุดเมื่อ Bounding Box ของคนมีพื้นที่เกิน % ของภาพ (ป้องกันชน)
STOP_AREA_THRESHOLD = 0.45

# ตั้งเวลา Timeout ถ้าระบบหลุดโฟกัสเป้าหมายเดิมกี่วินาที ถึงจะปลดล็อกไปตามคนใหม่
LOCK_TIMEOUT = 2.0

REMOTE_MODE_REFRESH_INTERVAL = 3.0

# ส่งคำสั่งความเร็วล่าสุดซ้ำทุกช่วงเวลานี้อย่างสม่ำเสมอ กัน watchdog ของหุ่นตัดคำสั่ง
REPEAT_INTERVAL = 0.15  # วินาที

# ลดขนาดภาพก่อนป้อนเข้า YOLO เพื่อให้ inference เร็วขึ้นมาก
TRACK_INFERENCE_WIDTH = 480

# -------------------------------------------------------------
# Linux (Ubuntu 24.04) specific
# -------------------------------------------------------------
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
YOLO_MODEL_PATH = os.path.join(BASE_DIR, "yolov8n.pt")
DEVICE = "cuda:0" if torch.cuda.is_available() else "cpu"
# หน้าต่างแสดงผล cv2.imshow ต้องมี X11/Wayland display — บนเครื่อง server ที่ไม่มีจอให้ตั้งค่านี้เป็น 1
HEADLESS = os.environ.get("AUTOXING_HEADLESS", "0") == "1"
if not HEADLESS and not os.environ.get("DISPLAY") and not os.environ.get("WAYLAND_DISPLAY"):
    print("[WARN] ไม่พบ DISPLAY/WAYLAND_DISPLAY — ถ้ารันบนเครื่องไม่มีจอ ให้ตั้ง AUTOXING_HEADLESS=1 "
          "ไม่งั้น cv2.imshow จะ error")

print(f"[Vision] Loading YOLOv8n on device='{DEVICE}'...")
model = YOLO(YOLO_MODEL_PATH)

telemetry_data = {
    "battery": "N/A",
    "pose_x": "N/A",
    "pose_y": "N/A",
    "status": "N/A",
    "control_mode": "N/A",
    "estop": "N/A",
    "last_cmd": "INIT",
    "state": "FREE_WANDER",
    "target_id": "NONE",
    "ai_fps": "N/A",
}

ws_global = None
send_lock = threading.Lock()    # กันการเขียนลง websocket socket พร้อมกันจากหลาย thread
state_lock = threading.Lock()   # กันการอ่าน/เขียนค่าความเร็วเป้าหมายพร้อมกันจากหลาย thread
frame_lock = threading.Lock()   # กันการอ่าน/เขียนเฟรมล่าสุดพร้อมกันจากหลาย thread

# ตัวแปรระบบล็อกเป้าหมาย (Tracking Lock System) — ใช้เฉพาะใน AI thread จึงไม่ต้องล็อก
locked_track_id = None
last_seen_time = 0.0
current_state = "FREE_WANDER"

current_linear = 0.0
current_angular = 0.0
current_cmd_name = "INIT (WAITING FOR FIRST FRAME)"

latest_raw_frame = None       # เฟรมดิบล่าสุดจากกล้อง ให้ AI thread ไปประมวลผล
latest_display_frame = None   # เฟรมล่าสุดที่วาดกรอบคน/ข้อมูลแล้ว พร้อมแสดงผล
new_frame_event = threading.Event()   # ปลุก AI thread ทุกครั้งที่มีเฟรมใหม่เข้ามา


def set_remote_control_mode():
    url = f"http://{ROBOT_IP}:{API_PORT}/services/wheel_control/set_control_mode"
    headers = {"Content-Type": "application/json"}
    if SECRET:
        headers["Secret"] = SECRET
    try:
        resp = requests.post(url, headers=headers, json={"control_mode": "remote"}, timeout=3)
        return resp.status_code in (200, 201)
    except Exception as e:
        print(f"[set_control_mode] ERROR: {e}")
        return False


def send_cmd_vel(linear_x, angular_z, cmd_name):
    global ws_global
    if ws_global and ws_global.sock and ws_global.sock.connected:
        payload = {
            "topic": TWIST_TOPIC,
            "linear_velocity": float(linear_x),
            "angular_velocity": float(angular_z),
        }
        with send_lock:
            ws_global.send(json.dumps(payload))
        telemetry_data["last_cmd"] = cmd_name


def set_target_velocity(linear_x, angular_z, cmd_name):
    """
    แทนที่จะให้ AI logic ยิง send_cmd_vel() ตรงๆ เราแค่ "จดบันทึก" ความเร็วที่ต้องการไว้ตรงนี้
    แล้วปล่อยให้ control_loop() ซึ่งรันด้วยจังหวะคงที่เป็นคนส่งคำสั่งจริงไปหาหุ่นยนต์แทน
    """
    global current_linear, current_angular, current_cmd_name
    with state_lock:
        current_linear = linear_x
        current_angular = angular_z
        current_cmd_name = cmd_name


def draw_text_with_shadow(img, text, pos, font_scale=0.5, color=(255, 255, 255), thickness=1):
    x, y = pos
    cv2.putText(img, text, (x + 1, y + 1), cv2.FONT_HERSHEY_SIMPLEX, font_scale, (0, 0, 0), thickness + 1, cv2.LINE_AA)
    cv2.putText(img, text, (x, y), cv2.FONT_HERSHEY_SIMPLEX, font_scale, color, thickness, cv2.LINE_AA)


def render_dashboard(frame):
    h, w, _ = frame.shape
    left_info = [
        ("AUTOXING SMART TRACKER", (0, 255, 255)),
        ("------------------", (200, 200, 200)),
        (f"STATE     : {telemetry_data['state']}", (0, 255, 0)),
        (f"TARGET ID : {telemetry_data['target_id']}", (0, 255, 255)),
        (f"BATTERY   : {telemetry_data['battery']}", (0, 255, 0)),
        (f"ACTION    : {telemetry_data['last_cmd']}", (0, 165, 255)),
        (f"MODE      : {telemetry_data['control_mode']}", (0, 255, 255)),
        (f"E-STOP    : {telemetry_data['estop']}", (0, 0, 255) if telemetry_data['estop'] == 'True' else (0, 255, 0)),
        (f"AI FPS    : {telemetry_data['ai_fps']}", (255, 100, 255)),
    ]

    y_offset = 30
    for text, color in left_info:
        draw_text_with_shadow(frame, text, (20, y_offset), 0.5, color, 1)
        y_offset += 25

    # วาดขอบเขต Center Zone
    center_x = w // 2
    tol_px = int(w * ALIGN_TOLERANCE)
    cv2.line(frame, (center_x - tol_px, 0), (center_x - tol_px, h), (255, 255, 0), 1)
    cv2.line(frame, (center_x + tol_px, 0), (center_x + tol_px, h), (255, 255, 0), 1)

    return frame


def process_ai_logic(frame):
    """
    รันเฉพาะใน AI thread (ai_worker) เท่านั้น ไม่ได้ถูกเรียกจาก thread รับ-ส่ง websocket
    โดยตรงอีกต่อไป จึงไม่ไปบล็อกการรับส่งข้อความ/แสดงผลของโปรแกรม
    """
    global current_state, locked_track_id, last_seen_time

    h, w, _ = frame.shape

    scale = TRACK_INFERENCE_WIDTH / w if w > TRACK_INFERENCE_WIDTH else 1.0
    infer_frame = cv2.resize(frame, (int(w * scale), int(h * scale))) if scale < 1.0 else frame
    ih, iw = infer_frame.shape[:2]

    img_center_x = iw / 2.0
    frame_area = iw * ih
    now = time.time()

    # ใช้ model.track() เพื่อเปิดระบบ Tracking แยกแยะ ID คนแต่ละคน
    results = model.track(infer_frame, persist=True, classes=[0], verbose=False, device=DEVICE)[0]

    tracked_persons = {}

    if results.boxes is not None and results.boxes.id is not None:
        boxes = results.boxes.xyxy.cpu().numpy()
        track_ids = results.boxes.id.int().cpu().numpy()
        confs = results.boxes.conf.cpu().numpy()

        for box, track_id, conf in zip(boxes, track_ids, confs):
            if conf >= 0.4:
                x1, y1, x2, y2 = box  # พิกัดในสเกลของ infer_frame
                cx = (x1 + x2) / 2.0
                box_area = (x2 - x1) * (y2 - y1)
                area_ratio = box_area / frame_area
                tracked_persons[track_id] = {
                    "cx": cx,
                    "area_ratio": area_ratio,
                    "box": (x1, y1, x2, y2),
                    "conf": conf,
                }

                inv = 1.0 / scale
                dx1, dy1, dx2, dy2 = int(x1 * inv), int(y1 * inv), int(x2 * inv), int(y2 * inv)

                is_target = (track_id == locked_track_id)
                color = (0, 255, 0) if is_target else (255, 100, 0)
                label = f"TARGET #{track_id}" if is_target else f"ID #{track_id}"

                cv2.rectangle(frame, (dx1, dy1), (dx2, dy2), color, 3 if is_target else 2)
                cv2.putText(frame, f"{label} {conf:.2f}", (dx1, dy1 - 10), cv2.FONT_HERSHEY_SIMPLEX, 0.5, color, 2)

    if locked_track_id is not None:
        if locked_track_id not in tracked_persons:
            if now - last_seen_time > LOCK_TIMEOUT:
                locked_track_id = None
        else:
            last_seen_time = now

    if locked_track_id is None and len(tracked_persons) > 0:
        locked_track_id = list(tracked_persons.keys())[0]
        last_seen_time = now

    if locked_track_id is not None and locked_track_id in tracked_persons:
        target = tracked_persons[locked_track_id]
        offset_x = target["cx"] - img_center_x
        offset_ratio = max(-1.0, min(1.0, offset_x / img_center_x))

        if target["area_ratio"] >= STOP_AREA_THRESHOLD:
            current_state = "TOO_CLOSE_STOP"
            set_target_velocity(0.0, 0.0, f"SAFETY STOP (TARGET #{locked_track_id} TOO CLOSE)")
        else:
            current_state = "CHASE_PERSON"
            if abs(offset_ratio) <= ALIGN_TOLERANCE:
                angular = 0.0
            else:
                angular = -offset_ratio * ALIGN_ANGULAR
            set_target_velocity(MAX_SPEED, angular, f"CHASING TARGET #{locked_track_id}")

    else:
        current_state = "FREE_WANDER"
        set_target_velocity(WANDER_SPEED, 0.0, "FREE WANDER (STRAIGHT AHEAD, SEARCHING)")

    telemetry_data["state"] = current_state
    telemetry_data["target_id"] = str(locked_track_id) if locked_track_id is not None else "NONE"
    return frame


def ai_worker():
    global latest_display_frame

    last_fps_time = time.time()
    frame_count = 0

    while True:
        new_frame_event.wait()
        new_frame_event.clear()

        with frame_lock:
            frame = latest_raw_frame.copy() if latest_raw_frame is not None else None
        if frame is None:
            continue

        annotated = process_ai_logic(frame)
        annotated = render_dashboard(annotated)

        with frame_lock:
            latest_display_frame = annotated

        frame_count += 1
        now = time.time()
        if now - last_fps_time >= 1.0:
            telemetry_data["ai_fps"] = f"{frame_count / (now - last_fps_time):.1f}"
            frame_count = 0
            last_fps_time = now


def control_loop():
    while True:
        time.sleep(REPEAT_INTERVAL)
        with state_lock:
            lin, ang, name = current_linear, current_angular, current_cmd_name
        send_cmd_vel(lin, ang, name)


def remote_mode_heartbeat():
    while True:
        time.sleep(REMOTE_MODE_REFRESH_INTERVAL)
        set_remote_control_mode()


def on_open(ws):
    global ws_global
    ws_global = ws
    print("[ws] connected, enabling topics...")
    ws.send(json.dumps({"enable_topic": CAMERA_TOPIC}))
    for topic in INFO_TOPICS:
        ws.send(json.dumps({"enable_topic": topic}))
    ws.send(json.dumps({"enable_topic": "/chassis_state"}))


def on_message(ws, message):
    global latest_raw_frame

    try:
        msg = json.loads(message)
    except json.JSONDecodeError:
        return

    topic = msg.get("topic")

    if topic == "/chassis_state":
        telemetry_data["control_mode"] = str(msg.get("control_mode", msg.get("parts", {}).get("control_mode", "N/A")))
        telemetry_data["estop"] = str(msg.get("emergency_stop_pressed", msg.get("parts", {}).get("emergency_stop_pressed", "N/A")))

    elif topic == "/battery_state":
        data = msg.get("data", {})
        percentage = data.get("percentage", data.get("battery", "N/A"))
        telemetry_data["battery"] = f"{percentage}%" if isinstance(percentage, (int, float)) else str(percentage)

    elif topic == CAMERA_TOPIC:
        try:
            jpeg_bytes = base64.b64decode(msg["data"])
            frame = cv2.imdecode(np.frombuffer(jpeg_bytes, dtype=np.uint8), cv2.IMREAD_COLOR)

            if frame is not None:
                with frame_lock:
                    latest_raw_frame = frame
                new_frame_event.set()

                with frame_lock:
                    display_frame = latest_display_frame.copy() if latest_display_frame is not None else frame.copy()

                if not HEADLESS:
                    cv2.namedWindow("AutoXing Smart Tracker", cv2.WINDOW_NORMAL)
                    cv2.imshow("AutoXing Smart Tracker", display_frame)

                    key = cv2.waitKey(1) & 0xFF
                    if key == ord('q') or cv2.getWindowProperty("AutoXing Smart Tracker", cv2.WND_PROP_VISIBLE) < 1:
                        set_target_velocity(0.0, 0.0, "STOP (QUIT)")
                        send_cmd_vel(0.0, 0.0, "STOP")
                        ws.close()
        except Exception as e:
            print(f"[camera] ERROR: {e}")


def on_close(ws, close_status_code, close_msg):
    if not HEADLESS:
        cv2.destroyAllWindows()


if __name__ == "__main__":
    ok = set_remote_control_mode()
    if not ok:
        print("!! เปลี่ยนโหมดเป็น remote ไม่สำเร็จ — คำสั่งขับเคลื่อนจะไม่ทำงาน")

    threading.Thread(target=remote_mode_heartbeat, daemon=True).start()
    threading.Thread(target=control_loop, daemon=True).start()
    threading.Thread(target=ai_worker, daemon=True).start()

    ws_url = f"ws://{ROBOT_IP}:{API_PORT}/ws/v2/topics"
    headers = [f"Secret: {SECRET}"] if SECRET else None

    ws_app = websocket.WebSocketApp(
        ws_url,
        header=headers,
        on_open=on_open,
        on_message=on_message,
        on_close=on_close
    )
    ws_app.run_forever()
