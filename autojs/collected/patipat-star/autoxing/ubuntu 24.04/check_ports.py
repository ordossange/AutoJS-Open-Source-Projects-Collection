#!/usr/bin/env python3
import socket

ROBOT_IP = "192.168.100.55"
# พอร์ตยอดนิยมสำหรับ Camera Stream / Video Feed
PORTS_TO_CHECK = {
    8080: "ROS Web Video Server / Stream",
    8090: "AutoXing API / WebSocket",
    8554: "RTSP Stream (Video)",
    554:  "RTSP Stream (Default)",
    8081: "MJPEG Stream",
    8000: "Web Service"
}

print(f"กำลังสแกนพอร์ตกล้องของ AutoXing ({ROBOT_IP})...\n")

open_ports = []
for port, service in PORTS_TO_CHECK.items():
    s = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    s.settimeout(1.5)
    result = s.connect_ex((ROBOT_IP, port))
    if result == 0:
        print(f"[OPEN]  Port {port} ({service}) -> พร้อมใช้งาน!")
        open_ports.append(port)
    else:
        print(f"[CLOSED] Port {port} ({service})")
    s.close()

print("\n-------------------------------------------")
if open_ports:
    print(f"พอร์ตที่เปิดอยู่: {open_ports}")
else:
    print("ไม่พบพอร์ตวิดีโอมาตรฐานที่เปิดอยู่")
