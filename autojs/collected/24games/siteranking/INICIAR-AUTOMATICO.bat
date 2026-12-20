@echo off
chcp 65001 >nul
title SERVIDOR DEPORTES24 - Porta 8000

color 0A
echo.
echo ═══════════════════════════════════════════════════════
echo    🚀 SERVIDOR DEPORTES24 - INICIANDO...
echo ═══════════════════════════════════════════════════════
echo.

REM Configura PATH
set "PATH=C:\Program Files\nodejs;%PATH%"

REM Verifica Node.js
where node >nul 2>&1
if %errorlevel% neq 0 (
    color 0C
    echo ❌ ERRO: Node.js não encontrado!
    echo.
    echo Por favor, instale o Node.js:
    echo https://nodejs.org/
    echo.
    pause
    exit /b 1
)

echo ✅ Node.js encontrado
node --version
echo.

REM Verifica arquivos
if not exist "server-auto.js" (
    color 0C
    echo ❌ ERRO: Arquivo server-auto.js não encontrado!
    pause
    exit /b 1
)

if not exist "index.html" (
    color 0C
    echo ❌ ERRO: Arquivo index.html não encontrado!
    pause
    exit /b 1
)

echo ✅ Arquivos encontrados
echo.
echo ═══════════════════════════════════════════════════════
echo    🌐 INICIANDO SERVIDOR...
echo ═══════════════════════════════════════════════════════
echo.
echo 📍 URL: http://localhost:8000
echo.
echo ⏳ Aguarde 3 segundos para o navegador abrir...
echo.
echo ⏹️  Para parar: Pressione Ctrl+C
echo ═══════════════════════════════════════════════════════
echo.

REM Abre navegador após 3 segundos em background
start /b cmd /c "timeout /t 3 /nobreak >nul && start http://localhost:8000"

REM Inicia o servidor
node server-auto.js

