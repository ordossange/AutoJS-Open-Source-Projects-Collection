# Enhanced Bridge Server

## Files in This Directory

### Core Server Files
- **`server.js`** - Original server (backup available after migration)
- **`server-enhanced.js`** - Enhanced server with all new features
- **`server-config.json`** - Configuration file (created by migration)

### Enhanced Modules
- **`event-bus.js`** - Event-driven pub/sub communication system
- **`connection-manager.js`** - WebSocket connection handling with keepalive
- **`test-orchestrator.js`** - Test execution state machine with priority queue
- **`fallback-coordinator.js`** - Intelligent routing between executors

### Utilities
- **`migrate-to-enhanced.js`** - Migration and rollback script

## Quick Start

### Migration
```bash
# Deploy enhanced server
node migrate-to-enhanced.js

# Check status
node migrate-to-enhanced.js --status

# Rollback if needed
node migrate-to-enhanced.js --rollback
```

### Start Server
```bash
node server.js
```

### Configuration
Edit `server-config.json` to customize:
- Server port and host
- Keepalive intervals
- Test execution limits
- Fallback behavior
- Cleanup settings

## Documentation

See parent directory:
- `../ENHANCED_SERVER_IMPLEMENTATION.md` - Complete architecture docs
- `../ENHANCED_SERVER_QUICKSTART.md` - Usage guide
- `../IMPLEMENTATION_SUMMARY.md` - Implementation overview

## Module API Quick Reference

### Event Bus
```javascript
const EventBus = require('./event-bus');
const eventBus = new EventBus();

// Subscribe
eventBus.on('event_name', (data) => { /* handler */ });

// Emit
eventBus.emit('event_name', { data });

// Get history
eventBus.getHistory('event_name', 100);
```

### Connection Manager
```javascript
const ConnectionManager = require('./connection-manager');
const manager = new ConnectionManager(eventBus, config);

// Register client
const client = manager.registerClient(ws, { role: 'extension', capabilities: {} });

// Send message
manager.sendToClient(clientId, { type: 'message', data });
manager.sendToRole('web_ui', { type: 'broadcast' });
manager.broadcast({ type: 'announcement' });

// Check status
const isConnected = manager.isRoleConnected('extension');
const stats = manager.getStats();
```

### Test Orchestrator
```javascript
const TestOrchestrator = require('./test-orchestrator');
const orchestrator = new TestOrchestrator(eventBus, connectionManager, config);

// Create test
const test = orchestrator.createTest({ url, actions }, clientId);

// Update progress
orchestrator.updateProgress(testId, 50, { message: 'Half done' });

// Complete test
orchestrator.completeTest(testId, results);

// Get stats
const stats = orchestrator.getStats();
```

### Fallback Coordinator
```javascript
const FallbackCoordinator = require('./fallback-coordinator');
const coordinator = new FallbackCoordinator(eventBus, connectionManager, config);

// Coordinator listens to events automatically
// Manual routing:
coordinator.routeTest(testId, test);

// Get stats
const stats = coordinator.getStats();
const history = coordinator.getHistory(testId);
```

## Events Reference

### Connection Events
- `client_registered` - New client connected
- `client_disconnected` - Client disconnected
- `keepalive_timeout` - Client failed keepalive
- `keepalive_success` - Keepalive pong received

### Test Events
- `test_created` - New test created
- `test_routed` - Test sent to executor
- `test_state_changed` - Test state transition
- `test_execution_started` - Test execution began
- `test_progress` - Test progress update
- `test_needs_execution` - Test ready for executor
- `test_execution_failed` - Execution failed

### Fallback Events
- `fallback_triggered` - Fallback to alternative executor
- `test_data_needed` - Coordinator needs test data

## Protocol Messages Reference

### Registration
```javascript
// Claude Code
{ type: 'register_claude_code', capabilities: {}, metadata: {} }

// Extension
{ type: 'register_extension', capabilities: { automation: true }, metadata: {} }

// MCP Chrome
{ type: 'register_mcp_chrome', capabilities: { playwright: true }, metadata: {} }
```

### Keepalive
```javascript
// Server → Client
{ type: 'ping', timestamp: 1234567890000 }

// Client → Server
{ type: 'pong', timestamp: 1234567890000 }
```

### Test Management
```javascript
// Create test
{ type: 'start_test', url: 'https://example.com', actions: [], priority: 'normal' }

// Acknowledge test
{ type: 'test_acknowledged', testId: 'test_123' }

// Start test
{ type: 'test_started', testId: 'test_123' }

// Progress update
{ type: 'test_progress', testId: 'test_123', progress: 50, message: 'Processing...' }

// Test results
{ type: 'test_results', testId: 'test_123', results: { success: true } }

// Test failed
{ type: 'test_failed', testId: 'test_123', error: 'Error message' }
```

## REST API Reference

```bash
# Health check
GET /api/health

# Get all tests (with filters)
GET /api/tests?state=running&priority=high

# Get specific test
GET /api/tests/:testId

# Submit results (fallback)
POST /api/results
{ "testId": "test_123", "results": { "success": true } }

# Event history
GET /api/events?event=test_created&limit=50

# Fallback history
GET /api/fallback-history?testId=test_123&limit=100
```

## Configuration Reference

```json
{
  "server": {
    "port": 3000,
    "host": "localhost"
  },
  "connection": {
    "keepaliveInterval": 30000,    // 30 seconds
    "keepaliveTimeout": 10000,      // 10 seconds
    "maxReconnectAttempts": 3
  },
  "orchestrator": {
    "maxConcurrentTests": 5,        // Max simultaneous tests
    "testTimeout": 120000           // 2 minutes
  },
  "fallback": {
    "preferredExecutor": "extension",  // or "mcp_chrome"
    "fallbackTimeout": 5000            // 5 seconds
  },
  "cleanup": {
    "enabled": true,
    "interval": 3600000,            // 1 hour
    "maxTestAge": 3600000           // 1 hour
  }
}
```

## Test States

1. **created** - Test object created
2. **queued** - Waiting in priority queue
3. **executing** - Sent to executor
4. **acknowledged** - Executor confirmed receipt
5. **running** - Test execution in progress
6. **completed** - Test finished successfully
7. **failed** - Test execution failed
8. **timeout** - Test exceeded timeout

## Troubleshooting

### Check Status
```bash
node migrate-to-enhanced.js --status
```

### View Logs
Server logs include event prefixes:
- `[EVENT]` - Event bus activity
- `✓` - Success
- `✗` - Failure
- `⚠` - Warning
- `→` - Routing decision

### Monitor Health
```bash
curl http://localhost:3000/api/health | json_pp
```

### View Events
```bash
curl http://localhost:3000/api/events | json_pp
```

### Rollback
```bash
node migrate-to-enhanced.js --rollback
```

## Performance Tips

1. **Increase concurrent tests** for higher throughput:
   ```json
   { "orchestrator": { "maxConcurrentTests": 10 } }
   ```

2. **Reduce keepalive interval** for faster disconnect detection:
   ```json
   { "connection": { "keepaliveInterval": 15000 } }
   ```

3. **Enable aggressive cleanup** for memory management:
   ```json
   { "cleanup": { "interval": 1800000, "maxTestAge": 1800000 } }
   ```

4. **Use priority** for critical tests:
   ```javascript
   create_test({ priority: 'high', ... })
   ```

## Support

- GitHub Issues: [Project Repository]
- Documentation: See `../*.md` files
- Examples: See `../examples/` directory

## License

Same as main project.
