# 🚀 Auto-LLM

Automatically expose your local [Ollama](https://ollama.com/) LLM server to the internet via a secure tunnel — and get the public URL delivered straight to your inbox.

---

## ✨ Features

- **Auto-starts Ollama** — launches `ollama serve` bound to `0.0.0.0` for network access.
- **Public tunnel** — creates a [localtunnel](https://github.com/localtunnel/localtunnel) to expose the Ollama API (port 11434) to the internet.
- **IP verification bypass** — uses Playwright to automatically complete localtunnel's IP verification page.
- **Email notification** — sends the live public URL to your Gmail via Nodemailer.
- **Keep-alive** — stays running and logs a heartbeat every 60 seconds.

---

## 📦 Prerequisites

| Requirement | Version |
|---|---|
| [Node.js](https://nodejs.org/) | ≥ 18 |
| [Ollama](https://ollama.com/) | Latest |
| Gmail account with [App Password](https://support.google.com/accounts/answer/185833) | — |

---

## 🛠️ Installation

```bash
# Clone the repo
git clone https://github.com/your-username/auto-llm.git
cd auto-llm

# Install dependencies
npm install

# Install Playwright browsers
npx playwright install chromium
```

---

## ⚙️ Configuration

1. Copy the example environment file:

```bash
cp .env.example .env
```

2. Fill in your credentials in `.env`:

```env
# Email Configuration
EMAIL=your-email@gmail.com
APP_PASS=your-gmail-app-password

# Ollama Configuration
OLLAMA_HOST=0.0.0.0
OLLAMA_PORT=11434

# Tunnel Configuration
TUNNEL_PORT=11434
```

| Variable | Description |
|---|---|
| `EMAIL` | Gmail address used to send & receive the public URL |
| `APP_PASS` | Gmail [App Password](https://support.google.com/accounts/answer/185833) (not your regular password) |
| `OLLAMA_HOST` | Host Ollama binds to (`0.0.0.0` for all interfaces) |
| `TUNNEL_PORT` | Local port to tunnel (default: `11434`) |

> ⚠️ **Never commit your `.env` file.** It is already listed in `.gitignore`.

---

## 🚀 Usage

```bash
node auto.js
```

### What happens:

1. Fetches your public IP address.
2. Starts `ollama serve` on `0.0.0.0`.
3. Waits 10 seconds for Ollama to initialize.
4. Opens a localtunnel on port `11434`.
5. Automatically completes the tunnel's IP verification page.
6. Tests the `/api/tags` endpoint.
7. Emails you the live public URL.
8. Keeps running with a heartbeat log every 60 seconds.

### Example output:

```
Getting IP...
IP: 203.0.113.42
Starting Ollama with 0.0.0.0...
Starting tunnel...
Tunnel URL: https://some-random-name.loca.lt
✅ Verification done
Models: 2
✅ Email sent
🚀 WORKING URL: https://some-random-name.loca.lt/api/tags
⏳ Still running...
```

---

## 📁 Project Structure

```
auto-llm/
├── auto.js           # Main script
├── package.json      # Dependencies & metadata
├── .env              # Your local config (git-ignored)
├── .env.example      # Template for .env
├── .gitignore        # Files excluded from git
└── README.md         # This file
```

---

## 🧩 Dependencies

| Package | Purpose |
|---|---|
| [`dotenv`](https://www.npmjs.com/package/dotenv) | Load environment variables from `.env` |
| [`playwright`](https://playwright.dev/) | Headless browser for tunnel IP verification |
| [`localtunnel`](https://www.npmjs.com/package/localtunnel) | Expose localhost to the internet |
| [`nodemailer`](https://nodemailer.com/) | Send emails via Gmail SMTP |

---

## 📝 License

ISC
