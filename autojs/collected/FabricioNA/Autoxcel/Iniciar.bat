@echo off
cd /d "%~dp0"
where node >nul 2>nul
if errorlevel 1 (
  echo Node.js nao encontrado. Instale em https://nodejs.org e tente novamente.
  pause
  exit /b 1
)
rem Servidor em segundo plano (sem console); encerra sozinho quando a aba do navegador e fechada.
node server.js --oculto
timeout /t 1 /nobreak >nul
start "" "http://localhost:5173"
