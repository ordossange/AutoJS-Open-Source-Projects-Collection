[CmdletBinding()]
param(
    [string]$AdbPath = 'adb',
    [string]$Serial,
    [string]$SourceDirectory = (Join-Path $PSScriptRoot '..\autojs6'),
    [string]$TargetDirectory = '/sdcard/脚本/what-to-eat'
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)

$RuntimeFiles = @(
    'taobao-flash-review.js',
    'config.js',
    'core.js',
    'rules.js',
    'taobao-adapter.js'
)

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
    if ($LASTEXITCODE -ne 0) {
        throw "无法读取 ADB 设备列表：$($Lines -join ' ')"
    }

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
    if ($Ready.Count -eq 0) {
        $Blocked = @($Devices | Where-Object { $_.State -ne 'device' })
        if ($Blocked.Count -gt 0) {
            throw '检测到设备但尚未授权或处于离线状态，请在手机上确认 USB 调试授权。'
        }
        throw '没有检测到 ADB 设备，请连接手机并开启 USB 调试。'
    }
    if ($Ready.Count -gt 1) {
        throw '检测到多个已连接设备，请通过 -Serial 指定目标设备。'
    }
    return @('-s', $Ready[0].Serial)
}

function Invoke-AdbChecked {
    param(
        [string]$Executable,
        [string[]]$Arguments,
        [string]$FailureMessage
    )

    & $Executable @Arguments
    if ($LASTEXITCODE -ne 0) { throw $FailureMessage }
}

$ResolvedAdb = Resolve-AdbExecutable -Candidate $AdbPath
$ResolvedSource = (Resolve-Path -LiteralPath $SourceDirectory).Path
$DeviceArguments = @(Get-AdbDeviceArguments -Executable $ResolvedAdb -RequestedSerial $Serial)

foreach ($File in $RuntimeFiles) {
    $LocalPath = Join-Path $ResolvedSource $File
    if (-not (Test-Path -LiteralPath $LocalPath -PathType Leaf)) {
        throw "缺少 AutoJs6 运行时文件：$LocalPath"
    }
}

Invoke-AdbChecked `
    -Executable $ResolvedAdb `
    -Arguments ($DeviceArguments + @('shell', 'mkdir', '-p', $TargetDirectory)) `
    -FailureMessage '无法在手机上创建脚本目录。'

foreach ($File in $RuntimeFiles) {
    $LocalPath = Join-Path $ResolvedSource $File
    $RemotePath = "$TargetDirectory/$File"
    Write-Host "正在推送 $File"
    Invoke-AdbChecked `
        -Executable $ResolvedAdb `
        -Arguments ($DeviceArguments + @('push', $LocalPath, $RemotePath)) `
        -FailureMessage "推送失败：$File"
}

Write-Host "部署完成：$TargetDirectory"
Write-Host '请在 AutoJs6 中从该目录打开 taobao-flash-review.js。'
