---
title: autojson
emoji: "🚀"
colorFrom: blue
colorTo: green
sdk: docker
sdk_version: "0.0.0"
app_file: app.py
pinned: false
short_description: "Playwright + Flask API that fetches QSpiders attendance data"
---

# autojson

Fetch attendance data from student.qspiders.com via Playwright and expose it as a JSON API with Flask.

## Prerequisites
- Python 3.10+
- Chrome/Chromium dependencies (Playwright installs browser binaries)

## Setup
```sh
python -m venv venv
venv\Scripts\activate  # on Windows
pip install --upgrade pip
pip install -r requirements.txt
python -m playwright install chromium
```

## Configuration
Set credentials via environment variables (or copy `.env.example` to `.env` for local use):
- `QSP_EMAIL`
- `QSP_PASSWORD`

## Run locally
```sh
set QSP_EMAIL=you@example.com
set QSP_PASSWORD=your_password
venv\Scripts\activate
python app.py
# or with gunicorn
# gunicorn app:app --bind 0.0.0.0:8000
```
Visit http://localhost:5000/attendance

## Web UI

- Root path `/` serves a lightweight UI to enter email/password and view attendance summaries (chips for dates, live loader on fetch).
- `/attendance` remains the JSON API for direct calls.
- `/healthz` returns a simple JSON status for probes.

## API
- `GET /attendance?email=...&password=...`
- `POST /attendance` with JSON `{ "email": "...", "password": "..." }`
Writes `attendance.json` with the response plus a summary.

## Deploy to Render
Render uses the provided `render.yaml` blueprint.
- Build command: `pip install --upgrade pip && pip install -r requirements.txt && python -m playwright install chromium`
- Start command: `gunicorn app:app --bind 0.0.0.0:$PORT`
- Set environment vars `QSP_EMAIL`, `QSP_PASSWORD` in the Render dashboard.

## Docker

Build the image (from repo root):
```sh
docker build -t autojson .
```

Run the container:
```sh
docker run -p 8000:8000 -e QSP_EMAIL=you@example.com -e QSP_PASSWORD=your_password autojson
# then visit http://localhost:8000/attendance
```

Notes:
- The image installs Playwright Chromium (`PLAYWRIGHT_BROWSERS_PATH=/ms-playwright`).
- `gunicorn` serves the app on port 8000; change `-p` if you prefer another host port.

## Hugging Face Spaces (Docker)

1. In Hugging Face, create a new Space with **Docker** runtime.
2. Push these files: `app.py`, `requirements.txt`, `Dockerfile`, `.dockerignore`, `render.yaml`, `README.md` (and any others you need).
3. In the Space **Secrets** tab, add:
	- `QSP_EMAIL`
	- `QSP_PASSWORD`
4. Space build uses the Dockerfile; it installs Playwright Chromium with deps and runs gunicorn bound to `$PORT`.
5. Once the build finishes, the app will be available at `https://<space>.hf.space/attendance`.

Notes:
- Chromium runs with `--no-sandbox` for container compatibility.
- If you change the gunicorn port, update `EXPOSE` and the `PORT` env in the Dockerfile.

## Notes
- Playwright runs headless Chromium; keep credentials secure.
- If browser install fails on Render, retry deploy; the command installs only the Chromium binary (no sudo needed).
