@echo off
chcp 65001 >nul
title SERVIDOR DEPORTES24

echo.
echo ========================================
echo    SERVIDOR DEPORTES24
echo ========================================
echo.

REM Configura PATH
set "PATH=C:\Program Files\nodejs;%PATH%"

REM Navega para o diretório do script
cd /d "%~dp0"

REM Verifica se está no diretório correto
if not exist "server-auto.js" (
    echo [ERRO] Arquivo server-auto.js nao encontrado!
    echo.
    echo Procurando arquivo...
    for /r "%USERPROFILE%\Desktop" %%f in (server-auto.js) do (
        cd /d "%%~dpf"
        goto :found
    )
    echo Arquivo nao encontrado!
    pause
    exit /b 1
)

:found
echo [OK] Diretorio: %CD%
echo [OK] Arquivo server-auto.js encontrado
echo.
echo ========================================
echo    Iniciando servidor na porta 8000...
echo ========================================
echo.
echo Acesse: http://localhost:8000
echo.
echo Pressione Ctrl+C para parar
echo ========================================
echo.

REM Abre navegador após 3 segundos
start /b cmd /c "timeout /t 3 /nobreak >nul && start http://localhost:8000"

REM Inicia servidor
node server-auto.js

