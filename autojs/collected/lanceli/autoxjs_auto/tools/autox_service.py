#!/usr/bin/env python3
import json
import os
import subprocess
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.parse import parse_qs, urlparse, unquote


HOST = os.environ.get("AUTOX_SERVICE_HOST", "127.0.0.1")
PORT = int(os.environ.get("AUTOX_SERVICE_PORT", "9317"))


def run_cmd(args):
    return subprocess.run(args, capture_output=True, text=True)


def list_online_devices():
    res = run_cmd(["adb", "devices"])
    devices = []
    if res.returncode != 0:
        return devices, res.stderr.strip() or res.stdout.strip()
    for line in res.stdout.splitlines()[1:]:
        line = line.strip()
        if not line:
            continue
        parts = line.split()
        if len(parts) >= 2 and parts[1] == "device":
            devices.append(parts[0])
    return devices, ""


def choose_device():
    devices, err = list_online_devices()
    if err:
        return None, err
    if not devices:
        return None, "no online adb devices"
    return devices[0], ""


def open_wework(device_id):
    res = run_cmd(
        [
            "adb",
            "-s",
            device_id,
            "shell",
            "monkey",
            "-p",
            "com.tencent.wework",
            "-c",
            "android.intent.category.LAUNCHER",
            "1",
        ]
    )
    return res.returncode == 0, (res.stdout + res.stderr).strip()


def normalize_path(path_raw):
    if not path_raw:
        return ""
    path_raw = unquote(path_raw)
    if path_raw.startswith("file://"):
        return path_raw[7:]
    return path_raw


def run_temp_script(device_id, local_path):
    if not os.path.exists(local_path):
        return False, f"script not found: {local_path}"

    remote_path = f"/data/local/tmp/{os.path.basename(local_path)}"
    push = run_cmd(["adb", "-s", device_id, "push", local_path, remote_path])
    if push.returncode != 0:
        return False, (push.stdout + push.stderr).strip()

    # 这里用 am start 启动企微作为“临时脚本动作”演示。
    # 如后续需要，可替换为 AutoX.js 对应的脚本执行广播/intent。
    ok, out = open_wework(device_id)
    if not ok:
        return False, out

    return True, f"pushed to {remote_path}; action=open_wework; output={out}"


class Handler(BaseHTTPRequestHandler):
    def _json(self, code, data):
        body = json.dumps(data, ensure_ascii=False).encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_GET(self):
        parsed = urlparse(self.path)
        query = parse_qs(parsed.query)

        if parsed.path == "/health":
            self._json(200, {"ok": True, "service": "autox-local-service"})
            return

        if parsed.path == "/devices":
            devices, err = list_online_devices()
            if err:
                self._json(500, {"ok": False, "error": err})
                return
            self._json(200, {"ok": True, "devices": devices})
            return

        if parsed.path == "/exec":
            cmd = (query.get("cmd", [""])[0] or "").strip()
            path_value = (query.get("path", [""])[0] or "").strip()

            device_id, err = choose_device()
            if err:
                self._json(500, {"ok": False, "error": err})
                return

            if cmd in ("open_qywx", "open_wework"):
                ok, out = open_wework(device_id)
                self._json(200 if ok else 500, {"ok": ok, "device": device_id, "output": out})
                return

            if cmd in ("rerun", "run_temp"):
                local_path = normalize_path(path_value)
                ok, out = run_temp_script(device_id, local_path)
                self._json(
                    200 if ok else 500,
                    {"ok": ok, "device": device_id, "path": local_path, "output": out},
                )
                return

            self._json(
                400,
                {
                    "ok": False,
                    "error": "unsupported cmd",
                    "supported_cmds": ["open_qywx", "open_wework", "rerun", "run_temp"],
                },
            )
            return

        self._json(404, {"ok": False, "error": "not found"})

    def log_message(self, fmt, *args):
        return


def main():
    run_cmd(["adb", "start-server"])
    server = ThreadingHTTPServer((HOST, PORT), Handler)
    print(f"[autox-service] listening on http://{HOST}:{PORT}")
    server.serve_forever()


if __name__ == "__main__":
    main()
