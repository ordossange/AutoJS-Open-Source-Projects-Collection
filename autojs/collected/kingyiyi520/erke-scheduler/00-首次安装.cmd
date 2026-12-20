@echo off
chcp 65001 >nul
cd /d "%~dp0"
where node >nul 2>nul
if errorlevel 1 (
  echo 请先安装 Node.js 20 或更高版本，然后重新运行。
  pause
  exit /b 1
)
node scripts\setup-share.mjs
pause
