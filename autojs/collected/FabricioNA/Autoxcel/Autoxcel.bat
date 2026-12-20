@echo off
cd /d "%~dp0"
if not exist "node_modules\electron\dist\electron.exe" (
  where node >nul 2>nul
  if errorlevel 1 (
    echo Node.js nao encontrado. Instale em https://nodejs.org e tente novamente.
    pause
    exit /b 1
  )
  echo Instalando dependencias ^(somente na primeira vez^)...
  call npm install
  if not exist "node_modules\electron\dist\electron.exe" (
    echo Falha ao instalar as dependencias.
    pause
    exit /b 1
  )
)
rem Abre o programa sem console.
start "" "node_modules\electron\dist\electron.exe" "%~dp0."
