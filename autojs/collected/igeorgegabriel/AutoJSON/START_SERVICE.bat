@echo off
title AutoJSON Service (Deprecated)
color 0E

echo ========================================
echo   AutoJSON Service (Deprecated)
echo   Use START_DASHBOARD.bat instead
echo ========================================
echo.

:: Check if setup was run
if not exist "venv\" (
    echo [ERROR] Virtual environment not found!
    echo Please run SETUP.bat first to install dependencies
    pause
    exit /b 1
)

echo [INFO] Launching single-port AutoJSON (9001) via START_DASHBOARD.bat...
echo.
call START_DASHBOARD.bat
exit /b 0
