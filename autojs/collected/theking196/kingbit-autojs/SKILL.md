# Kingbit Auto.js Controller - OpenClaw Skill

## Overview

Control your Android phone via Auto.js! Paste the client script on your phone, and it connects to OpenClaw for AI-powered automation. Every action reports back to OpenClaw for complete awareness.

## How It Works

```
┌─────────────┐      ┌─────────────┐      ┌─────────────┐
│  Auto.js   │──────│  OpenClaw  │──────│  Kingbit   │
│  (Phone)  │      │  (Skill)  │      │  (AI)      │
└─────────────┘      └─────────────┘      └─────────────┘
```

Your phone runs the Auto.js script → Connects to OpenClaw → I process & respond → Actions execute on phone

## Features

| Category | Capabilities |
|----------|-------------|
| 📱 **App Control** | Launch, stop, get info |
| 📝 **Text Input** | Input text, clipboard |
| 🔍 **UI Automation** | Find & click elements |
| 📸 **Media** | Screenshot, capture |
| 🌐 **Network** | HTTP requests |
| 📂 **Files** | Read/write files |
| ⏰ **Scheduling** | Set intervals |
| 🧠 **AI Chat** | Natural language commands |

## Installation

### Step 1: Install OpenClaw Skill

On your OpenClaw instance:
```bash
# Clone to skills folder
git clone https://github.com/theking196/kingbit-autojs ~/.openclaw/skills/kingbit-autojs

# Or use skill install
/skill install kingbit-autojs
```

### Step 2: Install Auto.js on Phone

1. Download Auto.js from:
   - GitHub: https://github.com/huangyi12345/auto.js6
   - Or search "Auto.js" in app stores

2. Grant permissions:
   - Accessibility service
   - Storage access
   - Overlay permission

### Step 3: Paste Client Script

Copy the code from `autojs-client.js` and paste into Auto.js app, or use the web paste feature below.

## Usage

### Starting the Client

Once configured, run the script in Auto.js:
```
Running: Kingbit Auto.js Client v1.0.0
Connecting to: YOUR_OPENCLAW_URL
✓ Connected! Waiting for commands...
```

### Commands from OpenClaw

I can now send commands to your phone:
- `/autojs launch WhatsApp` - Launch app
- `/autojs tap 500 1000` - Tap coordinates
- `/autojs screenshot` - Capture screen
- `/autojs text Hello!` - Input text
- `/autojs home` - Go home
- `/autojs back` - Press back
- Any natural language!

### Natural Language

Just tell me what to do:
- "Open WhatsApp"
- "Take a screenshot"
- "Click the send button"
- "Go to settings"
- "Type hello world"

I understand and execute!

## Auto.js Client Script

The client script (`autojs-client.js`) connects to OpenClaw and executes commands sent from the AI.

### Configuration

Edit these in the script:
```javascript
// Your OpenClaw URL (required)
const OPENCLAW_URL = "http://your-ip:port";

// API Key for auth (optional)
const API_KEY = "your-secret-key";

// Check interval (ms)
const POLL_INTERVAL = 2000;
```

### Web Paste

Visit: `http://YOUR_OPENCLAW_URL/autojs/paste` to get the code

### Or copy from:

The full script is in `autojs-client.js` in this repo.

## Security

- API key recommended for remote access
- Use local network for initial setup
- Enable HTTPS for production

## Commands Reference

| Command | Description |
|---------|-------------|
| `/autojs launch <app>` | Launch an app |
| `/autojs stop <app>` | Force stop app |
| `/autojs tap <x> <y>` | Tap coordinates |
| `/autojs swipe <x1> <y1> <x2> <y2>` | Swipe gesture |
| `/autojs text <string>` | Input text |
| `/autojs screenshot` | Capture screen |
| `/autojs home` | Go home |
| `/autojs back` | Press back |
| `/autojs recents` | Open recent apps |
| `/autojs notification` | Show notification |
| `/autojs http <url>` | Make HTTP request |
| `/autojs status` | Device status |

## Troubleshooting

- Can't connect? Check URL and network
- Permission denied? Grant Auto.js permissions
- Command not working? Check Auto.js logs

## Uninstall

```bash
/skill remove kingbit-autojs
```

Remove script from Auto.js app.

---

Made with ❤️ by Kingbit