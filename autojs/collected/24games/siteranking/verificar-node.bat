@echo off
echo Verificando instalacao do Node.js...
echo.

node --version
if %errorlevel% == 0 (
    echo.
    echo ✅ Node.js instalado com sucesso!
    echo.
    npm --version
    echo.
    echo Iniciando servidor...
    echo.
    npm start
) else (
    echo.
    echo ❌ Node.js nao encontrado!
    echo.
    echo Por favor:
    echo 1. Complete a instalacao do Node.js
    echo 2. Feche e reabra o terminal do Cursor
    echo 3. Execute novamente: npm start
    echo.
    pause
)

