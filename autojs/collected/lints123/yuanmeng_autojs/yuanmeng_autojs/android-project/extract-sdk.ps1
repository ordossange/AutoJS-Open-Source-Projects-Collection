$source = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk\cmdline-tools.zip'
$dest = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk'
$tempZip = 'F:\kw_projects\ai_auto_project\youxi_script\yuanmeng_autojs\android-project\sdk\cmdline-tools-copy.zip'

Write-Host "Copying zip file to bypass file lock..."
Copy-Item $source $tempZip -Force

Write-Host "Extracting Android SDK command-line tools..."
Add-Type -AssemblyName System.IO.Compression.FileSystem
[System.IO.Compression.ZipFile]::ExtractToDirectory($tempZip, $dest)
Write-Host "Extraction completed!"

# Clean up temp file
Remove-Item $tempZip -Force -ErrorAction SilentlyContinue

# Verify extraction
Write-Host "Checking extracted content..."
Get-ChildItem $dest -Directory | ForEach-Object { Write-Host "Folder: $($_.Name)" }
Get-ChildItem "$dest\cmdline-tools" -ErrorAction SilentlyContinue | ForEach-Object { Write-Host "cmdline-tools: $($_.Name)" }
