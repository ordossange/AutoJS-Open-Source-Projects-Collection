$sdkPath = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk'
$cmdlineToolsPath = "$sdkPath\cmdline-tools"
$latestPath = "$cmdlineToolsPath\latest"

Write-Host "Fixing SDK directory structure..."

if (Test-Path $latestPath) {
    Write-Host "SDK structure already correct"
    exit 0
}

# Create latest directory
New-Item -ItemType Directory -Path $latestPath -Force | Out-Null

# Move items to latest directory
Move-Item "$cmdlineToolsPath\bin" "$latestPath\" -Force -ErrorAction SilentlyContinue
Move-Item "$cmdlineToolsPath\lib" "$latestPath\" -Force -ErrorAction SilentlyContinue
Move-Item "$cmdlineToolsPath\NOTICE.txt" "$latestPath\" -Force -ErrorAction SilentlyContinue
Move-Item "$cmdlineToolsPath\source.properties" "$latestPath\" -Force -ErrorAction SilentlyContinue

Write-Host "SDK structure fixed. Contents of latest:"
Get-ChildItem $latestPath | ForEach-Object { Write-Host "  $($_.Name)" }

# Verify sdkmanager exists
if (Test-Path "$latestPath\bin\sdkmanager.bat") {
    Write-Host "sdkmanager.bat found - SDK setup complete!"
} else {
    Write-Host "ERROR: sdkmanager.bat not found!"
}
