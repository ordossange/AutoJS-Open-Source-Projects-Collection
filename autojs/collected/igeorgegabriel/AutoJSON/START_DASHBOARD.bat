@echo off
title AutoJSON (Single Port) Launcher
color 0A

echo ========================================
echo   Starting AutoJSON (Single Port 9001)
echo   Dashboard + Ingest in one process
echo ========================================
echo.

:: Check if setup was run
if not exist "venv\" (
    echo [ERROR] Virtual environment not found!
    echo Please run SETUP.bat first to install dependencies
    pause
    exit /b 1
)

:: Activate virtual environment
call venv\Scripts\activate.bat

:: Default project path to write .autojson_debug_context.json into.
:: Override by setting AUTOJSON_PROJECT_PATH before running this script.
if "%AUTOJSON_PROJECT_PATH%"=="" (
    set "AUTOJSON_HOME=%~dp0"
    for %%I in ("%AUTOJSON_HOME%.") do set "AUTOJSON_HOME=%%~fI"
    for %%I in ("%AUTOJSON_HOME%\..") do set "AUTOJSON_PARENT=%%~fI"

    if exist "%AUTOJSON_PARENT%\FXBubble\" (
        set "AUTOJSON_PROJECT_PATH=%AUTOJSON_PARENT%\FXBubble"
    ) else (
        set "AUTOJSON_PROJECT_PATH=%AUTOJSON_HOME%"
        echo [WARN] AUTOJSON_PROJECT_PATH not set and sibling FXBubble folder not found.
        echo [WARN] Defaulting to: %AUTOJSON_PROJECT_PATH%
    )
)

:: Auto-resolve stale errors so the LLM doesn't keep chasing old logs.
:: Tune this if you want faster/slower resolution.
set "AUTOJSON_AUTO_RESOLVE=1"
set "AUTOJSON_AUTO_RESOLVE_SECONDS=300"

:: Start single-port dashboard+ingest API
echo [INFO] Starting AutoJSON on http://localhost:9001 ...
echo [INFO] Dashboard: http://localhost:9001/dashboard
echo [INFO] Ingest:    http://localhost:9001/ingest/frontend and /ingest/backend
echo [INFO] Project:   %AUTOJSON_PROJECT_PATH%
start "AutoJSON (9001)" cmd /k "cd /d %~dp0 && venv\Scripts\python.exe dashboard\dashboard_api.py"

:: Wait for API to start
timeout /t 3 /nobreak >nul

:: Open dashboard in browser
echo [INFO] Opening dashboard in browser...
start http://localhost:9001/dashboard

:: Show instructions
echo.
echo ========================================
echo   AutoJSON Dashboard Started!
echo ========================================
echo.
echo Dashboard URL: http://localhost:9001/dashboard
echo API URL: http://localhost:9001
echo.
echo The dashboard is now running in a separate window.
echo You can close this window safely.
echo.
echo To stop the dashboard:
echo 1. Close the dashboard browser tab
echo 2. Close the "AutoJSON (9001)" console window
echo.
echo ========================================
pause
