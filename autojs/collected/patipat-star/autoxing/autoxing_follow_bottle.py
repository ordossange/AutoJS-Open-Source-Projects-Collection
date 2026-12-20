"""
=====================================================================
 AutoXing Robot + YOLO Dual Tracker (Linux + Auto-Browser Launch)
=====================================================================
"""

import json
import logging
import os
import queue
import sys
import threading
import time
import webbrowser
from datetime import datetime

import cv2
import numpy as np
import requests
import websocket
from flask import Flask, Response, jsonify, render_template_string, request
from ultralytics import YOLO

log = logging.getLogger("werkzeug")
log.setLevel(logging.ERROR)

# =====================================================================
# [1/5] CONFIGURATION & SYSTEM PARAMETERS
# =====================================================================
ROBOT_IP = "192.168.100.55"
API_PORT = 8090
SECRET = "XXXXXXXX"
FLASK_PORT = 5000

# --- Camera Connection Settings ---
CAMERA_HTTP_URL = "http://5555:5555@192.168.100.55:8081/video"
CAMERA_RTSP_URL = "rtsp://5555:5555@192.168.100.55:8554/live"
TWIST_TOPIC = "/twist"

# --- AI & YOLO Detection Settings ---
MODEL_PATH = "yolo11s.pt"
YOLO_IMG_SIZE = 640

# CLASS IDs (COCO Dataset Standard)
CLASS_PERSON_ID = 0
CLASS_BOTTLE_ID = 39

# Tracking Thresholds per Mode
CONF_THRESHOLDS = {
    "BOTTLE": 0.20,
    "PERSON": 0.30,
}

# --- TRACKING TARGET DISTANCE CONFIGS ---
TARGET_CONFIGS = {
    "BOTTLE": {
        "target_height_ratio": 0.52,
        "min_bbox_height_px": 15,
        "target_dist_cm": 30.0,
        "deadzone_x": 0.05,
        "deadzone_h": 0.02,
        "kp_linear": 2.0,
        "kp_angular": 1.0,
        "stop_distance_cm": 30.0,
    },
    "PERSON": {
        "target_height_ratio": 0.60,
        "min_bbox_height_px": 40,
        "target_dist_cm": 100.0,
        "deadzone_x": 0.06,
        "deadzone_h": 0.03,
        "kp_linear": 2.5,
        "kp_angular": 1.1,
        "stop_distance_cm": 100.0,
    },
}

# --- SPEED LIMITS & MOTION SAFETY ---
LINEAR_SPEED_MAX = 0.55
ANGULAR_SPEED_MAX = 0.55
TRACK_MEMORY_SEC = 0.8

INVERT_LINEAR = False
INVERT_ANGULAR = False

# =====================================================================
# [2/5] STATE & TELEMETRY SYSTEM
# =====================================================================
tracking_mode = "BOTTLE"

telemetry_data = {
    "mode": tracking_mode,
    "ws_status": "Disconnected",
    "camera_fps": 0,
    "detect_fps": 0,
    "cam_res": "Unknown",
    "model_name": MODEL_PATH,
    "target_found": False,
    "tracking_status": "SEARCHING",
    "conf_score": 0.0,
    "bbox_height_ratio": 0.0,
    "target_ratio": TARGET_CONFIGS[tracking_mode]["target_height_ratio"],
    "est_distance_cm": 0.0,
    "offset_x_pct": 0.0,
    "last_cmd": "IDLE",
    "linear_x": 0.00,
    "angular_z": 0.00,
    "last_log": "System initialized",
}

ws_global = None
send_lock = threading.Lock()
latest_annotated_jpeg = None
frame_queue = queue.Queue(maxsize=1)

frame_count = 0
fps_timer = time.time()

app = Flask(__name__)

def log_event(msg):
    now = datetime.now().strftime("%H:%M:%S")
    telemetry_data["last_log"] = f"[{now}] {msg}"

# =====================================================================
# [3/5] YOLO & CAMERA INITIALIZATION
# =====================================================================
print("=" * 60)
print("🚀 [STATUS] Starting Camera-Synced Dual Tracker (Linux)...")
print("=" * 60)
model = YOLO(MODEL_PATH)
try:
    model.to("cuda")
except Exception:
    pass

cap = cv2.VideoCapture(CAMERA_HTTP_URL, cv2.CAP_FFMPEG)
if not cap.isOpened():
    cap = cv2.VideoCapture(CAMERA_RTSP_URL, cv2.CAP_FFMPEG)

if not cap.isOpened():
    print("❌ [ERROR] Camera connection failed!")
    sys.exit(1)

_test_w = int(cap.get(cv2.CAP_PROP_FRAME_WIDTH))
_test_h = int(cap.get(cv2.CAP_PROP_FRAME_HEIGHT))
telemetry_data["cam_res"] = f"{_test_w}x{_test_h}"

def capture_thread():
    global frame_count, fps_timer
    while True:
        ret, frame = cap.read()
        if not ret:
            time.sleep(0.005)
            continue

        frame_count += 1
        if time.time() - fps_timer >= 1.0:
            telemetry_data["camera_fps"] = frame_count
            frame_count = 0
            fps_timer = time.time()

        if not frame_queue.full():
            frame_queue.put(frame)
        else:
            try:
                frame_queue.get_nowait()
                frame_queue.put(frame)
            except queue.Empty:
                pass

# =====================================================================
# [4/5] ROBOT COMMUNICATION & WEBSOCKET
# =====================================================================
def set_remote_control_mode():
    headers = {"Content-Type": "application/json"}
    if SECRET:
        headers["Secret"] = SECRET
    url_control = f"http://{ROBOT_IP}:{API_PORT}/services/wheel_control/set_control_mode"
    try:
        res = requests.post(url_control, headers=headers, json={"control_mode": "remote"}, timeout=2)
        if res.status_code == 200:
            log_event("Remote control mode enabled")
    except Exception as e:
        log_event(f"Set mode failed: {e}")

def send_cmd_vel(linear_x, angular_z, cmd_name):
    global ws_global
    telemetry_data["linear_x"] = linear_x
    telemetry_data["angular_z"] = angular_z
    telemetry_data["last_cmd"] = cmd_name

    if INVERT_LINEAR:
        linear_x = -linear_x
    if INVERT_ANGULAR:
        angular_z = -angular_z

    if ws_global and ws_global.sock and ws_global.sock.connected:
        payload = {
            "topic": TWIST_TOPIC,
            "linear_velocity": float(linear_x),
            "angular_velocity": float(angular_z),
        }
        with send_lock:
            ws_global.send(json.dumps(payload))

def on_open(ws):
    global ws_global
    ws_global = ws
    telemetry_data["ws_status"] = "Connected"
    log_event("WebSocket Connected")

def on_message(ws, message):
    pass

def on_close(ws, close_status_code, close_msg):
    telemetry_data["ws_status"] = "Disconnected"
    log_event("WebSocket Disconnected")

def start_websocket():
    ws_url = f"ws://{ROBOT_IP}:{API_PORT}/ws/v2/topics"
    headers = [f"Secret: {SECRET}"] if SECRET else None
    ws_app = websocket.WebSocketApp(
        ws_url, header=headers, on_open=on_open, on_message=on_message, on_close=on_close
    )
    ws_app.run_forever()

# =====================================================================
# [5/5] CONTROL LOGIC & MAIN PROCESSING LOOP
# =====================================================================
def compute_velocity(box, frame_w, frame_h, mode):
    cfg = TARGET_CONFIGS[mode]
    x1, y1, x2, y2 = box
    box_center_x = (x1 + x2) / 2.0
    box_height = y2 - y1

    frame_center_x = frame_w / 2.0
    error_x = (box_center_x - frame_center_x) / frame_center_x
    telemetry_data["offset_x_pct"] = error_x * 100.0

    if abs(error_x) < cfg["deadzone_x"]:
        angular_z = 0.0
    else:
        angular_z = -error_x * ANGULAR_SPEED_MAX * cfg["kp_angular"]
        angular_z = max(-ANGULAR_SPEED_MAX, min(ANGULAR_SPEED_MAX, angular_z))

    height_ratio = box_height / frame_h
    telemetry_data["bbox_height_ratio"] = height_ratio

    if height_ratio > 0:
        est_cm = (cfg["target_height_ratio"] / height_ratio) * cfg["target_dist_cm"]
        telemetry_data["est_distance_cm"] = round(est_cm, 1)

    height_error = cfg["target_height_ratio"] - height_ratio

    if abs(height_error) <= cfg["deadzone_h"] or height_error < 0:
        linear_x = 0.0
    else:
        linear_x = height_error * cfg["kp_linear"] * LINEAR_SPEED_MAX
        linear_x = max(0.22, min(LINEAR_SPEED_MAX, linear_x))

    return linear_x, angular_z

def detection_control_loop():
    global latest_annotated_jpeg
    det_counter = 0
    det_timer = time.time()

    last_seen_box = None
    last_seen_time = 0.0

    while True:
        if frame_queue.empty():
            time.sleep(0.005)
            continue

        frame = frame_queue.get()
        h, w = frame.shape[:2]

        curr_mode = tracking_mode
        target_class_id = CLASS_BOTTLE_ID if curr_mode == "BOTTLE" else CLASS_PERSON_ID
        conf_thresh = CONF_THRESHOLDS[curr_mode]
        cfg = TARGET_CONFIGS[curr_mode]

        results = model(
            frame, classes=[target_class_id], conf=conf_thresh, imgsz=YOLO_IMG_SIZE, verbose=False
        )
        boxes = results[0].boxes

        valid_boxes = []
        for b in boxes:
            bx1, by1, bx2, by2 = b.xyxy[0].tolist()
            if (by2 - by1) >= cfg["min_bbox_height_px"]:
                valid_boxes.append(b)

        target_found = len(valid_boxes) > 0
        current_time = time.time()

        if target_found:
            areas = []
            for b in valid_boxes:
                bx1, by1, bx2, by2 = b.xyxy[0].tolist()
                areas.append((bx2 - bx1) * (by2 - by1))
            idx = int(np.argmax(areas))
            box = valid_boxes[idx].xyxy[0].tolist()
            conf = float(valid_boxes[idx].conf[0])

            last_seen_box = box
            last_seen_time = current_time

            telemetry_data["target_found"] = True
            telemetry_data["tracking_status"] = f"TRACKING_{curr_mode}"
            telemetry_data["conf_score"] = conf

            linear_x, angular_z = compute_velocity(box, w, h, curr_mode)
            cmd_status = "APPROACHING" if linear_x > 0 else f"REACHED ({cfg['stop_distance_cm']}cm)"
            send_cmd_vel(linear_x, angular_z, cmd_status)

        elif last_seen_box is not None and (current_time - last_seen_time) <= TRACK_MEMORY_SEC:
            telemetry_data["target_found"] = True
            telemetry_data["tracking_status"] = "MEMORY_HOLD"

            linear_x, angular_z = compute_velocity(last_seen_box, w, h, curr_mode)
            send_cmd_vel(linear_x, angular_z, "COASTING")

        else:
            last_seen_box = None
            telemetry_data["target_found"] = False
            telemetry_data["tracking_status"] = f"SEARCHING_{curr_mode}"
            telemetry_data["conf_score"] = 0.0
            telemetry_data["bbox_height_ratio"] = 0.0
            telemetry_data["est_distance_cm"] = 0.0
            telemetry_data["offset_x_pct"] = 0.0
            send_cmd_vel(0.0, 0.0, f"IDLE (No {curr_mode})")

        annotated = results[0].plot()
        _, buf = cv2.imencode(".jpg", annotated, [int(cv2.IMWRITE_JPEG_QUALITY), 60])
        latest_annotated_jpeg = buf.tobytes()

        det_counter += 1
        if time.time() - det_timer >= 1.0:
            telemetry_data["detect_fps"] = det_counter
            det_counter = 0
            det_timer = time.time()

# =====================================================================
# DASHBOARD & WEB UI
# =====================================================================
HTML_TEMPLATE = """
<!DOCTYPE html>
<html>
<head>
    <title>AutoXing Dual Telemetry Dashboard</title>
    <style>
        * { box-sizing: border-box; }
        body { background-color: #0f111a; color: #00ffcc; font-family: 'Segoe UI', monospace; margin: 0; padding: 15px; }
        h1 { margin: 0 0 15px 0; font-size: 20px; color: #ffffff; text-align: center; letter-spacing: 1px; }
        .grid-container { display: grid; grid-template-columns: 2fr 1fr; gap: 15px; max-width: 1400px; margin: 0 auto; }
        .card { background: #1a1d2e; border: 1px solid #2a2f4c; border-radius: 8px; padding: 15px; }
        .video-box { text-align: center; }
        img { border-radius: 6px; width: 100%; max-height: 70vh; object-fit: contain; }
        .btn-group { display: flex; gap: 10px; margin-bottom: 15px; }
        .btn { flex: 1; padding: 12px; font-size: 14px; font-weight: bold; border: none; border-radius: 6px; cursor: pointer; transition: 0.2s; color: #fff; background: #2a2f4c; }
        .btn-active-bottle { background: #00b894 !important; box-shadow: 0 0 10px #00b89488; }
        .btn-active-person { background: #0984e3 !important; box-shadow: 0 0 10px #0984e388; }
        .metric-row { display: flex; justify-content: space-between; border-bottom: 1px solid #2a2f4c; padding: 8px 0; font-size: 13px; }
        .metric-label { color: #8c94a0; }
        .metric-val { font-weight: bold; color: #00ffcc; }
        .status-badge { padding: 3px 8px; border-radius: 4px; background: #2a2f4c; font-size: 12px; }
        .log-box { font-size: 11px; color: #fdcb6e; background: #090a10; padding: 8px; border-radius: 4px; margin-top: 10px; word-break: break-all; }
    </style>
</head>
<body>
    <h1>⚡ AUTOXING DUAL TRACKING DASHBOARD (CAMERA-SYNCED)</h1>
    <div class="grid-container">
        <div class="card video-box">
            <img src="{{ url_for('video_feed') }}" alt="Live Stream">
        </div>
        <div class="card">
            <div class="btn-group">
                <button id="btn-bottle" class="btn" onclick="setMode('BOTTLE')">🍾 BOTTLE MODE</button>
                <button id="btn-person" class="btn" onclick="setMode('PERSON')">👤 PERSON MODE</button>
            </div>
            
            <div class="metric-row"><span class="metric-label">Tracking Mode</span><span class="metric-val" id="mode">-</span></div>
            <div class="metric-row"><span class="metric-label">Status</span><span class="metric-val status-badge" id="tracking_status">-</span></div>
            <div class="metric-row"><span class="metric-label">Target Detected</span><span class="metric-val" id="target_found">-</span></div>
            <div class="metric-row"><span class="metric-label">Confidence</span><span class="metric-val" id="conf_score">-</span></div>
            <div class="metric-row"><span class="metric-label">BBox Height Ratio</span><span class="metric-val" id="bbox_height_ratio">-</span></div>
            <div class="metric-row"><span class="metric-label">Est. Distance</span><span class="metric-val" id="est_distance_cm">-</span></div>
            <div class="metric-row"><span class="metric-label">X Offset</span><span class="metric-val" id="offset_x_pct">-</span></div>
            <div class="metric-row"><span class="metric-label">Motor Command</span><span class="metric-val" id="last_cmd">-</span></div>
            <div class="metric-row"><span class="metric-label">Linear Speed (Vx)</span><span class="metric-val" id="linear_x">-</span></div>
            <div class="metric-row"><span class="metric-label">Angular Speed (Wz)</span><span class="metric-val" id="angular_z">-</span></div>
            <div class="metric-row"><span class="metric-label">Cam Res / FPS</span><span class="metric-val" id="cam_fps">-</span></div>
            <div class="metric-row"><span class="metric-label">WebSocket Status</span><span class="metric-val" id="ws_status">-</span></div>
            
            <div class="log-box" id="last_log">Log: Initializing...</div>
        </div>
    </div>

    <script>
        function setMode(mode) {
            fetch('/api/set_mode', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify({mode: mode})
            });
        }

        function updateTelemetry() {
            fetch('/api/telemetry')
                .then(r => r.json())
                .then(d => {
                    document.getElementById('mode').innerText = d.mode;
                    document.getElementById('tracking_status').innerText = d.tracking_status;
                    document.getElementById('target_found').innerText = d.target_found ? "YES" : "NO";
                    document.getElementById('conf_score').innerText = (d.conf_score * 100).toFixed(1) + "%";
                    document.getElementById('bbox_height_ratio').innerText = (d.bbox_height_ratio * 100).toFixed(1) + "% / " + (d.target_ratio * 100).toFixed(0) + "%";
                    document.getElementById('est_distance_cm').innerText = "~" + d.est_distance_cm + " cm";
                    document.getElementById('offset_x_pct').innerText = d.offset_x_pct.toFixed(1) + "%";
                    document.getElementById('last_cmd').innerText = d.last_cmd;
                    document.getElementById('linear_x').innerText = d.linear_x.toFixed(2) + " m/s";
                    document.getElementById('angular_z').innerText = d.angular_z.toFixed(2) + " rad/s";
                    document.getElementById('cam_fps').innerText = d.cam_res + " @ " + d.camera_fps + " FPS";
                    document.getElementById('ws_status').innerText = d.ws_status;
                    document.getElementById('last_log').innerText = d.last_log;

                    const btnB = document.getElementById('btn-bottle');
                    const btnP = document.getElementById('btn-person');
                    btnB.className = "btn " + (d.mode === 'BOTTLE' ? 'btn-active-bottle' : '');
                    btnP.className = "btn " + (d.mode === 'PERSON' ? 'btn-active-person' : '');
                });
        }
        setInterval(updateTelemetry, 150);
    </script>
</body>
</html>
"""

def generate_frames():
    while True:
        if latest_annotated_jpeg is not None:
            yield (b"--frame\r\nContent-Type: image/jpeg\r\n\r\n" + latest_annotated_jpeg + b"\r\n")
        time.sleep(0.02)

@app.route("/")
def index():
    return render_template_string(HTML_TEMPLATE)

@app.route("/video_feed")
def video_feed():
    return Response(generate_frames(), mimetype="multipart/x-mixed-replace; boundary=frame")

@app.route("/api/telemetry")
def api_telemetry():
    return jsonify(telemetry_data)

@app.route("/api/set_mode", methods=["POST"])
def api_set_mode():
    global tracking_mode
    data = request.get_json()
    new_mode = data.get("mode")
    if new_mode in ["BOTTLE", "PERSON"]:
        tracking_mode = new_mode
        telemetry_data["mode"] = tracking_mode
        telemetry_data["target_ratio"] = TARGET_CONFIGS[tracking_mode]["target_height_ratio"]
        log_event(f"Switched mode to: {tracking_mode}")
        return jsonify({"status": "success", "mode": tracking_mode})
    return jsonify({"status": "error"}), 400

def terminal_logger_worker():
    while True:
        os.system("clear")
        found_str = f"YES ({telemetry_data['conf_score']*100:.1f}%)" if telemetry_data["target_found"] else "NO"
        
        print("======================================================================")
        print("     🤖 AUTOXING DUAL TRACKER DASHBOARD (CAMERA-SYNCED)               ")
        print("======================================================================")
        print(f" [CURRENT MODE]: {telemetry_data['mode']}")
        print(f"  • Robot IP Address   : {ROBOT_IP}:{API_PORT}")
        print(f"  • WebSocket Link     : {telemetry_data['ws_status']}")
        print(f"  • Camera Stream      : {telemetry_data['cam_res']} @ {telemetry_data['camera_fps']} FPS")
        print(f"  • YOLO Model Engine  : {telemetry_data['model_name']} (imgsz={YOLO_IMG_SIZE})")
        print("----------------------------------------------------------------------")
        print(" [TARGET METRICS & STATUS]")
        print(f"  • Tracking Status    : {telemetry_data['tracking_status']}")
        print(f"  • Target Detected    : {found_str}")
        print(f"  • Current Box Height : {telemetry_data['bbox_height_ratio']*100:.1f}% of frame")
        print(f"  • Est. Distance      : ~{telemetry_data['est_distance_cm']} cm")
        print(f"  • Offset Error X     : {telemetry_data['offset_x_pct']:+.1f}%")
        print("----------------------------------------------------------------------")
        print(" [MOTOR COMMANDS]")
        print(f"  • Control State      : {telemetry_data['last_cmd']}")
        print(f"  • Linear Speed (Vx)  : {telemetry_data['linear_x']:+.2f} m/s")
        print(f"  • Angular Speed (Wz) : {telemetry_data['angular_z']:+.2f} rad/s")
        print("----------------------------------------------------------------------")
        print(f" [LOG] {telemetry_data['last_log']}")
        print("======================================================================")
        print(" [Press Ctrl+C to stop]")
        time.sleep(0.2)

def open_browser_linux(url):
    """ ฟังก์ชันช่วยสั่งเปิด Browser สำหรับ Linux """
    time.sleep(1.2)  # รอให้ Flask Server บูตเสร็จก่อน
    try:
        # วิธีที่ 1: ใช้ webbrowser module ปกติ
        success = webbrowser.open(url)
        
        # วิธีที่ 2: หากวิธีแรกไม่ติด ใช้คำสั่ง xdg-open ของ Linux โดยตรง
        if not success:
            os.system(f"xdg-open {url} > /dev/null 2>&1 &")
    except Exception as e:
        log_event(f"Cannot auto-open browser: {e}")

if __name__ == "__main__":
    log_event("Initializing Camera-Synced Dual Tracker...")
    set_remote_control_mode()

    dash_url = f"http://localhost:{FLASK_PORT}"

    threading.Thread(target=terminal_logger_worker, daemon=True).start()
    threading.Thread(target=start_websocket, daemon=True).start()
    threading.Thread(target=capture_thread, daemon=True).start()
    threading.Thread(target=detection_control_loop, daemon=True).start()
    threading.Thread(target=lambda: app.run(host="0.0.0.0", port=FLASK_PORT, debug=False, use_reloader=False, threaded=True), daemon=True).start()
    
    # รัน Thread สำหรับสั่งเปิด Browser อัตโนมัติ
    threading.Thread(target=open_browser_linux, args=(dash_url,), daemon=True).start()

    try:
        while True:
            time.sleep(0.5)
    except KeyboardInterrupt:
        print("\n🛑 Stopping robot...")
        send_cmd_vel(0.0, 0.0, "SHUTDOWN-STOP")
        time.sleep(0.3)
        sys.exit(0)