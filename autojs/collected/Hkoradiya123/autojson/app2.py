import json
import os
from pathlib import Path
from flask import Flask, jsonify, render_template_string
import requests

API_URL = "https://golive.qspiders.com/api/student/batches-view?page=0&closed=false&"
OUTPUT_PATH = Path("attendance.json")

app = Flask(__name__)

# -----------------------------
# HTML (refined UI)
# -----------------------------
HTML_TEMPLATE = """<!doctype html>
<html lang=\"en\">
<head>
    <meta charset=\"utf-8\" />
    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />
    <title>QSpiders Attendance</title>
    <style>
        :root {
            --bg: linear-gradient(135deg, #0f172a 0%, #1e293b 50%, #0b1224 100%);
            --card: #0b1224cc;
            --accent: #34d399;
            --accent-2: #8b5cf6;
            --text: #e2e8f0;
            --muted: #94a3b8;
            --border: #1f2937;
        }
        * { box-sizing: border-box; }
        body {
            margin: 0;
            min-height: 100vh;
            font-family: "Inter", "Segoe UI", system-ui, -apple-system, sans-serif;
            background: var(--bg);
            color: var(--text);
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 32px;
        }
        .card {
            width: min(960px, 100%);
            background: var(--card);
            border: 1px solid var(--border);
            border-radius: 18px;
            padding: 26px 26px 30px;
            box-shadow: 0 20px 80px #00000050, inset 0 1px 0 #ffffff0d;
            backdrop-filter: blur(6px);
        }
        h1 { margin: 0 0 6px; font-size: 28px; letter-spacing: 0.2px; }
        .sub { margin: 0 0 16px; color: var(--muted); }
        .toolbar { display: flex; gap: 12px; align-items: center; flex-wrap: wrap; }
        button {
            background: linear-gradient(120deg, var(--accent), var(--accent-2));
            border: none;
            padding: 11px 16px;
            border-radius: 12px;
            font-weight: 600;
            letter-spacing: 0.2px;
            cursor: pointer;
            color: #0b1224;
            box-shadow: 0 10px 30px #00000055;
            transition: transform 0.1s ease, box-shadow 0.15s ease, filter 0.15s ease;
        }
        button:hover { transform: translateY(-1px); filter: brightness(1.05); }
        button:active { transform: translateY(0); box-shadow: 0 6px 18px #00000066; }
        button:disabled { opacity: 0.6; cursor: not-allowed; filter: grayscale(0.2); box-shadow: none; }
        .loader { display: none; align-items: center; gap: 10px; color: var(--muted); font-size: 14px; }
        .dot { width: 8px; height: 8px; border-radius: 50%; background: var(--accent); animation: pulse 0.9s ease-in-out infinite; }
        .dot:nth-child(2) { animation-delay: 0.15s; background: var(--accent-2); }
        .dot:nth-child(3) { animation-delay: 0.3s; }
        @keyframes pulse { 0%,100%{ transform: translateY(0); opacity: 0.5;} 50%{ transform: translateY(-4px); opacity: 1;}}
        .error { color: #fca5a5; margin-top: 10px; }
        .muted { color: var(--muted); }
        .results { margin-top: 18px; border: 1px solid var(--border); border-radius: 14px; overflow: hidden; background: #0f172a; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px 14px; text-align: left; }
        th { background: #111827; color: var(--muted); font-weight: 600; font-size: 13px; }
        tr:not(:last-child) td { border-bottom: 1px solid var(--border); }
        .badge { display: inline-flex; padding: 4px 8px; border-radius: 999px; font-size: 12px; font-weight: 600; }
        .bg-good { background: #34d39922; color: #34d399; }
        .bg-warn { background: #f59e0b22; color: #fbbf24; }
        .dates { font-size: 12px; color: var(--muted); margin-top: 6px; line-height: 1.4; display: flex; flex-direction: column; gap: 6px; }
        .chip-row { display: flex; flex-wrap: wrap; gap: 6px; }
        .chip { padding: 6px 10px; border-radius: 999px; background: #111827; border: 1px solid var(--border); color: var(--text); font-size: 12px; }
    </style>
</head>
<body>
    <div class=\"card\">
        <h1>Attendance Summary</h1>
        <p class=\"sub\">Fetch using server token (QSP_TOKEN) and view batch attendance.</p>
        <div class=\"toolbar\">
            <button id=\"fetch\" type=\"button\" onclick=\"load()\">Fetch Attendance</button>
            <div id=\"loader\" class=\"loader\" aria-live=\"polite\">
                <div class=\"dot\"></div><div class=\"dot\"></div><div class=\"dot\"></div>
                <span>Fetching...</span>
            </div>
        </div>
        <div id=\"error\" class=\"error\"></div>
        <div id=\"out\"></div>
    </div>

    <script>
        const btn = document.getElementById('fetch');
        const out = document.getElementById('out');
        const errBox = document.getElementById('error');
        const loader = document.getElementById('loader');

        function toChips(arr) {
            if (!arr || !arr.length) return '<span class="muted">—</span>';
            return `<div class="chip-row">${arr.map(x => `<span class="chip">${x}</span>`).join('')}</div>`;
        }

        function renderSummary(summary) {
            if (!summary || !summary.length) {
                out.innerHTML = '<p class="muted">No data returned.</p>';
                return;
            }
            const rows = summary.map(s => {
                const rate = s.total ? Math.round((s.present / s.total) * 100) : 0;
                const badge = rate >= 75 ? 'bg-good' : 'bg-warn';
                return `
                    <tr>
                        <td>${s.subject}</td>
                        <td>${s.present}</td>
                        <td>${s.absent}</td>
                        <td>${s.total}</td>
                        <td><span class="badge ${badge}">${rate}%</span></td>
                    </tr>
                    <tr>
                        <td colspan="5">
                            <div class="dates">
                                <div><strong>Present:</strong> ${toChips(s.present_dates)}</div>
                                <div><strong>Absent:</strong> ${toChips(s.absent_dates)}</div>
                            </div>
                        </td>
                    </tr>
                `;
            }).join('');
            out.innerHTML = `
                <div class="results">
                    <table>
                        <thead><tr><th>Subject</th><th>P</th><th>A</th><th>T</th><th>%</th></tr></thead>
                        <tbody>${rows}</tbody>
                    </table>
                </div>
            `;
        }

        async function load() {
            errBox.textContent = '';
            out.innerHTML = '';
            btn.disabled = true;
            loader.style.display = 'inline-flex';
            try {
                const r = await fetch('/attendance');
                if (!r.ok) {
                    const msg = await r.text();
                    throw new Error(msg || 'Request failed');
                }
                const data = await r.json();
                renderSummary(data.summary || []);
            } catch (e) {
                console.error(e);
                errBox.textContent = e.message || 'Something went wrong';
            } finally {
                btn.disabled = false;
                loader.style.display = 'none';
            }
        }
    </script>
</body>
</html>
"""

# -----------------------------
# API FETCH (TOKEN ONLY)
# -----------------------------
def fetch_attendance():
    token = os.getenv("QSP_TOKEN")
    if not token:
        raise RuntimeError("QSP_TOKEN not set")

    headers = {
        "Authorization": token,
        "Accept": "application/json",
    }

    res = requests.get(API_URL, headers=headers, timeout=15)

    if res.status_code == 401:
        raise RuntimeError("Token expired")
    if res.status_code != 200:
        raise RuntimeError(f"API failed {res.status_code}")

    return res.json()


# -----------------------------
# BUILD SUMMARY
# -----------------------------
def build_summary(data):
    summary = []
    for batch in data.get("studentbatches", []):
        subject = batch.get("subject", {})
        name = subject.get("displayname") or subject.get("name") or "Unknown"

        present = []
        absent = []

        for a in batch.get("attendances", []):
            status = a.get("status")
            date_raw = a.get("date") or ""
            date = str(date_raw).strip()
            if not date:
                continue
            if status == 2:
                present.append(date)
            else:
                absent.append(date)

        summary.append({
            "subject": name,
            "present": len(present),
            "absent": len(absent),
            "total": len(batch.get("attendances", [])),
            "present_dates": present,
            "absent_dates": absent,
        })

    return summary


# -----------------------------
# ROUTES
# -----------------------------
@app.route("/")
def home():
    return render_template_string(HTML_TEMPLATE)

@app.route("/attendance")
def attendance():
    data = fetch_attendance()
    summary = build_summary(data)
    output = {"summary": summary}
    OUTPUT_PATH.write_text(json.dumps(output, indent=2), encoding="utf-8")
    return jsonify(output)

@app.route("/healthz")
def health():
    return jsonify({"status": "ok"})


# -----------------------------
# RUN
# -----------------------------
if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)

