# Claude Chrome Bridge - Installation Script
# Installerar Chrome Bridge globally för användning i alla projekt

Write-Host "`n╔════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║   Claude Chrome Bridge - Installation                 ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════╝`n" -ForegroundColor Cyan

# Kontrollera att vi är i rätt directory
if (-not (Test-Path ".\server\server.js")) {
    Write-Host "✗ Fel: Kör detta script från claude-code-chrome-bridge mappen!" -ForegroundColor Red
    exit 1
}

# 1. Skapa installationsmapp
$installDir = "$env:USERPROFILE\.claude\tools\chrome-bridge"
Write-Host "📁 Skapar installationsmapp: $installDir" -ForegroundColor Yellow

if (Test-Path $installDir) {
    Write-Host "   Mappen finns redan - uppdaterar..." -ForegroundColor Gray
    Remove-Item $installDir -Recurse -Force
}

New-Item -ItemType Directory -Force -Path $installDir | Out-Null

# 2. Kopiera filer
Write-Host "📦 Kopierar filer..." -ForegroundColor Yellow
Copy-Item -Recurse -Force ".\*" $installDir -Exclude @("node_modules", ".git", "*.log", "test_results_*.txt")

# 3. Installera Node.js dependencies
Write-Host "📦 Installerar Node.js dependencies..." -ForegroundColor Yellow
Push-Location "$installDir\server"
npm install --silent
if ($LASTEXITCODE -ne 0) {
    Write-Host "✗ NPM installation misslyckades!" -ForegroundColor Red
    Pop-Location
    exit 1
}
Pop-Location
Write-Host "   ✓ Node.js dependencies installerade" -ForegroundColor Green

# 4. Installera Python dependencies (om Python finns)
Write-Host "🐍 Kontrollerar Python installation..." -ForegroundColor Yellow
$pythonExists = Get-Command python -ErrorAction SilentlyContinue
if ($pythonExists) {
    Write-Host "   ✓ Python hittad: $($pythonExists.Source)" -ForegroundColor Green
    Write-Host "   Installerar Python packages..." -ForegroundColor Gray

    Push-Location "$installDir\claude-code-client"
    python -m pip install --quiet websockets
    if ($LASTEXITCODE -eq 0) {
        Write-Host "   ✓ Python dependencies installerade" -ForegroundColor Green
    } else {
        Write-Host "   ⚠️  Python installation misslyckades (men fortsätter)" -ForegroundColor Yellow
    }
    Pop-Location
} else {
    Write-Host "   ⚠️  Python ej hittat - hoppar över Python installation" -ForegroundColor Yellow
}

# 5. Skapa global CLI wrapper
Write-Host "🔧 Skapar CLI kommando..." -ForegroundColor Yellow
$cliScript = @"
# Claude Chrome Bridge CLI Wrapper
`$command = `$args[0]
`$installDir = "$installDir"

switch (`$command) {
    "start" {
        Write-Host "🚀 Startar Chrome Bridge Server..." -ForegroundColor Green
        Set-Location "`$installDir\server"
        node server.js
    }
    "test" {
        if (`$args.Length -lt 2) {
            Write-Host "Usage: chrome-bridge test <url>" -ForegroundColor Red
            exit 1
        }
        `$url = `$args[1]
        Write-Host "🧪 Skapar test för: `$url" -ForegroundColor Green
        Set-Location "`$installDir\claude-code-client"
        python bridge_client.py
    }
    "status" {
        Write-Host "📊 Kontrollerar server status..." -ForegroundColor Yellow
        try {
            `$response = Invoke-RestMethod -Uri "http://localhost:3000/api/health" -TimeoutSec 2
            Write-Host "✓ Server körs!" -ForegroundColor Green
            Write-Host "  Claude Code: $(`$response.connections.claudeCode)" -ForegroundColor Gray
            Write-Host "  Web UI: $(`$response.connections.webUI)" -ForegroundColor Gray
            Write-Host "  Active Tests: $(`$response.activeTests)" -ForegroundColor Gray
        } catch {
            Write-Host "✗ Server körs ej" -ForegroundColor Red
        }
    }
    "open" {
        Write-Host "🌐 Öppnar Web UI..." -ForegroundColor Green
        Start-Process "http://localhost:3000"
    }
    default {
        Write-Host "Claude Chrome Bridge CLI`n" -ForegroundColor Cyan
        Write-Host "Commands:" -ForegroundColor White
        Write-Host "  chrome-bridge start      - Starta servern" -ForegroundColor Gray
        Write-Host "  chrome-bridge test <url> - Skapa test" -ForegroundColor Gray
        Write-Host "  chrome-bridge status     - Visa status" -ForegroundColor Gray
        Write-Host "  chrome-bridge open       - Öppna Web UI" -ForegroundColor Gray
    }
}
"@

$cliPath = "$env:USERPROFILE\.claude\tools\chrome-bridge-cli.ps1"
Set-Content -Path $cliPath -Value $cliScript
Write-Host "   ✓ CLI skapat: chrome-bridge-cli.ps1" -ForegroundColor Green

# 6. Skapa PowerShell alias
Write-Host "🔗 Skapar PowerShell alias..." -ForegroundColor Yellow
$profilePath = $PROFILE
if (-not (Test-Path $profilePath)) {
    New-Item -ItemType File -Force -Path $profilePath | Out-Null
}

$aliasCommand = "`nfunction chrome-bridge { & '$cliPath' @args }"

# Kontrollera om alias redan finns
$profileContent = Get-Content $profilePath -Raw -ErrorAction SilentlyContinue
if ($profileContent -notlike "*chrome-bridge*") {
    Add-Content -Path $profilePath -Value $aliasCommand
    Write-Host "   ✓ Alias tillagt i PowerShell profile" -ForegroundColor Green
} else {
    Write-Host "   ✓ Alias finns redan" -ForegroundColor Green
}

# 7. Skapa README i tools directory
Write-Host "📄 Skapar dokumentation..." -ForegroundColor Yellow
$readmeContent = @"
# Chrome Bridge Installation

Installed: $(Get-Date -Format "yyyy-MM-dd HH:mm")
Location: $installDir

## Usage

Start server:
````powershell
chrome-bridge start
````

Create test:
````powershell
chrome-bridge test https://example.com
````

Check status:
````powershell
chrome-bridge status
````

Open Web UI:
````powershell
chrome-bridge open
````

## Manual Usage

Start server:
````powershell
cd "$installDir\server"
npm start
````

Run Python client:
````powershell
cd "$installDir\claude-code-client"
python bridge_client.py
````

## Files

- Server: $installDir\server\
- Python Client: $installDir\claude-code-client\
- Web UI: http://localhost:3000
- Documentation: $installDir\*.md

## Uninstall

Remove directory: $installDir
Remove alias from: $profilePath
"@

Set-Content -Path "$installDir\INSTALL_INFO.md" -Value $readmeContent

# 8. Färdigt!
Write-Host "`n╔════════════════════════════════════════════════════════╗" -ForegroundColor Green
Write-Host "║   ✓ Installation Klar!                                ║" -ForegroundColor Green
Write-Host "╚════════════════════════════════════════════════════════╝`n" -ForegroundColor Green

Write-Host "📍 Installation Directory: $installDir" -ForegroundColor White
Write-Host "`nNästa steg:" -ForegroundColor Yellow
Write-Host "  1. Starta om PowerShell (för att ladda alias)" -ForegroundColor Gray
Write-Host "  2. Kör: chrome-bridge start" -ForegroundColor Gray
Write-Host "  3. Öppna: http://localhost:3000" -ForegroundColor Gray
Write-Host "  4. Använd Chrome Bridge i dina projekt!" -ForegroundColor Gray

Write-Host "`n💡 Tips: Kör 'chrome-bridge' för att se alla kommandon`n" -ForegroundColor Cyan

# Fråga om att starta nu
$response = Read-Host "Vill du starta servern nu? (j/N)"
if ($response -eq 'j' -or $response -eq 'J') {
    Write-Host "`n🚀 Startar server..." -ForegroundColor Green
    Set-Location "$installDir\server"
    node server.js
}
