# AutoJSON Chrome Extension

A Manifest V3 Chrome extension that captures frontend JavaScript errors and sends them to the AutoJSON aggregator for debugging.

## Features

- Captures `window.onerror` events
- Captures unhandled promise rejections
- Pre-filters obvious noise (favicon 404s, ResizeObserver, etc.)
- Only monitors configured domains (localhost ports by default)
- Fail-safe: never disrupts the page even if aggregator is down

## Installation

### Step 1: Load the Extension

1. Open Chrome and navigate to `chrome://extensions/`
2. Enable **Developer mode** (toggle in top right)
3. Click **Load unpacked**
4. Select the folder: `C:\Users\george.gabrielujai\Documents\AutoJSON\chrome_extension_autojson`
5. The extension should now appear in your extensions list

### Step 2: Verify Installation

1. You should see the AutoJSON extension with a magnifying glass icon
2. Open Chrome DevTools Console on any localhost page
3. You should see: `[AutoJSON] Error collector initialized on localhost:XXXX`

## Configuration

### Monitored Domains

By default, the extension monitors these domains:

- `localhost:3000`
- `localhost:5173` (Vite default)
- `localhost:8000`
- `localhost:8080`
- `127.0.0.1:3000`
- `127.0.0.1:5173`
- `127.0.0.1:8000`
- `127.0.0.1:8080`

**To add more domains:**

Edit [content_script.js](content_script.js) and add to the `allowedDomains` array:

```javascript
allowedDomains: [
  'localhost:3000',
  'myproject.local',  // Add custom domain here
  'staging.myproject.com'
]
```

### Pre-Filters (Noise Patterns)

The extension drops errors matching these patterns:

- `favicon.ico` (404 errors for missing favicon)
- `ResizeObserver` (loop limit errors)
- `ERR_BLOCKED_BY_CLIENT` (ad blocker errors)
- `chrome-extension://` (errors from other extensions)
- `Script error.` (generic cross-origin errors)

**To customize filters:**

Edit the `noisePatterns` array in [content_script.js](content_script.js).

## Usage

### Basic Workflow

1. **Start the AutoJSON aggregator**:
   ```bash
   cd C:\Users\george.gabrielujai\Documents\AutoJSON
   uvicorn autojson_core.main:app --reload --port 9000
   ```

2. **Open your web app** in Chrome (e.g., `http://localhost:3000`)

3. **Trigger some errors** (or let them happen naturally)

4. **Check the debug context**:
   ```bash
   # View collected errors
   cat .autojson_debug_context.json
   ```

5. **Ask your LLM to help**:
   > "Read `.autojson_debug_context.json` and summarize the frontend errors. Propose fixes."

### Testing the Extension

Create a test HTML page with intentional errors:

```html
<!DOCTYPE html>
<html>
<head>
  <title>AutoJSON Test</title>
</head>
<body>
  <h1>AutoJSON Error Test</h1>
  <button onclick="testError()">Trigger Error</button>
  <button onclick="testPromiseRejection()">Trigger Promise Rejection</button>

  <script>
    function testError() {
      // This will be captured by AutoJSON
      throw new Error("Test error from button click!");
    }

    function testPromiseRejection() {
      // This will be captured as unhandled rejection
      Promise.reject("Test promise rejection!");
    }
  </script>
</body>
</html>
```

Serve this on `localhost:3000` and click the buttons. Check:
- Chrome DevTools Console for `[AutoJSON]` logs
- AutoJSON aggregator logs for incoming errors
- `.autojson_debug_context.json` for stored errors

## Troubleshooting

### Extension Not Capturing Errors

1. **Check console for initialization message**:
   - Open DevTools → Console
   - Look for: `[AutoJSON] Error collector initialized on localhost:XXXX`
   - If missing, your domain isn't in the `allowedDomains` list

2. **Verify extension is loaded**:
   - Go to `chrome://extensions/`
   - Ensure AutoJSON is enabled
   - Check for any errors in the extension details

3. **Check aggregator is running**:
   - Visit `http://localhost:9000` in browser
   - Should see: `{"service":"AutoJSON Error Aggregator","status":"running"}`

### Errors Being Filtered Out

1. **Check pre-filters**: Error might match a noise pattern
2. **Check domain whitelist**: Page domain must be in config
3. **Check aggregator filters**: Even if sent, might be filtered by `.autojson_filters.json`

### Background Worker Issues

1. **Check extension service worker**:
   - Go to `chrome://extensions/`
   - Click "Inspect views: service worker" under AutoJSON
   - Check console for errors

2. **Check for CORS issues**:
   - The aggregator runs on `localhost:9000`
   - Should not have CORS issues for localhost-to-localhost

## Advanced Configuration

### Capture console.error() Calls

Uncomment the console.error override section in [content_script.js](content_script.js) (lines ~138-163) to also capture manual `console.error()` calls.

### Change Aggregator URL

Edit [background.js](background.js):

```javascript
const AGGREGATOR_URL = 'http://your-custom-url:9000/ingest/frontend';
```

### Add Production Domains

1. Update `allowedDomains` in [content_script.js](content_script.js)
2. Update `host_permissions` and `content_scripts.matches` in [manifest.json](manifest.json):

```json
"host_permissions": [
  "http://localhost/*",
  "https://myproject.com/*"
],
"content_scripts": [
  {
    "matches": [
      "http://localhost:*/*",
      "https://myproject.com/*"
    ],
    ...
  }
]
```

## Files

| File | Purpose |
|------|---------|
| [manifest.json](manifest.json) | Extension configuration (Manifest V3) |
| [background.js](background.js) | Service worker - forwards errors to aggregator |
| [content_script.js](content_script.js) | Injected into pages - captures errors |
| [README.md](README.md) | This file |

## Security Notes

- Extension only runs on configured domains
- No data is sent to external servers (only localhost:9000)
- Fail-safe: never crashes the page
- All communication is local (no internet required)

## Uninstalling

1. Go to `chrome://extensions/`
2. Find AutoJSON Error Collector
3. Click **Remove**
