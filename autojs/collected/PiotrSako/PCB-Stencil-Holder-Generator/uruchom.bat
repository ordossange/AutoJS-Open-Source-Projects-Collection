@echo off
rem Uruchamia lokalny serwer i otwiera generator w przegladarce.
cd /d "%~dp0"
start "" http://localhost:8765/
python -m http.server 8765 --bind 127.0.0.1
