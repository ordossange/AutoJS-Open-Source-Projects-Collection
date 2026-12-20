#!/usr/bin/env bash
# ===================================================================
# setup_adb.sh — Ubuntu 24.04 version of setup_adb.ps1 / scrip_for_run_app.txt
#
# แปลงจาก PowerShell มาเป็น Bash โดยคงพฤติกรรมเดิมไว้ครบ:
#  - ตรวจสอบว่ามี device ต่อผ่าน IP นี้อยู่จริงก่อนเริ่มทุกอย่าง
#  - เช็ค error หลังทุก step สำคัญ ถ้าพังจะหยุดทันทีพร้อมบอกสาเหตุ
#    (ไม่ปล่อยให้รันยาวไปจนจบแล้วขึ้น "สำเร็จ" หลอกๆ ทั้งที่ install ล้มเหลว)
#  - ใส่ -s $DEVICE_IP ทุกคำสั่ง กันปัญหา "more than one device/emulator"
# ===================================================================
set -uo pipefail

step() { echo -e "\033[1;33m$1\033[0m"; }        # เหลือง
ok()   { echo -e "\033[1;32m$1\033[0m"; }        # เขียว
fail() {
    echo -e "\033[1;31m❌ $1\033[0m"
    read -rp "กด Enter เพื่อออก..." _
    exit 1
}

echo -e "\033[1;36m===================================================\033[0m"
echo -e "\033[1;36m   Starting Automatic Setup Process via ADB (Bash)  \033[0m"
echo -e "\033[1;36m===================================================\033[0m"

# ------------------------------------------------------------------
# 0) ตั้งค่าพื้นฐาน — แก้ตรงนี้ให้ตรงกับเครื่อง/แอปของคุณ
# ------------------------------------------------------------------
DEVICE_IP="192.168.100.55:38047"
PACKAGE_NAME="com.example.pcoverlaycontrol"
MAIN_ACTIVITY="${PACKAGE_NAME}/.MainActivity"
ACCESSIBILITY_SERVICE="${PACKAGE_NAME}/.ZoomAccessibilityService"

# บน Ubuntu ไม่มี "Desktop" แบบ OneDrive ของ Windows — ค่าเริ่มต้นคือ ~/Desktop
# (ถ้าไม่มีโฟลเดอร์นี้ ให้สร้างเอง หรือแก้ path ด้านล่างให้ชี้ไปที่โฟลเดอร์ที่เก็บ APK จริง)
DESKTOP_PATH="${HOME}/Desktop"

# ✏️ พิมพ์ชื่อไฟล์ APK ที่ดาวน์โหลด/บิลด์มาตรงนี้ทุกครั้งก่อนรัน (ต้องอยู่ใน $DESKTOP_PATH)
APK_FILENAME="52app-debug.apk"

APK_PATH="${DESKTOP_PATH}/${APK_FILENAME}"

if [ ! -f "$APK_PATH" ]; then
    fail "ไม่พบไฟล์ '$APK_FILENAME' ใน $DESKTOP_PATH กรุณาตรวจสอบว่าชื่อไฟล์ถูกต้องและวางไฟล์ไว้ที่นั่นแล้ว"
fi

echo -e "\033[1;36m📦 กำลังใช้ไฟล์ APK: $APK_PATH\033[0m"
echo ""

# ตรวจสอบว่ามีคำสั่ง adb หรือไม่
if ! command -v adb >/dev/null 2>&1; then
    fail "ไม่พบคำสั่ง 'adb' ในระบบ — ติดตั้งด้วย: sudo apt install android-tools-adb"
fi

# ตรวจสอบการเชื่อมต่ออุปกรณ์
if ! adb devices | grep -q "$DEVICE_IP"; then
    fail "ไม่พบอุปกรณ์ $DEVICE_IP ใน 'adb devices' — กรุณาเชื่อมต่อ Wireless Debugging ก่อน (ลอง: adb connect $DEVICE_IP)"
fi

# ------------------------------------------------------------------
# 1) ถอนติดตั้งแอปเก่า (ไม่ error ถ้ายังไม่เคยติดตั้งมาก่อน)
# ------------------------------------------------------------------
step "[1/11] Uninstalling old application..."
adb -s "$DEVICE_IP" uninstall "$PACKAGE_NAME" >/dev/null 2>&1

# ------------------------------------------------------------------
# 2) ติดตั้ง APK ใหม่
# ------------------------------------------------------------------
step "[2/11] Installing new APK ($APK_FILENAME)..."
install_result=$(adb -s "$DEVICE_IP" install "$APK_PATH" 2>&1)

if ! echo "$install_result" | grep -q "Success"; then
    echo -e "\033[1;31m$install_result\033[0m"
    fail "Install ล้มเหลว หยุดสคริปต์ที่นี่ (ดู error ด้านบน)"
fi
ok "✅ Install สำเร็จ"

echo -e "\033[2m       Waiting for package to register...\033[0m"
sleep 2

# ------------------------------------------------------------------
# 3) ให้สิทธิ์ Overlay (Display over other apps)
# ------------------------------------------------------------------
step "[3/11] Granting System Alert Window permission..."
adb -s "$DEVICE_IP" shell appops set "$PACKAGE_NAME" SYSTEM_ALERT_WINDOW allow

# ------------------------------------------------------------------
# 4) ให้สิทธิ์ Usage Access (GET_USAGE_STATS & Opcode 43)
# ------------------------------------------------------------------
step "[4/11] Granting Usage Access permission (GET_USAGE_STATS / Opcode 43)..."
adb -s "$DEVICE_IP" shell appops set "$PACKAGE_NAME" GET_USAGE_STATS allow
adb -s "$DEVICE_IP" shell appops set "$PACKAGE_NAME" 43 allow

# ------------------------------------------------------------------
# 5) ให้สิทธิ์ Pop-up background (Opcode 10021 สำหรับแท็บเล็ต/แบรนด์จีน)
# ------------------------------------------------------------------
step "[5/11] Granting Background Pop-up permission (Opcode 10021)..."
adb -s "$DEVICE_IP" shell appops set "$PACKAGE_NAME" 10021 allow

# ------------------------------------------------------------------
# 6) ให้สิทธิ์ Runtime Permissions (Camera / Mic / Notifications)
# ------------------------------------------------------------------
step "[6/11] Granting runtime permissions..."
adb -s "$DEVICE_IP" shell pm grant "$PACKAGE_NAME" android.permission.CAMERA
adb -s "$DEVICE_IP" shell pm grant "$PACKAGE_NAME" android.permission.RECORD_AUDIO
adb -s "$DEVICE_IP" shell pm grant "$PACKAGE_NAME" android.permission.POST_NOTIFICATIONS

# ------------------------------------------------------------------
# 7) เปิดสิทธิ์ Accessibility Service
# ------------------------------------------------------------------
step "[7/11] Enabling Accessibility Service..."
adb -s "$DEVICE_IP" shell settings put secure enabled_accessibility_services "$ACCESSIBILITY_SERVICE"
adb -s "$DEVICE_IP" shell settings put secure accessibility_enabled 1

# ------------------------------------------------------------------
# 8) ยกเว้นโหมดประหยัดแบตเตอรี่ (Battery Optimization Whitelist)
# ------------------------------------------------------------------
step "[8/11] Adding app to Device Idle Whitelist..."
adb -s "$DEVICE_IP" shell dumpsys deviceidle whitelist "+$PACKAGE_NAME"

# ------------------------------------------------------------------
# 9) ตรวจสอบสิทธิ์ Accessibility Service
# ------------------------------------------------------------------
step "[9/11] Verifying Accessibility Services state..."
acc_result=$(adb -s "$DEVICE_IP" shell settings get secure enabled_accessibility_services)
echo "$acc_result"

if ! echo "$acc_result" | grep -q "$ACCESSIBILITY_SERVICE"; then
    echo -e "\033[1;33m⚠️  คำเตือน: ค่า Accessibility Service ที่ตั้งไว้อาจไม่ตรงกับที่คาดไว้\033[0m"
fi

# ------------------------------------------------------------------
# 10) Force-stop แอปเพื่อล้าง Process ค้าง
# ------------------------------------------------------------------
step "[10/11] Force-stopping app before fresh start..."
adb -s "$DEVICE_IP" shell am force-stop "$PACKAGE_NAME"

# ------------------------------------------------------------------
# 11) เปิดแอปพลิเคชัน
# ------------------------------------------------------------------
step "[11/11] Starting MainActivity..."
start_result=$(adb -s "$DEVICE_IP" shell am start -n "$MAIN_ACTIVITY" 2>&1)
echo "$start_result"

if echo "$start_result" | grep -q "Error"; then
    fail "เปิดแอปไม่สำเร็จ — เช็คว่าแพ็กเกจ/ชื่อ Activity ถูกต้องหรือไม่"
fi

echo -e "\033[1;32m===================================================\033[0m"
echo -e "\033[1;32m   Setup completed successfully!                   \033[0m"
echo -e "\033[1;32m===================================================\033[0m"

read -rp "Press Enter to exit..." _
