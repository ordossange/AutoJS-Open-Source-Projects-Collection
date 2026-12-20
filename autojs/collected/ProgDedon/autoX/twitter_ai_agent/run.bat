@echo off
REM Twitter AI Agent - Windows Launcher
REM This script launches the application on Windows

echo ======================================
echo Twitter AI Agent - Launcher
echo ======================================

REM Check if Python is installed
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Python is not installed or not in PATH
    echo Please install Python 3.8+ from https://www.python.org/
    pause
    exit /b 1
)

echo.
echo Checking dependencies...

python -c "import tweepy" >nul 2>&1
if %errorlevel% neq 0 (
    echo Installing dependencies...
    pip install -r requirements.txt
)

echo.
echo Launching Twitter AI Agent...
echo.

python main.py

pause
