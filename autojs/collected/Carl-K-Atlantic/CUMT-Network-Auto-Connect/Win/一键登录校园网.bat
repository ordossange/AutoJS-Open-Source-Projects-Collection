@echo off
chcp 65001 >nul
title CUMT Campus Network Auto Login
cd /d "%~dp0"
echo ============================================
echo   CUMT Campus Auto Login
echo   Pure HTTP login, no browser required.
echo   Keep this window OPEN. Press Ctrl+C to stop.
echo ============================================
echo.
where python >nul 2>nul
if errorlevel 1 (
  echo [Error] Python not found. Install Python 3.10+ first.
  pause
  exit /b 1
)
python "%~dp0cumt_login.py"
echo.
echo Script stopped. Press any key to close.
pause >nul