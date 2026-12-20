# Automatisering av Claude Code Chrome Bridge

## 🎯 Mål
Göra Chrome Bridge så automatiserat som möjligt och enkelt att installera i framtida projekt.

## 🚀 Rekommenderad Lösning: MCP Server

### Varför MCP Server?
✅ **Integreras direkt i Claude Code** - Inga extra kommandon att komma ihåg
✅ **Fungerar i alla projekt** - Installera en gång, använd överallt
✅ **Naturligt för Claude** - Används som vilket verktyg som helst
✅ **Automatisk serverhantering** - Startar/stoppar automatiskt
✅ **Claude AI Standards** - Följer Anthropics rekommendationer

### Hur det Skulle Fungera

#### För Användaren (Claude Code):
```
User: "Testa https://example.com - klicka på login-knappen"

Claude: Jag använder Chrome Bridge för att testa sidan.
        *Använder chrome_bridge_test tool*

        Test skapat! Öppna localhost:3000 för att utföra testet
        med Claude for Chrome.

        *Väntar på resultat...*

        Resultat mottaget! Jag ser att login-knappen ger ett 404-fel.
        Låt mig fixa det...
```

#### MCP Server Tools:
```json
{
  "tools": [
    {
      "name": "chrome_bridge_test",
      "description": "Create a test for Chrome browser testing",
      "inputSchema": {
        "type": "object",
        "properties": {
          "url": { "type": "string" },
          "actions": { "type": "array" },
          "description": { "type": "string" }
        }
      }
    },
    {
      "name": "chrome_bridge_status",
      "description": "Check bridge server status"
    },
    {
      "name": "chrome_bridge_results",
      "description": "Get test results",
      "inputSchema": {
        "type": "object",
        "properties": {
          "test_id": { "type": "string" }
        }
      }
    }
  ]
}
```

---

## 📋 Implementationsplan för MCP Server

### Steg 1: Skapa MCP Server Package
```
claude-chrome-bridge-mcp/
├── package.json
├── index.js (MCP server implementation)
├── server-manager.js (Hanterar bridge server)
├── client.js (WebSocket client för MCP)
└── README.md
```

### Steg 2: Server Manager
```javascript
// server-manager.js
class BridgeServerManager {
    constructor() {
        this.serverProcess = null;
        this.serverPort = 3000;
    }

    async start() {
        // Starta bridge server om den inte körs
        if (!await this.isRunning()) {
            this.serverProcess = spawn('node', ['server/server.js']);
        }
    }

    async stop() {
        if (this.serverProcess) {
            this.serverProcess.kill();
        }
    }

    async isRunning() {
        // Kontrollera om servern redan körs
        try {
            const response = await fetch(`http://localhost:${this.serverPort}/api/health`);
            return response.ok;
        } catch {
            return false;
        }
    }
}
```

### Steg 3: MCP Server Implementation
```javascript
// index.js
import { Server } from '@modelcontextprotocol/sdk/server/index.js';
import { StdioServerTransport } from '@modelcontextprotocol/sdk/server/stdio.js';
import { BridgeServerManager } from './server-manager.js';
import { BridgeClient } from './client.js';

const server = new Server({
    name: 'claude-chrome-bridge',
    version: '1.0.0'
}, {
    capabilities: {
        tools: {}
    }
});

const manager = new BridgeServerManager();
const client = new BridgeClient();

// Tool: chrome_bridge_test
server.setRequestHandler('tools/call', async (request) => {
    if (request.params.name === 'chrome_bridge_test') {
        // Starta server om behövs
        await manager.start();

        // Anslut client
        await client.connect();

        // Skapa test
        const { url, actions, description } = request.params.arguments;
        const testId = await client.startTest(url, actions, description);

        return {
            content: [{
                type: 'text',
                text: `Test created: ${testId}\n\nInstructions:\n1. Open http://localhost:3000\n2. Use Claude for Chrome to execute the test\n3. Results will be returned automatically`
            }]
        };
    }

    if (request.params.name === 'chrome_bridge_results') {
        const { test_id } = request.params.arguments;
        const results = await client.waitForResults(test_id, 300);

        return {
            content: [{
                type: 'text',
                text: JSON.stringify(results, null, 2)
            }]
        };
    }
});

// Start MCP server
const transport = new StdioServerTransport();
await server.connect(transport);
```

### Steg 4: Installation i Claude Code
```json
// ~/.claude/mcp_servers.json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": [
        "/path/to/claude-chrome-bridge-mcp/index.js"
      ]
    }
  }
}
```

### Steg 5: Användning i Claude Code
Ingen speciell kod behövs! Claude kan automatiskt använda verktyget:

```
User: "Test my website at localhost:8080"

Claude: *Använder chrome_bridge_test automatiskt*

        I've created a test for your website. Please:
        1. Open http://localhost:3000
        2. Use Claude for Chrome to run the test

        I'll wait for the results...
```

---

## 🎯 Alternativ Lösning: Custom Slash Command

Om MCP Server känns för komplext kan vi skapa ett slash command:

### Skapa `/chrome-test` Command
```bash
# ~/.claude/commands/chrome-test.md
---
name: chrome-test
description: "Test a website using Chrome Bridge"
---

# Chrome Test Command

This command creates a browser test using the Chrome Bridge system.

Usage: /chrome-test <url> [actions]

Example: /chrome-test https://example.com
```

### Agent Implementation
```javascript
// ~/.claude/agents/chrome-tester.md
---
name: chrome-tester
description: Automated Chrome testing agent
tools: Bash, Read, Write
---

# Chrome Tester Agent

## Triggers
- User types /chrome-test
- User asks to test a website in Chrome
- User mentions browser testing

## Behavior
1. Start bridge server if not running
2. Create test with provided URL
3. Open localhost:3000 automatically
4. Wait for results from Claude for Chrome
5. Analyze and report findings
```

---

## 📦 Installation Package

### Global NPM Package
```bash
npm install -g claude-chrome-bridge-cli
```

### CLI Commands
```bash
# Starta servern
chrome-bridge start

# Skapa test
chrome-bridge test https://example.com

# Status
chrome-bridge status

# Stoppa servern
chrome-bridge stop
```

### Package Structure
```
claude-chrome-bridge-cli/
├── bin/
│   └── chrome-bridge.js (CLI entrypoint)
├── lib/
│   ├── server-manager.js
│   ├── test-creator.js
│   └── config.js
├── templates/
│   └── mcp-config.json
└── package.json
```

---

## 🔧 Easy Installation Script

### Windows PowerShell Install Script
```powershell
# install.ps1
Write-Host "Installing Claude Chrome Bridge..." -ForegroundColor Green

# 1. Copy files to Claude config directory
$claudeConfigDir = "$env:USERPROFILE\.claude\tools\chrome-bridge"
New-Item -ItemType Directory -Force -Path $claudeConfigDir

Copy-Item -Recurse -Force ".\*" $claudeConfigDir

# 2. Install Node dependencies
Set-Location "$claudeConfigDir\server"
npm install

# 3. Register MCP Server
$mcpConfig = Get-Content "$env:USERPROFILE\.claude\mcp_servers.json" -Raw | ConvertFrom-Json
$mcpConfig.mcpServers."chrome-bridge" = @{
    command = "node"
    args = @("$claudeConfigDir\mcp-server\index.js")
}
$mcpConfig | ConvertTo-Json -Depth 10 | Set-Content "$env:USERPROFILE\.claude\mcp_servers.json"

# 4. Install Python client globally
pip install -e "$claudeConfigDir\claude-code-client"

Write-Host "✓ Installation complete!" -ForegroundColor Green
Write-Host "Restart Claude Code to use the Chrome Bridge." -ForegroundColor Yellow
```

### Usage After Installation
```bash
# I vilket projekt som helst:
claude-chrome-bridge test https://myapp.com
```

---

## 🎨 Rekommenderad Arkitektur

### Nivå 1: MCP Server (Automatiskt)
```
User ──> Claude Code ──> MCP Server ──> Bridge Server ──> Web UI
                                           ↓
                                    Auto-start if needed
```

### Nivå 2: Slash Command (Semi-automatiskt)
```
User: /chrome-test https://example.com
 ↓
Claude executes command
 ↓
Starts server + Creates test
 ↓
Opens localhost:3000 automatically
```

### Nivå 3: Manual (Nuvarande)
```
User: python bridge_client.py
 ↓
Manually open localhost:3000
 ↓
Manually use Claude for Chrome
 ↓
Manually submit results
```

---

## 📊 Jämförelse av Alternativ

| Aspekt | MCP Server | Slash Command | Manual Script |
|--------|-----------|---------------|---------------|
| **Automatisering** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ |
| **Enkel installation** | ⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| **Integration med Claude** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ |
| **Fungerar i alla projekt** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ |
| **Komplexitet** | ⭐⭐⭐ | ⭐⭐ | ⭐ |

---

## 🎯 Min Rekommendation

### Fas 1: MCP Server (Bäst långsiktigt)
Implementera MCP Server för maximal automation och integration.

**Fördelar:**
- Claude använder verktyget naturligt i konversationer
- Ingen manuell start av server behövs
- Fungerar i alla projekt automatiskt
- Följer Anthropics standards

**Nackdelar:**
- Kräver mer initial implementation
- Behöver testas och debuggas

### Fas 2: Installation Script (Snabb start)
Skapa ett installationsscript som:
1. Kopierar filer till `~/.claude/tools/chrome-bridge`
2. Installerar dependencies
3. Registrerar MCP server
4. Lägger till global CLI command

**Detta ger:**
- En-kommando installation: `./install.ps1`
- Fungerar i alla framtida projekt
- Enkel att dela med andra

---

## 🚀 Nästa Steg

### Välj Din Väg:

#### A. Maximal Automation (Rekommenderat)
```bash
1. Implementera MCP Server
2. Skapa installationsscript
3. Testa i Claude Code
```
**Tidsåtgång:** ~3-4 timmar
**Resultat:** Helt automatiserat system

#### B. Snabb Lösning
```bash
1. Skapa installationsscript för nuvarande system
2. Lägg till i ~/.claude/tools
3. Skapa alias eller CLI wrapper
```
**Tidsåtgång:** ~30 minuter
**Resultat:** Enklare att använda, men fortfarande manuellt

#### C. Vänta och Se
Fortsätt med nuvarande manuella approach tills du är säker på vad du vill.

---

## 💡 Bonus: Auto-Open localhost:3000

Vi kan förbättra nuvarande system genom att automatiskt öppna webbläsaren:

```python
# bridge_client.py
import webbrowser

async def start_test(self, url, actions=None, description="Web Application Test"):
    # ... existing code ...

    if test_id:
        # Öppna localhost:3000 automatiskt
        webbrowser.open('http://localhost:3000')
        print(f"✓ Webbläsaren öppnades automatiskt!")

        return test_id
```

Detta gör processen snabbare även med nuvarande approach!

---

## 🎉 Sammanfattning

**Kortsiktig lösning (nu):**
- Fixa Unicode-error ✅ (klart)
- Auto-open webbläsare när test skapas
- Skapa enkel installation script

**Långsiktig lösning (rekommenderat):**
- Implementera som MCP Server
- Helt automatiserad integration i Claude Code
- Fungerar i alla projekt
- Följer AI verktygsstandards

**Fråga:** Vill du att jag implementerar MCP Server-lösningen, eller ska vi börja med en snabb installationsscript för nuvarande system?
