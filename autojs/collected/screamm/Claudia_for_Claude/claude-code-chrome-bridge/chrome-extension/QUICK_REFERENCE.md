# Quick Reference Guide

## Installation (30 seconds)

```bash
1. Open chrome://extensions
2. Enable "Developer mode"
3. Click "Load unpacked"
4. Select chrome-extension/ folder
5. Done!
```

## First Test (1 minute)

```bash
# Terminal 1: Start server
cd server && node server.js

# Terminal 2: Run test
cd claude-code-client && python bridge_client.py
```

Extension will:
- ✅ Auto-receive test
- ✅ Open test URL
- ✅ Execute actions
- ✅ Send results
- ✅ Close tab

## Extension Status

**Click icon to see**:
- 🟢 Connected: Ready for tests
- 🔴 Disconnected: Server not running
- 🟠 Reconnecting: Attempting connection

## Common Issues

### "Disconnected" Status
```bash
# Check server
curl http://localhost:3000/api/health

# Restart server
cd server && node server.js

# Click "Reconnect" in popup
```

### Service Worker Shuts Down
```bash
# Check Chrome version (need 116+)
chrome://version

# Should see in console:
[Bridge] Keepalive alarm created
[Bridge] Keepalive ping (every 25s)
```

### Test Not Executing
```bash
# Check service worker console
chrome://extensions → "Service Worker"

# Look for:
[Bridge] Starting test execution: test_123

# Check content script console
Open test page → F12 → Console

# Look for:
[Bridge Content] Executing test: test_123
```

## Configuration

**Edit `config.js`**:
```javascript
// Server URL
serverUrl: 'ws://localhost:3000'

// Keepalive (must be < 30s)
keepaliveInterval: 25000

// Reconnection
reconnect: {
  maxAttempts: 10,
  maxDelay: 30000
}

// Test timing
test: {
  actionDelay: 500,
  pageLoadTimeout: 30000
}
```

## Keyboard Shortcuts

- **Alt+O**: Open Bridge UI
- **Alt+R**: Reconnect
- **Tab**: Navigate buttons
- **Enter/Space**: Activate button

## Test Actions

```javascript
// Click
{ type: 'click', selector: '#button' }

// Input
{ type: 'input', selector: '#email', value: 'user@example.com' }

// Wait
{ type: 'wait', duration: 2000 }

// Scroll
{ type: 'scroll', selector: '#bottom' }

// Navigate
{ type: 'navigate', url: 'https://example.com' }

// Evaluate
{ type: 'evaluate', code: 'document.title' }
```

## Debugging

**Service Worker Console**:
```
chrome://extensions → "Service Worker"
```

**Content Script Console**:
```
Test page → F12 → Console
```

**Popup Console**:
```
Right-click icon → Inspect popup
```

## Files

```
manifest.json     - Extension config
config.js         - Settings
background.js     - Service worker (WebSocket, tests)
content.js        - Action execution (in pages)
popup.html/js     - UI
```

## Requirements

- Chrome/Edge 116+
- Server on localhost:3000
- Permissions: tabs, scripting, storage, activeTab, alarms

## Support

- Full docs: INSTALLATION.md
- Extension info: README.md
- Implementation: CHROME_EXTENSION_IMPLEMENTATION.md

## WebSocket Protocol

**Extension → Server**:
```json
{ "type": "register_extension" }
{ "type": "pong" }
{ "type": "test_results", "testId": "...", "results": {...} }
```

**Server → Extension**:
```json
{ "type": "registered" }
{ "type": "ping" }
{ "type": "execute_test", "testId": "...", "url": "...", "actions": [...] }
```

## Quick Troubleshooting

| Problem | Solution |
|---------|----------|
| Won't connect | Start server, click "Reconnect" |
| Service worker dies | Update to Chrome 116+ |
| Tests not running | Check service worker console |
| Actions failing | Check content script console |
| Slow tests | Increase timeouts in config.js |

## Status Badge

- **✓** (Green) = Connected
- **✗** (Red) = Disconnected
- **!** (Orange) = Error

## One-Line Commands

```bash
# Install extension
Load unpacked: chrome://extensions

# Start server
cd server && node server.js

# Run test
cd claude-code-client && python bridge_client.py

# Check status
curl http://localhost:3000/api/health

# View logs
chrome://extensions → Service Worker → Console
```

---

**Need more help?** See INSTALLATION.md for detailed troubleshooting
