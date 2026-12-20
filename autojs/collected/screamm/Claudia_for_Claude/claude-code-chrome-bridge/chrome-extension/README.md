# Claude Code Chrome Bridge Extension

Auto-execute browser tests from Claude Code with WebSocket keepalive support.

## Quick Start

### 1. Install Extension

Load unpacked extension in Chrome:
```
1. Open chrome://extensions
2. Enable "Developer mode"
3. Click "Load unpacked"
4. Select this directory (chrome-extension/)
```

### 2. Start Bridge Server

```bash
cd ../server
node server.js
```

Server starts on http://localhost:3000

### 3. Verify Connection

1. Click extension icon in Chrome toolbar
2. Status should show: **"Connected"** (green indicator)

### 4. Run Your First Test

From Claude Code or terminal:
```python
cd ../claude-code-client
python bridge_client.py
```

Extension will:
- Automatically receive test
- Open test URL in new tab
- Execute actions
- Send results back
- Close tab when done

## Architecture

```
Service Worker (background.js)
    ↓ WebSocket (ws://localhost:3000)
    ↓ Keepalive (25-second alarms)
    ↓
Bridge Server
    ↓ Test execution messages
    ↓
Content Script (content.js)
    ↓ Execute actions in isolated world
    ↓ Collect logs, errors, performance
    ↓
Results → Server → Claude Code
```

## Features

### Auto-Execution
- Automatically connects on browser startup
- Receives test execution messages from server
- Opens test tabs and executes actions
- Sends results back without user interaction

### Keepalive System (Chrome 116+)
- 25-second alarm keeps service worker alive
- Sends ping to server to maintain WebSocket
- Prevents Chrome from shutting down service worker

### Reconnection
- Exponential backoff (1s → 1.5s → 2.25s → ... → 30s max)
- Up to 10 automatic reconnection attempts
- Manual reconnection via popup button

### Data Collection
- Console logs (log, warn, error, info)
- JavaScript errors and unhandled rejections
- Network requests (via Performance API)
- User interactions (clicks, inputs, submits)
- Performance metrics (navigation, paint, memory)

### Accessibility
- WCAG 2.1 AA compliant
- Full keyboard navigation (Tab, Enter, Space)
- Screen reader announcements (ARIA live regions)
- Visible focus indicators
- Semantic HTML structure

## File Structure

```
chrome-extension/
├── manifest.json          # Extension manifest (Manifest V3)
├── config.js             # Configuration (keepalive, reconnect, etc.)
├── background.js         # Service worker (WebSocket, test execution)
├── content.js            # Content script (action execution, data collection)
├── popup.html            # Extension popup UI
├── popup.js              # Popup logic (status display, controls)
├── icons/                # Extension icons
│   ├── icon16.png
│   ├── icon48.png
│   └── icon128.png
├── INSTALLATION.md       # Detailed installation guide
└── README.md            # This file
```

## Configuration

Edit `config.js` to customize:

```javascript
export const CONFIG = {
  // Server connection
  serverUrl: 'ws://localhost:3000',
  serverHost: 'http://localhost:3000',

  // Keepalive (must be < 30s for Chrome 116+)
  keepaliveInterval: 25000, // 25 seconds

  // Reconnection with exponential backoff
  reconnect: {
    initialDelay: 1000,      // 1 second
    maxDelay: 30000,         // 30 seconds
    multiplier: 1.5,
    maxAttempts: 10
  },

  // Test execution
  test: {
    actionDelay: 500,        // Delay between actions
    pageLoadTimeout: 30000,  // Max page load wait
    resultWaitDelay: 2000    // Wait after actions
  },

  // Debug logging
  debug: true
};
```

## Usage

### Extension Popup

Click extension icon to access:

- **Connection Status**: Real-time server connection
- **Active Tests**: Number of running tests
- **Reconnect Attempts**: Reconnection count
- **Open Bridge UI**: Opens localhost:3000
- **Reconnect**: Manual reconnection
- **Disconnect**: Disconnect from server

### Keyboard Shortcuts

- **Alt+O**: Open Bridge UI
- **Alt+R**: Reconnect to server

### Badge Indicators

- **✓** (Green): Connected
- **✗** (Red): Disconnected
- **!** (Orange): Error

## Test Actions

Content script supports these actions:

### Click
```javascript
{
  type: 'click',
  selector: '#login-button'  // CSS selector, XPath, or text
}
```

### Input/Type
```javascript
{
  type: 'input',
  selector: 'input[name="email"]',
  value: 'user@example.com'
}
```

### Wait
```javascript
{
  type: 'wait',
  duration: 2000  // milliseconds
}
```

### Scroll
```javascript
{
  type: 'scroll',
  selector: '#bottom-element'  // or use x, y coordinates
}
```

### Navigate
```javascript
{
  type: 'navigate',
  url: 'https://example.com/page2'
}
```

### Evaluate
```javascript
{
  type: 'evaluate',
  code: 'document.title'  // Execute JavaScript
}
```

## Troubleshooting

### Extension Not Connecting

1. **Check server is running**:
   ```bash
   curl http://localhost:3000/api/health
   ```

2. **Check service worker console**:
   - Go to chrome://extensions
   - Click "Service Worker" under extension
   - Look for connection errors

3. **Try manual reconnection**:
   - Click extension icon
   - Click "Reconnect" button

### Service Worker Shutting Down

1. **Verify Chrome version ≥ 116**:
   ```
   chrome://settings/help
   ```

2. **Check keepalive alarm**:
   - Service worker console should show:
   ```
   [Bridge] Keepalive alarm created (interval: 25000 ms)
   [Bridge] Keepalive ping
   ```

### Tests Not Executing

1. **Check service worker received test**:
   ```
   [Bridge] Starting test execution: <testId>
   ```

2. **Check content script on test page**:
   ```
   [Bridge Content] Initialized
   [Bridge Content] Executing test: <testId>
   ```

3. **Reload extension**:
   - chrome://extensions → Click reload icon

## Development

### Testing Changes

1. Edit files
2. Go to chrome://extensions
3. Click reload icon on extension
4. Test functionality

### Debugging

**Service Worker Console**:
- chrome://extensions → "Service Worker" link
- Shows WebSocket connections, test execution

**Content Script Console**:
- Open test page
- Press F12 → Console tab
- Shows action execution, data collection

**Popup Console**:
- Right-click extension icon → Inspect popup
- Shows UI updates, status changes

### Building for Production

1. **Update version** in manifest.json
2. **Disable debug** in config.js:
   ```javascript
   debug: false
   ```
3. **Remove development files**:
   ```bash
   rm -rf .git *.md
   ```
4. **Package extension**:
   - Use Chrome's built-in packager
   - Or chrome-webstore-upload tool

## WebSocket Protocol

### Extension → Server

```javascript
// Register
{ type: 'register_extension', extensionId: 'ext_123', version: '2.0.0' }

// Ping response
{ type: 'pong' }

// Test results
{ type: 'test_results', testId: 'test_123', results: {...} }
```

### Server → Extension

```javascript
// Registration confirmation
{ type: 'registered' }

// Execute test
{ type: 'execute_test', testId: 'test_123', url: '...', actions: [...] }

// Cancel test
{ type: 'cancel_test', testId: 'test_123' }

// Keepalive ping
{ type: 'ping' }
```

## Performance

### Keepalive Impact

- Alarm fires every 25 seconds
- Minimal CPU/memory usage (<1%)
- WebSocket ping ~50 bytes
- Service worker stays alive indefinitely

### Test Execution

- Tab creation: ~100-200ms
- Page load: Depends on site (timeout: 30s)
- Action execution: ~500ms per action
- Result collection: ~50-100ms
- Tab cleanup: ~50ms

## Security

### Permissions

- **tabs**: Create/manage test tabs
- **scripting**: Execute test actions
- **storage**: Store extension ID and health
- **activeTab**: Access current tab
- **alarms**: Keepalive system
- **<all_urls>**: Test any URL

### Data Privacy

- NO data collection or analytics
- Test data only sent to configured server (localhost by default)
- All data stays local
- No external network requests

## Requirements

- **Chrome/Edge**: Version 116 or higher (for proper keepalive)
- **Bridge Server**: Running on localhost:3000
- **Manifest Version**: 3 (latest standard)

## License

MIT License

## Support

- Documentation: See INSTALLATION.md
- Issues: Create GitHub issue with logs
- Server logs: Check ../server/logs/
- Extension logs: Check service worker console

---

**Created for**: Claude Code Chrome Bridge
**Version**: 2.0.0
**Last Updated**: 2025-10-10
