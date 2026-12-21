import json
import os
from pathlib import Path
from flask import Flask, jsonify, request, render_template_string
from playwright.sync_api import sync_playwright

API_URL = "https://golive.qspiders.com/api/student/batches-view?page=0&closed=false&"
OUTPUT_PATH = Path("attendance.json")

HTML_TEMPLATE = """<!doctype html>
<html lang=\"en\">
<head>
    <meta charset=\"utf-8\" />
    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />
    <title>AutoJSON Attendance</title>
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
        .shell {
            width: min(960px, 100%);
            background: var(--card);
            border: 1px solid var(--border);
            border-radius: 18px;
            padding: 28px 28px 32px;
            box-shadow: 0 20px 80px #00000050, inset 0 1px 0 #ffffff0d;
            backdrop-filter: blur(6px);
        }
        h1 {
            margin: 0 0 6px;
            font-size: 28px;
            letter-spacing: 0.2px;
        }
        .sub {
            color: var(--muted);
            margin: 0 0 24px;
        }
        form {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
            gap: 16px;
            margin-bottom: 18px;
            align-items: end;
        }
        label { display: block; margin-bottom: 6px; color: var(--muted); font-size: 13px; }
        input {
            width: 100%;
            padding: 12px 14px;
            border-radius: 10px;
            border: 1px solid var(--border);
            background: #0f172a;
            color: var(--text);
            outline: none;
            transition: border 0.15s ease, box-shadow 0.15s ease;
        }
        input:focus { border-color: var(--accent); box-shadow: 0 0 0 3px #34d39933; }
        button {
            height: 44px;
            padding: 0 16px;
            border-radius: 12px;
            border: none;
            cursor: pointer;
            font-weight: 600;
            letter-spacing: 0.2px;
            color: #0b1224;
            background: linear-gradient(120deg, var(--accent), var(--accent-2));
            box-shadow: 0 10px 30px #00000055;
            transition: transform 0.1s ease, box-shadow 0.15s ease, filter 0.15s ease;
        }
        button:hover { transform: translateY(-1px); filter: brightness(1.05); }
        button:active { transform: translateY(0); box-shadow: 0 6px 18px #00000066; }
        button:disabled {
            opacity: 0.6;
            cursor: not-allowed;
            filter: grayscale(0.2);
            box-shadow: none;
            transform: none;
        }
        .pill {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            background: #111827;
            border: 1px solid var(--border);
            color: var(--muted);
            padding: 8px 12px;
            border-radius: 12px;
            font-size: 13px;
            margin-bottom: 12px;
        }
        .results {
            margin-top: 18px;
            border: 1px solid var(--border);
            border-radius: 14px;
            overflow: hidden;
            background: #0f172a;
        }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px 14px; text-align: left; }
        th { background: #111827; color: var(--muted); font-weight: 600; font-size: 13px; }
        tr:not(:last-child) td { border-bottom: 1px solid var(--border); }
        .badge { display: inline-flex; padding: 4px 8px; border-radius: 999px; font-size: 12px; font-weight: 600; }
        .bg-good { background: #34d39922; color: #34d399; }
        .bg-warn { background: #f59e0b22; color: #fbbf24; }
        .muted { color: var(--muted); }
        .error { color: #fca5a5; margin-top: 10px; }
        .small { font-size: 12px; }
        .dates { font-size: 12px; color: var(--muted); margin-top: 6px; line-height: 1.4; display: flex; flex-direction: column; gap: 6px; }
        .chip-row { display: flex; flex-wrap: wrap; gap: 6px; }
        .chip { padding: 6px 10px; border-radius: 999px; background: #111827; border: 1px solid var(--border); color: var(--text); font-size: 12px; }
        .loader { display: none; align-items: center; gap: 10px; color: var(--muted); margin-top: 12px; font-size: 14px; }
        .dot { width: 8px; height: 8px; border-radius: 50%; background: var(--accent); animation: pulse 0.9s ease-in-out infinite; }
        .dot:nth-child(2) { animation-delay: 0.15s; background: var(--accent-2); }
        .dot:nth-child(3) { animation-delay: 0.3s; }
        @keyframes pulse { 0%, 100% { transform: translateY(0); opacity: 0.5; } 50% { transform: translateY(-4px); opacity: 1; } }
    </style>
</head>
<body>
    <div class=\"shell\">
        <div class=\"pill\">QSpiders Attendance · Playwright + Flask</div>
        <h1>Attendance Fetcher</h1>
        <p class=\"sub\">Enter your credentials, fetch batches, and see attendance summaries inline.</p>

        <form id=\"form\">
            <div>
                <label for=\"email\">Email</label>
                <input id=\"email\" name=\"email\" type=\"email\" autocomplete=\"username\" required />
            </div>
            <div>
                <label for=\"password\">Password</label>
                <input id=\"password\" name=\"password\" type=\"password\" autocomplete=\"current-password\" required />
            </div>
            <div>
                <button type=\"submit\" id=\"submit\">Fetch Attendance</button>
            </div>
        </form>

        <div class=\"muted small\">Or leave fields empty to use server-side env vars (QSP_EMAIL, QSP_PASSWORD).</div>
        <div id=\"error\" class=\"error\"></div>
        <div id=\"loader\" class=\"loader\" aria-live=\"polite\">
            <div class=\"dot\"></div><div class=\"dot\"></div><div class=\"dot\"></div>
            <span>Fetching attendance...</span>
        </div>
        <div id=\"results\"></div>
    </div>

    <script>
        const form = document.getElementById('form');
        const results = document.getElementById('results');
        const errorBox = document.getElementById('error');
        const submitBtn = document.getElementById('submit');
        const loader = document.getElementById('loader');

        function toChips(arr) {
            if (!arr || !arr.length) return '<span class="muted">—</span>';
            return `<div class="chip-row">${arr.map(x => `<span class="chip">${x}</span>`).join('')}</div>`;
        }

        function renderSummary(summary) {
            if (!summary || !summary.length) {
                results.innerHTML = '<p class="muted">No data returned.</p>';
                return;
            }
            const rows = summary.map(item => {
                const ratio = item.total ? Math.round((item.present / item.total) * 100) : 0;
                const badgeClass = ratio >= 75 ? 'bg-good' : 'bg-warn';
                return `
                    <tr>
                        <td>${item.subject || '(unknown)'}</td>
                        <td>${item.present}</td>
                        <td>${item.absent}</td>
                        <td>${item.total}</td>
                        <td><span class="badge ${badgeClass}">${ratio}%</span></td>
                    </tr>
                    <tr>
                        <td colspan="5">
                            <div class="dates">
                                <div><strong>Present:</strong> ${toChips(item.present_dates)}</div>
                                <div><strong>Absent:</strong> ${toChips(item.absent_dates)}</div>
                            </div>
                        </td>
                    </tr>
                `;
            }).join('');
            results.innerHTML = `
                <div class="results">
                    <table>
                        <thead>
                            <tr><th>Subject</th><th>Present</th><th>Absent</th><th>Total</th><th>Rate</th></tr>
                        </thead>
                        <tbody>${rows}</tbody>
                    </table>
                </div>
            `;
        }

        form.addEventListener('submit', async (e) => {
            e.preventDefault();
            errorBox.textContent = '';
            results.innerHTML = '';
            submitBtn.disabled = true;
            submitBtn.textContent = 'Fetching...';
            loader.style.display = 'inline-flex';
            const email = document.getElementById('email').value.trim();
            const password = document.getElementById('password').value.trim();
            try {
                const res = await fetch('/attendance', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ email, password })
                });
                if (!res.ok) {
                    const msg = await res.text();
                    throw new Error(msg || 'Request failed');
                }
                const data = await res.json();
                renderSummary(data.summary || []);
            } catch (err) {
                console.error(err);
                errorBox.textContent = err.message || 'Something went wrong';
            } finally {
                submitBtn.disabled = false;
                submitBtn.textContent = 'Fetch Attendance';
                loader.style.display = 'none';
            }
        });
    </script>
</body>
</html>"""

app = Flask(__name__)


def fetch_attendance(email: str, password: str):
    with sync_playwright() as p:
        browser = p.chromium.launch(headless=True, args=["--no-sandbox"])
        context = browser.new_context()
        page = context.new_page()

        page.goto("https://student.qspiders.com/login")
        page.wait_for_selector('input[name="email"]')
        page.fill('input[name="email"]', email)
        page.press('input[name="email"]', 'Tab')
        page.type('input[name="password"]', password, delay=50)
        page.locator("button", has_text="Login").click()
        page.wait_for_url("**/", timeout=5000)
        page.wait_for_timeout(2000)

        token = page.evaluate("""
            () => {
                return localStorage.getItem("token");
            }
        """)
        if not token:
            cookies = context.cookies()
            for cookie in cookies:
                if cookie['name'] in ['user', 'commonuser', 'token', 'auth']:
                    token = cookie['value']
                    break
            if not token:
                browser.close()
                raise RuntimeError("Token not found")

        response = context.request.get(
            API_URL,
            headers={
                "Authorization": token,
                "Accept": "application/json",
            },
        )
        if response.status != 200:
            browser.close()
            raise RuntimeError(f"API status {response.status}")

        data = response.json()
        browser.close()
        return data


def build_summary(data):
    summary = []
    for batch in data.get("studentbatches", []):
        subject = batch.get("subject", {})
        subject_name = subject.get("displayname") or subject.get("name") or "(unknown subject)"
        attendances = batch.get("attendances", [])
        present_dates = []
        absent_dates = []
        for att in attendances:
            status = att.get("status")
            date_raw = att.get("date") or ""
            date = str(date_raw).strip()
            if not date:
                continue
            if status == 2:
                present_dates.append(date)
            else:
                absent_dates.append(date)
        summary.append({
            "subject": subject_name,
            "present": len(present_dates),
            "absent": len(absent_dates),
            "total": len(attendances),
            "present_dates": present_dates,
            "absent_dates": absent_dates,
        })
    return summary


@app.route("/attendance", methods=["GET", "POST"])
def attendance():
    payload = request.get_json(silent=True) or {}
    email = payload.get("email") or request.args.get("email") or os.getenv("QSP_EMAIL")
    password = payload.get("password") or request.args.get("password") or os.getenv("QSP_PASSWORD")

    if not email or not password:
        return jsonify({"error": "email and password are required (body or query)"}), 400

    data = fetch_attendance(email, password)
    summary = build_summary(data)
    output = {**data, "summary": summary}
    OUTPUT_PATH.write_text(json.dumps(output, indent=2), encoding="utf-8")
    return jsonify(output)


@app.route("/healthz", methods=["GET"])
def health():
    return jsonify({"status": "ok", "message": "use /attendance"})


@app.route("/", methods=["GET"])
def home():
    return render_template_string(HTML_TEMPLATE)


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=False)
