# Script para iniciar o servidor Node.js
# Execute este script no terminal do Cursor: .\rodar-servidor.ps1

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "🚀 Iniciando servidor Node.js..." -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Atualiza o PATH
$env:Path = "C:\Program Files\nodejs;" + [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")

# Verifica Node.js
try {
    $nodeVersion = node --version
    Write-Host "✅ Node.js encontrado: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ Node.js não encontrado!" -ForegroundColor Red
    Write-Host "Por favor, instale o Node.js primeiro." -ForegroundColor Yellow
    exit 1
}

# Verifica npm
try {
    $npmVersion = npm --version
    Write-Host "✅ NPM encontrado: $npmVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ NPM não encontrado!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "📍 Servidor iniciando na porta 8000" -ForegroundColor Yellow
Write-Host "🌐 Acesse: http://localhost:8000" -ForegroundColor Yellow
Write-Host "⏹️  Pressione Ctrl+C para parar" -ForegroundColor Gray
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Abre o navegador após 2 segundos
Start-Job -ScriptBlock {
    Start-Sleep -Seconds 2
    start http://localhost:8000
} | Out-Null

# Inicia o servidor
npm start

