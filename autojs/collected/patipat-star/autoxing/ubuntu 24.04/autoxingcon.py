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
import websocket
import io
import wave
import subprocess
from datetime import datetime
from flask import Flask, Response

try:
    import sounddevice as sd
    HAS_AUDIO = True
except ImportError:
    HAS_AUDIO = False

# ---------------------------------------------------------------------------
# ตั้งค่าการเชื่อมต่อหุ่นยนต์และแท็บเล็ต (Ubuntu 24.04 Edition)
# ---------------------------------------------------------------------------
ROBOT_IP = "192.168.100.55"
API_PORT = 8090          # พอร์ตบอร์ดควบคุม
TABLET_PORT = 8080       # พอร์ตแท็บเล็ต
ADB_PORT = 38047         # พอร์ต ADB Main Connect
SECRET = "XXXXXXXX"      # ใส่ Secret key (ถ้ามี)
FLASK_PORT = 5000

CAMERA_TOPIC = "/rgb_cameras/front/compressed"
TWIST_TOPIC = "/twist"

LINEAR_SPEED = 0.2
ANGULAR_SPEED = 0.4
MAX_SPEED = 1.0
MIN_SPEED = 0.05
SPEED_STEP = 0.05
REPEAT_INTERVAL = 0.1

# -------------------------------------------------------------
# Linux (Ubuntu 24.04) specific
# -------------------------------------------------------------
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
ADB_BINARY = "adb"  # ติดตั้งผ่าน: sudo apt install android-tools-adb
# ไฟล์เสียงชั่วคราว: เก็บไว้ในโฟลเดอร์เดียวกับสคริปต์แทนการเขียนลง working directory ปัจจุบัน
TEMP_WAV_PATH = os.path.join(BASE_DIR, "temp_speech.wav")
HEADLESS = os.environ.get("AUTOXING_HEADLESS", "0") == "1"
if not HEADLESS and not os.environ.get("DISPLAY") and not os.environ.get("WAYLAND_DISPLAY"):
    print("[WARN] ไม่พบ DISPLAY/WAYLAND_DISPLAY — ถ้ารันบนเครื่องไม่มีจอ ให้ตั้ง AUTOXING_HEADLESS=1")
if not HAS_AUDIO:
    print("[WARN] ไม่พบไลบรารี 'sounddevice' — ติดตั้งด้วย: pip install sounddevice "
          "(ต้องมี PortAudio ก่อน: sudo apt install libportaudio2 portaudio19-dev)")

telemetry_data = {
    "last_cmd": "STOP",
    "last_audio_time": "None",
    "ws_status": "Disconnected",
    "adb_status": "Disconnected",
    "camera_fps": 0,
    "last_log": "System initialized"
}

ws_global = None
send_lock = threading.Lock()
state_lock = threading.Lock()

latest_jpeg = None
frame_count = 0
fps_timer = time.time()

# ตั้งค่า GUI Joystick & Buttons
JOY_RADIUS = 60
KNOB_RADIUS = 20
joystick_center = (150, 130)
joystick_active = False
knob_offset = [0.0, 0.0]
current_linear = 0.0
current_angular = 0.0

btn_speed_up = (20, 210, 80, 40)
btn_speed_down = (110, 210, 80, 40)
btn_mic = (200, 210, 80, 40)

is_recording = False
SAMPLE_RATE = 16000
audio_stream = None
recorded_frames = []

app = Flask(__name__)


def log_event(msg):
    """บันทึกเหตุการณ์ลง Telemetry"""
    now = datetime.now().strftime("%H:%M:%S")
    telemetry_data["last_log"] = f"[{now}] {msg}"


def init_adb_connection():
    """ตรวจสอบและเชื่อมต่อ ADB อัตโนมัติ"""
    try:
        connect_str = f"{ROBOT_IP}:{ADB_PORT}"
        log_event(f"Connecting ADB to {connect_str}...")
        res = subprocess.run([ADB_BINARY, "connect", connect_str], capture_output=True, text=True, timeout=5)
        output = res.stdout.strip()
        if "connected" in output:
            telemetry_data["adb_status"] = "Connected"
            log_event(f"ADB Connected successfully")
        else:
            telemetry_data["adb_status"] = "Failed"
            log_event(f"ADB Status: {output}")
    except FileNotFoundError:
        telemetry_data["adb_status"] = "Error"
        log_event("ไม่พบคำสั่ง 'adb' — ติดตั้งด้วย: sudo apt install android-tools-adb")
    except Exception as e:
        telemetry_data["adb_status"] = "Error"
        log_event(f"ADB Error: {e}")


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
    if ws_global and ws_global.sock and ws_global.sock.connected:
        payload = {
            "topic": TWIST_TOPIC,
            "linear_velocity": float(linear_x),
            "angular_velocity": float(angular_z),
        }
        with send_lock:
            ws_global.send(json.dumps(payload))
        telemetry_data["last_cmd"] = f"{cmd_name} (Vx:{linear_x:.2f}, Wz:{angular_z:.2f})"


# ---------------------------------------------------------------------------
# ระบบจัดการส่งเสียงแท็บเล็ต (ใช้ PortAudio ผ่าน sounddevice บน Linux)
# ---------------------------------------------------------------------------
def audio_callback(indata, frames, time_info, status):
    global recorded_frames, is_recording
    if is_recording:
        recorded_frames.append(indata.copy())


def start_audio_stream():
    global is_recording, audio_stream, recorded_frames
    if not HAS_AUDIO:
        log_event("Audio error: 'sounddevice' module not installed")
        return
    if is_recording:
        return

    recorded_frames = []
    is_recording = True
    log_event("Audio recording started...")

    try:
        audio_stream = sd.InputStream(
            samplerate=SAMPLE_RATE,
            channels=1,
            dtype='int16',
            blocksize=1024,
            callback=audio_callback
        )
        audio_stream.start()
    except Exception as e:
        is_recording = False
        log_event(f"Audio device error: {e} (ตรวจสอบด้วย: arecord -l หรือ python3 -m sounddevice)")


def stop_audio_stream():
    global is_recording, audio_stream, recorded_frames
    if not is_recording:
        return
    is_recording = False

    if audio_stream:
        audio_stream.stop()
        audio_stream.close()
        audio_stream = None

    log_event("Audio recording stopped. Processing...")

    if len(recorded_frames) == 0:
        log_event("Audio warning: Empty recording")
        return

    audio_np = np.concatenate(recorded_frames, axis=0)
    max_val = np.max(np.abs(audio_np))
    if max_val > 0:
        audio_np = (audio_np / max_val * 32000).astype(np.int16)

    if os.path.exists(TEMP_WAV_PATH):
        try:
            os.remove(TEMP_WAV_PATH)
        except Exception:
            pass

    with wave.open(TEMP_WAV_PATH, 'wb') as wf:
        wf.setnchannels(1)
        wf.setsampwidth(2)
        wf.setframerate(SAMPLE_RATE)
        wf.writeframes(audio_np.tobytes())

    def send_audio_tablet_thread():
        target_device = f"{ROBOT_IP}:{ADB_PORT}"
        target_path = "/sdcard/temp_speech.wav"

        try:
            subprocess.run([ADB_BINARY, "-s", target_device, "shell", "rm", "-f", target_path], capture_output=True, timeout=3)
            subprocess.run([ADB_BINARY, "-s", target_device, "shell", "input", "keyevent", "127"], capture_output=True, timeout=2)
            subprocess.run([ADB_BINARY, "-s", target_device, "push", TEMP_WAV_PATH, target_path], capture_output=True, check=True, timeout=5)

            play_cmd = [
                ADB_BINARY, "-s", target_device, "shell", "am", "start",
                "-a", "android.intent.action.VIEW",
                "-d", f"file://{target_path}",
                "-t", "audio/wav"
            ]
            subprocess.run(play_cmd, capture_output=True, check=True, timeout=5)

            now_str = datetime.now().strftime("%H:%M:%S")
            telemetry_data["last_audio_time"] = now_str
            log_event("Audio playback sent via ADB successfully")

        except Exception as e:
            log_event(f"ADB Audio failed: {e}. Trying REST API...")

            try:
                with open(TEMP_WAV_PATH, "rb") as f:
                    wav_bytes = f.read()
                base64_wav = base64.b64encode(wav_bytes).decode('utf-8')

                headers = {"Content-Type": "application/json"}
                if SECRET:
                    headers["Secret"] = SECRET

                audio_endpoints = [
                    (f"http://{ROBOT_IP}:{TABLET_PORT}/api/v1/audio/play", {"data": base64_wav, "type": "wav", "volume": 100}),
                    (f"http://{ROBOT_IP}:{API_PORT}/services/audio/play", {"audio_data": base64_wav, "format": "wav", "volume": 100}),
                ]

                for url, payload in audio_endpoints:
                    res = requests.post(url, headers=headers, json=payload, timeout=2)
                    if res.status_code == 200:
                        now_str = datetime.now().strftime("%H:%M:%S")
                        telemetry_data["last_audio_time"] = now_str
                        log_event("Audio played via REST API")
                        break
            except Exception as req_err:
                log_event(f"REST Audio Error: {req_err}")

        if os.path.exists(TEMP_WAV_PATH):
            try:
                os.remove(TEMP_WAV_PATH)
            except Exception:
                pass

    threading.Thread(target=send_audio_tablet_thread, daemon=True).start()


# ---------------------------------------------------------------------------
# Web Server & WebSocket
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
    telemetry_data["ws_status"] = "Connected"
    log_event("WebSocket Connected to Robot")
    ws.send(json.dumps({"enable_topic": CAMERA_TOPIC}))


def on_message(ws, message):
    global latest_jpeg, frame_count, fps_timer
    try:
        msg = json.loads(message)
        if msg.get("topic") == CAMERA_TOPIC:
            latest_jpeg = base64.b64decode(msg["data"])
            frame_count += 1
            if time.time() - fps_timer >= 1.0:
                telemetry_data["camera_fps"] = frame_count
                frame_count = 0
                fps_timer = time.time()
    except Exception:
        pass


def on_close(ws, close_status_code, close_msg):
    telemetry_data["ws_status"] = "Disconnected"
    log_event("WebSocket Disconnected")


def start_websocket():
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


# ---------------------------------------------------------------------------
# Terminal Real-Time Logger Thread
# ---------------------------------------------------------------------------
def terminal_logger_worker():
    """แสดง Dashboard สถานะระบบใน Terminal แบบ Real-time (ใช้ 'clear' บน Linux เสมอ)"""
    while True:
        os.system('clear')

        mic_status = "RECORDING..." if is_recording else "Idle"
        joy_status = "ACTIVE" if joystick_active else "Idle"

        print("==========================================================")
        print("          AutoXing Robot Telemetry Dashboard             ")
        print("               (Ubuntu 24.04 Edition)                     ")
        print("==========================================================")
        print(f" Robot IP      : {ROBOT_IP}")
        print(f" WebSocket     : {telemetry_data['ws_status']}")
        print(f" ADB Status    : {telemetry_data['adb_status']}")
        print(f" Camera Stream : {telemetry_data['camera_fps']} FPS")
        print("----------------------------------------------------------")
        print(f" Max Speed Limit : Linear: {LINEAR_SPEED:.2f} m/s | Angular: {ANGULAR_SPEED:.2f} rad/s")
        print(f" Joystick State  : {joy_status} (Linear: {current_linear:.2f}, Angular: {current_angular:.2f})")
        print(f" Mic State       : {mic_status}")
        print("----------------------------------------------------------")
        print(f" Last Control Cmd: {telemetry_data['last_cmd']}")
        print(f" Last Audio Time : {telemetry_data['last_audio_time']}")
        print("----------------------------------------------------------")
        print(f" System Log      : {telemetry_data['last_log']}")
        print("==========================================================")
        print(" Press 'q' in OpenCV GUI window to terminate.")

        time.sleep(0.2)


# ---------------------------------------------------------------------------
# GUI Joystick Controller
# ---------------------------------------------------------------------------
def _update_joystick_from_point(x, y):
    global knob_offset, current_linear, current_angular
    cx, cy = joystick_center
    dx, dy = x - cx, y - cy
    dist = math.hypot(dx, dy)
    if dist > JOY_RADIUS:
        dx, dy = dx * JOY_RADIUS / dist, dy * JOY_RADIUS / dist

    with state_lock:
        knob_offset[0], knob_offset[1] = dx, dy
        current_linear = -(dy / JOY_RADIUS) * LINEAR_SPEED
        current_angular = -(dx / JOY_RADIUS) * ANGULAR_SPEED


def is_inside_box(x, y, box):
    bx, by, bw, bh = box
    return bx <= x <= bx + bw and by <= y <= by + bh


def mouse_callback(event, x, y, flags, param):
    global joystick_active, knob_offset, current_linear, current_angular, LINEAR_SPEED, ANGULAR_SPEED

    if event == cv2.EVENT_LBUTTONDOWN:
        if math.hypot(x - joystick_center[0], y - joystick_center[1]) <= JOY_RADIUS + KNOB_RADIUS:
            with state_lock:
                joystick_active = True
            _update_joystick_from_point(x, y)

        elif is_inside_box(x, y, btn_speed_up):
            LINEAR_SPEED = min(MAX_SPEED, LINEAR_SPEED + SPEED_STEP)
            ANGULAR_SPEED = LINEAR_SPEED * 2.0
            log_event(f"Speed increased to {LINEAR_SPEED:.2f} m/s")

        elif is_inside_box(x, y, btn_speed_down):
            LINEAR_SPEED = max(MIN_SPEED, LINEAR_SPEED - SPEED_STEP)
            ANGULAR_SPEED = LINEAR_SPEED * 2.0
            log_event(f"Speed decreased to {LINEAR_SPEED:.2f} m/s")

        elif is_inside_box(x, y, btn_mic):
            start_audio_stream()

    elif event == cv2.EVENT_MOUSEMOVE and joystick_active:
        _update_joystick_from_point(x, y)

    elif event == cv2.EVENT_LBUTTONUP:
        if joystick_active:
            with state_lock:
                joystick_active = False
                knob_offset = [0.0, 0.0]
                current_linear = current_angular = 0.0
            send_cmd_vel(0.0, 0.0, "STOP")

        if is_recording:
            stop_audio_stream()


def draw_button(frame, box, text, bg_color, text_color=(255, 255, 255)):
    x, y, w, h = box
    cv2.rectangle(frame, (x, y), (x + w, y + h), bg_color, -1)
    cv2.rectangle(frame, (x, y), (x + w, y + h), (255, 255, 255), 1)
    cv2.putText(frame, text, (x + 10, y + 25), cv2.FONT_HERSHEY_SIMPLEX, 0.45, text_color, 1, cv2.LINE_AA)


def joystick_gui_worker():
    if HEADLESS:
        log_event("Headless mode: ข้ามหน้าต่างจอยสติ๊ก (ควบคุมผ่านมือถือ/แท็บเล็ตหรือ API แทน)")
        try:
            while True:
                time.sleep(1)
        except KeyboardInterrupt:
            send_cmd_vel(0.0, 0.0, "STOP")
        return

    cv2.namedWindow("AutoXing Control")
    cv2.setMouseCallback("AutoXing Control", mouse_callback)

    while True:
        frame = np.zeros((340, 300, 3), dtype=np.uint8)
        cx, cy = joystick_center

        cv2.circle(frame, (cx, cy), JOY_RADIUS, (100, 100, 100), 2)

        with state_lock:
            ox, oy = knob_offset
            active = joystick_active

        knob_color = (0, 255, 0) if active else (200, 200, 200)
        cv2.circle(frame, (int(cx + ox), int(cy + oy)), KNOB_RADIUS, knob_color, -1)

        cv2.putText(frame, f"SPEED: {LINEAR_SPEED:.2f} m/s", (85, 20), cv2.FONT_HERSHEY_SIMPLEX, 0.5, (0, 255, 255), 1)

        draw_button(frame, btn_speed_up, "SPD +", (50, 150, 50))
        draw_button(frame, btn_speed_down, "SPD -", (50, 50, 150))

        mic_color = (0, 0, 255) if is_recording else (150, 100, 0)
        mic_text = "TALKING" if is_recording else "SPEAK"
        draw_button(frame, btn_mic, mic_text, mic_color)

        cv2.putText(frame, "HOLD 'SPEAK' BUTTON TO TALK", (40, 275), cv2.FONT_HERSHEY_SIMPLEX, 0.35, (180, 180, 180), 1)
        cv2.putText(frame, f"CMD: {telemetry_data['last_cmd']}", (20, 298), cv2.FONT_HERSHEY_SIMPLEX, 0.35, (255, 255, 255), 1)
        cv2.putText(frame, f"LAST AUDIO: {telemetry_data['last_audio_time']}", (20, 320), cv2.FONT_HERSHEY_SIMPLEX, 0.35, (0, 255, 0), 1)

        cv2.imshow("AutoXing Control", frame)
        if cv2.waitKey(30) & 0xFF == ord('q'):
            log_event("Shutting down system...")
            break

    cv2.destroyAllWindows()
    os._exit(0)


def control_loop():
    while True:
        time.sleep(REPEAT_INTERVAL)
        with state_lock:
            if joystick_active:
                send_cmd_vel(current_linear, current_angular, "JOYSTICK")


# ---------------------------------------------------------------------------
# Main Execution
# ---------------------------------------------------------------------------
if __name__ == "__main__":
    log_event("Initializing AutoXing Controller (Ubuntu 24.04)...")
    init_adb_connection()
    set_remote_control_mode()

    threading.Thread(target=terminal_logger_worker, daemon=True).start()
    threading.Thread(target=start_websocket, daemon=True).start()
    threading.Thread(target=control_loop, daemon=True).start()
    threading.Thread(target=lambda: app.run(host='0.0.0.0', port=FLASK_PORT, debug=False, use_reloader=False), daemon=True).start()

    time.sleep(1.0)
    if HEADLESS:
        print(f"[Main] Headless mode: เปิดเว็บเบราว์เซอร์เองที่ http://<ip-เครื่องนี้>:{FLASK_PORT}")
    else:
        try:
            webbrowser.open(f"http://localhost:{FLASK_PORT}")
        except Exception:
            print(f"[Main] เปิดเบราว์เซอร์อัตโนมัติไม่ได้ ให้เปิดเองที่ http://localhost:{FLASK_PORT}")

    joystick_gui_worker()
