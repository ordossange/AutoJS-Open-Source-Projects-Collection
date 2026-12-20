@echo off
setlocal
rem ======== AutoJSstrike Burp plugin build script ========
set BURP_JAR=E:\ATT\Burpsuite\burpsuite_pro.jar
set SRC=src
set OUT=out
set PLUGIN_JAR=E:\ATT\Burpsuite\extensions\JsStrike.jar

if exist "%OUT%" rmdir /s /q "%OUT%"
mkdir "%OUT%"
if exist sources.txt del sources.txt

rem collect source list
dir /s /b "%SRC%\*.java" > sources.txt

echo [1/2] javac ...
rem -implicit:none: avoid compiling .java files inside burpsuite_pro.jar
javac -encoding UTF-8 -implicit:none -cp "%BURP_JAR%" -d "%OUT%" @sources.txt
if errorlevel 1 ( echo BUILD FAILED & del sources.txt & exit /b 1 )

rem optional ServiceLoader registration if not auto-discovered:
rem if not exist "%OUT%\META-INF\services" mkdir "%OUT%\META-INF\services"
rem (echo com.burp.sensitive.BurpExtender)> "%OUT%\META-INF\services\burp.api.montoya.BurpExtension"

echo [2/2] jar ...
jar --create --file "%PLUGIN_JAR%" -C "%OUT%" .
if errorlevel 1 ( echo JAR FAILED & del sources.txt & exit /b 1 )

del sources.txt
echo.
echo Done: %PLUGIN_JAR%
endlocal
