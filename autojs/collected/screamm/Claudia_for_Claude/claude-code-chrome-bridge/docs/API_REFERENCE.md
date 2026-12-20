# API Reference

**Version**: 1.0.0
**Last Updated**: 2025-10-10
**API Version**: v1

---

## Table of Contents

1. [Overview](#overview)
2. [MCP Tools](#mcp-tools)
3. [WebSocket Protocol](#websocket-protocol)
4. [REST API Endpoints](#rest-api-endpoints)
5. [Error Codes](#error-codes)
6. [Data Types](#data-types)
7. [Integration Patterns](#integration-patterns)

---

## Overview

The Claude Code Chrome Bridge provides three primary API interfaces:

1. **MCP Tools** - Claude Code integration (Model Context Protocol)
2. **WebSocket API** - Real-time bidirectional communication
3. **REST API** - HTTP endpoints for test management and status

### Base URLs

```
MCP:       stdio (local process communication)
WebSocket: ws://localhost:8080
REST:      http://localhost:3000/api
```

### Authentication

**Current Version**: No authentication (localhost only)

**Future Versions**: Will support token-based authentication

---

## MCP Tools

### chrome_bridge_test

Execute a browser test with automated or manual execution.

#### Tool Definition

```json
{
  "name": "chrome_bridge_test",
  "description": "Create a browser test for a web application",
  "inputSchema": {
    "type": "object",
    "properties": {
      "url": {
        "type": "string",
        "description": "Target URL to test"
      },
      "actions": {
        "type": "array",
        "description": "Optional actions to perform",
        "items": {
          "type": "object"
        }
      },
      "description": {
        "type": "string",
        "description": "Test description",
        "default": "Web Application Test"
      },
      "timeout": {
        "type": "number",
        "description": "Timeout in seconds",
        "default": 300
      },
      "execution_mode": {
        "type": "string",
        "enum": ["auto", "extension", "mcp-chrome"],
        "description": "Execution mode",
        "default": "auto"
      }
    },
    "required": ["url"]
  }
}
```

#### Parameters

| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| `url` | string | Yes | - | Target URL to test |
| `actions` | array | No | `[]` | List of actions to perform |
| `description` | string | No | "Web Application Test" | Test description |
| `timeout` | number | No | 300 | Max wait time in seconds |
| `execution_mode` | string | No | "auto" | Execution mode |

#### Execution Modes

- **auto**: Try extension first, fallback to mcp-chrome
- **extension**: Use Chrome Extension only
- **mcp-chrome**: Use MCP-Chrome (Playwright) only

#### Action Types

##### Click Action

```json
{
  "type": "click",
  "selector": "css-selector"
}
```

##### Input Action

```json
{
  "type": "input",
  "selector": "css-selector",
  "value": "text to input"
}
```

##### Wait Action

```json
{
  "type": "wait",
  "ms": 1000
}
```

##### Scroll Action

```json
{
  "type": "scroll",
  "selector": "css-selector"
}
```

##### Screenshot Action

```json
{
  "type": "screenshot"
}
```

#### Response

```json
{
  "content": [
    {
      "type": "text",
      "text": "Test completed successfully!\n\nExecution Details:\n- Path: extension\n- Attempts: 1\n- Mode: auto\n\n[Formatted test results]"
    }
  ]
}
```

#### Example

```python
# MCP tool call (Claude Code)
result = await session.call_tool(
    "chrome_bridge_test",
    arguments={
        "url": "https://example.com",
        "actions": [
            {"type": "click", "selector": "#button"},
            {"type": "wait", "ms": 1000}
        ],
        "description": "Button Click Test",
        "timeout": 60,
        "execution_mode": "auto"
    }
)
```

---

### chrome_bridge_status

Check bridge server and execution paths status.

#### Tool Definition

```json
{
  "name": "chrome_bridge_status",
  "description": "Check Chrome Bridge server and paths status",
  "inputSchema": {
    "type": "object",
    "properties": {
      "detailed": {
        "type": "boolean",
        "description": "Include detailed statistics",
        "default": false
      }
    }
  }
}
```

#### Parameters

| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| `detailed` | boolean | No | false | Include recovery statistics |

#### Response

```json
{
  "content": [
    {
      "type": "text",
      "text": "Chrome Bridge Status:\n═══════════════════════════════════════════════════════════\n\nSERVER STATUS:\nBridge Server:   ✓ Running\nClaude Code:     ✓ Connected\nWeb UI:          ✓ 2 client(s)\nExtension:       ✓ Connected\n\nActive Tests:    3\nCompleted Tests: 150\n\nEXECUTION PATHS:\nExtension:       ✓ Available\n  Latency: 50ms\nMCP-Chrome:      ✓ Available\n  Latency: 120ms\n\nRecommended:     extension\nReason:          Lower latency and full feature support\n\nCONFIGURATION:\nPreferred Path:  auto\nForce Mode:      None (auto)\n\nWeb UI: http://localhost:3000\n═══════════════════════════════════════════════════════════"
    }
  ]
}
```

#### Detailed Response (with `detailed: true`)

Includes additional sections:
- **Recovery Statistics**: Total tests, recovery success rate
- **Error Patterns**: Frequent errors and counts
- **Recommendations**: Optimization suggestions

#### Example

```python
# Basic status check
status = await session.call_tool("chrome_bridge_status")

# Detailed status with statistics
detailed_status = await session.call_tool(
    "chrome_bridge_status",
    arguments={"detailed": true}
)
```

---

### chrome_bridge_get_results

Retrieve results for a specific test.

#### Tool Definition

```json
{
  "name": "chrome_bridge_get_results",
  "description": "Get results for a specific test by ID",
  "inputSchema": {
    "type": "object",
    "properties": {
      "test_id": {
        "type": "string",
        "description": "Test ID to retrieve"
      }
    },
    "required": ["test_id"]
  }
}
```

#### Parameters

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `test_id` | string | Yes | UUID of the test |

#### Response

```json
{
  "content": [
    {
      "type": "text",
      "text": "Test: Button Click Test\nURL: https://example.com\nStatus: completed\nCreated: 10/10/2025, 2:30:00 PM\nCompleted: 10/10/2025, 2:30:45 PM\nActions: 2"
    }
  ]
}
```

#### Example

```python
results = await session.call_tool(
    "chrome_bridge_get_results",
    arguments={"test_id": "550e8400-e29b-41d4-a716-446655440000"}
)
```

---

### chrome_bridge_force_fallback

Force fallback to MCP-Chrome execution mode.

#### Tool Definition

```json
{
  "name": "chrome_bridge_force_fallback",
  "description": "Force all tests to use mcp-chrome (direct browser automation)",
  "inputSchema": {
    "type": "object",
    "properties": {
      "enable": {
        "type": "boolean",
        "description": "Enable or disable forced fallback",
        "default": true
      }
    }
  }
}
```

#### Parameters

| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| `enable` | boolean | No | true | Enable/disable forced fallback |

#### Response

**Enable**:
```json
{
  "content": [
    {
      "type": "text",
      "text": "✓ Forced fallback mode enabled\n\nAll future tests will use mcp-chrome (direct browser automation) instead of extension.\n\nTo disable, call this tool with enable=false."
    }
  ]
}
```

**Disable**:
```json
{
  "content": [
    {
      "type": "text",
      "text": "✓ Forced fallback mode disabled\n\nTests will now use automatic path selection (try extension first, fallback to mcp-chrome if needed)."
    }
  ]
}
```

#### Example

```python
# Enable fallback mode
await session.call_tool(
    "chrome_bridge_force_fallback",
    arguments={"enable": true}
)

# Disable fallback mode
await session.call_tool(
    "chrome_bridge_force_fallback",
    arguments={"enable": false}
)
```

---

## WebSocket Protocol

### Connection

```javascript
const ws = new WebSocket('ws://localhost:8080');

ws.onopen = () => {
  console.log('Connected to bridge server');
};

ws.onmessage = (event) => {
  const data = JSON.parse(event.data);
  handleMessage(data);
};

ws.onerror = (error) => {
  console.error('WebSocket error:', error);
};

ws.onclose = () => {
  console.log('Disconnected from bridge server');
};
```

### Message Format

All messages are JSON objects:

```json
{
  "type": "message_type",
  "...": "additional fields"
}
```

### Client Registration

#### Register as Claude Code Client

**Direction**: Client → Server

```json
{
  "type": "register_claude_code"
}
```

**Response**:
```json
{
  "type": "registered",
  "role": "claude_code",
  "message": "Successfully registered as Claude Code client"
}
```

#### Register as Web UI

**Direction**: Client → Server

```json
{
  "type": "register_web_ui"
}
```

**Response**:
```json
{
  "type": "registered",
  "role": "web_ui",
  "activeTests": [
    {
      "testId": "uuid",
      "url": "https://example.com",
      "description": "Test description",
      "status": "pending",
      "timestamp": "2025-10-10T12:00:00.000Z",
      "actions": []
    }
  ]
}
```

#### Register as Chrome Extension

**Direction**: Client → Server

```json
{
  "type": "register_extension"
}
```

**Response**:
```json
{
  "type": "registered",
  "role": "extension",
  "message": "Successfully registered as Chrome Extension"
}
```

### Test Operations

#### Start Test

**Direction**: Claude Code → Server

```json
{
  "type": "start_test",
  "url": "https://example.com",
  "description": "Login flow test",
  "actions": [
    {
      "type": "click",
      "selector": "#login-button"
    },
    {
      "type": "input",
      "selector": "#username",
      "value": "testuser"
    },
    {
      "type": "wait",
      "ms": 1000
    }
  ]
}
```

**Response**:
```json
{
  "type": "test_created",
  "testId": "550e8400-e29b-41d4-a716-446655440000",
  "message": "Test created. Open http://localhost:3000 to view and execute."
}
```

**Broadcast to Web UI**:
```json
{
  "type": "new_test",
  "test": {
    "testId": "550e8400-e29b-41d4-a716-446655440000",
    "url": "https://example.com",
    "description": "Login flow test",
    "status": "pending",
    "timestamp": "2025-10-10T12:00:00.000Z",
    "actions": [...]
  }
}
```

**Sent to Extension**:
```json
{
  "type": "run_test",
  "test": {
    "testId": "550e8400-e29b-41d4-a716-446655440000",
    "url": "https://example.com",
    "description": "Login flow test",
    "actions": [...]
  }
}
```

#### Submit Test Results

**Direction**: Extension/Web UI → Server

```json
{
  "type": "test_results",
  "testId": "550e8400-e29b-41d4-a716-446655440000",
  "results": {
    "logs": [
      {
        "type": "log",
        "args": ["Console message"],
        "timestamp": 1705318200000
      }
    ],
    "errors": [
      {
        "message": "Uncaught TypeError",
        "stack": {...},
        "line": 42,
        "column": 10,
        "url": "https://example.com/app.js"
      }
    ],
    "network": [
      {
        "url": "https://api.example.com/data",
        "status": 200,
        "statusText": "OK",
        "mimeType": "application/json",
        "timing": {
          "receiveHeadersEnd": 150.5
        }
      }
    ],
    "performance": {
      "domContentLoaded": 250.3,
      "loadComplete": 450.7,
      "domInteractive": 200.1,
      "transferSize": 12345,
      "resourceCount": 25
    }
  }
}
```

**Broadcast to Claude Code**:
```json
{
  "type": "test_completed",
  "testId": "550e8400-e29b-41d4-a716-446655440000",
  "results": {...}
}
```

### Utility Messages

#### Ping/Pong

**Request**:
```json
{
  "type": "ping"
}
```

**Response**:
```json
{
  "type": "pong"
}
```

#### Get Test Data

**Request**:
```json
{
  "type": "get_test",
  "testId": "550e8400-e29b-41d4-a716-446655440000"
}
```

**Response**:
```json
{
  "type": "test_data",
  "test": {
    "testId": "550e8400-e29b-41d4-a716-446655440000",
    "url": "https://example.com",
    "description": "Test description",
    "status": "pending",
    "timestamp": "2025-10-10T12:00:00.000Z",
    "actions": [...]
  }
}
```

#### Error Response

```json
{
  "type": "error",
  "message": "Error description"
}
```

---

## REST API Endpoints

### Health Check

#### GET /api/health

Check server health and connection status.

**Request**:
```bash
curl http://localhost:3000/api/health
```

**Response** (200 OK):
```json
{
  "status": "ok",
  "connections": {
    "claudeCode": true,
    "webUI": 2,
    "extension": true
  },
  "activeTests": 3,
  "completedTests": 10
}
```

**Response Fields**:

| Field | Type | Description |
|-------|------|-------------|
| `status` | string | "ok" or "error" |
| `connections.claudeCode` | boolean | Claude Code client connected |
| `connections.webUI` | number | Number of Web UI clients |
| `connections.extension` | boolean | Chrome Extension connected |
| `activeTests` | number | Currently running tests |
| `completedTests` | number | Total completed tests |

---

### List Tests

#### GET /api/tests

Retrieve all tests.

**Request**:
```bash
curl http://localhost:3000/api/tests
```

**Response** (200 OK):
```json
{
  "tests": [
    {
      "testId": "uuid",
      "url": "https://example.com",
      "description": "Test description",
      "status": "pending",
      "timestamp": "2025-10-10T12:00:00.000Z",
      "actions": [...]
    },
    {
      "testId": "uuid2",
      "url": "https://example.com/login",
      "description": "Login test",
      "status": "completed",
      "timestamp": "2025-10-10T11:00:00.000Z",
      "completedAt": "2025-10-10T11:05:00.000Z",
      "actions": [...]
    }
  ]
}
```

---

### Get Specific Test

#### GET /api/tests/:testId

Retrieve a specific test and its results.

**Request**:
```bash
curl http://localhost:3000/api/tests/550e8400-e29b-41d4-a716-446655440000
```

**Response** (200 OK):
```json
{
  "test": {
    "testId": "550e8400-e29b-41d4-a716-446655440000",
    "url": "https://example.com",
    "description": "Test description",
    "status": "completed",
    "timestamp": "2025-10-10T12:00:00.000Z",
    "completedAt": "2025-10-10T12:05:00.000Z",
    "actions": [...]
  },
  "results": {
    "logs": [...],
    "errors": [...],
    "network": [...],
    "performance": {...}
  }
}
```

**Response** (404 Not Found):
```json
{
  "error": "Test not found"
}
```

---

### Submit Results

#### POST /api/results

Submit test results via REST (alternative to WebSocket).

**Request**:
```bash
curl -X POST http://localhost:3000/api/results \
  -H "Content-Type: application/json" \
  -d '{
    "testId": "550e8400-e29b-41d4-a716-446655440000",
    "results": {
      "logs": [...],
      "errors": [...],
      "network": [...],
      "performance": {...}
    }
  }'
```

**Response** (200 OK):
```json
{
  "success": true,
  "message": "Results received"
}
```

**Response** (400 Bad Request):
```json
{
  "error": "Missing testId or results"
}
```

---

## Error Codes

### WebSocket Errors

| Code | Name | Description |
|------|------|-------------|
| 1000 | Normal Closure | Clean disconnect |
| 1001 | Going Away | Server shutting down |
| 1008 | Policy Violation | Auth/origin violation |
| 1011 | Internal Error | Server error |

### HTTP Status Codes

| Code | Status | Meaning |
|------|--------|---------|
| 200 | OK | Request successful |
| 400 | Bad Request | Invalid request format |
| 404 | Not Found | Resource not found |
| 500 | Internal Server Error | Server error |

### Application Errors

| Error Message | Cause | Solution |
|--------------|-------|----------|
| "Failed to start bridge server" | Server startup failed | Check logs, verify ports |
| "Connection timeout" | Unable to connect | Verify server running |
| "Test not found" | Invalid test ID | Check test ID |
| "Test timed out" | No results received | Increase timeout |
| "Extension not connected" | Extension offline | Reload extension |

---

## Data Types

### Test Object

```typescript
interface Test {
  testId: string;              // UUID
  url: string;                 // Target URL
  description: string;         // Test description
  status: 'pending' | 'completed' | 'failed';
  timestamp: string;           // ISO 8601 datetime
  completedAt?: string;        // ISO 8601 datetime
  actions: Action[];           // List of actions
}
```

### Action Object

```typescript
interface Action {
  type: 'click' | 'input' | 'wait' | 'scroll' | 'screenshot';
  selector?: string;           // CSS selector (required for click, input, scroll)
  value?: string;              // Input value (required for input)
  ms?: number;                 // Wait duration (required for wait)
}
```

### Results Object

```typescript
interface Results {
  logs: Log[];
  errors: Error[];
  network: NetworkRequest[];
  performance: Performance;
}
```

### Log Object

```typescript
interface Log {
  type: 'log' | 'warn' | 'error';
  args: any[];
  timestamp: number;           // Unix timestamp (ms)
  stackTrace?: StackTrace;
}
```

### Error Object

```typescript
interface Error {
  message: string;
  stack: StackTrace;
  line: number;
  column: number;
  url: string;
}
```

### NetworkRequest Object

```typescript
interface NetworkRequest {
  url: string;
  status: number;
  statusText: string;
  mimeType: string;
  headers: Record<string, string>;
  timing: {
    receiveHeadersEnd: number; // Milliseconds
  };
}
```

### Performance Object

```typescript
interface Performance {
  domContentLoaded: number;    // Milliseconds
  loadComplete: number;        // Milliseconds
  domInteractive: number;      // Milliseconds
  transferSize: number;        // Bytes
  resourceCount: number;       // Count
}
```

### StackTrace Object

```typescript
interface StackTrace {
  callFrames: CallFrame[];
}

interface CallFrame {
  functionName: string;
  url: string;
  lineNumber: number;
  columnNumber: number;
}
```

---

## Integration Patterns

### Pattern 1: Simple Test Execution

```python
async def simple_test():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        description="Simple Test"
    )

    results = await bridge.wait_for_results(test_id)
    print(bridge.format_results(results))

    await bridge.disconnect()
```

### Pattern 2: Test with Actions

```python
async def automated_test():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com/login",
        actions=[
            {"type": "input", "selector": "#username", "value": "test"},
            {"type": "input", "selector": "#password", "value": "pass"},
            {"type": "click", "selector": "#submit"}
        ],
        description="Login Test"
    )

    results = await bridge.wait_for_results(test_id)
    await bridge.disconnect()
```

### Pattern 3: Batch Testing

```python
async def batch_tests():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_cases = [
        {"url": "https://example.com/page1", "description": "Test 1"},
        {"url": "https://example.com/page2", "description": "Test 2"},
        {"url": "https://example.com/page3", "description": "Test 3"}
    ]

    for test_case in test_cases:
        test_id = await bridge.start_test(**test_case)
        results = await bridge.wait_for_results(test_id)
        # Process results

    await bridge.disconnect()
```

### Pattern 4: Error Handling

```python
async def robust_test():
    bridge = ClaudeCodeBridge()

    try:
        await bridge.connect()
        test_id = await bridge.start_test(
            url="https://example.com",
            description="Robust Test"
        )

        results = await bridge.wait_for_results(test_id, timeout=60)

        if results is None:
            raise TimeoutError("Test timed out")

        return results

    except Exception as e:
        print(f"Error: {e}")
        return None

    finally:
        await bridge.disconnect()
```

### Pattern 5: Custom Processing

```python
async def custom_processing():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        description="Custom Processing Test"
    )

    results = await bridge.wait_for_results(test_id)

    # Custom analysis
    if results:
        errors = results.get('errors', [])
        network = results.get('network', [])
        performance = results.get('performance', {})

        # Process data
        custom_report = {
            "error_count": len(errors),
            "api_calls": len([r for r in network if '/api/' in r['url']]),
            "load_time": performance.get('loadComplete', 0),
            "status": "PASS" if len(errors) == 0 else "FAIL"
        }

        print(custom_report)

    await bridge.disconnect()
```

---

## Rate Limits and Quotas

### Current Limits

**No enforced limits** in current version.

**Recommended Limits**:
- Max concurrent tests: 20 per instance
- Max test timeout: 300 seconds
- Max actions per test: 100
- WebSocket message size: 10MB

### Future Enhancements

Planned rate limiting:
- Per-client request limits
- Connection pooling
- Queue management
- Priority-based execution

---

## Versioning

**API Version**: 1.0.0

**Compatibility**:
- Server: 1.0.0+
- Extension: 1.0.0+
- Python Client: 1.0.0+
- MCP Server: 1.0.0+

**Breaking Changes**: None in 1.x series

**Changelog**: See [CHANGES.md](../CHANGES.md)

---

## Support and Resources

### Documentation

- [User Guide](USER_GUIDE.md) - Usage examples
- [Deployment Guide](DEPLOYMENT_GUIDE.md) - Production setup
- [Operations Manual](OPERATIONS_MANUAL.md) - Day-to-day operations

### Examples

- Python client examples in `claude-code-client/`
- Integration patterns above
- Test templates in User Guide

### Getting Help

- Review documentation
- Check FAQ in User Guide
- Examine error codes above
- Consult troubleshooting guides

---

**Document Version**: 1.0.0
**Last Updated**: 2025-10-10
**API Stability**: Stable (1.x)
