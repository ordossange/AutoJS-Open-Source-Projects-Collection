@echo off
chcp 65001 >nul
echo ========================================
echo   元梦之星助手 - APK打包工具
echo ========================================
echo.

:: 检查Java
java -version >nul 2>&1
if errorlevel 1 (
    echo [错误] 未安装Java，请先安装JDK 8或以上版本
    pause
    exit /b 1
)
echo [✓] Java 已安装

:: 设置Android SDK路径
if "%ANDROID_HOME%"=="" (
    echo [!] ANDROID_HOME 未设置
    echo.
    echo 请选择操作:
    echo 1. 自动下载Android SDK命令行工具
    echo 2. 手动指定SDK路径
    echo 3. 退出
    echo.
    set /p choice="请输入选项 (1/2/3): "

    if "%choice%"=="1" goto download_sdk
    if "%choice%"=="2" goto manual_sdk
    goto :eof
)

:check_sdk
echo [✓] ANDROID_HOME = %ANDROID_HOME%
goto build

:download_sdk
echo.
echo [+] 正在下载Android SDK命令行工具...
set SDK_DIR=%~dp0android-sdk
if not exist "%SDK_DIR%" mkdir "%SDK_DIR%"

:: 下载command-line-tools
set CTOOLS_URL=https://dl.google.com/android/repository/commandlinetools-win-10406996_latest.zip
set CTOOLS_ZIP=%SDK_DIR%\commandlinetools.zip

powershell -Command "& {Invoke-WebRequest -Uri '%CTOOLS_URL%' -OutFile '%CTOOLS_ZIP%'}"
if errorlevel 1 (
    echo [错误] 下载失败
    pause
    exit /b 1
)

:: 解压
powershell -Command "& {Expand-Archive -Path '%CTOOLS_ZIP%' -DestinationPath '%SDK_DIR%' -Force}"

:: 创建正确的目录结构
if not exist "%SDK_DIR%\cmdline-tools\latest" (
    move "%SDK_DIR%\cmdline-tools\bin" "%SDK_DIR%\cmdline-tools\latest\bin" >nul 2>&1
    move "%SDK_DIR%\cmdline-tools\lib" "%SDK_DIR%\cmdline-tools\latest\lib" >nul 2>&1
)

:: 接受许可证
echo [+] 接受SDK许可证...
set ANDROID_HOME=%SDK_DIR%
echo y | %SDK_DIR%\cmdline-tools\latest\bin\sdkmanager --licenses >nul 2>&1

:: 安装必要的SDK组件
echo [+] 安装SDK组件...
call %SDK_DIR%\cmdline-tools\latest\bin\sdkmanager "platforms;android-33" "build-tools;33.0.2" >nul 2>&1

echo [✓] SDK安装完成
goto build

:manual_sdk
echo.
set /p ANDROID_HOME="请输入Android SDK路径: "
if not exist "%ANDROID_HOME%" (
    echo [错误] 路径不存在
    pause
    exit /b 1
)
goto check_sdk

:build
echo.
echo [+] 开始构建APK...
echo.

cd /d %~dp0

:: 创建local.properties
echo sdk.dir=%ANDROID_HOME% > local.properties

:: 运行Gradle构建
if exist gradlew.bat (
    call gradlew.bat assembleRelease
) else (
    echo [!] 正在下载Gradle Wrapper...
    powershell -Command "& {Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-7.6.3-bin.zip' -OutFile 'gradle.zip'}"
    :: 这里需要更复杂的处理，暂时提示用户
    echo [!] 请手动执行: gradle assembleRelease
)

if errorlevel 1 (
    echo.
    echo [错误] 构建失败
    pause
    exit /b 1
)

echo.
echo ========================================
echo   构建完成!
echo ========================================
echo.
echo APK位置: %~dp0app\build\outputs\apk\release\
echo.

pause
