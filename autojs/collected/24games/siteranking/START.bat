@echo off
cd /d "%~dp0"
set "PATH=C:\Program Files\nodejs;%PATH%"

echo.
echo ========================================
echo    SERVIDOR DEPORTES24
echo ========================================
echo.
echo Diretorio: %CD%
echo.

if not exist "server-auto.js" (
    echo [ERRO] server-auto.js nao encontrado!
    pause
    exit /b 1
)

echo [OK] Iniciando servidor...
echo.
echo URL: http://localhost:8000
echo.
echo Pressione Ctrl+C para parar
echo.

timeout /t 3 /nobreak >nul && start http://localhost:8000

node server-auto.js

