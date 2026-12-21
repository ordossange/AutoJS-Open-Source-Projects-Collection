#!/usr/bin/env python3
"""
mitmproxy script — captures GCash Pera Outlet API traffic.

Usage:
  mitmdump -s backend/scripts/capture-pera-outlet-traffic.py --listen-host 0.0.0.0 --listen-port 8080

On the GeeLark cloud phone:
  1. Wi-Fi settings → long-press network → Modify → Advanced → Manual proxy
  2. Host: <Mac IP>  (run `ipconfig getifaddr en0`)
  3. Port: 8080
  4. Open http://mitm.it in browser → install CA cert → trust it
  5. Launch GCash Pera Outlet, perform Cash In flow

Output: /tmp/pera_outlet_capture.log
"""

import json
import datetime
from mitmproxy import http

LOG_FILE = "/tmp/pera_outlet_capture.log"

# Exclude noisy third-party SDKs
SKIP_HOSTS = {
    "app-measurement.com",
    "firebaselogging-pa.googleapis.com",
    "firebaseinstallations.googleapis.com",
    "firebase.googleapis.com",
    "crashlyticsreports-pa.googleapis.com",
    "www.google-analytics.com",
    "play.googleapis.com",
}


def _log(msg: str):
    ts = datetime.datetime.now().isoformat(timespec="seconds")
    line = f"[{ts}] {msg}"
    print(line)
    with open(LOG_FILE, "a") as f:
        f.write(line + "\n")


def request(flow: http.HTTPFlow):
    host = flow.request.pretty_host
    if any(host.endswith(h) for h in SKIP_HOSTS):
        return

    hdrs = dict(flow.request.headers)
    body = flow.request.text or ""
    try:
        body_fmt = json.dumps(json.loads(body), indent=2)
    except Exception:
        body_fmt = body or "(no body)"

    _log("=" * 70)
    _log(f"REQUEST  {flow.request.method} {flow.request.pretty_url}")
    for k, v in hdrs.items():
        _log(f"  {k}: {v}")
    _log(f"BODY:\n{body_fmt}")


def response(flow: http.HTTPFlow):
    host = flow.request.pretty_host
    if any(host.endswith(h) for h in SKIP_HOSTS):
        return

    body = flow.response.text or ""
    try:
        body_fmt = json.dumps(json.loads(body), indent=2)
    except Exception:
        body_fmt = body[:1000] or "(no body)"

    _log(f"RESPONSE {flow.response.status_code}")
    _log(f"BODY:\n{body_fmt}")
    _log("=" * 70)
