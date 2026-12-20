# Script para iniciar o servidor automaticamente
$env:Path = "C:\Program Files\nodejs;" + $env:Path

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "🚀 SERVIDOR DEPORTES24" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Verifica Node.js
try {
    $nodeVersion = node --version
    Write-Host "✅ Node.js: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ Node.js não encontrado!" -ForegroundColor Red
    exit 1
}

# Verifica arquivos
if (-not (Test-Path "server-auto.js")) {
    Write-Host "❌ Arquivo server-auto.js não encontrado!" -ForegroundColor Red
    exit 1
}

if (-not (Test-Path "index.html")) {
    Write-Host "❌ Arquivo index.html não encontrado!" -ForegroundColor Red
    exit 1
}

Write-Host "✅ Arquivos encontrados" -ForegroundColor Green
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "📍 URL: http://localhost:8000" -ForegroundColor Yellow
Write-Host "⏹️  Pressione Ctrl+C para parar" -ForegroundColor Gray
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Abre navegador após 3 segundos
Start-Job -ScriptBlock {
    Start-Sleep -Seconds 3
    start http://localhost:8000
} | Out-Null

# Inicia o servidor
node server-auto.js

