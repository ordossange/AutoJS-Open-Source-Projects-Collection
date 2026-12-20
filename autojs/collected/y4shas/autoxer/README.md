# autoxer

A self-hosted, web-based print queue system. Users scan a QR code to access the web UI, upload a PDF, and track their print job in real time — all from their phone or browser.

## Features

- **PDF upload & preview** — upload a PDF, preview it, and configure print settings before submitting
- **Real-time queue tracking** — live WebSocket updates show queue position and estimated pages ahead
- **Print options** — colour / greyscale and single-sided / double-sided (back-to-back) support
- **Job cancellation** — cancel a queued job before it starts printing
- **QR code access** — the server generates a QR code and a public URL via [ngrok](https://ngrok.com/) so anyone on the same network (or remotely) can reach the UI without any configuration
- **Admin panel** — a separate WebSocket-powered admin view to monitor and cancel any job in the queue

---

## Architecture

```
autoxer/
├── printer-backend/      # Python aiohttp server
│   ├── server.py         # Main server, routes, WebSocket handlers, print loop
│   ├── idqueue.py        # Ordered ID queue
│   ├── lpr.py            # Wrapper around the system `lp` / `lpstat` commands
│   └── requirements.txt  # Python dependencies
│
└── printer-web-ui/       # React + Vite frontend
    ├── src/
    │   ├── Upload.jsx    # File picker & print-option form
    │   ├── Preview.jsx   # PDF preview before submission
    │   ├── edit.jsx      # PDF editing / page selection
    │   ├── checkout.jsx  # Order summary / confirmation
    │   ├── status.jsx    # Live queue status page
    │   ├── queue.jsx     # Display queue (lobby screen)
    │   ├── admin.jsx     # Admin management panel
    │   └── ...
    ├── package.json
    └── vite.config.js
```

---

## Prerequisites

| Requirement | Notes |
|---|---|
| **Python ≥ 3.10** | Backend runtime |
| **Node.js ≥ 18** | Frontend build |
| **CUPS / `lp`** | Must be installed and configured on the host machine |
| **ngrok account** | Free tier works; you need an auth token |

---

## Setup

### 1. Configure ngrok

Set your ngrok auth token as an environment variable:

```bash
export NGROK_API_KEY=<your_ngrok_auth_token>
```

### 2. Build the frontend

```bash
cd printer-web-ui
npm install
npm run build
```

This produces a `dist/` folder that the backend serves as static files.

### 3. Copy the build to the backend

```bash
# From the repo root
cp -r printer-web-ui/dist printer-backend/dist
```

### 4. Install Python dependencies

```bash
cd printer-backend
pip install -r requirements.txt
```

### 5. Start the server

```bash
python server.py
```

The server starts on `0.0.0.0:1337`. A public ngrok URL is printed to the console and is also accessible via:

- **URL:** `GET /scan`
- **QR code:** `GET /scan/qr`

---

## API Reference

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/` | Serves the React web UI |
| `POST` | `/upload?name=&pages=&colour=&b2b=` | Upload a PDF to the print queue |
| `GET` | `/ws` | WebSocket — user job status & cancellation |
| `GET` | `/ws/display` | WebSocket — queue display (lobby screen) |
| `GET` | `/ws/admin` | WebSocket — admin queue management |
| `GET` | `/scan` | Returns the public ngrok URL as plain text |
| `GET` | `/scan/qr` | Returns a QR code PNG for the public URL |

### WebSocket Events (`/ws`)

**Client → Server**

```json
{ "event": "subscribe", "id": "<job-id>" }
{ "event": "cancel",    "id": "<job-id>" }
```

**Server → Client**

```json
{ "status": "configured" }
{ "status": "queued",    "position": 2, "pagesRear": 14 }
{ "status": "printing",  "position": 0, "pagesRear": 5  }
{ "status": "completed" }
{ "status": "cancel_success", "message": "print cancelled" }
```

---

## Development

### Frontend (hot-reload)

```bash
cd printer-web-ui
npm run dev
```

### Backend

```bash
cd printer-backend
python server.py
```

> **Note:** In development, the frontend dev server can be configured to proxy API requests to `localhost:1337`. See [`vite.config.js`](printer-web-ui/vite.config.js).

---

## License

MIT
