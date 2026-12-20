# Obtém o diretório onde este script está localizado
$scriptPath = $PSScriptRoot
if (-not $scriptPath) {
    $scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
}
if (-not $scriptPath) {
    $scriptPath = Get-Location
}

# Procura o arquivo server-auto.js
$serverFile = Get-ChildItem -Path $scriptPath -Filter "server-auto.js" -ErrorAction SilentlyContinue
if (-not $serverFile) {
    # Tenta no diretório Desktop
    $desktopPath = "$env:USERPROFILE\Desktop"
    $serverFile = Get-ChildItem -Path $desktopPath -Recurse -Filter "server-auto.js" -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($serverFile) {
        $scriptPath = $serverFile.DirectoryName
    }
}

if (-not $serverFile) {
    Write-Host "❌ ERRO: Arquivo server-auto.js não encontrado!" -ForegroundColor Red
    Write-Host "Procurando em: $scriptPath" -ForegroundColor Yellow
    pause
    exit 1
}

# Configura PATH e muda para o diretório correto
$env:Path = "C:\Program Files\nodejs;" + $env:Path
Set-Location $scriptPath

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "🚀 INICIANDO SERVIDOR DEPORTES24" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "📁 Diretório: $scriptPath" -ForegroundColor Gray
Write-Host ""

if (Test-Path "server-auto.js") {
    Write-Host "✅ Arquivo server-auto.js encontrado!" -ForegroundColor Green
    Write-Host "✅ Arquivo index.html encontrado: $(Test-Path 'index.html')" -ForegroundColor Green
    Write-Host ""
    Write-Host "📍 URL: http://localhost:8000" -ForegroundColor Yellow
    Write-Host "⏹️  Pressione Ctrl+C para parar" -ForegroundColor Gray
    Write-Host ""
    
    # Abre navegador após 3 segundos
    Start-Job -ScriptBlock {
        Start-Sleep -Seconds 3
        start http://localhost:8000
    } | Out-Null
    
    # Inicia servidor
    node server-auto.js
} else {
    Write-Host "❌ Arquivo server-auto.js não encontrado em: $scriptPath" -ForegroundColor Red
    Write-Host "Arquivos no diretório:" -ForegroundColor Yellow
    Get-ChildItem | Select-Object Name | Format-Table
    pause
}

