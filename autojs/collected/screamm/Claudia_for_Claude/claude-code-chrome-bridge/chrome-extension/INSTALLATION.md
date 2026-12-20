# Chrome Extension Installation Guide

## Overview

The Claude Code Chrome Bridge extension enables automatic browser test execution from Claude Code with WebSocket keepalive support for Chrome 116+.

## Features

- **Auto-connect on browser startup** - Automatically connects to bridge server
- **Chrome 116+ compatible** - Uses 25-second keepalive alarms to prevent service worker shutdown
- **Automatic test execution** - Execute tests without manual clicks
- **Exponential backoff reconnection** - Smart reconnection with increasing delays
- **WCAG 2.1 AA accessible** - Full keyboard navigation and screen reader support
- **Comprehensive error handling** - Robust error recovery and logging
- **Extension health monitoring** - Real-time status display and metrics

## Requirements

- **Chrome/Edge**: Version 116 or higher (required for proper keepalive support)
- **Bridge Server**: Must be running on localhost:3000
- **Permissions**: Extension requires tabs, scripting, storage, activeTab, and alarms permissions

## Installation Steps

### Option 1: Load Unpacked Extension (Development)

1. **Open Chrome Extension Management**
   - Navigate to `chrome://extensions`
   - Or click menu (⋮) → Extensions → Manage Extensions

2. **Enable Developer Mode**
   - Toggle "Developer mode" in the top-right corner

3. **Load Extension**
   - Click "Load unpacked"
   - Navigate to: `claude-code-chrome-bridge/chrome-extension/`
   - Click "Select Folder"

4. **Verify Installation**
   - Extension should appear in extension list
   - Icon should show in Chrome toolbar
   - Badge should show connection status (✓ = connected, ✗ = disconnected)

### Option 2: Install from CRX (Production)

1. **Build CRX Package**
   ```bash
   # Package extension
   cd chrome-extension
   # Use Chrome's built-in packager or a tool like crx3
   ```

2. **Install CRX**
   - Drag and drop .crx file to chrome://extensions
   - Click "Add Extension" when prompted

## Post-Installation Setup

### 1. Start Bridge Server

Before using the extension, ensure the bridge server is running:

```bash
cd claude-code-chrome-bridge/server
node server.js
```

The server should start on http://localhost:3000

### 2. Verify Connection

1. Click the extension icon in Chrome toolbar
2. Popup should display:
   - Status: "Connected" (green indicator)
   - Server URL: localhost:3000
   - Auto-Execute: Enabled

### 3. Test Auto-Execution

1. From Claude Code, create a test:
   ```python
   python claude-code-client/bridge_client.py
   ```

2. Extension should:
   - Automatically receive test
   - Open new tab with test URL
   - Execute actions automatically
   - Send results back to server
   - Close test tab when complete

## Configuration

### Adjust Keepalive Interval

Edit `chrome-extension/config.js`:

```javascript
export const CONFIG = {
  // Must be < 30 seconds for Chrome 116+
  keepaliveInterval: 25000, // 25 seconds (recommended)

  // Adjust reconnection settings
  reconnect: {
    initialDelay: 1000,      // 1 second
    maxDelay: 30000,         // 30 seconds
    multiplier: 1.5,         // Exponential factor
    maxAttempts: 10          // Max retries
  }
};
```

### Enable/Disable Debug Logging

In `config.js`:

```javascript
export const CONFIG = {
  debug: true  // Set to false to disable console logs
};
```

## Usage

### Extension Popup

Click the extension icon to access:

- **Connection Status**: Real-time server connection status
- **Active Tests**: Number of tests currently running
- **Reconnect Attempts**: Number of reconnection attempts
- **Open Bridge UI**: Opens localhost:3000 in new tab
- **Reconnect**: Manually trigger reconnection
- **Disconnect**: Disconnect from server (cancels active tests)

### Keyboard Shortcuts

- **Alt+O**: Open Bridge UI
- **Alt+R**: Reconnect to server
- **Tab**: Navigate through buttons
- **Enter/Space**: Activate focused button

### Badge Indicators

- **✓ (Green)**: Connected to server
- **✗ (Red)**: Disconnected from server
- **! (Orange)**: Error state (max reconnections reached)

## Troubleshooting

### Extension Not Connecting

**Problem**: Extension shows "Disconnected" status

**Solutions**:
1. Verify bridge server is running:
   ```bash
   curl http://localhost:3000/api/health
   ```

2. Check browser console:
   - Right-click extension icon → Inspect popup
   - Look for WebSocket connection errors

3. Check service worker console:
   - Go to chrome://extensions
   - Click "Service Worker" under extension
   - Look for connection logs

4. Try manual reconnection:
   - Click extension icon
   - Click "Reconnect" button

### Service Worker Shutting Down

**Problem**: Extension disconnects after 30 seconds

**Solutions**:
1. Verify Chrome version ≥ 116:
   - Go to chrome://settings/help
   - Ensure version is 116 or higher

2. Check keepalive alarm:
   - In service worker console, verify:
   ```
   [Bridge] Keepalive alarm created (interval: 25000 ms)
   [Bridge] Keepalive ping
   ```

3. If using Chrome < 116, consider:
   - Upgrading to Chrome 116+
   - Or implementing alternative keepalive strategy

### Tests Not Executing Automatically

**Problem**: Tests are created but not executing

**Solutions**:
1. Verify extension received test:
   - Check service worker console for:
   ```
   [Bridge] Starting test execution: <testId>
   ```

2. Check content script:
   - Open browser console on test page
   - Look for:
   ```
   [Bridge Content] Initialized
   [Bridge Content] Executing test: <testId>
   ```

3. Verify message passing:
   - Check for errors in both service worker and content script consoles

4. Test manually:
   - Open developer console
   - Try: `chrome.runtime.sendMessage({ type: 'get_status' })`

### Content Script Not Loading

**Problem**: Tests fail with "Content script not ready"

**Solutions**:
1. Verify content script injection:
   - Open test page
   - Check browser console for:
   ```
   [Bridge Content] Initialized
   ```

2. Check manifest permissions:
   - Verify `<all_urls>` in host_permissions
   - Ensure content_scripts configuration is correct

3. Reload extension:
   - Go to chrome://extensions
   - Click reload icon on extension

### Performance Issues

**Problem**: Tests are slow or timing out

**Solutions**:
1. Adjust timeout settings in `config.js`:
   ```javascript
   test: {
     actionDelay: 500,        // Reduce if pages are fast
     pageLoadTimeout: 30000,  // Increase for slow pages
     resultWaitDelay: 2000    // Adjust based on needs
   }
   ```

2. Check network conditions:
   - Slow pages may need longer timeouts
   - Consider adding explicit wait actions in tests

### Accessibility Issues

**Problem**: Cannot use extension with keyboard/screen reader

**Solutions**:
1. Verify WCAG compliance:
   - All buttons should have visible focus indicators
   - All interactive elements should have proper labels
   - Status changes should be announced to screen readers

2. Test keyboard navigation:
   - Tab through all elements
   - Press Enter/Space to activate buttons

3. Report accessibility issues if found

## Advanced Configuration

### Custom Server URL

To connect to a different server:

1. Edit `chrome-extension/config.js`:
   ```javascript
   export const CONFIG = {
     serverUrl: 'ws://your-server:port',
     serverHost: 'http://your-server:port'
   };
   ```

2. Reload extension

### Production Deployment

For production use:

1. **Update manifest**:
   ```json
   {
     "version": "2.0.0",
     "name": "Claude Code Chrome Bridge",
     "description": "Production-ready browser testing"
   }
   ```

2. **Disable debug logging**:
   ```javascript
   debug: false
   ```

3. **Build and package**:
   ```bash
   # Remove development files
   rm -rf .git chrome-extension/*.md

   # Package extension
   # Use Chrome Web Store Developer Dashboard
   ```

4. **Submit to Chrome Web Store** (optional):
   - Create developer account
   - Pay one-time registration fee
   - Submit extension for review
   - Wait for approval (typically 1-3 days)

## Security Considerations

### Permissions

The extension requires these permissions:

- **tabs**: Create and manage test tabs
- **scripting**: Execute test actions in page context
- **storage**: Store extension ID and health status
- **activeTab**: Access current tab for testing
- **alarms**: Keepalive system to prevent service worker shutdown
- **<all_urls>**: Execute tests on any URL

### Data Privacy

- Extension does NOT collect or transmit personal data
- Test data is only sent to configured bridge server (localhost:3000 by default)
- No analytics or tracking implemented
- All data stays local

### Best Practices

1. **Only install from trusted sources**
2. **Verify server URL** before connecting
3. **Review code** if installing from source
4. **Keep extension updated**
5. **Report security issues** responsibly

## Support

### Getting Help

1. **Check documentation**:
   - README.md
   - AUTOMATION.md
   - WORKFLOW.md

2. **Check logs**:
   - Service worker console
   - Content script console
   - Bridge server logs

3. **Create issue**:
   - Provide Chrome version
   - Include relevant logs
   - Describe steps to reproduce

### Known Issues

1. **Service worker may still shut down on Chrome < 116**
   - Solution: Upgrade to Chrome 116+

2. **WebSocket connection may fail on some networks**
   - Solution: Check firewall/proxy settings

3. **Tests may fail on pages with aggressive CSP**
   - Solution: Adjust CSP headers or use alternative testing approach

## Changelog

### Version 2.0.0 (Current)

- ✨ Auto-execution capabilities
- ✨ Chrome 116+ keepalive support
- ✨ Exponential backoff reconnection
- ✨ WCAG 2.1 AA accessible popup
- ✨ Comprehensive error handling
- ✨ Extension health monitoring
- ✨ Enhanced content script with performance metrics
- 🐛 Fixed service worker shutdown issues
- 📚 Comprehensive documentation

### Version 1.0.0

- 🎉 Initial release
- ✅ Basic WebSocket connection
- ✅ Manual test execution
- ✅ Data collection from pages

## License

MIT License - See LICENSE file for details

## Contributing

Contributions welcome! Please:

1. Fork repository
2. Create feature branch
3. Add tests for new features
4. Submit pull request with clear description

---

**Note**: This extension is designed for development and testing purposes. For production browser testing, consider using established tools like Playwright, Puppeteer, or Selenium.
