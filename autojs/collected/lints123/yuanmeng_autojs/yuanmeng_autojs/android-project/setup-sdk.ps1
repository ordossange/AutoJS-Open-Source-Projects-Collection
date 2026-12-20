$sdkPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk'
$javaHome = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\jdk17\PFiles64\Microsoft\jdk-17.0.13.11-hotspot'

$env:ANDROID_HOME = $sdkPath
$env:JAVA_HOME = $javaHome
$env:Path = "$javaHome\bin;$env:Path"

$sdkmanager = "$sdkPath\cmdline-tools\latest\bin\sdkmanager.bat"

Write-Host "JAVA_HOME: $env:JAVA_HOME"
Write-Host "ANDROID_HOME: $env:ANDROID_HOME"

# Verify Java
Write-Host "Verifying Java version..."
& "$javaHome\bin\java.exe" -version

# Check if platform and build-tools already exist
$platformExists = Test-Path "$sdkPath\platforms\android-33"
$buildToolsExists = Test-Path "$sdkPath\build-tools\33.0.2"

if ($platformExists -and $buildToolsExists) {
    Write-Host "SDK components already installed"
    exit 0
}

Write-Host "Installing SDK components (platforms;android-33, build-tools;33.0.2)..."
Write-Host "This may take a few minutes..."

# Accept licenses
$yesInputs = "y`ny`ny`ny`ny`ny`ny`ny`n"
$yesInputs | cmd /c "`"$sdkmanager`" --licenses" 2>&1 | Out-Null

# Install required components
$installCmd = "`"$sdkmanager`" `"platforms;android-33`" `"build-tools;33.0.2`""
Write-Host "Running: $installCmd"
cmd /c $installCmd

Write-Host ""
Write-Host "SDK installation completed!"

# Verify
if ((Test-Path "$sdkPath\platforms\android-33") -and (Test-Path "$sdkPath\build-tools\33.0.2")) {
    Write-Host "SDK components verified successfully"
} else {
    Write-Host "Warning: Some SDK components may not have installed correctly"
}
