@echo off
setlocal enabledelayedexpansion


:: 模块名称和路径
set MODULE_NAME=zygisk_native_hook
set MODULE_ZIP=%MODULE_NAME%.zip
set MODULE_DIR=%~dp0

echo 检查 adb...
adb version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到 adb 命令
    pause
    exit /b 1
)

echo 删除旧模块...
adb shell "su -c rm -rf /data/adb/modules/%MODULE_NAME%"

echo 推送模块 ZIP 到设备...
adb push "%MODULE_ZIP%" /sdcard/ >nul
if %errorlevel% neq 0 (
    echo [错误] 推送失败
    pause
    exit /b 1
)

echo 使用 Magisk 安装模块...
adb shell "su -c magisk --install-module /sdcard/%MODULE_ZIP%"
if %errorlevel% neq 0 (
    echo [错误] 安装失败
    pause
    exit /b 1
)

echo [完成] zygisk_native_hook模块已安装

echo [开始] zygisk_native_poco模块开始安装...


:: 模块名称和路径
set MODULE_NAME=zygisk_native_poco
set MODULE_ZIP=%MODULE_NAME%.zip
set MODULE_DIR=%~dp0

echo 检查 adb...
adb version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到 adb 命令
    pause
    exit /b 1
)

echo 删除旧模块...
adb shell "su -c rm -rf /data/adb/modules/%MODULE_NAME%"

echo 推送模块 ZIP 到设备...
adb push "%MODULE_ZIP%" /sdcard/ >nul
if %errorlevel% neq 0 (
    echo [错误] 推送失败
    pause
    exit /b 1
)

echo 使用 Magisk 安装模块...
adb shell "su -c magisk --install-module /sdcard/%MODULE_ZIP%"
if %errorlevel% neq 0 (
    echo [错误] 安装失败
    pause
    exit /b 1
)

echo [完成] zygisk_native_poco模块已安装
echo [OK] 正在重启设备...
adb reboot
pause
