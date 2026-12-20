$env:Path = "C:\Program Files\nodejs;" + $env:Path

# Encontra o arquivo server-auto.js
$serverFile = Get-ChildItem -Path "$env:USERPROFILE\Desktop" -Recurse -Filter "server-auto.js" -ErrorAction SilentlyContinue | Select-Object -First 1

if ($serverFile) {
    $projectPath = $serverFile.DirectoryName
    Set-Location $projectPath
} else {
    Write-Host "❌ Arquivo server-auto.js não encontrado!" -ForegroundColor Red
    pause
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "🚀 SERVIDOR DEPORTES24" -ForegroundColor Green  
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Diretório: $(Get-Location)" -ForegroundColor Gray
Write-Host ""

if (Test-Path "server-auto.js") {
    Write-Host "✅ Arquivos encontrados" -ForegroundColor Green
    Write-Host "📍 URL: http://localhost:8000" -ForegroundColor Yellow
    Write-Host ""
    
    Start-Job -ScriptBlock {
        Start-Sleep -Seconds 3
        start http://localhost:8000
    } | Out-Null
    
    node server-auto.js
} else {
    Write-Host "❌ Erro: server-auto.js não encontrado!" -ForegroundColor Red
    pause
}

