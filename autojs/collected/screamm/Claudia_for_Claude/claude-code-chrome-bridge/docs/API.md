# API Reference

Complete API documentation for Claude Code Chrome Bridge.

## WebSocket API

Base URL: `ws://localhost:8080`

### Connection Flow

```
Client → Server: Connect to ws://localhost:8080
Client → Server: Register message
Server → Client: Registration confirmation
Client ↔ Server: Bidirectional communication
```

### Message Format

All messages are JSON objects:

```json
{
  "type": "message_type",
  "...": "additional fields"
}
```

---

## Client Registration

### Register as Claude Code Client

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

### Register as Web UI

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
      "timestamp": "2025-01-15T10:30:00.000Z",
      "actions": []
    }
  ]
}
```

### Register as Chrome Extension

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

---

## Test Management

### Start Test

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
    "timestamp": "2025-01-15T10:30:00.000Z",
    "actions": [...]
  }
}
```

### Action Types

#### Click Action
```json
{
  "type": "click",
  "selector": "css-selector"
}
```

#### Input Action
```json
{
  "type": "input",
  "selector": "css-selector",
  "value": "text to input"
}
```

#### Wait Action
```json
{
  "type": "wait",
  "ms": 1000
}
```

#### Scroll Action
```json
{
  "type": "scroll",
  "selector": "css-selector"
}
```

#### Screenshot Action
```json
{
  "type": "screenshot"
}
```

---

## Test Results

### Submit Test Results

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
        "timestamp": 1705318200000,
        "stackTrace": null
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
        "headers": {...},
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

**Broadcast to Web UI**:
```json
{
  "type": "test_completed",
  "testId": "550e8400-e29b-41d4-a716-446655440000",
  "results": {...}
}
```

### Result Object Structure

#### Logs Array
```json
{
  "type": "log" | "warn" | "error",
  "args": ["message", "value"],
  "timestamp": 1705318200000,
  "stackTrace": {
    "callFrames": [
      {
        "functionName": "handleClick",
        "url": "https://example.com/app.js",
        "lineNumber": 42,
        "columnNumber": 10
      }
    ]
  }
}
```

#### Errors Array
```json
{
  "message": "Error message",
  "stack": {
    "callFrames": [...]
  },
  "line": 42,
  "column": 10,
  "url": "https://example.com/app.js"
}
```

#### Network Array
```json
{
  "url": "https://api.example.com/endpoint",
  "status": 404,
  "statusText": "Not Found",
  "mimeType": "application/json",
  "headers": {
    "content-type": "application/json"
  },
  "timing": {
    "receiveHeadersEnd": 250.5
  }
}
```

#### Performance Object
```json
{
  "domContentLoaded": 250.3,
  "loadComplete": 450.7,
  "domInteractive": 200.1,
  "transferSize": 123456,
  "resourceCount": 25
}
```

---

## Utility Messages

### Ping/Pong

**Direction**: Any → Server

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

### Get Test Data

**Direction**: Any → Server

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
    "timestamp": "2025-01-15T10:30:00.000Z",
    "actions": [...]
  }
}
```

### Error Response

**Direction**: Server → Client

```json
{
  "type": "error",
  "message": "Error description"
}
```

---

## REST API

Base URL: `http://localhost:3000`

### Health Check

**Endpoint**: `GET /api/health`

**Response**:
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

### List All Tests

**Endpoint**: `GET /api/tests`

**Response**:
```json
{
  "tests": [
    {
      "testId": "uuid",
      "url": "https://example.com",
      "description": "Test description",
      "status": "pending",
      "timestamp": "2025-01-15T10:30:00.000Z",
      "actions": [...]
    }
  ]
}
```

### Get Specific Test

**Endpoint**: `GET /api/tests/:testId`

**Response**:
```json
{
  "test": {
    "testId": "uuid",
    "url": "https://example.com",
    "description": "Test description",
    "status": "completed",
    "timestamp": "2025-01-15T10:30:00.000Z",
    "completedAt": "2025-01-15T10:35:00.000Z",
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

**Error Response** (404):
```json
{
  "error": "Test not found"
}
```

### Submit Results via REST

**Endpoint**: `POST /api/results`

**Request Body**:
```json
{
  "testId": "550e8400-e29b-41d4-a716-446655440000",
  "results": {
    "logs": [...],
    "errors": [...],
    "network": [...],
    "performance": {...}
  }
}
```

**Response**:
```json
{
  "success": true,
  "message": "Results received"
}
```

**Error Response** (400):
```json
{
  "error": "Missing testId or results"
}
```

---

## Python Client API

### ClaudeCodeBridge Class

#### Initialize

```python
from bridge_client import ClaudeCodeBridge

bridge = ClaudeCodeBridge(server_url="ws://localhost:8080")
```

#### Connect

```python
async def connect(self) -> bool
```

**Returns**: `True` if connection successful

**Example**:
```python
connected = await bridge.connect()
```

#### Start Test

```python
async def start_test(
    self,
    url: str,
    actions: list = None,
    description: str = "Web Application Test"
) -> str | None
```

**Parameters**:
- `url`: Target website URL
- `actions`: List of action dictionaries (optional)
- `description`: Test description

**Returns**: Test ID (UUID string) or `None` on failure

**Example**:
```python
test_id = await bridge.start_test(
    url="https://example.com",
    actions=[
        {"type": "click", "selector": "#button"},
        {"type": "wait", "ms": 1000}
    ],
    description="Button Click Test"
)
```

#### Wait for Results

```python
async def wait_for_results(
    self,
    test_id: str,
    timeout: int = 300
) -> dict | None
```

**Parameters**:
- `test_id`: Test identifier
- `timeout`: Maximum wait time in seconds (default: 300)

**Returns**: Results dictionary or `None` on timeout

**Example**:
```python
results = await bridge.wait_for_results(test_id, timeout=120)
```

#### Format Results

```python
def format_results(self, results: dict) -> str
```

**Parameters**:
- `results`: Raw test results dictionary

**Returns**: Human-readable formatted report string

**Example**:
```python
report = bridge.format_results(results)
print(report)
```

#### Disconnect

```python
async def disconnect(self) -> None
```

**Example**:
```python
await bridge.disconnect()
```

---

## Error Handling

### Connection Errors

**WebSocket Connection Failed**:
- Server not running
- Incorrect server URL
- Firewall blocking connection
- Network issues

**Mitigation**:
```python
try:
    connected = await bridge.connect()
    if not connected:
        print("Failed to connect")
except Exception as e:
    print(f"Connection error: {e}")
```

### Test Execution Errors

**Test Failure**:
```json
{
  "error": "Test execution failed",
  "stack": "...",
  "partialData": {
    "logs": [...],
    "errors": [...]
  }
}
```

**Handling**:
```python
results = await bridge.wait_for_results(test_id)
if results and "error" in results:
    print(f"Test failed: {results['error']}")
```

### Timeout Errors

**No Results Received**:
- Test execution took too long
- Extension disconnected
- Network interruption

**Handling**:
```python
results = await bridge.wait_for_results(test_id, timeout=60)
if results is None:
    print("Test timed out")
```

---

## Rate Limits

Current implementation has no rate limits, but recommended practices:

- **Max concurrent tests**: 5 per client
- **Test timeout**: 300 seconds default
- **Reconnection delay**: 5 seconds between attempts
- **Message size**: No enforced limit (practical: <10MB)

---

## Versioning

API Version: 1.0.0

**Compatibility**:
- Server: 1.0.0
- Extension: 1.0.0
- Python Client: 1.0.0

**Breaking Changes**: None yet

---

## Examples

### Complete Test Flow

```python
import asyncio
from bridge_client import ClaudeCodeBridge

async def full_test():
    # Initialize
    bridge = ClaudeCodeBridge()

    # Connect
    if not await bridge.connect():
        return

    # Start test
    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            {"type": "click", "selector": "#login"},
            {"type": "input", "selector": "#email", "value": "test@example.com"},
            {"type": "input", "selector": "#password", "value": "password123"},
            {"type": "click", "selector": "#submit"}
        ],
        description="Login Test"
    )

    # Wait for results
    results = await bridge.wait_for_results(test_id)

    # Format and display
    if results:
        report = bridge.format_results(results)
        print(report)

    # Disconnect
    await bridge.disconnect()

asyncio.run(full_test())
```

---

## Security Considerations

- **Localhost Only**: Server binds to localhost by default
- **No Authentication**: Designed for local development only
- **CORS Enabled**: All origins allowed for local testing
- **Extension Permissions**: Requires debugger and all_urls permissions

**Production Use**: Not recommended without additional security measures.
