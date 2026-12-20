# Chrome Bridge Test Suite

Comprehensive test suite for the Claude Code Chrome Bridge system with >95% code coverage.

## Test Structure

```
tests/
├── unit/                      # Unit tests for individual modules
│   ├── mcp-server/
│   │   ├── enhanced-bridge-client.test.js
│   │   ├── recovery-manager.test.js
│   │   └── server-manager.test.js
│   └── server/
│       ├── connection-manager.test.js
│       ├── test-orchestrator.test.js
│       └── fallback-coordinator.test.js
├── integration/               # Integration tests for component interactions
│   ├── websocket-communication.test.js
│   ├── mcp-server-bridge.test.js
│   ├── fallback-execution.test.js
│   └── keepalive-lifecycle.test.js
├── e2e/                       # End-to-end tests for complete workflows
│   ├── full-automation-flow.test.js
│   ├── extension-auto-execution.test.js
│   ├── fallback-recovery.test.js
│   └── concurrent-tests.test.js
└── helpers/                   # Test utilities and helpers
    ├── mock-websocket.js
    ├── mock-chrome-api.js
    ├── test-server.js
    └── assertions.js
```

## Running Tests

### All Tests
```bash
npm test
```

### Unit Tests Only
```bash
npm run test:unit
```

### Integration Tests Only
```bash
npm run test:integration
```

### E2E Tests Only
```bash
npm run test:e2e
```

### Watch Mode
```bash
npm run test:watch
```

### Coverage Report
```bash
npm test -- --coverage
```

## Test Coverage Requirements

- **Global Coverage**: >95% for all metrics
  - Branches: >95%
  - Functions: >95%
  - Lines: >95%
  - Statements: >95%

## Test Scenarios

### Unit Tests
- [x] WebSocket connection management
- [x] Message routing and handling
- [x] Test state management
- [x] Error handling and recovery
- [x] Keepalive mechanisms
- [x] Reconnection logic

### Integration Tests
- [x] Extension ↔ Bridge communication
- [x] MCP Server ↔ Bridge communication
- [x] Fallback execution flows
- [x] Service worker lifecycle
- [x] Multi-client coordination

### E2E Tests
- [x] Claude Code → Extension → Results
- [x] Browser start → Test execution → Completion
- [x] Extension failure → MCP-Chrome recovery
- [x] Concurrent test execution

## Key Test Patterns

### 1. WebSocket Communication Testing
```javascript
const { MockWebSocket } = require('../helpers/mock-websocket');
const ws = new MockWebSocket('ws://test');
ws.simulateMessage({ type: 'test', data: 'value' });
```

### 2. Chrome API Mocking
```javascript
const { setupChromeMock } = require('../helpers/mock-chrome-api');
setupChromeMock();
const tab = await chrome.tabs.create({ url: 'https://example.com' });
```

### 3. Async Test Utilities
```javascript
const { waitFor, waitForValue } = require('../helpers/assertions');
await waitFor(() => connection.isReady(), 5000);
```

## Performance Benchmarks

### Key Operations
- WebSocket connection: <200ms
- Message routing: <10ms
- Test creation: <50ms
- Extension auto-execution: <500ms
- Fallback trigger: <100ms

## Failure Scenarios Tested

1. **Extension Disconnection**
   - Service worker suspension
   - Network interruption
   - Extension crash

2. **Bridge Server Failures**
   - Server restart
   - Port conflicts
   - Memory exhaustion

3. **WebSocket Edge Cases**
   - Reconnection storms
   - Message queue overflow
   - Partial message delivery

4. **Test Execution Failures**
   - Page load timeout
   - Action execution errors
   - Result delivery failure

## Test Data

### Sample Test Configuration
```json
{
  "testId": "test-123",
  "url": "https://example.com",
  "actions": [
    { "type": "click", "selector": "#button" },
    { "type": "input", "selector": "#input", "value": "test" },
    { "type": "wait", "ms": 1000 }
  ],
  "description": "Sample test"
}
```

### Sample Test Results
```json
{
  "testId": "test-123",
  "success": true,
  "logs": [],
  "errors": [],
  "network": [],
  "performance": {
    "domContentLoaded": 234,
    "loadComplete": 456
  }
}
```

## Debugging Tests

### Verbose Output
```bash
npm run test:verbose
```

### Single Test File
```bash
npx jest tests/unit/server/connection-manager.test.js
```

### Debugging in VS Code
Add to `.vscode/launch.json`:
```json
{
  "type": "node",
  "request": "launch",
  "name": "Jest Debug",
  "program": "${workspaceFolder}/node_modules/.bin/jest",
  "args": ["--runInBand", "--no-coverage"],
  "console": "integratedTerminal"
}
```

## CI/CD Integration

### GitHub Actions Example
```yaml
- name: Run Tests
  run: npm test -- --coverage --ci

- name: Upload Coverage
  uses: codecov/codecov-action@v3
  with:
    files: ./coverage/coverage-final.json
```

## Test Maintenance

- Run tests before every commit
- Update tests when changing functionality
- Add tests for bug fixes
- Review coverage reports regularly
- Clean up obsolete tests

## Troubleshooting

### Tests Hanging
- Check for missing `done()` callbacks
- Verify async/await usage
- Check timeout configurations

### Flaky Tests
- Add explicit waits for async operations
- Use `waitFor` utilities
- Avoid hardcoded timeouts

### Coverage Gaps
- Use coverage reports to find untested code
- Add tests for error paths
- Test edge cases and boundary conditions
