# Enhanced Bridge Server Implementation

## Overview

The Enhanced Bridge Server implements a robust, production-ready WebSocket server with advanced features for test orchestration, fallback coordination, and connection management.

## Architecture Components

### 1. Event Bus (`event-bus.js`)

**Purpose**: Decoupled communication between server components using pub/sub pattern.

**Key Features**:
- Event subscription with `on(event, handler)`
- Event emission with `emit(event, data)`
- Event history tracking (last 1000 events)
- Automatic error handling for failing listeners
- Unsubscribe functionality

**Usage Example**:
```javascript
const eventBus = new EventBus();

// Subscribe to events
eventBus.on('test_created', (data) => {
  console.log('New test:', data.testId);
});

// Emit events
eventBus.emit('test_created', { testId: 'test_123', test });
```

### 2. Connection Manager (`connection-manager.js`)

**Purpose**: Enhanced WebSocket connection handling with Chrome 116+ keepalive support.

**Key Features**:
- Client registry with state tracking
- Automatic keepalive monitoring (30s interval, 10s timeout)
- Role-based connection management (claude_code, extension, mcp_chrome, web_ui)
- Client capabilities tracking
- Connection statistics and health monitoring
- Graceful connection cleanup

**Client State Tracking**:
```javascript
{
  id: 'client_1234567890_abc123',
  ws: WebSocket,
  role: 'extension',
  capabilities: { automation: true, screenshots: true },
  metadata: { version: '1.0.0' },
  connectedAt: 1234567890000,
  lastPingAt: 1234567890000,
  lastPongAt: 1234567890000,
  reconnectAttempts: 0,
  isAlive: true
}
```

**API**:
- `registerClient(ws, registrationData)` - Register new client
- `unregisterClient(clientId)` - Unregister client
- `sendToClient(clientId, message)` - Send to specific client
- `sendToRole(role, message)` - Send to all clients with role
- `broadcast(message, excludeClientId)` - Broadcast to all clients
- `isRoleConnected(role)` - Check role availability
- `getStats()` - Get connection statistics

### 3. Test Orchestrator (`test-orchestrator.js`)

**Purpose**: State machine for test execution flow with priority queue management.

**Key Features**:
- Test lifecycle management (created → queued → executing → running → completed/failed)
- Priority queue (high/normal/low)
- Concurrent test execution (max 5 by default)
- Test timeout handling (2 minutes default)
- Progress tracking (0-100%)
- Test result storage
- Automatic test cleanup

**Test States**:
1. `created` - Test created, not yet queued
2. `queued` - Waiting in priority queue
3. `executing` - Sent to executor
4. `acknowledged` - Executor received test
5. `running` - Test execution started
6. `completed` - Test finished successfully
7. `failed` - Test failed
8. `timeout` - Test exceeded timeout

**API**:
- `createTest(testData, sourceClientId)` - Create new test
- `queueTest(testId)` - Add test to queue
- `acknowledgeTest(testId, executorClientId)` - Mark test acknowledged
- `startTest(testId)` - Mark test as running
- `updateProgress(testId, progress, progressData)` - Update progress
- `completeTest(testId, results)` - Complete test with results
- `failTest(testId, error)` - Fail test with error
- `getTest(testId)` - Get test state
- `getAllTests(filters)` - Get all tests with optional filters
- `getStats()` - Get orchestrator statistics

### 4. Fallback Coordinator (`fallback-coordinator.js`)

**Purpose**: Intelligent routing between extension and mcp-chrome executors.

**Key Features**:
- Preferred executor configuration (default: extension)
- Automatic fallback on execution failure
- Execution attempt tracking
- Fallback decision history
- Configurable fallback timeout (5s default)
- Maximum 2 execution attempts per executor

**Routing Logic**:
1. First attempt: Use preferred executor if available
2. Second attempt: Try alternative executor on failure
3. Give up after both executors fail

**API**:
- `routeTest(testId, test)` - Route test to executor
- `handleExecutionFailure(testId, executor, error)` - Handle failure
- `getStats()` - Get fallback statistics
- `getHistory(testId, limit)` - Get fallback history
- `clearAttempts(testId)` - Clear execution attempts

### 5. Enhanced Server (`server-enhanced.js`)

**Purpose**: Main server orchestrating all components.

**Key Features**:
- WebSocket protocol with enhanced message types
- REST API for health checks and data access
- Event-driven architecture
- Graceful shutdown handling
- Configuration file support
- Comprehensive error handling

## Enhanced Protocol Messages

### Registration Messages

**Claude Code Registration**:
```json
{
  "type": "register_claude_code",
  "capabilities": {},
  "metadata": { "version": "1.0.0" }
}
```

**Extension Registration**:
```json
{
  "type": "register_extension",
  "capabilities": {
    "automation": true,
    "screenshots": true,
    "console_logs": true
  },
  "metadata": { "extensionId": "abc123" }
}
```

**MCP-Chrome Registration**:
```json
{
  "type": "register_mcp_chrome",
  "capabilities": {
    "automation": true,
    "playwright": true
  },
  "metadata": { "version": "1.0.0" }
}
```

### Keepalive Messages

**Ping** (Server → Client):
```json
{
  "type": "ping",
  "timestamp": 1234567890000
}
```

**Pong** (Client → Server):
```json
{
  "type": "pong",
  "timestamp": 1234567890000
}
```

### Test Management Messages

**Start Test** (Client → Server):
```json
{
  "type": "start_test",
  "url": "https://example.com",
  "actions": [],
  "description": "Test description",
  "priority": "normal",
  "metadata": {}
}
```

**Test Acknowledged** (Executor → Server):
```json
{
  "type": "test_acknowledged",
  "testId": "test_123"
}
```

**Test Started** (Executor → Server):
```json
{
  "type": "test_started",
  "testId": "test_123"
}
```

**Test Progress** (Executor → Server):
```json
{
  "type": "test_progress",
  "testId": "test_123",
  "progress": 50,
  "currentAction": "Clicking button",
  "message": "Executing action 5 of 10"
}
```

**Test Results** (Executor → Server):
```json
{
  "type": "test_results",
  "testId": "test_123",
  "results": {
    "success": true,
    "duration": 5000,
    "screenshots": [],
    "logs": []
  }
}
```

**Fallback Triggered** (Server → All):
```json
{
  "type": "fallback_triggered",
  "testId": "test_123",
  "executor": "mcp_chrome",
  "attempts": { "extension": 1, "mcp_chrome": 0, "total": 1 }
}
```

## REST API Endpoints

### GET `/api/health`
Health check with connection and test statistics.

**Response**:
```json
{
  "status": "ok",
  "uptime": 12345,
  "connections": {
    "totalClients": 3,
    "byRole": {
      "claude_code": true,
      "extension": true,
      "mcp_chrome": false,
      "web_ui": 1
    },
    "aliveClients": 3
  },
  "tests": {
    "totalTests": 10,
    "queuedTests": 2,
    "runningTests": 1,
    "completedTests": 7,
    "stateBreakdown": {
      "completed": 7,
      "running": 1,
      "queued": 2
    }
  },
  "fallback": {
    "totalDecisions": 15,
    "fallbackCount": 3,
    "executorUsage": {
      "extension": 12,
      "mcp_chrome": 3
    }
  },
  "timestamp": 1234567890000
}
```

### GET `/api/tests`
Get all tests with optional filters.

**Query Parameters**:
- `state` - Filter by state (created, queued, running, completed, failed)
- `priority` - Filter by priority (high, normal, low)

### GET `/api/tests/:testId`
Get specific test with results.

### POST `/api/results`
Submit test results (fallback REST endpoint).

**Request Body**:
```json
{
  "testId": "test_123",
  "results": { "success": true }
}
```

### GET `/api/events`
Get event history.

**Query Parameters**:
- `event` - Filter by event type
- `limit` - Maximum number of events (default: 100)

### GET `/api/fallback-history`
Get fallback decision history.

**Query Parameters**:
- `testId` - Filter by test ID
- `limit` - Maximum number of entries (default: 100)

## Configuration

Configuration file: `server-config.json`

```json
{
  "server": {
    "port": 3000,
    "wsPort": 8080,
    "host": "localhost"
  },
  "connection": {
    "keepaliveInterval": 30000,
    "keepaliveTimeout": 10000,
    "maxReconnectAttempts": 3
  },
  "orchestrator": {
    "maxConcurrentTests": 5,
    "testTimeout": 120000
  },
  "fallback": {
    "preferredExecutor": "extension",
    "fallbackTimeout": 5000
  },
  "cleanup": {
    "enabled": true,
    "interval": 3600000,
    "maxTestAge": 3600000
  },
  "logging": {
    "level": "info",
    "enableEventHistory": true
  }
}
```

## Backward Compatibility

The enhanced server maintains backward compatibility with the original server:

1. **Original message types still supported**:
   - `register_claude_code`, `register_extension`, `register_web_ui`
   - `start_test`, `test_results`, `get_test`, `ping`

2. **REST endpoints unchanged**:
   - `/api/health`, `/api/tests`, `/api/tests/:testId`, `/api/results`

3. **Automatic test execution**:
   - Tests are automatically queued and routed to executors
   - No manual intervention required

4. **Graceful degradation**:
   - Works with only extension connected
   - Works with only mcp-chrome connected
   - Fallback only activates when both are available

## Migration Guide

### Step 1: Update package.json
No new dependencies required. All modules use standard Node.js and existing dependencies.

### Step 2: Backup original server
```bash
cp server/server.js server/server-original.js
```

### Step 3: Deploy enhanced server
```bash
cp server/server-enhanced.js server/server.js
```

### Step 4: Create configuration
```bash
# Copy default configuration
cp server/server-config.json server/server-config.json
# Edit as needed
```

### Step 5: Test deployment
```bash
cd server
node server.js
```

### Step 6: Update clients (optional)
Clients can optionally implement new protocol messages:
- `test_acknowledged`, `test_started`, `test_progress` for better tracking
- `capabilities` in registration for feature negotiation
- `pong` responses for keepalive

## Service Worker Lifecycle Handling

The enhanced server properly handles Chrome extension service worker lifecycle:

1. **Keepalive monitoring**: Detects when service worker becomes inactive
2. **Reconnection support**: Clients can reconnect with same role
3. **Test recovery**: Running tests marked as failed if executor disconnects
4. **Fallback activation**: Automatically tries alternative executor

## Performance Considerations

1. **Concurrent test limit**: Default 5 tests to prevent resource exhaustion
2. **Test timeout**: Default 2 minutes to prevent hung tests
3. **Event history limit**: Maximum 1000 events to prevent memory bloat
4. **Cleanup interval**: Hourly cleanup of old tests (default 1 hour age)
5. **Keepalive overhead**: ~30 bytes per 30 seconds per connection

## Security Considerations

1. **CORS enabled**: Required for web UI access
2. **No authentication**: Add authentication layer for production
3. **Input validation**: All test data should be validated
4. **Rate limiting**: Consider adding rate limiting for test creation
5. **Resource limits**: Test timeout and concurrent test limits prevent DoS

## Monitoring and Debugging

### Event Monitoring
Subscribe to events for custom monitoring:
```javascript
eventBus.on('test_state_changed', ({ testId, oldState, newState }) => {
  // Custom monitoring logic
});
```

### Health Monitoring
Poll `/api/health` endpoint for metrics:
- Connection status
- Test queue depth
- Fallback rate
- Client alive status

### Log Levels
Console logs include event prefixes:
- `[EVENT]` - Event bus events
- `✓` - Success operations
- `✗` - Failure operations
- `⚠` - Warning conditions
- `→` - Routing decisions

## Testing

### Unit Tests
Each module can be tested independently:
```javascript
const EventBus = require('./event-bus');
const eventBus = new EventBus();

eventBus.on('test', (data) => {
  console.log('Received:', data);
});

eventBus.emit('test', { message: 'Hello' });
```

### Integration Tests
Test full message flow:
1. Register clients
2. Create test
3. Verify routing
4. Submit results
5. Verify completion

### Load Tests
Test concurrent test execution:
- Create multiple tests simultaneously
- Verify queue management
- Check concurrent execution limit
- Monitor resource usage

## Future Enhancements

1. **Authentication**: Add JWT-based authentication
2. **Rate limiting**: Implement per-client rate limits
3. **Metrics**: Add Prometheus metrics endpoint
4. **Clustering**: Support multiple server instances
5. **Database**: Persist tests to database
6. **WebRTC**: Add WebRTC for screen sharing
7. **Real-time UI**: WebSocket updates for live test viewing

## Troubleshooting

### Problem: Clients not connecting
**Solution**: Check firewall and port availability. Verify WebSocket URL.

### Problem: Keepalive timeouts
**Solution**: Increase `keepaliveTimeout` in config. Check network stability.

### Problem: Tests stuck in queue
**Solution**: Check executor connectivity. Verify `maxConcurrentTests` limit.

### Problem: Fallback not working
**Solution**: Verify both executors connected. Check fallback configuration.

### Problem: High memory usage
**Solution**: Reduce event history limit. Enable cleanup. Lower test retention time.

## Support

For issues, questions, or contributions:
- Check event history: `/api/events`
- Check fallback history: `/api/fallback-history`
- Review server logs
- Inspect connection stats: `/api/health`

## License

Same as the main project.
