# ROR_JS GitHub 同步腳本
# 執行此腳本會將本地代碼推送到私有儲存庫

$REPO_URL = "https://github.com/w8s3suimin/ROR_JS.git"
$TIMESTAMP = Get-Date -Format "yyyy-MM-dd HH:mm:ss"

Write-Host "Preparing to sync to GitHub..." -ForegroundColor Cyan

Write-Host "Auto-generating version.json..." -ForegroundColor Yellow
$projectJsonPath = ".\App\project.json"
$versionJsonPath = ".\App\version.json"

if (Test-Path $projectJsonPath) {
    $projectData = Get-Content $projectJsonPath -Raw | ConvertFrom-Json
    $currentVersion = $projectData.versionName
    
    # 掃描 App 資料夾下所有檔案 (排除 Config 等不需要同步的暫存或私有資料夾，如果有需要可在此過濾，目前全抓)
    # 這裡我們抓取所有的檔案，並轉成相對路徑
    # 新增計算 MD5 的輔助函數
    function Get-FileMD5 {
        param([string]$FilePath)
        $md5 = [System.Security.Cryptography.MD5]::Create()
        $stream = [System.IO.File]::OpenRead($FilePath)
        $hash = $md5.ComputeHash($stream)
        $stream.Dispose()
        $md5.Dispose()
        return [System.BitConverter]::ToString($hash).Replace("-", "").ToLower()
    }

    $allFiles = Get-ChildItem -Path ".\App" -Recurse -File | Select-Object -ExpandProperty FullName
    $basePath = (Resolve-Path ".\App").Path + "\"
    
    $fileList = @()
    $fileHashes = @{}
    foreach ($f in $allFiles) {
        $relPath = $f.Replace($basePath, "").Replace("\", "/")
        # 排除 Config 資料夾，避免使用者的本機設定檔與帳號清單被更新覆蓋
        if (-not ($relPath -match "^Config/")) {
            $fileList += $relPath
            $fileHashes[$relPath] = Get-FileMD5 -FilePath $f
        }
    }

    # 讀取 PatchNote.md 並提取對應版本的更新內容
    $patchNotePath = ".\App\PatchNote.md"
    $changelogText = ""
    $vueFeatures = @()
    if (Test-Path $patchNotePath) {
        $patchNotes = Get-Content $patchNotePath -Raw
        # 使用正則表達式尋找目前的版本號段落，直到下一個分隔線或下一個版本標題
        $regexPattern = "(?s)##\s*🚀\s*v" + [regex]::Escape($currentVersion) + "\s*\*[^*]+\*\s*(.*?)(?=\n---|\n##\s*🚀\s*v|$)"
        if ($patchNotes -match $regexPattern) {
            $changelogText = $matches[1].Trim()
            Write-Host "Found changelog for version $currentVersion" -ForegroundColor Cyan
            
            # 解析成 Vue 可用的格式
            $lines = $changelogText -split "`n"
            foreach ($line in $lines) {
                if ($line -match "-\s*(.)\s*\*\*(.*?)\*\*[：:]\s*(.*)") {
                    $icon = $matches[1]
                    $title = $matches[2]
                    $desc = $matches[3]
                    $color = "text-blue-400"
                    if ($icon -match "[🎯🐰🦁]") { $color = "text-purple-400" }
                    elseif ($icon -match "[🌕🏠]") { $color = "text-red-400" }
                    elseif ($icon -match "[🔄🔙]") { $color = "text-green-400" }
                    elseif ($icon -match "[🛠️🛡️]") { $color = "text-yellow-400" }
                    
                    $vueFeatures += "      { icon: '$icon', color: '$color', desc: '<strong>$title：</strong>$desc' }"
                }
            }
        } else {
            Write-Host "No specific changelog found for $currentVersion in PatchNote.md" -ForegroundColor Yellow
        }
    }

    $versionObj = @{
        version = $currentVersion
        changelog = $changelogText
        files = $fileList
        fileHashes = $fileHashes
    }

    $versionObj | ConvertTo-Json -Depth 10 | Set-Content $versionJsonPath -Encoding UTF8
    Write-Host "Generated version.json for version $currentVersion with $($fileList.Count) files." -ForegroundColor Green

    # === 同步更新官網 Download.vue ===
    $vuePath = "D:\Google 雲端硬碟\ROR\ROR_PX\src\views\Download.vue"
    if (Test-Path $vuePath) {
        Write-Host "Checking Download.vue in ROR_PX..." -ForegroundColor Cyan
        $vueContent = Get-Content $vuePath -Raw
        $today = Get-Date -Format "yyyy-MM-dd"
        
        if ($vueContent -match "version:\s*'v$currentVersion'") {
            Write-Host "Version v$currentVersion already exists in Download.vue. Skipping frontend injection." -ForegroundColor Yellow
        } else {
            # 1. 更新卡片版本與日期
            $vueContent = $vueContent -replace "最新版本 v[0-9\.]+", "最新版本 v$currentVersion"
            $vueContent = $vueContent -replace "發布日期：[0-9\-]+", "發布日期：$today"
            
            # 2. 拔除舊的 isLatest: true,
            $vueContent = $vueContent -replace "\s*isLatest:\s*true,\s*\n", "`n"
            
            # 3. 組合新的 patch 物件
            $featuresStr = $vueFeatures -join ",`n"
            $newPatch = "  {`n    version: 'v$currentVersion',`n    date: '$today',`n    isLatest: true,`n    features: [`n$featuresStr`n    ]`n  },"
            # 4. 插入到 const patches = ref([ 的下一行
            $vueContent = $vueContent -replace "(const patches = ref\(\[\s*\n)", ("`$1" + $newPatch)
            
            Set-Content $vuePath -Value $vueContent -Encoding UTF8
            Write-Host "Download.vue updated successfully with version $currentVersion!" -ForegroundColor Green

            # 呼叫官網的同步腳本
            $pxSyncScript = "D:\Google 雲端硬碟\ROR\ROR_PX\sync_github.ps1"
            if (Test-Path $pxSyncScript) {
                Write-Host "Triggering ROR_PX sync script..." -ForegroundColor Cyan
                Push-Location "D:\Google 雲端硬碟\ROR\ROR_PX"
                & powershell.exe -ExecutionPolicy Bypass -File .\sync_github.ps1 -CommitMessage "Release v$currentVersion"
                Pop-Location
            }
        }
    } else {
        Write-Host "Warning: Download.vue not found at $vuePath" -ForegroundColor Yellow
    }
} else {
    Write-Host "Warning: App\project.json not found, skipping version.json generation." -ForegroundColor Yellow
}

# 執行 Git 指令
git add -A
git commit -m "Update: $TIMESTAMP"
git push $REPO_URL main -f

if ($LASTEXITCODE -eq 0) {
    Write-Host "GitHub synchronization successful! The version has been updated to GitHub." -ForegroundColor Green
} else {
    Write-Host "GitHub synchronization failed, please check network or Token status." -ForegroundColor Red
}

# 暫停以便查看結果
Read-Host "Press Enter to exit..."
