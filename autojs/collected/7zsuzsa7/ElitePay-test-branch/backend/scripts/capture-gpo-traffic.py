#!/usr/bin/env python3
"""
mitmproxy script — captures GPO API traffic for reverse-engineering the
API-Signature algorithm.

Usage:
  mitmdump -s backend/scripts/capture-gpo-traffic.py --listen-host 0.0.0.0 --listen-port 8080

Then on the Android device / GeeLark cloud phone:
  1. Go to Wi-Fi settings → long-press your network → Modify → Advanced → Manual proxy
  2. Host: <Mac IP>  (run `ipconfig getifaddr en0` to find it)
  3. Port: 8080
  4. Open browser and go to http://mitm.it — install the CA certificate
  5. Launch the GPO app and perform a login

Press Ctrl-C when done. This script writes captures to /tmp/gpo_capture.log
"""

import json
import datetime
from mitmproxy import http

GPO_HOSTS = {
    "mobapigw.ecpayretailstores.com",
    "ecpayretailstores.com",
}

LOG_FILE = "/tmp/gpo_capture.log"


def _log(msg: str):
    ts = datetime.datetime.now().isoformat(timespec="seconds")
    line = f"[{ts}] {msg}"
    print(line)
    with open(LOG_FILE, "a") as f:
        f.write(line + "\n")


def request(flow: http.HTTPFlow):
    host = flow.request.pretty_host
    if not any(host.endswith(h) for h in GPO_HOSTS):
        return

    hdrs = dict(flow.request.headers)
    body = flow.request.text or ""
    try:
        body_json = json.loads(body)
        body_fmt = json.dumps(body_json, indent=2)
    except Exception:
        body_fmt = body or "(no body)"

    _log("=" * 70)
    _log(f"REQUEST  {flow.request.method} {flow.request.pretty_url}")
    for k, v in hdrs.items():
        _log(f"  {k}: {v}")
    _log(f"BODY:\n{body_fmt}")


def response(flow: http.HTTPFlow):
    host = flow.request.pretty_host
    if not any(host.endswith(h) for h in GPO_HOSTS):
        return

    body = flow.response.text or ""
    try:
        body_json = json.loads(body)
        body_fmt = json.dumps(body_json, indent=2)
    except Exception:
        body_fmt = body[:500] or "(no body)"

    _log(f"RESPONSE {flow.response.status_code}")
    _log(f"BODY:\n{body_fmt}")
    _log("=" * 70)
