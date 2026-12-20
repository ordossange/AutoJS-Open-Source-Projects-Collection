[CmdletBinding()]
param(
    [string]$ProductionUrl = 'https://what-to-eat-zeta-ten.vercel.app',
    [string]$ProxyServer = '',
    [int]$DeploymentTimeoutSeconds = 900,
    [int]$AliasTimeoutSeconds = 240
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)

function Invoke-NativeText {
    param(
        [string]$Executable,
        [string[]]$Arguments,
        [string]$FailureMessage
    )

    $Output = @(& $Executable @Arguments 2>&1)
    if ($LASTEXITCODE -ne 0) {
        throw "$FailureMessage：$($Output -join ' ')"
    }
    return ($Output -join [Environment]::NewLine).Trim()
}

function Invoke-GhJson {
    param([string[]]$Arguments)

    $Json = Invoke-NativeText -Executable 'gh' -Arguments $Arguments -FailureMessage 'GitHub API 请求失败'
    $Parsed = $Json | ConvertFrom-Json
    if ($Parsed -is [System.Array]) {
        foreach ($Item in $Parsed) { Write-Output $Item }
        return
    }
    return $Parsed
}

function Resolve-ProxyServer {
    param([string]$ExplicitProxy)

    $Candidate = $ExplicitProxy.Trim()
    if (-not $Candidate) {
        try {
            $Settings = Get-ItemProperty 'HKCU:\Software\Microsoft\Windows\CurrentVersion\Internet Settings'
            if ($Settings.ProxyEnable -eq 1) {
                $RawProxy = [string]$Settings.ProxyServer
                if ($RawProxy -match '(?:^|;)https=([^;]+)') {
                    $Candidate = $Matches[1]
                } elseif ($RawProxy -match '(?:^|;)http=([^;]+)') {
                    $Candidate = $Matches[1]
                } elseif ($RawProxy -notmatch '=') {
                    $Candidate = $RawProxy
                }
            }
        } catch {
            $Candidate = ''
        }
    }

    if ($Candidate -and $Candidate -notmatch '^https?://') {
        $Candidate = "http://$Candidate"
    }
    return $Candidate
}

function Get-HttpStatusCode {
    param(
        [string]$Url,
        [string]$Proxy
    )

    $Arguments = @('-sS', '-o', 'NUL', '-w', '%{http_code}', '--max-time', '15')
    if ($Proxy) { $Arguments += @('--proxy', $Proxy) }
    $Arguments += $Url
    $Result = Invoke-NativeText -Executable 'curl.exe' -Arguments $Arguments -FailureMessage "无法访问 $Url"
    if ($Result -notmatch '^\d{3}$') { throw "无法识别 $Url 的 HTTP 状态码：$Result" }
    return [int]$Result
}

$ProductionUrl = $ProductionUrl.TrimEnd('/')
if ($ProductionUrl -notmatch '^https://') { throw '生产地址必须使用 HTTPS。' }
if ($DeploymentTimeoutSeconds -lt 1 -or $AliasTimeoutSeconds -lt 1) {
    throw '等待超时必须大于 0 秒。'
}

$FrontendChanges = Invoke-NativeText `
    -Executable 'git' `
    -Arguments @('status', '--porcelain', '--untracked-files=all', '--', 'frontend') `
    -FailureMessage '无法检查前端工作区状态'
if ($FrontendChanges) { throw "前端存在未提交改动，拒绝部署：$FrontendChanges" }

$Repo = Invoke-NativeText `
    -Executable 'gh' `
    -Arguments @('repo', 'view', '--json', 'nameWithOwner', '--jq', '.nameWithOwner') `
    -FailureMessage '无法读取 GitHub 仓库信息'
$LocalSha = Invoke-NativeText -Executable 'git' -Arguments @('rev-parse', 'HEAD') -FailureMessage '无法读取本地 HEAD'
$ResolvedProxy = Resolve-ProxyServer -ExplicitProxy $ProxyServer
if ($ResolvedProxy) { Write-Host "生产连通性使用系统代理：$ResolvedProxy" }

if ($ResolvedProxy) {
    & git -c "http.proxy=$ResolvedProxy" push origin main
} else {
    & git push origin main
}
if ($LASTEXITCODE -ne 0) { throw '推送 GitHub main 失败。' }

$RemoteCommit = Invoke-GhJson -Arguments @('api', "repos/$Repo/commits/main")
$RemoteSha = [string]$RemoteCommit.sha
if ($RemoteSha -ne $LocalSha) {
    throw "GitHub main 尚未指向本地 HEAD：本地 $LocalSha，远端 $RemoteSha"
}
Write-Host "GITHUB_MAIN_SHA=$RemoteSha"

$DeploymentDeadline = [DateTime]::UtcNow.AddSeconds($DeploymentTimeoutSeconds)
$Deployment = $null
$DeploymentStatus = $null
while ([DateTime]::UtcNow -lt $DeploymentDeadline) {
    $Deployments = @(Invoke-GhJson -Arguments @(
        'api', '--method', 'GET', '-H', 'Accept: application/vnd.github+json',
        "repos/$Repo/deployments", '-f', "sha=$LocalSha", '-f', 'environment=Production', '-f', 'per_page=100'
    ))

    $Deployment = $null
    foreach ($Candidate in $Deployments) {
        if ($null -eq $Candidate -or $null -eq $Candidate.PSObject.Properties['sha']) {
            continue
        }
        $Creator = if ($null -ne $Candidate.PSObject.Properties['creator']) { $Candidate.creator } else { $null }
        if (
            [string]$Candidate.sha -eq $LocalSha -and
            [string]$Candidate.environment -eq 'Production' -and
            $null -ne $Creator -and
            [string]$Creator.login -eq 'vercel[bot]'
        ) {
            $Deployment = $Candidate
            break
        }
    }

    if ($null -ne $Deployment) {
        $Statuses = @(Invoke-GhJson -Arguments @('api', "repos/$Repo/deployments/$($Deployment.id)/statuses"))
        $DeploymentStatus = if ($Statuses.Count -gt 0) { $Statuses[0] } else { $null }
        if ($null -ne $DeploymentStatus) {
            $State = [string]$DeploymentStatus.state
            Write-Host "正在等待 Vercel Production deployment：$State"
            if ($State -in @('error', 'failure', 'inactive')) {
                throw "Vercel Production deployment 失败：$State"
            }
            if ($State -eq 'success') { break }
        }
    } else {
        Write-Host '正在等待 Vercel 创建 Production deployment。'
    }
    Start-Sleep -Seconds 10
}

if ($null -eq $Deployment -or $null -eq $DeploymentStatus -or $DeploymentStatus.state -ne 'success') {
    throw '等待 Vercel Production deployment 超时。'
}
if ([string]$Deployment.sha -ne $LocalSha) { throw 'Vercel Source SHA 与本地 HEAD 不一致。' }
Write-Host "VERCEL_SOURCE_SHA=$($Deployment.sha)"
Write-Host "VERCEL_DEPLOYMENT_ID=$($Deployment.id)"

$AliasDeadline = [DateTime]::UtcNow.AddSeconds($AliasTimeoutSeconds)
$RequiredPaths = @('/', '/offline', '/manifest.json', '/sw.js')
$AliasReady = $false
while ([DateTime]::UtcNow -lt $AliasDeadline) {
    try {
        $Codes = @{}
        foreach ($Path in $RequiredPaths) {
            $Codes[$Path] = Get-HttpStatusCode -Url "$ProductionUrl$Path" -Proxy $ResolvedProxy
        }
        $AliasReady = $true
        foreach ($Path in $RequiredPaths) {
            if ($Codes[$Path] -ne 200) { $AliasReady = $false }
        }
        if ($AliasReady) { break }
        Write-Host "正在等待生产别名切换：$($Codes | ConvertTo-Json -Compress)"
    } catch {
        Write-Host "生产别名尚未就绪：$($_.Exception.Message)"
    }
    Start-Sleep -Seconds 5
}
if (-not $AliasReady) { throw '生产别名未在规定时间内切换到新版。' }
Write-Host 'PRODUCTION_ALIAS_READY'

$NodeOutput = @(& npx.cmd --yes --package=node@22.23.1 --call "node -p process.execPath")
$Node22 = ([string]$NodeOutput[$NodeOutput.Count - 1]).Trim()
if (-not (Test-Path -LiteralPath $Node22 -PathType Leaf)) { throw '无法解析 Node 22.23.1 可执行文件。' }
$ActualNode = (& $Node22 --version).Trim()
if ($ActualNode -ne 'v22.23.1') { throw "生产 E2E 必须使用 Node 22.23.1，实际为 $ActualNode" }
Write-Host "NODE_RUNTIME=$ActualNode"

$PreviousBaseUrl = $env:PLAYWRIGHT_BASE_URL
$PreviousHttpProxy = $env:HTTP_PROXY
$PreviousHttpsProxy = $env:HTTPS_PROXY
Push-Location (Join-Path $PSScriptRoot '..\frontend')
try {
    $env:PLAYWRIGHT_BASE_URL = $ProductionUrl
    if ($ResolvedProxy) {
        $env:HTTP_PROXY = $ResolvedProxy
        $env:HTTPS_PROXY = $ResolvedProxy
    }
    & $Node22 node_modules/@playwright/test/cli.js test
    if ($LASTEXITCODE -ne 0) { throw '生产 Playwright E2E 失败。' }
} finally {
    if ($null -eq $PreviousBaseUrl) { Remove-Item Env:PLAYWRIGHT_BASE_URL -ErrorAction SilentlyContinue } else { $env:PLAYWRIGHT_BASE_URL = $PreviousBaseUrl }
    if ($null -eq $PreviousHttpProxy) { Remove-Item Env:HTTP_PROXY -ErrorAction SilentlyContinue } else { $env:HTTP_PROXY = $PreviousHttpProxy }
    if ($null -eq $PreviousHttpsProxy) { Remove-Item Env:HTTPS_PROXY -ErrorAction SilentlyContinue } else { $env:HTTPS_PROXY = $PreviousHttpsProxy }
    Pop-Location
}

Write-Host 'PRODUCTION_READY'
