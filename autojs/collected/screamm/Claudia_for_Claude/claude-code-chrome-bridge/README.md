# Claude Code Chrome Bridge

**Version**: 1.0.0
**Status**: Production Ready
**License**: MIT

A comprehensive bridge system connecting Claude Code with Chrome browsers for automated web application testing, providing dual-mode execution with intelligent fallback capabilities.

---

## Overview

Claude Code Chrome Bridge enables AI-powered web application testing through seamless Chrome browser integration. The system supports both manual and automated test execution with real-time data collection for logs, errors, network activity, and performance metrics.

### Key Features

- **CLI Testing Tool**: Fully automatic browser testing with zero setup (`chrome-test`)
- **Dual-Mode Execution**: Chrome Extension (primary) + MCP-Chrome/Playwright (fallback)
- **Intelligent Fallback**: Automatic path selection with recovery management
- **Real-time Data Collection**: Console logs, JavaScript errors, network requests, performance metrics
- **Setup Wizard**: Interactive configuration tool (`claude-bridge`)
- **Flexible Testing**: CLI, Web UI, Python, and MCP integration
- **MCP Integration**: Native Claude Code support via Model Context Protocol
- **Cross-Platform**: Windows, macOS, and Linux support
- **CI/CD Ready**: Headless mode perfect for automated pipelines

---

## Architecture

```
┌─────────────────────┐
│   Claude Code       │  AI Testing Assistant
│   MCP Client        │
└──────────┬──────────┘
           │
           │ stdio (MCP Protocol)
           ▼
┌─────────────────────┐
│   MCP Server        │  Bridge Orchestration
│   (Node.js)         │
└──────────┬──────────┘
           │
           │ Auto-starts
           ▼
┌─────────────────────┐
│   Bridge Server     │  WebSocket Hub
│   (Express/WS)      │
└─────────┬───────────┘
          │
    ┌─────┴─────┬──────────────┐
    │           │              │
    ▼           ▼              ▼
┌────────┐  ┌────────┐  ┌──────────┐
│Web UI  │  │Chrome  │  │MCP-Chrome│
│Browser │  │Ext.    │  │Playwright│
└────────┘  └────────┘  └──────────┘
```

### Components

| Component | Technology | Purpose | Port |
|-----------|-----------|---------|------|
| **MCP Server** | Node.js | Claude Code integration | stdio |
| **Bridge Server** | Express + WebSocket | Connection hub | 3000/8080 |
| **Web UI** | HTML/CSS/JS | Test management interface | 3000 |
| **Chrome Extension** | Manifest V3 | Browser automation | - |
| **MCP-Chrome** | Playwright | Fallback execution | - |
| **Python Client** | websockets | Test creation library | - |

---

## Quick Start

### Prerequisites

- **Node.js** 18+ ([Download](https://nodejs.org/))
- **Python** 3.9+ ([Download](https://www.python.org/))
- **Chrome/Chromium** Browser (latest)

### Installation

**Quick Install with Setup Wizard:**

```bash
# Clone repository
git clone https://github.com/screamm/Claudia_for_Claude.git
cd Claudia_for_Claude/claude-code-chrome-bridge

# Install dependencies
npm install

# Install Playwright browsers
npx playwright install chromium

# Run setup wizard
npm run setup
```

The setup wizard will:
- ✅ Verify prerequisites (Node.js version)
- ✅ Generate MCP configuration for Claude Desktop
- ✅ Show Chrome Extension installation instructions
- ✅ Provide quick start commands

**Global Installation (Optional):**

```bash
# Install globally for use across projects
npm install -g .

# Commands available everywhere
claude-bridge          # Setup wizard
chrome-test <url>      # Test any URL
```

**Manual Steps:**

1. **Install Dependencies**
   ```bash
   npm install
   npx playwright install chromium
   ```

2. **Install Chrome Extension** (Optional - for Web UI testing)
   - Open Chrome → `chrome://extensions/`
   - Enable "Developer mode" (top-right toggle)
   - Click "Load unpacked"
   - Select `chrome-extension/` directory

3. **Install Python Client** (Optional)
   ```bash
   cd claude-code-client
   pip install -r requirements.txt
   ```

📖 **See [INSTALL.md](../INSTALL.md) for comprehensive installation guide**

### Usage with Claude Code

#### Configure MCP Server

Add to your Claude Desktop configuration:

**macOS**: `~/Library/Application Support/Claude/claude_desktop_config.json`
**Windows**: `%APPDATA%\Claude\claude_desktop_config.json`

```json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": ["/absolute/path/to/mcp-server/index.js"]
    }
  }
}
```

#### Run Your First Test

In Claude Code conversation:

```
Please test https://example.com and check for errors
```

Claude will automatically:
1. Start the bridge server (if needed)
2. Create and execute the test
3. Collect data from the browser
4. Analyze results and provide insights

### Standalone Usage (Python)

```python
import asyncio
from claude_code_client.bridge_client import ClaudeCodeBridge

async def test_website():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            {"type": "click", "selector": "#button"},
            {"type": "wait", "ms": 1000}
        ],
        description="Button Click Test"
    )

    results = await bridge.wait_for_results(test_id)
    report = bridge.format_results(results)
    print(report)

    await bridge.disconnect()

asyncio.run(test_website())
```

---

## Features

### Automated Browser Testing

Execute tests directly in Chrome with:
- Click elements
- Fill input fields
- Navigate pages
- Scroll to elements
- Capture screenshots

### Real-time Data Collection

Automatically capture:
- **Console Logs**: `console.log/warn/error`
- **JavaScript Errors**: Stack traces and source locations
- **Network Requests**: HTTP status, headers, timing
- **Performance Metrics**: Load times, resource counts, transfer sizes
- **User Interactions**: Click tracking, form submissions

### Dual-Mode Execution

**Extension Mode** (Primary):
- Full Chrome DevTools Protocol access
- Real-time data streaming
- Production-ready features
- Low latency

**MCP-Chrome Mode** (Fallback):
- Playwright-based automation
- Headless execution support
- Browser installation not required
- Cross-browser capable

**Intelligent Path Selection**:
```python
# Automatic fallback
test_id = await bridge.start_test(
    url="https://example.com",
    execution_mode="auto"  # Try extension, fallback to mcp-chrome
)

# Force specific mode
test_id = await bridge.start_test(
    url="https://example.com",
    execution_mode="mcp-chrome"  # Direct Playwright execution
)
```

### Test Management

- Multiple concurrent tests
- Test history and results
- Real-time status updates
- Manual and automated execution
- Result persistence and analysis

---

## Documentation

### Getting Started

- **[Quick Start Guide](QUICKSTART.md)** - Get running in 5 minutes
- **[User Guide](docs/USER_GUIDE.md)** - Comprehensive usage guide with examples
- **[Installation Guide](chrome-extension/INSTALLATION.md)** - Detailed setup instructions

### Reference

- **[API Reference](docs/API_REFERENCE.md)** - Complete API documentation
- **[MCP Tools](mcp-server/README.md)** - Claude Code integration tools
- **[WebSocket Protocol](docs/API.md)** - Real-time communication protocol

### Operations

- **[Deployment Guide](docs/DEPLOYMENT_GUIDE.md)** - Production deployment procedures
- **[Operations Manual](docs/OPERATIONS_MANUAL.md)** - Day-to-day operations guide
- **[Security Guide](SECURITY_CONFIGURATION.md)** - Security best practices

### Development

- **[Architecture Overview](docs/SETUP.md)** - System design and components
- **[Testing Guide](TESTING_COMPLETE.md)** - Test suite and quality assurance
- **[Contributing Guidelines](#contributing)** - How to contribute

---

## Use Cases

### 1. Automated Regression Testing

```python
# Test critical user flows automatically
async def regression_suite():
    tests = [
        ("Homepage Load", "https://app.com"),
        ("Login Flow", "https://app.com/login"),
        ("Dashboard", "https://app.com/dashboard")
    ]

    for name, url in tests:
        test_id = await bridge.start_test(url=url, description=name)
        results = await bridge.wait_for_results(test_id)
        validate_results(results)
```

### 2. Performance Monitoring

```python
# Monitor page performance over time
test_id = await bridge.start_test(
    url="https://app.com",
    description="Performance Check"
)

results = await bridge.wait_for_results(test_id)
performance = results['performance']

if performance['loadComplete'] > 3000:
    alert("Performance degradation detected!")
```

### 3. API Request Monitoring

```python
# Track API calls and responses
test_id = await bridge.start_test(
    url="https://app.com/dashboard",
    description="API Monitor"
)

results = await bridge.wait_for_results(test_id)
api_requests = [r for r in results['network'] if '/api/' in r['url']]

for req in api_requests:
    print(f"{req['status']} - {req['url']}")
```

### 4. Error Detection

```python
# Detect JavaScript errors in production
test_id = await bridge.start_test(
    url="https://app.com",
    description="Error Check"
)

results = await bridge.wait_for_results(test_id)

if results['errors']:
    for error in results['errors']:
        report_error(error['message'], error['stack'])
```

---

## System Requirements

### Minimum

- **OS**: Windows 10+, macOS 11+, Ubuntu 20.04+
- **CPU**: 2 cores
- **RAM**: 4GB
- **Storage**: 2GB free space
- **Node.js**: 18.0.0+
- **Python**: 3.9+ (optional, for client library)
- **Browser**: Chrome/Chromium 116+

### Recommended

- **OS**: Latest stable release
- **CPU**: 4+ cores
- **RAM**: 8GB+
- **Storage**: 10GB free space
- **Node.js**: 20.x LTS
- **Python**: 3.11+
- **Browser**: Latest Chrome

---

## Project Structure

```
claude-code-chrome-bridge/
├── mcp-server/              # MCP Server (Claude Code integration)
│   ├── index.js            # Main MCP server
│   ├── client.js           # Bridge client wrapper
│   ├── enhanced-bridge-client.js  # Dual-mode client
│   ├── server-manager.js   # Bridge server lifecycle
│   └── recovery-manager.js # Fallback and recovery logic
├── server/                  # Bridge Server (WebSocket hub)
│   └── server.js           # Express + WebSocket server
├── web-ui/                  # Web Interface
│   ├── index.html          # Dashboard UI
│   ├── app.js              # Client logic
│   └── styles.css          # Styling
├── chrome-extension/        # Chrome Extension
│   ├── manifest.json       # Extension manifest
│   ├── background.js       # Service worker
│   ├── collector.js        # Data collection
│   ├── content.js          # Content script
│   └── popup.html          # Extension popup
├── claude-code-client/      # Python Client Library
│   ├── bridge_client.py    # Python API wrapper
│   └── requirements.txt    # Python dependencies
├── docs/                    # Documentation
│   ├── USER_GUIDE.md       # User guide
│   ├── API_REFERENCE.md    # API documentation
│   ├── DEPLOYMENT_GUIDE.md # Deployment guide
│   └── OPERATIONS_MANUAL.md # Operations guide
└── tests/                   # Test Suite
    ├── unit/               # Unit tests
    ├── integration/        # Integration tests
    └── e2e/                # End-to-end tests
```

---

## Configuration

### Environment Variables

Create `.env` file in `server/` directory:

```bash
# Server Configuration
NODE_ENV=production
PORT=3000
WS_PORT=8080
HOST=localhost

# Logging
LOG_LEVEL=info
LOG_FILE=/var/log/chrome-bridge/server.log

# Security (Future)
ENABLE_AUTH=false
SESSION_SECRET=<your-secret-key>

# Performance
MAX_CONCURRENT_TESTS=20
TEST_RETENTION_TIME=3600000  # 1 hour in ms
```

### Chrome Extension Configuration

Edit `chrome-extension/config.js`:

```javascript
const config = {
  serverUrl: 'ws://localhost:8080',  // Bridge server URL
  reconnectDelay: 5000,              // Reconnection delay (ms)
  keepaliveInterval: 30000           // Keepalive ping interval (ms)
};
```

---

## Security

### Current Security Posture

**Designed for local development**: Binds to `localhost` by default.

**Security Measures**:
- Localhost-only binding (default)
- No remote access
- CORS restricted to localhost
- Extension permissions limited to active tabs

### Security Recommendations

For production deployment:

1. **Enable TLS/SSL**: Use `wss://` instead of `ws://`
2. **Implement Authentication**: Token-based auth (planned)
3. **Input Validation**: Sanitize all user inputs
4. **Rate Limiting**: Prevent abuse and DoS
5. **Security Headers**: CSP, X-Frame-Options, etc.

See [Security Configuration Guide](SECURITY_CONFIGURATION.md) for detailed recommendations.

### Known Security Issues

See [Security Audit Report](SECURITY_AUDIT.md) for:
- Identified vulnerabilities
- Risk assessment
- Remediation guidance
- Compliance status

**Note**: Current version prioritizes functionality over security. Production deployments require additional hardening.

---

## Performance

### Benchmarks

| Metric | Extension Mode | MCP-Chrome Mode |
|--------|---------------|-----------------|
| Latency | 50-100ms | 100-200ms |
| Test Execution | Near-native | Playwright overhead |
| Memory Usage | ~100MB base | ~150MB base |
| CPU Usage | < 10% idle | < 15% idle |

### Optimization Tips

1. **Use Extension Mode**: Faster and more feature-rich
2. **Limit Concurrent Tests**: Max 20 per instance
3. **Add Appropriate Waits**: Prevent race conditions
4. **Clear Test History**: Prevent memory buildup
5. **Use Specific Selectors**: Faster element finding

---

## Troubleshooting

### Common Issues

#### Extension Shows "Disconnected"

**Solution**:
1. Verify server is running
2. Open `chrome://extensions/`
3. Click "Reload" on extension
4. Check extension popup shows "Ansluten"

#### Test Results Not Returning

**Solution**:
- Increase timeout: `timeout=300`
- Check extension connection
- Verify target URL is accessible
- Review browser console for errors

#### Server Won't Start

**Solution**:
```bash
# Check port availability
netstat -an | grep -E '3000|8080'

# Kill conflicting process
lsof -ti:3000 | xargs kill -9

# Restart server
cd server && npm start
```

#### High Memory Usage

**Solution**:
```bash
# Restart service
systemctl restart chrome-bridge.service

# Or manually
pkill -f "node.*server.js"
cd server && npm start
```

See [Troubleshooting Guide](docs/OPERATIONS_MANUAL.md#troubleshooting) for comprehensive solutions.

---

## Development

### Running in Development Mode

```bash
# Server with auto-reload
cd server
npm run dev

# Watch mode for tests
npm run test:watch

# Extension development
# Make changes → chrome://extensions/ → Reload
```

### Running Tests

```bash
# Run all tests
npm test

# Unit tests only
npm run test:unit

# Integration tests
npm run test:integration

# E2E tests
npm run test:e2e

# Coverage report
npm test -- --coverage
```

### Code Quality

```bash
# Lint code
npm run lint

# Format code
npm run format

# Type check (if TypeScript)
npm run typecheck
```

---

## Contributing

Contributions are welcome! This is a specialized tool for Claude Code integration.

### Guidelines

1. **Test Thoroughly**: Ensure all components work together
2. **Update Documentation**: Keep docs in sync with code
3. **Follow Patterns**: Match existing code style and architecture
4. **Maintain Compatibility**: Don't break existing tests or APIs
5. **Add Tests**: Include tests for new features

### Development Workflow

1. Fork the repository
2. Create feature branch: `git checkout -b feature/your-feature`
3. Make changes and test thoroughly
4. Update documentation
5. Commit with clear messages
6. Submit pull request

### Reporting Issues

When reporting issues, include:
- System information (OS, Node version, Chrome version)
- Steps to reproduce
- Expected vs actual behavior
- Error messages and logs
- Screenshots if applicable

---

## Roadmap

### Version 1.1 (Q1 2026)

- [ ] Authentication system
- [ ] Persistent storage (PostgreSQL/MongoDB)
- [ ] Enhanced security measures
- [ ] Advanced test scheduling
- [ ] Test result analytics dashboard

### Version 1.2 (Q2 2026)

- [ ] Multi-browser support (Firefox, Safari)
- [ ] Visual regression testing
- [ ] Performance regression tracking
- [ ] CI/CD integrations (GitHub Actions, Jenkins)
- [ ] Test recording and replay

### Version 2.0 (Q3 2026)

- [ ] Cloud deployment support
- [ ] Distributed testing
- [ ] Advanced analytics and reporting
- [ ] Machine learning-powered test generation
- [ ] Enterprise features (SSO, RBAC)

---

## License

MIT License - See [LICENSE](LICENSE) file for details.

Copyright (c) 2025 Claude Code Chrome Bridge Contributors

---

## Acknowledgments

- Built for [Claude Code](https://claude.ai/) by Anthropic
- Uses [Model Context Protocol (MCP)](https://github.com/modelcontextprotocol)
- Powered by [Playwright](https://playwright.dev/) for fallback execution
- Chrome Extension based on [Manifest V3](https://developer.chrome.com/docs/extensions/mv3/)

---

## Support

### Documentation

- **[Documentation Index](docs/DOCUMENTATION_INDEX.md)** - Complete documentation navigation
- **[FAQ](docs/USER_GUIDE.md#faq)** - Frequently asked questions
- **[Troubleshooting](docs/OPERATIONS_MANUAL.md#troubleshooting)** - Common issues and solutions

### Community

- Report bugs via GitHub Issues
- Request features via GitHub Discussions
- Share test templates and patterns
- Contribute improvements via Pull Requests

### Professional Support

For enterprise deployments and custom integrations:
- Review [Deployment Guide](docs/DEPLOYMENT_GUIDE.md)
- Consult [Security Guide](SECURITY_CONFIGURATION.md)
- Follow [Operations Manual](docs/OPERATIONS_MANUAL.md)

---

## Version History

- **1.0.0** (2025-10-10) - Initial production release
  - Dual-mode execution with intelligent fallback
  - MCP integration for Claude Code
  - Chrome Extension automation
  - Web UI for test management
  - Comprehensive documentation

See [CHANGES.md](CHANGES.md) for detailed changelog.

---

**Built with ❤️ for the Claude Code community**

[Documentation](docs/) | [Quick Start](QUICKSTART.md) | [API Reference](docs/API_REFERENCE.md) | [GitHub](https://github.com/)
