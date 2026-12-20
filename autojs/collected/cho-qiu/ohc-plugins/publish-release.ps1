param(
    [string]$Token = $env:GITHUB_TOKEN,
    [string]$Owner = "cho-qiu",
    [string]$Repo = "ohc-plugins",
    [string]$Branch = "main",
    [string]$Tag = "v1.1.0"
)

$ErrorActionPreference = "Stop"
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

if ([string]::IsNullOrWhiteSpace($Token)) {
    Write-Error "未提供 GitHub Token。请先设置 `$env:GITHUB_TOKEN 或通过 -Token 参数传入拥有 repo 权限的 GitHub PAT。"
    exit 1
}

$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$ReleaseDir = Join-Path $ScriptDir "release"
$Assets = @(
    (Join-Path $ReleaseDir "plugin-tesseract-v4.8.0-arm64-v8a.apk"),
    (Join-Path $ReleaseDir "plugin-mlkit-extra-v16.0.1-arm64-v8a.apk")
)

foreach ($asset in $Assets) {
    if (-not (Test-Path $asset)) {
        Write-Error "缺少待上传 APK 文件: $asset"
        exit 1
    }
}

$Headers = @{
    "Authorization" = "Bearer $Token"
    "Accept"        = "application/vnd.github+json"
    "User-Agent"    = "OHC-Plugin-Publisher"
}

function Update-RepoFile {
    param(
        [string]$LocalPath,
        [string]$RemotePath,
        [string]$CommitMessage
    )
    $Uri = "https://api.github.com/repos/$Owner/$Repo/contents/$RemotePath"
    $ExistingSha = $null
    try {
        $Existing = Invoke-RestMethod -Method Get -Uri "${Uri}?ref=$Branch" -Headers $Headers
        $ExistingSha = $Existing.sha
    } catch {
        # 文件尚不存在时忽略 404
    }

    $Bytes = [System.IO.File]::ReadAllBytes($LocalPath)
    $Base64 = [Convert]::ToBase64String($Bytes)
    $Body = @{
        message = $CommitMessage
        content = $Base64
        branch  = $Branch
    }
    if ($ExistingSha) {
        $Body["sha"] = $ExistingSha
    }
    $Json = $Body | ConvertTo-Json -Depth 4
    $Utf8Bytes = [System.Text.Encoding]::UTF8.GetBytes($Json)
    Invoke-RestMethod -Method Put -Uri $Uri -Headers $Headers -ContentType "application/json; charset=utf-8" -Body $Utf8Bytes | Out-Null
    Write-Host "[OK] 已更新仓库文件: $RemotePath"
}

Update-RepoFile -LocalPath (Join-Path $ScriptDir "market.json") -RemotePath "market.json" -CommitMessage "chore: add tesseract and mlkit-extra optional OCR plugins ($Tag)"
Update-RepoFile -LocalPath (Join-Path $ScriptDir "README.md") -RemotePath "README.md" -CommitMessage "docs: document tesseract and mlkit-extra optional plugins ($Tag)"

$Release = $null
try {
    $Release = Invoke-RestMethod -Method Get -Uri "https://api.github.com/repos/$Owner/$Repo/releases/tags/$Tag" -Headers $Headers
    Write-Host "[INFO] 复用已存在的 Release: $Tag"
} catch {
    $ReleaseBody = @{
        tag_name         = $Tag
        target_commitish = $Branch
        name             = "OHC Plugins $Tag (Tesseract & MLKit Extra)"
        body             = "发布可按需安装的 Tesseract OCR v4.8.0 与 Google MLKit 日/韩/梵文扩展插件 v16.0.1 APK。"
        draft            = $false
        prerelease       = $false
    } | ConvertTo-Json -Depth 4
    $Release = Invoke-RestMethod -Method Post -Uri "https://api.github.com/repos/$Owner/$Repo/releases" -Headers $Headers -ContentType "application/json; charset=utf-8" -Body ([System.Text.Encoding]::UTF8.GetBytes($ReleaseBody))
    Write-Host "[OK] 已创建 Release: $Tag"
}

$UploadBaseUrl = ($Release.upload_url -replace '\{\?name,label\}$', '')
$ExistingAssets = @()
if ($Release.assets) {
    $ExistingAssets = $Release.assets
}

foreach ($AssetPath in $Assets) {
    $FileName = [System.IO.Path]::GetFileName($AssetPath)
    $OldAsset = $ExistingAssets | Where-Object { $_.name -eq $FileName }
    if ($OldAsset) {
        Invoke-RestMethod -Method Delete -Uri "https://api.github.com/repos/$Owner/$Repo/releases/assets/$($OldAsset.id)" -Headers $Headers | Out-Null
        Write-Host "[INFO] 已删除旧版附件: $FileName"
    }

    $UploadUri = "${UploadBaseUrl}?name=$([Uri]::EscapeDataString($FileName))"
    $AssetBytes = [System.IO.File]::ReadAllBytes($AssetPath)
    $UploadHeaders = @{
        "Authorization" = "Bearer $Token"
        "Accept"        = "application/vnd.github+json"
        "User-Agent"    = "OHC-Plugin-Publisher"
    }
    $Uploaded = Invoke-RestMethod -Method Post -Uri $UploadUri -Headers $UploadHeaders -ContentType "application/vnd.android.package-archive" -Body $AssetBytes
    Write-Host "[OK] 已上传附件: $($Uploaded.name) -> $($Uploaded.browser_download_url)"
}

Write-Host "`n全部发布完成！"
