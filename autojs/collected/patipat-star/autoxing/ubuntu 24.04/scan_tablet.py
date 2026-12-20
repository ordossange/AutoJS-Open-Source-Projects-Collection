#!/usr/bin/env python3
import socket
import requests

ROBOT_IP = "192.168.100.55"

# พอร์ตมาตรฐานที่แท็บเล็ต AutoXing / Android Robot ใช้เล่นเสียง
PORTS_TO_SCAN = [8080, 8081, 8088, 8090, 8888, 9090, 9091, 19999, 20000]

print(f"[SCAN] กำลังตรวจสอบพอร์ตบริการเสียงบนแท็บเล็ต AutoXing ({ROBOT_IP})...")

open_ports = []
for port in PORTS_TO_SCAN:
    sock = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    sock.settimeout(1.0)
    result = sock.connect_ex((ROBOT_IP, port))
    if result == 0:
        open_ports.append(port)
        print(f"  [+] พบพอร์ตเปิดอยู่: {port}")
    sock.close()

print("\n================ สรุปการสแกน ================")
if open_ports:
    print(f"พอร์ตที่เปิดใช้งานบนแท็บเล็ต: {open_ports}")
    print("กำลังตรวจสอบ API สำหรับสั่งเล่นเสียง...")
    for port in open_ports:
        for path in ["/api/v1/tts", "/api/v1/audio/play", "/play_audio", "/tts", "/audio"]:
            try:
                res = requests.get(f"http://{ROBOT_IP}:{port}{path}", timeout=2)
                print(f" -> http://{ROBOT_IP}:{port}{path} (Status: {res.status_code})")
            except Exception:
                pass
else:
    print("ไม่พบพอร์ตอื่นๆ เปิดใช้งาน")
print("============================================")
