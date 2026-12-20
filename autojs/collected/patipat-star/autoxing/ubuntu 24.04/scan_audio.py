#!/usr/bin/env python3
import json
import requests

ROBOT_IP = "192.168.100.55"
API_PORT = 8090

def scan_audio_endpoints():
    print(f"[SCAN] กำลังสแกนหา Audio Services จาก http://{ROBOT_IP}:{API_PORT} ...")

    # ดึงรายการ API ทั้งหมดจาก Django Debug Page
    try:
        res = requests.get(f"http://{ROBOT_IP}:{API_PORT}/non_existent_path", timeout=3)
        content = res.text
    except Exception as e:
        print(f"[ERR] ไม่สามารถเชื่อมต่อหุ่นยนต์ได้: {e}")
        return

    # ค้นหาคำที่เกี่ยวข้องกับ Audio/Sound/TTS/Speaker ในรายการ Endpoint
    keywords = ["audio", "sound", "speaker", "tts", "play", "say", "voice"]
    found_urls = []

    for line in content.split('\n'):
        line_clean = line.strip()
        if any(kw in line_clean.lower() for kw in keywords):
            # ดึงเฉพาะบรรทัดที่เป็น path
            if "services/" in line_clean or "api/" in line_clean:
                found_urls.append(line_clean)

    print("\n================ รายการ Audio Endpoint ที่พบ ================")
    if found_urls:
        for url in set(found_urls):
            print("->", url)
    else:
        print("ไม่พบ Endpoint ที่เกี่ยวกับเสียงในระบบ HTTP")
    print("============================================================")

if __name__ == "__main__":
    scan_audio_endpoints()
