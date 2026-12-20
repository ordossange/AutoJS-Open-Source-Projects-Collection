# Claudia for Claude

A comprehensive Chrome automation bridge system for Claude Code, enabling AI-powered web application testing and browser automation.

## Overview

This project provides seamless integration between Claude Code and Chrome browsers through a dual-mode execution system with intelligent fallback capabilities. Test web applications, monitor performance, detect errors, and automate browser interactions directly from Claude Code conversations.

## Features

- **CLI Tool**: Fully automatic testing tool for instant results (no setup needed)
- **Dual-Mode Execution**: Chrome Extension (primary) + MCP-Chrome (fallback) for maximum reliability
- **Real-Time Data Collection**: Console logs, JavaScript errors, network activity, and performance metrics
- **MCP Integration**: Native Claude Code support via Model Context Protocol
- **Web UI**: Test management dashboard for manual execution
- **Python Client**: Programmatic test creation and execution
- **Cross-Platform**: Windows, macOS, and Linux support
- **Headless Mode**: Run tests without visible browser for CI/CD integration

## Quick Start

### Prerequisites

- Node.js 18+
- Python 3.9+ (optional)
- Chrome/Chromium browser

### Installation

**Method 1: Quick Install (Recommended)**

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

The setup wizard will guide you through:
- ✅ Prerequisites verification
- ✅ Claude Desktop configuration
- ✅ Chrome Extension installation steps
- ✅ Quick start commands

**Method 2: Global Installation (For Multiple Projects)**

```bash
# Clone and install globally
git clone https://github.com/screamm/Claudia_for_Claude.git
cd Claudia_for_Claude/claude-code-chrome-bridge
npm install -g .

# Run setup wizard
claude-bridge

# Install Playwright
npx playwright install chromium

# Test from anywhere
chrome-test https://example.com "Quick test"
```

📖 **For detailed installation guide, see [INSTALL.md](INSTALL.md)**

### Configure Claude Code

Add to Claude Desktop configuration:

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

### Usage

#### Option 1: Claude Desktop Integration

In Claude Desktop conversation:

```
Please test https://example.com and check for errors
```

Claude will automatically execute the test and provide detailed analysis.

#### Option 2: Direct CLI Testing (Recommended for Claude Code)

For immediate testing from command line or Claude Code CLI:

```bash
# Install Playwright browsers (one-time setup)
cd claude-code-chrome-bridge
npm install
npx playwright install chromium

# Run automated test (fully automatic, no manual steps)
node cli-test-auto.js https://example.com "Test description"

# Examples:
node cli-test-auto.js http://localhost:3000 "Test my app"
node cli-test-auto.js https://myapp.com "Production check"
```

**Features:**
- Fully automatic - no browser interaction needed
- Runs in headless mode by default
- Returns comprehensive report with errors, logs, performance metrics
- Perfect for CI/CD pipelines and automated testing
- Works standalone without Chrome Extension or MCP server

## Project Structure

```
Claudia_for_Claude/
└── claude-code-chrome-bridge/   # Main project directory
    ├── mcp-server/              # MCP Server for Claude Code integration
    ├── server/                  # Bridge Server (WebSocket hub)
    ├── chrome-extension/        # Chrome Extension
    ├── web-ui/                  # Web management interface
    ├── claude-code-client/      # Python client library
    ├── tests/                   # Test suite
    └── docs/                    # Comprehensive documentation
```

## Documentation

### Getting Started
- **[Installation Guide](INSTALL.md)** - Comprehensive installation instructions
- **[Quick Start Guide](claude-code-chrome-bridge/QUICKSTART.md)** - Get running in 5 minutes
- **[Setup Wizard](claude-code-chrome-bridge/bin/setup.js)** - Interactive configuration tool

### User Guides
- **[User Guide](claude-code-chrome-bridge/docs/USER_GUIDE.md)** - Usage examples and patterns
- **[Complete Documentation](claude-code-chrome-bridge/README.md)** - Full system documentation
- **[Known Issues](KNOWN_ISSUES.md)** - Current limitations and troubleshooting

### Technical Documentation
- **[API Reference](claude-code-chrome-bridge/docs/API_REFERENCE.md)** - Complete API documentation
- **[Test Report](TEST_REPORT.md)** - Comprehensive testing analysis
- **[Executive Summary](EXECUTIVE_SUMMARY.md)** - Production readiness assessment
- **[Improvement Recommendations](IMPROVEMENT_RECOMMENDATIONS.md)** - Prioritized enhancements

### Operations
- **[Deployment Guide](claude-code-chrome-bridge/docs/DEPLOYMENT_GUIDE.md)** - Production deployment
- **[Security Guide](claude-code-chrome-bridge/SECURITY_CONFIGURATION.md)** - Security best practices

## Use Cases

### Automated Testing with CLI (Simplest)
```bash
# Test your application after making changes
node cli-test-auto.js http://localhost:3000 "Test after bug fix"

# Run in CI/CD pipeline
node cli-test-auto.js https://staging.myapp.com "Pre-deployment test"

# Check production health
node cli-test-auto.js https://myapp.com "Production health check"
```

### Automated Testing with Python Client
```python
# Execute regression test suite
test_id = await bridge.start_test(
    url="https://app.com",
    actions=[
        {"type": "click", "selector": "#login-button"},
        {"type": "fill", "selector": "#email", "value": "test@example.com"}
    ]
)
```

### Performance Monitoring
```bash
# CLI: Monitor page load performance
node cli-test-auto.js https://myapp.com "Performance check"
# Output includes load times, resource counts, transfer sizes
```

### Error Detection
```bash
# CLI: Detect JavaScript errors
node cli-test-auto.js https://myapp.com "Error detection"
# Report shows all console errors and stack traces
```

### Claude Code Integration Workflow
1. **Claude Code**: Makes changes to codebase
2. **Claude Code**: Runs `node cli-test-auto.js http://localhost:3000 "Test changes"`
3. **System**: Automatically tests application and returns report
4. **Claude Code**: Analyzes results and continues development
5. **User**: Gets comprehensive analysis without manual testing

## Architecture

```
┌─────────────────────┐
│   Claude Code       │  AI Testing Assistant
│   MCP Client        │
└──────────┬──────────┘
           │ MCP Protocol (stdio)
           ▼
┌─────────────────────┐
│   MCP Server        │  Bridge Orchestration
│   (Node.js)         │
└──────────┬──────────┘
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

## System Requirements

### Minimum
- OS: Windows 10+, macOS 11+, Ubuntu 20.04+
- CPU: 2 cores
- RAM: 4GB
- Node.js: 18.0.0+
- Chrome/Chromium 116+

### Recommended
- CPU: 4+ cores
- RAM: 8GB+
- Node.js: 20.x LTS
- Latest Chrome

## Available Commands

After installation, you can use these commands:

### Global Commands (if installed globally)
```bash
# Setup wizard - guides through configuration
claude-bridge

# Test any URL instantly
chrome-test https://example.com "Test description"

# Examples
chrome-test http://localhost:3000 "Test my app"
chrome-test https://myapp.com "Production check"
```

### NPM Scripts (local installation)
```bash
# Run setup wizard
npm run setup

# Start bridge server
npm start

# Run tests
npm test
```

### Direct Execution
```bash
# Automatic browser testing (Playwright)
node cli-test-auto.js <url> "description"

# Extension-based testing (requires extension)
node cli-test.js <url> "description"

# Start MCP server
node mcp-server/index.js

# Start bridge server
node server/server.js
```

## FAQ

**Q: Which testing mode should I use?**
A: Use `cli-test-auto.js` (Playwright mode) for automatic CLI testing. It's production-ready and requires no manual steps.

**Q: Do I need the Chrome Extension?**
A: No, the extension is optional. The CLI tool works standalone via Playwright. The extension is useful for manual testing via Web UI.

**Q: Can I use this in CI/CD pipelines?**
A: Yes! The Playwright mode runs in headless mode by default, perfect for automated pipelines.

**Q: How do I integrate with Claude Desktop?**
A: Run `claude-bridge` setup wizard, add the MCP config to Claude Desktop, and restart. Then Claude can run tests automatically.

**Q: What data does it collect?**
A: JavaScript errors, console logs, network requests, performance metrics. All displayed in the test report.

## Contributing

Contributions are welcome! Please follow these guidelines:

1. Test thoroughly across all components
2. Update documentation to match code changes
3. Follow existing code style and patterns
4. Add tests for new features
5. Submit pull requests with clear descriptions

## Security

**Designed for local development**: Currently optimized for localhost usage.

For production deployment:
- Enable TLS/SSL (`wss://` instead of `ws://`)
- Implement authentication (planned)
- Configure rate limiting
- Review [Security Guide](claude-code-chrome-bridge/SECURITY_CONFIGURATION.md)

## License

MIT License - See [LICENSE](LICENSE) file for details.

## Support

- **Documentation**: [docs/](claude-code-chrome-bridge/docs/)
- **Issues**: Report via GitHub Issues
- **Discussions**: Feature requests and community discussions

## Acknowledgments

- Built for [Claude Code](https://claude.ai/) by Anthropic
- Uses [Model Context Protocol (MCP)](https://github.com/modelcontextprotocol)
- Powered by [Playwright](https://playwright.dev/) for fallback execution
- Chrome Extension based on Manifest V3

---

**Version**: 1.0.0
**Status**: Production Ready
**License**: MIT

For detailed documentation, see [claude-code-chrome-bridge/README.md](claude-code-chrome-bridge/README.md)
