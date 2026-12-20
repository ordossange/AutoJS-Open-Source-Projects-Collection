@echo off
echo ========================================
echo Iniciando servidor Node.js...
echo ========================================
echo.

REM Atualiza o PATH para incluir Node.js
set "PATH=C:\Program Files\nodejs;%PATH%"

REM Verifica se Node.js está instalado
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERRO: Node.js nao encontrado!
    echo Por favor, verifique se o Node.js esta instalado.
    pause
    exit /b 1
)

echo Node.js encontrado!
node --version
echo.
echo NPM encontrado!
npm --version
echo.
echo ========================================
echo Servidor iniciando na porta 8000...
echo Acesse: http://localhost:8000
echo ========================================
echo.
echo Pressione Ctrl+C para parar o servidor
echo.

REM Inicia o servidor
node server.js

