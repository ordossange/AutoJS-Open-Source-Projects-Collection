[CmdletBinding()]
param(
    [string]$AdbPath = 'adb',
    [string]$Serial,
    [string]$RemoteDirectory = '/sdcard/脚本/what-to-eat/diagnostics',
    [string]$OutputDirectory = (Join-Path $PSScriptRoot ("..\diagnostics\{0}" -f (Get-Date -Format 'yyyyMMdd-HHmmss'))),
    [switch]$IncludeScreenshots
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)

function Resolve-AdbExecutable {
    param([string]$Candidate)

    if (Test-Path -LiteralPath $Candidate -PathType Leaf) {
        return (Resolve-Path -LiteralPath $Candidate).Path
    }
    $Command = Get-Command $Candidate -ErrorAction SilentlyContinue
    if ($null -eq $Command) {
        throw '未找到 adb。请安装 Google Platform Tools，或通过 -AdbPath 指定 adb.exe。'
    }
    return $Command.Source
}

function Get-AdbDeviceArguments {
    param(
        [string]$Executable,
        [string]$RequestedSerial
    )

    $Lines = & $Executable devices 2>&1
    if ($LASTEXITCODE -ne 0) { throw "无法读取 ADB 设备列表：$($Lines -join ' ')" }
    $Devices = @()
    foreach ($Line in $Lines) {
        if ($Line -match '^([^\s]+)\s+(device|unauthorized|offline)$') {
            $Devices += [pscustomobject]@{ Serial = $Matches[1]; State = $Matches[2] }
        }
    }

    if ($RequestedSerial) {
        $Matched = @($Devices | Where-Object { $_.Serial -eq $RequestedSerial })
        if ($Matched.Count -ne 1) { throw "未找到指定设备：$RequestedSerial" }
        if ($Matched[0].State -ne 'device') {
            throw "设备 $RequestedSerial 未授权或不在线：$($Matched[0].State)"
        }
        return @('-s', $RequestedSerial)
    }

    $Ready = @($Devices | Where-Object { $_.State -eq 'device' })
    if ($Ready.Count -ne 1) {
        if ($Ready.Count -gt 1) { throw '检测到多个设备，请通过 -Serial 指定目标设备。' }
        throw '没有检测到已授权的 ADB 设备。'
    }
    return @('-s', $Ready[0].Serial)
}

function Protect-Text {
    param([string]$Value)

    $Protected = $Value -replace '(?i)\b[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}\b', '[UUID 已脱敏]'
    $Protected = $Protected -replace '(?i)\b[0-9a-f]{64}\b', '[内容指纹已脱敏]'
    return $Protected -replace '(?i)"(installationId|platformShopId|captureId|contentFingerprint|text|name)"\s*:\s*"[^"]*"', '"$1":"[已脱敏]"'
}

function Protect-JsonNode {
    param(
        [object]$Node,
        [string]$PropertyName = ''
    )

    if ($PropertyName -match '^(installationId|platformShopId|captureId|contentFingerprint|text|name)$') {
        return '[已脱敏]'
    }
    if ($PropertyName -match '^(samples|reviews|shopCandidates)$') {
        return @('[已脱敏]')
    }
    if ($null -eq $Node -or $Node -is [string] -or $Node.GetType().IsPrimitive) {
        return $Node
    }
    if ($Node -is [pscustomobject]) {
        $Copy = [ordered]@{}
        foreach ($Property in $Node.PSObject.Properties) {
            $Copy[$Property.Name] = Protect-JsonNode -Node $Property.Value -PropertyName $Property.Name
        }
        return [pscustomobject]$Copy
    }
    if ($Node -is [System.Collections.IEnumerable]) {
        $Items = @()
        foreach ($Item in $Node) { $Items += Protect-JsonNode -Node $Item }
        return ,$Items
    }
    return $Node
}

$ResolvedAdb = Resolve-AdbExecutable -Candidate $AdbPath
$DeviceArguments = @(Get-AdbDeviceArguments -Executable $ResolvedAdb -RequestedSerial $Serial)
New-Item -ItemType Directory -Force -Path $OutputDirectory | Out-Null
$ResolvedOutput = (Resolve-Path -LiteralPath $OutputDirectory).Path

$LogArguments = $DeviceArguments + @('logcat', '-d', '-t', '2000')
$LogLines = & $ResolvedAdb @LogArguments 2>&1
if ($LASTEXITCODE -ne 0) { throw '读取 Android 日志失败。' }
$RelevantLog = @($LogLines | Where-Object { $_ -match 'AutoJs6|what-to-eat|今天吃什么|采集失败' })
$LogText = if ($RelevantLog.Count -gt 0) { $RelevantLog -join [Environment]::NewLine } else { '未发现相关日志。' }
Set-Content -LiteralPath (Join-Path $ResolvedOutput 'autojs-log.txt') -Value (Protect-Text $LogText) -Encoding UTF8

$ListArguments = $DeviceArguments + @('shell', 'ls', '-1', $RemoteDirectory)
$RemoteFiles = @(& $ResolvedAdb @ListArguments 2>$null)
if ($LASTEXITCODE -eq 0) {
    foreach ($RemoteFile in $RemoteFiles) {
        $FileName = Split-Path -Leaf ([string]$RemoteFile).Trim()
        if (-not $FileName -or $FileName -match '[/\\]') { continue }
        $Extension = [IO.Path]::GetExtension($FileName).ToLowerInvariant()
        $Allowed = $Extension -in @('.json', '.log', '.txt') -or ($IncludeScreenshots -and $Extension -eq '.png')
        if (-not $Allowed) { continue }

        $RemotePath = "$RemoteDirectory/$FileName"
        & $ResolvedAdb @DeviceArguments 'pull' $RemotePath $ResolvedOutput | Out-Null
        if ($LASTEXITCODE -ne 0) { throw "拉取诊断文件失败：$FileName" }
    }
}

Get-ChildItem -LiteralPath $ResolvedOutput -File | Where-Object { $_.Extension -in @('.json', '.log', '.txt') } | ForEach-Object {
    $Raw = Get-Content -LiteralPath $_.FullName -Raw -Encoding UTF8
    if ($_.Extension -eq '.json') {
        try {
            $Json = $Raw | ConvertFrom-Json
            $ProtectedJson = Protect-JsonNode -Node $Json
            Set-Content -LiteralPath $_.FullName -Value ($ProtectedJson | ConvertTo-Json -Depth 100) -Encoding UTF8
            return
        } catch {
            # 非规范 JSON 继续按纯文本脱敏。
        }
    }
    Set-Content -LiteralPath $_.FullName -Value (Protect-Text $Raw) -Encoding UTF8
}

Write-Host "诊断资料已保存并脱敏：$ResolvedOutput"
if (-not $IncludeScreenshots) {
    Write-Host '未收集调试截图；需要时请显式添加 -IncludeScreenshots。'
}
