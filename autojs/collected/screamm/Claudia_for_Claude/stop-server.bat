@echo off
echo Stopping Chrome Bridge Server...
taskkill /F /IM node.exe /FI "WINDOWTITLE eq server.js"
echo Server stopped!
pause
