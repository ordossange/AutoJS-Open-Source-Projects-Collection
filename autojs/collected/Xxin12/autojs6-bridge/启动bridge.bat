﻿@echo off
chcp 65001 >nul 2>&1
setlocal enabledelayedexpansion

REM ============================================================
REM  autojs-bridge 一键启动脚本
REM  作用：后台启动桥接服务，并自动打开 Web 管理控制台
REM  适用：Windows（无需安装 Node，使用 WorkBuddy 自带运行时）
REM ============================================================

set "NODE=C:\Users\miao\.workbuddy\binaries\node\versions\22.22.2\node.exe"
set "BRIDGE_DIR=E:\Autojs\autojs-bridge"
set "SERVER=%BRIDGE_DIR%\server.js"
set "HTTP_PORT=6349"
set "TITLE=autojs-bridge"

REM --- 检查 Node 运行时 ---
if not exist "%NODE%" (
    echo [错误] 找不到 Node 运行时：
    echo   %NODE%
    echo 请确认 WorkBuddy 自带的 node 路径，或修改本脚本 NODE 变量。
    pause
    exit /b 1
)

REM --- 检查端口是否已被占用 ---
netstat -ano 2>nul | findstr /r ":%HTTP_PORT% " >nul
if !errorlevel!==0 (
    echo [提示] 端口 %HTTP_PORT% 已被占用，桥接服务可能已在运行。
    echo 直接打开控制台...
    start "" "http://localhost:%HTTP_PORT%/"
    goto :done
)

REM --- 后台启动服务 ---
echo 正在后台启动 autojs-bridge 服务...
start "%TITLE%" /min "%NODE%" "%SERVER%"

REM --- 等待端口就绪（最多约 15 秒） ---
set "READY=0"
for /L %%i in (1,1,15) do (
    netstat -ano 2>nul | findstr /r ":%HTTP_PORT% " >nul
    if !errorlevel!==0 (
        set "READY=1"
        goto :open
    )
    timeout /t 1 >nul
)

:open
if "%READY%"=="1" (
    echo 服务已就绪，正在打开 Web 控制台...
    start "" "http://localhost:%HTTP_PORT%/"
) else (
    echo [警告] 等待超时，服务可能启动失败。请查看 %BRIDGE_DIR%\runtime.log
)

:done
echo.
echo 桥接服务已在后台运行（关闭本窗口不影响服务）。
echo   - Web 控制台： http://localhost:%HTTP_PORT%/
echo   - 停止服务：   运行 停止bridge.bat
echo.
pause
