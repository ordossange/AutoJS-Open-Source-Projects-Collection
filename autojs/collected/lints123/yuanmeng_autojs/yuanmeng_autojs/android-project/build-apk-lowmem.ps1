# APK Build Script - Low Memory Mode
$sdkPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk'
$javaHome = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\jdk17\PFiles64\Microsoft\jdk-17.0.13.11-hotspot'
$projectPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project'

$env:ANDROID_HOME = $sdkPath
$env:JAVA_HOME = $javaHome
$env:Path = "$javaHome\bin;$sdkPath\cmdline-tools\latest\bin;$env:Path"

# Reduce memory usage
$env:_JAVA_OPTIONS = "-Xmx512m"
$env:GRADLE_OPTS = "-Xmx512m -XX:MaxMetaspaceSize=256m"

Write-Host "========================================"
Write-Host "  APK Build Script (Low Memory Mode)"
Write-Host "========================================"
Write-Host ""
Write-Host "JAVA_HOME: $env:JAVA_HOME"
Write-Host "ANDROID_HOME: $env:ANDROID_HOME"
Write-Host ""

# Navigate to project directory
Set-Location $projectPath

# Run Gradle build with minimal memory
Write-Host "Starting Gradle build..."
Write-Host ""

& "$projectPath\gradlew.bat" assembleRelease --no-daemon 2>&1 | Select-Object -Last 100

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "========================================"
    Write-Host "  BUILD SUCCESSFUL!"
    Write-Host "========================================"
    Write-Host ""
    $apkPath = "$projectPath\app\build\outputs\apk\release"
    if (Test-Path $apkPath) {
        Write-Host "APK Location: $apkPath"
        Get-ChildItem $apkPath -Filter "*.apk" | ForEach-Object {
            Write-Host "  - $($_.Name) ($([math]::Round($_.Length/1MB, 2)) MB)"
        }
    }
} else {
    Write-Host ""
    Write-Host "========================================"
    Write-Host "  BUILD FAILED"
    Write-Host "========================================"
    Write-Host "Exit code: $LASTEXITCODE"
}
