@echo off
chcp 65001 >nul 2>&1
title FirstAid Self-Test Helper
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0helper.ps1" %*
echo.
pause
