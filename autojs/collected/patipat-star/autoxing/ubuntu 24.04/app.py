import sys
import os
import time
import cv2
import numpy as np
import threading
import torch
from flask import Flask, Response, jsonify
import mediapipe as mp
from mediapipe.tasks import python
from mediapipe.tasks.python import vision
from ultralytics import YOLO

app = Flask(__name__)

# ==============================================================
# 0. Ubuntu 24.04 specific setup
# ==============================================================
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
POSE_MODEL_PATH = os.path.join(BASE_DIR, "yolov8n-pose.pt")
HAND_TASK_PATH = os.path.join(BASE_DIR, "hand_landmarker.task")
DEVICE = "cuda:0" if torch.cuda.is_available() else "cpu"

# หน้าต่างควบคุมกล้อง (cv2.imshow) ต้องมี X11/Wayland display — ถ้ารันบนเครื่องไม่มีจอ
# (เช่น server) ให้ตั้งตัวแปรนี้เป็น 1 แล้วสลับกล้องผ่าน API /select_camera/<id> แทน
HEADLESS = os.environ.get("AUTOXING_HEADLESS", "0") == "1"
if not HEADLESS and not os.environ.get("DISPLAY") and not os.environ.get("WAYLAND_DISPLAY"):
    print("[WARN] ไม่พบ DISPLAY/WAYLAND_DISPLAY — ถ้ารันบนเครื่องไม่มีจอ ให้ตั้ง AUTOXING_HEADLESS=1 "
          "แล้วสลับกล้องผ่าน GET /select_camera/<0|1> แทนหน้าต่างควบคุม")

# ==============================================================
# 1. โหลดโมเดล YOLOv8-Pose และ MediaPipe HandLandmarker
# ==============================================================
YOLO_KEYPOINT_CONF_TH = 0.5
YOLO_WRIST_LEFT = 9
YOLO_WRIST_RIGHT = 10

try:
    print(f"[Pose] Loading YOLOv8n-Pose on device='{DEVICE}'...")
    pose_model = YOLO(POSE_MODEL_PATH)
    print("✅ โหลด YOLOv8-Pose สำเร็จ!")
except Exception as e:
    pose_model = None
    print(f"❌ ไม่สามารถโหลด YOLOv8-Pose: {e}")

base_options = python.BaseOptions(model_asset_path=HAND_TASK_PATH)
options = vision.HandLandmarkerOptions(
    base_options=base_options,
    running_mode=vision.RunningMode.IMAGE,
    num_hands=2
)
try:
    hand_landmarker = vision.HandLandmarker.create_from_options(options)
    print("✅ โหลด MediaPipe HandLandmarker สำเร็จ!")
except Exception as e:
    hand_landmarker = None
    print(f"❌ ไม่สามารถโหลด MediaPipe HandLandmarker: {e}")

current_frame = None
latest_finger_count = 0
frame_lock = threading.Lock()

# --- ระบบตั้งค่าเลือกกล้อง (0 = กล้องคอม, 1 = เว็บแคมนอก) ---
current_cam_index = 0
target_cam_index = 0
switch_cam_requested = False

HAND_CONNECTIONS = [
    (0, 1), (1, 2), (2, 3), (3, 4),
    (0, 5), (5, 6), (6, 7), (7, 8),
    (5, 9), (9, 10), (10, 11), (11, 12),
    (9, 13), (13, 14), (14, 15), (15, 16),
    (13, 17), (0, 17), (17, 18), (18, 19), (19, 20)
]

# ==============================================================
# 2. ฟังก์ชันประมวลผลคำนวณนิ้วมือ
# ==============================================================
def process_hand_landmarks(landmarks, img_h, img_w, offset_x=0, offset_y=0):
    pts = [(int(lm.x * img_w) + offset_x, int(lm.y * img_h) + offset_y) for lm in landmarks]

    xs = [p[0] for p in pts]
    ys = [p[1] for p in pts]
    hand_bbox = (min(xs), min(ys), max(xs), max(ys))

    finger_tips = [4, 8, 12, 16, 20]
    finger_pips = [2, 6, 10, 14, 18]

    count = 0
    finger_boxes = {}
    finger_names = ["Thumb", "Index", "Middle", "Ring", "Pinky"]

    if abs(pts[4][0] - pts[17][0]) > abs(pts[2][0] - pts[17][0]):
        count += 1
        finger_boxes[finger_names[0]] = (min(pts[4][0], pts[2][0]), min(pts[4][1], pts[2][1]),
                                         max(pts[4][0], pts[2][0]), max(pts[4][1], pts[2][1]))

    for i in range(1, 5):
        tip = finger_tips[i]
        pip = finger_pips[i]
        if pts[tip][1] < pts[pip][1]:
            count += 1
            finger_boxes[finger_names[i]] = (pts[tip][0] - 15, pts[tip][1] - 15,
                                             pts[tip][0] + 15, pts[pip][1] + 15)

    return count, hand_bbox, finger_boxes

def get_hand_rois_from_pose(frame):
    h, w, _ = frame.shape
    rois = []
    if pose_model is None:
        return rois

    try:
        target_w, target_h = 256, 192
        small_frame = cv2.resize(frame, (target_w, target_h))
        results = pose_model(small_frame, verbose=False, device=DEVICE)

        if not results or len(results) == 0:
            return rois

        result = results[0]
        if result.keypoints is None or len(result.keypoints) == 0:
            return rois

        scale_x = w / float(target_w)
        scale_y = h / float(target_h)

        keypoints_xy = result.keypoints.xy.cpu().numpy()
        keypoints_conf = result.keypoints.conf
        keypoints_conf = keypoints_conf.cpu().numpy() if keypoints_conf is not None else None
        boxes_xyxy = result.boxes.xyxy.cpu().numpy() if result.boxes is not None else None

        for person_idx in range(keypoints_xy.shape[0]):
            if boxes_xyxy is not None and len(boxes_xyxy) > person_idx:
                bx1, by1, bx2, by2 = boxes_xyxy[person_idx]
                person_height = max(1.0, (by2 - by1) * scale_y)
            else:
                person_height = h * 0.6

            half_size = int(np.clip(person_height * 0.25, 90, 260))

            for wrist_idx in (YOLO_WRIST_LEFT, YOLO_WRIST_RIGHT):
                conf_ok = True
                if keypoints_conf is not None:
                    conf_ok = keypoints_conf[person_idx, wrist_idx] >= YOLO_KEYPOINT_CONF_TH

                wx, wy = keypoints_xy[person_idx, wrist_idx]
                if not conf_ok or (wx == 0 and wy == 0):
                    continue

                cx, cy = int(wx * scale_x), int(wy * scale_y)
                side_len = half_size * 2

                x1, y1 = cx - half_size, cy - half_size
                x2, y2 = x1 + side_len, y1 + side_len

                if x1 < 0:
                    x2 = min(w, x2 - x1)
                    x1 = 0
                if y1 < 0:
                    y2 = min(h, y2 - y1)
                    y1 = 0
                if x2 > w:
                    x1 = max(0, x1 - (x2 - w))
                    x2 = w
                if y2 > h:
                    y1 = max(0, y1 - (y2 - h))
                    y2 = h

                box_w, box_h = x2 - x1, y2 - y1
                final_side = min(box_w, box_h)

                if final_side > 40:
                    rois.append((x1, y1, x1 + final_side, y1 + final_side))
    except Exception as e:
        print(f"❌ YOLO Error: {e}")

    return rois

# ==============================================================
# 3. ฟังก์ชันเปิดกล้องและจัดการ Event เมาส์สำหรับปุ่มบนหน้าจอ
# ==============================================================
def initialize_camera(index):
    # บน Ubuntu ใช้ V4L2 เสมอ (CAP_DSHOW มีเฉพาะ Windows เท่านั้น)
    backend = cv2.CAP_DSHOW if sys.platform.startswith('win') else cv2.CAP_V4L2
    cap = cv2.VideoCapture(index, backend)
    cap.set(cv2.CAP_PROP_FRAME_WIDTH, 640)
    cap.set(cv2.CAP_PROP_FRAME_HEIGHT, 480)
    if not cap.isOpened():
        print(f"❌ เปิดกล้อง index {index} ไม่ได้ — เช็คด้วย: ls /dev/video* และ v4l2-ctl --list-devices")
    return cap

def on_mouse_click(event, x, y, flags, param):
    """ฟังก์ชันตรวจจับการคลิกเม้าส์บนหน้าต่างควบคุม (ใช้เฉพาะโหมดที่มีจอ/ไม่ headless)"""
    global target_cam_index, switch_cam_requested
    if event == cv2.EVENT_LBUTTONDOWN:
        # คลิกปุ่ม "กล้องคอม (Cam 0)" -> พิกัด x: 10-140, y: 10-50
        if 10 <= x <= 140 and 10 <= y <= 50:
            target_cam_index = 0
            switch_cam_requested = True
        # คลิกปุ่ม "เว็บแคม (Cam 1)" -> พิกัด x: 150-280, y: 10-50
        elif 150 <= x <= 280 and 10 <= y <= 50:
            target_cam_index = 1
            switch_cam_requested = True

def camera_loop():
    global current_frame, latest_finger_count
    global current_cam_index, target_cam_index, switch_cam_requested

    cap = initialize_camera(current_cam_index)
    print(f"🎥 เริ่มต้นด้วยกล้อง ID {current_cam_index} ({'กล้องคอม' if current_cam_index==0 else 'เว็บแคมนอก'})")

    frame_counter = 0
    cached_rois = []

    prev_time = time.time()
    last_log_time = 0

    # สร้างหน้าต่างควบคุมและผูก Event การคลิกเมาส์ (เฉพาะโหมดที่มีจอ)
    if not HEADLESS:
        cv2.namedWindow("Camera Controller", cv2.WINDOW_NORMAL)
        cv2.resizeWindow("Camera Controller", 400, 200)
        cv2.setMouseCallback("Camera Controller", on_mouse_click)

    while True:
        # --- ประมวลผลเมื่อมีการสั่งสลับกล้อง (จากปุ่มเมาส์ หรือ API /select_camera) ---
        if switch_cam_requested:
            if current_cam_index != target_cam_index:
                cap.release()
                current_cam_index = target_cam_index
                cap = initialize_camera(current_cam_index)
                cached_rois = []
                cam_name = "กล้องคอม (Built-in)" if current_cam_index == 0 else "เว็บแคมนอก (External)"
                print(f"🔄 [CAM SWITCH] สลับไปใช้: {cam_name} (ID: {current_cam_index}) เรียบร้อย!")
            switch_cam_requested = False

        success, frame = cap.read()
        if not success:
            time.sleep(0.01)
            continue

        frame = cv2.flip(frame, 1)
        h, w, _ = frame.shape
        total_finger_count = 0
        detected_hands_detail = []
        frame_counter += 1

        if frame_counter % 5 == 0 or not cached_rois:
            cached_rois = get_hand_rois_from_pose(frame)

        hand_rois = cached_rois
        is_fallback_mode = False

        if not hand_rois:
            min_dim = min(w, h)
            hand_rois = [(0, 0, min_dim, min_dim)]
            is_fallback_mode = True

        if hand_landmarker is not None:
            for idx, (x1, y1, x2, y2) in enumerate(hand_rois):
                if not is_fallback_mode:
                    cv2.rectangle(frame, (x1, y1), (x2, y2), (255, 180, 0), 1)

                roi = frame[y1:y2, x1:x2]
                roi_h, roi_w, _ = roi.shape
                if roi_h == 0 or roi_w == 0:
                    continue

                rgb_roi = cv2.cvtColor(roi, cv2.COLOR_BGR2RGB)
                mp_image = mp.Image(image_format=mp.ImageFormat.SRGB, data=rgb_roi)

                try:
                    detection_result = hand_landmarker.detect(mp_image)
                    if detection_result and detection_result.hand_landmarks:
                        for hand_idx, hand_landmarks in enumerate(detection_result.hand_landmarks):
                            fingers, hand_bbox, finger_boxes = process_hand_landmarks(
                                hand_landmarks, roi_h, roi_w, offset_x=x1, offset_y=y1
                            )
                            total_finger_count += fingers
                            detected_hands_detail.append(f"Hand {len(detected_hands_detail)+1}: {fingers} fingers")

                            pts = [(int(lm.x * roi_w) + x1, int(lm.y * roi_h) + y1) for lm in hand_landmarks]
                            for a, b in HAND_CONNECTIONS:
                                cv2.line(frame, pts[a], pts[b], (255, 255, 255), 1)
                            for p in pts:
                                cv2.circle(frame, p, 3, (0, 0, 255), -1)

                            for finger_name, (fxmin, fymin, fxmax, fymax) in finger_boxes.items():
                                cv2.rectangle(frame, (fxmin, fymin), (fxmax, fymax), (0, 255, 0), 2)

                            hxmin, hymin, _, _ = hand_bbox
                            cv2.rectangle(frame, (hxmin, max(0, hymin - 22)), (hxmin + 130, hymin), (0, 200, 0), cv2.FILLED)
                            cv2.putText(frame, f"Fingers: {fingers}", (hxmin + 5, hymin - 6),
                                        cv2.FONT_HERSHEY_SIMPLEX, 0.55, (0, 0, 0), 2)
                except Exception:
                    continue

        latest_finger_count = total_finger_count

        curr_time = time.time()
        fps = 1 / (curr_time - prev_time) if (curr_time - prev_time) > 0 else 0
        prev_time = curr_time

        # วาดข้อความลงบน Stream Frame
        cam_label = "PC Cam (0)" if current_cam_index == 0 else "WebCam (1)"
        cv2.putText(frame, f'Total Fingers: {latest_finger_count}', (20, 40),
                    cv2.FONT_HERSHEY_SIMPLEX, 0.8, (0, 255, 255), 2)
        cv2.putText(frame, f'Active: {cam_label}', (20, 75),
                    cv2.FONT_HERSHEY_SIMPLEX, 0.6, (255, 255, 0), 2)

        with frame_lock:
            current_frame = frame.copy()

        if not HEADLESS:
            # --- สร้างภาพ GUI หน้าต่างควบคุม (Control Panel) สำหรับคลิกเลือกกล้อง ---
            ctrl_img = cv2.resize(frame, (360, 240))

            # วาดปุ่มกดเลือกกล้องที่ 0 (กล้องคอม)
            color_btn0 = (0, 200, 0) if current_cam_index == 0 else (70, 70, 70)
            cv2.rectangle(ctrl_img, (10, 10), (160, 50), color_btn0, -1)
            cv2.putText(ctrl_img, "[0] PC Cam", (20, 38), cv2.FONT_HERSHEY_SIMPLEX, 0.55, (255, 255, 255), 2)

            # วาดปุ่มกดเลือกกล้องที่ 1 (เว็บแคม)
            color_btn1 = (0, 200, 0) if current_cam_index == 1 else (70, 70, 70)
            cv2.rectangle(ctrl_img, (170, 10), (320, 50), color_btn1, -1)
            cv2.putText(ctrl_img, "[1] WebCam", (180, 38), cv2.FONT_HERSHEY_SIMPLEX, 0.55, (255, 255, 255), 2)

            cv2.imshow("Camera Controller", ctrl_img)

            # ดักจับคีย์บอร์ดเลข 0 หรือ 1 เพื่อกดเลือกกล้องได้โดยตรง
            key = cv2.waitKey(1) & 0xFF
            if key == ord('0'):
                target_cam_index = 0
                switch_cam_requested = True
            elif key == ord('1'):
                target_cam_index = 1
                switch_cam_requested = True

        # Print Terminal Status
        if curr_time - last_log_time > 0.3:
            last_log_time = curr_time
            hands_info = ", ".join(detected_hands_detail) if detected_hands_detail else "No hands"
            print(f"📸 [{cam_label}] FPS: {fps:.1f} | {hands_info} | 🖐️ Total: {total_finger_count}")

# ==============================================================
# 4. Flask Routes
# ==============================================================
def generate_frames():
    global current_frame
    encode_param = [int(cv2.IMWRITE_JPEG_QUALITY), 50]

    while True:
        with frame_lock:
            if current_frame is None:
                time.sleep(0.005)
                continue
            ret, buffer = cv2.imencode('.jpg', current_frame, encode_param)
            frame_bytes = buffer.tobytes()

        yield (b'--frame\r\n'
               b'Content-Type: image/jpeg\r\n\r\n' + frame_bytes + b'\r\n')

        time.sleep(0.015)

@app.route('/select_camera/<int:cam_id>')
def select_camera_api(cam_id):
    """API เลือกกล้องแบบเจาะจง ID: /select_camera/0 หรือ /select_camera/1
    (ใช้แทนปุ่มคลิกในหน้าต่างควบคุมได้ทั้งบนเครื่องมีจอและเครื่อง headless)"""
    global target_cam_index, switch_cam_requested
    if cam_id in (0, 1):
        target_cam_index = cam_id
        switch_cam_requested = True
        return jsonify({"status": "success", "selected_camera": cam_id})
    return jsonify({"status": "error", "message": "Invalid Camera ID"}), 400

@app.route('/button/<int:btn_id>')
def button_click(btn_id):
    print(f"👉 [EVENT] ได้รับคำสั่งกดปุ่มที่: {btn_id}")
    return jsonify({"status": "success", "button": btn_id})

@app.route('/video_feed')
def video_feed():
    return Response(generate_frames(), mimetype='multipart/x-mixed-replace; boundary=frame')

if __name__ == '__main__':
    cam_thread = threading.Thread(target=camera_loop, daemon=True)
    cam_thread.start()

    app.run(host='0.0.0.0', port=5000, debug=False, threaded=True)
