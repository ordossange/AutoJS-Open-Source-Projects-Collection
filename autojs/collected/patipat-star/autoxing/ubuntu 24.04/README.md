# ชุดแอป AutoXing / Hand-Counter — Ubuntu 24.04 Edition

## ⚠️ ข้อสังเกตสำคัญก่อนเริ่ม
`README.md` ต้นฉบับที่แนบมาบรรยายถึงแอป **"SoundButtonApp"** (ปุ่มเล่นเสียงที่มี system tray icon,
ใช้ gTTS/pygame/pystray) แต่ไฟล์ `app.py` ที่อัปโหลดมาจริงคือ**แอปนับนิ้วมือด้วยกล้อง**
(YOLO-Pose + MediaPipe HandLandmarker สตรีมผ่านเว็บ) ซึ่งเป็นคนละโปรแกรมกันโดยสิ้นเชิง
— ไม่มีโค้ด gTTS/pygame/pystray/tray icon อยู่ใน `app.py` เลย

สคริปต์ทั้งหมดด้านล่างนี้แปลง **โค้ดที่มีอยู่จริง** ให้ทำงานบน Ubuntu 24.04 ผมไม่ได้เพิ่มฟีเจอร์
เสียง/tray icon ให้เพราะจะเป็นการเดาโค้ดที่ไม่มีอยู่จริง — ถ้าต้องการแอปปุ่มเล่นเสียงตามที่ README
เดิมบรรยายไว้จริงๆ บอกมาได้ จะเขียนให้แยกต่างหาก

## ไฟล์ทั้งหมดในชุดนี้

| ไฟล์ | คำอธิบาย |
|---|---|
| `autoxing_cam.py` | ตามคน (Person Tracking) พร้อม ID ล็อกเป้า + หน้าต่าง cv2 |
| `autoxing_run.py` | ไล่ตามขวด/แก้ว (Bottle Chase) + สตรีมเว็บ + จอยสติ๊ก cv2 |
| `autoxingcon.py` | จอยสติ๊กควบคุมหุ่น + อัดเสียงไมค์ส่งไปเล่นที่แท็บเล็ตผ่าน ADB |
| `app.py` | นับนิ้วมือจากกล้องเว็บแคม (YOLO-Pose + MediaPipe) สตรีมผ่านเว็บ |
| `scan_audio.py`, `scan_tablet.py`, `check_ports.py` | สคริปต์สแกนหา endpoint/พอร์ตของหุ่นยนต์ (OS-agnostic อยู่แล้ว ไม่ต้องแก้) |
| `setup_adb.sh` | แปลงจาก `setup_adb.ps1` (PowerShell) → Bash สำหรับติดตั้งแอปลง Android ผ่าน ADB |
| `install_ubuntu.sh` | ติดตั้ง system packages + Python venv ทั้งหมดในทีเดียว |
| `build_linux.sh` + `SoundButtonApp_linux.spec` | แปลงจาก `build.bat`/`SoundButtonApp.spec` → แพ็ก `app.py` เป็นไฟล์ไบนารี Linux ด้วย PyInstaller |
| `requirements_autoxing.txt` | ไลบรารีสำหรับ 3 สคริปต์ autoxing_*.py |
| `requirements_app.txt` | ไลบรารีสำหรับ app.py |

## ติดตั้ง

```bash
chmod +x install_ubuntu.sh setup_adb.sh build_linux.sh
./install_ubuntu.sh
source venv/bin/activate
```

วางไฟล์โมเดล (`yolov8m.pt`, `yolov8n.pt`, `yolov8n-pose.pt`, `hand_landmarker.task`) ไว้ในโฟลเดอร์เดียวกับสคริปต์ก่อนรัน

## รันโปรแกรม

```bash
python3 autoxing_cam.py
python3 autoxing_run.py
python3 autoxingcon.py
python3 app.py
```

เครื่องที่ไม่มีจอ (headless server, เช่น รันบน NUC ที่ไม่ต่อจอ):
```bash
export AUTOXING_HEADLESS=1
python3 autoxing_run.py    # หน้าต่าง cv2 ทั้งหมดจะถูกข้าม ใช้ผ่านเว็บ/API แทน
```

## สิ่งที่แก้ไข/ปรับให้ทำงานบน Ubuntu 24.04

1. **Path ของโมเดล** — ทุกสคริปต์เปลี่ยนมาอ้างอิงไฟล์โมเดลแบบ absolute path (`BASE_DIR`) แทนชื่อไฟล์เฉยๆ กันปัญหารันจากคนละ working directory
2. **เลือก GPU/CPU อัตโนมัติ** — ทุกจุดที่เรียก YOLO (`model(...)`, `model.track(...)`) เพิ่มพารามิเตอร์ `device=` โดยตรวจสอบ `torch.cuda.is_available()` เอง
3. **Headless mode (`AUTOXING_HEADLESS=1`)** — หน้าต่าง `cv2.imshow`/`cv2.namedWindow`/joystick GUI ทั้งหมดต้องพึ่งพา X11/Wayland display ซึ่งไม่มีบนเครื่อง server; ตั้งตัวแปรนี้เพื่อข้ามหน้าต่างเหล่านั้นและควบคุม/ดูภาพผ่านเว็บ/API แทน (เช่น `app.py` มี `/select_camera/<id>` อยู่แล้วเป็น API ทดแทนปุ่มคลิก)
4. **adb เรียกผ่านตัวแปร `ADB_BINARY`** — และดัก `FileNotFoundError` พร้อมบอกวิธีติดตั้ง (`sudo apt install android-tools-adb`) แทนที่จะ error เงียบๆ
5. **`os.system('cls' if os.name=='nt' else 'clear')` → ใช้ `clear` ตรงๆ** ใน `autoxingcon.py` เพราะรันบน Linux เท่านั้นแล้ว
6. **`webbrowser.open()` ปลอดภัยขึ้น** — ห่อด้วย try/except และข้ามไปเลยถ้าเป็น headless mode
7. **ไฟล์เสียงชั่วคราว (`temp_speech.wav`)** ใน `autoxingcon.py` เขียนไปที่โฟลเดอร์เดียวกับสคริปต์แทน working directory ปัจจุบัน
8. **`setup_adb.ps1` (PowerShell) → `setup_adb.sh` (Bash)** — พฤติกรรมเดิมทุกขั้นตอน (uninstall → install → grant permissions → accessibility → whitelist → start activity) แค่แปลงไวยากรณ์ และเปลี่ยน path เริ่มต้นจาก `C:\Users\samab\OneDrive\Desktop` เป็น `~/Desktop`
9. **`build.bat` + `SoundButtonApp.spec` (Windows .exe) → `build_linux.sh` + `SoundButtonApp_linux.spec`** — ใช้ PyInstaller แพ็กเป็นไฟล์ไบนารี Linux (`--onedir`) แทน `.exe`; ตัด `icon='NONE'` ออกเพราะ PyInstaller บน Linux ไม่รองรับ icon แบบ Windows
10. **เพิ่ม `lap` ใน requirements** — จำเป็นสำหรับ `model.track()` ใน `autoxing_cam.py` (ByteTrack persist ID)
11. **`sounddevice`/PortAudio** — เพิ่มแพ็กเกจระบบ `libportaudio2`, `portaudio19-dev` ที่ `sounddevice` ต้องใช้บน Linux และเพิ่มการดัก error ถ้าไม่มีไมโครโฟน/device ให้ log ชัดเจนแทนที่จะ crash เงียบๆ
12. **`cv2.CAP_DSHOW` vs `cv2.CAP_V4L2` ใน `app.py`** — โค้ดเดิมเช็ค `sys.platform` อยู่แล้วจึงใช้ `CAP_V4L2` บน Linux โดยอัตโนมัติ (ไม่ต้องแก้ แต่เพิ่ม error message แนะนำ `v4l2-ctl --list-devices` เวลาเปิดกล้องไม่ได้)

## หมายเหตุเรื่องกล้องบน Ubuntu
ตรวจสอบว่ามีกล้องกี่ตัวและ index อะไรบ้างด้วย:
```bash
ls /dev/video*
v4l2-ctl --list-devices
```

## รันเป็น service อัตโนมัติตอนบูตเครื่อง (ถ้าต้องการ)
ใช้ `systemd --user` service คล้ายกับที่ทำไว้ในชุดโปรเจกต์ AutoXing tracking engine ก่อนหน้านี้ได้
(ตั้ง `Environment=AUTOXING_HEADLESS=1` ถ้าเป็นเครื่องไม่มีจอ) — แจ้งได้ถ้าต้องการให้เตรียมไฟล์ `.service` ให้เพิ่ม
