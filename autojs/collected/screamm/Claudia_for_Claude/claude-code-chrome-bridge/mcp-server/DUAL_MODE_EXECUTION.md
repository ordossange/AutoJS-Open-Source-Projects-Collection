# Dual-Mode Execution System

## Overview

The MCP Server now supports **dual-mode execution** for browser testing, providing seamless fallback between two execution paths:

1. **Extension Mode (Primary)**: Uses Claude for Chrome extension via WebSocket bridge
2. **MCP-Chrome Mode (Fallback)**: Direct browser automation using Puppeteer

This architecture ensures high availability and reliability by automatically falling back to direct browser control when the extension is unavailable.

## Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                     Enhanced Bridge Client                       │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │            Automatic Path Selection Logic                   │ │
│  │  • Health checking                                          │ │
│  │  • Availability detection                                   │ │
│  │  • Performance monitoring                                   │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                   │
│  ┌──────────────────┐              ┌─────────────────────────┐  │
│  │  Extension Path  │              │   MCP-Chrome Path       │  │
│  │  ──────────────  │              │   ───────────────       │  │
│  │  • WebSocket     │              │   • Puppeteer           │  │
│  │  • Bridge Server │    Fallback  │   • Chrome DevTools     │  │
│  │  • Extension     │◄─────────────│   • Direct Control      │  │
│  │  • Web UI        │              │   • No Extension        │  │
│  └──────────────────┘              └─────────────────────────┘  │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │               Recovery Manager                              │ │
│  │  • Error classification                                     │ │
│  │  • Retry logic with exponential backoff                    │ │
│  │  • Fallback triggering                                     │ │
│  │  • Statistics and pattern analysis                         │ │
│  └────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────┘
```

## Components

### 1. Enhanced Bridge Client (`enhanced-bridge-client.js`)

Unified execution client that:
- Manages dual-mode execution
- Performs automatic path selection
- Coordinates health checking
- Handles intelligent recovery
- Maintains execution statistics

**Key Methods:**
- `executeTest()` - Execute with automatic path selection
- `executeViaExtension()` - Extension-specific execution
- `executeViaMcpChrome()` - Direct browser execution
- `checkAvailability()` - Health check both paths
- `forcePath()` - Override automatic selection
- `getStatus()` - Comprehensive status information

### 2. MCP Chrome Integration (`mcp-chrome-integration.js`)

Direct browser automation using Puppeteer:
- Launches and manages Chrome instances
- Executes test actions via CDP
- Monitors console logs and errors
- Tracks network requests
- Collects performance metrics
- Automatic cleanup and resource management

**Key Features:**
- Headless and headed mode support
- Full action set implementation (click, input, wait, scroll, screenshot)
- Comprehensive result collection
- Network monitoring and error tracking
- Performance metrics (FCP, DOM load, etc.)

### 3. Recovery Manager (`recovery-manager.js`)

Intelligent error handling and recovery:
- **Error Classification**: Categorizes errors (transient, permanent, timeout, network, configuration)
- **Recovery Strategies**: Retry, fallback, fail, reconfigure
- **Retry Logic**: Exponential backoff with configurable limits
- **Statistics Tracking**: Records all attempts for analysis
- **Pattern Analysis**: Identifies frequent errors and recommends improvements

**Error Classifications:**
- `TRANSIENT`: Temporary errors (retry recommended)
- `PERMANENT`: Permanent failures (fallback required)
- `TIMEOUT`: Timeout errors (retry with increased timeout)
- `NETWORK`: Network issues (retry, then fallback)
- `CONFIGURATION`: Config problems (fallback or fail)

## Usage

### Basic Test (Auto Mode)

```javascript
// Automatically tries extension first, falls back to mcp-chrome if needed
{
  "url": "https://example.com",
  "actions": [
    { "type": "click", "selector": "#button" },
    { "type": "input", "selector": "#field", "value": "test" }
  ]
}
```

### Force Specific Path

```javascript
// Use only extension
{
  "url": "https://example.com",
  "execution_mode": "extension"
}

// Use only mcp-chrome
{
  "url": "https://example.com",
  "execution_mode": "mcp-chrome"
}
```

### Enable Forced Fallback Mode

```javascript
// Force all tests to use mcp-chrome
chrome_bridge_force_fallback({ enable: true })

// Disable forced mode
chrome_bridge_force_fallback({ enable: false })
```

### Check System Status

```javascript
// Basic status
chrome_bridge_status()

// Detailed status with recovery statistics
chrome_bridge_status({ detailed: true })
```

## Execution Flow

### Success Path (Extension)

```
1. Check availability → Extension available
2. Connect to bridge server
3. Create test via WebSocket
4. Extension executes test
5. Results returned via WebSocket
6. Format and return results
```

### Fallback Path (Extension → MCP-Chrome)

```
1. Try extension → Connection failed
2. Classify error → PERMANENT (extension not connected)
3. Determine strategy → FALLBACK to mcp-chrome
4. Initialize Puppeteer browser
5. Execute test via CDP
6. Collect results and cleanup
7. Format and return results
```

### Retry Path (Transient Error)

```
1. Try extension → Timeout error
2. Classify error → TIMEOUT
3. Determine strategy → RETRY with increased timeout
4. Wait (exponential backoff)
5. Retry execution
6. Success or continue recovery
```

## Configuration

### Retry Configuration

```javascript
{
  maxRetries: 3,
  baseDelay: 1000,       // ms
  maxDelay: 30000,       // ms
  exponentialBase: 2
}
```

### Execution Modes

- `auto` (default): Try extension first, fallback to mcp-chrome
- `extension`: Use only extension (fail if unavailable)
- `mcp-chrome`: Use only direct browser automation

### Path Preferences

```javascript
enhancedClient.setPreferredPath('auto')      // Smart selection
enhancedClient.setPreferredPath('extension') // Prefer extension
enhancedClient.setPreferredPath('mcp-chrome') // Prefer direct
```

## Status Information

The `chrome_bridge_status` tool provides comprehensive information:

### Basic Status
- Server running status
- Connection states (Claude Code, Web UI, Extension)
- Execution path availability
- Latency measurements
- Recommended path

### Detailed Status (with `detailed: true`)
- Recovery statistics (total tests, success rate, fallback usage)
- Error patterns (frequent errors, failure paths)
- Recommendations based on patterns
- Configuration (preferred path, force mode)

## Performance Characteristics

### Extension Mode
- **Latency**: Low (~100-300ms)
- **Reliability**: High (when extension connected)
- **Setup**: Requires extension installation
- **Visibility**: Can use existing browser

### MCP-Chrome Mode
- **Latency**: Medium (~500-1000ms browser startup)
- **Reliability**: Very high (no dependencies)
- **Setup**: Only requires Puppeteer/Chrome
- **Visibility**: Launches new browser window

## Error Handling

### Automatic Recovery

1. **Transient errors**: Retry with exponential backoff
2. **Network errors**: Retry 2x, then fallback
3. **Timeout errors**: Retry with increased timeout
4. **Extension errors**: Immediate fallback to mcp-chrome
5. **Configuration errors**: Fallback or fail based on path

### Manual Recovery

- Use `chrome_bridge_force_fallback` to bypass extension
- Check `chrome_bridge_status` for diagnostics
- Review recovery statistics for patterns
- Adjust retry configuration if needed

## Best Practices

1. **Default to Auto Mode**: Let the system choose the best path
2. **Monitor Statistics**: Use detailed status to identify issues
3. **Force Fallback When Needed**: If extension consistently fails
4. **Increase Timeouts**: For slow-loading applications
5. **Review Recommendations**: System provides actionable insights

## Troubleshooting

### Extension Path Not Available

```
Extension: ✗ Not available
Error: Connection refused

Solution:
1. Check if bridge server is running
2. Verify extension is installed
3. Use mcp-chrome mode as alternative
```

### MCP-Chrome Path Not Available

```
MCP-Chrome: ✗ Not available
Error: Failed to launch browser

Solution:
1. Install Chrome/Chromium
2. Run: npm install puppeteer
3. Check system resources
```

### Both Paths Unavailable

```
Recommended: extension
Reason: Default to extension (will retry if needed)

Solution:
1. Start bridge server: cd server && node server.js
2. Install extension from chrome-extension/
3. Ensure Chrome is installed for fallback
```

## Migration from Legacy Mode

The original `chrome_bridge_test` tool remains fully backward compatible:

```javascript
// Old usage (still works)
chrome_bridge_test({
  url: "https://example.com",
  timeout: 300
})

// New usage (with execution mode)
chrome_bridge_test({
  url: "https://example.com",
  timeout: 300,
  execution_mode: "auto"
})
```

No changes required to existing integrations.

## Future Enhancements

- [ ] Parallel test execution across both paths
- [ ] Advanced load balancing
- [ ] Cached browser instances for faster startup
- [ ] Distributed execution support
- [ ] Recording and replay capabilities
- [ ] Visual regression testing
- [ ] Accessibility testing integration

## Dependencies

- `@modelcontextprotocol/sdk`: ^0.5.0 (MCP server framework)
- `ws`: ^8.14.2 (WebSocket communication)
- `puppeteer`: ^22.0.0 (Browser automation)

## Installation

```bash
cd mcp-server
npm install
```

Puppeteer will automatically download Chromium during installation.

## Examples

See `test-mcp.js` for complete examples and usage patterns.
