# Enhanced Bridge Server - Quick Start Guide

## Installation

### Step 1: Deploy Enhanced Server

```bash
cd server
node migrate-to-enhanced.js
```

This will:
- Backup your original `server.js` to `server.js.backup`
- Deploy the enhanced server as `server.js`
- Create default `server-config.json`
- Verify all required modules are present

### Step 2: Review Configuration (Optional)

Edit `server/server-config.json` to customize:

```json
{
  "server": {
    "port": 3000
  },
  "connection": {
    "keepaliveInterval": 30000,
    "keepaliveTimeout": 10000
  },
  "orchestrator": {
    "maxConcurrentTests": 5,
    "testTimeout": 120000
  },
  "fallback": {
    "preferredExecutor": "extension",
    "fallbackTimeout": 5000
  }
}
```

### Step 3: Start Server

```bash
cd server
node server.js
```

You should see:
```
╔════════════════════════════════════════════════════════╗
║   Enhanced Claude Code Chrome Bridge Server           ║
╠════════════════════════════════════════════════════════╣
║   HTTP Server:      http://localhost:3000              ║
║   WebSocket:        ws://localhost:3000                ║
║                                                        ║
║   Features:                                            ║
║   ✓ Chrome 116+ keepalive monitoring                  ║
║   ✓ Client registry with state tracking               ║
║   ✓ Extension/MCP-Chrome fallback coordination        ║
║   ✓ Event-driven architecture                         ║
║   ✓ Test priority queue management                    ║
║   ✓ State machine execution flow                      ║
║                                                        ║
║   Status:           Running ✓                          ║
╚════════════════════════════════════════════════════════╝
```

## Usage

### From Claude Code (MCP Client)

No changes required! The enhanced server is backward compatible:

```javascript
// Create test exactly as before
const result = await use_mcp_tool('claudia-chrome', 'create_test', {
  url: 'https://example.com',
  actions: [
    { type: 'click', selector: 'button#submit' }
  ]
});
```

**New optional features**:
```javascript
// Add priority (high/normal/low)
const result = await use_mcp_tool('claudia-chrome', 'create_test', {
  url: 'https://example.com',
  actions: [],
  priority: 'high'  // NEW: Test priority
});
```

### From Chrome Extension

**Enhanced registration** with capabilities:

```javascript
ws.send(JSON.stringify({
  type: 'register_extension',
  capabilities: {
    automation: true,
    screenshots: true,
    console_logs: true
  },
  metadata: {
    version: '1.0.0',
    browser: 'Chrome 122'
  }
}));
```

**Enhanced test execution flow**:

```javascript
// 1. Receive test
ws.onmessage = (event) => {
  const data = JSON.parse(event.data);

  if (data.type === 'run_test') {
    const { testId, test } = data;

    // 2. Acknowledge receipt (NEW)
    ws.send(JSON.stringify({
      type: 'test_acknowledged',
      testId
    }));

    // 3. Start execution (NEW)
    ws.send(JSON.stringify({
      type: 'test_started',
      testId
    }));

    // 4. Send progress updates (NEW)
    ws.send(JSON.stringify({
      type: 'test_progress',
      testId,
      progress: 50,
      currentAction: 'Clicking button',
      message: 'Executing action 5 of 10'
    }));

    // 5. Send results (as before)
    ws.send(JSON.stringify({
      type: 'test_results',
      testId,
      results: { success: true }
    }));
  }
};
```

**Keepalive handling**:

```javascript
// Respond to pings (NEW)
ws.onmessage = (event) => {
  const data = JSON.parse(event.data);

  if (data.type === 'ping') {
    ws.send(JSON.stringify({
      type: 'pong',
      timestamp: Date.now()
    }));
  }
};
```

## Monitoring

### Health Check

```bash
curl http://localhost:3000/api/health
```

Response:
```json
{
  "status": "ok",
  "connections": {
    "totalClients": 3,
    "byRole": {
      "claude_code": true,
      "extension": true,
      "mcp_chrome": false,
      "web_ui": 1
    }
  },
  "tests": {
    "totalTests": 10,
    "queuedTests": 2,
    "runningTests": 1,
    "completedTests": 7
  },
  "fallback": {
    "totalDecisions": 15,
    "fallbackCount": 3
  }
}
```

### Event History

```bash
curl http://localhost:3000/api/events?limit=10
```

### Fallback History

```bash
curl http://localhost:3000/api/fallback-history
```

## Rollback

If you encounter issues, rollback to the original server:

```bash
cd server
node migrate-to-enhanced.js --rollback
```

This restores `server.js.backup` to `server.js`.

## Key Features

### 1. Automatic Fallback

If extension fails, automatically tries mcp-chrome (if available):

```
[EVENT] Test routed: test_123 → extension (attempt 1)
⚠ Test test_123 failed on extension, attempting fallback...
[EVENT] Fallback triggered: test_123 → mcp_chrome (attempt 2)
```

### 2. Priority Queue

High-priority tests execute first:

```javascript
// High priority test
create_test({ priority: 'high', ... })

// Normal priority test (default)
create_test({ priority: 'normal', ... })

// Low priority test
create_test({ priority: 'low', ... })
```

### 3. Concurrent Execution

Execute up to 5 tests simultaneously (configurable):

```json
{
  "orchestrator": {
    "maxConcurrentTests": 10
  }
}
```

### 4. Keepalive Monitoring

Automatically detects disconnected clients:

```
✓ Client registered: client_1234 (extension)
⚠ Keepalive timeout: client_1234
✗ Client disconnected: client_1234 (extension)
```

### 5. Test Timeout

Prevents hung tests (default 2 minutes):

```json
{
  "orchestrator": {
    "testTimeout": 300000  // 5 minutes
  }
}
```

### 6. Automatic Cleanup

Removes old completed tests (default 1 hour):

```json
{
  "cleanup": {
    "enabled": true,
    "interval": 3600000,
    "maxTestAge": 7200000  // 2 hours
  }
}
```

## Configuration Options

### Server Configuration

```json
{
  "server": {
    "port": 3000,          // HTTP/WebSocket port
    "host": "localhost"    // Bind address
  }
}
```

### Connection Configuration

```json
{
  "connection": {
    "keepaliveInterval": 30000,     // Ping interval (ms)
    "keepaliveTimeout": 10000,      // Pong timeout (ms)
    "maxReconnectAttempts": 3       // Max reconnect attempts
  }
}
```

### Orchestrator Configuration

```json
{
  "orchestrator": {
    "maxConcurrentTests": 5,   // Max simultaneous tests
    "testTimeout": 120000      // Test timeout (ms)
  }
}
```

### Fallback Configuration

```json
{
  "fallback": {
    "preferredExecutor": "extension",  // 'extension' or 'mcp_chrome'
    "fallbackTimeout": 5000            // Wait before fallback (ms)
  }
}
```

### Cleanup Configuration

```json
{
  "cleanup": {
    "enabled": true,        // Enable automatic cleanup
    "interval": 3600000,    // Cleanup interval (ms)
    "maxTestAge": 3600000   // Max test age before removal (ms)
  }
}
```

## Troubleshooting

### Problem: Server won't start

**Check**:
```bash
cd server
node migrate-to-enhanced.js --status
```

Ensure all modules are present.

### Problem: Tests not executing

**Check executor connection**:
```bash
curl http://localhost:3000/api/health
```

Verify `connections.byRole.extension` or `connections.byRole.mcp_chrome` is `true`.

### Problem: Keepalive timeouts

**Increase timeout**:
```json
{
  "connection": {
    "keepaliveTimeout": 30000
  }
}
```

### Problem: Tests stuck in queue

**Increase concurrent limit**:
```json
{
  "orchestrator": {
    "maxConcurrentTests": 10
  }
}
```

### Problem: High memory usage

**Enable aggressive cleanup**:
```json
{
  "cleanup": {
    "enabled": true,
    "interval": 1800000,    // Every 30 minutes
    "maxTestAge": 1800000   // 30 minutes max age
  }
}
```

## Performance Tips

1. **Increase concurrent tests** for high throughput
2. **Reduce keepalive interval** for faster disconnect detection
3. **Enable cleanup** to prevent memory bloat
4. **Use priority** to ensure critical tests run first
5. **Monitor health endpoint** for bottleneck detection

## Next Steps

1. **Update extension** to use enhanced protocol messages
2. **Configure priorities** for your test suite
3. **Enable monitoring** dashboard
4. **Set up alerts** for health endpoint metrics
5. **Customize configuration** for your workload

## Support

For detailed information, see:
- `ENHANCED_SERVER_IMPLEMENTATION.md` - Complete architecture documentation
- `server/event-bus.js` - Event bus API
- `server/connection-manager.js` - Connection management API
- `server/test-orchestrator.js` - Test orchestration API
- `server/fallback-coordinator.js` - Fallback coordination API

## License

Same as the main project.
