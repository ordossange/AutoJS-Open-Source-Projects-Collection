# Claude Code ↔ Chrome Bridge - Komplett Arbetsflöde

## 📋 Översikt

Detta system möjliggör att **Claude Code (i terminalen)** kan testa webbapplikationer genom att samarbeta med **Claude for Chrome extension**. Resultaten skickas tillbaka till Claude Code för automatiserad bugganalys och fixning.

## 🔄 Komplett Flöde

```
┌─────────────────────────────────────────────────────────────────┐
│                    1. STARTA SYSTEMET                           │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    Terminal: cd server && npm start
    Bridge Server startar på http://localhost:3000
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│              2. CLAUDE CODE SKAPAR TEST (Terminal)              │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    Terminal: python claude-code-client/bridge_client.py
    → Ansluter till Bridge Server via WebSocket
    → Skapar test med URL och instruktioner
    → Test ID genereras (ex: 426b3252-aa51-4146-8bb6-bd8e52e2e6ce)
    → Claude Code väntar nu på resultat...
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│           3. TESTET VISAS PÅ WEB UI (localhost:3000)            │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    → Öppna http://localhost:3000 i webbläsaren
    → Testet syns under "Aktiva Tester"
    → Klicka på testet för att se detaljer
    → Tydliga steg-för-steg instruktioner visas
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│    4. ÖPPNA TEST-SIDAN (Klicka "🚀 Öppna Test-sida (Steg 1)")  │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    → En ny flik öppnas med test-URL:en
    → Sidan laddas och är redo för testning
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│       5. ANVÄND CLAUDE FOR CHROME PÅ DEN ÖPPNADE SIDAN          │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    → Aktivera Claude for Chrome extension (ikonen i verktygsfältet)
    → Kopiera testinstruktionerna från localhost:3000
    → Klistra in instruktionerna i Claude for Chrome chatten
    → Exempel:
      "Be Claude utföra följande:
       1. Klicka på element: 'button.primary'
       2. Vänta 1000ms
       3. Skriv 'test query' i fält: '#search'

       Observera sedan:
       - Console logs
       - Eventuella fel eller varningar
       - Network requests
       - Performance data"
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│           6. CLAUDE FOR CHROME UTFÖR TESTET                     │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    → Claude for Chrome läser instruktionerna
    → Utför actions på sidan (klick, input, etc.)
    → Observerar sidan och samlar data:
      ✓ Console logs
      ✓ JavaScript errors
      ✓ Network requests (status, timing)
      ✓ Performance metrics
      ✓ DOM-ändringar
    → Genererar en omfattande rapport
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│         7. KOPIERA CLAUDES RAPPORT (från Claude for Chrome)     │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    Claude for Chrome genererar rapport som:

    "Testresultat:

    ✓ Actions utförda:
      - Klickade på button.primary
      - Skrev 'test query' i #search

    📝 Console Logs:
      [INFO] Application loaded
      [ERROR] TypeError: Cannot read property 'value' of null

    ❌ Fel hittade:
      1. TypeError på rad 45 i app.js
         - Försöker läsa 'value' från null

    🌐 Network:
      - GET /api/search → 404 Not Found (2.3s)

    ⚡ Performance:
      - Load time: 3.2s
      - DOM Interactive: 1.8s"
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│    8. KLISTRA IN RAPPORTEN PÅ localhost:3000 (Steg 5)          │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    → Gå tillbaka till localhost:3000
    → Scrolla ner till "📊 Testresultat från Claude for Chrome"
    → Klistra in hela Claudes rapport i textarea
    → Klicka "✓ Skicka Resultat till Claude Code (Steg 5)"
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│       9. RESULTAT SKICKAS TILLBAKA TILL CLAUDE CODE             │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    Web UI → Bridge Server (WebSocket) → Claude Code (Terminal)

    → Servern tar emot resultaten
    → Markerar testet som "completed"
    → Skickar resultat till Claude Code via WebSocket
    → Python client tar emot data
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│      10. CLAUDE CODE ANALYSERAR OCH FIXAR (Terminal)            │
└─────────────────────────────────────────────────────────────────┘
                              ↓
    Terminal visar:

    "✓ Test results received!

    ======================================================================
    TEST RESULTS REPORT
    ======================================================================

    ❌ ERRORS DETECTED:
    ----------------------------------------------------------------------
    Error 1:
      Message: TypeError: Cannot read property 'value' of null
      File: app.js
      Line: 45, Column: 12

    🌐 NETWORK ISSUES:
    ----------------------------------------------------------------------
      404 - /api/search

    ======================================================================
    SUMMARY
    ======================================================================
    Total Errors: 1
    Network Issues: 1

    ⚠️  Test completed with 1 errors and 1 network issues
    ======================================================================

    💾 Results saved to: test_results_20250109_143022.txt"
                              ↓
    → Claude Code kan nu analysera felen
    → Föreslå fixar för problemen
    → Automatiskt uppdatera kod
    → Köra testet igen för att verifiera
```

## 🎯 Nyckelkomponenter

### 1. Bridge Server (server/server.js)
- WebSocket server på port 3000
- HTTP server för Web UI
- Hanterar anslutningar från:
  - Claude Code (Python client)
  - Web UI (webbläsare)
- Lagrar tester och resultat
- Routar meddelanden mellan komponenter

### 2. Web UI (web-ui/index.html, app.js, styles.css)
- Visar aktiva och slutförda tester
- Tydliga steg-för-steg instruktioner för Claude for Chrome
- Knapp för att öppna test-sidan
- Formulär för att klistra in resultat
- Real-time uppdateringar via WebSocket

### 3. Python Client (claude-code-client/bridge_client.py)
- Ansluter till Bridge Server
- Skapar tester med URL och actions
- Väntar på resultat med timeout
- Formaterar resultat för Claude Code analys
- Sparar resultat till fil

### 4. Claude for Chrome Extension (extern)
- **INTE** den custom "Claude Code Test Bridge" extension
- **Använd den befintliga "Claude for Chrome" AI-assistenten**
- Läser instruktioner manuellt från användaren
- Utför actions på webbsidan
- Observerar och rapporterar resultat

## 🚀 Snabbstart

### Steg 1: Starta Bridge Server
```bash
cd claude-code-chrome-bridge/server
npm install  # Första gången
npm start
```

### Steg 2: Öppna Web UI
Öppna http://localhost:3000 i webbläsaren

### Steg 3: Kör Python Test
```bash
cd claude-code-chrome-bridge/claude-code-client
python bridge_client.py
```

### Steg 4: Följ instruktionerna i terminalen
Python scriptet visar steg-för-steg vad du ska göra

## 📝 Exempel: Komplett Test-Session

### Terminal (Claude Code):
```python
from bridge_client import ClaudeCodeBridge
import asyncio

async def test_example():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    test_id = await bridge.start_test(
        url="https://example.com",
        actions=[
            {"type": "click", "selector": "button.primary"},
            {"type": "wait", "ms": 1000},
            {"type": "input", "selector": "#search", "value": "test query"}
        ],
        description="Example Website Search Test"
    )

    # Väntar på resultat (från Claude for Chrome)
    results = await bridge.wait_for_results(test_id, timeout=300)

    if results:
        report = bridge.format_results(results)
        print(report)

    await bridge.disconnect()

asyncio.run(test_example())
```

Output:
```
✓ Successfully connected to bridge server
  Successfully registered as Claude Code client

🚀 Starting test: Example Website Search Test
   URL: https://example.com
   Actions: 3 steps
✓ Test created: 426b3252-aa51-4146-8bb6-bd8e52e2e6ce

📋 Instruktioner för att köra testet:
   1. Öppna http://localhost:3000 i din webbläsare
   2. Klicka på testet för att se instruktioner
   3. Öppna test-sidan (knapp finns på localhost:3000)
   4. Använd 'Claude for Chrome' extension på den öppnade sidan
   5. Be Claude utföra testinstruktionerna
   6. Kopiera Claudes rapport och klistra in på localhost:3000
   7. Klicka 'Skicka Resultat till Claude Code'

⏳ Väntar på resultat från Claude for Chrome...

[Efter att resultat skickats från localhost:3000]

✓ Test results received!

======================================================================
TEST RESULTS REPORT
======================================================================
[Detaljerad rapport visas här]
```

## ⚙️ Viktiga Konfigurationer

### WebSocket Port
Alla komponenter använder **port 3000** (inte 8080):
- Server: `ws://localhost:3000`
- Python Client: `ws://localhost:3000`
- Web UI: `ws://localhost:3000`

### Test Timeout
Python client väntar max **300 sekunder (5 minuter)** på resultat:
```python
results = await bridge.wait_for_results(test_id, timeout=300)
```

### Resultatformat
Resultat kan vara antingen:
1. **JSON** (strukturerad data från extension)
2. **Plain text** (manuellt kopierad text från Claude for Chrome)

Båda fungerar - Python client hanterar automatiskt.

## 🔍 Felsökning

### Problem: "Disconnected from server"
**Lösning:** Se till att Bridge Server körs:
```bash
cd server && npm start
```

### Problem: "Timeout waiting for results"
**Möjliga orsaker:**
1. Glömde skicka resultat från localhost:3000
2. Claude for Chrome har inte utfört testet än
3. Kopierade inte hela rapporten

**Lösning:** Följ alla steg i Web UI noggrant

### Problem: "Extension: ✗" i footer
**Förklaring:** Detta är normalt! Vi använder INTE den custom extension längre.
"Extension: ✗" betyder att "Claude Code Test Bridge" custom extension inte är ansluten, vilket är OK eftersom vi nu använder "Claude for Chrome" istället.

### Problem: Testet står som "pending" för evigt
**Lösning:**
1. Öppna testet på localhost:3000
2. Följ instruktionerna steg för steg
3. Glöm inte att klicka "Skicka Resultat till Claude Code" efter att ha klistrat in rapporten

## 📚 Relaterad Dokumentation

- `README.md` - Översikt och installation
- `QUICKSTART.md` - Snabb start-guide
- `SETUP.md` - Detaljerad installation
- `API.md` - API-dokumentation
- `USAGE.md` - Användningsexempel

## 🎓 Tips

1. **Ha båda flikarna öppna samtidigt:**
   - Flik 1: localhost:3000 (Web UI med instruktioner)
   - Flik 2: Test-sidan där Claude for Chrome arbetar

2. **Kopiera instruktionerna noggrant:**
   Markera hela listan under "🎯 Be Claude for Chrome att göra följande:"

3. **Var specifik med Claude for Chrome:**
   Be inte bara om testet - be också om observation av console, errors, network osv.

4. **Spara testresultaten:**
   Python client sparar automatiskt resultat till fil för senare analys

5. **Använd timeout klokt:**
   Om testet tar längre tid än 5 minuter, öka timeout:
   ```python
   results = await bridge.wait_for_results(test_id, timeout=600)  # 10 minuter
   ```

## 🔄 Iteration och Debugging-Loop

Claude Code kan nu:
1. Köra test → Få resultat → Analysera fel
2. Fixa koden baserat på fel
3. Köra testet igen för att verifiera
4. Upprepa tills alla fel är fixade

Exempel loop:
```python
async def debug_loop():
    bridge = ClaudeCodeBridge()
    await bridge.connect()

    max_iterations = 5
    for i in range(max_iterations):
        print(f"\n🔄 Iteration {i+1}/{max_iterations}")

        # Kör test
        test_id = await bridge.start_test(...)
        results = await bridge.wait_for_results(test_id)

        # Analysera resultat
        if not results.get("errors"):
            print("✅ Inga fel! Test klart.")
            break

        # Analysera och fixa fel
        print("🔧 Analyserar fel och fixar kod...")
        # ... fixar kod här ...

    await bridge.disconnect()
```

## 🎉 Sammanfattning

Systemet möjliggör en kraftfull loop där:
- **Claude Code i terminalen** skapar och initierar tester
- **Claude for Chrome extension** utför tester och observerar
- **Bridge systemet** koordinerar kommunikationen
- **Claude Code** tar emot resultat och kan automatiskt fixa buggar

Detta skapar en effektiv debugging- och testcykel där AI:n kan iterativt förbättra kod baserat på verkliga testresultat!
