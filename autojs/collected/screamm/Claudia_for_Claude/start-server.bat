@echo off
cd /d "%~dp0claude-code-chrome-bridge\server"
echo Starting Chrome Bridge Server...
echo.
node server.js
