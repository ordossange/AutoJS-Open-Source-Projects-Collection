# Kingbit Auto.js Pro - OpenClaw Skill

## Overview

**Enhanced Auto.js with AI vision, screen sensing, and automation rules!**

## New Features (v2.0)

### 🖼️ Screen Sensing
- **Capture screenshot** → Send to OpenClaw for AI to see
- **OCR text extraction** → Know what's on screen
- **UI hierarchy** → Get all clickable elements
- **Region capture** → Click specific areas

### 🤖 AI Integration
- **Vision AI** - Describe screen to Kingbit
- **Smart clicks** - "Click the login button" → finds it automatically
- **Natural UI** - "Type in the search box" → finds input field
- **Self-healing** - If tap fails, AI sees error and retries

### ⚡ Automation Rules
- **IF screen contains X → DO Y**
- **Wait for element → tap**
- **Retry until success**
- **Notification triggers**

### 📡 External Input
- **Webhook triggers** - External services can queue commands
- **HTTP API** - POST commands from anywhere
- **Broadcast receiver** - React to system events

## How AI Vision Works

```
1. You: "Click the login button"
2. Auto.js: Takes screenshot
3. → Uploads to OpenClaw
4. Kingbit AI: "I see login button at 500,800"
5. Auto.js: Taps coordinates
6. Reports: "Done!"
```

## Installation

### OpenClaw:
```bash
git clone https://github.com/theking196/kingbit-autojs-pro ~/.openclaw/skills/kingbit-autojs-pro
/autojspro start 8080
```

### Phone:
Get enhanced client from `autojs-pro.js`

## Usage

### Natural Commands:
- "What's on screen?" → AI describes screen
- "Click the submit button" → Finds and clicks
- "Type hello in the chat" → Finds input, types
- "Take a screenshot and describe it"

### Commands:
```
/autojspro screenshot    Capture and analyze
/autojspro ocr          Extract all text
/autojspro elements     Get clickable elements
/autojspro find <text>  Find element by text
/autojspro tap <text>   Find and tap element
/autojspro rule add <condition>|<action>  Add automation rule
/autojspro status      Show device status
```

### Automation Rules Format:
```
rule add "contains:Login|tap:500,800"
rule add "text:password|input:mypassword"
rule add "appears:Send|tap:submit"
```

## API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/screenshot` | GET | Get current screenshot |
| `/api/ocr` | GET | Get extracted text |
| `/api/elements` | GET | Get UI hierarchy |
| `/api/queue` | POST | Queue command |
| `/api/screenshot/vision` | GET | AI-analyzed description |

## Webhook Integration

Send commands from external services:

```bash
# Trigger from anywhere
curl -X POST http://YOUR_IP:8080/api/queue \
  -H "Content-Type: application/json" \
  -d '{"action": "launch", "app": "whatsapp"}'
```

## Response Includes

Every response now has:
```json
{
  "success": true,
  "action": "tap",
  "screen": {
    "screenshot": "base64...",
    "text": ["Login", "Password", "Submit"],
    "elements": [
      {"text": "Login", "bounds": [400,700,600,800], "clickable": true},
      {"text": "Submit", "bounds": [400,900,600,1000], "clickable": true}
    ]
  },
  "ai_description": "Login screen with 2 text fields and submit button",
  "timestamp": 1234567890
}
```

## Security

- API key recommended
- Rate limiting
- Command validation

## Uninstall

```bash
/skill remove kingbit-autojs-pro
```

---

Made with ❤️ by Kingbit