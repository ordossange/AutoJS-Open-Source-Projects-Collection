@echo off
chcp 65001 >nul 2>&1
setlocal

set "HTTP_PORT=6349"
set "DEVICE_PORT=6347"
set "CONTROL_PORT=6348"

echo 正在停止 autojs-bridge 服务（端口 %HTTP_PORT% / %DEVICE_PORT% / %CONTROL_PORT%）...

for %%P in (%HTTP_PORT% %DEVICE_PORT% %CONTROL_PORT%) do (
    for /f "tokens=5" %%a in ('netstat -ano 2^>nul ^| findstr /r ":%%P "') do (
        taskkill /PID %%a /F >nul 2>&1
    )
)

echo 已尝试结束占用上述端口的进程。
pause
