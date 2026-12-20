# APK Signing Script
# This script signs the APK with a debug key so it can be installed on Android devices

$sdkPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk'
$javaHome = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\jdk17\PFiles64\Microsoft\jdk-17.0.13.11-hotspot'
$projectPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project'
$apksigner = "$sdkPath\build-tools\33.0.2\apksigner.bat"
$zipalign = "$sdkPath\build-tools\33.0.2\zipalign.exe"

$env:JAVA_HOME = $javaHome
$env:Path = "$javaHome\bin;$env:Path"

$unsignedApk = "$projectPath\app\build\outputs\apk\release\app-release-unsigned.apk"
$alignedApk = "$projectPath\app\build\outputs\apk\release\yuanmeng-auto-aligned.apk"
$signedApk = "$projectPath\app\build\outputs\apk\release\yuanmeng-auto-v1.0.0-signed.apk"
$keystorePath = "$projectPath\debug.keystore"

Write-Host "========================================"
Write-Host "  APK Signing Script"
Write-Host "========================================"
Write-Host ""

# Create debug keystore if not exists
if (!(Test-Path $keystorePath)) {
    Write-Host "Creating debug keystore..."
    & "$javaHome\bin\keytool.exe" -genkey -v -keystore $keystorePath -storepass android -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Android Debug,O=Android,C=US" 2>&1 | Out-Null
    Write-Host "[OK] Debug keystore created"
}

# Zipalign
Write-Host "Running zipalign..."
& $zipalign -v 4 $unsignedApk $alignedApk 2>&1 | Out-Null

# Sign APK
Write-Host "Signing APK..."
& $apksigner sign --ks $keystorePath --ks-pass pass:android --key-pass pass:android --out $signedApk $alignedApk 2>&1

if (Test-Path $signedApk) {
    $fileSize = (Get-Item $signedApk).Length / 1MB
    Write-Host ""
    Write-Host "========================================"
    Write-Host "  SIGNING SUCCESSFUL!"
    Write-Host "========================================"
    Write-Host ""
    Write-Host "Signed APK: $signedApk"
    Write-Host "Size: $([math]::Round($fileSize, 2)) MB"
    Write-Host ""
    Write-Host "You can now install this APK on your Android device."
    Write-Host "Note: This is signed with a debug key, not suitable for Play Store."

    # Clean up aligned APK
    Remove-Item $alignedApk -Force -ErrorAction SilentlyContinue
} else {
    Write-Host "Signing failed!"
}
