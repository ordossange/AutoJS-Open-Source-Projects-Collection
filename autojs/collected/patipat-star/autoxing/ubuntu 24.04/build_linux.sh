#!/usr/bin/env bash
# build_linux.sh — Ubuntu 24.04 replacement for build.bat
#
# หมายเหตุสำคัญ: ไฟล์ .spec เดิม (SoundButtonApp.spec) และ build.bat อ้างอิงถึง app.py
# แต่ app.py ที่อัปโหลดมาจริงคือแอป "นับนิ้วมือด้วย YOLO-Pose + MediaPipe" ไม่ใช่แอป
# ปุ่มเล่นเสียง (gTTS/pygame/pystray) ตามที่ README บรรยายไว้ — สคริปต์นี้ build โค้ดที่มีอยู่จริง
# (app.py ตัวปัจจุบัน) ให้เป็นไฟล์ไบนารีสำหรับ Linux เท่านั้น
set -e
cd "$(dirname "$0")"

echo "=== ติดตั้งไลบรารีที่จำเป็น (ครั้งแรกเท่านั้น) ==="
pip install -r requirements_app.txt --break-system-packages

echo "=== แปลง app.py เป็นไฟล์ไบนารีสำหรับ Linux (onedir) ==="
pyinstaller --onedir --console --name "SoundButtonApp" \
    --add-data "yolov8n-pose.pt:." \
    --add-data "hand_landmarker.task:." \
    app.py

echo ""
echo "เสร็จแล้ว! โฟลเดอร์แอปอยู่ที่: dist/SoundButtonApp"
echo "ไฟล์รันได้: dist/SoundButtonApp/SoundButtonApp"
echo "ให้สิทธิ์รันด้วย: chmod +x dist/SoundButtonApp/SoundButtonApp"
echo "ห้ามย้ายไฟล์ .SoundButtonApp ออกจากโฟลเดอร์เดี่ยวๆ ต้องยกทั้งโฟลเดอร์ไปด้วยกัน"
