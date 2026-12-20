# Setup Guide

Complete installation and configuration guide for Claude Code Chrome Bridge.

## Prerequisites

### Required Software

- **Node.js** 18+ ([Download](https://nodejs.org/))
- **Python** 3.9+ ([Download](https://www.python.org/))
- **Chrome/Chromium** Browser
- **Git** (for cloning repository)

### System Requirements

- **OS**: Windows, macOS, or Linux
- **RAM**: 2GB minimum
- **Network**: Localhost access required
- **Ports**: 3000 (HTTP), 8080 (WebSocket) must be available

## Installation Steps

### 1. Clone/Download Project

```bash
# Clone repository or download ZIP
git clone [repository-url]
cd claude-code-chrome-bridge
```

Or download and extract the ZIP file to your desired location.

### 2. Install Server Dependencies

```bash
cd server
npm install
```

**Expected output**:
```
added 50 packages in 5s
```

**Verify installation**:
```bash
npm list express ws cors uuid
```

### 3. Install Python Dependencies

```bash
cd ../claude-code-client
pip install -r requirements.txt
```

**Expected output**:
```
Successfully installed websockets-12.0
```

**Verify installation**:
```bash
python -c "import websockets; print(websockets.__version__)"
```

### 4. Install Chrome Extension

#### Method 1: Load Unpacked (Development)

1. Open Chrome browser
2. Navigate to `chrome://extensions/`
3. Enable "Developer mode" (toggle switch, top-right corner)
4. Click "Load unpacked" button
5. Navigate to `claude-code-chrome-bridge/chrome-extension/`
6. Click "Select Folder"

**Verification**:
- Extension appears in list with name "Claude Code Test Bridge"
- Extension icon visible in toolbar (puzzle piece icon → pin extension)

#### Method 2: Create Icons (Optional but Recommended)

The extension needs icons to display properly. Create three PNG files:

**Using ImageMagick**:
```bash
cd chrome-extension/icons
convert -size 16x16 xc:#2563eb icon16.png
convert -size 48x48 xc:#2563eb icon48.png
convert -size 128x128 xc:#2563eb icon128.png
```

**Or manually**:
- Create 16x16, 48x48, and 128x128 pixel PNG images
- Use blue (#2563eb) as primary color
- Save as `icon16.png`, `icon48.png`, `icon128.png` in `icons/` folder

### 5. Verify Installation

Run verification script:

```bash
cd ..
python claude-code-client/bridge_client.py
```

**Expected**: Connection attempt to server (will fail if server not running - this is OK)

## Starting the System

### Step 1: Start Bridge Server

**Terminal 1**:
```bash
cd server
npm start
```

**Success indicator**:
```
╔════════════════════════════════════════════════════════╗
║   Claude Code Chrome Bridge Server                     ║
╠════════════════════════════════════════════════════════╣
║   HTTP Server:      http://localhost:3000              ║
║   WebSocket:        ws://localhost:8080                ║
║                                                        ║
║   Status:           Running ✓                          ║
╚════════════════════════════════════════════════════════╝
```

**Troubleshooting**:
- **Port already in use**: Another service is using port 3000 or 8080
  - Find and stop conflicting process
  - Or set custom ports: `PORT=3001 WS_PORT=8081 npm start`
- **Permission denied**: Run as administrator (Windows) or with sudo (Linux/Mac)

### Step 2: Verify Web UI

1. Open browser
2. Navigate to http://localhost:3000
3. Should see "Claude Code Chrome Bridge" interface

**Expected UI**:
- Header with connection status
- "Aktiva Tester" section (empty initially)
- Footer showing server health

**Troubleshooting**:
- **Cannot load page**: Server not running or wrong port
- **Connection status shows "Frånkopplad"**: WebSocket not connecting
  - Check browser console for errors (F12)
  - Verify firewall allows localhost connections

### Step 3: Verify Extension Connection

1. Click Chrome Extension icon (toolbar)
2. Status should show "Ansluten" (Connected)

**If disconnected**:
- Click "Återanslut till Server" button
- Check server is running
- Reload extension: `chrome://extensions/` → Reload button

### Step 4: Test Python Client

**Terminal 2**:
```bash
cd claude-code-client
python
```

```python
from bridge_client import ClaudeCodeBridge
import asyncio

async def test():
    bridge = ClaudeCodeBridge()
    connected = await bridge.connect()
    print(f"Connected: {connected}")
    await bridge.disconnect()

asyncio.run(test())
```

**Expected output**:
```
✓ Successfully connected to bridge server
  Successfully registered as Claude Code client
Connected: True
✓ Disconnected from bridge server
```

## Configuration

### Server Configuration

Edit `server/server.js` to customize:

```javascript
// Change ports
const PORT = process.env.PORT || 3000;
const WS_PORT = process.env.WS_PORT || 8080;

// Or use environment variables
PORT=3001 WS_PORT=8081 npm start
```

### Extension Configuration

Edit `chrome-extension/background.js`:

```javascript
// Change server URL if using different ports
serverConnection = new WebSocket('ws://localhost:8080');
```

### Python Client Configuration

```python
# Custom server URL
bridge = ClaudeCodeBridge(server_url="ws://localhost:8080")
```

## Development Setup

### Server Auto-Reload

Install nodemon (included in devDependencies):
```bash
cd server
npm run dev
```

Server will auto-restart on file changes.

### Extension Development

1. Make changes to extension files
2. Go to `chrome://extensions/`
3. Click "Reload" button under extension
4. Test changes

### Python Development

Use virtual environment:
```bash
cd claude-code-client
python -m venv venv
source venv/bin/activate  # Windows: venv\Scripts\activate
pip install -r requirements.txt
```

## Firewall Configuration

### Windows Firewall

Allow Node.js and Python:
```powershell
# Run as Administrator
netsh advfirewall firewall add rule name="Claude Bridge Server" dir=in action=allow program="C:\Program Files\nodejs\node.exe"
```

### macOS Firewall

Allow incoming connections when prompted, or:
```bash
sudo /usr/libexec/ApplicationFirewall/socketfilterfw --add /usr/local/bin/node
```

### Linux (UFW)

```bash
sudo ufw allow 3000/tcp
sudo ufw allow 8080/tcp
```

## Testing Installation

### Full Integration Test

**Terminal 1** (Server):
```bash
cd server
npm start
```

**Terminal 2** (Test):
```bash
cd claude-code-client
python bridge_client.py
```

**Browser**:
1. Open http://localhost:3000
2. Should see test appear in UI
3. Follow instructions to complete test

**Expected flow**:
1. Python client connects
2. Test appears in Web UI
3. Extension can execute test
4. Results return to Python client

## Common Issues

### Issue: "Cannot find module 'express'"

**Solution**:
```bash
cd server
rm -rf node_modules package-lock.json
npm install
```

### Issue: "websockets module not found"

**Solution**:
```bash
pip install --upgrade websockets
```

### Issue: Extension shows "Frånkopplad"

**Solutions**:
1. Restart server
2. Reload extension
3. Check console for errors
4. Verify WebSocket port 8080 is open

### Issue: Test results not returning

**Solutions**:
1. Check all components connected (Web UI status bar)
2. Verify extension has debugger permission
3. Check browser console for errors
4. Ensure target website allows extension access

## Next Steps

After successful installation:

1. Read [Usage Guide](USAGE.md) for examples
2. Review [API Documentation](API.md) for integration
3. Run example tests from Python client
4. Customize for your testing needs

## Uninstallation

### Remove Chrome Extension
1. Go to `chrome://extensions/`
2. Find "Claude Code Test Bridge"
3. Click "Remove"

### Remove Server
```bash
cd server
rm -rf node_modules
```

### Remove Python Client
```bash
pip uninstall websockets
```

## Support

If you encounter issues:
1. Check logs in server terminal
2. Check browser console (F12)
3. Verify all prerequisites installed
4. Review troubleshooting section above
