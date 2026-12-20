#!/usr/bin/env bash
# install_ubuntu.sh — ติดตั้ง environment สำหรับชุดแอปนี้บน Ubuntu 24.04 LTS
set -e
cd "$(dirname "$0")"

echo "=== [1/4] ติดตั้งแพ็กเกจระบบที่จำเป็น ==="
sudo apt update
sudo apt install -y \
    python3.12 python3.12-venv python3-pip \
    android-tools-adb \
    v4l-utils \
    libgl1 libglib2.0-0 libgtk-3-0 libcanberra-gtk3-module \
    libportaudio2 portaudio19-dev \
    build-essential

echo "=== [2/4] สร้าง Python virtual environment ==="
python3.12 -m venv venv
source venv/bin/activate
pip install --upgrade pip

echo "=== [3/4] ติดตั้งไลบรารี Python ==="
echo "  -> สำหรับ autoxing_cam.py / autoxing_run.py / autoxingcon.py"
pip install -r requirements_autoxing.txt
echo "  -> สำหรับ app.py (hand finger counter)"
pip install -r requirements_app.txt

echo "=== [4/4] ตรวจสอบไฟล์โมเดล/ทรัพยากรที่จำเป็น ==="
for f in yolov8m.pt yolov8n.pt yolov8n-pose.pt hand_landmarker.task; do
    if [ ! -f "$f" ]; then
        echo "  !! ไม่พบ $f ในโฟลเดอร์นี้ — กรุณาคัดลอกไฟล์มาวางไว้ก่อนรันโปรแกรมที่เกี่ยวข้อง"
    fi
done

echo ""
echo "เสร็จสิ้น! วิธีรันแต่ละโปรแกรม:"
echo "  source venv/bin/activate"
echo "  python3 autoxing_cam.py      # ตามคนพร้อม tracking ID + GUI"
echo "  python3 autoxing_run.py      # ไล่ตามขวด/แก้ว + จอยสติ๊กเว็บ"
echo "  python3 autoxingcon.py       # จอยสติ๊ก + ส่งเสียงไปแท็บเล็ตผ่าน ADB"
echo "  python3 app.py               # นับนิ้วมือ (YOLO-Pose + MediaPipe) ผ่านเว็บแคม"
echo ""
echo "บนเครื่องไม่มีจอ (headless server) ให้ตั้งค่านี้ก่อนรันทุกครั้ง:"
echo "  export AUTOXING_HEADLESS=1"
