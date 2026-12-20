# MCP Server Setup Guide - Claude Chrome Bridge

## 🎯 Vad är detta?

MCP (Model Context Protocol) Server gör att Claude Code kan använda Chrome Bridge **automatiskt** som vilket verktyg som helst. Ingen manuell start av servrar eller scripts behövs längre!

## ✨ Efter Installation:

```
Du: "Testa https://example.com"

Claude Code: *Använder chrome_bridge_test automatiskt*

             Bridge server startad...
             Test skapat! Använd Claude for Chrome på localhost:3000

             *Väntar på resultat...*

             Resultat mottaget! Jag ser att...
```

---

## 📋 Installation (Steg-för-Steg)

### Steg 1: Verifiera Installation

Kontrollera att alla filer finns:
```powershell
cd "C:\Users\david\Documents\FSU23D\Egna Projekt\Claudia for Claude\claude-code-chrome-bridge\mcp-server"
ls
```

Du ska se:
- ✅ `index.js`
- ✅ `server-manager.js`
- ✅ `client.js`
- ✅ `package.json`
- ✅ `node_modules/` (om npm install kördes)

### Steg 2: Hitta Din MCP Config-fil

Claude Code letar efter MCP-konfiguration i:
```
Windows: %APPDATA%\.claude\mcp_settings.json
Mac/Linux: ~/.claude/mcp_settings.json
```

Eller i projektets `.claude/mcp_settings.json`

### Steg 3: Lägg Till Chrome Bridge i MCP Config

Öppna eller skapa `mcp_settings.json` och lägg till:

```json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": [
        "C:\\Users\\david\\Documents\\FSU23D\\Egna Projekt\\Claudia for Claude\\claude-code-chrome-bridge\\mcp-server\\index.js"
      ],
      "env": {}
    }
  }
}
```

**VIKTIGT:** Använd din faktiska sökväg! Byt ut sökvägen ovan med där du har installerat Chrome Bridge.

#### Alternativ: Använd Relativ Sökväg (Om i Projekt)

Om du vill ha MCP server per-projekt:
```json
{
  "mcpServers": {
    "chrome-bridge": {
      "command": "node",
      "args": [
        "${workspaceFolder}/claude-code-chrome-bridge/mcp-server/index.js"
      ]
    }
  }
}
```

### Steg 4: Starta Om Claude Code

För att ladda den nya MCP-konfigurationen:
1. Stäng Claude Code helt
2. Öppna igen

### Steg 5: Verifiera Att Det Fungerar

I Claude Code, testa:
```
Du: "Check chrome bridge status"

Claude: *Använder chrome_bridge_status tool*

        Bridge server is not running. It will start
        automatically when you create a test.
```

Om du ser detta - **det fungerar!** ✅

---

## 🎮 Användning

### Automatisk Användning (Rekommenderat)

Prata naturligt med Claude Code:

```
"Testa min hemsida på http://localhost:8080"
"Kontrollera om login-knappen fungerar på example.com"
"Kör ett test på https://myapp.com och kolla console errors"
```

Claude kommer automatiskt använda `chrome_bridge_test` när det är lämpligt!

### Manuell Användning (Om du vill specifiera)

```
"Använd chrome_bridge_test för att testa https://example.com"
```

### Exempel med Actions

```
Du: "Testa https://example.com - klicka på login knappen och skriv 'test@example.com' i email-fältet"

Claude Code: *Översätter automatiskt till actions:*

             actions: [
               { type: "click", selector: "button[name='login']" },
               { type: "input", selector: "input[type='email']", value: "test@example.com" }
             ]
```

---

## 🔧 Tillgängliga Tools

### 1. `chrome_bridge_test`

**Beskrivning:** Skapar ett browser-test

**Parameters:**
- `url` (required): URL att testa
- `actions` (optional): Array av actions
- `description` (optional): Testbeskrivning
- `timeout` (optional): Timeout i sekunder (default: 300)

**Exempel:**
```json
{
  "url": "https://example.com",
  "actions": [
    { "type": "click", "selector": "#login-btn" },
    { "type": "input", "selector": "#email", "value": "test@example.com" },
    { "type": "wait", "ms": 1000 },
    { "type": "screenshot" }
  ],
  "description": "Login flow test",
  "timeout": 180
}
```

### 2. `chrome_bridge_status`

**Beskrivning:** Visar Bridge Server status

**Parameters:** Inga

**Returnerar:**
- Server status
- Anslutningar (Claude Code, Web UI, Extension)
- Aktiva och slutförda tester

### 3. `chrome_bridge_get_results`

**Beskrivning:** Hämtar resultat för specifikt test

**Parameters:**
- `test_id` (required): Test ID

---

## 🎯 Workflow

```
1. Du ber Claude testa en sida
   ↓
2. MCP Server startar Bridge Server automatiskt (om behövs)
   ↓
3. Test skapas och skickas till Bridge
   ↓
4. localhost:3000 öppnas automatiskt i webbläsare
   ↓
5. Du använder Claude for Chrome på test-sidan
   ↓
6. Resultat skickas tillbaka till Claude Code automatiskt
   ↓
7. Claude analyserar och rapporterar findings
```

---

## 🔍 Felsökning

### Problem: "Tool chrome_bridge_test not found"

**Lösning:**
1. Kontrollera att `mcp_settings.json` är korrekt
2. Verifiera sökvägen till `index.js`
3. Starta om Claude Code
4. Kontrollera Claude Code logs för MCP errors

### Problem: "Failed to start bridge server"

**Lösning:**
1. Kontrollera att Node.js är installerat: `node --version`
2. Verifiera att port 3000 är ledig
3. Kontrollera att `server/server.js` finns
4. Installera dependencies: `cd server && npm install`

### Problem: "Connection timeout"

**Lösning:**
1. Starta Bridge Server manuellt först: `cd server && npm start`
2. Verifiera att `http://localhost:3000/api/health` svarar
3. Kontrollera firewall-inställningar

### Problem: MCP Server startar inte

**Lösning:**
1. Testa manuellt:
   ```powershell
   cd mcp-server
   node index.js
   ```
2. Kolla efter error messages
3. Verifiera att alla dependencies är installerade: `npm install`

---

## 📊 Testning av MCP Server

### Manuell Test

```powershell
# Terminal 1: Starta MCP Server manuellt
cd mcp-server
node index.js

# Servern ska starta och vänta på input från stdin
```

### Test med Mock Input

Skapa `test-mcp.js`:
```javascript
import { spawn } from 'child_process';

const mcp = spawn('node', ['index.js'], {
    cwd: './mcp-server',
    stdio: ['pipe', 'pipe', 'pipe']
});

// Send initialize request
const initRequest = {
    jsonrpc: '2.0',
    id: 1,
    method: 'initialize',
    params: {
        protocolVersion: '2024-11-05',
        capabilities: {},
        clientInfo: {
            name: 'test-client',
            version: '1.0.0'
        }
    }
};

mcp.stdin.write(JSON.stringify(initRequest) + '\n');

mcp.stdout.on('data', (data) => {
    console.log('MCP Response:', data.toString());
});

mcp.stderr.on('data', (data) => {
    console.error('MCP Log:', data.toString());
});
```

Kör: `node test-mcp.js`

---

## 🎉 Framgångsrik Installation!

När allt är konfigurerat ska du se:

```
Claude Code Terminal:
> Starting Claude Chrome Bridge MCP Server...
> ✓ MCP Server ready
> The bridge server will start automatically when needed
> Use chrome_bridge_test tool to create tests
```

Och i Claude Code conversation:
```
Du: "test https://example.com"

Claude: I'll use the Chrome Bridge to test that site.

        *tool call: chrome_bridge_test*
        *starts bridge server*
        *creates test*
        *waits for results*

        Results received! Here's what I found...
```

---

## 📚 Relaterad Dokumentation

- `WORKFLOW.md` - Komplett arbetsflöde
- `AUTOMATION.md` - Automatiseringsalternativ
- `README.md` - Projektöversikt

---

## 🆘 Support

Om du stöter på problem:

1. Kontrollera logs i Claude Code
2. Testa manuell start: `node mcp-server/index.js`
3. Verifiera bridge server: `cd server && npm start`
4. Läs felsökningssektionen ovan

---

## 🔄 Uppdatering

För att uppdatera MCP Server:
```powershell
cd mcp-server
git pull  # Om i git repo
npm install  # Uppdatera dependencies
```

Starta om Claude Code för att ladda ändringar.
