# Chrome Bridge MCP Server

Model Context Protocol (MCP) server för att integrera Chrome Browser Testing direkt i Claude Code med **dual-mode execution** och intelligent fallback.

## 🎯 Vad Gör Detta?

Detta MCP-server låter Claude Code automatiskt skapa och köra browser-tester genom Chrome Bridge systemet. **Nytt i v2.0**: Systemet använder extension först och faller automatiskt tillbaka på direkt browser-automation (Puppeteer) om extension är otillgänglig!

## ✨ Features

- **🔄 Dual-Mode Execution**: Extension (primary) + MCP-Chrome (fallback)
- **🤖 Intelligent Fallback**: Automatisk växling mellan execution paths
- **♻️ Smart Recovery**: Exponential backoff och error classification
- **📊 Statistics & Monitoring**: Detaljerad statistik och pattern analysis
- **⚡ High Availability**: Fungerar även utan extension eller bridge server
- **4 Kraftfulla Tools**:
  - `chrome_bridge_test` - Skapa och kör browser-tester (med execution mode)
  - `chrome_bridge_status` - Kontrollera status och få recommendations
  - `chrome_bridge_get_results` - Hämta test-resultat
  - `chrome_bridge_force_fallback` - Force MCP-Chrome mode
- **Naturligt Språk**: Claude förstår "testa https://example.com"
- **Actions Support**: Klick, input, scroll, wait, screenshot
- **Auto-Formatting**: Resultat formateras snyggt automatiskt
- **100% Backward Compatible**: Alla gamla test-calls fungerar utan ändringar

## 📦 Installation

### 1. Installera Dependencies

```bash
npm install
```

**Obs**: Detta installerar också Puppeteer som laddar ner Chromium (~130MB) för fallback-mode.

### 2. Konfigurera Claude Code

Lägg till i `~/.claude/mcp_settings.json` eller `.claude/mcp_settings.json`:

```json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": [
        "/absolute/path/to/claude-code-chrome-bridge/mcp-server/index.js"
      ]
    }
  }
}
```

Se `mcp_settings.example.json` för fullständigt exempel.

### 3. Starta Om Claude Code

Stäng och öppna Claude Code för att ladda MCP-konfigurationen.

## 🧪 Testning

### Dual-Mode Test Suite

```bash
node test-dual-mode.js
```

Detta testar både execution paths, fallback-logik, och recovery mechanisms:
```
═══════════════════════════════════════════
Dual-Mode Execution System Tests
═══════════════════════════════════════════

TEST 1: Check Availability
✓ Test 1 Passed

TEST 2: Simple Test (Auto Mode)
✓ Test 2 Passed

... (6 tests total) ...
```

### Legacy Test

```bash
node test-mcp.js
```

Detta ska visa:
```
✅ MCP server responded to 3 requests
✅ MCP Server Test: PASSED
```

### Manuell Test

```bash
node index.js
```

Servern startar och väntar på input via stdin (används av Claude Code).

## 🎮 Användning i Claude Code

### Naturligt Språk

```
Du: "Testa https://example.com"
Du: "Kontrollera om login fungerar på myapp.com"
Du: "Kör ett test på localhost:3000"
```

Claude kommer automatiskt använda rätt tool!

### Med Actions

```
Du: "Testa https://example.com - klicka på login-knappen och skriv 'test@example.com'"
```

Claude översätter detta till:
```json
{
  "url": "https://example.com",
  "actions": [
    { "type": "click", "selector": "button[name='login']" },
    { "type": "input", "selector": "input[type='email']", "value": "test@example.com" }
  ]
}
```

### Explicit Tool Call

```
Du: "Använd chrome_bridge_test för https://example.com"
```

## 🔧 Tools API

### chrome_bridge_test

Skapa och kör ett browser-test med **dual-mode execution**.

**Parameters:**
- `url` (string, required): URL att testa
- `actions` (array, optional): Actions att utföra
  - `type`: "click" | "input" | "wait" | "scroll" | "screenshot"
  - `selector`: CSS selector (för click, input, scroll)
  - `value`: Värde att skriva (för input)
  - `ms`: Millisekunder (för wait)
- `description` (string, optional): Testbeskrivning
- `timeout` (number, optional): Timeout i sekunder (default: 300)
- `execution_mode` (string, optional): **NYT!** "auto" | "extension" | "mcp-chrome" (default: "auto")

**Returns:**
Formaterade testresultat med:
- Execution path used (extension eller mcp-chrome)
- Number of attempts
- Console logs, errors, network issues
- Performance metrics (när mcp-chrome används)

### chrome_bridge_status

Kontrollera status med **availability checking och recommendations**.

**Parameters:**
- `detailed` (boolean, optional): **NYT!** Include recovery statistics (default: false)

**Returns:**
- Server status
- **Execution path availability** (extension + mcp-chrome)
- **Latency measurements**
- **Recommended path** med reason
- Anslutningar (Claude Code, Web UI, Extension)
- Antal aktiva och slutförda tester
- **Recovery statistics** (när detailed: true)
- **Error patterns och recommendations**

### chrome_bridge_get_results

Hämta resultat för ett specifikt test.

**Parameters:**
- `test_id` (string, required): Test ID

**Returns:**
Test-information och status.

### chrome_bridge_force_fallback (NYT!)

Force alla tester att använda mcp-chrome mode.

**Parameters:**
- `enable` (boolean, optional): Enable (true) eller disable (false) forced fallback (default: true)

**Returns:**
Confirmation message och instruktioner.

**Use Cases:**
- Extension är otillgänglig
- Debugging scenarios
- Konsistent execution environment

## 🏗️ Arkitektur (v2.0 Dual-Mode)

```
Claude Code
    ↓ (använder MCP tool)
MCP Server (index.js)
    ↓
Enhanced Bridge Client (enhanced-bridge-client.js)
    ↓
┌───────────────────────────────────────────────────┐
│           Automatic Path Selection                │
│  • Health checking                                │
│  • Availability detection                         │
│  • Performance monitoring                         │
└───────────────────────────────────────────────────┘
    ↓
┌──────────────────┐           ┌──────────────────┐
│  Extension Path  │  Fallback │  MCP-Chrome Path │
│  ──────────────  │◄──────────│  ──────────────  │
│  Bridge Server   │           │  Puppeteer       │
│  + Extension     │           │  + Chromium      │
│  + Web UI        │           │  (Direct)        │
└──────────────────┘           └──────────────────┘
    ↓
┌───────────────────────────────────────────────────┐
│           Recovery Manager                         │
│  • Error classification                           │
│  • Exponential backoff retry                      │
│  • Pattern analysis                               │
│  • Statistics tracking                            │
└───────────────────────────────────────────────────┘
```

## 📁 Filer

**Core System:**
- **index.js** - Huvudsaklig MCP server implementation
- **enhanced-bridge-client.js** - **NYT!** Unified execution client
- **mcp-chrome-integration.js** - **NYT!** Puppeteer browser automation
- **recovery-manager.js** - **NYT!** Error handling och recovery
- **server-manager.js** - Hanterar Bridge Server lifecycle
- **client.js** - WebSocket client för Bridge kommunikation
- **package.json** - Dependencies och metadata

**Testing:**
- **test-dual-mode.js** - **NYT!** Dual-mode test suite
- **test-mcp.js** - Legacy MCP test

**Documentation:**
- **DUAL_MODE_EXECUTION.md** - **NYT!** Comprehensive dual-mode guide
- **IMPLEMENTATION_SUMMARY.md** - **NYT!** Implementation details
- **QUICK_START.md** - **NYT!** Quick start guide
- **README.md** - This file
- **mcp_settings.example.json** - Example config

## 🔍 Felsökning

### MCP Server startar inte

```bash
# Testa manuellt
node index.js

# Kolla dependencies
npm install

# Verifiera Node version (behöver >= 18)
node --version
```

### Bridge Server startar inte

```bash
# Testa manuellt
cd ../server
npm install
npm start
```

### Claude Code ser inte verktyget

1. Verifiera `mcp_settings.json` syntax
2. Kontrollera sökvägen till `index.js`
3. Starta om Claude Code
4. Kolla Claude Code logs

## 📊 Development

### Struktur

```javascript
// index.js - MCP Server
- Implementerar MCP protokollet
- Definierar tools
- Hanterar tool calls

// server-manager.js - Lifecycle
- Startar/stoppar Bridge Server
- Kontrollerar server status
- Hanterar process spawning

// client.js - Communication
- WebSocket client
- Test creation och resultat
- Formattering av output
```

### Loggar

MCP Server loggar till **stderr** (så att stdout är fri för MCP-meddelanden):

```
console.error('Log message')  // ✓ OK
console.log('Log message')    // ✗ Stör MCP
```

## 🚀 Next Steps

Efter installation:

1. **Starta om Claude Code**
2. **Testa**: "check chrome bridge status"
3. **Skapa test**: "test https://example.com"
4. **Använd Claude for Chrome** på localhost:3000 för att utföra testet
5. **Se resultat** direkt i Claude Code

## 📚 Relaterad Dokumentation

**Dual-Mode System (v2.0):**
- `DUAL_MODE_EXECUTION.md` - **NYT!** Comprehensive dual-mode guide
- `IMPLEMENTATION_SUMMARY.md` - **NYT!** Architecture och implementation details
- `QUICK_START.md` - **NYT!** Quick start för dual-mode

**Project Documentation:**
- `../MCP_SETUP.md` - Detaljerad setup-guide
- `../WORKFLOW.md` - Komplett arbetsflöde
- `../AUTOMATION.md` - Automatiseringsalternativ
- `../README.md` - Projektöversikt

## 🎉 Success Indicators

När allt fungerar ska du se:

```
Claude Code:
> Du: "test https://example.com"
>
> Claude: I'll use the Chrome Bridge to test that site.
>         *Using chrome_bridge_test*
>
>         Initializing Chrome Bridge...
>         Bridge server startad...
>         Test created: abc-123-def
>
>         Instructions:
>         1. Open http://localhost:3000
>         2. Use Claude for Chrome to execute
>
>         Waiting for results...
>
>         ✓ Test results received!
>
>         TEST RESULTS
>         ═══════════════════════════
>         ✅ Test passed with no critical issues!
```

## 📞 Support

Om problem uppstår:
1. Kör `node test-mcp.js` för att diagnostisera
2. Kontrollera Bridge Server: `cd ../server && npm start`
3. Verifiera Node version: `node --version` (behöver >= 18)
4. Läs `../MCP_SETUP.md` för felsökning

## 📝 License

MIT
